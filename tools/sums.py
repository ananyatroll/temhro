"""Makes the sums of the lessons from the tables in tools/sums, so that every answer is calculated and every number is a likely one.

A line is: name | question | calculation | unit | formula | condition. {L=20..400/10} in the question stands for a number from 20 to 400
in steps of 10. The wrong options are what a student gets with a typical slip: dividing instead of multiplying, forgetting a square.
"""
import ast
import math
import random
import re
from pathlib import Path

HERE = Path(__file__).resolve().parent / "sums"
FUNCTIONS = {n: getattr(math, n) for n in ("sqrt", "log2", "log10", "ceil", "floor", "tan", "acos", "sin", "radians", "exp")} | {"ln": math.log, "pi": math.pi, "abs": abs, "round": round}
NUMBER = r"-?\d+(?:\.\d+)?"
HOLE = re.compile(rf"\{{(\w+)=(?:({NUMBER})\.\.({NUMBER})/({NUMBER})|([\d|]+))\}}")
UP = str.maketrans("0123456789-", "⁰¹²³⁴⁵⁶⁷⁸⁹⁻")
SHARE = re.compile(r"probab|proportion|rho|reflection|lerner|markup|mpc")


def tables():
    """set -> [name, question, calculation, unit, formula, condition]"""
    out = {}
    for path in sorted(HERE.glob("*.txt")):
        for line in path.read_text().splitlines():
            if line.startswith("#"):
                sets = [s if s.startswith("Grade") else f"Course_{s}" for s in re.split(r", *", line[2:].strip())]
            elif line.strip():
                parts = [p.strip() for p in re.split(r" \| ?", line)]
                for s in sets:
                    out.setdefault(s, []).append((parts + [""])[:6])
    return out


def plain(value, like=None):
    """A number as a book prints it: four figures are enough."""
    if like is not None and float(like).is_integer() and abs(value) >= 10:
        value = round(value)
    if abs(value - round(value)) < 1e-9 * max(1, abs(value)):
        return f"{round(value):,}"
    if abs(value) >= 1000:
        return f"{round(value):,}"
    if abs(value) < 1e-3:
        digits = 3 - math.floor(math.log10(abs(value)))
        return f"{value:.{digits}f}".rstrip("0")
    return f"{float(f'{value:.4g}'):,.10g}"


def shown(node, numbers, inside=0):
    """The calculation with the numbers put in."""
    show = lambda n, level: shown(n, numbers, level)
    if isinstance(node, ast.Constant):
        return "10⁻⁷" if node.value == 1e-7 else "10⁻⁸" if node.value == 1e-8 else "10⁻⁶" if node.value == 1e-6 else plain(node.value)
    if isinstance(node, ast.Name):
        if node.id == "pi":
            return "π"
        value = plain(numbers[node.id])
        return f"({value})" if value.startswith("-") and inside else value
    if isinstance(node, ast.UnaryOp):
        text = f"-{show(node.operand, 2)}"
        return f"({text})" if inside > 1 else text
    if isinstance(node, ast.Call):
        name = node.func.id
        if name in ("ceil", "round"):
            return show(node.args[0], inside)
        if name == "abs":
            return f"|{show(node.args[0], 0)}|"
        if name == "sqrt" and isinstance(node.args[0], (ast.Name, ast.Constant)):
            return f"√{show(node.args[0], 0)}"
        name = {"sqrt": "√", "exp": "e^", "radians": "", "floor": "", "log2": "log₂", "log10": "log₁₀"}.get(name, name)
        return f"{name}({show(node.args[0], 0)})" if name else show(node.args[0], inside)
    left, right, op = node.left, node.right, type(node.op)
    if op is ast.Pow:
        power = show(right, 0)
        base = show(left, 3)
        return f"{base}{power.translate(UP)}" if re.fullmatch(r"-?\d+", power) else f"{base}^{power if re.fullmatch(r'[\w.]+', power) else f'({power})'}"
    sign, level = {ast.Add: ("+", 1), ast.Sub: ("-", 1), ast.Mult: ("×", 2), ast.Div: ("/", 2)}[op]
    text = f"{show(left, level)} {sign} {show(right, level + (op in (ast.Sub, ast.Div)) * .5)}"
    return f"({text})" if level < inside else text


