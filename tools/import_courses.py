#!/usr/bin/env python3
"""Turns the course packs (one folder for each course: mcqs*.json, flashcards*.csv, notes*.md) into lesson files.

    python3 -I tools/import_courses.py <folder with the unpacked packs> [report.json]

tools/courses.json says which set and subject each pack belongs to. Run make_lessons.py first: it writes the other sets and index.json.
The packs are not in the repository. What is taken out: labels of the author, filler at the end of wrong options (it gave the answer
away), sums that have nothing to do with the course and repeated questions. A page of the notes keeps the facts of its topic: meaning, use,
example, common mistake, neighbours, worked example.
"""
import csv
import json
import re
import sys
from collections import Counter
from concurrent.futures import ProcessPoolExecutor
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent))
from make_lessons import plain_maths, powers

ROOT = Path(__file__).resolve().parent.parent
OUT = ROOT / "app/src/main/assets/lessons"
PLAN = json.loads((ROOT / "tools/courses.json").read_text())

# --- Filler and labels ---

GRADE_FILLER = ("in the narrow technical sense, not the everyday sense", "when every defining part is checked in order", "in the situation described, without adding assumptions",
    "once the neighbouring concept is ruled out", "as the term is used in the textbook unit", "provided the boundary case is excluded", "for the case given, and not for the foil case",
    "under the conditions stated in the stem", "when the evidence is read literally", "in the exact sense used in this unit", "where the defining feature is present", "after the two step check is completed")
ABSOLUTE_FILLER = ("under all conditions", "as a universal rule that never changes", "regardless of the situation described in the question", "in each and every case, always", "in all circumstances",
    "without any exception or qualification whatsoever", "under every possible condition that could occur", "exactly as stated", "in every situation, without any limit", "in the context of this remedial course unit",
    "as the main factor")
OFFICE_FILLER = ("with the qualifying condition actually present", "when judged against the stated criteria", "as distinct from its nearest neighbour", "rather than as a general slogan", "in the sense used in this course",
    "under the present evidence", "without further checking", "on the information available", "for this group of cases", "in the current cycle", "as the records now stand", "in the period", "in total", "overall", "net")
FILLER = re.compile(r"(?:,? (?:" + "|".join(re.escape(f) for f in sorted(GRADE_FILLER + ABSOLUTE_FILLER + OFFICE_FILLER, key=len, reverse=True)) + r")),?(?=\.?$)")
CLAUSE_FILLER = re.compile(r",? (?:particularly in a setting like |even though the observed situation |because the setting suggests it at first glance|so either label earns full marks|with none of the defining condition present).*$")
TAGS = re.compile(r"\s*\[(?:EXTERNAL|AMBIGUOUS)[^\]]*\]\s*")
CASE_LABEL = re.compile(r"^(?:Calculation |Boundary )?(?:[Cc]ase|Drill) \d+: ")
CASE_NUMBER = re.compile(r"(?i) \((?:case|set) \d+(?::[^)]*)?\)")
SET_LABEL = re.compile(r"In data handling practice for .+? \(practice values, revision set for .+?\), ")
SAYS_NOTHING = re.compile(r" (?:Both steps must be completed;.*|Checking the stem part by part .*|The stem's defining feature matches .*|Shared topic membership with .*|Classification follows the proved elements.*"
    r"|State the rule or formula first, then compute step by step\.|Judge each pair against .*)$")

# Sums that only borrow the name of a topic
EMPTY_SUMS = re.compile(r"amount tracked under|illustrative figures|took \d+ minutes each|audits \d+ cases|^Calculation \(|practice total|practice store|practice journey|practice quantity|practice value|practice stock")
WORD_COURSES = ("Psychology", "freshman_anthropology", "freshman_inclusiveness", "freshman_moral", "freshman_communicative", "freshman_logic")
PLAIN_SUMS = re.compile(r"Attendance rises|A study plan gives|Percentage increase is|Type: calculation")

