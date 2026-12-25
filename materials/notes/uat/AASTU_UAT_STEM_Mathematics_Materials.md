# AASTU/ASTU UAT STEM Mathematics and Advanced Reasoning

Original Temhro study material for Ethiopian science and technology university entrance. Written in simple plain English. All questions below are original practice questions, based on the topic coverage and difficulty described in the Sources section.

## How this test area works

Public guides describe two related routes. The joint AASTU/ASTU entrance test for natural-science applicants is drawn from the Grade 9 to 12 syllabus in Biology, Chemistry, Physics, Mathematics and English. The broader Undergraduate Admission Test (UAT) format used in Ethiopian university admission is described as 100 multiple-choice questions: 55 verbal reasoning and 45 quantitative reasoning, covering heart of algebra, problem-solving and data analysis, transition to advanced math, and additional topics such as geometry and graph interpretation. Always check the official AASTU/ASTU announcement for your year, because format and weighting can change.

Strategy: answer easy questions first, estimate before calculating, watch units, and never leave a question blank if there is no penalty announced. For calculation questions, the wrong options are usually the result of one common mistake, so re-check signs, fractions and percentage bases.

Existing Temhro assets checked (text only): `uat_quantitative_reasoning.json` (371 items) and `uat_verbal_reasoning.json` (910 items) in the app assets. This file adds subject-mathematics depth (trigonometry, calculus, vectors/matrices, sequences) plus advanced reasoning, which those aptitude sets cover only lightly.

## 1. Algebra

Key ideas: keep both sides balanced; isolate the unknown; factor before cancelling; check answers by substitution.

- Linear: ax + b = c gives x = (c - b)/a. Example: 3x + 5 = 20, so 3x = 15 and x = 5.
- Quadratics: x^2 + bx + c = (x + p)(x + q) where p + q = b and pq = c. Quadratic formula: x = [-b +/- sqrt(b^2 - 4ac)]/(2a). Example: x^2 - 5x + 6 = 0 factors as (x - 2)(x - 3) = 0, so x = 2 or 3.
- Exponents: x^m x^n = x^(m+n); x^m / x^n = x^(m-n); (x^m)^n = x^(mn); x^0 = 1 (x != 0); x^(-n) = 1/x^n.
- Logarithms: log_b(x) = y means b^y = x. log(ab) = log a + log b; log(a/b) = log a - log b; log(a^n) = n log a. Example: log_2(32) = 5 because 2^5 = 32.
- Percentages: new = old x (1 + rate). Percentage change = change/original x 100. Trap: a 20% rise then 20% fall does not return to the start (100 -> 120 -> 96).
- Ratio a:b means a parts and b parts; one part = total/(a + b).
- Inequalities: dividing by a negative number reverses the sign. Example: -2x > 6 gives x < -3.
- Absolute value: |x - a| = d means x = a + d or x = a - d.
- Systems: add or subtract equations to eliminate one unknown.

## 2. Functions

A function gives exactly one output for each input. f(a) means substitute a for x.

- Domain: values x may take. Avoid division by zero and square roots of negatives. Example: f(x) = sqrt(x - 2) needs x >= 2.
- Range: values the output can take. Example: y = x^2 + 3 has range y >= 3.
- Composition: f(g(x)) means do g first, then f. Example: f(x) = 2x + 1, g(x) = x - 3, so f(g(5)) = f(2) = 5.
- Inverse f^-1 undoes f; swap x and y and solve. Graph of inverse reflects in y = x. Example: f(x) = 3x + 2, inverse is (x - 2)/3.
- One-to-one functions pass the horizontal line test and have inverses.
- Parabola y = a(x - h)^2 + c: vertex (h, c); opens up if a > 0, down if a < 0.
- Exponential y = a b^x grows if b > 1, decays if 0 < b < 1. Doubling multiplies by 2 each period.
- Graphs: y = f(x) + c shifts up c; y = f(x - c) shifts right c; y = -f(x) reflects in the x-axis.

## 3. Trigonometry

In a right triangle: sin = opposite/hypotenuse, cos = adjacent/hypotenuse, tan = opposite/adjacent (SOH CAH TOA).

- Identity: sin^2 A + cos^2 A = 1; tan A = sin A / cos A.
- Special angles: sin 30 = 1/2, cos 30 = sqrt(3)/2, tan 45 = 1, sin 60 = sqrt(3)/2, cos 60 = 1/2.
- Radians: 180 degrees = pi radians. Multiply degrees by pi/180.
- Example: ladder 10 m at 60 degrees to ground reaches height 10 sin 60 = 5sqrt(3) m, about 8.66 m.
- Sine rule: a/sin A = b/sin B = c/sin C. Cosine rule: c^2 = a^2 + b^2 - 2ab cos C.
- Signs by quadrant (ASTC): All positive in Q1, Sine in Q2, Tangent in Q3, Cosine in Q4.

## 4. Geometry and Coordinate Geometry

- Triangle angles sum to 180 degrees; exterior angle equals sum of opposite interior angles.
- Pythagoras: a^2 + b^2 = c^2 for right triangles. Common triples: 3-4-5, 5-12-13, 8-15-17.
- Circle: area pi r^2, circumference 2pi r, arc length = (angle/360) x 2pi r, sector area = (angle/360) x pi r^2.
- Similar shapes: lengths scale by k, areas by k^2, volumes by k^3.
- Polygon interior angle sum: (n - 2) x 180 degrees.
- Slope m = (y2 - y1)/(x2 - x1); parallel lines have equal slopes; perpendicular slopes multiply to -1.
- Distance between points: sqrt((x2 - x1)^2 + (y2 - y1)^2). Midpoint: average of coordinates.
- Circle equation: (x - h)^2 + (y - c)^2 = r^2, centre (h, c), radius r.
- Example: distance from (0,0) to (6,8) is sqrt(36 + 64) = 10.

## 5. Sequences and Series

- Arithmetic: constant difference d. Term n: a_n = a + (n - 1)d. Sum: S_n = n/2 [2a + (n - 1)d] = n/2 (first + last).
- Example: 3, 7, 11, ... term 10 is 3 + 9 x 4 = 39.
- Geometric: constant ratio r. Term n: a_n = a r^(n-1). Sum: S_n = a(r^n - 1)/(r - 1).
- Infinite geometric sum exists only if |r| < 1: S = a/(1 - r). Example: 8 + 4 + 2 + ... = 8/(1 - 1/2) = 16.
- Sigma notation means add the expression for each index value.
- Reasoning sequences: check differences, then differences of differences, ratios, squares and alternating patterns.

## 6. Calculus Basics: Limits, Derivatives, Integrals

- Limit: the value f(x) approaches. Factor and cancel removable problems. Example: lim x->2 (x^2 - 4)/(x - 2) = lim (x + 2) = 4.
- Limits at infinity: compare highest powers; equal degrees give ratio of leading coefficients.
- Derivative = slope of tangent = rate of change. Power rule: d/dx x^n = n x^(n-1).
- Standard derivatives: sin x -> cos x; cos x -> -sin x; e^x -> e^x; ln x -> 1/x; tan x -> sec^2 x.
- Chain rule: derivative of f(g(x)) is f'(g(x)) x g'(x). Example: d/dx (x + 2)^3 = 3(x + 2)^2.
- Product rule: (uv)' = u'v + uv'. Quotient rule: (u/v)' = (u'v - uv')/v^2.
- Increasing where f' > 0, decreasing where f' < 0; stationary points where f' = 0.
- Integral reverses differentiation: integral x^n dx = x^(n+1)/(n+1) + C (n != -1).
- Definite integral = signed area under curve. Example: integral 0 to 3 of x dx = [x^2/2] = 9/2.
- Optimisation: write quantity in one variable, differentiate, set to zero, check it is max or min.

## 7. Vectors and Matrices

- Vector (a, b): magnitude sqrt(a^2 + b^2); add componentwise; scalar multiple scales each component.
- Dot product: (a,b) . (c,d) = ac + bd = |u||v| cos(angle). Perpendicular means dot product 0.
- Example: (3,4) has magnitude 5; (1,2).(3,4) = 3 + 8 = 11.
- Area of parallelogram from sides u, v is |u_x v_y - u_y v_x| (determinant size).
- Matrix multiplication: row times column. AB is usually not BA.
- Determinant of [[a,b],[c,d]] is ad - bc. If determinant is 0, no inverse.
- Inverse of 2x2: 1/(ad - bc) [[d,-b],[-c,a]].
- Solve systems with matrices or elimination; check by substitution.

## 8. Probability and Statistics

- Probability = favourable / total (equally likely). Always between 0 and 1.
- Complement: P(not A) = 1 - P(A). "At least one" usually uses complement.
- Independent events: P(A and B) = P(A) P(B). Mutually exclusive: P(A or B) = P(A) + P(B).
- Conditional: P(A given B) restricts sample space to B.
- Combinations C(n,r) = n!/(r!(n-r)!) when order does not matter; permutations P(n,r) = n!/(n-r)! when order matters.
- Mean = sum/count; median = middle ordered value; mode = most frequent; range = max - min.
- Variance = average squared deviation from mean; standard deviation = sqrt(variance).
- Expected value = sum of (value x probability). Example: die paying 60 birr on a 6 has expected payout 60/6 = 10 birr.
- Data questions: read axis labels and units first; percent of a subgroup is not percent of the whole.

## 9. Advanced Reasoning and Logic

- Implication "if P then Q": contrapositive "if not Q then not P" is equivalent. Converse "if Q then P" is not guaranteed.
- Negation of "all" is "at least one not"; negation of "some" is "none".
- Sets: union = in either; intersection = in both; Venn diagrams prevent double counting: |A union B| = |A| + |B| - |A cap B|.
- Pigeonhole: more items than boxes forces a shared box.
- Parity: even + even = even; odd + odd = even; even x anything = even.
- Work/rate: rate = work/time; combined rates add. Speed = distance/time; average speed = total distance/total time (not average of speeds unless times equal).
- Age problems: age difference stays constant.
- Pattern questions: test differences, ratios, squares, primes and alternating rules before guessing.
- Data sufficiency style: ask what information is actually needed; extra numbers may be distractors.


## Quick Revision Map (audit update)

Unit coverage in this file after audit (flashcards / MCQs). Use it to plan revision: weak units first, then mixed timed practice.

- 1. Algebra: 167 flashcards, 266 MCQs
- 2. Functions: 60 flashcards, 80 MCQs
- 3. Trigonometry: 66 flashcards, 101 MCQs
- 4. Geometry and Coordinate Geometry: 20 flashcards, 71 MCQs
- 5. Sequences and Series: 30 flashcards, 50 MCQs
- 6. Calculus Basics: Limits, Derivatives, Integrals: 40 flashcards, 60 MCQs
- 7. Vectors and Matrices: 46 flashcards, 40 MCQs
- 8. Probability and Statistics: 42 flashcards, 64 MCQs
- 9. Advanced Reasoning and Logic: 29 flashcards, 18 MCQs

Audit notes: every flashcard and MCQ below is also in the app data with the same wording; reading passages are included inside each reading question so questions can be answered on their own. Check calculations in explanations when you mark your work; if an option looks like a rounded value, recompute before choosing.

## Flashcards (500)

**Card 1. Q:** What is 3 + 5?
**A:** 8. Add the numbers directly.

**Card 2. Q:** Solve 2x = 12.
**A:** x = 6. Divide both sides by 2.

**Card 3. Q:** What is the slope of y = 2x - 1?
**A:** 2, the coefficient of x.

**Card 4. Q:** Expand (x + 2)^2.
**A:** x^2 + 4x + 4.

**Card 5. Q:** Factor x^2 - 9.
**A:** (x - 3)(x + 3), difference of squares.

**Card 6. Q:** What is log_10(10^2)?
**A:** 2. Logarithm undoes the power of 10.

**Card 7. Q:** If f(x) = 2x + 3, what is f(1)?
**A:** 5. Substitute x = 1.

**Card 8. Q:** What is the y-intercept of y = x + 4?
**A:** 4, the value when x = 0.

**Card 9. Q:** State the vertex form of a parabola with vertex (1, 2).
**A:** y = a(x - 1)^2 + 2.

**Card 10. Q:** What is 2 squared?
**A:** 4.

**Card 11. Q:** Simplify x^5 / x^2.
**A:** x^3. Subtract exponents.

**Card 12. Q:** What is sqrt(16)?
**A:** 4 (principal root is non-negative).

**Card 13. Q:** Convert 30 degrees to radians.
**A:** pi/6 radians. Multiply by pi/180.

**Card 14. Q:** If sin A = 3/8 in a right triangle, what ratio is that?
**A:** Opposite side divided by hypotenuse.

**Card 15. Q:** What is tan A in terms of sin A and cos A?
**A:** sin A / cos A, for cos A != 0.

**Card 16. Q:** A triangle has angles 50 and 60 degrees. Third angle?
**A:** 70 degrees. Subtract from 180.

**Card 17. Q:** Area of a circle radius 2?
**A:** 4pi square units. Area = pi r^2.

**Card 18. Q:** Circumference of a circle radius 3?
**A:** 6pi units. Circumference = 2pi r.

**Card 19. Q:** Hypotenuse of legs 3 and 4?
**A:** 5. Use Pythagoras (3-4-5 scaled).

**Card 20. Q:** Interior angle sum of a polygon with 5 sides?
**A:** 540 degrees. Formula (n - 2) x 180.

**Card 21. Q:** Arithmetic sequence: first term 2, difference 3. Term 5?
**A:** 14. Use a + 4d.

**Card 22. Q:** Geometric sequence: first term 1, ratio 2. Term 4?
**A:** 8. Use a r^3.

**Card 23. Q:** Sum of first 5 positive integers?
**A:** 15. Use n(n+1)/2.

**Card 24. Q:** Infinite geometric sum: a = 4, r = 1/2.
**A:** 8. Use a/(1-r).

**Card 25. Q:** What does lim x-> 2 of (x + 1) equal?
**A:** 3. Substitute the value (continuous).

**Card 26. Q:** Differentiate x^3.
**A:** 3x^2. Power rule.

**Card 27. Q:** Differentiate 2x^2 + x.
**A:** 4x + 1. Differentiate term by term.

**Card 28. Q:** Integrate x^1 (indefinite).
**A:** x^2/2 + C. Increase power, divide by new power.

**Card 29. Q:** Integral of 2 from 0 to 3?
**A:** 6. Constant times interval length.

**Card 30. Q:** If f'(x) > 0 on an interval, f is...?
**A:** Increasing on that interval.

**Card 31. Q:** Magnitude of vector (3, 4)?
**A:** 5. Pythagoras on components.

**Card 32. Q:** Dot product of (1, 2) and (3, 2)?
**A:** 7. Multiply matching parts and add.

**Card 33. Q:** When are two non-zero vectors perpendicular?
**A:** When their dot product equals zero.

**Card 34. Q:** Determinant of [[3, 1], [2, 2]]?
**A:** 4. Use ad - bc.

**Card 35. Q:** Trace of [[2, 5], [1, 4]]?
**A:** 6. Add diagonal entries.

**Card 36. Q:** P(head) for a fair coin?
**A:** 1/2.

**Card 37. Q:** A bag has 2 red and 2 blue balls. P(red)?
**A:** 1/2. Equal numbers of red and blue.

**Card 38. Q:** How many ways to choose 2 from 5?
**A:** 10. Use C(n,2) = n(n-1)/2.

**Card 39. Q:** Mean of 2, 4, 6?
**A:** 4. The middle value here.

**Card 40. Q:** Median of 1, 3, 8, 10, 12?
**A:** 8. Middle ordered value.

**Card 41. Q:** Range of data from 2 to 17?
**A:** 15. Maximum minus minimum.

**Card 42. Q:** If P(A) = 1/10, what is P(not A)?
**A:** 9/10. Complement rule 1 - P(A).

**Card 43. Q:** Next term: 2, 5, 8, 11, ...?
**A:** 14. Add 3 each time.

**Card 44. Q:** Is 14 even or odd, and why?
**A:** Even, because it is twice an integer.

**Card 45. Q:** Contrapositive of: if x > 5 then x > 2.
**A:** If x <= 2 then x <= 5.

**Card 46. Q:** Negation of 'all students passed'?
**A:** At least one student did not pass.

**Card 47. Q:** Speed: 60 km in 2 hours?
**A:** 30 km/h. Distance divided by time.

**Card 48. Q:** 10% of 200 is what number?
**A:** 20. Multiply 200 by the percentage as a decimal.

**Card 49. Q:** Ratio 2:2 simplified?
**A:** 1:1. Divide both parts by the same number.

**Card 50. Q:** If x + 3 = 10, what is x?
**A:** 7. Subtract 3 from both sides.

**Card 51. Q:** In a class test, what is 4 + 7?
**A:** 11. Add the numbers directly.

**Card 52. Q:** In a class test, solve 3x = 21.
**A:** x = 7. Divide both sides by 3.

**Card 53. Q:** In a class test, what is the slope of y = 3x - 2?
**A:** 3, the coefficient of x.

**Card 54. Q:** In a class test, expand (x + 3)^2.
**A:** x^2 + 6x + 9.

**Card 55. Q:** In a class test, factor x^2 - 16.
**A:** (x - 4)(x + 4), difference of squares.

**Card 56. Q:** In a class test, what is log_10(10^3)?
**A:** 3. Logarithm undoes the power of 10.

**Card 57. Q:** In a class test, if f(x) = 3x + 3, what is f(2)?
**A:** 9. Substitute x = 2.

**Card 58. Q:** What is the y-intercept of y = 2x + 5?
**A:** 5, the value when x = 0.

**Card 59. Q:** In a class test, state the vertex form of a parabola with vertex (2, 3).
**A:** y = a(x - 2)^2 + 3.

**Card 60. Q:** In a class test, what is 3 squared?
**A:** 9.

**Card 61. Q:** In a class test, simplify x^6 / x^3.
**A:** x^3. Subtract exponents.

**Card 62. Q:** In a class test, what is sqrt(25)?
**A:** 5 (principal root is non-negative).

**Card 63. Q:** In a class test, convert 60 degrees to radians.
**A:** pi/3 radians. Multiply by pi/180.

**Card 64. Q:** In a class test, if sin A = 4/9 in a right triangle, what ratio is that?
**A:** Opposite side divided by hypotenuse.

**Card 65. Q:** What is sin^2 A + cos^2 A?
**A:** 1, for every angle A.

**Card 66. Q:** In a class test, a triangle has angles 52 and 61 degrees. Third angle?
**A:** 67 degrees. Subtract from 180.

**Card 67. Q:** In a class test, area of a circle radius 3?
**A:** 9pi square units. Area = pi r^2.

**Card 68. Q:** In a class test, circumference of a circle radius 4?
**A:** 8pi units. Circumference = 2pi r.

**Card 69. Q:** In a class test, hypotenuse of legs 6 and 8?
**A:** 10. Use Pythagoras (3-4-5 scaled).

**Card 70. Q:** In a class test, interior angle sum of a polygon with 6 sides?
**A:** 720 degrees. Formula (n - 2) x 180.

**Card 71. Q:** In a class test, arithmetic sequence: first term 3, difference 4. Term 5?
**A:** 19. Use a + 4d.

**Card 72. Q:** In a class test, geometric sequence: first term 2, ratio 2. Term 4?
**A:** 16. Use a r^3.

**Card 73. Q:** In a class test, sum of first 6 positive integers?
**A:** 21. Use n(n+1)/2.

**Card 74. Q:** In a class test, infinite geometric sum: a = 6, r = 1/2.
**A:** 12. Use a/(1-r).

**Card 75. Q:** In a class test, what does lim x-> 3 of (x + 2) equal?
**A:** 5. Substitute the value (continuous).

**Card 76. Q:** In a class test, differentiate x^4.
**A:** 4x^3. Power rule.

**Card 77. Q:** Differentiate 3x^2 + 2x.
**A:** 6x + 2. Differentiate term by term.

**Card 78. Q:** In a class test, integrate x^2 (indefinite).
**A:** x^3/3 + C. Increase power, divide by new power.

**Card 79. Q:** In a class test, integral of 3 from 0 to 4?
**A:** 12. Constant times interval length.

**Card 80. Q:** If f'(x) < 0 on an interval, f is...?
**A:** Decreasing on that interval.

**Card 81. Q:** In a class test, magnitude of vector (6, 8)?
**A:** 10. Pythagoras on components.

**Card 82. Q:** In a class test, dot product of (2, 2) and (3, 3)?
**A:** 12. Multiply matching parts and add.

**Card 83. Q:** In STEM mathematics, when are two vectors parallel?
**A:** When one is a scalar multiple of the other.

**Card 84. Q:** In a class test, determinant of [[4, 1], [2, 3]]?
**A:** 10. Use ad - bc.

**Card 85. Q:** In a class test, trace of [[3, 5], [1, 5]]?
**A:** 8. Add diagonal entries.

**Card 86. Q:** P(tail) for a fair coin?
**A:** 1/2.

**Card 87. Q:** In a class test, a bag has 3 red and 3 blue balls. P(red)?
**A:** 1/2. Equal numbers of red and blue.

**Card 88. Q:** In a class test, how many ways to choose 2 from 6?
**A:** 15. Use C(n,2) = n(n-1)/2.

**Card 89. Q:** In a class test, mean of 3, 5, 7?
**A:** 5. The middle value here.

**Card 90. Q:** In a class test, median of 2, 4, 9, 11, 13?
**A:** 9. Middle ordered value.

**Card 91. Q:** In a class test, range of data from 3 to 18?
**A:** 15. Maximum minus minimum.

**Card 92. Q:** In a class test, if P(A) = 2/10, what is P(not A)?
**A:** 8/10. Complement rule 1 - P(A).

**Card 93. Q:** In a class test, next term: 3, 6, 9, 12, ...?
**A:** 15. Add 3 each time.

**Card 94. Q:** In a class test, is 16 even or odd, and why?
**A:** Even, because it is twice an integer.

**Card 95. Q:** In a class test, contrapositive of: if x > 6 then x > 3.
**A:** If x <= 3 then x <= 6.

**Card 96. Q:** Negation of 'some students passed'?
**A:** No student passed.

**Card 97. Q:** In a class test, speed: 80 km in 2 hours?
**A:** 40 km/h. Distance divided by time.

**Card 98. Q:** 15In a class test, % of 200 is what number?
**A:** 30. Multiply 200 by the percentage as a decimal.

**Card 99. Q:** In a class test, ratio 3:3 simplified?
**A:** 1:1. Divide both parts by the same number.

**Card 100. Q:** In a class test, if x + 4 = 12, what is x?
**A:** 8. Subtract 4 from both sides.

**Card 101. Q:** For revision practice, what is 5 + 9?
**A:** 14. Add the numbers directly.

**Card 102. Q:** For revision practice, solve 4x = 32.
**A:** x = 8. Divide both sides by 4.

**Card 103. Q:** For revision practice, what is the slope of y = 4x - 3?
**A:** 4, the coefficient of x.

**Card 104. Q:** For revision practice, expand (x + 4)^2.
**A:** x^2 + 8x + 16.

**Card 105. Q:** For revision practice, factor x^2 - 25.
**A:** (x - 5)(x + 5), difference of squares.

**Card 106. Q:** For revision practice, what is log_10(10^4)?
**A:** 4. Logarithm undoes the power of 10.

**Card 107. Q:** For revision practice, if f(x) = 4x + 3, what is f(3)?
**A:** 15. Substitute x = 3.

**Card 108. Q:** In a class test, what is the y-intercept of y = 3x + 6?
**A:** 6, the value when x = 0.

**Card 109. Q:** For revision practice, state the vertex form of a parabola with vertex (3, 4).
**A:** y = a(x - 3)^2 + 4.

**Card 110. Q:** For revision practice, what is 4 squared?
**A:** 16.

**Card 111. Q:** For revision practice, simplify x^7 / x^4.
**A:** x^3. Subtract exponents.

**Card 112. Q:** For revision practice, what is sqrt(36)?
**A:** 6 (principal root is non-negative).

**Card 113. Q:** For revision practice, convert 90 degrees to radians.
**A:** pi/2 radians. Multiply by pi/180.

**Card 114. Q:** For revision practice, if sin A = 5/10 in a right triangle, what ratio is that?
**A:** Opposite side divided by hypotenuse.

**Card 115. Q:** What is 1 + tan^2 A in terms of sec A?
**A:** sec^2 A.

**Card 116. Q:** For revision practice, a triangle has angles 54 and 62 degrees. Third angle?
**A:** 64 degrees. Subtract from 180.

**Card 117. Q:** For revision practice, area of a circle radius 4?
**A:** 16pi square units. Area = pi r^2.

**Card 118. Q:** For revision practice, circumference of a circle radius 5?
**A:** 10pi units. Circumference = 2pi r.

**Card 119. Q:** For revision practice, hypotenuse of legs 9 and 12?
**A:** 15. Use Pythagoras (3-4-5 scaled).

**Card 120. Q:** For revision practice, interior angle sum of a polygon with 7 sides?
**A:** 900 degrees. Formula (n - 2) x 180.

**Card 121. Q:** For revision practice, arithmetic sequence: first term 4, difference 5. Term 5?
**A:** 24. Use a + 4d.

**Card 122. Q:** For revision practice, geometric sequence: first term 3, ratio 2. Term 4?
**A:** 24. Use a r^3.

**Card 123. Q:** For revision practice, sum of first 7 positive integers?
**A:** 28. Use n(n+1)/2.

**Card 124. Q:** For revision practice, infinite geometric sum: a = 8, r = 1/2.
**A:** 16. Use a/(1-r).

**Card 125. Q:** For revision practice, what does lim x-> 4 of (x + 3) equal?
**A:** 7. Substitute the value (continuous).

**Card 126. Q:** For revision practice, differentiate x^5.
**A:** 5x^4. Power rule.

**Card 127. Q:** In a class test, differentiate 4x^2 + 3x.
**A:** 8x + 3. Differentiate term by term.

**Card 128. Q:** For revision practice, integrate x^3 (indefinite).
**A:** x^4/4 + C. Increase power, divide by new power.

**Card 129. Q:** For revision practice, integral of 4 from 0 to 5?
**A:** 20. Constant times interval length.

**Card 130. Q:** At a stationary point, f'(x) equals...?
**A:** Zero.

**Card 131. Q:** For revision practice, magnitude of vector (9, 12)?
**A:** 15. Pythagoras on components.

**Card 132. Q:** For revision practice, dot product of (3, 2) and (3, 4)?
**A:** 17. Multiply matching parts and add.

**Card 133. Q:** What is u . u in terms of |u|?
**A:** |u|^2.

**Card 134. Q:** For revision practice, determinant of [[5, 1], [2, 4]]?
**A:** 18. Use ad - bc.

**Card 135. Q:** For revision practice, trace of [[4, 5], [1, 6]]?
**A:** 10. Add diagonal entries.

**Card 136. Q:** P(rolling a 6) on a fair die?
**A:** 1/6.

**Card 137. Q:** For revision practice, a bag has 4 red and 4 blue balls. P(red)?
**A:** 1/2. Equal numbers of red and blue.

**Card 138. Q:** For revision practice, how many ways to choose 2 from 7?
**A:** 21. Use C(n,2) = n(n-1)/2.

**Card 139. Q:** For revision practice, mean of 4, 6, 8?
**A:** 6. The middle value here.

**Card 140. Q:** For revision practice, median of 3, 5, 10, 12, 14?
**A:** 10. Middle ordered value.

**Card 141. Q:** For revision practice, range of data from 4 to 19?
**A:** 15. Maximum minus minimum.

**Card 142. Q:** For revision practice, if P(A) = 3/10, what is P(not A)?
**A:** 7/10. Complement rule 1 - P(A).

**Card 143. Q:** For revision practice, next term: 4, 7, 10, 13, ...?
**A:** 16. Add 3 each time.

**Card 144. Q:** For revision practice, is 18 even or odd, and why?
**A:** Even, because it is twice an integer.

**Card 145. Q:** For revision practice, contrapositive of: if x > 7 then x > 4.
**A:** If x <= 4 then x <= 7.

**Card 146. Q:** Negation of 'no student passed'?
**A:** At least one student passed.

**Card 147. Q:** For revision practice, speed: 100 km in 2 hours?
**A:** 50 km/h. Distance divided by time.

**Card 148. Q:** 20For revision practice, % of 200 is what number?
**A:** 40. Multiply 200 by the percentage as a decimal.

**Card 149. Q:** For revision practice, ratio 4:4 simplified?
**A:** 1:1. Divide both parts by the same number.

**Card 150. Q:** For revision practice, if x + 5 = 14, what is x?
**A:** 9. Subtract 5 from both sides.

**Card 151. Q:** A student asks: what is 6 + 11?
**A:** 17. Add the numbers directly.

**Card 152. Q:** A student asks: solve 5x = 45.
**A:** x = 9. Divide both sides by 5.

**Card 153. Q:** A student asks: what is the slope of y = 5x - 4?
**A:** 5, the coefficient of x.

**Card 154. Q:** A student asks: expand (x + 5)^2.
**A:** x^2 + 10x + 25.

**Card 155. Q:** A student asks: factor x^2 - 36.
**A:** (x - 6)(x + 6), difference of squares.

**Card 156. Q:** A student asks: what is log_10(10^5)?
**A:** 5. Logarithm undoes the power of 10.

**Card 157. Q:** A student asks: if f(x) = 5x + 3, what is f(4)?
**A:** 23. Substitute x = 4.

**Card 158. Q:** For revision practice, what is the y-intercept of y = 4x + 7?
**A:** 7, the value when x = 0.

**Card 159. Q:** A student asks: state the vertex form of a parabola with vertex (4, 5).
**A:** y = a(x - 4)^2 + 5.

**Card 160. Q:** A student asks: what is 5 squared?
**A:** 25.

**Card 161. Q:** A student asks: simplify x^8 / x^5.
**A:** x^3. Subtract exponents.

**Card 162. Q:** A student asks: what is sqrt(49)?
**A:** 7 (principal root is non-negative).

**Card 163. Q:** A student asks: convert 120 degrees to radians.
**A:** 2/3pi radians. Multiply by pi/180.

**Card 164. Q:** A student asks: if sin A = 6/11 in a right triangle, what ratio is that?
**A:** Opposite side divided by hypotenuse.

**Card 165. Q:** What is sin(90 degrees - A) in terms of cos A?
**A:** cos A.

