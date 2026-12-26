<!-- chapter 1: Further on Sets -->
<!-- page g9_math_note_euee_nat_maths_1: Sets and Elements -->
- A **set** is a collection of well-defined objects. Well-defined = we can clearly say yes or no: is this thing in the set?
- "Students in Grade 9A" is a set. "Nice students" is not, because nice is opinion.
- Elements are the members. `a ∈ A` means a is in A. `a ∉ A` means a is not in A.
- Mini example: A = {1, 3, 5}. Then 3 ∈ A, but 4 ∉ A.

- A set is defined as a collection of well-defined objects or elements, meaning that given any object, we can definitively determine whether it belongs to the set or not.
- The Greek symbol ∈ (epsilon) denotes that an element belongs to a set (e.g., a ∈ A), while ∉ denotes that an element does not belong to a set (e.g., b ∉ A).
- Example: The collection of students in your class is a well-defined set because its members are clearly known, whereas the collection of "kind students" in your school is not well-defined because membership cannot be objectively determined.
- Applications of well-defined sets form the foundational basis for defining relations, functions, and advanced mathematical structures.

<!-- page g9_math_note_euee_nat_maths_2: Set Description -->
Three ways to describe a set:
1. **Words:** the set of even numbers less than 10.
2. **Listing / roster:** {2, 4, 6, 8}. Use `...` if the pattern goes on: {2, 4, 6, ...}.
3. **Set-builder:** {x | x is even and x < 10}. Read `|` as "such that".
- Order does not matter and repeats do not count twice: {1,2,2,3} = {1,2,3}.

- Sets can be described using the verbal method (statement form in ordinary English words), the complete listing method (roster method listing all elements), or the set-builder method.
- Distinction: Complete listing is used for finite sets with a manageable number of elements, while incomplete listing using ellipsis (…) is used for infinite or large patterns.

<!-- page g9_math_note_euee_nat_maths_3: The Notion of Sets -->
- **Empty set:** no elements. Written ∅ or {}. Note: {∅} is not empty, it has one element.
- **Universal set U:** everything we are talking about in that question.
- **Subset:** A ⊆ B if every element of A is in B. **Proper subset** A ⊂ B if A ⊆ B and A ≠ B.
- **Equal sets:** same elements. **Equivalent sets:** same number of elements, n(A) = n(B).
- If n(A) = n, number of subsets = **2ⁿ**, proper subsets = **2ⁿ − 1**.
- Mini example: A = {a,b,c}, n=3, subsets = 8, proper = 7. ∅ and A itself are always subsets.

- An empty set (or null set) contains no elements and is denoted by ∅ or {}.
- A universal set (denoted by U) is a set containing elements of all related sets without repetition.
- Two finite sets A and B are equivalent (A ↔ B or A ~ B) if they have a one-to-one correspondence, or equivalently n(A) = n(B).

<!-- page g9_math_note_euee_nat_maths_4: Operations on Sets -->
- **Union** A ∪ B: in A or B or both.
- **Intersection** A ∩ B: in both A and B. If A ∩ B = ∅, A and B are **disjoint**.
- **Complement** A′: in U but not in A.
- **Difference** A − B: in A but not in B. Also A ∩ B′.
- **Symmetric difference** A Δ B: in one only, not both. (A−B) ∪ (B−A).
- **Cartesian product** A × B: all ordered pairs (a,b), a∈A, b∈B. n(A×B)=n(A)·n(B).
- **De Morgan:** (A ∪ B)′ = A′ ∩ B′ and (A ∩ B)′ = A′ ∪ B′.
- Venn diagram: rectangle = U, circles = sets. Always fill the middle (intersection) first.
- Mini example: A={1,2,3}, B={3,4}. A∪B={1,2,3,4}, A∩B={3}, A−B={1,2}, AΔB={1,2,4}.

- A Venn diagram is a schematic representation using interlocking circles enclosed in a rectangle (representing the universal set U) to illustrate set relationships and operations.

<!-- page g9_math_note_euee_nat_maths_5: Application -->
- **n(A ∪ B) = n(A) + n(B) − n(A ∩ B)**. We subtract the overlap because it was counted twice.
- Only A = n(A) − n(A∩B). Only B = n(B) − n(A∩B). Neither = n(U) − n(A∪B).
- Mini example: 40 students, 25 like football, 20 like basketball, 10 like both. Like at least one = 25+20−10=35. Neither = 5.

