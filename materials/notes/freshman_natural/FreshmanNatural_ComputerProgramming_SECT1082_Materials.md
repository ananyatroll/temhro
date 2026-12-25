# Freshman Natural Science — Computer Programming (SECT1082) Materials

Simple notes, flashcards, and practice questions for the Ethiopian freshman Computer Programming course, taught with Python. Read the notes first, cover each flashcard answer and say it aloud, then do the MCQs and read every explanation. Code here follows Python 3: `print()` is a function and `/` always gives a float. Older slides sometimes show Python 2 style such as `print x`; in Python 3 write `print(x)`.

## Notes

### Chapter 1: What Is Computer Science and Computation

**Computers and computer science.** Until the 1940s a "computer" was a person paid to do calculations by following exact instructions. Computer science is not mainly the study of machines; it is the study of computation: which problems can be solved by a step-by-step process, how to describe that process, what machines can carry it out, and where the limits are. Edsger Dijkstra compared it to astronomy: astronomy is not really about telescopes, and computer science is not really about computers.

**Computation and programs.** A computation is a sequence of well-defined operations that moves from a starting point to a desired result. A program is a sequence of instructions that specifies how to perform a computation. Ada Lovelace wrote the first computer program in 1843 for Charles Babbage's Analytical Engine, about a century before electronic computers existed in the 1940s. Babbage, called the father of computing, designed the Difference Engine and the Analytical Engine, which could take data, follow operations in sequence, and had memory.

**Fixed and stored programs.** A fixed-program computer can only do the one job built into it. A stored-program computer keeps instructions in memory, so the same machine can run many different programs. Early machines such as IBM's Harvard Mark I were electromechanical, with millions of connections and kilometres of wire, doing only a few additions per second. Boolean logic, named after George Boole, became the basis of digital circuits. Grace Hopper helped develop early compilers and popularised the word "debugging" for removing errors.

**Computational thinking.** This means breaking a problem into smaller parts (decomposition), spotting patterns, ignoring unneeded detail (abstraction), and writing an algorithm: a finite, ordered list of instructions that turns given inputs into the desired output. Computing is used in science, medicine, business, education, banking, telecoms and government services, for example mobile money and university portals in Ethiopia.

### Chapter 2: Programming Languages, Compilers and Execution

**Formal and natural languages.** Natural languages such as Amharic or English are ambiguous, redundant and full of idiom. Formal languages such as Python or mathematics are designed to be exact: every symbol has one meaning. Three ideas describe a formal language. Syntax is the structure: which strings of symbols are well formed, like correct grammar. Static semantics says which well-formed strings actually have meaning, for example `3 / 'abc'` is well formed but meaningless. Semantics is the meaning of a correct statement.

**Machine language and translators.** Computers directly understand only machine language: binary 0s and 1s. Characters are stored as numbers, for example ASCII code 65 is `A`, 97 is `a`, and 48 is `0`; `#FF0000` is a hexadecimal colour code for red. A compiler translates a whole high-level program into machine code before it runs. An interpreter translates and runs the program statement by statement. Low-level languages are close to the machine; high-level languages such as Python are close to human language and hide machine details.

**Python.** Python was created by Guido van Rossum. It is general purpose, high level and interpreted, with a philosophy of readability and few lines of code. Behind the scenes Python first compiles source code to bytecode (saved as `.pyc` files in `__pycache__`), and the Python Virtual Machine executes the bytecode. You can work interactively in the REPL (Read-Evaluate-Print Loop, the `>>>` prompt) for experiments, or write a script file ending in `.py` and run it. Your first program is `print('hello, world')`. C, by contrast, is famous for Unix and systems programming.

**Algorithms, bugs and errors.** An algorithm is a finite list of instructions that, given inputs, produces the desired output and then stops. A bug is an error in a program; debugging is finding and fixing it. A syntax error breaks the language rules and the program will not run. A runtime error (exception) appears while the program is running, such as dividing by zero. A semantic (logic) error lets the program run but do the wrong thing, with no error message. A faulty program may crash, run forever, or finish with a wrong answer. Computers do exactly what they are told, not what the programmer intended.

### Chapter 3: Variables, Data Types and Expressions

**Variables.** A variable is a name that refers to a value, like a labelled box in memory: `x = 3` and `message = 'hello'`. Assignment evaluates the right-hand side first, then stores the result in the variable on the left, so `x = x + 1` increases `x` by one. Variables can be reassigned: after `x = 12.2` then `x = 100`, `x` holds 100. Updating uses `x += 1` (increment) and `x -= 1` (decrement). Choose mnemonic names that aid memory, such as `hours`, `rate` and `pay = hours * rate`, not `x1q3z9ocd`.

**Naming rules and reserved words.** A name must start with a letter or underscore, then contain only letters, numbers and underscores: `spam`, `eggs`, `spam23`, `_speed` are good; `23spam`, `#sign`, `var.12` are bad. Names are case sensitive: `spam`, `Spam` and `SPAM` are three different variables. Reserved words (keywords) such as `if`, `else`, `for`, `while`, `def`, `return`, `import`, `class`, `True`, `False`, `None`, `and`, `or`, `not`, `in`, `is`, `try`, `except`, `pass`, `break`, `continue`, `lambda`, `global` cannot be used as variable names. A named constant such as `PI = 3.14` is a variable whose value should not change, written in capitals by convention. A literal is a value written directly, such as `100000` or `'hello'`; unnamed constants in code are sometimes called magic numbers.

**Expressions and operators.** An expression combines values, variables and operators and evaluates to one value. Arithmetic operators: `+` addition, `-` subtraction, `*` multiplication, `/` division (always float in Python 3), `//` floor division, `%` remainder (modulo), `**` power. Examples: `23 % 5` is 3 because 23 = 4×5 + 3; `4 ** 3` is 64; `99 // 100` is 0; `99 / 100.0` is 0.99. The remainder takes the sign of the divisor, so `-17 % 5` is 3 and `17 % -5` is -3. A statement is an instruction the interpreter executes, such as an assignment or a `print` call. Comments start with `#` and are ignored; they explain code to people.

**Operator precedence.** Python evaluates in this order: parentheses first, then powers, then multiplication, division, floor division and remainder (left to right), then addition and subtraction (left to right). Example: `1 + 2 ** 3 / 4 * 5` becomes `1 + 8 / 4 * 5`, then `1 + 2 * 5`, then 11. Use parentheses and break long expressions into steps so code stays clear.

**Data types.** A type classifies data and tells the interpreter how to use it. `int` holds whole numbers (-14, 0, 100), `float` holds numbers with fractional parts (98.6, 14.0, 0.0), `str` holds a sequence of characters (`'hello'`, `'1 + 3'` is still a string), `bool` holds `True` or `False`, and `complex` holds numbers like `3 + 4j`. Python is dynamically typed: a variable's type can change when it is reassigned, and `type(x)` reports the current type. The `+` operator adds numbers but concatenates strings: `'hello ' + 'there'` is `'hello there'`, while `'hello' + 1` raises a TypeError. Mixing int and float gives a float: the int is converted first, so `1 + 2 * 3 // 4.0 - 5` is -3.0.

**Type conversion.** Built-in functions convert types: `float(42)` is 42.0, `int(3.9)` is 3 (it truncates toward zero), `int('123')` is 123 so `int('123') + 1` is 124, and `str(42)` is `'42'`. Converting a non-numeric string such as `int('abc')` raises a ValueError. Input from the keyboard with `input()` always returns a string, so convert it with `int()` or `float()` before arithmetic.

### Chapter 4: Boolean Expressions, Logic and Functions

**Boolean expressions.** A Boolean expression evaluates to `True` or `False`. Comparison operators: `==` equal, `!=` not equal, `<`, `>`, `<=`, `>=`. Examples: `2 < 3` is True, `3 == 5 - 3` is False, `3 <= 4` is True, `3 >= 4` is False, `4 % 2 == 0` is True. Do not confuse `=` (assignment) with `==` (comparison). Strings compare lexicographically by character codes: `'a' < 'b'` is True, but `'a' < 'A'` is False because `ord('a')` is 97 and `ord('A')` is 65. Also `1 == True` is True but `12 == True` is False.

**Logical operators.** `and`, `or` and `not` combine Boolean expressions: `2 < 3 and 4 > 5` is False; `2 < 3 and True` is True. Precedence is `not` first, then `and`, then `or`, so `a and b or c` means `(a and b) or c`. Truth tables list every combination: `and` is True only when both sides are True; `or` is False only when both sides are False; `not` flips the value. De Morgan's laws: `not (a and b)` equals `(not a) or (not b)`, and `not (a or b)` equals `(not a) and (not b)`. A common error is writing `value > 0 or value <= 10` when `and` is meant for a range check; `value < 0 and value > 10` can never be True.

**Functions.** A function is a named sequence of statements that performs a computation: it takes in data, processes it, and may return a result. Built-in functions come with Python, such as `print()`, `type()`, `int()`, `float()`, `abs(-2)` which is 2, `max(7, 8, 12)` which is 12, `min()`, `len()` and `input()`. User-defined functions are written with `def name(parameters):` followed by an indented body. An argument is the value passed in a call; a parameter is the variable in the definition that receives it. Defining a function does not run it; calling it, for example `hello_twice()`, runs the body. This store-and-reuse pattern lets you call a function many times. `square(3)` can print 9, but `square()` with a missing argument raises a TypeError.

**Modules.** A module is a file containing related functions. `import math` brings in the math module, then `math.sqrt(20)`, `math.exp()`, `math.log()` and `math.cos()` are available; note `math.cos` expects radians. `from math import sqrt` lets you call `sqrt(25)` directly, while `from math import *` imports everything and can cause name clashes. `import turtle as t` gives the module a short alias, and `bob = t.Turtle()` creates a turtle object for drawing.

### Chapter 5: Control Flow and Conditional Execution

**Flow of execution.** Normally statements run one after another (a straight-line program). A function call is a detour: flow jumps into the function, runs its statements, then returns to where it left off. Flowcharts plan programs before coding: an oval for start/end, a rectangle for a process, a parallelogram for input/output, a diamond for a decision, and a connector when the chart continues elsewhere.

**Conditionals.** A conditional checks a test and chooses a block of code. Python uses indentation to mark blocks, where many languages use braces. The simple form is `if condition:` with an indented block. Alternative execution adds `else:` for the False path, for example printing even or odd depending on `x % 2 == 0`. Chained conditionals use `if` / `elif` / `else` to test several cases in order; only the first true branch runs. A grade program is chained: score at least 85 is A, at least 70 is B, at least 50 is C, at least 40 is D, otherwise F. Nested conditionals put one `if` inside another, for example first checking `x > 0` and inside checking `x % 2 == 0` for a positive even number.

**Guarding and truthiness.** Check dangerous conditions before acting: only divide when `divisor != 0`, otherwise the program crashes with ZeroDivisionError. Non-zero numbers count as true in a test, so `if 1:` runs its block and `if 0:` does not; empty strings, empty lists and `None` are false. Floating-point values are approximations, so comparing computed floats with `==` can fail; compare with a small tolerance instead.

### Chapter 6: Iteration, While Loops and Repetition

**Why loops.** Computers repeat identical or similar tasks quickly and without tiring. A repetition structure executes statements again and again. A generic loop tests a condition: if True, run the body once, then test again; if False, stop. The two loop types are `while` and `for`.

**The while loop.** `while condition:` is a pretest loop: it checks before each iteration, so the body may run zero times. To print 1 to 10, start a counter, print it, and increase it inside the loop. An accumulator loop adds numbers, for example summing 1 to 100 into a total that starts at 0. Updating variables with `x = x + 1`, `x += 1` and `x -= 1` drives most loops. Defensive programming means designing code to keep working under unexpected input, for example validating input and checking argument types with `assert`.

**break, continue, pass.** `break` exits the current loop immediately, useful when you only learn halfway through the body that it is time to stop. `continue` skips the rest of the current iteration and moves to the next test. `pass` does nothing; it fills a body that must not be empty, such as an `if` branch you plan to write later. An infinite loop never ends, for example `while True: print('hi')`, or `x = 10` with `while x > 0: x += 1` where the counter moves away from the exit. An off-by-one error loops one time too many or too few, often from using `<=` instead of `<` or forgetting that counting starts at 0.

### Chapter 7: For Loops, Ranges and Advanced Functions

**The for loop and range.** `for variable in range(n):` repeats the body with the loop variable taking each value in turn. `range(5)` gives 0, 1, 2, 3, 4 (0 through n-1). `range(1, 6)` gives 1 to 5 (low through high-1). `range(2, 10, 2)` gives 2, 4, 6, 8 with a step of 2, and a negative step counts down. The accumulator pattern `total = 0`, then `for n in range(1, 6): total += n`, then `print(total)` gives 15. A sentinel loop processes data until a special sentinel value signals the end. Nested loops put a loop inside a loop; the inner loop finishes fully for each outer step, so 3 outer by 4 inner runs the inner body 12 times. In `for letter in 'Python':` with `break` at `'h'`, it prints P, y, t; with `continue` it prints P, y, t, o, n.

**Fruitful and void functions.** Functions break code into independent, reusable, separately debuggable parts (decomposition) and hide details behind a name (abstraction). A void function does something, such as printing a greeting, but returns no value; assigning its result gives the special value `None`, of type NoneType. A fruitful function returns a value with `return`, for example a `maximum(x, y)` that returns the larger number. Print shows a value to the user; return hands a value back to the caller for further use. Code after a `return` in the same block never runs and is called dead code.

**Scope.** A local variable exists only inside its function; a global variable is accessible everywhere. If a function assigns `name = 'Mary Poppins'` locally, the global `name` outside is unchanged. In the classic example a global `num = 6` stays 6 while a local `num` inside a function becomes 18. Best practice is to avoid globals and pass values through parameters and return values.

**Parameters and arguments.** Positional arguments bind in order: first argument to first parameter. Keyword arguments bind by name, so order can change. Optional (default) parameters have a preset value: `def func_name(par1, par2=5): return par1 + par2` gives `func_name(4, 9)` as 13 and `func_name(3)` as 8. A Boolean function returns True or False and hides a complicated test, for example `def is_divisible_by_2(num): return num % 2 == 0`. Preconditions are what must be true before a function runs; postconditions describe its effect afterwards. Common function problems are indentation errors and mismatched parameter names or counts.

### Chapter 8: Recursion and String Manipulation

**Recursion.** Recursion solves a problem by solving smaller versions of the same problem, like a proof by induction. A recursive function calls itself and needs two parts: a base case that stops the calls, and a recursive call on a smaller input. Factorial: `n! = n * (n-1)!` with `0! = 1`, so 5! is 120. Fibonacci numbers 0, 1, 1, 2, 3, 5, 8, 13 follow `f(n) = f(n-1) + f(n-2)`; some slides start the sequence at 1, 1 instead, so always check the base cases given. Missing or unreachable base cases cause infinite recursion, which ends in a RecursionError. A function can also accept an unknown number of parameters with `*params`, collecting them into a tuple: `add(1, 2, 4)` can sum to 7.

**Strings.** A string is a sequence of characters in quotes, `'Hello'` or `"Hello"`. For strings `+` concatenates and `*` repeats: `'ab' * 3` is `'ababab'`. A string of digits such as `'123'` is still a string until converted. Traversal means visiting each character in turn, elegantly with `for letter in 'banana': print(letter)`, or with a while loop and a counter while `ctr < len(fruit)`.

**Indexing, length and slicing.** Indexing with square brackets gets one character; indexes start at 0, so for `fruit = 'banana'`, `fruit[0]` is `'b'`, `fruit[1]` is `'a'`, and `fruit[-1]` is the last character `'a'`. `len('banana')` is 6. Slicing with a colon takes a continuous part: for `s = 'Monty Python'`, `s[0:2]` is `'Mo'`, `s[:2]` is `'Mo'`, `s[8:]` is `'thon'` and `s[:]` is the whole string. The end index is not included. Asking for `zot[5]` when `zot = 'abc'`, or `zot[len(zot)]`, raises IndexError: string index out of range. The last valid index is always `len(s) - 1`.

### Chapter 9: Data Structures — Lists and Sequences

**String methods and searching.** A method is like a function but called on an object with dot syntax. `'Test'.lower()` gives `'test'` and does not change the original string. `word.find('s')` returns the index of the first occurrence, or -1 if absent; it can take start and end positions, as in `word.find('es', 3)`. Counting occurrences and finding the first occurrence are classic loop patterns. The `in` operator tests membership: `'n' in 'banana'` is True and `'seed' in 'banana'` is False. Shared letters between two words can be found by looping over one word and testing `in` the other.

**Data structures and lists.** A data structure is a particular way of organising data so it can be used efficiently. A list is a collection that holds many values in one variable: `marks = [12, 15, 9, 12, 20, 19]`. List constants use square brackets with comma-separated elements; an element can be any object, even another list, as in `[1, [5, 6], 7]`, and `[]` is the empty list. Traversal visits each element: `for i in [5, 4, 3, 2, 1]: print(i)` then prints Blastoff. `len()` returns the number of elements. You can loop over values directly or over indexes with `for i in range(len(car_makers)):` and use `car_makers[i]`.

**List operations and mutability.** Lists support `+` for concatenation (`[1, 2, 3] + [4, 5, 6]` is `[1, 2, 3, 4, 5, 6]`), `*` for repetition (`[0] * 4` is `[0, 0, 0, 0]`), slicing (`a_list[1:3]` gives elements at indexes 1 and 2), indexing from 0, and `in` for membership (`'Ford' in ['Ford', 'Toyota', 'BMW']` is True). Lists are mutable: `friends_cast[0] = 'Monica'` changes the list. Strings are immutable: `my_string[2] = 'X'` raises a TypeError. Assignment of a list copies the reference, not the data: after `got_families = game_of_thrones`, changing `got_families[0]` also changes `game_of_thrones`, because both names point to the same list. This is aliasing; a shallow copy shares inner objects, while a deep copy duplicates everything.

### Chapter 10: Data Structures — Dictionaries and Tuples

**List methods.** `append` adds one element at the end: `t1 = [1, 2]`, `t1.append(3)` makes `[1, 2, 3]`. `insert(index, value)` places a value at a position: `[1, 2]` with `insert(1, 4)` becomes `[1, 4, 2]`, and an index beyond the end simply appends. These methods change the list in place and return `None`, so `t2 = t1.append(3)` leaves `t2` as None. Common debugging traps: `t.append([4])` adds a list as one element, `t = t.append(4)` destroys the list, `t + [4]` builds a new list without changing `t`, and `t + 4` is a TypeError. Passing a list to a function passes a reference, so the function can modify the caller's list.

**Identity versus equality.** `==` tests whether values are equal; `is` tests whether two names refer to the very same object. Two lists `[1, 2]` and `[1, 2]` are equal but not identical, so `a == b` is True and `a is b` is False. Equivalent means same elements; identical means same object.

**Dictionaries.** A dictionary maps keys to values in key-value pairs, like a lookup tag instead of a position. Create one with `{}` or `dict()`, then assign `eng2sp['one'] = 'uno'`. A literal such as `{'one': 'uno', 'two': 'dos', 'three': 'tres'}` stores translations; `item_price['milk'] = 10` then `item_price['milk']` gives 10, while a missing key such as `item_price['sugar']` raises KeyError. Month lengths fit well: `{'January': 31, 'February': 28, 'March': 31}`. Keys can be almost any immutable type, but lists cannot be keys because they are mutable. Looping over a dictionary visits its keys; `for k in eng2sp: print(eng2sp[k])` prints values. Membership tests keys: `'one' in eng2sp` is True, `'uno' in eng2sp` is False. `counts.keys()`, `counts.values()` and `counts.items()` give views of keys, values and pairs. A character-counter histogram counts how often each letter appears by updating a dictionary. Modern Python keeps dictionaries in insertion order, though older slides describe the order as unpredictable; do not rely on order for logic.

**Tuples.** A tuple is an immutable sequence indexed by integers: `t = ('a', 'b', 'c')`, `t1 = ()` is empty, and `(1,)` with a comma is a one-element tuple while `(1)` is just the number 1. Tuple assignment swaps or unpacks values: `a, b = 2, 3`. A function can return several values as a tuple, for example returning `a // b, a % b` for quotient and remainder. Looping with `for key, value in d.items():` unpacks each pair.

### Chapter 11: File Processing, Exceptions and Defensive Programming

**Persistence and files.** Programs so far are transient: their data vanishes when they end. Persistent programs such as operating systems and web servers keep data between runs. Files save data from one computation to the next; the simplest approach is reading and writing text files. Each operating system has its own file system, but Python gives OS-independent access through a file handle returned by `open(filename, mode)`.

**Opening, reading, writing, closing.** Modes: `'r'` read, `'w'` write (creates or overwrites), `'a'` append, `'rb'` and `'wb'` for binary. A text file is a sequence of lines, each ending with a newline. A handle opened for reading can be looped over line by line: `for line in xfile: print(line)`, then `xfile.close()`. Methods include `read()` for the whole file, `readline()` for one line, `readlines()` for a list of lines, `write(s)` for a string and `writelines(l)` for a list. Always close files, or use a `with` block which closes automatically. Opening a missing file for reading raises FileNotFoundError (older slides show IOError Errno 2), and writing where you have no permission raises PermissionError (Errno 13).

**Exceptions.** An exception is a runtime error: something that does not conform to the norm. The traceback shows where it happened. An unhandled exception terminates the program. Handle expected problems with `try:` for risky code and `except ExceptionType:` for the response, for example catching ZeroDivisionError around a ratio, or IOError around opening a file to report that it does not exist. Several `except` blocks can handle different types, `except Type as e` captures the error object, and `finally:` always runs for cleanup. Catch the specific exception you expect; catching the wrong type, such as IOError for a division, does not help. Defensive programming combines guards, `assert` checks of argument types, and exception handling so software keeps functioning under unforeseen circumstances.

**Unit testing.** Test functions with known inputs and expected outputs. The guard `if __name__ == '__main__':` runs test code only when the file is executed directly, not when it is imported as a module. Good habits from the whole course: plan with an algorithm or flowchart, use clear names, test small pieces, read error messages carefully, and remember the computer does exactly what the code says.

### Sets

- A set is an unordered collection of unique values, written with braces: `s = {1, 2, 2, 3}` gives `{1, 2, 3}`. The empty set is `set()`, not `{}`, which is an empty dictionary.
- Membership is fast: `2 in s` is True. Add with `s.add(4)`, remove with `s.discard(1)` (no error if absent) or `s.remove(1)` (error if absent).
- Set algebra mirrors mathematics: union `a | b`, intersection `a & b`, difference `a - b`, symmetric difference `a ^ b`. Sets are not indexed and cannot hold lists or dictionaries, but can hold tuples.
- Use a set to remove duplicates or test membership; use a list when order or duplicates matter, and a dictionary when values are looked up by key.
- Pseudocode is an algorithm written in plain structured language before coding, for example: `read n; total = 0; repeat n times: read x; total = total + x; print total`. Desk-check pseudocode with small inputs before translating it to Python.

### Official module coverage

- Official table of contents checked: No MoSHE freshman common-course module for SECT1082 was found online; it is a harmonised engineering/computing course (3 credit hours, 5 ECTS, Python in the lecture notes checked) covering programming fundamentals, data types, control statements and loops, functions, data structures and file input/output.
- Missing: Python sets were missing from the data-structure notes and are added below; object-oriented programming classes/objects are not in the SECT1082 sources checked and are not presented as a chapter here. Non-official/supplementary: the 11-chapter split is this file's organisation of the app lecture notes, not an official module table of contents.

## Flashcards