SMALL_NAMES = {w.lower(): w for w in ("Ethiopia Ethiopian Ethiopians Africa African Europe European Eritrea Eritrean Somalia Somali Sudan Kenya Djibouti Egypt Egyptian Italy Italian Nile Soviet American America "
    "British Marxist Marx Hobbes Locke Rousseau Weber UN AU EU NGO NGOs IGAD ILO WTO IMF WHO UNHCR UNICEF NATO OAU FDRE EPRDF TPLF GERD UK USA USSR ICJ ICC AI SQL HTML CSS XML JSON API HTTP CPU RAM").split()}
SMALL_NAME = re.compile(r"\b(" + "|".join(sorted(SMALL_NAMES, key=len, reverse=True)) + r")\b")


def norm(text):
    return re.sub(r"[^\w.+*/=<>-]+", " ", text.lower()).strip(" .")


TOLD = re.compile(r"(?: means this:| is defined as follows:| actually means:| means:| means| requires| is:| is|:| —) ((?:[^.;\n(]|\([^)\n]*\)|\.(?=\d))+)| \(([^()\n]{8,})\)", re.I)
NO_MEANING = re.compile(r"(?:most often|tested|basically|really|not |the concept|correct|probably|present|a separate|only|an? different|doing|operating|defined|illustrated|its|that |being )", re.I)
TOPIC_START = re.compile(r"(?:[\n.:;,\"“'—!?|] ?|\n[-#] |\d\. |\b(?:that|whereas|because|and|against|since|while|define|versus|vs|to|is) )$")
TOLD_END = re.compile(r", (?:and every|whereas|so that|and the case|and hard|which is what|because|a case)| whereas | => |, giving the result|; ")


def big_start(text):
    return text[0].upper() + text[1:] if re.match(r"[a-z]{3,}(?![\w(\[=/^_]| ?=)|(?:at|in|on|if|to|by|is|as|of|it|no|or) [a-zA-Z]|an? [a-zA-Z]{2,}", text) else text


# Study advice instead of a question, and topics whose name is only a piece of a sentence
NO_QUESTION = re.compile(r"^Order the reasoning for a hard|sound study moves")
BROKEN_NAME = re.compile(r"\bThis (?:is|shows) [a-z]|\b(?:Distinguish|Explain|Describe) [a-z(]|\bthis is [a-z]+ in a different chapter")