- Cardinality formula for the union of two finite sets: n(A ∪ B) = n(A) + n(B) - n(A ∩ B).
- Application: Used in solving survey and counting problems involving overlapping categories.
- Worked Example: Given n(A) = 20, n(B) = 28, and n(A ∪ B) = 36, the intersection cardinality is n(A ∩ B) = n(A) + n(B) - n(A ∪ B) = 20 + 28 - 36 = 12.

<!-- chapter 2: The Number System -->
<!-- page g9_math_note_euee_nat_maths_6: Revision on Natural Numbers and Integers -->
- **Natural ℕ** = {1,2,3,...}. **Whole W** = {0,1,2,...}. **Integers ℤ** = {...,−2,−1,0,1,2,...}.
- Sign rules: (−)(−)=+, (+)(−)=−. Subtracting a negative adds: 5−(−3)=8.
- **Prime:** only factors 1 and itself (2,3,5,7,11...). 1 is neither prime nor composite. **Composite:** more factors.
- **HCF** = biggest common factor. **LCM** = smallest common multiple. For a,b: HCF × LCM = a × b.
- Mini example: HCF(12,18)=6, LCM=36, and 6×36=216=12×18. ✓
- Divisibility: by 3 if digit sum divisible by 3; by 5 ends in 0 or 5; by 9 if digit sum divisible by 9.

- Natural numbers (ℕ) are counting numbers starting from 1 (ℕ = {1, 2, 3, …}), while whole numbers (W) include zero (W = {0, 1, 2, 3, …}).
- Integers (ℤ) consist of positive integers, negative integers, and zero (ℤ = {…, -3, -2, -1, 0, 1, 2, 3, …}).
- Operations on integers follow strict rules for addition, subtraction, multiplication, and division, including properties such as commutative, associative, and distributive laws.

<!-- page g9_math_note_euee_nat_maths_7: Rational Numbers -->
- **Rational ℚ:** can be written a/b, a,b integers, b≠0. Includes integers: 5=5/1.
- Decimal either **terminates** (0.25) or **repeats** (0.333...). Both are rational.
- Add fractions: common denominator. Multiply: top×top, bottom×bottom. Divide: flip second, multiply.
- Repeating to fraction: x=0.777..., 10x=7.777..., subtract: 9x=7, x=7/9.
- Between any two rationals there is another rational — they are dense.

- Operations (addition, subtraction, multiplication, and division) on rational numbers maintain closure, commutativity, associativity, and distributivity.
- Example: Converting a repeating decimal like 0.3̄ into a fraction 1/3 using algebraic manipulation.

<!-- page g9_math_note_euee_nat_maths_8: Irrational Numbers -->
- **Irrational:** cannot be written a/b. Decimal never ends and never repeats: √2, √3, π.
- √9=3 is rational (perfect square). √10 is irrational.
- Radical laws (a,b ≥ 0): √(ab)=√a·√b, √(a/b)=√a/√b, (√a)²=a.
- Simplify: √50 = √(25·2)=5√2. Pull out perfect squares.
- Rationalize denominator: 1/√2 = √2/2. For 1/(√3+1), multiply top and bottom by (√3−1).
- Mini example: √18+√8 = 3√2+2√2 = 5√2. Like radicals add like like terms.

- An irrational number is a number that cannot be expressed as a ratio of two integers; its decimal representation is non-terminating and non-recurring.

<!-- page g9_math_note_euee_nat_maths_9: Real Numbers -->
- **Real ℝ = ℚ ∪ irrationals.** Every point on the number line is a real number.
- Order: a<b, a=b, or a>b — exactly one is true (trichotomy).
- Exponent laws: aᵐ·aⁿ=aᵐ⁺ⁿ, aᵐ/aⁿ=aᵐ⁻ⁿ, (aᵐ)ⁿ=aᵐⁿ, a⁰=1 (a≠0), a⁻ⁿ=1/aⁿ.
- Scientific notation: 45,000 = 4.5×10⁴; 0.0032 = 3.2×10⁻³. First number between 1 and 10.
- Mini example: 2³·2⁴=2⁷=128. (3²)³=3⁶=729.

