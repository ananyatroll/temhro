<!-- chapter 1: What Is Computer Science and Computation -->
<!-- page lesson_FreshmanNaturalComputerProgramming_1: Summary -->
**Computers and computer science.** Until the 1940s a "computer" was a person paid to do calculations by following exact instructions. Computer science is not mainly the study of machines; it is the study of computation: which problems can be solved by a step-by-step process, how to describe that process, what machines can carry it out, and where the limits are. Edsger Dijkstra compared it to astronomy: astronomy is not really about telescopes, and computer science is not really about computers.

**Computation and programs.** A computation is a sequence of well-defined operations that moves from a starting point to a desired result. A program is a sequence of instructions that specifies how to perform a computation. Ada Lovelace wrote the first computer program in 1843 for Charles Babbage's Analytical Engine, about a century before electronic computers existed in the 1940s. Babbage, called the father of computing, designed the Difference Engine and the Analytical Engine, which could take data, follow operations in sequence, and had memory.

**Fixed and stored programs.** A fixed-program computer can only do the one job built into it. A stored-program computer keeps instructions in memory, so the same machine can run many different programs. Early machines such as IBM's Harvard Mark I were electromechanical, with millions of connections and kilometres of wire, doing only a few additions per second. Boolean logic, named after George Boole, became the basis of digital circuits. Grace Hopper helped develop early compilers and popularised the word "debugging" for removing errors.

**Computational thinking.** This means breaking a problem into smaller parts (decomposition), spotting patterns, ignoring unneeded detail (abstraction), and writing an algorithm: a finite, ordered list of instructions that turns given inputs into the desired output. Computing is used in science, medicine, business, education, banking, telecoms and government services, for example mobile money and university portals in Ethiopia.

<!-- page freshman_nat_computer_programming_c1_s1: From the course slides -->
## Chapter 1: What is Computer Science and Computation

Lecture 0: Hello World

# WHAT ARE COMPUTERS?
Until the 1940s the word “computer” was a job title
computers were people trained to  carry out mathematical operations
they followed a set of precise instructions required to create mathematical tables used for navigation, astronomy, business

# WHAT IS COMPUTER SCIENCE?
“Computer Science is no more about computers than astronomy is about telescopes”

Edsger Dijkstra (1930 - 2002)

# WHAT IS COMPUTER SCIENCE?
Computer Science is the study of computers (??)
This leaves aside the theoretical work in CS, which does not make use of real computers, but of formal models of computers
Actually, the early work in CS took place before the development of the first computer

# WHAT IS COMPUTER SCIENCE?
Computer Science is the study of how to write computer programs (programming) (??)

Programming is a big part of CS.. ..but it is not the most important part.

First computer: 1940s

For example, consider the fact that the first computer was built in 1943….

Ada Lovelace

First computer: 1940s
First computer program: 1843

…but the first computer program was written in 1843, by Ada Lovelace.
Writing a computer program is about using logic to creatively solve a problem...
Not just about the technology that carries out that program.

# COMPUTATION

# COMPUTATION

Computation is a sequence of well-defined operations that lead from an initial starting point to desired final outcome

Notice No “computer” in the definition

# CS
Computer science is the study of computation
investigating problems that can be solved computationally
Using programming languages to describe computations

# CONT …
machines that carry out computations
theoretical limits of computation (what is or is not computable)
computational solutions to problems in math, science, medicine, business, education…

# HISTORY

# COMPUTING MACHINES

 Fixed-program computers
 Stored-program computers

# BABBAGE’S MACHINES

Difference Engine
Analytical Engine
Charles Babbage (1791-1871)

Father of computing

Could be given data to run operations in sequence
Had memory

At the age of 17, Ada met Charles Babbage and became fascinated by his machines
Programming language
The First Programmer

# BOOLEAN

IBM’s Harvard mark I
3million connections
800km of wire
3 additions/subtractions per second

Electro mechanical machine( The Bombe)

# BIRTH OF MODERN COMPUTING

# COMPUTATIONAL THINKING

# WHAT CAN A COMPUTER DO?

# PROGRAMS

A program is a sequence of instructions that specifies how to perform a computation.

# C

Unix, great tool for system programming

# hello, world

# WHERE IS COMPUTING BEING USED?

---

<!-- chapter 2: Programming Languages, Compilers and Execution -->
<!-- page lesson_FreshmanNaturalComputerProgramming_2: Summary -->
**Formal and natural languages.** Natural languages such as Amharic or English are ambiguous, redundant and full of idiom. Formal languages such as Python or mathematics are designed to be exact: every symbol has one meaning. Three ideas describe a formal language. Syntax is the structure: which strings of symbols are well formed, like correct grammar. Static semantics says which well-formed strings actually have meaning, for example `3 / 'abc'` is well formed but meaningless. Semantics is the meaning of a correct statement.

**Machine language and translators.** Computers directly understand only machine language: binary 0s and 1s. Characters are stored as numbers, for example ASCII code 65 is `A`, 97 is `a`, and 48 is `0`; `#FF0000` is a hexadecimal colour code for red. A compiler translates a whole high-level program into machine code before it runs. An interpreter translates and runs the program statement by statement. Low-level languages are close to the machine; high-level languages such as Python are close to human language and hide machine details.

**Python.** Python was created by Guido van Rossum. It is general purpose, high level and interpreted, with a philosophy of readability and few lines of code. Behind the scenes Python first compiles source code to bytecode (saved as `.pyc` files in `__pycache__`), and the Python Virtual Machine executes the bytecode. You can work interactively in the REPL (Read-Evaluate-Print Loop, the `>>>` prompt) for experiments, or write a script file ending in `.py` and run it. Your first program is `print('hello, world')`. C, by contrast, is famous for Unix and systems programming.

**Algorithms, bugs and errors.** An algorithm is a finite list of instructions that, given inputs, produces the desired output and then stops. A bug is an error in a program; debugging is finding and fixing it. A syntax error breaks the language rules and the program will not run. A runtime error (exception) appears while the program is running, such as dividing by zero. A semantic (logic) error lets the program run but do the wrong thing, with no error message. A faulty program may crash, run forever, or finish with a wrong answer. Computers do exactly what they are told, not what the programmer intended.

<!-- page freshman_nat_computer_programming_c2_s1: From the course slides -->
## Chapter 2: Programming Languages, Compilers and Execution

# Beauty and joy of programming
Lecture 02: Programming Languages

# Languages
 Formal languages
 Natural languages

# Programming Constructs
 Syntax
 Static Semantics
 Semantics

# Syntax
A Language defines which strings of characters are symbols and well formed.
English: Cat dog boy
    	      <noun> <noun> <noun>
Math: 3.2  3.2
	      <operand> <operator> <operand>

x
x

# Static Semantics
 Defines which syntactically valid strings have a meaning
English: I are good.
    	      <pronoun> <verb> <adjective>
Math: 3/’abc’
	      <operand> <operator> <operand>

# Semantics
 A language associates a meaning with each syntactically correct symbols with NO static semantic errors. (i.e ambiguity)
English: I cannot praise this student too highly

# Formal Vs Natural
 Ambiguity
 Redundancy
 Literalness

Literalness: full of idioms and metaphor

# Programming Languages
Computers are programmable machines
Programmable?
Instructions can be stored in a file on the hard drive, and then loaded into main memory and executed on demand

# Common things in all programming

Math

# 0		 1

# 0	 0	 0	 0

# 0	 0	 0	 1

# 0	 0	 1	 0

# 0	 0	 1	 1

# 1	 1	 1	 1

# ASCII
| Letter | ASCII Code | Binary | Letter | ASCII Code | Binary |
| --- | --- | --- | --- | --- | --- |
| a | 097 | 01100001 | A | 065 | 01000001 |
| b | 098 | 01100010 | B | 066 | 01000010 |
| c | 099 | 01100011 | C | 067 | 01000011 |
| d | 100 | 01100100 | D | 068 | 01000100 |

American Standard Code for Information Interchange

#FF0000

# Machine Languages
Translators
 Interpreters
 Compilers

	0 & 1

# Programming language types
 Low level
 High level

# Programming language types
 Interpreted
 Compiled

# Algorithms
A finite list of instruction that describes a computation that when executed on a provided set of inputs in order to produce a desired output

# Bugs & Debugging

# Erroneous Program
Might Crash
Might keep running and running and never stops
Might run to completion and produce an answer that might be correct or incorrect

# Types of errors
 Syntax Error
 Runtime Error
 Semantic Error

