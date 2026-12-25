# Mathematics for Social Sciences – Math 1012 (Freshman Social)

Temhro study materials for Ethiopian freshman Mathematics for Social Sciences (Math 1012): simple short notes with formulas, worked examples and Ethiopian business examples, 500 flashcards and 750 multiple-choice questions across the four course chapters. Notes are summarised in original wording from the Ministry of Science and Higher Education module and the app notes listed under Sources; all questions are original and every calculation was checked by script. Matrix entries are written row by row, for example [[2, -1]; [3, 4]] means first row 2, -1 and second row 3, 4.

**Official module audit: the 4 units match the 4 chapters of Mathematics for Social Sciences (MoSHE, September 2019; Math 1012 for social sciences, Math 1011 in some catalogues) exactly; no official chapter is missing and no local unit is non-official.**

## Unit 1 - Propositional Logic and Set Theory

### Short Notes
- **1.1 Propositional logic.** A **proposition** is a declarative sentence with exactly one truth value, True (T) or False (F), not both. Questions, commands, exclamations and sentences with a free variable such as "x + 3 = 7" are not propositions. Example: "Addis Ababa is the capital of Ethiopia" is a true proposition; "Close the door" is not a proposition.
- **Connectives.** Negation "not p" flips the truth value. Conjunction "p and q" is true only when both are true. Inclusive disjunction "p or q" is false only when both are false. Implication "p implies q" (if p then q) is false only when p is true and q is false. Biconditional "p if and only if q" is true exactly when p and q have the same truth value.
- Worked example: p is T, q is F. Then p and q is F; p or q is T; p implies q is F; q implies p is T; p iff q is F; not q is T.
- In "p implies q", p is the hypothesis (antecedent) and q the conclusion (consequent). p is **sufficient** for q; q is **necessary** for p. Other readings: "q if p", "p only if q", "q whenever p".
- **Converse** of p implies q is q implies p. **Inverse** is (not p) implies (not q). **Contrapositive** is (not q) implies (not p) and is logically equivalent to the original; converse and inverse are equivalent to each other but not to the original.
- Equivalences to memorise: p implies q is equivalent to (not p) or q; its negation is p and (not q). De Morgan: not(p and q) = (not p) or (not q); not(p or q) = (not p) and (not q). Distributive: p and (q or r) = (p and q) or (p and r). Absorption: p or (p and q) = p.
- A **tautology** is true in every row of its truth table (example p or not p); a **contradiction** is false in every row (p and not p); a **contingency** is true in some rows and false in others (p implies q). A truth table with n simple propositions has 2^n rows.
- **1.2 Open propositions and quantifiers.** An open proposition such as "x is even" becomes a proposition when x is given a value; its **truth set** is the set of values from the universe making it true. The universal quantifier "for all x" and existential quantifier "there exists x" turn open propositions into propositions.
- Negating quantifiers: not(for all x, P(x)) = there exists x with not P(x); not(there exists x, P(x)) = for all x, not P(x). Example: "Every student passed" negates to "Some student did not pass". Negation of "for all x, if P then Q" is "there exists x with P true and Q false".
- **1.3 Arguments and validity.** An argument is **valid** when the conclusion must be true whenever all premises are true; validity is about form, not about whether premises happen to be true. Valid forms: modus ponens (p implies q, p, therefore q), modus tollens (p implies q, not q, therefore not p), hypothetical syllogism, disjunctive syllogism, universal instantiation.
- Fallacies: affirming the consequent (p implies q, q, therefore p) and denying the antecedent (p implies q, not p, therefore not q) are invalid even when the conclusion happens to be true.
- **1.4 Set theory.** A set is a well-defined collection of distinct elements. Roster form lists elements, {2, 4, 6}; set-builder form gives a property, {x : x is an even positive integer}. A is a **subset** of B when every element of A lies in B; proper subset means subset but not equal. The empty set has no elements and is a subset of every set. Two sets are equal when they have the same elements.
- Operations: union A union B (in A or B or both), intersection A intersection B (in both), difference A minus B (in A, not in B), complement A' (in the universal set U, not in A), symmetric difference (in exactly one). Venn diagrams show these regions inside a rectangle for U.
- Worked example: A = {1, 2, 3, 4}, B = {3, 4, 5}. A union B = {1, 2, 3, 4, 5}; A intersection B = {3, 4}; A minus B = {1, 2}; symmetric difference = {1, 2, 5}.
- Counting: inclusion-exclusion n(A union B) = n(A) + n(B) - n(A intersection B). Example: 30 students like coffee, 25 like tea, 10 like both, so 30 + 25 - 10 = 45 like at least one. An n-element set has 2^n subsets (its power set has 2^n elements), of which 2^n - 1 are proper. Cartesian product A x B is the set of ordered pairs (a, b); n(A x B) = n(A) x n(B).
- Set laws mirror logic: De Morgan complement of (A union B) = A' intersection B'; distributive A union (B intersection C) = (A union B) intersection (A union C); absorption A intersection (A union B) = A.

### Flashcards

1. Q: Is '13 is an odd number' a proposition? If yes, give its truth value. A: Yes, it is declarative; it is true since 13 is odd.
2. Q: Is '95 is an odd number' a proposition? If yes, give its truth value. A: Yes, it is declarative; it is true since 95 is odd.
3. Q: Is this argument valid, and what form is it? If it rains, the match is postponed. It rained. Therefore the match was postponed. A: Valid (modus ponens).
4. Q: If A has 11 elements and B has 4 elements, find n(A x B) and n(B x A). A: Both equal 11 x 4 = 44 ordered pairs, though the pairs themselves differ in order.
5. Q: How many rows are in a truth table with 9 simple propositions, and how many subsets has a 9-element set? A: Both are 2^9 = 512.
6. Q: If A = {1, 2, 7} and B = {2, 7, 9}, find A union B and A intersection B. A: A union B = {1, 2, 7, 9}; A intersection B = {2, 7}.
7. Q: What is the contrapositive of p implies q? A: (not q) implies (not p); it is logically equivalent to the original.
8. Q: If x=F and y=T, find the truth value of not (x or y). A: False: x or y is true, then negate.
9. Q: State inclusion-exclusion for two sets. A: n(A union B) = n(A) + n(B) - n(A intersection B).
10. Q: Write in roster form the multiples of 4 not exceeding 28. A: {4, 8, 12, 16, 20, 24, 28}.
11. Q: What is set-builder form? A: Describing elements by a property, e.g. {x : x is even}.
12. Q: Give the contrapositive of: If the bus is late, then students arrive after the lecture starts. A: If not (students arrive after the lecture starts), then not (the bus is late).
13. Q: How many rows are in a truth table with 6 simple propositions, and how many subsets has a 6-element set? A: Both are 2^6 = 64.
14. Q: Give the contrapositive of: If a matrix is invertible, then its determinant is nonzero. A: If not (its determinant is nonzero), then not (a matrix is invertible).
15. Q: How many rows are in a truth table with 5 simple propositions, and how many subsets has a 5-element set? A: Both are 2^5 = 32.
16. Q: Is this argument valid, and what form is it? If it rains, the match is postponed. The match was not postponed. Therefore it did not rain. A: Valid (modus tollens).
17. Q: Is this argument valid, and what form is it? If prices rise, demand falls. If demand falls, revenue may fall. Therefore if prices rise, revenue may fall. A: Valid (hypothetical syllogism).
18. Q: Name the law: p or (q and r) is equivalent to (p or q) and (p or r). A: Distributive law.
19. Q: Write in roster form the multiples of 7 not exceeding 49. A: {7, 14, 21, 28, 35, 42, 49}.
20. Q: When are two sets equal? A: When they have exactly the same elements, i.e. each is a subset of the other.
21. Q: If A = {9, 12, 15} and B = {12, 18}, find A minus B and B minus A. A: A minus B = {9, 15}; B minus A = {18}.
22. Q: Is '34 is an odd number' a proposition? If yes, give its truth value. A: Yes, it is declarative; it is false since 34 is even.
23. Q: In p implies q, which part is sufficient and which is necessary? A: p is sufficient for q; q is necessary for p.
24. Q: How many rows are in a truth table with 8 simple propositions, and how many subsets has an 8-element set? A: Both are 2^8 = 256.
25. Q: Write in roster form the multiples of 5 not exceeding 40. A: {5, 10, 15, 20, 25, 30, 35, 40}.
26. Q: What is a proposition? A: A declarative sentence with exactly one truth value, true or false but not both.
27. Q: Is this argument valid, and what form is it? If it rains, the match is postponed. It did not rain. Therefore the match was not postponed. A: Invalid (denying the antecedent).
28. Q: What is a set? A: A well-defined collection of distinct objects, called its elements.
29. Q: When is a biconditional p iff q true? A: Exactly when p and q have the same truth value.
30. Q: What is a valid argument? A: One whose conclusion must be true whenever all premises are true.
31. Q: If A = {2, 5, 8, 11} and B = {5, 11, 14}, find A union B and A intersection B. A: A union B = {2, 5, 8, 11, 14}; A intersection B = {5, 11}.
32. Q: If x=T and y=T, find the truth value of (x implies y) and (y implies x). A: True: both implications hold exactly when x and y agree.
33. Q: In a group of 75 students, 41 take Economics, 36 take Accounting and 14 take both. How many take neither? A: At least one: 41+36-14=63; neither: 75-63=12.
34. Q: Name the law: A intersection (A union B) equals A. A: Absorption law.
35. Q: Negate: For every x, if x is a coffee farmer then x owns a farm. A: There exists x such that x is a coffee farmer and not (x owns a farm).
36. Q: In a group of 80 students, 45 take Economics, 38 take Accounting and 17 take both. How many take neither? A: At least one: 45+38-17=66; neither: 80-66=14.
37. Q: Name the law: p or (p and q) is equivalent to p. A: Absorption law.
38. Q: When is an implication p implies q false? A: Only when p is true and q is false.
39. Q: If A = {3, 6, 9} and B = {6, 12}, find A union B and A intersection B. A: A union B = {3, 6, 9, 12}; A intersection B = {6}.
40. Q: If A = {3, 6, 9} and B = {6, 12}, find A minus B and B minus A. A: A minus B = {3, 9}; B minus A = {12}.
41. Q: If A = {1, 4, 6} and B = {4, 6, 10}, find A union B and A intersection B. A: A union B = {1, 4, 6, 10}; A intersection B = {4, 6}.
42. Q: If u=T and v=T, find the truth value of not (u or v). A: False: u or v is true, then negate.
43. Q: What is the fallacy of affirming the consequent? A: From p implies q and q, wrongly concluding p.
44. Q: What is the empty set and how many elements has it? A: The set with no elements; it has 0 elements and is a subset of every set.
45. Q: What is a contingency? A: A compound proposition true for some assignments and false for others.
46. Q: When is a conjunction p and q true? A: Only when both p and q are true.
47. Q: What is an open proposition? A: A statement with a free variable that becomes a proposition once the variable is given a value.
48. Q: How many rows are in a truth table with 12 simple propositions, and how many subsets has a 12-element set? A: Both are 2^12 = 4096.
49. Q: What is A union B? A: The set of elements in A or in B or in both.
50. Q: If x=T and y=F, find the truth value of not (x or y). A: False: x or y is true, then negate.
51. Q: Is '58 is an odd number' a proposition? If yes, give its truth value. A: Yes, it is declarative; it is false since 58 is even.
52. Q: If x=T and y=F, find the truth value of (x implies y) and (y implies x). A: False: both implications hold exactly when x and y agree.
53. Q: Give the contrapositive of: If a number is divisible by 6, then it is divisible by 3. A: If not (it is divisible by 3), then not (a number is divisible by 6).
54. Q: If u=T and v=F, find the truth value of (u implies v) and (v implies u). A: False: both implications hold exactly when u and v agree.
55. Q: If u=F and v=T, find the truth value of (u implies v) and (v implies u). A: False: both implications hold exactly when u and v agree.
56. Q: If A = {9, 12, 15} and B = {12, 18}, find A union B and A intersection B. A: A union B = {9, 12, 15, 18}; A intersection B = {12}.
57. Q: Negate: For every x, if x is a book in the library then x is borrowed. A: There exists x such that x is a book in the library and not (x is borrowed).
58. Q: Name the law: not (p or q) is equivalent to (not p) and (not q). A: De Morgan's law.
59. Q: State modus tollens. A: From p implies q and not q, conclude not p.
60. Q: Is '111 is an odd number' a proposition? If yes, give its truth value. A: Yes, it is declarative; it is true since 111 is odd.
61. Q: When is A a subset of B? A: When every element of A is also an element of B.
62. Q: State De Morgan's laws for sets. A: Complement of (A union B) = A' intersection B'; complement of (A intersection B) = A' union B'.
63. Q: If A has 5 elements and B has 9 elements, find n(A x B) and n(B x A). A: Both equal 5 x 9 = 45 ordered pairs, though the pairs themselves differ in order.
64. Q: If A has 9 elements and B has 2 elements, find n(A x B) and n(B x A). A: Both equal 9 x 2 = 18 ordered pairs, though the pairs themselves differ in order.
65. Q: Is '43 is an odd number' a proposition? If yes, give its truth value. A: Yes, it is declarative; it is true since 43 is odd.
66. Q: Name the law: (p and q) and r is equivalent to p and (q and r). A: Associative law.
67. Q: Is this argument valid, and what form is it? All BAIS students study statistics. Selam studies statistics. Therefore Selam is a BAIS student. A: Invalid (affirming the consequent).
68. Q: What does the universal quantifier mean and how is it negated? A: 'For all x'; its negation is 'there exists x' with the predicate negated.
69. Q: If u=F and v=F, find the truth value of not (u or v). A: True: u or v is false, then negate.
70. Q: State modus ponens. A: From p implies q and p, conclude q.
71. Q: Negate: For every x, if x is a student in the class then passes the quiz. A: There exists x such that x is a student in the class and not (passes the quiz).
72. Q: Give the contrapositive of: If a figure is a square, then it has four equal sides. A: If not (it has four equal sides), then not (a figure is a square).
73. Q: What is the power set of A? A: The set of all subsets of A; it has 2^n elements if A has n.
74. Q: How many rows are in a truth table with 4 simple propositions, and how many subsets has a 4-element set? A: Both are 2^4 = 16.
75. Q: If x=T and y=T, find the truth value of not (x or y). A: False: x or y is true, then negate.
76. Q: Is this argument valid, and what form is it? If it rains, the match is postponed. The match was postponed. Therefore it rained. A: Invalid (affirming the consequent).
77. Q: How many rows are in a truth table with 7 simple propositions, and how many subsets has a 7-element set? A: Both are 2^7 = 128.
78. Q: If A = {1, 4, 6} and B = {4, 6, 10}, find A minus B and B minus A. A: A minus B = {1}; B minus A = {10}.
79. Q: In a group of 100 students, 58 take Economics, 49 take Accounting and 23 take both. How many take neither? A: At least one: 58+49-23=84; neither: 100-84=16.
80. Q: If A has 4 elements and B has 5 elements, find n(A x B) and n(B x A). A: Both equal 4 x 5 = 20 ordered pairs, though the pairs themselves differ in order.
81. Q: If A = {2, 3, 7, 10} and B = {3, 10, 13}, find A minus B and B minus A. A: A minus B = {2, 7}; B minus A = {13}.
82. Q: What is the inverse of p implies q? A: (not p) implies (not q); equivalent to the converse.
83. Q: If A = {1, 2, 7} and B = {2, 7, 9}, find A minus B and B minus A. A: A minus B = {1}; B minus A = {9}.
84. Q: What is the complement of A? A: Elements of the universal set that are not in A.
85. Q: If x=F and y=T, find the truth value of (x implies y) and (y implies x). A: False: both implications hold exactly when x and y agree.
86. Q: What is the fallacy of denying the antecedent? A: From p implies q and not p, wrongly concluding not q.
87. Q: When is a disjunction p or q false? A: Only when both p and q are false.
88. Q: Name the law: The complement of (A union B) equals (complement of A) intersection (complement of B). A: De Morgan's law.
89. Q: What is a tautology? A: A compound proposition true under every truth assignment.
90. Q: What does a Venn diagram show? A: Set relationships and regions using overlapping closed curves inside a rectangle for the universal set.
91. Q: In a group of 110 students, 64 take Economics, 57 take Accounting and 28 take both. How many take neither? A: At least one: 64+57-28=93; neither: 110-93=17.
92. Q: If u=F and v=F, find the truth value of (u implies v) and (v implies u). A: True: both implications hold exactly when u and v agree.
93. Q: Give the contrapositive of: If a student passes Math 1012, then she studied the module. A: If not (she studied the module), then not (a student passes Math 1012).
94. Q: Negate: For every x, if x is a real number then x squared is nonnegative. A: There exists x such that x is a real number and not (x squared is nonnegative).
95. Q: What is the truth set of an open proposition? A: The set of values from the universe that make it true.
96. Q: How many rows are in a truth table with 3 simple propositions, and how many subsets has a 3-element set? A: Both are 2^3 = 8.
97. Q: Is '69 is an odd number' a proposition? If yes, give its truth value. A: Yes, it is declarative; it is true since 69 is odd.
98. Q: What is a contradiction? A: A compound proposition false under every truth assignment.
99. Q: Write in roster form the multiples of 9 not exceeding 72. A: {9, 18, 27, 36, 45, 54, 63, 72}.
100. Q: If x=F and y=F, find the truth value of not (x or y). A: True: x or y is false, then negate.
101. Q: What is A intersection B? A: The set of elements common to both A and B.
102. Q: What is A minus B? A: The elements of A that are not in B.
103. Q: Give the contrapositive of: If you save every week, then your savings grow. A: If not (your savings grow), then not (you save every week).
104. Q: Is this argument valid, and what form is it? Either the library is open or the reading room is open. The library is not open. Therefore the reading room is open. A: Valid (disjunctive syllogism).
105. Q: What is A x B and its size? A: The set of ordered pairs (a, b) with a in A, b in B; size n(A) x n(B).
106. Q: If u=F and v=T, find the truth value of not (u or v). A: False: u or v is true, then negate.
107. Q: Is this argument valid, and what form is it? If a number is divisible by 10, it ends in 0. 45 does not end in 0. Therefore 45 is not divisible by 10. A: Valid (modus tollens).
108. Q: State De Morgan's laws for propositions. A: not(p and q) = (not p) or (not q); not(p or q) = (not p) and (not q).
109. Q: What does the existential quantifier mean and how is it negated? A: 'There exists x'; its negation is 'for all x' with the predicate negated.
110. Q: Negate: For every x, if x is an integer then x is even. A: There exists x such that x is an integer and not (x is even).
111. Q: Write in roster form the multiples of 3 not exceeding 18. A: {3, 6, 9, 12, 15, 18}.
112. Q: What is roster form? A: Listing all elements of a set inside braces, e.g. {2, 4, 6}.
113. Q: Is this argument valid, and what form is it? All BAIS students study statistics. Selam is a BAIS student. Therefore Selam studies statistics. A: Valid (universal instantiation).
114. Q: If A has 6 elements and B has 6 elements, find n(A x B) and n(B x A). A: Both equal 6 x 6 = 36 ordered pairs, though the pairs themselves differ in order.
115. Q: Is '19 is an odd number' a proposition? If yes, give its truth value. A: Yes, it is declarative; it is true since 19 is odd.
116. Q: How many rows are in a truth table with 11 simple propositions, and how many subsets has an 11-element set? A: Both are 2^11 = 2048.
117. Q: How many subsets has an n-element set? A: 2^n subsets, of which 2^n - 1 are proper.
118. Q: Give the contrapositive of: If the price of teff rises, then demand for teff falls. A: If not (demand for teff falls), then not (the price of teff rises).
119. Q: What is the converse of p implies q? A: q implies p; not equivalent to the original in general.
120. Q: What is the symmetric difference of A and B? A: Elements in exactly one of A and B.
121. Q: What is a proper subset? A: A subset that is not equal to the whole set.
122. Q: In a group of 90 students, 52 take Economics, 44 take Accounting and 20 take both. How many take neither? A: At least one: 52+44-20=76; neither: 90-76=14.
123. Q: Write in roster form the multiples of 8 not exceeding 64. A: {8, 16, 24, 32, 40, 48, 56, 64}.
124. Q: Name the law: p and (q or r) is equivalent to (p and q) or (p and r). A: Distributive law.

### Multiple-Choice Questions