class Course:
    def __init__(self, folder, plan):
        self.folder, self.set, self.pack = folder, plan["set"], plan["pack"]
        self.plan = plan
        self.removed = Counter()
        self.questions = [q for f in sorted(folder.glob("mcqs*.json")) for q in json.loads(f.read_text())]
        self.cards = [c for f in sorted(folder.glob("flash*.csv")) for c in csv.DictReader(f.open(newline=""))]
        files = sorted(folder.glob("notes_part*.md")) or sorted(folder.glob("notes*.md"))
        self.text = "\n".join(f.read_text() for f in files)
        everything = " ".join([self.text] + [q["stem"] + " " + " ".join(q["options"].values()) for q in self.questions])
        self.small = Counter(re.findall(r"(?<![\w-])[a-z]+(?![\w-])", everything))
        self.code = self.pack.startswith(("Computer", "Software", "Information", "BAIS")) or "technology" in self.pack or self.pack == "grade9_it"
        self.maths = any(w in self.pack for w in ("mathematics", "aptitude"))

    def tidy(self, text):
        text = TAGS.sub(" ", text)
        text = re.sub(r" ?\| ?(?:Source|Anchor|Type):.*$", "", text, flags=re.M)
        if "PSIR" in self.pack:
            text = text.replace("the combination of ", "").replace("The combination of ", "")
            text = SMALL_NAME.sub(lambda m: SMALL_NAMES[m[1]], text)
        # "It is Auditor unable": a definition inside a sentence starts small, unless it is a name
        text = re.sub(r"\b(is|means|definition of [\w ]+:) ([A-Z][a-z]{2,})\b(?! [A-Z])", lambda m: f"{m[1]} {m[2].lower() if self.small[m[2].lower()] > 1 else m[2]}", text)
        if self.pack.startswith(("grade11_math", "grade12_math", "grade12_phys", "freshman_math", "freshman_general")) and ("$" in text or "\\" in text):
            text = re.sub(r"\$\$(.+?)\$\$|\$([^$]+?)\$", lambda m: plain_maths(m[1] or m[2]), text, flags=re.S)
        if not self.code:
            text = powers(text)
        text = re.sub(r"\ba (?=(?:applied|industrial|electr|engineer|energy)\w* )", "an ", text)
        if self.pack.startswith(("Electrical", "Mechanical")):
            text = re.sub(r"\b([a-z])(?=[A-Z]{2,}\b)", lambda m: m[1].upper(), text)
        text = text.replace("`", "").replace(" ;", ";")
        return re.sub(r"[ \t]{2,}", " ", text).strip()

    def option(self, text):
        text = CLAUSE_FILLER.sub("", self.tidy(text))
        while True:
            shorter = FILLER.sub("", text)
            if shorter == text or len(shorter) < 1:
                return text
            text = shorter

    # --- Notes ---

    def make_notes(self):
        """Pages of (chapter, title, text). Sentences that say nothing new on their page are left out."""
        lines = self.text.split("\n")
        if self.pack.startswith(("grade11", "grade12", "remedial")):
            return self.written_notes(lines)
        pages, chapter, page = [], None, None
        for line in lines:
            head = re.match(r"(#{1,4}) (.+)", line)
            if head:
                title = head[2].split(" | ")[0].strip()
                unit = re.match(r"Unit \d+: (.+)", title)
                numbered = re.match(r"\d+\. (.+)", title)
                if unit:
                    chapter, page = unit[1], None
                elif numbered:
                    name = numbered[1]
                    topic = re.search(r"\s+\(topic: (.+)\)$", name)
                    if topic:
                        name, chapter = name[:topic.start()], topic[1]
                    elif " — " in name:
                        name, chapter = name.split(" — ", 1)
                    page = [chapter, name.strip(), []]
                    pages.append(page)
                elif self.pack.startswith(("grade9", "grade10")) and head[1] == "###":
                    page = [chapter, title, []]
                    pages.append(page)
                elif len(head[1]) <= 2:
                    page = None
            elif page and line.strip():
                page[2].append(line.strip())
        topics = Counter(p[0] for p in pages)
        if not pages:
            return []
        if len(topics) < 3 or len(topics) > 20:
            for i in range(0, len(pages), 10):
                part = pages[i:i + 10] if len(pages) - i >= 15 or i + 10 >= len(pages) else pages[i:]
                for p in part:
                    p[0] = f"{part[0][1]} to {part[-1][1]}"
                if len(part) > 10:
                    break
        self.names_of = {norm(p[1]): p[1] for p in pages}
        bank = self.meanings([p[1] for p in pages])
        result = [[p[0], p[1], self.page_text(p, bank)] for p in pages]
        self.removed["topics without a clear meaning"] += sum(not n[2] for n in result)
        return [n for n in result if n[2]]

    def meanings(self, titles):
        """What each topic means: the wording that stands most often in the notes, answers and cards."""
        text = " ".join([re.sub(r"\*\*Definition\.\*\*", "", self.text).replace("**", "")] + [" \n ".join(q["options"].values()) + " \n " for q in self.questions] + [q["rationale_correct"] + " \n " for q in self.questions] + [f"{c['front_hard_prompt']} \n {c['back_concise_truth']} \n " for c in self.cards])
        bank, small = {}, text.lower()
        answers = {}  # the words of every question whose right answer is this topic
        for q in self.questions:
            answers.setdefault(norm(self.option(q["options"][q["answer"]]).split(": ")[0]), []).append(set(re.findall(r"[a-z]{4,}", (q["stem"] + " " + q["rationale_correct"]).lower())))
        for title in dict.fromkeys(titles):
            told, at, name = Counter(), -1, title.lower()
            while len(small) == len(text) and (at := small.find(name, at + 1)) >= 0:
                # "Internal rate of return means" is not about return: a topic starts a line, a sentence or a clause
                m = TOLD.match(text, at + len(name)) if at == 0 or TOPIC_START.search(small, max(0, at - 12), at) else None
                if m:
                    told[TOLD_END.split(m[1] or m[2])[0].strip(" ,")] += 1
            asked = answers.get(norm(title), [])
            good = []
            for t, n in told.items():
                words = set(re.findall(r"[a-z]{4,}", t.lower()))
                if not 2 <= len(t.split()) <= 40 or not words or NO_MEANING.match(t):
                    continue
                backed = sum(len(words & q) >= .7 * len(words) for q in asked)
                if backed >= max(1, .3 * len(asked)) if asked else n >= 3:
                    good.append((backed, n, len(t), t))
            if good:
                bank[norm(title)] = self.small_start(self.tidy(max(good)[3]))
        return bank

    def small_start(self, text):
        word = re.match(r"[A-Z][a-z]+\b(?! [A-Z])", text)
        return text[0].lower() + text[1:] if word and (self.small[word[0].lower()] > 1 or word[0] in ("The", "An", "A")) else text

    EXAMPLES = (r"concrete illustration of .+? is (.+?), and the illustration", r"the concrete picture is this: (.+?)\.(?= )", r"The reference situation is: (.+?)\.(?= )", r"The source example cue is: (.+?)\.(?= )",
        r"concept behind this case: (.+?), which leads to", r"Start from the case rather than the label: (.+?) => ", r"When a question shows (.+?) and asks why", r"Illustrative elements from the bank: (.+?)\.(?:\.| |$)", r"\*\*Example\.?\*\*:? (.+?)\.(?= |$)")

    def page_text(self, page, bank):
        name, text = page[1], self.tidy("\n".join(page[2]))
        meaning = bank.get(norm(name))
        if not meaning:
            return ""
        formula = re.match(r"quantitative relation (.+)", meaning, re.I)
        lines = [f"- **{name}**: " + (f"worked out with {formula[1]}" if formula else meaning) + "."]
        use = re.search(r"reaches for .+? to use it to (.+?), which is why", text)
        if use:
            lines.append(f"- **Used to:** {use[1]}.")
        for pattern in self.EXAMPLES:
            found = re.search(pattern, text)
            if found and "task hinges on this idea" not in found[1] and not found[1].startswith("Worked calculation") and norm(found[1]) != norm(meaning):
                lines.append(f"- **Example:** {found[1][0].upper() + found[1][1:]}.")
                break
        trap = re.search(r"The standard trap is: (.+?)\.(?= )", text) or re.search(r"lose marks on .+? by: (.+?);", text)
        if trap and not re.search(r"State the defining condition|swapped-value errors", trap[1]):
            lines.append(f"- **Common mistake:** {trap[1]}.")
        near = Counter()
        low = " " + norm(text) + " "
        for other in bank:
            if other != norm(name) and other not in norm(name) and norm(name) not in other and len(other) > 3:
                near[other] = low.count(f" {other} ")
        for other in near:  # "memory" inside "long term memory" does not count
            near[other] -= sum(low.count(f" {longer} ") for longer in bank if longer != other and re.search(rf"\b{re.escape(other)}\b", longer))
        for other, times in near.most_common(2):
            if times > 0:
                lines.append(f"- **Do not confuse with {self.names_of[other]}**: {re.sub('^quantitative relation ', '', bank[other], flags=re.I)}.")
        problem = re.search(r"Problem \([^)]*(?:\([^)]*\))?[^)]*\): (.+?)\n+Solution for .+? worked example: (.+?)(?:\n|$)", text, re.S)
        # The computing notes put any sum on any page; it stays where it is about the topic of the page
        if problem and (not self.code or any(w[:5] in norm(problem[1] + problem[2]) for w in norm(name).split() if len(w) > 3)):
            lines.append(f"\n**Worked example**\n{re.sub(r'[.;?]*$', '', problem[1].strip()).replace('?.', '?')}\n**Answer:** {problem[2].strip()}")
        return re.sub(r"\.\.(?!\.)", ".", "\n".join(lines))

    def written_notes(self, lines):
        """Grades 11 and 12 and remedial: the author's own notes come first; after them stands raw text of the books, which the app has as books."""
        start = next((i for i, l in enumerate(lines) if l.startswith("## Original authored notes")), 0)
        pages, chapter, page, seen = [], None, None, set()
        skip = False
        for line in lines[start + 1:]:
            head = re.match(r"(#{1,5}) (.+)", line)
            if head:
                title = head[2].strip()
                unit = re.match(r"(?:Unit|Chapter|Lesson) (\d+)[:.]? ?[-—:]? ?(.*)", title)
                if unit:
                    if unit[0] in seen:
                        break
                    seen.add(unit[0])
                    chapter = unit[2].split(" — ")[0].strip() or title
                    page, skip = [chapter, chapter, [], True], False
                    pages.append(page)
                    continue
                skip = bool(re.search(r"source|concept bank|exam trap|counts", title, re.I))
                if page is None and not skip:
                    chapter = "Overview" if title.lower().startswith("grade") or "Notes" in title else title
                    page = [chapter, chapter, []]
                    pages.append(page)
                elif page and not skip and title not in ("Short Notes", "Notes"):
                    page[2].append(f"\n**{title}**")
            elif page and not skip:
                if re.match(r"\s*(?:Category:|Sources?:|Original practice|Counts:|Type mix|Topic anchor)|.*Unnumbered extract", line):
                    continue
                page[2].append(TAGS.sub(" ", line).rstrip())
        pages.sort(key=lambda p: not p[3:])  # what stands before the first unit goes last, so units keep their numbers
        return [[p[0], p[1], re.sub(r"\n{3,}", "\n\n", "\n".join(p[2])).strip()] for p in pages if len(" ".join(p[2]).split()) >= 8]

    # --- Questions and cards ---

    def unit_for(self, anchor, *texts):
        parts = [p.strip() for p in re.split(r" \| | - | — ", anchor)]
        for part in [re.sub(r"^(?:Unit|Chapter|Lesson) \d+[:.]? ", "", p) for p in reversed(parts)] + parts[::-1]:
            if norm(part) in self.unit_of and norm(part) not in self.course_name:
                return self.unit_of[norm(part)]
        for words in texts:
            text = " " + norm(words) + " "
            found = next((n for n in self.names if f" {n} " in text), None)
            if found:
                return self.unit_of[found]
        return self.fallback_unit(anchor)

    def fallback_unit(self, anchor):
        first = anchor.split(" | ")[0].strip()
        return first if re.match(r"(?:Unit|Lesson|Chapter) \d+", first) else "Mixed practice"

    def make(self, older):
        notes = self.make_notes()
        chapters = list(dict.fromkeys(n[0] for n in notes))
        notes.sort(key=lambda n: chapters.index(n[0]))  # some files come back to an earlier chapter
        units = {c: f"Unit {i + 1}: {c}" for i, c in enumerate(chapters)}
        self.unit_of = {}
        for chapter, title, _ in notes:
            self.unit_of.setdefault(norm(title), units[chapter])
        if self.plan.get("keep_notes"):
            self.unit_of = {norm(t): u for u, t, *_ in self.plan["old_notes"] if u and t not in ("Summary", "Introduction")}
        self.unit_of.update({norm(c): u for c, u in units.items()})
        # A topic named like its course would swallow every question
        anchors = Counter(norm(q["topic_anchor"].split(" | ")[0]) for q in self.questions)
        self.course_name = {a for a, n in anchors.items() if n > len(self.questions) / 3}
        self.names = sorted((n for n in self.unit_of if len(n) > 3), key=len, reverse=True)
        self.pages = [[units[c], title, text, f"{self.set}_n{i + 1}"] for i, (c, title, text) in enumerate(notes)]

        rows, seen, frames = [], set(), Counter()
        for q in self.questions:
            row = self.question(q, older)
            if isinstance(row, str):
                self.removed[row] += 1
                continue
            key = (norm(row[1]), norm(row["ABCD".index(row[6]) + 2]))
            frame = re.sub(r"\d[\d,.]*", "#", norm(row[1]))
            if key in seen or ("#" in frame and frames[frame] >= 15):
                self.removed["repeated"] += 1
                continue
            seen.add(key)
            frames[frame] += 1
            rows.append(row)
        # A question or card the app already has keeps its id, so what a student saved stays saved
        self.rows = [[r[0] or f"{self.set}_q{i + 1}"] + r[1:] for i, r in enumerate(rows)]
        if self.plan.get("old") and len(rows) < 400:  # too few sound ones to stand alone: the app keeps its own as well
            mine = {r[0] for r in self.rows}
            self.rows += [r for r in self.plan["old"]["questions"] if r[0] not in mine]
        cards, fronts, frames = [], set(), Counter()
        old = self.plan.get("old") or {"cards": []}
        old_cards = {norm(c[1]): c[0] for c in old["cards"]}
        for c in self.cards:
            if self.pack.startswith("freshman") and BROKEN_NAME.search(c["front_hard_prompt"] + " " + c["back_concise_truth"]):
                self.removed["card: broken topic name"] += 1
                continue
            front, back = (self.tidy(c[k]) for k in ("front_hard_prompt", "back_concise_truth"))
            if EMPTY_SUMS.search(c["front_hard_prompt"]) and not self.maths or self.word_course() and PLAIN_SUMS.search(front + c["topic_anchor"]):
                self.removed["card: sum without the topic"] += 1
                continue
            front = SAYS_NOTHING.sub("", CASE_NUMBER.sub("", CASE_LABEL.sub("", SET_LABEL.sub("", front))))
            front = big_start(front)
            frame = re.sub(r"\d[\d,.]*", "#", norm(front))
            if not front or not back or norm(front) in fronts or ("#" in frame and frames[frame] >= 15):
                self.removed["card: repeated"] += 1
                continue
            fronts.add(norm(front))
            frames[frame] += 1
            cards.append([old_cards.get(norm(front)) or f"{self.set}_c{len(cards) + 1}", front, big_start(back), self.unit_for(c["topic_anchor"], front, back)])
        self.card_rows = cards + ([c for c in old["cards"] if c[0] not in {n[0] for n in cards}] if len(cards) < 250 else [])
        return self

    def word_course(self):
        return self.pack.startswith(WORD_COURSES)

    def question(self, q, older):
        stem, answer = q["stem"], q["answer"]
        if (EMPTY_SUMS.search(stem) and not self.maths) or (self.word_course() and PLAIN_SUMS.search(stem + q["topic_anchor"])):
            return "sum without the topic"
        if NO_QUESTION.search(stem):
            return "study advice, no question"
        if self.pack.startswith("freshman") and BROKEN_NAME.search(" ".join([stem, *q["options"].values()])):
            return "broken topic name"
        old = older.get(norm(stem))
        if old:
            right = norm(self.option(q["options"][answer]))
            if right != norm(old["ABCD".index(old[6]) + 2]):
                self.removed["(answer taken from the corrected question of the app)"] += 1
            return old[:8] + [self.unit_for(q["topic_anchor"], stem)]
        text = self.tidy(stem)
        text = SAYS_NOTHING.sub("", CASE_NUMBER.sub("", CASE_LABEL.sub("", SET_LABEL.sub("", text))))
        text = big_start(text)
        options = [self.option(q["options"][k]) for k in "ABCD"]
        if len({norm(o) or o for o in options}) < 4 or len({o.lower() for o in options}) < 4:
            return "two options the same"
        if not all(options) or not text:
            return "empty"
        if len({o.endswith(".") for o in options}) == 2:
            options = [o[:-1] if o.endswith(".") and not re.search(r"\b\w\.\w\.$", o) else o for o in options]
        why = re.sub(r"^(?:Correct(?: \([A-D]\))?: )+", "", self.tidy(q["rationale_correct"]))
        why = re.sub(r" Substitute a = .*? then evaluate: (.+?)\. Unit check: .*$", r" With the given values this is \1.", why)
        why = SAYS_NOTHING.sub("", re.sub(r"^.{5,}?: Correct: ", "", why))
        right = q["options"][answer]
        if why.endswith("does not override that boundary condition."):
            why = why.split(" Shared topic")[0]
        if text.endswith("is NOT correct?") and why.rstrip(".").lower() in [o.rstrip(".").lower() for o in options]:
            why += " The wrong statement gives it another meaning."  # or the explanation reads like the answer
        return ["", text, *options, answer, big_start(why) or f"The answer is {self.option(right)}.", self.unit_for(q["topic_anchor"], options["ABCD".index(answer)], text)]


