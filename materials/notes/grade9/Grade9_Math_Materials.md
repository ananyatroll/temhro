# Grade 9 Mathematics — Temhro Materials

Cool, clear notes for Ethiopian students. Read the short notes, flip the flashcards, then test yourself with the MCQs. Try before you look at the answer. That is how it sticks.

**How to use:** For each unit: Notes → Flashcards (cover the answer, say it out loud) → MCQs (answer + why).

---

## Unit 1 - Further on Sets

### Short Notes

#### Sets and Elements (Section 1.1)
- A **set** is a collection of well-defined objects. Well-defined = we can clearly say yes or no: is this thing in the set?
- "Students in Grade 9A" is a set. "Nice students" is not, because nice is opinion.
- Elements are the members. `a ∈ A` means a is in A. `a ∉ A` means a is not in A.
- Mini example: A = {1, 3, 5}. Then 3 ∈ A, but 4 ∉ A.

#### Set Description (Section 1.2)
Three ways to describe a set:
1. **Words:** the set of even numbers less than 10.
2. **Listing / roster:** {2, 4, 6, 8}. Use `...` if the pattern goes on: {2, 4, 6, ...}.
3. **Set-builder:** {x | x is even and x < 10}. Read `|` as "such that".
- Order does not matter and repeats do not count twice: {1,2,2,3} = {1,2,3}.

#### The Notion of Sets (Section 1.3)
- **Empty set:** no elements. Written ∅ or {}. Note: {∅} is not empty, it has one element.
- **Universal set U:** everything we are talking about in that question.
- **Subset:** A ⊆ B if every element of A is in B. **Proper subset** A ⊂ B if A ⊆ B and A ≠ B.
- **Equal sets:** same elements. **Equivalent sets:** same number of elements, n(A) = n(B).
- If n(A) = n, number of subsets = **2ⁿ**, proper subsets = **2ⁿ − 1**.
- Mini example: A = {a,b,c}, n=3, subsets = 8, proper = 7. ∅ and A itself are always subsets.

#### Operations on Sets (Section 1.4)
- **Union** A ∪ B: in A or B or both.
- **Intersection** A ∩ B: in both A and B. If A ∩ B = ∅, A and B are **disjoint**.
- **Complement** A′: in U but not in A.
- **Difference** A − B: in A but not in B. Also A ∩ B′.
- **Symmetric difference** A Δ B: in one only, not both. (A−B) ∪ (B−A).
- **Cartesian product** A × B: all ordered pairs (a,b), a∈A, b∈B. n(A×B)=n(A)·n(B).
- **De Morgan:** (A ∪ B)′ = A′ ∩ B′ and (A ∩ B)′ = A′ ∪ B′.
- Venn diagram: rectangle = U, circles = sets. Always fill the middle (intersection) first.
- Mini example: A={1,2,3}, B={3,4}. A∪B={1,2,3,4}, A∩B={3}, A−B={1,2}, AΔB={1,2,4}.

#### Application (Section 1.5)
- **n(A ∪ B) = n(A) + n(B) − n(A ∩ B)**. We subtract the overlap because it was counted twice.
- Only A = n(A) − n(A∩B). Only B = n(B) − n(A∩B). Neither = n(U) − n(A∪B).
- Mini example: 40 students, 25 like football, 20 like basketball, 10 like both. Like at least one = 25+20−10=35. Neither = 5.

### Flashcards — Unit 1
1. Q: What makes a collection a set? A: It is well-defined — membership is clear yes/no.
2. Q: What does 5 ∉ A mean? A: 5 is not an element of A.
3. Q: Write odd numbers less than 8 by listing. A: {1,3,5,7}.
4. Q: Read {x | x > 3} in words. A: Set of all x such that x is greater than 3.
5. Q: Is {0} empty? A: No, it has one element, 0.
6. Q: What is U? A: Universal set, all elements under discussion.
7. Q: A={1,2}, B={1,2,3}. Is A a proper subset of B? A: Yes, A⊂B.
8. Q: Subsets of a 4-element set? A: 2⁴ = 16.
9. Q: Proper subsets of a 5-element set? A: 2⁵−1 = 31.
10. Q: A={2,4,6}, B={4,6,8}. A∩B? A: {4,6}.
11. Q: Same A,B. A∪B? A: {2,4,6,8}.
12. Q: U={1,...,6}, A={2,4,6}. A′? A: {1,3,5}.
13. Q: When are sets disjoint? A: When A∩B = ∅.
14. Q: n(A)=3, n(B)=2. n(A×B)? A: 6.
15. Q: n(A)=18, n(B)=15, n(A∩B)=7. n(A∪B)? A: 26.

### MCQs — Unit 1
1. Which is a well-defined set? A) Students taller than 170 cm B) Students who look tall C) Books that are interesting D) Students who play well. **Answer: A** — 170 cm gives a clear test.
2. If A={2,4,6,8}, which is true? A) 8⊂A B) 6∈A C) 4∉A D) {2}∈A. **Answer: B** — 6 is an element; {2} is a subset, not element.
3. {x | x is prime and x<10} equals: A) {2,3,5,7,9} B) {1,2,3,5,7} C) {3,5,7} D) {2,3,5,7}. **Answer: D** — 1 is not prime, 9 is not prime.
4. Number of subsets of {a,b,c,d,e} is: A) 31 B) 32 C) 10 D) 25. **Answer: B** — 2⁵=32.
5. Which is a proper subset of {1,2,3}? A) {4} B) {1,2,4} C) {2,3} D) {1,2,3}. **Answer: C** — inside the set but not equal to it.
6. A={1,2,3}, B={3,4,5}. A−B = A) {1,2} B) {4,5} C) {1,2,3,4,5} D) {3}. **Answer: A** — keep A, remove anything in B.
7. Same A,B. AΔB = A) {1,2,3,4,5} B) {3} C) ∅ D) {1,2,4,5}. **Answer: D** — in one set only, not both.
8. U={1,2,3,4,5}, A={1,3}. A′ = A) ∅ B) {5} C) {2,4,5} D) {1,3}. **Answer: C** — in U but not in A.
9. (A∩B)′ equals: A) A′∪B′ B) A′∩B′ C) A∩B D) A∪B. **Answer: A** — De Morgan's law.
10. A={x,y}, B={1,2,3}. A×B has how many pairs? A) 5 B) 9 C) 6 D) 2. **Answer: C** — 2×3=6.
11. In a class of 50, 30 study Biology, 25 Chemistry, 15 both. Study neither? A) 10 B) 15 C) 5 D) 0. **Answer: A** — at least one=40, so neither=10.
12. Only Biology in Q11? A) 15 B) 30 C) 10 D) 25. **Answer: A** — 30−15=15.
13. Equivalent sets must have: A) Same universal set here B) No common elements C) Same elements in each D) Same number of elements. **Answer: D** — n(A)=n(B).
14. Which set is empty? A) {x | x=0, x real} B) {x | x²=1, x real} C) {x | x²=−1, x real} D) {x | x>0, x real}. **Answer: C** — no real number squares to −1.
15. If A⊆B and n(A)=n(B) for finite sets, then: A) A∩B=∅ B) B⊂A C) A=B D) A⊂B. **Answer: C** — subset with same size must be equal.

---

## Unit 2 - The Number System

### Short Notes

#### Revision on Natural Numbers and Integers (Section 2.1)
- **Natural ℕ** = {1,2,3,...}. **Whole W** = {0,1,2,...}. **Integers ℤ** = {...,−2,−1,0,1,2,...}.
- Sign rules: (−)(−)=+, (+)(−)=−. Subtracting a negative adds: 5−(−3)=8.
- **Prime:** only factors 1 and itself (2,3,5,7,11...). 1 is neither prime nor composite. **Composite:** more factors.
- **HCF** = biggest common factor. **LCM** = smallest common multiple. For a,b: HCF × LCM = a × b.
- Mini example: HCF(12,18)=6, LCM=36, and 6×36=216=12×18. ✓
- Divisibility: by 3 if digit sum divisible by 3; by 5 ends in 0 or 5; by 9 if digit sum divisible by 9.

#### Rational Numbers (Section 2.2)
- **Rational ℚ:** can be written a/b, a,b integers, b≠0. Includes integers: 5=5/1.
- Decimal either **terminates** (0.25) or **repeats** (0.333...). Both are rational.
- Add fractions: common denominator. Multiply: top×top, bottom×bottom. Divide: flip second, multiply.
- Repeating to fraction: x=0.777..., 10x=7.777..., subtract: 9x=7, x=7/9.
- Between any two rationals there is another rational — they are dense.

#### Irrational Numbers (Section 2.3)
- **Irrational:** cannot be written a/b. Decimal never ends and never repeats: √2, √3, π.
- √9=3 is rational (perfect square). √10 is irrational.
- Radical laws (a,b ≥ 0): √(ab)=√a·√b, √(a/b)=√a/√b, (√a)²=a.
- Simplify: √50 = √(25·2)=5√2. Pull out perfect squares.
- Rationalize denominator: 1/√2 = √2/2. For 1/(√3+1), multiply top and bottom by (√3−1).
- Mini example: √18+√8 = 3√2+2√2 = 5√2. Like radicals add like like terms.

#### Real Numbers (Section 2.4)
- **Real ℝ = ℚ ∪ irrationals.** Every point on the number line is a real number.
- Order: a<b, a=b, or a>b — exactly one is true (trichotomy).
- Exponent laws: aᵐ·aⁿ=aᵐ⁺ⁿ, aᵐ/aⁿ=aᵐ⁻ⁿ, (aᵐ)ⁿ=aᵐⁿ, a⁰=1 (a≠0), a⁻ⁿ=1/aⁿ.
- Scientific notation: 45,000 = 4.5×10⁴; 0.0032 = 3.2×10⁻³. First number between 1 and 10.
- Mini example: 2³·2⁴=2⁷=128. (3²)³=3⁶=729.

#### Application (Section 2.5)
- Percent: part/whole ×100. Profit % = profit/cost ×100. Simple interest I = PRT/100.
- Ratio sharing: share 600 birr in ratio 2:3 → total parts 5, one part 120, shares 240 and 360.
- Use exact form (√2) for exact answers, decimal (1.414) when measuring in real life.
- Mini example: Buy for 800 birr, sell for 920. Profit=120, profit % =120/800×100=15%.

### Flashcards — Unit 2
1. Q: Is 0 a natural number here? A: No, ℕ starts at 1; 0 is whole/integer.
2. Q: −7 + 3 = ? A: −4.
3. Q: (−6)×(−4) = ? A: 24.
4. Q: Is 1 prime? A: No, neither prime nor composite.
5. Q: HCF of 24 and 36? A: 12.
6. Q: LCM of 6 and 8? A: 24.
7. Q: Write 0.25 as fraction. A: 1/4.
8. Q: 2/3 + 1/6 = ? A: 5/6.
9. Q: 3/4 ÷ 2/5 = ? A: 15/8.
10. Q: Is π rational? A: No, irrational.
11. Q: Simplify √72. A: 6√2.
12. Q: Rationalize 3/√3. A: √3.
13. Q: 5⁻² = ? A: 1/25.
14. Q: 0.00056 in scientific notation? A: 5.6×10⁻⁴.
15. Q: Simple interest on 2,000 birr at 10% for 2 years? A: 400 birr.

### MCQs — Unit 2
1. Which is irrational? A) 22/7 B) √16 C) 0.121212.. D) √7. **Answer: D** — 7 is not a perfect square; others are rational.
2. −15 ÷ 3 + 4 = A) 1 B) −1 C) −19 D) −9. **Answer: B** — −5+4=−1.
3. Prime numbers between 10 and 20: A) 11,13,15,17 B) 11,13,17 C) 12,13,17,19 D) 11,13,17,19. **Answer: D** — 15 and 12 are composite.
4. HCF(45,60) = A) 30 B) 5 C) 15 D) 180. **Answer: C** — biggest factor common to both.
5. If HCF=4 and LCM=60 for two numbers, product of numbers = A) 15 B) 64 C) 120 D) 240. **Answer: D** — HCF×LCM=product.
6. 0.454545... as fraction: A) 5/11 B) 4/9 C) 9/20 D) 45/100. **Answer: A** — two repeating digits over 99: 45/99=5/11.
7. 5/6 − 1/4 = A) 7/12 B) 1/2 C) 5/12 D) 4/2. **Answer: A** — 10/12−3/12=7/12.
8. √27 + √12 = A) √39 B) 5√3 C) 6√3 D) 3√5. **Answer: B** — 3√3+2√3=5√3.
9. 1/(√5−√3) rationalized: A) 1/2 B) √5+√3 C) (√5+√3)/2 D) (√5−√3)/2. **Answer: C** — multiply by conjugate, denominator 5−3=2.
10. 2⁵ × 2⁻³ = A) 2⁸ B) 4 C) 2⁻¹⁵ D) 1/4. **Answer: B** — 2²=4.
11. 7.2×10⁵ = A) 72,000 B) 0.000072 C) 720,000 D) 7,200,000. **Answer: C** — move decimal 5 places right.
12. Which is between 1/3 and 1/2? A) 2/5 B) 1/4 C) 1/6 D) 3/4. **Answer: A** — 0.4 is between 0.333 and 0.5.
13. A shirt 500 birr, 20% discount. Pay: A) 100 B) 400 C) 450 D) 480. **Answer: B** — discount 100, pay 400.
14. Ratio 3:5, total 800 birr. Smaller share: A) 160 B) 500 C) 300 D) 240. **Answer: C** — 8 parts, 100 each, 3 parts=300.
15. (√3)² + √16 = A) 19 B) 12 C) √19 D) 7. **Answer: D** — 3+4=7.

---

## Unit 3 - Solving Equations

### Short Notes

#### Revision on Linear Equation in One Variable (Section 3.1)
- Form ax + b = 0, a≠0. Goal: get x alone. Undo in reverse: add/subtract first, then multiply/divide.
- Whatever you do to one side, do to the other side. Balance!
- Mini example: 4x−7=13 → 4x=20 → x=5. Check: 4(5)−7=13 ✓
- With fractions, multiply everything by the LCM denominator first.

#### Systems of Linear Equations in Two Variables (Section 3.2)
- Two equations, two unknowns. Solution is the point (x,y) that satisfies both — where lines cross.
- **Substitution:** make one variable the subject, put it into the other equation. Good when a coefficient is 1.
- **Elimination:** add/subtract equations to kill one variable. Multiply first if needed.
- One solution = lines cross. No solution = parallel lines. Infinite = same line.
- Mini example: x+y=7, x−y=3. Add: 2x=10, x=5, then y=2.

#### Solving Non-linear Equations (Section 3.3)
- **Quadratic:** ax²+bx+c=0, a≠0.
- **Factoring:** x²−5x+6=0 → (x−2)(x−3)=0 → x=2 or x=3. Zero-product: if product is 0, a factor is 0.
- **Quadratic formula:** x = [−b ± √(b²−4ac)] / 2a. Works always.
- **Discriminant Δ=b²−4ac:** Δ>0 two real roots, Δ=0 one repeated root, Δ<0 no real roots.
- Completing the square: x²+6x=7 → (x+3)²=16 → x+3=±4 → x=1 or −7.
- Radical/rational equations: solve, then **check** — reject answers that break the original (e.g. denominator zero).

#### Applications of Equations (Section 3.4)
- Steps: read → name variable → write equation → solve → check if answer makes sense in real life.
- Motion: distance = rate × time. Age: "in 5 years" means add 5 to both ages.
- Mini example: Rectangle length = width+3, perimeter 26. 2(w+w+3)=26 → w=5, length=8.
- Negative length or negative number of people? Reject it, even if algebra gave it.

### Flashcards — Unit 3
1. Q: Solve 3x+9=0. A: x=−3.
2. Q: Solve x/4=6. A: x=24.
3. Q: First step for 2(x−3)=10? A: Divide by 2 or expand: x−3=5, x=8.
4. Q: In substitution, when is it easiest? A: When a variable has coefficient 1.
5. Q: x+y=10, x−y=4. x=? A: 7.
6. Q: Parallel lines mean system has... A: No solution.
7. Q: Factor x²+7x+12. A: (x+3)(x+4).
8. Q: Roots of x²−9=0? A: x=3 or x=−3.
9. Q: Quadratic formula? A: x=[−b±√(b²−4ac)]/2a.
10. Q: Δ<0 means? A: No real roots.
11. Q: Δ for x²−4x+4=0? A: 16−16=0, one repeated root x=2.
12. Q: Sum of roots of ax²+bx+c=0? A: −b/a.
13. Q: Product of roots? A: c/a.
14. Q: A number doubled plus 5 is 21. Number? A: 8.
15. Q: Why check radical equation answers? A: Some are extraneous, they fail the original.

### MCQs — Unit 3
1. 5x−3=2x+9 → x= A) 4 B) 6 C) 12 D) 2. **Answer: A** — 3x=12.
2. (x+2)/3=4 → x= A) 12 B) 14 C) 10 D) 6. **Answer: C** — x+2=12.
3. System x+y=6, 2x+y=9. Solution: A) (4,2) B) (3,3) C) (2,4) D) (6,0). **Answer: B** — subtract: x=3, y=3.
4. System y=2x, x+y=12. x= A) 4 B) 8 C) 3 D) 6. **Answer: A** — x+2x=12.
5. Which system has no solution? A) x+y=5, x−y=1 B) x+y=5, 2x+2y=10 C) y=x, y=−x D) x+y=5, x+y=8. **Answer: D** — same left side, different right side.
6. Roots of x²−7x+10=0: A) 2,5 B) 1,10 C) −2,−5 D) 7,10. **Answer: A** — (x−2)(x−5)=0.
7. Roots of 2x²−8x=0: A) 0,4 B) 2,4 C) 0,−4 D) 8. **Answer: A** — 2x(x−4)=0.
8. Discriminant of x²+2x+5=0: A) 24 B) 16 C) −4 D) −16. **Answer: D** — 4−20=−16, no real roots.
9. x²=49 → x= A) 7 only B) −7 only C) 24.5 D) ±7. **Answer: D** — both square to 49.
10. Completing square: x²−6x+5=0 roots: A) −1,−5 B) 2,3 C) 1,5 D) 6,5. **Answer: C** — (x−1)(x−5)=0.
11. Father is 3 times son's age, sum 48. Son: A) 24 B) 16 C) 12 D) 36. **Answer: C** — 4x=48.
12. Two numbers sum 20, difference 6. Bigger: A) 14 B) 13 C) 7 D) 10. **Answer: B** — (20+6)/2=13.
13. Car travels 180 km in 3 h. Speed: A) 180 km/h B) 54 km/h C) 60 km/h D) 90 km/h. **Answer: C** — 180/3=60.
14. Rectangle area 48, width 6. Length: A) 12 B) 8 C) 42 D) 288. **Answer: B** — 48/6=8.
15. If x=3 is root of x²+ax−12=0, a= A) 4 B) 1 C) −1 D) −4. **Answer: B** — 9+3a−12=0, a=1.

---

## Unit 4 - Solving Inequalities

### Short Notes

#### Revision on Linear Inequalities in One Variable (Section 4.1)
- Like equations, but answer is a range, not one number.
- **Golden rule:** multiply/divide by a negative → **flip the sign**. −2x>6 → x<−3.
- Interval notation: x<3 is (−∞,3), x≥3 is [3,∞), 1≤x<5 is [1,5). Round bracket = not included, square = included.
- On number line: open circle for < or >, filled circle for ≤ or ≥.
- Mini example: 3x−4≤11 → 3x≤15 → x≤5.

#### Systems of Linear Inequalities in Two Variables (Section 4.2)
- Graph each boundary line. Solid line for ≤/≥, dashed for </>.
- Test a point (0,0 is easy if not on line). Shade the side that works.
- Solution = overlap of all shaded regions. Any point in overlap works for all.
- Mini example: y≤x+1 and y>−2. Overlap is below first line, above y=−2.

#### Inequalities Involving Absolute Value (Section 4.3)
- |x| is distance from 0, always ≥0.
- |x|<c → −c<x<c (inside, AND). |x|>c → x<−c or x>c (outside, OR). c>0.
- Mini example: |x−2|≤3 → −3≤x−2≤3 → −1≤x≤5.
- |x|<−1 has no solution. Distance cannot be negative.

#### Quadratic Inequalities (Section 4.4)
- Move all to one side, factor, find roots, test intervals.
- Parabola opening up (a>0): positive outside roots, negative between roots.
- Mini example: x²−5x+6<0 → (x−2)(x−3)<0 → 2<x<3.
- Include roots only if ≤ or ≥.

#### Applications of Inequalities (Section 4.5)
- Words: at most = ≤, at least = ≥, less than = <, more than = >.
- Mini example: You have 500 birr, notebooks 60 birr each. 60n≤500 → n≤8.33, so max 8 notebooks. Real life needs whole numbers.
- Score problem: need average at least 80, set up (sum+x)/n ≥80.

### Flashcards — Unit 4
1. Q: Solve −3x>12. A: x<−4 (flip!).
2. Q: Solve 2x+5≥13. A: x≥4.
3. Q: x>−2 in interval notation? A: (−2,∞).
4. Q: [0,5) means? A: 0≤x<5.
5. Q: Dashed boundary line means? A: Strict inequality, points on line not included.
6. Q: Test point trick? A: Put (0,0) in; shade side where statement is true.
7. Q: |−9|=? A: 9.
8. Q: Solve |x|<4. A: −4<x<4.
9. Q: Solve |x|≥2. A: x≤−2 or x≥2.
10. Q: Solve |x+1|=5. A: x=4 or x=−6.
11. Q: Roots of x²−x−6=0? A: x=3, x=−2.
12. Q: x²−9>0 solution? A: x<−3 or x>3.
13. Q: "At most 20" symbol? A: ≤20.
14. Q: "At least 50" symbol? A: ≥50.
15. Q: Can |x| be negative? A: No, never.

### MCQs — Unit 4
1. −4x≤20 → A) x≥−5 B) x≤5 C) x≥5 D) x≤−5. **Answer: A** — divide by −4, flip.
2. 3(x−1)>9 → A) x>3 B) x<4 C) x>4 D) x>10. **Answer: C** — x−1>3.
3. Solution of 2x−1<7 in interval: A) (−∞,4) B) (4,∞) C) (−∞,4] D) [4,∞). **Answer: A** — x<4, not included.
4. Which point satisfies y>x+2? A) (5,0) B) (0,0) C) (3,3) D) (0,5). **Answer: D** — 5>2.
5. Boundary for 2x+y≤6 is: A) No line B) Solid C) Dashed D) Vertical only. **Answer: B** — ≤ includes the line.
6. |2x−4|<6 → A) x>−1 B) −1<x<5 C) x<5 D) −5<x<1. **Answer: B** — −6<2x−4<6 gives −2<2x<10.
7. |x−3|>2 → A) x<1 or x>5 B) No solution C) x>5 only D) 1<x<5. **Answer: A** — outside, OR case.
8. |x|<−3 solution: A) x<3 B) x=−3 C) All real D) No solution. **Answer: D** — absolute value cannot be below negative.
9. x²−4x+3≤0 → A) 3≤x B) x≤1 or x≥3 C) 1≤x≤3 D) x<1. **Answer: C** — between roots 1 and 3, included.
10. x²>16 → A) −4<x<4 B) x<−4 or x>4 C) x>4 only D) x>16. **Answer: B** — outside roots ±4.
11. Taxi: 50 birr start + 20/km, budget 250. Max km: A) 5 B) 10 C) 200 D) 12.5. **Answer: B** — 50+20k≤250, k≤10.
12. Scores 70,80, x. Average at least 80. x at least: A) 80 B) 70 C) 100 D) 90. **Answer: D** — (150+x)/3≥80, x≥90.
13. Which inequality matches "x is at least 18 to vote"? A) x≤18 B) x≥18 C) x<18 D) x>18. **Answer: B** — 18 itself is allowed.
14. Compound −2<x≤3 interval: A) (−2,3) B) (−2,3] C) [−2,3] D) [−2,3). **Answer: B** — match brackets to symbols.
15. If a<b and c is negative, then ac vs bc: A) ac>bc B) ac<bc C) Unknown always D) Equal. **Answer: A** — multiplying by negative reverses order.

---

## Unit 5 - Introduction to Trigonometry

### Short Notes

#### Revision on Right-angled Triangles (Section 5.1)
- One angle is 90°. Longest side opposite it = **hypotenuse**. Other two = legs.
- **Pythagoras: a² + b² = c²** (c = hypotenuse). Find leg: a² = c² − b².
- Famous triples: 3-4-5, 5-12-13, 8-15-17, 6-8-10.
- Mini example: Legs 6 and 8 → hypotenuse √(36+64)=√100=10.
- 45°-45°-90° sides: 1 : 1 : √2. 30°-60°-90° sides: 1 : √3 : 2 (short leg opposite 30°).

#### Trigonometric Ratios (Section 5.2)
For acute angle θ: label Opposite, Adjacent, Hypotenuse first. Then **SOH CAH TOA**:
- sin θ = Opposite/Hypotenuse
- cos θ = Adjacent/Hypotenuse
- tan θ = Opposite/Adjacent
- Reciprocals: csc=1/sin, sec=1/cos, cot=1/tan.
- Identities: tanθ = sinθ/cosθ, sin²θ+cos²θ=1.
- Special angles: sin30=1/2, cos30=√3/2, tan30=1/√3; sin45=cos45=√2/2, tan45=1; sin60=√3/2, cos60=1/2, tan60=√3.
- Angle of elevation = look up, depression = look down. Draw the picture!
- Mini example: Ladder 10 m, angle 60° to ground. Height = 10·sin60 = 10·(√3/2)=5√3 ≈ 8.66 m.

### Flashcards — Unit 5
1. Q: Pythagoras formula? A: a²+b²=c², c hypotenuse.
2. Q: Hypotenuse with legs 9,12? A: 15.
3. Q: Leg if hypotenuse 13, other leg 5? A: 12.
4. Q: SOH means? A: sin = Opposite/Hypotenuse.
5. Q: CAH means? A: cos = Adjacent/Hypotenuse.
6. Q: TOA means? A: tan = Opposite/Adjacent.
7. Q: sin30°? A: 1/2.
8. Q: cos60°? A: 1/2.
9. Q: tan45°? A: 1.
10. Q: sin60°? A: √3/2.
11. Q: If sinθ=3/5, cosθ (acute)? A: 4/5.
12. Q: secθ is reciprocal of? A: cosθ.
13. Q: sin²θ+cos²θ? A: 1.
14. Q: Opposite 5, adjacent 12. tanθ? A: 5/12.
15. Q: In 30-60-90, hypotenuse 10. Short leg? A: 5.