**Card 166. Q:** A student asks: a triangle has angles 56 and 63 degrees. Third angle?
**A:** 61 degrees. Subtract from 180.

**Card 167. Q:** A student asks: area of a circle radius 5?
**A:** 25pi square units. Area = pi r^2.

**Card 168. Q:** A student asks: circumference of a circle radius 6?
**A:** 12pi units. Circumference = 2pi r.

**Card 169. Q:** A student asks: hypotenuse of legs 12 and 16?
**A:** 20. Use Pythagoras (3-4-5 scaled).

**Card 170. Q:** A student asks: interior angle sum of a polygon with 8 sides?
**A:** 1080 degrees. Formula (n - 2) x 180.

**Card 171. Q:** A student asks: arithmetic sequence: first term 5, difference 6. Term 5?
**A:** 29. Use a + 4d.

**Card 172. Q:** A student asks: geometric sequence: first term 4, ratio 2. Term 4?
**A:** 32. Use a r^3.

**Card 173. Q:** A student asks: sum of first 8 positive integers?
**A:** 36. Use n(n+1)/2.

**Card 174. Q:** A student asks: infinite geometric sum: a = 10, r = 1/2.
**A:** 20. Use a/(1-r).

**Card 175. Q:** A student asks: what does lim x-> 5 of (x + 4) equal?
**A:** 9. Substitute the value (continuous).

**Card 176. Q:** A student asks: differentiate x^6.
**A:** 6x^5. Power rule.

**Card 177. Q:** For revision practice, differentiate 5x^2 + 4x.
**A:** 10x + 4. Differentiate term by term.

**Card 178. Q:** A student asks: integrate x^4 (indefinite).
**A:** x^5/5 + C. Increase power, divide by new power.

**Card 179. Q:** A student asks: integral of 5 from 0 to 6?
**A:** 30. Constant times interval length.

**Card 180. Q:** If f''(x) > 0, the graph is concave...?
**A:** Upward.

**Card 181. Q:** A student asks: magnitude of vector (12, 16)?
**A:** 20. Pythagoras on components.

**Card 182. Q:** A student asks: dot product of (4, 2) and (3, 5)?
**A:** 22. Multiply matching parts and add.

**Card 183. Q:** What is the angle between a vector and itself?
**A:** 0 degrees.

**Card 184. Q:** A student asks: determinant of [[6, 1], [2, 5]]?
**A:** 28. Use ad - bc.

**Card 185. Q:** A student asks: trace of [[5, 5], [1, 7]]?
**A:** 12. Add diagonal entries.

**Card 186. Q:** P(rolling an even number) on a fair die?
**A:** 1/2 (2, 4 or 6).

**Card 187. Q:** A student asks: a bag has 5 red and 5 blue balls. P(red)?
**A:** 1/2. Equal numbers of red and blue.

**Card 188. Q:** A student asks: how many ways to choose 2 from 8?
**A:** 28. Use C(n,2) = n(n-1)/2.

**Card 189. Q:** A student asks: mean of 5, 7, 9?
**A:** 7. The middle value here.

**Card 190. Q:** A student asks: median of 4, 6, 11, 13, 15?
**A:** 11. Middle ordered value.

**Card 191. Q:** A student asks: range of data from 5 to 20?
**A:** 15. Maximum minus minimum.

**Card 192. Q:** A student asks: if P(A) = 4/10, what is P(not A)?
**A:** 6/10. Complement rule 1 - P(A).

**Card 193. Q:** A student asks: next term: 5, 8, 11, 14, ...?
**A:** 17. Add 3 each time.

**Card 194. Q:** A student asks: is 20 even or odd, and why?
**A:** Even, because it is twice an integer.

**Card 195. Q:** A student asks: contrapositive of: if x > 8 then x > 5.
**A:** If x <= 5 then x <= 8.

**Card 196. Q:** Negation of 'x > 5'?
**A:** x <= 5.

**Card 197. Q:** A student asks: speed: 120 km in 2 hours?
**A:** 60 km/h. Distance divided by time.

**Card 198. Q:** 25A student asks: % of 200 is what number?
**A:** 50. Multiply 200 by the percentage as a decimal.

**Card 199. Q:** A student asks: ratio 5:5 simplified?
**A:** 1:1. Divide both parts by the same number.

**Card 200. Q:** A student asks: if x + 6 = 16, what is x?
**A:** 10. Subtract 6 from both sides.

**Card 201. Q:** Try this practice item: what is 7 + 13?
**A:** 20. Add the numbers directly.

**Card 202. Q:** Try this practice item: solve 6x = 60.
**A:** x = 10. Divide both sides by 6.

**Card 203. Q:** Try this practice item: what is the slope of y = 6x - 5?
**A:** 6, the coefficient of x.

**Card 204. Q:** Try this practice item: expand (x + 6)^2.
**A:** x^2 + 12x + 36.

**Card 205. Q:** Try this practice item: factor x^2 - 49.
**A:** (x - 7)(x + 7), difference of squares.

**Card 206. Q:** Try this practice item: what is log_10(10^6)?
**A:** 6. Logarithm undoes the power of 10.

**Card 207. Q:** Try this practice item: if f(x) = 6x + 3, what is f(5)?
**A:** 33. Substitute x = 5.

**Card 208. Q:** A student asks: what is the y-intercept of y = 5x + 8?
**A:** 8, the value when x = 0.

**Card 209. Q:** Try this practice item: state the vertex form of a parabola with vertex (5, 6).
**A:** y = a(x - 5)^2 + 6.

**Card 210. Q:** Try this practice item: what is 6 squared?
**A:** 36.

**Card 211. Q:** Try this practice item: simplify x^9 / x^6.
**A:** x^3. Subtract exponents.

**Card 212. Q:** Try this practice item: what is sqrt(64)?
**A:** 8 (principal root is non-negative).

**Card 213. Q:** Try this practice item: convert 150 degrees to radians.
**A:** 5/6pi radians. Multiply by pi/180.

**Card 214. Q:** Try this practice item: if sin A = 7/12 in a right triangle, what ratio is that?
**A:** Opposite side divided by hypotenuse.

**Card 215. Q:** What is cos(90 degrees - A) in terms of sin A?
**A:** sin A.

**Card 216. Q:** Try this practice item: a triangle has angles 58 and 64 degrees. Third angle?
**A:** 58 degrees. Subtract from 180.

**Card 217. Q:** Try this practice item: area of a circle radius 6?
**A:** 36pi square units. Area = pi r^2.

**Card 218. Q:** Try this practice item: circumference of a circle radius 7?
**A:** 14pi units. Circumference = 2pi r.

**Card 219. Q:** Try this practice item: hypotenuse of legs 15 and 20?
**A:** 25. Use Pythagoras (3-4-5 scaled).

**Card 220. Q:** Try this practice item: interior angle sum of a polygon with 9 sides?
**A:** 1260 degrees. Formula (n - 2) x 180.

**Card 221. Q:** Try this practice item: arithmetic sequence: first term 6, difference 7. Term 5?
**A:** 34. Use a + 4d.

**Card 222. Q:** Try this practice item: geometric sequence: first term 5, ratio 2. Term 4?
**A:** 40. Use a r^3.

**Card 223. Q:** Try this practice item: sum of first 9 positive integers?
**A:** 45. Use n(n+1)/2.

**Card 224. Q:** Try this practice item: infinite geometric sum: a = 12, r = 1/2.
**A:** 24. Use a/(1-r).

**Card 225. Q:** Try this practice item: what does lim x-> 6 of (x + 5) equal?
**A:** 11. Substitute the value (continuous).

**Card 226. Q:** Try this practice item: differentiate x^7.
**A:** 7x^6. Power rule.

**Card 227. Q:** A student asks: differentiate 6x^2 + 5x.
**A:** 12x + 5. Differentiate term by term.

**Card 228. Q:** Try this practice item: integrate x^5 (indefinite).
**A:** x^6/6 + C. Increase power, divide by new power.

**Card 229. Q:** Try this practice item: integral of 6 from 0 to 7?
**A:** 42. Constant times interval length.

**Card 230. Q:** If f''(x) < 0, the graph is concave...?
**A:** Downward.

**Card 231. Q:** Try this practice item: magnitude of vector (15, 20)?
**A:** 25. Pythagoras on components.

**Card 232. Q:** Try this practice item: dot product of (5, 2) and (3, 6)?
**A:** 27. Multiply matching parts and add.

**Card 233. Q:** What does scalar multiplication by -1 do to a vector?
**A:** Reverses its direction, same magnitude.

**Card 234. Q:** Try this practice item: determinant of [[7, 1], [2, 6]]?
**A:** 40. Use ad - bc.

**Card 235. Q:** Try this practice item: trace of [[6, 5], [1, 8]]?
**A:** 14. Add diagonal entries.

**Card 236. Q:** P(drawing an ace) from 52 cards?
**A:** 4/52 = 1/13.

**Card 237. Q:** Try this practice item: a bag has 6 red and 6 blue balls. P(red)?
**A:** 1/2. Equal numbers of red and blue.

**Card 238. Q:** Try this practice item: how many ways to choose 2 from 9?
**A:** 36. Use C(n,2) = n(n-1)/2.

**Card 239. Q:** Try this practice item: mean of 6, 8, 10?
**A:** 8. The middle value here.

**Card 240. Q:** Try this practice item: median of 5, 7, 12, 14, 16?
**A:** 12. Middle ordered value.

**Card 241. Q:** Try this practice item: range of data from 6 to 21?
**A:** 15. Maximum minus minimum.

**Card 242. Q:** Try this practice item: if P(A) = 5/10, what is P(not A)?
**A:** 5/10. Complement rule 1 - P(A).

**Card 243. Q:** Try this practice item: next term: 6, 9, 12, 15, ...?
**A:** 18. Add 3 each time.

**Card 244. Q:** Try this practice item: is 22 even or odd, and why?
**A:** Even, because it is twice an integer.

**Card 245. Q:** Try this practice item: contrapositive of: if x > 9 then x > 6.
**A:** If x <= 6 then x <= 9.

**Card 246. Q:** Negation of 'x >= 5'?
**A:** x < 5.

**Card 247. Q:** Try this practice item: speed: 140 km in 2 hours?
**A:** 70 km/h. Distance divided by time.

**Card 248. Q:** 30Try this practice item: % of 200 is what number?
**A:** 60. Multiply 200 by the percentage as a decimal.

**Card 249. Q:** Try this practice item: ratio 6:6 simplified?
**A:** 1:1. Divide both parts by the same number.

**Card 250. Q:** Try this practice item: if x + 7 = 18, what is x?
**A:** 11. Subtract 7 from both sides.

**Card 251. Q:** In an exam-style question, what is 8 + 15?
**A:** 23. Add the numbers directly.

**Card 252. Q:** In an exam-style question, solve 7x = 77.
**A:** x = 11. Divide both sides by 7.

**Card 253. Q:** In an exam-style question, what is the slope of y = 7x - 6?
**A:** 7, the coefficient of x.

**Card 254. Q:** In an exam-style question, expand (x + 7)^2.
**A:** x^2 + 14x + 49.

**Card 255. Q:** In an exam-style question, factor x^2 - 64.
**A:** (x - 8)(x + 8), difference of squares.

**Card 256. Q:** In an exam-style question, what is log_10(10^7)?
**A:** 7. Logarithm undoes the power of 10.

**Card 257. Q:** In an exam-style question, if f(x) = 7x + 3, what is f(6)?
**A:** 45. Substitute x = 6.

**Card 258. Q:** Try this practice item: what is the y-intercept of y = 6x + 9?
**A:** 9, the value when x = 0.

**Card 259. Q:** In an exam-style question, state the vertex form of a parabola with vertex (6, 7).
**A:** y = a(x - 6)^2 + 7.

**Card 260. Q:** In an exam-style question, what is 7 squared?
**A:** 49.

**Card 261. Q:** In an exam-style question, simplify x^10 / x^7.
**A:** x^3. Subtract exponents.

**Card 262. Q:** In an exam-style question, what is sqrt(81)?
**A:** 9 (principal root is non-negative).

**Card 263. Q:** In an exam-style question, convert 180 degrees to radians.
**A:** pi/1 radians. Multiply by pi/180.

**Card 264. Q:** In an exam-style question, if sin A = 8/13 in a right triangle, what ratio is that?
**A:** Opposite side divided by hypotenuse.

**Card 265. Q:** What is tan(90 degrees - A) in terms of cot A?
**A:** cot A.

**Card 266. Q:** In an exam-style question, a triangle has angles 60 and 65 degrees. Third angle?
**A:** 55 degrees. Subtract from 180.

**Card 267. Q:** In an exam-style question, area of a circle radius 7?
**A:** 49pi square units. Area = pi r^2.

**Card 268. Q:** In an exam-style question, circumference of a circle radius 8?
**A:** 16pi units. Circumference = 2pi r.

**Card 269. Q:** In an exam-style question, hypotenuse of legs 18 and 24?
**A:** 30. Use Pythagoras (3-4-5 scaled).

**Card 270. Q:** In an exam-style question, interior angle sum of a polygon with 10 sides?
**A:** 1440 degrees. Formula (n - 2) x 180.

**Card 271. Q:** In an exam-style question, arithmetic sequence: first term 7, difference 8. Term 5?
**A:** 39. Use a + 4d.

**Card 272. Q:** In an exam-style question, geometric sequence: first term 6, ratio 2. Term 4?
**A:** 48. Use a r^3.

**Card 273. Q:** In an exam-style question, sum of first 10 positive integers?
**A:** 55. Use n(n+1)/2.

**Card 274. Q:** In an exam-style question, infinite geometric sum: a = 14, r = 1/2.
**A:** 28. Use a/(1-r).

**Card 275. Q:** In an exam-style question, what does lim x-> 7 of (x + 6) equal?
**A:** 13. Substitute the value (continuous).

**Card 276. Q:** In an exam-style question, differentiate x^8.
**A:** 8x^7. Power rule.

**Card 277. Q:** Try this practice item: differentiate 7x^2 + 6x.
**A:** 14x + 6. Differentiate term by term.

**Card 278. Q:** In an exam-style question, integrate x^6 (indefinite).
**A:** x^7/7 + C. Increase power, divide by new power.

**Card 279. Q:** In an exam-style question, integral of 7 from 0 to 8?
**A:** 56. Constant times interval length.

**Card 280. Q:** The derivative at a point gives the slope of the...?
**A:** Tangent line at that point.

**Card 281. Q:** In an exam-style question, magnitude of vector (18, 24)?
**A:** 30. Pythagoras on components.

**Card 282. Q:** In an exam-style question, dot product of (6, 2) and (3, 7)?
**A:** 32. Multiply matching parts and add.

**Card 283. Q:** What is the zero vector's magnitude?
**A:** 0.

**Card 284. Q:** In an exam-style question, determinant of [[8, 1], [2, 7]]?
**A:** 54. Use ad - bc.

**Card 285. Q:** In an exam-style question, trace of [[7, 5], [1, 9]]?
**A:** 16. Add diagonal entries.

**Card 286. Q:** P(drawing a heart) from 52 cards?
**A:** 13/52 = 1/4.

**Card 287. Q:** In an exam-style question, a bag has 7 red and 7 blue balls. P(red)?
**A:** 1/2. Equal numbers of red and blue.

**Card 288. Q:** In an exam-style question, how many ways to choose 2 from 10?
**A:** 45. Use C(n,2) = n(n-1)/2.

**Card 289. Q:** In an exam-style question, mean of 7, 9, 11?
**A:** 9. The middle value here.

**Card 290. Q:** In an exam-style question, median of 6, 8, 13, 15, 17?
**A:** 13. Middle ordered value.

**Card 291. Q:** In an exam-style question, range of data from 7 to 22?
**A:** 15. Maximum minus minimum.

**Card 292. Q:** In an exam-style question, if P(A) = 6/10, what is P(not A)?
**A:** 4/10. Complement rule 1 - P(A).

**Card 293. Q:** In an exam-style question, next term: 7, 10, 13, 16, ...?
**A:** 19. Add 3 each time.

**Card 294. Q:** In an exam-style question, is 24 even or odd, and why?
**A:** Even, because it is twice an integer.

**Card 295. Q:** In an exam-style question, contrapositive of: if x > 10 then x > 7.
**A:** If x <= 7 then x <= 10.

**Card 296. Q:** Negation of 'x = 5'?
**A:** x != 5.

**Card 297. Q:** In an exam-style question, speed: 160 km in 2 hours?
**A:** 80 km/h. Distance divided by time.

**Card 298. Q:** 35In an exam-style question, % of 200 is what number?
**A:** 70. Multiply 200 by the percentage as a decimal.

**Card 299. Q:** In an exam-style question, ratio 7:7 simplified?
**A:** 1:1. Divide both parts by the same number.

**Card 300. Q:** In an exam-style question, if x + 8 = 20, what is x?
**A:** 12. Subtract 8 from both sides.

**Card 301. Q:** Work this out: what is 9 + 17?
**A:** 26. Add the numbers directly.

**Card 302. Q:** Work this out: solve 8x = 96.
**A:** x = 12. Divide both sides by 8.

**Card 303. Q:** Work this out: what is the slope of y = 8x - 7?
**A:** 8, the coefficient of x.

**Card 304. Q:** Work this out: expand (x + 8)^2.
**A:** x^2 + 16x + 64.

**Card 305. Q:** Work this out: factor x^2 - 81.
**A:** (x - 9)(x + 9), difference of squares.

**Card 306. Q:** Work this out: what is log_10(10^8)?
**A:** 8. Logarithm undoes the power of 10.

**Card 307. Q:** Work this out: if f(x) = 8x + 3, what is f(7)?
**A:** 59. Substitute x = 7.

**Card 308. Q:** In an exam-style question, what is the y-intercept of y = 7x + 10?
**A:** 10, the value when x = 0.

**Card 309. Q:** Work this out: state the vertex form of a parabola with vertex (7, 8).
**A:** y = a(x - 7)^2 + 8.

**Card 310. Q:** Work this out: what is 8 squared?
**A:** 64.

**Card 311. Q:** Work this out: simplify x^11 / x^8.
**A:** x^3. Subtract exponents.

**Card 312. Q:** Work this out: what is sqrt(100)?
**A:** 10 (principal root is non-negative).

**Card 313. Q:** Work this out: convert 210 degrees to radians.
**A:** 7/6pi radians. Multiply by pi/180.

**Card 314. Q:** Work this out: if sin A = 9/14 in a right triangle, what ratio is that?
**A:** Opposite side divided by hypotenuse.

**Card 315. Q:** What is sin(-A) in terms of sin A?
**A:** -sin A.

**Card 316. Q:** Work this out: a triangle has angles 62 and 66 degrees. Third angle?
**A:** 52 degrees. Subtract from 180.

**Card 317. Q:** Work this out: area of a circle radius 8?
**A:** 64pi square units. Area = pi r^2.

**Card 318. Q:** Work this out: circumference of a circle radius 9?
**A:** 18pi units. Circumference = 2pi r.

**Card 319. Q:** Work this out: hypotenuse of legs 21 and 28?
**A:** 35. Use Pythagoras (3-4-5 scaled).

**Card 320. Q:** Work this out: interior angle sum of a polygon with 11 sides?
**A:** 1620 degrees. Formula (n - 2) x 180.

**Card 321. Q:** Work this out: arithmetic sequence: first term 8, difference 9. Term 5?
**A:** 44. Use a + 4d.

**Card 322. Q:** Work this out: geometric sequence: first term 7, ratio 2. Term 4?
**A:** 56. Use a r^3.

**Card 323. Q:** Work this out: sum of first 11 positive integers?
**A:** 66. Use n(n+1)/2.

**Card 324. Q:** Work this out: infinite geometric sum: a = 16, r = 1/2.
**A:** 32. Use a/(1-r).

**Card 325. Q:** Work this out: what does lim x-> 8 of (x + 7) equal?
**A:** 15. Substitute the value (continuous).

**Card 326. Q:** Work this out: differentiate x^9.
**A:** 9x^8. Power rule.

**Card 327. Q:** In an exam-style question, differentiate 8x^2 + 7x.
**A:** 16x + 7. Differentiate term by term.

**Card 328. Q:** Work this out: integrate x^7 (indefinite).
**A:** x^8/8 + C. Increase power, divide by new power.

**Card 329. Q:** Work this out: integral of 8 from 0 to 9?
**A:** 72. Constant times interval length.

**Card 330. Q:** Integral of f'(x) from a to b equals...?
**A:** f(b) - f(a).

**Card 331. Q:** Work this out: magnitude of vector (21, 28)?
**A:** 35. Pythagoras on components.

**Card 332. Q:** Work this out: dot product of (7, 2) and (3, 8)?
**A:** 37. Multiply matching parts and add.

**Card 333. Q:** If u . v > 0, the angle between u and v is...?
**A:** Acute (less than 90 degrees).

**Card 334. Q:** Work this out: determinant of [[9, 1], [2, 8]]?
**A:** 70. Use ad - bc.

**Card 335. Q:** Work this out: trace of [[8, 5], [1, 10]]?
**A:** 18. Add diagonal entries.

**Card 336. Q:** P(both heads) tossing a fair coin twice?
**A:** 1/4.

**Card 337. Q:** Work this out: a bag has 8 red and 8 blue balls. P(red)?
**A:** 1/2. Equal numbers of red and blue.

**Card 338. Q:** Work this out: how many ways to choose 2 from 11?
**A:** 55. Use C(n,2) = n(n-1)/2.

**Card 339. Q:** Work this out: mean of 8, 10, 12?
**A:** 10. The middle value here.

**Card 340. Q:** Work this out: median of 7, 9, 14, 16, 18?
**A:** 14. Middle ordered value.

**Card 341. Q:** Work this out: range of data from 8 to 23?
**A:** 15. Maximum minus minimum.

**Card 342. Q:** Work this out: if P(A) = 7/10, what is P(not A)?
**A:** 3/10. Complement rule 1 - P(A).

**Card 343. Q:** Work this out: next term: 8, 11, 14, 17, ...?
**A:** 20. Add 3 each time.

**Card 344. Q:** Work this out: is 26 even or odd, and why?
**A:** Even, because it is twice an integer.

**Card 345. Q:** Work this out: contrapositive of: if x > 11 then x > 8.
**A:** If x <= 8 then x <= 11.

**Card 346. Q:** Negation of 'P and Q'?
**A:** Not P or not Q.

**Card 347. Q:** Work this out: speed: 180 km in 2 hours?
**A:** 90 km/h. Distance divided by time.

**Card 348. Q:** 40Work this out: % of 200 is what number?
**A:** 80. Multiply 200 by the percentage as a decimal.

**Card 349. Q:** Work this out: ratio 8:8 simplified?
**A:** 1:1. Divide both parts by the same number.

**Card 350. Q:** Work this out: if x + 9 = 22, what is x?
**A:** 13. Subtract 9 from both sides.

**Card 351. Q:** For homework practice, what is 10 + 19?
**A:** 29. Add the numbers directly.

**Card 352. Q:** For homework practice, solve 9x = 117.
**A:** x = 13. Divide both sides by 9.

**Card 353. Q:** For homework practice, what is the slope of y = 9x - 8?
**A:** 9, the coefficient of x.

**Card 354. Q:** For homework practice, expand (x + 9)^2.
**A:** x^2 + 18x + 81.

**Card 355. Q:** For homework practice, factor x^2 - 100.
**A:** (x - 10)(x + 10), difference of squares.

**Card 356. Q:** For homework practice, what is log_10(10^9)?
**A:** 9. Logarithm undoes the power of 10.

**Card 357. Q:** For homework practice, if f(x) = 9x + 3, what is f(8)?
**A:** 75. Substitute x = 8.

**Card 358. Q:** Work this out: what is the y-intercept of y = 8x + 11?
**A:** 11, the value when x = 0.

**Card 359. Q:** For homework practice, state the vertex form of a parabola with vertex (8, 9).
**A:** y = a(x - 8)^2 + 9.

**Card 360. Q:** For homework practice, what is 9 squared?
**A:** 81.

**Card 361. Q:** For homework practice, simplify x^12 / x^9.
**A:** x^3. Subtract exponents.

**Card 362. Q:** For homework practice, what is sqrt(121)?
**A:** 11 (principal root is non-negative).

**Card 363. Q:** For homework practice, convert 240 degrees to radians.
**A:** 4/3pi radians. Multiply by pi/180.

**Card 364. Q:** For homework practice, if sin A = 10/15 in a right triangle, what ratio is that?
**A:** Opposite side divided by hypotenuse.

**Card 365. Q:** What is cos(-A) in terms of cos A?
**A:** cos A.

**Card 366. Q:** For homework practice, a triangle has angles 64 and 67 degrees. Third angle?
**A:** 49 degrees. Subtract from 180.

**Card 367. Q:** For homework practice, area of a circle radius 9?
**A:** 81pi square units. Area = pi r^2.

**Card 368. Q:** For homework practice, circumference of a circle radius 10?
**A:** 20pi units. Circumference = 2pi r.

**Card 369. Q:** For homework practice, hypotenuse of legs 24 and 32?
**A:** 40. Use Pythagoras (3-4-5 scaled).

**Card 370. Q:** For homework practice, interior angle sum of a polygon with 12 sides?
**A:** 1800 degrees. Formula (n - 2) x 180.

**Card 371. Q:** For homework practice, arithmetic sequence: first term 9, difference 10. Term 5?
**A:** 49. Use a + 4d.

**Card 372. Q:** For homework practice, geometric sequence: first term 8, ratio 2. Term 4?
**A:** 64. Use a r^3.

**Card 373. Q:** For homework practice, sum of first 12 positive integers?
**A:** 78. Use n(n+1)/2.

**Card 374. Q:** For homework practice, infinite geometric sum: a = 18, r = 1/2.
**A:** 36. Use a/(1-r).

**Card 375. Q:** For homework practice, what does lim x-> 9 of (x + 8) equal?
**A:** 17. Substitute the value (continuous).

**Card 376. Q:** For homework practice, differentiate x^10.
**A:** 10x^9. Power rule.

**Card 377. Q:** Work this out: differentiate 9x^2 + 8x.
**A:** 18x + 8. Differentiate term by term.

**Card 378. Q:** For homework practice, integrate x^8 (indefinite).
**A:** x^9/9 + C. Increase power, divide by new power.

**Card 379. Q:** For homework practice, integral of 9 from 0 to 10?
**A:** 90. Constant times interval length.

**Card 380. Q:** If f is constant, its derivative is...?
**A:** Zero.

**Card 381. Q:** For homework practice, magnitude of vector (24, 32)?
**A:** 40. Pythagoras on components.

**Card 382. Q:** For homework practice, dot product of (8, 2) and (3, 9)?
**A:** 42. Multiply matching parts and add.

**Card 383. Q:** If u . v < 0, the angle between u and v is...?
**A:** Obtuse (more than 90 degrees).

**Card 384. Q:** For homework practice, determinant of [[10, 1], [2, 9]]?
**A:** 88. Use ad - bc.

**Card 385. Q:** For homework practice, trace of [[9, 5], [1, 11]]?
**A:** 20. Add diagonal entries.

**Card 386. Q:** P(at least one head) tossing a fair coin twice?
**A:** 3/4 (all except two tails).

**Card 387. Q:** For homework practice, a bag has 9 red and 9 blue balls. P(red)?
**A:** 1/2. Equal numbers of red and blue.

**Card 388. Q:** For homework practice, how many ways to choose 2 from 12?
**A:** 66. Use C(n,2) = n(n-1)/2.

**Card 389. Q:** For homework practice, mean of 9, 11, 13?
**A:** 11. The middle value here.

**Card 390. Q:** For homework practice, median of 8, 10, 15, 17, 19?
**A:** 15. Middle ordered value.

**Card 391. Q:** For homework practice, range of data from 9 to 24?
**A:** 15. Maximum minus minimum.

**Card 392. Q:** For homework practice, if P(A) = 8/10, what is P(not A)?
**A:** 2/10. Complement rule 1 - P(A).

**Card 393. Q:** For homework practice, next term: 9, 12, 15, 18, ...?
**A:** 21. Add 3 each time.

**Card 394. Q:** For homework practice, is 28 even or odd, and why?
**A:** Even, because it is twice an integer.

**Card 395. Q:** For homework practice, contrapositive of: if x > 12 then x > 9.
**A:** If x <= 9 then x <= 12.

**Card 396. Q:** Negation of 'P or Q'?
**A:** Not P and not Q.

**Card 397. Q:** For homework practice, speed: 200 km in 2 hours?
**A:** 100 km/h. Distance divided by time.

**Card 398. Q:** 45For homework practice, % of 200 is what number?
**A:** 90. Multiply 200 by the percentage as a decimal.

**Card 399. Q:** For homework practice, ratio 9:9 simplified?
**A:** 1:1. Divide both parts by the same number.

**Card 400. Q:** For homework practice, if x + 10 = 24, what is x?
**A:** 14. Subtract 10 from both sides.

**Card 401. Q:** A teacher asks: what is 11 + 21?
**A:** 32. Add the numbers directly.

**Card 402. Q:** A teacher asks: solve 10x = 140.
**A:** x = 14. Divide both sides by 10.

**Card 403. Q:** A teacher asks: what is the slope of y = 10x - 9?
**A:** 10, the coefficient of x.

**Card 404. Q:** A teacher asks: expand (x + 10)^2.
**A:** x^2 + 20x + 100.

**Card 405. Q:** A teacher asks: factor x^2 - 121.
**A:** (x - 11)(x + 11), difference of squares.

**Card 406. Q:** A teacher asks: what is log_10(10^10)?
**A:** 10. Logarithm undoes the power of 10.

**Card 407. Q:** A teacher asks: if f(x) = 10x + 3, what is f(9)?
**A:** 93. Substitute x = 9.

**Card 408. Q:** For homework practice, what is the y-intercept of y = 9x + 12?
**A:** 12, the value when x = 0.

**Card 409. Q:** A teacher asks: state the vertex form of a parabola with vertex (9, 10).
**A:** y = a(x - 9)^2 + 10.

**Card 410. Q:** A teacher asks: what is 10 squared?
**A:** 100.

**Card 411. Q:** A teacher asks: simplify x^13 / x^10.
**A:** x^3. Subtract exponents.

**Card 412. Q:** A teacher asks: what is sqrt(144)?
**A:** 12 (principal root is non-negative).