def build(job):
    folder, plan, older = job
    return Course(Path(folder), plan).make(older)


def main():
    source = Path(sys.argv[1])
    folders = {f.parent.parent.name: f.parent for f in source.rglob("progress.json")}
    missing = {p["pack"] for p in PLAN} - set(folders)
    unused = set(folders) - {p["pack"] for p in PLAN}
    assert not missing and not unused, f"No pack: {missing}. No place: {unused}"
    index = json.loads((OUT / "index.json").read_text())
    jobs = []
    for plan in PLAN:
        before = OUT / f"{plan['set']}.json"
        older = json.loads(before.read_text()) if before.exists() and not plan.get("new") else None
        if plan.get("keep_notes"):
            plan["old_notes"] = json.loads(before.read_text())["notes"]
        plan["old"] = older
        jobs.append((str(folders[plan["pack"]]), plan, {norm(q[1]): q for q in older["questions"]} if older else {}))
    report = {}
    with ProcessPoolExecutor(4) as pool:
        for (_, plan, _), course in zip(jobs, pool.map(build, jobs)):
            name = plan["set"]
            grade = re.match(r"Grade(\d+)", name)
            level = f"Grade {grade[1]}" if grade else "Freshman" if name.startswith("Freshman") else "Remedial" if name.startswith("Remedial") else "General"
            notes = json.loads((OUT / f"{name}.json").read_text())["notes"] if plan.get("keep_notes") else course.pages
            assert notes, f"{name} has no notes"
            (OUT / f"{name}.json").write_text(json.dumps({"level": level, "cardLevel": level, "questions": course.rows, "cards": course.card_rows, "notes": notes}, ensure_ascii=False, separators=(",", ":")))
            for subject in plan["subjects"]:
                if name not in index.setdefault(subject, []):
                    index[subject].append(name)
            report[name] = {"questions": len(course.rows), "cards": len(course.card_rows), "pages": len(notes), "words": sum(len(n[2].split()) for n in notes), "removed": course.removed}
    (OUT / "index.json").write_text(json.dumps(index, indent=1, sort_keys=True))
    if len(sys.argv) > 2:
        Path(sys.argv[2]).write_text(json.dumps(report, indent=1))
    print(f"{len(report)} sets, {sum(r['questions'] for r in report.values())} questions, {sum(r['cards'] for r in report.values())} cards, {sum(r['words'] for r in report.values())} words of notes")


if __name__ == "__main__":
    main()
