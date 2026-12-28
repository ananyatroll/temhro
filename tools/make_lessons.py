#!/usr/bin/env python3
"""Turns the study materials in materials/ into the lesson files the app reads.

    python3 tools/make_lessons.py

materials/sets/     <Set>Questions.kt and <Set>Flashcards.kt, kept as they were written
materials/chapters/ <Set>.md, the notes: every chapter once, each page with its id and title (change notes here)
materials/corrections.json  mistakes found in the sets: id -> the parts that change (text, A to D, answer, why; front, back)
materials/notes/    what the notes were first written from; the app does not read it
Result            app/src/main/assets/lessons/<Set>.json and index.json (subject id -> sets)

Run import_courses.py after it: most sets come from the course packs, and this script puts the older ones back.
Raise LESSONS_VERSION in LessonFiles.kt after running it, so phones take over the new lessons.
"""
import json
import re
import sys
from decimal import Decimal
from pathlib import Path

ROOT = Path(__file__).resolve().parent.parent
SETS = ROOT / "materials/sets"
CHAPTERS = ROOT / "materials/chapters"
CORRECTIONS = json.loads((ROOT / "materials/corrections.json").read_text())
OUT = ROOT / "app/src/main/assets/lessons"

# The social stream reads the same Grade 9-12 maths and English books
SHARED = {"euee_nat_maths": "euee_soc_maths", "euee_nat_english": "euee_soc_english"}

# Code uses ^, $ and * for something else than powers and maths
CODE_SETS = ("Programming", "ComputerScience", "Software", "InformationSciences")
LATEX_NOTES = ("FreshmanNaturalPhysics", "FreshmanSocialMathematics")
LATEX_SETS = ("Grade11Math", "Grade12Math", "Grade12Physics")