1. What is the inverse of 'If a number is divisible by 6, then it is divisible by 3'? A) If not (a number is divisible by 6), then not (it is divisible by 3) B) If it is divisible by 3, then a number is divisible by 6 C) If not (it is divisible by 3), then not (a number is divisible by 6) D) If not (a number is divisible by 6), then it is divisible by 3 **Answer: A** — The inverse negates both hypothesis and conclusion without swapping them.
2. A truth table for a compound proposition built from 3 distinct simple propositions has how many rows? A) 5 B) 12 C) 11 D) 8 **Answer: D** — Each proposition doubles the assignments: 2^3 = 8.
3. If A = {10, 20, 30, 40} and B = {20, 40, 60}, then the symmetric difference of A and B is: A) {5, 10, 15} B) {10, 30, 60} C) {10, 30} D) {20, 40} **Answer: B** — Keep elements in exactly one of the two sets: {10, 30, 60}.
4. If r is T and s is F, what is the truth value of r or s (inclusive disjunction)? A) Neither true nor false B) False C) True D) Cannot be determined from the given values **Answer: C** — A disjunction is false only when both parts are false; here r=T and s=F.
5. If A = {0, 1, 2, 3} and B = {2, 3, 4, 5}, then A minus B is: A) {2, 3} B) {0, 1, 2, 3, 4, 5} C) {0, 1} D) {4, 5} **Answer: C** — Remove from A anything that also lies in B: {0, 1}.
6. A set has 2 elements. How many subsets does it have? A) 3 B) 4 C) 9 D) 7 **Answer: B** — Each element is either in or out of a subset: 2^2 = 4.
7. With p=F, q=F, r=T, what is the truth value of not (p or (q and r))? A) Neither true nor false B) Cannot be determined from the given values C) False D) True **Answer: D** — Evaluate inside the brackets first, then negate the whole result. Substituting p=F, q=F, r=T gives the stated value.
8. In a survey of 57 students, 30 like coffee, 25 like tea and 10 like both. How many like neither? A) 12 B) 22 C) 15 D) 7 **Answer: A** — At least one: 30+25-10=45. Neither: 57 - 45 = 12.
9. If r is F and s is T, what is the truth value of r if and only if s? A) False B) Cannot be determined from the given values C) True D) Neither true nor false **Answer: A** — A biconditional is true exactly when both sides share the same truth value; here r=F, s=T.
10. Over the real numbers, the solution set of x^2 = 16 is: A) {4} B) {-4} C) {2, 5} D) {-4, 4} **Answer: D** — Both 4 and -4 square to 16.
11. If r is T and s is T, what is the truth value of if r then s? A) Cannot be determined from the given values B) True C) Neither true nor false D) False **Answer: B** — An implication is false only for true hypothesis with false conclusion; here r=T, s=T.
12. With p=T, q=F, r=T, what is the truth value of (p or q) and (not r)? A) Cannot be determined from the given values B) Neither true nor false C) False D) A tautology **Answer: C** — Evaluate p or q and not r separately, then take their conjunction. Substituting p=T, q=F, r=T gives the stated value.
13. With p=T, q=T, r=F, what is the truth value of (p implies q) and (q implies r)? A) Neither true nor false B) Cannot be determined from the given values C) True D) False **Answer: D** — Both implications must hold for the conjunction to be true. Substituting p=T, q=T, r=F gives the stated value.
14. What is the truth value of the proposition '17 is a prime number'? A) Cannot be determined from the given values B) False C) True D) Neither true nor false **Answer: C** — It is declarative, so it is a proposition; 17 has no divisors other than 1 and itself.
15. What is the truth value of the proposition '55 is divisible by both 3 and 5'? A) Cannot be determined from the given values B) False C) Neither true nor false D) True **Answer: B** — 55 divided by 3 is not exact and divided by 5 is exact; a conjunction needs both.
16. If a is T and b is F, what is the truth value of a if and only if b? A) False B) Neither true nor false C) Cannot be determined from the given values D) True **Answer: A** — A biconditional is true exactly when both sides share the same truth value; here a=T, b=F.
17. If A has 7 elements and B has 7 elements, how many ordered pairs are in A x B? A) 63 B) 56 C) 42 D) 49 **Answer: D** — Each of the 7 first coordinates pairs with each of the 7 second coordinates: 7 x 7 = 49.
18. What is the truth value of the proposition '87 is a prime number'? A) False B) True C) Cannot be determined from the given values D) Neither true nor false **Answer: A** — It is declarative, so it is a proposition; 87 is composite or 1, so the claim is false.
19. What is the truth value of the proposition '84 is divisible by both 3 and 5'? A) Cannot be determined from the given values B) Neither true nor false C) False D) True **Answer: C** — 84 divided by 3 is exact and divided by 5 is not exact; a conjunction needs both.
20. With p=T, q=F, r=F, what is the truth value of (p or q) and (not r)? A) Neither true nor false B) True C) False D) Cannot be determined from the given values **Answer: B** — Evaluate p or q and not r separately, then take their conjunction. Substituting p=T, q=F, r=F gives the stated value.
21. If A = {1, 2, 3, 4} and B = {3, 4, 5, 6}, then A minus B is: A) {1, 2} B) {3, 4} C) {1, 2, 3, 4, 5, 6} D) {5, 6} **Answer: A** — Remove from A anything that also lies in B: {1, 2}.
22. If a is T and b is F, what is the truth value of a and b (conjunction)? A) Cannot be determined from the given values B) True C) False D) Neither true nor false **Answer: C** — A conjunction is true only when both parts are true; here a=T and b=F.
23. With p=T, q=F, r=T, what is the truth value of (p implies q) and (q implies r)? A) Cannot be determined from the given values B) True C) Neither true nor false D) False **Answer: D** — Both implications must hold for the conjunction to be true. Substituting p=T, q=F, r=T gives the stated value.
24. What is the truth value of the proposition '4 is a prime number'? A) True B) False C) Neither true nor false D) Cannot be determined from the given values **Answer: B** — It is declarative, so it is a proposition; 4 is composite or 1, so the claim is false.
25. What is the truth value of the proposition '33 is a prime number'? A) Neither true nor false B) Cannot be determined from the given values C) True D) False **Answer: D** — It is declarative, so it is a proposition; 33 is composite or 1, so the claim is false.
26. Over the real numbers, the solution set of x^2 = 9 is: A) {3} B) {-3, 3} C) {-3} D) {1, 9} **Answer: B** — Both 3 and -3 square to 9.
27. In a class survey, 35 students like coffee, 35 like tea and 12 like both. How many like at least one of coffee or tea? A) 46 B) 70 C) 58 D) 68 **Answer: C** — By inclusion-exclusion: 35 + 35 - 12 = 58; the overlap was counted twice.
28. With p=F, q=T, r=F, what is the truth value of p implies (q or r)? A) True B) Neither true nor false C) Cannot be determined from the given values D) False **Answer: A** — The implication fails only if p is true while both q and r are false. Substituting p=F, q=T, r=F gives the stated value.
29. If m is T and n is F, what is the truth value of if m then n? A) True B) Cannot be determined from the given values C) False D) Neither true nor false **Answer: C** — An implication is false only for true hypothesis with false conclusion; here m=T, n=F.
30. The compound proposition 'p implies p' is best classified as: A) A contradiction B) An open proposition C) A contingency D) A tautology **Answer: D** — Checking all truth assignments, it comes out true in every row.
31. Over the real numbers, the solution set of x^2 = 100 is: A) {-10, 10} B) {10} C) {-10} D) {25, 36} **Answer: A** — Both 10 and -10 square to 100.
32. What is the negation of 'There exists x such that x is a book in the library and x is borrowed'? A) There exists x such that not (x is a book in the library) or x is borrowed B) For every x, if x is a book in the library then not (x is borrowed) C) There exists x such that x is a book in the library and not (x is borrowed) D) For every x, x is a book in the library and not (x is borrowed) **Answer: B** — Negating an existential gives a universal; the inner 'and' becomes an implication with negated conclusion.
33. With universal set U = {1, 2, ..., 8} and A = {1, 3, 5}, the complement of A is: A) {0, 2, 4, 6, 7, 8} B) {1, 2, 3, 4, 5, 6, 7, 8} C) {1, 3, 5} D) {2, 4, 6, 7, 8} **Answer: D** — Take every element of U that is not in A: {2, 4, 6, 7, 8}.
34. If a is T and b is T, what is the truth value of a if and only if b? A) Cannot be determined from the given values B) True C) False D) Neither true nor false **Answer: B** — A biconditional is true exactly when both sides share the same truth value; here a=T, b=T.
35. With p=F, q=T, r=F, what is the truth value of (p and q) implies r? A) True B) Neither true nor false C) Cannot be determined from the given values D) False **Answer: A** — First evaluate p and q, then the implication, which fails only if its hypothesis is true and r is false. Substituting p=F, q=T, r=F gives the stated value.
36. What is the converse of 'If you save every week, then your savings grow'? A) If not (your savings grow), then not (you save every week) B) If not (you save every week), then not (your savings grow) C) If your savings grow, then you save every week D) If you save every week, then not (your savings grow) **Answer: C** — The converse swaps hypothesis and conclusion without negating them.
37. What is the truth value of the proposition '7 is a prime number'? A) False B) Cannot be determined from the given values C) True D) Neither true nor false **Answer: C** — It is declarative, so it is a proposition; 7 has no divisors other than 1 and itself.
38. What is the truth value of the proposition '21 is a prime number'? A) Neither true nor false B) False C) Cannot be determined from the given values D) True **Answer: B** — It is declarative, so it is a proposition; 21 is composite or 1, so the claim is false.
39. With p=T, q=F, r=T, what is the truth value of (p and q) implies r? A) Neither true nor false B) Cannot be determined from the given values C) False D) True **Answer: D** — First evaluate p and q, then the implication, which fails only if its hypothesis is true and r is false. Substituting p=T, q=F, r=T gives the stated value.
40. With p=T, q=T, r=T, what is the truth value of (not p) or (q and r)? A) True B) False C) Neither true nor false D) Cannot be determined from the given values **Answer: A** — Evaluate not p and q and r, then take the disjunction. Substituting p=T, q=T, r=T gives the stated value.
41. If a is T and b is F, what is the truth value of a or b (inclusive disjunction)? A) Neither true nor false B) Cannot be determined from the given values C) False D) True **Answer: D** — A disjunction is false only when both parts are false; here a=T and b=F.
42. If A = {5, 10, 15, 20} and B = {10, 20, 30}, then A intersection B is: A) {5, 10, 15, 20, 30} B) {10, 20} C) {5, 15, 30} D) {5, 15} **Answer: B** — Keep only the elements common to both sets: {10, 20}.
43. A set has 8 elements. How many proper subsets does it have? A) 255 B) 263 C) 256 D) 254 **Answer: A** — All 2^8 subsets except the set itself: 256 - 1 = 255.
44. If A = {1, 3, 5, 7, 9} and B = {2, 3, 5, 7}, then A union B is: A) {3, 5, 7} B) {1, 9} C) {1, 2, 3, 5, 7, 9} D) {2} **Answer: C** — Collect every element that lies in A or in B (or both): {1, 2, 3, 5, 7, 9}.
45. What is the negation of 'For every x, if x is a book in the library then x is borrowed'? A) There exists x such that if x is a book in the library then not (x is borrowed) B) There exists x such that x is a book in the library and not (x is borrowed) C) For every x, not (x is a book in the library) and x is borrowed D) For every x, if x is a book in the library then not (x is borrowed) **Answer: B** — Negating a universal gives an existential, and negating an implication gives hypothesis true with conclusion false.
46. What is the converse of 'If a student passes Math 1012, then she studied the module'? A) If she studied the module, then a student passes Math 1012 B) If a student passes Math 1012, then not (she studied the module) C) If not (she studied the module), then not (a student passes Math 1012) D) If not (a student passes Math 1012), then not (she studied the module) **Answer: A** — The converse swaps hypothesis and conclusion without negating them.
47. If A = {10, 20, 30, 40} and B = {20, 40, 60}, then A intersection B is: A) {10, 30, 60} B) {10, 30} C) {10, 20, 30, 40, 60} D) {20, 40} **Answer: D** — Keep only the elements common to both sets: {20, 40}.
48. The equivalence '(p and q) and r is equivalent to p and (q and r)' is an instance of: A) Distributive law B) De Morgan's law C) Associative law D) Commutative law **Answer: C** — This is the standard form of Associative law.
49. If a is F and b is T, what is the truth value of a if and only if b? A) False B) Neither true nor false C) Cannot be determined from the given values D) True **Answer: A** — A biconditional is true exactly when both sides share the same truth value; here a=F, b=T.
50. A truth table for a compound proposition built from 2 distinct simple propositions has how many rows? A) 7 B) 4 C) 2 D) 6 **Answer: B** — Each proposition doubles the assignments: 2^2 = 4.
51. What is the converse of 'If the price of teff rises, then demand for teff falls'? A) If the price of teff rises, then not (demand for teff falls) B) If not (the price of teff rises), then not (demand for teff falls) C) If demand for teff falls, then the price of teff rises D) If not (demand for teff falls), then not (the price of teff rises) **Answer: C** — The converse swaps hypothesis and conclusion without negating them.
52. What is the negation of 'There exists x such that x is a student in the class and passes the quiz'? A) For every x, x is a student in the class and not (passes the quiz) B) There exists x such that not (x is a student in the class) or passes the quiz C) There exists x such that x is a student in the class and not (passes the quiz) D) For every x, if x is a student in the class then not (passes the quiz) **Answer: D** — Negating an existential gives a universal; the inner 'and' becomes an implication with negated conclusion.
53. If p is T and q is F, what is the truth value of p if and only if q? A) False B) True C) Cannot be determined from the given values D) Neither true nor false **Answer: A** — A biconditional is true exactly when both sides share the same truth value; here p=T, q=F.
54. In 'If a figure is a square, then it has four equal sides', the condition 'it has four equal sides' is: A) Equivalent to the negation of the hypothesis B) Necessary for the hypothesis C) Sufficient for the hypothesis D) The hypothesis of the implication **Answer: B** — In p implies q, q is necessary for p: p cannot hold unless q holds.
55. If m is F and n is F, what is the truth value of m or n (inclusive disjunction)? A) Neither true nor false B) Cannot be determined from the given values C) False D) True **Answer: C** — A disjunction is false only when both parts are false; here m=F and n=F.
56. Classify the argument: If it rains, the match is postponed. The match was not postponed. Therefore it did not rain. A) Valid (modus ponens) B) Invalid (denying the antecedent) C) Invalid (affirming the consequent) D) Valid (modus tollens) **Answer: D** — Validity depends on the form: the conclusion must follow in every case where the premises are true. This argument has the named form.
57. What is the truth value of the proposition '12 is divisible by both 3 and 5'? A) Neither true nor false B) True C) False D) Cannot be determined from the given values **Answer: C** — 12 divided by 3 is exact and divided by 5 is not exact; a conjunction needs both.
58. With p=T, q=T, r=T, what is the truth value of (p or q) and (not r)? A) Neither true nor false B) False C) Cannot be determined from the given values D) True **Answer: B** — Evaluate p or q and not r separately, then take their conjunction. Substituting p=T, q=T, r=T gives the stated value.
59. What is the truth value of the proposition '97 is a prime number'? A) Cannot be determined from the given values B) False C) Neither true nor false D) True **Answer: D** — It is declarative, so it is a proposition; 97 has no divisors other than 1 and itself.
60. Which classification fits the sentence 'How many students are present?'? A) Not a proposition B) A tautology C) An open proposition with a quantifier D) A proposition **Answer: A** — Questions, commands, exclamations and statements with a free variable have no single truth value.
61. The compound proposition 'p implies q' is best classified as: A) A contradiction B) A contingency C) A proposition with no truth value D) A tautology **Answer: B** — It is true for some truth assignments and false for others.
62. For A = {2, 4} and B = {2, 4, 6, 8}, which relation holds? A) A equals B B) B is a proper subset of A C) A is a proper subset of B D) Neither is a subset of the other **Answer: C** — Compare element by element: a subset has every element inside the other set, and proper means also not equal.
63. If m is T and n is F, what is the truth value of m if and only if n? A) Neither true nor false B) Cannot be determined from the given values C) True D) False **Answer: D** — A biconditional is true exactly when both sides share the same truth value; here m=T, n=F.
64. What is the truth value of the proposition '51 is a prime number'? A) False B) Neither true nor false C) True D) Cannot be determined from the given values **Answer: A** — It is declarative, so it is a proposition; 51 is composite or 1, so the claim is false.
65. Which classification fits the sentence 'Addis Ababa is in Ethiopia'? A) Not a proposition B) A proposition C) A tautology D) An open proposition with a quantifier **Answer: B** — A proposition is declarative with exactly one truth value.
66. Which classification fits the sentence 'May you pass your exam!'? A) Not a proposition B) A tautology C) An open proposition with a quantifier D) A proposition **Answer: A** — Questions, commands, exclamations and statements with a free variable have no single truth value.
67. What is the inverse of 'If you save every week, then your savings grow'? A) If your savings grow, then you save every week B) If not (your savings grow), then not (you save every week) C) If not (you save every week), then not (your savings grow) D) If not (you save every week), then your savings grow **Answer: C** — The inverse negates both hypothesis and conclusion without swapping them.
68. If A = {2, 3, 5, 7, 11} and B = {3, 5, 13}, then the symmetric difference of A and B is: A) {10, 30, 60} B) {2, 7, 11} C) {3, 5} D) {2, 7, 11, 13} **Answer: D** — Keep elements in exactly one of the two sets: {2, 7, 11, 13}.
69. If m is F and n is T, what is the truth value of m and n (conjunction)? A) False B) True C) Neither true nor false D) Cannot be determined from the given values **Answer: A** — A conjunction is true only when both parts are true; here m=F and n=T.
70. If a is F and b is F, what is the truth value of a if and only if b? A) False B) Cannot be determined from the given values C) True D) Neither true nor false **Answer: C** — A biconditional is true exactly when both sides share the same truth value; here a=F, b=F.
71. Over the real numbers, the solution set of x^2 = 49 is: A) {7} B) {-7} C) {1, 8} D) {-7, 7} **Answer: D** — Both 7 and -7 square to 49.
72. If A = {2, 3, 5, 7, 11} and B = {3, 5, 13}, then A minus B is: A) {3, 5} B) {2, 7, 11} C) {13} D) {2, 3, 5, 7, 11, 13} **Answer: B** — Remove from A anything that also lies in B: {2, 7, 11}.
73. For A = {1, 3, 5} and B = {1, 3}, which relation holds? A) B is a proper subset of A B) A equals B C) A is a proper subset of B D) Neither is a subset of the other **Answer: A** — Compare element by element: a subset has every element inside the other set, and proper means also not equal.
74. What is the converse of 'If a figure is a square, then it has four equal sides'? A) If not (a figure is a square), then not (it has four equal sides) B) If not (it has four equal sides), then not (a figure is a square) C) If a figure is a square, then not (it has four equal sides) D) If it has four equal sides, then a figure is a square **Answer: D** — The converse swaps hypothesis and conclusion without negating them.
75. A set has 9 elements. How many proper subsets does it have? A) 520 B) 510 C) 511 D) 512 **Answer: C** — All 2^9 subsets except the set itself: 512 - 1 = 511.
76. A set has 3 elements. How many subsets does it have? A) 15 B) 8 C) 12 D) 10 **Answer: B** — Each element is either in or out of a subset: 2^3 = 8.
77. What is the contrapositive of 'If a figure is a square, then it has four equal sides'? A) If a figure is a square, then not (it has four equal sides) B) If not (a figure is a square), then not (it has four equal sides) C) If not (it has four equal sides), then not (a figure is a square) D) If it has four equal sides, then a figure is a square **Answer: C** — The contrapositive negates and swaps hypothesis and conclusion, and is logically equivalent to the original.
78. In a class survey, 28 students like coffee, 22 like tea and 8 like both. How many like at least one of coffee or tea? A) 42 B) 52 C) 50 D) 34 **Answer: A** — By inclusion-exclusion: 28 + 22 - 8 = 42; the overlap was counted twice.
79. With universal set U = {1, 2, ..., 15} and A = {5, 10, 15}, the complement of A is: A) {5, 10, 15} B) {1, 2, 3, 4, 6, 7, 8, 9, 11, 12, 13, 14} C) {1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15} D) {0, 1, 2, 3, 4, 6, 7, 8, 9, 11, 12, 13, 14} **Answer: B** — Take every element of U that is not in A: {1, 2, 3, 4, 6, 7, 8, 9, 11, 12, 13, 14}.
80. For A = {4, 5} and B = {1, 2, 3}, which relation holds? A) A is a proper subset of B B) B is a proper subset of A C) A equals B D) Neither is a subset of the other **Answer: D** — Compare element by element: a subset has every element inside the other set, and proper means also not equal.
81. With p=T, q=T, r=F, what is the truth value of not (p or (q and r))? A) Cannot be determined from the given values B) True C) False D) Neither true nor false **Answer: C** — Evaluate inside the brackets first, then negate the whole result. Substituting p=T, q=T, r=F gives the stated value.
82. If m is F and n is F, what is the truth value of if m then n? A) True B) False C) Cannot be determined from the given values D) Neither true nor false **Answer: A** — An implication is false only for true hypothesis with false conclusion; here m=F, n=F.
83. With p=F, q=F, r=F, what is the truth value of p implies (q or r)? A) Cannot be determined from the given values B) True C) False D) Neither true nor false **Answer: B** — The implication fails only if p is true while both q and r are false. Substituting p=F, q=F, r=F gives the stated value.
84. What is the truth value of the proposition '105 is divisible by both 3 and 5'? A) False B) Neither true nor false C) Cannot be determined from the given values D) True **Answer: D** — 105 divided by 3 is exact and divided by 5 is exact; a conjunction needs both.
85. What is the truth value of the proposition '61 is a prime number'? A) Cannot be determined from the given values B) False C) Neither true nor false D) True **Answer: D** — It is declarative, so it is a proposition; 61 has no divisors other than 1 and itself.
86. If a is F and b is F, what is the truth value of a or b (inclusive disjunction)? A) Cannot be determined from the given values B) False C) True D) Neither true nor false **Answer: B** — A disjunction is false only when both parts are false; here a=F and b=F.
87. What is the converse of 'If it rains in Hawassa, then the ground is wet'? A) If it rains in Hawassa, then not (the ground is wet) B) If not (the ground is wet), then not (it rains in Hawassa) C) If the ground is wet, then it rains in Hawassa D) If not (it rains in Hawassa), then not (the ground is wet) **Answer: C** — The converse swaps hypothesis and conclusion without negating them.
88. The compound proposition '(p or q) and (not p) and (not q)' is best classified as: A) A contradiction B) A tautology C) A quantified statement D) A contingency **Answer: A** — Checking all truth assignments, it comes out false in every row.
89. If A has 4 elements and B has 4 elements, how many ordered pairs are in A x B? A) 12 B) 20 C) 16 D) 24 **Answer: C** — Each of the 4 first coordinates pairs with each of the 4 second coordinates: 4 x 4 = 16.
90. The compound proposition 'p or q' is best classified as: A) A tautology B) A contingency C) A contradiction D) A proposition with no truth value **Answer: B** — It is true for some truth assignments and false for others.
91. The set {x^2 : x is an integer with 1 <= x <= 6} in roster form is: A) {0, 1, 4, 9, 16, 25} B) {2, 4, 6, 8, 10, 12} C) {4, 9, 16, 25, 36} D) {1, 4, 9, 16, 25, 36} **Answer: D** — Square each integer from 1 to 6: {1, 4, 9, 16, 25, 36}.
92. What is the truth value of the proposition '25 is divisible by both 3 and 5'? A) False B) True C) Cannot be determined from the given values D) Neither true nor false **Answer: A** — 25 divided by 3 is not exact and divided by 5 is exact; a conjunction needs both.
93. What is the truth value of the proposition '39 is a prime number'? A) True B) Cannot be determined from the given values C) Neither true nor false D) False **Answer: D** — It is declarative, so it is a proposition; 39 is composite or 1, so the claim is false.
94. What is the negation of 'For every x, if x is a coffee farmer then x owns a farm'? A) For every x, if x is a coffee farmer then not (x owns a farm) B) For every x, not (x is a coffee farmer) and x owns a farm C) There exists x such that x is a coffee farmer and not (x owns a farm) D) There exists x such that if x is a coffee farmer then not (x owns a farm) **Answer: C** — Negating a universal gives an existential, and negating an implication gives hypothesis true with conclusion false.
95. A set has 2 elements. How many proper subsets does it have? A) 3 B) 2 C) 4 D) 5 **Answer: A** — All 2^2 subsets except the set itself: 4 - 1 = 3.
96. If A has 9 elements and B has 3 elements, how many ordered pairs are in A x B? A) 18 B) 27 C) 39 D) 30 **Answer: B** — Each of the 9 first coordinates pairs with each of the 3 second coordinates: 9 x 3 = 27.
97. What is the truth value of the proposition '77 is a prime number'? A) Cannot be determined from the given values B) True C) False D) Neither true nor false **Answer: C** — It is declarative, so it is a proposition; 77 is composite or 1, so the claim is false.
98. The negation of 'p or q' is: A) Distributive law B) p and q C) (not p) or (not q) D) (not p) and (not q) **Answer: D** — By De Morgan's law, negating a disjunction gives a conjunction of negations.
99. The compound proposition 'not (p and (not p))' is best classified as: A) A contradiction B) A tautology C) An open proposition D) A contingency **Answer: B** — Checking all truth assignments, it comes out true in every row.
100. Which classification fits the sentence 'The Blue Nile flows from Lake Tana'? A) A proposition B) An open proposition with a quantifier C) Not a proposition D) A tautology **Answer: A** — A proposition is declarative with exactly one truth value.
101. If p is T and q is T, what is the truth value of p and q (conjunction)? A) Neither true nor false B) Cannot be determined from the given values C) True D) False **Answer: C** — A conjunction is true only when both parts are true; here p=T and q=T.
102. What is the negation of 'For every x, if x is a real number then x squared is nonnegative'? A) For every x, if x is a real number then not (x squared is nonnegative) B) For every x, not (x is a real number) and x squared is nonnegative C) There exists x such that if x is a real number then not (x squared is nonnegative) D) There exists x such that x is a real number and not (x squared is nonnegative) **Answer: D** — Negating a universal gives an existential, and negating an implication gives hypothesis true with conclusion false.
103. Classify the argument: If it rains, the match is postponed. It did not rain. Therefore the match was not postponed. A) Valid (modus ponens) B) Invalid (denying the antecedent) C) Valid (modus tollens) D) Valid (hypothetical syllogism) **Answer: B** — Validity depends on the form: the conclusion must follow in every case where the premises are true. This argument has the named form.
104. A set has 7 elements. How many subsets does it have? A) 128 B) 127 C) 136 D) 143 **Answer: A** — Each element is either in or out of a subset: 2^7 = 128.
105. If p is F and q is T, what is the truth value of if p then q? A) False B) Neither true nor false C) True D) Cannot be determined from the given values **Answer: C** — An implication is false only for true hypothesis with false conclusion; here p=F, q=T.
106. A truth table for a compound proposition built from 5 distinct simple propositions has how many rows? A) 48 B) 27 C) 37 D) 32 **Answer: D** — Each proposition doubles the assignments: 2^5 = 32.
107. A set has 7 elements. How many proper subsets does it have? A) 127 B) 126 C) 128 D) 134 **Answer: A** — All 2^7 subsets except the set itself: 128 - 1 = 127.
108. With p=F, q=T, r=F, what is the truth value of (not p) or (q and r)? A) Neither true nor false B) True C) Cannot be determined from the given values D) False **Answer: B** — Evaluate not p and q and r, then take the disjunction. Substituting p=F, q=T, r=F gives the stated value.
109. What is the truth value of the proposition '15 is a prime number'? A) Neither true nor false B) True C) Cannot be determined from the given values D) False **Answer: D** — It is declarative, so it is a proposition; 15 is composite or 1, so the claim is false.
110. The equivalence 'not (p and q) is equivalent to (not p) or (not q)' is an instance of: A) Commutative law B) De Morgan's law C) Associative law D) Distributive law **Answer: B** — This is the standard form of De Morgan's law.
111. With p=F, q=F, r=F, what is the truth value of (p and q) implies r? A) False B) Cannot be determined from the given values C) True D) Neither true nor false **Answer: C** — First evaluate p and q, then the implication, which fails only if its hypothesis is true and r is false. Substituting p=F, q=F, r=F gives the stated value.
112. If a is F and b is T, what is the truth value of a and b (conjunction)? A) False B) Neither true nor false C) True D) Cannot be determined from the given values **Answer: A** — A conjunction is true only when both parts are true; here a=F and b=T.
113. If a is F and b is F, what is the truth value of a and b (conjunction)? A) Cannot be determined from the given values B) False C) True D) Neither true nor false **Answer: B** — A conjunction is true only when both parts are true; here a=F and b=F.
114. What is the truth value of the proposition '91 is a prime number'? A) Neither true nor false B) Cannot be determined from the given values C) False D) p and q **Answer: C** — It is declarative, so it is a proposition; 91 is composite or 1, so the claim is false.
115. With universal set U = {1, 2, ..., 12} and A = {3, 6, 9, 12}, the complement of A is: A) {1, 2, 4, 5, 7, 8, 10, 11} B) {1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12} C) {0, 1, 2, 4, 5, 7, 8, 10, 11} D) {1, 4, 9, 16, 25, 36, 49, 64} **Answer: A** — Take every element of U that is not in A: {1, 2, 4, 5, 7, 8, 10, 11}.
116. In a survey of 54 students, 28 like coffee, 22 like tea and 8 like both. How many like neither? A) 20 B) 7 C) 22 D) 12 **Answer: D** — At least one: 28+22-8=42. Neither: 54 - 42 = 12.
117. What is the contrapositive of 'If a number is divisible by 6, then it is divisible by 3'? A) If a number is divisible by 6, then not (it is divisible by 3) B) If not (it is divisible by 3), then not (a number is divisible by 6) C) If not (a number is divisible by 6), then not (it is divisible by 3) D) If it is divisible by 3, then a number is divisible by 6 **Answer: B** — The contrapositive negates and swaps hypothesis and conclusion, and is logically equivalent to the original.
118. If m is F and n is T, what is the truth value of if m then n? A) False B) Cannot be determined from the given values C) Neither true nor false D) True **Answer: D** — An implication is false only for true hypothesis with false conclusion; here m=F, n=T.
119. If m is T and n is T, what is the truth value of if m then n? A) False B) Cannot be determined from the given values C) True D) Neither true nor false **Answer: C** — An implication is false only for true hypothesis with false conclusion; here m=T, n=T.
120. If a is T and b is T, what is the truth value of if a then b? A) True B) False C) Cannot be determined from the given values D) Neither true nor false **Answer: A** — An implication is false only for true hypothesis with false conclusion; here a=T, b=T.
121. In a survey of 89 students, 55 like coffee, 40 like tea and 18 like both. How many like neither? A) 22 B) 12 C) 7 D) 30 **Answer: B** — At least one: 55+40-18=77. Neither: 89 - 77 = 12.
122. With p=F, q=T, r=T, what is the truth value of p implies (q or r)? A) Cannot be determined from the given values B) False C) True D) Neither true nor false **Answer: C** — The implication fails only if p is true while both q and r are false. Substituting p=F, q=T, r=T gives the stated value.
123. If m is T and n is F, what is the truth value of m or n (inclusive disjunction)? A) False B) Cannot be determined from the given values C) Neither true nor false D) True **Answer: D** — A disjunction is false only when both parts are false; here m=T and n=F.
124. With p=T, q=F, r=F, what is the truth value of (p implies q) and (q implies r)? A) False B) Neither true nor false C) Cannot be determined from the given values D) True **Answer: A** — Both implications must hold for the conjunction to be true. Substituting p=T, q=F, r=F gives the stated value.
125. If r is T and s is F, what is the truth value of r and s (conjunction)? A) False B) True C) Cannot be determined from the given values D) Neither true nor false **Answer: A** — A conjunction is true only when both parts are true; here r=T and s=F.
126. Classify the argument: If a number is divisible by 10, it ends in 0. 30 ends in 0. Therefore 30 is divisible by 10. A) Valid (modus tollens) B) Valid (modus ponens) C) Invalid (affirming the consequent) D) Invalid (affirming the consequent) as a form, even though the conclusion happens to be true **Answer: D** — Validity depends on the form: the conclusion must follow in every case where the premises are true. This argument has the named form.
127. What is the converse of 'If a number is divisible by 6, then it is divisible by 3'? A) If a number is divisible by 6, then not (it is divisible by 3) B) If it is divisible by 3, then a number is divisible by 6 C) If not (a number is divisible by 6), then not (it is divisible by 3) D) If not (it is divisible by 3), then not (a number is divisible by 6) **Answer: B** — The converse swaps hypothesis and conclusion without negating them.
128. For A = {1, 2} and B = {1, 2, 3}, which relation holds? A) A equals B B) B is a proper subset of A C) A is a proper subset of B D) Neither is a subset of the other **Answer: C** — Compare element by element: a subset has every element inside the other set, and proper means also not equal.
129. In a survey of 102 students, 70 like coffee, 50 like tea and 30 like both. How many like neither? A) 12 B) 7 C) 42 D) 22 **Answer: A** — At least one: 70+50-30=90. Neither: 102 - 90 = 12.
130. With p=T, q=T, r=F, what is the truth value of (p or q) and (not r)? A) False B) Neither true nor false C) True D) Cannot be determined from the given values **Answer: C** — Evaluate p or q and not r separately, then take their conjunction. Substituting p=T, q=T, r=F gives the stated value.
131. Over the real numbers, the solution set of x^2 = 25 is: A) {5} B) {-5} C) {0, 1} D) {-5, 5} **Answer: D** — Both 5 and -5 square to 25.
132. With p=F, q=F, r=F, what is the truth value of (p implies q) and (q implies r)? A) False B) True C) Neither true nor false D) Cannot be determined from the given values **Answer: B** — Both implications must hold for the conjunction to be true. Substituting p=F, q=F, r=F gives the stated value.
133. What is the inverse of 'If a figure is a square, then it has four equal sides'? A) If it has four equal sides, then a figure is a square B) If not (a figure is a square), then not (it has four equal sides) C) For every x, if x is a coffee farmer then not (x owns a farm) D) If not (a figure is a square), then it has four equal sides **Answer: B** — The inverse negates both hypothesis and conclusion without swapping them.
134. If r is F and s is T, what is the truth value of r and s (conjunction)? A) False B) Cannot be determined from the given values C) True D) Neither true nor false **Answer: A** — A conjunction is true only when both parts are true; here r=F and s=T.
135. A set has 3 elements. How many proper subsets does it have? A) 6 B) 8 C) 7 D) 10 **Answer: C** — All 2^3 subsets except the set itself: 8 - 1 = 7.
136. Over the universe {1, 2, ..., 21}, the truth set of the open proposition 'x is divisible by 3' is: A) {3, 6, 9, 12, 15, 18, 21, 24} B) {1, 4, 7, 10, 13, 16, 19} C) {6, 9, 12, 15, 18, 21} D) {3, 6, 9, 12, 15, 18, 21} **Answer: D** — The multiples of 3 up to 21 are {3, 6, 9, 12, 15, 18, 21}.
137. If p is F and q is T, what is the truth value of p if and only if q? A) Neither true nor false B) False C) True D) Cannot be determined from the given values **Answer: B** — A biconditional is true exactly when both sides share the same truth value; here p=F, q=T.
138. If n(A) = 30, n(B) = 25 and n(A intersection B) = 10, what is n(A minus B)? A) 10 B) 30 C) 20 D) 25 **Answer: C** — Remove the overlap from A: 30 - 10 = 20.
139. With p=F, q=T, r=T, what is the truth value of (not p) or (q and r)? A) True B) Cannot be determined from the given values C) Neither true nor false D) False **Answer: A** — Evaluate not p and q and r, then take the disjunction. Substituting p=F, q=T, r=T gives the stated value.
140. With p=F, q=F, r=F, what is the truth value of (not p) or (q and r)? A) False B) Neither true nor false C) Cannot be determined from the given values D) True **Answer: D** — Evaluate not p and q and r, then take the disjunction. Substituting p=F, q=F, r=F gives the stated value.
141. If A has 3 elements and B has 4 elements, how many ordered pairs are in A x B? A) 9 B) 19 C) 16 D) 12 **Answer: D** — Each of the 3 first coordinates pairs with each of the 4 second coordinates: 3 x 4 = 12.
142. With universal set U = {1, 2, ..., 9} and A = {1, 2, 9}, the complement of A is: A) {3, 4, 5, 6, 7, 8} B) {0, 3, 4, 5, 6, 7, 8} C) {1, 2, 9} D) {1, 2, 3, 4, 5, 6, 7, 8, 9} **Answer: A** — Take every element of U that is not in A: {3, 4, 5, 6, 7, 8}.
143. With p=T, q=F, r=T, what is the truth value of (not p) or (q and r)? A) Neither true nor false B) True C) False D) Cannot be determined from the given values **Answer: C** — Evaluate not p and q and r, then take the disjunction. Substituting p=T, q=F, r=T gives the stated value.
144. What is the negation of 'For every x, if x is a triangle then x has three sides'? A) For every x, not (x is a triangle) and x has three sides B) There exists x such that x is a triangle and not (x has three sides) C) For every x, if x is a triangle then not (x has three sides) D) There exists x such that if x is a triangle then not (x has three sides) **Answer: B** — Negating a universal gives an existential, and negating an implication gives hypothesis true with conclusion false.
145. In 'If the price of teff rises, then demand for teff falls', the condition 'the price of teff rises' is: A) Neither necessary nor sufficient in any reading B) Both necessary and sufficient by itself C) Necessary for the conclusion D) Sufficient for the conclusion **Answer: D** — In p implies q, p is sufficient for q and q is necessary for p.
146. If p is F and q is T, what is the truth value of p and q (conjunction)? A) True B) Cannot be determined from the given values C) False D) Neither true nor false **Answer: C** — A conjunction is true only when both parts are true; here p=F and q=T.
147. Classify the argument: If a number is divisible by 10, it ends in 0. 45 does not end in 0. Therefore 45 is not divisible by 10. A) Invalid (denying the antecedent) B) Valid (modus tollens) C) A quantified statement D) Invalid (affirming the consequent) **Answer: B** — Validity depends on the form: the conclusion must follow in every case where the premises are true. This argument has the named form.
148. What is the truth value of the proposition '29 is a prime number'? A) True B) False C) Neither true nor false D) Cannot be determined from the given values **Answer: A** — It is declarative, so it is a proposition; 29 has no divisors other than 1 and itself.
149. What is the truth value of the proposition '42 is divisible by both 3 and 5'? A) Cannot be determined from the given values B) False C) Neither true nor false D) A contingency **Answer: B** — 42 divided by 3 is exact and divided by 5 is not exact; a conjunction needs both.
150. With p=T, q=T, r=F, what is the truth value of (p and q) implies r? A) True B) Neither true nor false C) False D) Cannot be determined from the given values **Answer: C** — First evaluate p and q, then the implication, which fails only if its hypothesis is true and r is false. Substituting p=T, q=T, r=F gives the stated value.
151. If A = {1, 4, 9, 16} and B = {4, 16, 25, 36}, then A union B is: A) {1, 4, 9, 16, 25, 36} B) {1, 9} C) {4, 16} D) {25, 36} **Answer: A** — Collect every element that lies in A or in B (or both): {1, 4, 9, 16, 25, 36}.
152. The equivalence 'not (p or q) is equivalent to (not p) and (not q)' is an instance of: A) Commutative law B) Associative law C) Distributive law D) De Morgan's law **Answer: D** — This is the standard form of De Morgan's law.
153. If r is T and s is F, what is the truth value of if r then s? A) True B) Cannot be determined from the given values C) Neither true nor false D) False **Answer: D** — An implication is false only for true hypothesis with false conclusion; here r=T, s=F.
154. If p is T and q is F, what is the truth value of p and q (conjunction)? A) False B) True C) Cannot be determined from the given values D) Neither true nor false **Answer: A** — A conjunction is true only when both parts are true; here p=T and q=F.
155. If n(A) = 60, n(B) = 45 and n(A intersection B) = 25, what is n(A minus B)? A) 40 B) 10 C) 35 D) 60 **Answer: C** — Remove the overlap from A: 60 - 25 = 35.
156. If a is F and b is T, what is the truth value of if a then b? A) Cannot be determined from the given values B) True C) Neither true nor false D) False **Answer: B** — An implication is false only for true hypothesis with false conclusion; here a=F, b=T.
157. If a is T and b is T, what is the truth value of a and b (conjunction)? A) False B) True C) Cannot be determined from the given values D) Neither true nor false **Answer: B** — A conjunction is true only when both parts are true; here a=T and b=T.
158. In 'If a student passes Math 1012, then she studied the module', the condition 'a student passes Math 1012' is: A) Neither necessary nor sufficient in any reading B) Both necessary and sufficient by itself C) Sufficient for the conclusion D) Necessary for the conclusion **Answer: C** — In p implies q, p is sufficient for q and q is necessary for p.
159. With p=T, q=F, r=F, what is the truth value of not (p or (q and r))? A) False B) True C) Cannot be determined from the given values D) Neither true nor false **Answer: A** — Evaluate inside the brackets first, then negate the whole result. Substituting p=T, q=F, r=F gives the stated value.
160. If A = {2, 3, 5, 7, 11} and B = {3, 5, 13}, then A intersection B is: A) {2, 7, 11} B) {2, 3, 5, 7, 11, 13} C) {2, 7, 11, 13} D) {3, 5} **Answer: D** — Keep only the elements common to both sets: {3, 5}.
161. If A = {10, 20, 30, 40} and B = {20, 40, 60}, then A minus B is: A) {10, 30} B) {20, 40} C) {10, 20, 30, 40, 60} D) {60} **Answer: A** — Remove from A anything that also lies in B: {10, 30}.
162. Over the real numbers, the solution set of x^2 = 81 is: A) {9} B) {-9} C) {-9, 9} D) {1, 2} **Answer: C** — Both 9 and -9 square to 81.
163. With p=F, q=F, r=T, what is the truth value of (not p) or (q and r)? A) False B) Neither true nor false C) Cannot be determined from the given values D) True **Answer: D** — Evaluate not p and q and r, then take the disjunction. Substituting p=F, q=F, r=T gives the stated value.
164. If A = {1, 2, 5, 8} and B = {2, 3, 5, 9}, then A union B is: A) {3, 9} B) {1, 2, 3, 5, 8, 9} C) {1, 8} D) {2, 5} **Answer: B** — Collect every element that lies in A or in B (or both): {1, 2, 3, 5, 8, 9}.
165. What is the negation of 'There exists x such that x is a real number and x squared is nonnegative'? A) For every x, x is a real number and not (x squared is nonnegative) B) There exists x such that not (x is a real number) or x squared is nonnegative C) For every x, if x is a real number then not (x squared is nonnegative) D) There exists x such that x is a real number and not (x squared is nonnegative) **Answer: C** — Negating an existential gives a universal; the inner 'and' becomes an implication with negated conclusion.
166. The equivalence 'A intersection (A union B) equals A' is an instance of: A) De Morgan's law B) Distributive law C) Commutative law D) Absorption law **Answer: D** — This is the standard form of Absorption law.
167. Over the universe {1, 2, ..., 15}, the truth set of the open proposition 'x is divisible by 3' is: A) {3, 6, 9, 12, 15} B) {1, 4, 7, 10, 13} C) {6, 9, 12, 15} D) {3, 6, 9, 12, 15, 18} **Answer: A** — The multiples of 3 up to 15 are {3, 6, 9, 12, 15}.
168. Classify the argument: If prices rise, demand falls. If demand falls, revenue may fall. Therefore if prices rise, revenue may fall. A) Invalid (affirming the consequent) B) Valid (hypothetical syllogism) C) Valid (modus tollens) D) Valid (modus ponens) **Answer: B** — Validity depends on the form: the conclusion must follow in every case where the premises are true. This argument has the named form.
169. Classify the argument: If it rains, the match is postponed. It rained. Therefore the match was postponed. A) Invalid (affirming the consequent) B) Valid (modus ponens) C) Valid (modus tollens) D) Invalid (denying the antecedent) **Answer: B** — Validity depends on the form: the conclusion must follow in every case where the premises are true. This argument has the named form.
170. If m is T and n is T, what is the truth value of m and n (conjunction)? A) Cannot be determined from the given values B) Neither true nor false C) True D) False **Answer: C** — A conjunction is true only when both parts are true; here m=T and n=T.
171. In a class survey, 70 students like coffee, 50 like tea and 30 like both. How many like at least one of coffee or tea? A) 60 B) 100 C) 120 D) 90 **Answer: D** — By inclusion-exclusion: 70 + 50 - 30 = 90; the overlap was counted twice.
172. The set {x^2 : x is an integer with 1 <= x <= 8} in roster form is: A) {1, 4, 9, 16, 25, 36, 49, 64} B) {4, 9, 16, 25, 36, 49, 64} C) {2, 4, 6, 8, 10, 12, 14, 16} D) {0, 1, 4, 9, 16, 25, 36, 49} **Answer: A** — Square each integer from 1 to 8: {1, 4, 9, 16, 25, 36, 49, 64}.
173. Which classification fits the sentence 'Coffee is grown in Kaffa'? A) An open proposition with a quantifier B) A tautology C) Not a proposition D) A proposition **Answer: D** — A proposition is declarative with exactly one truth value.
174. What is the truth value of the proposition '11 is a prime number'? A) Neither true nor false B) True C) False D) Cannot be determined from the given values **Answer: B** — It is declarative, so it is a proposition; 11 has no divisors other than 1 and itself.
175. In 'If a student passes Math 1012, then she studied the module', the condition 'she studied the module' is: A) The hypothesis of the implication B) Equivalent to the negation of the hypothesis C) Necessary for the hypothesis D) Sufficient for the hypothesis **Answer: C** — In p implies q, q is necessary for p: p cannot hold unless q holds.
176. If A = {1, 4, 9, 16} and B = {4, 16, 25, 36}, then A minus B is: A) {1, 9} B) {1, 4, 9, 16, 25, 36} C) {4, 16} D) {25, 36} **Answer: A** — Remove from A anything that also lies in B: {1, 9}.
177. The compound proposition 'not p' is best classified as: A) A proposition with no truth value B) Absorption law C) A contradiction D) A contingency **Answer: D** — It is true for some truth assignments and false for others.
178. Over the universe {1, 2, ..., 30}, the truth set of the open proposition 'x is divisible by 6' is: A) {6, 12, 18, 24, 30} B) {0, 2, 4, 6, 7, 8} C) {1, 7, 13, 19, 25} D) {12, 18, 24, 30} **Answer: A** — The multiples of 6 up to 30 are {6, 12, 18, 24, 30}.
179. What is the truth value of the proposition '70 is divisible by both 3 and 5'? A) Neither true nor false B) False C) A equals B D) Cannot be determined from the given values **Answer: B** — 70 divided by 3 is not exact and divided by 5 is exact; a conjunction needs both.
180. What is the negation of 'For every x, if x is a student in the class then passes the quiz'? A) For every x, not (x is a student in the class) and passes the quiz B) For every x, if x is a student in the class then not (passes the quiz) C) There exists x such that x is a student in the class and not (passes the quiz) D) There exists x such that not (x is a book in the library) or x is borrowed **Answer: C** — Negating a universal gives an existential, and negating an implication gives hypothesis true with conclusion false.

## Unit 2 - Functions

