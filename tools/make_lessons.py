#!/usr/bin/env python3
"""Turns the study materials in materials/ into the lesson files the app reads.

    python3 tools/make_lessons.py

materials/sets/   <Set>Questions.kt and <Set>Flashcards.kt, kept as they were written
materials/notes/  <folder>/<Name>_Materials.md, listed by subject id in files.json; the part above the flashcards becomes the notes
Result            app/src/main/assets/lessons/<Set>.json and index.json (subject id -> sets)

Raise LESSONS_VERSION in LessonFiles.kt after running it, so phones take over the new lessons.
"""
import json
import re
import sys
from pathlib import Path

ROOT = Path(__file__).resolve().parent.parent
SETS = ROOT / "materials/sets"
NOTES = ROOT / "materials/notes"
OUT = ROOT / "app/src/main/assets/lessons"

# The social stream reads the same Grade 9-12 maths and English books
SHARED = {"euee_nat_maths": "euee_soc_maths", "euee_nat_english": "euee_soc_english"}

# Code uses ^, $ and * for something else than powers and maths
CODE_SETS = ("Programming", "ComputerScience", "Software", "InformationSciences")
LATEX_SETS = ("Grade11Math", "Grade12Math", "Grade12Physics")

STRING = re.compile(r'"((?:[^"\\]|\\.)*)"')
ESCAPES = {"n": "\n", "t": "\t", "r": ""}
SUPER = dict(zip("0123456789+-−=()nix", "⁰¹²³⁴⁵⁶⁷⁸⁹⁺⁻⁻⁼⁽⁾ⁿⁱˣ"))
SUB = dict(zip("0123456789+-−=()aeonxk", "₀₁₂₃₄₅₆₇₈₉₊₋₋₌₍₎ₐₑₒₙₓₖ"))
SYMBOLS = {
    "le": "≤", "ge": "≥", "ne": "≠", "times": "×", "cdot": "·", "div": "÷", "pm": "±", "approx": "≈", "to": "→", "Rightarrow": "⇒", "iff": "⇔",
    "infty": "∞", "theta": "θ", "sigma": "σ", "rho": "ρ", "in": "∈", "mid": "|", "circ": "∘", "deg": "°", "int": "∫", "sum": "Σ", "dots": "…",
    "cdots": "…", "qquad": "   ", "left": "", "right": "",
}


def unescape(text):
    return re.sub(r"\\(u[0-9a-fA-F]{4}|.)", lambda m: chr(int(m[1][1:], 16)) if len(m[1]) > 1 else ESCAPES.get(m[1], m[1]), text)


def rows(path, kind):
    """The subject id of a set and the texts of each question or card."""
    text = path.read_text()
    subject = re.search(r'val subId = "(\w+)"', text)[1]
    found = [[unescape(s) for s in STRING.findall(line.split(kind + "(", 1)[1])] for line in text.split("\n") if kind + "(" in line and "List<" not in line]
    return subject, found


# --- Maths written for a typesetter, turned into plain text a phone can show ---

def group(text, at):
    """The {...} (or single sign) that starts at [at], and where it ends."""
    while at < len(text) and text[at] == " ":
        at += 1
    if at < len(text) and text[at] == "{":
        depth, end = 1, at + 1
        while end < len(text) and depth:
            depth += {"{": 1, "}": -1}.get(text[end], 0)
            end += 1
        return text[at + 1:end - 1], end
    if at < len(text) and text[at] == "\\":
        end = re.compile(r"\\[a-zA-Z]+|\\.").match(text, at).end()
        return text[at:end], end
    return text[at:at + 1], at + 1


def wrapped(text):
    return text if re.fullmatch(r"-?[\w.√′°θσρ⁰¹²³⁴⁵⁶⁷⁸⁹ⁿ₀-₉ₙ]+|\([^()]*\)|\|[^|]*\|", text) else f"({text})"


def raised(text, letters, sign):
    if text in ("∘", "°"):
        return "°"
    if text and all(c in letters for c in text):
        return "".join(letters[c] for c in text)
    return sign + (text if len(text) <= 1 else f"({text})")


def matrix(body):
    lines = [[plain_maths(cell) for cell in line.split("&")] for line in re.split(r"\\\\", body) if line.strip()]
    return "[" + "; ".join(" ".join(cell if " " not in cell else cell.replace(" ", "") for cell in line) for line in lines) + "]"


