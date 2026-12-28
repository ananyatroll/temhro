#!/usr/bin/env python3
"""Tidies the text of the notes: signs that were read in the wrong letters, torn lines, double spaces, and the misspelled
words of tools/fixes/spelling.tsv. Questions and cards stay as they are, because many ask which spelling is wrong.

    python3 tools/tidy_notes.py

Run it last, after place_lessons.py. The books were taken from PDF files, so a sentence often stops where the paper ended and
goes on after an empty line. The signs come from the table of the reader (TamheroMarkdownView.kt), so both always agree.
"""
import json
import re
from pathlib import Path

ROOT = Path(__file__).resolve().parent.parent
OUT = ROOT / "app/src/main/assets/lessons"
READER = (ROOT / "app/src/main/java/com/example/ui/tools/ui/TamheroMarkdownView.kt").read_text(encoding="utf-8")

unescape = lambda s: re.sub(r"\\u([0-9A-Fa-f]{4})", lambda m: chr(int(m[1], 16)), s)
CP1252 = unescape(re.search(r'CP1252_LETTERS = "([^"]+)"', READER)[1])
sign = lambda s: "• " if s == "BULLET" else unescape(s.strip('"'))
SYMBOLS = {0xF000 + int(a, 16): sign(b) for a, b in re.findall(r'0x([0-9A-F]{2}) to (BULLET|"[^"]*")', READER)}
SYMBOLS |= {int(a, 16): sign(b) for a, b in re.findall(r"'\\u([0-9A-F]{4})' to (BULLET|\"[^\"]*\")", READER)}
SYMBOLS[0xE371] = "• "
TAIL = "[\x80-\xbf" + re.escape("".join(c for c in CP1252 if ord(c) > 0xFF)) + "]"
BROKEN = re.compile(f"[\xc2-\xdf]{TAIL}|[\xe0-\xef]{TAIL}{{2}}|[\xf0-\xf4]{TAIL}{{3}}")
POINT = re.compile(r"(?:[•❖➢✓❑●▪–—*-]|\(?\d+[.)]|\(?[a-z][.)] |\(?[ivx]+[.)] )")
SPELLING = dict(l.split("\t") for l in (ROOT / "tools/fixes/spelling.tsv").read_text(encoding="utf-8").splitlines())
WRONG = re.compile(r"(?<!\w)(?:" + "|".join(map(re.escape, sorted(SPELLING, key=len, reverse=True))) + r")(?!\w)")
# Code and formulas mean something by their lines
KEEP_LINES = ("Programming", "Mathematics", "Physics", "Chemistry")


def letters(name, text):
    def back(m):
        try:
            return bytes(0x80 + CP1252.index(c) if c in CP1252 else ord(c) for c in m[0]).decode("utf-8")
        except (UnicodeDecodeError, ValueError):
            return m[0]

    text = re.sub("[\uf8eb-\uf8f8]", "", BROKEN.sub(back, text))
    text = re.sub("[\ue000-\uf8ff]", lambda m: SYMBOLS.get(ord(m[0]), m[0]), text)
    # Letters the PDF only knew by number: prime, symmetric difference, sum. The others are pieces of tall brackets
    text = text.replace("=(cid:54)", "≠").replace("\xad", "").replace("\uf042", "• ").replace("\uf0e8", "→")
    if "Mathematics" not in name:
        text = re.sub(r"(?m)^[ \t]*\(cid:0\)[ \t]*", "• ", text)
    text = re.sub(r"\(cid:(\d+)\)", lambda m: {"48": "′", "52": "Δ", "80": "∑", "88": "∑"}.get(m[1], ""), text)
    # A section title that was printed four times on top of itself, for a bold look
    text = re.sub(r"(?m)^.*SSSeeeccctttiiiooonnn.*\n?", "", text)
    return re.sub(r"(?m)^([ \t]*)[•❖➢✓❑●▪][ \t]*", r"\1• ", text)


def prose_whole(text):
    """Chemistry: only plain sentences are joined, never the lines of a formula."""
    plain = lambda s: len(re.findall(r"\b[A-Za-z][a-z]{2,}\b", s)) >= 0.6 * len(s.split()) and "|" not in s and not re.search(r"[→=⇌]|\(aq|\(s\)|\(g\)", s)
    lines = text.split("\n")
    result = lines[:1]
    for line in lines[1:]:
        s, before = line.strip(), result[-1].strip()
        if s and before and s[0].islower() and not POINT.match(s) and plain(s) and plain(before) and len(before) > 28 and before[-1] not in ".:;?!" and before[0] != "#":
            result[-1] += " " + s
        else:
            result.append(line)
    return "\n".join(result)