### MCQs — Unit 5
1. Legs 5 and 12, hypotenuse: A) 17 B) √119 C) 7 D) 13. **Answer: D** — 25+144=169=13².
2. Hypotenuse 25, leg 7, other leg: A) √674 B) 32 C) 18 D) 24. **Answer: D** — √(625−49)=√576=24.
3. Triangle sides 6,8,10 is: A) Right-angled B) Obtuse C) Equilateral D) Not right. **Answer: A** — 36+64=100.
4. sinθ = 4/5, hypotenuse 20. Opposite: A) 12 B) 4 C) 25 D) 16. **Answer: D** — opp = 20×4/5.
5. Adjacent 8, hypotenuse 10. cosθ: A) 6/10 B) 4/5 C) 5/4 D) 3/5. **Answer: B** — 8/10 simplifies to 4/5.
6. tan60° = A) 1/√3 B) √3/2 C) √3 D) 1/2. **Answer: C** — special angle value.
7. If tanθ=1, acute θ: A) 60° B) 30° C) 45° D) 90°. **Answer: C** — opposite equals adjacent.
8. sin45°+cos45° = A) 2 B) √2/2 C) 1 D) √2. **Answer: D** — √2/2+√2/2=√2.
9. cos30° = A) 1/2 B) 1/√3 C) √2/2 D) √3/2. **Answer: D** — special angle value.
10. Shadow 10 m, sun elevation 45°. Tree height: A) 10 m B) 5 m C) 10√3 m D) 20 m. **Answer: A** — tan45=height/10=1.
11. csc30° = A) 2/√3 B) 2 C) √3 D) 1/2. **Answer: B** — 1/sin30=1/(1/2)=2.
12. If cosθ=5/13, sinθ: A) 12/13 B) 13/5 C) 8/13 D) 5/12. **Answer: A** — 5-12-13 triangle.
13. Ladder 6 m at 30° to ground. Top height: A) 3 m B) 3√3 m C) 6 m D) √3 m. **Answer: A** — 6·sin30=3.
14. Which ratio is always ≤1 for acute θ? A) tanθ B) secθ C) cscθ D) sinθ. **Answer: D** — opposite ≤ hypotenuse.
15. 45-45-90 triangle, leg 7. Hypotenuse: A) 49 B) 7√3 C) 7√2 D) 14. **Answer: C** — leg × √2.

---

## Unit 6 - Regular Polygons

### Short Notes

#### Sum of Interior Angles of a Convex Polygon (Section 6.1)
- Polygon: closed shape, straight sides. Convex: all interior angles <180°, no dent.
- **Sum interior = (n−2)×180°**, n = number of sides. Why? Split into n−2 triangles from one vertex.
- Mini example: Hexagon n=6 → (4)×180=720°. Octagon n=8 → 1080°.

#### Sum of Exterior Angles of a Convex Polygon (Section 6.2)
- Exterior angle: extend one side; interior + exterior = 180° (straight line).
- **Sum of exterior angles (one at each vertex) = 360° always.** Walk around shape, you turn full circle.
- Mini example: Exterior angles 80°,90°,100°,x for quadrilateral → x=360−270=90°.

#### Measures of Each Interior Angle and Exterior Angle of a Regular Polygon (Section 6.3)
- Regular = all sides equal AND all angles equal.
- Each interior = (n−2)×180°/n. Each exterior = 360°/n.
- Find n from exterior: n=360/exterior. From interior: first exterior=180−interior.
- Mini example: Regular pentagon: interior=540/5=108°, exterior=72°. 108+72=180 ✓

#### Properties of Regular Polygons (Section 6.4)
- Lines of symmetry = n. Rotational symmetry order = n.
- Diagonals from one vertex = n−3. Total diagonals = n(n−3)/2.
- Perimeter P=n×side. Area = ½ × apothem × perimeter. Apothem = centre to middle of side, perpendicular.
- Tessellation: shapes tile without gaps if angles around point sum to 360°. Regular hexagon 120°×3=360°, so hexagons tile like honeycomb.
- Mini example: Regular hexagon side 4: P=24. Diagonals total=6×3/2=9.

### Flashcards — Unit 6
1. Q: Interior sum formula? A: (n−2)×180°.
2. Q: Interior sum, pentagon? A: 540°.
3. Q: Exterior sum, any convex polygon? A: 360°.
4. Q: Each exterior, regular octagon? A: 45°.
5. Q: Each interior, regular octagon? A: 135°.
6. Q: Regular polygon exterior 40°. Sides? A: 9.
7. Q: Each interior, equilateral triangle? A: 60°.
8. Q: Each interior, square? A: 90°.
9. Q: Lines of symmetry, regular hexagon? A: 6.
10. Q: Total diagonals, pentagon? A: 5.
11. Q: Diagonals from one vertex, decagon? A: 7.
12. Q: Apothem definition? A: Centre to midpoint of side, perpendicular.
13. Q: Area formula with apothem a, perimeter P? A: A=½aP.
14. Q: Interior + exterior at a vertex? A: 180°.
15. Q: Why do regular hexagons tessellate? A: 3×120°=360° around a point.

### MCQs — Unit 6
1. Interior sum of heptagon (7 sides): A) 1080° B) 720° C) 540° D) 900°. **Answer: D** — (7−2)×180=900.
2. Each interior of regular hexagon: A) 60° B) 135° C) 120° D) 108°. **Answer: C** — 720/6=120.
3. Each exterior of regular pentagon: A) 36° B) 90° C) 108° D) 72°. **Answer: D** — 360/5=72.
4. Regular polygon, each interior 150°. Sides: A) 15 B) 8 C) 10 D) 12. **Answer: D** — exterior 30°, n=360/30=12.
5. Exterior angles of triangle are 120°,110°,x. x: A) 70° B) 230° C) 130° D) 50°. **Answer: C** — 360−230=130.
6. Which cannot be regular polygon interior angle? A) 120° B) 90° C) 100° D) 135°. **Answer: C** — exterior 80 does not divide 360 evenly.
7. Total diagonals of octagon: A) 20 B) 28 C) 16 D) 8. **Answer: A** — 8×5/2=20.
8. Regular polygon perimeter 48, side 6. Sides: A) 288 B) 42 C) 6 D) 8. **Answer: D** — 48/6=8.
9. Apothem 5, perimeter 40. Area: A) 20 B) 100 C) 200 D) 45. **Answer: B** — ½×5×40=100.
10. Interior sum 1440°. Sides: A) 9 B) 8 C) 10 D) 12. **Answer: C** — (n−2)=8, n=10.
11. Regular decagon each exterior: A) 18° B) 144° C) 36° D) 72°. **Answer: C** — 360/10=36.
12. Convex polygon means: A) All angles <180° B) Curved sides C) One angle >180° D) All sides equal. **Answer: A** — no dent inward.
13. Square + equilateral triangle angles at point: can they with another square fill 360? 90+60+90= A) 360, yes B) 180, no C) 300, no D) 240, no. **Answer: D** — sum is 240, gap remains.
14. Lines of symmetry of regular 12-gon: A) 24 B) 0 C) 12 D) 6. **Answer: C** — equals number of sides.
15. Each interior regular 20-gon: A) 150° B) 162° C) 180° D) 18°. **Answer: B** — exterior 18, interior 180−18=162.

---

## Unit 7 - Congruency and Similarity

### Short Notes

#### Revision on Congruency of Triangles (Section 7.1)
- Congruent = same shape AND same size. Corresponding sides/angles equal. Symbol ≅.
- Tests: **SSS, SAS, ASA, AAS, RHS** (right angle, hypotenuse, side). AAA is NOT enough — size can differ. SSA is not a safe test.
- In SAS, angle must be between the two sides. In ASA, side between two angles.
- Mini example: Two triangles share a side, with equal angles each side of it → ASA congruent.

#### Definition of Similar Figures (Section 7.2)
- Similar = same shape, size may differ. Corresponding angles equal, sides in same ratio.
- **Scale factor k = new side / original side.** k>1 enlargement, k<1 reduction, k=1 congruent.
- Write vertices in matching order: △ABC ~ △DEF means A↔D, B↔E, C↔F.
- All circles similar, all squares similar, all equilateral triangles similar. Rectangles not always.

#### Theorems on Similar Plane Figures (Section 7.3)
- Triangle similarity: **AA** (two angles), **SSS** (sides proportional), **SAS** (two sides proportional, included angle equal).
- **Basic Proportionality (Thales):** line parallel to one side cuts other sides proportionally.
- Mini example: In △ABC, D on AB, E on AC, DE∥BC, AD=2, DB=4, AE=3 → EC=6, because 2/4=3/EC.

#### Ratio of Perimeters of Similar Plane Figures (Section 7.4)
- Perimeter ratio = scale factor k. Same as side ratio.
- Mini example: Sides ratio 2:3, smaller perimeter 20 → larger = 30.

#### Ratio of Areas of Similar Plane Figures (Section 7.5)
- **Area ratio = k².** This is the trap students miss!
- Sides 2:3 → areas 4:9. Sides 1:4 → areas 1:16.
- Mini example: Small area 12, k=3 (bigger) → big area 12×9=108.

#### Construction of Similar Plane Figure (Section 7.6)
- Draw ray from a vertex, mark equal parts, join, draw parallel to scale sides.
- Or use centre of enlargement: join centre to each vertex, extend by factor k.
- Check: angles stay same, every side multiplied by same k.

#### Applications of Similarities (Section 7.7)
- Indirect measurement: tree height from shadows. Same sun angle → similar triangles.
- Mini example: Pole 2 m, shadow 3 m. Tree shadow 15 m. Height/15=2/3 → height=10 m.
- Maps/plans: scale 1:50,000 means 1 cm on map = 500 m real.

### Flashcards — Unit 7
1. Q: Congruent means? A: Same shape and same size.
2. Q: List congruence tests. A: SSS, SAS, ASA, AAS, RHS.
3. Q: Why AAA not congruence? A: Angles fix shape, not size.
4. Q: Similar means? A: Same shape, angles equal, sides proportional.
5. Q: Scale factor formula? A: k = image side / original side.
6. Q: k=1/2 means? A: Reduction, half size.
7. Q: AA similarity needs? A: Two pairs of equal angles.
8. Q: DE∥BC in triangle gives? A: Sides cut in same ratio.
9. Q: Side ratio 3:5, perimeter ratio? A: 3:5.
10. Q: Side ratio 3:5, area ratio? A: 9:25.
11. Q: Area ratio 49:64, side ratio? A: 7:8.
12. Q: Are all squares similar? A: Yes.
13. Q: Are all rectangles similar? A: No, side ratios can differ.
14. Q: Map scale 1:1000, 4 cm on map real? A: 40 m.
15. Q: Shadow method uses? A: Similar triangles from same sun angle.

### MCQs — Unit 7
1. Which proves congruence? A) SSA B) Two sides only C) AAA D) SAS. **Answer: D** — side-angle-side is a valid test.
2. Triangles sides 3,4,5 and 6,8,10 are: A) Neither B) Similar, k=2 C) Congruent D) Similar k=1/3. **Answer: B** — each side doubled.
3. △ABC~△DEF, AB=4, DE=12, BC=5. EF: A) 5 B) 20 C) 15 D) 7. **Answer: C** — k=3, 5×3=15.
4. Angles of triangle 50°,60°. Similar triangle third angle: A) 110° B) 70° C) 50° D) 60°. **Answer: B** — 180−110=70.
5. Perimeter ratio 4:7, small perimeter 28. Large: A) 32 B) 49 C) 7 D) 16. **Answer: B** — 28×7/4=49.
6. Area ratio for side ratio 5:2 (big:small): A) 10:4 B) 5:2 C) 25:2 D) 25:4. **Answer: D** — square both.
7. Small area 9, k=4 to big. Big area: A) 13 B) 36 C) 144 D) 81. **Answer: C** — 9×16=144.
8. Areas 36 and 100 similar. Side ratio small:big: A) 3:5 B) 18:50 C) 36:100 D) 9:25. **Answer: A** — square root of area ratio.
9. Stick 1.5 m shadow 2 m, building shadow 20 m. Height: A) 30 m B) 20 m C) 15 m D) 13.5 m. **Answer: C** — 1.5/2=h/20.
10. DE∥BC, AD=3, AB=9, DE=4. BC: A) 36 B) 12 C) 7 D) 6. **Answer: B** — ratio 1:3, BC=12.
11. Which pair always similar? A) Equilateral triangles B) Isosceles triangles C) All the rhombuses D) All the rectangles. **Answer: A** — all angles 60°.
12. Enlargement k=3, angle 40° becomes: A) 13.3° B) 40° C) 90° D) 120°. **Answer: B** — angles do not change.
13. RHS test needs: A) Right angle, hyp, side B) Two parallel sides C) Any three sides here D) Three equal angles. **Answer: A** — right angle, hypotenuse, side.
14. Scale 1:200 plan, room 5 cm on plan. Real: A) 100 m B) 1 m C) 10 m D) 5 m. **Answer: C** — 5×200 cm=1000 cm=10 m.
15. Corresponding sides 8 and 12, area small 32. Area big: A) 48 B) 72 C) 96 D) 64. **Answer: B** — k=1.5, area ×2.25=72.

---

## Unit 8 - Vectors in Two Dimensions

### Short Notes

#### Vector and Scalar Quantities (Section 8.1)
- **Scalar:** size only — mass, time, temperature, speed, distance.
- **Vector:** size + direction — displacement, velocity, force, acceleration.
- Walk 3 km east then 4 km north: distance=7 km (scalar), displacement=5 km NE direction (vector).

#### Representation of a Vector (Section 8.2)
- Arrow: length = magnitude, arrowhead = direction. AB⃗ goes from A to B.
- Component form: a=⟨x,y⟩ means x right, y up. Negative = left/down.
- **Magnitude |a|=√(x²+y²).** Unit vector: a/|a|, length 1, same direction.
- Equal vectors: same magnitude and direction, position does not matter.
- Mini example: a=⟨3,4⟩, |a|=5. Unit vector ⟨3/5,4/5⟩.

#### Vectors Operations (Section 8.3)
- Add components: ⟨x₁,y₁⟩+⟨x₂,y₂⟩=⟨x₁+x₂, y₁+y₂⟩. Triangle law: head to tail. Parallelogram law: same start.
- Subtract: a−b=⟨x₁−x₂, y₁−y₂⟩. −b is same length, opposite direction.
- Scalar multiply: k⟨x,y⟩=⟨kx,ky⟩. k negative flips direction, |k| stretches.
- **Dot product: a·b=x₁x₂+y₁y₂=|a||b|cosθ.** If a·b=0, vectors perpendicular.
- Mini example: ⟨2,1⟩+⟨−1,3⟩=⟨1,4⟩. Dot ⟨2,1⟩·⟨1,−2⟩=2−2=0, so perpendicular.

#### Position Vector (Section 8.4)
- Position vector of P(x,y) is OP⃗=⟨x,y⟩ from origin.
- AB⃗ = position of B − position of A = ⟨x₂−x₁, y₂−y₁⟩.
- Midpoint of AB: ((x₁+x₂)/2, (y₁+y₂)/2).
- Mini example: A(1,2), B(4,6). AB⃗=⟨3,4⟩, |AB|=5, midpoint (2.5,4).

#### Applications of Vectors in Two Dimensions (Section 8.5)
- Resultant force/velocity = vector sum. Boat + river current, plane + wind.
- Mini example: Boat 6 km/h across river, current 8 km/h downstream. Resultant speed √(36+64)=10 km/h, direction angled downstream.
- Equilibrium: forces balance when vector sum = zero vector ⟨0,0⟩.

### Flashcards — Unit 8
1. Q: Speed scalar or vector? A: Scalar. Velocity is vector.
2. Q: Force scalar or vector? A: Vector.
3. Q: a=⟨−2,5⟩ means move? A: 2 left, 5 up.
4. Q: Magnitude of ⟨6,8⟩? A: 10.
5. Q: Unit vector of ⟨0,7⟩? A: ⟨0,1⟩.
6. Q: ⟨1,2⟩+⟨3,−1⟩? A: ⟨4,1⟩.
7. Q: ⟨5,3⟩−⟨2,3⟩? A: ⟨3,0⟩.
8. Q: 3⟨2,−1⟩? A: ⟨6,−3⟩.
9. Q: −a direction vs a? A: Opposite, same magnitude.
10. Q: Dot ⟨3,4⟩·⟨2,1⟩? A: 10.
11. Q: Dot product zero means? A: Perpendicular vectors.
12. Q: Position vector of (−3,4)? A: ⟨−3,4⟩.
13. Q: A(2,1), B(5,5). AB⃗? A: ⟨3,4⟩.
14. Q: Midpoint (0,0) and (6,4)? A: (3,2).
15. Q: Zero vector? A: ⟨0,0⟩, magnitude 0, no direction.

### MCQs — Unit 8
1. Which is vector? A) Time B) Displacement C) Mass D) Temperature. **Answer: B** — size plus direction.
2. |⟨−3,4⟩| = A) 25 B) 7 C) 5 D) 1. **Answer: C** — √(9+16)=5.
3. a=⟨2,3⟩, b=⟨−1,4⟩. a+b: A) ⟨1,−7⟩ B) ⟨1,7⟩ C) ⟨−2,12⟩ D) ⟨3,−1⟩. **Answer: B** — add components.
4. a−b for same a,b: A) ⟨−3,1⟩ B) ⟨2,12⟩ C) ⟨3,−1⟩ D) ⟨1,7⟩. **Answer: C** — 2−(−1)=3, 3−4=−1.
5. −2⟨3,−4⟩ = A) ⟨6,8⟩ B) ⟨−6,−8⟩ C) ⟨1,−6⟩ D) ⟨−6,8⟩. **Answer: D** — multiply each component.
6. Which parallel to ⟨2,6⟩? A) ⟨1,3⟩ B) ⟨6,2⟩ C) ⟨3,1⟩ D) ⟨2,3⟩. **Answer: A** — scalar multiple, half.
7. Dot ⟨4,0⟩·⟨0,5⟩: A) 9 B) 4 C) 20 D) 0. **Answer: D** — perpendicular axes.
8. Dot ⟨1,2⟩·⟨3,4⟩: A) 14 B) 7 C) 10 D) 11. **Answer: D** — 3+8=11.
9. A(1,1), B(4,5). |AB|: A) 5 B) √41 C) 7 D) 4. **Answer: A** — ⟨3,4⟩ magnitude 5.
10. Midpoint of (−2,3) and (4,7): A) (1,5) B) (1,10) C) (2,10) D) (3,2). **Answer: A** — average coordinates.
11. Unit vector in direction ⟨3,4⟩: A) ⟨1,1⟩ B) ⟨4/5,3/5⟩ C) ⟨3/5,4/5⟩ D) ⟨3,4⟩. **Answer: C** — divide by magnitude 5.
12. Forces ⟨10,0⟩ and ⟨0,10⟩ resultant magnitude: A) 20 B) 10√2 C) 0 D) 100. **Answer: B** — √(100+100).
13. Boat east 3, current north 4. Resultant speed: A) 5 B) 12 C) 1 D) 7. **Answer: A** — 3-4-5 triangle.
14. If a+b=⟨0,0⟩, then b is: A) Equal a B) −a C) Perpendicular a D) Zero only. **Answer: B** — opposite vector cancels.
15. Position vectors a=⟨2,0⟩, b=⟨2,3⟩. Vector from A to B: A) ⟨0,3⟩ B) ⟨0,−3⟩ C) ⟨2,3⟩ D) ⟨4,3⟩. **Answer: A** — b−a.

---

## Unit 9 - Statistics and Probability

### Short Notes

#### Statistical Data (Section 9.1)
- Statistics: collect, organise, present, analyse, interpret data.
- **Ungrouped:** single values. **Grouped:** class intervals like 10–19, 20–29. Class mark = midpoint, e.g. 14.5.
- Frequency = how many. Cumulative frequency = running total.
- Graphs: bar chart (categories), histogram (grouped, bars touch), frequency polygon (join class-mark points), pie chart (share of whole, angle = fraction×360°), ogive (cumulative curve).
- **Mean x̄ = Σx/n.** Grouped mean = Σ(f·x)/Σf using class marks.
- **Median:** middle after ordering. Even n: average two middle values.
- **Mode:** most frequent. Range = max − min.
- Mini example: 4,6,6,9,10. Mean=35/5=7, median=6, mode=6, range=6.
- Mean is pulled by outliers; median resists them.

#### Probability (Section 9.2)
- Experiment, outcome, sample space S (all outcomes), event E (wanted outcomes).
- **P(E)=n(E)/n(S)** for equally likely outcomes. Always 0≤P≤1.
- P(impossible)=0, P(certain)=1, **P(not E)=1−P(E)**.
- **Addition: P(A∪B)=P(A)+P(B)−P(A∩B).** Mutually exclusive: cannot both happen, so P(A∩B)=0.
- Independent events: P(A and B)=P(A)×P(B). Coin then die, two coins.
- Mini example: Die, P(even)=3/6=1/2. P(not 6)=5/6. Two coins, P(both heads)=1/2×1/2=1/4.

### Flashcards — Unit 9
1. Q: Mean formula? A: Sum of values ÷ number of values.
2. Q: Median of 3,7,9? A: 7.
3. Q: Mode of 2,2,5,5,5,8? A: 5.
4. Q: Range of 4 to 19? A: 15.
5. Q: Class mark of 20–29? A: 24.5.
6. Q: Pie angle for 1/4 of data? A: 90°.
7. Q: Histogram bars touch because? A: Data is grouped/continuous classes.
8. Q: Sample space, one coin? A: {H,T}.
9. Q: P(E) formula? A: Favourable ÷ total equally likely.
10. Q: P(head) fair coin? A: 1/2.
11. Q: P(not E) if P(E)=0.3? A: 0.7.
12. Q: P(rolling 7 on normal die)? A: 0, impossible.
13. Q: Mutually exclusive means? A: Cannot happen together.
14. Q: P(A∪B) formula? A: P(A)+P(B)−P(A∩B).
15. Q: Bag 3 red, 7 blue. P(red)? A: 3/10.

### MCQs — Unit 9
1. Mean of 5,8,12,15: A) 9 B) 12 C) 40 D) 10. **Answer: D** — 40/4=10.
2. Median of 2,5,7,10,14: A) 7.6 B) 10 C) 7 D) 5. **Answer: C** — middle value.
3. Median of 4,6,8,10: A) 7 B) 8 C) 28 D) 6. **Answer: A** — (6+8)/2=7.
4. Mode of 3,4,4,6,4,7: A) 3 B) No mode C) 6 D) 4. **Answer: D** — 4 appears most.
5. Values freq: 10 appears 2, 20 appears 3. Mean: A) 15 B) 16 C) 80 D) 14. **Answer: B** — (20+60)/5=16.
6. Pie chart: 60 of 240 students. Angle: A) 90° B) 120° C) 240° D) 60°. **Answer: A** — 60/240×360=90.
7. Outlier effect: mean is most affected by: A) Range value B) Extreme value C) Median value D) Mode value. **Answer: B** — mean uses every value.
8. Die P(number >4): A) 1/3 B) 2/3 C) 1/2 D) 1/6. **Answer: A** — 5,6 are 2 of 6.
9. Cards: standard deck P(ace): A) 1/52 B) 13/52 C) 1/13 D) 1/4. **Answer: C** — 4 aces in 52.
10. P(not rain)=0.75. P(rain): A) 1.25 B) 0.75 C) 0 D) 0.25. **Answer: D** — 1−0.75.
11. Two coins P(exactly one head): A) 1 B) 1/2 C) 1/4 D) 3/4. **Answer: B** — HT, TH out of 4.
12. Bag 5 green, 5 yellow, draw one. P(green): A) 1/5 B) 0 C) 5 D) 1/2. **Answer: D** — 5/10.
13. P(A)=0.4, P(B)=0.3, P(A∩B)=0.1. P(A∪B): A) 0.6 B) 0.8 C) 0.7 D) 0.1. **Answer: A** — 0.4+0.3−0.1=0.6.
14. Which probability is impossible value? A) 1 B) 1.2 C) 0 D) 0.5. **Answer: B** — probability cannot exceed 1.
15. Class 30, mean mark 60. Total marks: A) 90 B) 2 C) 1800 D) 600. **Answer: C** — 30×60=1800.

---

## Finish Strong

- Missed a flashcard? Mark it, come back tomorrow. Spaced review beats cramming.
- Missed an MCQ? Read the one-line why, then redo a similar question from notes.
- Formulas to carry in your head: n(A∪B), quadratic formula, flip sign for negative inequality, SOH CAH TOA, (n−2)×180°, area ratio = k², |a|=√(x²+y²), P(E)=n(E)/n(S).

You have got this. One unit at a time.

---

## Official Textbook Coverage: Unit 5 - Introduction to Trigonometry

### Angles of Elevation and Depression
- Angle of elevation is measured upward from the horizontal; angle of depression downward from the horizontal.
- Use tangent, sine and cosine to find heights and distances: tan(elevation) = height / horizontal distance.

## Additional Flashcards

More practice for every unit. Cover the answer, say your working out loud, then check.

