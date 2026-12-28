#!/usr/bin/env python3
"""Reads the concepts (name, meaning, example, limit, chapter) back out of the exam packs.

The department, exit and remedial packs asked for the same hundred-odd concepts in clumsy sentences whose wrong options were nonsense.
tools/repair_lessons.py writes their questions anew from the table made here: python3 tools/concepts.py writes tools/concepts.json.
"""
import json
import re
from collections import Counter, defaultdict
from pathlib import Path

ROOT = Path(__file__).resolve().parent.parent
LESSONS = ROOT / "app/src/main/assets/lessons"
SETS = [p.stem for p in sorted(LESSONS.glob("*.json")) if re.match(r"(?:Dept|Exit|Remedial)[A-Z]|Grade1[12](?:IT|Agriculture)$", p.stem)]

# Each pattern is held against "front | back" of a card, or "question | right option | explanation" of a question
PATTERNS = [re.compile(p) for p in (
    r"The claim is wrong\. (?P<n>.+?) means (?P<m>.+?)\. That meaning changes",
    r"Correct the claim using this case: (?P<e>.+?)\. \| The claim is wrong\. (?P<n>.+?) means ",
    r"^What would go wrong .+ \| .*?Correctly, (?P<n>.+?) means (?P<m>.+?)\.$",
    r"Name the concept at work and state its meaning\. \| (?P<n>[^:]+): (?P<m>.+?)\.?$",
    r"Case: .*?, (?P<e>.+?)\. Name the concept at work and state its meaning\. \| (?P<n>[^:]+): ",
    r"^Complete the reasoning: (?P<e>.+?)\. The governing idea is ____ because ____\. \| (?P<n>.+?), because (?P<m>.+?)\.?$",
    r"^Why does (?P<n>.+?) matter for a decision .+ \| Because (?P<m>.+?)\. Ignoring it can",
    r"practical test you would apply before using (?P<n>.+?) in the case where (?P<e>.+?)\. \| Check the facts against this meaning: (?P<m>.+?)\. Then record",
    r"^(?:What is meant by|How would you explain|Give a precise definition of) (?P<n>.+?)(?: to a first year student, precisely\?|, not just an example\.|\?) \| (?P<m>.+?)\. Example: (?P<e>.+?)\.?$",
    r"^(?:In class discussion|A student observes this|Consider this situation|Read the facts|Consider): (?P<e>.+?)\. (?:Classify|What concept|Which concept|What is).+ \| (?P<n>[^:]+): (?P<m>.+?)\. The facts fit",
    r"^In exam terms, what does (?P<n>.+?) mean\? \| (?P<m>.+?)\.?$",
    r"^A student claims .+ \| That describes .+?\. (?P<n>.+?) is (?P<m>.+?)\.?$",
    r"^At .+? needs? (?P<m>.+?)\. Which concept should they apply, and why\? \| (?P<n>.+?), because",
    r"^Which concept is described as: .+ \| (?P<n>[^:|]+): (?P<m>.+?)\.?$",
    r"^Which concept is shown here: (?P<e>.+?)\? \| (?P<n>.+?) — (?P<m>.+?)\.?$",
    r"^Give a practical example or application of (?P<n>.+?)\. \| (?P<e>.+?)\.?$",
    r"^What limit, contrast or common confusion applies to (?P<n>.+?)\? \| (?P<l>.+?)\.?$",
    r"^What common misconception or limit must you remember about (?P<n>.+?)\? \| (?P<l>.+?)\.?$",
    r"^A case is described as follows: (?P<e>.+?)\. Name the concept and justify the label\. \| (?P<n>[^:]+): (?P<m>.+?)\.?$",
    r"^How is (?P<n>.+?) applied in practice\? Give the key step or implication\. \| (?P<e>.+?)\.?$",
    r"^Name the concept described here and justify your choice in one line: (?P<m>.+?)\. \| (?P<n>.+?), because (?P<l>.+?)\.?$",
    r"managers need a concept whose essence is: (?P<m>.+?)\. Name the concept .+ \| (?P<n>.+?), because (?P<l>.+?)\.?$",
    r"^How should .+? put (?P<n>.+?) into practice in a real decision\? \| Apply it so that (?P<e>.+?)\. In short, (?P<m>.+?)\.?$",
    r"^What is meant by (?P<n>.+?), and why does it matter in practice\? \| (?P<m>.+?)\. It matters because",
    r"^How would .+? apply (?P<n>.+?) in a real decision\? \| By using it where (?P<e>.+?)\. In short: (?P<m>.+?)\.?$",
    r"staff face this situation: (?P<e>.+?)\. Which concept is mainly being applied\? \| (?P<n>[^:]+): (?P<m>.+?)\.?$",
    r"^What are the key checks before concluding on (?P<n>.+?)\? \| Confirm the facts, apply the definition \((?P<m>.+)\) and document",
    r"^What common error should be avoided when dealing with (?P<n>.+?) at .+ \| Do not confuse it with a related idea\. Correctly, (?P<m>.+?)\.?$",
    r"^Why does (?P<n>.+?) matter for Ethiopian practice .+ \| It matters because it captures (?P<m>.+?)\. Applied example: (?P<e>.+?)\.?$",
    r"^What is the common exam trap with (?P<n>.+?), and how is it avoided\? \| Confusing it with .+?\. (?P=n) is (?P<m>.+?); check the facts",
    r"^Which statement best defines (?P<n>[^:]+?)\? \| (?P<m>.+?)\.? \| ",
    r"^Which pairing correctly (?:names|distinguishes).+",
    r"^(?P<e>.+?)\. Which concept .+? \| Best fit is (?P<n>.+?): (?P<m>.+?)\.?$",
    r"\| (?:The case shows|The situation shows|The facts show) (?P<n>.+?)(?:, meaning|:) (?P<m>.+?)\.?$",
    r"\| Correct: (?P<m>.+?)\. Example: (?P<e>.+?)\.?$",
    r"^In a Unit .+? must explain this situation: (?P<e>.+?)\. Their best concept is: \| (?P<n>.+?) \| The situation shows .+?: (?P<m>.+?)\.?$",
    r"faces this case: (?P<e>.+?)\. Which concept best applies\? \| (?P<n>.+?) \| .+? applies because it is (?P<m>.+?)\.?$",
    r"^What is meant by (?P<n>[^,?]+)\? \| (?P<m>.+?)\.?$",
    r"^Which concept is shown by this example: (?P<e>.+?)\? \| (?P<n>.+?) \| .+?: (?P<m>.+?)\.?$",
    r"^A learner must apply the idea behind this situation: (?P<e>.+?)\. Which concept should they use\? \| (?P<n>.+?) \| .+?: (?P<m>.+?)\.?$",
    r"^The concept '(?P<n>.+?)' is studied mainly",
    r"^'(?P<n>.+?)' is mainly studied under .+? \| .+? \((?P<m>.+?)\) is in",
    r"^Which option captures (?P<n>.+?) most accurately\? \| (?P<m>.+?) \|",
    r"^What is the correct meaning of (?P<n>.+?)\? \| (?P<m>.+?) \|",
    r"^In a tutorial at .+?, the example was: (?P<e>.+?)\. The tutor was illustrating: \| (?P<n>.+?) \| (?P<m>.+?)\.?$",
    r"meets this case: (?P<e>.+?)\. Which statement correctly defines (?P<n>.+?), the concept behind the case\? \| (?P<m>.+?)\.? \|",
    r"^Which statement best defines (?P<n>.+?) in this context: (?P<e>.+?)\? \| (?P<m>.+?)\.? \|",
    r"^Give the exam cue for (?P<n>.+?): .+ \| It addresses the need for (?P<m>.+?)\.?$",
    r"^(?:Which concept is described as|The description ')(?P<m>.+?)(?:\?|' refers to:) \| (?P<n>.+?) \| That description defines",
    r"the requirement is (?P<m>.+?)\. Which concept best meets it\? \| (?P<n>.+?) \|",
    r"^Which outcome is most likely if (?P<n>.+?) is ignored .+ \| .+? matters because (?P<m>.+?)\.?$",
    r"^A student confuses (?P<n>.+?) with a related concept\. .+ \| Correct distinction: (?P<d>.+?)\.?$",
    r"^How is (?P<n>.+?) distinguished from the concept it is most often confused with\? \| (?P<d>.+?)\.?$",
    r"^Which statement (?:best describes|gives the soundest meaning of) (?P<n>.+?)\? \| (?P<m>.+?)\.? \|",
    r"^Which concept is best defined as follows: (?P<m>.+?)\? \| (?P<n>.+?) \|",
    r"the key issue is that (?P<l>.+?)\. Which concept is most directly .+? \| (?P<n>.+?) \| ",
    r"^A case at .+? turns on this point: (?P<l>.+?)\. The concept being applied is: \| (?P<n>.+?) \| [^:]+: (?P<m>.+?)\.?$",
    r"observes that (?P<l>.+?)\. Which concept best explains this\? \| (?P<n>.+?) \| [^:]+: (?P<m>.+?)\.?$",
    r"^In an exit-exam case, evidence that (?P<l>.+?) most strongly points to which concept\? \| (?P<n>.+?) \| The evidence matches .+? \((?P<m>.+)\), not",
    r"\| (?:This is|That is) (?P<n>[^:;|]+): (?P<m>[^|]+?)\.?$",
    r"wants to apply (?P<n>.+?) correctly\. Which action fits best\? \| (?P<l>.+?)\.? \| Sound use of .+? means: (?P<m>.+?)\.?$",
    r"consistent with sound use of (?P<n>.+?)\? \| (?P<l>.+?)\.? \| Sound use of .+? means: (?P<m>.+?)\.?$",
    r"students debate (?P<n>.+?)\. Which explanation should .+? accept\? \| (?P<m>.+?)\.? \|",
)]
key = lambda text: " ".join(re.findall(r"\w+", re.sub(r"['’]s\b", "", text).lower()))
TAG = re.compile(r"^\((?:Easy|Medium|Hard)\) ")