- Real numbers can be represented continuously on the real number line, where each point corresponds to a unique real number.
- Properties of real numbers include field axioms (closure, commutative, associative, identity, inverse, and distributive properties) and order properties (trichotomy law: a < b, a = b, or a > b).
- Exponents and logarithms: Laws of exponents (a^m · a^n = a^(m+n), (a^m)^n = a^(mn), etc.) and scientific notation for very large and very small numbers.

<!-- page g9_math_note_euee_nat_maths_10: Application -->
- Percent: part/whole ×100. Profit % = profit/cost ×100. Simple interest I = PRT/100.
- Ratio sharing: share 600 birr in ratio 2:3 → total parts 5, one part 120, shares 240 and 360.
- Use exact form (√2) for exact answers, decimal (1.414) when measuring in real life.
- Mini example: Buy for 800 birr, sell for 920. Profit=120, profit % =120/800×100=15%.

- Real number operations and properties are applied to solve real-world problems involving measurements, finance, proportions, and scientific calculations.
- Worked Example: Calculating percentages, profit/loss, simple interest, and proportional scaling using real number arithmetic.
- Distinction: Exact values using radicals versus approximate decimal approximations in practical engineering and measurement contexts.

<!-- chapter 3: Solving Equations -->
<!-- page g9_math_note_euee_nat_maths_11: Revision on Linear Equation in One Variable -->
- Form ax + b = 0, a≠0. Goal: get x alone. Undo in reverse: add/subtract first, then multiply/divide.
- Whatever you do to one side, do to the other side. Balance!
- Mini example: 4x−7=13 → 4x=20 → x=5. Check: 4(5)−7=13 ✓
- With fractions, multiply everything by the LCM denominator first.

- Solution method involves isolating the variable using inverse operations (addition, subtraction, multiplication, division) while maintaining equation balance.
- Example: Solving 3x - 5 = 10 gives 3x = 15 ⇒ x = 5.
- Application: Translating verbal word problems into linear algebraic equations and solving them.

<!-- page g9_math_note_euee_nat_maths_12: Systems of Linear Equations in Two Variables -->
- Two equations, two unknowns. Solution is the point (x,y) that satisfies both — where lines cross.
- **Substitution:** make one variable the subject, put it into the other equation. Good when a coefficient is 1.
- **Elimination:** add/subtract equations to kill one variable. Multiply first if needed.
- One solution = lines cross. No solution = parallel lines. Infinite = same line.
- Mini example: x+y=7, x−y=3. Add: 2x=10, x=5, then y=2.

- A system of linear equations in two variables consists of two linear equations sharing two variables, generally written as {a1 x + b1 y = c1, a2 x + b2 y = c2}.
- Methods of solution include graphing, substitution method, and elimination (addition/subtraction) method.
- Condition for solutions: Consistent and independent (unique solution), consistent and dependent (infinitely many solutions), or inconsistent (no solution) based on coefficient ratios a1/a2, b1/b2, c1/c2.

<!-- page g9_math_note_euee_nat_maths_13: Solving Non-linear Equations -->
- **Quadratic:** ax²+bx+c=0, a≠0.
- **Factoring:** x²−5x+6=0 → (x−2)(x−3)=0 → x=2 or x=3. Zero-product: if product is 0, a factor is 0.
- **Quadratic formula:** x = [−b ± √(b²−4ac)] / 2a. Works always.
- **Discriminant Δ=b²−4ac:** Δ>0 two real roots, Δ=0 one repeated root, Δ<0 no real roots.
- Completing the square: x²+6x=7 → (x+3)²=16 → x+3=±4 → x=1 or −7.
- Radical/rational equations: solve, then **check** — reject answers that break the original (e.g. denominator zero).

- Radical equations and rational equations that lead to quadratic or linear forms, requiring checks for extraneous solutions.

<!-- page g9_math_note_euee_nat_maths_14: Applications of Equations -->
- Steps: read → name variable → write equation → solve → check if answer makes sense in real life.
- Motion: distance = rate × time. Age: "in 5 years" means add 5 to both ages.
- Mini example: Rectangle length = width+3, perimeter 26. 2(w+w+3)=26 → w=5, length=8.
- Negative length or negative number of people? Reject it, even if algebra gave it.

- Equations are applied to model physical and economic situations such as motion problems (d = rt), work rates, age problems, and geometric area/perimeter problems.
- Strategy: Define variables, set up the mathematical equation based on the problem statement, solve the equation, and verify the solution in the context of the original problem.
- Worked Example: Finding dimensions of a rectangle given its perimeter and area relationship using quadratic equations.