1. Q: Define 'factorial'. A: The product n times n-1 down to 1, written n!.
2. Q: Quick trace: with `x = 9`, code prints 'big' if x > 1 else 'small'. What prints? A: 'big'. 9 > 1 is True, so 'big' prints.
3. Q: Quick trace: for `s = 'mekelle'`, what is `s[1:5]`? A: 'ekel'. The slice takes indexes 1 up to but not including 5: 'ekel'.
4. Q: Define 'break'. A: A statement that exits the current loop immediately.
5. Q: Quick trace: the value of `not (11 == 19)` in Python? A: True. 11 == 19 is False, and not flips it to True.
6. Q: Quick trace: for `s = 'addis'`, what is `s[1]`? A: 'd'. Indexing starts at 0, so position 1 of 'addis' is 'd'.
7. Q: Define 'fruitful function'. A: A function that returns a value to its caller with return.
8. Q: Quick trace: the value of `10 - 12` in Python? A: -2. 10 - 12 = -2.
9. Q: Quick trace: nested loops run an outer `for i in range(7):` with inner `for j in range(2):`. How many times does the inner body run in total? A: 14. The inner loop finishes 2 times for each of 7 outer steps: 14.
10. Q: Define 'expression'. A: A combination of values, variables and operators evaluating to one value.
11. Q: Quick trace: the value of `str(56) + '5'` in Python? A: '565'. str(56) is '56', and + concatenates '5' to give '565'.
12. Q: Quick trace: for `t = (10, 11)`, what is `len(t)`? A: 2. The tuple has two elements.
13. Q: Define 'flowchart'. A: A diagram planning a program with shapes for process and decision.
14. Q: Quick trace: the value of `11 < 7 and 7 > 5` in Python? A: False. Left side is False and right side is True; and needs both True, giving False.
15. Q: Quick trace: a function is defined as `def f(n): return n * 10`. What is `f(5)`? A: 50. f(5) returns 5 × 10 = 50.
16. Q: Define 'algorithm'. A: A finite ordered list of instructions turning given inputs into a desired output.
17. Q: Quick trace: with `x = 0`, an if-else prints 'even' when x % 2 == 0 and 'odd' otherwise. What prints? A: 'even'. 0 % 2 is 0, so the 'even' branch runs.
18. Q: Quick trace: the value of `str(53) + '5'` in Python? A: '535'. str(53) is '53', and + concatenates '5' to give '535'.
19. Q: Define 'built-in function'. A: A function provided with Python, such as print or len.
20. Q: Quick trace: a recursive countdown prints n then calls itself with n-1 until 0. Starting at 8, how many numbers print? A: 8. It prints 8 down to 1, which is 8 numbers.
21. Q: Quick trace: after `t = [17, 4]` then `t.append(21)`, what is `t`? A: [17, 4, 21]. append adds 21 at the end, giving [17, 4, 21].
22. Q: Define 'insert'. A: A list method placing a value at a chosen index position.
23. Q: Quick trace: is `'s' in 'student'` True or False in Python? A: True. 's' appears in 'student', so in gives True.
24. Q: Quick trace: for `s = 'genna'`, what is `s[0:1]`? A: 'g'. The slice takes indexes 0 up to but not including 1: 'g'.
25. Q: Define 'debugging'. A: Finding and fixing errors in a program.
26. Q: Quick trace: what list does `list(range(6, 10))` give in Python? A: [6, 7, 8, 9]. range starts at 6 and stops before 10.
27. Q: Quick trace: the value of `26 != 13` in Python? A: True. 26 != 13 is True.
28. Q: Define 'modulo'. A: The remainder after division, written with the % operator.
29. Q: Quick trace: `max(4, 10, 14)` in Python? A: 14. max returns the largest argument, 14.
30. Q: Quick trace: for `t = (14, 6, 20)`, what is `t[2]`? A: 20. Index 2 holds the third element, 20.
31. Q: Define 'equality'. A: Whether two values are equal, tested with ==.
32. Q: Quick trace: what list does `list(range(9, 15))` give in Python? A: [9, 10, 11, 12, 13, 14]. range starts at 9 and stops before 15.
33. Q: Quick trace: after `x = 15` then `x = x + 10`, what is `x`? A: 25. The right side uses the old x: 15 + 10 = 25, stored back in x.
34. Q: Define 'postcondition'. A: The effect a function guarantees after it finishes.
35. Q: Quick trace: the value of `55 // 3` in Python? A: 18. Floor division: 55 // 3 = 18, discarding the remainder 1.
36. Q: Quick trace: for `s = 'timket'`, what is `s[2]`? A: 'm'. Indexing starts at 0, so position 2 of 'timket' is 'm'.
37. Q: Define 'precondition'. A: What must be true before a function runs correctly.
38. Q: Quick trace: the value of `23 + 13` in Python? A: 36. 23 + 13 = 36.
39. Q: Quick trace: for `s = 'fasika'`, what is `s[3:4]`? A: 'i'. The slice takes indexes 3 up to but not including 4: 'i'.
40. Q: Define 'persistence'. A: Data surviving after a program ends, usually in files.
41. Q: Quick trace: the value of `4 + 2 * 2` in Python? A: 8. Multiplication first: 2×2 = 4, then 4 + 4 = 8.
42. Q: Quick trace: the value of `29 != 16` in Python? A: True. 29 != 16 is True.
43. Q: Define 'comment'. A: Text after # that Python ignores, written to explain code to people.
44. Q: Quick trace: the value of `82 % 5` in Python? A: 2. 82 = 16×5 + 2, so the remainder is 2.
45. Q: Quick trace: for `t = (2, 8)`, what is `len(t)`? A: 2. The tuple has two elements.
46. Q: Define 'local variable'. A: A variable accessible only inside its own function.
47. Q: Quick trace: the value of `3 + 5` in Python? A: 8. 3 + 5 = 8.
48. Q: Quick trace: the value of `6 + 7 * 2` in Python? A: 20. Multiplication first: 7×2 = 14, then 6 + 14 = 20.
49. Q: Define 'traversal'. A: Visiting each element of a sequence in turn to process it.
50. Q: Quick trace: `print(type(14 // 2))` show in Python 3? A: <class 'int'>. Floor division of two ints gives an int.
51. Q: Quick trace: a function returns `a // b, a % b` with a = 28 and b = 4. What tuple is returned? A: (7, 0). Quotient 7 and remainder 0 form the tuple (7, 0).
52. Q: Define 'floor division'. A: Division rounded down to a whole number, written //.
53. Q: Quick trace: a function is defined as `def g(n, m=9): return n + m`. What is `g(11)`? A: 20. The default m = 9 is used, so 11 + 9 = 20.
54. Q: Quick trace: the value of `34 / 9` in Python 3, rounded to 4 decimal places? A: 3.7778. True division always gives a float: 34 / 9 is about 3.7778.
55. Q: Define 'empty string'. A: A string with no characters, written ''.
56. Q: Quick trace: after `t = [17, 8]` then `t.append(25)`, what is `t`? A: [17, 8, 25]. append adds 25 at the end, giving [17, 8, 25].
57. Q: Quick trace: the value of `6 + 8 * 2` in Python? A: 22. Multiplication first: 8×2 = 16, then 6 + 16 = 22.
58. Q: Define 'static semantics'. A: The rules saying which well-formed strings actually have meaning.
59. Q: Quick trace: `[13, 14] + [27]` in Python? A: [13, 14, 27]. + concatenates lists into a new list [13, 14, 27].
60. Q: Quick trace: the value of `19 // 11` in Python? A: 1. Floor division: 19 // 11 = 1, discarding the remainder 8.
61. Q: Define 'transient program'. A: A program whose data vanishes when it finishes running.
62. Q: Quick trace: for `s = 'akaki'`, what is `s[0:5]`? A: 'akaki'. The slice takes indexes 0 up to but not including 5: 'akaki'.
63. Q: Quick trace: `'science' + 's'` in Python? A: 'sciences'. + concatenates, giving 'sciences'.
64. Q: Define 'high-level language'. A: A language close to human language that hides machine details.
65. Q: Quick trace: after `t = [3, 14]` then `t[0] = 17`, what is `t`? A: [17, 14]. Lists are mutable, so index 0 becomes 17: [17, 14].
66. Q: Quick trace: with `x = 10`, code prints 'big' if x > 1 else 'small'. What prints? A: 'big'. 10 > 1 is True, so 'big' prints.
67. Q: Define 'abstraction'. A: Hiding detail and keeping only what matters for the task.
68. Q: Quick trace: the value of `-28 % 5` in Python? A: 2. The remainder takes the sign of the divisor: -28 = -6×5 + 2.
69. Q: Quick trace: the value of `-22 % 5` in Python? A: 3. The remainder takes the sign of the divisor: -22 = -5×5 + 3.
70. Q: Define 'decrement'. A: Decreasing a variable value, commonly by one with -=.
71. Q: Quick trace: with `x = 7`, an if-else prints 'even' when x % 2 == 0 and 'odd' otherwise. What prints? A: 'odd'. 7 % 2 is 1, so the 'odd' branch runs.
72. Q: Quick trace: `[8, 6] + [14]` in Python? A: [8, 6, 14]. + concatenates lists into a new list [8, 6, 14].
73. Q: Define 'IndexError'. A: The error raised when an index is outside a sequence.
74. Q: Quick trace: the value of `-13 // 4` in Python? A: -4. Floor division rounds down: -13 // 4 = -4.
75. Q: Quick trace: after `x = 4` then `x = x + 7`, what is `x`? A: 11. The right side uses the old x: 4 + 7 = 11, stored back in x.
76. Q: Define 'unit testing'. A: Checking functions with known inputs and expected outputs.
77. Q: Quick trace: the value of `not (2 == 11)` in Python? A: True. 2 == 11 is False, and not flips it to True.
78. Q: Quick trace: the value of `4 - 2` in Python? A: 2. 4 - 2 = 2.
79. Q: Define 'named constant'. A: A named value that should not change, written in capitals by convention.
80. Q: Quick trace: which term means: a copy that shares inner objects with the original? A: shallow copy. That definition describes shallow copy.
81. Q: Quick trace: after `t = [4, 6]` then `t.append(10)`, what is `t`? A: [4, 6, 10]. append adds 10 at the end, giving [4, 6, 10].
82. Q: Define 'recursion'. A: Solving a problem through smaller versions of the same problem.
83. Q: Quick trace: with `x = 1`, a while loop runs while `x < 16` and adds 2 to x each time. What is x when the loop ends? A: 17. The loop stops at the first x not below 16, which is 17.
84. Q: Quick trace: which term means: a parameter with a preset value used when no argument is given? A: default parameter. That definition describes default parameter.
85. Q: Define 'exponentiation'. A: Raising a number to a power, written with `**`.
86. Q: Quick trace: after `x = 19` then `y = 7` then `x, y = y, x`, what is `x`? A: 7. Tuple assignment swaps the values, so x receives the old y, 7.
87. Q: Quick trace: a function returns `a // b, a % b` with a = 14 and b = 9. What tuple is returned? A: (1, 5). Quotient 1 and remainder 5 form the tuple (1, 5).
88. Q: Define 'None'. A: The special value returned when a function returns nothing.
89. Q: Quick trace: after `hours = 7` then `rate = 2` then `pay = hours * rate`, what is `pay`? A: 14. pay = 7 × 2 = 14.
90. Q: Quick trace: a function is defined as `def g(n, m=3): return n + m`. What is `g(11)`? A: 14. The default m = 3 is used, so 11 + 3 = 14.
91. Q: Define 'list'. A: A mutable collection holding many values in one variable.
92. Q: Quick trace: the value of `8 + 2` in Python? A: 10. 8 + 2 = 10.
93. Q: Quick trace: the value of `11 * 7` in Python? A: 77. 11 * 7 = 77.
94. Q: Define 'deep copy'. A: A copy that duplicates the object and everything inside it.
95. Q: Quick trace: which definition best fits 'mnemonic name'? A: a variable name chosen as a memory aid for what it stores. Mnemonic name: a variable name chosen as a memory aid for what it stores.
96. Q: Quick trace: with `x = 11`, a while loop runs while `x < 17` and adds 2 to x each time. What is x when the loop ends? A: 17. The loop stops at the first x not below 17, which is 17.
97. Q: Define 'IndentationError'. A: The error raised when block indentation is inconsistent.
98. Q: Quick trace: the value of `4 ** 3` in Python? A: 64. 4 to the power 3 is 64.
99. Q: Quick trace: for `s = 'gondar'`, what is `s[0:4]`? A: 'gond'. The slice takes indexes 0 up to but not including 4: 'gond'.
100. Q: Define 'dictionary'. A: A mapping from keys to values in key-value pairs.
101. Q: Quick trace: for `s = 'kolfe'`, what is `s[-1]`? A: 'e'. Index -1 is the last character, 'e'.
102. Q: Quick trace: which term means: an argument bound to a parameter by its order in the call? A: positional argument. That definition describes positional argument.
103. Q: Define 'guard condition'. A: A check preventing a dangerous operation such as dividing by zero.
104. Q: Quick trace: the value of `73 / 11` in Python 3, rounded to 4 decimal places? A: 6.6364. True division always gives a float: 73 / 11 is about 6.6364.
105. Q: Quick trace: a function is defined as `def g(n, m=7): return n + m`. What is `g(14, 10)`? A: 24. The given argument overrides the default: 14 + 10 = 24.
106. Q: Define 'iteration'. A: Repeating a set of statements, usually with a loop.
107. Q: Quick trace: `print(type(9 // 2))` show in Python 3? A: <class 'int'>. Floor division of two ints gives an int.
108. Q: Quick trace: the value of `14 * 10` in Python? A: 140. 14 * 10 = 140.
109. Q: Define 'truthiness'. A: Whether a value counts as true or false in a test.
110. Q: Quick trace: the value of `3 <= 28` in Python? A: True. 3 <= 28 is True.
111. Q: Quick trace: the value of `28 >= 28` in Python? A: True. 28 >= 28 is True.
112. Q: Define 'interpreter'. A: A translator that converts and runs a program statement by statement.
113. Q: Quick trace: the value of `(12 + 6) * 4` in Python? A: 72. Parentheses first: 12+6 = 18, then ×4 = 72.
114. Q: Quick trace: the value of `1 != 19` in Python? A: True. 1 != 19 is True.
115. Q: Define 'ValueError'. A: The error raised when a value has the right type but bad content.
116. Q: Quick trace: after `x = 29` then `x = x + 11`, what is `x`? A: 40. The right side uses the old x: 29 + 11 = 40, stored back in x.
117. Q: Quick trace: which definition best fits 'except block'? A: the block that handles a specified exception type. Except block: the block that handles a specified exception type.
118. Q: Define 'while loop'. A: A pretest loop that checks its condition before each iteration.
119. Q: Quick trace: for `t = (28, 8, 36)`, what is `t[2]`? A: 36. Index 2 holds the third element, 36.
120. Q: Quick trace: after `x = 26` then `x += 8` then `x -= 1`, what is `x`? A: 33. x becomes 34, then decreases by 1 to 33.
121. Q: Define 'parameter'. A: A variable in a function definition that receives an argument.
122. Q: Quick trace: the value of `str(23) + '5'` in Python? A: '235'. str(23) is '23', and + concatenates '5' to give '235'.
123. Q: Quick trace: for `s = 'library'`, what is `s[2:6]`? A: 'brar'. The slice takes indexes 2 up to but not including 6: 'brar'.
124. Q: Define 'infinite loop'. A: A loop whose condition never becomes false, so it never ends.
125. Q: Quick trace: after `t = [11, 4]` then `t.append(15)`, what is `t`? A: [11, 4, 15]. append adds 15 at the end, giving [11, 4, 15].
126. Q: Quick trace: the value of `9 > 10` in Python? A: False. 9 > 10 is False.
127. Q: Define 'module'. A: A file containing a collection of related functions.
128. Q: Quick trace: the value of `67 // 7` in Python? A: 9. Floor division: 67 // 7 = 9, discarding the remainder 4.
129. Q: Quick trace: which term means: a function calling itself on a smaller input? A: recursive call. That definition describes recursive call.
130. Q: Define 'NameError'. A: The error raised when using a name that is not defined.
131. Q: Quick trace: the value of `70 % 4` in Python? A: 2. 70 = 17×4 + 2, so the remainder is 2.
132. Q: Quick trace: `print(type(13 / 2))` show in Python 3? A: <class 'float'>. / always gives a float, even when the result is whole.
133. Q: Define 'bug'. A: An error in a program that makes it behave wrongly.
134. Q: Quick trace: the value of `37 * 10` in Python? A: 370. 37 * 10 = 370.
135. Q: Quick trace: with `x = 19`, an if-else prints 'even' when x % 2 == 0 and 'odd' otherwise. What prints? A: 'odd'. 19 % 2 is 1, so the 'odd' branch runs.
136. Q: Define 'operator precedence'. A: The order in which operators are evaluated in an expression.
137. Q: Quick trace: for `s = 'lalibela'`, what is `s[0:8]`? A: 'lalibela'. The slice takes indexes 0 up to but not including 8: 'lalibela'.
138. Q: Quick trace: the value of `float(35)` in Python? A: 35. float() converts the integer 35 to 35.
139. Q: Define 'statement'. A: An instruction the interpreter executes, such as assignment or print.
140. Q: Quick trace: after `t = [4, 14]` then `t.insert(1, 18)`, what is `t`? A: [4, 18, 14]. insert places 18 at index 1, giving [4, 18, 14].
141. Q: Quick trace: the value of `70 / 4` in Python 3, rounded to 4 decimal places? A: 17.5. True division always gives a float: 70 / 4 is about 17.5.
142. Q: Define 'fixed-program computer'. A: A machine built to do only the one job wired into it.
143. Q: Quick trace: after `hours = 11` then `rate = 6` then `pay = hours * rate`, what is `pay`? A: 66. pay = 11 × 6 = 66.
144. Q: Quick trace: the value of `(7 + 6) * 5` in Python? A: 65. Parentheses first: 7+6 = 13, then ×5 = 65.
145. Q: Define 'dynamic typing'. A: A system where a variable type can change at runtime.
146. Q: Quick trace: a recursive countdown prints n then calls itself with n-1 until 0. Starting at 2, how many numbers print? A: 2. It prints 2 down to 1, which is 2 numbers.
147. Q: Quick trace: after `t = [14, 6]` then `t[0] = 20`, what is `t`? A: [20, 6]. Lists are mutable, so index 0 becomes 20: [20, 6].
148. Q: Define 'compiler'. A: A translator that converts a whole program to machine code before running.
149. Q: Quick trace: which term means: a function-like operation called on a string with dot syntax? A: string method. That definition describes string method.
150. Q: Quick trace: the value of `20 * 8` in Python? A: 160. 20 * 8 = 160.
151. Q: Define 'reserved word'. A: A keyword such as if or while that cannot name a variable.
152. Q: Quick trace: with `x = 7`, a while loop runs while `x < 22` and adds 2 to x each time. What is x when the loop ends? A: 23. The loop stops at the first x not below 22, which is 23.
153. Q: Quick trace: the value of `4 >= 4` in Python? A: True. 4 >= 4 is True.
154. Q: Define 'complex number'. A: A number with real and imaginary parts such as 3 + 4j.
155. Q: Quick trace: which definition best fits 'comment'? A: text after # that Python ignores, written to explain code to people. Comment: text after # that Python ignores, written to explain code to people.
156. Q: Quick trace: after `x = 24` then `x = x + 4`, what is `x`? A: 28. The right side uses the old x: 24 + 4 = 28, stored back in x.
157. Q: Define 'formal language'. A: A language designed to be exact, with one meaning per symbol.
158. Q: Quick trace: the value of `24 - 7` in Python? A: 17. 24 - 7 = 17.
159. Q: Quick trace: the value of `18 - 7` in Python? A: 11. 18 - 7 = 11.
160. Q: Define 'syntax error'. A: An error breaking language structure rules so the program will not run.
161. Q: Quick trace: the value of `6 + 5 ** 2` in Python? A: 31. Power first: 5**2 = 25, then 6 + 25 = 31.
162. Q: Quick trace: the value of `11 * 3 - 6` in Python? A: 27. Multiplication first: 11×3 = 33, then minus 6 gives 27.
163. Q: Define 'ASCII'. A: A code assigning numbers to characters, such as 65 for capital A.
164. Q: Quick trace: which term means: a count of how often each item occurs, often kept in a dictionary? A: histogram. That definition describes histogram.
165. Q: Quick trace: after `t = [4, 8]` then `t.insert(1, 12)`, what is `t`? A: [4, 12, 8]. insert places 12 at index 1, giving [4, 12, 8].
166. Q: Define 'nested loop'. A: A loop placed inside another loop, running fully each outer step.
167. Q: Quick trace: after `x = 25` then `x = x + 2`, what is `x`? A: 27. The right side uses the old x: 25 + 2 = 27, stored back in x.
168. Q: Quick trace: the value of `6 + 7` in Python? A: 13. 6 + 7 = 13.
169. Q: Define 'indentation'. A: Leading spaces that mark blocks of code in Python.
170. Q: Quick trace: after `x = 23` then `x += 8` then `x -= 1`, what is `x`? A: 30. x becomes 31, then decreases by 1 to 30.
171. Q: Quick trace: after `a = [12, 13]` then `b = a` then `b[0] = 99`, what is `a[0]`? A: 99. b is an alias for the same list, so changing b[0] changes a[0] to 99.
172. Q: Define 'program'. A: A sequence of instructions that specifies how to perform a computation.
173. Q: Quick trace: with `x = 10`, code prints 'big' if x > 4 else 'small'. What prints? A: 'big'. 10 > 4 is True, so 'big' prints.
174. Q: Quick trace: the value of `28 // 5` in Python? A: 5. Floor division: 28 // 5 = 5, discarding the remainder 3.
175. Q: Define 'default parameter'. A: A parameter with a preset value used when no argument is given.
176. Q: Quick trace: which definition best fits 'truthiness'? A: whether a value counts as true or false in a test. Truthiness: whether a value counts as true or false in a test.
177. Q: Quick trace: which definition best fits 'equality'? A: whether two values are equal, tested with ==. Equality: whether two values are equal, tested with ==.
178. Q: Define 'KeyError'. A: The error raised when a dictionary key does not exist.
179. Q: Quick trace: the value of `8 - 7` in Python? A: 1. 8 - 7 = 1.
180. Q: Quick trace: in Python, `type(())` reports which type name? A: tuple. () is a value of type tuple.
181. Q: Define 'semantic error'. A: A logic error where the program runs but does the wrong thing.
182. Q: Quick trace: the value of `5 * 4 - 4` in Python? A: 16. Multiplication first: 5×4 = 20, then minus 4 gives 16.
183. Q: Quick trace: after `t = [10, 4]` then `t[0] = 14`, what is `t`? A: [14, 4]. Lists are mutable, so index 0 becomes 14: [14, 4].
184. Q: Define 'aliasing'. A: Two names referring to the same object, so changes show in both.
185. Q: Quick trace: a for loop prints each letter of 'ethiopia' but continues (skips) when the letter is 'a'. What is printed, joined together? A: 'ethiopi'. continue skips every 'a', leaving 'ethiopi'.
186. Q: Quick trace: the value of `int('50') + 1` in Python? A: 51. int('50') is 50, plus 1 gives 51.
187. Q: Define 'histogram'. A: A count of how often each item occurs, often kept in a dictionary.
188. Q: Quick trace: which definition best fits 'tuple assignment'? A: unpacking or swapping values such as a, b = 2, 3. Tuple assignment: unpacking or swapping values such as a, b = 2, 3.
189. Q: Quick trace: the value of `20 == 19` in Python? A: False. 20 == 19 is False.
190. Q: Define 'semantics'. A: The meaning associated with a correct statement in a language.
191. Q: Quick trace: the value of `(9 + 4) * 2` in Python? A: 26. Parentheses first: 9+4 = 13, then ×2 = 26.
192. Q: Quick trace: after `x = 26` then `x = x + 10`, what is `x`? A: 36. The right side uses the old x: 26 + 10 = 36, stored back in x.
193. Q: Define 'bool'. A: The type holding only True or False.
194. Q: Quick trace: after `t = [13, 10]` then `t.append(23)`, what is `t`? A: [13, 10, 23]. append adds 23 at the end, giving [13, 10, 23].
195. Q: Quick trace: after `x = 27` then `x = x + 3`, what is `x`? A: 30. The right side uses the old x: 27 + 3 = 30, stored back in x.
196. Q: Define 'flow of execution'. A: The order in which statements run in a program.
197. Q: Quick trace: `[12, 4] + [16]` in Python? A: [12, 4, 16]. + concatenates lists into a new list [12, 4, 16].
198. Q: Quick trace: a function is defined as `def g(n, m=2): return n + m`. What is `g(6)`? A: 8. The default m = 2 is used, so 6 + 2 = 8.
199. Q: Define 'runtime error'. A: An error that appears while the program is already running.
200. Q: Quick trace: a function is defined as `def g(n, m=6): return n + m`. What is `g(13)`? A: 19. The default m = 6 is used, so 13 + 6 = 19.
201. Q: Quick trace: which definition best fits 'computational thinking'? A: decomposition, pattern spotting, abstraction and algorithm design for problems. Computational thinking: decomposition, pattern spotting, abstraction and algorithm design for problems.
202. Q: Define 'RecursionError'. A: The error raised when recursion goes too deep without stopping.
203. Q: Quick trace: after `hours = 9` then `rate = 9` then `pay = hours * rate`, what is `pay`? A: 81. pay = 9 × 9 = 81.
204. Q: Quick trace: the value of `6 + 8 * 6` in Python? A: 54. Multiplication first: 8×6 = 48, then 6 + 48 = 54.
205. Q: Define 'input function'. A: A built-in reading a line from the keyboard as a string.
206. Q: Quick trace: for `s = 'woreda'`, what is `s[2]`? A: 'r'. Indexing starts at 0, so position 2 of 'woreda' is 'r'.
207. Q: Quick trace: `max(8, 3, 11)` in Python? A: 11. max returns the largest argument, 11.
208. Q: Define 'lexicographic order'. A: String ordering by character codes from the first character.
209. Q: Quick trace: for `t = (16, 4)`, what is `len(t)`? A: 2. The tuple has two elements.
210. Q: Quick trace: with `x = 2`, a nested test prints 'positive even' only when x > 0 and x % 2 == 0, else 'other'. What prints? A: 'positive even'. x = 2 meets both conditions, so 'positive even' prints.
211. Q: Define 'append'. A: A list method adding one element at the end in place.
212. Q: Quick trace: for `t = (2, 4, 6)`, what is `t[2]`? A: 6. Index 2 holds the third element, 6.
213. Q: Quick trace: with `x = 1`, a while loop runs while `x < 13` and adds 2 to x each time. What is x when the loop ends? A: 13. The loop stops at the first x not below 13, which is 13.
214. Q: Define 'sentinel'. A: A special value signalling the end of data in a loop.
215. Q: Quick trace: with `x = 11`, an if-else prints 'even' when x % 2 == 0 and 'odd' otherwise. What prints? A: 'odd'. 11 % 2 is 1, so the 'odd' branch runs.
216. Q: Quick trace: after `hours = 3` then `rate = 11` then `pay = hours * rate`, what is `pay`? A: 33. pay = 3 × 11 = 33.
217. Q: Define 'ZeroDivisionError'. A: The error raised when dividing by zero.
218. Q: Quick trace: with `x = 7`, code prints 'big' if x > 13 else 'small'. What prints? A: 'small'. 7 > 13 is False, so 'small' prints.
219. Q: Quick trace: the value of `str(41) + '5'` in Python? A: '415'. str(41) is '41', and + concatenates '5' to give '415'.
220. Q: Define 'FileNotFoundError'. A: The error raised when opening a missing file for reading.
221. Q: Quick trace: after `x = 2` then `y = 11` then `x, y = y, x`, what is `x`? A: 11. Tuple assignment swaps the values, so x receives the old y, 11.
222. Q: Quick trace: after `t = [6, 2]` then `t[0] = 8`, what is `t`? A: [8, 2]. Lists are mutable, so index 0 becomes 8: [8, 2].
223. Q: Define 'mnemonic name'. A: A variable name chosen as a memory aid for what it stores.
224. Q: Quick trace: `[19, 12] + [31]` in Python? A: [19, 12, 31]. + concatenates lists into a new list [19, 12, 31].
225. Q: Quick trace: the value of `10 > 3 or 3 < 10` in Python? A: True. Left side is True and right side is True; or needs one True, giving True.
226. Q: Define 'identity'. A: Whether two names refer to the very same object, tested with is.
227. Q: Quick trace: with `x = 9`, a while loop runs while `x < 18` and adds 2 to x each time. How many iterations run? A: 5. x takes values from 9 upward by 2 while below 18: 5 iterations.
228. Q: Quick trace: the value of `int(3.9)` in Python? A: 3. int() truncates toward zero, so int(3.9) is 3.
229. Q: Define 'TypeError'. A: The error raised when an operation is used on a wrong type.
230. Q: Quick trace: the value of `58 % 8` in Python? A: 2. 58 = 7×8 + 2, so the remainder is 2.
231. Q: Quick trace: a for loop prints each letter of 'lalibela' but breaks when the letter is 'a'. What is printed, joined together? A: 'l'. break stops at the first 'a', after printing 'l'.
232. Q: Define 'alias import'. A: Importing a module under a short name such as turtle as t.
233. Q: Quick trace: a function is defined as `def g(n, m=10): return n + m`. What is `g(19, 13)`? A: 32. The given argument overrides the default: 19 + 13 = 32.
234. Q: Quick trace: nested loops run an outer `for i in range(6):` with inner `for j in range(2):`. How many times does the inner body run in total? A: 12. The inner loop finishes 2 times for each of 6 outer steps: 12.
235. Q: Define 'counter'. A: A variable tracking how many times something has happened.
236. Q: Quick trace: in Python, `type(42.0)` reports which type name? A: float. 42.0 is a value of type float.
237. Q: Quick trace: the value of `25 % 6` in Python? A: 1. 25 = 4×6 + 1, so the remainder is 1.
238. Q: Define 'exception'. A: A runtime error that interrupts normal program flow.
239. Q: Quick trace: after `t = [7, 2]` then `t.insert(1, 9)`, what is `t`? A: [7, 9, 2]. insert places 9 at index 1, giving [7, 9, 2].
240. Q: Quick trace: the value of `58 % 3` in Python? A: 1. 58 = 19×3 + 1, so the remainder is 1.
241. Q: Define 'decomposition'. A: Breaking a large problem into smaller, manageable parts.
242. Q: Quick trace: `print(type(11 // 2))` show in Python 3? A: <class 'int'>. Floor division of two ints gives an int.
243. Q: Quick trace: with `x = 6`, code prints 'big' if x > 1 else 'small'. What prints? A: 'big'. 6 > 1 is True, so 'big' prints.
244. Q: Define 'computation'. A: A sequence of well-defined operations from a starting point to a desired result.
245. Q: Quick trace: with `x = 9`, a nested test prints 'positive even' only when x > 0 and x % 2 == 0, else 'other'. What prints? A: 'other'. x = 9 does not meet both conditions, so 'other' prints.
246. Q: Quick trace: the value of `43 / 7` in Python 3, rounded to 4 decimal places? A: 6.1429. True division always gives a float: 43 / 7 is about 6.1429.
247. Q: Define 'call'. A: Using a function by name with arguments in parentheses.
248. Q: Quick trace: `print(type(24 / 2))` show in Python 3? A: <class 'float'>. / always gives a float, even when the result is whole.
249. Q: Quick trace: with `x = 6`, an if-else prints 'even' when x % 2 == 0 and 'odd' otherwise. What prints? A: 'even'. 6 % 2 is 0, so the 'even' branch runs.
250. Q: Define 'conditional'. A: A statement that checks a test and chooses a block of code.
251. Q: Quick trace: `print(type(19 / 2))` show in Python 3? A: <class 'float'>. / always gives a float, even when the result is whole.
252. Q: Quick trace: a function is defined as `def f(n): return n * 4`. What is `f(2)`? A: 8. f(2) returns 2 × 4 = 8.
253. Q: Define 'string method'. A: A function-like operation called on a string with dot syntax.
254. Q: Quick trace: the value of `24 < 4` in Python? A: False. 24 < 4 is False.
255. Q: Quick trace: the value of `16 % 9` in Python? A: 7. 16 = 1×9 + 7, so the remainder is 7.
256. Q: Define 'positional argument'. A: An argument bound to a parameter by its order in the call.
257. Q: Quick trace: after `x = 28` then `x += 11` then `x -= 1`, what is `x`? A: 38. x becomes 39, then decreases by 1 to 38.
258. Q: Quick trace: for `a = [3, 7, 1, 9, 4]`, what is `a[0]`? A: 3. Index 0 holds 3 because indexing starts at 0.
259. Q: Define 'comparison operator'. A: An operator such as == or <= that compares two values.
260. Q: Quick trace: the value of `int(0.5)` in Python? A: 0. int() truncates toward zero, so int(0.5) is 0.
261. Q: Quick trace: what list does `list(range(11, 23))` give in Python? A: [11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22]. range starts at 11 and stops before 23.
262. Q: Define 'return statement'. A: A statement handing a value back to the caller and ending the function.
263. Q: Quick trace: which definition best fits 'scope'? A: the region of a program where a variable is accessible. Scope: the region of a program where a variable is accessible.
264. Q: Quick trace: for `t = (22, 7, 29)`, what is `t[2]`? A: 29. Index 2 holds the third element, 29.
265. Q: Define 'recursive call'. A: A function calling itself on a smaller input.
266. Q: Quick trace: the value of `7 == 10` in Python? A: False. 7 == 10 is False.
267. Q: Quick trace: a function is defined as `def g(n, m=9): return n + m`. What is `g(19, 12)`? A: 31. The given argument overrides the default: 19 + 12 = 31.
268. Q: Define 'key-value pair'. A: One dictionary entry linking a lookup key to its value.
269. Q: Quick trace: the value of `40 // 4` in Python? A: 10. Floor division: 40 // 4 = 10, discarding the remainder 0.
270. Q: Quick trace: the value of `str(14) + '5'` in Python? A: '145'. str(14) is '14', and + concatenates '5' to give '145'.
271. Q: Define 'off-by-one error'. A: A logic error looping one time too many or too few.
272. Q: Quick trace: the value of `27 * 5` in Python? A: 135. 27 * 5 = 135.
273. Q: Quick trace: a for loop prints each letter of 'aksum' but breaks when the letter is 'a'. What is printed, joined together? A: ''. break stops at the first 'a', after printing ''.
274. Q: Define 'slicing'. A: Taking a continuous part of a sequence with a colon.
275. Q: Quick trace: the value of `14 - 14` in Python? A: 0. 14 - 14 = 0.
276. Q: Quick trace: for `a = [100, 90, 80, 70]`, what is `sum(a)`? A: 340. Adding all elements gives 340.
277. Q: Define 'chained conditional'. A: An if, elif, else structure testing several cases in order.
278. Q: Quick trace: `print(type(24 // 2))` show in Python 3? A: <class 'int'>. Floor division of two ints gives an int.
279. Q: Quick trace: nested loops run an outer `for i in range(7):` with inner `for j in range(7):`. How many times does the inner body run in total? A: 49. The inner loop finishes 7 times for each of 7 outer steps: 49.
280. Q: Define 'except block'. A: The block that handles a specified exception type.
281. Q: Quick trace: with `x = 5`, a nested test prints 'positive even' only when x > 0 and x % 2 == 0, else 'other'. What prints? A: 'other'. x = 5 does not meet both conditions, so 'other' prints.
282. Q: Quick trace: after `x = 24` then `x += 7` then `x -= 1`, what is `x`? A: 30. x becomes 31, then decreases by 1 to 30.
283. Q: Define 'empty list'. A: A list with no elements, written [].
284. Q: Quick trace: `[10, 12] + [22]` in Python? A: [10, 12, 22]. + concatenates lists into a new list [10, 12, 22].
285. Q: Quick trace: with `x = 14`, a while loop runs while `x < 20` and adds 2 to x each time. What is x when the loop ends? A: 20. The loop stops at the first x not below 20, which is 20.
286. Q: Define 'keyword argument'. A: An argument bound to a parameter by name in the call.
287. Q: Quick trace: a function returns `a // b, a % b` with a = 2 and b = 9. What tuple is returned? A: (0, 2). Quotient 0 and remainder 2 form the tuple (0, 2).
288. Q: Quick trace: `print(type(3 / 2))` show in Python 3? A: <class 'float'>. / always gives a float, even when the result is whole.
289. Q: Define 'pass'. A: A do-nothing statement filling a body that must not be empty.
290. Q: Quick trace: with `x = 12`, an if-else prints 'even' when x % 2 == 0 and 'odd' otherwise. What prints? A: 'even'. 12 % 2 is 0, so the 'even' branch runs.
291. Q: Quick trace: the value of `37 + 5` in Python? A: 42. 37 + 5 = 42.
292. Q: Define 'script mode'. A: Writing code in a .py file and running the whole file.
293. Q: Quick trace: after `t = [17, 4]` then `t[0] = 21`, what is `t`? A: [21, 4]. Lists are mutable, so index 0 becomes 21: [21, 4].
294. Q: Quick trace: `abs(3)` in Python? A: 3. abs gives the distance from zero: 3.
295. Q: Define 'truth table'. A: A table listing every input combination and its Boolean result.
296. Q: Quick trace: the value of `(5 + 5) * 6` in Python? A: 60. Parentheses first: 5+5 = 10, then ×6 = 60.
297. Q: Quick trace: `print(type(10 // 2))` show in Python 3? A: <class 'int'>. Floor division of two ints gives an int.
298. Q: Define 'Boolean function'. A: A function that returns True or False, hiding a complicated test.
299. Q: Quick trace: the value of `3 != 4` in Python? A: True. 3 != 4 is True.
300. Q: Quick trace: the value of `9 <= 4` in Python? A: False. 9 <= 4 is False.
301. Q: Define 'loop variable'. A: The variable taking each sequence value during a for loop.
302. Q: Quick trace: after `x = 25` then `y = 9` then `x, y = y, x`, what is `x`? A: 9. Tuple assignment swaps the values, so x receives the old y, 9.
303. Q: Quick trace: which term means: a human language that is ambiguous, redundant and full of idiom? A: natural language. That definition describes natural language.
304. Q: Define 'nested conditional'. A: A conditional placed inside another conditional.
305. Q: Quick trace: the value of `str(38) + '5'` in Python? A: '385'. str(38) is '38', and + concatenates '5' to give '385'.
306. Q: Quick trace: for `t = (28, 5, 33)`, what is `t[2]`? A: 33. Index 2 holds the third element, 33.
307. Q: Define 'accumulator'. A: A variable that builds up a running total inside a loop.
308. Q: Quick trace: the value of `73 / 10` in Python 3, rounded to 4 decimal places? A: 7.3. True division always gives a float: 73 / 10 is about 7.3.
309. Q: Quick trace: for `t = (4, 10, 14)`, what is `t[2]`? A: 14. Index 2 holds the third element, 14.
310. Q: Define 'argument'. A: A value passed into a function when it is called.
311. Q: Quick trace: the value of `12 * 5 - 6` in Python? A: 54. Multiplication first: 12×5 = 60, then minus 6 gives 54.
312. Q: Quick trace: after `x = 7` then `x += 10` then `x -= 1`, what is `x`? A: 16. x becomes 17, then decreases by 1 to 16.
313. Q: Define 'bytecode'. A: An intermediate compiled form of Python code executed by the virtual machine.
314. Q: Quick trace: the value of `float(59)` in Python? A: 59. float() converts the integer 59 to 59.
315. Q: Quick trace: the value of `28 != 19` in Python? A: True. 28 != 19 is True.
316. Q: Define 'user-defined function'. A: A function the programmer defines with def and then calls.
317. Q: Quick trace: which definition best fits 'unit testing'? A: checking functions with known inputs and expected outputs. Unit testing: checking functions with known inputs and expected outputs.
318. Q: Quick trace: the value of `-22 % 3` in Python? A: 2. The remainder takes the sign of the divisor: -22 = -8×3 + 2.
319. Q: Define 'text file'. A: A file seen as a sequence of lines ending with newlines.
320. Q: Quick trace: for `t = (8, 4, 12)`, what is `t[2]`? A: 12. Index 2 holds the third element, 12.
321. Q: Quick trace: a function is defined as `def g(n, m=10): return n + m`. What is `g(6)`? A: 16. The default m = 10 is used, so 6 + 10 = 16.
322. Q: Define 'global variable'. A: A variable accessible from all parts of a program.
323. Q: Quick trace: for `t = (16, 9, 25)`, what is `t[2]`? A: 25. Index 2 holds the third element, 25.
324. Q: Quick trace: `'buna' * 4` in Python? A: 'bunabunabunabuna'. * repeats the string 4 times: 'bunabunabunabuna'.
325. Q: Define 'int'. A: The type for whole numbers such as -14, 0 and 100.
326. Q: Quick trace: after `x = 2` then `y = 9` then `x, y = y, x`, what is `x`? A: 9. Tuple assignment swaps the values, so x receives the old y, 9.
327. Q: Quick trace: which term means: a function that returns a value to its caller with return? A: fruitful function. That definition describes fruitful function.
328. Q: Define 'literal'. A: A value written directly in code, such as 42 or 'hello'.
329. Q: Quick trace: the value of `11 * 8 - 5` in Python? A: 83. Multiplication first: 11×8 = 88, then minus 5 gives 83.
330. Q: Quick trace: with `x = 14`, code prints 'big' if x > 16 else 'small'. What prints? A: 'small'. 14 > 16 is False, so 'small' prints.
331. Q: Define 'assignment'. A: Evaluating the right side then storing the result in the left variable.
332. Q: Quick trace: for `t = (8, 11)`, what is `len(t)`? A: 2. The tuple has two elements.
333. Q: Quick trace: which term means: an argument bound to a parameter by name in the call? A: keyword argument. That definition describes keyword argument.
334. Q: Define 'mutability'. A: Whether an object's contents can be changed after creation.
335. Q: Quick trace: after `hours = 14` then `rate = 3` then `pay = hours * rate`, what is `pay`? A: 42. pay = 14 × 3 = 42.
336. Q: Quick trace: with `x = 9`, code prints 'big' if x > 13 else 'small'. What prints? A: 'small'. 9 > 13 is False, so 'small' prints.
337. Q: Define 'continue'. A: A statement skipping to the next iteration of a loop.
338. Q: Quick trace: `'meskel'.count('m')` in Python? A: 1. 'm' occurs 1 time(s) in 'meskel'.
339. Q: Quick trace: the value of `(6 + 5) * 4` in Python? A: 44. Parentheses first: 6+5 = 11, then ×4 = 44.
340. Q: Define 'stored-program computer'. A: A machine that keeps instructions in memory so it can run many programs.
341. Q: Quick trace: the value of `28 % 4` in Python? A: 0. 28 = 7×4 + 0, so the remainder is 0.
342. Q: Quick trace: for `d = {'one': 'uno', 'two': 'dos', 'three': 'tres'}`, what is `d['two']`? A: 'dos'. The key 'two' maps to dos.
343. Q: Define 'float'. A: The type for numbers with fractional parts such as 98.6.
344. Q: Quick trace: how many times does the body of `for i in range(3):` run? A: 3. range(3) has 3 values, so the body runs 3 times.
345. Q: Quick trace: after `hours = 5` then `rate = 5` then `pay = hours * rate`, what is `pay`? A: 25. pay = 5 × 5 = 25.
346. Q: Define 'REPL'. A: The interactive Read-Evaluate-Print Loop with the >>> prompt.
347. Q: Quick trace: the value of `8 < 13 and 13 > 5` in Python? A: True. Left side is True and right side is True; and needs both True, giving True.
348. Q: Quick trace: the value of `25 % 9` in Python? A: 7. 25 = 2×9 + 7, so the remainder is 7.
349. Q: Define 'dead code'. A: Code that can never run, such as statements after return.
350. Q: Quick trace: a function is defined as `def g(n, m=10): return n + m`. What is `g(17, 13)`? A: 30. The given argument overrides the default: 17 + 13 = 30.
351. Q: Quick trace: the value of `7 * 13` in Python? A: 91. 7 * 13 = 91.
352. Q: Define 'function'. A: A named sequence of statements that performs a computation.
353. Q: Quick trace: for `s = 'gulele'`, what is `s[2:6]`? A: 'lele'. The slice takes indexes 2 up to but not including 6: 'lele'.
354. Q: Quick trace: after `counts = {'a': 7}` then `counts['a'] += 1`, what is `counts['a']`? A: 8. The counter increases from 7 to 8.
355. Q: Define 'machine language'. A: Binary 0s and 1s that a computer understands directly.
356. Q: Quick trace: a function is defined as `def g(n, m=5): return n + m`. What is `g(16, 8)`? A: 24. The given argument overrides the default: 16 + 8 = 24.
357. Q: Quick trace: the value of `85 / 9` in Python 3, rounded to 4 decimal places? A: 9.4444. True division always gives a float: 85 / 9 is about 9.4444.
358. Q: Define 'PermissionError'. A: The error raised when file access is not allowed.
359. Q: Quick trace: for `s = 'timket'`, what is `s[3:6]`? A: 'ket'. The slice takes indexes 3 up to but not including 6: 'ket'.
360. Q: Quick trace: for `s = 'merkato'`, what is `s[1:6]`? A: 'erkat'. The slice takes indexes 1 up to but not including 6: 'erkat'.
361. Q: Define 'logical operator'. A: And, or or not, used to combine Boolean expressions.
362. Q: Quick trace: the value of `not (4 == 13)` in Python? A: True. 4 == 13 is False, and not flips it to True.
363. Q: Quick trace: the value of `(7 + 8) * 5` in Python? A: 75. Parentheses first: 7+8 = 15, then ×5 = 75.
364. Q: Define 'increment'. A: Increasing a variable value, commonly by one with +=.
365. Q: Quick trace: a for loop prints each letter of 'timket' but breaks when the letter is 'a'. What is printed, joined together? A: 'timket'. break stops at the first 'a', after printing 'timket'.
366. Q: Quick trace: the value of `(1 + 8) * 3` in Python? A: 27. Parentheses first: 1+8 = 9, then ×3 = 27.
367. Q: Define 'variable'. A: A name that refers to a value stored for later use.
368. Q: Quick trace: `max(8, 11, 19)` in Python? A: 19. max returns the largest argument, 19.
369. Q: Quick trace: what list does `list(range(1, 13))` give in Python? A: [1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12]. range starts at 1 and stops before 13.
370. Q: Define 'membership test'. A: Checking with in whether an item is inside a collection.
371. Q: Quick trace: for `t = (12, 3)`, what is `len(t)`? A: 2. The tuple has two elements.
372. Q: Quick trace: a function returns `a // b, a % b` with a = 8 and b = 3. What tuple is returned? A: (2, 2). Quotient 2 and remainder 2 form the tuple (2, 2).
373. Q: Define 'low-level language'. A: A language close to the machine and its hardware details.
374. Q: Quick trace: with `x = 5`, code prints 'big' if x > 4 else 'small'. What prints? A: 'big'. 5 > 4 is True, so 'big' prints.
375. Q: Quick trace: a function returns `a // b, a % b` with a = 28 and b = 6. What tuple is returned? A: (4, 4). Quotient 4 and remainder 4 form the tuple (4, 4).
376. Q: Define 'index'. A: An integer position used to get one element, starting at 0.
377. Q: Quick trace: after `t = [5, 12]` then `t.append(17)`, what is `t`? A: [5, 12, 17]. append adds 17 at the end, giving [5, 12, 17].
378. Q: Quick trace: the value of `int('44') + 1` in Python? A: 45. int('44') is 44, plus 1 gives 45.
379. Q: Define 'shallow copy'. A: A copy that shares inner objects with the original.
380. Q: Quick trace: the value of `float(41)` in Python? A: 41. float() converts the integer 41 to 41.
381. Q: Quick trace: for `d = {'milk': 10, 'sugar': 25, 'coffee': 40}`, what is `'milk' in d`? A: True. in tests keys, and 'milk' is a key.
382. Q: Define 'str'. A: The type for a sequence of characters in quotes.
383. Q: Quick trace: the value of `(6 + 6) * 4` in Python? A: 48. Parentheses first: 6+6 = 12, then ×4 = 48.
384. Q: Quick trace: for `t = (26, 3, 29)`, what is `t[2]`? A: 29. Index 2 holds the third element, 29.
385. Q: Define 'concatenation'. A: Joining strings end to end with the + operator.
386. Q: Quick trace: the value of `85 // 9` in Python? A: 9. Floor division: 85 // 9 = 9, discarding the remainder 4.
387. Q: Quick trace: the value of `12 + 7 * 3` in Python? A: 33. Multiplication first: 7×3 = 21, then 12 + 21 = 33.
388. Q: Define 'try block'. A: The block holding code that may raise an exception.
389. Q: Quick trace: a function is defined as `def g(n, m=2): return n + m`. What is `g(12)`? A: 14. The default m = 2 is used, so 12 + 2 = 14.
390. Q: Quick trace: the value of `18 + 13` in Python? A: 31. 18 + 13 = 31.
391. Q: Define 'syntax'. A: The structure rules saying which strings of symbols are well formed.
392. Q: Quick trace: `len('nifas')` in Python? A: 5. 'nifas' has 5 characters.
393. Q: Quick trace: which definition best fits 'bug'? A: an error in a program that makes it behave wrongly. Bug: an error in a program that makes it behave wrongly.
394. Q: Define 'natural language'. A: A human language that is ambiguous, redundant and full of idiom.
395. Q: Quick trace: `len('lalibela')` in Python? A: 8. 'lalibela' has 8 characters.
396. Q: Quick trace: after `hours = 20` then `rate = 10` then `pay = hours * rate`, what is `pay`? A: 200. pay = 20 × 10 = 200.
397. Q: Define 'SyntaxError'. A: The error raised when code breaks Python grammar rules.
398. Q: Quick trace: which term means: solving a problem through smaller versions of the same problem? A: recursion. That definition describes recursion.
399. Q: Quick trace: for `s = 'santim'`, what is `s[1:6]`? A: 'antim'. The slice takes indexes 1 up to but not including 6: 'antim'.
400. Q: Define 'type conversion'. A: Changing a value from one type to another, such as int('123').
401. Q: Quick trace: `print(type(21 // 2))` show in Python 3? A: <class 'int'>. Floor division of two ints gives an int.
402. Q: Quick trace: the value of `8 + 5 * 2` in Python? A: 18. Multiplication first: 5×2 = 10, then 8 + 10 = 18.
403. Q: Define 'tuple'. A: An immutable sequence of values indexed by integers.
404. Q: Quick trace: which term means: checking functions with known inputs and expected outputs? A: unit testing. That definition describes unit testing.
405. Q: Quick trace: for `t = (12, 7)`, what is `len(t)`? A: 2. The tuple has two elements.
406. Q: Define 'Boolean expression'. A: An expression that evaluates to True or False.
407. Q: Quick trace: the value of `19 % 8` in Python? A: 3. 19 = 2×8 + 3, so the remainder is 3.
408. Q: Quick trace: the value of `11 * 8` in Python? A: 88. 11 * 8 = 88.
409. Q: Define 'computational thinking'. A: Decomposition, pattern spotting, abstraction and algorithm design for problems.
410. Q: Quick trace: after `x = 17` then `y = 2` then `x, y = y, x`, what is `x`? A: 2. Tuple assignment swaps the values, so x receives the old y, 2.
411. Q: Quick trace: the value of `3 ** 2` in Python? A: 9. 3 to the power 2 is 9.
412. Q: Define 'data structure'. A: A particular way of organising data for efficient use.
413. Q: Quick trace: with `x = 8`, code prints 'big' if x > 16 else 'small'. What prints? A: 'small'. 8 > 16 is False, so 'small' prints.
414. Q: Quick trace: which term means: bringing a module's functions into the current program? A: import. That definition describes import.
415. Q: Define 'base case'. A: The stopping case of a recursive function that makes no further call.
416. Q: Quick trace: the value of `29 == 10` in Python? A: False. 29 == 10 is False.
417. Q: Quick trace: after `t = [6, 6]` then `t.append(12)`, what is `t`? A: [6, 6, 12]. append adds 12 at the end, giving [6, 6, 12].
418. Q: Define 'computer science'. A: The study of computation and what can be solved by step-by-step processes.
419. Q: Quick trace: a function is defined as `def f(n): return n * 4`. What is `f(9)`? A: 36. f(9) returns 9 × 4 = 36.
420. Q: Quick trace: a function is defined as `def f(n): return n * 9`. What is `f(10)`? A: 90. f(10) returns 10 × 9 = 90.
421. Q: Define 'defensive programming'. A: Designing code to keep working under unexpected circumstances.
422. Q: Quick trace: for `s = 'freshman'`, what is `s[3:6]`? A: 'shm'. The slice takes indexes 3 up to but not including 6: 'shm'.
423. Q: Quick trace: with `x = -7`, an if-else prints 'even' when x % 2 == 0 and 'odd' otherwise. What prints? A: 'odd'. -7 % 2 is 1, so the 'odd' branch runs.
424. Q: Define 'finally block'. A: A block that always runs, usually for cleanup such as closing.
425. Q: Quick trace: with `x = 10`, code prints 'big' if x > 10 else 'small'. What prints? A: 'small'. 10 > 10 is False, so 'small' prints.
426. Q: Quick trace: what list does `list(range(1, 11))` give in Python? A: [1, 2, 3, 4, 5, 6, 7, 8, 9, 10]. range starts at 1 and stops before 11.
427. Q: Define 'file handle'. A: A variable returned by open used to operate on a file.
428. Q: Quick trace: a loop adds every n in `range(1, 11)` into total starting at 0. What is total at the end? A: 55. The sum 1 to 10 is 55.
429. Q: Quick trace: a grade program gives A from 85, B from 70, C from 50, D from 40, else F. What grade is a score of 90? A: 'A'. A score of 90 falls in the A band of the chained conditional.
430. Q: Define 'scope'. A: The region of a program where a variable is accessible.
431. Q: Quick trace: with `x = 13`, a while loop runs while `x < 25` and adds 2 to x each time. How many iterations run? A: 6. x takes values from 13 upward by 2 while below 25: 6 iterations.
432. Q: Quick trace: a loop adds every n in `range(1, 13)` into total starting at 0. What is total at the end? A: 78. The sum 1 to 12 is 78.
433. Q: Define 'magic number'. A: An unnamed constant value appearing directly in code.
434. Q: Quick trace: which term means: a special value signalling the end of data in a loop? A: sentinel. That definition describes sentinel.
435. Q: Quick trace: the value of `1 != 13` in Python? A: True. 1 != 13 is True.
436. Q: Define 'range'. A: A built-in generating a sequence of integers, stopping before the end.
437. Q: Quick trace: for `s = 'kebele'`, what is `s[3]`? A: 'e'. Indexing starts at 0, so position 3 of 'kebele' is 'e'.
438. Q: Quick trace: with `x = 2`, a while loop runs while `x < 8` and adds 2 to x each time. How many iterations run? A: 3. x takes values from 2 upward by 2 while below 8: 3 iterations.
439. Q: Define 'import'. A: Bringing a module's functions into the current program.
440. Q: Quick trace: `max(7, 6, 13)` in Python? A: 13. max returns the largest argument, 13.
441. Q: Quick trace: for `t = (10, 9, 19)`, what is `t[2]`? A: 19. Index 2 holds the third element, 19.
442. Q: Define 'data type'. A: A classification of data telling the interpreter how to use it.
443. Q: Quick trace: for `t = (6, 8, 14)`, what is `t[2]`? A: 14. Index 2 holds the third element, 14.
444. Q: Quick trace: after `hours = 23` then `rate = 5` then `pay = hours * rate`, what is `pay`? A: 115. pay = 23 × 5 = 115.
445. Q: Define 'void function'. A: A function that acts, such as printing, but returns no value.
446. Q: Quick trace: a function returns `a // b, a % b` with a = 20 and b = 3. What tuple is returned? A: (6, 2). Quotient 6 and remainder 2 form the tuple (6, 2).
447. Q: Quick trace: `abs(-19)` in Python? A: 19. abs gives the distance from zero: 19.
448. Q: Define 'tuple assignment'. A: Unpacking or swapping values such as a, b = 2, 3.
449. Q: Quick trace: a for loop prints each letter of 'shiro' but continues (skips) when the letter is 'a'. What is printed, joined together? A: 'shiro'. continue skips every 'a', leaving 'shiro'.
450. Q: Quick trace: `'harar' * 4` in Python? A: 'hararhararhararharar'. * repeats the string 4 times: 'hararhararhararharar'.
451. Q: Define 'traceback'. A: The report showing where an exception occurred in the code.
452. Q: Quick trace: `[1, 14] + [15]` in Python? A: [1, 14, 15]. + concatenates lists into a new list [1, 14, 15].
453. Q: Quick trace: for `t = (14, 4, 18)`, what is `t[2]`? A: 18. Index 2 holds the third element, 18.
454. Q: Define 'for loop'. A: A loop taking each value of a sequence in turn.
455. Q: Quick trace: `print(type(2 // 2))` show in Python 3? A: <class 'int'>. Floor division of two ints gives an int.
456. Q: Quick trace: the value of `5 + 6 * 5` in Python? A: 35. Multiplication first: 6×5 = 30, then 5 + 30 = 35.
457. Q: Define 'assert'. A: A check that raises an error if its condition is false.
458. Q: Quick trace: after `x = 19` then `x = x + 8`, what is `x`? A: 27. The right side uses the old x: 19 + 8 = 27, stored back in x.
459. Q: Quick trace: the value of `21 == 1` in Python? A: False. 21 == 1 is False.
460. Q: Quick trace: the value of `15 == 19` in Python? A: False. 15 == 19 is False.
461. Q: Quick trace: which term means: breaking a large problem into smaller, manageable parts? A: decomposition. That definition describes decomposition.
462. Q: Quick trace: the value of `20 != 25` in Python? A: True. 20 != 25 is True.
463. Q: Quick trace: the value of `25 + 6` in Python? A: 31. 25 + 6 = 31.
464. Q: Quick trace: the value of `24 - 3` in Python? A: 21. 24 - 3 = 21.
465. Q: Quick trace: for `s = 'minibus'`, what is `s[4:5]`? A: 'b'. The slice takes indexes 4 up to but not including 5: 'b'.
466. Q: Quick trace: the value of `37 % 7` in Python? A: 2. 37 = 5×7 + 2, so the remainder is 2.
467. Q: Quick trace: the value of `4 + 3 * 3` in Python? A: 13. Multiplication first: 3×3 = 9, then 4 + 9 = 13.
468. Q: Quick trace: the value of `7 + 13` in Python? A: 20. 7 + 13 = 20.
469. Q: Quick trace: the value of `26 <= 1` in Python? A: False. 26 <= 1 is False.
470. Q: Quick trace: which definition best fits 'natural language'? A: a human language that is ambiguous, redundant and full of idiom. Natural language: a human language that is ambiguous, redundant and full of idiom.
471. Q: Quick trace: which term means: a copy that duplicates the object and everything inside it? A: deep copy. That definition describes deep copy.
472. Q: Quick trace: a function is defined as `def g(n, m=4): return n + m`. What is `g(18, 7)`? A: 25. The given argument overrides the default: 18 + 7 = 25.
473. Q: Quick trace: the value of `int('41') + 1` in Python? A: 42. int('41') is 41, plus 1 gives 42.
474. Q: Quick trace: for `s = 'lalibela'`, what is `s[6:8]`? A: 'la'. The slice takes indexes 6 up to but not including 8: 'la'.
475. Q: Quick trace: is `'zz' in 'injera'` True or False in Python? A: False. 'zz' does not appear in 'injera', so in gives False.
476. Q: Quick trace: which term means: a classification of data telling the interpreter how to use it? A: data type. That definition describes data type.
477. Q: Quick trace: the value of `float(23)` in Python? A: 23. float() converts the integer 23 to 23.
478. Q: Quick trace: `max(12, 9, 21)` in Python? A: 21. max returns the largest argument, 21.
479. Q: Quick trace: the value of `7 > 25` in Python? A: False. 7 > 25 is False.
480. Q: Quick trace: the value of `61 % 2` in Python? A: 1. 61 = 30×2 + 1, so the remainder is 1.
481. Q: Quick trace: for `t = (22, 10, 32)`, what is `t[2]`? A: 32. Index 2 holds the third element, 32.
482. Q: Quick trace: what list does `list(range(7, 11))` give in Python? A: [7, 8, 9, 10]. range starts at 7 and stops before 11.
483. Q: Quick trace: `[2, 6] + [8]` in Python? A: [2, 6, 8]. + concatenates lists into a new list [2, 6, 8].
484. Q: Quick trace: after `hours = 27` then `rate = 11` then `pay = hours * rate`, what is `pay`? A: 297. pay = 27 × 11 = 297.
485. Q: Quick trace: a function returns `a // b, a % b` with a = 24 and b = 6. What tuple is returned? A: (4, 0). Quotient 4 and remainder 0 form the tuple (4, 0).
486. Q: Quick trace: a for loop prints each letter of 'meskel' but breaks when the letter is 'a'. What is printed, joined together? A: 'meskel'. break stops at the first 'a', after printing 'meskel'.
487. Q: Quick trace: the value of `int('23') + 1` in Python? A: 24. int('23') is 23, plus 1 gives 24.
488. Q: Quick trace: the value of `3 * 8 - 4` in Python? A: 20. Multiplication first: 3×8 = 24, then minus 4 gives 20.
489. Q: Quick trace: after `t = [8, 6]` then `t.append(14)`, what is `t`? A: [8, 6, 14]. append adds 14 at the end, giving [8, 6, 14].
490. Q: Quick trace: the value of `43 // 5` in Python? A: 8. Floor division: 43 // 5 = 8, discarding the remainder 3.
491. Q: Quick trace: the value of `7 + 8 * 2` in Python? A: 23. Multiplication first: 8×2 = 16, then 7 + 16 = 23.
492. Q: Quick trace: for `t = (4, 9)`, what is `len(t)`? A: 2. The tuple has two elements.
493. Q: Quick trace: which definition best fits 'text file'? A: a file seen as a sequence of lines ending with newlines. Text file: a file seen as a sequence of lines ending with newlines.
494. Q: Quick trace: what list does `list(range(11, 15, 2))` give in Python? A: [11, 13]. The step of 2 takes every second value from 11 toward 15.
495. Q: Quick trace: which definition best fits 'range'? A: a built-in generating a sequence of integers, stopping before the end. Range: a built-in generating a sequence of integers, stopping before the end.
496. Q: Quick trace: a function is defined as `def f(n): return n * 9`. What is `f(11)`? A: 99. f(11) returns 11 × 9 = 99.
497. Q: Quick trace: `[2, 8] + [10]` in Python? A: [2, 8, 10]. + concatenates lists into a new list [2, 8, 10].
498. Q: Quick trace: after `hours = 25` then `rate = 7` then `pay = hours * rate`, what is `pay`? A: 175. pay = 25 × 7 = 175.
499. Q: Quick trace: the value of `int(4.4)` in Python? A: 4. int() truncates toward zero, so int(4.4) is 4.
500. Q: Quick trace: the value of `-19 % 3` in Python? A: 2. The remainder takes the sign of the divisor: -19 = -7×3 + 2.