# Syntax error

Syntax: structure of a program and the rules about that structure

# Runtime Errors (Exceptions)

Error that appears after the program has started running.

# Semantic Error
The program runs perfectly fine but the computer will not show error messages, but will not do the right thing.

# Grace Hopper

# The Best and Worst…
Computers do exactly what they are told and cannot understand what the programmer “intended” to write.

# python

# python
 Guido Van Rossum
 Philosophy
 Code readability
 few lines of code

# Python
 General Purpose
 Interpreted
 High level

# First Python Program

>>> print(‘hello, world’)

---

<!-- chapter 3: Variables, Data Types and Expressions -->
<!-- page lesson_FreshmanNaturalComputerProgramming_3: Summary -->
**Variables.** A variable is a name that refers to a value, like a labelled box in memory: `x = 3` and `message = 'hello'`. Assignment evaluates the right-hand side first, then stores the result in the variable on the left, so `x = x + 1` increases `x` by one. Variables can be reassigned: after `x = 12.2` then `x = 100`, `x` holds 100. Updating uses `x += 1` (increment) and `x -= 1` (decrement). Choose mnemonic names that aid memory, such as `hours`, `rate` and `pay = hours * rate`, not `x1q3z9ocd`.

**Naming rules and reserved words.** A name must start with a letter or underscore, then contain only letters, numbers and underscores: `spam`, `eggs`, `spam23`, `_speed` are good; `23spam`, `#sign`, `var.12` are bad. Names are case sensitive: `spam`, `Spam` and `SPAM` are three different variables. Reserved words (keywords) such as `if`, `else`, `for`, `while`, `def`, `return`, `import`, `class`, `True`, `False`, `None`, `and`, `or`, `not`, `in`, `is`, `try`, `except`, `pass`, `break`, `continue`, `lambda`, `global` cannot be used as variable names. A named constant such as `PI = 3.14` is a variable whose value should not change, written in capitals by convention. A literal is a value written directly, such as `100000` or `'hello'`; unnamed constants in code are sometimes called magic numbers.

**Expressions and operators.** An expression combines values, variables and operators and evaluates to one value. Arithmetic operators: `+` addition, `-` subtraction, `*` multiplication, `/` division (always float in Python 3), `//` floor division, `%` remainder (modulo), `**` power. Examples: `23 % 5` is 3 because 23 = 4×5 + 3; `4 ** 3` is 64; `99 // 100` is 0; `99 / 100.0` is 0.99. The remainder takes the sign of the divisor, so `-17 % 5` is 3 and `17 % -5` is -3. A statement is an instruction the interpreter executes, such as an assignment or a `print` call. Comments start with `#` and are ignored; they explain code to people.

**Operator precedence.** Python evaluates in this order: parentheses first, then powers, then multiplication, division, floor division and remainder (left to right), then addition and subtraction (left to right). Example: `1 + 2 ** 3 / 4 * 5` becomes `1 + 8 / 4 * 5`, then `1 + 2 * 5`, then 11. Use parentheses and break long expressions into steps so code stays clear.

**Data types.** A type classifies data and tells the interpreter how to use it. `int` holds whole numbers (-14, 0, 100), `float` holds numbers with fractional parts (98.6, 14.0, 0.0), `str` holds a sequence of characters (`'hello'`, `'1 + 3'` is still a string), `bool` holds `True` or `False`, and `complex` holds numbers like `3 + 4j`. Python is dynamically typed: a variable's type can change when it is reassigned, and `type(x)` reports the current type. The `+` operator adds numbers but concatenates strings: `'hello ' + 'there'` is `'hello there'`, while `'hello' + 1` raises a TypeError. Mixing int and float gives a float: the int is converted first, so `1 + 2 * 3 // 4.0 - 5` is -3.0.

**Type conversion.** Built-in functions convert types: `float(42)` is 42.0, `int(3.9)` is 3 (it truncates toward zero), `int('123')` is 123 so `int('123') + 1` is 124, and `str(42)` is `'42'`. Converting a non-numeric string such as `int('abc')` raises a ValueError. Input from the keyboard with `input()` always returns a string, so convert it with `int()` or `float()` before arithmetic.

<!-- page freshman_nat_computer_programming_c3_s0: From the course slides -->
# Variables & Types

# Variables
 A variable is a name that refers to a value which is used to refer to the value later

	x = 3
	message = ‘hello’

# Variables
More formally a variable is a named place in the memory where a programmer can store data and later retrieve the data using the variable “name”
Programmers get to choose the names of the variables

# Variables
You can change the contents of a variable in a later statement
x = 12.2
y = 14

12.2
100

x
14
x = 100
y

# Python Variable Name Rules
Must start with a letter or underscore _
Must consist of letters and numbers and underscores
Case Sensitive
Good:    spam    eggs   spam23    _speed
Bad:       23spam     #sign  var.12
Different:    spam   Spam   SPAM

# Reserved Words
You can not use reserved words as variable names / identifiers
and   del   for   is   raise
assert   elif   from   lambda   return
break   else   global   not   try
class   except   if   or   while
continue   exec   import   pass   yield
def   ﬁnally   in   print

Like a dog .... food ... food ...

# Named Constants
They are similar to variables: a memory location that’s been given a name.
Unlike variables their contents shouldn’t change.

	>>> PI = 3.14

# Literals
Literal/unnamed constant/magic number: not given a name, the value that you see is literally the value that you have.

>>> afterTax = 100000 – (100000 * 0.2)

# Expressions
An expression is a combination of values, variables, and operators.

17
x
x +17

# Sentences or Lines
x = 2

x = x + 2

print(x)
Assignment Statement

Assignment with expression

Print statement

# Assignment statement
An assignment statement assigns a value to a variable

	x = 5

	x=x+1

5
x
6
x

# Basic Form

<variable> = <expr>

# Assignment Statements
We assign a value to a variable using the assignment statement (=)
An assignment statement consists of an expression on the right hand side and  a variable to store the result

x = 3.9   *   x   *   (  1   -   x  )

0.6
x
A variable is a memory location used to store a value (0.6).

0.6
0.6
x = 3.9   *   x   *   (  1   -   x  )

0.4

Right side is an expression.  Once expression is evaluated, the result is placed in (assigned to)  x.
0.93

A variable is a memory location used to store a value.  The value stored in a variable can be updated by replacing the old value (0.6) with a new value (0.93).

0.6    0.93

x

x = 3.9   *   x   *   (  1   -   x  )

Right side is an expression.  Once expression is evaluated, the result is placed in (assigned to)  x.
0.93

# Numeric Expressions
| Operator | Operation |
| --- | --- |
| + | Addition |
| - | Subtraction |
| \* | Multiplication |
| / | Division |
| \*\* | Power |
| % | Remainder |
Because of the lack of mathematical symbols on computer keyboards - we use “computer-speak” to express the classic math operations
Asterisk is multiplication
Exponentiation (raise to a power) looks different from in math.

# Numeric Expressions
| Operator | Operation |
| --- | --- |
| + | Addition |
| - | Subtraction |
| \* | Multiplication |
| / | Division |
| \*\* | Power |
| % | Remainder |
>>> xx = 2
>>> xx = xx + 2
>>> print xx
4
>>> yy = 440 * 12
>>> print(yy)
5280
>>> zz = yy / 1000
>>> print(zz)
5
>>> jj = 23
>>> kk = jj % 5
>>> print(kk)
3
>>>print(4 ** 3)
64
4 R 3

5
23
20

3

# Order of Evaluation
When we string operators together - Python must know which one to do first
This is called “operator precedence”
Which operator “takes precedence” over the others
x = 1 + 2 * 3 - 4 / 5 ** 6

# Operator Precedence Rules
Highest precedence rule to lowest precedence rule
Parenthesis are always respected
Exponentiation (raise to a power)
Multiplication, Division, and Remainder
Addition and Subtraction
Left to right
Parenthesis
Power
Multiplication
Addition
Left to Right

1 + 2 ** 3 / 4 * 5
>>> x = 1 + 2 ** 3 / 4 * 5
>>> print(x)
11
>>>

1 + 8 / 4 * 5

1 + 2 * 5

Parenthesis
Power
Multiplication
Addition
Left to Right

1 + 10

11

1 + 2 ** 3 / 4 * 5
>>> x = 1 + 2 ** 3 / 4 * 5
>>> print(x)
11
>>>

1 + 8 / 4 * 5

Note 8/4 goes before 4*5 because of the left-right rule.

1 + 2 * 5