**Card 413. Q:** A teacher asks: convert 270 degrees to radians.
**A:** 3/2pi radians. Multiply by pi/180.

**Card 414. Q:** A teacher asks: if sin A = 11/16 in a right triangle, what ratio is that?
**A:** Opposite side divided by hypotenuse.

**Card 415. Q:** What is sin 2A in terms of sin A and cos A?
**A:** 2 sin A cos A.

**Card 416. Q:** A teacher asks: a triangle has angles 66 and 68 degrees. Third angle?
**A:** 46 degrees. Subtract from 180.

**Card 417. Q:** A teacher asks: area of a circle radius 10?
**A:** 100pi square units. Area = pi r^2.

**Card 418. Q:** A teacher asks: circumference of a circle radius 11?
**A:** 22pi units. Circumference = 2pi r.

**Card 419. Q:** A teacher asks: hypotenuse of legs 27 and 36?
**A:** 45. Use Pythagoras (3-4-5 scaled).

**Card 420. Q:** A teacher asks: interior angle sum of a polygon with 13 sides?
**A:** 1980 degrees. Formula (n - 2) x 180.

**Card 421. Q:** A teacher asks: arithmetic sequence: first term 10, difference 11. Term 5?
**A:** 54. Use a + 4d.

**Card 422. Q:** A teacher asks: geometric sequence: first term 9, ratio 2. Term 4?
**A:** 72. Use a r^3.

**Card 423. Q:** A teacher asks: sum of first 13 positive integers?
**A:** 91. Use n(n+1)/2.

**Card 424. Q:** A teacher asks: infinite geometric sum: a = 20, r = 1/2.
**A:** 40. Use a/(1-r).

**Card 425. Q:** A teacher asks: what does lim x-> 10 of (x + 9) equal?
**A:** 19. Substitute the value (continuous).

**Card 426. Q:** A teacher asks: differentiate x^11.
**A:** 11x^10. Power rule.

**Card 427. Q:** For homework practice, differentiate 10x^2 + 9x.
**A:** 20x + 9. Differentiate term by term.

**Card 428. Q:** A teacher asks: integrate x^9 (indefinite).
**A:** x^10/10 + C. Increase power, divide by new power.

**Card 429. Q:** A teacher asks: integral of 10 from 0 to 11?
**A:** 110. Constant times interval length.

**Card 430. Q:** A local maximum can occur where f' changes sign from...?
**A:** Positive to negative.

**Card 431. Q:** A teacher asks: magnitude of vector (27, 36)?
**A:** 45. Pythagoras on components.

**Card 432. Q:** A teacher asks: dot product of (9, 2) and (3, 10)?
**A:** 47. Multiply matching parts and add.

**Card 433. Q:** How do you get a unit vector in direction u?
**A:** Divide u by |u|.

**Card 434. Q:** A teacher asks: determinant of [[11, 1], [2, 10]]?
**A:** 108. Use ad - bc.

**Card 435. Q:** A teacher asks: trace of [[10, 5], [1, 12]]?
**A:** 22. Add diagonal entries.

**Card 436. Q:** P(rolling a number over 4) on a fair die?
**A:** 2/6 = 1/3.

**Card 437. Q:** A teacher asks: a bag has 10 red and 10 blue balls. P(red)?
**A:** 1/2. Equal numbers of red and blue.

**Card 438. Q:** A teacher asks: how many ways to choose 2 from 13?
**A:** 78. Use C(n,2) = n(n-1)/2.

**Card 439. Q:** A teacher asks: mean of 10, 12, 14?
**A:** 12. The middle value here.

**Card 440. Q:** A teacher asks: median of 9, 11, 16, 18, 20?
**A:** 16. Middle ordered value.

**Card 441. Q:** A teacher asks: range of data from 10 to 25?
**A:** 15. Maximum minus minimum.

**Card 442. Q:** A teacher asks: if P(A) = 9/10, what is P(not A)?
**A:** 1/10. Complement rule 1 - P(A).

**Card 443. Q:** A teacher asks: next term: 10, 13, 16, 19, ...?
**A:** 22. Add 3 each time.

**Card 444. Q:** A teacher asks: is 30 even or odd, and why?
**A:** Even, because it is twice an integer.

**Card 445. Q:** A teacher asks: contrapositive of: if x > 13 then x > 10.
**A:** If x <= 10 then x <= 13.

**Card 446. Q:** Negation of 'every triangle has 3 sides'?
**A:** At least one triangle does not have 3 sides.

**Card 447. Q:** A teacher asks: speed: 220 km in 2 hours?
**A:** 110 km/h. Distance divided by time.

**Card 448. Q:** 50A teacher asks: % of 200 is what number?
**A:** 100. Multiply 200 by the percentage as a decimal.

**Card 449. Q:** A teacher asks: ratio 10:10 simplified?
**A:** 1:1. Divide both parts by the same number.

**Card 450. Q:** A teacher asks: if x + 11 = 26, what is x?
**A:** 15. Subtract 11 from both sides.

**Card 451. Q:** In a class test, what is 12 + 23?
**A:** 35. Add the numbers directly.

**Card 452. Q:** In a class test, solve 11x = 165.
**A:** x = 15. Divide both sides by 11.

**Card 453. Q:** In a class test, what is the slope of y = 11x - 10?
**A:** 11, the coefficient of x.

**Card 454. Q:** In a class test, expand (x + 11)^2.
**A:** x^2 + 22x + 121.

**Card 455. Q:** In a class test, factor x^2 - 144.
**A:** (x - 12)(x + 12), difference of squares.

**Card 456. Q:** In a class test, what is log_10(10^11)?
**A:** 11. Logarithm undoes the power of 10.

**Card 457. Q:** In a class test, if f(x) = 11x + 3, what is f(10)?
**A:** 113. Substitute x = 10.

**Card 458. Q:** A teacher asks: what is the y-intercept of y = 10x + 13?
**A:** 13, the value when x = 0.

**Card 459. Q:** In a class test, state the vertex form of a parabola with vertex (10, 11).
**A:** y = a(x - 10)^2 + 11.

**Card 460. Q:** In a class test, what is 11 squared?
**A:** 121.

**Card 461. Q:** In a class test, simplify x^14 / x^11.
**A:** x^3. Subtract exponents.

**Card 462. Q:** In a class test, what is sqrt(169)?
**A:** 13 (principal root is non-negative).

**Card 463. Q:** In a class test, convert 300 degrees to radians.
**A:** 5/3pi radians. Multiply by pi/180.

**Card 464. Q:** In a class test, if sin A = 12/17 in a right triangle, what ratio is that?
**A:** Opposite side divided by hypotenuse.

**Card 465. Q:** What is cos 2A in terms of cos^2 A and sin^2 A?
**A:** cos^2 A - sin^2 A.

**Card 466. Q:** In a class test, a triangle has angles 68 and 69 degrees. Third angle?
**A:** 43 degrees. Subtract from 180.

**Card 467. Q:** In a class test, area of a circle radius 11?
**A:** 121pi square units. Area = pi r^2.

**Card 468. Q:** In a class test, circumference of a circle radius 12?
**A:** 24pi units. Circumference = 2pi r.

**Card 469. Q:** In a class test, hypotenuse of legs 30 and 40?
**A:** 50. Use Pythagoras (3-4-5 scaled).

**Card 470. Q:** In a class test, interior angle sum of a polygon with 14 sides?
**A:** 2160 degrees. Formula (n - 2) x 180.

**Card 471. Q:** In a class test, arithmetic sequence: first term 11, difference 12. Term 5?
**A:** 59. Use a + 4d.

**Card 472. Q:** In a class test, geometric sequence: first term 10, ratio 2. Term 4?
**A:** 80. Use a r^3.

**Card 473. Q:** In a class test, sum of first 14 positive integers?
**A:** 105. Use n(n+1)/2.

**Card 474. Q:** In a class test, infinite geometric sum: a = 22, r = 1/2.
**A:** 44. Use a/(1-r).

**Card 475. Q:** In a class test, what does lim x-> 11 of (x + 10) equal?
**A:** 21. Substitute the value (continuous).

**Card 476. Q:** In a class test, differentiate x^12.
**A:** 12x^11. Power rule.

**Card 477. Q:** A teacher asks: differentiate 11x^2 + 10x.
**A:** 22x + 10. Differentiate term by term.

**Card 478. Q:** In a class test, integrate x^10 (indefinite).
**A:** x^11/11 + C. Increase power, divide by new power.

**Card 479. Q:** In a class test, integral of 11 from 0 to 12?
**A:** 132. Constant times interval length.

**Card 480. Q:** A local minimum can occur where f' changes sign from...?
**A:** Negative to positive.

**Card 481. Q:** In a class test, magnitude of vector (30, 40)?
**A:** 50. Pythagoras on components.

**Card 482. Q:** In a class test, dot product of (10, 2) and (3, 11)?
**A:** 52. Multiply matching parts and add.

**Card 483. Q:** What is |u + v| at most, by triangle inequality?
**A:** |u| + |v|.

**Card 484. Q:** In a class test, determinant of [[12, 1], [2, 11]]?
**A:** 130. Use ad - bc.

**Card 485. Q:** In a class test, trace of [[11, 5], [1, 13]]?
**A:** 24. Add diagonal entries.

**Card 486. Q:** P(drawing a red card) from 52 cards?
**A:** 26/52 = 1/2.

**Card 487. Q:** In a class test, a bag has 11 red and 11 blue balls. P(red)?
**A:** 1/2. Equal numbers of red and blue.

**Card 488. Q:** In a class test, how many ways to choose 2 from 14?
**A:** 91. Use C(n,2) = n(n-1)/2.

**Card 489. Q:** In a class test, mean of 11, 13, 15?
**A:** 13. The middle value here.

**Card 490. Q:** In a class test, median of 10, 12, 17, 19, 21?
**A:** 17. Middle ordered value.

**Card 491. Q:** In a class test, range of data from 11 to 26?
**A:** 15. Maximum minus minimum.

**Card 492. Q:** In a class test, if P(A) = 10/10, what is P(not A)?
**A:** 0/10. Complement rule 1 - P(A).

**Card 493. Q:** In a class test, next term: 11, 14, 17, 20, ...?
**A:** 23. Add 3 each time.

**Card 494. Q:** In a class test, is 32 even or odd, and why?
**A:** Even, because it is twice an integer.

**Card 495. Q:** In a class test, contrapositive of: if x > 14 then x > 11.
**A:** If x <= 11 then x <= 14.

**Card 496. Q:** Negation of 'at least one door is open'?
**A:** No door is open.

**Card 497. Q:** In a class test, speed: 240 km in 2 hours?
**A:** 120 km/h. Distance divided by time.

**Card 498. Q:** 55In a class test, % of 200 is what number?
**A:** 110. Multiply 200 by the percentage as a decimal.

**Card 499. Q:** In a class test, ratio 11:11 simplified?
**A:** 1:1. Divide both parts by the same number.

**Card 500. Q:** In a class test, if x + 12 = 28, what is x?
**A:** 16. Subtract 12 from both sides.


## Multiple Choice Questions (750)

**1.** If 2x + 1 = 9, what is x?
- A. 6
- B. 4
- C. 2
- D. -4
**Answer: B.** Subtract 1, then divide by 2: x = 4.

**2.** The larger root of x^2 - x - 2 = 0 is:
- A. -1
- B. 4
- C. 2
- D. -3
**Answer: C.** Factor as (x - 2)(x - -1) = 0, so roots are 2 and -1.

**3.** Simplify (x^2)(x^3) / x^1 for x != 0.
- A. x^3
- B. x^5
- C. x^6
- D. x^4
**Answer: D.** Add exponents on top and subtract the denominator exponent.

**4.** If log_2(x) = 3, what is x?
- A. 4
- B. 16
- C. 8
- D. 30
**Answer: C.** x = 2^3 = 8.

**5.** A book priced at 100 birr rises by 10%. Its new price in birr is:
- A. 90
- B. 100
- C. 110
- D. 120
**Answer: C.** New price = 100 x 110/100 = 110 birr.

**6.** 140 birr is shared in the ratio 2:5. The larger share in birr is:
- A. 40
- B. 80
- C. 120
- D. 100
**Answer: D.** There are 7 parts, each 20 birr; larger share is 5 x 20.

**7.** If x + y = 8 and x - y = 4, what is xy?
- A. 12
- B. 20
- C. 4
- D. 32
**Answer: A.** Adding gives x = 6, so y = 2 and xy = 12.

**8.** The solution of 2x - 1 > 7 is:
- A. x > 4
- B. x < 4
- C. x > 3
- D. x < 5
**Answer: A.** Add 1 and divide by positive 2; direction stays.

**9.** The solutions of |x - 3| = 5 are:
- A. -2 and 7
- B. -2 and 8
- C. -1 and 8
- D. -8 and 8
**Answer: B.** x - 3 = 5 or x - 3 = -5.

**10.** In (x + 2)(x + 5), the coefficient of x is:
- A. 5
- B. 7
- C. 9
- D. 10
**Answer: B.** Coefficient is 2 + 5 = 7.

**11.** If 2/5 = 8/y, what is y?
- A. 15
- B. 20
- C. 25
- D. 8
**Answer: B.** Cross-multiply; the numerator was multiplied by the same factor as the denominator must be.

**12.** Simplify sqrt(8).
- A. 3sqrt(2)
- B. 2sqrt(3)
- C. 2sqrt(2)
- D. 1sqrt(2)
**Answer: C.** 8 = 4 x 2, and sqrt(4) = 2.

**13.** The slope of the line through (1, 1) and (3, -5) is:
- A. -2
- B. -4
- C. 3
- D. -3
**Answer: D.** Slope = (-5 - 1)/(3 - 1) = -3.

**14.** The distance between (0, 0) and (3, 4) is:
- A. 6
- B. 5
- C. 7
- D. 4
**Answer: B.** By Pythagoras, sqrt(9 + 16) = 5.

**15.** If f(x) = x^2 - x + 3, what is f(4)?
- A. 14
- B. 16
- C. 15
- D. 23
**Answer: C.** Substitute x = 4 and simplify.

**16.** If f(x) = 2x + 1 and g(x) = x - 1, what is f(g(5))?
- A. 9
- B. 7
- C. 11
- D. 13
**Answer: A.** g(5) = 4, then f(4) = 2(4) + 1.

**17.** If f(x) = 2x + 1, what is f^-1(7)?
- A. 4
- B. 3
- C. 2
- D. 7
**Answer: B.** Solve 7 = 2x + 1, giving x = 3.

**18.** The domain of f(x) = sqrt(x - 2) is:
- A. x > 2
- B. x <= 2
- C. x >= 2
- D. x >= 1
**Answer: C.** The expression inside a square root must be non-negative.

**19.** The vertex of y = (x - 2)^2 + 1 is:
- A. (-2, 1)
- B. (2, 1)
- C. (2, -1)
- D. (1, 2)
**Answer: B.** Vertex form y = (x - h)^2 + c has vertex (h, c).

**20.** A culture of 200 cells doubles every hour. After 3 hours the count is:
- A. 1200
- B. 1600
- C. 1400
- D. 1800
**Answer: B.** Three doublings multiply by 2^3 = 8: 200 x 8.

**21.** If log_3(x - 2) = 2, what is x?
- A. 8
- B. 11
- C. 14
- D. 7
**Answer: B.** x - 2 = 3^2 = 9, so x = 11.

**22.** The exact value of sin 30 degrees is:
- A. sqrt(3)/2
- B. 1/sqrt(2)
- C. 0
- D. 1/2
**Answer: D.** This is a standard special-angle value.

**23.** If sin^2(20 degrees) + cos^2(20 degrees) is simplified, the result is:
- A. 1
- B. 0
- C. 2
- D. -1
**Answer: A.** The Pythagorean identity gives 1 for any angle.

**24.** In a right triangle, the side opposite angle A is 3 and the adjacent side is 4. tan A is:
- A. 4/3
- B. 3/4
- C. 3/5
- D. 4/5
**Answer: B.** tan = opposite/adjacent = 3/4 after cancelling the scale.

**25.** 30 degrees in radians is:
- A. pi/4
- B. pi/3
- C. pi/6
- D. pi/2
**Answer: C.** Multiply degrees by pi/180 and simplify.

**26.** If cos A = 4/5 and A is acute, sin A is:
- A. 4/5
- B. 3/5
- C. 3/4
- D. 5/3
**Answer: B.** sin^2 A = 1 - 16/25 = 9/25; take the positive root.

**27.** Two angles of a triangle are 40 degrees and 50 degrees. The third angle is:
- A. 100 degrees
- B. 80 degrees
- C. 90 degrees
- D. 95 degrees
**Answer: C.** Angles in a triangle sum to 180 degrees.

**28.** A right triangle has legs 3 cm and 4 cm. Its hypotenuse in cm is:
- A. 5
- B. 7
- C. 3
- D. 9
**Answer: A.** sqrt(3^2 + 4^2) = 5.

**29.** A circle has radius 2 cm. Its area in cm^2 is:
- A. 6pi
- B. 4pi
- C. 9pi
- D. pi
**Answer: B.** Area = pi r^2.

**30.** An arc of a circle of radius 2 cm subtends 90 degrees at the centre. Its length in cm is:
- A. pi
- B. 2pi
- C. 3pi
- D. 0pi
**Answer: A.** Arc length is the fraction of circumference 2pi r.

**31.** Two similar triangles have corresponding sides 2 cm and 4 cm. If the smaller area is 10 cm^2, the larger area in cm^2 is:
- A. 20
- B. 30
- C. 50
- D. 40
**Answer: D.** Linear scale factor 2 gives area scale factor 4.

**32.** The circle (x - 1)^2 + (y + 2)^2 = 9 has centre and radius:
- A. (1, -2), 3
- B. (-1, 2), 3
- C. (1, -2), 9
- D. (2, 1), 3
**Answer: A.** Compare with (x - h)^2 + (y - c)^2 = r^2.

**33.** The parabola y = -2x^2 + 1 opens:
- A. upward, min value 1
- B. downward, max value 1
- C. downward, max value -1
- D. upward, max value 1
**Answer: B.** Negative leading coefficient opens downward; vertex is (0, 1).

**34.** The sum of interior angles of a 5-sided polygon in degrees is:
- A. 540
- B. 720
- C. 270
- D. 900
**Answer: A.** Sum = (5 - 2) x 180.

**35.** An arithmetic sequence starts 3, 5, 7, ... Its term number 10 is:
- A. 23
- B. 19
- C. 25
- D. 21
**Answer: D.** a_n = a + (n - 1)d = 3 + 9 x 2.

**36.** The sum of the first 10 terms of 2, 4, 6, ... is:
- A. 110
- B. 120
- C. 100
- D. 130
**Answer: A.** S_n = n/2 [2a + (n - 1)d] with n = 10.

**37.** A geometric sequence starts 1, 2, 4, ... Its term number 5 is:
- A. 32
- B. 8
- C. 16
- D. 17
**Answer: C.** a_n = a r^(n-1) = 1 x 2^4.

**38.** In a class test, The sum of the first 5 terms of 1, 2, 4, ... is:
- A. 32
- B. 30
- C. 33
- D. 31
**Answer: D.** S_n = a(2^n - 1) for ratio 2.

**39.** The infinite series 6 + 3 + 3/2 + ... with ratio 1/2 sums to:
- A. 12
- B. 6
- C. 18
- D. 14
**Answer: A.** S = a/(1 - r) = a/(1 - 1/2) = 2a.

**40.** The value of the sum of (2i + 1) for i = 1 to 10 is:
- A. 122
- B. 120
- C. 118
- D. 130
**Answer: B.** It is the sum of odd numbers from 3 to 21.

**41.** lim (x -> 2) (x^2 - 4)/(x - 2) equals:
- A. 4
- B. 2
- C. 6
- D. 0
**Answer: A.** Factor as (x - 2)(x + 2)/(x - 2) = x + 2.

**42.** lim (x -> infinity) (2x^2 + 3)/(5x^2 - 1) equals:
- A. 2/5
- B. 5/2
- C. 1
- D. 0
**Answer: A.** Divide top and bottom by x^2; leading coefficients remain.

**43.** If f(x) = 2x^3, then f'(x) is:
- A. 2x^2
- B. 6x^3
- C. 3x^2
- D. 6x^2
**Answer: D.** Power rule: multiply by the exponent and reduce it by 1.

**44.** If f(x) = (x + 2)^3, then f'(1) is:
- A. 27
- B. 33
- C. 21
- D. 39
**Answer: A.** f'(x) = 3(x + 2)^2; substitute x = 1.

**45.** The derivative of sin x with respect to x is:
- A. -cos x
- B. -sin x
- C. cos x
- D. tan x
**Answer: C.** This is a standard derivative rule.

**46.** The slope of the tangent to y = x^2 + 2x at x = 1 is:
- A. 0
- B. 3
- C. 4
- D. 6
**Answer: C.** dy/dx = 2x + 2; at x = 1 this is 4.

**47.** The integral of x^2 from 0 to 2 is:
- A. 11/3
- B. 2
- C. 8/3
- D. 8
**Answer: C.** Antiderivative x^3/3 evaluated from 0 to 2.

**48.** An antiderivative of 2x + 1 is:
- A. 2x^2 + x + C
- B. x^2 + x + C
- C. x^2 + C
- D. 2x + C
**Answer: B.** Integrate term by term and add a constant.

**49.** The area under y = x from x = 0 to x = 3 is:
- A. 13/2
- B. 9
- C. 3/2
- D. 9/2
**Answer: D.** It is a triangle, or integral of x giving x^2/2.

**50.** A rectangle has perimeter 40 cm. Its maximum possible area in cm^2 is:
- A. 100
- B. 90
- C. 110
- D. 50
**Answer: A.** Maximum occurs for a square of side 10 cm.

**51.** The magnitude of vector (3, 4) is:
- A. 7
- B. 3
- C. 5
- D. 9
**Answer: C.** sqrt(3^2 + 4^2) = 5.

**52.** The dot product of (1, 2) and (3, 2) is:
- A. 12
- B. 7
- C. 2
- D. 8
**Answer: B.** Multiply matching components and add.

**53.** If u = (2, 1) and v = (3, 2), then 2u - v is:
- A. (3, 0)
- B. (1, 0)
- C. (1, 2)
- D. (-1, -2)
**Answer: B.** Double u componentwise, then subtract v.

**54.** Vectors (4, 4) and (2, t) are perpendicular. t is:
- A. -2
- B. 0
- C. -4
- D. 2
**Answer: A.** Dot product zero: 4(2) + 4t = 0.

**55.** The area of the parallelogram with sides (3, 1) and (2, 4) is:
- A. 14
- B. 6
- C. 18
- D. 10
**Answer: D.** Area is the absolute determinant of the two side vectors.

**56.** For A = [[2, 1], [1, 2]] and B = [[3, 1], [2, 3]], the (1,1) entry of AB is:
- A. 12
- B. 4
- C. 8
- D. 16
**Answer: C.** Row 1 of A times column 1 of B: 2x3 + 1x2.

**57.** The determinant of [[3, 1], [2, 4]] is:
- A. 16
- B. 10
- C. 4
- D. 14
**Answer: B.** det = 3x4 - 1x2.

**58.** If [[1, 1], [1, -1]] [x, y]^T = [5, 1]^T, then x is:
- A. 2
- B. 3
- C. 5
- D. 1
**Answer: B.** This is x + y and x - y; adding gives 2x.

**59.** A fair die is rolled. P(even) is:
- A. 5/8
- B. 3/8
- C. 2/3
- D. 1/2
**Answer: D.** Probability = favourable outcomes / total equally likely outcomes.

**60.** A fair coin is tossed 2 times. P(at least one head) is:
- A. 1/4
- B. 1/2
- C. 1/3
- D. 3/4
**Answer: D.** Use complement: 1 - P(no heads).

**61.** The number of ways to choose 2 students from 6 students is:
- A. 27
- B. 21
- C. 9
- D. 15
**Answer: D.** C(6, 2) = 15; order does not matter.

**62.** The number of ways to award distinct gold, silver and bronze medals among 5 athletes is:
- A. 10
- B. 60
- C. 65
- D. 55
**Answer: B.** P(5, 3) = 5 x 4 x 3; order matters.

**63.** In a class, 10 girls and 13 boys passed a test. Given a student passed, P(the student is a girl) is:
- A. 13/23
- B. 10/23
- C. 10/33
- D. 8/23
**Answer: B.** Restrict the sample space to students who passed.

**64.** The mean of 2, 4, 6, 8, 10 is:
- A. 8
- B. 4
- C. 6
- D. 7
**Answer: C.** Add the five values and divide by 5.

**65.** The median of 2, 4, 4, 7, 11 is:
- A. 2
- B. 7
- C. 11
- D. 4
**Answer: D.** The middle value in ordered data is the median.

**66.** The population variance of 8, 10, 12 is:
- A. 8
- B. 4/3
- C. 2
- D. 8/3
**Answer: D.** Squared deviations are 4, 0, 4; average them.

**67.** A game pays 20 birr if a fair die shows 6, otherwise 0. Expected payout in birr is:
- A. 16/3
- B. 20/3
- C. 10/3
- D. 10
**Answer: C.** Expected value = prize x 1/6.

**68.** The next term in 2, 5, 10, 17, ... is:
- A. 28
- B. 26
- C. 24
- D. 30
**Answer: B.** Differences increase by 2: 3, 5, 7, then 9.

**69.** If it rains, then the ground is wet. The contrapositive is:
- A. If the ground is wet, then it rains
- B. If not (it rains), then not (the ground is wet)
- C. If not (the ground is wet), then not (it rains)
- D. If it rains, then not (the ground is wet)
**Answer: C.** Contrapositive reverses and negates both parts; it is logically equivalent.

**70.** In a group, 15 study maths, 13 study physics, 5 study both, and 7 study neither. The group size is:
- A. 35
- B. 30
- C. 25
- D. 33
**Answer: B.** Add only-maths, only-physics, both and neither.

**71.** With 3 boxes, the smallest number of balls guaranteeing two in the same box is:
- A. 3
- B. 4
- C. 5
- D. 6
**Answer: B.** One more ball than boxes forces a repeat by pigeonhole.

**72.** The remainder when 11^2 is divided by 7 is:
- A. 3
- B. 4
- C. 2
- D. 5
**Answer: C.** 11^2 = 121; divide by 7 and take the remainder.

**73.** A bus travels 60 km in 2 hours at constant speed. Its speed in km/h is:
- A. 40
- B. 20
- C. 30
- D. 120
**Answer: C.** Speed = distance / time.

**74.** A parent is 24 years older than a child now aged 8. In 10 years, the parent's age will be:
- A. 32
- B. 42
- C. 44
- D. 40
**Answer: B.** Add the age gap and then the 10 years.

**75.** In a survey of 200 students, 20% chose engineering. How many chose engineering?
- A. 40
- B. 50
- C. 30
- D. 60
**Answer: A.** 20% of 200 = 40.

**76.** In a class test, if 3x + 4 = 19, what is x?
- A. 5
- B. 7
- C. 3
- D. -5
**Answer: A.** Subtract 4, then divide by 3: x = 5.

**77.** In a class test, The larger root of x^2 - x - 6 = 0 is:
- A. -2
- B. 5
- C. -4
- D. 3
**Answer: D.** Factor as (x - 3)(x - -2) = 0, so roots are 3 and -2.

**78.** In a class test, simplify (x^3)(x^4) / x^2 for x != 0.
- A. x^4
- B. x^6
- C. x^5
- D. x^7
**Answer: C.** Add exponents on top and subtract the denominator exponent.

**79.** In a class test, if log_2(x) = 4, what is x?
- A. 8
- B. 32
- C. 40
- D. 16
**Answer: D.** x = 2^4 = 16.

**80.** In a class test, a book priced at 150 birr rises by 15%. Its new price in birr is:
- A. 152
- B. 162
- C. 182
- D. 172
**Answer: D.** New price = 150 x 115/100 = 172 birr.

**81.** 270 In a class test, birr is shared in the ratio 3:6. The larger share in birr is:
- A. 90
- B. 160
- C. 180
- D. 200
**Answer: C.** There are 9 parts, each 30 birr; larger share is 6 x 30.

**82.** In a class test, if x + y = 10 and x - y = 4, what is xy?
- A. 29
- B. 13
- C. 40
- D. 21
**Answer: D.** Adding gives x = 7, so y = 3 and xy = 21.

**83.** In a class test, The solution of 3x - 2 > 13 is:
- A. x > 5
- B. x < 5
- C. x > 4
- D. x < 6
**Answer: A.** Add 2 and divide by positive 3; direction stays.

**84.** In a class test, The solutions of |x - 4| = 6 are:
- A. -2 and 9
- B. -1 and 10
- C. -10 and 10
- D. -2 and 10
**Answer: D.** x - 4 = 6 or x - 4 = -6.

**85.** In a class test, in (x + 3)(x + 6), the coefficient of x is:
- A. 7
- B. 11
- C. 18
- D. 9
**Answer: D.** Coefficient is 3 + 6 = 9.

**86.** In a class test, if 3/6 = 15/y, what is y?
- A. 25
- B. 30
- C. 35
- D. 15
**Answer: B.** Cross-multiply; the numerator was multiplied by the same factor as the denominator must be.

**87.** In a class test, simplify sqrt(27).
- A. 4sqrt(3)
- B. 3sqrt(4)
- C. 3sqrt(3)
- D. 2sqrt(3)
**Answer: C.** 27 = 9 x 3, and sqrt(9) = 3.

**88.** In a class test, The slope of the line through (2, 3) and (4, -1) is:
- A. -2
- B. -1
- C. -3
- D. 2
**Answer: A.** Slope = (-1 - 3)/(4 - 2) = -2.

**89.** In a class test, The distance between (0, 0) and (6, 8) is:
- A. 12
- B. 14
- C. 10
- D. 8
**Answer: C.** By Pythagoras, sqrt(36 + 64) = 10.

**90.** If f(x) = x^2 - 2x + 4, what is f(5)?
- A. 18
- B. 19
- C. 20
- D. 39
**Answer: B.** Substitute x = 5 and simplify.

**91.** In a class test, if f(x) = 3x + 1 and g(x) = x - 2, what is f(g(6))?
- A. 11
- B. 15
- C. 13
- D. 17
**Answer: C.** g(6) = 4, then f(4) = 3(4) + 1.