<!-- chapter 4: Solving Inequalities -->
<!-- page g9_math_note_euee_nat_maths_15: Revision on Linear Inequalities in One Variable -->
- Like equations, but answer is a range, not one number.
- **Golden rule:** multiply/divide by a negative → **flip the sign**. −2x>6 → x<−3.
- Interval notation: x<3 is (−∞,3), x≥3 is [3,∞), 1≤x<5 is [1,5). Round bracket = not included, square = included.
- On number line: open circle for < or >, filled circle for ≤ or ≥.
- Mini example: 3x−4≤11 → 3x≤15 → x≤5.

- A linear inequality in one variable uses inequality symbols (<, >, ≤, ≥) and can be written in forms like ax + b < 0 (a ≠ 0).
- Rule of operation: Adding or subtracting the same number preserves inequality direction; multiplying or dividing by a positive number preserves direction, while multiplying or dividing by a negative number reverses the inequality sign.

<!-- page g9_math_note_euee_nat_maths_16: Systems of Linear Inequalities in Two Variables -->
- Graph each boundary line. Solid line for ≤/≥, dashed for </>.
- Test a point (0,0 is easy if not on line). Shade the side that works.
- Solution = overlap of all shaded regions. Any point in overlap works for all.
- Mini example: y≤x+1 and y>−2. Overlap is below first line, above y=−2.

- Solution method: Graphing each inequality on the Cartesian plane, determining the half-plane satisfying each condition, and finding the overlapping (intersecting) region as the solution set.
- Application: Linear programming foundational regions for optimization problems.

<!-- page g9_math_note_euee_nat_maths_17: Inequalities Involving Absolute Value -->
- |x| is distance from 0, always ≥0.
- |x|<c → −c<x<c (inside, AND). |x|>c → x<−c or x>c (outside, OR). c>0.
- Mini example: |x−2|≤3 → −3≤x−2≤3 → −1≤x≤5.
- |x|<−1 has no solution. Distance cannot be negative.

- Absolute value inequalities involve expressions within absolute value bars, such as |x| < c, |x| > c, |ax + b| ≤ c (where c > 0).
- Theorems:
  1. |x| < c ⇔ -c < x < c
  2. |x| > c ⇔ x < -c or x > c.

<!-- page g9_math_note_euee_nat_maths_18: Quadratic Inequalities -->
- Move all to one side, factor, find roots, test intervals.
- Parabola opening up (a>0): positive outside roots, negative between roots.
- Mini example: x²−5x+6<0 → (x−2)(x−3)<0 → 2<x<3.
- Include roots only if ≤ or ≥.

- A quadratic inequality in one variable can be written in the form ax² + bx + c > 0 (or <, ≤, ≥) where a ≠ 0.
- Solution method: Find the roots of the corresponding quadratic equation ax² + bx + c = 0, factor the expression as a(x - r1)(x - r2) ◯ 0, and test intervals on the number line or analyze parabola concavity.

<!-- page g9_math_note_euee_nat_maths_19: Applications of Inequalities -->
- Words: at most = ≤, at least = ≥, less than = <, more than = >.
- Mini example: You have 500 birr, notebooks 60 birr each. 60n≤500 → n≤8.33, so max 8 notebooks. Real life needs whole numbers.
- Score problem: need average at least 80, set up (sum+x)/n ≥80.

- Inequalities are used to model practical constraints in business, engineering, budgeting, and resource allocation where limits are maximum or minimum thresholds.
- Strategy: Translate descriptive problem statements into mathematical inequalities, solve, and interpret the range of valid practical solutions.
- Worked Example: Determining the range of scores a student needs on a final test to achieve a target average grade.

<!-- chapter 5: Introduction to Trigonometry -->
<!-- page g9_math_note_euee_nat_maths_20: Revision on Right-angled Triangles -->
- One angle is 90°. Longest side opposite it = **hypotenuse**. Other two = legs.
- **Pythagoras: a² + b² = c²** (c = hypotenuse). Find leg: a² = c² − b².
- Famous triples: 3-4-5, 5-12-13, 8-15-17, 6-8-10.
- Mini example: Legs 6 and 8 → hypotenuse √(36+64)=√100=10.
- 45°-45°-90° sides: 1 : 1 : √2. 30°-60°-90° sides: 1 : √3 : 2 (short leg opposite 30°).