def lines_whole(text, least=35):
    result, gap, code = [], False, False
    for line in text.split("\n"):
        code ^= line.strip().startswith("```")
        if not code and not line.strip().startswith("|"):
            line = re.sub(r"(?<=\S)[ \t]{2,}", " ", line).rstrip()
        text = line.strip()
        if not text:
            gap = bool(result)
            continue
        before = result[-1].strip() if result else ""
        goes_on = (
            not code and before and text[0].islower() and not POINT.match(text) and before[0] not in "#|`"
            and (len(before) > least and (before[-1].isalpha() or before[-1] in ",;–—’”\"')-" or before[-1].isdigit() and "=" not in before)
                or re.fullmatch(r"• [A-Za-z/]+,?", before))
        )
        if goes_on:
            result[-1] += ("" if re.search(r"[a-z]-$", before) and not re.match(r"(?:that|and|or|the|is|it) ", text) else " ") + text
        else:
            result += [""] * gap + [line]
        gap = False
    return "\n".join(result)


def tidy(name, text):
    text = letters(name, text)
    return text if any(k in name for k in KEEP_LINES) else lines_whole(text)


# Slides whose columns or formulas were mixed up were written again by hand, one file for a page; small ones are only edited
PAGES = {p.stem: p.read_text(encoding="utf-8").strip() for p in (ROOT / "tools/fixes/pages").glob("*.md")}
PAGE_EDITS = json.loads((ROOT / "tools/fixes/page_edits.json").read_text(encoding="utf-8"))
# What the slides printed on every page
SLIDE_LINE = re.compile(r"(?i)#*\s*(?:con['’]?t[’']?d?\b[ .…]*|entrepreneurship ch- ?\d+|introduction to psychology lecture notes \d+|p ?\d+|content\.\.\.|notes:|#+)")
SLIDE_TITLES = {
    "Matrix, Determinant and Systems of linear equations", "Function", "Balancing Chemical Equations", "Matrix algebra(operations)",
    "Real Valued functions and their properties", "Equations and Inequalities:Linear and Quadratic", "Logical connectives",
    "Systems of Linear Equations", "Review of relations and functions", "Argument and Validity", "Definitions and Examples",
    "Quantifiers", "Determinant and its Properties", "Entrepreneurship", "Oxidation-Reduction Reaction",
}
RULE = re.compile(r"\|[ :|-]+\|")


def torn_table(rows):
    """A sentence that was cut into the cells of a table goes back to a line."""
    # The PDF reader draws its lines as wide as the cells; the tables that a person wrote have ---
    if any(re.fullmatch(r"(?:\| ?:?-{3}:? ?)+\|", r.strip()) for r in rows):
        return rows
    cells = [[c.strip() for c in r.strip().strip("|").split("|")] for r in rows if not RULE.fullmatch(r.strip())]
    first = [c for c in cells[0] if c] if cells else []
    later = [c for r in cells for c in r[1:] if c]
    if len(first) < 2 or sum(c[0].islower() or c[0] in "=≠,." for c in later) < 0.5 * len(later) or first[1:2] == ["Meaning"]:
        return rows
    # The bar of a set was taken for the edge of a cell
    return [re.sub(r"\{ ?(\w) (?=[\w(¬])", r"{\1 | ", " ".join(c for c in r if c)) for r in cells]


def with_edges(text):
    """The reader draws a table only when its lines begin with a bar."""
    lines, inside = text.split("\n"), False
    for i, line in enumerate(lines):
        if re.fullmatch(r"\s*:?-{3,}:?(?: *\| *:?-{3,}:?)+\s*", line) and i and "|" in lines[i - 1]:
            lines[i - 1], inside = f"| {lines[i - 1].strip()} |", True
        elif not (inside and "|" in line):
            inside = False
        if inside:
            lines[i] = f"| {line.strip()} |"
    return "\n".join(lines)