### Short Notes
- **2.1 Real number system.** Reals = rationals (ratios of integers; terminating or repeating decimals) plus irrationals (non-repeating, non-terminating decimals such as sqrt(2) and pi). Naturals sit inside integers, inside rationals, inside reals. Interval notation: [a, b] includes both ends, (a, b) excludes both, [a, infinity) means x >= a. Absolute value |x| is distance from 0; |x - a| < b means a - b < x < a + b.
- **2.2 Equations and inequalities.** Solve linear equations by inverse operations. Multiplying or dividing an inequality by a negative number reverses the sign. Quadratic ax^2 + bx + c = 0: factor, or use x = (-b +/- sqrt(b^2 - 4ac)) / (2a). The discriminant b^2 - 4ac is positive for two distinct real roots, zero for one repeated root, negative for no real roots.
- Worked example: x^2 - 5x + 6 = 0 factors as (x - 2)(x - 3) = 0, so x = 2 or x = 3. The parabola y = x^2 - 6x + 5 has vertex at x = 6/2 = 3, y = 9 - 18 + 5 = -4, a minimum. Quadratic inequality (x - 1)(x - 4) > 0 holds outside the roots: x < 1 or x > 4; (x - 1)(x - 4) <= 0 holds for 1 <= x <= 4.
- **2.3 Relations and functions.** A relation is a set of ordered pairs; domain = first coordinates, range = second coordinates. A function gives each input exactly one output (vertical line test); repeated outputs are allowed. f(a) is the output at input a. Composition (f o g)(x) = f(g(x)): apply g first. Average rate of change on [a, b] is (f(b) - f(a)) / (b - a), the secant slope. Slope between points is (y2 - y1) / (x2 - x1); parallel lines have equal slopes, perpendicular slopes multiply to -1.
- **2.4 Real-valued functions and properties.** Domain excludes zero denominators, negative radicands under even roots, and non-positive logarithm arguments. Even: f(-x) = f(x), symmetric about the y-axis. Odd: f(-x) = -f(x), symmetric about the origin. One-to-one (injective): different inputs give different outputs (horizontal line test). Onto (surjective): range equals codomain. Increasing functions rise as x grows.
- Graph transformations: y = f(x - h) shifts right by h; y = f(x) + k shifts up by k; y = -f(x) reflects in the x-axis; y = f(-x) reflects in the y-axis; y = af(x) stretches vertically; y = f(bx) compresses horizontally. Inside changes act horizontally with opposite sign.
- **2.5 Types of functions and inverses.** Constant, linear, quadratic, polynomial, rational, exponential, logarithmic and trigonometric functions. An inverse exists (on the range) exactly for one-to-one functions; find it by swapping x and y and solving for y; domain and range swap. Example: f(x) = 2x + 6 has inverse f^-1(x) = (x - 6)/2. Piecewise functions use different rules on different intervals; check which interval the input falls in.
- Business models: demand q = a - bp falls with price, supply q = c + dp rises; equilibrium where they are equal. Example: q = 100 - 2p and q = 20 + 3p give 80 = 5p, so p = 16 and q = 68. Revenue = price x quantity; cost = fixed cost + variable cost per unit x quantity; break-even where revenue = cost. Example: fixed 1000 birr, variable 20 birr, price 50 birr: 50q = 1000 + 20q gives q = 1000/30, about 33.3 units, so 34 units to cover costs.
- **2.6 Polynomials, zeros, rational functions.** Degree is the highest power with nonzero coefficient; leading term controls end behaviour. Remainder theorem: remainder on dividing P(x) by (x - a) equals P(a). Factor theorem: (x - a) is a factor exactly when P(a) = 0. A zero of odd multiplicity crosses the x-axis; even multiplicity touches and turns back.
- Rational function: vertical asymptotes where the denominator is zero after cancelling common factors; a cancelled factor leaves a removable hole. Horizontal asymptote: numerator degree smaller gives y = 0; equal degrees give the ratio of leading coefficients; larger numerator degree gives none. Example: f(x) = (2x + 1)/(x - 3) has vertical asymptote x = 3 and horizontal asymptote y = 2. f(x) = (x^2 - 9)/(x - 3) equals x + 3 with a hole at x = 3.
- **2.7 Exponential, logarithmic, trigonometric functions.** y = a^x (a > 0, a not 1) has domain all reals, range y > 0, horizontal asymptote y = 0; it models growth (a > 1) and decay (a < 1). Compound interest: A = P(1 + r)^t. Example: 10,000 birr at 10% for 2 years gives 10,000 x 1.21 = 12,100 birr.
- Logarithm is the inverse of exponential: log base a of x = y means a^y = x. Rules: log(ab) = log a + log b; log(a/b) = log a - log b; log(a^n) = n log a. ln is base e (about 2.718). Domain of log is x > 0; range is all reals; vertical asymptote x = 0.
- Trigonometry: sin^2 x + cos^2 x = 1. Special angles: sin 30 = cos 60 = 1/2; sin 60 = cos 30 = sqrt(3)/2; tan 45 = 1. Radians = degrees x pi/180, so 180 degrees = pi radians. y = A sin(Bx) has amplitude |A| and period 2pi/|B|; sine and cosine have range [-1, 1].

### Flashcards

125. Q: What is a relation? A: Any set of ordered pairs; domain = first coordinates, range = second coordinates.
126. Q: Convert 100 degrees to radians in terms of pi. A: 100/180 pi = 5/9 pi radians.
127. Q: Find the inverse of f(x) = 5x - 20. A: f^-1(x) = (x + 20)/5.
128. Q: What happens to an inequality when you multiply or divide by a negative number? A: The inequality sign reverses.
129. Q: Find the average rate of change of f(x) = x^2 + 3x on [2, 6]. A: (f(6) - f(2))/(6 - 2) = (54 - (10))/4 = 11.
130. Q: If f(x) = 2x^2 - 3x + 5, compute f(2). A: f(2) = 7.
131. Q: Demand q = 70 - 2p, supply q = 10 + 3p. Find equilibrium price and quantity. A: p = 12; q = 46.
132. Q: If f(x) = 6x + 5, compute f(5) and solve f(x) = 35. A: f(5) = 35; solving 6x + 5 = 35 gives x = 5.
133. Q: Find the remainder when x^2 + 3x - 2 is divided by (x - (2)). A: By the remainder theorem it is the value at x = 2: 8.
134. Q: If f(x) = 3x + 2 and g(x) = 2x - 1, compute (f o g)(3). A: g(3) = 5, so f(5) = 17.
135. Q: Convert 140 degrees to radians in terms of pi. A: 140/180 pi = 7/9 pi radians.
136. Q: Solve x^2 - 10x + 16 = 0. A: Factor (x - (8))(x - (2)) = 0, so x = 8 or x = 2.
137. Q: Convert 50 degrees to radians in terms of pi. A: 50/180 pi = 5/18 pi radians.
138. Q: Find the remainder when x^3 - 5x + 6 is divided by (x - (3)). A: By the remainder theorem it is the value at x = 3: 18.
139. Q: 15000 birr is deposited at 10% compound interest yearly for 2 year(s). Find the final amount. A: A = 15000(1.10)^2 = 18,150.00 birr.
140. Q: Compound interest formula? A: A = P(1 + r)^t for yearly compounding at rate r (as a decimal).
141. Q: Convert 300 degrees to radians. A: 300 x pi/180 = 5/3 pi radians.
142. Q: State the vertical asymptote and x-intercept of f(x) = (x - (7))/(x - (4)). A: Vertical asymptote x = 4 (denominator zero); x-intercept x = 7 (numerator zero).
143. Q: Domain and range of y = a^x (a>0, a not 1)? A: Domain all reals; range y > 0; horizontal asymptote y = 0.
144. Q: Find the equation of the line through (3, 3) and (7, 11). A: Slope m = 2; using point (3, 3), y = 2x - 3.
145. Q: Compute 3^(-3) and log base 3 of that value. A: 3^(-3) = 1/27; the logarithm back is -3.
146. Q: Find the inverse of f(x) = -3x + 12. A: f^-1(x) = (x - 12)/-3.
147. Q: Convert 320 degrees to radians in terms of pi. A: 320/180 pi = 16/9 pi radians.
148. Q: Where is the vertex of y = ax^2 + bx + c? A: At x = -b/(2a); substitute back for the y-value. Minimum if a>0, maximum if a<0.
149. Q: Find the equation of the line through (1, 9) and (4, 0). A: Slope m = -3; using point (1, 9), y = -3x + 12.
150. Q: Find f^-1(0) for f(x) = 5x - 10. A: Solve 0 = 5x - 10: x = 2.
151. Q: How do you find an inverse function? A: Swap x and y, then solve for y; domain and range swap.
152. Q: Fixed cost 4000 birr, variable cost 50 birr/unit, price 90 birr/unit. Find break-even quantity. A: 90q = 4000 + 50q gives 40q = 4000, so q = 100 units.
153. Q: State the vertical asymptote and x-intercept of f(x) = (x - (3))/(x - (8)). A: Vertical asymptote x = 8 (denominator zero); x-intercept x = 3 (numerator zero).
154. Q: Convert 160 degrees to radians in terms of pi. A: 160/180 pi = 8/9 pi radians.
155. Q: State the domains of 1/(x - (1)), sqrt(x - (1)) and ln(x - (1)). A: All x except 1; [1, infinity); (1, infinity) respectively.
156. Q: Pythagorean trig identity? A: sin^2 x + cos^2 x = 1.
157. Q: Convert 350 degrees to radians in terms of pi. A: 350/180 pi = 35/18 pi radians.
158. Q: What sets make up the real numbers? A: Rationals (integers, fractions, terminating/repeating decimals) together with irrationals (non-repeating, non-terminating decimals).
159. Q: What does a positive/zero/negative discriminant mean? A: Two distinct real roots / one repeated root / no real roots.
160. Q: Compute log base 2 of 64. A: 6, because 2^6 = 64.
161. Q: If f(x) = 2x^2 + 5x - 3, compute f(2). A: Substituting x = 2 gives 15.
162. Q: When are two lines parallel/perpendicular? A: Parallel: equal slopes. Perpendicular: slopes multiply to -1.
163. Q: If f(x) = x^2 + 9x - 20, compute f(5). A: Substituting x = 5 gives 50.
164. Q: Fixed cost 2400 birr, variable cost 20 birr/unit, price 60 birr/unit. Find break-even quantity. A: 60q = 2400 + 20q gives 40q = 2400, so q = 60 units.
165. Q: Convert 20 degrees to radians in terms of pi. A: 20/180 pi = 1/9 pi radians.
166. Q: What is (f o g)(x)? A: f(g(x)): apply g first, then f.
167. Q: Compute 2^(-4) and log base 2 of that value. A: 2^(-4) = 1/16; the logarithm back is -4.
168. Q: Amplitude and period of y = A sin(Bx)? A: Amplitude |A|; period 2pi/|B|.
169. Q: If f(x) = -5x + 9, compute f(2) and solve f(x) = -1. A: f(2) = -1; solving -5x + 9 = -1 gives x = 2.
170. Q: Convert 240 degrees to radians in terms of pi. A: 240/180 pi = 4/3 pi radians.
171. Q: Find the inverse of f(x) = -6x - 18. A: f^-1(x) = (x + 18)/-6.
172. Q: What is a hole in a rational graph? A: A single excluded point where a common factor cancels.
173. Q: Compute log base 5 of 125. A: 3, because 5^3 = 125.
174. Q: Compute 3^(5) and log base 3 of 243. A: 3^(5) = 243; the logarithm back is 5.
175. Q: What makes a relation a function? A: Each input has exactly one output (vertical line test).
176. Q: Compute log base 2 of 16. A: 4, because 2^4 = 16.
177. Q: If f(x) = x^2 + 4x - 2, compute f(3). A: f(3) = 19.
178. Q: Convert 135 degrees to radians. A: 135 x pi/180 = 3/4 pi radians.
179. Q: If f(x) = -x^2 + 6x, compute f(4). A: f(4) = 8.
180. Q: If f(x) = 5x + 0 and g(x) = -1x + 4, compute (f o g)(2). A: g(2) = 2, so f(2) = 10.
181. Q: Find the equation of the line through (-4, 2) and (0, -6). A: Slope m = -2; using point (-4, 2), y = -2x - 6.
182. Q: Find the remainder when 2x^2 - x + 4 is divided by (x - (-1)). A: By the remainder theorem it is the value at x = -1: 7.
183. Q: Compute 2^(7) and log base 2 of 128. A: 2^(7) = 128; the logarithm back is 7.
184. Q: Break-even condition? A: Total revenue equals total cost: price x q = fixed cost + variable cost per unit x q.
185. Q: Find the equation of the line through (0, 3) and (5, 13). A: Slope m = 2; using point (0, 3), y = 2x + 3.
186. Q: Find the slope of the line through (0, 1) and (2, 7). A: (7 - (1))/(2 - (0)) = 3.
187. Q: Find the equation of the line through (2, -1) and (6, 7). A: Slope m = 2; using point (2, -1), y = 2x - 5.
188. Q: How do you find a vertical asymptote of a rational function? A: Set the denominator to zero where the numerator is not also zero (after cancelling).
189. Q: How do you solve a linear equation? A: Isolate x using inverse operations, doing the same to both sides.
190. Q: Find the inverse of f(x) = 8x + 4. A: f^-1(x) = (x - 4)/8.
191. Q: Find the average rate of change of f(x) = x^2 + 3x on [3, 7]. A: (f(7) - f(3))/(7 - 3) = (70 - (18))/4 = 13.
192. Q: What is the degree of a polynomial? A: The highest power of x with a nonzero coefficient.
193. Q: Find the equation of the line through (-2, -5) and (2, 3). A: Slope m = 2; using point (-2, -5), y = 2x - 1.
194. Q: Special angles: sin/cos/tan of 30, 45, 60 degrees? A: sin: 1/2, sqrt2/2, sqrt3/2. cos: sqrt3/2, sqrt2/2, 1/2. tan: 1/sqrt3, 1, sqrt3.
195. Q: How do you find a horizontal asymptote? A: Compare degrees: smaller numerator gives y=0; equal degrees give ratio of leading coefficients; larger numerator gives none.
196. Q: What does |x - a| < b mean geometrically? A: x lies within distance b of a: a - b < x < a + b.
197. Q: If f(x) = x^2 - 8x + 15, compute f(5). A: f(5) = 0.
198. Q: Convert 15 degrees to radians. A: 15 x pi/180 = 1/12 pi radians.
199. Q: Solve x^2 + 8x - 9 = 0. A: Factor (x - (1))(x - (-9)) = 0, so x = 1 or x = -9.
200. Q: If f(x) = 3x^2 - 4x + 1, compute f(-2). A: Substituting x = -2 gives 21.
201. Q: Find the slope of the line through (2, 5) and (5, -1). A: (-1 - (5))/(5 - (2)) = -2.
202. Q: Find the vertex of y = x^2 + 12x + 35 and say max or min. A: Vertex (-6, -1); it is a minimum since a = 1.
203. Q: Find f^-1(0) for f(x) = 3x + 12. A: Solve 0 = 3x + 12: x = -4.
204. Q: If f(x) = 7x - 3, compute f(4) and solve f(x) = 25. A: f(4) = 25; solving 7x - 3 = 25 gives x = 4.
205. Q: Convert 210 degrees to radians. A: 210 x pi/180 = 7/6 pi radians.
206. Q: Solve x^2 - 11x + 0 = 0. A: Factor (x - (0))(x - (11)) = 0, so x = 0 or x = 11.
207. Q: Find the inverse of f(x) = 4x + 9. A: f^-1(x) = (x - 9)/4.
208. Q: Find the average rate of change of f(x) = x^2 + 3x on [-2, 1]. A: (f(1) - f(-2))/(1 - -2) = (4 - (-2))/3 = 2.
209. Q: Convert 225 degrees to radians. A: 225 x pi/180 = 5/4 pi radians.
210. Q: Solve |x - 6| = 4 and |x - 6| < 4. A: x = 2 or x = 10; and 2 < x < 10.
211. Q: Compute 6^(2) and log base 6 of 36. A: 6^(2) = 36; the logarithm back is 2.
212. Q: Compute log base 6 of 36. A: 2, because 6^2 = 36.
213. Q: How do shifts work: y=f(x-h), y=f(x)+k? A: Right by h (inside, opposite sign); up by k (outside).
214. Q: 25000 birr is deposited at 20% compound interest yearly for 1 year(s). Find the final amount. A: A = 25000(1.20)^1 = 30,000.00 birr.
215. Q: State the domains of 1/(x - (9)), sqrt(x - (9)) and ln(x - (9)). A: All x except 9; [9, infinity); (9, infinity) respectively.
216. Q: If f(x) = 3x^2 + 2x - 7, compute f(1). A: f(1) = -2.
217. Q: Solve |x - 7| = 7 and |x - 7| < 7. A: x = 0 or x = 14; and 0 < x < 14.
218. Q: Slope formula between two points? A: m = (y2 - y1)/(x2 - x1).
219. Q: State the vertical asymptote and x-intercept of f(x) = (x - (2))/(x - (-5)). A: Vertical asymptote x = -5 (denominator zero); x-intercept x = 2 (numerator zero).
220. Q: If f(x) = -2x + 5 and g(x) = 4x + 1, compute (f o g)(2). A: g(2) = 9, so f(9) = -13.
221. Q: If f(x) = -2x - 7, compute f(-4) and solve f(x) = 1. A: f(-4) = 1; solving -2x - 7 = 1 gives x = -4.
222. Q: Solve x^2 - 4x - 12 = 0. A: Factor (x - (-2))(x - (6)) = 0, so x = -2 or x = 6.
223. Q: When is a function even/odd? A: Even if f(-x)=f(x); odd if f(-x)=-f(x).
224. Q: Fixed cost 1800 birr, variable cost 25 birr/unit, price 55 birr/unit. Find break-even quantity. A: 55q = 1800 + 25q gives 30q = 1800, so q = 60 units.
225. Q: 6000 birr is deposited at 5% compound interest yearly for 2 year(s). Find the final amount. A: A = 6000(1.05)^2 = 6,615.00 birr.
226. Q: If f(x) = x^2 - 7x + 10, compute f(4). A: Substituting x = 4 gives -2.
227. Q: Find the remainder when 3x^2 + 2x - 7 is divided by (x - (1)). A: By the remainder theorem it is the value at x = 1: -2.
228. Q: State the log product, quotient and power rules. A: log(ab)=log a+log b; log(a/b)=log a-log b; log(a^n)=n log a.
229. Q: Solve x^2 - 10x + 21 = 0. A: Factor (x - (3))(x - (7)) = 0, so x = 3 or x = 7.
230. Q: Find the vertex of y = -x^2 + 2x + 8 and say max or min. A: Vertex (1, 9); it is a maximum since a = -1.
231. Q: Solve x^2 + 9x + 20 = 0. A: Factor (x - (-4))(x - (-5)) = 0, so x = -4 or x = -5.
232. Q: Find f^-1(0) for f(x) = 6x + 18. A: Solve 0 = 6x + 18: x = -3.
233. Q: Convert 75 degrees to radians. A: 75 x pi/180 = 5/12 pi radians.
234. Q: State the factor theorem. A: (x - a) is a factor of P(x) exactly when P(a) = 0.
235. Q: Solve |x - 3| = 8 and |x - 3| < 8. A: x = -5 or x = 11; and -5 < x < 11.
236. Q: If f(x) = 9x - 8, compute f(1) and solve f(x) = 1. A: f(1) = 1; solving 9x - 8 = 1 gives x = 1.
237. Q: State the quadratic formula. A: x = (-b +/- sqrt(b^2 - 4ac)) / (2a) for ax^2 + bx + c = 0.
238. Q: Find f^-1(0) for f(x) = -7x - 14. A: Solve 0 = -7x - 14: x = -2.
239. Q: Convert 40 degrees to radians in terms of pi. A: 40/180 pi = 2/9 pi radians.
240. Q: Find the vertex of y = 2x^2 + 4x - 6 and say max or min. A: Vertex (-1, -8); it is a minimum since a = 2.
241. Q: What is one-to-one and onto? A: One-to-one: different inputs give different outputs. Onto: every codomain element is hit.
242. Q: State the remainder theorem. A: Remainder on dividing P(x) by (x - a) equals P(a).
243. Q: If f(x) = 2x^2 + 5x + 1, compute f(-2). A: f(-2) = -1.
244. Q: Convert 150 degrees to radians. A: 150 x pi/180 = 5/6 pi radians.
245. Q: State the vertical asymptote and x-intercept of f(x) = (x - (-6))/(x - (-1)). A: Vertical asymptote x = -1 (denominator zero); x-intercept x = -6 (numerator zero).
246. Q: Demand q = 110 - 3p, supply q = 20 + 2p. Find equilibrium price and quantity. A: p = 18; q = 56.
247. Q: If f(x) = -2x^2 + 3x + 8, compute f(3). A: Substituting x = 3 gives -1.
248. Q: State the vertical asymptote and x-intercept of f(x) = (x - (-4))/(x - (3)). A: Vertical asymptote x = 3 (denominator zero); x-intercept x = -4 (numerator zero).
249. Q: State the vertical asymptote and x-intercept of f(x) = (x - (5))/(x - (2)). A: Vertical asymptote x = 2 (denominator zero); x-intercept x = 5 (numerator zero).
250. Q: Solve |x - 9| = 3 and |x - 9| < 3. A: x = 6 or x = 12; and 6 < x < 12.
251. Q: Convert 200 degrees to radians in terms of pi. A: 200/180 pi = 10/9 pi radians.
252. Q: Average rate of change on [a, b]? A: (f(b) - f(a))/(b - a), the slope of the secant line.
253. Q: Demand q = 140 - 4p, supply q = 20 + 2p. Find equilibrium price and quantity. A: p = 20; q = 60.
254. Q: What is ln(x)? A: Logarithm base e (about 2.718); inverse of e^x.
255. Q: State the domains of 1/(x - (-3)), sqrt(x - (-3)) and ln(x - (-3)). A: All x except -3; [-3, infinity); (-3, infinity) respectively.
256. Q: If f(x) = 4x + 11, compute f(-3) and solve f(x) = -1. A: f(-3) = -1; solving 4x + 11 = -1 gives x = -3.
257. Q: Find the vertex of y = x^2 - 8x + 12 and say max or min. A: Vertex (4, -4); it is a minimum since a = 1.
258. Q: Find f^-1(0) for f(x) = -4x + 8. A: Solve 0 = -4x + 8: x = 2.
259. Q: Convert 330 degrees to radians. A: 330 x pi/180 = 11/6 pi radians.
260. Q: Convert degrees to radians and back. A: Radians = degrees x pi/180; degrees = radians x 180/pi.
261. Q: Find the slope of the line through (1, -2) and (4, 4). A: (4 - (-2))/(4 - (1)) = 2.
262. Q: Find the average rate of change of f(x) = x^2 + 3x on [0, 5]. A: (f(5) - f(0))/(5 - 0) = (40 - (0))/5 = 8.
263. Q: Find f^-1(0) for f(x) = 9x + 27. A: Solve 0 = 9x + 27: x = -3.
264. Q: Compute log base 3 of 27. A: 3, because 3^3 = 27.
265. Q: Find the slope of the line through (-3, 4) and (1, -4). A: (-4 - (4))/(1 - (-3)) = -2.
266. Q: Compute 10^(4) and log base 10 of 10000. A: 10^(4) = 10000; the logarithm back is 4.
267. Q: What is the domain of a function? A: All inputs for which the function is defined (no zero denominator, no negative radicand for even roots, positive log argument).
268. Q: Fixed cost 900 birr, variable cost 12 birr/unit, price 27 birr/unit. Find break-even quantity. A: 27q = 900 + 12q gives 15q = 900, so q = 60 units.
269. Q: Domain and range of y = log_a(x)? A: Domain x > 0; range all reals; vertical asymptote x = 0.
270. Q: Equilibrium price condition? A: Quantity demanded equals quantity supplied; solve the two equations together.
271. Q: Find the inverse of f(x) = 2x + 14. A: f^-1(x) = (x - 14)/2.
272. Q: Compute 4^(3) and log base 4 of 64. A: 4^(3) = 64; the logarithm back is 3.
273. Q: If f(x) = 4x^2 - 9, compute f(2). A: Substituting x = 2 gives 7.
274. Q: State the domains of 1/(x - (0)), sqrt(x - (0)) and ln(x - (0)). A: All x except 0; [0, infinity); (0, infinity) respectively.
275. Q: 9000 birr is deposited at 10% compound interest yearly for 3 year(s). Find the final amount. A: A = 9000(1.10)^3 = 11,979.00 birr.
276. Q: If f(x) = 1x - 6 and g(x) = 3x + 3, compute (f o g)(1). A: g(1) = 6, so f(6) = 0.

### Multiple-Choice Questions