STRING = re.compile(r'"((?:[^"\\]|\\.)*)"')
ESCAPES = {"n": "\n", "t": "\t", "r": ""}
SUPER = dict(zip("0123456789+-−=()nix", "⁰¹²³⁴⁵⁶⁷⁸⁹⁺⁻⁻⁼⁽⁾ⁿⁱˣ"))
SUB = dict(zip("0123456789+-−=()aeonxkhlmpstirv", "₀₁₂₃₄₅₆₇₈₉₊₋₋₌₍₎ₐₑₒₙₓₖₕₗₘₚₛₜᵢᵣᵥ"))
SYMBOLS = {
    "le": "≤", "ge": "≥", "ne": "≠", "times": "×", "cdot": "·", "div": "÷", "pm": "±", "approx": "≈", "to": "→", "Rightarrow": "⇒", "iff": "⇔",
    "infty": "∞", "theta": "θ", "sigma": "σ", "rho": "ρ", "in": "∈", "mid": "|", "circ": "∘", "deg": "°", "int": "∫", "sum": "Σ", "dots": "…",
    "cdots": "…", "omega": "ω", "phi": "φ", "pi": "π", "tau": "τ", "lambda": "λ", "eta": "η", "Pi": "Π", "neq": "≠", "mp": "∓", "qquad": "   ", "left": "", "right": "",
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


SCIENTIFIC = re.compile(r"(/ ?)?(?<![\w.])(\d+(?:\.\d+)?)e([+-]?\d+)(?!\w)")
CITIES = re.compile(r"\b(hawassa|mekelle|modjo|adama|jimma|gondar|addis ababa|ethiopia|africa|europe|asia)\b")
VOWEL = re.compile(r"\b([Aa]) (?=(?:8|11|18|8\d)\b(?! ?[=+])|(?:aldehyde|alkali|alkane|alkene|alkyne|alcohol|ester|ether|element|acid|inseparable|individual|example)\w*\b)")


def scientific(match):
    """2.0e+04 is how a computer writes it: 20000, and 1.7e-05 is 1.7 × 10⁻⁵."""
    slash, number, power = match[1] or "", match[2], int(match[3])
    if -4 <= power <= 6:
        text = f"{Decimal(number).scaleb(power):f}"
        return slash + (text.rstrip("0").rstrip(".") if "." in text else text)
    text = f"{number} × 10{''.join(SUPER[c] for c in str(power))}"
    return f"{slash}({text})" if slash else text


def tidy(text, set_name):
    """What went wrong while the sets were written, the same way in many places."""
    if any(name in set_name for name in CODE_SETS):
        return text
    text = SCIENTIFIC.sub(scientific, text)
    if "UatEngineeringPhysics" in set_name:
        text = re.sub(r"\b(\d{4,})\.0+\b", r"\1", text)
    if "English" not in set_name and "Aptitude" not in set_name and "Verbal" not in set_name:
        text = CITIES.sub(lambda m: m[1].title(), text)
        text = VOWEL.sub(r"\1n ", text)
    if set_name in ("DeptElectricalEngineering", "DeptMechanicalEngineering"):  # the small 2 was lost: 32 x 10 was 3² x 10
        text = re.sub(r"I2 R = (\d+)2 x", r"I² R = \1² x", text)
        text = re.sub(r"0\.5 C V2 = (.+?) x (\d+)2 J", r"0.5 C V² = \1 x \2² J", text)
        text = re.sub(r"0\.5 L I2 = (0\.5 x [\d.]+) x (\d+)2 =", r"0.5 L I² = \1 x \2² =", text)
        text = re.sub(r"sqrt\(R2\+X2\) = sqrt\((\d+)2\+(\d+)2\)", r"sqrt(R²+X²) = sqrt(\1²+\2²)", text)
        text = re.sub(r"V2/\(2g\) = (\d+)2/", r"V²/(2g) = \1²/", text)
        text = re.sub(r"0\.5 m v2 = (0\.5 x [\d.]+) x (\d+)2 =", r"0.5 m v² = \1 x \2² =", text)
    if "Math" in set_name or set_name in ("Grade10Physics", "ExitPsychology"):
        if text.startswith("Substitute x=-"):
            text = re.sub(r"(\d)x-(\d+)", r"\1(-\2)", text)
        text = re.sub(r"(?<![\w)²³.])-(\d+(?:\.\d+)?)([²³⁴⁵⁶⁷⁸⁹])", r"(-\1)\2", text)
        text = re.sub(r"÷ (\d+/\d+)", r"÷ (\1)", text)
    if set_name == "FreshmanNaturalPhysics":
        text = re.sub(r"/(\d+(?:\.\d+)?×10[⁻⁰¹²³⁴⁵⁶⁷⁸⁹]+)", r"/(\1)", text)
    if set_name in ("Grade11Math", "Grade11Physics"):
        text = re.sub(r"^(a cross b|\d+-\d+)\|", r"|\1|", text)
    return text


SHORT_NAMES = {word[0].lower() + word[1:]: word for word in (
    "HTML B2B SHM VMI ETL WHERE CRM SWOT DFDs MIS JIT MRP TCP GDP CPI ICs OCEAN FEFO EOQ UNESCO MSEs ESDP PPE VAT AWhere DNA AUG HIV PCR FAO ISO CCTV MUx".split())}
SHORT_NAMES["aWhere"] = "aWhere"
SHORT = re.compile(r"\b(" + "|".join(SHORT_NAMES) + r")\b")
SHORT_START = re.compile(r"(^|: |means |because )(bI|uN|iP|pR|aC|fM)(?= [a-z0-9])")
PEOPLE = re.compile(r"\b(maslow|pavlov|piaget|freud|skinner|aristotle|vygotsky|durkheim|ethiopian|weber(?='s|, Rex))\b")
SLIPS = (("consumer consumer goods", "consumer goods"), ("range range", "range"), ("fallacy fallacy", "fallacy"), ("media means means of", "Media are the means of"),
         ("erectus erectus", "erectus"), ("habilis habilis", "habilis"), (". Explanation: ", ". "), (".;", ";"))


def slips(text, set_name):
    """Small letters at the start of names, doubled words and signs, and a full stop where a question should begin."""
    text = SHORT.sub(lambda m: SHORT_NAMES[m[1]], text)
    text = SHORT_START.sub(lambda m: m[1] + m[2].upper(), text)
    if "English" not in set_name:
        text = PEOPLE.sub(lambda m: m[1].title(), text)
    for wrong, right in SLIPS:
        text = text.replace(wrong, right)
    text = re.sub(r"(practice|question|test), \. ", r"\1: ", text)
    text = re.sub(r"(asks|item|out): \. ", r"\1: ", text)
    text = re.sub(r"___ ([.,])(?!\.)", r"___\1", text)
    return re.sub(r"(?<!\.)\.\.$", ".", text)


def explained(text):
    """An explanation does not need the word Explanation in front of it."""
    text = re.sub(r"^Explanation: ", "", text)
    return text[0].upper() + text[1:] if re.match(r"[a-z]{4,} [a-z]", text) else text


def two_sentences(card):
    """Cards that compare two things: a full stop between the two answers."""
    pair = re.match(r"How does .+? differ from (.+?)(?: in .*)?\?$", card[1])
    if pair:
        card[2] = re.sub(r"(?<=[^.;,:]) (?=" + re.escape(pair[1]) + r": )", ". ", card[2])
    return card


def corrected(row, parts):
    for part, new in CORRECTIONS.get(row[0], {}).items():
        row[parts.index(part)] = new
        USED.add(row[0])
    return row


# Padding at the end of options. It says nothing, and it mostly sat on wrong options only, so it gave the answer away.
PADDING = re.compile(r"(?:,? (?:in the context of this problem|in the setting described|in this particular scenario|for the system under discussion"
    r"|for the case presented here|as the term is used here|when applied as stated in the question|under the conditions given"
    r"|as the facts in the question indicate|judged on the facts presented in this item|(?:under the conditions )?(?:as )?stated in the question"
    r"|as applied in the case above|for the organisation in the case|in this exam scenario|in the situation described|under the stated conditions"
    r"|for the people concerned|under the conditions described|as described in the course module|as set out in the freshman module"
    r"|in this chapter of the module|(?:used )?in the Ethiopian freshman geography course module|for most districts and regions concerned"
    r"|in this situation|in this market situation|for the buyers described)|, under normal operating conditions)(\.?)$")
HISTORY_PADDING = re.compile(r", (?:overall|as a rule|by itself|on its own|at the time|as described|over time|as an explanation of what happened|when judged against the evidence available"
    r"|for (?:those people|that era|the people living at that time|the communities described in the notes)"
    r"|as a general statement about the past|under the conditions described in the notes"
    r"|in (?:the context described here|that context|that society|this period|general|practice|the past|the period covered by this unit|that place|this case|those days"
    r"|the circumstances described here|the circumstances of that period))(\.?)$")


def without_padding(options, set_name):
    bare = []
    for option in options:
        while True:
            shorter = PADDING.sub(r"\1", option)
            if set_name == "Grade9History":
                shorter = HISTORY_PADDING.sub(r"\1", shorter)
            if shorter == option or len(shorter) < 2:
                break
            option = shorter
        bare.append(option)
    return bare if len({o.lower() for o in bare}) == 4 else options


USED = set()
QUESTION = ("id", "text", "A", "B", "C", "D", "answer", "why")
CARD = ("id", "front", "back")
LABEL = re.compile(r"^\[[^\]\n]{3,90}\]\s+(?=\S)")
MATRIX = re.compile(r"\[[^\[\]]*;[^\[\]]*\]")


def question(row, set_name, has_labels):
    row = [row[0]] + [clean(t, set_name) for t in row[1:6]] + [row[6]] + [clean(t, set_name) for t in row[7:]]
    if has_labels:
        row[1] = LABEL.sub("", row[1])  # "[Hard]", "[Ch 10]" are the author's own labels
    row[1] = re.sub(r"^(In a class test, )(The|A|An|Which|What|How|If|In|When) ", lambda m: m[1] + m[2].lower() + " ", row[1])
    row[1] = re.sub(r"\[Grade \d+ Unit \d+ \| \w+\] ", "", row[1])
    row = [row[0]] + [slips(tidy(t, set_name), set_name) for t in row[1:6]] + [row[6], explained(slips(tidy(row[7], set_name), set_name))] + row[8:]
    row[2:6] = without_padding(row[2:6], set_name)
    row = corrected(row, QUESTION)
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

CHAPTER = re.compile(r"<!-- chapter (\d+): (.+) -->")
PAGE = re.compile(r"<!-- page (\w+): (.+) -->")


def notes_of(path):
    """[unit, title, text, id] of every page. A course has each chapter once, numbered from 1 without gaps."""
    result, chapters, unit = [], [], ""
    for line in path.read_text().split("\n"):
        if chapter := CHAPTER.fullmatch(line):
            chapters.append(int(chapter[1]))
            unit = f"Unit {chapter[1]}: {chapter[2]}"
        elif page := PAGE.fullmatch(line):
            result.append([unit, page[2], [], page[1]])
        else:
            result[-1][2].append(line)
    assert chapters == list(range(1, len(chapters) + 1)), f"Chapters of {path.name}: {chapters}"
    for note in result:
        text = "\n".join(note[2]).strip().replace("\x0b", "\n")
        if path.stem in LATEX_NOTES:
            text = re.sub(r"\$\$(.+?)\$\$|\$([^$\n]+?)\$", lambda m: plain_maths(m[1] or m[2]), text, flags=re.S)
            text = re.sub(r" ([≈≠±∓·→])(?=\S)", r" \1 ", text).replace("θ≈", "θ ≈ ")
            text = re.sub(r"(?<=[ωτηθ])([=<])", r" \1", text).replace("1/2π√", "(1/2π)√").replace("f_(beat)", "f_beat")
        note[2] = re.sub(r"(?:\s*\n\s*(?:---|•(?: —)?|âž¢|➢))+\s*$", "", text)
        assert note[2], f"Empty page {note[3]}"
    return result


def main():
    OUT.mkdir(parents=True, exist_ok=True)
    for old in OUT.glob("*.json"):
        old.unlink()
    index, ids, note_ids = {}, set(), set()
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
        cards = [corrected(two_sentences([r[0]] + [slips(tidy(clean(t, name), name), name) for t in r[1:3]] + r[3:]), CARD) for r in cards]
        cards = [[r[0], r[1].replace("`", ""), r[2].replace("`", ""), r[4]] for r in cards]
        grade = re.match(r"Grade(\d+)", name)
        level = f"Grade {grade[1]}" if grade else "EUEE" if name.startswith("Euee") else "Freshman" if name.startswith("Freshman") else "General"
        cards_level = raw_level.pop()
        notes = notes_of(CHAPTERS / f"{name}.md")
        assert not note_ids & {n[3] for n in notes}, f"Repeated note ids in {name}"
        note_ids |= {n[3] for n in notes}
        new = [r[0] for r in questions + cards]
        assert len(set(new)) == len(new) and not ids & set(new), f"Repeated ids in {name}"
        ids |= set(new)
        content = {"level": level, "cardLevel": cards_level, "questions": questions, "cards": cards, "notes": notes}
        (OUT / f"{name}.json").write_text(json.dumps(content, ensure_ascii=False, separators=(",", ":")))
        index.setdefault(subject, []).append(name)
        if grade and subject in SHARED:
            index.setdefault(SHARED[subject], []).append(name)
        print(f"{name}: {len(questions)} questions, {len(cards)} cards, {len(notes)} notes")
    assert USED == set(CORRECTIONS), f"Corrections for nothing: {set(CORRECTIONS) - USED}"
    (OUT / "index.json").write_text(json.dumps(index, indent=1, sort_keys=True))


if __name__ == "__main__":
    main()