def plain_maths(text):
    text = re.sub(r"\\begin\{(pmatrix|array)\}(?:\{[^}]*\})?(.*?)\\end\{\1\}", lambda m: "\x01" + matrix(m[2]) + "\x02", text, flags=re.S)
    out, at = [], 0
    while at < len(text):
        c = text[at]
        if c == "\\":
            word = re.compile(r"\\([a-zA-Z]+)").match(text, at)
            if not word:  # \, \; \! \% \| and a bare "\ "
                out.append({",": " ", ";": " ", ":": " ", " ": " ", "!": "", "|": "‖"}.get(text[at + 1:at + 2], text[at + 1:at + 2]))
                at += 2
                continue
            name, at = word[1], word.end()
            if text[at:at + 1] == " ":  # it only ends the command
                at += 1
            if name in ("frac", "dfrac", "tfrac"):
                top, at = group(text, at)
                bottom, at = group(text, at)
                fraction = f"{wrapped(plain_maths(top))}/{wrapped(plain_maths(bottom))}"
                out.append(f"({fraction})" if re.match(r"[\w(^]", text[at:at + 1]) else fraction)
            elif name == "binom":
                top, at = group(text, at)
                bottom, at = group(text, at)
                out.append(f"C({plain_maths(top)}, {plain_maths(bottom)})")
            elif name == "sqrt":
                inside, at = group(text, at)
                out.append("√" + wrapped(plain_maths(inside)))
            elif name in ("bar", "overline", "hat"):
                inside, at = group(text, at)
                out.append("".join(ch + {"bar": "\u0304", "overline": "\u0305", "hat": "\u0302"}[name] for ch in plain_maths(inside)))
            elif name in ("mathbf", "text", "vec", "mathrm"):
                inside, at = group(text, at)
                out.append(inside if name == "text" else plain_maths(inside))
            elif name in ("sum", "lim"):
                low = high = ""
                while at < len(text) and text[at] in "_^":
                    part, end = group(text, at + 1)
                    low, high = (plain_maths(part), high) if text[at] == "_" else (low, plain_maths(part))
                    at = end
                limits = low + (f" to {high}" if high else "")
                out.append(("Σ" if name == "sum" else "lim") + (f"({limits}) " if limits else " "))
            elif name in SYMBOLS:
                out.append(SYMBOLS[name])
            elif name in ("sin", "cos", "tan", "sec", "ln", "log", "det"):
                out.append((" " if out and re.search(r"[\w)]$", out[-1]) else "") + name + (" " if at < len(text) and text[at].isalnum() else ""))
            else:
                sys.exit(f"Unknown maths command \\{name} in: {text[:120]}")
        elif c in "^_":
            part, at = group(text, at + 1)
            out.append(raised(plain_maths(part), SUPER if c == "^" else SUB, c))
        elif c in "{}":
            at += 1
        else:
            out.append("′" if c == "'" else c)
            at += 1
    return re.sub(r" {2,}", " ", "".join(out)).replace("\x01", "").replace("\x02", "").strip()


def powers(text):
    """x^2 becomes x²; anything longer than a whole number stays as it is written."""
    return re.sub(r"(?<=[A-Za-z0-9)\]])\^(?:\((-?\d{1,2})\)|(-?\d{1,2}))(?![\d.A-Za-z(/])", lambda m: "".join(SUPER[c] for c in m[1] or m[2]), text)


def clean(text, set_name):
    if any(name in set_name for name in LATEX_SETS):
        text = re.sub(r"\$\$(.+?)\$\$|\$(.+?)\$", lambda m: plain_maths(m[1] or m[2]), text, flags=re.S)
        if "$" in text or re.search(r"\\[a-zA-Z]", text):
            sys.exit(f"Maths left over in {set_name}: {text[:200]}")
    return text if any(name in set_name for name in CODE_SETS) else powers(text)


LABEL = re.compile(r"^\[[^\]\n]{3,60}\]\s+(?=\S)")
MATRIX = re.compile(r"\[[^\[\]]*;[^\[\]]*\]")


def question(row, set_name, has_labels):
    row = [row[0]] + [clean(t, set_name) for t in row[1:6]] + [row[6]] + [clean(t, set_name) for t in row[7:]]
    if has_labels:
        row[1] = LABEL.sub("", row[1])  # "[Hard]", "[Ch 10]" are the author's own labels
    row[1] = row[1].replace("`", "")
    row[7] = row[7].replace("`", "")
    options = [o.replace("`", "") for o in row[2:6]]
    # One option with a full stop gives the answer away
    if len({o.endswith(".") for o in options}) == 2:
        options = [o[:-1] if o.endswith(".") and not o.endswith("..") and not re.search(r"\b\w\.\w\.$", o) else o for o in options]
    if "Math" in set_name and MATRIX.search(" ".join([row[1]] + options)):
        row[1] += "\n(In a matrix, a semicolon starts a new row.)"
    return row[:2] + options + row[6:]