def slides(name, text):
    code = "Programming" in name
    text = text if code else with_edges(text)
    lines, table, seen = [], [], set()
    for line in text.split("\n") + [""]:
        s = line.strip()
        if s.startswith("|") and not code:
            table.append(line)
            continue
        lines += torn_table(table) if table else []
        table = []
        if SLIDE_LINE.fullmatch(s) and s or s in SLIDE_TITLES and s in seen:
            lines.append("")
            continue
        seen.add(s)
        if lines and s and len(s) > 5 and s == lines[-1].strip() and not code:
            continue
        lines.append(line)
    text = "\n".join(lines)
    if code:
        return re.sub(r"\n{3,}", "\n\n", text).strip()
    # A bullet alone on its line belongs to the line before when a sentence goes on after it, or else to the line after
    text = re.sub(r"(?m)^(?![•#|➢]|\d)(?=.{40})(.+)\n[•▪][ \t]*\n(?=[a-z])", r"• \1 ", text)
    text = re.sub(r"(?m)^[•▪][ \t]*\n+(?=[^\s•▪#|\d➢])", "• ", text)
    text = re.sub(r"(?m)^[•▪][ \t]*$\n?|[ \t]*[▪](?=\n)", "", text)
    text = re.sub(r"(?m)^• [—–-] ", "• ", text)
    text = re.sub(r"(?m)^(?:• )?➢ ?", "• ", text)
    if "Biology" in name:
        # The page mark of the slides
        text = re.sub(r"(?m)^c$\n?|(?<=[a-z]) c$", "", text)
        # A bullet that stands in the middle of its sentence
        text = re.sub(r"(?m)^(?!•)(.{14,}[a-z])\n• (?=[a-z].{45})", r"• \1 ", text)
    text = re.sub(r"(?m)^\.$\n?", "", text)
    if "Mathematics" not in name:
        text = re.sub(r"(?m)(?<=[A-Za-z)]) +([,.])(?=\s|$)(?! ?\.)", r"\1", text)
        text = re.sub(r"(?<=[A-Za-z]) +,(?=[A-Za-z])", ", ", text)
        text = re.sub(r"(?<=[a-z]{4})\.(?=[A-Z][a-z]+ [a-z])", ". ", text)
        text = re.sub(r"(?<=[a-z]{4}),(?=[A-Za-z]{4})", ", ", text)
    text = re.sub(r"(?m)^(?!\|)(.*\S)$", lambda m: re.sub(r"(?<=\S)[ \t]{2,}", " ", m[0]), text)
    return re.sub(r"\n{3,}", "\n\n", text).strip()


# The last page of these sets also got the whole textbook, with its sentences mixed up and its page numbers
RAW_BOOK = {
    "Grade11IT_n6": "**Number Systems**", "Grade12IT_n6": "**Number Systems**",
    "Grade11Agriculture_n16": "**Crop Production Calculations**", "Grade12Agriculture_n17": "**Crop Production Calculations**",
    "Grade12Aptitude_n1": "**How to use this file**",
}


def whole_pages(notes):
    for row in notes:
        if row[3] in RAW_BOOK:
            row[2] = row[2].split(RAW_BOOK[row[3]])[0].rstrip()
    first = notes[0]
    if first[3] == "Grade12Aptitude_n1" and len(notes) == 1:
        text = first[2].replace("Words in this file's flashcards", "The words on the flashcards")
        parts = re.split(r"\*\*Part (\d): ([^*]+)\*\*\n+", text)[1:]
        notes[:] = [[f"Unit {n}: {title}", title, body.strip(), f"Grade12Aptitude_n{n}"] for n, title, body in zip(*[iter(parts)] * 3)]


def main():
    changed = 0
    for path in sorted(OUT.glob("*.json")):
        if path.stem == "index":
            continue
        data = json.loads(path.read_text(encoding="utf-8"))
        before = [list(r) for r in data["notes"]]
        whole_pages(data["notes"])
        for row in data["notes"]:
            if row[3] in PAGES:
                row[2] = PAGES.pop(row[3])
                continue
            row[1], text = letters(path.stem, row[1]), letters(path.stem, row[2])
            row[2] = tidy(path.stem, row[2]) if path.stem.startswith("Freshman") else text
            if re.sub(r"\s", "", row[2]) != re.sub(r"\s", "", text):
                raise SystemExit(f"{row[3]} lost words")
            if not path.stem.startswith("Course_"):
                row[1], row[2] = (WRONG.sub(lambda m: SPELLING[m[0]], x) for x in row[1:3])
            if path.stem.startswith("Freshman"):
                row[2] = slides(path.stem, row[2])
                if "Chemistry" in path.stem:
                    row[2] = prose_whole(row[2])
                if not any(k in path.stem for k in KEEP_LINES):
                    row[2] = lines_whole(row[2], 15 if "Biology" in path.stem else 35)
                for page, old, new in PAGE_EDITS:
                    if row[3].endswith(page):
                        row[2] = re.sub(old, lambda m: new, row[2])
        count = sum(a != b for a, b in zip(before, data["notes"])) + len(data["notes"]) - len(before)
        if count:
            path.write_text(json.dumps(data, ensure_ascii=False, separators=(",", ":")), encoding="utf-8")
        changed += count
    if PAGES:
        raise SystemExit(f"No such page: {', '.join(PAGES)}")
    print(f"{changed} notes tidied")


if __name__ == "__main__":
    main()