**92.** In a class test, if f(x) = 3x + 2, what is f^-1(14)?
- A. 5
- B. 4
- C. 3
- D. 14
**Answer: B.** Solve 14 = 3x + 2, giving x = 4.

**93.** In a class test, The domain of f(x) = sqrt(x - 3) is:
- A. x > 3
- B. x <= 3
- C. x >= 2
- D. x >= 3
**Answer: D.** The expression inside a square root must be non-negative.

**94.** In a class test, The vertex of y = (x - 3)^2 + 2 is:
- A. (-3, 2)
- B. (3, -2)
- C. (2, 3)
- D. (3, 2)
**Answer: D.** Vertex form y = (x - h)^2 + c has vertex (h, c).

**95.** In a class test, a culture of 300 cells doubles every hour. After 3 hours the count is:
- A. 1800
- B. 2100
- C. 2700
- D. 2400
**Answer: D.** Three doublings multiply by 2^3 = 8: 300 x 8.

**96.** In a class test, if log_3(x - 3) = 2, what is x?
- A. 9
- B. 15
- C. 12
- D. 6
**Answer: C.** x - 3 = 3^2 = 9, so x = 12.

**97.** The exact value of cos 60 degrees is:
- A. sqrt(3)/2
- B. 1/2
- C. 1/sqrt(2)
- D. 1
**Answer: B.** This is a standard special-angle value.

**98.** In a class test, if sin^2(21 degrees) + cos^2(21 degrees) is simplified, the result is:
- A. 0
- B. 2
- C. -1
- D. 1
**Answer: D.** The Pythagorean identity gives 1 for any angle.

**99.** In a class test, in a right triangle, the side opposite angle A is 6 and the adjacent side is 8. tan A is:
- A. 4/3
- B. 3/4
- C. 3/5
- D. 4/5
**Answer: B.** tan = opposite/adjacent = 3/4 after cancelling the scale.

**100.** 45 In a class test, degrees in radians is:
- A. pi/6
- B. pi/4
- C. pi/3
- D. pi/2
**Answer: B.** Multiply degrees by pi/180 and simplify.

**101.** In a class test, if cos A = 12/13 and A is acute, sin A is:
- A. 12/13
- B. 5/12
- C. 13/5
- D. 5/13
**Answer: D.** sin^2 A = 1 - 144/169 = 25/169; take the positive root.

**102.** In a class test, two angles of a triangle are 45 degrees and 53 degrees. The third angle is:
- A. 92 degrees
- B. 72 degrees
- C. 87 degrees
- D. 82 degrees
**Answer: D.** Angles in a triangle sum to 180 degrees.

**103.** In a class test, a right triangle has legs 6 cm and 8 cm. Its hypotenuse in cm is:
- A. 12
- B. 10
- C. 8
- D. 14
**Answer: B.** sqrt(6^2 + 8^2) = 10.

**104.** In a class test, a circle has radius 3 cm. Its area in cm^2 is:
- A. 11pi
- B. 16pi
- C. 4pi
- D. 9pi
**Answer: D.** Area = pi r^2.

**105.** In a class test, an arc of a circle of radius 3 cm subtends 180 degrees at the centre. Its length in cm is:
- A. 4pi
- B. 3pi
- C. 5pi
- D. 2pi
**Answer: B.** Arc length is the fraction of circumference 2pi r.

**106.** In a class test, two similar triangles have corresponding sides 3 cm and 6 cm. If the smaller area is 15 cm^2, the larger area in cm^2 is:
- A. 30
- B. 45
- C. 75
- D. 60
**Answer: D.** Linear scale factor 2 gives area scale factor 4.

**107.** In a class test, The circle (x - 2)^2 + (y + 3)^2 = 16 has centre and radius:
- A. (-2, 3), 4
- B. (2, -3), 4
- C. (2, -3), 16
- D. (3, 2), 4
**Answer: B.** Compare with (x - h)^2 + (y - c)^2 = r^2.

**108.** In a class test, The parabola y = -3x^2 + 2 opens:
- A. upward, min value 2
- B. downward, max value -2
- C. downward, max value 2
- D. upward, max value 2
**Answer: C.** Negative leading coefficient opens downward; vertex is (0, 2).

**109.** In a class test, The sum of interior angles of a 6-sided polygon in degrees is:
- A. 900
- B. 360
- C. 720
- D. 1080
**Answer: C.** Sum = (6 - 2) x 180.

**110.** In a class test, an arithmetic sequence starts 4, 7, 10, ... Its term number 11 is:
- A. 37
- B. 31
- C. 34
- D. 40
**Answer: C.** a_n = a + (n - 1)d = 4 + 10 x 3.

**111.** For revision practice, The sum of the first 11 terms of 3, 6, 9, ... is:
- A. 198
- B. 209
- C. 187
- D. 220
**Answer: A.** S_n = n/2 [2a + (n - 1)d] with n = 11.

**112.** In a class test, a geometric sequence starts 2, 4, 8, ... Its term number 6 is:
- A. 128
- B. 32
- C. 64
- D. 66
**Answer: C.** a_n = a r^(n-1) = 2 x 2^5.

**113.** A student asks: The sum of the first 6 terms of 2, 4, 8, ... is:
- A. 128
- B. 124
- C. 126
- D. 130
**Answer: C.** S_n = a(2^n - 1) for ratio 2.

**114.** The infinite series 8 + 4 + 2 + ... with ratio 1/2 sums to:
- A. 16
- B. 8
- C. 24
- D. 18
**Answer: A.** S = a/(1 - r) = a/(1 - 1/2) = 2a.

**115.** In a class test, The value of the sum of (2i + 1) for i = 1 to 11 is:
- A. 145
- B. 141
- C. 143
- D. 154
**Answer: C.** It is the sum of odd numbers from 3 to 23.

**116.** In a class test, lim (x -> 3) (x^2 - 9)/(x - 3) equals:
- A. 3
- B. 8
- C. 0
- D. 6
**Answer: D.** Factor as (x - 3)(x + 3)/(x - 3) = x + 3.

**117.** In a class test, lim (x -> infinity) (3x^2 + 3)/(6x^2 - 1) equals:
- A. 3/6
- B. 6/3
- C. 1
- D. 0
**Answer: A.** Divide top and bottom by x^2; leading coefficients remain.

**118.** In a class test, if f(x) = 3x^4, then f'(x) is:
- A. 3x^3
- B. 12x^3
- C. 12x^4
- D. 4x^3
**Answer: B.** Power rule: multiply by the exponent and reduce it by 1.

**119.** In a class test, if f(x) = (x + 3)^3, then f'(2) is:
- A. 75
- B. 81
- C. 69
- D. 87
**Answer: A.** f'(x) = 3(x + 3)^2; substitute x = 2.

**120.** The derivative of cos x with respect to x is:
- A. sin x
- B. -sin x
- C. -cos x
- D. cos x
**Answer: B.** This is a standard derivative rule.

**121.** In a class test, The slope of the tangent to y = x^2 + 3x at x = 2 is:
- A. 7
- B. 1
- C. 5
- D. 9
**Answer: A.** dy/dx = 2x + 3; at x = 2 this is 7.

**122.** In a class test, The integral of x^2 from 0 to 3 is:
- A. 9
- B. 10
- C. 9/2
- D. 27
**Answer: A.** Antiderivative x^3/3 evaluated from 0 to 3.

**123.** In a class test, an antiderivative of 3x + 2 is:
- A. 3/2x^2 + 2x + C
- B. 3x^2 + 2x + C
- C. 3/2x^2 + C
- D. 3x + C
**Answer: A.** Integrate term by term and add a constant.

**124.** In a class test, The area under y = x from x = 0 to x = 4 is:
- A. 10
- B. 16
- C. 8
- D. 2
**Answer: C.** It is a triangle, or integral of x giving x^2/2.

**125.** In a class test, a rectangle has perimeter 44 cm. Its maximum possible area in cm^2 is:
- A. 111
- B. 131
- C. 60
- D. 121
**Answer: D.** Maximum occurs for a square of side 11 cm.

**126.** In a class test, The magnitude of vector (6, 8) is:
- A. 12
- B. 8
- C. 14
- D. 10
**Answer: D.** sqrt(6^2 + 8^2) = 10.

**127.** In a class test, The dot product of (2, 3) and (4, 0) is:
- A. 13
- B. 3
- C. 8
- D. 12
**Answer: C.** Multiply matching components and add.

**128.** In a class test, if u = (3, 2) and v = (4, 2), then 2u - v is:
- A. (2, 2)
- B. (4, 2)
- C. (2, 4)
- D. (0, 0)
**Answer: A.** Double u componentwise, then subtract v.

**129.** In a class test, vectors (6, 4) and (2, t) are perpendicular. t is:
- A. -1
- B. -3
- C. -5
- D. 3
**Answer: B.** Dot product zero: 6(2) + 4t = 0.

**130.** In a class test, The area of the parallelogram with sides (4, 2) and (3, 5) is:
- A. 18
- B. 10
- C. 14
- D. 22
**Answer: C.** Area is the absolute determinant of the two side vectors.

**131.** In a class test, for A = [[3, 2], [1, 2]] and B = [[4, 1], [2, 3]], the (1,1) entry of AB is:
- A. 20
- B. 12
- C. 24
- D. 16
**Answer: D.** Row 1 of A times column 1 of B: 3x4 + 2x2.

**132.** In a class test, The determinant of [[4, 2], [2, 5]] is:
- A. 22
- B. 10
- C. 24
- D. 16
**Answer: D.** det = 4x5 - 2x2.

**133.** In a class test, if [[1, 1], [1, -1]] [x, y]^T = [7, 1]^T, then x is:
- A. 3
- B. 6
- C. 2
- D. 4
**Answer: D.** This is x + y and x - y; adding gives 2x.

**134.** A fair die is rolled. P(number > 4) is:
- A. 11/24
- B. 1/3
- C. 5/24
- D. 2/3
**Answer: B.** Probability = favourable outcomes / total equally likely outcomes.

**135.** In a class test, a fair coin is tossed 3 times. P(at least one head) is:
- A. 7/8
- B. 1/8
- C. 3/4
- D. 1/3
**Answer: A.** Use complement: 1 - P(no heads).

**136.** In a class test, The number of ways to choose 3 students from 7 students is:
- A. 49
- B. 42
- C. 28
- D. 35
**Answer: D.** C(7, 3) = 35; order does not matter.

**137.** In a class test, The number of ways to award distinct gold, silver and bronze medals among 6 athletes is:
- A. 20
- B. 120
- C. 126
- D. 114
**Answer: B.** P(6, 3) = 6 x 5 x 4; order matters.

**138.** In a class test, in a class, 12 girls and 15 boys passed a test. Given a student passed, P(the student is a girl) is:
- A. 5/9
- B. 12/37
- C. 4/9
- D. 10/27
**Answer: C.** Restrict the sample space to students who passed.

**139.** In a class test, The mean of 3, 5, 7, 9, 11 is:
- A. 7
- B. 9
- C. 5
- D. 8
**Answer: A.** Add the five values and divide by 5.

**140.** The mode of 3, 5, 5, 8, 12 is:
- A. 3
- B. 5
- C. 8
- D. 12
**Answer: B.** The most frequent value is the mode.

**141.** In a class test, The population variance of 9, 11, 13 is:
- A. 8
- B. 8/3
- C. 4/3
- D. 2
**Answer: B.** Squared deviations are 4, 0, 4; average them.

**142.** In a class test, a game pays 30 birr if a fair die shows 6, otherwise 0. Expected payout in birr is:
- A. 5
- B. 7
- C. 10
- D. 15
**Answer: A.** Expected value = prize x 1/6.

**143.** In a class test, The next term in 3, 6, 11, 18, ... is:
- A. 29
- B. 27
- C. 25
- D. 31
**Answer: B.** Differences increase by 2: 3, 5, 7, then 9.

**144.** If a number is divisible by 4, then it is even. The contrapositive is:
- A. If it is even, then a number is divisible by 4
- B. If not (a number is divisible by 4), then not (it is even)
- C. If a number is divisible by 4, then not (it is even)
- D. If not (it is even), then not (a number is divisible by 4)
**Answer: D.** Contrapositive reverses and negates both parts; it is logically equivalent.

**145.** In a class test, in a group, 17 study maths, 15 study physics, 6 study both, and 8 study neither. The group size is:
- A. 40
- B. 28
- C. 37
- D. 34
**Answer: D.** Add only-maths, only-physics, both and neither.

**146.** In a class test, with 4 boxes, the smallest number of balls guaranteeing two in the same box is:
- A. 4
- B. 5
- C. 6
- D. 8
**Answer: B.** One more ball than boxes forces a repeat by pigeonhole.

**147.** In a class test, The remainder when 12^2 is divided by 8 is:
- A. 0
- B. 1
- C. 2
- D. 3
**Answer: A.** 12^2 = 144; divide by 8 and take the remainder.

**148.** In a class test, a bus travels 80 km in 3 hours at constant speed. Its speed in km/h is:
- A. 110/3
- B. 80/3
- C. 50/3
- D. 240
**Answer: B.** Speed = distance / time.

**149.** In a class test, a parent is 25 years older than a child now aged 9. In 10 years, the parent's age will be:
- A. 34
- B. 46
- C. 44
- D. 42
**Answer: C.** Add the age gap and then the 10 years.

**150.** In a class test, in a survey of 240 students, 25% chose engineering. How many chose engineering?
- A. 70
- B. 50
- C. 60
- D. 80
**Answer: C.** 25% of 240 = 60.

**151.** For revision practice, if 4x + 7 = 31, what is x?
- A. 8
- B. 4
- C. -6
- D. 6
**Answer: D.** Subtract 7, then divide by 4: x = 6.

**152.** For revision practice, The larger root of x^2 - x - 12 = 0 is:
- A. -3
- B. 6
- C. -5
- D. 4
**Answer: D.** Factor as (x - 4)(x - -3) = 0, so roots are 4 and -3.

**153.** For revision practice, simplify (x^4)(x^5) / x^3 for x != 0.
- A. x^5
- B. x^6
- C. x^7
- D. x^8
**Answer: B.** Add exponents on top and subtract the denominator exponent.

**154.** For revision practice, if log_2(x) = 5, what is x?
- A. 16
- B. 64
- C. 32
- D. 50
**Answer: C.** x = 2^5 = 32.

**155.** For revision practice, a book priced at 200 birr rises by 20%. Its new price in birr is:
- A. 220
- B. 240
- C. 230
- D. 250
**Answer: B.** New price = 200 x 120/100 = 240 birr.

**156.** 440 For revision practice, birr is shared in the ratio 4:7. The larger share in birr is:
- A. 160
- B. 280
- C. 260
- D. 300
**Answer: B.** There are 11 parts, each 40 birr; larger share is 7 x 40.

**157.** For revision practice, if x + y = 12 and x - y = 4, what is xy?
- A. 40
- B. 32
- C. 24
- D. 48
**Answer: B.** Adding gives x = 8, so y = 4 and xy = 32.

**158.** For revision practice, The solution of 4x - 3 > 21 is:
- A. x < 6
- B. x > 5
- C. x < 7
- D. x > 6
**Answer: D.** Add 3 and divide by positive 4; direction stays.

**159.** For revision practice, The solutions of |x - 5| = 7 are:
- A. -2 and 12
- B. -2 and 11
- C. -1 and 12
- D. -12 and 12
**Answer: A.** x - 5 = 7 or x - 5 = -7.

**160.** For revision practice, in (x + 4)(x + 7), the coefficient of x is:
- A. 9
- B. 13
- C. 11
- D. 28
**Answer: C.** Coefficient is 4 + 7 = 11.

**161.** For revision practice, if 4/7 = 24/y, what is y?
- A. 42
- B. 37
- C. 47
- D. 24
**Answer: A.** Cross-multiply; the numerator was multiplied by the same factor as the denominator must be.

**162.** For revision practice, simplify sqrt(80).
- A. 5sqrt(5)
- B. 4sqrt(6)
- C. 4sqrt(5)
- D. 3sqrt(5)
**Answer: C.** 80 = 16 x 5, and sqrt(16) = 4.

**163.** For revision practice, The slope of the line through (3, 5) and (5, 3) is:
- A. 0
- B. -2
- C. 1
- D. -1
**Answer: D.** Slope = (3 - 5)/(5 - 3) = -1.

**164.** For revision practice, The distance between (0, 0) and (9, 12) is:
- A. 18
- B. 21
- C. 12
- D. 15
**Answer: D.** By Pythagoras, sqrt(81 + 144) = 15.

**165.** In a class test, if f(x) = x^2 - 3x + 5, what is f(6)?
- A. 22
- B. 24
- C. 59
- D. 23
**Answer: D.** Substitute x = 6 and simplify.

**166.** For revision practice, if f(x) = 4x + 1 and g(x) = x - 3, what is f(g(7))?
- A. 15
- B. 17
- C. 19
- D. 21
**Answer: B.** g(7) = 4, then f(4) = 4(4) + 1.

**167.** For revision practice, if f(x) = 4x + 3, what is f^-1(23)?
- A. 6
- B. 4
- C. 23
- D. 5
**Answer: D.** Solve 23 = 4x + 3, giving x = 5.

**168.** For revision practice, The domain of f(x) = sqrt(x - 4) is:
- A. x > 4
- B. x <= 4
- C. x >= 3
- D. x >= 4
**Answer: D.** The expression inside a square root must be non-negative.

**169.** For revision practice, The vertex of y = (x - 4)^2 + 3 is:
- A. (4, 3)
- B. (-4, 3)
- C. (4, -3)
- D. (3, 4)
**Answer: A.** Vertex form y = (x - h)^2 + c has vertex (h, c).

**170.** For revision practice, a culture of 400 cells doubles every hour. After 3 hours the count is:
- A. 2400
- B. 3200
- C. 2800
- D. 3600
**Answer: B.** Three doublings multiply by 2^3 = 8: 400 x 8.

**171.** For revision practice, if log_3(x - 4) = 2, what is x?
- A. 10
- B. 16
- C. 13
- D. 5
**Answer: C.** x - 4 = 3^2 = 9, so x = 13.

**172.** The exact value of tan 45 degrees is:
- A. 1
- B. 1/2
- C. sqrt(3)
- D. 0
**Answer: A.** This is a standard special-angle value.

**173.** For revision practice, if sin^2(22 degrees) + cos^2(22 degrees) is simplified, the result is:
- A. 0
- B. 2
- C. 1
- D. -1
**Answer: C.** The Pythagorean identity gives 1 for any angle.

**174.** For revision practice, in a right triangle, the side opposite angle A is 9 and the adjacent side is 12. tan A is:
- A. 3/4
- B. 4/3
- C. 3/5
- D. 4/5
**Answer: A.** tan = opposite/adjacent = 3/4 after cancelling the scale.

**175.** 60 For revision practice, degrees in radians is:
- A. pi/6
- B. pi/3
- C. pi/4
- D. pi/2
**Answer: B.** Multiply degrees by pi/180 and simplify.

**176.** For revision practice, if cos A = 15/17 and A is acute, sin A is:
- A. 15/17
- B. 8/15
- C. 8/17
- D. 17/8
**Answer: C.** sin^2 A = 1 - 225/289 = 64/289; take the positive root.

**177.** For revision practice, two angles of a triangle are 50 degrees and 56 degrees. The third angle is:
- A. 74 degrees
- B. 84 degrees
- C. 64 degrees
- D. 79 degrees
**Answer: A.** Angles in a triangle sum to 180 degrees.

**178.** For revision practice, a right triangle has legs 5 cm and 12 cm. Its hypotenuse in cm is:
- A. 15
- B. 11
- C. 13
- D. 17
**Answer: C.** sqrt(5^2 + 12^2) = 13.

**179.** For revision practice, a circle has radius 4 cm. Its area in cm^2 is:
- A. 18pi
- B. 25pi
- C. 9pi
- D. 16pi
**Answer: D.** Area = pi r^2.

**180.** For revision practice, an arc of a circle of radius 4 cm subtends 60 degrees at the centre. Its length in cm is:
- A. 7/3pi
- B. 4/3pi
- C. 10/3pi
- D. 1/3pi
**Answer: B.** Arc length is the fraction of circumference 2pi r.

**181.** For revision practice, two similar triangles have corresponding sides 4 cm and 8 cm. If the smaller area is 20 cm^2, the larger area in cm^2 is:
- A. 40
- B. 80
- C. 60
- D. 100
**Answer: B.** Linear scale factor 2 gives area scale factor 4.

**182.** For revision practice, The circle (x - 3)^2 + (y + 4)^2 = 25 has centre and radius:
- A. (-3, 4), 5
- B. (3, -4), 5
- C. (3, -4), 25
- D. (4, 3), 5
**Answer: B.** Compare with (x - h)^2 + (y - c)^2 = r^2.

**183.** For revision practice, The parabola y = -4x^2 + 3 opens:
- A. downward, max value 3
- B. upward, min value 3
- C. downward, max value -3
- D. upward, max value 3
**Answer: A.** Negative leading coefficient opens downward; vertex is (0, 3).

**184.** For revision practice, The sum of interior angles of a 7-sided polygon in degrees is:
- A. 1080
- B. 900
- C. 450
- D. 1260
**Answer: B.** Sum = (7 - 2) x 180.

**185.** For revision practice, an arithmetic sequence starts 5, 9, 13, ... Its term number 12 is:
- A. 53
- B. 45
- C. 57
- D. 49
**Answer: D.** a_n = a + (n - 1)d = 5 + 11 x 4.

**186.** Try this practice item: The sum of the first 12 terms of 4, 8, 12, ... is:
- A. 324
- B. 300
- C. 312
- D. 336
**Answer: C.** S_n = n/2 [2a + (n - 1)d] with n = 12.

**187.** For revision practice, a geometric sequence starts 3, 6, 12, ... Its term number 7 is:
- A. 384
- B. 192
- C. 96
- D. 195
**Answer: B.** a_n = a r^(n-1) = 3 x 2^6.

**188.** In an exam-style question, The sum of the first 7 terms of 3, 6, 12, ... is:
- A. 384
- B. 381
- C. 378
- D. 387
**Answer: B.** S_n = a(2^n - 1) for ratio 2.

**189.** In a class test, The infinite series 10 + 5 + 5/2 + ... with ratio 1/2 sums to:
- A. 20
- B. 10
- C. 30
- D. 22
**Answer: A.** S = a/(1 - r) = a/(1 - 1/2) = 2a.

**190.** For revision practice, The value of the sum of (2i + 1) for i = 1 to 12 is:
- A. 170
- B. 168
- C. 166
- D. 180
**Answer: B.** It is the sum of odd numbers from 3 to 25.

**191.** For revision practice, lim (x -> 4) (x^2 - 16)/(x - 4) equals:
- A. 4
- B. 10
- C. 0
- D. 8
**Answer: D.** Factor as (x - 4)(x + 4)/(x - 4) = x + 4.

**192.** For revision practice, lim (x -> infinity) (4x^2 + 3)/(7x^2 - 1) equals:
- A. 7/4
- B. 1
- C. 0
- D. 4/7
**Answer: D.** Divide top and bottom by x^2; leading coefficients remain.

**193.** For revision practice, if f(x) = 4x^5, then f'(x) is:
- A. 4x^4
- B. 20x^5
- C. 5x^4
- D. 20x^4
**Answer: D.** Power rule: multiply by the exponent and reduce it by 1.

**194.** For revision practice, if f(x) = (x + 4)^3, then f'(3) is:
- A. 153
- B. 141
- C. 147
- D. 159
**Answer: C.** f'(x) = 3(x + 4)^2; substitute x = 3.

**195.** The derivative of e^x with respect to x is:
- A. e^x
- B. xe^x
- C. e^(x-1)
- D. 1/x
**Answer: A.** This is a standard derivative rule.

**196.** For revision practice, The slope of the tangent to y = x^2 + 4x at x = 3 is:
- A. 2
- B. 7
- C. 12
- D. 10
**Answer: D.** dy/dx = 2x + 4; at x = 3 this is 10.

**197.** For revision practice, The integral of x^2 from 0 to 4 is:
- A. 64/3
- B. 67/3
- C. 8
- D. 64
**Answer: A.** Antiderivative x^3/3 evaluated from 0 to 4.

**198.** For revision practice, an antiderivative of 4x + 3 is:
- A. 4x^2 + 3x + C
- B. 2x^2 + C
- C. 2x^2 + 3x + C
- D. 4x + C
**Answer: C.** Integrate term by term and add a constant.

**199.** For revision practice, The area under y = x from x = 0 to x = 5 is:
- A. 29/2
- B. 25/2
- C. 25
- D. 5/2
**Answer: B.** It is a triangle, or integral of x giving x^2/2.

**200.** For revision practice, a rectangle has perimeter 48 cm. Its maximum possible area in cm^2 is:
- A. 134
- B. 154
- C. 72
- D. 144
**Answer: D.** Maximum occurs for a square of side 12 cm.

**201.** For revision practice, The magnitude of vector (5, 12) is:
- A. 15
- B. 11
- C. 13
- D. 17
**Answer: C.** sqrt(5^2 + 12^2) = 13.

**202.** For revision practice, The dot product of (3, 4) and (5, 1) is:
- A. 24
- B. 19
- C. 14
- D. 23
**Answer: B.** Multiply matching components and add.

**203.** For revision practice, if u = (4, 3) and v = (5, 2), then 2u - v is:
- A. (5, 4)
- B. (3, 6)
- C. (3, 4)
- D. (1, 2)
**Answer: C.** Double u componentwise, then subtract v.

**204.** For revision practice, vectors (8, 4) and (2, t) are perpendicular. t is:
- A. -2
- B. -6
- C. -4
- D. 4
**Answer: C.** Dot product zero: 8(2) + 4t = 0.

**205.** For revision practice, The area of the parallelogram with sides (5, 3) and (4, 6) is:
- A. 22
- B. 18
- C. 14
- D. 26
**Answer: B.** Area is the absolute determinant of the two side vectors.

**206.** For revision practice, for A = [[4, 3], [1, 2]] and B = [[5, 1], [2, 3]], the (1,1) entry of AB is:
- A. 30
- B. 22
- C. 34
- D. 26
**Answer: D.** Row 1 of A times column 1 of B: 4x5 + 3x2.

**207.** For revision practice, The determinant of [[5, 3], [2, 6]] is:
- A. 30
- B. 24
- C. 18
- D. 36
**Answer: B.** det = 5x6 - 3x2.

**208.** For revision practice, if [[1, 1], [1, -1]] [x, y]^T = [9, 1]^T, then x is:
- A. 4
- B. 7
- C. 5
- D. 3
**Answer: C.** This is x + y and x - y; adding gives 2x.

**209.** A fair coin is tossed twice. P(both heads) is:
- A. 1/4
- B. 3/8
- C. 1/8
- D. 3/4
**Answer: A.** Probability = favourable outcomes / total equally likely outcomes.

**210.** For revision practice, a fair coin is tossed 4 times. P(at least one head) is:
- A. 15/16
- B. 1/16
- C. 7/8
- D. 1/3
**Answer: A.** Use complement: 1 - P(no heads).

**211.** For revision practice, The number of ways to choose 4 students from 8 students is:
- A. 86
- B. 78
- C. 62
- D. 70
**Answer: D.** C(8, 4) = 70; order does not matter.

**212.** For revision practice, The number of ways to award distinct gold, silver and bronze medals among 7 athletes is:
- A. 210
- B. 35
- C. 217
- D. 203
**Answer: A.** P(7, 3) = 7 x 6 x 5; order matters.

**213.** For revision practice, in a class, 14 girls and 17 boys passed a test. Given a student passed, P(the student is a girl) is:
- A. 14/31
- B. 17/31
- C. 14/41
- D. 12/31
**Answer: A.** Restrict the sample space to students who passed.

**214.** For revision practice, The mean of 4, 6, 8, 10, 12 is:
- A. 10
- B. 6
- C. 8
- D. 9
**Answer: C.** Add the five values and divide by 5.

**215.** The range of 4, 6, 6, 9, 13 is:
- A. 7
- B. 11
- C. 5
- D. 9
**Answer: D.** Range = maximum - minimum.

**216.** For revision practice, The population variance of 10, 12, 14 is:
- A. 8
- B. 4/3
- C. 8/3
- D. 2
**Answer: C.** Squared deviations are 4, 0, 4; average them.

**217.** For revision practice, a game pays 40 birr if a fair die shows 6, otherwise 0. Expected payout in birr is:
- A. 26/3
- B. 40/3
- C. 20/3
- D. 20
**Answer: C.** Expected value = prize x 1/6.

**218.** For revision practice, The next term in 4, 7, 12, 19, ... is:
- A. 30
- B. 26
- C. 32
- D. 28
**Answer: D.** Differences increase by 2: 3, 5, 7, then 9.

**219.** If a shape is a square, then it has four sides. The contrapositive is:
- A. If it has four sides, then a shape is a square
- B. If not (a shape is a square), then not (it has four sides)
- C. If a shape is a square, then not (it has four sides)
- D. If not (it has four sides), then not (a shape is a square)
**Answer: D.** Contrapositive reverses and negates both parts; it is logically equivalent.

**220.** For revision practice, in a group, 19 study maths, 17 study physics, 7 study both, and 9 study neither. The group size is:
- A. 45
- B. 38
- C. 31
- D. 41
**Answer: B.** Add only-maths, only-physics, both and neither.

**221.** For revision practice, with 5 boxes, the smallest number of balls guaranteeing two in the same box is:
- A. 5
- B. 7
- C. 10
- D. 6
**Answer: D.** One more ball than boxes forces a repeat by pigeonhole.

**222.** For revision practice, The remainder when 13^2 is divided by 9 is:
- A. 8
- B. 7
- C. 0
- D. 1
**Answer: B.** 13^2 = 169; divide by 9 and take the remainder.

**223.** For revision practice, a bus travels 100 km in 4 hours at constant speed. Its speed in km/h is:
- A. 35
- B. 15
- C. 400
- D. 25
**Answer: D.** Speed = distance / time.

**224.** For revision practice, a parent is 26 years older than a child now aged 10. In 10 years, the parent's age will be:
- A. 36
- B. 48
- C. 44
- D. 46
**Answer: D.** Add the age gap and then the 10 years.