# --- Notes ---

NOT_NOTES = re.compile(r"(?i)\b(flashcards?|mcqs?|multiple[ -]choice questions?)\b")
SKIPPED = re.compile(r"(?i)^(how to use this file|contents|coverage in this file|official module coverage|sources|additional practice)\b")
NUMBER = re.compile(r"(?i)\b(?:Unit|Chapter|Section)\s*(\d+)\b\s*[:.\-–—]*\s*|^(\d+)\.\s+")
WRAPPER = re.compile(r"(?i)^(study |short |simple )?notes$|^part\b.*\bnotes\b|^part a: the five|^part b: grammar")


def heading_title(text):
    text = re.sub(r"\s*\((?:audit update|\d+ additional[^)]*)\)", "", text)
    text = re.sub(r"(?i)^(official textbook coverage|expansion)\s*[-:–—]\s*", "", text)
    text = re.sub(r"(?i)^part ([ivx]+|\d+)\s*[-:–—]\s*", "", text)
    text = re.sub(r"(?i)\s*[-–—]\s*(official textbook coverage|expansion).*$", "", text)
    return text.strip().rstrip(":").strip()


AUTHOR_LINE = re.compile(r"(?i)^\W*(unit coverage in this file|audit notes:|existing temhro asset|missing: )|\b\d+ flashcards, \d+ MCQs\W*$")
AUTHOR_SENTENCE = re.compile(r"(?i)^\W*(pack allocation|study share|share of this file)\b|\bapp (notes|data|assets)\b|\bthis file\b")
FILE_WORDS = [
    (re.compile(r"In this file: "), ""),
    (re.compile(r"\bthis file's\b"), "the"),
    (re.compile(r", which earlier versions of this file[^.]*"), ""),
    (re.compile(r"(?<=questions) in this file\b"), ""),
    (re.compile(r"^Added 20\d\d-\d\d-\d\d from"), "From"),
    (re.compile(r", checked 20\d\d-\d\d-\d\d"), ""),
]


def without_author_remarks(text):
    """Drops what Muse wrote for the makers of the app: how many cards a unit got, what was checked."""
    kept = []
    for line in text.split("\n"):
        if AUTHOR_LINE.search(line) and not re.search(r"(?i)pack allocation|share", line):
            continue
        for pattern, new in FILE_WORDS:
            line = pattern.sub(new, line)
        sentences = re.split(r"(?<=[.!?]) (?=[A-Z])", line)
        kept_sentences = [s for s in sentences if not AUTHOR_SENTENCE.search(s)]
        if not kept_sentences:
            continue
        line = " ".join(kept_sentences)
        kept.append(line)
    return re.sub(r"\n{3,}", "\n\n", "\n".join(kept)).strip()


def words(lines):
    return sum(len(line.split()) for line in lines)


def note_units(path, merge):
    """[(number or None, title, lines)] in the order of the file."""
    units, skip, parent = [], 0, ""
    for line in path.read_text().split("\n"):
        heading = re.match(r"(#{1,4})\s+(.*)", line)
        if heading:
            level, title = len(heading[1]), heading[2].strip()
            if skip and level > skip:
                continue
            skip = 0
            if NOT_NOTES.search(title) or SKIPPED.match(title) or (level == 1 and not NUMBER.search(title)):
                skip = level if level > 1 else 0
                units.append([None, None, []])
                continue
            if level == 2:
                parent = title
            starts = level <= 2 or (level == 3 and re.search(r"(?i)\b(Unit|Chapter)\s*\d", title) and (WRAPPER.search(parent) or parent.lower().startswith("part")))
            if starts:
                if WRAPPER.match(title):
                    if not (merge and units and units[-1][1]):
                        units.append([None, None, []])
                    continue
                title = heading_title(title)
                number = NUMBER.search(title)
                units.append([int(number[1] or number[2]) if number else None, NUMBER.sub("", title).strip() or title, []])
                continue
            if re.fullmatch(r"(?i)(short |study )?notes", title):
                continue
            line = f"### {heading_title(title)}"
        if skip or re.fullmatch(r"\s*-{3,}\s*", line):
            continue
        if units and units[-1][1]:
            units[-1][2].append(line)
    return [u for u in units if u[1] and words(u[2]) >= 8]