### Unit 1 - Further on Sets
136. Q: A={2,4,6} and B={6,8,10}. Which elements belong to both sets? A: Keep only the common element: A∩B={6}.
137. Q: A={2,4,6} and B={6,8,10}. Find B−A and say what you removed. A: Start with B and remove 6, which is in A: B−A={8,10}.
138. Q: U={1,2,3,4,5,6,7,8} and A={2,5}. Find A′. A: Take everything in U except 2 and 5: A′={1,3,4,6,7,8}.
139. Q: A club committee is chosen from a set of 3 students. How many subsets does the set have? A: Each student is in or out: 2^3=8 subsets.
140. Q: How many proper subsets has a set with 4 elements? Show the step you must not forget. A: All subsets 2^4=16, then remove the set itself: 16−1=15.
141. Q: A has 2 elements and B has 3 elements. How many ordered pairs are in A×B? A: Multiply the sizes: n(A×B)=2×3=6.
142. Q: In a class, 20 students like Biology, 15 like Physics, and 6 like both. How many like at least one? A: Add, then subtract the overlap counted twice: 20+15−6=29.
143. Q: Of 40 students, 22 play football, 18 play basketball and 8 play both. How many play neither? A: At least one = 22+18−8=32, so neither = 40−32=8.
144. Q: List {x | x is a multiple of 3 and x≤18} by the roster method. A: Count in 3s up to 18: {3,6,9,12,15,18}.
145. Q: Let A={2,4,6}. Is 2 an element of A, and is {2} a subset of A? Explain the difference. A: Yes to both: 2∈A is one member, while {2}⊆A because that member is inside A.
146. Q: A={2,4,6} and B={6,8,10}. Find AΔB, the elements in exactly one set. A: Remove the common 6 from the union: AΔB={2,4,8,10}.
147. Q: U={1,2,3,4,5,6,7,8,9}, A={2,4}, B={4,7}. Use De Morgan to find (A∪B)′. A: A∪B={2,4,7}; the elements of U outside it are {1,3,5,6,8,9}, which equals A′∩B′.
148. Q: A={2,3,4} and B={12,13,14}. Are they equal, equivalent, both, or neither? A: They have different elements but n(A)=n(B)=3, so they are equivalent, not equal.
149. Q: List every subset of {a,e}. A: Empty set, each single element, then the whole set: ∅, {a}, {e}, {a,e} — 4 subsets.
150. Q: A Venn diagram has 10 in only A, 8 in only B, 5 in both and 4 in neither. Find n(U) and n(A). A: Add all four regions: n(U)=27; n(A)=10+5=15.
151. Q: A={2,3} and B={p,q}. List A×B. Why is (2,p) different from (p,2)? A: A×B={(2,p),(2,q),(3,p),(3,q)}; order matters in an ordered pair, and (p,2) is not even in A×B.
152. Q: A={2,5} and B={3,6}. Are A and B disjoint? Give the test you used. A: A∩B=∅ because they share no element, so yes, they are disjoint.
153. Q: A={3,5,7} and B={7,9,11}. Find A∪B, listing each element once. A: Combine both sets and remove the repeat 7: A∪B={3,5,7,9,11}.
154. Q: A={3,5,7} and B={7,9,11}. Which elements belong to both sets? A: Keep only the common element: A∩B={7}.
155. Q: A={3,5,7} and B={7,9,11}. Find B−A and say what you removed. A: Start with B and remove 7, which is in A: B−A={9,11}.
156. Q: U={1,2,3,4,5,6,7,8,9} and A={3,6}. Find A′. A: Take everything in U except 3 and 6: A′={1,2,4,5,7,8,9}.
157. Q: A club committee is chosen from a set of 4 students. How many subsets does the set have? A: Each student is in or out: 2^4=16 subsets.
158. Q: How many proper subsets has a set with 5 elements? Show the step you must not forget. A: All subsets 2^5=32, then remove the set itself: 32−1=31.
159. Q: A has 3 elements and B has 4 elements. How many ordered pairs are in A×B? A: Multiply the sizes: n(A×B)=3×4=12.
160. Q: In a class, 25 students like Chemistry, 19 like History, and 8 like both. How many like at least one? A: Add, then subtract the overlap counted twice: 25+19−8=36.
161. Q: Of 45 students, 25 play football, 20 play basketball and 9 play both. How many play neither? A: At least one = 25+20−9=36, so neither = 45−36=9.
162. Q: List {x | x is a multiple of 4 and x≤24} by the roster method. A: Count in 4s up to 24: {4,8,12,16,20,24}.
163. Q: Let A={3,5,7}. Is 3 an element of A, and is {3} a subset of A? Explain the difference. A: Yes to both: 3∈A is one member, while {3}⊆A because that member is inside A.
164. Q: A={3,5,7} and B={7,9,11}. Find AΔB, the elements in exactly one set. A: Remove the common 7 from the union: AΔB={3,5,9,11}.
165. Q: U={1,2,3,4,5,6,7,8,9,10}, A={3,5}, B={5,8}. Use De Morgan to find (A∪B)′. A: A∪B={3,5,8}; the elements of U outside it are {1,2,4,6,7,9,10}, which equals A′∩B′.
166. Q: A={3,4,5} and B={13,14,15}. Are they equal, equivalent, both, or neither? A: They have different elements but n(A)=n(B)=3, so they are equivalent, not equal.
167. Q: List every subset of {b,f}. A: Empty set, each single element, then the whole set: ∅, {b}, {f}, {b,f} — 4 subsets.
168. Q: A Venn diagram has 13 in only A, 10 in only B, 6 in both and 5 in neither. Find n(U) and n(A). A: Add all four regions: n(U)=34; n(A)=13+6=19.
169. Q: A={3,4} and B={p,q}. List A×B. Why is (3,p) different from (p,3)? A: A×B={(3,p),(3,q),(4,p),(4,q)}; order matters in an ordered pair, and (p,3) is not even in A×B.
170. Q: A={3,6} and B={4,7}. Are A and B disjoint? Give the test you used. A: A∩B=∅ because they share no element, so yes, they are disjoint.
171. Q: A={4,6,8} and B={8,10,12}. Find A∪B, listing each element once. A: Combine both sets and remove the repeat 8: A∪B={4,6,8,10,12}.
172. Q: A={4,6,8} and B={8,10,12}. Which elements belong to both sets? A: Keep only the common element: A∩B={8}.
173. Q: A={4,6,8} and B={8,10,12}. Find B−A and say what you removed. A: Start with B and remove 8, which is in A: B−A={10,12}.
174. Q: U={1,2,3,4,5,6,7,8,9,10} and A={4,7}. Find A′. A: Take everything in U except 4 and 7: A′={1,2,3,5,6,8,9,10}.
175. Q: A club committee is chosen from a set of 5 students. How many subsets does the set have? A: Each student is in or out: 2^5=32 subsets.

### Unit 2 - The Number System
176. Q: Work out −8 − (5) + 2, showing the sign step. A: Subtracting a positive moves left: −8−5=−13, then −13+2=−11.
177. Q: Find HCF(12,18) by listing common factors or prime factors. A: 12=6×2 and 18=6×3 with 2 and 3 coprime, so HCF=6.
178. Q: Two buses leave every 4 and 6 minutes. After how many minutes do they leave together again? A: Find LCM(4,6)=12, so together again after 12 minutes.
179. Q: Add 1/6 + 1/3 using a common denominator. A: Common denominator 6: 1/6+1/3=1/2.
180. Q: Kebede shares 3/4 of a cake equally among 2 friends. What fraction does each get? A: Divide by 2, which is multiply by 1/2: 3/4×1/2=3/8.
181. Q: Write 0.333... as a fraction in lowest terms. A: Let x=0.333...; 10x−x=3, so 9x=3 and x=1/3.
182. Q: Simplify √18 by pulling out a perfect square. A: √18=√(3²×2)=3√2.
183. Q: Simplify √8 + √2 into one radical term. A: √8=2√2 and √2=1√2, so the sum is 3√2.
184. Q: Rationalize the denominator of 3/√3. A: Multiply top and bottom by √3: 3√3/3=√3.
185. Q: Simplify 2^3 × 2^1 ÷ 2² as a power of 2, then evaluate it. A: Add then subtract exponents: 2^(3+1−2)=2^2=4.
186. Q: Write 25,000 in scientific notation. A: Move the decimal point 4 places left: 2.5×10⁴.
187. Q: A bag costs 400 birr with 10% discount. How much do you pay? A: Discount = 10% of 400 = 40 birr, so you pay 400−40=360 birr.
188. Q: Share 500 birr between two workers in the ratio 2:3. A: There are 5 parts of 100 birr, so the shares are 200 birr and 300 birr.
189. Q: Find simple interest on 2,000 birr at 5% per year for 2 years. A: I=PRT/100=2000×5×2/100=200 birr.
190. Q: Is 123 divisible by 3? Use the digit-sum test, not long division. A: Digit sum = 6, which is divisible by 3, so 123 is divisible by 3.
191. Q: Which is larger, 2/5 or 3/5? Explain without a calculator. A: Same denominator 5, so compare numerators: 3>2, hence 3/5 is larger.
192. Q: Write 24 as a product of prime factors. A: Divide by primes step by step: 24 = 2×2×2×3.
193. Q: Write 0.25 as a fraction in lowest terms. A: 0.25=25/100=1/4.
194. Q: Work out −11 − (7) + 3, showing the sign step. A: Subtracting a positive moves left: −11−7=−18, then −18+3=−15.
195. Q: Find HCF(16,24) by listing common factors or prime factors. A: 16=8×2 and 24=8×3 with 2 and 3 coprime, so HCF=8.
196. Q: Two buses leave every 6 and 9 minutes. After how many minutes do they leave together again? A: Find LCM(6,9)=18, so together again after 18 minutes.
197. Q: Add 1/8 + 1/3 using a common denominator. A: Common denominator 24: 1/8+1/3=11/24.
198. Q: Kebede shares 1 of a cake equally among 3 friends. What fraction does each get? A: Divide by 3, which is multiply by 1/3: 1×1/3=1/3.
199. Q: Write 0.555... as a fraction in lowest terms. A: Let x=0.555...; 10x−x=5, so 9x=5 and x=5/9.
200. Q: Simplify √32 by pulling out a perfect square. A: √32=√(4²×2)=4√2.
201. Q: Simplify √16 + √4 into one radical term. A: √16=4√2 and √4=2√2, so the sum is 6√2.
202. Q: Rationalize the denominator of 5/√5. A: Multiply top and bottom by √5: 5√5/5=√5.
203. Q: Simplify 2^4 × 2^2 ÷ 2² as a power of 2, then evaluate it. A: Add then subtract exponents: 2^(4+2−2)=2^4=16.
204. Q: Write 35,000 in scientific notation. A: Move the decimal point 4 places left: 3.5×10⁴.
205. Q: A bag costs 600 birr with 15% discount. How much do you pay? A: Discount = 15% of 600 = 90 birr, so you pay 600−90=510 birr.
206. Q: Share 700 birr between two workers in the ratio 3:4. A: There are 7 parts of 100 birr, so the shares are 300 birr and 400 birr.
207. Q: Find simple interest on 3,000 birr at 10% per year for 3 years. A: I=PRT/100=3000×10×3/100=900 birr.
208. Q: Which is larger, 1/2 or 2/3? Explain without a calculator. A: Same denominator 6, so compare numerators: 4>3, hence 2/3 is larger.
209. Q: Write 36 as a product of prime factors. A: Divide by primes step by step: 36 = 2×2×3×3.
210. Q: Write 0.50 as a fraction in lowest terms. A: 0.50=50/100=1/2.
211. Q: Work out −14 − (9) + 4, showing the sign step. A: Subtracting a positive moves left: −14−9=−23, then −23+4=−19.
212. Q: Find HCF(20,30) by listing common factors or prime factors. A: 20=10×2 and 30=10×3 with 2 and 3 coprime, so HCF=10.
213. Q: Two buses leave every 8 and 12 minutes. After how many minutes do they leave together again? A: Find LCM(8,12)=24, so together again after 24 minutes.
214. Q: Add 1/10 + 1/3 using a common denominator. A: Common denominator 30: 1/10+1/3=13/30.
215. Q: Kebede shares 5/4 of a cake equally among 4 friends. What fraction does each get? A: Divide by 4, which is multiply by 1/4: 5/4×1/4=5/16.

### Unit 3 - Solving Equations
216. Q: Solve 2x + 5 = 11, then check your answer. A: 2x=6, so x=3; check 2(3)+5=11.
217. Q: Solve (x − 2)/3 = 2. What do you multiply by first? A: Multiply both sides by 3: x−2=6, so x=8.
218. Q: Solve x+y=8 and x−y=2 by elimination. A: Add the equations: 2x=10, x=5; then y=8−5=3.
219. Q: Solve y=2x and x+y=12 by substitution. A: Substitute: x+2x=12, so 3x=12, x=4 and y=8.
220. Q: Solve x² − 7x + 10 = 0 by factoring. A: x²−7x+10=(x−2)(x−5)=0, so x=2 or x=5.
221. Q: Find the discriminant of x² −4x + 3 = 0 and say how many real roots it has. A: Δ=b²−4ac=(−4)²−4(3)=4, which is positive, so there are two real roots.
222. Q: For x² −6x + 8 = 0, find the sum and product of the roots without solving. A: Sum = −b/a = 6 and product = c/a = 8.
223. Q: Complete the square for x² + 6x. What number must be added, and what square do you get? A: Half of 6 is 3; add 3²=9 to get (x+3)².
224. Q: A number is tripled and then increased by 4 to give 25. Find the number. A: 3x+4=25, so 3x=21 and x=7.
225. Q: A father is 3 times as old as his son and their ages add to 40. How old is the son? A: If the son is x, x+3x=40, so 4x=40 and x=10 years.
226. Q: A rectangle's length is 3 cm more than its width and its perimeter is 26 cm. Find both sides. A: 2(w+w+3)=26 gives w=5 cm, so length=8 cm.
227. Q: A bus travels 80 km in 2 hours at constant speed. Find its speed. A: Speed = distance/time = 80/2 = 40 km/h.
228. Q: If x=2 is a root of x² + ax − 6 = 0, find a. A: Substitute x=2: 4+2a−6=0, so 2a=2 and a=1.
229. Q: Solve √(x+5) = 3 and check the answer in the original equation. A: Square both sides: x+5=9, x=4; check √(9)=3.
230. Q: Solve 2x² − 6x = 0. Why must you not divide both sides by x? A: Factor: 2x(x−3)=0, so x=0 or x=3; dividing by x would lose the root x=0.
231. Q: Solve x² = 16. Give both answers and explain why there are two. A: x=4 or x=−4, because both 4² and (−4)² equal 16.
232. Q: Two numbers add to 10 and their difference is 4. Find them with a system. A: Add the equations: 2×larger=14, larger=7, smaller=10−7=3.
233. Q: Ibrahim buys 4 identical notebooks and pays 220 birr including 20 birr transport. Find the price of one. A: 4p+20=220, so 4p=200 and p=50 birr.
234. Q: Solve 3x + 7 = 19, then check your answer. A: 3x=12, so x=4; check 3(4)+7=19.
235. Q: Solve (x − 3)/3 = 3. What do you multiply by first? A: Multiply both sides by 3: x−3=9, so x=12.
236. Q: Solve x+y=10 and x−y=2 by elimination. A: Add the equations: 2x=12, x=6; then y=10−6=4.
237. Q: Solve y=3x and x+y=20 by substitution. A: Substitute: x+3x=20, so 4x=20, x=5 and y=15.
238. Q: Solve x² − 9x + 18 = 0 by factoring. A: x²−9x+18=(x−3)(x−6)=0, so x=3 or x=6.
239. Q: Find the discriminant of x² −6x + 4 = 0 and say how many real roots it has. A: Δ=b²−4ac=(−6)²−4(4)=20, which is positive, so there are two real roots.
240. Q: For x² −8x + 12 = 0, find the sum and product of the roots without solving. A: Sum = −b/a = 8 and product = c/a = 12.
241. Q: Complete the square for x² + 8x. What number must be added, and what square do you get? A: Half of 8 is 4; add 4²=16 to get (x+4)².
242. Q: A number is tripled and then increased by 5 to give 35. Find the number. A: 3x+5=35, so 3x=30 and x=10.
243. Q: A father is 4 times as old as his son and their ages add to 60. How old is the son? A: If the son is x, x+4x=60, so 5x=60 and x=12 years.
244. Q: A rectangle's length is 4 cm more than its width and its perimeter is 32 cm. Find both sides. A: 2(w+w+4)=32 gives w=6 cm, so length=10 cm.
245. Q: A bus travels 150 km in 3 hours at constant speed. Find its speed. A: Speed = distance/time = 150/3 = 50 km/h.
246. Q: If x=3 is a root of x² + ax − 9 = 0, find a. A: Substitute x=3: 9+3a−9=0, so 3a=0 and a=0.
247. Q: Solve √(x+7) = 4 and check the answer in the original equation. A: Square both sides: x+7=16, x=9; check √(16)=4.
248. Q: Solve 2x² − 8x = 0. Why must you not divide both sides by x? A: Factor: 2x(x−4)=0, so x=0 or x=4; dividing by x would lose the root x=0.
249. Q: Solve x² = 25. Give both answers and explain why there are two. A: x=5 or x=−5, because both 5² and (−5)² equal 25.
250. Q: Two numbers add to 12 and their difference is 4. Find them with a system. A: Add the equations: 2×larger=16, larger=8, smaller=12−8=4.
251. Q: Ibrahim buys 5 identical pens and pays 320 birr including 20 birr transport. Find the price of one. A: 5p+20=320, so 5p=300 and p=60 birr.
252. Q: Solve 4x + 9 = 29, then check your answer. A: 4x=20, so x=5; check 4(5)+9=29.
253. Q: Solve (x − 4)/3 = 4. What do you multiply by first? A: Multiply both sides by 3: x−4=12, so x=16.
254. Q: Solve x+y=12 and x−y=2 by elimination. A: Add the equations: 2x=14, x=7; then y=12−7=5.
255. Q: Solve y=4x and x+y=30 by substitution. A: Substitute: x+4x=30, so 5x=30, x=6 and y=24.
256. Q: Solve x² − 11x + 28 = 0 by factoring. A: x²−11x+28=(x−4)(x−7)=0, so x=4 or x=7.

### Unit 4 - Solving Inequalities
257. Q: Solve −2x > 6. State the rule you used. A: Divide by −2 and flip the sign: x < −3.
258. Q: Solve 2x − 3 ≥ 5. A: 2x ≥ 8, so x ≥ 4.
259. Q: Solve the compound inequality −4 < 2x ≤ 10. A: Divide every part by 2: −2 < x ≤ 5.
260. Q: Write −1 ≤ x < 4 in interval notation and describe the circles on a number line. A: Interval [-1,4); filled circle at −1, open circle at 4.
261. Q: Solve |x − 1| = 5. A: x−1=5 or x−1=−5, so x=6 or x=−4.
262. Q: Solve |x + 2| < 4 as a compound inequality. A: −4 < x+2 < 4, so −6 < x < 2.
263. Q: Solve |x − 1| ≥ 3. Why is the answer two separate pieces? A: x−1≥3 or x−1≤−3, so x≥4 or x≤-2; distance at least 3 means outside the interval.
264. Q: Solve (x−1)(x−4) < 0 using the roots and a sign test. A: Roots 1 and 4; the product is negative between them, so 1<x<4.
265. Q: Solve x² > 9. A: Roots are ±3 and the parabola is positive outside them: x<−3 or x>3.
266. Q: Does the point (1,5) satisfy both y > x+2 and y < 2x+6? Test each one. A: 5>1+2 is true and 5<2(1)+6=8 is true, so yes, it is in the overlap.
267. Q: You have 325 birr and each notebook costs 45 birr. What is the greatest whole number you can buy? A: 45n≤325 gives n≤7.22, so at most 7 notebooks.
268. Q: Scores are 65 and 75. What third score gives an average of at least 75? A: (65+75+x)/3≥75 gives x≥85.
269. Q: A ride allows riders who are at least 18 years old. Write this with a symbol and say if age 18 is allowed. A: Age ≥ 18; yes, exactly 18 is allowed because 'at least' includes the limit.
270. Q: If a < b, compare −2a and −2b. Explain. A: Multiplying by the negative number −2 reverses the order, so −2a > −2b.
271. Q: When graphing 2x + y < 10, is the boundary solid or dashed, and is (0,0) in the solution region? A: Strict < means a dashed boundary; 0<10 is true, so (0,0) is shaded.
272. Q: Solve x/2 + 1 ≤ 4. A: x/2≤3, so x≤6.
273. Q: Solve |x−2| ≤ 3 and give the interval. A: −3≤x−2≤3, so −1≤x≤5, interval [-1,5].
274. Q: Give the smallest and largest integers satisfying −3 < x ≤ 6. A: Integers start just above −3 and end at 6: smallest −2, largest 6.
275. Q: Solve −3x > 12. State the rule you used. A: Divide by −3 and flip the sign: x < −4.
276. Q: Solve 3x − 4 ≥ 11. A: 3x ≥ 15, so x ≥ 5.
277. Q: Solve the compound inequality −6 < 2x ≤ 12. A: Divide every part by 2: −3 < x ≤ 6.
278. Q: Write −2 ≤ x < 5 in interval notation and describe the circles on a number line. A: Interval [-2,5); filled circle at −2, open circle at 5.
279. Q: Solve |x − 2| = 6. A: x−2=6 or x−2=−6, so x=8 or x=−4.
280. Q: Solve |x − 2| ≥ 4. Why is the answer two separate pieces? A: x−2≥4 or x−2≤−4, so x≥6 or x≤-2; distance at least 4 means outside the interval.
281. Q: Solve (x−2)(x−5) < 0 using the roots and a sign test. A: Roots 2 and 5; the product is negative between them, so 2<x<5.
282. Q: Solve x² > 16. A: Roots are ±4 and the parabola is positive outside them: x<−4 or x>4.
283. Q: Does the point (2,6) satisfy both y > x+2 and y < 2x+7? Test each one. A: 6>2+2 is true and 6<2(2)+7=11 is true, so yes, it is in the overlap.
284. Q: You have 430 birr and each notebook costs 60 birr. What is the greatest whole number you can buy? A: 60n≤430 gives n≤7.17, so at most 7 notebooks.
285. Q: Scores are 70 and 80. What third score gives an average of at least 80? A: (70+80+x)/3≥80 gives x≥90.
286. Q: A ride allows riders who are at least 20 years old. Write this with a symbol and say if age 20 is allowed. A: Age ≥ 20; yes, exactly 20 is allowed because 'at least' includes the limit.
287. Q: If a < b, compare −3a and −3b. Explain. A: Multiplying by the negative number −3 reverses the order, so −3a > −3b.
288. Q: When graphing 3x + y < 13, is the boundary solid or dashed, and is (0,0) in the solution region? A: Strict < means a dashed boundary; 0<13 is true, so (0,0) is shaded.
289. Q: Solve x/3 + 1 ≤ 5. A: x/3≤4, so x≤12.
290. Q: Solve |x−3| ≤ 4 and give the interval. A: −4≤x−3≤4, so −1≤x≤7, interval [-1,7].
291. Q: Give the smallest and largest integers satisfying −4 < x ≤ 7. A: Integers start just above −4 and end at 7: smallest −3, largest 7.
292. Q: Solve −4x > 20. State the rule you used. A: Divide by −4 and flip the sign: x < −5.
293. Q: Solve 4x − 5 ≥ 19. A: 4x ≥ 24, so x ≥ 6.
294. Q: Solve the compound inequality −8 < 2x ≤ 14. A: Divide every part by 2: −4 < x ≤ 7.
295. Q: Write −3 ≤ x < 6 in interval notation and describe the circles on a number line. A: Interval [-3,6); filled circle at −3, open circle at 6.
296. Q: Solve |x − 3| = 7. A: x−3=7 or x−3=−7, so x=10 or x=−4.

### Unit 5 - Introduction to Trigonometry
297. Q: Right triangle legs are 6 cm and 8 cm. Find the hypotenuse. A: c=√(6²+8²)=√(100)=10 cm.
298. Q: Hypotenuse 10 m and one leg 6 m. Find the other leg. A: Leg=√(10²−6²)=√(64)=8 m.
299. Q: For acute angle θ, opposite=6, hypotenuse=10. Find sinθ and cosθ. A: sinθ=6/10=3/5; adjacent=8, so cosθ=8/10=4/5.
300. Q: Opposite=8 and adjacent=6 for angle θ. Find tanθ in lowest terms. A: tanθ=opposite/adjacent=8/6=4/3.
301. Q: Evaluate sin30° + cos60° exactly. A: Use special angles: 1/2+1/2=1.
302. Q: A tree's shadow is 10 m and the sun's elevation is 45°. How tall is the tree? A: tan45°=height/10=1, so height=10 m.
303. Q: A ladder 8 m long leans at 30° to the ground. How high is its top? A: Height=8×sin30°=8×1/2=4 m.
304. Q: From 6 m away, the angle of elevation to a roof is 60°. Find the roof height above eye level. A: Height=6×tan60°=6√3 m (about 10.4 m).
305. Q: If cosθ=3/5 for acute θ, find secθ and sinθ. A: secθ=1/cosθ=5/3; sinθ=√(1−9/25)=4/5.
306. Q: Simplify sin25° in terms of cosine using complementary angles. A: sin25°=cos(90°−25°) = cos65°.
307. Q: In a 30°-60°-90° triangle the hypotenuse is 10. Find both legs. A: Short leg=10/2=5; long leg=short×√3=5√3.
308. Q: An isosceles right triangle has legs 5 cm. Find its hypotenuse exactly. A: c=√(5²+5²)=5√2 cm.
309. Q: An acute angle θ has tanθ=1/√3. Find θ and state the special-angle fact. A: tan30°=1/√3, so θ=30°.
310. Q: Points are 6 units apart horizontally and 8 units vertically. Find the straight-line distance. A: Distance=√(6²+8²)=10 units by Pythagoras.
311. Q: A kite string 10 m makes 60° with the ground. How high is the kite, ignoring the hand height? A: Height=10×sin60°=10×√3/2=5√3 m.
312. Q: If sinθ=4/5, find cosθ and tanθ for acute θ. A: Use the 3-4-5 triangle: cosθ=3/5 and tanθ=4/3.
313. Q: From a cliff, a boat 12 m from the base is seen at 30° depression. Find the cliff height. A: tan30°=height/12, so height=12/√3=4√3 m.
314. Q: Which side is adjacent to angle θ if the hypotenuse is 10 and sinθ=3/5? Find its length. A: Opposite=6; adjacent=√(10²−6²)=8.
315. Q: Right triangle legs are 15 cm and 36 cm. Find the hypotenuse. A: c=√(15²+36²)=√(1521)=39 cm.
316. Q: Hypotenuse 39 m and one leg 15 m. Find the other leg. A: Leg=√(39²−15²)=√(1296)=36 m.
317. Q: For acute angle θ, opposite=15, hypotenuse=39. Find sinθ and cosθ. A: sinθ=15/39=5/13; adjacent=36, so cosθ=36/39=12/13.
318. Q: Opposite=36 and adjacent=15 for angle θ. Find tanθ in lowest terms. A: tanθ=opposite/adjacent=36/15=12/5.
319. Q: Evaluate tan45° + sin30° exactly. A: Use special angles: 1+1/2=3/2.
320. Q: A tree's shadow is 15 m and the sun's elevation is 45°. How tall is the tree? A: tan45°=height/15=1, so height=15 m.
321. Q: A ladder 10 m long leans at 30° to the ground. How high is its top? A: Height=10×sin30°=10×1/2=5 m.
322. Q: From 9 m away, the angle of elevation to a roof is 60°. Find the roof height above eye level. A: Height=9×tan60°=9√3 m (about 15.6 m).
323. Q: If cosθ=5/13 for acute θ, find secθ and sinθ. A: secθ=1/cosθ=13/5; sinθ=√(1−25/169)=12/13.
324. Q: Simplify sin35° in terms of cosine using complementary angles. A: sin35°=cos(90°−35°) = cos55°.
325. Q: In a 30°-60°-90° triangle the hypotenuse is 14. Find both legs. A: Short leg=14/2=7; long leg=short×√3=7√3.
326. Q: An isosceles right triangle has legs 7 cm. Find its hypotenuse exactly. A: c=√(7²+7²)=7√2 cm.
327. Q: An acute angle θ has tanθ=1. Find θ and state the special-angle fact. A: tan45°=1, so θ=45°.
328. Q: Points are 15 units apart horizontally and 36 units vertically. Find the straight-line distance. A: Distance=√(15²+36²)=39 units by Pythagoras.
329. Q: A kite string 12 m makes 60° with the ground. How high is the kite, ignoring the hand height? A: Height=12×sin60°=12×√3/2=6√3 m.
330. Q: If sinθ=12/13, find cosθ and tanθ for acute θ. A: Use the 5-12-13 triangle: cosθ=5/13 and tanθ=12/5.
331. Q: From a cliff, a boat 16 m from the base is seen at 30° depression. Find the cliff height. A: tan30°=height/16, so height=16/√3=16/3√3 m.
332. Q: Which side is adjacent to angle θ if the hypotenuse is 39 and sinθ=5/13? Find its length. A: Opposite=15; adjacent=√(39²−15²)=36.
333. Q: Right triangle legs are 32 cm and 60 cm. Find the hypotenuse. A: c=√(32²+60²)=√(4624)=68 cm.
334. Q: Hypotenuse 68 m and one leg 32 m. Find the other leg. A: Leg=√(68²−32²)=√(3600)=60 m.
335. Q: For acute angle θ, opposite=32, hypotenuse=68. Find sinθ and cosθ. A: sinθ=32/68=8/17; adjacent=60, so cosθ=60/68=15/17.
336. Q: Opposite=60 and adjacent=32 for angle θ. Find tanθ in lowest terms. A: tanθ=opposite/adjacent=60/32=15/8.
337. Q: Evaluate cos30° × tan60° exactly. A: Use special angles: (√3/2)(√3)=3/2.