## MCQs

1. Which definition best fits 'low-level language'? A) an error breaking language structure rules so the program will not run B) the type for numbers with fractional parts such as 98.6 C) a language close to the machine and its hardware details as used in this course D) a diagram planning a program with shapes for process and decision **Answer: C** — Low-level language: a language close to the machine and its hardware details.
2. What is the value of `16 * 12` in Python? A) 192 B) 19 C) 20 D) 18 **Answer: A** — 16 * 12 = 192.
3. What is the value of `40 / 7` in Python 3, rounded to 4 decimal places? A) 6.7143 B) 5.7143 C) 4.7143 D) 5.7153 **Answer: B** — True division always gives a float: 40 / 7 is about 5.7143.
4. What is the value of `2 + 3 ** 3` in Python? A) 31 B) 30 C) 28 D) 29 **Answer: D** — Power first: 3**3 = 27, then 2 + 27 = 29.
5. After `x = 6` then `x += 2` then `x -= 1`, what is `x`? A) 9 B) 8 C) 6 D) 7 **Answer: D** — x becomes 8, then decreases by 1 to 7.
6. What is the value of `6 < 11 and 11 > 5` in Python? A) False B) True C) None D) SyntaxError **Answer: B** — Left side is True and right side is True; and needs both True, giving True.
7. What is the value of `float(56)` in Python? A) 57 B) 55 C) 56 D) 58 **Answer: C** — float() converts the integer 56 to 56.
8. For `s = 'freshman'`, what is `s[2:3]`? A) 'e' B) 'es' C) 'fre' D) 'ex' **Answer: A** — The slice takes indexes 2 up to but not including 3: 'e'.
9. After `t = [3, 10]` then `t[0] = 13`, what is `t`? A) [3, 10] B) [13, 10] C) [3, 13] D) [13, 10, 0] **Answer: B** — Lists are mutable, so index 0 becomes 13: [13, 10].
10. For `d = {'a': 12, 'b': 18, 'c': 7}`, what is `d['c']`? A) 9 B) 8 C) 7 D) 6 **Answer: C** — The key 'c' maps to 7.
11. What list does `list(range(3, 5))` give in Python? A) [3, 4] B) [3, 4, 5] C) [4] D) 'none' **Answer: A** — range starts at 3 and stops before 5.
12. With `x = 3`, code prints 'big' if x > 10 else 'small'. What prints? A) 'big' B) 'equal' C) 'none' D) 'small' **Answer: D** — 3 > 10 is False, so 'small' prints.
13. What is `max(2, 5, 7)` in Python? A) 9 B) 7 C) 8 D) 6 **Answer: B** — max returns the largest argument, 7.
14. Fibonacci numbers start f(0) = 0, f(1) = 1 and f(n) = f(n-1) + f(n-2). What is f(7)? A) 13 B) 15 C) 14 D) 12 **Answer: A** — Building the sequence 0, 1, 1, 2, 3, 5, 8 gives f(7) = 13.
15. Which error does a recursive function with no base case calling itself forever raise in Python? A) ZeroDivisionError B) FileNotFoundError C) RecursionError D) IndentationError **Answer: C** — Python stops excessively deep recursion.
16. Which definition best fits 'insert'? A) an immutable sequence of values indexed by integers B) the remainder after division, written with the % operator C) the error raised when dividing by zero D) a list method placing a value at a chosen index position in the sense used here **Answer: D** — Insert: a list method placing a value at a chosen index position.
17. What is the value of `34 + 5` in Python? A) 41 B) 40 C) 38 D) 39 **Answer: D** — 34 + 5 = 39.
18. What is the value of `46 / 7` in Python 3, rounded to 4 decimal places? A) 7.5714 B) 6.5714 C) 5.5714 D) 6.5724 **Answer: B** — True division always gives a float: 46 / 7 is about 6.5714.
19. What is the value of `(8 + 7) * 6` in Python? A) 90 B) 92 C) 91 D) 89 **Answer: A** — Parentheses first: 8+7 = 15, then ×6 = 90.
20. After `hours = 18` then `rate = 11` then `pay = hours * rate`, what is `pay`? A) 20 B) 19 C) 198 D) 18 **Answer: C** — pay = 18 × 11 = 198.
21. What is the value of `22 >= 22` in Python? A) False B) None C) True D) TypeError **Answer: C** — 22 >= 22 is True.
22. What is the value of `int('35') + 1` in Python? A) 38 B) 37 C) 35 D) 36 **Answer: D** — int('35') is 35, plus 1 gives 36.
23. For `s = 'gondar'`, what is `s[4]`? A) 'a' B) 'r' C) 'g' D) 'aa' **Answer: A** — Indexing starts at 0, so position 4 of 'gondar' is 'a'.
24. For `a = [2, 4, 6, 8, 10, 12]`, what is `a[1]`? A) 6 B) 4 C) 5 D) 3 **Answer: B** — Index 1 holds 4 because indexing starts at 0.
25. A function returns `a // b, a % b` with a = 12 and b = 10. What tuple is returned? A) (1, 2) B) (2, 1) C) (1,) D) (1, 2, 0) **Answer: A** — Quotient 1 and remainder 2 form the tuple (1, 2).
26. Nested loops run an outer `for i in range(3):` with inner `for j in range(5):`. How many times does the inner body run in total? A) 17 B) 16 C) 14 D) 15 **Answer: D** — The inner loop finishes 5 times for each of 3 outer steps: 15.
27. A grade program gives A from 85, B from 70, C from 50, D from 40, else F. What grade is a score of 65? A) 'A' B) 'C' C) 'F' D) 'pass mark' **Answer: B** — A score of 65 falls in the C band of the chained conditional.
28. A function is defined as `def g(n, m=8): return n + m`. What is `g(19)`? A) 29 B) 28 C) 27 D) 26 **Answer: C** — The default m = 8 is used, so 19 + 8 = 27.
29. Fibonacci numbers start f(0) = 0, f(1) = 1 and f(n) = f(n-1) + f(n-2). What is f(3)? A) 4 B) 3 C) 1 D) 2 **Answer: D** — Building the sequence 0, 1, 1, 2, 3, 5, 8 gives f(3) = 2.
30. A text file has 12 lines and a for loop reads the handle line by line. How many iterations run? A) 14 B) 13 C) 12 D) 11 **Answer: C** — Each line is one iteration, so 12 iterations run.
31. Which definition best fits 'continue'? A) a statement skipping to the next iteration of a loop under the stated conditions B) a function that acts, such as printing, but returns no value C) the product n times n-1 down to 1, written n! D) a count of how often each item occurs, often kept in a dictionary **Answer: A** — Continue: a statement skipping to the next iteration of a loop.
32. What is the value of `23 * 10` in Python? A) 23 B) 230 C) 24 D) 22 **Answer: B** — 23 * 10 = 230.
33. What is the value of `73 / 4` in Python 3, rounded to 4 decimal places? A) 18.25 B) 18.35 C) 19.25 D) 17.25 **Answer: A** — True division always gives a float: 73 / 4 is about 18.25.
34. What is the value of `9 + 7 * 3` in Python? A) 32 B) 30 C) 31 D) 29 **Answer: B** — Multiplication first: 7×3 = 21, then 9 + 21 = 30.
35. After `hours = 3` then `rate = 3` then `pay = hours * rate`, what is `pay`? A) 7 B) 8 C) 6 D) 9 **Answer: D** — pay = 3 × 3 = 9.
36. What is the value of `28 <= 28` in Python? A) False B) None C) True D) TypeError **Answer: C** — 28 <= 28 is True.
37. What is the value of `float(8)` in Python? A) 9 B) 7 C) 8 D) 6 **Answer: C** — float() converts the integer 8 to 8.
38. For `s = 'mekelle'`, what is `s[4]`? A) 'l' B) 'm' C) 'll' D) 'e' **Answer: A** — Indexing starts at 0, so position 4 of 'mekelle' is 'l'.
39. What is `[18, 4] + [22]` in Python? A) [22] B) [18, 4, 22] C) [18, 4] D) [18, 4, 22, 1] **Answer: B** — + concatenates lists into a new list [18, 4, 22].
40. For `t = (2, 6, 8)`, what is `t[2]`? A) 9 B) 7 C) 6 D) 8 **Answer: D** — Index 2 holds the third element, 8.
41. With `x = 4`, a while loop runs while `x < 10` and adds 2 to x each time. How many iterations run? A) 5 B) 4 C) 2 D) 3 **Answer: D** — x takes values from 4 upward by 2 while below 10: 3 iterations.
42. With `x = 11`, code prints 'big' if x > 7 else 'small'. What prints? A) 'small' B) 'big' C) 'equal' D) 'none' **Answer: B** — 11 > 7 is True, so 'big' prints.
43. A function is defined as `def g(n, m=2): return n + m`. What is `g(3, 5)`? A) 9 B) 7 C) 8 D) 6 **Answer: C** — The given argument overrides the default: 3 + 5 = 8.
44. A recursive factorial uses base case 0! = 1 and n! = n × (n-1)!. What is 9!? A) 362880 B) 36288 C) 36289 D) 36287 **Answer: A** — 9! equals 362880 by repeated multiplication down to 1.
45. What does the file method `read()` do? A) writes the string s to the file B) returns whole file content as described in the course module C) returns one line from the file D) returns all lines as a list **Answer: B** — read() returns whole file content.
46. Which term means: a diagram planning a program with shapes for process and decision? A) continue B) precondition C) tuple D) flowchart **Answer: D** — That definition describes flowchart.
47. What is the value of `19 + 10` in Python? A) 29 B) 31 C) 30 D) 28 **Answer: A** — 19 + 10 = 29.
48. What is the value of `88 // 6` in Python? A) 16 B) 15 C) 14 D) 13 **Answer: C** — Floor division: 88 // 6 = 14, discarding the remainder 4.
49. What is the value of `(6 + 5) * 3` in Python? A) 35 B) 34 C) 33 D) 32 **Answer: C** — Parentheses first: 6+5 = 11, then ×3 = 33.
50. After `x = 13` then `x += 11` then `x -= 1`, what is `x`? A) 23 B) 25 C) 24 D) 22 **Answer: A** — x becomes 24, then decreases by 1 to 23.
51. What is the value of `6 > 10` in Python? A) True B) None C) TypeError D) False **Answer: D** — 6 > 10 is False.
52. What does `print(type(22 / 2))` show in Python 3? A) <class 'int'> B) <class 'float'> C) <class 'str'> D) <class 'bool'> **Answer: B** — / always gives a float, even when the result is whole.
53. For `s = 'mekelle'`, what is `s[2:3]`? A) 'ke' B) 'k' C) 'mek' D) 'kx' **Answer: B** — The slice takes indexes 2 up to but not including 3: 'k'.
54. What is `[17, 2] + [19]` in Python? A) [19] B) [17, 2] C) [17, 2, 19, 1] D) [17, 2, 19] **Answer: D** — + concatenates lists into a new list [17, 2, 19].
55. For `t = (26, 8, 34)`, what is `t[2]`? A) 34 B) 36 C) 35 D) 33 **Answer: A** — Index 2 holds the third element, 34.
56. With `x = 6`, a while loop runs while `x < 21` and adds 2 to x each time. How many iterations run? A) 9 B) 7 C) 8 D) 6 **Answer: C** — x takes values from 6 upward by 2 while below 21: 8 iterations.
57. With `x = 1`, code prints 'big' if x > 1 else 'small'. What prints? A) 'big' B) 'equal' C) 'none' D) 'small' **Answer: D** — 1 > 1 is False, so 'small' prints.
58. What is `max(12, 8, 20)` in Python? A) 22 B) 20 C) 21 D) 19 **Answer: B** — max returns the largest argument, 20.
59. Fibonacci numbers start f(0) = 0, f(1) = 1 and f(n) = f(n-1) + f(n-2). What is f(2)? A) 3 B) 2 C) 1 D) 0 **Answer: C** — Building the sequence 0, 1, 1, 2, 3, 5, 8 gives f(2) = 1.
60. A text file has 11 lines and a for loop reads the handle line by line. How many iterations run? A) 11 B) 13 C) 12 D) 10 **Answer: A** — Each line is one iteration, so 11 iterations run.
61. Which term means: the error raised when a dictionary key does not exist? A) except block B) import C) KeyError D) static semantics **Answer: C** — That definition describes KeyError.
62. What is the value of `8 + 8` in Python? A) 16 B) 18 C) 17 D) 15 **Answer: A** — 8 + 8 = 16.
63. What is the value of `46 % 3` in Python? A) 3 B) 1 C) 2 D) 0 **Answer: B** — 46 = 15×3 + 1, so the remainder is 1.
64. What is the value of `2 + 5 ** 2` in Python? A) 29 B) 28 C) 26 D) 27 **Answer: D** — Power first: 5**2 = 25, then 2 + 25 = 27.
65. After `x = 28` then `y = 7` then `x, y = y, x`, what is `x`? A) 9 B) 7 C) 8 D) 6 **Answer: B** — Tuple assignment swaps the values, so x receives the old y, 7.
66. What is the value of `15 != 22` in Python? A) False B) None C) TypeError D) True **Answer: D** — 15 != 22 is True.
67. What is the value of `int('2') + 1` in Python? A) 5 B) 4 C) 3 D) 2 **Answer: C** — int('2') is 2, plus 1 gives 3.
68. For `s = 'yeka'`, what is `s[0:2]`? A) 'ye' B) 'yek' C) 'yex' D) 'yeka' **Answer: A** — The slice takes indexes 0 up to but not including 2: 'ye'.
69. After `a = [2, 3]` then `b = a` then `b[0] = 99`, what is `a[0]`? A) 97 B) 99 C) 98 D) 96 **Answer: B** — b is an alias for the same list, so changing b[0] changes a[0] to 99.
70. For `t = (22, 3)`, what is `len(t)`? A) 4 B) 3 C) 1 D) 2 **Answer: D** — The tuple has two elements.
71. With `x = 1`, a while loop runs while `x < 4` and adds 2 to x each time. What is x when the loop ends? A) 5 B) 7 C) 6 D) 4 **Answer: A** — The loop stops at the first x not below 4, which is 5.
72. With `x = 1`, an if-else prints 'even' when x % 2 == 0 and 'odd' otherwise. What prints? A) 'even' B) 'neither' C) 'odd' D) 'none' **Answer: C** — 1 % 2 is 1, so the 'odd' branch runs.
73. A function is defined as `def g(n, m=7): return n + m`. What is `g(11)`? A) 20 B) 19 C) 18 D) 17 **Answer: C** — The default m = 7 is used, so 11 + 7 = 18.
74. A recursive factorial uses base case 0! = 1 and n! = n × (n-1)!. What is 5!? A) 12 B) 13 C) 11 D) 120 **Answer: D** — 5! equals 120 by repeated multiplication down to 1.
75. In `open(filename, 'a')`, what does the mode 'a' mean? A) reading a file in binary mode B) appending to the file end as used in this course C) writing a file in binary mode D) reading an existing file **Answer: B** — Mode 'a' is for appending to the file end.
76. Which term means: the error raised when block indentation is inconsistent? A) IndentationError B) computational thinking C) semantic error D) truth table **Answer: A** — That definition describes IndentationError.
77. What is the value of `28 + 7` in Python? A) 35 B) 37 C) 36 D) 34 **Answer: A** — 28 + 7 = 35.
78. What is the value of `82 // 6` in Python? A) 15 B) 14 C) 12 D) 13 **Answer: D** — Floor division: 82 // 6 = 13, discarding the remainder 4.
79. What is the value of `4 + 3 ** 3` in Python? A) 33 B) 32 C) 31 D) 30 **Answer: C** — Power first: 3**3 = 27, then 4 + 27 = 31.
80. After `hours = 26` then `rate = 11` then `pay = hours * rate`, what is `pay`? A) 28 B) 286 C) 29 D) 27 **Answer: B** — pay = 26 × 11 = 286.
81. What is the value of `8 >= 13` in Python? A) True B) None C) False D) TypeError **Answer: C** — 8 >= 13 is False.
82. What does `print(type(22 // 2))` show in Python 3? A) <class 'float'> B) <class 'int'> C) <class 'str'> D) <class 'bool'> **Answer: B** — Floor division of two ints gives an int.
83. For `s = 'woreda'`, what is `s[3:5]`? A) 'eda' B) 'wored' C) 'edx' D) 'ed' **Answer: D** — The slice takes indexes 3 up to but not including 5: 'ed'.
84. For `a = [5, 4, 3, 2, 1]`, what is `a[-1]`? A) 1 B) 3 C) 2 D) 0 **Answer: A** — Index -1 is the last element, 1.
85. A function returns `a // b, a % b` with a = 2 and b = 6. What tuple is returned? A) (2, 0) B) (0,) C) (0, 2) D) (0, 2, 0) **Answer: C** — Quotient 0 and remainder 2 form the tuple (0, 2).
86. With `x = 5`, a while loop runs while `x < 11` and adds 2 to x each time. What is x when the loop ends? A) 13 B) 12 C) 10 D) 11 **Answer: D** — The loop stops at the first x not below 11, which is 11.
87. With `x = 4`, code prints 'big' if x > 19 else 'small'. What prints? A) 'small' B) 'big' C) 'equal' D) 'none' **Answer: A** — 4 > 19 is False, so 'small' prints.
88. A function is defined as `def g(n, m=5): return n + m`. What is `g(19, 8)`? A) 29 B) 27 C) 28 D) 26 **Answer: B** — The given argument overrides the default: 19 + 8 = 27.
89. A recursive factorial uses base case 0! = 1 and n! = n × (n-1)!. What is 0!? A) 3 B) 2 C) 1 D) 0 **Answer: C** — 0! equals 1 by repeated multiplication down to 1.
90. Which error does `s = 'test'` then `s[0] = 'T'` raise in Python? A) ZeroDivisionError B) TypeError C) FileNotFoundError D) IndentationError **Answer: B** — Strings are immutable and do not support item assignment.
91. Which term means: a function the programmer defines with def and then calls? A) user-defined function B) computational thinking C) global variable D) equality **Answer: A** — That definition describes user-defined function.
92. What is the value of `29 * 3` in Python? A) 89 B) 88 C) 86 D) 87 **Answer: D** — 29 * 3 = 87.
93. What is the value of `-16 % 5` in Python? A) 6 B) 5 C) 4 D) 3 **Answer: C** — The remainder takes the sign of the divisor: -16 = -4×5 + 4.
94. What is the value of `2 + 6 * 6` in Python? A) 40 B) 38 C) 39 D) 37 **Answer: B** — Multiplication first: 6×6 = 36, then 2 + 36 = 38.
95. After `x = 7` then `x = x + 3`, what is `x`? A) 10 B) 12 C) 11 D) 9 **Answer: A** — The right side uses the old x: 7 + 3 = 10, stored back in x.
96. What is the value of `12 >= 10` in Python? A) False B) None C) TypeError D) True **Answer: D** — 12 >= 10 is True.
97. What does `print(type(15 / 2))` show in Python 3? A) <class 'int'> B) <class 'str'> C) <class 'bool'> D) <class 'float'> **Answer: D** — / always gives a float, even when the result is whole.
98. What is `'addis'.upper()` in Python? A) 'ADDIS' B) 'addis' C) 'Addis' D) 'ADDISX' **Answer: A** — upper() returns an all-capitals copy: 'ADDIS'.
99. For `a = [5, 4, 3, 2, 1]`, what is `min(a)`? A) 3 B) 1 C) 2 D) 0 **Answer: B** — The smallest element is 1.
100. For `t = (16, 8, 24)`, what is `t[2]`? A) 26 B) 25 C) 24 D) 23 **Answer: C** — Index 2 holds the third element, 24.
101. A for loop prints each letter of 'science' but breaks when the letter is 'a'. What is printed, joined together? A) 'sciencea' B) 'sciencex' C) 'science' D) 'none' **Answer: C** — break stops at the first 'a', after printing 'science'.
102. With `x = 18`, code prints 'big' if x > 10 else 'small'. What prints? A) 'small' B) 'equal' C) 'none' D) 'big' **Answer: D** — 18 > 10 is True, so 'big' prints.
103. A function is defined as `def f(n): return n * 3`. What is `f(3)`? A) 9 B) 7 C) 8 D) 6 **Answer: A** — f(3) returns 3 × 3 = 9.
104. A recursive sum returns 0 for n = 0 and n + sum(n-1) otherwise. What is sum(9)? A) 47 B) 45 C) 46 D) 44 **Answer: B** — It adds 1 through 9, giving 45.
105. In `open(filename, 'r')`, what does the mode 'r' mean? A) reading a file in binary mode B) writing a file in binary mode C) reading an existing file in the sense used here D) appending to the file end **Answer: C** — Mode 'r' is for reading an existing file.
106. Which term means: a sequence of instructions that specifies how to perform a computation? A) natural language B) program C) named constant D) argument **Answer: B** — That definition describes program.
107. What is the value of `35 - 13` in Python? A) 24 B) 23 C) 21 D) 22 **Answer: D** — 35 - 13 = 22.
108. What is the value of `82 % 2` in Python? A) 0 B) 1 C) 3 D) 2 **Answer: A** — 82 = 41×2 + 0, so the remainder is 0.
109. What is the value of `6 ** 3` in Python? A) 21 B) 22 C) 20 D) 216 **Answer: D** — 6 to the power 3 is 216.
110. After `x = 18` then `y = 3` then `x, y = y, x`, what is `x`? A) 5 B) 3 C) 4 D) 2 **Answer: B** — Tuple assignment swaps the values, so x receives the old y, 3.
111. What is the value of `4 == 25` in Python? A) True B) None C) False D) TypeError **Answer: C** — 4 == 25 is False.
112. What is the value of `int('8') + 1` in Python? A) 9 B) 7 C) 8 D) 6 **Answer: A** — int('8') is 8, plus 1 gives 9.
113. For `s = 'student'`, what is `s[2:4]`? A) 'ude' B) 'ud' C) 'stud' D) 'udx' **Answer: B** — The slice takes indexes 2 up to but not including 4: 'ud'.
114. After `t = [16, 2]` then `t.insert(1, 18)`, what is `t`? A) [16, 2, 18] B) [16, 2] C) [16, 18, 2] D) [16, 18, 2, 0] **Answer: C** — insert places 18 at index 1, giving [16, 18, 2].
115. A function returns `a // b, a % b` with a = 8 and b = 4. What tuple is returned? A) (2, 0) B) (0, 2) C) (2,) D) (2, 0, 0) **Answer: A** — Quotient 2 and remainder 0 form the tuple (2, 0).
116. What list does `list(range(17))` give in Python? A) [1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17] B) [0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15] C) [0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17] D) [0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16] under the stated conditions **Answer: D** — range(17) gives 0 through 16.
117. With `x = 14`, code prints 'big' if x > 7 else 'small'. What prints? A) 'big' B) 'small' C) 'equal' D) 'none' **Answer: A** — 14 > 7 is True, so 'big' prints.
118. A function is defined as `def f(n): return n * 6`. What is `f(15)`? A) 92 B) 91 C) 89 D) 90 **Answer: D** — f(15) returns 15 × 6 = 90.
119. A recursive countdown prints n then calls itself with n-1 until 0. Starting at 7, how many numbers print? A) 9 B) 8 C) 7 D) 6 **Answer: C** — It prints 7 down to 1, which is 7 numbers.
120. A text file has 14 lines and a for loop reads the handle line by line. How many iterations run? A) 16 B) 14 C) 15 D) 13 **Answer: B** — Each line is one iteration, so 14 iterations run.
121. Which definition best fits 'complex number'? A) a table listing every input combination and its Boolean result B) a variable that builds up a running total inside a loop C) a number with real and imaginary parts such as 3 + 4j as described in the course module D) an argument bound to a parameter by name in the call **Answer: C** — Complex number: a number with real and imaginary parts such as 3 + 4j.
122. What is the value of `33 + 5` in Python? A) 40 B) 39 C) 37 D) 38 **Answer: D** — 33 + 5 = 38.
123. What is the value of `61 % 8` in Python? A) 7 B) 5 C) 6 D) 4 **Answer: B** — 61 = 7×8 + 5, so the remainder is 5.
124. What is the value of `5 + 3 * 4` in Python? A) 17 B) 19 C) 18 D) 16 **Answer: A** — Multiplication first: 3×4 = 12, then 5 + 12 = 17.
125. After `x = 8` then `x += 6` then `x -= 1`, what is `x`? A) 13 B) 15 C) 14 D) 12 **Answer: A** — x becomes 14, then decreases by 1 to 13.
126. What is the value of `9 >= 4` in Python? A) False B) True C) None D) TypeError **Answer: B** — 9 >= 4 is True.
127. What does `print(type(19 // 2))` show in Python 3? A) <class 'float'> B) <class 'str'> C) <class 'int'> D) <class 'bool'> **Answer: C** — Floor division of two ints gives an int.
128. For `s = 'nifas'`, what is `s[0:1]`? A) 'ni' B) 'nx' C) 'nifas' D) 'n' **Answer: D** — The slice takes indexes 0 up to but not including 1: 'n'.
129. After `t = [13, 2]` then `t[0] = 15`, what is `t`? A) [13, 2] B) [13, 15] C) [15, 2] D) [15, 2, 0] **Answer: C** — Lists are mutable, so index 0 becomes 15: [15, 2].
130. For `t = (26, 8)`, what is `len(t)`? A) 4 B) 2 C) 3 D) 1 **Answer: B** — The tuple has two elements.
131. Nested loops run an outer `for i in range(8):` with inner `for j in range(5):`. How many times does the inner body run in total? A) 40 B) 42 C) 41 D) 39 **Answer: A** — The inner loop finishes 5 times for each of 8 outer steps: 40.
132. With `x = 13`, code prints 'big' if x > 10 else 'small'. What prints? A) 'small' B) 'equal' C) 'none' D) 'big' **Answer: D** — 13 > 10 is True, so 'big' prints.
133. What is `max(16, 7, 23)` in Python? A) 25 B) 24 C) 23 D) 22 **Answer: C** — max returns the largest argument, 23.
134. A recursive sum returns 0 for n = 0 and n + sum(n-1) otherwise. What is sum(10)? A) 57 B) 55 C) 56 D) 54 **Answer: B** — It adds 1 through 10, giving 55.
135. Which error does writing to a protected system file without permission raise in Python? A) ZeroDivisionError B) FileNotFoundError C) IndentationError D) PermissionError **Answer: D** — The operating system refuses the write access.
136. Which definition best fits 'TypeError'? A) the error raised when an operation is used on a wrong type as used in this course B) the study of computation and what can be solved by step-by-step processes C) binary 0s and 1s that a computer understands directly D) an unnamed constant value appearing directly in code **Answer: A** — Typeerror: the error raised when an operation is used on a wrong type.
137. What is the value of `14 + 14` in Python? A) 30 B) 29 C) 28 D) 27 **Answer: C** — 14 + 14 = 28.
138. What is the value of `82 % 9` in Python? A) 3 B) 1 C) 2 D) 0 **Answer: B** — 82 = 9×9 + 1, so the remainder is 1.
139. What is the value of `2 + 6 ** 2` in Python? A) 40 B) 39 C) 37 D) 38 **Answer: D** — Power first: 6**2 = 36, then 2 + 36 = 38.
140. After `x = 2` then `x = x + 6`, what is `x`? A) 8 B) 9 C) 7 D) 6 **Answer: A** — The right side uses the old x: 2 + 6 = 8, stored back in x.
141. What is the value of `not (6 == 3)` in Python? A) False B) None C) True D) ValueError **Answer: C** — 6 == 3 is False, and not flips it to True.
142. What is the value of `int('53') + 1` in Python? A) 56 B) 55 C) 53 D) 54 **Answer: D** — int('53') is 53, plus 1 gives 54.
143. For `s = 'bajaj'`, what is `s[0:2]`? A) 'ba' B) 'baj' C) 'bax' D) 'bajaj' **Answer: A** — The slice takes indexes 0 up to but not including 2: 'ba'.
144. After `t = [19, 14]` then `t.append(33)`, what is `t`? A) [19, 14] B) [19, 14, 33] C) [19, 14, 19] D) [19, 14, 33, 0] **Answer: B** — append adds 33 at the end, giving [19, 14, 33].
145. For `t = (16, 5)`, what is `len(t)`? A) 4 B) 2 C) 3 D) 1 **Answer: B** — The tuple has two elements.
146. What list does `list(range(0, 4, 2))` give in Python? A) [0, 2] B) [0, 1, 2, 3] C) [1, 3] D) [0, 2, 4] **Answer: A** — The step of 2 takes every second value from 0 toward 4.
147. With `x = 4`, a nested test prints 'positive even' only when x > 0 and x % 2 == 0, else 'other'. What prints? A) 'other' B) 'positive odd number' C) 'none' D) 'positive even' **Answer: D** — x = 4 meets both conditions, so 'positive even' prints.
148. A function is defined as `def g(n, m=11): return n + m`. What is `g(12, 14)`? A) 28 B) 27 C) 26 D) 25 **Answer: C** — The given argument overrides the default: 12 + 14 = 26.
149. A recursive countdown prints n then calls itself with n-1 until 0. Starting at 9, how many numbers print? A) 7 B) 8 C) 6 D) 9 **Answer: D** — It prints 9 down to 1, which is 9 numbers.
150. What does the file method `write(s)` do? A) returns one line from the file in a Python program B) writes the string s to the file in the sense used here C) returns all lines as a list D) returns whole file content **Answer: B** — write(s) writes the string s to the file.
151. Which term means: an instruction the interpreter executes, such as assignment or print? A) statement B) concatenation C) while loop D) postcondition **Answer: A** — That definition describes statement.
152. What is the value of `16 - 2` in Python? A) 16 B) 15 C) 14 D) 13 **Answer: C** — 16 - 2 = 14.
153. What is the value of `73 / 8` in Python 3, rounded to 4 decimal places? A) 9.135 B) 8.125 C) 9.125 D) 18.25 **Answer: C** — True division always gives a float: 73 / 8 is about 9.125.
154. What is the value of `13 + 3 * 2` in Python? A) 21 B) 20 C) 18 D) 19 **Answer: D** — Multiplication first: 3×2 = 6, then 13 + 6 = 19.
155. After `hours = 11` then `rate = 2` then `pay = hours * rate`, what is `pay`? A) 22 B) 24 C) 23 D) 21 **Answer: A** — pay = 11 × 2 = 22.
156. What is the value of `11 > 17 or 17 < 10` in Python? A) True B) False C) None D) TypeError **Answer: B** — Left side is False and right side is False; or needs one True, giving False.
157. What is the value of `float(2)` in Python? A) 4 B) 3 C) 1 D) 2 **Answer: D** — float() converts the integer 2 to 2.
158. What is `'genna'.upper()` in Python? A) 'GENNA' B) 'genna' C) 'Genna' D) 'GENNAX' **Answer: A** — upper() returns an all-capitals copy: 'GENNA'.
159. After `t = [16, 4]` then `t.append(20)`, what is `t`? A) [16, 4] B) [16, 4, 20] C) [16, 4, 16] D) [16, 4, 20, 0] **Answer: B** — append adds 20 at the end, giving [16, 4, 20].
160. For `t = (28, 11)`, what is `len(t)`? A) 4 B) 3 C) 2 D) 1 **Answer: C** — The tuple has two elements.
161. Nested loops run an outer `for i in range(4):` with inner `for j in range(2):`. How many times does the inner body run in total? A) 9 B) 7 C) 6 D) 8 **Answer: D** — The inner loop finishes 2 times for each of 4 outer steps: 8.
162. With `x = 13`, code prints 'big' if x > 19 else 'small'. What prints? A) 'big' B) 'small' C) 'equal' D) 'none' **Answer: B** — 13 > 19 is False, so 'small' prints.
163. A function is defined as `def f(n): return n * 8`. What is `f(2)`? A) 18 B) 17 C) 16 D) 15 **Answer: C** — f(2) returns 2 × 8 = 16.
164. A recursive factorial uses base case 0! = 1 and n! = n × (n-1)!. What is 4!? A) 24 B) 26 C) 25 D) 23 **Answer: A** — 4! equals 24 by repeated multiplication down to 1.
165. In `open(filename, 'wb')`, what does the mode 'wb' mean? A) reading a file in binary mode in a Python program B) appending to the file end C) reading an existing file D) writing a file in binary mode under the stated conditions **Answer: D** — Mode 'wb' is for writing a file in binary mode.
166. Which term means: binary 0s and 1s that a computer understands directly? A) computational thinking B) machine language C) bool D) accumulator **Answer: B** — That definition describes machine language.
167. What is the value of `22 * 2` in Python? A) 46 B) 45 C) 44 D) 43 **Answer: C** — 22 * 2 = 44.
168. What is the value of `88 / 8` in Python 3, rounded to 4 decimal places? A) 11 B) 13 C) 12 D) 10 **Answer: A** — True division always gives a float: 88 / 8 is about 11.
169. What is the value of `(1 + 8) * 2` in Python? A) 18 B) 20 C) 19 D) 17 **Answer: A** — Parentheses first: 1+8 = 9, then ×2 = 18.
170. After `x = 20` then `x += 2` then `x -= 1`, what is `x`? A) 23 B) 22 C) 21 D) 20 **Answer: C** — x becomes 22, then decreases by 1 to 21.
171. What is the value of `20 >= 22` in Python? A) True B) False C) None D) TypeError **Answer: B** — 20 >= 22 is False.
172. In Python, `type(3 + 4j)` reports which type name? A) NoneType B) float C) tuple D) complex **Answer: D** — 3 + 4j is a value of type complex.
173. What is `'merkato'.upper()` in Python? A) 'merkato' B) 'Merkato' C) 'MERKATO' D) 'MERKATOX' **Answer: C** — upper() returns an all-capitals copy: 'MERKATO'.
174. After `t = [19, 10]` then `t[0] = 29`, what is `t`? A) [19, 10] B) [19, 29] C) [29, 10, 0] D) [29, 10] **Answer: D** — Lists are mutable, so index 0 becomes 29: [29, 10].
175. For `t = (6, 6, 12)`, what is `t[2]`? A) 14 B) 12 C) 13 D) 11 **Answer: B** — Index 2 holds the third element, 12.
176. What list does `list(range(11))` give in Python? A) [0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10] as described in the course module B) [1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11] C) [0, 1, 2, 3, 4, 5, 6, 7, 8, 9] D) [0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11] **Answer: A** — range(11) gives 0 through 10.
177. With `x = 16`, an if-else prints 'even' when x % 2 == 0 and 'odd' otherwise. What prints? A) 'odd' B) 'neither' C) 'none' D) 'even' **Answer: D** — 16 % 2 is 0, so the 'even' branch runs.
178. A function is defined as `def g(n, m=9): return n + m`. What is `g(15)`? A) 26 B) 25 C) 24 D) 23 **Answer: C** — The default m = 9 is used, so 15 + 9 = 24.
179. A recursive sum returns 0 for n = 0 and n + sum(n-1) otherwise. What is sum(6)? A) 23 B) 21 C) 22 D) 20 **Answer: B** — It adds 1 through 6, giving 21.
180. A text file has 2 lines and a for loop reads the handle line by line. How many iterations run? A) 2 B) 4 C) 3 D) 1 **Answer: A** — Each line is one iteration, so 2 iterations run.
181. Which definition best fits 'type conversion'? A) a function provided with Python, such as print or len B) changing a value from one type to another, such as int('123') as used in this course C) a statement that exits the current loop immediately D) a function that returns True or False, hiding a complicated test **Answer: B** — Type conversion: changing a value from one type to another, such as int('123').
182. What is the value of `39 + 12` in Python? A) 51 B) 53 C) 52 D) 50 **Answer: A** — 39 + 12 = 51.
183. What is the value of `52 // 2` in Python? A) 28 B) 27 C) 26 D) 25 **Answer: C** — Floor division: 52 // 2 = 26, discarding the remainder 0.
184. What is the value of `14 * 3 - 2` in Python? A) 42 B) 41 C) 39 D) 40 **Answer: D** — Multiplication first: 14×3 = 42, then minus 2 gives 40.
185. After `x = 10` then `x = x + 11`, what is `x`? A) 23 B) 21 C) 22 D) 20 **Answer: B** — The right side uses the old x: 10 + 11 = 21, stored back in x.
186. What is the value of `18 != 28` in Python? A) False B) None C) True D) TypeError **Answer: C** — 18 != 28 is True.
187. What is the value of `float(44)` in Python? A) 44 B) 46 C) 45 D) 43 **Answer: A** — float() converts the integer 44 to 44.
188. For `s = 'kitfo'`, what is `s[0:2]`? A) 'kit' B) 'kix' C) 'kitfo' D) 'ki' **Answer: D** — The slice takes indexes 0 up to but not including 2: 'ki'.
189. What is `[15] * 3` in Python? A) [15, 15, 15] B) [45] C) [15, 15] D) [15, 15, 15, 15] **Answer: A** — * repeats the list three times: [15, 15, 15].
190. For `t = (8, 10, 18)`, what is `t[2]`? A) 20 B) 19 C) 17 D) 18 **Answer: D** — Index 2 holds the third element, 18.
191. How many times does the body of `for i in range(5):` run? A) 7 B) 5 C) 6 D) 4 **Answer: B** — range(5) has 5 values, so the body runs 5 times.
192. A grade program gives A from 85, B from 70, C from 50, D from 40, else F. What grade is a score of 70? A) 'Axx' B) 'C' C) 'B' D) 'F' **Answer: C** — A score of 70 falls in the B band of the chained conditional.
193. A function is defined as `def g(n, m=8): return n + m`. What is `g(14)`? A) 24 B) 23 C) 22 D) 21 **Answer: C** — The default m = 8 is used, so 14 + 8 = 22.
194. Fibonacci numbers start f(0) = 0, f(1) = 1 and f(n) = f(n-1) + f(n-2). What is f(14)? A) 37 B) 377 C) 38 D) 36 **Answer: B** — Building the sequence 0, 1, 1, 2, 3, 5, 8 gives f(14) = 377.
195. Which error does `open('missing.txt', 'r')` when the file does not exist raise in Python? A) ZeroDivisionError or a related exception type B) IndentationError C) PermissionError D) FileNotFoundError **Answer: D** — Opening a missing file for reading fails.
196. Which term means: the structure rules saying which strings of symbols are well formed? A) syntax B) bytecode C) operator precedence D) chained conditional **Answer: A** — That definition describes syntax.
197. What is the value of `33 - 6` in Python? A) 27 B) 29 C) 28 D) 26 **Answer: A** — 33 - 6 = 27.
198. What is the value of `10 % 2` in Python? A) 1 B) 3 C) 0 D) 2 **Answer: C** — 10 = 5×2 + 0, so the remainder is 0.
199. What is the value of `8 + 7 ** 2` in Python? A) 59 B) 58 C) 56 D) 57 **Answer: D** — Power first: 7**2 = 49, then 8 + 49 = 57.
200. After `x = 5` then `y = 10` then `x, y = y, x`, what is `x`? A) 12 B) 10 C) 11 D) 9 **Answer: B** — Tuple assignment swaps the values, so x receives the old y, 10.
201. What is the value of `19 >= 19` in Python? A) True B) False C) None D) TypeError **Answer: A** — 19 >= 19 is True.
202. What does `print(type(9 / 2))` show in Python 3? A) <class 'int'> B) <class 'str'> C) <class 'bool'> D) <class 'float'> **Answer: D** — / always gives a float, even when the result is whole.
203. For `s = 'science'`, what is `s[4]`? A) 'c' B) 'n' C) 's' D) 'nn' **Answer: B** — Indexing starts at 0, so position 4 of 'science' is 'n'.
204. After `t = [5, 2]` then `t.append(7)`, what is `t`? A) [5, 2] B) [5, 2, 5] C) [5, 2, 7] D) [5, 2, 7, 0] **Answer: C** — append adds 7 at the end, giving [5, 2, 7].
205. For `d = {'milk': 10, 'sugar': 25, 'coffee': 40}`, what is `'zz' in d`? A) False B) True C) None D) KeyError **Answer: A** — 'zz' is not a key, so in gives False without an error.
206. What list does `list(range(0, 6))` give in Python? A) [0, 1, 2, 3, 4, 5, 6] B) [1, 2, 3, 4, 5] C) [0, 1, 2, 3, 4, 5] in the sense used here D) 'none' **Answer: C** — range starts at 0 and stops before 6.
207. With `x = 11`, code prints 'big' if x > 13 else 'small'. What prints? A) 'big' B) 'small' C) 'equal' D) 'none' **Answer: B** — 11 > 13 is False, so 'small' prints.
208. After `import math`, what is `math.sqrt(16)` in Python? A) 6 B) 5 C) 3 D) 4 **Answer: D** — The square root of 16 is 4, returned as a float.
209. A recursive sum returns 0 for n = 0 and n + sum(n-1) otherwise. What is sum(13)? A) 93 B) 92 C) 90 D) 91 **Answer: D** — It adds 1 through 13, giving 91.
210. A text file has 5 lines and a for loop reads the handle line by line. How many iterations run? A) 7 B) 5 C) 6 D) 4 **Answer: B** — Each line is one iteration, so 5 iterations run.
211. Which definition best fits 'exponentiation'? A) raising a number to a power, written with `**` under the stated conditions B) whether a value counts as true or false in a test C) the error raised when code breaks Python grammar rules D) a language close to human language that hides machine details **Answer: A** — Exponentiation: raising a number to a power, written with `**`.
212. What is the value of `14 * 2` in Python? A) 30 B) 29 C) 28 D) 27 **Answer: C** — 14 * 2 = 28.
213. What is the value of `46 % 2` in Python? A) 0 B) 1 C) 3 D) 2 **Answer: A** — 46 = 23×2 + 0, so the remainder is 0.
214. What is the value of `(1 + 5) * 6` in Python? A) 38 B) 37 C) 35 D) 36 **Answer: D** — Parentheses first: 1+5 = 6, then ×6 = 36.
215. After `hours = 13` then `rate = 3` then `pay = hours * rate`, what is `pay`? A) 41 B) 39 C) 40 D) 38 **Answer: B** — pay = 13 × 3 = 39.
216. What is the value of `8 > 16` in Python? A) True B) None C) False D) TypeError **Answer: C** — 8 > 16 is False.
217. What is the value of `int('17') + 1` in Python? A) 20 B) 19 C) 17 D) 18 **Answer: D** — int('17') is 17, plus 1 gives 18.
218. For `s = 'coffee'`, what is `s[1:5]`? A) 'offee' B) 'offe' C) 'coffe' D) 'offex' **Answer: B** — The slice takes indexes 1 up to but not including 5: 'offe'.
219. After `t = [2, 14]` then `t.insert(1, 16)`, what is `t`? A) [2, 14, 16] B) [2, 14] C) [2, 16, 14] D) [2, 16, 14, 0] **Answer: C** — insert places 16 at index 1, giving [2, 16, 14].
220. A function returns `a // b, a % b` with a = 16 and b = 10. What tuple is returned? A) (1, 6) B) (6, 1) C) (1,) D) (1, 6, 0) **Answer: A** — Quotient 1 and remainder 6 form the tuple (1, 6).
221. Nested loops run an outer `for i in range(2):` with inner `for j in range(5):`. How many times does the inner body run in total? A) 12 B) 11 C) 10 D) 9 **Answer: C** — The inner loop finishes 5 times for each of 2 outer steps: 10.
222. With `x = 19`, code prints 'big' if x > 19 else 'small'. What prints? A) 'big' B) 'small' C) 'equal' D) 'none' **Answer: B** — 19 > 19 is False, so 'small' prints.
223. A function is defined as `def g(n, m=5): return n + m`. What is `g(3, 8)`? A) 13 B) 12 C) 10 D) 11 **Answer: D** — The given argument overrides the default: 3 + 8 = 11.
224. A recursive factorial uses base case 0! = 1 and n! = n × (n-1)!. What is 7!? A) 5040 B) 504 C) 505 D) 503 **Answer: A** — 7! equals 5040 by repeated multiplication down to 1.
225. Which error does `print(10 / 0)` raise in Python? A) FileNotFoundError or a related exception type B) ZeroDivisionError C) IndentationError D) PermissionError **Answer: B** — Division by zero is not allowed.
226. Which term means: leading spaces that mark blocks of code in Python? A) infinite loop B) recursion C) indentation D) persistence **Answer: C** — That definition describes indentation.
227. What is the value of `12 + 9` in Python? A) 21 B) 23 C) 22 D) 20 **Answer: A** — 12 + 9 = 21.
228. What is the value of `61 // 9` in Python? A) 8 B) 7 C) 5 D) 6 **Answer: D** — Floor division: 61 // 9 = 6, discarding the remainder 7.
229. What is the value of `(1 + 2) * 6` in Python? A) 20 B) 18 C) 19 D) 17 **Answer: B** — Parentheses first: 1+2 = 3, then ×6 = 18.
230. After `x = 29` then `x += 7` then `x -= 1`, what is `x`? A) 35 B) 37 C) 36 D) 34 **Answer: A** — x becomes 36, then decreases by 1 to 35.
231. What is the value of `29 < 28` in Python? A) True B) None C) False D) TypeError **Answer: C** — 29 < 28 is False.
232. What is the value of `float(29)` in Python? A) 31 B) 30 C) 28 D) 29 **Answer: D** — float() converts the integer 29 to 29.
233. For `s = 'santim'`, what is `s[4:5]`? A) 'im' B) 'i' C) 'santi' D) 'ix' **Answer: B** — The slice takes indexes 4 up to but not including 5: 'i'.
234. After `t = [4, 2]` then `t.append(6)`, what is `t`? A) [4, 2] B) [4, 2, 4] C) [4, 2, 6] D) [4, 2, 6, 0] **Answer: C** — append adds 6 at the end, giving [4, 2, 6].
235. For `d = {'January': 31, 'February': 28, 'March': 31}`, what is `d['January']`? A) 31 B) 33 C) 32 D) 30 **Answer: A** — The key 'January' maps to 31.
236. With `x = 14`, a while loop runs while `x < 23` and adds 2 to x each time. What is x when the loop ends? A) 26 B) 25 C) 23 D) 24 **Answer: D** — The loop stops at the first x not below 23, which is 24.
237. With `x = 6`, code prints 'big' if x > 4 else 'small'. What prints? A) 'small' B) 'equal' C) 'big' D) 'none' **Answer: C** — 6 > 4 is True, so 'big' prints.
238. A function is defined as `def g(n, m=8): return n + m`. What is `g(6)`? A) 14 B) 16 C) 15 D) 13 **Answer: A** — The default m = 8 is used, so 6 + 8 = 14.
239. Fibonacci numbers start f(0) = 0, f(1) = 1 and f(n) = f(n-1) + f(n-2). What is f(6)? A) 9 B) 8 C) 7 D) 6 **Answer: B** — Building the sequence 0, 1, 1, 2, 3, 5, 8 gives f(6) = 8.
240. A text file has 8 lines and a for loop reads the handle line by line. How many iterations run? A) 9 B) 7 C) 6 D) 8 **Answer: D** — Each line is one iteration, so 8 iterations run.
241. Which term means: text after # that Python ignores, written to explain code to people? A) Boolean expression B) comment C) for loop D) recursion **Answer: B** — That definition describes comment.
242. What is the value of `36 - 6` in Python? A) 32 B) 31 C) 29 D) 30 **Answer: D** — 36 - 6 = 30.
243. What is the value of `25 / 3` in Python 3, rounded to 4 decimal places? A) 9.3333 B) 7.3333 C) 8.3333 D) 8.3343 **Answer: C** — True division always gives a float: 25 / 3 is about 8.3333.
244. What is the value of `(13 + 3) * 4` in Python? A) 64 B) 66 C) 65 D) 63 **Answer: A** — Parentheses first: 13+3 = 16, then ×4 = 64.
245. After `x = 11` then `x += 8` then `x -= 1`, what is `x`? A) 20 B) 19 C) 18 D) 17 **Answer: C** — x becomes 19, then decreases by 1 to 18.
246. What is the value of `6 < 19` in Python? A) False B) True C) None D) TypeError **Answer: B** — 6 < 19 is True.
247. In Python, `type([1, 2])` reports which type name? A) list B) NoneType C) complex D) float **Answer: A** — [1, 2] is a value of type list.
248. What is `'telebirr'.count('t')` in Python? A) 3 B) 2 C) 0 D) 1 **Answer: D** — 't' occurs 1 time(s) in 'telebirr'.
249. For `a = [2, 4, 6, 8, 10, 12]`, what is `min(a)`? A) 4 B) 2 C) 3 D) 1 **Answer: B** — The smallest element is 2.
250. For `t = (26, 7, 33)`, what is `t[2]`? A) 35 B) 34 C) 32 D) 33 **Answer: D** — Index 2 holds the third element, 33.
251. With `x = 7`, a while loop runs while `x < 13` and adds 2 to x each time. How many iterations run? A) 5 B) 4 C) 3 D) 2 **Answer: C** — x takes values from 7 upward by 2 while below 13: 3 iterations.
252. With `x = 10`, code prints 'big' if x > 7 else 'small'. What prints? A) 'big' B) 'small' C) 'equal' D) 'none' **Answer: A** — 10 > 7 is True, so 'big' prints.
253. A function is defined as `def g(n, m=2): return n + m`. What is `g(2)`? A) 6 B) 4 C) 5 D) 3 **Answer: B** — The default m = 2 is used, so 2 + 2 = 4.
254. A recursive countdown prints n then calls itself with n-1 until 0. Starting at 13, how many numbers print? A) 13 B) 15 C) 14 D) 12 **Answer: A** — It prints 13 down to 1, which is 13 numbers.
255. Which error does inconsistent indentation inside an if block raise in Python? A) ZeroDivisionError B) FileNotFoundError C) IndentationError D) PermissionError **Answer: C** — Block lines must line up consistently.
256. Which term means: the order in which operators are evaluated in an expression? A) computational thinking B) accumulator C) base case D) operator precedence **Answer: D** — That definition describes operator precedence.
257. What is the value of `36 * 4` in Python? A) 144 B) 14 C) 15 D) 13 **Answer: A** — 36 * 4 = 144.
258. What is the value of `61 % 4` in Python? A) 3 B) 2 C) 0 D) 1 **Answer: D** — 61 = 15×4 + 1, so the remainder is 1.
259. What is the value of `10 * 5 - 5` in Python? A) 47 B) 46 C) 45 D) 44 **Answer: C** — Multiplication first: 10×5 = 50, then minus 5 gives 45.
260. After `hours = 19` then `rate = 8` then `pay = hours * rate`, what is `pay`? A) 15 B) 152 C) 16 D) 14 **Answer: B** — pay = 19 × 8 = 152.
261. What is the value of `7 > 17 or 17 < 10` in Python? A) True B) None C) False D) TypeError **Answer: C** — Left side is False and right side is False; or needs one True, giving False.
262. What does `print(type(12 / 2))` show in Python 3? A) <class 'float'> B) <class 'int'> C) <class 'str'> D) <class 'bool'> **Answer: A** — / always gives a float, even when the result is whole.
263. For `s = 'telebirr'`, what is `s[-1]`? A) 't' B) 'r' C) 'e' D) 'rr' **Answer: B** — Index -1 is the last character, 'r'.
264. What is `[6] * 3` in Python? A) [18] B) [6, 6] C) [6, 6, 6, 6] D) [6, 6, 6] **Answer: D** — * repeats the list three times: [6, 6, 6].
265. For `t = (10, 11, 21)`, what is `t[2]`? A) 23 B) 21 C) 22 D) 20 **Answer: B** — Index 2 holds the third element, 21.
266. Nested loops run an outer `for i in range(2):` with inner `for j in range(3):`. How many times does the inner body run in total? A) 8 B) 7 C) 5 D) 6 **Answer: D** — The inner loop finishes 3 times for each of 2 outer steps: 6.
267. With `x = 8`, code prints 'big' if x > 1 else 'small'. What prints? A) 'small' B) 'equal' C) 'big' D) 'none' **Answer: C** — 8 > 1 is True, so 'big' prints.
268. A function is defined as `def g(n, m=11): return n + m`. What is `g(13)`? A) 24 B) 26 C) 25 D) 23 **Answer: A** — The default m = 11 is used, so 13 + 11 = 24.
269. A recursive countdown prints n then calls itself with n-1 until 0. Starting at 12, how many numbers print? A) 12 B) 14 C) 13 D) 11 **Answer: A** — It prints 12 down to 1, which is 12 numbers.
270. A text file has 9 lines and a for loop reads the handle line by line. How many iterations run? A) 7 B) 8 C) 6 D) 9 **Answer: D** — Each line is one iteration, so 9 iterations run.
271. Which definition best fits 'semantics'? A) the study of computation and what can be solved by step-by-step processes B) a variable name chosen as a memory aid for what it stores C) the meaning associated with a correct statement in a language as described in the course module D) a named sequence of statements that performs a computation **Answer: C** — Semantics: the meaning associated with a correct statement in a language.
272. What is the value of `39 - 2` in Python? A) 39 B) 37 C) 38 D) 36 **Answer: B** — 39 - 2 = 37.
273. What is the value of `-37 % 9` in Python? A) 9 B) 7 C) 6 D) 8 **Answer: D** — The remainder takes the sign of the divisor: -37 = -5×9 + 8.
274. What is the value of `5 + 8 * 5` in Python? A) 45 B) 47 C) 46 D) 44 **Answer: A** — Multiplication first: 8×5 = 40, then 5 + 40 = 45.
275. After `x = 3` then `y = 9` then `x, y = y, x`, what is `x`? A) 7 B) 8 C) 9 D) 6 **Answer: C** — Tuple assignment swaps the values, so x receives the old y, 9.
276. What is the value of `10 < 13` in Python? A) False B) True C) None D) TypeError **Answer: B** — 10 < 13 is True.
277. What is the value of `int('26') + 1` in Python? A) 29 B) 28 C) 27 D) 26 **Answer: C** — int('26') is 26, plus 1 gives 27.
278. For `s = 'kirkos'`, what is `s[0:6]`? A) 'kirkosx' B) 'kirkos' C) 'none' D) 'all of these values' **Answer: B** — The slice takes indexes 0 up to but not including 6: 'kirkos'.
279. What is `[3, 14] + [17]` in Python? A) [17] B) [3, 14] C) [3, 14, 17, 1] D) [3, 14, 17] **Answer: D** — + concatenates lists into a new list [3, 14, 17].
280. For `t = (20, 11, 31)`, what is `t[2]`? A) 31 B) 33 C) 32 D) 30 **Answer: A** — Index 2 holds the third element, 31.
281. What list does `list(range(4, 16, 2))` give in Python? A) [4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15] B) [5, 7, 9, 11, 13, 15] C) [4, 6, 8, 10, 12, 14, 16] D) [4, 6, 8, 10, 12, 14] as used in this course **Answer: D** — The step of 2 takes every second value from 4 toward 16.
282. With `x = 12`, code prints 'big' if x > 1 else 'small'. What prints? A) 'big' B) 'small' C) 'equal' D) 'none' **Answer: A** — 12 > 1 is True, so 'big' prints.
283. After `import math`, what is `math.sqrt(25)` in Python? A) 6 B) 4 C) 5 D) 7 **Answer: C** — The square root of 25 is 5, returned as a float.
284. A recursive factorial uses base case 0! = 1 and n! = n × (n-1)!. What is 10!? A) 362880 B) 3628800 C) 362881 D) 362879 **Answer: B** — 10! equals 3628800 by repeated multiplication down to 1.
285. A text file has 4 lines and a for loop reads the handle line by line. How many iterations run? A) 4 B) 6 C) 5 D) 3 **Answer: A** — Each line is one iteration, so 4 iterations run.
286. Which definition best fits 'operator precedence'? A) the study of computation and what can be solved by step-by-step processes B) leading spaces that mark blocks of code in Python C) the order in which operators are evaluated in an expression in the sense used here D) the special value returned when a function returns nothing **Answer: C** — Operator precedence: the order in which operators are evaluated in an expression.
287. What is the value of `33 * 5` in Python? A) 16 B) 17 C) 15 D) 165 **Answer: D** — 33 * 5 = 165.
288. What is the value of `13 / 10` in Python 3, rounded to 4 decimal places? A) 3.3 B) 1.3 C) 2.3 D) 0.3 **Answer: B** — True division always gives a float: 13 / 10 is about 1.3.
289. What is the value of `(12 + 6) * 5` in Python? A) 90 B) 92 C) 91 D) 89 **Answer: A** — Parentheses first: 12+6 = 18, then ×5 = 90.
290. After `x = 15` then `y = 9` then `x, y = y, x`, what is `x`? A) 7 B) 9 C) 8 D) 6 **Answer: B** — Tuple assignment swaps the values, so x receives the old y, 9.
291. What is the value of `19 == 19` in Python? A) False B) None C) TypeError D) True **Answer: D** — 19 == 19 is True.
292. In Python, `type(None)` reports which type name? A) NoneType value B) float C) NoneType D) tuple **Answer: C** — None is a value of type NoneType.
293. For `s = 'student'`, what is `s[0:3]`? A) 'stud' B) 'stux' C) 'stu' D) 'student' **Answer: C** — The slice takes indexes 0 up to but not including 3: 'stu'.
294. After `t = [16, 14]` then `t[0] = 30`, what is `t`? A) [16, 14] B) [30, 14] C) [16, 30] D) [30, 14, 0] **Answer: B** — Lists are mutable, so index 0 becomes 30: [30, 14].
295. For `t = (18, 10)`, what is `len(t)`? A) 2 B) 4 C) 3 D) 1 **Answer: A** — The tuple has two elements.
296. What list does `list(range(8, 14, 2))` give in Python? A) [8, 9, 10, 11, 12, 13] B) [9, 11, 13] C) [8, 10, 12, 14] D) [8, 10, 12] **Answer: D** — The step of 2 takes every second value from 8 toward 14.
297. With `x = 19`, code prints 'big' if x > 7 else 'small'. What prints? A) 'small' B) 'equal' C) 'big' D) 'none' **Answer: C** — 19 > 7 is True, so 'big' prints.
298. What is `max(5, 3, 8)` in Python? A) 9 B) 7 C) 6 D) 8 **Answer: D** — max returns the largest argument, 8.
299. A recursive factorial uses base case 0! = 1 and n! = n × (n-1)!. What is 6!? A) 72 B) 720 C) 73 D) 71 **Answer: B** — 6! equals 720 by repeated multiplication down to 1.
300. Which error does `print([1, 2] + 3)` raise in Python? A) TypeError B) ZeroDivisionError C) FileNotFoundError D) IndentationError **Answer: A** — A list can only be concatenated with another list.
301. Which term means: string ordering by character codes from the first character? A) computational thinking B) lexicographic order C) abstraction D) literal **Answer: B** — That definition describes lexicographic order.
302. What is the value of `24 * 14` in Python? A) 33 B) 34 C) 32 D) 336 **Answer: D** — 24 * 14 = 336.
303. What is the value of `7 / 11` in Python 3, rounded to 4 decimal places? A) 0.6364 B) 1.6364 C) 0.6374 D) 1.2728 **Answer: A** — True division always gives a float: 7 / 11 is about 0.6364.
304. What is the value of `(10 + 6) * 6` in Python? A) 98 B) 97 C) 96 D) 95 **Answer: C** — Parentheses first: 10+6 = 16, then ×6 = 96.
305. After `x = 27` then `y = 7` then `x, y = y, x`, what is `x`? A) 9 B) 8 C) 6 D) 7 **Answer: D** — Tuple assignment swaps the values, so x receives the old y, 7.
306. What is the value of `17 >= 19` in Python? A) True B) False C) None D) TypeError **Answer: B** — 17 >= 19 is False.
307. What does `print(type(8 / 2))` show in Python 3? A) <class 'float'> B) <class 'int'> C) <class 'str'> D) <class 'bool'> **Answer: A** — / always gives a float, even when the result is whole.
308. For `s = 'student'`, what is `s[3]`? A) 'e' B) 's' C) 'd' D) 'dd' **Answer: C** — Indexing starts at 0, so position 3 of 'student' is 'd'.
309. After `t = [3, 4]` then `t.append(7)`, what is `t`? A) [3, 4] B) [3, 4, 7] C) [3, 4, 3] D) [3, 4, 7, 0] **Answer: B** — append adds 7 at the end, giving [3, 4, 7].
310. After `d = {}` then `d['x'] = 4` then `d['x'] = 9`, what is `d['x']`? A) 9 B) 7 C) 8 D) 6 **Answer: A** — Assigning an existing key replaces its value with 9.
311. A loop adds every n in `range(1, 7)` into total starting at 0. What is total at the end? A) 23 B) 22 C) 20 D) 21 **Answer: D** — The sum 1 to 6 is 21.
312. A grade program gives A from 85, B from 70, C from 50, D from 40, else F. What grade is a score of 50? A) 'A' B) 'F' C) 'C' D) 'pass mark' **Answer: C** — A score of 50 falls in the C band of the chained conditional.
313. A function is defined as `def g(n, m=2): return n + m`. What is `g(17, 5)`? A) 22 B) 24 C) 23 D) 21 **Answer: A** — The given argument overrides the default: 17 + 5 = 22.
314. A recursive sum returns 0 for n = 0 and n + sum(n-1) otherwise. What is sum(2)? A) 5 B) 4 C) 2 D) 3 **Answer: D** — It adds 1 through 2, giving 3.
315. What does the file method `close()` do? A) writes the string s to the file B) closes the file handle under the stated conditions C) returns one line from the file D) returns all lines as a list **Answer: B** — close() closes the file handle.
316. Which term means: two names referring to the same object, so changes show in both? A) tuple B) lexicographic order C) aliasing D) computation **Answer: C** — That definition describes aliasing.
317. What is the value of `32 + 7` in Python? A) 41 B) 40 C) 38 D) 39 **Answer: D** — 32 + 7 = 39.
318. What is the value of `52 // 4` in Python? A) 15 B) 14 C) 13 D) 12 **Answer: C** — Floor division: 52 // 4 = 13, discarding the remainder 0.
319. What is the value of `6 * 7 - 5` in Python? A) 37 B) 39 C) 38 D) 36 **Answer: A** — Multiplication first: 6×7 = 42, then minus 5 gives 37.
320. After `x = 15` then `x = x + 7`, what is `x`? A) 24 B) 22 C) 23 D) 21 **Answer: B** — The right side uses the old x: 15 + 7 = 22, stored back in x.
321. What is the value of `3 <= 7` in Python? A) False B) True C) None D) TypeError **Answer: B** — 3 <= 7 is True.
322. What is the value of `int('56') + 1` in Python? A) 59 B) 58 C) 57 D) 56 **Answer: C** — int('56') is 56, plus 1 gives 57.
323. For `s = 'science'`, what is `s[2:7]`? A) 'science' B) 'iencex' C) 'none' D) 'ience' **Answer: D** — The slice takes indexes 2 up to but not including 7: 'ience'.
324. After `t = [15, 2]` then `t[0] = 17`, what is `t`? A) [17, 2] B) [15, 2] C) [15, 17] D) [17, 2, 0] **Answer: A** — Lists are mutable, so index 0 becomes 17: [17, 2].
325. For `t = (6, 4, 10)`, what is `t[2]`? A) 10 B) 12 C) 11 D) 9 **Answer: A** — Index 2 holds the third element, 10.
326. What list does `list(range(9))` give in Python? A) [1, 2, 3, 4, 5, 6, 7, 8, 9] B) [0, 1, 2, 3, 4, 5, 6, 7] C) [0, 1, 2, 3, 4, 5, 6, 7, 8] as described in the course module D) [0, 1, 2, 3, 4, 5, 6, 7, 8, 9] **Answer: C** — range(9) gives 0 through 8.
327. With `x = -2`, an if-else prints 'even' when x % 2 == 0 and 'odd' otherwise. What prints? A) 'odd' B) 'even' C) 'neither' D) 'none' **Answer: B** — -2 % 2 is 0, so the 'even' branch runs.
328. A function is defined as `def g(n, m=2): return n + m`. What is `g(13)`? A) 17 B) 16 C) 14 D) 15 **Answer: D** — The default m = 2 is used, so 13 + 2 = 15.
329. Fibonacci numbers start f(0) = 0, f(1) = 1 and f(n) = f(n-1) + f(n-2). What is f(1)? A) 1 B) 3 C) 2 D) 0 **Answer: A** — Building the sequence 0, 1, 1, 2, 3, 5, 8 gives f(1) = 1.
330. A text file has 3 lines and a for loop reads the handle line by line. How many iterations run? A) 5 B) 4 C) 2 D) 3 **Answer: D** — Each line is one iteration, so 3 iterations run.
331. Which definition best fits 'assert'? A) the study of computation and what can be solved by step-by-step processes B) a particular way of organising data for efficient use C) a check that raises an error if its condition is false as used in this course D) a variable returned by open used to operate on a file **Answer: C** — Assert: a check that raises an error if its condition is false.
332. What is the value of `17 + 7` in Python? A) 26 B) 24 C) 25 D) 23 **Answer: B** — 17 + 7 = 24.
333. What is the value of `73 % 5` in Python? A) 3 B) 5 C) 4 D) 2 **Answer: A** — 73 = 14×5 + 3, so the remainder is 3.
334. What is the value of `(1 + 4) * 5` in Python? A) 27 B) 26 C) 24 D) 25 **Answer: D** — Parentheses first: 1+4 = 5, then ×5 = 25.
335. After `x = 15` then `y = 3` then `x, y = y, x`, what is `x`? A) 5 B) 4 C) 3 D) 2 **Answer: C** — Tuple assignment swaps the values, so x receives the old y, 3.
336. What is the value of `2 > 17 or 17 < 10` in Python? A) True B) False C) None D) TypeError **Answer: B** — Left side is False and right side is False; or needs one True, giving False.
337. What is the value of `float(14)` in Python? A) 16 B) 15 C) 14 D) 13 **Answer: C** — float() converts the integer 14 to 14.
338. For `s = 'kebele'`, what is `s[2:3]`? A) 'be' B) 'keb' C) 'bx' D) 'b' **Answer: D** — The slice takes indexes 2 up to but not including 3: 'b'.
339. For `a = [2, 4, 6, 8, 10, 12]`, what is `a[2]`? A) 6 B) 8 C) 7 D) 5 **Answer: A** — Index 2 holds 6 because indexing starts at 0.
340. For `t = (18, 5)`, what is `len(t)`? A) 4 B) 2 C) 3 D) 1 **Answer: B** — The tuple has two elements.
341. How many times does the body of `for i in range(17):` run? A) 19 B) 18 C) 17 D) 16 **Answer: C** — range(17) has 17 values, so the body runs 17 times.
342. With `x = 5`, code prints 'big' if x > 16 else 'small'. What prints? A) 'small' B) 'big' C) 'equal' D) 'none' **Answer: A** — 5 > 16 is False, so 'small' prints.
343. A function is defined as `def g(n, m=8): return n + m`. What is `g(14, 11)`? A) 27 B) 25 C) 26 D) 24 **Answer: B** — The given argument overrides the default: 14 + 11 = 25.
344. Fibonacci numbers start f(0) = 0, f(1) = 1 and f(n) = f(n-1) + f(n-2). What is f(4)? A) 5 B) 4 C) 2 D) 3 **Answer: D** — Building the sequence 0, 1, 1, 2, 3, 5, 8 gives f(4) = 3.
345. Which error does `print(undefined_name)` raise in Python? A) ZeroDivisionError B) FileNotFoundError C) IndentationError D) NameError **Answer: D** — The name has never been assigned a value.
346. Which term means: a check preventing a dangerous operation such as dividing by zero? A) ZeroDivisionError B) semantics C) guard condition D) expression **Answer: C** — That definition describes guard condition.
347. What is the value of `13 - 5` in Python? A) 9 B) 8 C) 7 D) 6 **Answer: B** — 13 - 5 = 8.
348. What is the value of `82 / 3` in Python 3, rounded to 4 decimal places? A) 27.3333 B) 27.3343 C) 28.3333 D) 26.3333 **Answer: A** — True division always gives a float: 82 / 3 is about 27.3333.
349. What is the value of `(5 + 8) * 5` in Python? A) 65 B) 67 C) 66 D) 64 **Answer: A** — Parentheses first: 5+8 = 13, then ×5 = 65.
350. After `x = 26` then `x = x + 3`, what is `x`? A) 31 B) 29 C) 30 D) 28 **Answer: B** — The right side uses the old x: 26 + 3 = 29, stored back in x.
351. What is the value of `17 > 17 or 17 < 10` in Python? A) True B) None C) TypeError D) False **Answer: D** — Left side is False and right side is False; or needs one True, giving False.
352. What does `print(type(20 // 2))` show in Python 3? A) <class 'float'> B) <class 'str'> C) <class 'int'> D) <class 'bool'> **Answer: C** — Floor division of two ints gives an int.
353. For `s = 'ethiopia'`, what is `s[1:2]`? A) 't' B) 'th' C) 'et' D) 'tx' **Answer: A** — The slice takes indexes 1 up to but not including 2: 't'.
354. After `t = [11, 10]` then `t.append(21)`, what is `t`? A) [11, 10] B) [11, 10, 11] C) [11, 10, 21, 0] D) [11, 10, 21] **Answer: D** — append adds 21 at the end, giving [11, 10, 21].
355. A function returns `a // b, a % b` with a = 14 and b = 10. What tuple is returned? A) (4, 1) B) (1, 4) C) (1,) D) (1, 4, 0) **Answer: B** — Quotient 1 and remainder 4 form the tuple (1, 4).
356. What list does `list(range(1, 7))` give in Python? A) [1, 2, 3, 4, 5, 6, 7] B) [2, 3, 4, 5, 6] C) [1, 2, 3, 4, 5, 6] in the sense used here D) 'none' **Answer: C** — range starts at 1 and stops before 7.
357. With `x = 9`, code prints 'big' if x > 19 else 'small'. What prints? A) 'big' B) 'equal' C) 'none' D) 'small' **Answer: D** — 9 > 19 is False, so 'small' prints.
358. A function is defined as `def g(n, m=8): return n + m`. What is `g(9)`? A) 17 B) 19 C) 18 D) 16 **Answer: A** — The default m = 8 is used, so 9 + 8 = 17.
359. A recursive sum returns 0 for n = 0 and n + sum(n-1) otherwise. What is sum(4)? A) 12 B) 11 C) 10 D) 9 **Answer: C** — It adds 1 through 4, giving 10.
360. Which error does `print('hello' + 1)` raise in Python? A) ZeroDivisionError B) TypeError C) FileNotFoundError D) IndentationError **Answer: B** — A string cannot be added to an int.
361. Which definition best fits 'aliasing'? A) two names referring to the same object, so changes show in both under the stated conditions B) the study of computation and what can be solved by step-by-step processes C) a built-in reading a line from the keyboard as a string D) a string with no characters, written '' **Answer: A** — Aliasing: two names referring to the same object, so changes show in both.
362. What is the value of `38 - 5` in Python? A) 35 B) 33 C) 34 D) 32 **Answer: B** — 38 - 5 = 33.
363. What is the value of `88 % 5` in Python? A) 5 B) 4 C) 3 D) 2 **Answer: C** — 88 = 17×5 + 3, so the remainder is 3.
364. What is the value of `(7 + 7) * 2` in Python? A) 30 B) 29 C) 27 D) 28 **Answer: D** — Parentheses first: 7+7 = 14, then ×2 = 28.
365. After `x = 15` then `x = x + 6`, what is `x`? A) 23 B) 21 C) 22 D) 20 **Answer: B** — The right side uses the old x: 15 + 6 = 21, stored back in x.
366. What is the value of `5 != 16` in Python? A) False B) None C) True D) TypeError **Answer: C** — 5 != 16 is True.
367. What does `print(type(6 // 2))` show in Python 3? A) <class 'int'> B) <class 'float'> C) <class 'str'> D) <class 'bool'> **Answer: A** — Floor division of two ints gives an int.
368. For `s = 'santim'`, what is `s[0:1]`? A) 'sa' B) 'sx' C) 'santim' D) 's' **Answer: D** — The slice takes indexes 0 up to but not including 1: 's'.
369. For `a = [100, 90, 80, 70]`, what is `a[3]`? A) 70 B) 72 C) 71 D) 69 **Answer: A** — Index 3 holds 70 because indexing starts at 0.
370. For `d = {'a': 12, 'b': 18, 'c': 7}`, what is `'a' in d`? A) False B) True C) None D) KeyError **Answer: B** — in tests keys, and 'a' is a key.
371. A for loop prints each letter of 'mekelle' but continues (skips) when the letter is 'a'. What is printed, joined together? A) 'mekellex' B) 'none' C) 'mekelle' D) 'all of these values' **Answer: C** — continue skips every 'a', leaving 'mekelle'.
372. With `x = 17`, code prints 'big' if x > 19 else 'small'. What prints? A) 'big' B) 'equal' C) 'none' D) 'small' **Answer: D** — 17 > 19 is False, so 'small' prints.
373. A function is defined as `def g(n, m=9): return n + m`. What is `g(3, 12)`? A) 17 B) 16 C) 15 D) 14 **Answer: C** — The given argument overrides the default: 3 + 12 = 15.
374. A recursive countdown prints n then calls itself with n-1 until 0. Starting at 4, how many numbers print? A) 4 B) 6 C) 5 D) 3 **Answer: A** — It prints 4 down to 1, which is 4 numbers.
375. Which error does `print(int('abc'))` raise in Python? A) ZeroDivisionError B) ValueError C) FileNotFoundError D) IndentationError **Answer: B** — The string has the right type but non-numeric content.
376. Which term means: data surviving after a program ends, usually in files? A) increment B) IndexError C) machine language D) persistence **Answer: D** — That definition describes persistence.
377. What is the value of `7 + 14` in Python? A) 23 B) 22 C) 20 D) 21 **Answer: D** — 7 + 14 = 21.
378. What is the value of `55 / 10` in Python 3, rounded to 4 decimal places? A) 7.5 B) 6.5 C) 5.5 D) 4.5 **Answer: C** — True division always gives a float: 55 / 10 is about 5.5.
379. What is the value of `2 * 6 - 4` in Python? A) 9 B) 8 C) 7 D) 6 **Answer: B** — Multiplication first: 2×6 = 12, then minus 4 gives 8.
380. After `x = 24` then `x = x + 10`, what is `x`? A) 34 B) 36 C) 35 D) 33 **Answer: A** — The right side uses the old x: 24 + 10 = 34, stored back in x.
381. What is the value of `1 > 11 or 11 < 10` in Python? A) True B) None C) TypeError D) False **Answer: D** — Left side is False and right side is False; or needs one True, giving False.
382. What is the value of `str(2) + '5'` in Python? A) '7' B) 7 C) '25' D) '525' **Answer: C** — str(2) is '2', and + concatenates '5' to give '25'.
383. For `s = 'telebirr'`, what is `s[6:7]`? A) 'rr' B) 'r' C) 'telebir' D) 'rx' **Answer: B** — The slice takes indexes 6 up to but not including 7: 'r'.
384. For `a = [12, 15, 9, 12, 20, 19]`, what is `a[2:4]`? A) [9, 12] B) [9, 12, 20] C) [12, 15, 9, 12] D) [9, 12, 99] **Answer: A** — The slice takes indexes 2 and 3: [9, 12].
385. A function returns `a // b, a % b` with a = 8 and b = 9. What tuple is returned? A) (8, 0) B) (0,) C) (0, 8, 0) D) (0, 8) **Answer: D** — Quotient 0 and remainder 8 form the tuple (0, 8).
386. How many times does the body of `for i in range(18):` run? A) 20 B) 19 C) 18 D) 17 **Answer: C** — range(18) has 18 values, so the body runs 18 times.
387. With `x = 23`, an if-else prints 'even' when x % 2 == 0 and 'odd' otherwise. What prints? A) 'even' B) 'odd' C) 'neither' D) 'none' **Answer: B** — 23 % 2 is 1, so the 'odd' branch runs.
388. A function is defined as `def g(n, m=2): return n + m`. What is `g(10)`? A) 12 B) 14 C) 13 D) 11 **Answer: A** — The default m = 2 is used, so 10 + 2 = 12.
389. A recursive countdown prints n then calls itself with n-1 until 0. Starting at 10, how many numbers print? A) 10 B) 12 C) 11 D) 9 **Answer: A** — It prints 10 down to 1, which is 10 numbers.
390. A text file has 13 lines and a for loop reads the handle line by line. How many iterations run? A) 15 B) 14 C) 13 D) 12 **Answer: C** — Each line is one iteration, so 13 iterations run.
391. Which definition best fits 'infinite loop'? A) the study of computation and what can be solved by step-by-step processes B) an integer position used to get one element, starting at 0 C) unpacking or swapping values such as a, b = 2, 3 D) a loop whose condition never becomes false, so it never ends as described in the course module **Answer: D** — Infinite loop: a loop whose condition never becomes false, so it never ends.
392. What is the value of `35 - 10` in Python? A) 27 B) 25 C) 26 D) 24 **Answer: B** — 35 - 10 = 25.
393. What is the value of `52 // 6` in Python? A) 9 B) 8 C) 7 D) 6 **Answer: B** — Floor division: 52 // 6 = 8, discarding the remainder 4.
394. What is the value of `(4 + 7) * 2` in Python? A) 22 B) 24 C) 23 D) 21 **Answer: A** — Parentheses first: 4+7 = 11, then ×2 = 22.
395. After `x = 3` then `y = 5` then `x, y = y, x`, what is `x`? A) 7 B) 6 C) 4 D) 5 **Answer: D** — Tuple assignment swaps the values, so x receives the old y, 5.
396. What is the value of `16 <= 19` in Python? A) False B) None C) True D) TypeError **Answer: C** — 16 <= 19 is True.
397. What does `print(type(4 // 2))` show in Python 3? A) <class 'float'> B) <class 'str'> C) <class 'int'> D) <class 'bool'> **Answer: C** — Floor division of two ints gives an int.
398. For `s = 'buna'`, what is `s[1]`? A) 'n' B) 'b' C) 'uu' D) 'u' **Answer: D** — Indexing starts at 0, so position 1 of 'buna' is 'u'.
399. After `t = [17, 10]` then `t.insert(1, 27)`, what is `t`? A) [17, 27, 10] B) [17, 10, 27] C) [17, 10] D) [17, 27, 10, 0] **Answer: A** — insert places 27 at index 1, giving [17, 27, 10].
400. For `d = {'January': 31, 'February': 28, 'March': 31}`, what is `d['February']`? A) 30 B) 28 C) 29 D) 27 **Answer: B** — The key 'February' maps to 28.
401. What list does `list(range(5, 7))` give in Python? A) [5, 6, 7] B) [6] C) [5, 6] D) 'none' **Answer: C** — range starts at 5 and stops before 7.
402. With `x = 19`, a nested test prints 'positive even' only when x > 0 and x % 2 == 0, else 'other'. What prints? A) 'positive even' B) 'positive odd number' C) 'none' D) 'other' **Answer: D** — x = 19 does not meet both conditions, so 'other' prints.
403. What is `max(14, 3, 17)` in Python? A) 19 B) 17 C) 18 D) 16 **Answer: B** — max returns the largest argument, 17.
404. Fibonacci numbers start f(0) = 0, f(1) = 1 and f(n) = f(n-1) + f(n-2). What is f(9)? A) 34 B) 36 C) 35 D) 33 **Answer: A** — Building the sequence 0, 1, 1, 2, 3, 5, 8 gives f(9) = 34.
405. A text file has 10 lines and a for loop reads the handle line by line. How many iterations run? A) 12 B) 11 C) 10 D) 9 **Answer: C** — Each line is one iteration, so 10 iterations run.
406. Which definition best fits 'conditional'? A) a statement that checks a test and chooses a block of code as used in this course B) a variable that builds up a running total inside a loop C) a variable accessible from all parts of a program D) two names referring to the same object, so changes show in both **Answer: A** — Conditional: a statement that checks a test and chooses a block of code.
407. What is the value of `36 + 14` in Python? A) 52 B) 51 C) 49 D) 50 **Answer: D** — 36 + 14 = 50.
408. What is the value of `76 // 2` in Python? A) 40 B) 38 C) 39 D) 37 **Answer: B** — Floor division: 76 // 2 = 38, discarding the remainder 0.
409. What is the value of `3 + 7 ** 4` in Python? A) 240 B) 2404 C) 241 D) 239 **Answer: B** — Power first: 7**4 = 2401, then 3 + 2401 = 2404.
410. After `x = 29` then `x = x + 3`, what is `x`? A) 34 B) 33 C) 31 D) 32 **Answer: D** — The right side uses the old x: 29 + 3 = 32, stored back in x.
411. What is the value of `22 > 13` in Python? A) False B) None C) True D) TypeError **Answer: C** — 22 > 13 is True.
412. What is the value of `int('5') + 1` in Python? A) 6 B) 8 C) 7 D) 5 **Answer: A** — int('5') is 5, plus 1 gives 6.
413. For `s = 'freshman'`, what is `s[3:5]`? A) 'shm' B) 'fresh' C) 'sh' D) 'shx' **Answer: C** — The slice takes indexes 3 up to but not including 5: 'sh'.
414. For `a = [11, 12]` and `b = [11, 12]`, what is `a == b`? A) False B) None C) TypeError D) True **Answer: D** — The lists have the same elements, so equality is True.
415. For `d = {'January': 31, 'February': 28, 'March': 31}`, what is `d['March']`? A) 31 B) 33 C) 32 D) 30 **Answer: A** — The key 'March' maps to 31.
416. A for loop prints each letter of 'hawassa' but continues (skips) when the letter is 'a'. What is printed, joined together? A) 'hawassa' B) 'hwss' C) 'hwassa' D) 'hwssx' **Answer: B** — continue skips every 'a', leaving 'hwss'.
417. With `x = 10`, an if-else prints 'even' when x % 2 == 0 and 'odd' otherwise. What prints? A) 'even' B) 'odd' C) 'neither' D) 'none' **Answer: A** — 10 % 2 is 0, so the 'even' branch runs.
418. A function is defined as `def g(n, m=6): return n + m`. What is `g(3)`? A) 7 B) 8 C) 9 D) 6 **Answer: C** — The default m = 6 is used, so 3 + 6 = 9.
419. A recursive factorial uses base case 0! = 1 and n! = n × (n-1)!. What is 8!? A) 4032 B) 40320 C) 4033 D) 4031 **Answer: B** — 8! equals 40320 by repeated multiplication down to 1.
420. What does the file method `readlines()` do? A) writes the string s to the file B) returns one line from the file C) returns whole file content D) returns all lines as a list in the sense used here **Answer: D** — readlines() returns all lines as a list.
421. Which definition best fits 'while loop'? A) a loop whose condition never becomes false, so it never ends B) what must be true before a function runs correctly C) whether two names refer to the very same object, tested with is D) a pretest loop that checks its condition before each iteration under the stated conditions **Answer: D** — While loop: a pretest loop that checks its condition before each iteration.
422. What is the value of `18 * 13` in Python? A) 23 B) 234 C) 24 D) 22 **Answer: B** — 18 * 13 = 234.
423. What is the value of `55 % 10` in Python? A) 5 B) 7 C) 6 D) 4 **Answer: A** — 55 = 5×10 + 5, so the remainder is 5.
424. What is the value of `10 * 7 - 4` in Python? A) 68 B) 67 C) 66 D) 65 **Answer: C** — Multiplication first: 10×7 = 70, then minus 4 gives 66.
425. After `x = 5` then `y = 3` then `x, y = y, x`, what is `x`? A) 5 B) 3 C) 4 D) 2 **Answer: B** — Tuple assignment swaps the values, so x receives the old y, 3.
426. What is the value of `14 > 4` in Python? A) False B) None C) True D) TypeError **Answer: C** — 14 > 4 is True.
427. What is the value of `float(17)` in Python? A) 19 B) 18 C) 16 D) 17 **Answer: D** — float() converts the integer 17 to 17.
428. What is `len('addis')` in Python? A) 5 B) 7 C) 6 D) 4 **Answer: A** — 'addis' has 5 characters.
429. What is `[13, 12] + [25]` in Python? A) [25] B) [13, 12] C) [13, 12, 25] D) [13, 12, 25, 1] **Answer: C** — + concatenates lists into a new list [13, 12, 25].
430. For `t = (4, 8)`, what is `len(t)`? A) 2 B) 4 C) 3 D) 1 **Answer: A** — The tuple has two elements.
431. How many times does the body of `for i in range(20):` run? A) 22 B) 20 C) 21 D) 19 **Answer: B** — range(20) has 20 values, so the body runs 20 times.
432. With `x = 15`, code prints 'big' if x > 16 else 'small'. What prints? A) 'big' B) 'equal' C) 'none' D) 'small' **Answer: D** — 15 > 16 is False, so 'small' prints.
433. A function is defined as `def f(n): return n * 9`. What is `f(2)`? A) 20 B) 19 C) 18 D) 17 **Answer: C** — f(2) returns 2 × 9 = 18.
434. A recursive sum returns 0 for n = 0 and n + sum(n-1) otherwise. What is sum(14)? A) 105 B) 10 C) 11 D) 9 **Answer: A** — It adds 1 through 14, giving 105.
435. Which error does `s = 'abc'` then `print(s[5])` raise in Python? A) ZeroDivisionError B) IndexError C) FileNotFoundError D) IndentationError **Answer: B** — Index 5 is outside a string of length 3.
436. Which definition best fits 'identity'? A) the study of computation and what can be solved by step-by-step processes B) raising a number to a power, written with `**` C) the error raised when using a name that is not defined D) whether two names refer to the very same object, tested with is as described in the course module **Answer: D** — Identity: whether two names refer to the very same object, tested with is.
437. What is the value of `15 - 8` in Python? A) 9 B) 7 C) 8 D) 6 **Answer: B** — 15 - 8 = 7.
438. What is the value of `-37 // 8` in Python? A) -5 B) -3 C) -4 D) -6 **Answer: A** — Floor division rounds down: -37 // 8 = -5.
439. What is the value of `(10 + 7) * 5` in Python? A) 87 B) 86 C) 84 D) 85 **Answer: D** — Parentheses first: 10+7 = 17, then ×5 = 85.
440. After `x = 20` then `x = x + 4`, what is `x`? A) 26 B) 25 C) 24 D) 23 **Answer: C** — The right side uses the old x: 20 + 4 = 24, stored back in x.
441. What is the value of `10 > 13` in Python? A) True B) None C) False D) TypeError **Answer: C** — 10 > 13 is False.
442. In Python, `type({'a': 1})` reports which type name? A) NoneType B) dict C) complex D) float **Answer: B** — {'a': 1} is a value of type dict.
443. For `s = 'gondar'`, what is `s[5]`? A) 'g' B) 'rr' C) 'none' D) 'r' **Answer: D** — Indexing starts at 0, so position 5 of 'gondar' is 'r'.
444. After `t = [1, 8]` then `t.append(9)`, what is `t`? A) [1, 8, 9] B) [1, 8] C) [1, 8, 1] D) [1, 8, 9, 0] **Answer: A** — append adds 9 at the end, giving [1, 8, 9].
445. For `t = (22, 4, 26)`, what is `t[2]`? A) 28 B) 26 C) 27 D) 25 **Answer: B** — Index 2 holds the third element, 26.
446. With `x = 11`, a while loop runs while `x < 26` and adds 2 to x each time. How many iterations run? A) 8 B) 9 C) 7 D) 6 **Answer: A** — x takes values from 11 upward by 2 while below 26: 8 iterations.
447. With `x = 10`, code prints 'big' if x > 19 else 'small'. What prints? A) 'big' B) 'equal' C) 'none' D) 'small' **Answer: D** — 10 > 19 is False, so 'small' prints.
448. A function is defined as `def g(n, m=11): return n + m`. What is `g(3, 14)`? A) 19 B) 18 C) 17 D) 16 **Answer: C** — The given argument overrides the default: 3 + 14 = 17.
449. A recursive sum returns 0 for n = 0 and n + sum(n-1) otherwise. What is sum(1)? A) 3 B) 2 C) 1 D) 0 **Answer: C** — It adds 1 through 1, giving 1.
450. What does the file method `readline()` do? A) returns one line from the file as used in this course B) writes the string s to the file C) returns all lines as a list D) returns whole file content **Answer: A** — readline() returns one line from the file.
451. Which term means: a statement that checks a test and chooses a block of code? A) pass B) postcondition C) tuple assignment D) conditional **Answer: D** — That definition describes conditional.
452. What is the value of `25 - 7` in Python? A) 20 B) 18 C) 19 D) 17 **Answer: B** — 25 - 7 = 18.
453. What is the value of `25 // 3` in Python? A) 9 B) 8 C) 7 D) 6 **Answer: B** — Floor division: 25 // 3 = 8, discarding the remainder 1.
454. What is the value of `3 + 8 * 5` in Python? A) 45 B) 44 C) 43 D) 42 **Answer: C** — Multiplication first: 8×5 = 40, then 3 + 40 = 43.
455. After `x = 21` then `x = x + 9`, what is `x`? A) 30 B) 32 C) 31 D) 29 **Answer: A** — The right side uses the old x: 21 + 9 = 30, stored back in x.
456. What is the value of `28 <= 7` in Python? A) True B) None C) TypeError D) False **Answer: D** — 28 <= 7 is False.
457. What is the value of `int('59') + 1` in Python? A) 62 B) 61 C) 60 D) 59 **Answer: C** — int('59') is 59, plus 1 gives 60.
458. What is `'shiro' * 2` in Python? A) 'shiroshiroshiro' B) 'shiro' C) 'shiroshirox' D) 'shiroshiro' **Answer: D** — * repeats the string 2 times: 'shiroshiro'.
459. After `t = [14, 10]` then `t[0] = 24`, what is `t`? A) [14, 10] B) [24, 10] C) [14, 24] D) [24, 10, 0] **Answer: B** — Lists are mutable, so index 0 becomes 24: [24, 10].
460. For `t = (24, 9)`, what is `len(t)`? A) 2 B) 4 C) 3 D) 1 **Answer: A** — The tuple has two elements.
461. How many times does the body of `for i in range(2):` run? A) 4 B) 3 C) 2 D) 1 **Answer: C** — range(2) has 2 values, so the body runs 2 times.
462. With `x = 19`, code prints 'big' if x > 13 else 'small'. What prints? A) 'small' B) 'big' C) 'equal' D) 'none' **Answer: B** — 19 > 13 is True, so 'big' prints.
463. A function is defined as `def g(n, m=6): return n + m`. What is `g(14, 9)`? A) 23 B) 25 C) 24 D) 22 **Answer: A** — The given argument overrides the default: 14 + 9 = 23.
464. A recursive sum returns 0 for n = 0 and n + sum(n-1) otherwise. What is sum(11)? A) 68 B) 67 C) 65 D) 66 **Answer: D** — It adds 1 through 11, giving 66.
465. A text file has 7 lines and a for loop reads the handle line by line. How many iterations run? A) 9 B) 8 C) 6 D) 7 **Answer: D** — Each line is one iteration, so 7 iterations run.
466. Which definition best fits 'dynamic typing'? A) a system where a variable type can change at runtime in the sense used here B) a named sequence of statements that performs a computation C) a special value signalling the end of data in a loop D) a parameter with a preset value used when no argument is given **Answer: A** — Dynamic typing: a system where a variable type can change at runtime.
467. What is the value of `18 + 6` in Python? A) 26 B) 24 C) 25 D) 23 **Answer: B** — 18 + 6 = 24.
468. What is the value of `-7 % 8` in Python? A) 3 B) 2 C) 1 D) 0 **Answer: C** — The remainder takes the sign of the divisor: -7 = -1×8 + 1.
469. What is the value of `(4 + 4) * 2` in Python? A) 18 B) 16 C) 17 D) 15 **Answer: B** — Parentheses first: 4+4 = 8, then ×2 = 16.
470. After `x = 8` then `y = 4` then `x, y = y, x`, what is `x`? A) 6 B) 5 C) 3 D) 4 **Answer: D** — Tuple assignment swaps the values, so x receives the old y, 4.
471. What is the value of `11 != 1` in Python? A) False B) None C) True D) TypeError **Answer: C** — 11 != 1 is True.
472. What is the value of `int('11') + 1` in Python? A) 12 B) 14 C) 13 D) 11 **Answer: A** — int('11') is 11, plus 1 gives 12.
473. For `s = 'birr'`, what is `s[-1]`? A) 'b' B) 'i' C) 'rr' D) 'r' **Answer: D** — Index -1 is the last character, 'r'.
474. What is `[9, 2] + [11]` in Python? A) [9, 2, 11] B) [11] C) [9, 2] D) [9, 2, 11, 1] **Answer: A** — + concatenates lists into a new list [9, 2, 11].
475. A function returns `a // b, a % b` with a = 2 and b = 11. What tuple is returned? A) (2, 0) B) (0, 2) C) (0,) D) (0, 2, 0) **Answer: B** — Quotient 0 and remainder 2 form the tuple (0, 2).
476. With `x = 2`, a while loop runs while `x < 11` and adds 2 to x each time. What is x when the loop ends? A) 14 B) 13 C) 12 D) 11 **Answer: C** — The loop stops at the first x not below 11, which is 12.
477. With `x = 19`, code prints 'big' if x > 10 else 'small'. What prints? A) 'big' B) 'small' C) 'equal' D) 'none' **Answer: A** — 19 > 10 is True, so 'big' prints.
478. What is `max(19, 10, 29)` in Python? A) 31 B) 30 C) 29 D) 28 **Answer: C** — max returns the largest argument, 29.
479. A recursive factorial uses base case 0! = 1 and n! = n × (n-1)!. What is 1!? A) 3 B) 1 C) 2 D) 0 **Answer: B** — 1! equals 1 by repeated multiplication down to 1.
480. Which error does `if x > 0 print(x)` with no colon raise in Python? A) ZeroDivisionError B) FileNotFoundError C) IndentationError D) SyntaxError **Answer: D** — The if statement is missing its colon.
481. Which definition best fits 'IndexError'? A) the error raised when recursion goes too deep without stopping B) a human language that is ambiguous, redundant and full of idiom C) the error raised when an index is outside a sequence under the stated conditions D) a named value that should not change, written in capitals by convention **Answer: C** — Indexerror: the error raised when an index is outside a sequence.
482. What is the value of `23 * 3` in Python? A) 71 B) 69 C) 70 D) 68 **Answer: B** — 23 * 3 = 69.
483. What is the value of `73 // 9` in Python? A) 9 B) 7 C) 6 D) 8 **Answer: D** — Floor division: 73 // 9 = 8, discarding the remainder 1.
484. What is the value of `5 + 6 * 6` in Python? A) 41 B) 43 C) 42 D) 40 **Answer: A** — Multiplication first: 6×6 = 36, then 5 + 36 = 41.
485. After `x = 20` then `x += 10` then `x -= 1`, what is `x`? A) 31 B) 30 C) 28 D) 29 **Answer: D** — x becomes 30, then decreases by 1 to 29.
486. What is the value of `not (5 == 9)` in Python? A) False B) True C) None D) ValueError **Answer: B** — 5 == 9 is False, and not flips it to True.
487. What does `print(type(2 / 2))` show in Python 3? A) <class 'int'> B) <class 'str'> C) <class 'float'> D) <class 'bool'> **Answer: C** — / always gives a float, even when the result is whole.
488. For `s = 'lideta'`, what is `s[2:3]`? A) 'd' B) 'de' C) 'lid' D) 'dx' **Answer: A** — The slice takes indexes 2 up to but not including 3: 'd'.
489. After `t = [16, 8]` then `t[0] = 24`, what is `t`? A) [16, 8] B) [16, 24] C) [24, 8, 0] D) [24, 8] **Answer: D** — Lists are mutable, so index 0 becomes 24: [24, 8].
490. For `t = (6, 3)`, what is `len(t)`? A) 4 B) 2 C) 3 D) 1 **Answer: B** — The tuple has two elements.
491. A for loop prints each letter of 'harar' but continues (skips) when the letter is 'a'. What is printed, joined together? A) 'hrr' B) 'harar' C) 'hrar' D) 'hrrx' **Answer: A** — continue skips every 'a', leaving 'hrr'.
492. With `x = 3`, a nested test prints 'positive even' only when x > 0 and x % 2 == 0, else 'other'. What prints? A) 'positive even' B) 'positive odd number' C) 'other' D) 'none' **Answer: C** — x = 3 does not meet both conditions, so 'other' prints.
493. What is `max(15, 8, 23)` in Python? A) 25 B) 24 C) 22 D) 23 **Answer: D** — max returns the largest argument, 23.
494. Fibonacci numbers start f(0) = 0, f(1) = 1 and f(n) = f(n-1) + f(n-2). What is f(13)? A) 23 B) 24 C) 233 D) 22 **Answer: C** — Building the sequence 0, 1, 1, 2, 3, 5, 8 gives f(13) = 233.
495. In `open(filename, 'rb')`, what does the mode 'rb' mean? A) reading a file in binary mode as described in the course module B) writing a file in binary mode in a Python program C) appending to the file end D) reading an existing file **Answer: A** — Mode 'rb' is for reading a file in binary mode.
496. Which term means: decreasing a variable value, commonly by one with -=? A) return statement B) decrement C) program D) runtime error **Answer: B** — That definition describes decrement.
497. What is the value of `10 * 8` in Python? A) 80 B) 82 C) 81 D) 79 **Answer: A** — 10 * 8 = 80.
498. What is the value of `70 % 5` in Python? A) 1 B) 3 C) 0 D) 2 **Answer: C** — 70 = 14×5 + 0, so the remainder is 0.
499. What is the value of `12 * 8 - 2` in Python? A) 96 B) 95 C) 93 D) 94 **Answer: D** — Multiplication first: 12×8 = 96, then minus 2 gives 94.
500. After `x = 16` then `x += 11` then `x -= 1`, what is `x`? A) 28 B) 26 C) 27 D) 25 **Answer: B** — x becomes 27, then decreases by 1 to 26.
501. What is the value of `10 <= 19` in Python? A) False B) True C) None D) TypeError **Answer: B** — 10 <= 19 is True.
502. What is the value of `str(59) + '5'` in Python? A) '64' B) 64 C) '595' D) '5595' **Answer: C** — str(59) is '59', and + concatenates '5' to give '595'.
503. For `s = 'lideta'`, what is `s[0]`? A) 'l' B) 'i' C) 'll' D) 'a' **Answer: A** — Indexing starts at 0, so position 0 of 'lideta' is 'l'.
504. What is `[19, 2] + [21]` in Python? A) [21] B) [19, 2] C) [19, 2, 21, 1] D) [19, 2, 21] **Answer: D** — + concatenates lists into a new list [19, 2, 21].
505. For `t = (8, 5)`, what is `len(t)`? A) 4 B) 3 C) 1 D) 2 **Answer: D** — The tuple has two elements.
506. Nested loops run an outer `for i in range(2):` with inner `for j in range(7):`. How many times does the inner body run in total? A) 14 B) 16 C) 15 D) 13 **Answer: A** — The inner loop finishes 7 times for each of 2 outer steps: 14.
507. With `x = -4`, a nested test prints 'positive even' only when x > 0 and x % 2 == 0, else 'other'. What prints? A) 'positive even' B) 'other' C) 'positive odd number' D) 'none' **Answer: B** — x = -4 does not meet both conditions, so 'other' prints.
508. A function is defined as `def g(n, m=11): return n + m`. What is `g(15, 14)`? A) 31 B) 30 C) 29 D) 28 **Answer: C** — The given argument overrides the default: 15 + 14 = 29.
509. A recursive countdown prints n then calls itself with n-1 until 0. Starting at 3, how many numbers print? A) 5 B) 4 C) 3 D) 2 **Answer: C** — It prints 3 down to 1, which is 3 numbers.
510. Which error does `print('a' - 'b')` raise in Python? A) ZeroDivisionError B) FileNotFoundError C) IndentationError D) TypeError **Answer: D** — Subtraction is not defined for strings.
511. Which definition best fits 'ZeroDivisionError'? A) the study of computation and what can be solved by step-by-step processes B) the error raised when dividing by zero C) a translator that converts and runs a program statement by statement D) a variable name chosen as a memory aid for what it stores **Answer: B** — Zerodivisionerror: the error raised when dividing by zero.
512. What is the value of `27 * 7` in Python? A) 189 B) 19 C) 20 D) 18 **Answer: A** — 27 * 7 = 189.
513. What is the value of `88 % 4` in Python? A) 1 B) 3 C) 0 D) 2 **Answer: C** — 88 = 22×4 + 0, so the remainder is 0.
514. What is the value of `2 * 5 - 6` in Python? A) 6 B) 4 C) 5 D) 3 **Answer: B** — Multiplication first: 2×5 = 10, then minus 6 gives 4.
515. After `x = 10` then `x += 11` then `x -= 1`, what is `x`? A) 22 B) 21 C) 19 D) 20 **Answer: D** — x becomes 21, then decreases by 1 to 20.
516. What is the value of `19 < 7` in Python? A) False B) True C) None D) TypeError **Answer: A** — 19 < 7 is False.
517. In Python, `type([])` reports which type name? A) NoneType B) list C) complex D) float **Answer: B** — [] is a value of type list.
518. For `s = 'banana'`, what is `s[1:3]`? A) 'ana' B) 'ban' C) 'anx' D) 'an' **Answer: D** — The slice takes indexes 1 up to but not including 3: 'an'.
519. After `t = [11, 8]` then `t.insert(1, 19)`, what is `t`? A) [11, 8, 19] B) [11, 8] C) [11, 19, 8] D) [11, 19, 8, 0] **Answer: C** — insert places 19 at index 1, giving [11, 19, 8].
520. A function returns `a // b, a % b` with a = 24 and b = 9. What tuple is returned? A) (2, 6) B) (6, 2) C) (2,) D) (2, 6, 0) **Answer: A** — Quotient 2 and remainder 6 form the tuple (2, 6).
521. What list does `list(range(9, 17, 2))` give in Python? A) [9, 10, 11, 12, 13, 14, 15, 16] B) [10, 12, 14, 16] C) [9, 11, 13, 15, 17] D) [9, 11, 13, 15] as used in this course **Answer: D** — The step of 2 takes every second value from 9 toward 17.
522. With `x = 11`, code prints 'big' if x > 1 else 'small'. What prints? A) 'small' B) 'big' C) 'equal' D) 'none' **Answer: B** — 11 > 1 is True, so 'big' prints.
523. A function is defined as `def g(n, m=11): return n + m`. What is `g(3)`? A) 14 B) 16 C) 15 D) 13 **Answer: A** — The default m = 11 is used, so 3 + 11 = 14.
524. A recursive countdown prints n then calls itself with n-1 until 0. Starting at 11, how many numbers print? A) 13 B) 12 C) 11 D) 10 **Answer: C** — It prints 11 down to 1, which is 11 numbers.
525. A text file has 6 lines and a for loop reads the handle line by line. How many iterations run? A) 8 B) 7 C) 6 D) 5 **Answer: C** — Each line is one iteration, so 6 iterations run.
526. Which definition best fits 'int'? A) the type for whole numbers such as -14, 0 and 100 in the sense used here B) joining strings end to end with the + operator C) a conditional placed inside another conditional D) the region of a program where a variable is accessible **Answer: A** — Int: the type for whole numbers such as -14, 0 and 100.
527. What is the value of `28 * 7` in Python? A) 19 B) 196 C) 20 D) 18 **Answer: B** — 28 * 7 = 196.
528. What is the value of `34 / 2` in Python 3, rounded to 4 decimal places? A) 19 B) 18 C) 16 D) 17 **Answer: D** — True division always gives a float: 34 / 2 is about 17.
529. What is the value of `9 * 5 - 2` in Python? A) 45 B) 43 C) 44 D) 42 **Answer: B** — Multiplication first: 9×5 = 45, then minus 2 gives 43.
530. After `x = 10` then `y = 8` then `x, y = y, x`, what is `x`? A) 8 B) 9 C) 7 D) 6 **Answer: A** — Tuple assignment swaps the values, so x receives the old y, 8.
531. What is the value of `8 <= 16` in Python? A) False B) None C) True D) TypeError **Answer: C** — 8 <= 16 is True.
532. What does `print(type(6 / 2))` show in Python 3? A) <class 'int'> B) <class 'str'> C) <class 'bool'> D) <class 'float'> **Answer: D** — / always gives a float, even when the result is whole.
533. For `s = 'program'`, what is `s[1:7]`? A) 'program' B) 'rogram' C) 'rogramx' D) 'none' **Answer: B** — The slice takes indexes 1 up to but not including 7: 'rogram'.
534. After `t = [7, 6]` then `t.append(13)`, what is `t`? A) [7, 6] B) [7, 6, 7] C) [7, 6, 13, 0] D) [7, 6, 13] **Answer: D** — append adds 13 at the end, giving [7, 6, 13].
535. For `t = (22, 4)`, what is `len(t)`? A) 4 B) 3 C) 2 D) 1 **Answer: C** — The tuple has two elements.
536. What list does `list(range(6, 12))` give in Python? A) [6, 7, 8, 9, 10, 11] under the stated conditions B) [6, 7, 8, 9, 10, 11, 12] C) [7, 8, 9, 10, 11] D) 'none' **Answer: A** — range starts at 6 and stops before 12.
537. With `x = 2`, code prints 'big' if x > 16 else 'small'. What prints? A) 'small' B) 'big' C) 'equal' D) 'none' **Answer: A** — 2 > 16 is False, so 'small' prints.
538. A function is defined as `def g(n, m=7): return n + m`. What is `g(17)`? A) 26 B) 24 C) 25 D) 23 **Answer: B** — The default m = 7 is used, so 17 + 7 = 24.
539. A recursive factorial uses base case 0! = 1 and n! = n × (n-1)!. What is 2!? A) 4 B) 3 C) 1 D) 2 **Answer: D** — 2! equals 2 by repeated multiplication down to 1.
540. Which error does `def f(n): return n` then calling `f()` raise in Python? A) ZeroDivisionError B) FileNotFoundError C) TypeError D) IndentationError **Answer: C** — A required argument is missing in the call.
541. Which term means: a translator that converts a whole program to machine code before running? A) runtime error B) complex number C) sentinel D) compiler **Answer: D** — That definition describes compiler.
542. What is the value of `38 + 9` in Python? A) 49 B) 47 C) 48 D) 46 **Answer: B** — 38 + 9 = 47.
543. What is the value of `-10 % 4` in Python? A) 4 B) 3 C) 2 D) 1 **Answer: C** — The remainder takes the sign of the divisor: -10 = -3×4 + 2.
544. What is the value of `(3 + 7) * 4` in Python? A) 40 B) 42 C) 41 D) 39 **Answer: A** — Parentheses first: 3+7 = 10, then ×4 = 40.
545. After `x = 26` then `x = x + 8`, what is `x`? A) 36 B) 34 C) 35 D) 33 **Answer: B** — The right side uses the old x: 26 + 8 = 34, stored back in x.
546. What is the value of `7 >= 19` in Python? A) False B) True C) None D) TypeError **Answer: A** — 7 >= 19 is False.
547. What is the value of `float(50)` in Python? A) 51 B) 49 C) 50 D) 52 **Answer: C** — float() converts the integer 50 to 50.
548. For `s = 'minibus'`, what is `s[3:7]`? A) 'minibus' B) 'ibusx' C) 'none' D) 'ibus' **Answer: D** — The slice takes indexes 3 up to but not including 7: 'ibus'.
549. What is `[11, 2] + [13]` in Python? A) [11, 2, 13] B) [13] C) [11, 2] D) [11, 2, 13, 1] **Answer: A** — + concatenates lists into a new list [11, 2, 13].
550. For `t = (28, 9)`, what is `len(t)`? A) 4 B) 2 C) 3 D) 1 **Answer: B** — The tuple has two elements.
551. What list does `list(range(6, 14))` give in Python? A) [6, 7, 8, 9, 10, 11, 12, 13, 14] B) [7, 8, 9, 10, 11, 12, 13] C) [6, 7, 8, 9, 10, 11, 12, 13] as described in the course module D) 'none' **Answer: C** — range starts at 6 and stops before 14.
552. With `x = 17`, code prints 'big' if x > 4 else 'small'. What prints? A) 'small' B) 'equal' C) 'none' D) 'big' **Answer: D** — 17 > 4 is True, so 'big' prints.
553. A function is defined as `def g(n, m=11): return n + m`. What is `g(8, 14)`? A) 24 B) 23 C) 21 D) 22 **Answer: D** — The given argument overrides the default: 8 + 14 = 22.
554. Fibonacci numbers start f(0) = 0, f(1) = 1 and f(n) = f(n-1) + f(n-2). What is f(0)? A) 1 B) 3 C) 0 D) 2 **Answer: C** — Building the sequence 0, 1, 1, 2, 3, 5, 8 gives f(0) = 0.
555. In `open(filename, 'w')`, what does the mode 'w' mean? A) writing and overwriting B) reading a file in binary mode C) writing a file in binary mode D) appending to the file end **Answer: A** — Mode 'w' is for writing and overwriting.
556. Which term means: checking with in whether an item is inside a collection? A) empty string B) membership test C) fixed-program computer D) named constant **Answer: B** — That definition describes membership test.
557. What is the value of `21 * 7` in Python? A) 147 B) 14 C) 15 D) 13 **Answer: A** — 21 * 7 = 147.
558. What is the value of `49 / 5` in Python 3, rounded to 4 decimal places? A) 7.8 B) 8.8 C) 9.8 D) 19.6 **Answer: C** — True division always gives a float: 49 / 5 is about 9.8.
559. What is the value of `3 * 8 - 2` in Python? A) 24 B) 22 C) 23 D) 21 **Answer: B** — Multiplication first: 3×8 = 24, then minus 2 gives 22.
560. After `x = 10` then `x = x + 5`, what is `x`? A) 17 B) 16 C) 14 D) 15 **Answer: D** — The right side uses the old x: 10 + 5 = 15, stored back in x.
561. What is the value of `2 != 25` in Python? A) False B) None C) True D) TypeError **Answer: C** — 2 != 25 is True.
562. What is the value of `float(38)` in Python? A) 38 B) 40 C) 39 D) 37 **Answer: A** — float() converts the integer 38 to 38.
563. For `s = 'shiro'`, what is `s[0:5]`? A) 'shirox' B) 'shiro' C) 'none' D) 'all of these values' **Answer: B** — The slice takes indexes 0 up to but not including 5: 'shiro'.
564. What is `[12, 6] + [18]` in Python? A) [18] B) [12, 6] C) [12, 6, 18, 1] D) [12, 6, 18] **Answer: D** — + concatenates lists into a new list [12, 6, 18].
565. For `t = (24, 10)`, what is `len(t)`? A) 2 B) 4 C) 3 D) 1 **Answer: A** — The tuple has two elements.
566. What list does `list(range(20))` give in Python? A) [1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20] B) [0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19] as used in this course C) [0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18] D) [0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20] **Answer: B** — range(20) gives 0 through 19.
567. With `x = 8`, code prints 'big' if x > 10 else 'small'. What prints? A) 'big' B) 'equal' C) 'small' D) 'none' **Answer: C** — 8 > 10 is False, so 'small' prints.
568. A function is defined as `def f(n): return n * 8`. What is `f(15)`? A) 12 B) 13 C) 11 D) 120 **Answer: D** — f(15) returns 15 × 8 = 120.
569. A recursive countdown prints n then calls itself with n-1 until 0. Starting at 5, how many numbers print? A) 7 B) 6 C) 5 D) 4 **Answer: C** — It prints 5 down to 1, which is 5 numbers.
570. Which error does `d = {'a': 1}` then `print(d['b'])` raise in Python? A) ZeroDivisionError B) KeyError C) FileNotFoundError D) IndentationError **Answer: B** — The key 'b' is not in the dictionary.
571. Which term means: the error raised when opening a missing file for reading? A) abstraction B) debugging C) Boolean expression D) FileNotFoundError **Answer: D** — That definition describes FileNotFoundError.
572. What is the value of `10 * 5` in Python? A) 50 B) 52 C) 51 D) 49 **Answer: A** — 10 * 5 = 50.
573. What is the value of `67 // 8` in Python? A) 8 B) 9 C) 7 D) 6 **Answer: A** — Floor division: 67 // 8 = 8, discarding the remainder 3.
574. What is the value of `10 + 4 * 6` in Python? A) 36 B) 35 C) 34 D) 33 **Answer: C** — Multiplication first: 4×6 = 24, then 10 + 24 = 34.
575. After `x = 4` then `y = 2` then `x, y = y, x`, what is `x`? A) 4 B) 2 C) 3 D) 1 **Answer: B** — Tuple assignment swaps the values, so x receives the old y, 2.
576. What is the value of `26 <= 16` in Python? A) True B) None C) TypeError D) False **Answer: D** — 26 <= 16 is False.
577. What is the value of `int(7.2)` in Python? A) 7 B) 9 C) 8 D) 6 **Answer: A** — int() truncates toward zero, so int(7.2) is 7.
578. For `s = 'freshman'`, what is `s[0:4]`? A) 'fresh' B) 'fres' C) 'fresx' D) 'freshman' **Answer: B** — The slice takes indexes 0 up to but not including 4: 'fres'.
579. After `t = [17, 2]` then `t.append(19)`, what is `t`? A) [17, 2] B) [17, 2, 17] C) [17, 2, 19] D) [17, 2, 19, 0] **Answer: C** — append adds 19 at the end, giving [17, 2, 19].
580. A function returns `a // b, a % b` with a = 22 and b = 5. What tuple is returned? A) (2, 4) B) (4,) C) (4, 2, 0) D) (4, 2) **Answer: D** — Quotient 4 and remainder 2 form the tuple (4, 2).
581. What list does `list(range(10, 18))` give in Python? A) [10, 11, 12, 13, 14, 15, 16, 17, 18] B) [11, 12, 13, 14, 15, 16, 17] C) [10, 11, 12, 13, 14, 15, 16, 17] in the sense used here D) 'none' **Answer: C** — range starts at 10 and stops before 18.
582. With `x = 10`, a nested test prints 'positive even' only when x > 0 and x % 2 == 0, else 'other'. What prints? A) 'other' B) 'positive odd number' C) 'none' D) 'positive even' **Answer: D** — x = 10 meets both conditions, so 'positive even' prints.
583. What is `max(7, 9, 16)` in Python? A) 16 B) 18 C) 17 D) 15 **Answer: A** — max returns the largest argument, 16.
584. A recursive sum returns 0 for n = 0 and n + sum(n-1) otherwise. What is sum(12)? A) 80 B) 78 C) 79 D) 77 **Answer: B** — It adds 1 through 12, giving 78.
585. Which definition best fits 'assignment'? A) evaluating the right side then storing the result in the left variable under the stated conditions B) the study of computation and what can be solved by step-by-step processes C) a named sequence of statements that performs a computation D) a statement skipping to the next iteration of a loop **Answer: A** — Assignment: evaluating the right side then storing the result in the left variable.
586. What is the value of `15 * 9` in Python? A) 13 B) 14 C) 12 D) 135 **Answer: D** — 15 * 9 = 135.
587. What is the value of `43 // 11` in Python? A) 5 B) 4 C) 3 D) 2 **Answer: C** — Floor division: 43 // 11 = 3, discarding the remainder 10.
588. What is the value of `6 + 2 ** 4` in Python? A) 24 B) 22 C) 23 D) 21 **Answer: B** — Power first: 2**4 = 16, then 6 + 16 = 22.
589. After `hours = 4` then `rate = 6` then `pay = hours * rate`, what is `pay`? A) 26 B) 25 C) 23 D) 24 **Answer: D** — pay = 4 × 6 = 24.
590. What is the value of `17 <= 10` in Python? A) True B) None C) False D) TypeError **Answer: C** — 17 <= 10 is False.
591. In Python, `type('')` reports which type name? A) NoneType B) str C) complex D) float **Answer: B** — '' is a value of type str.
592. For `s = 'lideta'`, what is `s[1:2]`? A) 'i' B) 'id' C) 'li' D) 'ix' **Answer: A** — The slice takes indexes 1 up to but not including 2: 'i'.
593. After `t = [6, 2]` then `t.append(8)`, what is `t`? A) [6, 2] B) [6, 2, 8] C) [6, 2, 6] D) [6, 2, 8, 0] **Answer: B** — append adds 8 at the end, giving [6, 2, 8].
594. For `t = (4, 5, 9)`, what is `t[2]`? A) 7 B) 8 C) 9 D) 6 **Answer: C** — Index 2 holds the third element, 9.
595. With `x = 8`, a while loop runs while `x < 17` and adds 2 to x each time. How many iterations run? A) 5 B) 7 C) 6 D) 4 **Answer: A** — x takes values from 8 upward by 2 while below 17: 5 iterations.
596. A grade program gives A from 85, B from 70, C from 50, D from 40, else F. What grade is a score of 80? A) 'Axx' B) 'C' C) 'F' D) 'B' **Answer: D** — A score of 80 falls in the B band of the chained conditional.
597. What is `max(2, 11, 13)` in Python? A) 15 B) 14 C) 13 D) 12 **Answer: C** — max returns the largest argument, 13.
598. A recursive sum returns 0 for n = 0 and n + sum(n-1) otherwise. What is sum(3)? A) 6 B) 8 C) 7 D) 5 **Answer: A** — It adds 1 through 3, giving 6.
599. Which definition best fits 'fruitful function'? A) an argument bound to a parameter by name in the call B) a function that returns a value to its caller with return as described in the course module C) two names referring to the same object, so changes show in both D) the report showing where an exception occurred in the code **Answer: B** — Fruitful function: a function that returns a value to its caller with return.
600. What is the value of `7 * 9` in Python? A) 65 B) 64 C) 62 D) 63 **Answer: D** — 7 * 9 = 63.
601. What is the value of `76 % 5` in Python? A) 3 B) 1 C) 2 D) 0 **Answer: B** — 76 = 15×5 + 1, so the remainder is 1.
602. What is the value of `1 + 2 * 4` in Python? A) 9 B) 7 C) 8 D) 6 **Answer: A** — Multiplication first: 2×4 = 8, then 1 + 8 = 9.
603. After `x = 29` then `y = 4` then `x, y = y, x`, what is `x`? A) 6 B) 5 C) 4 D) 3 **Answer: C** — Tuple assignment swaps the values, so x receives the old y, 4.
604. What is the value of `15 > 16` in Python? A) True B) None C) TypeError D) False **Answer: D** — 15 > 16 is False.
605. What does `print(type(5 / 2))` show in Python 3? A) <class 'int'> B) <class 'str'> C) <class 'bool'> D) <class 'float'> **Answer: D** — / always gives a float, even when the result is whole.
606. What is `'coffee'.count('c')` in Python? A) 3 B) 2 C) 1 D) 0 **Answer: C** — 'c' occurs 1 time(s) in 'coffee'.
607. What is `[7, 4] + [11]` in Python? A) [11] B) [7, 4, 11] C) [7, 4] D) [7, 4, 11, 1] **Answer: B** — + concatenates lists into a new list [7, 4, 11].
608. For `t = (14, 11, 25)`, what is `t[2]`? A) 25 B) 27 C) 26 D) 24 **Answer: A** — Index 2 holds the third element, 25.
609. What list does `list(range(3, 7, 2))` give in Python? A) [3, 4, 5, 6] B) [4, 6] C) [3, 5, 7] D) [3, 5] **Answer: D** — The step of 2 takes every second value from 3 toward 7.
610. With `x = 5`, code prints 'big' if x > 13 else 'small'. What prints? A) 'small' B) 'big' C) 'equal' D) 'none' **Answer: A** — 5 > 13 is False, so 'small' prints.
611. A function is defined as `def f(n): return n * 3`. What is `f(2)`? A) 8 B) 6 C) 7 D) 5 **Answer: B** — f(2) returns 2 × 3 = 6.
612. A recursive factorial uses base case 0! = 1 and n! = n × (n-1)!. What is 3!? A) 8 B) 7 C) 6 D) 5 **Answer: C** — 3! equals 6 by repeated multiplication down to 1.
613. Which definition best fits 'module'? A) repeating a set of statements, usually with a loop B) code that can never run, such as statements after return C) a file containing a collection of related functions as used in this course D) a particular way of organising data for efficient use **Answer: C** — Module: a file containing a collection of related functions.
614. What is the value of `24 + 14` in Python? A) 40 B) 39 C) 37 D) 38 **Answer: D** — 24 + 14 = 38.
615. What is the value of `49 / 4` in Python 3, rounded to 4 decimal places? A) 12.25 B) 12.35 C) 13.25 D) 11.25 **Answer: A** — True division always gives a float: 49 / 4 is about 12.25.
616. What is the value of `10 * 2 - 3` in Python? A) 19 B) 17 C) 18 D) 16 **Answer: B** — Multiplication first: 10×2 = 20, then minus 3 gives 17.
617. After `x = 26` then `x = x + 6`, what is `x`? A) 34 B) 33 C) 31 D) 32 **Answer: D** — The right side uses the old x: 26 + 6 = 32, stored back in x.
618. What is the value of `20 <= 7` in Python? A) True B) None C) False D) TypeError **Answer: C** — 20 <= 7 is False.
619. What is the value of `str(44) + '5'` in Python? A) '49' B) '445' C) 49 D) '5445' **Answer: B** — str(44) is '44', and + concatenates '5' to give '445'.
620. For `s = 'santim'`, what is `s[3]`? A) 't' B) 'i' C) 's' D) 'tt' **Answer: A** — Indexing starts at 0, so position 3 of 'santim' is 't'.
621. For `a = [10, 11]` and `b = [10, 11]`, what is `a is b`? A) True B) None C) False D) ValueError **Answer: C** — They are equal but separate objects, so is gives False.
622. A function returns `a // b, a % b` with a = 8 and b = 10. What tuple is returned? A) (0, 8) B) (8, 0) C) (0,) D) (0, 8, 0) **Answer: A** — Quotient 0 and remainder 8 form the tuple (0, 8).
623. A for loop prints each letter of 'program' but continues (skips) when the letter is 'a'. What is printed, joined together? A) 'program' B) 'progrmx' C) 'none' D) 'progrm' **Answer: D** — continue skips every 'a', leaving 'progrm'.
624. With `x = 13`, a nested test prints 'positive even' only when x > 0 and x % 2 == 0, else 'other'. What prints? A) 'positive even' B) 'other' C) 'positive odd number' D) 'none' **Answer: B** — x = 13 does not meet both conditions, so 'other' prints.
625. What is `max(7, 2, 9)` in Python? A) 7 B) 8 C) 9 D) 6 **Answer: C** — max returns the largest argument, 9.
626. A recursive countdown prints n then calls itself with n-1 until 0. Starting at 1, how many numbers print? A) 3 B) 1 C) 2 D) 0 **Answer: B** — It prints 1 down to 1, which is 1 numbers.
627. Which term means: a list method placing a value at a chosen index position? A) insert B) file handle C) counter D) decomposition **Answer: A** — That definition describes insert.
628. What is the value of `26 * 7` in Python? A) 18 B) 19 C) 17 D) 182 **Answer: D** — 26 * 7 = 182.
629. What is the value of `79 % 5` in Python? A) 6 B) 5 C) 3 D) 4 **Answer: D** — 79 = 15×5 + 4, so the remainder is 4.
630. What is the value of `9 + 2 * 6` in Python? A) 21 B) 23 C) 22 D) 20 **Answer: A** — Multiplication first: 2×6 = 12, then 9 + 12 = 21.
631. After `x = 3` then `x = x + 8`, what is `x`? A) 13 B) 12 C) 11 D) 10 **Answer: C** — The right side uses the old x: 3 + 8 = 11, stored back in x.
632. What is the value of `17 > 15 or 15 < 10` in Python? A) False B) True C) None D) TypeError **Answer: B** — Left side is True and right side is False; or needs one True, giving True.
633. What is the value of `int(12.3)` in Python? A) 12 B) 14 C) 13 D) 11 **Answer: A** — int() truncates toward zero, so int(12.3) is 12.
634. What is `'ethiopia' * 4` in Python? A) 'ethiopiaethiopiaethiopiaethiopiaethiopia' B) 'ethiopia' C) 'ethiopiaethiopiaethiopiaethiopiax' D) 'ethiopiaethiopiaethiopiaethiopia' **Answer: D** — * repeats the string 4 times: 'ethiopiaethiopiaethiopiaethiopia'.
635. After `t = [1, 2]` then `t.insert(1, 3)`, what is `t`? A) [1, 2, 3] B) [1, 2] C) [1, 3, 2] D) [1, 3, 2, 0] **Answer: C** — insert places 3 at index 1, giving [1, 3, 2].
636. A function returns `a // b, a % b` with a = 20 and b = 9. What tuple is returned? A) (2,) B) (2, 2) C) (2, 2, 0) D) 'none' **Answer: B** — Quotient 2 and remainder 2 form the tuple (2, 2).
637. Nested loops run an outer `for i in range(4):` with inner `for j in range(5):`. How many times does the inner body run in total? A) 22 B) 20 C) 21 D) 19 **Answer: B** — The inner loop finishes 5 times for each of 4 outer steps: 20.
638. A grade program gives A from 85, B from 70, C from 50, D from 40, else F. What grade is a score of 60? A) 'A' B) 'F' C) 'C' D) 'pass mark' **Answer: C** — A score of 60 falls in the C band of the chained conditional.
639. A function is defined as `def g(n, m=6): return n + m`. What is `g(6)`? A) 14 B) 13 C) 11 D) 12 **Answer: D** — The default m = 6 is used, so 6 + 6 = 12.
640. A recursive sum returns 0 for n = 0 and n + sum(n-1) otherwise. What is sum(5)? A) 15 B) 17 C) 16 D) 14 **Answer: A** — It adds 1 through 5, giving 15.
641. Which term means: a particular way of organising data for efficient use? A) key-value pair B) data structure C) floor division D) IndentationError **Answer: B** — That definition describes data structure.
642. What is the value of `24 - 8` in Python? A) 16 B) 18 C) 17 D) 15 **Answer: A** — 24 - 8 = 16.
643. What is the value of `73 / 9` in Python 3, rounded to 4 decimal places? A) 9.1111 B) 7.1111 C) 8.1111 D) 8.1121 **Answer: C** — True division always gives a float: 73 / 9 is about 8.1111.
644. What is the value of `(5 + 8) * 6` in Python? A) 80 B) 79 C) 77 D) 78 **Answer: D** — Parentheses first: 5+8 = 13, then ×6 = 78.
645. After `hours = 28` then `rate = 9` then `pay = hours * rate`, what is `pay`? A) 25 B) 252 C) 26 D) 24 **Answer: B** — pay = 28 × 9 = 252.
646. What is the value of `17 != 25` in Python? A) True B) False C) None D) TypeError **Answer: A** — 17 != 25 is True.
647. What does `print(type(16 // 2))` show in Python 3? A) <class 'float'> B) <class 'str'> C) <class 'bool'> D) <class 'int'> **Answer: D** — Floor division of two ints gives an int.
648. For `s = 'science'`, what is `s[4:5]`? A) 'nc' B) 'scien' C) 'n' D) 'nx' **Answer: C** — The slice takes indexes 4 up to but not including 5: 'n'.
649. After `t = [13, 12]` then `t.append(25)`, what is `t`? A) [13, 12] B) [13, 12, 13] C) [13, 12, 25] D) [13, 12, 25, 0] **Answer: C** — append adds 25 at the end, giving [13, 12, 25].
650. A function returns `a // b, a % b` with a = 10 and b = 6. What tuple is returned? A) (4, 1) B) (1, 4) C) (1,) D) (1, 4, 0) **Answer: B** — Quotient 1 and remainder 4 form the tuple (1, 4).
651. A for loop prints each letter of 'buna' but continues (skips) when the letter is 'a'. What is printed, joined together? A) 'bun' B) 'buna' C) 'bunx' D) 'none' **Answer: A** — continue skips every 'a', leaving 'bun'.
652. With `x = 7`, code prints 'big' if x > 10 else 'small'. What prints? A) 'big' B) 'equal' C) 'none' D) 'small' **Answer: D** — 7 > 10 is False, so 'small' prints.
653. A function is defined as `def g(n, m=6): return n + m`. What is `g(12, 9)`? A) 23 B) 22 C) 21 D) 20 **Answer: C** — The given argument overrides the default: 12 + 9 = 21.
654. Fibonacci numbers start f(0) = 0, f(1) = 1 and f(n) = f(n-1) + f(n-2). What is f(10)? A) 55 B) 57 C) 56 D) 54 **Answer: A** — Building the sequence 0, 1, 1, 2, 3, 5, 8 gives f(10) = 55.
655. Which term means: the error raised when using a name that is not defined? A) decomposition B) bug C) concatenation D) NameError **Answer: D** — That definition describes NameError.
656. What is the value of `20 + 5` in Python? A) 27 B) 25 C) 26 D) 24 **Answer: B** — 20 + 5 = 25.
657. What is the value of `-13 // 3` in Python? A) -3 B) -4 C) -6 D) -5 **Answer: D** — Floor division rounds down: -13 // 3 = -5.
658. What is the value of `6 + 5 * 2` in Python? A) 18 B) 17 C) 16 D) 15 **Answer: C** — Multiplication first: 5×2 = 10, then 6 + 10 = 16.
659. After `x = 22` then `x += 7` then `x -= 1`, what is `x`? A) 30 B) 28 C) 29 D) 27 **Answer: B** — x becomes 29, then decreases by 1 to 28.
660. What is the value of `22 == 28` in Python? A) False B) True C) None D) TypeError **Answer: A** — 22 == 28 is False.
661. What is the value of `float(11)` in Python? A) 13 B) 12 C) 11 D) 10 **Answer: C** — float() converts the integer 11 to 11.
662. For `s = 'addis'`, what is `s[0:5]`? A) 'addisx' B) 'addis' C) 'none' D) 'all of these values' **Answer: B** — The slice takes indexes 0 up to but not including 5: 'addis'.
663. After `t = [1, 6]` then `t.append(7)`, what is `t`? A) [1, 6] B) [1, 6, 1] C) [1, 6, 7, 0] D) [1, 6, 7] **Answer: D** — append adds 7 at the end, giving [1, 6, 7].
664. A function returns `a // b, a % b` with a = 6 and b = 7. What tuple is returned? A) (0, 6) B) (6, 0) C) (0,) D) (0, 6, 0) **Answer: A** — Quotient 0 and remainder 6 form the tuple (0, 6).
665. With `x = 10`, a while loop runs while `x < 19` and adds 2 to x each time. What is x when the loop ends? A) 20 B) 22 C) 21 D) 19 **Answer: A** — The loop stops at the first x not below 19, which is 20.
666. With `x = 15`, an if-else prints 'even' when x % 2 == 0 and 'odd' otherwise. What prints? A) 'even' B) 'neither' C) 'odd' D) 'none' **Answer: C** — 15 % 2 is 1, so the 'odd' branch runs.
667. A function `add(*params)` sums all its arguments. What is `add(2, 3, 4)`? A) 7 B) 9 C) 8 D) 6 **Answer: B** — *params collects the arguments; 2 + 3 + 4 = 9.
668. Fibonacci numbers start f(0) = 0, f(1) = 1 and f(n) = f(n-1) + f(n-2). What is f(5)? A) 7 B) 6 C) 4 D) 5 **Answer: D** — Building the sequence 0, 1, 1, 2, 3, 5, 8 gives f(5) = 5.
669. Which definition best fits 'persistence'? A) the block that handles a specified exception type B) a statement handing a value back to the caller and ending the function C) data surviving after a program ends, usually in files in the sense used here D) a sequence of instructions that specifies how to perform a computation **Answer: C** — Persistence: data surviving after a program ends, usually in files.
670. What is the value of `28 - 10` in Python? A) 20 B) 18 C) 19 D) 17 **Answer: B** — 28 - 10 = 18.
671. What is the value of `61 / 11` in Python 3, rounded to 4 decimal places? A) 5.5465 B) 6.5455 C) 4.5455 D) 5.5455 **Answer: D** — True division always gives a float: 61 / 11 is about 5.5455.
672. What is the value of `12 + 4 * 2` in Python? A) 20 B) 22 C) 21 D) 19 **Answer: A** — Multiplication first: 4×2 = 8, then 12 + 8 = 20.
673. After `x = 27` then `y = 5` then `x, y = y, x`, what is `x`? A) 7 B) 6 C) 5 D) 4 **Answer: C** — Tuple assignment swaps the values, so x receives the old y, 5.
674. What is the value of `22 <= 1` in Python? A) True B) False C) None D) TypeError **Answer: B** — 22 <= 1 is False.
675. What does `print(type(12 // 2))` show in Python 3? A) <class 'int'> B) <class 'float'> C) <class 'str'> D) <class 'bool'> **Answer: A** — Floor division of two ints gives an int.
676. For `s = 'akaki'`, what is `s[2]`? A) 'k' B) 'aa' C) 'i' D) 'a' **Answer: D** — Indexing starts at 0, so position 2 of 'akaki' is 'a'.
677. What is `[8, 12] + [20]` in Python? A) [20] B) [8, 12, 20] C) [8, 12] D) [8, 12, 20, 1] **Answer: B** — + concatenates lists into a new list [8, 12, 20].
678. For `t = (24, 4, 28)`, what is `t[2]`? A) 30 B) 29 C) 27 D) 28 **Answer: D** — Index 2 holds the third element, 28.
679. With `x = 9`, a while loop runs while `x < 12` and adds 2 to x each time. How many iterations run? A) 2 B) 4 C) 3 D) 1 **Answer: A** — x takes values from 9 upward by 2 while below 12: 2 iterations.
680. With `x = 6`, code prints 'big' if x > 13 else 'small'. What prints? A) 'big' B) 'equal' C) 'small' D) 'none' **Answer: C** — 6 > 13 is False, so 'small' prints.
681. A function is defined as `def g(n, m=7): return n + m`. What is `g(3, 10)`? A) 13 B) 15 C) 14 D) 12 **Answer: A** — The given argument overrides the default: 3 + 10 = 13.
682. A recursive sum returns 0 for n = 0 and n + sum(n-1) otherwise. What is sum(8)? A) 38 B) 36 C) 37 D) 35 **Answer: B** — It adds 1 through 8, giving 36.
683. Which term means: code that can never run, such as statements after return? A) base case B) key-value pair C) dead code D) loop variable **Answer: C** — That definition describes dead code.
684. What is the value of `12 + 3` in Python? A) 17 B) 16 C) 14 D) 15 **Answer: D** — 12 + 3 = 15.
685. What is the value of `88 % 11` in Python? A) 1 B) 3 C) 0 D) 2 **Answer: C** — 88 = 8×11 + 0, so the remainder is 0.
686. What is the value of `(10 + 5) * 3` in Python? A) 47 B) 45 C) 46 D) 44 **Answer: B** — Parentheses first: 10+5 = 15, then ×3 = 45.
687. After `x = 6` then `x = x + 3`, what is `x`? A) 7 B) 8 C) 6 D) 9 **Answer: D** — The right side uses the old x: 6 + 3 = 9, stored back in x.
688. What is the value of `21 != 4` in Python? A) True B) False C) None D) TypeError **Answer: A** — 21 != 4 is True.
689. What is the value of `float(20)` in Python? A) 22 B) 21 C) 20 D) 19 **Answer: C** — float() converts the integer 20 to 20.
690. For `s = 'timket'`, what is `s[1:2]`? A) 'im' B) 'ti' C) 'ix' D) 'i' **Answer: D** — The slice takes indexes 1 up to but not including 2: 'i'.
691. After `t = [4, 14]` then `t.append(18)`, what is `t`? A) [4, 14] B) [4, 14, 18] C) [4, 14, 4] D) [4, 14, 18, 0] **Answer: B** — append adds 18 at the end, giving [4, 14, 18].
692. After `counts = {'a': 16}` then `counts['a'] += 1`, what is `counts['a']`? A) 17 B) 19 C) 18 D) 16 **Answer: A** — The counter increases from 16 to 17.
693. With `x = 8`, a while loop runs while `x < 23` and adds 2 to x each time. How many iterations run? A) 9 B) 7 C) 8 D) 6 **Answer: C** — x takes values from 8 upward by 2 while below 23: 8 iterations.
694. With `x = 6`, a nested test prints 'positive even' only when x > 0 and x % 2 == 0, else 'other'. What prints? A) 'positive even' B) 'other' C) 'positive odd number' D) 'none' **Answer: A** — x = 6 meets both conditions, so 'positive even' prints.
695. A function `add(*params)` sums all its arguments. What is `add(1, 2, 3)`? A) 8 B) 6 C) 7 D) 5 **Answer: B** — *params collects the arguments; 1 + 2 + 3 = 6.
696. A recursive countdown prints n then calls itself with n-1 until 0. Starting at 14, how many numbers print? A) 16 B) 15 C) 13 D) 14 **Answer: D** — It prints 14 down to 1, which is 14 numbers.
697. Which term means: a mutable collection holding many values in one variable? A) KeyError B) modulo C) SyntaxError D) list **Answer: D** — That definition describes list.
698. What is the value of `39 * 2` in Python? A) 78 B) 80 C) 79 D) 77 **Answer: A** — 39 * 2 = 78.
699. What is the value of `55 / 4` in Python 3, rounded to 4 decimal places? A) 13.85 B) 13.75 C) 14.75 D) 12.75 **Answer: B** — True division always gives a float: 55 / 4 is about 13.75.
700. What is the value of `13 + 6 * 5` in Python? A) 45 B) 44 C) 43 D) 42 **Answer: C** — Multiplication first: 6×5 = 30, then 13 + 30 = 43.
701. After `x = 16` then `x += 9` then `x -= 1`, what is `x`? A) 26 B) 25 C) 23 D) 24 **Answer: D** — x becomes 25, then decreases by 1 to 24.
702. What is the value of `5 > 1 or 1 < 10` in Python? A) False B) None C) True D) TypeError **Answer: C** — Left side is True and right side is True; or needs one True, giving True.
703. What is the value of `str(47) + '5'` in Python? A) '52' B) '475' C) 52 D) '5475' **Answer: B** — str(47) is '47', and + concatenates '5' to give '475'.
704. For `s = 'minibus'`, what is `s[2:3]`? A) 'n' B) 'ni' C) 'min' D) 'nx' **Answer: A** — The slice takes indexes 2 up to but not including 3: 'n'.
705. After `t = [2, 6]` then `t.insert(1, 8)`, what is `t`? A) [2, 8, 6] B) [2, 6, 8] C) [2, 6] D) [2, 8, 6, 0] **Answer: A** — insert places 8 at index 1, giving [2, 8, 6].
706. A function returns `a // b, a % b` with a = 14 and b = 5. What tuple is returned? A) (4, 2) B) (2,) C) (2, 4, 0) D) (2, 4) **Answer: D** — Quotient 2 and remainder 4 form the tuple (2, 4).
707. What list does `list(range(10, 20, 2))` give in Python? A) [10, 11, 12, 13, 14, 15, 16, 17, 18, 19] B) [11, 13, 15, 17, 19] C) [10, 12, 14, 16, 18] under the stated conditions D) [10, 12, 14, 16, 18, 20] **Answer: C** — The step of 2 takes every second value from 10 toward 20.
708. With `x = 5`, code prints 'big' if x > 10 else 'small'. What prints? A) 'big' B) 'small' C) 'equal' D) 'none' **Answer: B** — 5 > 10 is False, so 'small' prints.
709. A function is defined as `def f(n): return n * 3`. What is `f(9)`? A) 27 B) 29 C) 28 D) 26 **Answer: A** — f(9) returns 9 × 3 = 27.
710. Fibonacci numbers start f(0) = 0, f(1) = 1 and f(n) = f(n-1) + f(n-2). What is f(8)? A) 23 B) 22 C) 21 D) 20 **Answer: C** — Building the sequence 0, 1, 1, 2, 3, 5, 8 gives f(8) = 21.
711. Which term means: a combination of values, variables and operators evaluating to one value? A) type conversion B) iteration C) precondition D) expression **Answer: D** — That definition describes expression.
712. What is the value of `13 * 7` in Python? A) 93 B) 91 C) 92 D) 90 **Answer: B** — 13 * 7 = 91.
713. What is the value of `-25 // 6` in Python? A) -3 B) -4 C) -5 D) -6 **Answer: C** — Floor division rounds down: -25 // 6 = -5.
714. What is the value of `5 + 6 * 4` in Python? A) 31 B) 29 C) 30 D) 28 **Answer: B** — Multiplication first: 6×4 = 24, then 5 + 24 = 29.
715. After `x = 23` then `x = x + 2`, what is `x`? A) 25 B) 27 C) 26 D) 24 **Answer: A** — The right side uses the old x: 23 + 2 = 25, stored back in x.
716. What is the value of `2 > 7 or 7 < 10` in Python? A) False B) None C) TypeError D) True **Answer: D** — Left side is False and right side is True; or needs one True, giving True.
717. What does `print(type(8 // 2))` show in Python 3? A) <class 'int'> B) <class 'float'> C) <class 'str'> D) <class 'bool'> **Answer: A** — Floor division of two ints gives an int.
718. For `s = 'timket'`, what is `s[5]`? A) 'tt' B) 't' C) 'none' D) 'all of these values' **Answer: B** — Indexing starts at 0, so position 5 of 'timket' is 't'.
719. After `t = [15, 10]` then `t[0] = 25`, what is `t`? A) [15, 10] B) [15, 25] C) [25, 10] D) [25, 10, 0] **Answer: C** — Lists are mutable, so index 0 becomes 25: [25, 10].
720. For `t = (2, 3)`, what is `len(t)`? A) 4 B) 3 C) 1 D) 2 **Answer: D** — The tuple has two elements.
721. A for loop prints each letter of 'lalibela' but continues (skips) when the letter is 'a'. What is printed, joined together? A) 'llibel' B) 'lalibela' C) 'llibela' D) 'llibelx' **Answer: A** — continue skips every 'a', leaving 'llibel'.
722. With `x = 3`, an if-else prints 'even' when x % 2 == 0 and 'odd' otherwise. What prints? A) 'even' B) 'neither' C) 'odd' D) 'none' **Answer: C** — 3 % 2 is 1, so the 'odd' branch runs.
723. What is `max(11, 7, 18)` in Python? A) 20 B) 19 C) 17 D) 18 **Answer: D** — max returns the largest argument, 18.
724. Fibonacci numbers start f(0) = 0, f(1) = 1 and f(n) = f(n-1) + f(n-2). What is f(12)? A) 14 B) 144 C) 15 D) 13 **Answer: B** — Building the sequence 0, 1, 1, 2, 3, 5, 8 gives f(12) = 144.
725. Which definition best fits 'data structure'? A) a list method placing a value at a chosen index position B) the block that handles a specified exception type C) bringing a module's functions into the current program D) a particular way of organising data for efficient use as described in the course module **Answer: D** — Data structure: a particular way of organising data for efficient use.
726. What is the value of `4 - 10` in Python? A) -4 B) -6 C) -5 D) -7 **Answer: B** — 4 - 10 = -6.
727. What is the value of `82 // 4` in Python? A) 22 B) 21 C) 20 D) 19 **Answer: C** — Floor division: 82 // 4 = 20, discarding the remainder 2.
728. What is the value of `(9 + 2) * 6` in Python? A) 66 B) 68 C) 67 D) 65 **Answer: A** — Parentheses first: 9+2 = 11, then ×6 = 66.
729. After `x = 4` then `y = 10` then `x, y = y, x`, what is `x`? A) 12 B) 11 C) 9 D) 10 **Answer: D** — Tuple assignment swaps the values, so x receives the old y, 10.
730. What is the value of `3 > 19 or 19 < 10` in Python? A) True B) None C) False D) TypeError **Answer: C** — Left side is False and right side is False; or needs one True, giving False.
731. What is the value of `str(50) + '5'` in Python? A) '505' B) '55' C) 55 D) '5505' **Answer: A** — str(50) is '50', and + concatenates '5' to give '505'.
732. For `s = 'santim'`, what is `s[1]`? A) 'n' B) 'a' C) 's' D) 'aa' **Answer: B** — Indexing starts at 0, so position 1 of 'santim' is 'a'.
733. After `t = [9, 2]` then `t[0] = 11`, what is `t`? A) [9, 2] B) [9, 11] C) [11, 2] D) [11, 2, 0] **Answer: C** — Lists are mutable, so index 0 becomes 11: [11, 2].
734. For `d = {'one': 'uno', 'two': 'dos', 'three': 'tres'}`, what is `d['three']`? A) 'three' B) 'tres' C) 'missing' D) 'unknown value' **Answer: B** — The key 'three' maps to tres.
735. What list does `list(range(4, 12))` give in Python? A) [4, 5, 6, 7, 8, 9, 10, 11, 12] B) [5, 6, 7, 8, 9, 10, 11] C) 'none' D) [4, 5, 6, 7, 8, 9, 10, 11] as used in this course **Answer: D** — range starts at 4 and stops before 12.
736. With `x = 1`, code prints 'big' if x > 7 else 'small'. What prints? A) 'small' B) 'big' C) 'equal' D) 'none' **Answer: A** — 1 > 7 is False, so 'small' prints.
737. A function is defined as `def g(n, m=6): return n + m`. What is `g(2, 9)`? A) 13 B) 12 C) 10 D) 11 **Answer: D** — The given argument overrides the default: 2 + 9 = 11.
738. Fibonacci numbers start f(0) = 0, f(1) = 1 and f(n) = f(n-1) + f(n-2). What is f(11)? A) 89 B) 91 C) 90 D) 88 **Answer: A** — Building the sequence 0, 1, 1, 2, 3, 5, 8 gives f(11) = 89.
739. Which term means: the error raised when a value has the right type but bad content? A) algorithm B) ValueError C) REPL D) dynamic typing **Answer: B** — That definition describes ValueError.
740. What is the value of `31 - 8` in Python? A) 25 B) 24 C) 23 D) 22 **Answer: C** — 31 - 8 = 23.
741. What is the value of `25 // 11` in Python? A) 4 B) 3 C) 2 D) 1 **Answer: C** — Floor division: 25 // 11 = 2, discarding the remainder 3.
742. What is the value of `3 + 4 * 2` in Python? A) 11 B) 13 C) 12 D) 10 **Answer: A** — Multiplication first: 4×2 = 8, then 3 + 8 = 11.
743. After `x = 5` then `x += 4` then `x -= 1`, what is `x`? A) 9 B) 7 C) 6 D) 8 **Answer: D** — x becomes 9, then decreases by 1 to 8.
744. What is the value of `13 < 3 and 3 > 5` in Python? A) True B) False C) None D) SyntaxError **Answer: B** — Left side is False and right side is False; and needs both True, giving False.
745. What does `print(type(17 // 2))` show in Python 3? A) <class 'float'> B) <class 'str'> C) <class 'int'> D) <class 'bool'> **Answer: C** — Floor division of two ints gives an int.
746. For `s = 'meskel'`, what is `s[1:4]`? A) 'eske' B) 'mesk' C) 'eskx' D) 'esk' **Answer: D** — The slice takes indexes 1 up to but not including 4: 'esk'.
747. After `t = [5, 8]` then `t[0] = 13`, what is `t`? A) [5, 8] B) [13, 8] C) [5, 13] D) [13, 8, 0] **Answer: B** — Lists are mutable, so index 0 becomes 13: [13, 8].
748. For `t = (2, 4)`, what is `len(t)`? A) 2 B) 4 C) 3 D) 1 **Answer: A** — The tuple has two elements.
749. With `x = 13`, a while loop runs while `x < 28` and adds 2 to x each time. What is x when the loop ends? A) 29 B) 31 C) 30 D) 28 **Answer: A** — The loop stops at the first x not below 28, which is 29.
750. With `x = 2`, code prints 'big' if x > 10 else 'small'. What prints? A) 'big' B) 'small' C) 'equal' D) 'none' **Answer: B** — 2 > 10 is False, so 'small' prints.

