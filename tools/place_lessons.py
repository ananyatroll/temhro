"""Puts every question and flashcard into the chapter of the notes it belongs to. Run it after repair_lessons.py.

The packs named their chapters differently in notes, questions and cards, and the app goes by the number of the
chapter, so "Grade 12 Unit 1" stood together with "Grade 11 Unit 1". Only the chapter of a row is changed.
"""
import collections
import json
import math
import re
import sys
from pathlib import Path

OUT = Path(__file__).resolve().parent.parent / "app/src/main/assets/lessons"
MIXED = "Mixed practice"
NUMBER = re.compile(r"(?:Unit|Chapter) (\d+)", re.I)
VERBAL = "Verbal|Vocabulary|Analogy|Grammar|Classification|Word Sub|Sentence Comp|Language Usage|Reading"
GRAMMAR = range(4, 18)
# Sets whose chapters share few words, so a smaller lead is enough: 97 to 99 of 100 known questions come out right
SURE = ("Course", "Remedial", "Freshman")

# Names that do not say which chapter they mean: (set, start of the name) to the chapters that can be meant
BY_HAND = {
    "EueeSocialHistory": [(f"Grade 11 Unit {n}$", [n]) for n in range(1, 10)] + [(f"Grade 12 Unit {n}$", [n + 9]) for n in range(1, 10)],
    "EueeSocialEconomics": [(rf"{n}\. ", [n]) for n in range(1, 16)],
    "EueeNaturalMathematics": [
        ("Calculus", [2, 3, 4]), ("Sequences", [1]), ("Algebra|Geometry", [18]), ("Exp and Log", [15]), ("Business", [7]),
        ("Complex|Logic", [17]), ("Coordinate", [16]), ("Functions", [8]), ("Rational", [9]), ("Matrices", [10]),
        ("Vectors", [11]), ("Transformations", [12]), ("Probability", [13]), ("Trigonometry", [14]), ("Statistics", [5]),
    ],
    "EueeNaturalEnglish": [
        ("Grammar: conditionals", [7]), ("Grammar: passive", [8]), ("Grammar: reported", [9]), ("Grammar: tenses", [5]),
        ("Grammar: prepositions", [12]), ("Grammar: relative", [10]), ("Grammar: articles", [11]), ("Grammar", GRAMMAR),
        ("Vocabulary|Synonyms", [3]), ("Phrasal|Idioms", [13]), ("Letter|Paragraph", [19]), ("Punctuation|Spelling", [20]),
        ("Dialogues", [18]), ("Reading comprehension", [2]), ("Reading, writing", [2, 18, 19]),
    ],
    "EueeNaturalAptitude": [("Exam Strategy", [5]), (VERBAL, [2]), ("Analytical|Logic", [3]), ("Quantitative|Data", [4])],
    "EueeSocialAptitude": [("Exam Strategy", [5]), (VERBAL, [2]), ("Analytical|Logic", [3]), ("Quantitative|Data", [4])],
    "AauUatVerbal": [("Vocabulary", [1]), ("Grammar", [4]), ("Analogies and", [2, 7]), ("Sentence Comp", [3])],
    "FreshmanNaturalMathematics": [("Logic and Sets", [1])],
    "FreshmanNaturalEnglish1": [("Unit 8: Module Skills", [1, 2, 3, 4, 5, 11])],
    "FreshmanNaturalEnglish2": [("Unit 8: Conditionals, Tenses", [8, 9])],
}
# The computing packs gave every course the same sums. What a sum is about, the courses it fits, and the course that takes it from the others.
SUMS = [
    (r'^s = "|Trace the code: total|reference-semantics|inner body execute|operator precedence|truncating integer|^What is \(\d+ \+|^Let A=',
     "prog oop", "prog"),
    (r"^What is \d+ (?:<<|>>|[&|^]) \d+", "prog coa sec oop net", "prog"),
    (r"^(?:s\(n\)|Trace fact|Naive recursion|pow2\(|Recursion depth)", "prog oop dsa algo", "prog"),
    (r"postfix expression", "prog dsa algo compiler oop", "dsa"),
    (r"^A queue undergoes", "prog dsa algo os oop", "dsa"),
    (r"^Class \w+ defines", "oop prog", "oop"),
    (r"^Undirected (?:weighted )?graph|knapsack|^Coin denom|longest common subseq|^Solve T\(n\)|exactly n log2|recursive algorithm splits|"
     r"which grows fastest|(?:Insertion|Selection) sort on|bubble sort pass|^Binary search for|max-heap|binary search tree|lookup-heavy|Sorting 10 million",
     "dsa algo", "dsa"),
    (r"^A hash table of size", "dsa algo db adb", "dsa"),
    (r"^Disk head|^Page size|^Single resource type|^TLB|^Round robin|reference string", "os", "os"),
    (r"two's complement|^Direct-mapped cache|parallelisable|billion instructions", "coa os", "os"),
    (r"^CSS selector|^An API returns|^A CDN caches", "web", "web"),
]
FITS_TOO = {("ai", "^Undirected"), ("net", "^Undirected"), ("coa", "^Page size|^TLB"), ("coa", "^Let A=")}
STOP = set("the and that with for are was this which from not have has its into when what who how why their they them than then each such "
           "one two can may will would should must does did been being also more most only very some any all between because about these those "
           "correct answer following statement best option true false unit chapter grade".split())