### Unit 6 - Regular Polygons
338. Q: Find the sum of interior angles of a 8-sided convex polygon. A: (n−2)×180°=(8−2)×180°=1080°.
339. Q: Each interior angle of a regular 5-gon: calculate it two ways if you can. A: Sum=(5−2)×180°=540°, divide by 5: 108° (also 180°−360°/5).
340. Q: Each exterior angle of a regular 9-gon? A: Exterior angles sum to 360°, so each is 360°/9=40°.
341. Q: A regular polygon has exterior angle 36°. How many sides has it? A: n=360/36=10 sides.
342. Q: Each interior angle of a regular polygon is 135°. Find the number of sides. A: Exterior=180−135=45°, so n=360/45=8.
343. Q: Interior angles of a convex polygon sum to 900°. How many sides? A: (n−2)×180=900 gives n−2=5, so n=7.
344. Q: How many diagonals in total does a 6-gon have? A: n(n−3)/2=6×3/2=9.
345. Q: How many diagonals can be drawn from one vertex of a 8-gon? Why not to every vertex? A: 8−3=5; you cannot draw to itself or its two neighbours.
346. Q: How many lines of symmetry and what order of rotational symmetry has a regular 7-gon? A: Both equal the number of sides: 7 lines and order 7.
347. Q: Regular 5-gon with side 4 cm. Find its perimeter. A: P=n×side=5×4=20 cm.
348. Q: A regular polygon has apothem 3 cm and perimeter 30 cm. Find its area. A: Area=½×apothem×perimeter=½×3×30=45 cm².
349. Q: Exterior angles of a pentagon are 70°, 80°, 90°, 60° and x. Find x. A: Exterior sum is 360°, so x=360−300=60°.
350. Q: How many squares meet exactly around a point in a tessellation? Use the interior angle 90°. A: 360/90=4, so 4 meet with no gap.
351. Q: A regular 6-gon has perimeter 18 cm. Find each side. A: Side=perimeter/n=18/6=3 cm.
352. Q: Through what smallest angle must a regular 8-gon rotate to map onto itself? A: 360°/8=45°.
353. Q: A polygon has one interior angle of 190°. Is it convex? Explain in one sentence. A: No. Convex needs every interior angle below 180°, and 190° is above 180°, so it has a dent.
354. Q: A 5-gon is split from one vertex into triangles. How many triangles, and what angle sum follows? A: 5−2=3 triangles, so the sum is 3×180°=540°.
355. Q: Find the sum of interior angles of a 9-sided convex polygon. A: (n−2)×180°=(9−2)×180°=1260°.
356. Q: Each interior angle of a regular 6-gon: calculate it two ways if you can. A: Sum=(6−2)×180°=720°, divide by 6: 120° (also 180°−360°/6).
357. Q: Each exterior angle of a regular 10-gon? A: Exterior angles sum to 360°, so each is 360°/10=36°.
358. Q: A regular polygon has exterior angle 40°. How many sides has it? A: n=360/40=9 sides.
359. Q: Each interior angle of a regular polygon is 144°. Find the number of sides. A: Exterior=180−144=36°, so n=360/36=10.
360. Q: Interior angles of a convex polygon sum to 1080°. How many sides? A: (n−2)×180=1080 gives n−2=6, so n=8.
361. Q: How many diagonals in total does a 7-gon have? A: n(n−3)/2=7×4/2=14.
362. Q: How many diagonals can be drawn from one vertex of a 9-gon? Why not to every vertex? A: 9−3=6; you cannot draw to itself or its two neighbours.
363. Q: How many lines of symmetry and what order of rotational symmetry has a regular 9-gon? A: Both equal the number of sides: 9 lines and order 9.
364. Q: Regular 6-gon with side 6 cm. Find its perimeter. A: P=n×side=6×6=36 cm.
365. Q: A regular polygon has apothem 4 cm and perimeter 40 cm. Find its area. A: Area=½×apothem×perimeter=½×4×40=80 cm².
366. Q: Exterior angles of a pentagon are 80°, 85°, 90°, 70° and x. Find x. A: Exterior sum is 360°, so x=360−325=35°.
367. Q: How many regular hexagons meet exactly around a point in a tessellation? Use the interior angle 120°. A: 360/120=3, so 3 meet with no gap.
368. Q: At one vertex of a polygon the interior angle is 120°. Find the exterior angle there. A: They lie on a straight line: 180−120=60°.
369. Q: A regular 8-gon has perimeter 32 cm. Find each side. A: Side=perimeter/n=32/8=4 cm.
370. Q: Through what smallest angle must a regular 9-gon rotate to map onto itself? A: 360°/9=40°.
371. Q: A polygon has one interior angle of 200°. Is it convex? Explain in one sentence. A: No. Convex needs every interior angle below 180°, and 200° is above 180°, so it has a dent.
372. Q: A 6-gon is split from one vertex into triangles. How many triangles, and what angle sum follows? A: 6−2=4 triangles, so the sum is 4×180°=720°.
373. Q: Find the sum of interior angles of a 10-sided convex polygon. A: (n−2)×180°=(10−2)×180°=1440°.
374. Q: Each interior angle of a regular 8-gon: calculate it two ways if you can. A: Sum=(8−2)×180°=1080°, divide by 8: 135° (also 180°−360°/8).
375. Q: Each exterior angle of a regular 12-gon? A: Exterior angles sum to 360°, so each is 360°/12=30°.
376. Q: A regular polygon has exterior angle 45°. How many sides has it? A: n=360/45=8 sides.

### Unit 7 - Congruency and Similarity
377. Q: A side grows from 4 cm to 8 cm in an enlargement. Find the scale factor. A: k=image/original=8/4=2.
378. Q: Similar triangles have scale factor 2 (small to big). A small side is 3 cm; find the matching big side. A: Multiply by k: 3×2=6 cm.
379. Q: Side ratio small:big is 1:2 and the small perimeter is 18 cm. Find the big perimeter. A: Perimeter ratio equals side ratio, so big perimeter=18×2=36 cm.
380. Q: A shape of area 5 cm² is enlarged with scale factor 2. Find the new area. A: Area multiplies by k²=4: 5×4=20 cm².
381. Q: Similar figures have area ratio 9:25. Find the side ratio. A: Take square roots: side ratio=3:5.
382. Q: A 2 m pole casts a 3 m shadow. A building casts a 15 m shadow at the same time. Find its height. A: Height/15=2/3, so height=10 m.
383. Q: On a map of scale 1:1000, two towns are 3 cm apart. Find the real distance. A: 3×1000 cm=3000 cm=30 m.
384. Q: In △ABC, D on AB and E on AC with DE∥BC, AD=2, DB=4, AE=3. Find EC. A: Parallel line cuts proportionally: 2/4=3/EC, so EC=6.
385. Q: △ABC∼△DEF and angle A=35°. What is angle D, and why? A: Angle D=35° because corresponding angles of similar triangles are equal.
386. Q: Two triangles have two sides and the included angle are equal. Which congruence test is this? A: This is the SAS test, so the triangles are congruent.
387. Q: A photo 12 cm wide is reduced with scale factor 1/4. Find the new width. A: 12×1/4=3 cm; k<1 means a reduction.
388. Q: Big similar figure has area 36 cm² and scale factor big:small is 3:1. Find the small area. A: Divide by k²=9: 36/9=4 cm².
389. Q: Corresponding sides are 6 cm and 12 cm. If the small perimeter is 18 cm, find the big perimeter. A: k=12/6=2, so big perimeter=18×2=36 cm.
390. Q: △PQR∼△XYZ with P↔X, Q↔Y, R↔Z. Side PQ=4 and XY=12. Find k and the side matching QR=5. A: k=12/4=3, so YZ=3×5=15.
391. Q: A model building is scale 1:50. The model is 6 cm tall; find the real height. A: 6×50 cm=300 cm=3.0 m.
392. Q: Two angles of a triangle are 40° and 60°. A similar triangle has those same two angles; find its third angle. A: 180−40−60=80°; similar triangles keep all angles.
393. Q: Simplify the side ratio 6:15 and give the area ratio. A: Divide by 3: side ratio 2:5; square it for areas: 4:25.
394. Q: Are two rectangles 2×4 and 3×6 similar? Check both side ratios. A: Ratios are 2/3 and 2/3; they are not equal, so the rectangles are not similar.
395. Q: A side grows from 6 cm to 18 cm in an enlargement. Find the scale factor. A: k=image/original=18/6=3.
396. Q: Similar triangles have scale factor 3 (small to big). A small side is 4 cm; find the matching big side. A: Multiply by k: 4×3=12 cm.
397. Q: Side ratio small:big is 1:3 and the small perimeter is 24 cm. Find the big perimeter. A: Perimeter ratio equals side ratio, so big perimeter=24×3=72 cm.
398. Q: A shape of area 8 cm² is enlarged with scale factor 3. Find the new area. A: Area multiplies by k²=9: 8×9=72 cm².
399. Q: Similar figures have area ratio 16:36. Find the side ratio. A: Take square roots: side ratio=4:6.
400. Q: A 3 m pole casts a 4 m shadow. A building casts a 20 m shadow at the same time. Find its height. A: Height/20=3/4, so height=15 m.
401. Q: On a map of scale 1:2000, two towns are 4 cm apart. Find the real distance. A: 4×2000 cm=8000 cm=80 m.
402. Q: In △ABC, D on AB and E on AC with DE∥BC, AD=3, DB=6, AE=4. Find EC. A: Parallel line cuts proportionally: 3/6=4/EC, so EC=8.
403. Q: △ABC∼△DEF and angle A=45°. What is angle D, and why? A: Angle D=45° because corresponding angles of similar triangles are equal.
404. Q: Two triangles have all three sides are equal. Which congruence test is this? A: This is the SSS test, so the triangles are congruent.
405. Q: A photo 16 cm wide is reduced with scale factor 1/4. Find the new width. A: 16×1/4=4 cm; k<1 means a reduction.
406. Q: Big similar figure has area 96 cm² and scale factor big:small is 4:1. Find the small area. A: Divide by k²=16: 96/16=6 cm².
407. Q: Corresponding sides are 8 cm and 24 cm. If the small perimeter is 24 cm, find the big perimeter. A: k=24/8=3, so big perimeter=24×3=72 cm.
408. Q: △PQR∼△XYZ with P↔X, Q↔Y, R↔Z. Side PQ=5 and XY=15. Find k and the side matching QR=6. A: k=15/5=3, so YZ=3×6=18.
409. Q: A model building is scale 1:100. The model is 9 cm tall; find the real height. A: 9×100 cm=900 cm=9.0 m.
410. Q: Two angles of a triangle are 50° and 65°. A similar triangle has those same two angles; find its third angle. A: 180−50−65=65°; similar triangles keep all angles.
411. Q: Simplify the side ratio 9:18 and give the area ratio. A: Divide by 3: side ratio 3:6; square it for areas: 9:36.
412. Q: Are two rectangles 3×6 and 4×8 similar? Check both side ratios. A: Ratios are 3/4 and 3/4; they are not equal, so the rectangles are not similar.
413. Q: A side grows from 8 cm to 32 cm in an enlargement. Find the scale factor. A: k=image/original=32/8=4.
414. Q: Similar triangles have scale factor 4 (small to big). A small side is 5 cm; find the matching big side. A: Multiply by k: 5×4=20 cm.
415. Q: Side ratio small:big is 1:4 and the small perimeter is 30 cm. Find the big perimeter. A: Perimeter ratio equals side ratio, so big perimeter=30×4=120 cm.
416. Q: A shape of area 11 cm² is enlarged with scale factor 4. Find the new area. A: Area multiplies by k²=16: 11×16=176 cm².

### Unit 8 - Vectors in Two Dimensions
417. Q: Find the magnitude of ⟨3,4⟩. A: |a|=√(3²+4²)=√25=5.
418. Q: Add ⟨2,5⟩ and ⟨−1,3⟩ component by component. A: ⟨1,8⟩.
419. Q: Subtract: ⟨7,2⟩ − ⟨3,5⟩. A: ⟨7−3, 2−5⟩=⟨4,−3⟩.
420. Q: Find −2⟨3,−1⟩ and describe the direction change. A: ⟨−6,2⟩; the negative scalar reverses direction and stretches by 2.
421. Q: Find the dot product ⟨3,2⟩·⟨4,−1⟩. A: 3×4 + 2×(−1) = 10.
422. Q: Find m so that ⟨2,m⟩ is perpendicular to ⟨2,−2⟩. A: Dot product zero: 2×2 + m×(−2)=0, so m=2.
423. Q: A(1,2) and B(4,6). Find vector AB⃗. A: B−A=⟨3,4⟩.
424. Q: Find the midpoint of (0,4) and (6,8). A: Average coordinates: ((0+6)/2, (4+8)/2)=(3,6).
425. Q: Forces ⟨5,−2⟩ and ⟨−3,4⟩ act together. What third force balances them to zero? A: Sum of the two is ⟨2,2⟩, so the balancing force is its opposite ⟨−2,−2⟩.
426. Q: Is ⟨4,6⟩ parallel to ⟨2,3⟩? Give the scalar multiple. A: Yes: ⟨4,6⟩=2⟨2,3⟩, a scalar multiple.
427. Q: A boat heads east at 3 km/h while the current pushes north at 4 km/h. Find the resultant speed. A: Perpendicular components: √(3²+4²)=5 km/h.
428. Q: Write the position vector of point P(−3,4) and its magnitude. A: OP⃗=⟨−3,4⟩; magnitude=√(9+16)=√25.
429. Q: A displacement ⟨−2,5⟩ means move how far in each direction? A: 2 units in the negative x-direction (left) and 5 units in the positive y-direction (up).
430. Q: Find the distance between (1,2) and (4,6). A: Difference is ⟨3,4⟩, so distance=√(3²+4²)=5.
431. Q: Position vectors are a=⟨2,1⟩ and b=⟨5,5⟩. Find the vector from A to B. A: b−a=⟨3,4⟩.
432. Q: If a=⟨4,−2⟩, find a + (−a) and explain the result. A: ⟨0,0⟩, the zero vector; opposite vectors cancel.
433. Q: A vector has components ⟨−2,−3⟩. In which quadrant does it point, and why? A: Both components are negative, so it points left and down: the third quadrant direction.
434. Q: Find the magnitude of ⟨6,8⟩. A: |a|=√(6²+8²)=√100=10.
435. Q: Add ⟨3,4⟩ and ⟨−2,5⟩ component by component. A: ⟨1,9⟩.
436. Q: Subtract: ⟨8,3⟩ − ⟨4,6⟩. A: ⟨7−3, 2−5⟩=⟨4,−3⟩.
437. Q: Find −3⟨4,−2⟩ and describe the direction change. A: ⟨−12,6⟩; the negative scalar reverses direction and stretches by 3.
438. Q: Find the dot product ⟨4,2⟩·⟨4,−2⟩. A: 4×4 + 2×(−2) = 12.
439. Q: Find m so that ⟨3,m⟩ is perpendicular to ⟨2,−3⟩. A: Dot product zero: 3×2 + m×(−3)=0, so m=2.
440. Q: Find the unit vector in the direction of ⟨6,8⟩. A: Magnitude is 10, so divide: ⟨3/5,4/5⟩.
441. Q: A(2,3) and B(5,7). Find vector AB⃗. A: B−A=⟨3,4⟩.
442. Q: Find the midpoint of (2,6) and (8,10). A: Average coordinates: ((2+8)/2, (6+10)/2)=(5,8).
443. Q: Forces ⟨6,−2⟩ and ⟨−3,5⟩ act together. What third force balances them to zero? A: Sum of the two is ⟨3,3⟩, so the balancing force is its opposite ⟨−3,−3⟩.
444. Q: Is ⟨6,9⟩ parallel to ⟨2,3⟩? Give the scalar multiple. A: Yes: ⟨6,9⟩=3⟨2,3⟩, a scalar multiple.
445. Q: A boat heads east at 6 km/h while the current pushes north at 8 km/h. Find the resultant speed. A: Perpendicular components: √(6²+8²)=10 km/h.
446. Q: Write the position vector of point P(−4,6) and its magnitude. A: OP⃗=⟨−4,6⟩; magnitude=√(16+36)=√52.
447. Q: A displacement ⟨−3,6⟩ means move how far in each direction? A: 3 units in the negative x-direction (left) and 6 units in the positive y-direction (up).
448. Q: Find the distance between (1,2) and (6,14). A: Difference is ⟨5,12⟩, so distance=√(5²+12²)=13.
449. Q: Position vectors are a=⟨3,1⟩ and b=⟨6,6⟩. Find the vector from A to B. A: b−a=⟨3,5⟩.
450. Q: If a=⟨5,−3⟩, find a + (−a) and explain the result. A: ⟨0,0⟩, the zero vector; opposite vectors cancel.
451. Q: A vector has components ⟨−3,−4⟩. In which quadrant does it point, and why? A: Both components are negative, so it points left and down: the third quadrant direction.
452. Q: Find the magnitude of ⟨5,12⟩. A: |a|=√(5²+12²)=√169=13.
453. Q: Add ⟨4,3⟩ and ⟨−3,7⟩ component by component. A: ⟨1,10⟩.
454. Q: Subtract: ⟨9,4⟩ − ⟨5,7⟩. A: ⟨7−3, 2−5⟩=⟨4,−3⟩.
455. Q: Find −4⟨5,−3⟩ and describe the direction change. A: ⟨−20,12⟩; the negative scalar reverses direction and stretches by 4.

### Unit 9 - Statistics and Probability
456. Q: Find the mean of 4, 6, 8, 10. A: Sum=28, count=4, mean=28/4=7.
457. Q: Find the median of 9, 2, 5, 12, 7. First put them in order. A: Ordered: 2, 5, 7, 9, 12; the middle value is 7.
458. Q: Find the median of 3, 5, 9, 11 (even count). A: Average the two middle values: (5+9)/2=7.
459. Q: Find the mode and range of 4, 6, 4, 9, 4, 6. A: 4 appears 3 times, so mode=4; range=9−4=5.
460. Q: Value 10 occurs 2 times and 20 occurs 3 times. Find the mean. A: Mean=(2×10+3×20)/5=16.
461. Q: In a pie chart, 30 of 120 students chose Biology. Find the sector angle. A: Angle=30/120×360°=90°.
462. Q: Find the class mark of the class 10–19. A: Class mark=(10+19)/2=14.5.
463. Q: Class frequencies are 5, 8, 6 in order. Give the cumulative frequencies. A: Running totals: 5, 13, 19.
464. Q: A bag has 3 red and 7 blue balls. Find P(red) and P(not red). A: P(red)=3/10=3/10; P(not red)=1−3/10=7/10.
465. Q: A fair die is rolled. Find P(number at least 2). A: Favourable outcomes 2 to 6 are 5 of 6, so P=5/6.
466. Q: If P(rain)=0.2, find P(no rain). A: P(no rain)=1−0.2=0.8.
467. Q: P(A)=0.4, P(B)=0.3, P(A∩B)=0.1. Find P(A∪B). A: P(A∪B)=0.4+0.3−0.1=0.6.
468. Q: Two fair coins are tossed (practice round 1). Find P(both tails) and P(at least one head). A: P(both tails)=1/2×1/2=1/4; P(at least one head)=1−1/4=3/4.
469. Q: Four numbers have mean 9. Three are 6, 8, 10. Find the fourth. A: Total needed=4×9=36; fourth=36−24=12.
470. Q: A class of 25 students has mean mark 55. Find the total of all marks. A: Total=mean×count=55×25=1375.
471. Q: One card is drawn from a standard 52-card deck. Find P(hearts) and P(not an ace). A: P(hearts)=13/52=1/4; P(not ace)=48/52=12/13.
472. Q: Grouped marks use class marks 40 (freq 2) and 50 (freq 3). Estimate the mean. A: Mean=(2×40+3×50)/5=46.
473. Q: Data 5, 7, 7, 9, 20 has one very large value. Which average is least affected, mean or median? Give both. A: Median=7 resists the outlier; mean=48/5=9.6 is pulled up, so median is least affected.
474. Q: Find the mean of 6, 8, 10, 12. A: Sum=36, count=4, mean=36/4=9.
475. Q: Find the median of 12, 3, 7, 15, 9. First put them in order. A: Ordered: 3, 7, 9, 12, 15; the middle value is 9.
476. Q: Find the median of 5, 7, 11, 13 (even count). A: Average the two middle values: (7+11)/2=9.
477. Q: Find the mode and range of 7, 9, 7, 12, 7, 9. A: 7 appears 3 times, so mode=7; range=12−7=5.
478. Q: Value 15 occurs 2 times and 25 occurs 3 times. Find the mean. A: Mean=(2×15+3×25)/5=21.
479. Q: In a pie chart, 45 of 120 students chose Chemistry. Find the sector angle. A: Angle=45/120×360°=135°.
480. Q: Find the class mark of the class 20–29. A: Class mark=(20+29)/2=24.5.
481. Q: Class frequencies are 6, 10, 7 in order. Give the cumulative frequencies. A: Running totals: 6, 16, 23.
482. Q: A bag has 4 red and 6 blue balls. Find P(red) and P(not red). A: P(red)=4/10=2/5; P(not red)=1−2/5=3/5.
483. Q: A fair die is rolled. Find P(number at least 3). A: Favourable outcomes 3 to 6 are 4 of 6, so P=2/3.
484. Q: If P(rain)=0.35, find P(no rain). A: P(no rain)=1−0.35=0.65.
485. Q: P(A)=0.5, P(B)=0.3, P(A∩B)=0.1. Find P(A∪B). A: P(A∪B)=0.5+0.3−0.1=0.7.
486. Q: Two fair coins are tossed (practice round 2). Find P(both tails) and P(at least one head). A: P(both tails)=1/2×1/2=1/4; P(at least one head)=1−1/4=3/4.
487. Q: Four numbers have mean 11. Three are 8, 10, 12. Find the fourth. A: Total needed=4×11=44; fourth=44−30=14.
488. Q: A class of 30 students has mean mark 60. Find the total of all marks. A: Total=mean×count=60×30=1800.
489. Q: One card is drawn from a standard 52-card deck. Find P(spades) and P(not an ace). A: P(spades)=13/52=1/4; P(not ace)=48/52=12/13.
490. Q: Grouped marks use class marks 50 (freq 2) and 60 (freq 3). Estimate the mean. A: Mean=(2×50+3×60)/5=56.
491. Q: Data 6, 8, 8, 10, 25 has one very large value. Which average is least affected, mean or median? Give both. A: Median=8 resists the outlier; mean=57/5=11.4 is pulled up, so median is least affected.
492. Q: Find the mean of 8, 10, 12, 14. A: Sum=44, count=4, mean=44/4=11.
493. Q: Find the median of 15, 4, 9, 18, 11. First put them in order. A: Ordered: 4, 9, 11, 15, 18; the middle value is 11.
494. Q: Find the median of 7, 9, 13, 15 (even count). A: Average the two middle values: (9+13)/2=11.

### Unit 5 - Introduction to Trigonometry - Official Topics Added
495. Q: What is angle of elevation? A: The angle inside a triangle at its top vertex.
496. Q: Give an example or application of angle of elevation. A: Looking up at the top of a school building gives an angle of elevation.
497. Q: What is angle of depression? A: The angle inside a triangle at its top vertex.
498. Q: Give an example or application of angle of depression. A: From a hill, looking down at a river gives an angle of depression.
499. Q: What is trigonometric applications? A: The angle inside a triangle at its top vertex.
500. Q: Give an example or application of trigonometric applications. A: tan of the elevation angle equals height divided by distance.

## Additional MCQs

Choose one answer. The explanation after each answer shows the key step.