1 + 10
Parenthesis
Power
Multiplication
Addition
Left to Right

11

# Operator Precedence
When writing code - use parenthesis
When writing code - keep mathematical expressions simple enough that they are easy to understand
Break long series of mathematical operations up to make them more clear

Parenthesis
Power
Multiplication
Addition
Left to Right

# What does “Type” Mean?
In CS and programming, a data type(simply type) is a classification of data which tells the compiler or interpreter how the programmer intends to use the data.

# Numeric Types
Whole numbers are represented using the integer (int for short) data type.

Numbers that can have fractional parts are represented as floating point (or float) values.

# Other Numeric Types
 Complex numbers
 Long integers
 Doubles

# String
String is a sequence of characters.

‘hello’
‘a’
‘1’
‘1 + 3’
“’”

# Boolean (bool)

True (1)
 False (0)

# Types in Python
In Python variables, literals, and constants have a “type”
Python knows the difference between an integer number and a string
For example “+” means “addition” if something is a number and “concatenate” if something is a string
>>> ddd = 1 + 4
>>> print(ddd)
5
>>> eee = 'hello ' + 'there'
>>> print(eee)
hello there

# Several Types of Numbers
Numbers have two main types
Integers are whole numbers: -14, -2, 0, 1, 100, 401233
Floating Point Numbers have decimal parts:  -2.5 , 0.0, 98.6, 14.0
There are other number types - they are variations on float and integer
>>> xx = 1
>>> type (xx)
<type 'int'>
>>> temp = 98.6
>>> type(temp)
<type 'float'>