def slips(tree):
    """The same calculation with one mistake in it."""
    spots = [n for n in ast.walk(tree) if isinstance(n, ast.BinOp)]
    swap = {ast.Mult: ast.Div, ast.Div: ast.Mult, ast.Add: ast.Sub, ast.Sub: ast.Add, ast.Pow: ast.Mult}
    for spot in spots:
        old = spot.op
        spot.op = swap[type(old)]()
        yield tree
        spot.op = old
        for side in ("left", "right"):  # leaves one number out
            part, neutral = getattr(spot, side), 0 if isinstance(old, (ast.Add, ast.Sub)) else 1
            if isinstance(old, ast.Div) and side == "left":
                continue
            setattr(spot, side, ast.Constant(neutral))
            yield tree
            setattr(spot, side, part)


def value_of(tree, numbers):
    try:
        value = eval(compile(ast.fix_missing_locations(ast.Expression(tree)), "sum", "eval"), {"__builtins__": {}}, FUNCTIONS | numbers)
        return value if isinstance(value, (int, float)) and math.isfinite(value) else None
    except (ArithmeticError, ValueError):
        return None


def sums(table, count, seed):
    """[name, question, four options, letter, explanation, answer] for one line of a table."""
    name, text, calculation, unit, formula, condition = table
    rand, seen, out = random.Random(f"{seed} {name}"), set(), []
    tree = ast.parse(calculation, mode="eval").body
    for _ in range(4000):
        if len(out) == count:
            break
        numbers = {}
        for key, low, high, step, some in HOLE.findall(text):
            if some:
                numbers[key] = int(rand.choice(some.split("|")))
            else:
                n = float(low) + float(step) * rand.randint(0, round((float(high) - float(low)) / float(step)))
                numbers[key] = round(n) if float(n).is_integer() else round(n, 4)
        if condition and not eval(condition, {"__builtins__": {}}, FUNCTIONS | numbers):
            continue
        question = HOLE.sub(lambda m: "{" + m[1] + "}", text)
        question = re.sub(r"\{(\w+)\}", lambda m: plain(numbers[m[1]]), question)
        question = re.sub(r"\b([Aa]) (?=8|1[18]\b(?!,)|1[18],)", r"\1n ", question)
        question = re.sub(r"(?<![\d.,])1(?=[xXQP]\b|[xX]²|Q²)", "", question)
        answer = value_of(tree, numbers)
        if question in seen or answer is None:
            continue
        seen.add(question)
        if abs(answer - round(answer)) < 1e-9 * max(1, abs(answer)):
            answer = round(answer)
        right = plain(answer)
        whole = isinstance(tree, ast.Call) and tree.func.id in ("ceil", "round", "floor") or unit in ("outputs", "books")
        likely = [v for v in (value_of(t, numbers) for t in slips(tree)) if v is not None] if not whole else []
        rand.shuffle(likely)
        near = [answer - 1, answer + 1, answer + 2, answer * 2] if whole else [answer * f for f in rand.sample([.5, .75, .8, .9, 1.1, 1.2, 1.25, 1.5, 2], 9)]
        options = [right]
        for wrong in likely[:12] + near:
            if len(options) == 4 or len(options) == 3 and wrong in likely:
                continue
            if answer == 0 or not .1 <= abs(wrong / answer) <= 10 or answer > 0 > wrong and not re.search(r"change|balance|gap|rate|value|slope|differ|error|deviat", name):
                continue
            if answer > 0 and wrong >= 100 and answer < 100 and unit == "%" or SHARE.search(name.lower()) and 0 < answer < 1 <= wrong:
                continue
            wrong = plain(wrong, answer)
            if unit == "%" and wrong in ("100", "-100"):
                continue
            if wrong not in options and wrong != "0" and abs(float(wrong.replace(",", "")) - answer) > .02 * abs(answer):
                options.append(wrong)
        if len(options) < 4:
            continue
        rand.shuffle(options)
        letter = "ABCD"[options.index(right)]
        end = lambda v: f"{v}%" if unit == "%" else f"{v} {unit}".strip()
        exact = abs(float(right.replace(",", "")) - answer) < 1e-9 * max(1, abs(answer))
        steps = shown(tree, numbers)
        inner = value_of(tree.args[0], numbers) if whole and isinstance(tree, ast.Call) else answer
        if inner != answer:
            steps, exact = f"{steps} ≈ {plain(inner)}, so the answer", None
        why = f"{formula[0].upper() + formula[1:] if re.match('[a-z]{3}', formula) else formula}. Here: {steps} {'is' if exact is None else '=' if exact else '≈'} {end(right)}."
        out.append([name, question, *map(end, options), letter, why, end(right)])
    return out


if __name__ == "__main__":
    for s, rows in tables().items():
        for row in rows:
            made = sums(row, 16, s)
            print(len(made), s, "|", " | ".join(map(str, made[0][1:-1])) if made else row)