- Application: Finding unknown side lengths or angles in geometric and surveying problems using Pythagorean relations.

<!-- page g9_math_note_euee_nat_maths_21: Trigonometric Ratios -->
For acute angle θ: label Opposite, Adjacent, Hypotenuse first. Then **SOH CAH TOA**:
- sin θ = Opposite/Hypotenuse
- cos θ = Adjacent/Hypotenuse
- tan θ = Opposite/Adjacent
- Reciprocals: csc=1/sin, sec=1/cos, cot=1/tan.
- Identities: tanθ = sinθ/cosθ, sin²θ+cos²θ=1.
- Special angles: sin30=1/2, cos30=√3/2, tan30=1/√3; sin45=cos45=√2/2, tan45=1; sin60=√3/2, cos60=1/2, tan60=√3.
- Angle of elevation = look up, depression = look down. Draw the picture!
- Mini example: Ladder 10 m, angle 60° to ground. Height = 10·sin60 = 10·(√3/2)=5√3 ≈ 8.66 m.

<!-- page g9_math_note_euee_nat_maths_40: Angles of Elevation and Depression -->
- Angle of elevation is measured upward from the horizontal; angle of depression downward from the horizontal.
- Use tangent, sine and cosine to find heights and distances: tan(elevation) = height / horizontal distance.

<!-- chapter 6: Regular Polygons -->
<!-- page g9_math_note_euee_nat_maths_22: Sum of Interior Angles of a Convex Polygon -->
- Polygon: closed shape, straight sides. Convex: all interior angles <180°, no dent.
- **Sum interior = (n−2)×180°**, n = number of sides. Why? Split into n−2 triangles from one vertex.
- Mini example: Hexagon n=6 → (4)×180=720°. Octagon n=8 → 1080°.

- A polygon is a closed plane figure formed by three or more line segments; a convex polygon has all interior angles strictly less than 180° and no diagonals lying outside the polygon.
- Derivation: Dividing an n-gon into (n - 2) triangles from a single vertex.

<!-- page g9_math_note_euee_nat_maths_23: Sum of Exterior Angles of a Convex Polygon -->
- Exterior angle: extend one side; interior + exterior = 180° (straight line).
- **Sum of exterior angles (one at each vertex) = 360° always.** Walk around shape, you turn full circle.
- Mini example: Exterior angles 80°,90°,100°,x for quadrilateral → x=360−270=90°.

- Worked Example: Calculating missing exterior angles or verifying polygon regularity using the constant 360° sum property.

<!-- page g9_math_note_euee_nat_maths_24: Measures of Each Interior Angle and Exterior Angle of a Regular Polygon -->
- Regular = all sides equal AND all angles equal.
- Each interior = (n−2)×180°/n. Each exterior = 360°/n.
- Find n from exterior: n=360/exterior. From interior: first exterior=180−interior.
- Mini example: Regular pentagon: interior=540/5=108°, exterior=72°. 108+72=180 ✓

- Formulas for a regular n-gon:

<!-- page g9_math_note_euee_nat_maths_25: Properties of Regular Polygons -->
- Lines of symmetry = n. Rotational symmetry order = n.
- Diagonals from one vertex = n−3. Total diagonals = n(n−3)/2.
- Perimeter P=n×side. Area = ½ × apothem × perimeter. Apothem = centre to middle of side, perpendicular.
- Tessellation: shapes tile without gaps if angles around point sum to 360°. Regular hexagon 120°×3=360°, so hexagons tile like honeycomb.
- Mini example: Regular hexagon side 4: P=24. Diagonals total=6×3/2=9.

- Applications in tiling (tessellations), architecture, and design.

<!-- chapter 7: Congruency and Similarity -->
<!-- page g9_math_note_euee_nat_maths_26: Revision on Congruency of Triangles -->
- Congruent = same shape AND same size. Corresponding sides/angles equal. Symbol ≅.
- Tests: **SSS, SAS, ASA, AAS, RHS** (right angle, hypotenuse, side). AAA is NOT enough — size can differ. SSA is not a safe test.
- In SAS, angle must be between the two sides. In ASA, side between two angles.
- Mini example: Two triangles share a side, with equal angles each side of it → ASA congruent.