### Unit 1 - Further on Sets
136. A={3,5,8}, B={8,10}. A∩B equals: A) ∅ B) {3,5} C) {3,5,8,10} D) {8}. **Answer: D** — Intersection keeps only the shared element.
137. A set has 5 elements. How many proper subsets does it have? A) 32 B) 31 C) 25 D) 10. **Answer: B** — 2^5−1=31; remove the whole set itself.
138. U={1,2,3,4,5,6,7,8,9}, A={3,6}. A′ equals: A) {1,2,4,5,7,8,9} B) {4,5} C) {3,6} D) {1,2,3,4,5,6,7,8,9}. **Answer: A** — Complement is everything in U outside A.
139. 24 students study Biology, 18 study History, 7 study both. How many study at least one? A) 28 B) 49 C) 35 D) 42. **Answer: C** — 24+18−7=35; subtract the overlap.
140. Of 45 students, 25 like tea, 20 like coffee, 9 like both. How many like neither? A) 7 B) 14 C) 9 D) 18. **Answer: C** — At least one=36, so neither=45−36=9.
141. n(A)=2 and n(B)=4. n(A×B) is: A) 16 B) 14 C) 6 D) 8. **Answer: D** — Multiply sizes: 2×4=8.
142. A={3,5,8}, B={8,10}. AΔB (in exactly one set) equals: A) {3,5,10} B) {8} C) {3,5} D) {3,5,8,10}. **Answer: A** — Remove the common element from the union.
143. Which collection is a well-defined set for a school survey in Addis Ababa? A) Students with height over 160 cm B) Students with very nice handwriting C) Students who look quite tall indeed D) Students who seem really very clever. **Answer: A** — A measured height gives a clear yes-or-no test.
144. For A={3,5,8}, which statement is correct? A) 4∈A and {3}⊆A B) {3}⊆A and 3∈A C) {3}∈A and 3⊆A D) ∅∉A and 3∉A. **Answer: B** — A single element uses ∈; a set containing it uses ⊆.
145. {x | x is a multiple of 3 and x<18} equals: A) {3,6,9,12,15,18} B) {3,6,9,12,15} C) {4,7,10,13,16} D) {6,9,12,15}. **Answer: B** — Multiples of 3 below 18 stop at 15.
146. In a Venn diagram, 12 students are in only A and 6 are in both A and B. n(A) is: A) 18 B) 24 C) 21 D) 12. **Answer: A** — n(A)=only A + both = 12+6=18.
147. (A∪B)′ is equal to which expression, by De Morgan's law? A) A′∪B′ B) A′∩B C) A∩B′ D) A′∩B′. **Answer: D** — Complement of a union is intersection of complements.
148. How many subsets does a 4-element set have, counting the empty set and itself? A) 20 B) 8 C) 16 D) 15. **Answer: C** — 2^4=16, including ∅ and the whole set.
149. A={3,7}, B={4,8}. A and B are best described as: A) Equal and also disjoint B) Proper subset of each other C) Disjoint and equivalent D) Overlapping in one element. **Answer: C** — No common elements, but both have 2 elements.
150. 30 students play football and 10 of them also play basketball. How many play only football? A) 10 B) 20 C) 30 D) 25. **Answer: B** — Only football = 30−10=20.
151. Which set in list 1 is empty? A) {x | x²=2, x real} B) {0} C) {x | x²=−2, x real} D) {∅}. **Answer: C** — No real number squares to a negative value.
152. A has 2 elements, B has 3. A×B and B×A have sizes: A) Both 5 B) 6 and 5 C) Both 6 D) 5 and 6. **Answer: C** — Size multiplies either way; the pairs themselves differ.
153. A={4,6,9}, B={9,11}. A∪B equals: A) {6,9,11,12} B) {4,6,9,11} C) {4,9,11,13} D) {4,6,9,13}. **Answer: B** — Union collects every element from both sets once.
154. A={4,6,9}, B={9,11}. A∩B equals: A) {9} B) {4,6} C) ∅ D) {4,6,9,11}. **Answer: A** — Intersection keeps only the shared element.
155. A set has 6 elements. How many proper subsets does it have? A) 63 B) 64 C) 36 D) 12. **Answer: A** — 2^6−1=63; remove the whole set itself.
156. U={1,2,3,4,5,6,7,8,9,10}, A={4,7}. A′ equals: A) {5,6} B) {4,7} C) {1,2,3,5,6,8,9,10} D) {1,2,3,4,5,6,7,8,9,10}. **Answer: C** — Complement is everything in U outside A.
157. 28 students study Chemistry, 21 study Geography, 8 study both. How many study at least one? A) 33 B) 57 C) 41 D) 49. **Answer: C** — 28+21−8=41; subtract the overlap.
158. Of 50 students, 27 like tea, 22 like coffee, 10 like both. How many like neither? A) 11 B) 9 C) 21 D) 16. **Answer: A** — At least one=39, so neither=50−39=11.
159. n(A)=3 and n(B)=5. n(A×B) is: A) 15 B) 23 C) 25 D) 12. **Answer: A** — Multiply sizes: 3×5=15.
160. A={4,6,9}, B={9,11}. AΔB (in exactly one set) equals: A) {4,6} B) {9} C) {4,6,11} D) {4,6,9,11}. **Answer: C** — Remove the common element from the union.
161. Which collection is a well-defined set for a school survey in Hawassa? A) Students who look quite tall indeed B) Students who seem really very clever C) Students with height over 160 cm D) Students with very nice handwriting. **Answer: C** — A measured height gives a clear yes-or-no test.
162. For A={4,6,9}, which statement is correct? A) ∅∉A and 4∉A B) 5∈A and {4}⊆A C) {4}∈A and 4⊆A D) {4}⊆A and 4∈A. **Answer: D** — A single element uses ∈; a set containing it uses ⊆.
163. {x | x is a multiple of 4 and x<24} equals: A) {5,9,13,17,21} B) {4,8,12,16,20,24} C) {8,12,16,20} D) {4,8,12,16,20}. **Answer: D** — Multiples of 4 below 24 stop at 20.
164. In a Venn diagram, 14 students are in only A and 7 are in both A and B. n(A) is: A) 21 B) 14 C) 28 D) 24. **Answer: A** — n(A)=only A + both = 14+7=21.
165. (X∪Y)′ is equal to which expression, by De Morgan's law? A) X′∩Y B) X′∪Y′ C) X′∩Y′ D) X∩Y′. **Answer: C** — Complement of a union is intersection of complements.
166. How many subsets does a 5-element set have, counting the empty set and itself? A) 10 B) 36 C) 31 D) 32. **Answer: D** — 2^5=32, including ∅ and the whole set.
167. A={4,8}, B={5,9}. A and B are best described as: A) Equal and also disjoint B) Overlapping in one element C) Proper subset of each other D) Disjoint and equivalent. **Answer: D** — No common elements, but both have 2 elements.
168. 35 students play football and 12 of them also play basketball. How many play only football? A) 23 B) 28 C) 35 D) 11. **Answer: A** — Only football = 35−12=23.
169. Which set in list 2 is empty? A) {0} B) {∅} C) {x | x²=−3, x real} D) {x | x²=3, x real}. **Answer: C** — No real number squares to a negative value.
170. A has 3 elements, B has 4. A×B and B×A have sizes: A) 12 and 7 B) 7 and 12 C) Both 7 D) Both 12. **Answer: D** — Size multiplies either way; the pairs themselves differ.
171. A={5,7,10}, B={10,12}. A∪B equals: A) {5,7,10,12} B) {5,7,10,14} C) {7,10,12,13} D) {5,10,12,14}. **Answer: A** — Union collects every element from both sets once.
172. A={5,7,10}, B={10,12}. A∩B equals: A) {5,7,10,12} B) {10} C) {5,7} D) ∅. **Answer: B** — Intersection keeps only the shared element.
173. A set has 7 elements. How many proper subsets does it have? A) 49 B) 127 C) 14 D) 128. **Answer: B** — 2^7−1=127; remove the whole set itself.
174. U={1,2,3,4,5,6,7,8,9,10,11}, A={5,8}. A′ equals: A) {6,7} B) {1,2,3,4,5,6,7,8,9,10,11} C) {5,8} D) {1,2,3,4,6,7,9,10,11}. **Answer: D** — Complement is everything in U outside A.
175. 32 students study Physics, 24 study English, 9 study both. How many study at least one? A) 65 B) 38 C) 56 D) 47. **Answer: D** — 32+24−9=47; subtract the overlap.
176. Of 55 students, 29 like tea, 24 like coffee, 11 like both. How many like neither? A) 18 B) 13 C) 11 D) 24. **Answer: B** — At least one=42, so neither=55−42=13.
177. n(A)=4 and n(B)=6. n(A×B) is: A) 34 B) 24 C) 20 D) 36. **Answer: B** — Multiply sizes: 4×6=24.
178. A={5,7,10}, B={10,12}. AΔB (in exactly one set) equals: A) {5,7} B) {10} C) {5,7,10,12} D) {5,7,12}. **Answer: D** — Remove the common element from the union.
179. Which collection is a well-defined set for a school survey in Mekelle? A) Students who seem really very clever B) Students with very nice handwriting C) Students who look quite tall indeed D) Students with height over 160 cm. **Answer: D** — A measured height gives a clear yes-or-no test.
180. For A={5,7,10}, which statement is correct? A) {5}∈A and 5⊆A B) ∅∉A and 5∉A C) {5}⊆A and 5∈A D) 6∈A and {5}⊆A. **Answer: C** — A single element uses ∈; a set containing it uses ⊆.
181. {x | x is a multiple of 5 and x<30} equals: A) {5,10,15,20,25,30} B) {10,15,20,25} C) {6,11,16,21,26} D) {5,10,15,20,25}. **Answer: D** — Multiples of 5 below 30 stop at 25.
182. In a Venn diagram, 16 students are in only A and 8 are in both A and B. n(A) is: A) 24 B) 16 C) 27 D) 32. **Answer: A** — n(A)=only A + both = 16+8=24.
183. (P∪Q)′ is equal to which expression, by De Morgan's law? A) P′∩Q′ B) P′∪Q′ C) P∩Q′ D) P′∩Q. **Answer: A** — Complement of a union is intersection of complements.
184. How many subsets does a 6-element set have, counting the empty set and itself? A) 63 B) 64 C) 68 D) 12. **Answer: B** — 2^6=64, including ∅ and the whole set.
185. A={5,9}, B={6,10}. A and B are best described as: A) Disjoint and equivalent B) Equal and also disjoint C) Proper subset of each other D) Overlapping in one element. **Answer: A** — No common elements, but both have 2 elements.
186. 40 students play football and 14 of them also play basketball. How many play only football? A) 31 B) 26 C) 40 D) 12. **Answer: B** — Only football = 40−14=26.
187. Which set in list 3 is empty? A) {x | x²=−4, x real} B) {x | x²=4, x real} C) {0} D) {∅}. **Answer: A** — No real number squares to a negative value.
188. A has 4 elements, B has 5. A×B and B×A have sizes: A) Both 9 B) Both 20 C) 9 and 20 D) 20 and 9. **Answer: B** — Size multiplies either way; the pairs themselves differ.
189. A={6,8,11}, B={11,13}. A∪B equals: A) {6,8,11,13} B) {6,11,13,15} C) {6,8,11,15} D) {8,11,13,14}. **Answer: A** — Union collects every element from both sets once.
190. A={6,8,11}, B={11,13}. A∩B equals: A) {6,8,11,13} B) {11} C) ∅ D) {6,8}. **Answer: B** — Intersection keeps only the shared element.
191. A set has 8 elements. How many proper subsets does it have? A) 255 B) 16 C) 64 D) 256. **Answer: A** — 2^8−1=255; remove the whole set itself.
192. U={1,2,3,4,5,6,7,8,9,10,11,12}, A={6,9}. A′ equals: A) {7,8} B) {6,9} C) {1,2,3,4,5,7,8,10,11,12} D) {1,2,3,4,5,6,7,8,9,10,11,12}. **Answer: C** — Complement is everything in U outside A.
193. 36 students study History, 27 study Art, 10 study both. How many study at least one? A) 43 B) 73 C) 63 D) 53. **Answer: D** — 36+27−10=53; subtract the overlap.
194. Of 60 students, 31 like tea, 26 like coffee, 12 like both. How many like neither? A) 15 B) 13 C) 27 D) 20. **Answer: A** — At least one=45, so neither=60−45=15.
195. n(A)=5 and n(B)=7. n(A×B) is: A) 47 B) 30 C) 49 D) 35. **Answer: D** — Multiply sizes: 5×7=35.
196. A={6,8,11}, B={11,13}. AΔB (in exactly one set) equals: A) {6,8,13} B) {6,8} C) {6,8,11,13} D) {11}. **Answer: A** — Remove the common element from the union.
197. Which collection is a well-defined set for a school survey in Gondar? A) Students who look quite tall indeed B) Students who seem really very clever C) Students with height over 160 cm D) Students with very nice handwriting. **Answer: C** — A measured height gives a clear yes-or-no test.
198. For A={6,8,11}, which statement is correct? A) ∅∉A and 6∉A B) {6}⊆A and 6∈A C) 7∈A and {6}⊆A D) {6}∈A and 6⊆A. **Answer: B** — A single element uses ∈; a set containing it uses ⊆.
199. {x | x is a multiple of 6 and x<36} equals: A) {6,12,18,24,30} B) {12,18,24,30} C) {7,13,19,25,31} D) {6,12,18,24,30,36}. **Answer: A** — Multiples of 6 below 36 stop at 30.
200. In a Venn diagram, 18 students are in only A and 9 are in both A and B. n(A) is: A) 27 B) 30 C) 18 D) 36. **Answer: A** — n(A)=only A + both = 18+9=27.
201. (M∪N)′ is equal to which expression, by De Morgan's law? A) M′∪N′ B) M∩N′ C) M′∩N D) M′∩N′. **Answer: D** — Complement of a union is intersection of complements.
202. How many subsets does a 7-element set have, counting the empty set and itself? A) 14 B) 127 C) 132 D) 128. **Answer: D** — 2^7=128, including ∅ and the whole set.
203. A={6,10}, B={7,11}. A and B are best described as: A) Equal and also disjoint B) Disjoint and equivalent C) Overlapping in one element D) Proper subset of each other. **Answer: B** — No common elements, but both have 2 elements.

### Unit 2 - The Number System
204. Calculate −9 + 4 − (−2). A) −7 B) 4 C) −3 D) 5. **Answer: C** — −9+4=−5, and subtracting −2 adds 2.
205. HCF(16,24) is: A) 12 B) 15 C) 8 D) 16. **Answer: C** — Both share 8, and the remaining factors 2 and 3 are coprime.
206. LCM(6,8) is: A) 24 B) 48 C) 32 D) 18. **Answer: A** — The smallest common multiple of 6 and 8 is 24.
207. 2/5 + 1/5 simplifies to: A) 3/10 B) 2/5 C) 4/5 D) 3/5. **Answer: D** — Same denominator: add numerators to get 3/5.
208. 3/4 ÷ 1/2 equals: A) 3/8 B) 3/4 C) 3/2 D) 4. **Answer: C** — Dividing by 1/2 doubles the number.
209. 0.222... as a fraction is: A) 2/9 B) 2/99 C) 9/2 D) 1/5. **Answer: A** — One repeating digit goes over 9: 2/9.
210. √48 simplified is: A) 16√3 B) √12 C) 4√3 D) 12√3. **Answer: C** — √(4²×3)=4√3.
211. √12 + √3 equals: A) 2√3 B) 3√6 C) √15 D) 3√3. **Answer: D** — Terms are 2√3 and 1√3, sum 3√3.
212. 3^4 ÷ 3² equals: A) 81 B) 9 C) 729 D) 12. **Answer: B** — Subtract exponents: 3^2=9.
213. 300,000 in scientific notation is: A) 3×10⁴ B) 0.3×10⁵ C) 3×10⁵ D) 3×10⁶. **Answer: C** — Decimal point moves 5 places; first number is between 1 and 10.
214. Buy for 600 birr, sell for 720 birr. Profit percent on cost is: A) 20% B) 25% C) 15% D) 10%. **Answer: A** — Profit 120 is one fifth of cost 600.
215. Share 400 birr in ratio 3:5. The larger share is: A) 150 B) 300 C) 200 D) 250. **Answer: D** — 8 parts of 50 birr; larger takes 5 parts.
216. Simple interest on 2,000 birr at 10% for 2 years is: A) 400 birr B) 800 birr C) 200 birr D) 600 birr. **Answer: A** — I=PRT/100=2000×10×2/100=400.
217. Which number in list 1 is irrational? A) 22/7 B) √10 C) √16 D) 0.333.... **Answer: B** — 10 is not a perfect square; the others are rational.
218. Which fraction lies between 1/3 and 1/2? A) 3/4 B) 1/4 C) 1/2 D) 2/5. **Answer: D** — Its decimal sits between the two given unit fractions.
219. The prime factorization of 36 is: A) 2×3×3 B) 2×2×3×3 C) 18×2 D) 12×3. **Answer: B** — Every factor shown is prime and the product is the number.
220. A 500 birr item is reduced by 20%, then the new price rises by 20%. Final price is: A) 430 B) 500 C) 580 D) 480. **Answer: D** — 0.8×1.2=0.96, so it ends below the start price.
221. Calculate −12 + 6 − (−3). A) 9 B) −3 C) −9 D) −7. **Answer: B** — −12+6=−6, and subtracting −3 adds 3.
222. HCF(20,30) is: A) 20 B) 14 C) 15 D) 10. **Answer: D** — Both share 10, and the remaining factors 2 and 3 are coprime.
223. LCM(8,10) is: A) 32 B) 50 C) 80 D) 40. **Answer: D** — The smallest common multiple of 8 and 10 is 40.
224. 1/2 + 1/6 simplifies to: A) 1/3 B) 1/2 C) 2/3 D) 5/6. **Answer: C** — Same denominator: add numerators to get 2/3.
225. 1 ÷ 1/2 equals: A) 5 B) 1/2 C) 1 D) 2. **Answer: D** — Dividing by 1/2 doubles the number.
226. 0.444... as a fraction is: A) 2/5 B) 4/99 C) 4/9 D) 9/4. **Answer: C** — One repeating digit goes over 9: 4/9.
227. √75 simplified is: A) 15√3 B) 5√3 C) √15 D) 25√3. **Answer: B** — √(5²×3)=5√3.
228. √24 + √6 equals: A) 6√6 B) √30 C) 6√3 D) 4√3. **Answer: C** — Terms are 4√3 and 2√3, sum 6√3.
229. 1/√3 with rational denominator is: A) 1/3 B) 3/√3 C) √3/3 D) √3. **Answer: C** — Multiply top and bottom by √3.
230. 3^5 ÷ 3² equals: A) 30 B) 2187 C) 243 D) 27. **Answer: D** — Subtract exponents: 3^3=27.
231. 400,000 in scientific notation is: A) 4×10⁴ B) 0.4×10⁵ C) 4×10⁵ D) 4×10⁶. **Answer: C** — Decimal point moves 5 places; first number is between 1 and 10.
232. Buy for 800 birr, sell for 960 birr. Profit percent on cost is: A) 20% B) 15% C) 25% D) 10%. **Answer: A** — Profit 160 is one fifth of cost 800.
233. Share 500 birr in ratio 4:6. The larger share is: A) 300 B) 350 C) 250 D) 200. **Answer: A** — 10 parts of 50 birr; larger takes 6 parts.
234. Simple interest on 3,000 birr at 10% for 3 years is: A) 1,300 birr B) 450 birr C) 900 birr D) 1,100 birr. **Answer: C** — I=PRT/100=3000×10×3/100=900.
235. Which number in list 2 is irrational? A) 0.333... B) 22/7 C) √11 D) √16. **Answer: C** — 11 is not a perfect square; the others are rational.
236. Which fraction lies between 1/4 and 1/3? A) 1/5 B) 2/7 C) 1/2 D) 1/3. **Answer: B** — Its decimal sits between the two given unit fractions.
237. The prime factorization of 54 is: A) 2×3×3×3 B) 3×3×3 C) 18×3 D) 27×2. **Answer: A** — Every factor shown is prime and the product is the number.
238. A 600 birr item is reduced by 20%, then the new price rises by 20%. Final price is: A) 576 B) 696 C) 600 D) 516. **Answer: A** — 0.8×1.2=0.96, so it ends below the start price.
239. Calculate −15 + 8 − (−4). A) −11 B) −7 C) −3 D) 13. **Answer: C** — −15+8=−7, and subtracting −4 adds 4.
240. HCF(24,36) is: A) 18 B) 12 C) 16 D) 24. **Answer: B** — Both share 12, and the remaining factors 2 and 3 are coprime.
241. LCM(10,12) is: A) 50 B) 72 C) 60 D) 120. **Answer: C** — The smallest common multiple of 10 and 12 is 60.
242. 4/7 + 1/7 simplifies to: A) 5/7 B) 6/7 C) 5/14 D) 4/7. **Answer: A** — Same denominator: add numerators to get 5/7.
243. 5/4 ÷ 1/2 equals: A) 5/8 B) 5/2 C) 5/4 D) 6. **Answer: B** — Dividing by 1/2 doubles the number.
244. 0.666... as a fraction is: A) 3/5 B) 3/2 C) 2/3 D) 2/33. **Answer: C** — One repeating digit goes over 9: 2/3.
245. √108 simplified is: A) 18√3 B) 36√3 C) 6√3 D) √18. **Answer: C** — √(6²×3)=6√3.
246. √36 + √9 equals: A) 9√3 B) 9√6 C) 6√3 D) √45. **Answer: A** — Terms are 6√3 and 3√3, sum 9√3.
247. 1/√5 with rational denominator is: A) 5/√5 B) √5/5 C) 1/5 D) √5. **Answer: B** — Multiply top and bottom by √5.
248. 3^6 ÷ 3² equals: A) 81 B) 729 C) 84 D) 6561. **Answer: A** — Subtract exponents: 3^4=81.
249. 500,000 in scientific notation is: A) 5×10⁵ B) 5×10⁴ C) 0.5×10⁵ D) 5×10⁶. **Answer: A** — Decimal point moves 5 places; first number is between 1 and 10.
250. Buy for 1000 birr, sell for 1200 birr. Profit percent on cost is: A) 15% B) 25% C) 20% D) 10%. **Answer: C** — Profit 200 is one fifth of cost 1000.
251. Share 600 birr in ratio 5:7. The larger share is: A) 350 B) 250 C) 300 D) 400. **Answer: A** — 12 parts of 50 birr; larger takes 7 parts.
252. Simple interest on 4,000 birr at 10% for 4 years is: A) 2,000 birr B) 1,800 birr C) 800 birr D) 1,600 birr. **Answer: D** — I=PRT/100=4000×10×4/100=1,600.
253. Which number in list 3 is irrational? A) 22/7 B) √12 C) √16 D) 0.333.... **Answer: B** — 12 is not a perfect square; the others are rational.
254. Which fraction lies between 1/5 and 1/4? A) 1/4 B) 2/9 C) 1/6 D) 3/8. **Answer: B** — Its decimal sits between the two given unit fractions.
255. The prime factorization of 72 is: A) 2×2×3×3 B) 24×3 C) 36×2 D) 2×2×2×3×3. **Answer: D** — Every factor shown is prime and the product is the number.
256. A 700 birr item is reduced by 20%, then the new price rises by 20%. Final price is: A) 602 B) 812 C) 700 D) 672. **Answer: D** — 0.8×1.2=0.96, so it ends below the start price.
257. Calculate −18 + 10 − (−5). A) −7 B) −3 C) 17 D) −13. **Answer: B** — −18+10=−8, and subtracting −5 adds 5.
258. HCF(28,42) is: A) 14 B) 18 C) 21 D) 28. **Answer: A** — Both share 14, and the remaining factors 2 and 3 are coprime.
259. LCM(12,14) is: A) 98 B) 84 C) 168 D) 72. **Answer: B** — The smallest common multiple of 12 and 14 is 84.
260. 5/8 + 1/8 simplifies to: A) 3/4 B) 5/8 C) 3/8 D) 7/8. **Answer: A** — Same denominator: add numerators to get 3/4.
261. 3/2 ÷ 1/2 equals: A) 7 B) 3/2 C) 3/4 D) 3. **Answer: D** — Dividing by 1/2 doubles the number.
262. 0.888... as a fraction is: A) 4/5 B) 8/99 C) 8/9 D) 9/8. **Answer: C** — One repeating digit goes over 9: 8/9.
263. √147 simplified is: A) 21√3 B) 7√3 C) 49√3 D) √21. **Answer: B** — √(7²×3)=7√3.
264. √48 + √12 equals: A) 12√3 B) 12√6 C) 8√3 D) √60. **Answer: A** — Terms are 8√3 and 4√3, sum 12√3.
265. 1/√7 with rational denominator is: A) 7/√7 B) 1/7 C) √7 D) √7/7. **Answer: D** — Multiply top and bottom by √7.
266. 3^7 ÷ 3² equals: A) 243 B) 2187 C) 19683 D) 246. **Answer: A** — Subtract exponents: 3^5=243.
267. 600,000 in scientific notation is: A) 6×10⁴ B) 6×10⁶ C) 6×10⁵ D) 0.6×10⁵. **Answer: C** — Decimal point moves 5 places; first number is between 1 and 10.
268. Buy for 1200 birr, sell for 1440 birr. Profit percent on cost is: A) 25% B) 10% C) 20% D) 15%. **Answer: C** — Profit 240 is one fifth of cost 1200.
269. Share 700 birr in ratio 6:8. The larger share is: A) 450 B) 300 C) 350 D) 400. **Answer: D** — 14 parts of 50 birr; larger takes 8 parts.
270. Simple interest on 5,000 birr at 10% for 5 years is: A) 1,250 birr B) 2,500 birr C) 2,700 birr D) 2,900 birr. **Answer: B** — I=PRT/100=5000×10×5/100=2,500.
271. Which number in list 4 is irrational? A) 22/7 B) √16 C) √13 D) 0.333.... **Answer: C** — 13 is not a perfect square; the others are rational.