# Mixing Integer and Floating
>>> print(99 // 100)
0
>>> print(99 / 100.0)
0.99
>>> print(99.0 // 100)
0.0
>>> print(1 + 2 * 3 // 4.0 - 5)
-3.0
>>>
When you perform an operation where one operand is an integer and the other operand is a floating point the result is a floating point
The integer is converted to a floating point before the operation

# Type Matters
>>> eee = 'hello ' + 'there'
>>> eee = eee + 1
Traceback (most recent call last):
  File "<stdin>", line 1, in <module>
TypeError: cannot concatenate 'str' and 'int' objects

>>> type(eee)
<type 'str'>
>>> type('hello')
<type 'str'>
Python knows what “type” everything is
Some operations are prohibited
You cannot “add 1” to a string
We can ask Python what type something is by using the type() function.

# Type Conversions
>>> print(float(99 // 100))
0.99
>>> i = 42
>>> type(i)
<type 'int'>
>>> f = float(i)
>>> print(f)
42.0
When you put an integer and floating point in an expression the integer is implicitly converted to a float
You can control this with the built in functions int() and float()
X

# String Conversions
>>> sval = '123'
>>> type(sval)
<type 'str'>
>>> print(sval + 1)
Traceback (most recent call last):
  File "<stdin>", line 1, in <module>
TypeError: cannot concatenate 'str' and 'int'
>>> ival = int(sval)
>>> type(ival)
<type 'int'>
>>> print(ival + 1)
124
You can also use int() and float() to convert between strings and integers
You will get an error if the string does not contain numeric characters

# Mnemonic Variable Names
Since we programmers are given a choice in how we choose our variable names, there is a bit of “best practice”
We name variables to help us remember what we intend to store in them (“mnemonic” = “memory aid”)

x1q3z9ocd = 35.0
x1q3z9afd = 12.50
x1q3p9afd = x1q3z9ocd * x1q3z9afd
print x1q3p9afd
a = 35.0
b = 12.50
c = a * b
print c
hours = 35.0
rate = 12.50
pay = hours * rate
print pay
What is this code doing?

---

<!-- chapter 4: Boolean Expressions, Logic and Functions -->
<!-- page lesson_FreshmanNaturalComputerProgramming_4: Summary -->
**Boolean expressions.** A Boolean expression evaluates to `True` or `False`. Comparison operators: `==` equal, `!=` not equal, `<`, `>`, `<=`, `>=`. Examples: `2 < 3` is True, `3 == 5 - 3` is False, `3 <= 4` is True, `3 >= 4` is False, `4 % 2 == 0` is True. Do not confuse `=` (assignment) with `==` (comparison). Strings compare lexicographically by character codes: `'a' < 'b'` is True, but `'a' < 'A'` is False because `ord('a')` is 97 and `ord('A')` is 65. Also `1 == True` is True but `12 == True` is False.

**Logical operators.** `and`, `or` and `not` combine Boolean expressions: `2 < 3 and 4 > 5` is False; `2 < 3 and True` is True. Precedence is `not` first, then `and`, then `or`, so `a and b or c` means `(a and b) or c`. Truth tables list every combination: `and` is True only when both sides are True; `or` is False only when both sides are False; `not` flips the value. De Morgan's laws: `not (a and b)` equals `(not a) or (not b)`, and `not (a or b)` equals `(not a) and (not b)`. A common error is writing `value > 0 or value <= 10` when `and` is meant for a range check; `value < 0 and value > 10` can never be True.

**Functions.** A function is a named sequence of statements that performs a computation: it takes in data, processes it, and may return a result. Built-in functions come with Python, such as `print()`, `type()`, `int()`, `float()`, `abs(-2)` which is 2, `max(7, 8, 12)` which is 12, `min()`, `len()` and `input()`. User-defined functions are written with `def name(parameters):` followed by an indented body. An argument is the value passed in a call; a parameter is the variable in the definition that receives it. Defining a function does not run it; calling it, for example `hello_twice()`, runs the body. This store-and-reuse pattern lets you call a function many times. `square(3)` can print 9, but `square()` with a missing argument raises a TypeError.

**Modules.** A module is a file containing related functions. `import math` brings in the math module, then `math.sqrt(20)`, `math.exp()`, `math.log()` and `math.cos()` are available; note `math.cos` expects radians. `from math import sqrt` lets you call `sqrt(25)` directly, while `from math import *` imports everything and can cause name clashes. `import turtle as t` gives the module a short alias, and `bob = t.Turtle()` creates a turtle object for drawing.

<!-- page freshman_nat_computer_programming_c4_s1: From the course slides -->
## Chapter 4: Boolean Expressions, Logic and Functions

# Boolean Expressions

# <class 'bool'>
True
 False

# Boolean Algebra

# Boolean Expressions
Boolean expressions are expressions that evaluate to one of two Boolean values: True or False.

# Boolean Expressions
Some languages use 0 or 1
Others have a data type
Python has literals True and False

# Boolean Expressions
>>> 2 < 3
True
>>> 3 < 2
False
>>> 5 - 1 > 2 + 1
True

# Boolean Expressions
>>> 3 == 3
True
>>> 3 + 5 == 4 + 4
True
>>> 3 == 5 - 3
False

# Boolean Expressions
>>> 3 <= 4
True
>>> 3 >= 4
False
>>> 3 != 4
True

# Comparison operators

# Logical Operators
Boolean expressions can be combined together using Boolean operators and, or, and not to form larger Boolean expressions.

# Boolean Expressions
>>> 2 < 3 and 4 > 5
False
>>> 2 < 3 and True
True

# Operator Precedence
a and b or c

(a and b) or c
not
a and (b or c)

# Functions

# Function
Function is a named sequence of statements that performs a computation.

# Functions
Functions are “self contained” modules of code that accomplish a specific task.

# Functions

“take in” data  process it  return result

  sqrt ()
4
(an integer)
2

# Function components
 Name of the function
 The sequence of statements that perform a computation

# Abstraction

# Function types
There are two kinds of functions in Python.
Built-in functions that are provided as part of Python type(), float(), int() ...
User-defined functions that we define ourselves and then use

# Built-in Functions
2
abs(-2)

max(7,8,12)
12

Reserved words

# “Calling” functions
Argument

>>> type(32)

Argument

# Arguments
An argument is a value we pass into the function as its input when we call the function
We use arguments so we can direct the function to do different kinds of work when we call it at different times
We put the arguments in parenthesis after the name of the function

# Modules

A file that contains a collection of related functions

# Import
Includes predefined functions in workspace
>>> import math
>>> math.sqrt(20)

A file that contains a collection of related functions

# Math module
>>> math.exp(math.log(10))
>>> math.cos(60)

# Definitions and Uses
Once we have defined a function, we can call (or invoke) it as many times as we like
This is the store and reuse pattern

# Function Definition(Python)

def function_name (parameters):
	statements

A parameter is a variable which we use in the function definition that is a “handle”
Parameter: 0 or more

# Say hello twice
def hello_twice():
	print(‘hello’)
	print(‘hello’)

>>> hello_twice()

def print_chorus():
 print(“Girls hit your hallelujah …Woo!.”)
	print(“Girls hit your hallelujah …Woo!.”)
 print(“Cause uptown funk gon’ give it to you”)

>>> print(‘Break it down’)
>>> print_chorus()
>>> print_chorus()

# Square function
def square(num):
	print(num*num)

>>> square()
>>> square(3)

---

<!-- chapter 5: Control Flow and Conditional Execution -->
<!-- page lesson_FreshmanNaturalComputerProgramming_5: Summary -->
**Flow of execution.** Normally statements run one after another (a straight-line program). A function call is a detour: flow jumps into the function, runs its statements, then returns to where it left off. Flowcharts plan programs before coding: an oval for start/end, a rectangle for a process, a parallelogram for input/output, a diamond for a decision, and a connector when the chart continues elsewhere.

**Conditionals.** A conditional checks a test and chooses a block of code. Python uses indentation to mark blocks, where many languages use braces. The simple form is `if condition:` with an indented block. Alternative execution adds `else:` for the False path, for example printing even or odd depending on `x % 2 == 0`. Chained conditionals use `if` / `elif` / `else` to test several cases in order; only the first true branch runs. A grade program is chained: score at least 85 is A, at least 70 is B, at least 50 is C, at least 40 is D, otherwise F. Nested conditionals put one `if` inside another, for example first checking `x > 0` and inside checking `x % 2 == 0` for a positive even number.

**Guarding and truthiness.** Check dangerous conditions before acting: only divide when `divisor != 0`, otherwise the program crashes with ZeroDivisionError. Non-zero numbers count as true in a test, so `if 1:` runs its block and `if 0:` does not; empty strings, empty lists and `None` are false. Floating-point values are approximations, so comparing computed floats with `==` can fail; compare with a small tolerance instead.

<!-- page freshman_nat_computer_programming_c5_s1: From the course slides -->
## Chapter 5: Control Flow and Conditional Execution

# Conditionals

# Variables: Scratch

# Review
def print_twice(param):
	print(param)
	print(param)

# Review
>>> print_twice(1)
>>> print_twice(‘test’)
>>> print_twice(math.pi)
>>> print_twice(‘test ’ * 4)

# Flow of Execution
Function definitions do not alter the flow of execution of the program, but statements inside the function are not executed until the function is called.

# Review: Flow of Execution
Function calls are like a detour in the flow of execution.

instead of going to the next statement, the flow jumps to the first line of the called function, executes all the statements there, and then comes back to pick up where it left off.

# Flowcharts

|  | The start or end of the program. There may be more than one way to complete the algorithm and there may be more than one end box. |
| --- | --- |
|  | A process, that is doing something for example calculating something. |
|  | An input or output, for example: Input num1 |
|  | A decision, YES or NO, or a choice of paths, for example: Is it a weekday? |
|  | When a flowchart will not fit onto a single page we use this shape to show how the sections of the flowchart connect together. |

Flowcharts are used to plan programs before they are created.

# Branching programs

# Review: Boolean Expressions
A Boolean expression is an expression that evaluates to produce a result which is a Boolean value.

# Review: Boolean Expressions
>>> 4%2 == 0
>>> 12 and True
True
True

# Review: Boolean Expressions
>>> 1 == True
>>> 12 == True
True
False

# Truth tables

# ‘till now…
Straight line programs: executed one statement after another in order in which they appear and stop when they are out of statements

# Conditionals

# Branching programs

The simplest branching statement is a conditional

# Conditional Execution
Writing programs, we almost always need the ability to check conditions and change the behavior of the program accordingly.

# Conditional statements
Three parts
 A test: an expression that evaluates to True/False
 A block of code that is executed to True
 [Optional] block of code that is executed if the test evaluates to False

Code
Test
True
Block
False
Block
Code

# Simple conditional statement

if(<conditional statements>):
	<block of code>

# Tea brewing algorithm
Wait 5min
if (					):
	turn off the stove
tea boils

# Indentation
 Python uses indentation to delineate blocks of code
 Most other programming languages use {}

# example
Start
Input number
Divisible by two Pseudocode
Accept integer input from user

If input divisible by two:
	output ‘YES’

Is Divisible?
False
True
output ‘YES’
End

# Example
>>> dividend, divisor = eval(input(‘Enter number: ’))
>>> print(dividend/divisor)

What problem do you anticipate?

# Example

>>> dividend, divisor = eval(input(‘Enter number: ’))
>>> if (divisor != 0):
		print(dividend/divisor)

# Cases

if(1):
	print(‘one’)

if(0):
	print(‘zero’)

# Alternative Executions
if(<conditional statements>):
	<if block>
else:
	<else block>

# Odd–Even program
Input: x

if (x is divisible by 2):
	print(‘x is even’)
else:
	print(‘x is odd’)

# Chained conditionals
if(<conditional statements>):
	<if block>
elif(<conditional statements>):
	<elif block>
else:
	<else block>

Divisible by 2,3,6

# Nested Conditionals
if(<conditional statements>):
	if(<conditional statements>):
		<if block>
	else:
		<else block>
else:
	<else block>

Combination of moves in games

# Nested Conditionals

if 0 < x:
	if x % 2 == 0:
		print(‘x is positive even number’)

# Common Errors

# Common Errors
if((Value > 0) or (Value <= 10)):
	print(Value)

if((Value > 0) and (Value <= 10)):
	print(Value)

# Common Errors

if((Value < 0) and (Value > 10)):
	print(Value)

<!-- chapter 6: Iteration, While Loops and Repetition -->
<!-- page lesson_FreshmanNaturalComputerProgramming_6: Summary -->
**Why loops.** Computers repeat identical or similar tasks quickly and without tiring. A repetition structure executes statements again and again. A generic loop tests a condition: if True, run the body once, then test again; if False, stop. The two loop types are `while` and `for`.

**The while loop.** `while condition:` is a pretest loop: it checks before each iteration, so the body may run zero times. To print 1 to 10, start a counter, print it, and increase it inside the loop. An accumulator loop adds numbers, for example summing 1 to 100 into a total that starts at 0. Updating variables with `x = x + 1`, `x += 1` and `x -= 1` drives most loops. Defensive programming means designing code to keep working under unexpected input, for example validating input and checking argument types with `assert`.

**break, continue, pass.** `break` exits the current loop immediately, useful when you only learn halfway through the body that it is time to stop. `continue` skips the rest of the current iteration and moves to the next test. `pass` does nothing; it fills a body that must not be empty, such as an `if` branch you plan to write later. An infinite loop never ends, for example `while True: print('hi')`, or `x = 10` with `while x > 0: x += 1` where the counter moves away from the exit. An off-by-one error loops one time too many or too few, often from using `<=` instead of `<` or forgetting that counting starts at 0.

<!-- page freshman_nat_computer_programming_c6_s1: From the course slides -->
## Chapter 6: Iteration, While Loops and Repetition

# Conditionals

# Review: Branching programs

The simplest branching statement is a conditional

# Review: Conditional Execution
Writing programs, we almost always need the ability to check conditions and change the behavior of the program accordingly.

Code
Test
True
Block
False
Block
Code

# Grade
Score >=85 			==> A
Score >=70 but <85 	==> B
Score >=50 but <70 	==> C
Score >=40 but <50 	==> D
Score < 40 				==> F

# Defensive Programming
Defensive programming is a form of defensive design intended to ensure the continuing function of a piece of software under unforeseen circumstances.

# Input

>>> name = input(‘Enter your name: ’)

# function
Check the validity of passed arguments

def add(a,b):
	print(a+b)

# assert
def add(a,b):
	# check if a is int/float
	# check if b is int/float
	print(a+b)

# Updating variables
>>> x = 5
# increment by one
>>> x = x + 1
# decrement by one
>>> x = x - 1
>>> x += 1
>>> x += 1

# Case study: Average of three numbers
 Average of 5
 Average of 20
 Average of 1000
 Average of unknown number

# CASE Study: Find factors of a given number
 Given the number is 2
 Given the number is 10
 Given the number is 124,989    …

# Iteration

#
Computers/ Robots/ Computing machines are often used to automate repetitive tasks.

Repeating identical or similar
tasks without making errors is something that computers do well and people do
poorly.

# Repetition Structures
The  repetition structure causes a statement or set of statements to execute repeatedly.

# Iteration
A generic iteration mechanism begins with a test.
If the test evaluates to True, program executes the body once and then goes back to reevaluate the test.
CHECK

Statements

# loops
 A loop repeats a sequence of statements
 Two types
 while loop
 for loop

# The while loop
The while Loop is a Pretest Loop, which means it tests its condition before performing an iteration.

# The while loop

while(condition):
	<statements>

# The while loop
More formally, here is the flow of execution for a while statement:
Evaluate the condition, yielding True or False.
If the condition is false, exit the while statement and continue execution at the next statement.
If the condition is true, execute the body

# Example 1

Print numbers from 1 to 10

# Example 2: Accumulator Loop

Add numbers from 1 to 100

# break statement
Sometimes you don’t know it’s time to end a loop until you get half way through the body.

Roomba

# break statement

When break statement is executed, the current loop iteration is stopped and the loop is exited.

# continue statement
When continue statement is executed, the current loop iteration is skipped and the loop execution resumes with the next iteration of the current, innermost loop statement.

# pass statement
In Python, every def statement, if statement, or loop statement must have a body (i.e., a nonempty indented code block).

# pass statement
if n % 2 == 0:
	pass
else:
	print(n)

# Infinite loops

while(True):
	print(‘hi’)

# Infinite loops

x = 1
while(x > 0):
	x += 1

# Common pitfalls

# Unintentional infinite loop
x = 10
while(x > 0):
	x += 1

# Off-by-one error(OB1)
A logic error that occurs in programming when an iterative loop iterates one time too many or too few.

# OB1
Arises when programmer makes mistakes such as
 Fails to take account that a sequence starts at zero rather than one
 Using “less than or equal to” in place of “less than” …

---

<!-- chapter 7: For Loops, Ranges and Advanced Functions -->
<!-- page lesson_FreshmanNaturalComputerProgramming_7: Summary -->
**The for loop and range.** `for variable in range(n):` repeats the body with the loop variable taking each value in turn. `range(5)` gives 0, 1, 2, 3, 4 (0 through n-1). `range(1, 6)` gives 1 to 5 (low through high-1). `range(2, 10, 2)` gives 2, 4, 6, 8 with a step of 2, and a negative step counts down. The accumulator pattern `total = 0`, then `for n in range(1, 6): total += n`, then `print(total)` gives 15. A sentinel loop processes data until a special sentinel value signals the end. Nested loops put a loop inside a loop; the inner loop finishes fully for each outer step, so 3 outer by 4 inner runs the inner body 12 times. In `for letter in 'Python':` with `break` at `'h'`, it prints P, y, t; with `continue` it prints P, y, t, o, n.

**Fruitful and void functions.** Functions break code into independent, reusable, separately debuggable parts (decomposition) and hide details behind a name (abstraction). A void function does something, such as printing a greeting, but returns no value; assigning its result gives the special value `None`, of type NoneType. A fruitful function returns a value with `return`, for example a `maximum(x, y)` that returns the larger number. Print shows a value to the user; return hands a value back to the caller for further use. Code after a `return` in the same block never runs and is called dead code.

**Scope.** A local variable exists only inside its function; a global variable is accessible everywhere. If a function assigns `name = 'Mary Poppins'` locally, the global `name` outside is unchanged. In the classic example a global `num = 6` stays 6 while a local `num` inside a function becomes 18. Best practice is to avoid globals and pass values through parameters and return values.

**Parameters and arguments.** Positional arguments bind in order: first argument to first parameter. Keyword arguments bind by name, so order can change. Optional (default) parameters have a preset value: `def func_name(par1, par2=5): return par1 + par2` gives `func_name(4, 9)` as 13 and `func_name(3)` as 8. A Boolean function returns True or False and hides a complicated test, for example `def is_divisible_by_2(num): return num % 2 == 0`. Preconditions are what must be true before a function runs; postconditions describe its effect afterwards. Common function problems are indentation errors and mismatched parameter names or counts.

<!-- page freshman_nat_computer_programming_c7_s1: From the course slides -->
## Chapter 7: For Loops, Ranges and Advanced Functions

# Review
Computing machines are often used to automate repetitive tasks.

Repeating identical or similar
tasks without making errors is something that computers do well and people do
poorly.

# Review: loops
 A loop repeats a sequence of statements
 Two types
 while loop
 for loop

# Sentinel Loops
A sentinel loop continues to process data until reaching a special value that signals the end.
This special value is called the sentinel.
4

# from … import …
>>> from math import sqrt

>>> from math import *

>>> sqrt(25)
Difference? 	Problem?

n = 0

n > 0 ?
What does this loop do?

Yes

n = 0
while (n > 0):
    print(‘Hi’)
print('Dry off!‘)
No
print(‘Hi’)

print('Dry off!‘)

# range
>>> range(1)
>>> range(25)
>>> range(2,10,2)

# The for Loop

for <variable> in range(<number of times>):
	<statement-1>
   <statement-2>
   …
   <statement-n>

loop body

# Using the Loop Variable
The loop variable picks up the next value in a sequence on each pass through the loop
The expression range(n) generates a sequence of ints from 0 through n – 1

>>> for x in range(5):
		print(x)

# Counting from x through n
The expression range(low, high) generates a sequence of ints from low through high – 1

for x in range(1, 6):
	print(x)

# Accumulator Loop: Summation
Compute and print the sum of the numbers between 1 and 5, inclusive

total = 0
for n in range(1, 6):
   total = total + n
print(total)

total += n

# Nested loops

for <variable1> in range(<number of times>):
	for <variable2> in range(<number of times>):
		<statement-1>
   		<statement…>

# Nested loops

while (<Condition>):
	while (<Condition>):
		<statement-1>
   	<statement…>

# Break & continue
for letter in 'Python':        	if letter == 'h':    		break   	print(letter)

for letter in 'Python':
 	if letter == 'h':      		continue 	print(letter)

# Yet another import Statement

>>> import turtle as t

>>> bob = t.Turtle()

# Fruitful functions

# Functions
The importance of functions:
Break your code into separate, independent parts that will work together to solve the ultimate problem (DECOMPOSITION).
Hide the details of your computation as long as you know what it produces (ABSTRACTION)

# Cont…
The advantages of functions:
Break your code into simpler independent modules
These modules can be reused as many times as you like
And they need to be debugged only once
Keep your code more organized and easier to understand

# Function python
Defining functions:

# Void Functions
In several programming languages derived from C and Algol68, is the type for the result of a function that returns normally, but does not provide a result value to its caller.

# Void Functions

def greeting(name):
	print(‘hi ’,name)

greeting(‘Haven’)
greeting(‘Robel’)

def maximum(x,y):
	if(x > y):
		print(x)
	else:
		print(y)
maximum(2,4)

# <type ‘Nonetype’>
Void functions might display something on the screen or have some other effect, but they don’t have a return value.

If you try to assign the result to a variable, you get a special value called None.

# Fruitful functions

A function that returns a value to the caller

# Return vs print

def greeting(name):
	print(‘hi ’,name)

greeting(‘Haven’)
greeting(‘Robel’)

def maximum(x,y):
	if(x > y):
		return x
	else:
		return y
maximum(2,4)

# Dead code
When a return statement executes, the function terminates without executing any subsequent statements.
Code that appears after a return statement, or any other place the flow of execution can never reach, is called dead code.

# scope
A variable can have something called a ‘scope’.  This refers to its accessibility.

# Scope
A variable can be declared in one of two ways…
When it is accessible from all parts of a program
(ie. Anywhere!)

A GLOBAL Variable.
When it is accessible ONLY within a function/procedure.

A LOCAL Variable.

# Example programs

name = ‘Mary’
print(name)

def Greeting():
    name = 'Mary Poppins‘
    print(name)

print(name)

# Global Variables
name = 'Mary Poppins‘

def Greeting():
	print(name)

Greeting()

# Global vs Local
num = 6

def multi():
	num = 6
	num = num * 3
	print(‘local variable: ’, num)

multi()
print(‘Global: ’, num)

Local: ?
Global: ?
18
6

# Best programming practices

Avoid use of global variables in favour of local variables.

# Optional(Default) Parameters
def print_name(fname, lname, reverse):
	if(reverse):
		print(lname, ‘, ’, fname)
	else:
		print(fname, lname)

# Function calling: positional
The most common method, which is the only one we have used thus far, is called positional—the first parameter is bound to the first actual argument, the second to the second

# Function calling: keyword arguments
Python also supports keyword arguments, in which formals are bound to actuals using the name of the formal parameter

# Boolean Functions
Functions that return Boolean values
Convenient for hiding complicated tests

# Boolean functions
def is_divisible_by_2(num):
	if(num % 2 == 0)
		return True
	else:
		return False

# Boolean functions
def is_divisible_by_2(num):
	if(num % 2 == 0)
		return True
	return False

# Debugging in Functions
 Preconditions
 Postconditions

Postcondition: effect of the function/side effects

# Common Problems
 Indentation issues
 Parameter naming and passing

---

<!-- chapter 8: Recursion and String Manipulation -->
<!-- page lesson_FreshmanNaturalComputerProgramming_8: Summary -->
**Recursion.** Recursion solves a problem by solving smaller versions of the same problem, like a proof by induction. A recursive function calls itself and needs two parts: a base case that stops the calls, and a recursive call on a smaller input. Factorial: `n! = n * (n-1)!` with `0! = 1`, so 5! is 120. Fibonacci numbers 0, 1, 1, 2, 3, 5, 8, 13 follow `f(n) = f(n-1) + f(n-2)`; some slides start the sequence at 1, 1 instead, so always check the base cases given. Missing or unreachable base cases cause infinite recursion, which ends in a RecursionError. A function can also accept an unknown number of parameters with `*params`, collecting them into a tuple: `add(1, 2, 4)` can sum to 7.

**Strings.** A string is a sequence of characters in quotes, `'Hello'` or `"Hello"`. For strings `+` concatenates and `*` repeats: `'ab' * 3` is `'ababab'`. A string of digits such as `'123'` is still a string until converted. Traversal means visiting each character in turn, elegantly with `for letter in 'banana': print(letter)`, or with a while loop and a counter while `ctr < len(fruit)`.

**Indexing, length and slicing.** Indexing with square brackets gets one character; indexes start at 0, so for `fruit = 'banana'`, `fruit[0]` is `'b'`, `fruit[1]` is `'a'`, and `fruit[-1]` is the last character `'a'`. `len('banana')` is 6. Slicing with a colon takes a continuous part: for `s = 'Monty Python'`, `s[0:2]` is `'Mo'`, `s[:2]` is `'Mo'`, `s[8:]` is `'thon'` and `s[:]` is the whole string. The end index is not included. Asking for `zot[5]` when `zot = 'abc'`, or `zot[len(zot)]`, raises IndexError: string index out of range. The last valid index is always `len(s) - 1`.

<!-- page freshman_nat_computer_programming_c8_s1: From the course slides -->
## Chapter 8: Recursion and String Manipulation

# FUNCTIONS

# OPTIONAL PARAMETERS
def func_name(par1, par2 = 5):
	return par1 + par2

>>> func_name(4,9)
>>> func_name(3)

# REVIEW: FUNCTION CALLING:

Positional
Keyword arguments

# REVIEW: BOOLEAN FUNCTIONS
Functions that return Boolean values

def is_divisible_by_2(num):
	return (num % 2 == 0)

# REVIEW: DEBUGGING IN FUNCTIONS
 Preconditions
 Postconditions

Postcondition: effect of the function/side effects

# UNKNOWN NUMBER OF PARAMETERS
def add(*params):
	total = 0
	for i in params:
		total += I
	return total

>>> add(1,2,4)
>>> add(1,2,3,5,4,3)

# RECURSION
A technique that solves problem by solving smaller versions of the same problem!

Induction proof

#

# RECURSION
When you turn this into a program, you end up with functions that call themselves (i.e., recursive functions)

Induction proof

# FACTORIAL

n! = n*(n-1)!

f(n) = n * f(n-1)

# FACTORIAL

# RECURSION PARTS
Base case
Recursive Call

# FIBONACCI SEQUENCE

0, 1, 1, 2, 3, 5, 8, 13…

# FIBONACCI SEQUENCE

f(n) = f(n-1) + f(n-2)
	  where f(0) = 1
  f(1) = 1

# INFINITE RECURSION

# STRINGS

# STRING DATA-TYPE
A string is a sequence of characters
A string literal uses quotes  'Hello' or “Hello”
For strings, + means “concatenate”
When a string contains numbers, it is still a string

# TRAVERSING
Computations on string start at the beginning, select each character in turn, do something to it, and continue until the end. This pattern of processing is called a traversal.

Elegant way

# TRAVERSAL: FOR LOOP
for letter in 'banana' :
    print(letter)
b
a
n
a
n
a
The iteration variable “iterates” though the string and the block (body) of code is executed once for each value in the sequence

# LOOKING INSIDE STRINGS

We can get at any single character in a string using an index specified in square brackets

>>> fruit = 'banana‘
>>> print(fruit[1])
b
a
n
a
n
a
0
1
2
3
4
5

# INDEXING OPERATOR
The expression in brackets is called an index

The index value must be an integer and starts at zero

>>> fruit = 'banana'
>>> letter = fruit[1]
>>> print(letter)
a
>>> n = 3
>>> w = fruit[n - 1]

# INDEXING OPERATOR
b
a
n
a
n
a
0
1
2
3
4
5
>>> print(fruit[-1])

# LENGTH OF A STRING
The len function, when applied to a string, returns the number of characters in a string

>>> fruit = "banana"
>>> len(fruit)
6

# TRAVERSAL: WHILE LOOP
fruit = ‘banana’

ctr = 0
while (				 ):	print(		    ):
	ctr+=1
ctr < len(fruit)
fruit[ctr]

# SLICING STRINGS
A substring of a string is obtained by taking a slice.
Need to get continuous section of a string using a colon operator.

>>> s = 'Monty Python'
>>> print(s[0:2])
Mo

M
o
n
t
y

P
y
t
h
o
n
0
1
2
3
4
5
6
7
8
9
10
11
print(s[:2])

If we leave off the first number or the last number of the slice, it is assumed to be the beginning or end of the string respectively

# SLICING

>>> print s[8:]
thon
>>> print s[:]
Monty Python

M
o
n
t
y

P
y
t
h
o
n
0
1
2
3
4
5
6
7
8
9
10
11

# A CHARACTER TOO FAR
>>> zot = 'abc'
>>> print(zot[5])

Traceback (most recent call last):
File "<stdin>", line 1, in <module> IndexError: string index out of range

# A CHARACTER TOO FAR
>>> zot = 'abc'
>>> print(zot[len(zot)])

Traceback (most recent call last):
File "<stdin>", line 1, in <module> IndexError: string index out of range

---

<!-- chapter 9: Data Structures: Lists and Sequences -->
<!-- page lesson_FreshmanNaturalComputerProgramming_9: Summary -->
**String methods and searching.** A method is like a function but called on an object with dot syntax. `'Test'.lower()` gives `'test'` and does not change the original string. `word.find('s')` returns the index of the first occurrence, or -1 if absent; it can take start and end positions, as in `word.find('es', 3)`. Counting occurrences and finding the first occurrence are classic loop patterns. The `in` operator tests membership: `'n' in 'banana'` is True and `'seed' in 'banana'` is False. Shared letters between two words can be found by looping over one word and testing `in` the other.

**Data structures and lists.** A data structure is a particular way of organising data so it can be used efficiently. A list is a collection that holds many values in one variable: `marks = [12, 15, 9, 12, 20, 19]`. List constants use square brackets with comma-separated elements; an element can be any object, even another list, as in `[1, [5, 6], 7]`, and `[]` is the empty list. Traversal visits each element: `for i in [5, 4, 3, 2, 1]: print(i)` then prints Blastoff. `len()` returns the number of elements. You can loop over values directly or over indexes with `for i in range(len(car_makers)):` and use `car_makers[i]`.

**List operations and mutability.** Lists support `+` for concatenation (`[1, 2, 3] + [4, 5, 6]` is `[1, 2, 3, 4, 5, 6]`), `*` for repetition (`[0] * 4` is `[0, 0, 0, 0]`), slicing (`a_list[1:3]` gives elements at indexes 1 and 2), indexing from 0, and `in` for membership (`'Ford' in ['Ford', 'Toyota', 'BMW']` is True). Lists are mutable: `friends_cast[0] = 'Monica'` changes the list. Strings are immutable: `my_string[2] = 'X'` raises a TypeError. Assignment of a list copies the reference, not the data: after `got_families = game_of_thrones`, changing `got_families[0]` also changes `game_of_thrones`, because both names point to the same list. This is aliasing; a shallow copy shares inner objects, while a deep copy duplicates everything.

<!-- page freshman_nat_computer_programming_c9_s1: From the course slides -->
## Chapter 9: Data Structures — Lists and Sequences

# STRINGS

# REVIEW: UNKNOWN NUMBER OF PARAMETERS
def add(*params):
	total = 0
	for i in params:
		total += I
	return total

>>> add(1,2,4)
>>> add(1,2,3,5,4,3)

# REVIEW: RECURSION

# LOOPING AND COUNTING

Write a function that can determine the number of occurrence of given letter inside a string?

# SEARCH PROBLEM

# SEARCHING INSIDE A STRING

Find the first occurrence of a given letter inside a string

# STRING METHODS
A method is similar to a function

It takes arguments and returns a value but the syntax is different.

# EXAMPLES
>>> word = ‘test’
>>> new_word = word.lower ()
>>> print(new_word)
>>> print(word)

Method call: Invocation

# EXAMPLES
>>> word = ‘test test’
>>> i = word.find(‘s’)
>>> print(i)

# EXAMPLES
>>> word = ‘test test’
>>> i = word.find(‘es’)
>>> print(i)

# EXAMPLES
>>> word = ‘test test’
>>> i = word.find(‘es’, 3)
>>> print(i)

# EXAMPLES
>>> word = ‘test test’
>>> i = word.find(‘t’, 1, 3)
>>> print(i)

# THE in OPERATOR
>>> ‘n’ in ‘banana’
True
>>> ‘seed’ in ‘banana’
False

# EXAMPLE

Write a function that can determine letters that are shared by two words?

# DATA STRUCTURES
Data Structures In Python

# WHAT ARE DATA STRUCTURES?
In computer science, a data structure is a particular way of organizing data in a computer so that it can be used efficiently.

# LISTS
A List is a kind of Collection
A collection allows us to put many values in a single “variable”
A collection is nice because we can carry many values around in one convenient package.

# LIST

friends_cast = [‘Chandler’, ‘Phoebe’, ‘Joey’]

marks = [12, 15, 9, 12, 20, 19]

# LIST CONSTANTS
 List constants are surrounded by square brackets and the elements in the list are separated by commas.
 A list element can be any Python object - even another list
 A list can be empty

# EXAMPLES
>>> print([1, 24, 76] )
[1, 24, 76.0]
>>> print(['red', 'yellow', 'blue'] )
['red', 'yellow', 'blue']

# EXAMPLES
>>> print([ 1, [5, 6], 7] )
[1, [5, 6], 7]
>>> print( [] )
[]

# GO THROUGH THE LIST
for i in [5, 4, 3, 2, 1] :
    print(i)
print('Blastoff!‘)

5
4
3
2
1
Blastoff!

# LIST TRAVERSAL

Simpsons= [‘Homer', ‘Bart', ‘Lisa’, ‘Marge’]

for character in Simpsons:
     print(character, ‘is in the Simpsons family’)

# HOW LONG IS A LIST?
The len() function takes a list as a parameter and returns the number of elements in the list
Actually len() tells us the number of elements of any set or sequence (i.e. such as a string...)

# LIST TRAVERSAL
car_makers = [‘Ford’, ‘Toyota’, ‘BMW’]

for car in range(len(car_makers)):
     print(car_makers[car])

# THE in OPERATOR

>>> ‘Ford’ in [‘Ford’, ‘Toyota’, ‘BMW’]
True

# LIST OPERATIONS
>>> a = [1, 2, 3]
>>> b = [4, 5, 6]
>>> c = a + b
>>> c
[1, 2, 3, 4, 5, 6]

# LIST OPERATIONS
>>> [0] * 4
[0, 0, 0, 0]
>>> [1, 2, 3] * 3
[1, 2, 3, 1, 2, 3, 1, 2, 3]

# LIST OPERATIONS
>>> a_list = ["a", "b", "c", "d", "e", "f"]
>>> a_list[1:3]
['b', 'c']
>>> a_list[:4]
['a', 'b', 'c', 'd']

# LOOKING INSIDE LISTS
Just like strings, we can get at any single element in a list using an index specified in square brackets

‘Homer’
‘Bart'
‘Lisa’
‘Marge’
0
1
2
3

‘Bart', ‘Lisa’, ‘Marge’

# UPDATING LISTS
friends_cast = [‘Chandler’, ‘Phoebe’, ‘Joey’]

friends_cast[0] = ‘Monica’

print(friends_cast)

# MUTABILITY: LIST VS STRINGS
Lists are mutable
Strings are immutable

# STRING
>>> my_string = "TEST"
>>> my_string[2] = "X"

Traceback (most recent call last):
  File "<pyshell#2>", line 1, in <module>
    my_string[2] = 'x'
TypeError: 'str' object does not support item assignment

# DEEP COPY & SHALLOW COPY
>>> game_of_thrones = [‘Targaryen’, ‘Stark’]
>>> got_families = game_of_thrones
>>> got_families[0] = ‘Baratheon’
>>> print(game_of_thrones)

---

<!-- chapter 10: Data Structures: Dictionaries and Tuples -->
<!-- page lesson_FreshmanNaturalComputerProgramming_10: Summary -->
**List methods.** `append` adds one element at the end: `t1 = [1, 2]`, `t1.append(3)` makes `[1, 2, 3]`. `insert(index, value)` places a value at a position: `[1, 2]` with `insert(1, 4)` becomes `[1, 4, 2]`, and an index beyond the end simply appends. These methods change the list in place and return `None`, so `t2 = t1.append(3)` leaves `t2` as None. Common debugging traps: `t.append([4])` adds a list as one element, `t = t.append(4)` destroys the list, `t + [4]` builds a new list without changing `t`, and `t + 4` is a TypeError. Passing a list to a function passes a reference, so the function can modify the caller's list.

**Identity versus equality.** `==` tests whether values are equal; `is` tests whether two names refer to the very same object. Two lists `[1, 2]` and `[1, 2]` are equal but not identical, so `a == b` is True and `a is b` is False. Equivalent means same elements; identical means same object.

**Dictionaries.** A dictionary maps keys to values in key-value pairs, like a lookup tag instead of a position. Create one with `{}` or `dict()`, then assign `eng2sp['one'] = 'uno'`. A literal such as `{'one': 'uno', 'two': 'dos', 'three': 'tres'}` stores translations; `item_price['milk'] = 10` then `item_price['milk']` gives 10, while a missing key such as `item_price['sugar']` raises KeyError. Month lengths fit well: `{'January': 31, 'February': 28, 'March': 31}`. Keys can be almost any immutable type, but lists cannot be keys because they are mutable. Looping over a dictionary visits its keys; `for k in eng2sp: print(eng2sp[k])` prints values. Membership tests keys: `'one' in eng2sp` is True, `'uno' in eng2sp` is False. `counts.keys()`, `counts.values()` and `counts.items()` give views of keys, values and pairs. A character-counter histogram counts how often each letter appears by updating a dictionary. Modern Python keeps dictionaries in insertion order, though older slides describe the order as unpredictable; do not rely on order for logic.

**Tuples.** A tuple is an immutable sequence indexed by integers: `t = ('a', 'b', 'c')`, `t1 = ()` is empty, and `(1,)` with a comma is a one-element tuple while `(1)` is just the number 1. Tuple assignment swaps or unpacks values: `a, b = 2, 3`. A function can return several values as a tuple, for example returning `a // b, a % b` for quotient and remainder. Looping with `for key, value in d.items():` unpacks each pair.

<!-- page freshman_nat_computer_programming_c10_s1: From the course slides -->
## Chapter 10: Data Structures — Dictionaries and Tuples

# Data structures

# Review: What are data structures?
In computer science, a data structure is a particular way of organizing data in a computer so that it can be used efficiently.

# Review: lists
A List is a kind of Collection
A collection allows us to put many values in a single “variable”
A collection is nice because we can carry many values around in one convenient package.

# Review: List operations
>>> a_list = ["a", "b", "c", "d", "e", "f"]
>>> a_list[1:3]
['b', 'c']
>>> a_list[:4]
['a', 'b', 'c', 'd']

# Review: Looking Inside Lists
Just like strings, we can get at any single element in a list using an index specified in square brackets

‘Homer’
‘Bart'
‘Lisa’
‘Marge’
0
1
2
3

‘Bart', ‘Lisa’, ‘Marge’

# List arguments

Write a function that determines the length of a list

# List append method
>>> t1 = [1, 2]
>>> t1.append(3)
>>> print(t1)
[1, 2, 3]

# List insert method
>>> l = [1, 2]
>>> l.insert (2,4)
>>> print(l)
[1, 2, 4]

# List insert method
>>> l = [1, 2]
>>> l.insert (23,4)
>>> print(l)
[1, 2, 4]

# List insert method
>>> l = [1, 2]
>>> l.insert (1,4)
>>> print(l)
[1, 4, 2]

# List methods
>>> t1 = [1, 2]
>>> t2 = t1.append(3)
>>> print(t1)
[1,2,3]
>>> print(t2)
None

# ‘is’ operator
Given two strings

a = ‘banana’
b = ‘banana’

We know that a and b both refer to a string.
Are they referring to the same string?

# ‘is’ operator
>>> a = 'banana'
>>> b = 'banana'
>>> a == b
True

# ‘is’ operator
>>> a = 'banana'
>>> b = 'banana'
>>> a is b
True

# ‘is’ operator
>>> a = [1,2]
>>> b = [1,2]
>>> a == b
True

# ‘is’ operator
>>> a = [1,2]
>>> b = [1,2]
>>> a is b
False

In this case we would say that the two lists are equivalent, because they have the same elements, but not identical

# Debugging
t = [1,2]
# add element 4 to list t
t.append([4])
t = t.append(4)
t + [4]
t = t + 4

# Dictionary

# Dictionary
Dictionary is like a list, but more general.
In a list, the indices have to be integers;  in a dictionary they can be (almost) any type.

# Dictionary
A dictionary is a mapping between KEYS and set of Values.
		key-value pair

# Dictionary
Lists index their entries based on the position in the list.
Dictionaries are like bags - no order
So we index the things we put in the dictionary with a “lookup tag”

# Dictionary
>>> eng2sp = {}
>>> eng2sp = dict()
>>> print(eng2sp)
{}

# Dictionary
>>> eng2sp[‘one’] = ‘uno’
>>> print(eng2sp)
{'one': 'uno'}

# Dictionary

>>> eng2sp = {'one': 'uno', 'two': 'dos', 'three': 'tres'}
>>> print(eng2sp)
{'three': 'tres', 'two': 'dos', 'one': 'uno'}

# Dictionary
The order of the key-value pairs is not the same. In fact, if you type the same example on your computer, you might get a different result. In general, the order of items in a dictionary is unpredictable.

# Dictionary
>>> item_price = {}
>>> item_price[‘milk’] = 10
>>> print(item_price[‘milk’])
10

# Dictionary
>>> item_price = {}
>>> item_price[‘milk’] = 10
>>> print(item_price[‘sugar’])
KeyError: ‘sugar’

# Dictionary
>>> number_of_days = {‘January’: 31, ‘February’: 28, ‘March’: 31}
>>> number_of_days[‘February’]

# Debugging
Key Error
Traceback (most recent call last):
  File "<stdin>", line 1, in <module>
KeyError: 3

# Iteration on Dictionaries
Even though dictionaries are not stored in order, we can write a for loop that goes through all the entries in a dictionary - actually it goes through all of the keys in the dictionary and looks up the values

# iteration
eng2sp = {'one': 'uno', 'two': 'dos', 'three': 'tres'}

for k in eng2sp:
	print(k)

# Iteration: Values
eng2sp = {'one': 'uno', 'two': 'dos', 'three': 'tres'}

for k in eng2sp:
	print(eng2sp[k])

# ‘in’ operator
>>> eng2sp = {'one': 'uno', 'two': 'dos', 'three': 'tres'}

>>> ‘one’ in eng2sp
True
>>> ‘uno’ in eng2sp
False

# Demo: character counter(Histogram)

# What data types can not be keys

# Retrieving lists of Keys and Values
>>> counts.keys()
>>> counts.values()
>>> counts.items()

---

<!-- chapter 11: File Processing, Exceptions and Defensive Programming -->
<!-- page lesson_FreshmanNaturalComputerProgramming_11: Summary -->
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

<!-- page freshman_nat_computer_programming_c11_s1: From the course slides -->
## Chapter 11: File Processing, Exceptions and Defensive Programming

# Data Structure

# Review: Dictionary
A dictionary is a mapping between KEYS and set of Values.
		key-value pair

# Review
>>> eng2sp[‘one’] = ‘uno’
>>> print(eng2sp)
{'one': 'uno'}

# Tuples

# Tuples
 a sequence of values
 are indexed by integers
>>> t = ‘a’, ‘b’, ‘c’

# Tuples

 Tuples are Immutable

>>> t = (‘a’, ‘b’, ‘c’)

# Tuples
>>> t1 = ()
>>> t2 = (1)
= (1,)

# Tuple Assignment

a, b = 2, 3

# Return values

def divmod(a,b):
	return a//b, a%b

# Dictionaries & Tuples
>>> d = {‘a’: 12, ‘b’: 18}
>>> t = d.items()
[(‘b’,18),(‘a’,12)]

# Looping
for key, value in d.items():
	print(key, ‘==>’, value)

# Files
Lab07: File and Exceptions

What
Next?
  Software
Input
and Output
Devices
 Central
 Processing
 Unit

 Secondary
 Memory

if x< 3: print

  Main
  Memory

# Persistence?
 Programs we wrote so far: Transient
 Others: Persistent
 Web servers
 Operating Systems

# File
Every computer system uses FILES to save things from one computation to the other

# File Processing
Simplest way for programs to maintain their data is by reading and writing text files

# File processing
Each operating system comes with its own file system for creating and accessing files but Python achieves OS-independence by accessing files through something called FILE HANDLE.

# Opening a File
Before we can read/write the contents of the file we must tell Python which file we are going to work with and what we will be doing with the file

# Opening a File
This is done with the open() function
open() returns a “file handle” - a variable used to perform operations on the file

# open()
handle = open(filename, mode)

filename is a string
mode is optional and should be 'r' if we are planning reading the file and 'w' if we are going to write to the file
returns a handle use to manipulate the file

# open modes
 r
 w
 a
 rb
 wb

# Text file processing
A text file can be thought of as a sequence of lines
A text file has newlines at the end of each line

# File handle as a sequence
A file handle open for read can be treated as a sequence of strings where each line in the file is a string in the sequence
We can use the for statement to iterate through a sequence
Remember - a sequence is an ordered set

# File handle as a sequence
xfile = open('mbox.txt‘, ‘r’)
for line in xfile:
    print(line)
xfile.close()

# open()
mode read(‘r’)
mode write(‘w’)
fh.read()
fh.readline()
fh.readlines()

fh.write(s)
fh.writelines(l)

# close()

# IOError: [Errno 2]
>>> fhand = open('stuff.txt')
Traceback (most recent call last):
File "<stdin>", line 1, in <module>
IOError: [Errno 2]
No such file or directory: 'stuff.txt'

# PermissionError: [Errno 13]
>>> fout = open('/etc/passwd', 'w')
PermissionError: [Errno 13]
Permission denied: '/etc/passwd'

# Exception
 Exception is ‘something that does not conform to the norm’
 The error message: stack traceback or traceback

# Exceptions
 Exceptions are run time errors
 Unhandled exception: an exception that causes a program to terminate… raise

# Exception Handling
 Dealing with the exception

try:
	<body>
except <exceptionType>:
	<handle>
Code that may raise an exception

# Sample code

success_failure_ratio = num_success/num_failure
print(‘success/failure = ’, success_failure_ratio)
		What problem do you anticipate?

# Division by zero
try:
	success_failure_ratio = num_success/num_failure
	print(‘success/failure = ’, success_failure_ratio)
except IOError:
	print(‘Division by zero’)

ZeroDivisionError:

# Back to opening file
try:
	open(file_name, ‘r’)
except IOError:
	print(‘File’, file_name, ‘does not exist’)

# The try ... except Clause
try:
	<body>
except <exceptionType1>:
	<handle1>
except <excetpionType2> as e:
	<handle2>
finally:
	<finalize_process>

# Best practices

# Defensive programming
x,y = eval(input(‘Enter integers x,y for the ratio x/y: ’)
try:
	print(‘x,y = ’, x/y)
except ZeroDivisionError:
	print(‘File’, file_name, ‘does not exist’)
except:
	raise ValueError(‘Bad Arguments’)

# Defensive programming
x,y = eval(input(‘Enter x,y for the ratio x/y: ’)
assert type(x)==int and type(y) == int
try:
	print(‘x,y = ’, x/y)
except ZeroDivisionError:
	print(‘File’, file_name, ‘does not exist’)

# Unit testing

if __name__ ==  ‘__main__’:
	test()

---