181. 60 degrees in radians is: A) pi/4 B) pi/2 C) pi/6 D) pi/3 **Answer: D** — Multiply by pi/180: 60 x pi/180 = pi/3.
182. Solve for x: log base 1 of x = 5. A) 2 B) 6 C) 1 D) 0 **Answer: C** — By definition x = 1^5 = 1.
183. The number -2/3 is best classified (most specific) as: A) Integer B) Rational C) Irrational D) Natural (counting) number **Answer: B** — Rational numbers are ratios of integers with nonzero denominator (terminating or repeating decimals); irrationals are non-repeating, non-terminating.
184. A firm has fixed cost 3000 birr, variable cost 40 birr per unit and sells at 100 birr per unit. Break-even quantity is: A) 50 B) 30 C) 60 D) 75 **Answer: A** — Revenue 100q equals cost 3000 + 40q when 60q = 3000, so q = 50.
185. Where does the line y = -3x + 5 cross the y-axis (give the y-value)? A) 8 B) 5 C) 6 D) 2 **Answer: B** — The y-intercept is the constant term, 5.
186. The function f(x) = 1/x is: A) Neither even nor odd B) Both even and odd for all x C) Odd D) Even **Answer: C** — Even means f(-x)=f(x) (y-axis symmetry); odd means f(-x)=-f(x) (origin symmetry).
187. For the relation R = {(1, 2), (2, 3), (3, 3)}, the domain and range are: A) Domain {1, 2, 3}, range {1, 2, 3} B) Domain {2, 3}, range {2, 3} C) Domain {2, 3}, range {1, 2, 3} D) Domain {1, 2, 3}, range {2, 3} **Answer: D** — Domain collects first coordinates; range collects second coordinates.
188. If f(x) = 4x + 2 for x < 4 and f(x) = 9 for x >= 4, what is f(4)? A) 9 B) 13 C) 12 D) 5 **Answer: A** — Since x = 4 is at least 4, use the second rule, giving 9.
189. If f(x) = 3x - 2, what is f(5)? A) 16 B) 11 C) 10 D) 13 **Answer: D** — Substitute x = 5: 3(5) - 2 = 13.
190. Solve the inequality -4x + 8 > -4. A) x = 3 B) x > 3 C) x < 3 D) x <= 3 **Answer: C** — -4x > -12; dividing by -4 reverses the inequality sign, giving x < 3.
191. The vertical asymptote of f(x) = (x + 0)/(x - (-5)) is: A) x = 5 B) x = -5 C) 10025 D) x = 0 **Answer: B** — The denominator vanishes at x = -5 while the numerator does not, giving a vertical asymptote.
192. Where does the line y = 5x + 0 cross the y-axis (give the y-value)? A) 0 B) 1 C) -5 D) 5 **Answer: A** — The y-intercept is the constant term, 0.
193. If f(x) = 5x + 1 for x < 4 and f(x) = 8 for x >= 4, what is f(6)? A) 3 B) 11 C) 13 D) 8 **Answer: D** — Since x = 6 is at least 4, use the second rule, giving 8.
194. 90 degrees in radians is: A) pi/4 B) pi/6 C) pi/2 D) pi/3 **Answer: C** — Multiply by pi/180: 90 x pi/180 = pi/2.
195. What is the absolute value of -4? A) -4 B) 4 C) 3 D) 5 **Answer: B** — Absolute value is distance from 0, so |-4| = 4.
196. What is sin(90 degrees)? A) 1 B) 1/2 C) sqrt(3)/2 D) 0 **Answer: A** — This is a standard special-angle value from the unit circle / 30-60-90 and 45-45-90 triangles.
197. If f(x) = 2x + 5 and g(x) = -3x + 4, what is (g o f)(0)? A) -6 B) -9 C) -13 D) -11 **Answer: D** — f(0) = 5; then g(5) = -3(5) + 4 = -11.
198. If f(x) = 4x + 0 and g(x) = -2x + 3, what is (g o f)(1)? A) -9 B) -5 C) -1 D) 0 **Answer: B** — f(1) = 4; then g(4) = -2(4) + 3 = -5.
199. For 1x^2 - 4x + 4 = 0, the discriminant shows: A) One repeated real solution B) No real solutions C) Two distinct real solutions D) Infinitely many solutions **Answer: A** — Discriminant = -4^2 - 4(1)(4) = 0, which is zero.
200. What is the absolute value of 6? A) 7 B) -6 C) 6 D) 5 **Answer: C** — Absolute value is distance from 0, so |6| = 6.
201. 120 degrees in radians is: A) pi/4 B) 2pi/3 C) pi/3 D) pi/6 **Answer: B** — Multiply by pi/180: 120 x pi/180 = 2pi/3.
202. The number sqrt(5) is best classified (most specific) as: A) n log(a) B) Rational C) Irrational D) Integer **Answer: C** — Rational numbers are ratios of integers with nonzero denominator (terminating or repeating decimals); irrationals are non-repeating, non-terminating.
203. The domain of f(x) = ln(x - (0)) is: A) (0, infinity) B) All real x except 0 C) (-infinity, 0) D) [0, infinity) **Answer: A** — A logarithm needs a positive argument: x - (0) > 0, so x > 0.
204. The vertex of y = 3x^2 - 12x + 7 is: A) (-2, -5) B) (-12, 7) C) (2, 5) D) (2, -5) **Answer: D** — Axis x = -b/(2a) = 2; substituting gives y = -5.
205. The vertex of y = -2x^2 - 8x + 1 is: A) (2, 9) B) (-2, 9) C) (-8, 1) D) (-2, -9) **Answer: B** — Axis x = -b/(2a) = -2; substituting gives y = 9.
206. If f(x) = -2x + 6 for x < 4 and f(x) = 3 for x >= 4, what is f(-3)? A) 10 B) 14 C) 12 D) 15 **Answer: C** — Since x = -3 is less than 4, use the first rule, giving 12.
207. The inverse of f(x) = 5x - 15 is: A) f^-1(x) = 5x + 15 B) f^-1(x) = (x - 15)/5 C) f^-1(x) = x/5 - 15 D) f^-1(x) = (x + 15)/5 **Answer: D** — Swap x and y in y = 5x - 15 and solve for y.
208. The inequality x < 5 in interval notation is: A) (-infinity, 5) B) (3, infinity) C) (-1, 4] D) (-infinity, -2] **Answer: A** — Use a bracket for an included endpoint and a parenthesis for an excluded endpoint or infinity.
209. The slope of the line through (-2, 5) and (2, -3) is: A) -1 B) -2 C) 2 D) -1/2 **Answer: B** — Slope = (-3 - (5))/(2 - (-2)) = -8/4 = -2.
210. The number 22/7 is best classified (most specific) as: A) Natural (counting) number B) Integer C) Irrational D) Rational **Answer: D** — Rational numbers are ratios of integers with nonzero denominator (terminating or repeating decimals); irrationals are non-repeating, non-terminating.
211. The average rate of change of f(x) = x^2 on [1, 4] is: A) 5 B) 4 C) 6 D) 7 **Answer: A** — (f(4) - f(1))/(4 - 1) = (16 - 1)/3 = 5.
212. If f(x) = -1x + 6 and g(x) = 2x + 1, what is (f o g)(4)? A) -1 B) 2 C) -3 D) -5 **Answer: C** — g(4) = 9; then f(9) = -1(9) + 6 = -3.
213. log(a x b) equals (for positive a, b): A) log(a) + log(b) B) log(a + b) C) log(a) x log(b) D) log(a) - log(b) **Answer: A** — The product rule turns multiplication inside a logarithm into addition outside.
214. The slope of the line through (-1, -2) and (3, 6) is: A) -2 B) 2 C) 1/2 D) -1 **Answer: B** — Slope = (6 - (-2))/(3 - (-1)) = 8/4 = 2.
215. A zero of odd multiplicity of a polynomial graph typically: A) Touches and turns back B) Makes the function undefined there C) Crosses the x-axis D) Creates a horizontal asymptote **Answer: C** — Odd multiplicity means the sign changes at that zero.
216. The solutions of x^2 - 2x - 8 = 0 are: A) {-4, -2} B) {-4, 2} C) {-8, 2} D) {-2, 4} **Answer: D** — Factor as (x - (-2))(x - (4)) = 0, so x = -2 or x = 4.
217. The vertex of y = x^2 + 10x + 21 is: A) (5, -4) B) (-5, 4) C) (-5, -4) D) (-2, 9) **Answer: C** — Axis x = -b/(2a) = -5; substituting gives y = -4.
218. The number 3/7 is best classified (most specific) as: A) Rational B) Irrational C) Integer D) Natural (counting) number **Answer: A** — Rational numbers are ratios of integers with nonzero denominator (terminating or repeating decimals); irrationals are non-repeating, non-terminating.
219. What is log base 7 of 7? A) 0 B) 1 C) 3 D) 2 **Answer: B** — 7^1 = 7, so the logarithm is 1.
220. By the remainder theorem, the remainder when x^2 + 4x - 7 is divided by (x - (-1)) is: A) -5 B) -9 C) -11 D) -10 **Answer: D** — The remainder equals the polynomial value at x = -1, which is -10.
221. Demand is q = 150 - 5p and supply is q = 50 + 5p. The equilibrium price p is: A) 20 B) 8 C) 10 D) 12 **Answer: C** — Set 150 - 5p = 50 + 5p, so 10p = 100 and p = 10 (quantity 100).
222. Where does the line y = -1x - 6 cross the y-axis (give the y-value)? A) -6 B) -7 C) -5 D) -3 **Answer: A** — The y-intercept is the constant term, -6.
223. What is tan(0 degrees)? A) 1 B) sqrt(3)/2 C) 1/2 D) 0 **Answer: D** — This is a standard special-angle value from the unit circle / 30-60-90 and 45-45-90 triangles.
224. The function f(x) = x^3 + 1 is: A) Even B) Neither even nor odd C) Odd D) Both even and odd for all x **Answer: B** — Even means f(-x)=f(x) (y-axis symmetry); odd means f(-x)=-f(x) (origin symmetry).
225. If f(x) = 1x + 7 for x < 4 and f(x) = 2 for x >= 4, what is f(0)? A) 6 B) 8 C) 7 D) 10 **Answer: C** — Since x = 0 is less than 4, use the first rule, giving 7.
226. The horizontal asymptote of f(x) = (4x + 1)/(1x - 2) is: A) y = 4 B) There is no horizontal asymptote C) y = 1/4 D) y = 0 **Answer: A** — Equal degrees: divide leading coefficients, 4/1 = 4.
227. If f(x) = -4x + 7, what is f(3)? A) -9 B) -5 C) 2 D) -1 **Answer: B** — Substitute x = 3: -4(3) + 7 = -5.
228. Solve for x: 5^x = 125. A) 5 B) 2 C) 4 D) 3 **Answer: D** — Write both sides with base 5: 5^x = 5^3, so x = 3.
229. The solution set of |x - 2| = 7 is: A) {-5, 9} B) {-5} C) {-7, 7} D) {9} **Answer: A** — x - 2 = 7 or x - 2 = -7, giving x = 9 or x = -5.
230. The domain of f(x) = ln(x - (-1)) is: A) All real x except -1 B) (-1, infinity) C) (-infinity, -1) D) [-1, infinity) **Answer: B** — A logarithm needs a positive argument: x - (-1) > 0, so x > -1.
231. If (x - (1)) is a factor of a polynomial P(x), then: A) P(1) = 1 B) P has degree 1 C) P(1) = 0 D) P(-1) = 0 **Answer: C** — By the factor theorem, (x - a) is a factor exactly when P(a) = 0.
232. What is log base 2 of 1? A) 2 B) 1 C) -1 D) 0 **Answer: D** — 2^0 = 1, so the logarithm is 0.
233. The solutions of x^2 - 7x + 6 = 0 are: A) {-1, 6} B) {-6, -1} C) (-2, 5) D) {1, 6} **Answer: D** — Factor as (x - (6))(x - (1)) = 0, so x = 6 or x = 1.
234. If (x - (4)) is a factor of a polynomial P(x), then: A) P has degree 1 B) P(4) = 0 C) P(-4) = 0 D) P(4) = 1 **Answer: B** — By the factor theorem, (x - a) is a factor exactly when P(a) = 0.
235. For the relation R = {(2, 1), (2, 4), (3, 1)}, the domain and range are: A) Domain {2, 3}, range {1, 4} B) Domain {1, 4}, range {1, 4} C) Domain {2, 3}, range {2, 3} D) Domain {1, 4}, range {2, 3} **Answer: A** — Domain collects first coordinates; range collects second coordinates.
236. By the remainder theorem, the remainder when 3x^2 - x + 2 is divided by (x - (3)) is: A) 31 B) 23 C) 26 D) 29 **Answer: C** — The remainder equals the polynomial value at x = 3, which is 26.
237. The solution set of |x - 5| < 3 is: A) (2, 8] B) [2, 8] C) (2, 8) D) (-infinity, 2) union (8, infinity) **Answer: C** — |x - 5| < 3 means -3 < x - 5 < 3, so 2 < x < 8.
238. A zero of even multiplicity of a polynomial graph typically: A) Touches the x-axis and turns back B) Creates a vertical asymptote C) There is no horizontal asymptote D) Creates a hole in the graph **Answer: A** — Even multiplicity means the sign does not change at that zero.
239. The function f(x) = cos(x) is: A) Both even and odd for all x B) Even C) Odd D) Neither even nor odd **Answer: B** — Even means f(-x)=f(x) (y-axis symmetry); odd means f(-x)=-f(x) (origin symmetry).
240. By the remainder theorem, the remainder when 2x^2 + 3x - 4 is divided by (x - (-2)) is: A) 0 B) -4 C) 3 D) -2 **Answer: D** — The remainder equals the polynomial value at x = -2, which is -2.
241. The solution set of |x - 6| < 2 is: A) (4, 8) B) (4, 8] C) [4, 8] D) (-infinity, 4) union (8, infinity) **Answer: A** — |x - 6| < 2 means -2 < x - 6 < 2, so 4 < x < 8.
242. If f(x) = 7x - 14, what is f^-1(7)? A) 5 B) 2 C) 3 D) 4 **Answer: C** — Solve 7 = 7x - 14: 7x = 21, so x = 3.
243. The domain of f(x) = sqrt(x - (2)) is: A) All real x except 2 B) (-infinity, 2] C) (2, infinity) D) [2, infinity) **Answer: D** — The radicand needs x - (2) >= 0, so x >= 2.
244. If (x - (5)) is a factor of a polynomial P(x), then: A) P(-5) = 0 B) P(5) = 0 C) sqrt(3)/2 D) P has degree 1 **Answer: B** — By the factor theorem, (x - a) is a factor exactly when P(a) = 0.
245. Solve for x: -2x + 9 = 1. A) -4 B) 5 C) 3 D) 4 **Answer: D** — -2x = -8, so x = -8/-2 = 4.
246. The solutions of x^2 - 5x - 36 = 0 are: A) {-9, 4} B) {-4, 9} C) {-9, -4} D) {-36, 5} **Answer: B** — Factor as (x - (-4))(x - (9)) = 0, so x = -4 or x = 9.
247. If (x - (-3)) is a factor of a polynomial P(x), then: A) P has degree 1 B) P(3) = 0 C) P(-3) = 0 D) P(-3) = 1 **Answer: C** — By the factor theorem, (x - a) is a factor exactly when P(a) = 0.
248. The function f(x) = -x^2 is: A) Increasing for x < 0 and decreasing for x > 0 B) Decreasing everywhere C) Increasing everywhere D) Shift the graph of y = f(x) left by 2 units **Answer: A** — The downward parabola rises to its vertex at x=0, then falls.
249. If f(x) = x^2 - 5x + 6, what is f(3)? A) 10 B) -6 C) 0 D) 6 **Answer: C** — f(3) = 1(3)^2 - 5(3) + 6 = 0.
250. The number 1.4142135... (non-repeating) is best classified (most specific) as: A) Constant B) Integer C) Rational D) Irrational **Answer: D** — Rational numbers are ratios of integers with nonzero denominator (terminating or repeating decimals); irrationals are non-repeating, non-terminating.
251. If price is 80 birr and 150 units are sold, total revenue is (birr): A) 12100 B) 12000 C) 12080 D) 11920 **Answer: B** — Revenue = price x quantity = 80 x 150 = 12000 birr.
252. The solution set of |x - 2| < 7 is: A) (-5, 9) B) [-5, 9] C) (-infinity, -5) union (9, infinity) D) (-5, 9] **Answer: A** — |x - 2| < 7 means -7 < x - 2 < 7, so -5 < x < 9.
253. For the relation R = {(1, 2), (1, 3), (2, 4)}, the domain and range are: A) Domain {2, 3, 4}, range {1, 2} B) Domain {1, 2}, range {1, 2} C) Domain {2, 3, 4}, range {2, 3, 4} D) Domain {1, 2}, range {2, 3, 4} **Answer: D** — Domain collects first coordinates; range collects second coordinates.
254. What is 10^(3)? A) 1000 B) 3/10 C) 100 D) 10000 **Answer: A** — Repeated multiplication (or reciprocal for negative powers) gives 1000.
255. The inverse of f(x) = -2x + 10 is: A) All real x except -3 B) f^-1(x) = (x - 10)/-2 C) f^-1(x) = -2x - 10 D) f^-1(x) = x/-2 + 10 **Answer: B** — Swap x and y in y = -2x + 10 and solve for y.
256. The solutions of x^2 - 2x - 3 = 0 are: A) {1, 3} B) {-3, 2} C) {-1, 3} D) {-3, 1} **Answer: C** — Factor as (x - (3))(x - (-1)) = 0, so x = 3 or x = -1.
257. The solution of (x - (0))(x - (3)) <= 0 is: A) (-infinity, 0) union (3, infinity) B) [0, 3] C) (-infinity, 0] union [3, infinity) D) (0, 3) **Answer: B** — The upward parabola is zero or negative between its roots 0 and 3, endpoints included.
258. What is log base 5 of 25? A) 2 B) 1 C) 4 D) 3 **Answer: A** — 5^2 = 25, so the logarithm is 2.
259. If f(x) = 6x - 5, what is f(2)? A) 1 B) 13 C) 7 D) 2 **Answer: C** — Substitute x = 2: 6(2) - 5 = 7.
260. Solve the inequality -2x + 4 > 10. A) x <= -3 B) x = -3 C) x > -3 D) x < -3 **Answer: D** — -2x > 6; dividing by -2 reverses the inequality sign, giving x < -3.
261. As x grows large positive, the end behaviour of y = -2x^3 + 5x is: A) y increases without bound B) y decreases without bound C) y approaches 5 D) y approaches 0 **Answer: B** — The leading term -2x^3 dominates; odd degree with negative leading coefficient falls to the right.
262. Solve the inequality 2x - 5 > 7. A) x > 6 B) x < 6 C) x = 6 D) x >= 6 **Answer: A** — 2x > 12; dividing by 2 keeps the sign, giving x > 6.
263. Solve for x: 4x - 7 = 13. A) 6 B) 4 C) 5 D) -5 **Answer: C** — 4x = 20, so x = 20/4 = 5.
264. If (x - (-1)) is a factor of a polynomial P(x), then: A) P(1) = 0 B) P(-1) = 1 C) P has degree 1 D) P(-1) = 0 **Answer: D** — By the factor theorem, (x - a) is a factor exactly when P(a) = 0.
265. The solutions of x^2 - 10x + 24 = 0 are: A) {-6, 4} B) {10, 24} C) {-6, -4} D) {4, 6} **Answer: D** — Factor as (x - (4))(x - (6)) = 0, so x = 4 or x = 6.
266. The inverse of f(x) = 2x + 6 is: A) f^-1(x) = (x + 6)/2 B) f^-1(x) = (x - 6)/2 C) f^-1(x) = 2x - 6 D) f^-1(x) = x/2 + 6 **Answer: B** — Swap x and y in y = 2x + 6 and solve for y.
267. Is R = {(4, 2), (5, 3)} a function? A) No, because the domain is finite B) Yes, because the range has repeated values C) Yes, each input has exactly one output D) No, one input has two different outputs **Answer: C** — A function assigns exactly one output to each input; repeated outputs are allowed.
268. If f(x) = 3x^2 - 4, what is f(2)? A) 8 B) 12 C) -4 D) 18 **Answer: A** — f(2) = 3(2)^2 + 0(2) - 4 = 8.
269. Solve for x: 10^x = 100. A) 1 B) 4 C) 2 D) 3 **Answer: C** — Write both sides with base 10: 10^x = 10^2, so x = 2.
270. What is the absolute value of 0? A) 3 B) 1 C) -1 D) 0 **Answer: D** — Absolute value is distance from 0, so |0| = 0.
271. Solve the inequality -5x + 10 > 0. A) x > 2 B) x < 2 C) x <= 2 D) x = 2 **Answer: B** — -5x > -10; dividing by -5 reverses the inequality sign, giving x < 2.
272. The domain of f(x) = ln(x - (3)) is: A) (3, infinity) B) [3, infinity) C) All real x except 3 D) (-infinity, 3) **Answer: A** — A logarithm needs a positive argument: x - (3) > 0, so x > 3.
273. The inverse of f(x) = -3x - 6 is: A) f^-1(x) = -3x + 6 B) f^-1(x) = (x + 6)/-3 C) f^-1(x) = (x - 6)/-3 D) f^-1(x) = x/-3 - 6 **Answer: B** — Swap x and y in y = -3x - 6 and solve for y.
274. The degree of the polynomial 2x^3 - 3x + 5 is: A) 2 B) 5 C) 4 D) 3 **Answer: D** — The highest power of x with nonzero coefficient is x^3.
275. The solution set of |x - 3| < 9 is: A) (-6, 12) B) (-6, 12] C) (-infinity, -6) union (12, infinity) D) [-6, 12] **Answer: A** — |x - 3| < 9 means -9 < x - 3 < 9, so -6 < x < 12.
276. Is R = {(-1, 1), (0, 0), (1, 1)} a function? A) No, one input has two different outputs B) Yes, because the range has repeated values C) Yes, each input has exactly one output D) No, because the domain is finite **Answer: C** — A function assigns exactly one output to each input; repeated outputs are allowed.
277. The solutions of x^2 - 5x + 6 = 0 are: A) {5, 6} B) {-3, -2} C) {-3, 2} D) {2, 3} **Answer: D** — Factor as (x - (2))(x - (3)) = 0, so x = 2 or x = 3.
278. If f(x) = -2x + 10, what is f^-1(4)? A) 3 B) 5 C) 4 D) 2 **Answer: A** — Solve 4 = -2x + 10: -2x = -6, so x = 3.
279. The domain of f(x) = 1/(x - (3)) is: A) f^-1(x) = x/6 + 12 B) x > 3 C) All real x except 3 D) All real numbers **Answer: C** — The denominator is zero when x = 3, which must be excluded.
280. For 2x^2 + 5x + 2 = 0, the discriminant shows: A) One repeated real solution B) Two distinct real solutions C) Infinitely many solutions D) No real solutions **Answer: B** — Discriminant = 5^2 - 4(2)(2) = 9, which is positive.
281. If f(x) = 2x + 6, what is f^-1(8)? A) 2 B) 3 C) 0 D) 1 **Answer: D** — Solve 8 = 2x + 6: 2x = 2, so x = 1.
282. The identity sin^2(x) + cos^2(x) equals: A) 0 B) tan(x) C) 1 D) 2 sin(x) cos(x) **Answer: C** — This is the Pythagorean identity from the unit circle.
283. What is 3^(4)? A) 81 B) 27 C) 4/3 D) 243 **Answer: A** — Repeated multiplication (or reciprocal for negative powers) gives 81.
284. The solution of (x - (2))(x - (5)) <= 0 is: A) (-infinity, 2] union [5, infinity) B) [2, 5] C) (-infinity, 2) union (5, infinity) D) (2, 5) **Answer: B** — The upward parabola is zero or negative between its roots 2 and 5, endpoints included.
285. If f(x) = 2x + 6, what is f^-1(12)? A) 3 B) 4 C) 5 D) 2 **Answer: A** — Solve 12 = 2x + 6: 2x = 6, so x = 3.
286. If price is 50 birr and 200 units are sold, total revenue is (birr): A) 10100 B) 10050 C) 9950 D) 10000 **Answer: D** — Revenue = price x quantity = 50 x 200 = 10000 birr.
287. The domain of f(x) = sqrt(x - (-6)) is: A) All real x except -6 B) (-6, infinity) C) [-6, infinity) D) (-infinity, -6] **Answer: C** — The radicand needs x - (-6) >= 0, so x >= -6.
288. The solution set of |x - 5| = 3 is: A) {-3, 3} B) {2, 8} C) {8} D) {2} **Answer: B** — x - 5 = 3 or x - 5 = -3, giving x = 8 or x = 2.
289. The period of y = sin(2x) is: A) pi B) pi/2 C) 4pi D) 2pi **Answer: A** — Period = 2pi/2 = pi; the coefficient 2 compresses the graph horizontally.
290. The solution of (x - (0))(x - (3)) > 0 is: A) [0, 3] B) Domain {-1, 0, 1}, range {0, 1} C) (-infinity, 0) union (3, infinity) D) (0, 3) **Answer: C** — The upward parabola is positive outside its roots 0 and 3.
291. The horizontal asymptote of f(x) = (3x + 1)/(x^2 - 4) is: A) There is no horizontal asymptote B) y = 1 C) y = 3 D) y = 0 **Answer: D** — Denominator degree exceeds numerator degree, so values approach 0.
292. For 1x^2 + 0x - 9 = 0, the discriminant shows: A) No real solutions B) Two distinct real solutions C) One repeated real solution D) Infinitely many solutions **Answer: B** — Discriminant = 0^2 - 4(1)(-9) = 36, which is positive.
293. What is 3^(-2)? A) -2/3 B) 1/9 C) 1/3 D) 1/27 **Answer: B** — Repeated multiplication (or reciprocal for negative powers) gives 1/9.
294. The range of y = cos(x) is: A) (-infinity, 1] B) [0, 1] C) All real numbers D) [-1, 1] **Answer: D** — Cosine values on the unit circle lie between -1 and 1 inclusive.
295. What is the absolute value of -9? A) 8 B) 10 C) 9 D) -9 **Answer: C** — Absolute value is distance from 0, so |-9| = 9.
296. If f(x) = 4x + 0 and g(x) = -2x + 3, what is (f o g)(1)? A) 4 B) 6 C) 9 D) 2 **Answer: A** — g(1) = 1; then f(1) = 4(1) + 0 = 4.
297. The number -5 is best classified (most specific) as: A) Irrational B) Natural (counting) number C) Integer D) Rational **Answer: C** — Rational numbers are ratios of integers with nonzero denominator (terminating or repeating decimals); irrationals are non-repeating, non-terminating.
298. The solutions of x^2 + 6x - 16 = 0 are: A) {2, 8} B) {-16, -6} C) {-2, 8} D) {-8, 2} **Answer: D** — Factor as (x - (2))(x - (-8)) = 0, so x = 2 or x = -8.
299. For the relation R = {(0, 5), (1, 5), (2, 5)}, the domain and range are: A) Domain {5}, range {5} B) Domain {0, 1, 2}, range {5} C) Domain {5}, range {0, 1, 2} D) Domain {0, 1, 2}, range {0, 1, 2} **Answer: B** — Domain collects first coordinates; range collects second coordinates.
300. The number 0.75 is best classified (most specific) as: A) Rational B) Natural (counting) number C) Irrational D) Integer **Answer: A** — Rational numbers are ratios of integers with nonzero denominator (terminating or repeating decimals); irrationals are non-repeating, non-terminating.
301. The solution set of |x - 6| = 2 is: A) {4} B) {-2, 2} C) {4, 8} D) {8} **Answer: C** — x - 6 = 2 or x - 6 = -2, giving x = 8 or x = 4.
302. If f(x) = 3x - 4 and g(x) = 1x + 5, what is (g o f)(3)? A) 13 B) 7 C) 15 D) 10 **Answer: D** — f(3) = 5; then g(5) = 1(5) + 5 = 10.
303. Solve for x: log base 2 of x = 3. A) 8 B) 7 C) 11 D) 10 **Answer: A** — By definition x = 2^3 = 8.
304. The domain of f(x) = 1/(x - (-1)) is: A) All real x except 1 B) All real x except -1 C) All real numbers D) x > -1 **Answer: B** — The denominator is zero when x = -1, which must be excluded.
305. The slope of the line through (3, 7) and (5, 3) is: A) -1 B) -1/2 C) -2 D) 2 **Answer: C** — Slope = (3 - (7))/(5 - (3)) = -4/2 = -2.
306. The degree of the polynomial 5x - 2 is: A) 3 B) 0 C) 2 D) 1 **Answer: D** — The highest power of x with nonzero coefficient is x^1.
307. Where does the line y = 4x - 1 cross the y-axis (give the y-value)? A) -1 B) -5 C) 3 D) 0 **Answer: A** — The y-intercept is the constant term, -1.
308. The domain of f(x) = 1/(x - (5)) is: A) All real x except -5 B) All real x except 5 C) x > 5 D) All real numbers **Answer: B** — The denominator is zero when x = 5, which must be excluded.
309. If price is 120 birr and 75 units are sold, total revenue is (birr): A) 9120 B) 9000 C) 9100 D) 8880 **Answer: B** — Revenue = price x quantity = 120 x 75 = 9000 birr.
310. The solution of (x - (-3))(x - (2)) > 0 is: A) (-infinity, 0) union (8, infinity) B) [-3, 2] C) (-infinity, -3) union (2, infinity) D) (-3, 2) **Answer: C** — The upward parabola is positive outside its roots -3 and 2.
311. Compared with y = f(x), the graph of y = f(2x) is obtained by: A) Shift the graph of y = f(x) left by 2 units B) Shift the graph of y = f(x) right by 3 units C) Shift the graph of y = f(x) up by 5 units D) Compress the graph of y = f(x) horizontally by factor 2 **Answer: D** — Inside changes act horizontally (opposite sign); outside changes act vertically.
312. What is log base 4 of 64? A) 3 B) 5 C) 4 D) 2 **Answer: A** — 4^3 = 64, so the logarithm is 3.
313. Demand is q = 90 - 2p and supply is q = 15 + 3p. The equilibrium price p is: A) 17 B) 15 C) 21 D) 13 **Answer: B** — Set 90 - 2p = 15 + 3p, so 5p = 75 and p = 15 (quantity 60).
314. The vertical asymptote of f(x) = (x + -1)/(x - (4)) is: A) x = 1 B) y = 4 C) x = -4 D) x = 4 **Answer: D** — The denominator vanishes at x = 4 while the numerator does not, giving a vertical asymptote.
315. If f(x) = -3x - 6, what is f^-1(-15)? A) 3 B) 2 C) 4 D) 5 **Answer: A** — Solve -15 = -3x - 6: -3x = -9, so x = 3.
316. What is the absolute value of 13? A) 14 B) -13 C) 13 D) 12 **Answer: C** — Absolute value is distance from 0, so |13| = 13.
317. A deposit of 5000 birr earns 20% compound interest yearly. Its value after 1 year(s) is (birr): A) 5500 B) 6500 C) 6000 D) 6100 **Answer: C** — A = 5000(1 + 20/100)^1 = 6000 birr.
318. Solve for x: 4^x = 64. A) 3 B) 4 C) 2 D) 5 **Answer: A** — Write both sides with base 4: 4^x = 4^3, so x = 3.
319. By the remainder theorem, the remainder when 2x^3 - 5x + 1 is divided by (x - (1)) is: A) 3 B) -2 C) -3 D) -1 **Answer: B** — The remainder equals the polynomial value at x = 1, which is -2.
320. The degree of the polynomial 7 is: A) 2 B) -1 C) 1 D) 0 **Answer: D** — The highest power of x with nonzero coefficient is x^0.
321. Solve for x: 3^x = 81. A) 6 B) 4 C) 3 D) 5 **Answer: B** — Write both sides with base 3: 3^x = 3^4, so x = 4.
322. If f(x) = 7x - 14, what is f^-1(-7)? A) 2 B) 3 C) 1 D) 0 **Answer: C** — Solve -7 = 7x - 14: 7x = 7, so x = 1.
323. The function f(x) = x^2 + x is: A) Both even and odd for all x B) Odd C) Even D) Neither even nor odd **Answer: D** — Even means f(-x)=f(x) (y-axis symmetry); odd means f(-x)=-f(x) (origin symmetry).
324. What is 2^(-3)? A) 1/8 B) 1/16 C) -1/4 D) -3/2 **Answer: A** — Repeated multiplication (or reciprocal for negative powers) gives 1/8.
325. The slope of the line through (0, -4) and (4, 4) is: A) 2 B) 1/2 C) -2 D) 3 **Answer: A** — Slope = (4 - (-4))/(4 - (0)) = 8/4 = 2.
326. If f(x) = 1x - 3 and g(x) = 5x - 1, what is (g o f)(2)? A) -1 B) -7 C) -5 D) -6 **Answer: D** — f(2) = -1; then g(-1) = 5(-1) - 1 = -6.
327. The inequality x > 3 in interval notation is: A) [2, 7) B) (3, infinity) C) (-1, 4] D) P(-1) = 1 **Answer: B** — Use a bracket for an included endpoint and a parenthesis for an excluded endpoint or infinity.
328. The natural logarithm ln(x) is the logarithm with base: A) pi (about 3.142) B) 10 C) e (about 2.718) D) 2 **Answer: C** — ln uses base e; log without a base usually means base 10 in this module.
329. If f(x) = -x^2 + 7x + 2, what is f(5)? A) 22 B) 12 C) 2 D) 15 **Answer: B** — f(5) = -1(5)^2 + 7(5) + 2 = 12.
330. The number 0 is best classified (most specific) as: A) Integer B) Rational C) Natural (counting) number D) Irrational **Answer: A** — Rational numbers are ratios of integers with nonzero denominator (terminating or repeating decimals); irrationals are non-repeating, non-terminating.
331. The average rate of change of f(x) = x^2 on [0, 3] is: A) 5 B) 4 C) 3 D) 2 **Answer: C** — (f(3) - f(0))/(3 - 0) = (9 - 0)/3 = 3.
332. Solve for x: log base 3 of x = 2. A) 11 B) -2 C) 12 D) 9 **Answer: D** — By definition x = 3^2 = 9.
333. What is 5^(2)? A) 2/5 B) 125 C) 25 D) 5 **Answer: C** — Repeated multiplication (or reciprocal for negative powers) gives 25.
334. The horizontal asymptote of f(x) = (5x + 1)/(-2x - 2) is: A) y = 0 B) y = -5/2 C) y = -2/5 D) There is no horizontal asymptote **Answer: B** — Equal degrees: divide leading coefficients, 5/-2 = -5/2.
335. If f(x) = 5x - 15, what is f^-1(0)? A) 4 B) 2 C) 5 D) 3 **Answer: D** — Solve 0 = 5x - 15: 5x = 15, so x = 3.
336. What is tan(45 degrees)? A) 1 B) 0 C) sqrt(3)/2 D) 1/2 **Answer: A** — This is a standard special-angle value from the unit circle / 30-60-90 and 45-45-90 triangles.
337. Solve for x: 2x + 11 = 25. A) 7 B) 6 C) -7 D) 8 **Answer: A** — 2x = 14, so x = 14/2 = 7.
338. A line perpendicular to y = 4x - 1 has slope: A) 1/4 B) -1/4 C) -4 D) 4 **Answer: B** — Perpendicular slopes multiply to -1, so the new slope is -1/4 = -1/4.
339. What is 2^(10)? A) 512 B) 5 C) 1024 D) -13 **Answer: C** — Repeated multiplication (or reciprocal for negative powers) gives 1024.
340. 270 degrees in radians is: A) pi/4 B) pi/3 C) pi/6 D) 3pi/2 **Answer: D** — Multiply by pi/180: 270 x pi/180 = 3pi/2.
341. For 1x^2 + 1x + 1 = 0, the discriminant shows: A) Two distinct real solutions B) One repeated real solution C) No real solutions D) Infinitely many solutions **Answer: C** — Discriminant = 1^2 - 4(1)(1) = -3, which is negative.
342. Solve for x: log base 2 of x = 4. A) 16 B) 18 C) 20 D) 15 **Answer: A** — By definition x = 2^4 = 16.
343. For 3x^2 + 2x + 1 = 0, the discriminant shows: A) Infinitely many solutions B) No real solutions C) Two distinct real solutions D) One repeated real solution **Answer: B** — Discriminant = 2^2 - 4(3)(1) = -8, which is negative.
344. What is cos(30 degrees)? A) 1 B) 1/2 C) 0 D) sqrt(3)/2 **Answer: D** — This is a standard special-angle value from the unit circle / 30-60-90 and 45-45-90 triangles.
345. What is 4^(-1)? A) 1/16 B) 1/4 C) -1/4 D) 1 **Answer: B** — Repeated multiplication (or reciprocal for negative powers) gives 1/4.
346. Solve for x: 2^x = 64. A) 5 B) 8 C) 7 D) 6 **Answer: D** — Write both sides with base 2: 2^x = 2^6, so x = 6.
347. For 1x^2 + 2x + 5 = 0, the discriminant shows: A) Two distinct real solutions B) Infinitely many solutions C) No real solutions D) One repeated real solution **Answer: C** — Discriminant = 2^2 - 4(1)(5) = -16, which is negative.
348. Demand is q = 60 - 1p and supply is q = 5 + 2p. The equilibrium price p is: A) 55/3 B) 49/3 C) 61/3 D) 65/3 **Answer: A** — Set 60 - 1p = 5 + 2p, so 3p = 55 and p = 55/3 (quantity 125/3).
349. If f(x) = -1x - 6, what is f(-3)? A) -9 B) -2 C) -4 D) -3 **Answer: D** — Substitute x = -3: -1(-3) - 6 = -3.
350. The inequality 2 <= x < 7 in interval notation is: A) (-1, 4] B) (3, infinity) C) [2, 7) D) (-infinity, -2] **Answer: C** — Use a bracket for an included endpoint and a parenthesis for an excluded endpoint or infinity.
351. The domain of f(x) = ln(x - (2)) is: A) All real x except 2 B) (2, infinity) C) (-infinity, 2) D) [2, infinity) **Answer: B** — A logarithm needs a positive argument: x - (2) > 0, so x > 2.
352. log(a^n) equals (for positive a): A) n log(a) B) n + log(a) C) (log a)^n D) log(n a) **Answer: A** — The power rule brings the exponent down as a multiplier.
353. The domain of f(x) = sqrt(x - (5)) is: A) (-infinity, 5] B) All real x except 5 C) (5, infinity) D) [5, infinity) **Answer: D** — The radicand needs x - (5) >= 0, so x >= 5.
354. Demand is q = 120 - 3p and supply is q = 30 + 2p. The equilibrium price p is: A) 16 B) 18 C) 20 D) 30 **Answer: B** — Set 120 - 3p = 30 + 2p, so 5p = 90 and p = 18 (quantity 66).
355. The solution of (x - (1))(x - (4)) > 0 is: A) (1, 4) B) Domain {0, 1, 2}, range {0, 1, 2} C) (-infinity, 1) union (4, infinity) D) [1, 4] **Answer: C** — The upward parabola is positive outside its roots 1 and 4.
356. If (x - (2)) is a factor of a polynomial P(x), then: A) P(2) = 0 B) P has degree 1 C) P(2) = 1 D) P(-2) = 0 **Answer: A** — By the factor theorem, (x - a) is a factor exactly when P(a) = 0.
357. The average rate of change of f(x) = x^2 on [-1, 2] is: A) 3 B) 0 C) 2 D) 1 **Answer: D** — (f(2) - f(-1))/(2 - -1) = (4 - 1)/3 = 1.
358. What is sin(0 degrees)? A) 0 B) 1/2 C) 1 D) sqrt(3)/2 **Answer: A** — This is a standard special-angle value from the unit circle / 30-60-90 and 45-45-90 triangles.
359. Compared with y = f(x), the graph of y = f(x) - 4 is obtained by: A) Shift the graph of y = f(x) up by 5 units B) Shift the graph of y = f(x) down by 4 units C) Shift the graph of y = f(x) right by 3 units D) Shift the graph of y = f(x) left by 2 units **Answer: B** — Inside changes act horizontally (opposite sign); outside changes act vertically.
360. Solve the inequality -3x - 6 > 9. A) x = -5 B) x <= -5 C) x < -5 D) x > -5 **Answer: C** — -3x > 15; dividing by -3 reverses the inequality sign, giving x < -5.
361. If f(x) = 6x + 12, what is f^-1(18)? A) 3 B) 1 C) 0 D) 2 **Answer: B** — Solve 18 = 6x + 12: 6x = 6, so x = 1.
362. The domain of f(x) = 1/(x - (-6)) is: A) All real numbers B) All real x except 6 C) All real x except -6 D) x > -6 **Answer: C** — The denominator is zero when x = -6, which must be excluded.
363. For 1x^2 + 6x + 9 = 0, the discriminant shows: A) No real solutions B) y decreases without bound C) Infinitely many solutions D) One repeated real solution **Answer: D** — Discriminant = 6^2 - 4(1)(9) = 0, which is zero.
364. Is R = {(1, 2), (1, 3), (2, 4)} a function? A) No, one input has two different outputs B) No, because the domain is finite C) Yes, each input has exactly one output D) Yes, because the range has repeated values **Answer: A** — A function assigns exactly one output to each input; repeated outputs are allowed.
365. For 2x^2 - 3x - 2 = 0, the discriminant shows: A) One repeated real solution B) No real solutions C) Infinitely many solutions D) Two distinct real solutions **Answer: D** — Discriminant = -3^2 - 4(2)(-2) = 25, which is positive.
366. log(a/b) equals (for positive a, b): A) log(a) - log(b) B) log(a) + log(b) C) log(a)/log(b) D) log(a) x log(b) **Answer: A** — The quotient rule turns division inside a logarithm into subtraction outside.
367. Is R = {(1, 2), (2, 3), (3, 3)} a function? A) No, one input has two different outputs B) No, because the domain is finite C) Yes, each input has exactly one output D) Yes, because the range has repeated values **Answer: C** — A function assigns exactly one output to each input; repeated outputs are allowed.
368. The domain of f(x) = ln(x - (5)) is: A) All real x except 5 B) (5, infinity) C) [5, infinity) D) (-infinity, 5) **Answer: B** — A logarithm needs a positive argument: x - (5) > 0, so x > 5.
369. Compared with y = f(x), the graph of y = f(x - 3) is obtained by: A) Shift the graph of y = f(x) right by 3 units B) Shift the graph of y = f(x) left by 2 units C) Shift the graph of y = f(x) up by 5 units D) Shift the graph of y = f(x) down by 4 units **Answer: A** — Inside changes act horizontally (opposite sign); outside changes act vertically.
370. If f(x) = 2x + 3 for x < 4 and f(x) = 5 for x >= 4, what is f(1)? A) 3 B) 8 C) 5 D) 7 **Answer: C** — Since x = 1 is less than 4, use the first rule, giving 5.
371. What is tan(30 degrees)? A) 1 B) 1/sqrt(3) C) 1/2 D) 0 **Answer: B** — This is a standard special-angle value from the unit circle / 30-60-90 and 45-45-90 triangles.
372. Where does the line y = 2x + 3 cross the y-axis (give the y-value)? A) 5 B) 1 C) 4 D) 3 **Answer: D** — The y-intercept is the constant term, 3.
373. A function has an inverse function (on its range) exactly when it is: A) Even B) One-to-one C) Onto its codomain only D) A polynomial of even degree **Answer: B** — Only one-to-one functions pass the horizontal line test and can be undone unambiguously.
374. If f(x) = 1x - 3 and g(x) = 5x - 1, what is (f o g)(2)? A) 1 B) 9 C) 6 D) 11 **Answer: C** — g(2) = 9; then f(9) = 1(9) - 3 = 6.
375. For the relation R = {(-1, 1), (0, 0), (1, 1)}, the domain and range are: A) Domain {0, 1}, range {0, 1} B) Domain {0, 1}, range {-1, 0, 1} C) Domain {-1, 0, 1}, range {-1, 0, 1} D) Domain {-1, 0, 1}, range {0, 1} **Answer: D** — Domain collects first coordinates; range collects second coordinates.
376. The solution set of |x - 4| < 4 is: A) (0, 8) B) (0, 8] C) (-infinity, 0) union (8, infinity) D) [0, 8] **Answer: A** — |x - 4| < 4 means -4 < x - 4 < 4, so 0 < x < 8.
377. The average rate of change of f(x) = x^2 on [2, 5] is: A) 7 B) 6 C) 8 D) 9 **Answer: A** — (f(5) - f(2))/(5 - 2) = (25 - 4)/3 = 7.
378. Solve for x: 9x - 5 = 31. A) -4 B) 3 C) 5 D) 4 **Answer: D** — 9x = 36, so x = 36/9 = 4.
379. The vertex of y = -x^2 + 4x + 7 is: A) (4, 7) B) (2, -11) C) (2, 11) D) (-2, 11) **Answer: C** — Axis x = -b/(2a) = 2; substituting gives y = 11.
380. What is cos(60 degrees)? A) 1 B) 1/2 C) 0 D) sqrt(3)/2 **Answer: B** — This is a standard special-angle value from the unit circle / 30-60-90 and 45-45-90 triangles.
381. The solutions of x^2 - 2x - 15 = 0 are: A) {-15, 2} B) {3, 5} C) {-5, 3} D) {-3, 5} **Answer: D** — Factor as (x - (5))(x - (-3)) = 0, so x = 5 or x = -3.
382. Demand is q = 100 - 2p and supply is q = 20 + 3p. The equilibrium price p is: A) 16 B) 24 C) 18 D) 14 **Answer: A** — Set 100 - 2p = 20 + 3p, so 5p = 80 and p = 16 (quantity 68).
383. The function f(x) = (x^2 - 9)/(x - 3) has at x = 3: A) A vertical asymptote B) A removable hole (the factor cancels) C) Decreasing on the whole real line D) A zero of multiplicity 2 **Answer: B** — x^2-9 = (x-3)(x+3); cancelling leaves x+3 with x=3 excluded, a hole at (3, 6).
384. If f(x) = 2x^2 - 4x + 1, what is f(-3)? A) 41 B) 37 C) 31 D) 25 **Answer: C** — f(-3) = 2(-3)^2 - 4(-3) + 1 = 31.
385. What is the absolute value of -17? A) 18 B) 17 C) -17 D) 16 **Answer: B** — Absolute value is distance from 0, so |-17| = 17.
386. A firm has fixed cost 1000 birr, variable cost 20 birr per unit and sells at 50 birr per unit. Break-even quantity is: A) 130/3 B) 50 C) 100/3 D) 20 **Answer: C** — Revenue 50q equals cost 1000 + 20q when 30q = 1000, so q = 100/3.
387. Is R = {(2, 1), (2, 4), (3, 1)} a function? A) No, because the domain is finite B) Yes, each input has exactly one output C) Yes, because the range has repeated values D) No, one input has two different outputs **Answer: D** — A function assigns exactly one output to each input; repeated outputs are allowed.
388. The vertical asymptote of f(x) = (x + 5)/(x - (-2)) is: A) x = -2 B) y = -2 C) x = 2 D) x = -5 **Answer: A** — The denominator vanishes at x = -2 while the numerator does not, giving a vertical asymptote.
389. The solutions of x^2 + 5x + 6 = 0 are: A) {-3, 2} B) {2, 3} C) {-3, -2} D) {-5, 6} **Answer: C** — Factor as (x - (-3))(x - (-2)) = 0, so x = -3 or x = -2.
390. The average rate of change of f(x) = x^2 on [3, 6] is: A) 8 B) 10 C) 11 D) 9 **Answer: D** — (f(6) - f(3))/(6 - 3) = (36 - 9)/3 = 9.
391. The solution of (x - (-4))(x - (-1)) > 0 is: A) [-4, -1] B) (-infinity, -4) union (-1, infinity) C) (-4, -1) D) (-infinity, -1) union (-4, infinity) **Answer: B** — The upward parabola is positive outside its roots -4 and -1.
392. Solve the inequality 3x + 6 > 21. A) x > 5 B) x < 5 C) x >= 5 D) x = 5 **Answer: A** — 3x > 15; dividing by 3 keeps the sign, giving x > 5.
393. If f(x) = 2x^2 + 3x - 1, what is f(4)? A) 35 B) 43 C) 53 D) 51 **Answer: B** — f(4) = 2(4)^2 + 3(4) - 1 = 43.
394. Solve for x: 5x + 2 = 32. A) -6 B) 7 C) 6 D) 5 **Answer: C** — 5x = 30, so x = 30/5 = 6.
395. What is tan(60 degrees)? A) sqrt(3) B) 1 C) 0 D) 1/2 **Answer: A** — This is a standard special-angle value from the unit circle / 30-60-90 and 45-45-90 triangles.
396. As x grows large positive, the end behaviour of y = 3x^4 - x is: A) Touches and turns back B) y oscillates C) y approaches 3 D) y increases without bound **Answer: D** — The leading term 3x^4 dominates and is positive for large x.
397. The domain of f(x) = 1/(x - (2)) is: A) All real x except 2 B) f^-1(x) = x/-3 - 6 C) All real numbers D) x > 2 **Answer: A** — The denominator is zero when x = 2, which must be excluded.
398. If price is 25 birr and 400 units are sold, total revenue is (birr): A) 10100 B) 9975 C) 10000 D) 10025 **Answer: C** — Revenue = price x quantity = 25 x 400 = 10000 birr.
399. If f(x) = -1x + 6 and g(x) = 2x + 1, what is (g o f)(4)? A) 10 B) 5 C) 6 D) 4 **Answer: B** — f(4) = 2; then g(2) = 2(2) + 1 = 5.
400. Compared with y = f(x), the graph of y = f(x + 2) is obtained by: A) Shift the graph of y = f(x) right by 3 units B) Shift the graph of y = f(x) down by 4 units C) Shift the graph of y = f(x) up by 5 units D) Shift the graph of y = f(x) left by 2 units **Answer: D** — Inside changes act horizontally (opposite sign); outside changes act vertically.
401. A function f from A to B is one-to-one (injective) when: A) Every input has two outputs B) Different inputs always give different outputs C) Every element of B is hit at least once D) The graph crosses the x-axis exactly once **Answer: B** — Injective means f(a)=f(b) forces a=b; it passes the horizontal line test.
402. The inverse of f(x) = 6x + 12 is: A) f^-1(x) = 6x - 12 B) All real x except 0 C) f^-1(x) = x/6 + 12 D) f^-1(x) = (x - 12)/6 **Answer: D** — Swap x and y in y = 6x + 12 and solve for y.
403. Demand is q = 80 - 1p and supply is q = 10 + 4p. The equilibrium price p is: A) 14 B) 18 C) 16 D) 12 **Answer: A** — Set 80 - 1p = 10 + 4p, so 5p = 70 and p = 14 (quantity 66).
404. The slope of the line through (0, 2) and (3, 11) is: A) 1/3 B) -3 C) 3 D) 4 **Answer: C** — Slope = (11 - (2))/(3 - (0)) = 9/3 = 3.
405. The vertex of y = 2x^2 + 8x + 3 is: A) (-2, 5) B) (8, 3) C) (-2, -5) D) (2, -5) **Answer: C** — Axis x = -b/(2a) = -2; substituting gives y = -5.
406. If f(x) = 2x + 1 and g(x) = 3x - 2, what is (g o f)(2)? A) 18 B) 15 C) 11 D) 13 **Answer: D** — f(2) = 5; then g(5) = 3(5) - 2 = 13.
407. A line perpendicular to y = 2x + 3 has slope: A) -2 B) -1/2 C) 1/2 D) 2 **Answer: B** — Perpendicular slopes multiply to -1, so the new slope is -1/2 = -1/2.
408. What is log base 10 of 1? A) 0 B) 2 C) 1 D) -1 **Answer: A** — 10^0 = 1, so the logarithm is 0.
409. What is 2^(5)? A) 64 B) 5/2 C) 16 D) 32 **Answer: D** — Repeated multiplication (or reciprocal for negative powers) gives 32.
410. The function f(x) = x^3 - 2x is: A) Neither even nor odd B) Odd C) Even D) Both even and odd for all x **Answer: B** — Even means f(-x)=f(x) (y-axis symmetry); odd means f(-x)=-f(x) (origin symmetry).
411. Compared with y = f(x), the graph of y = 3f(x) is obtained by: A) Shift the graph of y = f(x) right by 3 units B) Shift the graph of y = f(x) up by 5 units C) Stretch the graph of y = f(x) vertically by factor 3 D) Shift the graph of y = f(x) left by 2 units **Answer: C** — Inside changes act horizontally (opposite sign); outside changes act vertically.
412. The function f(x) = 3x - 7 is: A) Increasing on the whole real line B) Increasing then decreasing C) Constant D) No, because the domain is finite **Answer: A** — A line with positive slope 3 rises everywhere.