### Unit 3 - Solving Equations
272. Solve 3x − 2 = 10. A) 3 B) 7 C) 6 D) 4. **Answer: D** — 3x=12, so x=4.
273. Solve x + 2 = 10 and check by substitution. A) 12 B) 10 C) 8 D) 6. **Answer: C** — Subtract the constant from both sides to isolate x.
274. System x+y=8, x−y=4. The solution (x,y) is: A) (2,6) B) (6,2) C) (8,4) D) (7,1). **Answer: B** — Adding gives 2x, then substitute back for y.
275. System y=3x, x+y=12. x equals: A) 4 B) 2 C) 3 D) 6. **Answer: C** — x+3x=12, so x=3.
276. Roots of x²−9x+18=0 are: A) −3 and −6 B) 1 and 18 C) 3 and 6 D) 3 and −6. **Answer: C** — Factor as (x−3)(x−6)=0.
277. Discriminant of x²+2x+5=0 is: A) −12 B) −16 C) −24 D) 24. **Answer: B** — Δ=2²−4(5)=−16, so no real roots.
278. Sum of roots of x²−8x+12=0 is: A) 12 B) 10 C) 8 D) −8. **Answer: C** — Sum of roots = −b/a.
279. Completing the square: x²+8x+___ = (x+4)². Missing number: A) 4 B) 24 C) 12 D) 16. **Answer: D** — Half of 8 is 4; square it.
280. Mother is 3 times her daughter's age; together they are 48. Daughter's age: A) 12 B) 8 C) 20 D) 36. **Answer: A** — 4x=48, so x=12.
281. Rectangle perimeter 32 cm, length 4 cm more than width. Width is: A) 13 B) 4 C) 6 D) 10. **Answer: C** — 2(2w+4)=32 gives w=6.
282. A car covers 150 km in 3 h. Its average speed is: A) 150 km/h B) 60 km/h C) 50 km/h D) 40 km/h. **Answer: C** — Speed = distance ÷ time.
283. x=3 is a root of x²+ax−12=0. a equals: A) 5 B) −1 C) 7 D) 1. **Answer: D** — Substitute: 9+3a−12=0, so a=1.
284. Which system has no solution? (Case 1 for your group.) A) x+y=6 and x−y=2 B) y=x+1 and y=−x+3 C) x+y=6 and x+y=9 D) y=2x and x+y=9. **Answer: C** — Parallel lines: same left side, different totals.
285. Solve 3x²−15x=0. Roots are: A) 3 and 5 B) 0 and −5 C) 0 and 5 D) 5 only. **Answer: C** — Factor 3x(x−r)=0; do not divide away x=0.
286. A number increased by one third of itself gives 12. The number is: A) 9 B) 12 C) 15 D) 6. **Answer: A** — x+x/3=12, so 4x/3=12 and x=9.
287. For 2x²−7x+3=0, the discriminant is: A) 37 B) 25 C) 1 D) 39. **Answer: B** — Δ=(−7)²−4(2)(3)=25.
288. Solve √(x+21)=9. x equals: A) 81 B) 60 C) 70 D) 54. **Answer: B** — Square both sides, then check in the original.
289. Solve 4x − 3 = 17. A) 7 B) 4 C) 9 D) 5. **Answer: D** — 4x=20, so x=5.
290. Solve x + 3 = 13 and check by substitution. A) 10 B) 8 C) 13 D) 14. **Answer: A** — Subtract the constant from both sides to isolate x.
291. System x+y=10, x−y=4. The solution (x,y) is: A) (3,7) B) (7,3) C) (10,4) D) (8,2). **Answer: B** — Adding gives 2x, then substitute back for y.
292. System y=3x, x+y=16. x equals: A) 3 B) 4 C) 8 D) 5. **Answer: B** — x+3x=16, so x=4.
293. Roots of x²−11x+28=0 are: A) 4 and 7 B) −4 and −7 C) 1 and 28 D) 4 and −7. **Answer: A** — Factor as (x−4)(x−7)=0.
294. Discriminant of x²+3x+7=0 is: A) −15 B) −19 C) −37 D) 37. **Answer: B** — Δ=3²−4(7)=−19, so no real roots.
295. Sum of roots of x²−10x+15=0 is: A) 12 B) −10 C) 15 D) 10. **Answer: D** — Sum of roots = −b/a.
296. Completing the square: x²+10x+___ = (x+5)². Missing number: A) 35 B) 25 C) 5 D) 20. **Answer: B** — Half of 10 is 5; square it.
297. Mother is 3 times her daughter's age; together they are 56. Daughter's age: A) 10 B) 42 C) 14 D) 22. **Answer: C** — 4x=56, so x=14.
298. Rectangle perimeter 36 cm, length 4 cm more than width. Width is: A) 11 B) 14 C) 5 D) 7. **Answer: D** — 2(2w+4)=36 gives w=7.
299. A car covers 180 km in 3 h. Its average speed is: A) 50 km/h B) 180 km/h C) 70 km/h D) 60 km/h. **Answer: D** — Speed = distance ÷ time.
300. x=4 is a root of x²+ax−16=0. a equals: A) 8 B) 4 C) 0 D) −2. **Answer: C** — Substitute: 16+4a−16=0, so a=0.
301. Which system has no solution? (Case 2 for your group.) A) y=x+1 and y=−x+3 B) y=2x and x+y=9 C) x+y=6 and x+y=9 D) x+y=6 and x−y=2. **Answer: C** — Parallel lines: same left side, different totals.
302. Solve 3x²−18x=0. Roots are: A) 0 and 6 B) 3 and 6 C) 6 only D) 0 and −6. **Answer: A** — Factor 3x(x−r)=0; do not divide away x=0.
303. A number increased by one third of itself gives 16. The number is: A) 9 B) 16 C) 18 D) 12. **Answer: D** — x+x/3=16, so 4x/3=16 and x=12.
304. For 2x²−8x+3=0, the discriminant is: A) 16 B) 52 C) 56 D) 40. **Answer: D** — Δ=(−8)²−4(2)(3)=40.
305. Yonas pays 300 birr for 6 identical pens. Price of each: A) 60 birr B) 50 birr C) 40 birr D) 150 birr. **Answer: B** — 300÷6=50 birr.
306. Solve √(x+23)=10. x equals: A) 77 B) 100 C) 71 D) 87. **Answer: A** — Square both sides, then check in the original.
307. Solve 5x − 4 = 26. A) 8 B) 5 C) 6 D) 11. **Answer: C** — 5x=30, so x=6.
308. Solve x + 4 = 16 and check by substitution. A) 12 B) 19 C) 10 D) 16. **Answer: A** — Subtract the constant from both sides to isolate x.
309. System x+y=12, x−y=4. The solution (x,y) is: A) (9,3) B) (12,4) C) (4,8) D) (8,4). **Answer: D** — Adding gives 2x, then substitute back for y.
310. System y=3x, x+y=20. x equals: A) 4 B) 6 C) 10 D) 5. **Answer: D** — x+3x=20, so x=5.
311. Roots of x²−13x+40=0 are: A) 5 and 8 B) −5 and −8 C) 1 and 40 D) 5 and −8. **Answer: A** — Factor as (x−5)(x−8)=0.
312. Discriminant of x²+4x+9=0 is: A) 52 B) −52 C) −16 D) −20. **Answer: D** — Δ=4²−4(9)=−20, so no real roots.
313. Sum of roots of x²−12x+18=0 is: A) 18 B) 12 C) −12 D) 14. **Answer: B** — Sum of roots = −b/a.
314. Completing the square: x²+12x+___ = (x+6)². Missing number: A) 36 B) 6 C) 30 D) 48. **Answer: A** — Half of 12 is 6; square it.
315. Mother is 3 times her daughter's age; together they are 64. Daughter's age: A) 16 B) 24 C) 48 D) 12. **Answer: A** — 4x=64, so x=16.
316. Rectangle perimeter 40 cm, length 4 cm more than width. Width is: A) 15 B) 6 C) 8 D) 12. **Answer: C** — 2(2w+4)=40 gives w=8.
317. A car covers 210 km in 3 h. Its average speed is: A) 210 km/h B) 60 km/h C) 80 km/h D) 70 km/h. **Answer: D** — Speed = distance ÷ time.
318. x=5 is a root of x²+ax−20=0. a equals: A) 3 B) −3 C) −1 D) 9. **Answer: C** — Substitute: 25+5a−20=0, so a=−1.
319. Which system has no solution? (Case 3 for your group.) A) x+y=6 and x−y=2 B) y=2x and x+y=9 C) y=x+1 and y=−x+3 D) x+y=6 and x+y=9. **Answer: D** — Parallel lines: same left side, different totals.
320. Solve 3x²−21x=0. Roots are: A) 0 and −7 B) 3 and 7 C) 0 and 7 D) 7 only. **Answer: C** — Factor 3x(x−r)=0; do not divide away x=0.
321. A number increased by one third of itself gives 20. The number is: A) 15 B) 21 C) 12 D) 20. **Answer: A** — x+x/3=20, so 4x/3=20 and x=15.
322. For 2x²−9x+3=0, the discriminant is: A) 33 B) 69 C) 75 D) 57. **Answer: D** — Δ=(−9)²−4(2)(3)=57.
323. Yonas pays 420 birr for 7 identical mangoes. Price of each: A) 210 birr B) 50 birr C) 60 birr D) 70 birr. **Answer: C** — 420÷7=60 birr.
324. Solve √(x+25)=11. x equals: A) 106 B) 90 C) 96 D) 121. **Answer: C** — Square both sides, then check in the original.
325. Solve 6x − 5 = 37. A) 9 B) 13 C) 6 D) 7. **Answer: D** — 6x=42, so x=7.
326. Solve x + 5 = 19 and check by substitution. A) 14 B) 12 C) 18 D) 19. **Answer: A** — Subtract the constant from both sides to isolate x.
327. System x+y=14, x−y=4. The solution (x,y) is: A) (9,5) B) (5,9) C) (10,4) D) (14,4). **Answer: A** — Adding gives 2x, then substitute back for y.
328. System y=3x, x+y=24. x equals: A) 7 B) 5 C) 12 D) 6. **Answer: D** — x+3x=24, so x=6.
329. Roots of x²−15x+54=0 are: A) 1 and 54 B) 6 and 9 C) 6 and −9 D) −6 and −9. **Answer: B** — Factor as (x−6)(x−9)=0.
330. Discriminant of x²+5x+11=0 is: A) 69 B) −15 C) −69 D) −19. **Answer: D** — Δ=5²−4(11)=−19, so no real roots.
331. Sum of roots of x²−14x+21=0 is: A) −14 B) 14 C) 16 D) 21. **Answer: B** — Sum of roots = −b/a.
332. Completing the square: x²+14x+___ = (x+7)². Missing number: A) 7 B) 42 C) 63 D) 49. **Answer: D** — Half of 14 is 7; square it.
333. Mother is 3 times her daughter's age; together they are 72. Daughter's age: A) 14 B) 54 C) 26 D) 18. **Answer: D** — 4x=72, so x=18.
334. Rectangle perimeter 44 cm, length 4 cm more than width. Width is: A) 13 B) 9 C) 7 D) 16. **Answer: B** — 2(2w+4)=44 gives w=9.
335. A car covers 240 km in 3 h. Its average speed is: A) 80 km/h B) 240 km/h C) 70 km/h D) 90 km/h. **Answer: A** — Speed = distance ÷ time.
336. x=6 is a root of x²+ax−24=0. a equals: A) 2 B) 10 C) −4 D) −2. **Answer: D** — Substitute: 36+6a−24=0, so a=−2.
337. Which system has no solution? (Case 4 for your group.) A) x+y=6 and x+y=9 B) y=x+1 and y=−x+3 C) x+y=6 and x−y=2 D) y=2x and x+y=9. **Answer: A** — Parallel lines: same left side, different totals.
338. Solve 3x²−24x=0. Roots are: A) 3 and 8 B) 8 only C) 0 and −8 D) 0 and 8. **Answer: D** — Factor 3x(x−r)=0; do not divide away x=0.
339. A number increased by one third of itself gives 24. The number is: A) 24 B) 18 C) 25 D) 15. **Answer: B** — x+x/3=24, so 4x/3=24 and x=18.

### Unit 4 - Solving Inequalities
340. Solve −3x ≤ 6. A) x ≥ −2 B) x < −2 C) x ≤ −2 D) x ≥ 2. **Answer: A** — Divide by a negative and flip the sign.
341. Solve 2(x−1) > 8. A) x > 4 B) x > 5 C) x ≥ 5 D) x < 5. **Answer: B** — x−1>4, so x>5.
342. Solution of 2x−2 < 6 in interval notation: A) [4,∞) B) (−∞,4] C) (−∞,4) D) (4,∞). **Answer: C** — x<4; round bracket because 4 is excluded.
343. Which point satisfies y < x+3 and y > 0? A) (5,0) B) (0,5) C) (0,−1) D) (0,2). **Answer: D** — Test the point in both inequalities.
344. Solve |x−1| < 5. A) x < 6 B) x > 6 C) −4 < x < 6 D) −4 ≤ x ≤ 6. **Answer: C** — Inside distance: write a compound inequality.
345. Solve |x+2| ≥ 4. A) x ≥ 2 only B) x ≤ −6 or x ≥ 2 C) x ≤ −6 only D) −6 ≤ x ≤ 2. **Answer: B** — Outside distance uses OR, two pieces.
346. Solve (x−2)(x−5) ≤ 0. A) 2 ≤ x ≤ 5 B) x ≥ 5 C) x ≤ 2 or x ≥ 5 D) 2 < x < 5. **Answer: A** — Negative or zero between the roots, roots included.
347. Solve x² ≥ 16. A) x ≤ −4 only B) x ≤ −4 or x ≥ 4 C) −4 ≤ x ≤ 4 D) x ≥ 4 only. **Answer: B** — Positive outside the roots, roots included.
348. Taxi charges 40 birr plus 15 birr/km. With 160 birr, max distance is: A) 7 km B) 12 km C) 9 km D) 8 km. **Answer: D** — 40+15k≤160 gives k≤8.
349. Scores 70, 80, x. For average at least 80, x must be at least: A) 80 B) 90 C) 100 D) 85. **Answer: B** — (70+80+x)/3≥80 gives x≥90.
350. 'A bag may weigh at most 50 kg' is written as: A) w ≥ 50 B) w < 50 C) w > 50 D) w ≤ 50. **Answer: D** — At most includes the limit itself.
351. Interval (−2,6] means: A) −2 < x ≤ 6 B) −2 ≤ x ≤ 6 C) −2 ≤ x < 6 D) −2 < x < 6. **Answer: A** — Round bracket excludes, square bracket includes.
352. If a<b and c=−2, which is true? A) ac > bc B) Cannot compare C) ac = bc D) ac < bc. **Answer: A** — Multiplying by a negative reverses order.
353. Boundary line for 2x+y ≥ 12 is drawn: A) Dashed line B) No boundary C) Solid line D) Curved line. **Answer: C** — ≥ includes points on the line, so solid.
354. Solve x/2 − 1 ≤ 4. A) x ≥ 10 B) x ≤ 10 C) x ≤ 5 D) x < 10. **Answer: B** — x/2≤5, so x≤10.
355. Solve |x−3| = 6. A) x=−3 or x=9 B) x=9 only C) x=6 or x=−6 D) x=−3 only. **Answer: A** — Distance c from a0 on both sides.
356. Solve |x| < −2. A) No solution B) x=−2 C) All real x D) x < 2. **Answer: A** — Absolute value is never negative.
357. How many integers satisfy −4 ≤ x < 3? A) 9 B) 7 C) 8 D) 6. **Answer: B** — Integers from −4 to 2: count=7.
358. Solve −4x ≤ 12. A) x ≥ 3 B) x < −3 C) x ≥ −3 D) x ≤ −3. **Answer: C** — Divide by a negative and flip the sign.
359. Solve 3(x−1) > 15. A) x > 5 B) x ≥ 6 C) x > 6 D) x < 6. **Answer: C** — x−1>5, so x>6.
360. Solution of 2x−3 < 7 in interval notation: A) (−∞,5] B) (−∞,5) C) [5,∞) D) (5,∞). **Answer: B** — x<5; round bracket because 5 is excluded.
361. Which point satisfies y < x+4 and y > 1? A) (0,3) B) (0,6) C) (0,0) D) (6,0). **Answer: A** — Test the point in both inequalities.
362. Solve |x−2| < 6. A) −4 ≤ x ≤ 8 B) −4 < x < 8 C) x > 8 D) x < 8. **Answer: B** — Inside distance: write a compound inequality.
363. Solve (x−3)(x−6) ≤ 0. A) x ≥ 6 B) 3 < x < 6 C) 3 ≤ x ≤ 6 D) x ≤ 3 or x ≥ 6. **Answer: C** — Negative or zero between the roots, roots included.
364. Solve x² ≥ 25. A) −5 ≤ x ≤ 5 B) x ≤ −5 only C) x ≥ 5 only D) x ≤ −5 or x ≥ 5. **Answer: D** — Positive outside the roots, roots included.
365. Taxi charges 50 birr plus 20 birr/km. With 210 birr, max distance is: A) 8 km B) 9 km C) 7 km D) 12 km. **Answer: A** — 50+20k≤210 gives k≤8.
366. Scores 72, 82, x. For average at least 82, x must be at least: A) 82 B) 92 C) 87 D) 102. **Answer: B** — (72+82+x)/3≥82 gives x≥92.
367. 'A bag may weigh at most 60 kg' is written as: A) w ≥ 60 B) w < 60 C) w ≤ 60 D) w > 60. **Answer: C** — At most includes the limit itself.
368. Interval (−3,7] means: A) −3 ≤ x < 7 B) −3 ≤ x ≤ 7 C) −3 < x < 7 D) −3 < x ≤ 7. **Answer: D** — Round bracket excludes, square bracket includes.
369. If a<b and c=−3, which is true? A) ac = bc B) Cannot compare C) ac < bc D) ac > bc. **Answer: D** — Multiplying by a negative reverses order.
370. Boundary line for 3x+y ≥ 14 is drawn: A) No boundary B) Solid line C) Curved line D) Dashed line. **Answer: B** — ≥ includes points on the line, so solid.
371. Solve x/2 − 2 ≤ 4. A) x ≤ 6 B) x ≤ 12 C) x < 12 D) x ≥ 12. **Answer: B** — x/2≤6, so x≤12.
372. Solve |x−4| = 7. A) x=7 or x=−7 B) x=−3 only C) x=11 only D) x=−3 or x=11. **Answer: D** — Distance c from a0 on both sides.
373. Solve |x| < −3. A) x < 3 B) x=−3 C) All real x D) No solution. **Answer: D** — Absolute value is never negative.
374. How many integers satisfy −5 ≤ x < 4? A) 11 B) 9 C) 10 D) 8. **Answer: B** — Integers from −5 to 3: count=9.
375. Solve −5x ≤ 20. A) x ≤ −4 B) x ≥ 4 C) x < −4 D) x ≥ −4. **Answer: D** — Divide by a negative and flip the sign.
376. Solve 4(x−1) > 24. A) x < 7 B) x ≥ 7 C) x > 6 D) x > 7. **Answer: D** — x−1>6, so x>7.
377. Solution of 2x−4 < 8 in interval notation: A) (6,∞) B) [6,∞) C) (−∞,6) D) (−∞,6]. **Answer: C** — x<6; round bracket because 6 is excluded.
378. Which point satisfies y < x+5 and y > 2? A) (0,1) B) (0,4) C) (0,7) D) (7,0). **Answer: B** — Test the point in both inequalities.
379. Solve |x−3| < 7. A) x > 10 B) x < 10 C) −4 ≤ x ≤ 10 D) −4 < x < 10. **Answer: D** — Inside distance: write a compound inequality.
380. Solve |x+4| ≥ 6. A) x ≥ 2 only B) −10 ≤ x ≤ 2 C) x ≤ −10 or x ≥ 2 D) x ≤ −10 only. **Answer: C** — Outside distance uses OR, two pieces.
381. Solve (x−4)(x−7) ≤ 0. A) 4 ≤ x ≤ 7 B) x ≤ 4 or x ≥ 7 C) x ≥ 7 D) 4 < x < 7. **Answer: A** — Negative or zero between the roots, roots included.
382. Solve x² ≥ 36. A) −6 ≤ x ≤ 6 B) x ≤ −6 or x ≥ 6 C) x ≤ −6 only D) x ≥ 6 only. **Answer: B** — Positive outside the roots, roots included.
383. Taxi charges 60 birr plus 25 birr/km. With 260 birr, max distance is: A) 7 km B) 8 km C) 12 km D) 9 km. **Answer: B** — 60+25k≤260 gives k≤8.
384. Scores 74, 84, x. For average at least 84, x must be at least: A) 89 B) 84 C) 94 D) 104. **Answer: C** — (74+84+x)/3≥84 gives x≥94.
385. 'A bag may weigh at most 70 kg' is written as: A) w < 70 B) w ≥ 70 C) w ≤ 70 D) w > 70. **Answer: C** — At most includes the limit itself.
386. Interval (−4,8] means: A) −4 ≤ x ≤ 8 B) −4 ≤ x < 8 C) −4 < x < 8 D) −4 < x ≤ 8. **Answer: D** — Round bracket excludes, square bracket includes.
387. If a<b and c=−4, which is true? A) ac < bc B) ac > bc C) Cannot compare D) ac = bc. **Answer: B** — Multiplying by a negative reverses order.
388. Boundary line for 4x+y ≥ 16 is drawn: A) Curved line B) Dashed line C) Solid line D) No boundary. **Answer: C** — ≥ includes points on the line, so solid.
389. Solve x/2 − 3 ≤ 4. A) x ≤ 7 B) x < 14 C) x ≥ 14 D) x ≤ 14. **Answer: D** — x/2≤7, so x≤14.
390. Solve |x−5| = 8. A) x=8 or x=−8 B) x=13 only C) x=−3 or x=13 D) x=−3 only. **Answer: C** — Distance c from a0 on both sides.
391. Solve |x| < −4. A) All real x B) No solution C) x < 4 D) x=−4. **Answer: B** — Absolute value is never negative.
392. How many integers satisfy −6 ≤ x < 5? A) 10 B) 11 C) 13 D) 12. **Answer: B** — Integers from −6 to 4: count=11.
393. Solve −6x ≤ 30. A) x < −5 B) x ≥ 5 C) x ≤ −5 D) x ≥ −5. **Answer: D** — Divide by a negative and flip the sign.
394. Solve 5(x−1) > 35. A) x ≥ 8 B) x > 8 C) x < 8 D) x > 7. **Answer: B** — x−1>7, so x>8.
395. Solution of 2x−5 < 9 in interval notation: A) [7,∞) B) (−∞,7) C) (7,∞) D) (−∞,7]. **Answer: B** — x<7; round bracket because 7 is excluded.
396. Which point satisfies y < x+6 and y > 3? A) (0,5) B) (8,0) C) (0,8) D) (0,2). **Answer: A** — Test the point in both inequalities.
397. Solve |x−4| < 8. A) x < 12 B) −4 ≤ x ≤ 12 C) −4 < x < 12 D) x > 12. **Answer: C** — Inside distance: write a compound inequality.
398. Solve |x+5| ≥ 7. A) x ≥ 2 only B) −12 ≤ x ≤ 2 C) x ≤ −12 or x ≥ 2 D) x ≤ −12 only. **Answer: C** — Outside distance uses OR, two pieces.
399. Solve (x−5)(x−8) ≤ 0. A) 5 ≤ x ≤ 8 B) x ≥ 8 C) x ≤ 5 or x ≥ 8 D) 5 < x < 8. **Answer: A** — Negative or zero between the roots, roots included.
400. Solve x² ≥ 49. A) x ≤ −7 only B) x ≥ 7 only C) x ≤ −7 or x ≥ 7 D) −7 ≤ x ≤ 7. **Answer: C** — Positive outside the roots, roots included.
401. Taxi charges 70 birr plus 30 birr/km. With 310 birr, max distance is: A) 7 km B) 8 km C) 9 km D) 12 km. **Answer: B** — 70+30k≤310 gives k≤8.
402. Scores 76, 86, x. For average at least 86, x must be at least: A) 91 B) 86 C) 96 D) 106. **Answer: C** — (76+86+x)/3≥86 gives x≥96.
403. 'A bag may weigh at most 80 kg' is written as: A) w > 80 B) w < 80 C) w ≤ 80 D) w ≥ 80. **Answer: C** — At most includes the limit itself.
404. Interval (−5,9] means: A) −5 < x < 9 B) −5 < x ≤ 9 C) −5 ≤ x < 9 D) −5 ≤ x ≤ 9. **Answer: B** — Round bracket excludes, square bracket includes.
405. If a<b and c=−5, which is true? A) ac = bc B) ac > bc C) Cannot compare D) ac < bc. **Answer: B** — Multiplying by a negative reverses order.
406. Boundary line for 5x+y ≥ 18 is drawn: A) Solid line B) No boundary C) Dashed line D) Curved line. **Answer: A** — ≥ includes points on the line, so solid.

### Unit 5 - Introduction to Trigonometry
407. Legs 6 and 8. Hypotenuse is: A) 7 B) 14 C) 17 D) 10. **Answer: D** — √(6²+8²)=10.
408. Hypotenuse 10, leg 8. Other leg is: A) 4 B) 6 C) 10 D) 7. **Answer: B** — √(10²−8²)=6.
409. Opposite 3, hypotenuse 5. sinθ equals: A) 5/3 B) 3/5 C) 3/4 D) 4/5. **Answer: B** — SOH: sin = opposite/hypotenuse.
410. Adjacent 3, opposite 4. tanθ equals: A) 3/5 B) 3/4 C) 4/5 D) 4/3. **Answer: D** — TOA: tan = opposite/adjacent.
411. sin60° equals: A) 1/√3 B) √3/2 C) 1/2 D) √2/2. **Answer: B** — Special angle value from the standard triangles.
412. Shadow 9 m, sun elevation 45°. Height of the pole is: A) 18 m B) 9 m C) 9√3 m D) 3 m. **Answer: B** — tan45°=height/shadow=1.
413. Ladder 12 m at 30° to ground. Top height is: A) 6 m B) 12 m C) 4 m D) 6√3 m. **Answer: A** — 12×sin30°=6 m.
414. If cosθ=3/5 (acute), sinθ is: A) 5/4 B) 4/3 C) 3/5 D) 4/5. **Answer: D** — Use the 3-4-5 triangle.
415. Evaluate csc30° + sec60°: A) 3 B) 4 C) 1 D) 2. **Answer: B** — Each reciprocal equals 2, so the sum is 4.
416. sin20° equals which cosine? A) cos70° B) cos10° C) cos20° D) cos110°. **Answer: A** — Complementary angles: sinθ=cos(90°−θ).
417. 30°-60°-90° triangle, hypotenuse 14. Short leg is: A) 5 B) 11 C) 14 D) 7. **Answer: D** — Short leg is half the hypotenuse.
418. Isosceles right triangle leg 6. Hypotenuse is: A) 12 B) 6√3 C) 6√2 D) 36. **Answer: C** — Leg × √2 by Pythagoras.
419. Angle of elevation 60° from 5 m away. Height above eye level: A) 5 m B) 10 m C) 5√3 m D) 5/√3 m. **Answer: C** — Height = distance × tan60°.
420. For acute θ, which ratio can never exceed 1? A) tanθ B) sinθ C) cscθ D) secθ. **Answer: B** — Opposite cannot exceed the hypotenuse.
421. If tanθ=4/3, then sinθ (acute) is: A) 4/3 B) 3/5 C) 5/4 D) 4/5. **Answer: D** — Opposite 4, adjacent 3, hypotenuse 5.
422. Triangle sides 6,8,10 form which type? A) Obtuse-angled B) Right-angled C) Acute-angled D) Equilateral. **Answer: B** — 6²+8²=10², so Pythagoras holds.
423. Kite string 10 m at 60° to ground. Kite height is: A) 10√3 m B) 5√3 m C) 2√3 m D) 5 m. **Answer: B** — 10×sin60°=5√3 m.
424. sin²θ+cos²θ for θ=15° equals: A) 0 B) 1/2 C) 1 D) 2. **Answer: C** — The identity holds for every angle.
425. Legs 10 and 24. Hypotenuse is: A) 43 B) 30 C) 26 D) 21. **Answer: C** — √(10²+24²)=26.
426. Hypotenuse 26, leg 24. Other leg is: A) 14 B) 10 C) 17 D) 8. **Answer: B** — √(26²−24²)=10.
427. Opposite 5, hypotenuse 13. sinθ equals: A) 5/13 B) 5/12 C) 12/13 D) 13/5. **Answer: A** — SOH: sin = opposite/hypotenuse.
428. Adjacent 5, opposite 12. tanθ equals: A) 5/13 B) 12/13 C) 5/12 D) 12/5. **Answer: D** — TOA: tan = opposite/adjacent.
429. cos45° equals: A) 1/2 B) √3/2 C) √2/2 D) 1. **Answer: C** — Special angle value from the standard triangles.
430. Shadow 12 m, sun elevation 45°. Height of the pole is: A) 4 m B) 12√3 m C) 12 m D) 24 m. **Answer: C** — tan45°=height/shadow=1.
431. Ladder 14 m at 30° to ground. Top height is: A) 7√3 m B) 7 m C) 4 m D) 14 m. **Answer: B** — 14×sin30°=7 m.
432. If cosθ=5/13 (acute), sinθ is: A) 12/5 B) 13/12 C) 12/13 D) 5/13. **Answer: C** — Use the 5-12-13 triangle.
433. Evaluate tan45° + cot45°: A) √2 B) 1 C) 4 D) 2. **Answer: D** — tan45°=1 and cot45°=1, sum 2.
434. sin30° equals which cosine? A) cos120° B) cos30° C) cos15° D) cos60°. **Answer: D** — Complementary angles: sinθ=cos(90°−θ).
435. 30°-60°-90° triangle, hypotenuse 16. Short leg is: A) 16 B) 12 C) 8 D) 6. **Answer: C** — Short leg is half the hypotenuse.
436. Isosceles right triangle leg 7. Hypotenuse is: A) 7√2 B) 49 C) 7√3 D) 14. **Answer: A** — Leg × √2 by Pythagoras.
437. Angle of elevation 60° from 10 m away. Height above eye level: A) 10√3 m B) 10/√3 m C) 20 m D) 10 m. **Answer: A** — Height = distance × tan60°.
438. For acute θ, which ratio is at least 1? A) cosθ B) secθ C) tan30° D) sinθ. **Answer: B** — secθ=1/cosθ and cosθ≤1, so secθ≥1.
439. Triangle sides 10,24,26 form which type? A) Obtuse-angled B) Equilateral C) Acute-angled D) Right-angled. **Answer: D** — 10²+24²=26², so Pythagoras holds.
440. Kite string 14 m at 60° to ground. Kite height is: A) 7 m B) 3√3 m C) 7√3 m D) 14√3 m. **Answer: C** — 14×sin60°=7√3 m.
441. sin²θ+cos²θ for θ=30° equals: A) 0 B) 2 C) 1/2 D) 1. **Answer: D** — The identity holds for every angle.
442. Legs 16 and 30. Hypotenuse is: A) 26 B) 57 C) 34 D) 38. **Answer: C** — √(16²+30²)=34.
443. Hypotenuse 34, leg 30. Other leg is: A) 20 B) 14 C) 23 D) 16. **Answer: D** — √(34²−30²)=16.
444. Opposite 8, hypotenuse 17. sinθ equals: A) 17/8 B) 8/17 C) 8/15 D) 15/17. **Answer: B** — SOH: sin = opposite/hypotenuse.
445. Adjacent 8, opposite 15. tanθ equals: A) 15/8 B) 8/15 C) 15/17 D) 8/17. **Answer: A** — TOA: tan = opposite/adjacent.
446. tan30° equals: A) √2/2 B) √3 C) 1/√3 D) 1/2. **Answer: C** — Special angle value from the standard triangles.
447. Shadow 15 m, sun elevation 45°. Height of the pole is: A) 15√3 m B) 15 m C) 30 m D) 5 m. **Answer: B** — tan45°=height/shadow=1.
448. Ladder 16 m at 30° to ground. Top height is: A) 8 m B) 16 m C) 5 m D) 8√3 m. **Answer: A** — 16×sin30°=8 m.
449. If cosθ=8/17 (acute), sinθ is: A) 17/15 B) 8/17 C) 15/17 D) 15/8. **Answer: C** — Use the 8-15-17 triangle.
450. Evaluate sec45° × cos45°: A) √2 B) 1/2 C) 2 D) 1. **Answer: D** — sec is the reciprocal of cos, product 1.
451. sin40° equals which cosine? A) cos130° B) cos50° C) cos20° D) cos40°. **Answer: B** — Complementary angles: sinθ=cos(90°−θ).
452. 30°-60°-90° triangle, hypotenuse 18. Short leg is: A) 9 B) 18 C) 7 D) 13. **Answer: A** — Short leg is half the hypotenuse.
453. Isosceles right triangle leg 8. Hypotenuse is: A) 16 B) 8√2 C) 64 D) 8√3. **Answer: B** — Leg × √2 by Pythagoras.
454. Angle of elevation 60° from 15 m away. Height above eye level: A) 30 m B) 15√3 m C) 15/√3 m D) 15 m. **Answer: B** — Height = distance × tan60°.
455. Which ratio equals opposite divided by adjacent? A) tanθ B) cosθ C) secθ D) sinθ. **Answer: A** — TOA: tan = opposite/adjacent.
456. If tanθ=15/8, then sinθ (acute) is: A) 17/15 B) 8/17 C) 15/8 D) 15/17. **Answer: D** — Opposite 15, adjacent 8, hypotenuse 17.
457. Triangle sides 16,30,34 form which type? A) Right-angled B) Equilateral C) Obtuse-angled D) Acute-angled. **Answer: A** — 16²+30²=34², so Pythagoras holds.
458. Kite string 18 m at 60° to ground. Kite height is: A) 18√3 m B) 9√3 m C) 4√3 m D) 9 m. **Answer: B** — 18×sin60°=9√3 m.
459. sin²θ+cos²θ for θ=45° equals: A) 0 B) 1/2 C) 1 D) 2. **Answer: C** — The identity holds for every angle.
460. Legs 14 and 48. Hypotenuse is: A) 43 B) 50 C) 81 D) 54. **Answer: B** — √(14²+48²)=50.
461. Hypotenuse 50, leg 48. Other leg is: A) 14 B) 18 C) 31 D) 12. **Answer: A** — √(50²−48²)=14.
462. Opposite 7, hypotenuse 25. sinθ equals: A) 7/24 B) 25/7 C) 7/25 D) 24/25. **Answer: C** — SOH: sin = opposite/hypotenuse.
463. Adjacent 7, opposite 24. tanθ equals: A) 24/7 B) 24/25 C) 7/25 D) 7/24. **Answer: A** — TOA: tan = opposite/adjacent.
464. cos60° equals: A) 1/2 B) 1 C) √2/2 D) √3/2. **Answer: A** — Special angle value from the standard triangles.
465. Shadow 18 m, sun elevation 45°. Height of the pole is: A) 6 m B) 36 m C) 18√3 m D) 18 m. **Answer: D** — tan45°=height/shadow=1.
466. Ladder 18 m at 30° to ground. Top height is: A) 9√3 m B) 9 m C) 6 m D) 18 m. **Answer: B** — 18×sin30°=9 m.
467. If cosθ=7/25 (acute), sinθ is: A) 24/25 B) 25/24 C) 7/25 D) 24/7. **Answer: A** — Use the 7-24-25 triangle.
468. Evaluate sin30° + cos60°: A) 1/2 B) 1 C) 2 D) √3/2. **Answer: B** — Each term is 1/2, sum 1.
469. sin50° equals which cosine? A) cos40° B) cos25° C) cos140° D) cos50°. **Answer: A** — Complementary angles: sinθ=cos(90°−θ).
470. 30°-60°-90° triangle, hypotenuse 20. Short leg is: A) 8 B) 14 C) 10 D) 20. **Answer: C** — Short leg is half the hypotenuse.
471. Isosceles right triangle leg 9. Hypotenuse is: A) 9√2 B) 9√3 C) 18 D) 81. **Answer: A** — Leg × √2 by Pythagoras.
472. Angle of elevation 60° from 20 m away. Height above eye level: A) 20√3 m B) 20/√3 m C) 40 m D) 20 m. **Answer: A** — Height = distance × tan60°.
473. Which ratio equals adjacent divided by hypotenuse? A) tanθ B) cosθ C) cscθ D) sinθ. **Answer: B** — CAH: cos = adjacent/hypotenuse.