def notes_of(path, set_name):
    in_grade = set_name.startswith("Grade")
    units = note_units(path, in_grade)
    if in_grade:  # later parts of the file add to the same units
        joined = {}
        for number, title, lines in units:
            key = number or title
            if key in joined:
                joined[key][2] += [""] + lines
            else:
                joined[key] = [number, title, lines]
        units = list(joined.values())
    numbers = [u[0] for u in units if u[0]]
    if len(set(numbers)) < len(numbers) or not numbers:  # Grade 11 and Grade 12 both start at Unit 1
        for index, unit in enumerate(units):
            unit[0] = index + 1
    after = max(u[0] or 0 for u in units)
    result = []
    for unit in units:
        if not unit[0]:
            after += 1
            unit[0] = after
        number, title, lines = unit
        parts = [(title, lines)]
        starts = [i for i, line in enumerate(lines) if line.startswith("### ")]
        if words(lines) > 900 and len(starts) > 1:  # too long for one page
            cuts = ([0] if words(lines[:starts[0]]) >= 8 else []) + starts + [len(lines)]
            parts = [(lines[a][4:] if lines[a].startswith("### ") else title, lines[a + 1:b] if lines[a].startswith("### ") else lines[a:b]) for a, b in zip(cuts, cuts[1:])]
        for part_title, part in parts:
            body = clean(without_author_remarks("\n".join(part)), set_name)
            if body:
                result.append([f"Unit {number}: {clean(title, set_name)}", clean(part_title, set_name), body])
    return result


def notes_path(set_name, subject):
    grade = re.match(r"Grade(\d+)(\w+)", set_name)
    if grade:
        return NOTES / f"grade{grade[1]}/Grade{grade[1]}_{grade[2]}_Materials.md"
    return NOTES / json.loads((NOTES / "files.json").read_text())[subject]


def main():
    OUT.mkdir(parents=True, exist_ok=True)
    for old in OUT.glob("*.json"):
        old.unlink()
    index, ids = {}, set()
    for file in sorted(SETS.glob("*Questions.kt")):
        name = file.name[:-len("Questions.kt")]
        subject, questions = rows(file, "ExamQuestion")
        card_subject, cards = rows(SETS / f"{name}Flashcards.kt", "Flashcard")
        assert subject == card_subject and all(len(r) == 9 for r in questions) and all(len(r) == 5 for r in cards), name
        has_labels = sum(bool(LABEL.match(r[1])) for r in questions) > len(questions) / 2
        questions = [question(r, name, has_labels) for r in questions]
        assert all(r[6] in "ABCD" and len(set(r[2:6])) == 4 and all(r[1:6]) for r in questions), name
        raw_level = {r[3] for r in cards}
        assert len(raw_level) == 1, name
        cards = [[r[0], clean(r[1], name).replace("`", ""), clean(r[2], name).replace("`", ""), r[4]] for r in cards]
        grade = re.match(r"Grade(\d+)", name)
        level = f"Grade {grade[1]}" if grade else "EUEE" if name.startswith("Euee") else "Short notes" if name.startswith("Freshman") else "General"
        cards_level = raw_level.pop()
        # The Grade 10 notes in the app (Grade10*Notes.kt) already are these files
        path = notes_path(name, subject)
        assert path.exists(), f"No notes for {name}"
        notes = [] if name.startswith("Grade10") else notes_of(path, name)
        new = [r[0] for r in questions + cards]
        assert len(set(new)) == len(new) and not ids & set(new), f"Repeated ids in {name}"
        ids |= set(new)
        assert not re.search(r"(?i)\d+ of (500|750)\b|this file\b|pack allocation|\d+ flashcards", json.dumps(notes)), f"Author remarks left in {name}"
        content = {"level": level, "cardLevel": cards_level, "questions": questions, "cards": cards, "notes": notes}
        (OUT / f"{name}.json").write_text(json.dumps(content, ensure_ascii=False, separators=(",", ":")))
        index.setdefault(subject, []).append(name)
        if grade and subject in SHARED:
            index.setdefault(SHARED[subject], []).append(name)
        print(f"{name}: {len(questions)} questions, {len(cards)} cards, {len(notes)} notes")
    (OUT / "index.json").write_text(json.dumps(index, indent=1, sort_keys=True))


if __name__ == "__main__":
    main()