- Application: Proving geometric properties, line segment equality, and angle bisectors.

<!-- page g9_math_note_euee_nat_maths_27: Definition of Similar Figures -->
- Similar = same shape, size may differ. Corresponding angles equal, sides in same ratio.
- **Scale factor k = new side / original side.** k>1 enlargement, k<1 reduction, k=1 congruent.
- Write vertices in matching order: △ABC ~ △DEF means A↔D, B↔E, C↔F.
- All circles similar, all squares similar, all equilateral triangles similar. Rectangles not always.

- Distinction: Congruence is a special case of similarity where the scale factor k = 1.

<!-- page g9_math_note_euee_nat_maths_28: Theorems on Similar Plane Figures -->
- Triangle similarity: **AA** (two angles), **SSS** (sides proportional), **SAS** (two sides proportional, included angle equal).
- **Basic Proportionality (Thales):** line parallel to one side cuts other sides proportionally.
- Mini example: In △ABC, D on AB, E on AC, DE∥BC, AD=2, DB=4, AE=3 → EC=6, because 2/4=3/EC.

### Ratio of Perimeters of Similar Plane Figures
- Perimeter ratio = scale factor k. Same as side ratio.
- Mini example: Sides ratio 2:3, smaller perimeter 20 → larger = 30.

<!-- page g9_math_note_euee_nat_maths_30: Ratio of Areas of Similar Plane Figures -->
- **Area ratio = k².** This is the trap students miss!
- Sides 2:3 → areas 4:9. Sides 1:4 → areas 1:16.
- Mini example: Small area 12, k=3 (bigger) → big area 12×9=108.

<!-- page g9_math_note_euee_nat_maths_31: Construction of Similar Plane Figure -->
- Draw ray from a vertex, mark equal parts, join, draw parallel to scale sides.
- Or use centre of enlargement: join centre to each vertex, extend by factor k.
- Check: angles stay same, every side multiplied by same k.

- Procedures for geometrically constructing similar polygons and triangles using a ruler, compass, and proportional division techniques.
- Scaling figures from a center of dilation with a given scale factor k.

<!-- page g9_math_note_euee_nat_maths_32: Applications of Similarities -->
- Indirect measurement: tree height from shadows. Same sun angle → similar triangles.
- Mini example: Pole 2 m, shadow 3 m. Tree shadow 15 m. Height/15=2/3 → height=10 m.
- Maps/plans: scale 1:50,000 means 1 cm on map = 500 m real.

- Similar figures are applied in indirect measurement, map scaling, architectural blueprints, and estimating heights of tall structures (trees, buildings) using shadow lengths or proportional triangles.

<!-- chapter 8: Vectors in Two Dimensions -->
<!-- page g9_math_note_euee_nat_maths_33: Vector and Scalar Quantities -->
- **Scalar:** size only — mass, time, temperature, speed, distance.
- **Vector:** size + direction — displacement, velocity, force, acceleration.
- Walk 3 km east then 4 km north: distance=7 km (scalar), displacement=5 km NE direction (vector).

- Distinction: Scalars obey ordinary algebraic rules, while vectors obey geometric vector addition rules.

<!-- page g9_math_note_euee_nat_maths_34: Representation of a Vector -->
- Arrow: length = magnitude, arrowhead = direction. AB⃗ goes from A to B.
- Component form: a=⟨x,y⟩ means x right, y up. Negative = left/down.
- **Magnitude |a|=√(x²+y²).** Unit vector: a/|a|, length 1, same direction.
- Equal vectors: same magnitude and direction, position does not matter.
- Mini example: a=⟨3,4⟩, |a|=5. Unit vector ⟨3/5,4/5⟩.

- Notation: Denoted as AB⃗ or boldface a, with component form a = (x, y)ᵀ or ⟨x, y⟩ in the Cartesian coordinate plane.

<!-- page g9_math_note_euee_nat_maths_35: Vectors Operations -->
- Add components: ⟨x₁,y₁⟩+⟨x₂,y₂⟩=⟨x₁+x₂, y₁+y₂⟩. Triangle law: head to tail. Parallelogram law: same start.
- Subtract: a−b=⟨x₁−x₂, y₁−y₂⟩. −b is same length, opposite direction.
- Scalar multiply: k⟨x,y⟩=⟨kx,ky⟩. k negative flips direction, |k| stretches.
- **Dot product: a·b=x₁x₂+y₁y₂=|a||b|cosθ.** If a·b=0, vectors perpendicular.
- Mini example: ⟨2,1⟩+⟨−1,3⟩=⟨1,4⟩. Dot ⟨2,1⟩·⟨1,−2⟩=2−2=0, so perpendicular.