### Unit 6 - Regular Polygons
474. Interior angle sum of a 6-gon is: A) 720° B) 360° C) 1080° D) 900°. **Answer: A** — (n−2)×180° with n=6.
475. Each interior angle of a regular 5-gon is: A) 96° B) 108° C) 72° D) 120°. **Answer: B** — Sum 540° divided by 5.
476. Each exterior angle of a regular 8-gon is: A) 55° B) 135° C) 40° D) 45°. **Answer: D** — 360° shared equally among n vertices.
477. Regular polygon exterior angle 30°. Number of sides: A) 10 B) 14 C) 12 D) 16. **Answer: C** — n=360/30=12.
478. Regular polygon interior angle 150°. Number of sides: A) 12 B) 11 C) 15 D) 14. **Answer: A** — Exterior=30°, n=360/30.
479. Interior sum is 900°. Number of sides is: A) 8 B) 7 C) 5 D) 9. **Answer: B** — (n−2)=900/180=5, so n=7.
480. Total diagonals of a 7-gon: A) 11 B) 19 C) 21 D) 14. **Answer: D** — n(n−3)/2=7×4/2=14.
481. Diagonals from one vertex of a 9-gon: A) 9 B) 6 C) 8 D) 5. **Answer: B** — Exclude itself and two neighbours: n−3.
482. Lines of symmetry of a regular 8-gon: A) 12 B) 8 C) 15 D) 6. **Answer: B** — Symmetry lines equal the number of sides.
483. Regular 5-gon, side 5 cm. Perimeter is: A) 25 cm B) 10 cm C) 30 cm D) 20 cm. **Answer: A** — P=5×5=25 cm.
484. Apothem 4 cm, perimeter 40 cm. Area of regular polygon: A) 44 cm² B) 160 cm² C) 80 cm² D) 60 cm². **Answer: C** — Area=½×apothem×perimeter.
485. Exterior angles 80°, 90°, 100°, 50°, x sum to 360°. x is: A) 60° B) 140° C) 30° D) 40°. **Answer: D** — Exterior angles always sum to 360°.
486. In floor pattern 1, how many equilateral triangles (interior 60°) meet around a point with no gap? A) 6 B) 8 C) 7 D) 5. **Answer: A** — 360/60=6.
487. Which cannot be the interior angle of a regular polygon? A) 100° B) 135° C) 120° D) 90°. **Answer: A** — Exterior 80° does not divide 360° evenly.
488. Regular 6-gon perimeter 24 cm. Each side is: A) 3 cm B) 6 cm C) 8 cm D) 4 cm. **Answer: D** — Side = perimeter ÷ number of sides.
489. Smallest rotation mapping a regular 9-gon onto itself: A) 140° B) 40° C) 360° D) 80°. **Answer: B** — 360° divided by the order of symmetry.
490. Interior angle 120° at a vertex. Exterior angle there is: A) 60° B) 120° C) 75° D) 240°. **Answer: A** — Interior and exterior form a straight line.
491. A convex 5-gon split from one vertex gives how many triangles? A) 5 B) 4 C) 3 D) 2. **Answer: C** — Triangles = n−2, which gives the angle sum formula.
492. Interior angle sum of a 7-gon is: A) 1260° B) 450° C) 1080° D) 900°. **Answer: D** — (n−2)×180° with n=7.
493. Each interior angle of a regular 6-gon is: A) 120° B) 108° C) 60° D) 132°. **Answer: A** — Sum 720° divided by 6.
494. Each exterior angle of a regular 9-gon is: A) 140° B) 50° C) 40° D) 35°. **Answer: C** — 360° shared equally among n vertices.
495. Regular polygon exterior angle 36°. Number of sides: A) 10 B) 12 C) 8 D) 14. **Answer: A** — n=360/36=10.
496. Regular polygon interior angle 144°. Number of sides: A) 9 B) 13 C) 10 D) 12. **Answer: C** — Exterior=36°, n=360/36.
497. Interior sum is 1080°. Number of sides is: A) 8 B) 9 C) 10 D) 6. **Answer: A** — (n−2)=1080/180=6, so n=8.
498. Total diagonals of a 8-gon: A) 25 B) 17 C) 20 D) 28. **Answer: C** — n(n−3)/2=8×5/2=20.
499. Diagonals from one vertex of a 10-gon: A) 7 B) 10 C) 6 D) 9. **Answer: A** — Exclude itself and two neighbours: n−3.
500. Lines of symmetry of a regular 10-gon: A) 15 B) 14 C) 8 D) 10. **Answer: D** — Symmetry lines equal the number of sides.
501. Regular 6-gon, side 6 cm. Perimeter is: A) 12 cm B) 42 cm C) 36 cm D) 30 cm. **Answer: C** — P=6×6=36 cm.
502. Apothem 5 cm, perimeter 48 cm. Area of regular polygon: A) 53 cm² B) 120 cm² C) 240 cm² D) 72 cm². **Answer: B** — Area=½×apothem×perimeter.
503. Exterior angles 80°, 90°, 100°, 60°, x sum to 360°. x is: A) 30° B) 150° C) 50° D) 20°. **Answer: A** — Exterior angles always sum to 360°.
504. In floor pattern 2, how many squares (interior 90°) meet around a point with no gap? A) 5 B) 4 C) 6 D) 3. **Answer: B** — 360/90=4.
505. Which can be the interior angle of a regular polygon? A) 130° B) 144° C) 110° D) 100°. **Answer: B** — Exterior 36° divides 360° into 10 sides.
506. Regular 8-gon perimeter 40 cm. Each side is: A) 4 cm B) 9 cm C) 7 cm D) 5 cm. **Answer: D** — Side = perimeter ÷ number of sides.
507. Smallest rotation mapping a regular 10-gon onto itself: A) 72° B) 36° C) 360° D) 144°. **Answer: B** — 360° divided by the order of symmetry.
508. Interior angle 135° at a vertex. Exterior angle there is: A) 225° B) 135° C) 45° D) 90°. **Answer: C** — Interior and exterior form a straight line.
509. A convex 6-gon split from one vertex gives how many triangles? A) 4 B) 3 C) 6 D) 5. **Answer: A** — Triangles = n−2, which gives the angle sum formula.
510. Interior angle sum of a 8-gon is: A) 1080° B) 1260° C) 1440° D) 540°. **Answer: A** — (n−2)×180° with n=8.
511. Each interior angle of a regular 8-gon is: A) 147° B) 45° C) 135° D) 123°. **Answer: C** — Sum 1080° divided by 8.
512. Each exterior angle of a regular 10-gon is: A) 31° B) 46° C) 144° D) 36°. **Answer: D** — 360° shared equally among n vertices.
513. Regular polygon exterior angle 40°. Number of sides: A) 13 B) 7 C) 11 D) 9. **Answer: D** — n=360/40=9.
514. Regular polygon interior angle 140°. Number of sides: A) 12 B) 11 C) 9 D) 8. **Answer: C** — Exterior=40°, n=360/40.
515. Total diagonals of a 9-gon: A) 32 B) 27 C) 36 D) 24. **Answer: B** — n(n−3)/2=9×6/2=27.
516. Diagonals from one vertex of a 11-gon: A) 8 B) 7 C) 11 D) 10. **Answer: A** — Exclude itself and two neighbours: n−3.
517. Lines of symmetry of a regular 12-gon: A) 16 B) 18 C) 10 D) 12. **Answer: D** — Symmetry lines equal the number of sides.
518. Regular 7-gon, side 7 cm. Perimeter is: A) 49 cm B) 42 cm C) 56 cm D) 14 cm. **Answer: A** — P=7×7=49 cm.
519. Apothem 6 cm, perimeter 56 cm. Area of regular polygon: A) 62 cm² B) 168 cm² C) 84 cm² D) 336 cm². **Answer: B** — Area=½×apothem×perimeter.
520. Exterior angles 80°, 90°, 100°, 70°, x sum to 360°. x is: A) 40° B) 10° C) 20° D) 160°. **Answer: C** — Exterior angles always sum to 360°.
521. In floor pattern 3, how many regular hexagons (interior 120°) meet around a point with no gap? A) 5 B) 3 C) 4 D) 2. **Answer: B** — 360/120=3.
522. A regular polygon has interior angle 156°. Its exterior angle is: A) 36° B) 15° C) 44° D) 24°. **Answer: D** — 180−156=24°, and 360/24=15 sides.
523. Regular 10-gon perimeter 60 cm. Each side is: A) 10 cm B) 8 cm C) 5 cm D) 6 cm. **Answer: D** — Side = perimeter ÷ number of sides.
524. Smallest rotation mapping a regular 12-gon onto itself: A) 150° B) 30° C) 60° D) 360°. **Answer: B** — 360° divided by the order of symmetry.
525. Interior angle 150° at a vertex. Exterior angle there is: A) 150° B) 210° C) 30° D) 105°. **Answer: C** — Interior and exterior form a straight line.
526. A convex 7-gon split from one vertex gives how many triangles? A) 4 B) 6 C) 7 D) 5. **Answer: D** — Triangles = n−2, which gives the angle sum formula.
527. Interior angle sum of a 9-gon is: A) 630° B) 1260° C) 1620° D) 1440°. **Answer: B** — (n−2)×180° with n=9.
528. Each interior angle of a regular 10-gon is: A) 36° B) 144° C) 132° D) 156°. **Answer: B** — Sum 1440° divided by 10.
529. Each exterior angle of a regular 12-gon is: A) 30° B) 150° C) 40° D) 25°. **Answer: A** — 360° shared equally among n vertices.
530. Regular polygon exterior angle 45°. Number of sides: A) 8 B) 12 C) 6 D) 10. **Answer: A** — n=360/45=8.
531. Regular polygon interior angle 135°. Number of sides: A) 10 B) 7 C) 11 D) 8. **Answer: D** — Exterior=45°, n=360/45.
532. Interior sum is 1440°. Number of sides is: A) 12 B) 11 C) 10 D) 8. **Answer: C** — (n−2)=1440/180=8, so n=10.
533. Total diagonals of a 10-gon: A) 40 B) 32 C) 45 D) 35. **Answer: D** — n(n−3)/2=10×7/2=35.
534. Diagonals from one vertex of a 12-gon: A) 8 B) 11 C) 9 D) 12. **Answer: C** — Exclude itself and two neighbours: n−3.
535. Lines of symmetry of a regular 14-gon: A) 12 B) 21 C) 18 D) 14. **Answer: D** — Symmetry lines equal the number of sides.
536. Regular 8-gon, side 8 cm. Perimeter is: A) 64 cm B) 72 cm C) 56 cm D) 16 cm. **Answer: A** — P=8×8=64 cm.
537. Apothem 7 cm, perimeter 64 cm. Area of regular polygon: A) 224 cm² B) 448 cm² C) 71 cm² D) 96 cm². **Answer: A** — Area=½×apothem×perimeter.
538. Exterior angles 80°, 90°, 100°, 80°, x sum to 360°. x is: A) 30° B) 10° C) 170° D) 0°. **Answer: B** — Exterior angles always sum to 360°.
539. In floor pattern 4, how many squares (interior 90°) meet around a point with no gap? A) 4 B) 5 C) 3 D) 6. **Answer: A** — 360/90=4.
540. Which exterior angle cannot belong to a regular polygon? A) 40° B) 50° C) 45° D) 60°. **Answer: B** — 50° does not divide 360° evenly.

### Unit 7 - Congruency and Similarity
541. Side 5 cm becomes 10 cm. Scale factor is: A) 2 B) 1 C) 5 D) 3. **Answer: A** — k=10/5=2.
542. △ABC∼△DEF, AB=4, DE=12, BC=6. EF is: A) 12 B) 22 C) 24 D) 18. **Answer: D** — k=3, so multiply the corresponding side by 3.
543. Side ratio 1:2, small perimeter 20 cm. Big perimeter: A) 60 cm B) 20 cm C) 22 cm D) 40 cm. **Answer: D** — Perimeter ratio equals side ratio.
544. Area 6 cm² enlarged by scale factor 2. New area: A) 24 cm² B) 12 cm² C) 10 cm² D) 18 cm². **Answer: A** — Area multiplies by k².
545. Area ratio 16:49. Side ratio is: A) 4:49 B) 4:7 C) 7:4 D) 16:7. **Answer: B** — Square root of the area ratio.
546. A 3 m pole casts 4 m shadow; a building casts 20 m. Building height: A) 11 m B) 18 m C) 20 m D) 15 m. **Answer: D** — Similar triangles: height/shadow = 3/4.
547. Map scale 1:2000, distance 4 cm on map. Real distance: A) 8 m B) 80 m C) 800 m D) 80 cm. **Answer: B** — 4×2000 cm=80 m.
548. DE∥BC, AD=3, AB=9, DE=5. BC is: A) 15 B) 10 C) 20 D) 18. **Answer: A** — Ratio AD:AB=1:3, so BC=3×DE.
549. Which test proves triangles congruent? A) SAS B) SSA C) AAA D) Two sides. **Answer: A** — AAA fixes shape only; SSA is not a valid test.
550. Enlargement scale factor 3 sends angle 50° to: A) 25° B) 90° C) 50° D) 150°. **Answer: C** — Angles stay the same under enlargement.
551. Which pair of triangles is always similar? A) Equilateral triangles B) Isosceles triangles C) Rhombuses D) Rectangles. **Answer: A** — All angles are 60°, so shape is fixed.
552. Small area 5 cm², k=4 to big figure. Big area: A) 20 cm² B) 80 cm² C) 21 cm² D) 40 cm². **Answer: B** — Multiply area by k²=16.
553. Corresponding sides 8 and 12; small area 32. Big area is: A) 80 B) 56 C) 88 D) 72. **Answer: D** — k=3/2, area multiplies by k²=9/4.
554. Triangle angles 45° and 65°. Similar triangle's third angle: A) 135° B) 45° C) 65° D) 70°. **Answer: D** — Angles sum to 180° and similarity keeps them.
555. Plan scale 1:100, room 5 cm on plan. Real length: A) 5 m B) 50 m C) 500 m D) 5 cm. **Answer: A** — 5×100 cm=5 m.
556. Side ratio 2:4. Area ratio is: A) 2:4 B) 4:4 C) 4:16 D) 4:8. **Answer: C** — Square both parts of the side ratio.
557. Photo width 16 cm reduced by scale factor 1/4. New width: A) 12 cm B) 64 cm C) 8 cm D) 4 cm. **Answer: D** — Multiply by 1/4 for a reduction.
558. Triangles sides 4,5,6 and 8,10,12 are: A) Congruent B) Similar, k=2 C) Neither similar D) Similar, k=1/3. **Answer: B** — Each side of the second is double the first.
559. Side 6 cm becomes 18 cm. Scale factor is: A) 2 B) 6 C) 3 D) 4. **Answer: C** — k=18/6=3.
560. △ABC∼△DEF, AB=5, DE=15, BC=7. EF is: A) 26 B) 27 C) 21 D) 14. **Answer: C** — k=3, so multiply the corresponding side by 3.
561. Side ratio 1:3, small perimeter 24 cm. Big perimeter: A) 72 cm B) 27 cm C) 96 cm D) 36 cm. **Answer: A** — Perimeter ratio equals side ratio.
562. Area 8 cm² enlarged by scale factor 3. New area: A) 32 cm² B) 24 cm² C) 17 cm² D) 72 cm². **Answer: D** — Area multiplies by k².
563. Area ratio 25:64. Side ratio is: A) 5:8 B) 5:64 C) 25:8 D) 8:5. **Answer: A** — Square root of the area ratio.
564. A 3 m pole casts 4 m shadow; a building casts 24 m. Building height: A) 18 m B) 14 m C) 21 m D) 24 m. **Answer: A** — Similar triangles: height/shadow = 3/4.
565. Map scale 1:2000, distance 5 cm on map. Real distance: A) 1000 m B) 100 cm C) 10 m D) 100 m. **Answer: D** — 5×2000 cm=100 m.
566. DE∥BC, AD=4, AB=12, DE=6. BC is: A) 24 B) 21 C) 18 D) 12. **Answer: C** — Ratio AD:AB=1:3, so BC=3×DE.
567. Which condition does NOT prove congruence? A) AAA B) RHS C) ASA D) SSS. **Answer: A** — AAA gives similar triangles, not necessarily congruent.
568. Enlargement scale factor 3 sends angle 60° to: A) 60° B) 30° C) 180° D) 90°. **Answer: A** — Angles stay the same under enlargement.
569. Which pair of round shapes is always similar? A) All trapeziums B) All rectangles C) All circles D) All rhombuses. **Answer: C** — Circles differ only by radius, same shape.
570. Small area 8 cm², k=4 to big figure. Big area: A) 64 cm² B) 24 cm² C) 128 cm² D) 32 cm². **Answer: C** — Multiply area by k²=16.
571. Corresponding sides 8 and 16; small area 32. Big area is: A) 136 B) 128 C) 144 D) 112. **Answer: B** — k=2, area multiplies by k²=4.
572. Triangle angles 50° and 70°. Similar triangle's third angle: A) 60° B) 70° C) 130° D) 50°. **Answer: A** — Angles sum to 180° and similarity keeps them.
573. Plan scale 1:100, room 6 cm on plan. Real length: A) 6 cm B) 6 m C) 600 m D) 60 m. **Answer: B** — 6×100 cm=6 m.
574. Side ratio 3:5. Area ratio is: A) 6:10 B) 9:5 C) 9:25 D) 3:5. **Answer: C** — Square both parts of the side ratio.
575. Photo width 20 cm reduced by scale factor 1/4. New width: A) 80 cm B) 16 cm C) 5 cm D) 10 cm. **Answer: C** — Multiply by 1/4 for a reduction.
576. Triangles sides 5,6,7 and 10,12,14 are: A) Similar, k=2 B) Similar, k=1/3 C) Congruent D) Neither similar. **Answer: A** — Each side of the second is double the first.
577. Side 7 cm becomes 28 cm. Scale factor is: A) 3 B) 7 C) 4 D) 5. **Answer: C** — k=28/7=4.
578. △ABC∼△DEF, AB=6, DE=18, BC=8. EF is: A) 24 B) 16 C) 30 D) 31. **Answer: A** — k=3, so multiply the corresponding side by 3.
579. Side ratio 1:4, small perimeter 28 cm. Big perimeter: A) 56 cm B) 112 cm C) 140 cm D) 32 cm. **Answer: B** — Perimeter ratio equals side ratio.
580. Area 10 cm² enlarged by scale factor 4. New area: A) 40 cm² B) 26 cm² C) 50 cm² D) 160 cm². **Answer: D** — Area multiplies by k².
581. Area ratio 36:81. Side ratio is: A) 9:6 B) 6:81 C) 36:9 D) 6:9. **Answer: D** — Square root of the area ratio.
582. A 3 m pole casts 4 m shadow; a building casts 28 m. Building height: A) 17 m B) 28 m C) 21 m D) 24 m. **Answer: C** — Similar triangles: height/shadow = 3/4.
583. Map scale 1:2000, distance 6 cm on map. Real distance: A) 1200 m B) 12 m C) 120 m D) 120 cm. **Answer: C** — 6×2000 cm=120 m.
584. DE∥BC, AD=5, AB=15, DE=7. BC is: A) 21 B) 14 C) 24 D) 28. **Answer: A** — Ratio AD:AB=1:3, so BC=3×DE.
585. Two right triangles share hypotenuse and one leg. Test used: A) AAA B) SAS C) RHS D) SSA. **Answer: C** — Right angle, hypotenuse and side is the RHS test.
586. Enlargement scale factor 3 sends angle 70° to: A) 90° B) 35° C) 210° D) 70°. **Answer: D** — Angles stay the same under enlargement.
587. Which pair of quadrilaterals is always similar? A) All kites B) All rectangles C) All parallelograms D) All squares. **Answer: D** — Squares have equal angles and proportional sides.
588. Small area 11 cm², k=4 to big figure. Big area: A) 176 cm² B) 88 cm² C) 44 cm² D) 27 cm². **Answer: A** — Multiply area by k²=16.
589. Corresponding sides 8 and 20; small area 32. Big area is: A) 200 B) 184 C) 208 D) 216. **Answer: A** — k=5/2, area multiplies by k²=25/4.
590. Plan scale 1:100, room 7 cm on plan. Real length: A) 7 cm B) 7 m C) 70 m D) 700 m. **Answer: B** — 7×100 cm=7 m.
591. Side ratio 4:6. Area ratio is: A) 16:36 B) 8:12 C) 4:6 D) 16:6. **Answer: A** — Square both parts of the side ratio.
592. Photo width 24 cm reduced by scale factor 1/4. New width: A) 12 cm B) 20 cm C) 96 cm D) 6 cm. **Answer: D** — Multiply by 1/4 for a reduction.
593. Triangles sides 6,7,8 and 12,14,16 are: A) Congruent B) Similar, k=2 C) Neither similar D) Similar, k=1/3. **Answer: B** — Each side of the second is double the first.
594. Side 8 cm becomes 40 cm. Scale factor is: A) 8 B) 5 C) 4 D) 6. **Answer: B** — k=40/8=5.
595. △ABC∼△DEF, AB=7, DE=21, BC=9. EF is: A) 33 B) 34 C) 18 D) 27. **Answer: D** — k=3, so multiply the corresponding side by 3.
596. Side ratio 1:5, small perimeter 32 cm. Big perimeter: A) 160 cm B) 192 cm C) 80 cm D) 37 cm. **Answer: A** — Perimeter ratio equals side ratio.
597. Area 12 cm² enlarged by scale factor 5. New area: A) 300 cm² B) 60 cm² C) 72 cm² D) 37 cm². **Answer: A** — Area multiplies by k².
598. Area ratio 49:100. Side ratio is: A) 10:7 B) 7:100 C) 49:10 D) 7:10. **Answer: D** — Square root of the area ratio.
599. A 3 m pole casts 4 m shadow; a building casts 32 m. Building height: A) 24 m B) 32 m C) 27 m D) 20 m. **Answer: A** — Similar triangles: height/shadow = 3/4.
600. Map scale 1:2000, distance 7 cm on map. Real distance: A) 1400 m B) 140 m C) 14 m D) 140 cm. **Answer: B** — 7×2000 cm=140 m.
601. DE∥BC, AD=6, AB=18, DE=8. BC is: A) 27 B) 32 C) 24 D) 16. **Answer: C** — Ratio AD:AB=1:3, so BC=3×DE.
602. Which test needs the angle between the two sides? A) RHS B) AAS C) SAS D) SSS. **Answer: C** — In SAS the equal angle is included between the sides.
603. Enlargement scale factor 3 sends angle 80° to: A) 80° B) 90° C) 240° D) 40°. **Answer: A** — Angles stay the same under enlargement.
604. Which pair need not be similar? A) Circles B) Squares C) Rectangles D) Equilateral triangles. **Answer: C** — Rectangles can have different length-to-width ratios.
605. Small area 14 cm², k=4 to big figure. Big area: A) 56 cm² B) 112 cm² C) 224 cm² D) 30 cm². **Answer: C** — Multiply area by k²=16.
606. Corresponding sides 8 and 24; small area 32. Big area is: A) 296 B) 288 C) 272 D) 304. **Answer: B** — k=3, area multiplies by k²=9.
607. Triangle angles 60° and 80°. Similar triangle's third angle: A) 40° B) 120° C) 80° D) 60°. **Answer: A** — Angles sum to 180° and similarity keeps them.