def read(name):
    data = json.loads((LESSONS / f"{name}.json").read_text())
    said, names, units = defaultdict(lambda: defaultdict(Counter)), defaultdict(Counter), defaultdict(Counter)
    lines = [(f"{TAG.sub('', c[1])} | {c[2]}", c[3]) for c in data["cards"]]
    lines += [(f"{TAG.sub('', q[1])} | {q['ABCD'.index(q[6]) + 2]} | {q[7]}", q[8]) for q in data["questions"]]
    for line, unit in lines:
        for pattern in PATTERNS:
            m = pattern.search(line)
            if not m or "n" not in m.groupdict() or not m["n"]:
                continue
            found = m.groupdict()
            k = key(found["n"])
            if len(k.split()) > 9:
                continue
            names[k][found["n"].strip()] += 1
            units[k][unit] += 1
            for part in "meld":
                if found.get(part):
                    said[k][part][found[part].strip().rstrip(".")] += 1
    rows = []
    for k, parts in said.items():
        if not parts["m"]:
            continue
        top = lambda part: parts[part].most_common(1)[0][0] if parts[part] else ""
        # "BATNA" rather than "bATNA", but "deferred tax" rather than "Deferred tax" is settled later
        rows.append([names[k].most_common(1)[0][0], top("m"), top("e"), top("l") or top("d"), units[k].most_common(1)[0][0], sum(parts["m"].values())])
    # The business packs gave statements about a concept as its examples
    if re.search("BAIS|LSCM|Marketing", name):
        rows = [[n, m, "", l or e, u, c] for n, m, e, l, u, c in rows]
    return rows


if __name__ == "__main__":
    table = {name: read(name) for name in SETS}
    for name, rows in table.items():
        print(name, len(rows), "examples", sum(bool(r[2]) for r in rows), "limits", sum(bool(r[3]) for r in rows), "seen once", sum(r[5] == 1 for r in rows))
    (ROOT / "tools/concepts.json").write_text(json.dumps({n: [r[:5] for r in rows] for n, rows in table.items()}, ensure_ascii=False, indent=0))