## Sources

Notes, flashcards and questions above were written in original wording for this file, summarising the sources below. All questions are original, and code-tracing answers were worked out by hand-checked rules rather than copied from any source.

- Temhro app freshman notes asset (local file, no public URL): `freshman_nat_computer_programming.md` in `app/src/main/assets/freshman_notes/` — the chapter structure and topic coverage follow it, from computation and languages through variables, Boolean logic, functions, conditionals, loops, recursion, strings, lists, dictionaries, tuples, files and exceptions. Python 2 style examples in the slides were updated to Python 3.
- Computer Programming (SECT-1082), Variables, Expressions, and Statements lecture notes (instructor Surafel Lemma Abebe) — confirms SECT1082 is taught with Python and covers Python philosophy, bytecode and the virtual machine, REPL and script mode, naming rules, types, casting, operators, precedence, Boolean logic, statements and comments. https://knowt.com/note/bf4e87e6-96e1-48d8-bfe8-b9b671003e78/Variables-Expressions-and-Statements-i
- Addis Ababa University, Addis Ababa Institute of Technology, School of Mechanical and Industrial Engineering, Revised Modularized Undergraduate Curriculum (March 2021) — lists SECT1082 Computer Programming (3 credit hours, 5 ECTS) in the Computing and Programming module for freshman engineering students. https://www.slideshare.net/slideshow/mechanical-engineering-250882444/250882444
- Jimma Institute of Technology, Freshman and Non-Institute Courses course descriptions — the Ethiopian freshman Computer Programming description covers fundamental programming concepts, data types, control statements and loops, and file input/output. https://ju.edu.et/jit/faculties-and-schools/freshman-and-non-institute-courses/
- Borana University, Department of Electrical and Computer Engineering, ECE Undergraduate Curriculum (February 2024) — lists SECT-1082 Computer Programming in the freshman computing module developed under the national freshman programme. https://www.scribd.com/document/998709319/ECE-UG-Curriculum
- Harmonised course listing (audit): *Computer Programming (SECT1082)*, 3 credit hours / 5 ECTS, in Ethiopian engineering curricula — https://iot.uog.edu.et/hydraulic-and-water-resources-engineering-msc-programs/ ; *Computer Programming (SECT-1082), Variables, Expressions, and Statements* lecture notes (Python) — https://knowt.com/note/bf4e87e6-96e1-48d8-bfe8-b9b671003e78/Variables-Expressions-and-Statements-i