### Unit 8 - Vectors in Two Dimensions
608. |⟨3,4⟩| equals: A) 12 B) 7 C) 5 D) 3. **Answer: C** — √(3²+4²)=5.
609. ⟨2,3⟩+⟨−1,4⟩ equals: A) ⟨1,1⟩ B) ⟨3,7⟩ C) ⟨2,7⟩ D) ⟨1,7⟩. **Answer: D** — Add matching components.
610. ⟨8,3⟩−⟨3,6⟩ equals: A) ⟨5,−3⟩ B) ⟨5,3⟩ C) ⟨11,9⟩ D) ⟨−5,−3⟩. **Answer: A** — Subtract matching components.
611. −2⟨2,−3⟩ equals: A) ⟨−4,−6⟩ B) ⟨−4,6⟩ C) ⟨0,−3⟩ D) ⟨4,6⟩. **Answer: B** — Multiply every component by the scalar.
612. ⟨3,2⟩·⟨2,−1⟩ equals: A) 0 B) 12 C) 4 D) 8. **Answer: C** — Multiply matching components and add.
613. Which vector is perpendicular to ⟨2,1⟩? A) ⟨1,−2⟩ B) ⟨2,1⟩ C) ⟨2,2⟩ D) ⟨1,2⟩. **Answer: A** — Dot product is zero for perpendicular vectors.
614. Unit vector in direction ⟨3,4⟩ is: A) ⟨3,4⟩ B) ⟨1,1⟩ C) ⟨3/5,4/5⟩ D) ⟨4/5,3/5⟩. **Answer: C** — Divide by the magnitude 5.
615. A(1,2), B(4,6). |AB| is: A) 8 B) 3 C) 7 D) 5. **Answer: D** — AB⃗=⟨3,4⟩, magnitude 5.
616. Midpoint of (0,4) and (6,10) is: A) (3,14) B) (6,7) C) (0,7) D) (3,7). **Answer: D** — Average the x-coordinates and y-coordinates.
617. Which quantity is a vector? A) Mass B) Displacement C) Distance D) Temperature. **Answer: B** — Displacement has size and direction.
618. Which vector is parallel to ⟨2,5⟩? (Choice set 1.) A) ⟨4,5⟩ B) ⟨5,2⟩ C) ⟨6,15⟩ D) ⟨2,10⟩. **Answer: C** — Parallel vectors are scalar multiples.
619. Forces ⟨3,0⟩ and ⟨0,4⟩. Resultant magnitude: A) 2 B) 12 C) 5 D) 7. **Answer: C** — Perpendicular components: use Pythagoras.
620. If a+b=⟨0,0⟩ and a=⟨3,−2⟩, then b is: A) ⟨0,0⟩ B) ⟨−3,2⟩ C) ⟨3,2⟩ D) ⟨3,−2⟩. **Answer: B** — b must be the opposite vector −a.
621. Position vectors a=⟨2,1⟩, b=⟨2,5⟩. Vector A to B: A) ⟨0,−4⟩ B) ⟨0,4⟩ C) ⟨2,5⟩ D) ⟨4,6⟩. **Answer: B** — Subtract position vectors: b−a.
622. Boat east 3 km/h, current north 4 km/h. Resultant speed: A) 7 km/h B) 12 km/h C) 5 km/h D) 1 km/h. **Answer: C** — Perpendicular velocities combine by Pythagoras.
623. ⟨−3,4⟩ means move: A) 3 left, 4 down B) 3 right, 4 up C) 3 left, 4 up D) 4 left, 3 up. **Answer: C** — Negative x is left; positive y is up.
624. ⟨2,m⟩ perpendicular to ⟨1,−2⟩. m equals: A) 4 B) −1 C) 3 D) 1. **Answer: D** — Dot: 2−2m=0, so m=1.
625. Distance between (0,0) and (3,4) is: A) 5 B) 9 C) 7 D) 3. **Answer: A** — Distance is the magnitude of the displacement vector.
626. |⟨6,8⟩| equals: A) 12 B) 8 C) 14 D) 10. **Answer: D** — √(6²+8²)=10.
627. ⟨3,3⟩+⟨−2,5⟩ equals: A) ⟨1,0⟩ B) ⟨5,8⟩ C) ⟨3,8⟩ D) ⟨1,8⟩. **Answer: D** — Add matching components.
628. ⟨9,4⟩−⟨4,7⟩ equals: A) ⟨−5,−3⟩ B) ⟨11,9⟩ C) ⟨5,−3⟩ D) ⟨5,3⟩. **Answer: C** — Subtract matching components.
629. −3⟨3,−3⟩ equals: A) ⟨9,9⟩ B) ⟨−9,9⟩ C) ⟨−9,−9⟩ D) ⟨0,−3⟩. **Answer: B** — Multiply every component by the scalar.
630. ⟨4,2⟩·⟨2,−2⟩ equals: A) 8 B) 12 C) 4 D) 0. **Answer: C** — Multiply matching components and add.
631. Which vector is perpendicular to ⟨3,1⟩? A) ⟨2,2⟩ B) ⟨1,3⟩ C) ⟨3,1⟩ D) ⟨1,−3⟩. **Answer: D** — Dot product is zero for perpendicular vectors.
632. Unit vector in direction ⟨6,8⟩ is: A) ⟨1,1⟩ B) ⟨6,8⟩ C) ⟨3/5,4/5⟩ D) ⟨4/5,3/5⟩. **Answer: C** — Divide by the magnitude 10.
633. A(2,2), B(8,10). |AB| is: A) 10 B) 13 C) 14 D) 8. **Answer: A** — AB⃗=⟨6,8⟩, magnitude 10.
634. Midpoint of (2,4) and (8,10) is: A) (5,7) B) (2,7) C) (5,14) D) (8,7). **Answer: A** — Average the x-coordinates and y-coordinates.
635. Which quantity is a scalar? A) Acceleration B) Speed C) Force D) Velocity. **Answer: B** — Speed has size only; velocity adds direction.
636. Which vector is parallel to ⟨2,5⟩? (Choice set 2.) A) ⟨4,5⟩ B) ⟨2,10⟩ C) ⟨8,20⟩ D) ⟨5,2⟩. **Answer: C** — Parallel vectors are scalar multiples.
637. Forces ⟨6,0⟩ and ⟨0,8⟩. Resultant magnitude: A) 12 B) 14 C) 7 D) 10. **Answer: D** — Perpendicular components: use Pythagoras.
638. If a+b=⟨0,0⟩ and a=⟨4,−2⟩, then b is: A) ⟨0,0⟩ B) ⟨−4,2⟩ C) ⟨4,−2⟩ D) ⟨4,2⟩. **Answer: B** — b must be the opposite vector −a.
639. Position vectors a=⟨3,1⟩, b=⟨3,6⟩. Vector A to B: A) ⟨0,5⟩ B) ⟨3,6⟩ C) ⟨6,7⟩ D) ⟨0,−5⟩. **Answer: A** — Subtract position vectors: b−a.
640. Boat east 6 km/h, current north 8 km/h. Resultant speed: A) 14 km/h B) 2 km/h C) 10 km/h D) 48 km/h. **Answer: C** — Perpendicular velocities combine by Pythagoras.
641. ⟨−4,5⟩ means move: A) 4 left, 5 down B) 4 right, 5 up C) 5 left, 4 up D) 4 left, 5 up. **Answer: D** — Negative x is left; positive y is up.
642. ⟨3,m⟩ perpendicular to ⟨1,−3⟩. m equals: A) 4 B) 1 C) 8 D) −1. **Answer: B** — Dot: 3−3m=0, so m=1.
643. Distance between (0,0) and (6,8) is: A) 10 B) 8 C) 14 D) 17. **Answer: A** — Distance is the magnitude of the displacement vector.
644. |⟨5,12⟩| equals: A) 13 B) 17 C) 15 D) 11. **Answer: A** — √(5²+12²)=13.
645. ⟨4,3⟩+⟨−3,6⟩ equals: A) ⟨1,−1⟩ B) ⟨1,9⟩ C) ⟨4,9⟩ D) ⟨7,9⟩. **Answer: B** — Add matching components.
646. ⟨10,5⟩−⟨5,8⟩ equals: A) ⟨11,9⟩ B) ⟨−5,−3⟩ C) ⟨5,−3⟩ D) ⟨5,3⟩. **Answer: C** — Subtract matching components.
647. −4⟨4,−3⟩ equals: A) ⟨−16,−12⟩ B) ⟨16,12⟩ C) ⟨0,−3⟩ D) ⟨−16,12⟩. **Answer: D** — Multiply every component by the scalar.
648. ⟨5,2⟩·⟨2,−3⟩ equals: A) 0 B) 8 C) 12 D) 4. **Answer: D** — Multiply matching components and add.
649. Which vector is perpendicular to ⟨4,1⟩? A) ⟨1,−4⟩ B) ⟨1,4⟩ C) ⟨2,2⟩ D) ⟨4,1⟩. **Answer: A** — Dot product is zero for perpendicular vectors.
650. Unit vector in direction ⟨5,12⟩ is: A) ⟨5/13,12/13⟩ B) ⟨1,1⟩ C) ⟨12/13,5/13⟩ D) ⟨5,12⟩. **Answer: A** — Divide by the magnitude 13.
651. A(3,2), B(8,14). |AB| is: A) 11 B) 13 C) 16 D) 17. **Answer: B** — AB⃗=⟨5,12⟩, magnitude 13.
652. Midpoint of (4,4) and (10,10) is: A) (10,7) B) (7,7) C) (7,14) D) (4,7). **Answer: B** — Average the x-coordinates and y-coordinates.
653. A car travels 60 km/h north. This is: A) Velocity B) Mass C) Distance D) Speed. **Answer: A** — Size with direction makes it velocity, a vector.
654. Which vector is parallel to ⟨2,5⟩? (Choice set 3.) A) ⟨4,5⟩ B) ⟨2,10⟩ C) ⟨5,2⟩ D) ⟨10,25⟩. **Answer: D** — Parallel vectors are scalar multiples.
655. Forces ⟨5,0⟩ and ⟨0,12⟩. Resultant magnitude: A) 15 B) 13 C) 17 D) 10. **Answer: B** — Perpendicular components: use Pythagoras.
656. If a+b=⟨0,0⟩ and a=⟨5,−2⟩, then b is: A) ⟨5,2⟩ B) ⟨0,0⟩ C) ⟨5,−2⟩ D) ⟨−5,2⟩. **Answer: D** — b must be the opposite vector −a.
657. Position vectors a=⟨4,1⟩, b=⟨4,7⟩. Vector A to B: A) ⟨4,7⟩ B) ⟨0,6⟩ C) ⟨8,8⟩ D) ⟨0,−6⟩. **Answer: B** — Subtract position vectors: b−a.
658. Boat east 5 km/h, current north 12 km/h. Resultant speed: A) 17 km/h B) 60 km/h C) 13 km/h D) 7 km/h. **Answer: C** — Perpendicular velocities combine by Pythagoras.
659. ⟨−5,6⟩ means move: A) 6 left, 5 up B) 5 left, 6 down C) 5 right, 6 up D) 5 left, 6 up. **Answer: D** — Negative x is left; positive y is up.
660. ⟨4,m⟩ perpendicular to ⟨1,−4⟩. m equals: A) −1 B) 1 C) 5 D) 4. **Answer: B** — Dot: 4−4m=0, so m=1.
661. Distance between (0,0) and (5,12) is: A) 17 B) 20 C) 13 D) 11. **Answer: C** — Distance is the magnitude of the displacement vector.
662. |⟨8,15⟩| equals: A) 15 B) 23 C) 19 D) 17. **Answer: D** — √(8²+15²)=17.
663. ⟨5,3⟩+⟨−4,7⟩ equals: A) ⟨5,10⟩ B) ⟨9,10⟩ C) ⟨1,10⟩ D) ⟨1,−2⟩. **Answer: C** — Add matching components.
664. ⟨11,6⟩−⟨6,9⟩ equals: A) ⟨5,−3⟩ B) ⟨11,9⟩ C) ⟨5,3⟩ D) ⟨−5,−3⟩. **Answer: A** — Subtract matching components.
665. −5⟨5,−3⟩ equals: A) ⟨−25,15⟩ B) ⟨25,15⟩ C) ⟨−25,−15⟩ D) ⟨0,−3⟩. **Answer: A** — Multiply every component by the scalar.
666. Which vector is perpendicular to ⟨5,1⟩? A) ⟨5,1⟩ B) ⟨1,5⟩ C) ⟨2,2⟩ D) ⟨1,−5⟩. **Answer: D** — Dot product is zero for perpendicular vectors.
667. Unit vector in direction ⟨8,15⟩ is: A) ⟨8,15⟩ B) ⟨1,1⟩ C) ⟨8/17,15/17⟩ D) ⟨15/17,8/17⟩. **Answer: C** — Divide by the magnitude 17.
668. A(4,2), B(12,17). |AB| is: A) 17 B) 15 C) 23 D) 20. **Answer: A** — AB⃗=⟨8,15⟩, magnitude 17.
669. Midpoint of (6,4) and (12,10) is: A) (12,7) B) (9,14) C) (9,7) D) (6,7). **Answer: C** — Average the x-coordinates and y-coordinates.
670. Which quantity needs direction to be complete? A) Force B) Energy C) Length D) Time. **Answer: A** — A force acts in a particular direction.
671. Which vector is parallel to ⟨2,5⟩? (Choice set 4.) A) ⟨5,2⟩ B) ⟨12,30⟩ C) ⟨2,10⟩ D) ⟨4,5⟩. **Answer: B** — Parallel vectors are scalar multiples.
672. Forces ⟨8,0⟩ and ⟨0,15⟩. Resultant magnitude: A) 17 B) 14 C) 19 D) 23. **Answer: A** — Perpendicular components: use Pythagoras.
673. If a+b=⟨0,0⟩ and a=⟨6,−2⟩, then b is: A) ⟨6,2⟩ B) ⟨0,0⟩ C) ⟨6,−2⟩ D) ⟨−6,2⟩. **Answer: D** — b must be the opposite vector −a.
674. Position vectors a=⟨5,1⟩, b=⟨5,8⟩. Vector A to B: A) ⟨10,9⟩ B) ⟨0,7⟩ C) ⟨5,8⟩ D) ⟨0,−7⟩. **Answer: B** — Subtract position vectors: b−a.

### Unit 9 - Statistics and Probability
675. Mean of 6, 8, 10, 12 is: A) 11 B) 9 C) 7 D) 13. **Answer: B** — Sum 36 divided by 4.
676. Median of 3, 7, 9, 13, 15 is: A) 13 B) 7 C) 9 D) 5. **Answer: C** — Middle value after ordering.
677. Median of 4, 6, 10, 12 is: A) 12 B) 6 C) 10 D) 8. **Answer: D** — Average the two middle values.
678. Mode of 5,7,5,9,7,5 is: A) 5 B) 9 C) 7 D) 3. **Answer: A** — 5 appears most often, 3 times.
679. 15 occurs twice, 25 occurs 3 times. Mean is: A) 21 B) 26 C) 19 D) 16. **Answer: A** — Weighted mean: total divided by 5.
680. Pie chart: 45 of 180 students. Sector angle is: A) 60° B) 90° C) 45° D) 120°. **Answer: B** — 45/180×360°=90°.
681. Class mark of 20–29 is: A) 24.5 B) 29 C) 25 D) 20. **Answer: A** — Midpoint of the class interval.
682. Bag: 4 red, 6 blue. P(red) is: A) 1/10 B) 2/5 C) 1/2 D) 2/3. **Answer: B** — Favourable 4 out of 10 total.
683. Fair die: P(number at least 5) is: A) 1/6 B) 5/6 C) 1/3 D) 1/2. **Answer: C** — Outcomes 5 to 6 are 2 of 6.
684. P(not E)=0.25. P(E) is: A) 1.25 B) 0.75 C) 0.25 D) 0. **Answer: B** — P(E)=1−P(not E).
685. P(A)=0.5, P(B)=0.3, P(A∩B)=0.1. P(A∪B) is: A) 0.8 B) 0.6 C) 0.7 D) 0.5. **Answer: C** — Add probabilities, subtract the overlap.
686. Two coins: P(exactly one head) is: A) 3/4 B) 1/2 C) 1 D) 1/4. **Answer: B** — HT and TH are 2 of 4 equally likely outcomes.
687. 30 students, mean mark 60. Total marks: A) 1770 B) 1830 C) 1900 D) 1800. **Answer: D** — Total = mean × number of students.
688. Which value cannot be a probability? A) 1 B) 1.2 C) 0.5 D) 0. **Answer: B** — Probability must lie between 0 and 1.
689. Four numbers mean 10; three are 7,9,11. Fourth is: A) 11 B) 17 C) 9 D) 13. **Answer: D** — Total needed 40; subtract the known sum.
690. One card from 52: P(ace) is: A) 1/52 B) 1/4 C) 4/13 D) 1/13. **Answer: D** — There are 4 aces in 52 cards: 4/52=1/13.
691. Most workers earn about 5,000 birr but one earns 200,000 birr. Which average best shows typical pay? A) Mean B) Total C) Median D) Range. **Answer: C** — Median resists extreme values; mean is pulled.
692. Frequencies 6, 9, 5. Cumulative frequency after second class: A) 6 B) 15 C) 20 D) 18. **Answer: B** — Add the first two frequencies.
693. Mean of 8, 10, 12, 14 is: A) 15 B) 9 C) 11 D) 13. **Answer: C** — Sum 44 divided by 4.
694. Median of 4, 9, 11, 16, 18 is: A) 15 B) 9 C) 7 D) 11. **Answer: D** — Middle value after ordering.
695. Median of 6, 8, 12, 14 is: A) 14 B) 12 C) 8 D) 10. **Answer: D** — Average the two middle values.
696. Mode of 8,10,8,12,10,8 is: A) 12 B) 8 C) 6 D) 10. **Answer: B** — 8 appears most often, 3 times.
697. 20 occurs twice, 30 occurs 3 times. Mean is: A) 24 B) 31 C) 26 D) 21. **Answer: C** — Weighted mean: total divided by 5.
698. Pie chart: 60 of 180 students. Sector angle is: A) 60° B) 75° C) 150° D) 120°. **Answer: D** — 60/180×360°=120°.
699. Class mark of 30–39 is: A) 30 B) 39 C) 35 D) 34.5. **Answer: D** — Midpoint of the class interval.
700. Bag: 5 red, 5 blue. P(red) is: A) 1 B) 1/10 C) 1/2 D) 2/5. **Answer: C** — Favourable 5 out of 10 total.
701. Fair die: P(number at least 4) is: A) 1/3 B) 2/3 C) 1/6 D) 1/2. **Answer: D** — Outcomes 4 to 6 are 3 of 6.
702. P(not E)=0.4. P(E) is: A) 0.4 B) 0 C) 0.6 D) 1.4. **Answer: C** — P(E)=1−P(not E).
703. P(A)=0.6, P(B)=0.3, P(A∩B)=0.1. P(A∪B) is: A) 0.6 B) 0.9 C) 0.7 D) 0.8. **Answer: D** — Add probabilities, subtract the overlap.
704. Two coins: P(both heads) is: A) 1 B) 1/4 C) 3/4 D) 1/2. **Answer: B** — Only HH of 4 outcomes; 1/2×1/2=1/4.
705. 35 students, mean mark 62. Total marks: A) 2205 B) 2135 C) 2270 D) 2170. **Answer: D** — Total = mean × number of students.
706. Which of these cannot be a probability? A) 0.25 B) 0 C) −0.1 D) 0.9. **Answer: C** — Probability cannot be negative.
707. Four numbers mean 12; three are 9,11,13. Fourth is: A) 15 B) 19 C) 13 D) 11. **Answer: A** — Total needed 48; subtract the known sum.
708. One card from 52: P(king) is: A) 1/52 B) 4/13 C) 1/13 D) 1/4. **Answer: C** — There are 4 kings in 52 cards: 4/52=1/13.
709. Nine students score near 60 and one scores 100. Which average is least pulled by the top score? A) Range B) Total C) Mean D) Median. **Answer: D** — Median resists extreme values; mean is pulled.
710. Frequencies 7, 11, 6. Cumulative frequency after second class: A) 24 B) 21 C) 18 D) 7. **Answer: C** — Add the first two frequencies.
711. Mean of 10, 12, 14, 16 is: A) 11 B) 15 C) 17 D) 13. **Answer: D** — Sum 52 divided by 4.
712. Median of 5, 11, 13, 19, 21 is: A) 9 B) 13 C) 17 D) 11. **Answer: B** — Middle value after ordering.
713. Median of 8, 10, 14, 16 is: A) 12 B) 14 C) 16 D) 10. **Answer: A** — Average the two middle values.
714. Mode of 11,13,11,15,13,11 is: A) 13 B) 15 C) 9 D) 11. **Answer: D** — 11 appears most often, 3 times.
715. 25 occurs twice, 35 occurs 3 times. Mean is: A) 29 B) 31 C) 36 D) 26. **Answer: B** — Weighted mean: total divided by 5.
716. Pie chart: 75 of 180 students. Sector angle is: A) 90° B) 150° C) 180° D) 75°. **Answer: B** — 75/180×360°=150°.
717. Class mark of 40–49 is: A) 45 B) 49 C) 44.5 D) 40. **Answer: C** — Midpoint of the class interval.
718. Bag: 6 red, 4 blue. P(red) is: A) 3/10 B) 1/10 C) 3/2 D) 3/5. **Answer: D** — Favourable 6 out of 10 total.
719. Fair die: P(number at least 3) is: A) 5/6 B) 2/3 C) 1/2 D) 1/3. **Answer: B** — Outcomes 3 to 6 are 4 of 6.
720. P(not E)=0.65. P(E) is: A) 0 B) 0.65 C) 0.35 D) 1.65. **Answer: C** — P(E)=1−P(not E).
721. P(A)=0.4, P(B)=0.3, P(A∩B)=0.1. P(A∪B) is: A) 0.4 B) 0.7 C) 0.5 D) 0.6. **Answer: D** — Add probabilities, subtract the overlap.
722. Two coins: P(at least one head) is: A) 1/2 B) 3/4 C) 1 D) 1/4. **Answer: B** — All except TT: 3 of 4 outcomes.
723. 40 students, mean mark 64. Total marks: A) 2520 B) 2560 C) 2660 D) 2600. **Answer: B** — Total = mean × number of students.
724. Which fraction cannot be a probability? A) 5/4 B) 1/4 C) 1 D) 3/4. **Answer: A** — 5/4 is greater than 1.
725. Four numbers mean 14; three are 11,13,15. Fourth is: A) 21 B) 17 C) 15 D) 13. **Answer: B** — Total needed 56; subtract the known sum.
726. One card from 52: P(queen) is: A) 1/52 B) 1/4 C) 4/13 D) 1/13. **Answer: D** — There are 4 queens in 52 cards: 4/52=1/13.
727. House prices in a street are similar except one mansion. Which average best shows a typical price? A) Total B) Range C) Mean D) Median. **Answer: D** — Median resists extreme values; mean is pulled.
728. Frequencies 8, 13, 7. Cumulative frequency after second class: A) 8 B) 28 C) 21 D) 24. **Answer: C** — Add the first two frequencies.
729. Mean of 12, 14, 16, 18 is: A) 17 B) 13 C) 15 D) 19. **Answer: C** — Sum 60 divided by 4.
730. Median of 6, 13, 15, 22, 24 is: A) 15 B) 13 C) 19 D) 11. **Answer: A** — Middle value after ordering.
731. Median of 10, 12, 16, 18 is: A) 14 B) 12 C) 16 D) 18. **Answer: A** — Average the two middle values.
732. Mode of 14,16,14,18,16,14 is: A) 16 B) 14 C) 12 D) 18. **Answer: B** — 14 appears most often, 3 times.
733. 30 occurs twice, 40 occurs 3 times. Mean is: A) 34 B) 31 C) 41 D) 36. **Answer: D** — Weighted mean: total divided by 5.
734. Pie chart: 90 of 180 students. Sector angle is: A) 105° B) 180° C) 210° D) 90°. **Answer: B** — 90/180×360°=180°.
735. Class mark of 50–59 is: A) 54.5 B) 50 C) 55 D) 59. **Answer: A** — Midpoint of the class interval.
736. Bag: 7 red, 3 blue. P(red) is: A) 1/10 B) 1/5 C) 7/3 D) 7/10. **Answer: D** — Favourable 7 out of 10 total.
737. Fair die: P(number at least 2) is: A) 1 B) 2/3 C) 5/6 D) 1/6. **Answer: C** — Outcomes 2 to 6 are 5 of 6.
738. P(not E)=0.8. P(E) is: A) 0.8 B) 0 C) 0.2 D) 1.8. **Answer: C** — P(E)=1−P(not E).
739. P(A)=0.7, P(B)=0.3, P(A∩B)=0.1. P(A∪B) is: A) 0.9 B) 0.8 C) 1.0 D) 0.7. **Answer: A** — Add probabilities, subtract the overlap.
740. A coin and a die: P(head and a six) is: A) 2/3 B) 1/12 C) 1/6 D) 1/2. **Answer: B** — Independent: 1/2×1/6=1/12.
741. 45 students, mean mark 66. Total marks: A) 2970 B) 3015 C) 2925 D) 3070. **Answer: A** — Total = mean × number of students.

### Unit 5 - Introduction to Trigonometry - Official Topics Added
742. What is angle of elevation? A) The angle upward from the horizontal to an object above eye level. B) The angle downward from the horizontal to an object below eye level. C) Using sine, cosine and tangent to find heights and distances. D) The angle upward from the horizontal to an object above eye level. — **Answer: A** The angle upward from the horizontal to an object above eye level.
743. Which example best shows angle of elevation? A) tan of the elevation angle equals height divided by distance. B) Looking up at the top of a school building gives an angle of elevation. C) From a hill, looking down at a river gives an angle of depression. D) Looking up at the top of a school building gives an angle of elevation. — **Answer: D** Looking up at the top of a school building gives an angle of elevation.
744. Which statement about angle of elevation is correct? A) Angle of elevation is measured downward from horizontal. B) Angle of depression is measured upward from horizontal. C) Trigonometry cannot find a height without climbing. D) The angle upward from the horizontal to an object above eye level. — **Answer: D** The angle upward from the horizontal to an object above eye level.
745. What is angle of depression? A) The angle downward from the horizontal to an object below eye level. B) Using sine, cosine and tangent to find heights and distances. C) The angle upward from the horizontal to an object above eye level. D) The angle downward from the horizontal to an object below eye level. — **Answer: A** The angle downward from the horizontal to an object below eye level.
746. Which example best shows angle of depression? A) The angle inside a triangle at its top vertex. B) From a hill, looking down at a river gives an angle of depression. C) tan of the elevation angle equals height divided by distance. D) From a hill, looking down at a river gives an angle of depression. — **Answer: D** From a hill, looking down at a river gives an angle of depression.
747. Which statement about angle of depression is correct? A) Angle of depression is measured upward from horizontal. B) Trigonometry cannot find a height without climbing. C) The angle downward from the horizontal to an object below eye level. D) Angle of elevation is measured downward from horizontal. — **Answer: C** The angle downward from the horizontal to an object below eye level.
748. What is trigonometric applications? A) The angle upward from the horizontal to an object above eye level. B) The angle downward from the horizontal to an object below eye level. C) Using sine, cosine and tangent to find heights and distances. D) Using sine, cosine and tangent to find heights and distances. — **Answer: C** Using sine, cosine and tangent to find heights and distances.
749. Which example best shows trigonometric applications? A) The angle inside a triangle at its top vertex. B) tan of the elevation angle equals height divided by distance. C) tan of the elevation angle equals height divided by distance. D) Looking up at the top of a school building gives an angle of elevation. — **Answer: B** The angle inside a triangle at its top vertex.
750. Which statement about trigonometric applications is correct? A) Trigonometry cannot find a height without climbing. B) Angle of elevation is measured downward from horizontal. C) Angle of depression is measured upward from horizontal. D) Using sine, cosine and tangent to find heights and distances. — **Answer: D** Using sine, cosine and tangent to find heights and distances.

## Sources

- Mathematics Student Textbook, Grade 9, Federal Democratic Republic of Ethiopia, Ministry of Education (August 2023). https://www.scribd.com/document/679464664/G9-Mathematics
- Unit and section coverage audited against the official student textbook table of contents at the source above. Notes, flashcards and MCQs in this pack are original study material based on that coverage, not copied textbook text.

