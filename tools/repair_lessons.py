#!/usr/bin/env python3
"""Puts clear meanings into the imported lessons and replaces the questions that give themselves away.

    python3 tools/repair_lessons.py [report.json]

Run it once, right after import_courses.py. tools/topics.json holds the topics whose wording was broken in the course packs:
set -> [id of the page or null, id of the page before a new one, old name, name, meaning, example, common mistake].
A question or card is replaced when it holds broken wording, or when most of its wrong options are phrases that are never right in
the course ("the records are irrelevant"). The new ones ask for the same topics, and their wrong options come from other topics of the course.
"""
import json
import random
import re
import sys
from collections import Counter
from concurrent.futures import ProcessPoolExecutor
from pathlib import Path

ROOT = Path(__file__).resolve().parent.parent
OUT = ROOT / "app/src/main/assets/lessons"
TOPICS = json.loads((ROOT / "tools/topics.json").read_text())
# Names that mean nearly the same: one is never a wrong answer for the other
SAME = [set(group) for group in json.loads((ROOT / "tools/same_topics.json").read_text())]
PLAN = json.loads((ROOT / "tools/courses.json").read_text())
# In these departments nearly every meaning was broken, so every question that is not a sum is made anew
WHOLE = re.compile(r"Course_(?:cs|se|mgmt|padm|is|econ|psir|mkt)_")
WORKED_OUT = "worked out with "


def norm(text):
    return re.sub(r"[^\w]+", " ", text.lower()).strip()


def words(text):
    return set(re.findall(r"[a-z]{4,}", text.lower()))


# The course packs list some topics twice, the second time with one of these behind the name
SECOND_NAME = {"supplement", "operations", "strategy", "strategic", "finance", "financial", "project", "statistics", "statistical", "research", "design", "management", "marketing", "leadership",
    "change", "venture", "method", "methods", "analysis", "organisation", "organisational", "behaviour", "international", "entry", "database", "system", "urban", "local", "policy", "public"}


def starts(text):
    """The beginnings of the words: an example must not name its topic, nor "leaking" for "Leak"."""
    return {w[:4] for w in re.findall(r"\w{3,}", text.lower())} - {"with", "from", "that", "this", "the", "and", "for"}


def big(text):
    return text[0].upper() + text[1:] if re.match(r"[a-z]+(?![\w(\[=/^_])", text) and not re.match(r"[a-z] ?=", text) else text


def end(text):
    return text if text.endswith((".", "?", "!")) else text + "."


PARTS = {"tenths": 10, "hundredths": 100}


def plain_numbers(text):
    """The engineering sums say "32 mm in tenths" where they work with 3.2 mm."""
    if "tenths" not in text and "hundredths" not in text:
        return text
    text = re.sub(r"([|/]L[|/]) gain in hundredths|(\(2 mu0\)) B in tenths of tesla|(lower deviation), in hundredths", lambda m: m[1] or m[2] or m[3], text, flags=re.I)
    text = re.sub(r"\b(\d[\d,]*(?:\.\d+)?) ((?:[A-Za-z]+ ){1,3})in (tenths|hundredths)\b", lambda m: f"{float(m[1].replace(',', '')) / PARTS[m[3]]:.6g} {m[2].strip()}", text)
    return re.sub(r"\bX ((?:[A-Za-z]+ ){1,3})in (tenths|hundredths)\b", lambda m: f"X {m[2]} of a {m[1].strip()}", text)


class Topic:
    def __init__(self, name, meaning, example, mistake, unit, old_name=""):
        self.base = words(old_name or name) - SECOND_NAME
        self.name, self.meaning, self.example, self.mistake, self.unit = name, meaning, example, mistake, unit
        self.words = words(meaning)

    def says(self, other=None):
        meaning = (other or self).meaning
        return f"{self.name} is {meaning}" if meaning.startswith(WORKED_OUT) else f"{self.name} means {meaning}"

    def like(self, other):
        """Too close to stand beside each other in one question."""
        if any(self.name in group and other.name in group for group in SAME):
            return True
        a, b = norm(self.name), norm(other.name)
        if self.base and other.base and (self.base <= other.base or other.base <= self.base):
            return True
        small = min(len(self.words), len(other.words)) or 1
        return a in b or b in a or len(self.words & other.words) >= .5 * small or norm(self.meaning) == norm(other.meaning) \
            or len(words(self.name) & (other.words | words(other.name))) >= max(1, len(words(self.name))) and bool(words(self.name))