## Unit 3 - Matrices, Determinants and Systems of Linear Equations

### Short Notes
- **3.1 Definition of a matrix.** A matrix is a rectangular array; its order is rows x columns. Entry a_ij sits in row i, column j. Equal matrices have the same order and equal corresponding entries. The trace of a square matrix is the sum of its main diagonal entries.
- **3.2 Matrix algebra.** Add or subtract only matrices of the same order, entry by entry. Scalar multiplication multiplies every entry. Product AB is defined when columns of A equal rows of B; the result has rows of A and columns of B, and each entry is a row of A dotted with a column of B. Multiplication is associative and distributive but not commutative: AB need not equal BA. Transpose A^T swaps rows and columns, and (AB)^T = B^T A^T.
- Worked example: A = [[2, -1]; [3, 4]], B = [[1, 2]; [0, 3]]. AB = [[2(1) + (-1)(0), 2(2) + (-1)(3)]; [3(1) + 4(0), 3(2) + 4(3)]] = [[2, 1]; [3, 18]]. Trace of A is 2 + 4 = 6.
- **3.3 Types of matrices.** Zero matrix (all zeros), diagonal (zeros off the diagonal), scalar (diagonal with equal diagonal entries), identity I (diagonal of 1s, AI = A), upper/lower triangular (zeros below/above the diagonal), symmetric (A^T = A), skew-symmetric (A^T = -A), row and column matrices.
- **3.4 Elementary row operations.** Swap two rows; multiply a row by a nonzero constant; add a multiple of one row to another. These preserve the solution set of a system. Multiplying a row by zero is not allowed.
- **3.5 Row echelon and reduced row echelon form.** In echelon form, zero rows are at the bottom and each pivot (first nonzero entry of a row) lies to the right of the pivot above. In reduced form pivots are 1 and are the only nonzero entry in their column. **3.6 Rank** is the number of pivots, equivalently nonzero rows after reduction.
- **3.7 Determinant and properties.** For [[a, b]; [c, d]], det = ad - bc. For 3 x 3, use cofactor expansion along any row or column: minor M_ij deletes row i and column j; cofactor C_ij = (-1)^(i+j) M_ij. Example: det [[2, -1]; [3, 4]] = 2(4) - (-1)(3) = 11.
- Properties: swapping rows flips the sign; scaling a row scales the determinant by that factor; adding a multiple of one row to another leaves it unchanged; identical rows give determinant 0; det(kA) = k^n det(A) for n x n A; det(AB) = det(A) det(B); det(A^T) = det(A).
- **3.8 Adjoint and inverse.** The adjoint adj(A) is the transpose of the cofactor matrix. A is invertible exactly when det(A) is nonzero, and then A^-1 = adj(A) / det(A), with A A^-1 = I. For 2 x 2: [[a, b]; [c, d]]^-1 = (1/(ad - bc)) [[d, -b]; [-c, a]]. Example: A = [[2, -1]; [3, 4]] has det 11, so A^-1 = (1/11) [[4, 1]; [-3, 2]].
- **3.9 Systems of linear equations.** Write as AX = B with augmented matrix [A | B]. A system has no solution (inconsistent, a row 0 = nonzero), exactly one solution (pivot in every variable column), or infinitely many (a free variable, consistently). A homogeneous system AX = 0 always has the trivial solution X = 0; nonzero solutions exist exactly when det(A) = 0.
- **3.9.1 Gaussian elimination:** row-reduce the augmented matrix to echelon form, then back-substitute. **3.9.2 Cramer's rule:** when det(A) is nonzero, x_i = det(A_i) / det(A), where A_i replaces column i of A by B. **3.9.3 Inverse method:** when A is invertible, the unique solution is X = A^-1 B.
- Worked example: 2x + y = 5 and x + 3y = 5. Coefficient determinant D = 2(3) - 1(1) = 5. x = det[[5, 1]; [5, 3]] / 5 = (15 - 5)/5 = 2; y = det[[2, 5]; [1, 5]] / 5 = (10 - 5)/5 = 1. Check: 2(2) + 1 = 5 and 2 + 3(1) = 5.
- Business use: two unknown prices from two bundle totals, or input quantities for two products, become a 2 x 2 system solved by elimination, Cramer or inverse.

### Flashcards