<!-- page g9_math_note_euee_nat_maths_36: Position Vector -->
- Position vector of P(x,y) is OP⃗=⟨x,y⟩ from origin.
- AB⃗ = position of B − position of A = ⟨x₂−x₁, y₂−y₁⟩.
- Midpoint of AB: ((x₁+x₂)/2, (y₁+y₂)/2).
- Mini example: A(1,2), B(4,6). AB⃗=⟨3,4⟩, |AB|=5, midpoint (2.5,4).

- A position vector is a vector whose initial point is at the origin (0, 0) of the Cartesian coordinate system.

<!-- page g9_math_note_euee_nat_maths_37: Applications of Vectors in Two Dimensions -->
- Resultant force/velocity = vector sum. Boat + river current, plane + wind.
- Mini example: Boat 6 km/h across river, current 8 km/h downstream. Resultant speed √(36+64)=10 km/h, direction angled downstream.
- Equilibrium: forces balance when vector sum = zero vector ⟨0,0⟩.

- Vectors are applied to model physical phenomena involving navigation, wind velocity, resultant forces, and relative motion.
- Worked Example: Calculating the resultant velocity of a boat crossing a river with a flowing current using vector addition.

<!-- chapter 9: Statistics and Probability -->
<!-- page g9_math_note_euee_nat_maths_38: Statistical Data -->
- Statistics: collect, organise, present, analyse, interpret data.
- **Ungrouped:** single values. **Grouped:** class intervals like 10–19, 20–29. Class mark = midpoint, e.g. 14.5.
- Frequency = how many. Cumulative frequency = running total.
- Graphs: bar chart (categories), histogram (grouped, bars touch), frequency polygon (join class-mark points), pie chart (share of whole, angle = fraction×360°), ogive (cumulative curve).
- **Mean x̄ = Σx/n.** Grouped mean = Σ(f·x)/Σf using class marks.
- **Median:** middle after ordering. Even n: average two middle values.
- **Mode:** most frequent. Range = max − min.
- Mini example: 4,6,6,9,10. Mean=35/5=7, median=6, mode=6, range=6.
- Mean is pulled by outliers; median resists them.

- Measures of Central Tendency:
- Mean (x̄): Sum of values divided by number of values (Σx / n or Σ(fi·xi) / Σfi for grouped data).

<!-- page g9_math_note_euee_nat_maths_39: Probability -->
- Experiment, outcome, sample space S (all outcomes), event E (wanted outcomes).
- **P(E)=n(E)/n(S)** for equally likely outcomes. Always 0≤P≤1.
- P(impossible)=0, P(certain)=1, **P(not E)=1−P(E)**.
- **Addition: P(A∪B)=P(A)+P(B)−P(A∩B).** Mutually exclusive: cannot both happen, so P(A∩B)=0.
- Independent events: P(A and B)=P(A)×P(B). Coin then die, two coins.
- Mini example: Die, P(even)=3/6=1/2. P(not 6)=5/6. Two coins, P(both heads)=1/2×1/2=1/4.

- Probability is the mathematical measure of the likelihood of an event occurring, ranging from 0 (impossible event) to 1 (certain event).
- Classical Probability Formula: P(E) = n(E) / n(S), where n(E) is the number of favorable outcomes and n(S) is the total number of equally likely outcomes in the sample space.
- Probability rules: 0 ≤ P(E) ≤ 1, P(S) = 1, P(∅) = 0, and the complement rule P(E') = 1 - P(E).
- Worked Example: Calculating the probability of drawing specific cards or rolling dice combinations.

<!-- page lesson_Grade9Math_10: Final revision -->
- Missed a flashcard? Mark it, come back tomorrow. Spaced review beats cramming.
- Missed an MCQ? Read the one-line why, then redo a similar question from notes.
- Formulas to carry in your head: n(A∪B), quadratic formula, flip sign for negative inequality, SOH CAH TOA, (n−2)×180°, area ratio = k², |a|=√(x²+y²), P(E)=n(E)/n(S).

You have got this. One unit at a time.