**225.** For revision practice, in a survey of 300 students, 30% chose engineering. How many chose engineering?
- A. 90
- B. 100
- C. 80
- D. 110
**Answer: A.** 30% of 300 = 90.

**226.** A student asks: if 5x + 10 = 45, what is x?
- A. 7
- B. 9
- C. 5
- D. -7
**Answer: A.** Subtract 10, then divide by 5: x = 7.

**227.** A student asks: The larger root of x^2 - x - 20 = 0 is:
- A. -4
- B. 5
- C. 7
- D. -6
**Answer: B.** Factor as (x - 5)(x - -4) = 0, so roots are 5 and -4.

**228.** A student asks: simplify (x^5)(x^6) / x^4 for x != 0.
- A. x^6
- B. x^8
- C. x^9
- D. x^7
**Answer: D.** Add exponents on top and subtract the denominator exponent.

**229.** A student asks: if log_2(x) = 6, what is x?
- A. 32
- B. 128
- C. 64
- D. 60
**Answer: C.** x = 2^6 = 64.

**230.** A student asks: a book priced at 250 birr rises by 25%. Its new price in birr is:
- A. 292
- B. 302
- C. 312
- D. 322
**Answer: C.** New price = 250 x 125/100 = 312 birr.

**231.** 650 A student asks: birr is shared in the ratio 5:8. The larger share in birr is:
- A. 250
- B. 400
- C. 380
- D. 420
**Answer: B.** There are 13 parts, each 50 birr; larger share is 8 x 50.

**232.** A student asks: if x + y = 14 and x - y = 4, what is xy?
- A. 53
- B. 45
- C. 37
- D. 56
**Answer: B.** Adding gives x = 9, so y = 5 and xy = 45.

**233.** A student asks: The solution of 5x - 4 > 31 is:
- A. x < 7
- B. x > 6
- C. x > 7
- D. x < 8
**Answer: C.** Add 4 and divide by positive 5; direction stays.

**234.** A student asks: The solutions of |x - 6| = 8 are:
- A. -2 and 13
- B. -1 and 14
- C. -14 and 14
- D. -2 and 14
**Answer: D.** x - 6 = 8 or x - 6 = -8.

**235.** A student asks: in (x + 5)(x + 8), the coefficient of x is:
- A. 11
- B. 13
- C. 15
- D. 40
**Answer: B.** Coefficient is 5 + 8 = 13.

**236.** A student asks: if 5/8 = 35/y, what is y?
- A. 56
- B. 51
- C. 61
- D. 35
**Answer: A.** Cross-multiply; the numerator was multiplied by the same factor as the denominator must be.

**237.** A student asks: simplify sqrt(150).
- A. 6sqrt(6)
- B. 5sqrt(6)
- C. 5sqrt(7)
- D. 4sqrt(6)
**Answer: B.** 150 = 25 x 6, and sqrt(25) = 5.

**238.** A student asks: The slope of the line through (4, 7) and (6, 15) is:
- A. 5
- B. 3
- C. 4
- D. -4
**Answer: C.** Slope = (15 - 7)/(6 - 4) = 4.

**239.** A student asks: The distance between (0, 0) and (12, 16) is:
- A. 24
- B. 20
- C. 28
- D. 16
**Answer: B.** By Pythagoras, sqrt(144 + 256) = 20.

**240.** For revision practice, if f(x) = x^2 - 4x + 6, what is f(7)?
- A. 26
- B. 27
- C. 28
- D. 83
**Answer: B.** Substitute x = 7 and simplify.

**241.** A student asks: if f(x) = 5x + 1 and g(x) = x - 4, what is f(g(8))?
- A. 19
- B. 23
- C. 25
- D. 21
**Answer: D.** g(8) = 4, then f(4) = 5(4) + 1.

**242.** A student asks: if f(x) = 5x + 4, what is f^-1(34)?
- A. 7
- B. 5
- C. 6
- D. 34
**Answer: C.** Solve 34 = 5x + 4, giving x = 6.

**243.** A student asks: The domain of f(x) = sqrt(x - 5) is:
- A. x > 5
- B. x <= 5
- C. x >= 4
- D. x >= 5
**Answer: D.** The expression inside a square root must be non-negative.

**244.** A student asks: The vertex of y = (x - 5)^2 + 4 is:
- A. (-5, 4)
- B. (5, -4)
- C. (5, 4)
- D. (4, 5)
**Answer: C.** Vertex form y = (x - h)^2 + c has vertex (h, c).

**245.** A student asks: a culture of 500 cells doubles every hour. After 3 hours the count is:
- A. 4000
- B. 3000
- C. 3500
- D. 4500
**Answer: A.** Three doublings multiply by 2^3 = 8: 500 x 8.

**246.** A student asks: if log_3(x - 5) = 2, what is x?
- A. 11
- B. 17
- C. 14
- D. 4
**Answer: C.** x - 5 = 3^2 = 9, so x = 14.

**247.** The exact value of sin 90 degrees is:
- A. 1
- B. 1/2
- C. 0
- D. sqrt(3)/2
**Answer: A.** This is a standard special-angle value.

**248.** A student asks: if sin^2(23 degrees) + cos^2(23 degrees) is simplified, the result is:
- A. 0
- B. 2
- C. 1
- D. -1
**Answer: C.** The Pythagorean identity gives 1 for any angle.

**249.** A student asks: in a right triangle, the side opposite angle A is 12 and the adjacent side is 16. tan A is:
- A. 3/4
- B. 4/3
- C. 3/5
- D. 4/5
**Answer: A.** tan = opposite/adjacent = 3/4 after cancelling the scale.

**250.** 90 A student asks: degrees in radians is:
- A. pi/2
- B. pi/6
- C. pi/4
- D. pi/3
**Answer: A.** Multiply degrees by pi/180 and simplify.

**251.** A student asks: if cos A = 24/25 and A is acute, sin A is:
- A. 24/25
- B. 7/24
- C. 25/7
- D. 7/25
**Answer: D.** sin^2 A = 1 - 576/625 = 49/625; take the positive root.

**252.** A student asks: two angles of a triangle are 55 degrees and 59 degrees. The third angle is:
- A. 76 degrees
- B. 66 degrees
- C. 56 degrees
- D. 71 degrees
**Answer: B.** Angles in a triangle sum to 180 degrees.

**253.** A student asks: a right triangle has legs 9 cm and 12 cm. Its hypotenuse in cm is:
- A. 17
- B. 13
- C. 15
- D. 19
**Answer: C.** sqrt(9^2 + 12^2) = 15.

**254.** A student asks: a circle has radius 5 cm. Its area in cm^2 is:
- A. 27pi
- B. 36pi
- C. 16pi
- D. 25pi
**Answer: D.** Area = pi r^2.

**255.** A student asks: an arc of a circle of radius 5 cm subtends 120 degrees at the centre. Its length in cm is:
- A. 13/3pi
- B. 10/3pi
- C. 16/3pi
- D. 7/3pi
**Answer: B.** Arc length is the fraction of circumference 2pi r.

**256.** A student asks: two similar triangles have corresponding sides 5 cm and 10 cm. If the smaller area is 25 cm^2, the larger area in cm^2 is:
- A. 50
- B. 75
- C. 100
- D. 125
**Answer: C.** Linear scale factor 2 gives area scale factor 4.

**257.** A student asks: The circle (x - 4)^2 + (y + 5)^2 = 36 has centre and radius:
- A. (-4, 5), 6
- B. (4, -5), 6
- C. (4, -5), 36
- D. (5, 4), 6
**Answer: B.** Compare with (x - h)^2 + (y - c)^2 = r^2.

**258.** A student asks: The parabola y = -5x^2 + 4 opens:
- A. downward, max value 4
- B. upward, min value 4
- C. downward, max value -4
- D. upward, max value 4
**Answer: A.** Negative leading coefficient opens downward; vertex is (0, 4).

**259.** A student asks: The sum of interior angles of a 8-sided polygon in degrees is:
- A. 1260
- B. 540
- C. 1440
- D. 1080
**Answer: D.** Sum = (8 - 2) x 180.

**260.** A student asks: an arithmetic sequence starts 6, 11, 16, ... Its term number 13 is:
- A. 71
- B. 66
- C. 61
- D. 76
**Answer: B.** a_n = a + (n - 1)d = 6 + 12 x 5.

**261.** Work this out: The sum of the first 13 terms of 5, 7, 9, ... is:
- A. 234
- B. 221
- C. 208
- D. 247
**Answer: B.** S_n = n/2 [2a + (n - 1)d] with n = 13.

**262.** A student asks: a geometric sequence starts 4, 8, 16, ... Its term number 8 is:
- A. 512
- B. 1024
- C. 256
- D. 516
**Answer: A.** a_n = a r^(n-1) = 4 x 2^7.

**263.** For homework practice, The sum of the first 5 terms of 4, 8, 16, ... is:
- A. 128
- B. 120
- C. 124
- D. 132
**Answer: C.** S_n = a(2^n - 1) for ratio 2.

**264.** In a class test, The infinite series 12 + 6 + 3 + ... with ratio 1/2 sums to:
- A. 12
- B. 36
- C. 24
- D. 26
**Answer: C.** S = a/(1 - r) = a/(1 - 1/2) = 2a.

**265.** A student asks: The value of the sum of (2i + 1) for i = 1 to 13 is:
- A. 195
- B. 197
- C. 193
- D. 208
**Answer: A.** It is the sum of odd numbers from 3 to 27.

**266.** A student asks: lim (x -> 5) (x^2 - 25)/(x - 5) equals:
- A. 10
- B. 5
- C. 12
- D. 0
**Answer: A.** Factor as (x - 5)(x + 5)/(x - 5) = x + 5.

**267.** A student asks: lim (x -> infinity) (5x^2 + 3)/(8x^2 - 1) equals:
- A. 8/5
- B. 1
- C. 5/8
- D. 0
**Answer: C.** Divide top and bottom by x^2; leading coefficients remain.

**268.** A student asks: if f(x) = 5x^6, then f'(x) is:
- A. 5x^5
- B. 30x^5
- C. 30x^6
- D. 6x^5
**Answer: B.** Power rule: multiply by the exponent and reduce it by 1.

**269.** A student asks: if f(x) = (x + 5)^3, then f'(4) is:
- A. 249
- B. 237
- C. 255
- D. 243
**Answer: D.** f'(x) = 3(x + 5)^2; substitute x = 4.

**270.** The derivative of ln x with respect to x is:
- A. 1/x
- B. x
- C. ln x
- D. 1/x^2
**Answer: A.** This is a standard derivative rule.

**271.** A student asks: The slope of the tangent to y = x^2 + 5x at x = 4 is:
- A. 13
- B. 3
- C. 9
- D. 15
**Answer: A.** dy/dx = 2x + 5; at x = 4 this is 13.

**272.** A student asks: The integral of x^2 from 0 to 5 is:
- A. 125/3
- B. 128/3
- C. 25/2
- D. 125
**Answer: A.** Antiderivative x^3/3 evaluated from 0 to 5.

**273.** A student asks: an antiderivative of 5x + 4 is:
- A. 5x^2 + 4x + C
- B. 5/2x^2 + 4x + C
- C. 5/2x^2 + C
- D. 5x + C
**Answer: B.** Integrate term by term and add a constant.

**274.** A student asks: The area under y = x from x = 0 to x = 6 is:
- A. 18
- B. 20
- C. 36
- D. 3
**Answer: A.** It is a triangle, or integral of x giving x^2/2.

**275.** A student asks: a rectangle has perimeter 52 cm. Its maximum possible area in cm^2 is:
- A. 169
- B. 159
- C. 179
- D. 84
**Answer: A.** Maximum occurs for a square of side 13 cm.

**276.** A student asks: The magnitude of vector (9, 12) is:
- A. 17
- B. 15
- C. 13
- D. 19
**Answer: B.** sqrt(9^2 + 12^2) = 15.

**277.** A student asks: The dot product of (4, 5) and (6, 2) is:
- A. 34
- B. 39
- C. 29
- D. 38
**Answer: A.** Multiply matching components and add.

**278.** A student asks: if u = (5, 4) and v = (6, 2), then 2u - v is:
- A. (4, 6)
- B. (6, 6)
- C. (4, 8)
- D. (2, 4)
**Answer: A.** Double u componentwise, then subtract v.

**279.** A student asks: vectors (10, 4) and (2, t) are perpendicular. t is:
- A. -3
- B. -7
- C. 5
- D. -5
**Answer: D.** Dot product zero: 10(2) + 4t = 0.

**280.** A student asks: The area of the parallelogram with sides (6, 4) and (5, 7) is:
- A. 26
- B. 18
- C. 30
- D. 22
**Answer: D.** Area is the absolute determinant of the two side vectors.

**281.** A student asks: for A = [[5, 4], [1, 2]] and B = [[6, 1], [2, 3]], the (1,1) entry of AB is:
- A. 42
- B. 38
- C. 34
- D. 46
**Answer: B.** Row 1 of A times column 1 of B: 5x6 + 4x2.

**282.** A student asks: The determinant of [[6, 4], [2, 7]] is:
- A. 40
- B. 34
- C. 28
- D. 50
**Answer: B.** det = 6x7 - 4x2.

**283.** A student asks: if [[1, 1], [1, -1]] [x, y]^T = [11, 1]^T, then x is:
- A. 5
- B. 6
- C. 8
- D. 4
**Answer: B.** This is x + y and x - y; adding gives 2x.

**284.** A bag has 3 red and 5 blue balls. P(red) is:
- A. 1/2
- B. 1/4
- C. 5/8
- D. 3/8
**Answer: D.** Probability = favourable outcomes / total equally likely outcomes.

**285.** A student asks: a fair coin is tossed 5 times. P(at least one head) is:
- A. 1/32
- B. 15/16
- C. 31/32
- D. 1/3
**Answer: C.** Use complement: 1 - P(no heads).

**286.** A student asks: The number of ways to choose 2 students from 9 students is:
- A. 36
- B. 54
- C. 45
- D. 27
**Answer: A.** C(9, 2) = 36; order does not matter.

**287.** A student asks: The number of ways to award distinct gold, silver and bronze medals among 8 athletes is:
- A. 56
- B. 344
- C. 336
- D. 328
**Answer: C.** P(8, 3) = 8 x 7 x 6; order matters.

**288.** A student asks: in a class, 16 girls and 19 boys passed a test. Given a student passed, P(the student is a girl) is:
- A. 16/35
- B. 19/35
- C. 16/45
- D. 2/5
**Answer: A.** Restrict the sample space to students who passed.

**289.** A student asks: The mean of 5, 7, 9, 11, 13 is:
- A. 9
- B. 11
- C. 7
- D. 10
**Answer: A.** Add the five values and divide by 5.

**290.** The median of 5, 7, 7, 10, 14 is:
- A. 5
- B. 10
- C. 14
- D. 7
**Answer: D.** The middle value in ordered data is the median.

**291.** A student asks: The population variance of 11, 13, 15 is:
- A. 8
- B. 4/3
- C. 8/3
- D. 2
**Answer: C.** Squared deviations are 4, 0, 4; average them.

**292.** A student asks: a game pays 50 birr if a fair die shows 6, otherwise 0. Expected payout in birr is:
- A. 25/3
- B. 31/3
- C. 50/3
- D. 25
**Answer: A.** Expected value = prize x 1/6.

**293.** A student asks: The next term in 5, 8, 13, 20, ... is:
- A. 31
- B. 27
- C. 33
- D. 29
**Answer: D.** Differences increase by 2: 3, 5, 7, then 9.

**294.** If a student passes, then the student studied. The contrapositive is:
- A. If the student studied, then a student passes
- B. If not (the student studied), then not (a student passes)
- C. If not (a student passes), then not (the student studied)
- D. If a student passes, then not (the student studied)
**Answer: B.** Contrapositive reverses and negates both parts; it is logically equivalent.

**295.** A student asks: in a group, 21 study maths, 19 study physics, 8 study both, and 10 study neither. The group size is:
- A. 42
- B. 50
- C. 34
- D. 45
**Answer: A.** Add only-maths, only-physics, both and neither.

**296.** A student asks: with 6 boxes, the smallest number of balls guaranteeing two in the same box is:
- A. 6
- B. 8
- C. 7
- D. 12
**Answer: C.** One more ball than boxes forces a repeat by pigeonhole.

**297.** A student asks: The remainder when 14^2 is divided by 10 is:
- A. 7
- B. 6
- C. 8
- D. 9
**Answer: B.** 14^2 = 196; divide by 10 and take the remainder.

**298.** A student asks: a bus travels 120 km in 2 hours at constant speed. Its speed in km/h is:
- A. 70
- B. 60
- C. 50
- D. 240
**Answer: B.** Speed = distance / time.

**299.** A student asks: a parent is 27 years older than a child now aged 11. In 10 years, the parent's age will be:
- A. 38
- B. 50
- C. 48
- D. 46
**Answer: C.** Add the age gap and then the 10 years.

**300.** A student asks: in a survey of 340 students, 35% chose engineering. How many chose engineering?
- A. 129
- B. 109
- C. 119
- D. 139
**Answer: C.** 35% of 340 = 119.

**301.** Try this practice item: if 6x + 13 = 61, what is x?
- A. 10
- B. 8
- C. 6
- D. -8
**Answer: B.** Subtract 13, then divide by 6: x = 8.

**302.** Try this practice item: The larger root of x^2 - x - 30 = 0 is:
- A. -5
- B. 8
- C. -7
- D. 6
**Answer: D.** Factor as (x - 6)(x - -5) = 0, so roots are 6 and -5.

**303.** Try this practice item: simplify (x^6)(x^7) / x^5 for x != 0.
- A. x^8
- B. x^7
- C. x^9
- D. x^10
**Answer: A.** Add exponents on top and subtract the denominator exponent.

**304.** Try this practice item: if log_2(x) = 7, what is x?
- A. 64
- B. 256
- C. 70
- D. 128
**Answer: D.** x = 2^7 = 128.

**305.** Try this practice item: a book priced at 300 birr rises by 30%. Its new price in birr is:
- A. 370
- B. 380
- C. 400
- D. 390
**Answer: D.** New price = 300 x 130/100 = 390 birr.

**306.** 900 Try this practice item: birr is shared in the ratio 6:9. The larger share in birr is:
- A. 540
- B. 360
- C. 520
- D. 560
**Answer: A.** There are 15 parts, each 60 birr; larger share is 9 x 60.

**307.** Try this practice item: if x + y = 16 and x - y = 4, what is xy?
- A. 60
- B. 68
- C. 52
- D. 64
**Answer: A.** Adding gives x = 10, so y = 6 and xy = 60.

**308.** Try this practice item: The solution of 6x - 5 > 43 is:
- A. x < 8
- B. x > 8
- C. x > 7
- D. x < 9
**Answer: B.** Add 5 and divide by positive 6; direction stays.

**309.** Try this practice item: The solutions of |x - 7| = 9 are:
- A. -2 and 16
- B. -2 and 15
- C. -1 and 16
- D. -16 and 16
**Answer: A.** x - 7 = 9 or x - 7 = -9.

**310.** Try this practice item: in (x + 6)(x + 9), the coefficient of x is:
- A. 15
- B. 13
- C. 17
- D. 54
**Answer: A.** Coefficient is 6 + 9 = 15.

**311.** Try this practice item: if 6/9 = 48/y, what is y?
- A. 67
- B. 77
- C. 48
- D. 72
**Answer: D.** Cross-multiply; the numerator was multiplied by the same factor as the denominator must be.

**312.** Try this practice item: simplify sqrt(252).
- A. 7sqrt(7)
- B. 6sqrt(7)
- C. 6sqrt(8)
- D. 5sqrt(7)
**Answer: B.** 252 = 36 x 7, and sqrt(36) = 6.

**313.** Try this practice item: The slope of the line through (5, 9) and (7, 11) is:
- A. 2
- B. 0
- C. -1
- D. 1
**Answer: D.** Slope = (11 - 9)/(7 - 5) = 1.

**314.** Try this practice item: The distance between (0, 0) and (15, 20) is:
- A. 25
- B. 30
- C. 35
- D. 20
**Answer: A.** By Pythagoras, sqrt(225 + 400) = 25.

**315.** A student asks: if f(x) = x^2 - 5x + 7, what is f(8)?
- A. 30
- B. 32
- C. 31
- D. 111
**Answer: C.** Substitute x = 8 and simplify.

**316.** Try this practice item: if f(x) = 6x + 1 and g(x) = x - 5, what is f(g(9))?
- A. 23
- B. 27
- C. 29
- D. 25
**Answer: D.** g(9) = 4, then f(4) = 6(4) + 1.

**317.** Try this practice item: if f(x) = 6x + 5, what is f^-1(47)?
- A. 7
- B. 8
- C. 6
- D. 47
**Answer: A.** Solve 47 = 6x + 5, giving x = 7.

**318.** Try this practice item: The domain of f(x) = sqrt(x - 6) is:
- A. x >= 6
- B. x > 6
- C. x <= 6
- D. x >= 5
**Answer: A.** The expression inside a square root must be non-negative.

**319.** Try this practice item: The vertex of y = (x - 6)^2 + 5 is:
- A. (6, 5)
- B. (-6, 5)
- C. (6, -5)
- D. (5, 6)
**Answer: A.** Vertex form y = (x - h)^2 + c has vertex (h, c).

**320.** Try this practice item: a culture of 600 cells doubles every hour. After 3 hours the count is:
- A. 3600
- B. 4200
- C. 4800
- D. 5400
**Answer: C.** Three doublings multiply by 2^3 = 8: 600 x 8.

**321.** Try this practice item: if log_3(x - 6) = 2, what is x?
- A. 12
- B. 18
- C. 3
- D. 15
**Answer: D.** x - 6 = 3^2 = 9, so x = 15.

**322.** The exact value of cos 0 degrees is:
- A. 0
- B. 1/2
- C. -1
- D. 1
**Answer: D.** This is a standard special-angle value.

**323.** Try this practice item: if sin^2(24 degrees) + cos^2(24 degrees) is simplified, the result is:
- A. 1
- B. 0
- C. 2
- D. -1
**Answer: A.** The Pythagorean identity gives 1 for any angle.

**324.** Try this practice item: in a right triangle, the side opposite angle A is 15 and the adjacent side is 20. tan A is:
- A. 4/3
- B. 3/5
- C. 3/4
- D. 4/5
**Answer: C.** tan = opposite/adjacent = 3/4 after cancelling the scale.

**325.** 120 Try this practice item: degrees in radians is:
- A. pi/6
- B. pi/4
- C. 2pi/3
- D. pi/3
**Answer: C.** Multiply degrees by pi/180 and simplify.

**326.** Try this practice item: if cos A = 21/29 and A is acute, sin A is:
- A. 21/29
- B. 20/21
- C. 29/20
- D. 20/29
**Answer: D.** sin^2 A = 1 - 441/841 = 400/841; take the positive root.

**327.** Try this practice item: two angles of a triangle are 60 degrees and 62 degrees. The third angle is:
- A. 68 degrees
- B. 48 degrees
- C. 63 degrees
- D. 58 degrees
**Answer: D.** Angles in a triangle sum to 180 degrees.

**328.** Try this practice item: a right triangle has legs 8 cm and 15 cm. Its hypotenuse in cm is:
- A. 17
- B. 19
- C. 15
- D. 21
**Answer: A.** sqrt(8^2 + 15^2) = 17.

**329.** Try this practice item: a circle has radius 6 cm. Its area in cm^2 is:
- A. 38pi
- B. 49pi
- C. 25pi
- D. 36pi
**Answer: D.** Area = pi r^2.

**330.** Try this practice item: an arc of a circle of radius 6 cm subtends 45 degrees at the centre. Its length in cm is:
- A. 5/2pi
- B. 7/2pi
- C. 1/2pi
- D. 3/2pi
**Answer: D.** Arc length is the fraction of circumference 2pi r.

**331.** Try this practice item: two similar triangles have corresponding sides 6 cm and 12 cm. If the smaller area is 30 cm^2, the larger area in cm^2 is:
- A. 120
- B. 60
- C. 90
- D. 150
**Answer: A.** Linear scale factor 2 gives area scale factor 4.

**332.** Try this practice item: The circle (x - 5)^2 + (y + 6)^2 = 49 has centre and radius:
- A. (-5, 6), 7
- B. (5, -6), 49
- C. (5, -6), 7
- D. (6, 5), 7
**Answer: C.** Compare with (x - h)^2 + (y - c)^2 = r^2.

**333.** Try this practice item: The parabola y = -6x^2 + 5 opens:
- A. upward, min value 5
- B. downward, max value -5
- C. upward, max value 5
- D. downward, max value 5
**Answer: D.** Negative leading coefficient opens downward; vertex is (0, 5).

**334.** Try this practice item: The sum of interior angles of a 9-sided polygon in degrees is:
- A. 1440
- B. 1260
- C. 630
- D. 1620
**Answer: B.** Sum = (9 - 2) x 180.

**335.** Try this practice item: an arithmetic sequence starts 7, 13, 19, ... Its term number 14 is:
- A. 91
- B. 79
- C. 97
- D. 85
**Answer: D.** a_n = a + (n - 1)d = 7 + 13 x 6.

**336.** A teacher asks: The sum of the first 14 terms of 6, 9, 12, ... is:
- A. 371
- B. 357
- C. 343
- D. 385
**Answer: B.** S_n = n/2 [2a + (n - 1)d] with n = 14.

**337.** Try this practice item: a geometric sequence starts 5, 10, 20, ... Its term number 5 is:
- A. 160
- B. 40
- C. 80
- D. 85
**Answer: C.** a_n = a r^(n-1) = 5 x 2^4.

**338.** In a class test, The sum of the first 6 terms of 5, 10, 20, ... is:
- A. 320
- B. 315
- C. 310
- D. 325
**Answer: B.** S_n = a(2^n - 1) for ratio 2.

**339.** For revision practice, The infinite series 14 + 7 + 7/2 + ... with ratio 1/2 sums to:
- A. 14
- B. 42
- C. 28
- D. 30
**Answer: C.** S = a/(1 - r) = a/(1 - 1/2) = 2a.

**340.** Try this practice item: The value of the sum of (2i + 1) for i = 1 to 14 is:
- A. 224
- B. 226
- C. 222
- D. 238
**Answer: A.** It is the sum of odd numbers from 3 to 29.

**341.** Try this practice item: lim (x -> 6) (x^2 - 36)/(x - 6) equals:
- A. 6
- B. 14
- C. 12
- D. 0
**Answer: C.** Factor as (x - 6)(x + 6)/(x - 6) = x + 6.

**342.** Try this practice item: lim (x -> infinity) (6x^2 + 3)/(9x^2 - 1) equals:
- A. 9/6
- B. 6/9
- C. 1
- D. 0
**Answer: B.** Divide top and bottom by x^2; leading coefficients remain.

**343.** Try this practice item: if f(x) = 6x^7, then f'(x) is:
- A. 6x^6
- B. 42x^6
- C. 42x^7
- D. 7x^6
**Answer: B.** Power rule: multiply by the exponent and reduce it by 1.

**344.** Try this practice item: if f(x) = (x + 6)^3, then f'(5) is:
- A. 369
- B. 357
- C. 363
- D. 375
**Answer: C.** f'(x) = 3(x + 6)^2; substitute x = 5.

**345.** The derivative of tan x with respect to x is:
- A. sec x
- B. -sec^2 x
- C. sec^2 x
- D. cot x
**Answer: C.** This is a standard derivative rule.

**346.** Try this practice item: The slope of the tangent to y = x^2 + 6x at x = 5 is:
- A. 4
- B. 11
- C. 18
- D. 16
**Answer: D.** dy/dx = 2x + 6; at x = 5 this is 16.

**347.** Try this practice item: The integral of x^2 from 0 to 6 is:
- A. 73
- B. 18
- C. 72
- D. 216
**Answer: C.** Antiderivative x^3/3 evaluated from 0 to 6.

**348.** Try this practice item: an antiderivative of 6x + 5 is:
- A. 6x^2 + 5x + C
- B. 3x^2 + C
- C. 3x^2 + 5x + C
- D. 6x + C
**Answer: C.** Integrate term by term and add a constant.

**349.** Try this practice item: The area under y = x from x = 0 to x = 7 is:
- A. 49/2
- B. 53/2
- C. 49
- D. 7/2
**Answer: A.** It is a triangle, or integral of x giving x^2/2.

**350.** Try this practice item: a rectangle has perimeter 56 cm. Its maximum possible area in cm^2 is:
- A. 196
- B. 186
- C. 206
- D. 98
**Answer: A.** Maximum occurs for a square of side 14 cm.

**351.** Try this practice item: The magnitude of vector (8, 15) is:
- A. 19
- B. 15
- C. 21
- D. 17
**Answer: D.** sqrt(8^2 + 15^2) = 17.

**352.** Try this practice item: The dot product of (5, 6) and (7, 3) is:
- A. 53
- B. 58
- C. 48
- D. 57
**Answer: A.** Multiply matching components and add.

**353.** Try this practice item: if u = (6, 5) and v = (7, 2), then 2u - v is:
- A. (7, 8)
- B. (5, 10)
- C. (5, 8)
- D. (3, 6)
**Answer: C.** Double u componentwise, then subtract v.

**354.** Try this practice item: vectors (12, 4) and (2, t) are perpendicular. t is:
- A. -4
- B. -8
- C. -6
- D. 6
**Answer: C.** Dot product zero: 12(2) + 4t = 0.

**355.** Try this practice item: The area of the parallelogram with sides (7, 5) and (6, 8) is:
- A. 30
- B. 26
- C. 22
- D. 34
**Answer: B.** Area is the absolute determinant of the two side vectors.

**356.** Try this practice item: for A = [[6, 5], [1, 2]] and B = [[7, 1], [2, 3]], the (1,1) entry of AB is:
- A. 56
- B. 48
- C. 52
- D. 60
**Answer: C.** Row 1 of A times column 1 of B: 6x7 + 5x2.

**357.** Try this practice item: The determinant of [[7, 5], [2, 8]] is:
- A. 52
- B. 40
- C. 66
- D. 46
**Answer: D.** det = 7x8 - 5x2.

**358.** Try this practice item: if [[1, 1], [1, -1]] [x, y]^T = [13, 1]^T, then x is:
- A. 7
- B. 6
- C. 9
- D. 5
**Answer: A.** This is x + y and x - y; adding gives 2x.