class Repair:
    def __init__(self, name):
        self.name = name
        self.data = json.loads((OUT / f"{name}.json").read_text())
        self.random = random.Random(name)
        self.count = Counter()

    def run(self):
        for rows, places in ((self.data["questions"], range(1, 8)), (self.data["cards"], (1, 2)), (self.data["notes"], (2,))):
            for row in rows:
                for i in places:
                    plain = plain_numbers(row[i])
                    self.count["plain numbers"] += plain != row[i]
                    row[i] = plain
        self.notes()
        if len(self.topics) >= 20:
            self.questions()
            self.cards()
        (OUT / f"{self.name}.json").write_text(json.dumps(self.data, ensure_ascii=False, separators=(",", ":")))
        return self.name, dict(self.count), len(self.data["questions"]), len(self.data["cards"]), len(self.data["notes"])

    # --- Notes ---

    def notes(self):
        fixed = TOPICS.get(self.name, [])
        by_page = {f[0]: f for f in fixed if f[0]}
        pages = []
        for page in self.data["notes"]:
            pages.append(page)
            for f in fixed:
                if not f[0] and f[1] == page[3]:
                    pages.append([page[0], f[2], f"- **{f[2]}**: .", f"{page[3]}{chr(97 + sum(p[3].startswith(page[3]) and p[3][len(page[3]):].isalpha() for p in pages))}"])
                    by_page[pages[-1][3]] = f
        self.topics, self.broken, self.by_old = [], set(), {}
        parsed = []
        for page in pages:
            head = re.match(r"- \*\*(.+?)\*\*: (.*)", page[2])
            if not head:
                continue
            line = lambda label: (re.search(rf"\n- \*\*{label}:\*\* (.+)", page[2]) or ["", ""])[1].rstrip(".")
            f = by_page.get(page[3])
            old = head[2].rstrip(".")
            if f:
                topic = Topic(f[3], f[4], f[5], f[6], page[0], f[2])
                for text in (old, line("Example"), line("Common mistake")):
                    if len(text.split()) >= 3 and norm(text) not in map(norm, (f[4], f[5], f[6])):
                        self.broken.add(norm(text))
                self.count["topics written anew"] += 1
            else:
                topic = Topic(head[1], old, line("Example"), line("Common mistake"), page[0])
            topic.page = page
            self.topics.append(topic)
            self.by_old[norm(head[1])] = topic
            parsed.append((page, topic, bool(f)))
        first, twice = {}, set()
        for topic in self.topics:
            if first.setdefault(norm(topic.name), topic) is not topic:
                twice.add(topic.page[3])
                self.by_old = {k: first[norm(topic.name)] if t is topic else t for k, t in self.by_old.items()}
        self.count["pages that stood twice"] = len(twice)
        self.topics = [t for t in self.topics if t.page[3] not in twice]
        parsed = [p for p in parsed if p[0][3] not in twice]
        pages = [p for p in pages if p[3] not in twice]
        renamed = {t.page[1]: t.name for t in self.topics if t.page[1] != t.name}
        for page, topic, was_fixed in parsed:
            rest = page[2].split("\n", 1)[1] if "\n" in page[2] else ""
            lines = [f"- **{topic.name}**: {topic.meaning}."]
            use = re.search(r"- \*\*Used to:\*\* .+", rest)
            if use and not was_fixed:
                lines.append(use[0])
            if topic.example:
                lines.append(f"- **Example:** {end(big(topic.example))}")
            if topic.mistake:
                lines.append(f"- **Common mistake:** {end(topic.mistake)}")
            near = [self.by_old.get(norm(n)) for n in re.findall(r"- \*\*Do not confuse with (.+?)\*\*:", rest)]
            for other in [n for n in near if n and n is not topic] or ([] if use or near else self.others(topic, 2, lambda t: t.meaning)):
                lines.append(f"- **Do not confuse with {other.name}**: {other.meaning}.")
            example = re.search(r"\n*(\*\*Worked example\*\*.*)", rest, re.S)
            page[1] = topic.name
            page[2] = "\n".join(lines) + (f"\n\n{example[1]}" if example else "")
        units = {}
        for page in pages:  # a chapter is called after its first and last topic
            m = re.match(r"(Unit \d+: )(.+) to (.+)$", page[0])
            if m:
                units[page[0]] = f"{m[1]}{renamed.get(m[2], m[2])} to {renamed.get(m[3], m[3])}"
        for rows, at in ((pages, 0), (self.data["questions"], 8), (self.data["cards"], 3)):
            for row in rows:
                row[at] = units.get(row[at], row[at])
        for topic in self.topics:
            topic.unit = topic.page[0]
        self.data["notes"] = pages

    # --- Questions ---

    def others(self, topic, count, part):
        """Other topics for the wrong options, first of the same chapter, whose [part] is there and different."""
        found, used = [], {norm(part(topic))}
        pool = [t for t in self.topics if t is not topic and part(t)]
        self.random.shuffle(pool)
        pool.sort(key=lambda t: t.unit != topic.unit)
        for other in pool:
            key = norm(part(other))
            if key in used or topic.like(other) or any(other.like(f) for f in found):
                continue
            used.add(key)
            found.append(other)
            if len(found) == count:
                return found
        return []

    def new_questions(self):
        """Every kind of question for every topic, one kind after the other, so all topics get their turn."""
        name, meaning, example = (lambda t: t.name), (lambda t: t.meaning), (lambda t: t.example)
        formula = lambda t: t.meaning.startswith(WORKED_OUT)

        def which_term(t):
            o = self.others(t, 3, name)
            return o and (f"Which term is {t.meaning}?" if formula(t) else f"Which term means: {t.meaning}?", t.name, [x.name for x in o], end(t.says()))

        def what_means(t):
            o = self.others(t, 3, meaning)
            return o and (f"How is {t.name} worked out?" if formula(t) else f"What does {t.name} mean?", big(t.meaning), [big(x.meaning) for x in o], end(t.says()))

        def shown_by(t):
            o = t.example and self.others(t, 3, name)
            told = starts(t.example or "")
            clear = o and not any(starts(x.name) & told for x in [t, *o])
            return clear and (f"{end(big(t.example))} Which topic of this course does this show best?", t.name, [x.name for x in o], end(t.says()))

        def example_of(t):
            o = t.example and self.others(t, 3, example)
            return o and (f"Which of these is an example of {t.name}?", big(t.example), [big(x.example) for x in o], end(t.says()))

        def both(t):
            o = self.others(t, 2, meaning)
            if not o or formula(t) or any(map(formula, o)):
                return None
            a, b = o
            say = lambda x, y: f"{t.name}: {x.meaning}. {a.name}: {y.meaning}"
            return f"Which line gives the right meaning of both {t.name} and {a.name}?", say(t, a), [say(a, t), say(t, b), say(b, a)], f"{end(t.says())} {end(a.says())}"

        def wrong_pair(t):
            o = self.others(t, 4, meaning)
            if not o:
                return None
            pair = lambda x, y: f"{x.name}: {y.meaning}"
            return f"Three of these pairs are right and one is wrong. Which one is wrong? ({', '.join(sorted(x.name for x in [t, *o[:3]]))})", pair(t, o[3]), [pair(x, x) for x in o[:3]], end(t.says())

        def correction(t):
            o = self.others(t, 2, meaning)
            if not o or formula(t) or any(map(formula, o)):
                return None
            a, b = o
            return (f"A student writes: \"{t.says(a)}.\" What is the right correction?", f"That is the meaning of {a.name}. {t.says()}",
                [f"That is the meaning of {b.name}. {t.says()}", f"That is the meaning of {a.name}. {t.says(b)}", f"That is the meaning of {b.name}. {a.says(t)}"], f"{end(t.says())} {end(a.says())}")

        def not_this(t):
            o = self.others(t, 3, meaning)
            if not o or formula(t):
                return None
            other = o[0]
            return (f"In a class exercise the words \"{t.meaning}\" stand without their heading. Which heading fits?", t.name, [x.name for x in o], end(t.says()))

        for kind in (which_term, correction, shown_by, what_means, wrong_pair, both, example_of, not_this):
            order = list(self.topics)
            self.random.shuffle(order)
            for topic in order:
                made = kind(topic)
                if made:
                    yield topic, *made

    def is_broken(self, texts):
        text = " " + norm(" ".join(texts)) + " "
        return any(f" {b} " in text for b in self.broken)

    @staticmethod
    def is_sum(q):
        return sum(bool(re.search(r"\d", o)) for o in q[2:6]) >= 3

    def questions(self):
        old = self.data["questions"]
        phrases = [[{" ".join(w[i:i + 3]) for i in range(len(w) - 2)} for w in (re.findall(r"\w+", o.lower()) for o in q[2:6])] for q in old]
        right, wrong = Counter(), Counter()
        for q, options in zip(old, phrases):
            for letter, option in zip("ABCD", options):
                (right if letter == q[6] else wrong).update(option)
        silly = {p for p, n in wrong.items() if n >= 12 and right[p] <= .03 * n}
        whole, keep = bool(WHOLE.match(self.name)), []
        for q, options in zip(old, phrases):
            gives_away = sum(bool(o & silly) for letter, o in zip("ABCD", options) if letter != q[6])
            is_sum = self.is_sum(q) or q[8] == "Mixed practice" and re.match(r"Course_[cs][se]_", self.name) and not self.is_broken(q[1:8])
            if is_sum and not self.is_broken(q[1:8]):
                keep.append(q)
            elif gives_away >= 2:
                self.count["gave itself away"] += 1
            elif whole or self.is_broken(q[1:8]):
                self.count["broken wording"] += 1
            else:
                keep.append(q)
        have, made = {norm(q[1]) for q in keep}, []
        target = max(len(old), min(600, 8 * len(self.topics)))
        for topic, text, answer, others, why in self.new_questions():
            if len(keep) + len(made) >= target:
                break
            options = [answer, *others]
            if norm(text) in have or len({norm(o) for o in options}) < 4:
                continue
            have.add(norm(text))
            self.random.shuffle(options)
            made.append([f"{self.name}_qr{len(made) + 1}", text, *options, "ABCD"[options.index(answer)], why, topic.unit])
        self.count["new questions"] = len(made)
        # New and kept ones mixed, chapter by chapter in the app anyway
        rows = keep + made
        self.random.shuffle(rows)
        self.data["questions"] = rows

    # --- Cards ---

    def cards(self):
        old = self.data["cards"]
        whole, keep = bool(WHOLE.match(self.name)), []
        for c in old:
            is_sum = len(re.findall(r"\d", c[1])) >= 2 and re.search(r"\d", c[2])
            if self.is_broken(c[1:3]) or whole and not is_sum:
                self.count["cards with broken wording"] += 1
            else:
                keep.append(c)
        have, made = {norm(c[1]) for c in keep}, []

        def fronts(kind, t):
            near = self.others(t, 1, lambda x: x.meaning)
            formula = t.meaning.startswith(WORKED_OUT)
            example = f" Example: {end(big(t.example))}" if t.example else ""
            if kind == 0:
                return (f"How is {t.name} worked out?" if formula else f"What does {t.name} mean?"), f"{end(big(t.meaning))}{example}"
            if kind == 1:
                return f"Which term is {t.meaning}?" if formula else f"Which term means: {t.meaning}?", end(t.name)
            if kind == 2:
                return near and (f"What is the difference between {t.name} and {near[0].name}?", f"{end(t.says())} {end(near[0].says())}")
            if kind == 3:
                return t.example and (f"Give an example of {t.name}.", f"{end(big(t.example))} {end(t.says())}")
            if kind == 5:
                return near and (f"True or false: {t.says(near[0])}.", f"False. That is the meaning of {near[0].name}. {end(t.says())}")
            return t.mistake and (f"What mistake do students often make with {t.name}?", f"{end(big(t.mistake))} {end(t.says())}")

        for kind in range(6):
            for topic in self.topics:
                if len(keep) + len(made) >= max(len(old), 4 * len(self.topics), 300):
                    break
                card = fronts(kind, topic)
                if card and norm(card[0]) not in have:
                    have.add(norm(card[0]))
                    made.append([f"{self.name}_cr{len(made) + 1}", *card, topic.unit])
        self.count["new cards"] = len(made)
        rows = keep + made
        self.random.shuffle(rows)
        self.data["cards"] = rows


def main():
    sets = [p["set"] for p in PLAN if not p.get("keep_notes") and not re.match(r"Grade1[12]|Remedial", p["set"])]
    assert not any("_qr1\"" in (OUT / f"{s}.json").read_text() for s in sets), "Repaired already: run import_courses.py first"
    with ProcessPoolExecutor(4) as pool:
        results = list(pool.map(Repair.run, map(Repair, sets)))
    total = Counter()
    for _, count, *_ in results:
        total.update(count)
    print(dict(total))
    if len(sys.argv) > 1:
        Path(sys.argv[1]).write_text(json.dumps(results, indent=0))


if __name__ == "__main__":
    main()