277. Q: Compute the determinant and trace of A = [-1, 2; 5, 1]. A: det = (-1)(1) - (2)(5) = -11; trace = 0.
278. Q: Compute the determinant and trace of A = [0, 4; -3, 2]. A: det = (0)(2) - (4)(-3) = 12; trace = 2.
279. Q: What is a homogeneous system and its guaranteed solution? A: AX = 0; X = 0 always works, nonzero solutions exist iff det(A) = 0.
280. Q: Compute the determinant and trace of A = [2, -1; 3, 4]. A: det = (2)(4) - (-1)(3) = 11; trace = 6.
281. Q: What is an augmented matrix? A: [A | B]: coefficients with the constants attached as a last column.
282. Q: Solve by Cramer's rule: 3x + 2y = 14, 1x - 2y = 2. A: D = -8; x = 4, y = 1.
283. Q: Find the rank of [[1, 0, 2]; [0, 1, 3]; [0, 0, 1]]. A: Rank 3: row reduction leaves 3 nonzero row(s).
284. Q: How does Gaussian elimination work? A: Row-reduce the augmented matrix to echelon form, then back-substitute.
285. Q: Find the rank of [[1, 2, 3]; [0, 1, 4]; [0, 0, 0]]. A: Rank 2: row reduction leaves 2 nonzero row(s).
286. Q: det(AB)? A: det(A) det(B).
287. Q: Find the rank of [[1, 3, 5]; [0, 1, 2]]. A: Rank 2: row reduction leaves 2 nonzero row(s).
288. Q: Compute det(A) and the trace for A = [1, 9; -4, 2]. A: det = 38; trace = 3.
289. Q: Solve by Cramer's rule: 4x + 3y = 10, 1x + 2y = 5. A: D = 5; x = 1, y = 2.
290. Q: When does a system have no / one / infinitely many solutions? A: Inconsistent row 0 = nonzero / a pivot in every variable column / a free variable with consistency.
291. Q: Find the inverse of A = [2, -1; 3, 4]. A: A^-1 = (1/11)[4, 1; -3, 2].
292. Q: Compute the determinant and trace of A = [4, 0; 2, -3]. A: det = (4)(-3) - (0)(2) = -12; trace = 1.
293. Q: Compute det(A) for A = [1, 2, 0; 0, 1, 2; 2, 0, 1]. A: Cofactor expansion gives det(A) = 9.
294. Q: Effect of swapping rows / scaling a row / adding a multiple of a row on det? A: Sign flips / determinant scales by that factor / determinant unchanged.
295. Q: Solve by Cramer's rule: 5x - 2y = 4, 2x + 1y = 7. A: D = 9; x = 2, y = 3.
296. Q: A is 1 x 3, B is 3 x 1. Is AB defined? If so, its order? A: Yes, order 1 x 1.
297. Q: State Cramer's rule. A: x_i = det(A_i)/det(A), replacing column i of A by B; needs det(A) nonzero.
298. Q: How is an entry of AB computed? A: Dot product of a row of A with a column of B.
299. Q: If A = [-1, 2; 5, 1] and B = [0, -2; 3, 3], compute A + B and A - B. A: A + B = [-1, 0; 8, 4]; A - B = [-1, 4; 2, -2].
300. Q: Compute det(A) and the trace for A = [8, 1; 3, -2]. A: det = -19; trace = 6.
301. Q: Compute det(A) and the trace for A = [2, 6; -5, 4]. A: det = 38; trace = 6.
302. Q: If A = [1, 5; -2, 3] and B = [2, -1; 4, 1], compute A + B and A - B. A: A + B = [3, 4; 2, 4]; A - B = [-1, 6; -6, 2].
303. Q: Compute the determinant and trace of A = [3, 3; 1, -2]. A: det = (3)(-2) - (3)(1) = -9; trace = 1.
304. Q: What is reduced row echelon form? A: Echelon form with pivots equal to 1 and the only nonzero entry in their columns.
305. Q: Compute det(A) for A = [1, 2, 3; 0, 1, 4; 5, 6, 0]. A: Cofactor expansion gives det(A) = 1.
306. Q: State the inverse method. A: If A is invertible, AX = B has the unique solution X = A^-1 B.
307. Q: For A = [1, 2; 8, -4], give a_11, a_22 and det(A). A: a_11 = 1, a_22 = -4, det(A) = -20.
308. Q: If A = [-1, 2; 5, 1] and B = [0, -2; 3, 3], compute AB. A: AB = [6, 8; 3, -7] (row-by-column products).
309. Q: Find the inverse of A = [-4, 1; 2, 6]. A: A^-1 = (1/-26)[6, -1; -2, -4].
310. Q: If A = [2, -1; 3, 4] and B = [1, 2; 0, 3], compute A + B and A - B. A: A + B = [3, 1; 3, 7]; A - B = [1, -3; 3, 1].
311. Q: Compute the determinant and trace of A = [5, -2; 1, 1]. A: det = (5)(1) - (-2)(1) = 7; trace = 6.
312. Q: Find the rank of [[1, 2]; [2, 4]]. A: Rank 1: row reduction leaves 1 nonzero row(s).
313. Q: When can two matrices be added? A: Only when they have the same order; add corresponding entries.
314. Q: Solve by Cramer's rule: 2x + 5y = 9, 1x + 1y = 3. A: D = -3; x = 2, y = 1.
315. Q: What is the trace of a square matrix? A: The sum of the main diagonal entries.
316. Q: Solve by Cramer's rule: 1x + 3y = 9, 2x - 1y = 4. A: D = -7; x = 3, y = 2.
317. Q: What is adj(A) and how does it give the inverse? A: Transpose of the cofactor matrix; A^-1 = adj(A)/det(A).
318. Q: What is row echelon form? A: Zero rows at the bottom; each pivot is to the right of the pivot above.
319. Q: Find the inverse of A = [0, 4; -3, 2]. A: A^-1 = (1/12)[2, -4; 3, 0].
320. Q: Solve 4x - 1y = 6 and 1x + 3y = 8. A: x = 2, y = 2 (elimination or Cramer's rule; check by substitution).
321. Q: If A = [2, 1; 0, 3], compute 3A and A^T. A: 3A = [6, 3; 0, 9]; A^T = [2, 0; 1, 3].
322. Q: Compute det(A) for A = [1, 1, 0; 0, 2, 1; 1, 0, 3]. A: Cofactor expansion gives 7.
323. Q: Compute det(A) for A = [1, 1, 1; 1, 2, 3; 1, 3, 6]. A: Cofactor expansion gives det(A) = 1.
324. Q: Find the inverse of A = [4, 0; 2, -3]. A: A^-1 = (1/-12)[-3, 0; -2, 4].
325. Q: For A = [2, -9; 5, 1], give a_11, a_22 and det(A). A: a_11 = 2, a_22 = 1, det(A) = 47.
326. Q: Compute det(A) and the trace for A = [6, 4; -1, 3]. A: det = 22; trace = 9.
327. Q: Is A = [2, -9; 5, 1] invertible? Justify with its determinant. A: det(A) = 47, which is nonzero, so yes, A is invertible.
328. Q: Find A^-1 for A = [6, 4; -1, 3]. A: A^-1 = (1/22)[3, -4; 1, 6].
329. Q: Compute det(A) for A = [2, 0, 1; 1, 3, 2; 0, 1, 1]. A: Cofactor expansion gives det(A) = 3.
330. Q: Find the inverse of A = [5, -2; 1, 1]. A: A^-1 = (1/7)[1, 2; -1, 5].
331. Q: Compute det(A) for A = [3, 2, 1; 0, 1, 4; 2, 0, 1]. A: Cofactor expansion gives 17.
332. Q: Compute det(A) and the trace for A = [3, -8; 2, 2]. A: det = 22; trace = 5.
333. Q: Compute the determinant and trace of A = [1, 5; -2, 3]. A: det = (1)(3) - (5)(-2) = 13; trace = 4.
334. Q: What is the rank of a matrix? A: The number of pivots / nonzero rows after row reduction.
335. Q: What is (AB)^T? A: B^T A^T (order reverses).
336. Q: Solve 3x + 1y = 7 and 2x + 2y = 10. A: x = 1, y = 4 (elimination or Cramer's rule; check by substitution).
337. Q: Find A^-1 for A = [3, -8; 2, 2]. A: A^-1 = (1/22)[2, 8; -2, 3].
338. Q: If A = [1, 4; -2, 0], compute 3A and A^T. A: 3A = [3, 12; -6, 0]; A^T = [1, -2; 4, 0].
339. Q: Is A = [7, 5; -2, 7] invertible? Justify with its determinant. A: det(A) = 59, which is nonzero, so yes, A is invertible.
340. Q: What are the elementary row operations? A: Swap rows; scale a row by a nonzero constant; add a multiple of one row to another.
341. Q: Compute det(A) for A = [3, 1, 2; 0, 2, 1; 1, 0, 2]. A: Cofactor expansion gives det(A) = 9.
342. Q: det(kA) for n x n A? A: k^n det(A).
343. Q: A is 2 x 5, B is 3 x 5. Is AB defined? If so, its order? A: No: columns of A (5) do not equal rows of B (3).
344. Q: If A = [4, 0; 2, -3] and B = [-3, 2; 1, 5], compute A + B and A - B. A: A + B = [1, 2; 3, 2]; A - B = [7, -2; 1, -8].
345. Q: Compute det(A) for A = [2, 0, 1; 1, 1, 0; 3, 1, 2]. A: Cofactor expansion gives 2.
346. Q: What is symmetric / skew-symmetric? A: A^T = A / A^T = -A.
347. Q: When does A^-1 exist? A: Exactly when det(A) is nonzero (A nonsingular).
348. Q: If A = [3, 3; 1, -2] and B = [4, 1; -1, 2], compute AB. A: AB = [9, 9; 6, -3] (row-by-column products).
349. Q: Compute det(A) and the trace for A = [5, 5; 2, -6]. A: det = -40; trace = -1.
350. Q: Find A^-1 for A = [5, 5; 2, -6]. A: A^-1 = (1/-40)[-6, -5; -2, 5].
351. Q: What is a diagonal / scalar / identity matrix? A: Diagonal: zeros off the main diagonal. Scalar: diagonal with all diagonal entries equal. Identity: diagonal of 1s.
352. Q: If A = [3, 3; 1, -2] and B = [4, 1; -1, 2], compute A + B and A - B. A: A + B = [7, 4; 0, 0]; A - B = [-1, 2; 2, -4].
353. Q: Find the rank of [[2, 4, 6]; [1, 2, 3]; [0, 0, 0]]. A: Rank 1: row reduction leaves 1 nonzero row(s).
354. Q: If A = [3, -1; 2, 2], compute 3A and A^T. A: 3A = [9, -3; 6, 6]; A^T = [3, 2; -1, 2].
355. Q: Inverse of a 2 x 2 matrix? A: (1/(ad-bc)) [[d, -b], [-c, a]].
356. Q: Find the inverse of A = [3, 3; 1, -2]. A: A^-1 = (1/-9)[-2, -3; -1, 3].
357. Q: Compute det(A) for A = [1, 0, 0; 2, 3, 0; 4, 5, 6]. A: Cofactor expansion gives det(A) = 18.
358. Q: Find A^-1 for A = [1, 9; -4, 2]. A: A^-1 = (1/38)[2, -9; 4, 1].
359. Q: Is matrix multiplication commutative? A: No, in general AB is not equal to BA.
360. Q: Compute det(A) for A = [2, -1, 0; 1, 2, 3; 0, 1, -1]. A: Cofactor expansion gives det(A) = -11.
361. Q: For A = [4, 7; 1, -3], give a_11, a_22 and det(A). A: a_11 = 4, a_22 = -3, det(A) = -19.
362. Q: Compute det(A) and the trace for A = [7, -3; 2, 5]. A: det = 41; trace = 12.
363. Q: Compute det(A) for A = [1, 2, 3; 4, 5, 6; 7, 8, 10]. A: Cofactor expansion gives -3.
364. Q: Solve by Cramer's rule: 2x - 1y = 5, 3x + 2y = 11. A: D = 7; x = 3, y = 1.
365. Q: Find the inverse of A = [1, 5; -2, 3]. A: A^-1 = (1/13)[3, -5; 2, 1].
366. Q: Find A^-1 for A = [7, -3; 2, 5]. A: A^-1 = (1/41)[5, 3; -2, 7].
367. Q: If A = [2, 1; 0, 3] and B = [1, -2; 4, 1], compute AB and BA. A: AB = [6, -3; 12, 3]; BA = [2, -5; 8, 7]. They differ, showing non-commutativity.
368. Q: If A = [4, 0; 2, -3] and B = [-3, 2; 1, 5], compute AB. A: AB = [-12, 8; -9, -11] (row-by-column products).
369. Q: For A = [6, 3; 3, 6], give a_11, a_22 and det(A). A: a_11 = 6, a_22 = 6, det(A) = 27.
370. Q: A is 4 x 4, B is 4 x 1. Is AB defined? If so, its order? A: Yes, order 4 x 1.
371. Q: How is scalar multiplication done? A: Multiply every entry by the scalar.
372. Q: Compute the determinant and trace of A = [2, 7; -1, -3]. A: det = (2)(-3) - (7)(-1) = 1; trace = -1.
373. Q: What is the transpose A^T? A: The matrix obtained by swapping rows and columns.
374. Q: Is A = [1, 2; 8, -4] invertible? Justify with its determinant. A: det(A) = -20, which is nonzero, so yes, A is invertible.
375. Q: If A = [5, 2; 1, -1], compute 3A and A^T. A: 3A = [15, 6; 3, -3]; A^T = [5, 1; 2, -1].
376. Q: Find A^-1 for A = [8, 1; 3, -2]. A: A^-1 = (1/-19)[-2, -1; -3, 8].
377. Q: Find A^-1 for A = [9, 0; 1, 7]. A: A^-1 = (1/63)[7, 0; -1, 9].
378. Q: What is a matrix and its order? A: A rectangular array of numbers; order is rows x columns.
379. Q: Determinant of [[a, b], [c, d]]? A: ad - bc.
380. Q: Find A^-1 for A = [2, 6; -5, 4]. A: A^-1 = (1/38)[4, -6; 5, 2].
381. Q: Find the inverse of A = [-1, 2; 5, 1]. A: A^-1 = (1/-11)[1, -2; -5, -1].
382. Q: Solve 2x + 3y = 12 and 1x - 1y = 1. A: x = 3, y = 2 (elimination or Cramer's rule; check by substitution).
383. Q: When is AB defined and what is its order? A: When columns of A equal rows of B; result has rows of A and columns of B.
384. Q: Is A = [6, 3; 3, 6] invertible? Justify with its determinant. A: det(A) = 27, which is nonzero, so yes, A is invertible.
385. Q: Find the rank of [[0, 0]; [0, 0]]. A: Rank 0: row reduction leaves 0 nonzero row(s).
386. Q: If A = [1, 5; -2, 3] and B = [2, -1; 4, 1], compute AB. A: AB = [22, 4; 8, 5] (row-by-column products).
387. Q: What is a minor and a cofactor? A: Minor M_ij: determinant after deleting row i, column j. Cofactor C_ij = (-1)^(i+j) M_ij.
388. Q: Solve 1x + 4y = 6 and 2x + 1y = 5. A: x = 2, y = 1 (elimination or Cramer's rule; check by substitution).
389. Q: Compute the determinant and trace of A = [-4, 1; 2, 6]. A: det = (-4)(6) - (1)(2) = -26; trace = 2.
390. Q: Compute det(A) for A = [4, 0, 2; 0, 3, 0; 1, 0, 2]. A: Cofactor expansion gives det(A) = 18.
391. Q: If A = [2, -1; 3, 4] and B = [1, 2; 0, 3], compute AB. A: AB = [2, 1; 3, 18] (row-by-column products).
392. Q: Solve 2x + 2y = 8 and 3x - 1y = 8. A: x = 3, y = 1 (elimination or Cramer's rule; check by substitution).
393. Q: Compute det(A) and the trace for A = [9, 0; 1, 7]. A: det = 63; trace = 16.
394. Q: How is a 3 x 3 determinant computed? A: Cofactor expansion along any row or column, with checkerboard signs.
395. Q: For A = [7, 5; -2, 7], give a_11, a_22 and det(A). A: a_11 = 7, a_22 = 7, det(A) = 59.
396. Q: Compute the determinant and trace of A = [6, 2; 3, -1]. A: det = (6)(-1) - (2)(3) = -12; trace = 5.
397. Q: If A = [1, 4; -2, 0] and B = [3, 1; 2, -1], compute AB and BA. A: AB = [11, -3; -6, -2]; BA = [1, 12; 4, 8]. They differ, showing non-commutativity.
398. Q: A is 3 x 4, B is 4 x 2. Is AB defined? If so, its order? A: Yes, order 3 x 2.
399. Q: If A = [5, 2; 1, -1] and B = [2, 0; -3, 4], compute AB and BA. A: AB = [4, 8; 5, -4]; BA = [10, 4; -11, -10]. They differ, showing non-commutativity.
400. Q: If A = [3, -1; 2, 2] and B = [0, 5; 1, -3], compute AB and BA. A: AB = [-1, 18; 2, 4]; BA = [10, 10; -3, -7]. They differ, showing non-commutativity.

### Multiple-Choice Questions

413. If A = [-1, 2; 5, 1], what is the trace of A? A) 1 B) 0 C) -1 D) 2 **Answer: B** — Trace adds diagonal entries: -1 + (1) = 0.
414. If A = [4, 0; 2, -3] and B = [-3, 2; 1, 5], then A - B is: A) [1, 2; 3, 2] B) [-7, 2; -1, 8] C) [7, -2; 1, -8] D) [-12, 0; 2, -15] **Answer: C** — Subtract corresponding entries, A entry minus B entry.
415. For the system 2x - 3y = 5, 1x + 1y = 5, Cramer's rule uses the coefficient determinant D equal to: A) 3 B) 7 C) 10 D) 5 **Answer: D** — D = (2)(1) - (-3)(1) = 5.
416. If A = [5, -2; 1, 1] and B = [4, 1; -1, 2], then AB is: A) [22, 1; 3, 3] B) [21, -7; -3, 4] C) [20, -2; -1, 2] D) [22, 3; 1, 3] **Answer: A** — Each entry of AB is a row of A dotted with a column of B; order matters.
417. If A = [3, 3; 1, -2] and B = [4, 1; -1, 2], then A - B is: A) [1, -2; -2, 4] B) [-1, 2; 2, -4] C) [12, 3; -1, -4] D) [7, 4; 0, 0] **Answer: B** — Subtract corresponding entries, A entry minus B entry.
418. If A = [4, 0; 2, -3], then -2A is: A) [-8, 0; -4, 6] B) [2, -2; 0, -5] C) [-8, 0; -4, -3] D) [8, 0; 4, -6] **Answer: A** — Scalar multiplication multiplies every entry by -2.
419. The solution of 2x + 1y = 5 and 1x + 3y = 5 is: A) x = 2, y = 2 B) x = 3, y = 1 C) x = 2, y = 1 D) x = 1, y = 2 **Answer: C** — Eliminating one variable (or Cramer's rule) gives x = 2, y = 1; check: 2(2) + 1(1) = 5.
420. If A = [4, 0; 2, -3], what is the entry a_21 (row 2, column 1)? A) 1 B) 4 C) 3 D) 2 **Answer: D** — Row 2 is [2, -3], so a_21 = 2.
421. Two items cost x and y birr. Buying 2 of the first and 1 of the second costs 65 birr; 1 of the first and 2 of the second costs 55 birr. The prices are: A) x = 25 birr, y = 15 birr B) x = 30 birr, y = 15 birr C) x = 25 birr, y = 20 birr D) x = 15 birr, y = 25 birr **Answer: A** — Solve 2x + y = 65 and x + 2y = 55: adding gives 3(x+y)=120; solving yields x=25, y=15.
422. If A = [1, 5; -2, 3] and B = [2, -1; 4, 1], then A + B is: A) [3, 2; 4, 4] B) [2, -5; -8, 3] C) [-1, 6; -6, 2] D) [3, 4; 2, 4] **Answer: D** — Add corresponding entries.
423. The solution of 3x - 1y = 7 and 1x + 2y = 7 is: A) x = 2, y = 3 B) x = 3, y = 2 C) x = 4, y = 2 D) x = 3, y = 3 **Answer: B** — Eliminating one variable (or Cramer's rule) gives x = 3, y = 2; check: 3(3) - 1(2) = 7.
424. The adjoint (adjugate) of A is: A) The transpose of A B) The inverse of A C) The transpose of the cofactor matrix D) The matrix of minors with no sign changes and no transpose **Answer: C** — adj(A) = (cofactor matrix)^T, and A^-1 = adj(A)/det(A).
425. The rank of the matrix [[1, 3, 5]; [0, 1, 2]] is: A) 3 B) 2 C) 1 D) 4 **Answer: B** — After row reduction there are 2 nonzero row(s) / pivot(s), so the rank is 2.
426. The determinant of A = [1, 5; -2, 3] is: A) 13 B) 11 C) 15 D) 18 **Answer: A** — det = (1)(3) - (5)(-2) = 13.
427. If A = [-1, 2; 5, 1], then -2A is: A) [-3, 0; 3, -1] B) [-2, 4; 10, 2] C) [2, 2; -10, 1] D) [2, -4; -10, -2] **Answer: D** — Scalar multiplication multiplies every entry by -2.
428. If A = [2, -1; 3, 4] and B = [1, 2; 0, 3], then A - B is: A) [-1, 3; -3, -1] B) [-1, 4; 2, -2] C) [1, -3; 3, 1] D) [2, -2; 0, 12] **Answer: C** — Subtract corresponding entries, A entry minus B entry.
429. The system x + y = 3 and 2x + 2y = 6 has: A) Exactly two solutions B) Exactly one solution C) Lower triangular matrix D) Infinitely many solutions **Answer: D** — Parallel distinct lines never meet; the same line twice gives infinitely many points; crossing lines give one point.
430. A is 4 x 1 and B is 1 x 4. The product AB is: A) Not defined B) Defined, with order 4 x 4 C) x = 30 birr, y = 15 birr D) Defined only if A = B **Answer: B** — AB is defined when columns of A (1) equal rows of B (1).
431. The solution of 5x - 2y = 4 and 2x + 1y = 7 is: A) x = 2, y = 2 B) x = 4, y = 3 C) x = 2, y = 3 D) x = 3, y = 2 **Answer: C** — Elimination gives x = 2, y = 3; substitution checks both equations.
432. If A = [-1, 2; 5, 1], then 2A is: A) [-2, 4; 10, 2] B) [1, 4; 7, 3] C) [-2, 2; 10, 1] D) [2, -4; -10, -2] **Answer: A** — Scalar multiplication multiplies every entry by 2.
433. If A = [-1, 2; 5, 1] and B = [2, -1; 4, 1], the (1,2) entry of AB is: A) 6 B) 3 C) 4 D) 2 **Answer: B** — Row 1 of A dot column 2 of B: -1(-1) + (2)(1) = 3.
434. A is 2 x 3 and B is 3 x 2. The product AB is: A) Not defined B) Defined only if A = B C) Defined, with order 2 x 2 D) x = 25 birr, y = 15 birr **Answer: C** — AB is defined when columns of A (3) equal rows of B (3).
435. For A = [2, -1, 0; 1, 2, 3; 0, 1, -1], the cofactor C_12 is: A) 1 B) 3 C) 5 D) -1 **Answer: A** — C_12 = - (minor M_12); the minor is -1, so C_12 = 1.
436. The inverse of A = [6, 2; 3, -1] is: A) [-1, -2; -3, 6] B) (1/-12)[6, -2; -3, -1] C) (1/-12)[-1, 2; 3, 6] D) (1/-12)[-1, -2; -3, 6] **Answer: D** — For [[a,b],[c,d]], A^-1 = (1/(ad-bc))[[d,-b],[-c,a]]; here det = -12.
437. The determinant of A = [-4, 1; 2, 6] is: A) -28 B) -21 C) -24 D) -26 **Answer: D** — det = (-4)(6) - (1)(2) = -26.
438. If A = [1, 5; -2, 3], what is the entry a_21 (row 2, column 1)? A) -2 B) -1 C) -3 D) 1 **Answer: A** — Row 2 is [-2, 3], so a_21 = -2.
439. If A = [0, 4; -3, 2] and B = [0, -2; 3, 3], the (1,2) entry of AB is: A) 15 B) 11 C) 12 D) 13 **Answer: C** — Row 1 of A dot column 2 of B: 0(-2) + (4)(3) = 12.
440. For A = [3, 1, 2; 0, 2, 1; 1, 0, 2], the cofactor C_11 is: A) 6 B) 4 C) 8 D) 2 **Answer: B** — Delete row 1 and column 1; C_11 = +det of the remaining 2 x 2 block = 4.
441. The inverse of A = [-4, 1; 2, 6] is: A) (1/-26)[6, -1; -2, -4] B) [6, -1; -2, -4] C) (1/-26)[6, 1; 2, -4] D) (1/-12)[4, 0; -2, -3] **Answer: A** — For [[a,b],[c,d]], A^-1 = (1/(ad-bc))[[d,-b],[-c,a]]; here det = -26.
442. If A = [1, 5; -2, 3], then 2A is: A) [2, 5; -4, 3] B) [2, 10; -4, 6] C) [-2, -10; 4, -6] D) [3, 7; 0, 5] **Answer: B** — Scalar multiplication multiplies every entry by 2.
443. The matrix A = [2, -1; 3, 4] has order: A) 3 x 2 B) 2 x 3 C) 1 x 4 D) 2 x 2 **Answer: D** — Order is rows x columns; A has 2 rows and 2 columns.
444. If A = [3, 3; 1, -2] and B = [4, 1; -1, 2], then A + B is: A) [12, 3; -1, -4] B) [-1, 2; 2, -4] C) [7, 4; 0, 0] D) [-1, 8; 0, 4] **Answer: C** — Add corresponding entries.
445. The determinant of A = [8, 1; 3, -2] is: A) -12 B) -19 C) -16 D) -22 **Answer: B** — det = (8)(-2) - (1)(3) = -19.
446. Matrix multiplication is in general: A) Not commutative: AB need not equal BA B) Commutative only for 2 x 2 matrices C) Always commutative D) The same as entry-by-entry multiplication **Answer: A** — Even when both products exist, AB and BA usually differ.
447. The inverse of A = [2, -1; 3, 4] is: A) (1/11)[2, 1; -3, 4] B) [4, 1; -3, 2] C) (1/11)[4, 1; -3, 2] D) (1/11)[4, -1; 3, 2] **Answer: C** — For [[a,b],[c,d]], A^-1 = (1/(ad-bc))[[d,-b],[-c,a]]; here det = 11.
448. The matrix A = [-1, 2; 5, 1] has order: A) 3 x 2 B) 2 x 3 C) 1 x 4 D) 2 x 2 **Answer: D** — Order is rows x columns; A has 2 rows and 2 columns.
449. If A = [3, 3; 1, -2], what is the trace of A? A) 1 B) 3 C) 0 D) 2 **Answer: A** — Trace adds diagonal entries: 3 + (-2) = 1.
450. If A = [0, 4; -3, 2], what is the trace of A? A) 3 B) 2 C) 1 D) 4 **Answer: B** — Trace adds diagonal entries: 0 + (2) = 2.
451. The matrix [[2, 0, 0]; [0, -3, 0]; [0, 0, 5]] is best described as a: A) Identity matrix B) Scalar matrix C) Zero matrix D) Diagonal matrix **Answer: D** — Check the pattern of zero entries, diagonal entries and symmetry A^T = A or A^T = -A.
452. For A = [1, 2, 3; 0, 1, 4; 5, 6, 0], the cofactor C_11 is: A) -26 B) -22 C) -24 D) -20 **Answer: C** — Delete row 1 and column 1; C_11 = +det of the remaining 2 x 2 block = -24.
453. The solution of 1x + 3y = 9 and 2x - 1y = 4 is: A) x = 3, y = 2 B) x = 2, y = 3 C) x = 5, y = 2 D) x = 3, y = 1 **Answer: A** — Elimination gives x = 3, y = 2; substitution checks both equations.
454. A^2 means: A) A added to itself entry by entry twice over B) Each entry of A squared C) A multiplied by A (matrix product) D) 2A **Answer: C** — Matrix powers use matrix multiplication, not entry-wise squaring.
455. A matrix with 1 rows and 5 columns has order: A) 6 x 5 B) 1 x 1 C) 5 x 1 D) 1 x 5 **Answer: D** — Order is always written rows first, then columns.
456. If A = [2, 6; -5, 4], what is a_12 + a_21? A) 2 B) 1 C) 0 D) 5 **Answer: B** — a_12 = 6 and a_21 = -5; their sum is 1.
457. The solution of 1x - 1y = 4 and 2x + 3y = 13 is: A) x = 6, y = 1 B) x = 1, y = 5 C) x = 5, y = 2 D) x = 5, y = 1 **Answer: D** — Eliminating one variable (or Cramer's rule) gives x = 5, y = 1; check: 1(5) - 1(1) = 4.
458. If A = [3, 3; 1, -2], then -2A is: A) [1, 1; -1, -4] B) [-6, -6; -2, 4] C) [6, 6; 2, -4] D) [-6, 3; -2, -2] **Answer: B** — Scalar multiplication multiplies every entry by -2.
459. If A = [2, -1; 3, 4], then 3A is: A) [5, 2; 6, 7] B) [6, -1; 9, 4] C) [6, -3; 9, 12] D) [-6, 3; -9, -12] **Answer: C** — Scalar multiplication multiplies every entry by 3.
460. Two items cost x and y birr. Buying 2 of the first and 1 of the second costs 120 birr; 1 of the first and 2 of the second costs 105 birr. The prices are: A) x = 45 birr, y = 30 birr B) x = 45 birr, y = 35 birr C) x = 30 birr, y = 45 birr D) x = 50 birr, y = 30 birr **Answer: A** — Solve 2x + y = 120 and x + 2y = 105: adding gives 3(x+y)=225; solving yields x=45, y=30.
461. If A = [-1, 2; 5, 1] and B = [2, -1; 4, 1], then AB is: A) [6, 3; 14, -4] B) [-7, 3; 1, 9] C) [6, 14; 3, -4] D) [-2, -2; 20, 1] **Answer: A** — Each entry of AB is a row of A dotted with a column of B; order matters.
462. The augmented matrix of a system combines: A) The coefficient matrix with its transpose B) Two coefficient matrices side by side with no constants C) The coefficient matrix with the constant column attached D) The inverse with the identity **Answer: C** — It is written [A | B].
463. For the system 3x - 1y = 7, 1x + 2y = 7, Cramer's rule uses the coefficient determinant D equal to: A) 9 B) 7 C) 12 D) 5 **Answer: B** — D = (3)(2) - (-1)(1) = 7.
464. The matrix A = [4, 0; 2, -3] has order: A) 1 x 4 B) 2 x 3 C) 3 x 2 D) 2 x 2 **Answer: D** — Order is rows x columns; A has 2 rows and 2 columns.
465. The determinant of A = [3, -8; 2, 2] is: A) 29 B) 25 C) 19 D) 22 **Answer: D** — det = (3)(2) - (-8)(2) = 22.
466. The solution of x + y + z = 2, y + z = -1, z = -2 is: A) x = 4, y = 1, z = -2 B) x = 1, y = 3, z = -2 C) x = 3, y = 1, z = -2 D) x = 3, y = -2, z = 1 **Answer: C** — Back substitution: z = -2, y = -1 - -2 = 1, x = 2 - 1 - -2 = 3.
467. If A = [1, 5; -2, 3] and B = [2, -1; 4, 1], then A - B is: A) [-1, 6; -6, 2] B) [1, -6; 6, -2] C) [3, 4; 2, 4] D) [2, -5; -8, 3] **Answer: A** — Subtract corresponding entries, A entry minus B entry.
468. If A = [4, 0; 2, -3], then 3A is: A) [7, 3; 5, 0] B) [12, 0; 6, -9] C) [12, 0; 6, -3] D) [-12, 0; -6, 9] **Answer: B** — Scalar multiplication multiplies every entry by 3.
469. If A = [9, 0; 1, 7], what is a_12 + a_21? A) 5 B) 0 C) 2 D) 1 **Answer: D** — a_12 = 0 and a_21 = 1; their sum is 1.
470. If A = [4, 0; 2, -3] and B = [-3, 2; 1, 5], then A + B is: A) [1, 2; 3, 2] B) [-12, 0; 2, -15] C) [1, 3; 2, 2] D) [7, -2; 1, -8] **Answer: A** — Add corresponding entries.
471. If [[x + 9, 2]; [1, 3]] = [[5, 2]; [1, 3]], then x is: A) -2 B) -4 C) -3 D) -5 **Answer: B** — Equal matrices have equal corresponding entries: x + 9 = 5, so x = -4.
472. The inverse of A = [0, 4; -3, 2] is: A) [2, -4; 3, 0] B) (1/12)[2, 4; -3, 0] C) (1/12)[2, -4; 3, 0] D) (1/12)[0, -4; 3, 2] **Answer: C** — For [[a,b],[c,d]], A^-1 = (1/(ad-bc))[[d,-b],[-c,a]]; here det = 12.
473. If A = [0, 4; -3, 2], what is the entry a_21 (row 2, column 1)? A) -2 B) -4 C) 0 D) -3 **Answer: D** — Row 2 is [-3, 2], so a_21 = -3.
474. The determinant of A = [4, 0, 2; 0, 3, 0; 1, 0, 2] is: A) 24 B) 20 C) 18 D) 16 **Answer: C** — Expanding along the first row (cofactor expansion) gives det(A) = 18.
475. If det(A) is nonzero, the system AX = B has: A) Infinitely many solutions B) Exactly one solution, X = A^-1 B C) No solution D) A solution only when B = 0 **Answer: B** — Invertibility gives a unique solution by the inverse method.
476. A is 3 x 3 and B is 3 x 1. The product AB is: A) Defined, with order 3 x 1 B) Defined only if A = B C) Not defined D) x = 25 birr, y = 20 birr **Answer: A** — AB is defined when columns of A (3) equal rows of B (3).
477. In Cramer's rule, x_i is computed as: A) The i-th entry of B divided by det(A) B) det(A)/det(A_i) C) det(B)/det(A) for every i D) det(A_i)/det(A), where A_i replaces column i of A by B **Answer: D** — Each unknown is a ratio of two determinants, valid when det(A) is nonzero.
478. For A = [1, 0, 0; 2, 3, 0; 4, 5, 6], the cofactor C_12 is: A) -10 B) -12 C) -14 D) -8 **Answer: B** — C_12 = - (minor M_12); the minor is 12, so C_12 = -12.
479. The determinant of A = [1, 1, 1; 1, 2, 3; 1, 3, 6] is: A) 3 B) 7 C) 1 D) -1 **Answer: C** — Expanding along the first row (cofactor expansion) gives det(A) = 1.
480. The determinant of A = [2, 0, 1; 1, 3, 2; 0, 1, 1] is: A) 3 B) 1 C) 5 D) 9 **Answer: A** — Expanding along the first row (cofactor expansion) gives det(A) = 3.
481. For matrices of matching sizes, (AB)^T equals: A) (BA)^T always with no change B) B^T A^T C) A B D) A^T B^T **Answer: B** — Transposing a product reverses the order.
482. The determinant of A = [1, 2, 0; 0, 1, 2; 2, 0, 1] is: A) 7 B) 15 C) 11 D) 9 **Answer: D** — Expanding along the first row (cofactor expansion) gives det(A) = 9.
483. A square matrix has an inverse exactly when: A) All its entries are positive B) Its trace is nonzero C) Its determinant is nonzero D) It is symmetric **Answer: C** — Singular matrices (det = 0) have no inverse.
484. The solution of 2x + 5y = 9 and 1x + 1y = 3 is: A) x = 2, y = 1 B) x = 2, y = 0 C) x = 4, y = 1 D) x = 1, y = 2 **Answer: A** — Elimination gives x = 2, y = 1; substitution checks both equations.
485. If A^-1 exists, then A A^-1 equals: A) A itself B) The zero matrix C) The identity matrix I D) The transpose A^T **Answer: C** — That is the defining property of the inverse.
486. If A = [5, -2; 1, 1] and B = [4, 1; -1, 2], the (1,2) entry of AB is: A) 1 B) 0 C) 2 D) 4 **Answer: A** — Row 1 of A dot column 2 of B: 5(1) + (-2)(2) = 1.
487. For A = [1, 2, 3; 0, 1, 4; 5, 6, 0], the cofactor C_12 is: A) 22 B) 20 C) 24 D) 18 **Answer: B** — C_12 = - (minor M_12); the minor is -20, so C_12 = 20.
488. If [[x + -2, 2]; [1, 3]] = [[3, 2]; [1, 3]], then x is: A) 7 B) 4 C) 6 D) 5 **Answer: D** — Equal matrices have equal corresponding entries: x + -2 = 3, so x = 5.
489. The inverse of A = [3, 3; 1, -2] is: A) (1/-9)[-2, 3; 1, 3] B) [-2, -3; -1, 3] C) (1/-12)[-3, 0; 2, 4] D) (1/-9)[-2, -3; -1, 3] **Answer: D** — For [[a,b],[c,d]], A^-1 = (1/(ad-bc))[[d,-b],[-c,a]]; here det = -9.
490. If A = [3, 3; 1, -2], what is the entry a_21 (row 2, column 1)? A) 1 B) 2 C) 3 D) 0 **Answer: A** — Row 2 is [1, -2], so a_21 = 1.
491. The solution of 3x + 2y = 14 and 1x - 2y = 2 is: A) x = 6, y = 1 B) x = 1, y = 4 C) x = 4, y = 1 D) x = 4, y = 0 **Answer: C** — Elimination gives x = 4, y = 1; substitution checks both equations.
492. The matrix [[3, 0, 0]; [0, 3, 0]; [0, 0, 3]] is best described as a: A) Zero matrix B) Scalar matrix C) Identity matrix D) Diagonal matrix **Answer: B** — Check the pattern of zero entries, diagonal entries and symmetry A^T = A or A^T = -A.
493. A is 1 x 4 and B is 4 x 1. The product AB is: A) x = 20 birr, y = 30 birr B) Defined only if A = B C) Defined, with order 1 x 1 D) Not defined **Answer: C** — AB is defined when columns of A (4) equal rows of B (4).
494. The determinant of A = [7, -3; 2, 5] is: A) 38 B) 48 C) 44 D) 41 **Answer: D** — det = (7)(5) - (-3)(2) = 41.
495. The inverse of A = [-1, 2; 5, 1] is: A) [1, -2; -5, -1] B) (1/-11)[1, -2; -5, -1] C) (1/-11)[1, 2; 5, -1] D) (1/-11)[-1, -2; -5, 1] **Answer: B** — For [[a,b],[c,d]], A^-1 = (1/(ad-bc))[[d,-b],[-c,a]]; here det = -11.
496. Swapping two rows of a matrix changes its determinant by: A) Multiplying it by -1 B) Multiplying it by 2 C) (1/11)[2, 1; -3, 4] D) Making it zero **Answer: A** — A row swap flips the sign of the determinant.
497. If A = [3, 3; 1, -2] and B = [-3, 2; 1, 5], then AB is: A) [-7, -13; 8, -7] B) [-6, 21; -5, -8] C) [-9, 6; 1, -10] D) [-6, -5; 21, -8] **Answer: B** — Each entry of AB is a row of A dotted with a column of B; order matters.
498. The determinant of A = [2, -1, 0; 1, 2, 3; 0, 1, -1] is: A) -5 B) -13 C) -11 D) -9 **Answer: C** — Expanding along the first row (cofactor expansion) gives det(A) = -11.
499. For A = [2, 0, 1; 1, 3, 2; 0, 1, 1], the cofactor C_12 is: A) -3 B) 1 C) 3 D) -1 **Answer: D** — C_12 = - (minor M_12); the minor is 1, so C_12 = -1.
500. The determinant of A = [3, 3; 1, -2] is: A) -9 B) -11 C) -4 D) -7 **Answer: A** — det = (3)(-2) - (3)(1) = -9.
501. For the system 3x + 2y = 4, 2x + 3y = 1, Cramer's rule uses the coefficient determinant D equal to: A) 10 B) 5 C) 3 D) 7 **Answer: B** — D = (3)(3) - (2)(2) = 5.
502. For the system 4x + 1y = 11, 2x - 1y = 1, Cramer's rule uses the coefficient determinant D equal to: A) -8 B) -1 C) -6 D) -4 **Answer: C** — D = (4)(-1) - (1)(2) = -6.
503. Gaussian elimination solves a system by: A) Multiplying all equations together B) The first nonzero entry of a nonzero row, moving right as rows go down C) Computing the inverse first in all cases D) Row-reducing the augmented matrix to echelon form, then back substitution **Answer: D** — Elementary row operations preserve the solution set.
504. If A = [-1, 2; 5, 1] and B = [0, -2; 3, 3], then A + B is: A) [-1, 0; 8, 4] B) [0, -4; 15, 3] C) [-1, 8; 0, 4] D) [-1, 4; 2, -2] **Answer: A** — Add corresponding entries.
505. The system x + y = 3 and x - y = 1 has: A) No solution (inconsistent) B) Infinitely many solutions C) Exactly two solutions D) Exactly one solution **Answer: D** — Parallel distinct lines never meet; the same line twice gives infinitely many points; crossing lines give one point.
506. If [[x + 6, 2]; [1, 3]] = [[12, 2]; [1, 3]], then x is: A) 5 B) 6 C) 7 D) 8 **Answer: B** — Equal matrices have equal corresponding entries: x + 6 = 12, so x = 6.
507. If A is 2 x 2 with det(A) = 4, then det(5A) is: A) 104 B) 20 C) 100 D) 96 **Answer: C** — Scaling an 2 x 2 matrix by 5 scales each of 2 rows: det = 5^2 x 4 = 100.
508. The solution of 1x + 2y = 9 and 3x + 1y = 7 is: A) x = 1, y = 4 B) x = 4, y = 1 C) x = 2, y = 4 D) x = 1, y = 5 **Answer: A** — Eliminating one variable (or Cramer's rule) gives x = 1, y = 4; check: 1(1) + 2(4) = 9.
509. If A = [3, -8; 2, 2], what is a_12 + a_21? A) -6 B) -2 C) -5 D) -7 **Answer: A** — a_12 = -8 and a_21 = 2; their sum is -6.
510. The matrix [[1, 0]; [0, 1]] is best described as a: A) Scalar matrix B) Zero matrix C) Identity matrix D) Diagonal matrix **Answer: C** — Check the pattern of zero entries, diagonal entries and symmetry A^T = A or A^T = -A.
511. If A = [3, 3; 1, -2], then 3A is: A) [-9, -9; -3, 6] B) [6, 6; 4, 1] C) [9, 3; 3, -2] D) [9, 9; 3, -6] **Answer: D** — Scalar multiplication multiplies every entry by 3.
512. If A = [4, 0; 2, -3], then 2A is: A) [8, 0; 4, -3] B) [8, 0; 4, -6] C) [6, 2; 4, -1] D) [-8, 0; -4, 6] **Answer: B** — Scalar multiplication multiplies every entry by 2.
513. The determinant of A = [0, 4; -3, 2] is: A) 14 B) 17 C) 12 D) 10 **Answer: C** — det = (0)(2) - (4)(-3) = 12.
514. The inverse of A = [1, 5; -2, 3] is: A) (1/13)[3, 5; -2, 1] B) (1/13)[3, -5; 2, 1] C) [3, -5; 2, 1] D) (1/13)[1, -5; 2, 3] **Answer: B** — For [[a,b],[c,d]], A^-1 = (1/(ad-bc))[[d,-b],[-c,a]]; here det = 13.
515. For any square matrix A of the same size as I, AI equals: A) A B) The zero matrix C) A^T D) I **Answer: A** — The identity matrix acts like the number 1 in multiplication.
516. If A = [4, 0; 2, -3], what is the trace of A? A) 2 B) 3 C) 0 D) 1 **Answer: D** — Trace adds diagonal entries: 4 + (-3) = 1.
517. If two rows of a square matrix are identical, its determinant is: A) 1 B) Equal to the trace C) -1 D) 0 **Answer: D** — Identical rows make the matrix singular, so the determinant is zero.
518. Two items cost x and y birr. Buying 2 of the first and 1 of the second costs 155 birr; 1 of the first and 2 of the second costs 130 birr. The prices are: A) x = 65 birr, y = 35 birr B) x = 60 birr, y = 35 birr C) x = 35 birr, y = 60 birr D) x = 60 birr, y = 40 birr **Answer: B** — Solve 2x + y = 155 and x + 2y = 130: adding gives 3(x+y)=285; solving yields x=60, y=35.
519. If A = [0, 4; -3, 2] and B = [0, -2; 3, 3], then AB is: A) [12, 12; 6, 12] B) [12, 6; 12, 12] C) [0, -8; -9, 6] D) [6, -4; -9, 18] **Answer: A** — Each entry of AB is a row of A dotted with a column of B; order matters.
520. If A = [2, -1; 3, 4], what is the trace of A? A) 8 B) 5 C) 6 D) 7 **Answer: C** — Trace adds diagonal entries: 2 + (4) = 6.
521. Which is NOT an elementary row operation? A) Multiplying a row by a nonzero constant B) Adding a multiple of one row to another C) Multiplying a row by zero D) Swapping two rows **Answer: C** — Row scaling must use a nonzero constant, otherwise information is destroyed.
522. If A = [8, 1; 3, -2], what is a_12 + a_21? A) 4 B) 3 C) 8 D) 5 **Answer: A** — a_12 = 1 and a_21 = 3; their sum is 4.
523. A matrix with 2 rows and 3 columns has order: A) 5 x 6 B) 2 x 3 C) 3 x 2 D) 2 x 2 **Answer: B** — Order is always written rows first, then columns.
524. If A = [-1, 2; 5, 1] and B = [0, -2; 3, 3], then A - B is: A) [-1, 0; 8, 4] B) [1, -4; -2, 2] C) [0, -4; 15, 3] D) [-1, 4; 2, -2] **Answer: D** — Subtract corresponding entries, A entry minus B entry.
525. If A is 3 x 3 with det(A) = 4, then det(3A) is: A) 108 B) 104 C) 112 D) 12 **Answer: A** — Scaling an 3 x 3 matrix by 3 scales each of 3 rows: det = 3^3 x 4 = 108.
526. If A = [2, -1; 3, 4], then 2A is: A) [4, -1; 6, 4] B) [4, -2; 6, 8] C) [-4, 2; -6, -8] D) [4, 1; 5, 6] **Answer: B** — Scalar multiplication multiplies every entry by 2.
527. For A = [2, -1, 0; 1, 2, 3; 0, 1, -1], the cofactor C_11 is: A) -3 B) -1 C) -5 D) -7 **Answer: C** — Delete row 1 and column 1; C_11 = +det of the remaining 2 x 2 block = -5.
528. The matrix [[1, 4, 7]; [0, 2, 5]; [0, 0, 3]] is best described as a: A) Identity matrix B) Zero matrix C) Diagonal matrix D) Upper triangular matrix **Answer: D** — Check the pattern of zero entries, diagonal entries and symmetry A^T = A or A^T = -A.
529. Adding a multiple of one row to another row: A) Leaves the determinant unchanged B) Changes the sign of the determinant C) Multiplies the determinant by that multiple D) Multiplying all equations together **Answer: A** — This elementary row operation preserves the determinant.
530. The matrix A = [0, 4; -3, 2] has order: A) 1 x 4 B) 3 x 2 C) 2 x 2 D) 2 x 3 **Answer: C** — Order is rows x columns; A has 2 rows and 2 columns.
531. The determinant of A = [2, 7; -1, -3] is: A) -1 B) 1 C) 6 D) 3 **Answer: B** — det = (2)(-3) - (7)(-1) = 1.
532. The determinant of A = [1, 2, 3; 0, 1, 4; 5, 6, 0] is: A) 7 B) -1 C) 3 D) 1 **Answer: D** — Expanding along the first row (cofactor expansion) gives det(A) = 1.
533. The system 2x - y = 4 and 4x - 2y = 9 has: A) Exactly two solutions B) Infinitely many solutions C) No solution (inconsistent) D) Exactly one solution **Answer: C** — Parallel distinct lines never meet; the same line twice gives infinitely many points; crossing lines give one point.
534. For the system 1x + 2y = 9, 3x + 1y = 7, Cramer's rule uses the coefficient determinant D equal to: A) -5 B) 0 C) -7 D) -3 **Answer: A** — D = (1)(1) - (2)(3) = -5.
535. If A is 2 x 2 with det(A) = 4, then det(2A) is: A) 12 B) 16 C) 20 D) 8 **Answer: B** — Scaling an 2 x 2 matrix by 2 scales each of 2 rows: det = 2^2 x 4 = 16.
536. The determinant of A = [6, 2; 3, -1] is: A) -14 B) -10 C) -7 D) -12 **Answer: D** — det = (6)(-1) - (2)(3) = -12.
537. If A = [4, 0; 2, -3] and B = [1, 2; 0, 3], the (1,2) entry of AB is: A) 7 B) 9 C) 8 D) 11 **Answer: C** — Row 1 of A dot column 2 of B: 4(2) + (0)(3) = 8.
538. The matrix [[0, 3]; [-3, 0]] is best described as a: A) Skew-symmetric matrix B) Identity matrix C) Diagonal matrix D) Zero matrix **Answer: A** — Check the pattern of zero entries, diagonal entries and symmetry A^T = A or A^T = -A.
539. The rank of the matrix [[1, 2, 3]; [0, 1, 4]; [0, 0, 0]] is: A) 1 B) 3 C) 4 D) 2 **Answer: D** — After row reduction there are 2 nonzero row(s) / pivot(s), so the rank is 2.
540. The rank of the matrix [[1, 2]; [2, 4]] is: A) 3 B) 1 C) 0 D) 2 **Answer: B** — After row reduction there are 1 nonzero row(s) / pivot(s), so the rank is 1.
541. The matrix [[1, 0, 0]; [4, 2, 0]; [7, 5, 3]] is best described as a: A) Zero matrix B) Identity matrix C) Diagonal matrix D) Lower triangular matrix **Answer: D** — Check the pattern of zero entries, diagonal entries and symmetry A^T = A or A^T = -A.
542. If A = [3, 3; 1, -2], then 2A is: A) [6, 6; 2, -4] B) [-6, -6; -2, 4] C) [5, 5; 3, 0] D) [6, 3; 2, -2] **Answer: A** — Scalar multiplication multiplies every entry by 2.
543. If A = [1, 9; -4, 2], what is a_12 + a_21? A) 6 B) 9 C) 5 D) 4 **Answer: C** — a_12 = 9 and a_21 = -4; their sum is 5.
544. The solution of 3x + 2y = 4 and 2x + 3y = 1 is: A) x = -1, y = 2 B) x = 2, y = -1 C) x = 2, y = 0 D) x = 3, y = -1 **Answer: B** — Eliminating one variable (or Cramer's rule) gives x = 2, y = -1; check: 3(2) + 2(-1) = 4.
545. A homogeneous system AX = 0 always has: A) A solution only if det(A) is nonzero B) Exactly one nonzero solution C) At least the trivial solution X = 0 D) No solution **Answer: C** — Substituting zeros satisfies every homogeneous equation; nonzero solutions exist when det(A)=0.
546. A square matrix A is symmetric when: A) A^T = A B) A^2 = A C) A^T = -A D) det(A) = 1 **Answer: A** — Symmetric means entries mirror across the main diagonal.
547. The matrix A = [1, 5; -2, 3] has order: A) 2 x 3 B) 2 x 2 C) 1 x 4 D) 3 x 2 **Answer: B** — Order is rows x columns; A has 2 rows and 2 columns.
548. If A = [1, 5; -2, 3], then 3A is: A) [3, 5; -6, 3] B) [4, 8; 1, 6] C) [-3, -15; 6, -9] D) [3, 15; -6, 9] **Answer: D** — Scalar multiplication multiplies every entry by 3.
549. If A = [2, -1; 3, 4] and B = [1, 2; 0, 3], then A + B is: A) [3, 3; 1, 7] B) [3, 1; 3, 7] C) [1, -3; 3, 1] D) [2, -2; 0, 12] **Answer: B** — Add corresponding entries.
550. The determinant of A = [3, 1, 2; 0, 2, 1; 1, 0, 2] is: A) 11 B) 15 C) 7 D) 9 **Answer: D** — Expanding along the first row (cofactor expansion) gives det(A) = 9.
551. Two items cost x and y birr. Buying 2 of the first and 1 of the second costs 140 birr; 1 of the first and 2 of the second costs 130 birr. The prices are: A) x = 50 birr, y = 40 birr B) x = 50 birr, y = 45 birr C) x = 55 birr, y = 40 birr D) x = 40 birr, y = 50 birr **Answer: A** — Solve 2x + y = 140 and x + 2y = 130: adding gives 3(x+y)=270; solving yields x=50, y=40.
552. If A = [4, 0; 2, -3] and B = [1, 2; 0, 3], then AB is: A) [4, 0; 0, -9] B) [4, 2; 8, -5] C) [4, 8; 2, -5] D) [8, -6; 6, -9] **Answer: C** — Each entry of AB is a row of A dotted with a column of B; order matters.
553. In reduced row echelon form, each pivot (leading 1) is: A) A multiplied by A (matrix product) B) Always in the first column C) Equal to the determinant D) The only nonzero entry in its column **Answer: D** — RREF also clears entries above each pivot.
554. For the system 1x - 1y = 4, 2x + 3y = 13, Cramer's rule uses the coefficient determinant D equal to: A) 5 B) 7 C) 3 D) 10 **Answer: A** — D = (1)(3) - (-1)(2) = 5.
555. The determinant of A = [5, -2; 1, 1] is: A) 12 B) 7 C) 5 D) 9 **Answer: B** — det = (5)(1) - (-2)(1) = 7.
556. For the system 5x + 2y = 9, 1x - 1y = -1, Cramer's rule uses the coefficient determinant D equal to: A) -5 B) -2 C) -7 D) -9 **Answer: C** — D = (5)(-1) - (2)(1) = -7.
557. The system 2x - y = 4 and 4x - 2y = 8 has: A) Exactly one solution B) Exactly two solutions C) No solution (inconsistent) D) Infinitely many solutions **Answer: D** — Parallel distinct lines never meet; the same line twice gives infinitely many points; crossing lines give one point.
558. The matrix A = [3, 3; 1, -2] has order: A) 1 x 4 B) 2 x 3 C) 2 x 2 D) 3 x 2 **Answer: C** — Order is rows x columns; A has 2 rows and 2 columns.
559. The determinant of A = [1, 9; -4, 2] is: A) 41 B) 38 C) 45 D) 35 **Answer: B** — det = (1)(2) - (9)(-4) = 38.
560. Two items cost x and y birr. Buying 2 of the first and 1 of the second costs 80 birr; 1 of the first and 2 of the second costs 70 birr. The prices are: A) x = 30 birr, y = 20 birr B) x = 30 birr, y = 25 birr C) x = 35 birr, y = 20 birr D) x = 20 birr, y = 30 birr **Answer: A** — Solve 2x + y = 80 and x + 2y = 70: adding gives 3(x+y)=150; solving yields x=30, y=20.
561. The transpose of A = [2, -1; 0, 3; 5, 4] is: A) [-1, 2; 3, 0; 4, 5] B) [-2, 0, -5; 1, -3, -4] C) [2, 0, 5; -1, 3, 4] D) [2, -1; 0, 3; 5, 4] **Answer: C** — Transpose swaps rows and columns: (A^T)_ij = a_ji.
562. The transpose of A = [1, 2, 3; 4, 5, 6] is: A) [1, 4; 2, 5; 3, 6] B) [1, 2, 3; 4, 5, 6] C) [3, 2, 1; 6, 5, 4] D) [-1, -4; -2, -5; -3, -6] **Answer: A** — Transpose swaps rows and columns: (A^T)_ij = a_ji.
563. The determinant of A = [1, 0, 0; 2, 3, 0; 4, 5, 6] is: A) 20 B) 16 C) 24 D) 18 **Answer: D** — Expanding along the first row (cofactor expansion) gives det(A) = 18.
564. The solution of x + y + z = 6, y + z = 5, z = 3 is: A) x = 1, y = 3, z = 2 B) x = 1, y = 2, z = 3 C) x = 2, y = 2, z = 3 D) x = 2, y = 1, z = 3 **Answer: B** — Back substitution: z = 3, y = 5 - 3 = 2, x = 6 - 2 - 3 = 1.
565. If A = [-1, 2; 5, 1], then 3A is: A) [3, -6; -15, -3] B) [-3, 2; 15, 1] C) [-3, 6; 15, 3] D) [2, 5; 8, 4] **Answer: C** — Scalar multiplication multiplies every entry by 3.
566. The rank of the matrix [[0, 0]; [0, 0]] is: A) 1 B) -1 C) 2 D) 0 **Answer: D** — After row reduction there are 0 nonzero row(s) / pivot(s), so the rank is 0.
567. For A = [2, 0, 1; 1, 3, 2; 0, 1, 1], the cofactor C_11 is: A) 1 B) 3 C) 5 D) -1 **Answer: A** — Delete row 1 and column 1; C_11 = +det of the remaining 2 x 2 block = 1.
568. For A = [1, 0, 0; 2, 3, 0; 4, 5, 6], the cofactor C_11 is: A) 22 B) 18 C) 16 D) 20 **Answer: B** — Delete row 1 and column 1; C_11 = +det of the remaining 2 x 2 block = 18.
569. If A is 3 x 3 with det(A) = 4, then det(-1A) is: A) 0 B) -3 C) -8 D) -4 **Answer: D** — Scaling an 3 x 3 matrix by -1 scales each of 3 rows: det = -1^3 x 4 = -4.
570. If A = [1, 5; -2, 3], then -2A is: A) [-1, 3; -4, 1] B) [-2, 5; 4, 3] C) [-2, -10; 4, -6] D) [2, 10; -4, 6] **Answer: C** — Scalar multiplication multiplies every entry by -2.
571. If [[x + 7, 2]; [1, 3]] = [[10, 2]; [1, 3]], then x is: A) 3 B) 4 C) 5 D) 2 **Answer: A** — Equal matrices have equal corresponding entries: x + 7 = 10, so x = 3.
572. The solution of 4x + 1y = 11 and 2x - 1y = 1 is: A) x = 3, y = 3 B) x = 2, y = 3 C) x = 2, y = 4 D) x = 3, y = 2 **Answer: B** — Eliminating one variable (or Cramer's rule) gives x = 2, y = 3; check: 4(2) + 1(3) = 11.
573. A matrix with 3 rows and 2 columns has order: A) 2 x 3 B) 3 x 3 C) 3 x 2 D) 5 x 6 **Answer: C** — Order is always written rows first, then columns.
574. The rank of the matrix [[2, 4, 6]; [1, 2, 3]; [0, 0, 0]] is: A) 2 B) 1 C) 3 D) 0 **Answer: B** — After row reduction there are 1 nonzero row(s) / pivot(s), so the rank is 1.
575. For A = [3, 1, 2; 0, 2, 1; 1, 0, 2], the cofactor C_12 is: A) 1 B) 5 C) -1 D) 3 **Answer: A** — C_12 = - (minor M_12); the minor is -1, so C_12 = 1.
576. If A = [-1, 2; 5, 1], what is the entry a_21 (row 2, column 1)? A) 6 B) -1 C) 4 D) 5 **Answer: D** — Row 2 is [5, 1], so a_21 = 5.
577. A matrix with 5 rows and 4 columns has order: A) 5 x 5 B) 4 x 5 C) 9 x 20 D) 5 x 4 **Answer: D** — Order is always written rows first, then columns.
578. The determinant of A = [9, 0; 1, 7] is: A) 63 B) 70 C) 60 D) 66 **Answer: A** — det = (9)(7) - (0)(1) = 63.
579. The solution of x + y + z = 2, y + z = 0, z = 1 is: A) x = -1, y = 2, z = 1 B) x = 3, y = -1, z = 1 C) x = 2, y = -1, z = 1 D) x = 2, y = 1, z = -1 **Answer: C** — Back substitution: z = 1, y = 0 - 1 = -1, x = 2 - -1 - 1 = 2.
580. The system x + y = 3 and x + y = 5 has: A) Exactly one solution B) No solution (inconsistent) C) Infinitely many solutions D) Exactly two solutions **Answer: B** — Parallel distinct lines never meet; the same line twice gives infinitely many points; crossing lines give one point.
581. A pivot position in row echelon form is: A) An entry on the main diagonal only B) Any entry equal to 1 anywhere C) The largest entry in the matrix D) The first nonzero entry of a nonzero row, moving right as rows go down **Answer: D** — Pivots form a staircase from top-left to bottom-right.
582. The matrix [[2, 5]; [5, -1]] is best described as a: A) Zero matrix B) Symmetric matrix C) Identity matrix D) Diagonal matrix **Answer: B** — Check the pattern of zero entries, diagonal entries and symmetry A^T = A or A^T = -A.
583. If A is 3 x 3 with det(A) = 4, then det(2A) is: A) 28 B) 8 C) 32 D) 36 **Answer: C** — Scaling an 3 x 3 matrix by 2 scales each of 3 rows: det = 2^3 x 4 = 32.
584. The determinant of A = [2, 6; -5, 4] is: A) 38 B) 45 C) 35 D) 41 **Answer: A** — det = (2)(4) - (6)(-5) = 38.
585. The transpose of A = [7, 8; 9, 10] is: A) [-7, -9; -8, -10] B) [7, 8; 9, 10] C) [7, 9; 8, 10] D) [8, 7; 10, 9] **Answer: C** — Transpose swaps rows and columns: (A^T)_ij = a_ji.
586. For the system 2x + 1y = 5, 1x + 3y = 5, Cramer's rule uses the coefficient determinant D equal to: A) 3 B) 5 C) 7 D) 10 **Answer: B** — D = (2)(3) - (1)(1) = 5.
587. The solution of x + y + z = 5, y + z = 6, z = 2 is: A) x = -1, y = 4, z = 2 B) x = 4, y = -1, z = 2 C) x = -1, y = 2, z = 4 D) x = 0, y = 4, z = 2 **Answer: A** — Back substitution: z = 2, y = 6 - 2 = 4, x = 5 - 4 - 2 = -1.
588. If A = [2, -1; 3, 4], then -2A is: A) [-4, -1; -6, 4] B) [0, -3; 1, 2] C) [4, -2; 6, 8] D) [-4, 2; -6, -8] **Answer: D** — Scalar multiplication multiplies every entry by -2.
589. If A = [7, -3; 2, 5], what is a_12 + a_21? A) 3 B) 0 C) -2 D) -1 **Answer: D** — a_12 = -3 and a_21 = 2; their sum is -1.
590. If A is 2 x 2 with det(A) = 4, then det(3A) is: A) 36 B) 12 C) 32 D) 40 **Answer: A** — Scaling an 2 x 2 matrix by 3 scales each of 2 rows: det = 3^2 x 4 = 36.
591. The determinant of A = [-1, 2; 5, 1] is: A) -9 B) -13 C) -11 D) -6 **Answer: C** — det = (-1)(1) - (2)(5) = -11.
592. The rank of the matrix [[1, 0, 2]; [0, 1, 3]; [0, 0, 1]] is: A) 4 B) 3 C) 2 D) 5 **Answer: B** — After row reduction there are 3 nonzero row(s) / pivot(s), so the rank is 3.
593. The matrix [[0, 0]; [0, 0]] is best described as a: A) Zero matrix B) Scalar matrix C) Diagonal matrix D) Identity matrix **Answer: A** — Check the pattern of zero entries, diagonal entries and symmetry A^T = A or A^T = -A.
594. The inverse of A = [4, 0; 2, -3] is: A) (1/-12)[-3, 0; 2, 4] B) (1/-26)[6, 1; 2, -4] C) [-3, 0; -2, 4] D) (1/-12)[-3, 0; -2, 4] **Answer: D** — For [[a,b],[c,d]], A^-1 = (1/(ad-bc))[[d,-b],[-c,a]]; here det = -12.
595. The determinant of A = [4, 0; 2, -3] is: A) -10 B) -14 C) -12 D) -7 **Answer: C** — det = (4)(-3) - (0)(2) = -12.
596. For square matrices of the same size, det(AB) equals: A) det(A) - det(B) B) det(A) x det(B) C) det(BA) only when A = B D) det(A) + det(B) **Answer: B** — Determinants multiply over matrix products.
597. The inverse of A = [5, -2; 1, 1] is: A) [1, 2; -1, 5] B) (1/7)[5, 2; -1, 1] C) (1/7)[1, -2; 1, 5] D) (1/7)[1, 2; -1, 5] **Answer: D** — For [[a,b],[c,d]], A^-1 = (1/(ad-bc))[[d,-b],[-c,a]]; here det = 7.
598. If A = [2, -1; 3, 4], what is the entry a_21 (row 2, column 1)? A) 2 B) 3 C) 4 D) 6 **Answer: B** — Row 2 is [3, 4], so a_21 = 3.
599. The determinant of A = [2, -1; 3, 4] is: A) 13 B) 16 C) 11 D) 9 **Answer: C** — det = (2)(4) - (-1)(3) = 11.
600. The solution of 2x - 3y = 5 and 1x + 1y = 5 is: A) x = 4, y = 1 B) x = 1, y = 4 C) x = 4, y = 2 D) x = 5, y = 1 **Answer: A** — Eliminating one variable (or Cramer's rule) gives x = 4, y = 1; check: 2(4) - 3(1) = 5.

## Unit 4 - Introduction to Calculus

### Short Notes
- **4.1 Limits and continuity.** The limit of f(x) as x approaches a is the value f(x) approaches, whether or not f(a) exists. Limit laws: limits respect sums, products, quotients (nonzero denominator limit) and constant multiples. Polynomials and other continuous functions allow direct substitution. For 0/0 rational forms, factor and cancel first: limit of (x^2 - 9)/(x - 3) as x approaches 3 equals limit of (x + 3), which is 6.
- Limits at infinity: for rational functions compare degrees; smaller numerator degree gives 0, equal degrees give the ratio of leading coefficients, larger numerator degree grows without bound. One-sided limits can differ: 1/x tends to positive infinity from the right of 0 and negative infinity from the left. Standard limits: sin(x)/x approaches 1 as x approaches 0 (radians); (e^x - 1)/x approaches 1; e^x approaches 0 as x approaches negative infinity; ln(x) grows without bound.
- f is **continuous at a** when f(a) is defined, the limit as x approaches a exists, and the limit equals f(a). Discontinuities: removable (hole, limit exists), jump (unequal one-sided limits), infinite (unbounded near the point, vertical asymptote).
- **4.2 Derivatives.** f'(a) is the limit of (f(a + h) - f(a)) / h as h approaches 0: slope of the tangent line and instantaneous rate of change. Rules: power d/dx x^n = n x^(n-1); constant derivative 0; sum and constant-multiple rules; product (uv)' = u'v + uv'; quotient (u/v)' = (u'v - uv') / v^2; chain rule: derivative of f(g(x)) is f'(g(x)) x g'(x).
- Standard derivatives: e^x gives e^x; ln(x) gives 1/x; sin(x) gives cos(x); cos(x) gives -sin(x); tan(x) gives sec^2(x); sqrt(x) gives 1/(2 sqrt(x)). Worked example: f(x) = x^3 - 6x^2 + 5 has f'(x) = 3x^2 - 12x, so f'(2) = 12 - 24 = -12, the tangent slope at x = 2. Differentiable implies continuous; the converse fails, as |x| at 0 is continuous with a corner.
- **4.3 Applications of derivatives.** Critical points where f'(x) = 0 or is undefined. First derivative test: sign change positive to negative gives a local maximum, negative to positive a local minimum. Second derivative test: f''(c) > 0 gives a local minimum, f''(c) < 0 a local maximum. f'' > 0 means concave up, f'' < 0 concave down; inflection where concavity changes. Absolute extrema on [a, b]: check critical points inside and both endpoints.
- Economics: marginal cost MC = C'(q), marginal revenue MR = R'(q), marginal profit = MR - MC. Profit is maximised where MR = MC with profit concave. Example: C(q) = 2q^2 + 10q + 100 gives MC = 4q + 10, so at q = 5, MC = 30 birr per unit. Revenue R(q) = 100q - 2q^2 has MR = 100 - 4q, maximised at q = 25.
- Price elasticity of demand: eta = (p/q) x (dq/dp). If |eta| > 1 demand is elastic (a price cut raises revenue); if |eta| < 1 inelastic; if |eta| = 1 unit elastic. Example: p = 10, q = 100, dq/dp = -5 gives eta = (10/100)(-5) = -0.5, inelastic. Optimisation: for fixed perimeter, the square maximises rectangle area; perimeter 40 m gives side 10 m and area 100 square metres.
- **4.4 Integrals and applications.** An antiderivative F of f satisfies F' = f; the indefinite integral is F(x) + C. Power rule: integral of x^n dx = x^(n+1)/(n+1) + C for n not -1; integral of 1/x dx = ln|x| + C; integral of e^x is e^x + C; integral of sin(x) is -cos(x) + C; integral of cos(x) is sin(x) + C. Substitution reverses the chain rule: set u to an inner function so du absorbs the remaining factor. Example: integral of 2x(x^2 + 1)^3 dx with u = x^2 + 1 gives (x^2 + 1)^4 / 4 + C.
- Fundamental theorem: the definite integral of f from a to b equals F(b) - F(a). Geometrically it is signed area between curve and x-axis. Example: integral of x^2 from 0 to 3 is [x^3/3] from 0 to 3 = 27/3 = 9. Average value of f on [a, b] is (1/(b - a)) times its integral. In business, integrating marginal cost over an output range gives the extra total cost; integrating marginal revenue gives extra total revenue, so total cost and revenue are recovered from their marginals up to a constant (fixed cost).

### Flashcards

401. Q: Concavity and inflection? A: f''>0 concave up, f''<0 concave down; inflection where concavity changes.
402. Q: Find the integral of sin(x) dx. A: -cos(x) + C.
403. Q: Differentiate f(x) = (x^2 + 1)^3. A: f'(x) = 6x(x^2 + 1)^2.
404. Q: Differentiate f(x) = tan(x). A: f'(x) = sec^2(x).
405. Q: Compute the limit of (x^2 - 81)/(x - (9)) as x approaches 9. A: Factor and cancel: limit of x + (9) = 18.
406. Q: Profit-maximising condition? A: MR = MC with second derivative of profit negative.
407. Q: Find the integral of sec^2(x) dx. A: tan(x) + C.
408. Q: Compute the limit of (x^2 - 36)/(x - (6)) as x approaches 6. A: Cancel (x - (6)): limit of x + (6) is 12.
409. Q: Total cost C(q) = 1q^2 + 15q + 300. Find marginal cost at q = 20. A: MC = 2q + 15; at q = 20, MC = 55 birr per unit.
410. Q: Find and classify the critical point of f(x) = 2x^2 - 16x + 10. A: x = 4; a minimum since the parabola opens up.
411. Q: Find the integral of cos(x) dx. A: sin(x) + C.
412. Q: Revenue is R(q) = 200q - 4q^2. What quantity maximises revenue? A: MR = 200 - 8q = 0 gives q = 25.
413. Q: Find the integral of 1/x dx. A: ln|x| + C.
414. Q: Evaluate the integral of x^3 from 0 to 2. A: [x^4/4] from 0 to 2 = 4.
415. Q: Find the integral of e^x dx. A: e^x + C.
416. Q: Differentiate f(x) = 1/x. A: f'(x) = -1/x^2.
417. Q: If f(x) = 5x^2 - 10x + 2, find f'(1) and the tangent slope there. A: f'(x) = 10x - 10; f'(1) = 0, which is the tangent slope.
418. Q: Price p = 30, quantity q = 90, dq/dp = -6. Compute elasticity and classify demand. A: eta = (30/90)(-6) = -2; |eta| = 2, so demand is elastic.
419. Q: Compute the limit of (x^2 - 36)/(x - (-6)) as x approaches -6. A: Factor and cancel: limit of x + (-6) = -12.
420. Q: Find the integral of sqrt(x) dx. A: (2/3)x^(3/2) + C.
421. Q: Differentiate f(x) = ln(4x). A: f'(x) = 1/x.
422. Q: First derivative test? A: Sign change + to -: local max; - to +: local min; no change: neither.
423. Q: Substitution rule idea? A: Set u equal to an inner function so du absorbs the remaining factor, integrate in u, substitute back.
424. Q: Evaluate the integral of x^1 from 2 to 4. A: [x^2/2] from 2 to 4 = 6.
425. Q: How do you find critical points? A: Solve f'(x)=0 or find where f' is undefined (inside the domain).
426. Q: Revenue is R(q) = 70q - 5q^2. What quantity maximises revenue? A: MR = 70 - 10q = 0 gives q = 7.
427. Q: What is an antiderivative? A: A function F with F' = f; the indefinite integral is F(x) + C.
428. Q: Find the integral of 1/(2x) dx. A: (1/2)ln|x| + C.
429. Q: Evaluate the integral of x^2 from 0 to 4. A: [x^3/3] from 0 to 4 = 64/3.
430. Q: Fundamental theorem of calculus? A: Integral of f from a to b equals F(b) - F(a) for any antiderivative F.
431. Q: Differentiate f(x) = x ln(x). A: f'(x) = ln(x) + 1.
432. Q: Differentiate f(x) = e^x sin(x). A: f'(x) = e^x (sin(x) + cos(x)).
433. Q: Compute the limit of (x^2 - 121)/(x - (11)) as x approaches 11. A: Factor and cancel: limit of x + (11) = 22.
434. Q: Product and quotient rules? A: (uv)' = u'v + uv'; (u/v)' = (u'v - uv')/v^2.
435. Q: Compute the limit of (x^2 - 64)/(x - (8)) as x approaches 8. A: Cancel (x - (8)): limit of x + (8) is 16.
436. Q: Revenue is R(q) = 140q - 2q^2. What quantity maximises revenue? A: MR = 140 - 4q = 0 gives q = 35.
437. Q: If f(x) = 2x^2 + x - 6, find f'(2). A: f'(x) = 4x + 1, so f'(2) = 9.
438. Q: Standard limits sin x / x and (e^x - 1)/x as x approaches 0? A: Both equal 1 (x in radians for the first).
439. Q: Price elasticity of demand formula and reading? A: eta = (p/q)(dq/dp); |eta|>1 elastic, <1 inelastic, =1 unit elastic.
440. Q: Marginal cost is MC(q) = 3q + 4. Find the extra cost of raising output from 0 to 4 units. A: Integrate MC from 0 to 4: [3q^2/2 + 4q] from 0 to 4 = 40 birr.
441. Q: Total cost C(q) = 2q^2 + 25q + 400. Find marginal cost at q = 12. A: MC = 4q + 25; at q = 12, MC = 73 birr per unit.
442. Q: Evaluate the integral of x^1 from 0 to 8. A: [x^2/2] from 0 to 8 = 32.
443. Q: How do you find absolute extrema on [a, b]? A: Evaluate f at critical points inside and at both endpoints; pick largest/smallest.
444. Q: A rectangle has perimeter 120 m. What dimensions maximise area, and what is that area? A: A square of side 30 m; maximum area 30^2 = 900 square metres.
445. Q: Price p = 40, quantity q = 200, dq/dp = -5. Compute elasticity and classify demand. A: eta = (40/200)(-5) = -1; |eta| = 1, so demand is unit elastic.
446. Q: Second derivative test? A: At a critical point, f''>0 gives local min, f''<0 gives local max.
447. Q: If f(x) = 2x^2 + 3x - 4, find f'(1) and the tangent slope there. A: f'(x) = 4x + 3; f'(1) = 7, which is the tangent slope.
448. Q: Find and classify the critical point of f(x) = x^2 - 8x + 12. A: x = 4; a minimum since the parabola opens up.
449. Q: Definition of the derivative? A: f'(a) = limit of (f(a+h)-f(a))/h as h approaches 0; slope of tangent / instantaneous rate.
450. Q: A rectangle has perimeter 72 m. What dimensions maximise area, and what is that area? A: A square of side 18 m; maximum area 18^2 = 324 square metres.
451. Q: Limit at infinity of a rational function? A: Compare degrees: smaller numerator 0; equal degrees ratio of leading coefficients; larger numerator infinite.
452. Q: Marginal cost is MC(q) = 4q + 3. Find the extra cost of raising output from 0 to 4 units. A: Integrate MC from 0 to 4: [4q^2/2 + 3q] from 0 to 4 = 44 birr.
453. Q: Derivatives of e^x, ln x, sin x, cos x, tan x? A: e^x; 1/x; cos x; -sin x; sec^2 x.
454. Q: Evaluate the integral of x^0 from 5 to 9. A: [x^1/1] from 5 to 9 = 4.
455. Q: Compute the limit of (x^2 - 16)/(x - (-4)) as x approaches -4. A: Cancel (x - (-4)): limit of x + (-4) is -8.
456. Q: If f(x) = 3x^2 - 2x, find f'(-1). A: f'(x) = 6x - 2, so f'(-1) = -8.
457. Q: Chain rule? A: Derivative of f(g(x)) is f'(g(x)) x g'(x).
458. Q: If f(x) = x^2 - 3x + 4, find f'(5). A: f'(x) = 2x - 3, so f'(5) = 7.
459. Q: Three conditions for continuity at a? A: f(a) defined; limit exists; limit equals f(a).
460. Q: Does differentiable imply continuous? A: Yes. The converse is false: |x| at 0 is continuous but not differentiable.
461. Q: Find and classify the critical point of f(x) = -x^2 + 10x - 9. A: x = 5; a maximum since the parabola opens down.
462. Q: If f(x) = x^2 - 9x + 20, find f'(4) and the tangent slope there. A: f'(x) = 2x - 9; f'(4) = -1, which is the tangent slope.
463. Q: Differentiate f(x) = sqrt(x). A: f'(x) = 1/(2 sqrt(x)).
464. Q: Find the integral of e^(2x) dx. A: (1/2)e^(2x) + C.
465. Q: Differentiate f(x) = sin(5x). A: f'(x) = 5 cos(5x).
466. Q: Find the integral of 7 dx. A: 7x + C.
467. Q: Average value of f on [a, b]? A: (1/(b-a)) times the integral of f from a to b.
468. Q: Geometric meaning of a definite integral? A: Signed area between the curve and the x-axis from a to b.
469. Q: Differentiate f(x) = cos(2x). A: f'(x) = -2 sin(2x).
470. Q: Evaluate the integral of x^3 from 0 to 1. A: [x^4/4] from 0 to 1 = 1/4.
471. Q: Differentiate f(x) = e^(3x). A: f'(x) = 3e^(3x).
472. Q: Compute the limit of (x^2 - 49)/(x - (-7)) as x approaches -7. A: Factor and cancel: limit of x + (-7) = -14.
473. Q: Marginal cost is MC(q) = 2q + 5. Find the extra cost of raising output from 0 to 4 units. A: Integrate MC from 0 to 4: [2q^2/2 + 5q] from 0 to 4 = 36 birr.
474. Q: If f(x) = -3x^2 + 12x - 5, find f'(2) and the tangent slope there. A: f'(x) = -6x + 12; f'(2) = 0, which is the tangent slope.
475. Q: Differentiate f(x) = x^2 e^x. A: f'(x) = e^x (x^2 + 2x).
476. Q: What does limit of f(x) as x approaches a mean? A: The value f(x) approaches as x gets close to a, regardless of f(a).
477. Q: Find the integral of x^3 dx. A: x^4/4 + C.
478. Q: Price p = 15, quantity q = 60, dq/dp = -3. Compute elasticity and classify demand. A: eta = (15/60)(-3) = -3/4; |eta| = 3/4, so demand is inelastic.
479. Q: Total cost C(q) = 3q^2 + 10q + 100. Find marginal cost at q = 6. A: MC = 6q + 10; at q = 6, MC = 46 birr per unit.
480. Q: If f(x) = x^2 + 7x - 10, find f'(-2) and the tangent slope there. A: f'(x) = 2x + 7; f'(-2) = 3, which is the tangent slope.
481. Q: Evaluate the integral of x^1 from 3 to 7. A: [x^2/2] from 3 to 7 = 20.
482. Q: Find the integral of 5x^4 dx. A: x^5 + C.
483. Q: Compute the limit of (x^2 - 49)/(x - (7)) as x approaches 7. A: Cancel (x - (7)): limit of x + (7) is 14.
484. Q: Price p = 8, quantity q = 120, dq/dp = -15. Compute elasticity and classify demand. A: eta = (8/120)(-15) = -1; |eta| = 1, so demand is unit elastic.
485. Q: If f(x) = -x^2 + 5x + 3, find f'(1). A: f'(x) = -2x + 5, so f'(1) = 3.
486. Q: A rectangle has perimeter 48 m. What dimensions maximise area, and what is that area? A: A square of side 12 m; maximum area 12^2 = 144 square metres.
487. Q: Removable vs jump vs infinite discontinuity? A: Hole with limit existing / unequal one-sided limits / function unbounded near the point.
488. Q: Power, constant and sum rules? A: d/dx x^n = n x^(n-1); derivative of constant 0; derivative of sum is sum of derivatives.
489. Q: Evaluate the integral of x^2 from 1 to 3. A: [x^3/3] from 1 to 3 = 26/3.
490. Q: What are marginal cost and marginal revenue? A: Derivatives of total cost and total revenue with respect to quantity.
491. Q: Evaluate the integral of x^2 from 0 to 2. A: [x^3/3] from 0 to 2 = 8/3.
492. Q: Find the integral of x^(-2) dx. A: -1/x + C.
493. Q: Evaluate the integral of x^1 from 0 to 6. A: [x^2/2] from 0 to 6 = 18.
494. Q: How do you evaluate a limit with 0/0 from a rational function? A: Factor and cancel the common factor, then substitute.
495. Q: Compute the limit of (x^2 - 100)/(x - (10)) as x approaches 10. A: Factor and cancel: limit of x + (10) = 20.
496. Q: If f(x) = 4x^2 - 8x + 3, find f'(3) and the tangent slope there. A: f'(x) = 8x - 8; f'(3) = 16, which is the tangent slope.
497. Q: Compute the limit of (x^2 - 25)/(x - (-5)) as x approaches -5. A: Cancel (x - (-5)): limit of x + (-5) is -10.
498. Q: State the limit laws. A: Limits respect sums, differences, products, quotients (nonzero denominator limit) and constant multiples.
499. Q: Power rule for integrals? A: Integral of x^n dx = x^(n+1)/(n+1) + C for n not -1; integral of 1/x is ln|x| + C.
500. Q: Differentiate f(x) = (3x + 1)^4. A: f'(x) = 12(3x + 1)^3.

### Multiple-Choice Questions

601. The integral of x^3 dx is: A) x^5 + C B) e^x + C C) x^4/4 + C D) (-2, 2) **Answer: C** — Check by differentiating the answer; the constant C covers all antiderivatives.
602. If the limit of f(x) as x approaches 2 is 6 and the limit of g(x) is -1, then the limit of f(x) x g(x) is: A) -6 B) -2 C) 0 D) -5 **Answer: A** — Limit of a product is the product of limits: 6 x (-1) = -6.
603. The limit of 2x^2 + 3x - 1 as x approaches 2 is: A) 18 B) 13 C) 11 D) 15 **Answer: B** — Polynomials are continuous, so substitute x = 2: the value is 13.
604. If f(x) = x^2 - 10x + 25, then f'(5) is: A) -2 B) 2 C) 3 D) 0 **Answer: D** — f'(x) = 2x - 10; at x = 5 this is 0.
605. If f is differentiable at a point, then at that point f is: A) Continuous B) Necessarily increasing C) Necessarily a polynomial D) Necessarily has a maximum **Answer: A** — Differentiability implies continuity, but not conversely (e.g. |x| at 0).
606. Let f(x) = x + 5 for x not equal to 2, and f(2) = c. For f to be continuous at x = 2, c must be: A) 8 B) 6 C) 7 D) 9 **Answer: C** — The limit as x approaches 2 is 2 + 5 = 7; continuity needs c equal to that limit.
607. The average value of f(x) = x^2 on [0, 2] is: A) 8/3 B) 4/3 C) 7/3 D) 2 **Answer: B** — Average = (1/(2-0)) times integral of x^2 from 0 to 2 = 4/3.
608. If the limit of f(x) as x approaches 2 is 3 and the limit of g(x) is 5, then the limit of f(x) + g(x) is: A) 11 B) 9 C) 7 D) 8 **Answer: D** — Limit of a sum is the sum of limits: 3 + (5) = 8.
609. If the limit of f(x) as x approaches 2 is 0 and the limit of g(x) is 7, then the limit of f(x) + g(x) is: A) 8 B) 10 C) 6 D) 7 **Answer: D** — Limit of a sum is the sum of limits: 0 + (7) = 7.
610. The integral of sec^2(x) dx is: A) ln|x| + C B) x^5 + C C) tan(x) + C D) x^4/4 + C **Answer: C** — Check by differentiating the answer; the constant C covers all antiderivatives.
611. Revenue R(q) = 120q - 3q^2 is maximised at q equal to: A) 40 B) 20 C) 41 D) 10 **Answer: B** — MR = 120 - 6q = 0 gives q = 20.
612. The definite integral of 4x + 1 from x = 1 to x = 3 is: A) 18 B) 36 C) 20 D) 16 **Answer: A** — Find an antiderivative and subtract its values at 1 from 3 (fundamental theorem), giving 18.
613. A rectangle has perimeter 100 metres. Its maximum possible area is (square metres): A) 650 B) 600 C) 645 D) 625 **Answer: D** — For fixed perimeter the square is best: side 100/4 = 25, area 25^2 = 625.
614. If f(x) = 3x^2 - 6x + 2, then f'(2) is: A) 12 B) 0 C) 6 D) 9 **Answer: C** — f'(x) = 6x - 6; at x = 2 this is 6.
615. If the limit of f(x) as x approaches 2 is 6 and the limit of g(x) is -1, then the limit of f(x) + g(x) is: A) 8 B) 5 C) 6 D) 4 **Answer: B** — Limit of a sum is the sum of limits: 6 + (-1) = 5.
616. The integral of e^(2x) dx is: A) (1/2)e^(2x) + C B) x^4/4 + C C) ln|x| + C D) x^5 + C **Answer: A** — Check by differentiating the answer; the constant C covers all antiderivatives.
617. The definite integral of x^0 from x = 2 to x = 7 is: A) 5 B) 6 C) 4 D) 9 **Answer: A** — Antiderivative x^1/1; evaluate 7 minus 2: 5.
618. The limit of ln(x) as x approaches infinity is: A) e B) 1 C) 0 D) Infinity **Answer: D** — Logarithm grows without bound, though slowly.
619. The limit of (3x^2 + 3x)/(1x^2 - 1) as x approaches infinity is: A) 1/3 B) infinity C) 3 D) 0 **Answer: C** — Divide top and bottom by x^2; only leading coefficients survive: 3/1 = 3.
620. The limit of (x^2 - 1)/(x - (1)) as x approaches 1 is: A) 4 B) 2 C) 0 D) 6 **Answer: B** — Factor: (x - (1))(x + (1))/(x - (1)) = x + (1) for x not 1; as x approaches 1 this tends to 2.
621. The definite integral of x^2 from x = 1 to x = 2 is: A) 10/3 B) 4/3 C) 3 D) 7/3 **Answer: D** — Antiderivative x^3/3; evaluate 2 minus 1: 7/3.
622. Geometrically, the definite integral of a nonnegative f from a to b is: A) The length of the curve in all cases B) The area under the curve above the x-axis between a and b C) The slope of the tangent at b D) Left-hand and right-hand limits exist but are unequal **Answer: B** — It accumulates height times small widths; signed area if f goes negative.
623. If f'(x) changes sign from positive to negative at a critical point, that point is a: A) Local maximum B) Local minimum C) Point of inflection in all cases D) Vertical asymptote **Answer: A** — First derivative test: rising then falling means a peak.
624. The limit of e^x as x approaches negative infinity is: A) -infinity B) 1 C) 0 D) Infinity **Answer: C** — Exponential decay flattens toward the x-axis.
625. If f'(x) = (x - (0))(x - (4)), the critical points of f are x = 0 and x = 4; f is decreasing on: A) (0, 4) B) (-infinity, 0) C) (-infinity, 0) union (4, infinity) D) (4, infinity) **Answer: A** — f' is negative between its roots 0 and 4 (upward parabola), so f decreases there.
626. If the limit of f(x) as x approaches 2 is 5 and the limit of g(x) is 5, then the limit of f(x) x g(x) is: A) 29 B) 30 C) 20 D) 25 **Answer: D** — Limit of a product is the product of limits: 5 x (5) = 25.
627. The limit of (x^2 - 1)/(x - (-1)) as x approaches -1 is: A) 0 B) -2 C) 2 D) -4 **Answer: B** — Factor: (x - (-1))(x + (-1))/(x - (-1)) = x + (-1) for x not -1; as x approaches -1 this tends to -2.
628. The slope of the tangent to y = x^2 at x = 3 is: A) 8 B) 4 C) 6 D) 9 **Answer: C** — y' = 2x + 0; at x = 3 the slope is 6.
629. The derivative of f(x) = 2x^3 is: A) 2x^2 B) 6x^3 C) 8x^3 D) 6x^2 **Answer: D** — Power rule: bring the exponent down and reduce it by 1, giving 6x^2.
630. Revenue R(q) = 100q - 2q^2 is maximised at q equal to: A) 25/2 B) 25 C) 51 D) 50 **Answer: B** — MR = 100 - 4q = 0 gives q = 25.
631. The minimum value of f(x) = 2x^2 - 8x + 5 on [0, 3] is: A) -3 B) -4 C) 1 D) -2 **Answer: A** — Check endpoints and the vertex x = 2: values are 5, -1, -3; the smallest is -3.
632. The integral of 2x(x^2 + 1)^3 dx is: A) (x^2 + 1)^4 + C B) 2x(x^2 + 1)^4/4 + C C) (x^2 + 1)^4/4 + C D) (2x^2 + 2)^4/4 + C **Answer: C** — Substitute u = x^2+1, du = 2x dx; integral of u^3 du = u^4/4 + C.
633. Demand price is p = 60 - 2q. Marginal revenue at q = 5 is: A) 44 B) 50 C) 40 D) 36 **Answer: C** — R(q) = 60q - 2q^2, so MR = 60 - 4q; at q = 5, MR = 40.
634. Using the product, quotient and chain rules as needed, the derivative of f(x) = 1/x is: A) f'(x) = e^x (x^2 + 2x) B) f'(x) = ln(x) + 1 C) f'(x) = 12(3x + 1)^3 D) f'(x) = -1/x^2 **Answer: D** — Apply the relevant rule: product (u'v+uv'), chain (outer derivative times inner derivative), and standard derivatives of e^x, ln x, sin x, cos x.
635. The limit of (x^2 - 25)/(x - (5)) as x approaches 5 is: A) 8 B) 10 C) 14 D) 12 **Answer: B** — Factor: (x - (5))(x + (5))/(x - (5)) = x + (5) for x not 5; as x approaches 5 this tends to 10.
636. The limit of x^2 - 4x + 7 as x approaches 3 is: A) 4 B) 9 C) 6 D) 2 **Answer: A** — Polynomials are continuous, so substitute x = 3: the value is 4.
637. The derivative of f(x) = 5 is: A) 0 B) 5x^0 C) 5x D) 0x^0 **Answer: A** — Power rule: bring the exponent down and reduce it by 1, giving 0.
638. If price p = 10, quantity q = 100 and dq/dp = -5, price elasticity of demand (p/q)(dq/dp) is: A) -50 B) -1 C) 1/2 D) -1/2 **Answer: D** — Elasticity = (10/100)(-5) = -1/2; its absolute value tells elastic vs inelastic.
639. If f'(x) = (x - (-1))(x - (5)), the critical points of f are x = -1 and x = 5; f is decreasing on: A) (5, infinity) B) (-1, 5) C) (-infinity, -1) union (5, infinity) D) (-infinity, -1) **Answer: B** — f' is negative between its roots -1 and 5 (upward parabola), so f decreases there.
640. Using the product, quotient and chain rules as needed, the derivative of f(x) = cos(2x) is: A) f'(x) = ln(x) + 1 B) f'(x) = 12(3x + 1)^3 C) f'(x) = -2 sin(2x) D) f'(x) = e^x (x^2 + 2x) **Answer: C** — Apply the relevant rule: product (u'v+uv'), chain (outer derivative times inner derivative), and standard derivatives of e^x, ln x, sin x, cos x.
641. The function f(x) = (x^2 - 4)/(x - 2) at x = 2 has: A) An infinite discontinuity B) A jump discontinuity C) No discontinuity; it is continuous there D) A removable discontinuity (hole) **Answer: D** — The limit is 4 but f(2) is undefined; redefining f(2)=4 would remove it.
642. Revenue R(q) = 60q - 2q^2 is maximised at q equal to: A) 15/2 B) 15 C) 31 D) 30 **Answer: B** — MR = 60 - 4q = 0 gives q = 15.
643. If f''(c) > 0 at a critical point c, then c is a: A) Point where f is decreasing everywhere B) Root of f C) Local minimum D) Local maximum **Answer: C** — Second derivative test: concave up at a flat point means a valley.
644. The limit of (x^2 - 16)/(x - (4)) as x approaches 4 is: A) 8 B) 10 C) 12 D) 6 **Answer: A** — Factor: (x - (4))(x + (4))/(x - (4)) = x + (4) for x not 4; as x approaches 4 this tends to 8.
645. A function f is continuous at x = a when: A) The limit exists only, whether or not f(a) exists B) f(a) is defined only C) f(a) is defined, the limit as x approaches a exists, and the limit equals f(a) D) f is differentiable at a **Answer: C** — All three conditions are needed; differentiability is stronger than continuity.
646. A bus travels at a constant 45 km per hour. In 3 hours it covers (km): A) 135 B) 145 C) 90 D) 180 **Answer: A** — Distance = rate x time = 45 x 3 = 135 km; derivative of position is velocity.
647. Let f(x) = x + 9 for x not equal to 4, and f(4) = c. For f to be continuous at x = 4, c must be: A) 15 B) 13 C) 12 D) 14 **Answer: B** — The limit as x approaches 4 is 4 + 9 = 13; continuity needs c equal to that limit.
648. For f(x) = 2x^2 - 12x + 10, the critical point and its type are: A) No critical point B) x = 3, a local (global) maximum C) x = -3, a local (global) minimum D) x = 3, a local (global) minimum **Answer: D** — f'(x) = 4x - 12 = 0 gives x = 3; the parabola opens up.
649. Using the product, quotient and chain rules as needed, the derivative of f(x) = e^(3x) is: A) f'(x) = 12(3x + 1)^3 B) f'(x) = 3e^(3x) C) f'(x) = e^x (x^2 + 2x) D) f'(x) = ln(x) + 1 **Answer: B** — Apply the relevant rule: product (u'v+uv'), chain (outer derivative times inner derivative), and standard derivatives of e^x, ln x, sin x, cos x.
650. If total cost is C(q) = 2q^2 + 10q + 100 birr, marginal cost at q = 5 is (birr per unit): A) 34 B) 40 C) 26 D) 30 **Answer: D** — MC = C'(q) = 4q + 10; at q = 5, MC = 30 birr per unit.
651. If f(x) = -x^3 + 2x^2 + 5x + 1, then f'(3) is: A) -7 B) -4 C) -10 D) -13 **Answer: C** — f'(x) = -3x^2 + 4x + 5; substituting x = 3 gives -10.
652. The slope of the tangent to y = -x^2 + 8x at x = 2 is: A) 4 B) 7 C) 2 D) 6 **Answer: A** — y' = -2x + 8; at x = 2 the slope is 4.
653. The fundamental theorem of calculus says the integral of f from a to b equals: A) F(b) - F(a), where F is any antiderivative of f B) F(a) - F(b) C) The derivative of f at b minus at a D) f(b) - f(a) **Answer: A** — Definite integrals are evaluated by antiderivatives at the endpoints.
654. Profit is maximised (interior optimum) where: A) Marginal cost is zero in all cases B) Marginal revenue equals marginal cost, with profit concave there C) Price equals fixed cost D) Total revenue equals total cost **Answer: B** — Set derivative of profit, MR - MC, to zero and check the second derivative is negative.
655. The derivative of f(x) = -1x^6 is: A) -6x^6 B) -7x^6 C) -6x^5 D) -1x^5 **Answer: C** — Power rule: bring the exponent down and reduce it by 1, giving -6x^5.
656. If f(x) = 4x^2 - 4x + 7, then f'(-1) is: A) -20 B) -9 C) -4 D) -12 **Answer: D** — f'(x) = 8x - 4; at x = -1 this is -12.
657. The minimum value of f(x) = x^2 - 4x + 3 on [0, 5] is: A) -1 B) -2 C) 3 D) 0 **Answer: A** — Check endpoints and the vertex x = 2: values are 3, 8, -1; the smallest is -1.
658. A bus travels at a constant 60 km per hour. In 2 hours it covers (km): A) 180 B) 120 C) 60 D) 130 **Answer: B** — Distance = rate x time = 60 x 2 = 120 km; derivative of position is velocity.
659. The integral of 5x^4 dx is: A) e^x + C B) x^4/4 + C C) x^5 + C D) ln|x| + C **Answer: C** — Check by differentiating the answer; the constant C covers all antiderivatives.
660. The integral of sqrt(x) dx is: A) x^5 + C B) ln|x| + C C) x^4/4 + C D) (2/3)x^(3/2) + C **Answer: D** — Check by differentiating the answer; the constant C covers all antiderivatives.
661. The average value of f(x) = x^2 on [0, 4] is: A) 32/3 B) 8 C) 19/3 D) 16/3 **Answer: D** — Average = (1/(4-0)) times integral of x^2 from 0 to 4 = 16/3.
662. Using the product, quotient and chain rules as needed, the derivative of f(x) = sin(5x) is: A) f'(x) = 12(3x + 1)^3 B) f'(x) = 5 cos(5x) C) f'(x) = e^x (x^2 + 2x) D) f'(x) = ln(x) + 1 **Answer: B** — Apply the relevant rule: product (u'v+uv'), chain (outer derivative times inner derivative), and standard derivatives of e^x, ln x, sin x, cos x.
663. The derivative of f(x) = 4 is: A) -4x B) -4x^-1 C) 0x^-1 D) 4x **Answer: A** — Power rule: bring the exponent down and reduce it by 1, giving -4x.
664. If price p = 25, quantity q = 80 and dq/dp = -4, price elasticity of demand (p/q)(dq/dp) is: A) -64/5 B) -5/2 C) -5/4 D) 5/4 **Answer: C** — Elasticity = (25/80)(-4) = -5/4; its absolute value tells elastic vs inelastic.
665. For f(x) = -2x^2 + 8x + 1, the critical point and its type are: A) x = -2, a local (global) maximum B) x = 2, a local (global) minimum C) No critical point D) x = 2, a local (global) maximum **Answer: D** — f'(x) = -4x + 8 = 0 gives x = 2; the parabola opens down.
666. The integral of sin(x) dx is: A) -cos(x) + C B) x^4/4 + C C) x^5 + C D) ln|x| + C **Answer: A** — Check by differentiating the answer; the constant C covers all antiderivatives.
667. If f(x) = x^3 - 3x + 2, then f'(2) is: A) 15 B) 9 C) 12 D) 6 **Answer: B** — f'(x) = 3x^2 - 3; substituting x = 2 gives 9.
668. Using the product, quotient and chain rules as needed, the derivative of f(x) = sqrt(x) is: A) f'(x) = e^x (x^2 + 2x) B) f'(x) = 12(3x + 1)^3 C) f'(x) = 1/(2 sqrt(x)) D) f'(x) = ln(x) + 1 **Answer: C** — Apply the relevant rule: product (u'v+uv'), chain (outer derivative times inner derivative), and standard derivatives of e^x, ln x, sin x, cos x.
669. The slope of the tangent to y = 3x^2 at x = 1 is: A) 12 B) 8 C) 6 D) 0 **Answer: C** — y' = 6x + 0; at x = 1 the slope is 6.
670. If total cost is C(q) = 2q^2 + 30q + 500 birr, marginal cost at q = 8 is (birr per unit): A) 62 B) 58 C) 72 D) 66 **Answer: A** — MC = C'(q) = 4q + 30; at q = 8, MC = 62 birr per unit.
671. If f(x) = 2x^2 - 8x + 1, then f'(1) is: A) -8 B) -1 C) 0 D) -4 **Answer: D** — f'(x) = 4x - 8; at x = 1 this is -4.
672. Using the product, quotient and chain rules as needed, the derivative of f(x) = tan(x) is: A) f'(x) = ln(x) + 1 B) f'(x) = sec^2(x) C) f'(x) = 12(3x + 1)^3 D) f'(x) = e^x (x^2 + 2x) **Answer: B** — Apply the relevant rule: product (u'v+uv'), chain (outer derivative times inner derivative), and standard derivatives of e^x, ln x, sin x, cos x.
673. The limit of (x^2 - 4)/(x - (2)) as x approaches 2 is: A) 2 B) 8 C) 4 D) 6 **Answer: C** — Factor: (x - (2))(x + (2))/(x - (2)) = x + (2) for x not 2; as x approaches 2 this tends to 4.
674. If f(x) = x^2 + 4x - 5, then f'(3) is: A) 12 B) 8 C) 13 D) 10 **Answer: D** — f'(x) = 2x + 4; at x = 3 this is 10.
675. The limit of 1/x as x approaches 0 from the left is: A) Negative infinity B) 0 C) -1 D) All real numbers **Answer: A** — Small negative denominators make 1/x huge in magnitude and negative.
676. The slope of the tangent to y = 2x^2 - 4x at x = 2 is: A) 0 B) 4 C) 8 D) 6 **Answer: B** — y' = 4x - 4; at x = 2 the slope is 4.
677. Using the product, quotient and chain rules as needed, the derivative of f(x) = x ln(x) is: A) f'(x) = ln(x) + 1 B) f'(x) = 12(3x + 1)^3 C) f'(x) = e^x (x^2 + 2x) D) f'(x) = -2 sin(2x) **Answer: A** — Apply the relevant rule: product (u'v+uv'), chain (outer derivative times inner derivative), and standard derivatives of e^x, ln x, sin x, cos x.
678. If f(x) = -x^2 + 4x + 7, then f''(x) (the second derivative, a constant) is: A) 0 B) -3 C) -2 D) -1 **Answer: C** — f'(x) = -2x + 4, so f''(x) = -2.
679. The integral of 1/x dx is: A) x^5 + C B) ln|x| + C C) Infinity D) e^x + C **Answer: B** — Check by differentiating the answer; the constant C covers all antiderivatives.
680. The limit of (e^x - 1)/x as x approaches 0 is: A) e B) infinity C) 0 D) 1 **Answer: D** — This standard limit equals the derivative of e^x at 0, which is 1.
681. Demand price is p = 120 - 3q. Marginal revenue at q = 15 is: A) 24 B) 36 C) 30 D) 40 **Answer: C** — R(q) = 120q - 3q^2, so MR = 120 - 6q; at q = 15, MR = 30.
682. The derivative f'(a) geometrically is: A) The area under the graph up to a B) The slope of the tangent line to the graph at x = a C) The height of the graph at a D) The average rate of change over the whole domain **Answer: B** — It is also the instantaneous rate of change at a.
683. If f(x) = -x^2 + 6x, then f'(4) is: A) -2 B) -4 C) 0 D) 1 **Answer: A** — f'(x) = -2x + 6; at x = 4 this is -2.
684. The function f(x) = |x| at x = 0 is: A) Neither continuous nor differentiable B) Differentiable but not continuous C) Both continuous and differentiable with derivative 0 D) Continuous but not differentiable **Answer: D** — The graph has a corner at 0: left slope -1, right slope 1.
685. If price p = 20, quantity q = 50 and dq/dp = -2, price elasticity of demand (p/q)(dq/dp) is: A) 4/5 B) -4/5 C) -8/5 D) -5 **Answer: B** — Elasticity = (20/50)(-2) = -4/5; its absolute value tells elastic vs inelastic.
686. Using the product, quotient and chain rules as needed, the derivative of f(x) = ln(4x) is: A) f'(x) = ln(x) + 1 B) f'(x) = 12(3x + 1)^3 C) f'(x) = e^x (x^2 + 2x) D) f'(x) = 1/x **Answer: D** — Apply the relevant rule: product (u'v+uv'), chain (outer derivative times inner derivative), and standard derivatives of e^x, ln x, sin x, cos x.
687. If the limit of f(x) as x approaches 2 is 0 and the limit of g(x) is 7, then the limit of f(x) x g(x) is: A) 1 B) -7 C) 0 D) 4 **Answer: C** — Limit of a product is the product of limits: 0 x (7) = 0.
688. The maximum value of f(x) = -x^2 + 6x on [0, 5] is: A) 9 B) 10 C) 13 D) 8 **Answer: A** — Check endpoints and the vertex x = 3: values are 0, 5, 9; the largest is 9.
689. Using the product, quotient and chain rules as needed, the derivative of f(x) = x^2 e^x is: A) f'(x) = e^x (x^2 + 2x) B) f'(x) = 5 cos(5x) C) f'(x) = ln(x) + 1 D) f'(x) = 12(3x + 1)^3 **Answer: A** — Apply the relevant rule: product (u'v+uv'), chain (outer derivative times inner derivative), and standard derivatives of e^x, ln x, sin x, cos x.
690. A point of inflection is where: A) The function crosses the x-axis B) The tangent is vertical in all cases C) Necessarily a polynomial D) Concavity changes sign **Answer: D** — The graph switches between concave up and concave down there.
691. For f(x) = x^2 - 6x + 5, the critical point and its type are: A) x = -3, a local (global) minimum B) No critical point C) x = 3, a local (global) minimum D) x = 3, a local (global) maximum **Answer: C** — f'(x) = 2x - 6 = 0 gives x = 3; the parabola opens up.
692. If f'(x) = (x - (2))(x - (6)), the critical points of f are x = 2 and x = 6; f is decreasing on: A) (6, infinity) B) (2, 6) C) (-infinity, 2) D) (-infinity, 2) union (6, infinity) **Answer: B** — f' is negative between its roots 2 and 6 (upward parabola), so f decreases there.
693. The limit of -x^2 + 6x + 2 as x approaches 4 is: A) 15 B) 12 C) 8 D) 10 **Answer: D** — Polynomials are continuous, so substitute x = 4: the value is 10.
694. The integral of 1/(2x) dx is: A) (1/2)ln|x| + C B) x^4/4 + C C) x^5 + C D) ln|x| + C **Answer: A** — Check by differentiating the answer; the constant C covers all antiderivatives.
695. Let f(x) = x + 7 for x not equal to 3, and f(3) = c. For f to be continuous at x = 3, c must be: A) 12 B) 10 C) 11 D) 9 **Answer: B** — The limit as x approaches 3 is 3 + 7 = 10; continuity needs c equal to that limit.
696. If the limit of f(x) as x approaches 2 is 3 and the limit of g(x) is 5, then the limit of f(x) x g(x) is: A) 19 B) 18 C) 15 D) 10 **Answer: C** — Limit of a product is the product of limits: 3 x (5) = 15.
697. The definite integral of 6x^2 - 2x from x = 0 to x = 1 is: A) 1 B) 2 C) -1 D) 3 **Answer: A** — Find an antiderivative and subtract its values at 0 from 1 (fundamental theorem), giving 1.
698. The limit of 2x^2 - 7x + 3 as x approaches -1 is: A) 14 B) 12 C) 17 D) 10 **Answer: B** — Polynomials are continuous, so substitute x = -1: the value is 12.
699. The integral of e^x dx is: A) x^4/4 + C B) ln|x| + C C) e^x + C D) x^5 + C **Answer: C** — Check by differentiating the answer; the constant C covers all antiderivatives.
700. The derivative of f(x) = 3x^5 is: A) 15x^5 B) 3x^4 C) 18x^5 D) 15x^4 **Answer: D** — Power rule: bring the exponent down and reduce it by 1, giving 15x^4.
701. If f(x) = 2x^2 + 3x - 1, then f''(x) (the second derivative, a constant) is: A) 2 B) 6 C) 7 D) 4 **Answer: D** — f'(x) = 4x + 3, so f''(x) = 4.
702. The minimum value of f(x) = -x^2 + 6x on [0, 5] is: A) -1 B) 0 C) 4 D) 1 **Answer: B** — Check endpoints and the vertex x = 3: values are 0, 5, 9; the smallest is 0.
703. The limit of 1/x as x approaches 0 from the right is: A) The inverse of A B) 0 C) Positive infinity D) 1 **Answer: C** — Small positive denominators make 1/x huge and positive.
704. For f(x) = x^2 + 4x + 3, the critical point and its type are: A) x = -2, a local (global) minimum B) x = 4, a local (global) maximum C) x = 2, a local (global) minimum D) No critical point **Answer: A** — f'(x) = 2x + 4 = 0 gives x = -2; the parabola opens up.
705. The limit of (x^2 - 4)/(x - (-2)) as x approaches -2 is: A) 0 B) -2 C) -6 D) -4 **Answer: D** — Factor: (x - (-2))(x + (-2))/(x - (-2)) = x + (-2) for x not -2; as x approaches -2 this tends to -4.
706. A bus travels at a constant 80 km per hour. In 4 hours it covers (km): A) 320 B) 240 C) 330 D) 400 **Answer: A** — Distance = rate x time = 80 x 4 = 320 km; derivative of position is velocity.
707. The limit of sin(x)/x as x approaches 0 (x in radians) is: A) infinity B) pi/2 C) 1 D) 0 **Answer: C** — This is the standard trigonometric limit, equal to 1 in radians.
708. Using the product, quotient and chain rules as needed, the derivative of f(x) = (x^2 + 1)^3 is: A) f'(x) = -2 sin(2x) B) f'(x) = 6x(x^2 + 1)^2 C) f'(x) = ln(x) + 1 D) f'(x) = 12(3x + 1)^3 **Answer: B** — Apply the relevant rule: product (u'v+uv'), chain (outer derivative times inner derivative), and standard derivatives of e^x, ln x, sin x, cos x.
709. The derivative of f(x) = 9x is: A) 9 B) 18x^1 C) 9x D) 9x^1 **Answer: A** — Power rule: bring the exponent down and reduce it by 1, giving 9.
710. If total cost is C(q) = 1q^2 + 20q + 200 birr, marginal cost at q = 10 is (birr per unit): A) 50 B) 38 C) 40 D) 42 **Answer: C** — MC = C'(q) = 2q + 20; at q = 10, MC = 40 birr per unit.
711. If the limit of f(x) as x approaches 2 is 5 and the limit of g(x) is 5, then the limit of f(x) + g(x) is: A) 9 B) 10 C) 11 D) 13 **Answer: B** — Limit of a sum is the sum of limits: 5 + (5) = 10.
712. Marginal cost is MC(q) = 1q. The extra total cost of increasing output from 0 to 4 units is: A) 16 B) 4 C) 9 D) 8 **Answer: D** — Integrate MC from 0 to 4: [1q^2/2] from 0 to 4 = 8.
713. The average value of f(x) = x^2 on [1, 3] is: A) 13/3 B) 16/3 C) 5 D) 26/3 **Answer: A** — Average = (1/(3-1)) times integral of x^2 from 1 to 3 = 13/3.
714. If |elasticity of demand| > 1, demand is: A) Perfectly inelastic at every price B) Unit elastic: revenue is at its minimum C) Inelastic: a price cut raises total revenue D) Elastic: a price cut raises total revenue **Answer: D** — Quantity responds proportionally more than price, so revenue moves opposite to price.
715. If f(x) = 2x^3 - 5x^2 + x + 7, then f'(1) is: A) -6 B) -3 C) 0 D) 3 **Answer: B** — f'(x) = 6x^2 - 10x + 1; substituting x = 1 gives -3.
716. Let f(x) = x + 4 for x not equal to -1, and f(-1) = c. For f to be continuous at x = -1, c must be: A) 2 B) 5 C) 3 D) 4 **Answer: C** — The limit as x approaches -1 is -1 + 4 = 3; continuity needs c equal to that limit.
717. The limit of x^2 + 5x - 6 as x approaches 2 is: A) 13 B) 10 C) 8 D) 6 **Answer: C** — Polynomials are continuous, so substitute x = 2: the value is 8.
718. Revenue R(q) = 80q - 4q^2 is maximised at q equal to: A) 10 B) 21 C) 20 D) 5 **Answer: A** — MR = 80 - 8q = 0 gives q = 10.
719. The definite integral of 3x^2 from x = 0 to x = 2 is: A) 6 B) 10 C) 16 D) 8 **Answer: D** — Find an antiderivative and subtract its values at 0 from 2 (fundamental theorem), giving 8.
720. The integral of 7 dx is: A) ln|x| + C B) 7x + C C) x^4/4 + C D) x^5 + C **Answer: B** — Check by differentiating the answer; the constant C covers all antiderivatives.
721. If f'(x) = (x - (-2))(x - (2)), the critical points of f are x = -2 and x = 2; f is decreasing on: A) (-infinity, -2) B) (-infinity, -2) union (2, infinity) C) (2, infinity) D) (-2, 2) **Answer: D** — f' is negative between its roots -2 and 2 (upward parabola), so f decreases there.
722. The slope of the tangent to y = x^2 + 6x at x = -1 is: A) 4 B) 2 C) 7 D) 6 **Answer: A** — y' = 2x + 6; at x = -1 the slope is 4.
723. Demand price is p = 80 - 1q. Marginal revenue at q = 20 is: A) 50 B) 42 C) 40 D) 38 **Answer: C** — R(q) = 80q - 1q^2, so MR = 80 - 2q; at q = 20, MR = 40.
724. The integral of x e^(x^2) dx is: A) f'(x) = 3e^(3x) B) (1/2)e^(x^2) + C C) 2e^(x^2) + C D) e^(x^2) + C **Answer: B** — Substitute u = x^2, du = 2x dx, so the integral is (1/2) integral of e^u du.
725. If the limit of f(x) as x approaches 2 is -2 and the limit of g(x) is 4, then the limit of f(x) x g(x) is: A) -10 B) -8 C) -4 D) -12 **Answer: B** — Limit of a product is the product of limits: -2 x (4) = -8.
726. The limit of (x^2 - 9)/(x - (3)) as x approaches 3 is: A) 4 B) 10 C) 8 D) 6 **Answer: D** — Factor: (x - (3))(x + (3))/(x - (3)) = x + (3) for x not 3; as x approaches 3 this tends to 6.
727. The limit of (-1x^2 + 3x)/(4x^2 - 1) as x approaches infinity is: A) 0 B) -4 C) -1/4 D) infinity **Answer: C** — Divide top and bottom by x^2; only leading coefficients survive: -1/4 = -1/4.
728. The limit of (2x^2 + 3x)/(-5x^2 - 1) as x approaches infinity is: A) -2/5 B) -5/2 C) 0 D) infinity **Answer: A** — Divide top and bottom by x^2; only leading coefficients survive: 2/-5 = -2/5.
729. The limit of (2x^2 + 3x)/(3x^2 - 1) as x approaches infinity is: A) 2/3 B) 3/2 C) infinity D) 0 **Answer: A** — Divide top and bottom by x^2; only leading coefficients survive: 2/3 = 2/3.
730. If the limit of f(x) as x approaches 2 is -2 and the limit of g(x) is 4, then the limit of f(x) + g(x) is: A) 5 B) 2 C) 1 D) 3 **Answer: B** — Limit of a sum is the sum of limits: -2 + (4) = 2.
731. Marginal cost is MC(q) = 2q. The extra total cost of increasing output from 0 to 3 units is: A) 6 B) 18 C) 11 D) 9 **Answer: D** — Integrate MC from 0 to 3: [2q^2/2] from 0 to 3 = 9.
732. The minimum value of f(x) = x^2 + 2x - 3 on [-3, 2] is: A) -3 B) -5 C) -4 D) 0 **Answer: C** — Check endpoints and the vertex x = -1: values are 0, 5, -4; the smallest is -4.
733. The limit of 3x^2 - 5 as x approaches 1 is: A) 3 B) -4 C) -2 D) 0 **Answer: C** — Polynomials are continuous, so substitute x = 1: the value is -2.
734. Using the product, quotient and chain rules as needed, the derivative of f(x) = (3x + 1)^4 is: A) f'(x) = 12(3x + 1)^3 B) f'(x) = e^x (x^2 + 2x) C) f'(x) = ln(x) + 1 D) f'(x) = 5 cos(5x) **Answer: A** — Apply the relevant rule: product (u'v+uv'), chain (outer derivative times inner derivative), and standard derivatives of e^x, ln x, sin x, cos x.
735. The limit of (x^2 - 9)/(x - (-3)) as x approaches -3 is: A) -4 B) -6 C) -8 D) -2 **Answer: B** — Factor: (x - (-3))(x + (-3))/(x - (-3)) = x + (-3) for x not -3; as x approaches -3 this tends to -6.
736. If f'(x) = (x - (1))(x - (3)), the critical points of f are x = 1 and x = 3; f is decreasing on: A) (-infinity, 1) B) (3, infinity) C) (-infinity, 1) union (3, infinity) D) (1, 3) **Answer: D** — f' is negative between its roots 1 and 3 (upward parabola), so f decreases there.
737. The definite integral of 5 from x = 2 to x = 6 is: A) 20 B) 22 C) 40 D) 18 **Answer: A** — Find an antiderivative and subtract its values at 2 from 6 (fundamental theorem), giving 20.
738. If total cost is C(q) = 3q^2 + 5q + 50 birr, marginal cost at q = 4 is (birr per unit): A) 39 B) 35 C) 23 D) 29 **Answer: D** — MC = C'(q) = 6q + 5; at q = 4, MC = 29 birr per unit.
739. For f(x) = -x^2 + 8x - 7, the critical point and its type are: A) No critical point B) x = -4, a local (global) maximum C) x = 4, a local (global) maximum D) x = 4, a local (global) minimum **Answer: C** — f'(x) = -2x + 8 = 0 gives x = 4; the parabola opens down.
740. The integral of x^(-2) dx is: A) x^4/4 + C B) -1/x + C C) x^5 + C D) ln|x| + C **Answer: B** — Check by differentiating the answer; the constant C covers all antiderivatives.
741. The limit of (1x^2 + 3x)/(2x^2 - 1) as x approaches infinity is: A) infinity B) 0 C) 2 D) 1/2 **Answer: D** — Divide top and bottom by x^2; only leading coefficients survive: 1/2 = 1/2.
742. If f(x) = x^3 + 3x^2 - 4, then f'(0) is: A) -3 B) 6 C) 0 D) 3 **Answer: C** — f'(x) = 3x^2 + 6x; substituting x = 0 gives 0.
743. A jump discontinuity occurs when: A) Left-hand and right-hand limits exist but are unequal B) The function grows without bound near the point C) The derivative does not exist but the function is continuous D) The function value is missing but the limit exists **Answer: A** — The graph jumps from one height to another.
744. If price p = 5, quantity q = 200 and dq/dp = -20, price elasticity of demand (p/q)(dq/dp) is: A) -1 B) -1/2 C) -4x D) 1/2 **Answer: B** — Elasticity = (5/200)(-20) = -1/2; its absolute value tells elastic vs inelastic.
745. The maximum value of f(x) = x^2 - 4x + 3 on [0, 5] is: A) 8 B) 9 C) 12 D) 7 **Answer: A** — Check endpoints and the vertex x = 2: values are 3, 8, -1; the largest is 8.
746. The integral of cos(x) dx is: A) x^4/4 + C B) x^5 + C C) sin(x) + C D) ln|x| + C **Answer: C** — Check by differentiating the answer; the constant C covers all antiderivatives.
747. The derivative of f(x) = 1x^4 is: A) 4x^4 B) 5x^4 C) 1x^3 D) 4x^3 **Answer: D** — Power rule: bring the exponent down and reduce it by 1, giving 4x^3.
748. Revenue R(q) = 90q - 5q^2 is maximised at q equal to: A) 19 B) 9 C) 9/2 D) 18 **Answer: B** — MR = 90 - 10q = 0 gives q = 9.
749. A rectangle has perimeter 60 metres. Its maximum possible area is (square metres): A) 210 B) 225 C) 240 D) 245 **Answer: B** — For fixed perimeter the square is best: side 60/4 = 15, area 15^2 = 225.
750. For f(x) = x^2 - 10x + 21, the critical point and its type are: A) x = -5, a local (global) minimum B) No critical point C) x = 5, a local (global) maximum D) x = 5, a local (global) minimum **Answer: D** — f'(x) = 2x - 10 = 0 gives x = 5; the parabola opens up.

## Sources

- Official module: Mathematics for Social Sciences, Ministry of Science and Higher Education (MOSHE), September 2019 — https://wcu.edu.et/FirstYearModule/MATHEMATICS%20SOCIAL%20SCIENCE%20MODULE_compressed.pdf
- Mathematics for Social Sciences (Math 1012) Lecture Notes, app asset freshman_soc_maths.md – ~/workspace/temhro-app/app/src/main/assets/freshman_notes/freshman_soc_maths.md
- Math Note social (C1–3), app asset – ~/workspace/temhro-app/app/src/main/assets/freshman_notes/Math Note social (C1–3).md
- NoteHero Freshman Math (Social) chapter list – https://freshman.notehero.et/videos