**359.** A fair die is rolled. P(prime) is:
- A. 1/2
- B. 5/8
- C. 3/8
- D. 2/3
**Answer: A.** Probability = favourable outcomes / total equally likely outcomes.

**360.** Try this practice item: a fair coin is tossed 6 times. P(at least one head) is:
- A. 1/64
- B. 63/64
- C. 31/32
- D. 1/3
**Answer: B.** Use complement: 1 - P(no heads).

**361.** Try this practice item: The number of ways to choose 3 students from 10 students is:
- A. 120
- B. 140
- C. 130
- D. 110
**Answer: A.** C(10, 3) = 120; order does not matter.

**362.** Try this practice item: The number of ways to award distinct gold, silver and bronze medals among 9 athletes is:
- A. 84
- B. 513
- C. 504
- D. 495
**Answer: C.** P(9, 3) = 9 x 8 x 7; order matters.

**363.** Try this practice item: in a class, 18 girls and 21 boys passed a test. Given a student passed, P(the student is a girl) is:
- A. 7/13
- B. 6/13
- C. 18/49
- D. 16/39
**Answer: B.** Restrict the sample space to students who passed.

**364.** Try this practice item: The mean of 6, 8, 10, 12, 14 is:
- A. 12
- B. 10
- C. 8
- D. 11
**Answer: B.** Add the five values and divide by 5.

**365.** The mode of 6, 8, 8, 11, 15 is:
- A. 6
- B. 11
- C. 15
- D. 8
**Answer: D.** The most frequent value is the mode.

**366.** Try this practice item: The population variance of 12, 14, 16 is:
- A. 8
- B. 4/3
- C. 8/3
- D. 2
**Answer: C.** Squared deviations are 4, 0, 4; average them.

**367.** Try this practice item: a game pays 60 birr if a fair die shows 6, otherwise 0. Expected payout in birr is:
- A. 12
- B. 20
- C. 30
- D. 10
**Answer: D.** Expected value = prize x 1/6.

**368.** Try this practice item: The next term in 6, 9, 14, 21, ... is:
- A. 30
- B. 32
- C. 28
- D. 34
**Answer: A.** Differences increase by 2: 3, 5, 7, then 9.

**369.** If an animal is a dog, then it is a mammal. The contrapositive is:
- A. If it is a mammal, then an animal is a dog
- B. If not (an animal is a dog), then not (it is a mammal)
- C. If not (it is a mammal), then not (an animal is a dog)
- D. If an animal is a dog, then not (it is a mammal)
**Answer: C.** Contrapositive reverses and negates both parts; it is logically equivalent.

**370.** Try this practice item: in a group, 23 study maths, 21 study physics, 9 study both, and 11 study neither. The group size is:
- A. 55
- B. 37
- C. 46
- D. 49
**Answer: C.** Add only-maths, only-physics, both and neither.

**371.** Try this practice item: with 7 boxes, the smallest number of balls guaranteeing two in the same box is:
- A. 7
- B. 9
- C. 14
- D. 8
**Answer: D.** One more ball than boxes forces a repeat by pigeonhole.

**372.** Try this practice item: The remainder when 15^2 is divided by 11 is:
- A. 6
- B. 7
- C. 8
- D. 5
**Answer: D.** 15^2 = 225; divide by 11 and take the remainder.

**373.** Try this practice item: a bus travels 140 km in 3 hours at constant speed. Its speed in km/h is:
- A. 170/3
- B. 140/3
- C. 110/3
- D. 420
**Answer: B.** Speed = distance / time.

**374.** Try this practice item: a parent is 28 years older than a child now aged 12. In 10 years, the parent's age will be:
- A. 40
- B. 52
- C. 48
- D. 50
**Answer: D.** Add the age gap and then the 10 years.

**375.** Try this practice item: in a survey of 400 students, 40% chose engineering. How many chose engineering?
- A. 170
- B. 150
- C. 160
- D. 180
**Answer: C.** 40% of 400 = 160.

**376.** In an exam-style question, if 7x + 16 = 79, what is x?
- A. 9
- B. 11
- C. 7
- D. -9
**Answer: A.** Subtract 16, then divide by 7: x = 9.

**377.** In an exam-style question, The larger root of x^2 - x - 42 = 0 is:
- A. -6
- B. 9
- C. -8
- D. 7
**Answer: D.** Factor as (x - 7)(x - -6) = 0, so roots are 7 and -6.

**378.** In an exam-style question, simplify (x^7)(x^8) / x^6 for x != 0.
- A. x^9
- B. x^8
- C. x^10
- D. x^11
**Answer: A.** Add exponents on top and subtract the denominator exponent.

**379.** In an exam-style question, if log_2(x) = 8, what is x?
- A. 128
- B. 512
- C. 80
- D. 256
**Answer: D.** x = 2^8 = 256.

**380.** In an exam-style question, a book priced at 350 birr rises by 35%. Its new price in birr is:
- A. 452
- B. 462
- C. 482
- D. 472
**Answer: D.** New price = 350 x 135/100 = 472 birr.

**381.** 1190 In an exam-style question, birr is shared in the ratio 7:10. The larger share in birr is:
- A. 490
- B. 700
- C. 680
- D. 720
**Answer: B.** There are 17 parts, each 70 birr; larger share is 10 x 70.

**382.** In an exam-style question, if x + y = 18 and x - y = 4, what is xy?
- A. 85
- B. 69
- C. 77
- D. 72
**Answer: C.** Adding gives x = 11, so y = 7 and xy = 77.

**383.** In an exam-style question, The solution of 7x - 6 > 57 is:
- A. x < 9
- B. x > 9
- C. x > 8
- D. x < 10
**Answer: B.** Add 6 and divide by positive 7; direction stays.

**384.** In an exam-style question, The solutions of |x - 8| = 10 are:
- A. -2 and 17
- B. -1 and 18
- C. -18 and 18
- D. -2 and 18
**Answer: D.** x - 8 = 10 or x - 8 = -10.

**385.** In an exam-style question, in (x + 7)(x + 10), the coefficient of x is:
- A. 15
- B. 19
- C. 17
- D. 70
**Answer: C.** Coefficient is 7 + 10 = 17.

**386.** In an exam-style question, if 7/10 = 63/y, what is y?
- A. 85
- B. 90
- C. 95
- D. 63
**Answer: B.** Cross-multiply; the numerator was multiplied by the same factor as the denominator must be.

**387.** In an exam-style question, simplify sqrt(490).
- A. 8sqrt(10)
- B. 7sqrt(11)
- C. 6sqrt(10)
- D. 7sqrt(10)
**Answer: D.** 490 = 49 x 10, and sqrt(49) = 7.

**388.** In an exam-style question, The slope of the line through (6, 11) and (8, 15) is:
- A. 3
- B. 1
- C. 2
- D. -2
**Answer: C.** Slope = (15 - 11)/(8 - 6) = 2.

**389.** In an exam-style question, The distance between (0, 0) and (18, 24) is:
- A. 30
- B. 36
- C. 42
- D. 24
**Answer: A.** By Pythagoras, sqrt(324 + 576) = 30.

**390.** Try this practice item: if f(x) = x^2 - 6x + 8, what is f(9)?
- A. 35
- B. 34
- C. 36
- D. 143
**Answer: A.** Substitute x = 9 and simplify.

**391.** In an exam-style question, if f(x) = 7x + 1 and g(x) = x - 6, what is f(g(10))?
- A. 27
- B. 31
- C. 33
- D. 29
**Answer: D.** g(10) = 4, then f(4) = 7(4) + 1.

**392.** In an exam-style question, if f(x) = 7x + 6, what is f^-1(62)?
- A. 8
- B. 9
- C. 7
- D. 62
**Answer: A.** Solve 62 = 7x + 6, giving x = 8.

**393.** In an exam-style question, The domain of f(x) = sqrt(x - 7) is:
- A. x > 7
- B. x <= 7
- C. x >= 7
- D. x >= 6
**Answer: C.** The expression inside a square root must be non-negative.

**394.** In an exam-style question, The vertex of y = (x - 7)^2 + 6 is:
- A. (-7, 6)
- B. (7, -6)
- C. (7, 6)
- D. (6, 7)
**Answer: C.** Vertex form y = (x - h)^2 + c has vertex (h, c).

**395.** In an exam-style question, a culture of 700 cells doubles every hour. After 3 hours the count is:
- A. 4200
- B. 4900
- C. 6300
- D. 5600
**Answer: D.** Three doublings multiply by 2^3 = 8: 700 x 8.

**396.** In an exam-style question, if log_3(x - 7) = 2, what is x?
- A. 16
- B. 13
- C. 19
- D. 2
**Answer: A.** x - 7 = 3^2 = 9, so x = 16.

**397.** The exact value of sin 0 degrees is:
- A. 1
- B. 0
- C. 1/2
- D. -1
**Answer: B.** This is a standard special-angle value.

**398.** In an exam-style question, if sin^2(25 degrees) + cos^2(25 degrees) is simplified, the result is:
- A. 0
- B. 1
- C. 2
- D. -1
**Answer: B.** The Pythagorean identity gives 1 for any angle.

**399.** In an exam-style question, in a right triangle, the side opposite angle A is 18 and the adjacent side is 24. tan A is:
- A. 4/3
- B. 3/4
- C. 3/5
- D. 4/5
**Answer: B.** tan = opposite/adjacent = 3/4 after cancelling the scale.

**400.** 135 In an exam-style question, degrees in radians is:
- A. 3pi/4
- B. pi/6
- C. pi/4
- D. pi/3
**Answer: A.** Multiply degrees by pi/180 and simplify.

**401.** In an exam-style question, if cos A = 40/41 and A is acute, sin A is:
- A. 9/41
- B. 40/41
- C. 9/40
- D. 41/9
**Answer: A.** sin^2 A = 1 - 1600/1681 = 81/1681; take the positive root.

**402.** In an exam-style question, two angles of a triangle are 65 degrees and 65 degrees. The third angle is:
- A. 50 degrees
- B. 60 degrees
- C. 40 degrees
- D. 55 degrees
**Answer: A.** Angles in a triangle sum to 180 degrees.

**403.** In an exam-style question, a right triangle has legs 12 cm and 16 cm. Its hypotenuse in cm is:
- A. 22
- B. 18
- C. 20
- D. 24
**Answer: C.** sqrt(12^2 + 16^2) = 20.

**404.** In an exam-style question, a circle has radius 7 cm. Its area in cm^2 is:
- A. 51pi
- B. 64pi
- C. 36pi
- D. 49pi
**Answer: D.** Area = pi r^2.

**405.** In an exam-style question, an arc of a circle of radius 7 cm subtends 270 degrees at the centre. Its length in cm is:
- A. 23/2pi
- B. 21/2pi
- C. 25/2pi
- D. 19/2pi
**Answer: B.** Arc length is the fraction of circumference 2pi r.

**406.** In an exam-style question, two similar triangles have corresponding sides 7 cm and 14 cm. If the smaller area is 35 cm^2, the larger area in cm^2 is:
- A. 70
- B. 105
- C. 140
- D. 175
**Answer: C.** Linear scale factor 2 gives area scale factor 4.

**407.** In an exam-style question, The circle (x - 6)^2 + (y + 7)^2 = 64 has centre and radius:
- A. (-6, 7), 8
- B. (6, -7), 64
- C. (7, 6), 8
- D. (6, -7), 8
**Answer: D.** Compare with (x - h)^2 + (y - c)^2 = r^2.

**408.** In an exam-style question, The parabola y = -7x^2 + 6 opens:
- A. upward, min value 6
- B. downward, max value -6
- C. upward, max value 6
- D. downward, max value 6
**Answer: D.** Negative leading coefficient opens downward; vertex is (0, 6).

**409.** In an exam-style question, The sum of interior angles of a 10-sided polygon in degrees is:
- A. 1440
- B. 1620
- C. 720
- D. 1800
**Answer: A.** Sum = (10 - 2) x 180.

**410.** In an exam-style question, an arithmetic sequence starts 8, 15, 22, ... Its term number 15 is:
- A. 113
- B. 99
- C. 106
- D. 120
**Answer: C.** a_n = a + (n - 1)d = 8 + 14 x 7.

**411.** For revision practice, The sum of the first 15 terms of 7, 11, 15, ... is:
- A. 540
- B. 510
- C. 555
- D. 525
**Answer: D.** S_n = n/2 [2a + (n - 1)d] with n = 15.

**412.** In an exam-style question, a geometric sequence starts 6, 12, 24, ... Its term number 6 is:
- A. 384
- B. 96
- C. 198
- D. 192
**Answer: D.** a_n = a r^(n-1) = 6 x 2^5.

**413.** A student asks: The sum of the first 7 terms of 6, 12, 24, ... is:
- A. 768
- B. 762
- C. 756
- D. 774
**Answer: B.** S_n = a(2^n - 1) for ratio 2.

**414.** For revision practice, The infinite series 16 + 8 + 4 + ... with ratio 1/2 sums to:
- A. 16
- B. 48
- C. 34
- D. 32
**Answer: D.** S = a/(1 - r) = a/(1 - 1/2) = 2a.

**415.** In an exam-style question, The value of the sum of (2i + 1) for i = 1 to 15 is:
- A. 257
- B. 253
- C. 270
- D. 255
**Answer: D.** It is the sum of odd numbers from 3 to 31.

**416.** In an exam-style question, lim (x -> 7) (x^2 - 49)/(x - 7) equals:
- A. 14
- B. 7
- C. 16
- D. 0
**Answer: A.** Factor as (x - 7)(x + 7)/(x - 7) = x + 7.

**417.** In an exam-style question, lim (x -> infinity) (7x^2 + 3)/(10x^2 - 1) equals:
- A. 7/10
- B. 10/7
- C. 1
- D. 0
**Answer: A.** Divide top and bottom by x^2; leading coefficients remain.

**418.** In an exam-style question, if f(x) = 7x^8, then f'(x) is:
- A. 56x^7
- B. 7x^7
- C. 56x^8
- D. 8x^7
**Answer: A.** Power rule: multiply by the exponent and reduce it by 1.

**419.** In an exam-style question, if f(x) = (x + 7)^3, then f'(6) is:
- A. 513
- B. 501
- C. 507
- D. 519
**Answer: C.** f'(x) = 3(x + 7)^2; substitute x = 6.

**420.** The derivative of sqrt(x) with respect to x is:
- A. 2sqrt(x)
- B. 1/sqrt(x)
- C. 1/(2sqrt(x))
- D. sqrt(x)/2
**Answer: C.** This is a standard derivative rule.

**421.** In an exam-style question, The slope of the tangent to y = x^2 + 7x at x = 6 is:
- A. 5
- B. 19
- C. 13
- D. 21
**Answer: B.** dy/dx = 2x + 7; at x = 6 this is 19.

**422.** In an exam-style question, The integral of x^2 from 0 to 7 is:
- A. 343/3
- B. 346/3
- C. 49/2
- D. 343
**Answer: A.** Antiderivative x^3/3 evaluated from 0 to 7.

**423.** In an exam-style question, an antiderivative of 7x + 6 is:
- A. 7x^2 + 6x + C
- B. 7/2x^2 + C
- C. 7x + C
- D. 7/2x^2 + 6x + C
**Answer: D.** Integrate term by term and add a constant.

**424.** In an exam-style question, The area under y = x from x = 0 to x = 8 is:
- A. 34
- B. 64
- C. 4
- D. 32
**Answer: D.** It is a triangle, or integral of x giving x^2/2.

**425.** In an exam-style question, a rectangle has perimeter 60 cm. Its maximum possible area in cm^2 is:
- A. 215
- B. 225
- C. 235
- D. 112
**Answer: B.** Maximum occurs for a square of side 15 cm.

**426.** In an exam-style question, The magnitude of vector (12, 16) is:
- A. 20
- B. 22
- C. 18
- D. 24
**Answer: A.** sqrt(12^2 + 16^2) = 20.

**427.** In an exam-style question, The dot product of (6, 7) and (8, 4) is:
- A. 81
- B. 71
- C. 80
- D. 76
**Answer: D.** Multiply matching components and add.

**428.** In an exam-style question, if u = (7, 6) and v = (8, 2), then 2u - v is:
- A. (8, 10)
- B. (6, 12)
- C. (6, 10)
- D. (4, 8)
**Answer: C.** Double u componentwise, then subtract v.

**429.** In an exam-style question, vectors (14, 4) and (2, t) are perpendicular. t is:
- A. -5
- B. -9
- C. -7
- D. 7
**Answer: C.** Dot product zero: 14(2) + 4t = 0.

**430.** In an exam-style question, The area of the parallelogram with sides (8, 6) and (7, 9) is:
- A. 34
- B. 26
- C. 38
- D. 30
**Answer: D.** Area is the absolute determinant of the two side vectors.

**431.** In an exam-style question, for A = [[7, 6], [1, 2]] and B = [[8, 1], [2, 3]], the (1,1) entry of AB is:
- A. 72
- B. 64
- C. 76
- D. 68
**Answer: D.** Row 1 of A times column 1 of B: 7x8 + 6x2.

**432.** In an exam-style question, The determinant of [[8, 6], [2, 9]] is:
- A. 66
- B. 54
- C. 60
- D. 84
**Answer: C.** det = 8x9 - 6x2.

**433.** In an exam-style question, if [[1, 1], [1, -1]] [x, y]^T = [15, 1]^T, then x is:
- A. 7
- B. 8
- C. 10
- D. 6
**Answer: B.** This is x + y and x - y; adding gives 2x.

**434.** A card is drawn from 52 cards. P(ace) is:
- A. 21/104
- B. 5/104
- C. 1/13
- D. 12/13
**Answer: C.** Probability = favourable outcomes / total equally likely outcomes.

**435.** In an exam-style question, a fair coin is tossed 7 times. P(at least one head) is:
- A. 1/128
- B. 127/128
- C. 63/64
- D. 1/3
**Answer: B.** Use complement: 1 - P(no heads).

**436.** In an exam-style question, The number of ways to choose 4 students from 11 students is:
- A. 352
- B. 341
- C. 319
- D. 330
**Answer: D.** C(11, 4) = 330; order does not matter.

**437.** In an exam-style question, The number of ways to award distinct gold, silver and bronze medals among 10 athletes is:
- A. 120
- B. 730
- C. 720
- D. 710
**Answer: C.** P(10, 3) = 10 x 9 x 8; order matters.

**438.** In an exam-style question, in a class, 20 girls and 23 boys passed a test. Given a student passed, P(the student is a girl) is:
- A. 23/43
- B. 20/53
- C. 20/43
- D. 18/43
**Answer: C.** Restrict the sample space to students who passed.

**439.** In an exam-style question, The mean of 7, 9, 11, 13, 15 is:
- A. 13
- B. 11
- C. 9
- D. 12
**Answer: B.** Add the five values and divide by 5.

**440.** The range of 7, 9, 9, 12, 16 is:
- A. 7
- B. 11
- C. 5
- D. 9
**Answer: D.** Range = maximum - minimum.

**441.** In an exam-style question, The population variance of 13, 15, 17 is:
- A. 8
- B. 4/3
- C. 8/3
- D. 2
**Answer: C.** Squared deviations are 4, 0, 4; average them.

**442.** In an exam-style question, a game pays 70 birr if a fair die shows 6, otherwise 0. Expected payout in birr is:
- A. 41/3
- B. 70/3
- C. 35/3
- D. 35
**Answer: C.** Expected value = prize x 1/6.

**443.** In an exam-style question, The next term in 7, 10, 15, 22, ... is:
- A. 31
- B. 33
- C. 29
- D. 35
**Answer: A.** Differences increase by 2: 3, 5, 7, then 9.

**444.** If x > 5, then x > 3. The contrapositive is:
- A. If x > 3, then x > 5
- B. If not (x > 5), then not (x > 3)
- C. If x > 5, then not (x > 3)
- D. If not (x > 3), then not (x > 5)
**Answer: D.** Contrapositive reverses and negates both parts; it is logically equivalent.

**445.** In an exam-style question, in a group, 25 study maths, 23 study physics, 10 study both, and 12 study neither. The group size is:
- A. 50
- B. 60
- C. 40
- D. 53
**Answer: A.** Add only-maths, only-physics, both and neither.

**446.** In an exam-style question, with 8 boxes, the smallest number of balls guaranteeing two in the same box is:
- A. 8
- B. 9
- C. 10
- D. 16
**Answer: B.** One more ball than boxes forces a repeat by pigeonhole.

**447.** In an exam-style question, The remainder when 16^2 is divided by 12 is:
- A. 4
- B. 5
- C. 6
- D. 7
**Answer: A.** 16^2 = 256; divide by 12 and take the remainder.

**448.** In an exam-style question, a bus travels 160 km in 4 hours at constant speed. Its speed in km/h is:
- A. 50
- B. 40
- C. 30
- D. 640
**Answer: B.** Speed = distance / time.

**449.** In an exam-style question, a parent is 29 years older than a child now aged 13. In 10 years, the parent's age will be:
- A. 52
- B. 42
- C. 54
- D. 50
**Answer: A.** Add the age gap and then the 10 years.

**450.** In an exam-style question, in a survey of 440 students, 45% chose engineering. How many chose engineering?
- A. 208
- B. 188
- C. 218
- D. 198
**Answer: D.** 45% of 440 = 198.

**451.** Work this out: if 8x + 19 = 99, what is x?
- A. 10
- B. 12
- C. 8
- D. -10
**Answer: A.** Subtract 19, then divide by 8: x = 10.

**452.** Work this out: The larger root of x^2 - x - 56 = 0 is:
- A. -7
- B. 8
- C. 10
- D. -9
**Answer: B.** Factor as (x - 8)(x - -7) = 0, so roots are 8 and -7.

**453.** Work this out: simplify (x^8)(x^9) / x^7 for x != 0.
- A. x^10
- B. x^9
- C. x^11
- D. x^12
**Answer: A.** Add exponents on top and subtract the denominator exponent.

**454.** Work this out: if log_2(x) = 9, what is x?
- A. 256
- B. 1024
- C. 512
- D. 90
**Answer: C.** x = 2^9 = 512.

**455.** Work this out: a book priced at 400 birr rises by 40%. Its new price in birr is:
- A. 540
- B. 560
- C. 550
- D. 570
**Answer: B.** New price = 400 x 140/100 = 560 birr.

**456.** 1520 Work this out: birr is shared in the ratio 8:11. The larger share in birr is:
- A. 880
- B. 640
- C. 860
- D. 900
**Answer: A.** There are 19 parts, each 80 birr; larger share is 11 x 80.

**457.** Work this out: if x + y = 20 and x - y = 4, what is xy?
- A. 104
- B. 96
- C. 88
- D. 80
**Answer: B.** Adding gives x = 12, so y = 8 and xy = 96.

**458.** Work this out: The solution of 8x - 7 > 73 is:
- A. x > 10
- B. x < 10
- C. x > 9
- D. x < 11
**Answer: A.** Add 7 and divide by positive 8; direction stays.

**459.** Work this out: The solutions of |x - 9| = 11 are:
- A. -2 and 19
- B. -2 and 20
- C. -1 and 20
- D. -20 and 20
**Answer: B.** x - 9 = 11 or x - 9 = -11.

**460.** Work this out: in (x + 8)(x + 11), the coefficient of x is:
- A. 19
- B. 17
- C. 21
- D. 88
**Answer: A.** Coefficient is 8 + 11 = 19.

**461.** Work this out: if 8/11 = 80/y, what is y?
- A. 105
- B. 115
- C. 80
- D. 110
**Answer: D.** Cross-multiply; the numerator was multiplied by the same factor as the denominator must be.

**462.** Work this out: simplify sqrt(704).
- A. 9sqrt(11)
- B. 8sqrt(12)
- C. 7sqrt(11)
- D. 8sqrt(11)
**Answer: D.** 704 = 64 x 11, and sqrt(64) = 8.

**463.** Work this out: The slope of the line through (7, 13) and (9, 19) is:
- A. 4
- B. 2
- C. 3
- D. -3
**Answer: C.** Slope = (19 - 13)/(9 - 7) = 3.

**464.** Work this out: The distance between (0, 0) and (21, 28) is:
- A. 42
- B. 49
- C. 35
- D. 28
**Answer: C.** By Pythagoras, sqrt(441 + 784) = 35.

**465.** In an exam-style question, if f(x) = x^2 - 7x + 9, what is f(10)?
- A. 39
- B. 38
- C. 40
- D. 179
**Answer: A.** Substitute x = 10 and simplify.

**466.** Work this out: if f(x) = 8x + 1 and g(x) = x - 7, what is f(g(11))?
- A. 31
- B. 33
- C. 35
- D. 37
**Answer: B.** g(11) = 4, then f(4) = 8(4) + 1.

**467.** Work this out: if f(x) = 8x + 7, what is f^-1(79)?
- A. 10
- B. 8
- C. 79
- D. 9
**Answer: D.** Solve 79 = 8x + 7, giving x = 9.

**468.** Work this out: The domain of f(x) = sqrt(x - 8) is:
- A. x > 8
- B. x <= 8
- C. x >= 8
- D. x >= 7
**Answer: C.** The expression inside a square root must be non-negative.

**469.** Work this out: The vertex of y = (x - 8)^2 + 7 is:
- A. (-8, 7)
- B. (8, 7)
- C. (8, -7)
- D. (7, 8)
**Answer: B.** Vertex form y = (x - h)^2 + c has vertex (h, c).

**470.** Work this out: a culture of 800 cells doubles every hour. After 3 hours the count is:
- A. 4800
- B. 6400
- C. 5600
- D. 7200
**Answer: B.** Three doublings multiply by 2^3 = 8: 800 x 8.

**471.** Work this out: if log_3(x - 8) = 2, what is x?
- A. 17
- B. 14
- C. 20
- D. 1
**Answer: A.** x - 8 = 3^2 = 9, so x = 17.

**472.** The exact value of cos 90 degrees is:
- A. 1
- B. 1/2
- C. -1
- D. 0
**Answer: D.** This is a standard special-angle value.

**473.** Work this out: if sin^2(26 degrees) + cos^2(26 degrees) is simplified, the result is:
- A. 0
- B. 2
- C. -1
- D. 1
**Answer: D.** The Pythagorean identity gives 1 for any angle.

**474.** Work this out: in a right triangle, the side opposite angle A is 21 and the adjacent side is 28. tan A is:
- A. 3/4
- B. 4/3
- C. 3/5
- D. 4/5
**Answer: A.** tan = opposite/adjacent = 3/4 after cancelling the scale.

**475.** 150 Work this out: degrees in radians is:
- A. pi/6
- B. pi/4
- C. pi/3
- D. 5pi/6
**Answer: D.** Multiply degrees by pi/180 and simplify.

**476.** Work this out: if cos A = 35/37 and A is acute, sin A is:
- A. 35/37
- B. 12/37
- C. 12/35
- D. 37/12
**Answer: B.** sin^2 A = 1 - 1225/1369 = 144/1369; take the positive root.

**477.** Work this out: two angles of a triangle are 70 degrees and 68 degrees. The third angle is:
- A. 42 degrees
- B. 52 degrees
- C. 32 degrees
- D. 47 degrees
**Answer: A.** Angles in a triangle sum to 180 degrees.

**478.** Work this out: a right triangle has legs 7 cm and 24 cm. Its hypotenuse in cm is:
- A. 27
- B. 23
- C. 25
- D. 29
**Answer: C.** sqrt(7^2 + 24^2) = 25.

**479.** Work this out: a circle has radius 8 cm. Its area in cm^2 is:
- A. 66pi
- B. 81pi
- C. 64pi
- D. 49pi
**Answer: C.** Area = pi r^2.

**480.** Work this out: an arc of a circle of radius 8 cm subtends 30 degrees at the centre. Its length in cm is:
- A. 7/3pi
- B. 10/3pi
- C. 1/3pi
- D. 4/3pi
**Answer: D.** Arc length is the fraction of circumference 2pi r.

**481.** Work this out: two similar triangles have corresponding sides 8 cm and 16 cm. If the smaller area is 40 cm^2, the larger area in cm^2 is:
- A. 80
- B. 120
- C. 160
- D. 200
**Answer: C.** Linear scale factor 2 gives area scale factor 4.

**482.** Work this out: The circle (x - 7)^2 + (y + 8)^2 = 81 has centre and radius:
- A. (-7, 8), 9
- B. (7, -8), 81
- C. (7, -8), 9
- D. (8, 7), 9
**Answer: C.** Compare with (x - h)^2 + (y - c)^2 = r^2.

**483.** Work this out: The parabola y = -8x^2 + 7 opens:
- A. downward, max value 7
- B. upward, min value 7
- C. downward, max value -7
- D. upward, max value 7
**Answer: A.** Negative leading coefficient opens downward; vertex is (0, 7).

**484.** Work this out: The sum of interior angles of a 11-sided polygon in degrees is:
- A. 1800
- B. 810
- C. 1620
- D. 1980
**Answer: C.** Sum = (11 - 2) x 180.

**485.** Work this out: an arithmetic sequence starts 9, 17, 25, ... Its term number 16 is:
- A. 137
- B. 129
- C. 121
- D. 145
**Answer: B.** a_n = a + (n - 1)d = 9 + 15 x 8.

**486.** Try this practice item: The sum of the first 16 terms of 8, 10, 12, ... is:
- A. 384
- B. 368
- C. 352
- D. 400
**Answer: B.** S_n = n/2 [2a + (n - 1)d] with n = 16.

**487.** Work this out: a geometric sequence starts 7, 14, 28, ... Its term number 7 is:
- A. 896
- B. 224
- C. 448
- D. 455
**Answer: C.** a_n = a r^(n-1) = 7 x 2^6.

**488.** In an exam-style question, The sum of the first 5 terms of 7, 14, 28, ... is:
- A. 217
- B. 224
- C. 210
- D. 231
**Answer: A.** S_n = a(2^n - 1) for ratio 2.

**489.** A student asks: The infinite series 18 + 9 + 9/2 + ... with ratio 1/2 sums to:
- A. 18
- B. 36
- C. 54
- D. 38
**Answer: B.** S = a/(1 - r) = a/(1 - 1/2) = 2a.

**490.** Work this out: The value of the sum of (2i + 1) for i = 1 to 16 is:
- A. 290
- B. 286
- C. 304
- D. 288
**Answer: D.** It is the sum of odd numbers from 3 to 33.