def words(text):
    return [w[:-1] if len(w) > 4 and w.endswith("s") else w for w in re.findall(r"[^\W\d_]{3,}", text.lower()) if w not in STOP]


def subject(name):
    """What a chapter is about, without its number: "Section 3: Vocabulary" and "Unit 3: Vocabulary" are alike."""
    name = re.sub(r"^\s*(?:(?:Unit|Chapter|Section|Part)\s+\d+|\d+\.)\s*[:.\-–—]*\s*", "", name, flags=re.I)
    grades = re.findall(r"Grade (\d+)", name)
    name = re.sub(r"Grade \d+( Units? [\d and]+)?|[(;]", " ", name)
    return {w[:6] for w in words(name)} | {"g" + g for g in grades}


class Chapters:
    """Tells from its words in which chapter of the notes a question or card belongs."""

    def __init__(self, notes):
        self.names = list(dict.fromkeys(n[0] for n in notes))
        self.counts = {u: collections.Counter() for u in self.names}
        for unit, title, text, _ in notes:
            self.counts[unit].update(words(text))
            for _ in range(3):
                self.counts[unit].update(words(title + " " + unit))
        found = collections.Counter(w for c in self.counts.values() for w in c)
        self.rare = {w: math.log((len(self.names) + 0.5) / n) for w, n in found.items()}
        self.titles = [(words(t), u) for u, t, _, _ in notes if words(t)]

    def best(self, text, among=None):
        """The likeliest chapter and how far it is ahead of the second."""
        said = collections.Counter(words(text))
        has = set(said)
        points = {}
        for unit in among or self.names:
            c = self.counts[unit]
            points[unit] = sum(self.rare[w] * (1 + math.log(c[w])) / (1 + math.log(1 + sum(c.values()) / 400)) for w in has if c[w])
        for title, unit in self.titles:
            if unit in points and len(title) > 0 and has.issuperset(title):
                points[unit] += 1.5 * sum(self.rare.get(w, 0) for w in title)
        order = sorted(points, key=points.get, reverse=True)
        lead = points[order[0]] - (points[order[1]] if len(order) > 1 else 0)
        return order[0], lead, lead / (points[order[0]] or 1)


def candidates(name, unit, chapters):
    """The chapters the name of a question's chapter can mean, or None when it says nothing."""
    if unit in chapters:
        return [unit]
    numbered = {int(NUMBER.match(c)[1]): c for c in chapters if NUMBER.match(c)}
    for start, numbers in BY_HAND.get(name, []):
        if re.match(start, unit):
            return [numbered[n] for n in numbers if n in numbered]
    mine = subject(unit)
    if not mine or unit in (MIXED, "Formula Cards"):
        return None
    alike = {c: len(mine & subject(c)) / len(mine | subject(c)) for c in chapters}
    best = max(chapters, key=alike.get)
    same_number = numbered.get(int((re.match(r"\D{0,10}(\d+)", unit) or [0, 0])[1]))
    if same_number and alike[same_number] >= 0.3:
        return [same_number]
    if alike[best] >= 0.4:
        return [best]
    return None


def text_of(row):
    return " ".join([row[1], row[2 + "ABCD".index(row[6])], row[7]]) if len(row) == 9 else row[1] + " " + row[2]


def place(name, data, say=None):
    chapters = list(dict.fromkeys(n[0] for n in data["notes"]))
    if len(chapters) < 2:
        return 0
    by_words = Chapters(data["notes"])
    moved = 0
    known = {}
    for rows, at in ((data["questions"], 8), (data["cards"], 3)):
        for row in rows:
            unit = row[at]
            if unit in chapters:
                continue
            if unit not in known:
                known[unit] = candidates(name, unit, chapters)
                if say:
                    say(name, unit, known[unit])
            among = known[unit]
            if among and len(among) == 1:
                new = among[0]
            else:
                new, lead, share = by_words.best(text_of(row), among)
                sure = lead >= 2 and share >= 0.25 if name.startswith(SURE) else lead >= 5 and share >= 0.35
                if not among and not sure:
                    new = MIXED
            if new != unit:
                row[at] = new
                moved += 1
    return moved


