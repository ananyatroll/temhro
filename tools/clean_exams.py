#!/usr/bin/env python3
"""Clears the wording of the exam packs: labels, empty openers and empty tails that gave the wrong options away."""
import re

LABEL = re.compile(r"^(?:Q?\d+\.?\s*(?=\[))?(?:\[[A-Z][^\]]*\]\.?\s*)+|^\((?:Easy|Medium|Hard)\)\s*|^Q\d+\.\s*")
TAIL_LABEL = re.compile(r"\s*\[(?:Pattern|Direction|Family|Item|Set|Code|L)\b ?[^\]]*\]|\s*\[L\d+\]|\s*\(case \d+\)")
OPENER = re.compile(r"""^(?:In\ a\ class\ test|For\ revision\ practice|In\ an\ exam-style\ question|For\ homework\ practice|Work\ this\ out|A\ student\ asks|A\ teacher\ asks|Try\ this\ practice\ item|Recall|Quick\ check
    |Calculate|During\ a\ revision\ class,\ students\ work\ through\ this\ case\.|In\ a\ self\ test,\ a\ student\ is\ given\ these\ values\.|A\ lecturer\ sets\ this\ numerical\ item\ for\ final\ year\ students\.
    |A\ study\ group\ checks\ this\ calculation\ together\.|In\ a\ timed\ mock\ exam,\ a\ candidate\ is\ given\ this\ data\.|In\ a\ departmental\ model\ exam,\ the\ following\ values\ are\ given\.
    |During\ a\ tutorial,\ a\ candidate\ attempts\ this\ question\.|In\ an\ exit\ exam\ preparation\ workshop,\ this\ problem\ is\ presented\.)(?:(?<=\.)|[,:])\s+(?=\S)""", re.X)
# Only wrong options carried these, to make them as long as the right one
TAIL = re.compile(r"""[,;]?\s+(?:as\ described\ in\ the\ case\ given\ in\ the\ stem|(?:as\ )?described\ in\ the\ case\ given\ in\ the\ stem|in\ the\ situation\ described\ in\ the\ stem\ above|according\ to\ the\ scenario\ presented\ in\ the\ stem
    |on\ the\ information\ given\ in\ this\ question|in\ the\ circumstances\ set\ out\ in\ the\ question|for\ the\ firm\ described\ here|in\ the\ period\ considered|under\ these\ conditions|when\ other\ things\ stay\ equal
    |at\ this\ price|for\ this\ household|in\ this\ case|only\ here|unit\ here|in\ total\ overall|as\ a\ general\ pattern|in\ practical\ terms|as\ the\ main\ factor|(?:in\ real\ situations\ )?under\ normal\ conditions
    |alone,\ and\ nothing\ else|and\ nothing\ else|only,\ in\ full|\(a\ related\ (?:idea\ in\ )?\w+(?:\ \w+)?\)|in\ real\ situations|without\ exception|is\ an\ example)\.?$""", re.X)
VOWEL = re.compile(r"\b([Aa]) (?=(?:[aei][a-z]{2,}|ox|oc|opinion|order|offer|old|oil|open|other|office|ounce|orange|oral|umbrella|uncle|under|unknown|unsafe|unusual|8|11\b|18\b|8\d))(?!(?:eu|uni|use|one|and\b|are\b|is\b|in\b|if\b|it\b|as\b|at\b|its\b|equals\b|exceeds\b|affects\b|increases\b|influences\b|into\b))")


def grammar(text):
    text = re.sub(r"\bis (converts|occurs|happens|uses|gives|makes|shows|contains) ", r"\1 ", text)
    text = re.sub(r",? \?\?", " ?", text)
    text = re.sub(r"(\w) ,(?= )", r"\1,", text)
    return text


def an(text):
    return VOWEL.sub(lambda m: m[1] + "n ", text)


def upper(text):
    # x, pH, sqrt(4) and code keep their small letter
    return text[0].upper() + text[1:] if re.match(r"(?!sqrt|sin|cos|tan|log|print|int )[a-z]{2,}(?![A-Z=(\d_])(?! ?[=/^])|a (?=[a-z])", text) else text


def stem(text):
    before = None
    while before != text:
        before = text
        text = LABEL.sub("", text, 1).strip()
        text = OPENER.sub("", text, 1).strip()
    if before and text:
        text = upper(text)
    text = TAIL_LABEL.sub("", text).strip()
    text = re.sub(r"^(?:\w+ )*strategy drill \d+: |^Speed distance time: |^Calculate: ", "", text)
    text = upper(re.sub(r" in setup \d+\b", "", text))
    return an(grammar(text))


# Words hung on the end of a choice only to make it longer
FILLER = re.compile(r"(?: (?:as applied in the case above|given the facts presented|in everyday practice|in the Ethiopian context|in most situations)| exactly,| surely(?: always)?)+(\.?)$")


def option(text):
    text = FILLER.sub(r"\1", text)
    cut = TAIL.sub("", text).strip()
    return cut if cut and len(cut) > 1 else text


def why(text, answer=""):
    text = LABEL.sub("", text).strip()
    m = re.match(r"(?P<a>.{1,60}?)\. Step(?:s/result)?: (?P<s>.+)$", text, re.S)
    if m and len(m["a"].split()) <= 4:
        text = m["s"]
    text = re.sub(r"\bSteps?(?:/result)?: ", "", text)
    text = re.sub(r"^The correct statement is: (.+?)\. Review .+ notes above\.$", r"\1.", text)
    text = re.sub(r"^Correct: ", "", text)
    text = re.sub(r"^Correct point: (.+?) Other statements describe different concepts\.$", r"\1", text)
    text = re.sub(r"^This example shows (.+?) because (.+)$", r"\1 means \2", text)
    m = re.match(r"(.{1,60}?)\.: (.+)$", text, re.S)
    if m:
        text = m[2]
    return an(grammar(upper(text)))


# In these questions three options were so silly that nobody could pick them
SILLY = {
    r"People in (.+) refused to work together at all": "The project in {0} ended before it had any result",
    r"Visitors to (.+) built a large factory there": "The project in {0} was planned and paid for by the government",
    r"A community project in (.+) caused a serious problem": "People in {0} asked others to solve the problem for them",
    r"Local problems in (.+) can never be solved": "The problem in {0} was not a serious one",
    r"Young people in (.+) should avoid community work": "Projects like the one in {0} help only the people who start them",
    r"Only government workers can solve problems in (.+)": "A project like the one in {0} needs a lot of money before it can start",
    r"The change happened on a Monday morning": "The change cost no money at all",
    r"(.+) every yesterday": "to {0}",
}


def better_options(q):
    for i in range(2, 6):
        for old, new in SILLY.items():
            m = re.fullmatch(old + r"(\.?)", q[i])
            if m and "ABCD"[i - 2] != q[6]:
                q[i] = new.format(*m.groups()) + m.groups()[-1]