**491.** Work this out: lim (x -> 8) (x^2 - 64)/(x - 8) equals:
- A. 16
- B. 8
- C. 18
- D. 0
**Answer: A.** Factor as (x - 8)(x + 8)/(x - 8) = x + 8.

**492.** Work this out: lim (x -> infinity) (8x^2 + 3)/(11x^2 - 1) equals:
- A. 11/8
- B. 1
- C. 0
- D. 8/11
**Answer: D.** Divide top and bottom by x^2; leading coefficients remain.

**493.** Work this out: if f(x) = 8x^9, then f'(x) is:
- A. 8x^8
- B. 72x^8
- C. 72x^9
- D. 9x^8
**Answer: B.** Power rule: multiply by the exponent and reduce it by 1.

**494.** Work this out: if f(x) = (x + 8)^3, then f'(7) is:
- A. 681
- B. 669
- C. 687
- D. 675
**Answer: D.** f'(x) = 3(x + 8)^2; substitute x = 7.

**495.** The derivative of 1/x with respect to x is:
- A. 1/x^2
- B. -1/x
- C. -1/x^2
- D. ln x
**Answer: C.** This is a standard derivative rule.

**496.** Work this out: The slope of the tangent to y = x^2 + 8x at x = 7 is:
- A. 6
- B. 15
- C. 24
- D. 22
**Answer: D.** dy/dx = 2x + 8; at x = 7 this is 22.

**497.** Work this out: The integral of x^2 from 0 to 8 is:
- A. 512/3
- B. 515/3
- C. 32
- D. 512
**Answer: A.** Antiderivative x^3/3 evaluated from 0 to 8.

**498.** Work this out: an antiderivative of 8x + 7 is:
- A. 8x^2 + 7x + C
- B. 4x^2 + C
- C. 8x + C
- D. 4x^2 + 7x + C
**Answer: D.** Integrate term by term and add a constant.

**499.** Work this out: The area under y = x from x = 0 to x = 9 is:
- A. 85/2
- B. 81
- C. 9/2
- D. 81/2
**Answer: D.** It is a triangle, or integral of x giving x^2/2.

**500.** Work this out: a rectangle has perimeter 64 cm. Its maximum possible area in cm^2 is:
- A. 256
- B. 246
- C. 266
- D. 128
**Answer: A.** Maximum occurs for a square of side 16 cm.

**501.** Work this out: The magnitude of vector (7, 24) is:
- A. 27
- B. 25
- C. 23
- D. 29
**Answer: B.** sqrt(7^2 + 24^2) = 25.

**502.** Work this out: The dot product of (7, 8) and (9, 5) is:
- A. 103
- B. 108
- C. 98
- D. 107
**Answer: A.** Multiply matching components and add.

**503.** Work this out: if u = (8, 7) and v = (9, 2), then 2u - v is:
- A. (9, 12)
- B. (7, 14)
- C. (7, 12)
- D. (5, 10)
**Answer: C.** Double u componentwise, then subtract v.

**504.** Work this out: vectors (16, 4) and (2, t) are perpendicular. t is:
- A. -8
- B. -6
- C. -10
- D. 8
**Answer: A.** Dot product zero: 16(2) + 4t = 0.

**505.** Work this out: The area of the parallelogram with sides (9, 7) and (8, 10) is:
- A. 38
- B. 30
- C. 34
- D. 42
**Answer: C.** Area is the absolute determinant of the two side vectors.

**506.** Work this out: for A = [[8, 7], [1, 2]] and B = [[9, 1], [2, 3]], the (1,1) entry of AB is:
- A. 86
- B. 90
- C. 82
- D. 94
**Answer: A.** Row 1 of A times column 1 of B: 8x9 + 7x2.

**507.** Work this out: The determinant of [[9, 7], [2, 10]] is:
- A. 82
- B. 70
- C. 104
- D. 76
**Answer: D.** det = 9x10 - 7x2.

**508.** Work this out: if [[1, 1], [1, -1]] [x, y]^T = [17, 1]^T, then x is:
- A. 9
- B. 8
- C. 11
- D. 7
**Answer: A.** This is x + y and x - y; adding gives 2x.

**509.** A bag has 4 green and 6 yellow balls. P(yellow) is:
- A. 29/40
- B. 3/5
- C. 19/40
- D. 2/5
**Answer: B.** Probability = favourable outcomes / total equally likely outcomes.

**510.** Work this out: a fair coin is tossed 8 times. P(at least one head) is:
- A. 255/256
- B. 1/256
- C. 127/128
- D. 1/3
**Answer: A.** Use complement: 1 - P(no heads).

**511.** Work this out: The number of ways to choose 2 students from 12 students is:
- A. 90
- B. 78
- C. 66
- D. 54
**Answer: C.** C(12, 2) = 66; order does not matter.

**512.** Work this out: The number of ways to award distinct gold, silver and bronze medals among 11 athletes is:
- A. 990
- B. 165
- C. 1001
- D. 979
**Answer: A.** P(11, 3) = 11 x 10 x 9; order matters.

**513.** Work this out: in a class, 22 girls and 25 boys passed a test. Given a student passed, P(the student is a girl) is:
- A. 22/47
- B. 25/47
- C. 22/57
- D. 20/47
**Answer: A.** Restrict the sample space to students who passed.

**514.** Work this out: The mean of 8, 10, 12, 14, 16 is:
- A. 14
- B. 12
- C. 10
- D. 13
**Answer: B.** Add the five values and divide by 5.

**515.** The median of 8, 10, 10, 13, 17 is:
- A. 8
- B. 13
- C. 10
- D. 17
**Answer: C.** The middle value in ordered data is the median.

**516.** Work this out: The population variance of 14, 16, 18 is:
- A. 8
- B. 4/3
- C. 8/3
- D. 2
**Answer: C.** Squared deviations are 4, 0, 4; average them.

**517.** Work this out: a game pays 80 birr if a fair die shows 6, otherwise 0. Expected payout in birr is:
- A. 46/3
- B. 80/3
- C. 40
- D. 40/3
**Answer: D.** Expected value = prize x 1/6.

**518.** Work this out: The next term in 8, 11, 16, 23, ... is:
- A. 34
- B. 32
- C. 30
- D. 36
**Answer: B.** Differences increase by 2: 3, 5, 7, then 9.

**519.** If a triangle is equilateral, then all its angles are equal. The contrapositive is:
- A. If not (all its angles are equal), then not (a triangle is equilateral)
- B. If all its angles are equal, then a triangle is equilateral
- C. If not (a triangle is equilateral), then not (all its angles are equal)
- D. If a triangle is equilateral, then not (all its angles are equal)
**Answer: A.** Contrapositive reverses and negates both parts; it is logically equivalent.

**520.** Work this out: in a group, 27 study maths, 25 study physics, 11 study both, and 13 study neither. The group size is:
- A. 54
- B. 65
- C. 43
- D. 57
**Answer: A.** Add only-maths, only-physics, both and neither.

**521.** Work this out: with 9 boxes, the smallest number of balls guaranteeing two in the same box is:
- A. 9
- B. 11
- C. 10
- D. 18
**Answer: C.** One more ball than boxes forces a repeat by pigeonhole.

**522.** Work this out: The remainder when 17^2 is divided by 13 is:
- A. 4
- B. 5
- C. 3
- D. 6
**Answer: C.** 17^2 = 289; divide by 13 and take the remainder.

**523.** Work this out: a bus travels 180 km in 2 hours at constant speed. Its speed in km/h is:
- A. 90
- B. 100
- C. 80
- D. 360
**Answer: A.** Speed = distance / time.

**524.** Work this out: a parent is 30 years older than a child now aged 14. In 10 years, the parent's age will be:
- A. 54
- B. 44
- C. 56
- D. 52
**Answer: A.** Add the age gap and then the 10 years.

**525.** Work this out: in a survey of 500 students, 50% chose engineering. How many chose engineering?
- A. 260
- B. 240
- C. 270
- D. 250
**Answer: D.** 50% of 500 = 250.

**526.** For homework practice, if 9x + 22 = 121, what is x?
- A. 11
- B. 13
- C. 9
- D. -11
**Answer: A.** Subtract 22, then divide by 9: x = 11.

**527.** For homework practice, The larger root of x^2 - x - 72 = 0 is:
- A. -8
- B. 11
- C. 9
- D. -10
**Answer: C.** Factor as (x - 9)(x - -8) = 0, so roots are 9 and -8.

**528.** For homework practice, simplify (x^9)(x^10) / x^8 for x != 0.
- A. x^10
- B. x^11
- C. x^12
- D. x^13
**Answer: B.** Add exponents on top and subtract the denominator exponent.

**529.** For homework practice, if log_2(x) = 10, what is x?
- A. 512
- B. 1024
- C. 2048
- D. 100
**Answer: B.** x = 2^10 = 1024.

**530.** For homework practice, a book priced at 450 birr rises by 45%. Its new price in birr is:
- A. 652
- B. 632
- C. 642
- D. 662
**Answer: A.** New price = 450 x 145/100 = 652 birr.

**531.** 1890 For homework practice, birr is shared in the ratio 9:12. The larger share in birr is:
- A. 810
- B. 1080
- C. 1060
- D. 1100
**Answer: B.** There are 21 parts, each 90 birr; larger share is 12 x 90.

**532.** For homework practice, if x + y = 22 and x - y = 4, what is xy?
- A. 125
- B. 109
- C. 117
- D. 88
**Answer: C.** Adding gives x = 13, so y = 9 and xy = 117.

**533.** For homework practice, The solution of 9x - 8 > 91 is:
- A. x < 11
- B. x > 10
- C. x < 12
- D. x > 11
**Answer: D.** Add 8 and divide by positive 9; direction stays.

**534.** For homework practice, The solutions of |x - 10| = 12 are:
- A. -2 and 21
- B. -1 and 22
- C. -22 and 22
- D. -2 and 22
**Answer: D.** x - 10 = 12 or x - 10 = -12.

**535.** For homework practice, in (x + 9)(x + 12), the coefficient of x is:
- A. 19
- B. 21
- C. 23
- D. 108
**Answer: B.** Coefficient is 9 + 12 = 21.

**536.** For homework practice, if 9/12 = 99/y, what is y?
- A. 127
- B. 132
- C. 137
- D. 99
**Answer: B.** Cross-multiply; the numerator was multiplied by the same factor as the denominator must be.

**537.** For homework practice, simplify sqrt(1053).
- A. 10sqrt(13)
- B. 9sqrt(14)
- C. 8sqrt(13)
- D. 9sqrt(13)
**Answer: D.** 1053 = 81 x 13, and sqrt(81) = 9.

**538.** For homework practice, The slope of the line through (8, 15) and (10, 23) is:
- A. 4
- B. 5
- C. 3
- D. -4
**Answer: A.** Slope = (23 - 15)/(10 - 8) = 4.

**539.** For homework practice, The distance between (0, 0) and (24, 32) is:
- A. 48
- B. 40
- C. 56
- D. 32
**Answer: B.** By Pythagoras, sqrt(576 + 1024) = 40.

**540.** Work this out: if f(x) = x^2 - 8x + 10, what is f(11)?
- A. 42
- B. 44
- C. 43
- D. 219
**Answer: C.** Substitute x = 11 and simplify.

**541.** For homework practice, if f(x) = 9x + 1 and g(x) = x - 8, what is f(g(12))?
- A. 37
- B. 35
- C. 39
- D. 41
**Answer: A.** g(12) = 4, then f(4) = 9(4) + 1.

**542.** For homework practice, if f(x) = 9x + 8, what is f^-1(98)?
- A. 11
- B. 10
- C. 9
- D. 98
**Answer: B.** Solve 98 = 9x + 8, giving x = 10.

**543.** For homework practice, The domain of f(x) = sqrt(x - 9) is:
- A. x >= 9
- B. x > 9
- C. x <= 9
- D. x >= 8
**Answer: A.** The expression inside a square root must be non-negative.

**544.** For homework practice, The vertex of y = (x - 9)^2 + 8 is:
- A. (-9, 8)
- B. (9, -8)
- C. (9, 8)
- D. (8, 9)
**Answer: C.** Vertex form y = (x - h)^2 + c has vertex (h, c).

**545.** For homework practice, a culture of 900 cells doubles every hour. After 3 hours the count is:
- A. 7200
- B. 5400
- C. 6300
- D. 8100
**Answer: A.** Three doublings multiply by 2^3 = 8: 900 x 8.

**546.** For homework practice, if log_3(x - 9) = 2, what is x?
- A. 15
- B. 21
- C. 0
- D. 18
**Answer: D.** x - 9 = 3^2 = 9, so x = 18.

**547.** The exact value of tan 0 degrees is:
- A. 0
- B. 1
- C. 1/2
- D. sqrt(3)
**Answer: A.** This is a standard special-angle value.

**548.** For homework practice, if sin^2(27 degrees) + cos^2(27 degrees) is simplified, the result is:
- A. 0
- B. 2
- C. 1
- D. -1
**Answer: C.** The Pythagorean identity gives 1 for any angle.

**549.** For homework practice, in a right triangle, the side opposite angle A is 24 and the adjacent side is 32. tan A is:
- A. 4/3
- B. 3/5
- C. 4/5
- D. 3/4
**Answer: D.** tan = opposite/adjacent = 3/4 after cancelling the scale.

**550.** 180 For homework practice, degrees in radians is:
- A. pi/6
- B. pi
- C. pi/4
- D. pi/3
**Answer: B.** Multiply degrees by pi/180 and simplify.

**551.** For homework practice, if cos A = 60/61 and A is acute, sin A is:
- A. 11/61
- B. 60/61
- C. 11/60
- D. 61/11
**Answer: A.** sin^2 A = 1 - 3600/3721 = 121/3721; take the positive root.

**552.** For homework practice, two angles of a triangle are 75 degrees and 71 degrees. The third angle is:
- A. 44 degrees
- B. 24 degrees
- C. 34 degrees
- D. 39 degrees
**Answer: C.** Angles in a triangle sum to 180 degrees.

**553.** For homework practice, a right triangle has legs 10 cm and 24 cm. Its hypotenuse in cm is:
- A. 28
- B. 24
- C. 26
- D. 30
**Answer: C.** sqrt(10^2 + 24^2) = 26.

**554.** For homework practice, a circle has radius 9 cm. Its area in cm^2 is:
- A. 83pi
- B. 81pi
- C. 100pi
- D. 64pi
**Answer: B.** Area = pi r^2.

**555.** For homework practice, an arc of a circle of radius 9 cm subtends 150 degrees at the centre. Its length in cm is:
- A. 17/2pi
- B. 19/2pi
- C. 13/2pi
- D. 15/2pi
**Answer: D.** Arc length is the fraction of circumference 2pi r.

**556.** For homework practice, two similar triangles have corresponding sides 9 cm and 18 cm. If the smaller area is 45 cm^2, the larger area in cm^2 is:
- A. 90
- B. 180
- C. 135
- D. 225
**Answer: B.** Linear scale factor 2 gives area scale factor 4.

**557.** For homework practice, The circle (x - 8)^2 + (y + 9)^2 = 100 has centre and radius:
- A. (8, -9), 10
- B. (-8, 9), 10
- C. (8, -9), 100
- D. (9, 8), 10
**Answer: A.** Compare with (x - h)^2 + (y - c)^2 = r^2.

**558.** For homework practice, The parabola y = -9x^2 + 8 opens:
- A. downward, max value 8
- B. upward, min value 8
- C. downward, max value -8
- D. upward, max value 8
**Answer: A.** Negative leading coefficient opens downward; vertex is (0, 8).

**559.** For homework practice, The sum of interior angles of a 12-sided polygon in degrees is:
- A. 1980
- B. 1800
- C. 900
- D. 2160
**Answer: B.** Sum = (12 - 2) x 180.

**560.** For homework practice, an arithmetic sequence starts 10, 19, 28, ... Its term number 17 is:
- A. 163
- B. 154
- C. 145
- D. 172
**Answer: B.** a_n = a + (n - 1)d = 10 + 16 x 9.

**561.** Work this out: The sum of the first 17 terms of 9, 12, 15, ... is:
- A. 578
- B. 544
- C. 561
- D. 595
**Answer: C.** S_n = n/2 [2a + (n - 1)d] with n = 17.

**562.** For homework practice, a geometric sequence starts 8, 16, 32, ... Its term number 8 is:
- A. 2048
- B. 512
- C. 1024
- D. 1032
**Answer: C.** a_n = a r^(n-1) = 8 x 2^7.

**563.** For homework practice, The sum of the first 6 terms of 8, 16, 32, ... is:
- A. 512
- B. 496
- C. 504
- D. 520
**Answer: C.** S_n = a(2^n - 1) for ratio 2.

**564.** A student asks: The infinite series 20 + 10 + 5 + ... with ratio 1/2 sums to:
- A. 20
- B. 60
- C. 42
- D. 40
**Answer: D.** S = a/(1 - r) = a/(1 - 1/2) = 2a.

**565.** For homework practice, The value of the sum of (2i + 1) for i = 1 to 17 is:
- A. 325
- B. 321
- C. 340
- D. 323
**Answer: D.** It is the sum of odd numbers from 3 to 35.

**566.** For homework practice, lim (x -> 9) (x^2 - 81)/(x - 9) equals:
- A. 9
- B. 18
- C. 20
- D. 0
**Answer: B.** Factor as (x - 9)(x + 9)/(x - 9) = x + 9.

**567.** For homework practice, lim (x -> infinity) (9x^2 + 3)/(12x^2 - 1) equals:
- A. 12/9
- B. 1
- C. 9/12
- D. 0
**Answer: C.** Divide top and bottom by x^2; leading coefficients remain.

**568.** For homework practice, if f(x) = 9x^10, then f'(x) is:
- A. 9x^9
- B. 90x^9
- C. 90x^10
- D. 10x^9
**Answer: B.** Power rule: multiply by the exponent and reduce it by 1.

**569.** For homework practice, if f(x) = (x + 9)^3, then f'(8) is:
- A. 867
- B. 873
- C. 861
- D. 879
**Answer: A.** f'(x) = 3(x + 9)^2; substitute x = 8.

**570.** The derivative of x^2 + sin x with respect to x is:
- A. 2x - cos x
- B. 2x + cos x
- C. x^2 + cos x
- D. 2 + cos x
**Answer: B.** This is a standard derivative rule.

**571.** For homework practice, The slope of the tangent to y = x^2 + 9x at x = 8 is:
- A. 7
- B. 17
- C. 27
- D. 25
**Answer: D.** dy/dx = 2x + 9; at x = 8 this is 25.

**572.** For homework practice, The integral of x^2 from 0 to 9 is:
- A. 243
- B. 244
- C. 81/2
- D. 729
**Answer: A.** Antiderivative x^3/3 evaluated from 0 to 9.

**573.** For homework practice, an antiderivative of 9x + 8 is:
- A. 9x^2 + 8x + C
- B. 9/2x^2 + C
- C. 9/2x^2 + 8x + C
- D. 9x + C
**Answer: C.** Integrate term by term and add a constant.

**574.** For homework practice, The area under y = x from x = 0 to x = 10 is:
- A. 52
- B. 100
- C. 5
- D. 50
**Answer: D.** It is a triangle, or integral of x giving x^2/2.

**575.** For homework practice, a rectangle has perimeter 68 cm. Its maximum possible area in cm^2 is:
- A. 279
- B. 299
- C. 144
- D. 289
**Answer: D.** Maximum occurs for a square of side 17 cm.

**576.** For homework practice, The magnitude of vector (10, 24) is:
- A. 28
- B. 24
- C. 26
- D. 30
**Answer: C.** sqrt(10^2 + 24^2) = 26.

**577.** For homework practice, The dot product of (8, 9) and (10, 6) is:
- A. 134
- B. 139
- C. 129
- D. 138
**Answer: A.** Multiply matching components and add.

**578.** For homework practice, if u = (9, 8) and v = (10, 2), then 2u - v is:
- A. (10, 14)
- B. (8, 16)
- C. (6, 12)
- D. (8, 14)
**Answer: D.** Double u componentwise, then subtract v.

**579.** For homework practice, vectors (18, 4) and (2, t) are perpendicular. t is:
- A. -9
- B. -7
- C. -11
- D. 9
**Answer: A.** Dot product zero: 18(2) + 4t = 0.

**580.** For homework practice, The area of the parallelogram with sides (10, 8) and (9, 11) is:
- A. 42
- B. 38
- C. 34
- D. 46
**Answer: B.** Area is the absolute determinant of the two side vectors.

**581.** For homework practice, for A = [[9, 8], [1, 2]] and B = [[10, 1], [2, 3]], the (1,1) entry of AB is:
- A. 110
- B. 102
- C. 106
- D. 114
**Answer: C.** Row 1 of A times column 1 of B: 9x10 + 8x2.

**582.** For homework practice, The determinant of [[10, 8], [2, 11]] is:
- A. 100
- B. 88
- C. 126
- D. 94
**Answer: D.** det = 10x11 - 8x2.

**583.** For homework practice, if [[1, 1], [1, -1]] [x, y]^T = [19, 1]^T, then x is:
- A. 9
- B. 12
- C. 8
- D. 10
**Answer: D.** This is x + y and x - y; adding gives 2x.

**584.** A fair die is rolled. P(number < 3) is:
- A. 11/24
- B. 5/24
- C. 2/3
- D. 1/3
**Answer: D.** Probability = favourable outcomes / total equally likely outcomes.

**585.** For homework practice, a fair coin is tossed 9 times. P(at least one head) is:
- A. 1/512
- B. 511/512
- C. 255/256
- D. 1/3
**Answer: B.** Use complement: 1 - P(no heads).

**586.** For homework practice, The number of ways to choose 3 students from 13 students is:
- A. 312
- B. 286
- C. 299
- D. 273
**Answer: B.** C(13, 3) = 286; order does not matter.

**587.** For homework practice, The number of ways to award distinct gold, silver and bronze medals among 12 athletes is:
- A. 1320
- B. 220
- C. 1332
- D. 1308
**Answer: A.** P(12, 3) = 12 x 11 x 10; order matters.

**588.** For homework practice, in a class, 24 girls and 27 boys passed a test. Given a student passed, P(the student is a girl) is:
- A. 8/17
- B. 9/17
- C. 24/61
- D. 22/51
**Answer: A.** Restrict the sample space to students who passed.

**589.** For homework practice, The mean of 9, 11, 13, 15, 17 is:
- A. 15
- B. 11
- C. 14
- D. 13
**Answer: D.** Add the five values and divide by 5.

**590.** The mode of 9, 11, 11, 14, 18 is:
- A. 9
- B. 14
- C. 11
- D. 18
**Answer: C.** The most frequent value is the mode.

**591.** For homework practice, The population variance of 15, 17, 19 is:
- A. 8
- B. 8/3
- C. 4/3
- D. 2
**Answer: B.** Squared deviations are 4, 0, 4; average them.

**592.** For homework practice, a game pays 90 birr if a fair die shows 6, otherwise 0. Expected payout in birr is:
- A. 15
- B. 17
- C. 30
- D. 45
**Answer: A.** Expected value = prize x 1/6.

**593.** For homework practice, The next term in 9, 12, 17, 24, ... is:
- A. 35
- B. 31
- C. 37
- D. 33
**Answer: D.** Differences increase by 2: 3, 5, 7, then 9.

**594.** If a number ends in 0, then it is divisible by 5. The contrapositive is:
- A. If it is divisible by 5, then a number ends in 0
- B. If not (it is divisible by 5), then not (a number ends in 0)
- C. If not (a number ends in 0), then not (it is divisible by 5)
- D. If a number ends in 0, then not (it is divisible by 5)
**Answer: B.** Contrapositive reverses and negates both parts; it is logically equivalent.

**595.** For homework practice, in a group, 29 study maths, 27 study physics, 12 study both, and 14 study neither. The group size is:
- A. 70
- B. 46
- C. 61
- D. 58
**Answer: D.** Add only-maths, only-physics, both and neither.

**596.** For homework practice, with 10 boxes, the smallest number of balls guaranteeing two in the same box is:
- A. 11
- B. 10
- C. 12
- D. 20
**Answer: A.** One more ball than boxes forces a repeat by pigeonhole.

**597.** For homework practice, The remainder when 18^2 is divided by 14 is:
- A. 3
- B. 2
- C. 4
- D. 5
**Answer: B.** 18^2 = 324; divide by 14 and take the remainder.

**598.** For homework practice, a bus travels 200 km in 3 hours at constant speed. Its speed in km/h is:
- A. 230/3
- B. 200/3
- C. 170/3
- D. 600
**Answer: B.** Speed = distance / time.

**599.** For homework practice, a parent is 31 years older than a child now aged 15. In 10 years, the parent's age will be:
- A. 46
- B. 56
- C. 58
- D. 54
**Answer: B.** Add the age gap and then the 10 years.

**600.** For homework practice, in a survey of 540 students, 55% chose engineering. How many chose engineering?
- A. 297
- B. 307
- C. 287
- D. 317
**Answer: A.** 55% of 540 = 297.

**601.** A teacher asks: if 10x + 25 = 145, what is x?
- A. 14
- B. 10
- C. -12
- D. 12
**Answer: D.** Subtract 25, then divide by 10: x = 12.

**602.** A teacher asks: The larger root of x^2 - x - 90 = 0 is:
- A. 10
- B. -9
- C. 12
- D. -11
**Answer: A.** Factor as (x - 10)(x - -9) = 0, so roots are 10 and -9.

**603.** A teacher asks: simplify (x^10)(x^11) / x^9 for x != 0.
- A. x^12
- B. x^11
- C. x^13
- D. x^14
**Answer: A.** Add exponents on top and subtract the denominator exponent.

**604.** A teacher asks: if log_2(x) = 11, what is x?
- A. 1024
- B. 4096
- C. 2048
- D. 110
**Answer: C.** x = 2^11 = 2048.

**605.** A teacher asks: a book priced at 500 birr rises by 50%. Its new price in birr is:
- A. 750
- B. 730
- C. 740
- D. 760
**Answer: A.** New price = 500 x 150/100 = 750 birr.

**606.** 2300 A teacher asks: birr is shared in the ratio 10:13. The larger share in birr is:
- A. 1300
- B. 1000
- C. 1280
- D. 1320
**Answer: A.** There are 23 parts, each 100 birr; larger share is 13 x 100.

**607.** A teacher asks: if x + y = 24 and x - y = 4, what is xy?
- A. 148
- B. 132
- C. 96
- D. 140
**Answer: D.** Adding gives x = 14, so y = 10 and xy = 140.

**608.** A teacher asks: The solution of 10x - 9 > 111 is:
- A. x < 12
- B. x > 11
- C. x > 12
- D. x < 13
**Answer: C.** Add 9 and divide by positive 10; direction stays.

**609.** A teacher asks: The solutions of |x - 11| = 13 are:
- A. -2 and 23
- B. -2 and 24
- C. -1 and 24
- D. -24 and 24
**Answer: B.** x - 11 = 13 or x - 11 = -13.

**610.** A teacher asks: in (x + 10)(x + 13), the coefficient of x is:
- A. 21
- B. 23
- C. 25
- D. 130
**Answer: B.** Coefficient is 10 + 13 = 23.

**611.** A teacher asks: if 10/13 = 120/y, what is y?
- A. 156
- B. 151
- C. 161
- D. 120
**Answer: A.** Cross-multiply; the numerator was multiplied by the same factor as the denominator must be.

**612.** A teacher asks: simplify sqrt(1400).
- A. 10sqrt(14)
- B. 11sqrt(14)
- C. 10sqrt(15)
- D. 9sqrt(14)
**Answer: A.** 1400 = 100 x 14, and sqrt(100) = 10.

**613.** A teacher asks: The slope of the line through (9, 17) and (11, 27) is:
- A. 5
- B. 6
- C. 4
- D. -5
**Answer: A.** Slope = (27 - 17)/(11 - 9) = 5.

**614.** A teacher asks: The distance between (0, 0) and (27, 36) is:
- A. 54
- B. 63
- C. 45
- D. 36
**Answer: C.** By Pythagoras, sqrt(729 + 1296) = 45.

**615.** For homework practice, if f(x) = x^2 - 9x + 11, what is f(12)?
- A. 46
- B. 48
- C. 47
- D. 263
**Answer: C.** Substitute x = 12 and simplify.

**616.** A teacher asks: if f(x) = 10x + 1 and g(x) = x - 9, what is f(g(13))?
- A. 39
- B. 43
- C. 41
- D. 45
**Answer: C.** g(13) = 4, then f(4) = 10(4) + 1.

**617.** A teacher asks: if f(x) = 10x + 9, what is f^-1(119)?
- A. 12
- B. 10
- C. 119
- D. 11
**Answer: D.** Solve 119 = 10x + 9, giving x = 11.

**618.** A teacher asks: The domain of f(x) = sqrt(x - 10) is:
- A. x >= 10
- B. x > 10
- C. x <= 10
- D. x >= 9
**Answer: A.** The expression inside a square root must be non-negative.

**619.** A teacher asks: The vertex of y = (x - 10)^2 + 9 is:
- A. (10, 9)
- B. (-10, 9)
- C. (10, -9)
- D. (9, 10)
**Answer: A.** Vertex form y = (x - h)^2 + c has vertex (h, c).

**620.** A teacher asks: a culture of 1000 cells doubles every hour. After 3 hours the count is:
- A. 6000
- B. 7000
- C. 8000
- D. 9000
**Answer: C.** Three doublings multiply by 2^3 = 8: 1000 x 8.

**621.** A teacher asks: if log_3(x - 10) = 2, what is x?
- A. 19
- B. 16
- C. 22
- D. -1
**Answer: A.** x - 10 = 3^2 = 9, so x = 19.

**622.** The exact value of sin 60 degrees is:
- A. 1/2
- B. 1/sqrt(2)
- C. sqrt(3)/2
- D. 1
**Answer: C.** This is a standard special-angle value.

**623.** A teacher asks: if sin^2(28 degrees) + cos^2(28 degrees) is simplified, the result is:
- A. 0
- B. 1
- C. 2
- D. -1
**Answer: B.** The Pythagorean identity gives 1 for any angle.

**624.** A teacher asks: in a right triangle, the side opposite angle A is 27 and the adjacent side is 36. tan A is:
- A. 4/3
- B. 3/5
- C. 4/5
- D. 3/4
**Answer: D.** tan = opposite/adjacent = 3/4 after cancelling the scale.