def true_units(name, data):
    """Four Grade 12 packs came in with everything after the short first part in the last unit. They run through the units in even blocks."""
    low = "g12_" + name[7:].lower()
    chapters = list(dict.fromkeys(n[0] for n in data["notes"]))
    moved = 0
    for rows, at, kind, whole in ((data["questions"], 8, "q", 750), (data["cards"], 3, "card", 500)):
        first = 15 * len(chapters) + 1
        size, more = divmod(whole - first + 1, len(chapters))
        blocks = [c for i, c in enumerate(chapters) for _ in range(size + (i < more))]
        place_in_pack = 0
        for row in rows:
            number = re.fullmatch(rf"{low}_{kind}_(\d+)", row[0])
            if number:
                place_in_pack = int(number[1])
            elif kind == "card":  # the cards made later stand among the others and have their own unit
                continue
            if place_in_pack >= first and row[at] == chapters[-1] != blocks[place_in_pack - first]:
                row[at] = blocks[place_in_pack - first]
                moved += 1
    return moved


def right_course(sets):
    """Moves the sums of another course to that course. One it has already, with other numbers, 30 times is left out."""
    moved = left_out = 0
    courses = {}
    for name in sets:
        m = re.fullmatch(r"Course_(cs|se)_y\d_s\d_(\w+)", name)
        if m:
            courses[m[1], m[2]] = name
    for (dept, topic), name in courses.items():
        for kind in ("questions", "cards"):
            stay = []
            for row in sets[name][kind]:
                rule = next((r for r in SUMS if re.search(r[0], row[1])), None)
                fits = not rule or topic in rule[1].split() or any(topic == t and re.search(p, row[1]) for t, p in FITS_TOO)
                if fits or (dept, rule[2]) not in courses:
                    stay.append(row)
                    continue
                home = sets[courses[dept, rule[2]]][kind]
                frame = lambda text: re.sub(r"\W*(?:\d[\d.,]*|True|False|\[[^]]*\]|\"[^\"]*\"|'[^']*')\W*", " # ", text)[:60]
                if any(r[1] == row[1] for r in home) or sum(frame(r[1]) == frame(row[1]) for r in home) >= 30:
                    left_out += 1
                else:
                    row[-1] = MIXED
                    home.append(row)
                    moved += 1
            sets[name][kind] = stay
    return moved, left_out


def sound_cards(cards):
    """Cards whose front named the answer, and code answers that had been given a capital letter."""
    changed = 0
    for card in list(cards):
        front, back = card[1], card[2]
        if front.startswith('s = "'):
            card[2] = back[0].lower() + back[1:]
        card[1] = card[1].replace("____₎", "____)")
        name = back.rstrip(".").lower()
        asks = re.match(r"(Which term (?:is worked out with|means:?)) (.*)", front)
        if asks and len(name) > 3 and name != "which" and re.search(rf"\b{re.escape(name)}\b", asks[2].lower()):
            if asks[2].lower().startswith(name + " = ") and name not in asks[2][len(name):].lower():
                card[1] = f"{asks[1]} {asks[2][len(name) + 3:]}"
            elif name != "term":
                cards.remove(card)
                changed += 1
                continue
        changed += card[1:3] != [front, back]
    return changed


def main():
    sets = {p.stem: json.loads(p.read_text(encoding="utf-8")) for p in sorted(OUT.glob("*.json")) if p.stem != "index"}
    before = {name: json.dumps(data) for name, data in sets.items()}
    units = sum(true_units(name, sets[name]) for name in ("Grade12Math", "Grade12Chemistry", "Grade12Economics", "Grade12History"))
    moved, left_out = right_course(sets)
    chapters = sum(place(name, data) for name, data in sets.items())
    cards = sum(sound_cards(data["cards"]) for data in sets.values())
    for name, data in sets.items():
        if json.dumps(data) != before[name]:
            (OUT / f"{name}.json").write_text(json.dumps(data, ensure_ascii=False, separators=(",", ":")), encoding="utf-8")
    print(f"{units} to their true unit, {moved} to another course, {left_out} left out there, {chapters} into the chapter of the notes, {cards} cards put right")


if __name__ == "__main__":
    main()