**625.** 270 A teacher asks: degrees in radians is:
- A. pi/6
- B. 3pi/2
- C. pi/4
- D. pi/3
**Answer: B.** Multiply degrees by pi/180 and simplify.

**626.** A teacher asks: if cos A = 63/65 and A is acute, sin A is:
- A. 63/65
- B. 16/63
- C. 65/16
- D. 16/65
**Answer: D.** sin^2 A = 1 - 3969/4225 = 256/4225; take the positive root.

**627.** A teacher asks: two angles of a triangle are 80 degrees and 74 degrees. The third angle is:
- A. 36 degrees
- B. 26 degrees
- C. 16 degrees
- D. 31 degrees
**Answer: B.** Angles in a triangle sum to 180 degrees.

**628.** A teacher asks: a right triangle has legs 20 cm and 21 cm. Its hypotenuse in cm is:
- A. 31
- B. 27
- C. 29
- D. 33
**Answer: C.** sqrt(20^2 + 21^2) = 29.

**629.** A teacher asks: a circle has radius 10 cm. Its area in cm^2 is:
- A. 102pi
- B. 121pi
- C. 81pi
- D. 100pi
**Answer: D.** Area = pi r^2.

**630.** A teacher asks: an arc of a circle of radius 10 cm subtends 135 degrees at the centre. Its length in cm is:
- A. 15/2pi
- B. 17/2pi
- C. 19/2pi
- D. 13/2pi
**Answer: A.** Arc length is the fraction of circumference 2pi r.

**631.** A teacher asks: two similar triangles have corresponding sides 10 cm and 20 cm. If the smaller area is 50 cm^2, the larger area in cm^2 is:
- A. 200
- B. 100
- C. 150
- D. 250
**Answer: A.** Linear scale factor 2 gives area scale factor 4.

**632.** A teacher asks: The circle (x - 9)^2 + (y + 10)^2 = 121 has centre and radius:
- A. (-9, 10), 11
- B. (9, -10), 11
- C. (9, -10), 121
- D. (10, 9), 11
**Answer: B.** Compare with (x - h)^2 + (y - c)^2 = r^2.

**633.** A teacher asks: The parabola y = -10x^2 + 9 opens:
- A. downward, max value 9
- B. upward, min value 9
- C. downward, max value -9
- D. upward, max value 9
**Answer: A.** Negative leading coefficient opens downward; vertex is (0, 9).

**634.** A teacher asks: The sum of interior angles of a 13-sided polygon in degrees is:
- A. 2160
- B. 990
- C. 1980
- D. 2340
**Answer: C.** Sum = (13 - 2) x 180.

**635.** A teacher asks: an arithmetic sequence starts 11, 21, 31, ... Its term number 18 is:
- A. 191
- B. 171
- C. 181
- D. 201
**Answer: C.** a_n = a + (n - 1)d = 11 + 17 x 10.

**636.** A teacher asks: The sum of the first 18 terms of 10, 14, 18, ... is:
- A. 810
- B. 792
- C. 774
- D. 828
**Answer: B.** S_n = n/2 [2a + (n - 1)d] with n = 18.

**637.** A teacher asks: a geometric sequence starts 9, 18, 36, ... Its term number 5 is:
- A. 288
- B. 144
- C. 72
- D. 153
**Answer: B.** a_n = a r^(n-1) = 9 x 2^4.

**638.** In a class test, The sum of the first 7 terms of 9, 18, 36, ... is:
- A. 1152
- B. 1134
- C. 1161
- D. 1143
**Answer: D.** S_n = a(2^n - 1) for ratio 2.

**639.** Try this practice item: The infinite series 22 + 11 + 11/2 + ... with ratio 1/2 sums to:
- A. 22
- B. 66
- C. 46
- D. 44
**Answer: D.** S = a/(1 - r) = a/(1 - 1/2) = 2a.

**640.** A teacher asks: The value of the sum of (2i + 1) for i = 1 to 18 is:
- A. 362
- B. 358
- C. 360
- D. 378
**Answer: C.** It is the sum of odd numbers from 3 to 37.

**641.** A teacher asks: lim (x -> 10) (x^2 - 100)/(x - 10) equals:
- A. 20
- B. 10
- C. 22
- D. 0
**Answer: A.** Factor as (x - 10)(x + 10)/(x - 10) = x + 10.

**642.** A teacher asks: lim (x -> infinity) (10x^2 + 3)/(13x^2 - 1) equals:
- A. 10/13
- B. 13/10
- C. 1
- D. 0
**Answer: A.** Divide top and bottom by x^2; leading coefficients remain.

**643.** A teacher asks: if f(x) = 10x^11, then f'(x) is:
- A. 10x^10
- B. 110x^10
- C. 110x^11
- D. 11x^10
**Answer: B.** Power rule: multiply by the exponent and reduce it by 1.

**644.** A teacher asks: if f(x) = (x + 10)^3, then f'(9) is:
- A. 1089
- B. 1077
- C. 1095
- D. 1083
**Answer: D.** f'(x) = 3(x + 10)^2; substitute x = 9.

**645.** The derivative of 3^x with respect to x is:
- A. 3^x ln 3
- B. 3^x
- C. x3^(x-1)
- D. 3^x / ln 3
**Answer: A.** This is a standard derivative rule.

**646.** A teacher asks: The slope of the tangent to y = x^2 + 10x at x = 9 is:
- A. 28
- B. 8
- C. 19
- D. 30
**Answer: A.** dy/dx = 2x + 10; at x = 9 this is 28.

**647.** A teacher asks: The integral of x^2 from 0 to 10 is:
- A. 1003/3
- B. 50
- C. 1000/3
- D. 1000
**Answer: C.** Antiderivative x^3/3 evaluated from 0 to 10.

**648.** A teacher asks: an antiderivative of 10x + 9 is:
- A. 10x^2 + 9x + C
- B. 5x^2 + 9x + C
- C. 5x^2 + C
- D. 10x + C
**Answer: B.** Integrate term by term and add a constant.

**649.** A teacher asks: The area under y = x from x = 0 to x = 11 is:
- A. 125/2
- B. 121
- C. 11/2
- D. 121/2
**Answer: D.** It is a triangle, or integral of x giving x^2/2.

**650.** A teacher asks: a rectangle has perimeter 72 cm. Its maximum possible area in cm^2 is:
- A. 314
- B. 324
- C. 334
- D. 162
**Answer: B.** Maximum occurs for a square of side 18 cm.

**651.** A teacher asks: The magnitude of vector (20, 21) is:
- A. 31
- B. 27
- C. 29
- D. 33
**Answer: C.** sqrt(20^2 + 21^2) = 29.

**652.** A teacher asks: The dot product of (9, 10) and (11, 7) is:
- A. 169
- B. 174
- C. 164
- D. 173
**Answer: A.** Multiply matching components and add.

**653.** A teacher asks: if u = (10, 9) and v = (11, 2), then 2u - v is:
- A. (11, 16)
- B. (9, 18)
- C. (7, 14)
- D. (9, 16)
**Answer: D.** Double u componentwise, then subtract v.

**654.** A teacher asks: vectors (20, 4) and (2, t) are perpendicular. t is:
- A. -8
- B. -10
- C. -12
- D. 10
**Answer: B.** Dot product zero: 20(2) + 4t = 0.

**655.** A teacher asks: The area of the parallelogram with sides (11, 9) and (10, 12) is:
- A. 42
- B. 46
- C. 38
- D. 50
**Answer: A.** Area is the absolute determinant of the two side vectors.

**656.** A teacher asks: for A = [[10, 9], [1, 2]] and B = [[11, 1], [2, 3]], the (1,1) entry of AB is:
- A. 132
- B. 124
- C. 128
- D. 136
**Answer: C.** Row 1 of A times column 1 of B: 10x11 + 9x2.

**657.** A teacher asks: The determinant of [[11, 9], [2, 12]] is:
- A. 120
- B. 114
- C. 108
- D. 150
**Answer: B.** det = 11x12 - 9x2.

**658.** A teacher asks: if [[1, 1], [1, -1]] [x, y]^T = [21, 1]^T, then x is:
- A. 10
- B. 11
- C. 13
- D. 9
**Answer: B.** This is x + y and x - y; adding gives 2x.

**659.** Two fair coins are tossed. P(exactly one head) is:
- A. 5/8
- B. 1/2
- C. 3/8
- D. 2/3
**Answer: B.** Probability = favourable outcomes / total equally likely outcomes.

**660.** A teacher asks: a fair coin is tossed 10 times. P(at least one head) is:
- A. 1023/1024
- B. 1/1024
- C. 511/512
- D. 1/3
**Answer: A.** Use complement: 1 - P(no heads).

**661.** A teacher asks: The number of ways to choose 4 students from 14 students is:
- A. 1029
- B. 1001
- C. 1015
- D. 987
**Answer: B.** C(14, 4) = 1001; order does not matter.

**662.** A teacher asks: The number of ways to award distinct gold, silver and bronze medals among 13 athletes is:
- A. 286
- B. 1729
- C. 1716
- D. 1703
**Answer: C.** P(13, 3) = 13 x 12 x 11; order matters.

**663.** A teacher asks: in a class, 26 girls and 29 boys passed a test. Given a student passed, P(the student is a girl) is:
- A. 29/55
- B. 2/5
- C. 24/55
- D. 26/55
**Answer: D.** Restrict the sample space to students who passed.

**664.** A teacher asks: The mean of 10, 12, 14, 16, 18 is:
- A. 16
- B. 12
- C. 15
- D. 14
**Answer: D.** Add the five values and divide by 5.

**665.** The range of 10, 12, 12, 15, 19 is:
- A. 7
- B. 11
- C. 5
- D. 9
**Answer: D.** Range = maximum - minimum.

**666.** A teacher asks: The population variance of 16, 18, 20 is:
- A. 8
- B. 4/3
- C. 8/3
- D. 2
**Answer: C.** Squared deviations are 4, 0, 4; average them.

**667.** A teacher asks: a game pays 100 birr if a fair die shows 6, otherwise 0. Expected payout in birr is:
- A. 56/3
- B. 100/3
- C. 50
- D. 50/3
**Answer: D.** Expected value = prize x 1/6.

**668.** A teacher asks: The next term in 10, 13, 18, 25, ... is:
- A. 36
- B. 32
- C. 34
- D. 38
**Answer: C.** Differences increase by 2: 3, 5, 7, then 9.

**669.** If a book is a novel, then it tells a story. The contrapositive is:
- A. If it tells a story, then a book is a novel
- B. If not (a book is a novel), then not (it tells a story)
- C. If not (it tells a story), then not (a book is a novel)
- D. If a book is a novel, then not (it tells a story)
**Answer: C.** Contrapositive reverses and negates both parts; it is logically equivalent.

**670.** A teacher asks: in a group, 31 study maths, 29 study physics, 13 study both, and 15 study neither. The group size is:
- A. 75
- B. 49
- C. 62
- D. 65
**Answer: C.** Add only-maths, only-physics, both and neither.

**671.** A teacher asks: with 11 boxes, the smallest number of balls guaranteeing two in the same box is:
- A. 12
- B. 11
- C. 13
- D. 22
**Answer: A.** One more ball than boxes forces a repeat by pigeonhole.

**672.** A teacher asks: The remainder when 19^2 is divided by 15 is:
- A. 1
- B. 2
- C. 3
- D. 4
**Answer: A.** 19^2 = 361; divide by 15 and take the remainder.

**673.** A teacher asks: a bus travels 220 km in 4 hours at constant speed. Its speed in km/h is:
- A. 65
- B. 55
- C. 45
- D. 880
**Answer: B.** Speed = distance / time.

**674.** A teacher asks: a parent is 32 years older than a child now aged 16. In 10 years, the parent's age will be:
- A. 48
- B. 58
- C. 60
- D. 56
**Answer: B.** Add the age gap and then the 10 years.

**675.** A teacher asks: in a survey of 600 students, 60% chose engineering. How many chose engineering?
- A. 370
- B. 350
- C. 380
- D. 360
**Answer: D.** 60% of 600 = 360.

**676.** In a class test, if 11x + 28 = 171, what is x?
- A. 15
- B. 11
- C. 13
- D. -13
**Answer: C.** Subtract 28, then divide by 11: x = 13.

**677.** In a class test, The larger root of x^2 - x - 110 = 0 is:
- A. -10
- B. 11
- C. 13
- D. -12
**Answer: B.** Factor as (x - 11)(x - -10) = 0, so roots are 11 and -10.

**678.** In a class test, simplify (x^11)(x^12) / x^10 for x != 0.
- A. x^12
- B. x^14
- C. x^13
- D. x^15
**Answer: C.** Add exponents on top and subtract the denominator exponent.

**679.** In a class test, if log_2(x) = 12, what is x?
- A. 2048
- B. 8192
- C. 120
- D. 4096
**Answer: D.** x = 2^12 = 4096.

**680.** In a class test, a book priced at 550 birr rises by 55%. Its new price in birr is:
- A. 832
- B. 842
- C. 862
- D. 852
**Answer: D.** New price = 550 x 155/100 = 852 birr.

**681.** 2750 In a class test, birr is shared in the ratio 11:14. The larger share in birr is:
- A. 1540
- B. 1210
- C. 1520
- D. 1560
**Answer: A.** There are 25 parts, each 110 birr; larger share is 14 x 110.

**682.** In a class test, if x + y = 26 and x - y = 4, what is xy?
- A. 173
- B. 157
- C. 104
- D. 165
**Answer: D.** Adding gives x = 15, so y = 11 and xy = 165.

**683.** In a class test, The solution of 11x - 10 > 133 is:
- A. x < 13
- B. x > 12
- C. x > 13
- D. x < 14
**Answer: C.** Add 10 and divide by positive 11; direction stays.

**684.** In a class test, The solutions of |x - 12| = 14 are:
- A. -2 and 25
- B. -1 and 26
- C. -26 and 26
- D. -2 and 26
**Answer: D.** x - 12 = 14 or x - 12 = -14.

**685.** In a class test, in (x + 11)(x + 14), the coefficient of x is:
- A. 25
- B. 23
- C. 27
- D. 154
**Answer: A.** Coefficient is 11 + 14 = 25.

**686.** In a class test, if 11/14 = 143/y, what is y?
- A. 177
- B. 182
- C. 187
- D. 143
**Answer: B.** Cross-multiply; the numerator was multiplied by the same factor as the denominator must be.

**687.** In a class test, simplify sqrt(1815).
- A. 12sqrt(15)
- B. 11sqrt(15)
- C. 11sqrt(16)
- D. 10sqrt(15)
**Answer: B.** 1815 = 121 x 15, and sqrt(121) = 11.

**688.** In a class test, The slope of the line through (10, 19) and (12, 31) is:
- A. 7
- B. 5
- C. 6
- D. -6
**Answer: C.** Slope = (31 - 19)/(12 - 10) = 6.

**689.** In a class test, The distance between (0, 0) and (30, 40) is:
- A. 60
- B. 50
- C. 70
- D. 40
**Answer: B.** By Pythagoras, sqrt(900 + 1600) = 50.

**690.** A teacher asks: if f(x) = x^2 - 10x + 12, what is f(13)?
- A. 50
- B. 52
- C. 311
- D. 51
**Answer: D.** Substitute x = 13 and simplify.

**691.** In a class test, if f(x) = 11x + 1 and g(x) = x - 10, what is f(g(14))?
- A. 43
- B. 45
- C. 47
- D. 49
**Answer: B.** g(14) = 4, then f(4) = 11(4) + 1.

**692.** In a class test, if f(x) = 11x + 10, what is f^-1(142)?
- A. 13
- B. 11
- C. 12
- D. 142
**Answer: C.** Solve 142 = 11x + 10, giving x = 12.

**693.** In a class test, The domain of f(x) = sqrt(x - 11) is:
- A. x > 11
- B. x <= 11
- C. x >= 10
- D. x >= 11
**Answer: D.** The expression inside a square root must be non-negative.

**694.** In a class test, The vertex of y = (x - 11)^2 + 10 is:
- A. (-11, 10)
- B. (11, -10)
- C. (10, 11)
- D. (11, 10)
**Answer: D.** Vertex form y = (x - h)^2 + c has vertex (h, c).

**695.** In a class test, a culture of 1100 cells doubles every hour. After 3 hours the count is:
- A. 8800
- B. 6600
- C. 7700
- D. 9900
**Answer: A.** Three doublings multiply by 2^3 = 8: 1100 x 8.

**696.** In a class test, if log_3(x - 11) = 2, what is x?
- A. 17
- B. 23
- C. 20
- D. -2
**Answer: C.** x - 11 = 3^2 = 9, so x = 20.

**697.** The exact value of cos 30 degrees is:
- A. 1/2
- B. sqrt(3)/2
- C. 1/sqrt(2)
- D. 0
**Answer: B.** This is a standard special-angle value.

**698.** In a class test, if sin^2(29 degrees) + cos^2(29 degrees) is simplified, the result is:
- A. 0
- B. 2
- C. -1
- D. 1
**Answer: D.** The Pythagorean identity gives 1 for any angle.

**699.** In a class test, in a right triangle, the side opposite angle A is 30 and the adjacent side is 40. tan A is:
- A. 4/3
- B. 3/5
- C. 3/4
- D. 4/5
**Answer: C.** tan = opposite/adjacent = 3/4 after cancelling the scale.

**700.** 360 In a class test, degrees in radians is:
- A. pi/6
- B. pi/4
- C. 2pi
- D. pi/3
**Answer: C.** Multiply degrees by pi/180 and simplify.

**701.** In a class test, if cos A = 45/53 and A is acute, sin A is:
- A. 45/53
- B. 28/45
- C. 53/28
- D. 28/53
**Answer: D.** sin^2 A = 1 - 2025/2809 = 784/2809; take the positive root.

**702.** In a class test, two angles of a triangle are 85 degrees and 77 degrees. The third angle is:
- A. 18 degrees
- B. 28 degrees
- C. 8 degrees
- D. 23 degrees
**Answer: A.** Angles in a triangle sum to 180 degrees.

**703.** In a class test, a right triangle has legs 9 cm and 40 cm. Its hypotenuse in cm is:
- A. 43
- B. 39
- C. 41
- D. 45
**Answer: C.** sqrt(9^2 + 40^2) = 41.

**704.** In a class test, a circle has radius 11 cm. Its area in cm^2 is:
- A. 123pi
- B. 144pi
- C. 121pi
- D. 100pi
**Answer: C.** Area = pi r^2.

**705.** In a class test, an arc of a circle of radius 11 cm subtends 360 degrees at the centre. Its length in cm is:
- A. 22pi
- B. 23pi
- C. 24pi
- D. 21pi
**Answer: A.** Arc length is the fraction of circumference 2pi r.

**706.** In a class test, two similar triangles have corresponding sides 11 cm and 22 cm. If the smaller area is 55 cm^2, the larger area in cm^2 is:
- A. 110
- B. 165
- C. 275
- D. 220
**Answer: D.** Linear scale factor 2 gives area scale factor 4.

**707.** In a class test, The circle (x - 10)^2 + (y + 11)^2 = 144 has centre and radius:
- A. (-10, 11), 12
- B. (10, -11), 144
- C. (10, -11), 12
- D. (11, 10), 12
**Answer: C.** Compare with (x - h)^2 + (y - c)^2 = r^2.

**708.** In a class test, The parabola y = -11x^2 + 10 opens:
- A. downward, max value 10
- B. upward, min value 10
- C. downward, max value -10
- D. upward, max value 10
**Answer: A.** Negative leading coefficient opens downward; vertex is (0, 10).

**709.** In a class test, The sum of interior angles of a 14-sided polygon in degrees is:
- A. 2340
- B. 1080
- C. 2160
- D. 2520
**Answer: C.** Sum = (14 - 2) x 180.

**710.** In a class test, an arithmetic sequence starts 12, 23, 34, ... Its term number 19 is:
- A. 221
- B. 199
- C. 232
- D. 210
**Answer: D.** a_n = a + (n - 1)d = 12 + 18 x 11.

**711.** For revision practice, The sum of the first 19 terms of 11, 13, 15, ... is:
- A. 570
- B. 551
- C. 532
- D. 589
**Answer: B.** S_n = n/2 [2a + (n - 1)d] with n = 19.

**712.** In a class test, a geometric sequence starts 10, 20, 40, ... Its term number 6 is:
- A. 640
- B. 160
- C. 320
- D. 330
**Answer: C.** a_n = a r^(n-1) = 10 x 2^5.

**713.** A student asks: The sum of the first 5 terms of 10, 20, 40, ... is:
- A. 310
- B. 320
- C. 300
- D. 330
**Answer: A.** S_n = a(2^n - 1) for ratio 2.

**714.** Try this practice item: The infinite series 24 + 12 + 6 + ... with ratio 1/2 sums to:
- A. 24
- B. 48
- C. 72
- D. 50
**Answer: B.** S = a/(1 - r) = a/(1 - 1/2) = 2a.

**715.** In a class test, The value of the sum of (2i + 1) for i = 1 to 19 is:
- A. 401
- B. 397
- C. 418
- D. 399
**Answer: D.** It is the sum of odd numbers from 3 to 39.

**716.** In a class test, lim (x -> 11) (x^2 - 121)/(x - 11) equals:
- A. 11
- B. 24
- C. 22
- D. 0
**Answer: C.** Factor as (x - 11)(x + 11)/(x - 11) = x + 11.

**717.** In a class test, lim (x -> infinity) (11x^2 + 3)/(14x^2 - 1) equals:
- A. 14/11
- B. 11/14
- C. 1
- D. 0
**Answer: B.** Divide top and bottom by x^2; leading coefficients remain.

**718.** In a class test, if f(x) = 11x^12, then f'(x) is:
- A. 132x^11
- B. 11x^11
- C. 132x^12
- D. 12x^11
**Answer: A.** Power rule: multiply by the exponent and reduce it by 1.

**719.** In a class test, if f(x) = (x + 11)^3, then f'(10) is:
- A. 1329
- B. 1317
- C. 1335
- D. 1323
**Answer: D.** f'(x) = 3(x + 11)^2; substitute x = 10.

**720.** The derivative of e^(2x) with respect to x is:
- A. 2e^(2x)
- B. e^(2x)
- C. 2xe^(2x)
- D. e^(2x)/2
**Answer: A.** This is a standard derivative rule.

**721.** In a class test, The slope of the tangent to y = x^2 + 11x at x = 10 is:
- A. 9
- B. 21
- C. 33
- D. 31
**Answer: D.** dy/dx = 2x + 11; at x = 10 this is 31.

**722.** In a class test, The integral of x^2 from 0 to 11 is:
- A. 1334/3
- B. 121/2
- C. 1331/3
- D. 1331
**Answer: C.** Antiderivative x^3/3 evaluated from 0 to 11.

**723.** In a class test, an antiderivative of 11x + 10 is:
- A. 11x^2 + 10x + C
- B. 11/2x^2 + C
- C. 11/2x^2 + 10x + C
- D. 11x + C
**Answer: C.** Integrate term by term and add a constant.

**724.** In a class test, The area under y = x from x = 0 to x = 12 is:
- A. 72
- B. 74
- C. 144
- D. 6
**Answer: A.** It is a triangle, or integral of x giving x^2/2.

**725.** In a class test, a rectangle has perimeter 76 cm. Its maximum possible area in cm^2 is:
- A. 351
- B. 361
- C. 371
- D. 180
**Answer: B.** Maximum occurs for a square of side 19 cm.

**726.** In a class test, The magnitude of vector (9, 40) is:
- A. 43
- B. 41
- C. 39
- D. 45
**Answer: B.** sqrt(9^2 + 40^2) = 41.

**727.** In a class test, The dot product of (10, 11) and (12, 8) is:
- A. 213
- B. 203
- C. 208
- D. 212
**Answer: C.** Multiply matching components and add.

**728.** In a class test, if u = (11, 10) and v = (12, 2), then 2u - v is:
- A. (12, 18)
- B. (10, 20)
- C. (8, 16)
- D. (10, 18)
**Answer: D.** Double u componentwise, then subtract v.

**729.** In a class test, vectors (22, 4) and (2, t) are perpendicular. t is:
- A. -9
- B. -13
- C. 11
- D. -11
**Answer: D.** Dot product zero: 22(2) + 4t = 0.

**730.** In a class test, The area of the parallelogram with sides (12, 10) and (11, 13) is:
- A. 50
- B. 42
- C. 46
- D. 54
**Answer: C.** Area is the absolute determinant of the two side vectors.

**731.** In a class test, for A = [[11, 10], [1, 2]] and B = [[12, 1], [2, 3]], the (1,1) entry of AB is:
- A. 156
- B. 152
- C. 148
- D. 160
**Answer: B.** Row 1 of A times column 1 of B: 11x12 + 10x2.

**732.** In a class test, The determinant of [[12, 10], [2, 13]] is:
- A. 136
- B. 142
- C. 130
- D. 176
**Answer: A.** det = 12x13 - 10x2.

**733.** In a class test, if [[1, 1], [1, -1]] [x, y]^T = [23, 1]^T, then x is:
- A. 11
- B. 12
- C. 14
- D. 10
**Answer: B.** This is x + y and x - y; adding gives 2x.

**734.** A spinner has 8 equal sectors, 3 shaded. P(shaded) is:
- A. 1/2
- B. 3/8
- C. 1/4
- D. 5/8
**Answer: B.** Probability = favourable outcomes / total equally likely outcomes.

**735.** In a class test, a fair coin is tossed 11 times. P(at least one head) is:
- A. 2047/2048
- B. 1/2048
- C. 1023/1024
- D. 1/3
**Answer: A.** Use complement: 1 - P(no heads).

**736.** In a class test, The number of ways to choose 2 students from 15 students is:
- A. 135
- B. 105
- C. 120
- D. 90
**Answer: B.** C(15, 2) = 105; order does not matter.

**737.** In a class test, The number of ways to award distinct gold, silver and bronze medals among 14 athletes is:
- A. 2184
- B. 364
- C. 2198
- D. 2170
**Answer: A.** P(14, 3) = 14 x 13 x 12; order matters.

**738.** In a class test, in a class, 28 girls and 31 boys passed a test. Given a student passed, P(the student is a girl) is:
- A. 31/59
- B. 28/59
- C. 28/69
- D. 26/59
**Answer: B.** Restrict the sample space to students who passed.

**739.** In a class test, The mean of 11, 13, 15, 17, 19 is:
- A. 17
- B. 13
- C. 15
- D. 16
**Answer: C.** Add the five values and divide by 5.

**740.** The median of 11, 13, 13, 16, 20 is:
- A. 11
- B. 16
- C. 13
- D. 20
**Answer: C.** The middle value in ordered data is the median.

**741.** In a class test, The population variance of 17, 19, 21 is:
- A. 8
- B. 8/3
- C. 4/3
- D. 2
**Answer: B.** Squared deviations are 4, 0, 4; average them.

**742.** In a class test, a game pays 110 birr if a fair die shows 6, otherwise 0. Expected payout in birr is:
- A. 61/3
- B. 110/3
- C. 55/3
- D. 55
**Answer: C.** Expected value = prize x 1/6.

**743.** In a class test, The next term in 11, 14, 19, 26, ... is:
- A. 37
- B. 33
- C. 35
- D. 39
**Answer: C.** Differences increase by 2: 3, 5, 7, then 9.

**744.** If water is frozen, then its temperature is at most 0 degrees C. The contrapositive is:
- A. If not (its temperature is at most 0 degrees C), then not (water is frozen)
- B. If its temperature is at most 0 degrees C, then water is frozen
- C. If not (water is frozen), then not (its temperature is at most 0 degrees C)
- D. If water is frozen, then not (its temperature is at most 0 degrees C)
**Answer: A.** Contrapositive reverses and negates both parts; it is logically equivalent.

**745.** In a class test, in a group, 33 study maths, 31 study physics, 14 study both, and 16 study neither. The group size is:
- A. 80
- B. 66
- C. 52
- D. 69
**Answer: B.** Add only-maths, only-physics, both and neither.

**746.** In a class test, with 12 boxes, the smallest number of balls guaranteeing two in the same box is:
- A. 12
- B. 14
- C. 24
- D. 13
**Answer: D.** One more ball than boxes forces a repeat by pigeonhole.

**747.** In a class test, The remainder when 20^2 is divided by 16 is:
- A. 1
- B. 2
- C. 0
- D. 3
**Answer: C.** 20^2 = 400; divide by 16 and take the remainder.

**748.** In a class test, a bus travels 240 km in 2 hours at constant speed. Its speed in km/h is:
- A. 130
- B. 110
- C. 480
- D. 120
**Answer: D.** Speed = distance / time.

**749.** In a class test, a parent is 33 years older than a child now aged 17. In 10 years, the parent's age will be:
- A. 50
- B. 62
- C. 60
- D. 58
**Answer: C.** Add the age gap and then the 10 years.

**750.** In a class test, in a survey of 640 students, 65% chose engineering. How many chose engineering?
- A. 416
- B. 426
- C. 406
- D. 436
**Answer: A.** 65% of 640 = 416.


## Sources

Topic coverage, format and difficulty were based on these public sources, summarised in my own words. All notes and questions above are original; no source questions were copied.

- ASTU and AASTU entrance test registration (Grade 9 to 12 syllabus; Mathematics among five subjects): https://temari.et/news/astu-aastu-entrance-exam-2019-ec
- Adama Science and Technology University admission/UAT overview (100 MCQs; 45 quantitative reasoning: algebra, data analysis, problem-solving, advanced math): https://addisentrancehub.com/blog-post.php?slug=adama-science-and-technology-university
- Addis Ababa Science and Technology University admission overview (joint STU entrance examination): https://addisentrancehub.com/blog-post.php?slug=addis-ababa-science-and-technology-university-ethiopia-s-premier-hub-for-innovation-and-industrial-growth
- UAT guide (quantitative reasoning: heart of algebra, problem-solving and data analysis, transition to advanced math, additional topics, geometry and graph interpretation): https://www.primeuat.app/uat-guide
- AASTU Registrar admission page: https://www.aastu.edu.et/registrar/admission/
- Grade 12 Mathematics entrance exam sample coverage (functions, statistics, conic sections): https://temari.et/exam-prep/papers/grade-12-mathematics-2013
