<!-- chapter 1: Relations and Functions -->
<!-- page g10_math_note_1: Relations and Functions -->
**Relation:** A set of ordered pairs (x, y). The **domain** is the set of all x-values (inputs). The **range** is the set of all y-values (outputs).

**Function:** A relation where every x has exactly one y. One input cannot give two different outputs. On a graph, use the **vertical line test**: if any vertical line cuts the graph more than once, it is not a function.

Function notation f(x) means "the output of f when the input is x". For f(x) = 2x + 3, f(4) means put 4 in place of x.

**Domain rules to remember:**
- Denominator cannot be zero: for 1/(x − 2), x ≠ 2.
- Inside a square root cannot be negative: for √(x − 2), x − 2 ≥ 0, so x ≥ 2.
- Polynomials like x² + 3x have domain all real numbers.

**Types of functions:** One-to-one (different inputs give different outputs), many-to-one (different inputs can give the same output, e.g. f(x) = x² because f(2) = f(−2) = 4), onto (every y in the codomain is reached).

**Composite function:** (f ∘ g)(x) = f(g(x)). Do the inside function first.

**Inverse function f⁻¹:** It undoes f. If f(4) = 11 then f⁻¹(11) = 4. To find it: write y = f(x), swap x and y, then solve for y. Only one-to-one functions have an inverse that is also a function. The graph of f⁻¹ is the reflection of f in the line y = x. Domain of f⁻¹ = range of f, and range of f⁻¹ = domain of f.

**Even and odd:** Even if f(−x) = f(x), e.g. x². Odd if f(−x) = −f(x), e.g. x³.

**Worked Example 1:** f(x) = 2x + 3. Find f(4) and f⁻¹(x).
f(4) = 2(4) + 3 = 11. For inverse: y = 2x + 3 → swap: x = 2y + 3 → x − 3 = 2y → y = (x − 3)/2. So f⁻¹(x) = (x − 3)/2. Check: f⁻¹(11) = (11 − 3)/2 = 4. Correct, it undoes f.

**Worked Example 2:** Find the domain of f(x) = √(x − 2) + 1/(x − 5).
Need x − 2 ≥ 0 so x ≥ 2, and x − 5 ≠ 0 so x ≠ 5. Domain: x ≥ 2, x ≠ 5.

**Worked Example 3:** f(x) = x², g(x) = x + 1. Find (f ∘ g)(2) and (g ∘ f)(2).
(f ∘ g)(2) = f(g(2)) = f(3) = 9. (g ∘ f)(2) = g(f(2)) = g(4) = 5. Order matters, answers are different.

<!-- chapter 2: Polynomial Functions -->
<!-- page g10_math_note_2: Polynomial Functions -->
**Polynomial:** An expression like 3x⁴ − 2x² + 5x − 7. Each part is a term. The **degree** is the highest power of x (here 4). The **leading coefficient** is the number in front of the highest power (here 3). The **constant term** has no x (here −7).

Names by degree: 0 constant, 1 linear, 2 quadratic, 3 cubic, 4 quartic.

**Zero (root) of a polynomial:** A value a where P(a) = 0. On the graph, zeros are where the curve crosses or touches the x-axis.

**Remainder Theorem:** When P(x) is divided by (x − a), the remainder is P(a). No need for long division.

**Factor Theorem:** (x − a) is a factor of P(x) if and only if P(a) = 0.

**Polynomial division:** Divide like long division with numbers. Keep terms in descending powers, and write 0 for any missing power. Answer = quotient + remainder/divisor.

**Synthetic division:** A short method for dividing by (x − a). Write coefficients, bring down, multiply by a, add, repeat.

**Factoring tools:**
- Common factor: 6x² + 9x = 3x(2x + 3).
- Difference of squares: a² − b² = (a − b)(a + b), e.g. x² − 25 = (x − 5)(x + 5).
- Trinomial: x² + bx + c = (x + p)(x + q) where p + q = b and pq = c.
- Sum/difference of cubes: a³ + b³ = (a + b)(a² − ab + b²); a³ − b³ = (a − b)(a² + ab + b²).

**Rational Root Theorem:** Any rational zero p/q (in lowest terms) of a polynomial with integer coefficients has p dividing the constant term and q dividing the leading coefficient. Use it to guess possible zeros, then test with the Factor Theorem.

**Multiplicity:** If (x − a)² is a factor, zero a has multiplicity 2 and the graph touches the x-axis and turns back. Odd multiplicity crosses; even multiplicity touches.

**End behaviour:** For large |x|, the leading term decides. Even degree with positive leading coefficient: both ends go up. Odd degree with positive leading coefficient: left end down, right end up. Negative leading coefficient flips this.

**Worked Example 1:** P(x) = x³ − 4x² + x + 6. Find the remainder when divided by (x − 2), and check if (x + 1) is a factor.
Remainder = P(2) = 8 − 16 + 2 + 6 = 0. So (x − 2) is also a factor. P(−1) = −1 − 4 − 1 + 6 = 0, so (x + 1) is a factor too.

**Worked Example 2:** Factor x² − 5x + 6 completely and solve x² − 5x + 6 = 0.
Need two numbers with sum −5 and product 6: −2 and −3. So (x − 2)(x − 3) = 0, giving x = 2 or x = 3.

**Worked Example 3:** Divide 2x³ + 3x² − 5x + 1 by (x + 1) using synthetic division with a = −1.
Coefficients 2, 3, −5, 1. Bring 2; multiply −1×2 = −2, add to 3 gives 1; multiply −1×1 = −1, add to −5 gives −6; multiply −1×(−6) = 6, add to 1 gives 7. Quotient 2x² + x − 6, remainder 7. Check with Remainder Theorem: P(−1) = −2 + 3 + 5 + 1 = 7. Correct.

<!-- chapter 3: Exponential and Logarithmic Functions -->
<!-- page g10_math_note_3: Exponential and Logarithmic Functions -->
**Exponential function:** f(x) = aˣ where a > 0 and a ≠ 1. If a > 1 it grows (e.g. 2ˣ). If 0 < a < 1 it decays (e.g. (1/2)ˣ). Domain is all real numbers, range is y > 0, and the x-axis (y = 0) is a horizontal asymptote. The graph always passes through (0, 1) because a⁰ = 1.

**Exponent laws:** aᵐ × aⁿ = aᵐ⁺ⁿ; aᵐ ÷ aⁿ = aᵐ⁻ⁿ; (aᵐ)ⁿ = aᵐⁿ; a⁻ⁿ = 1/aⁿ; a^(1/n) = ⁿ√a.

**Logarithm:** logₐ b = c means aᶜ = b. Log is the inverse of exponential. log₁₀ is written log, and logₑ is written ln. Domain of logₐ x is x > 0, range is all real numbers, vertical asymptote x = 0, graph passes through (1, 0).

**Log laws (a > 0, a ≠ 1, M, N > 0):**
- logₐ(MN) = logₐ M + logₐ N
- logₐ(M/N) = logₐ M − logₐ N
- logₐ(Mⁿ) = n logₐ M
- logₐ a = 1, logₐ 1 = 0
- Change of base: logₐ b = log b / log a

**Solving exponential equations:** Make the bases equal, then equate powers. If that is impossible, take logs of both sides. Example: 2ˣ = 10 → x = log 10 / log 2 ≈ 3.32.

**Solving log equations:** Combine logs into one log, change to exponential form, solve, then **check** answers in the original equation. Reject any value that makes a log argument zero or negative.

**Growth and decay:** A = P(1 + r)ᵗ for growth, A = P(1 − r)ᵗ for decay. P = starting amount, r = rate as decimal, t = time.

**Worked Example 1:** Solve 2^(x+1) = 16.
16 = 2⁴, so x + 1 = 4, giving x = 3. Check: 2⁴ = 16. Correct.

**Worked Example 2:** Solve log₂ x + log₂ (x − 2) = 3.
Combine: log₂[x(x − 2)] = 3 → x(x − 2) = 2³ = 8 → x² − 2x − 8 = 0 → (x − 4)(x + 2) = 0 → x = 4 or x = −2. Reject x = −2 because log₂(−2) is undefined. Answer x = 4. Check: log₂ 4 + log₂ 2 = 2 + 1 = 3. Correct.

**Worked Example 3:** Simplify log₃ 27 + log₃ 9 − log₃ 3.
log₃ 27 = 3 (3³ = 27), log₃ 9 = 2, log₃ 3 = 1. Total = 3 + 2 − 1 = 4.

<!-- chapter 4: Trigonometric Functions -->
<!-- page g10_math_note_4: Trigonometric Functions -->
**Radian measure:** One radian is the angle where arc length equals radius. 180° = π radians, so degrees × π/180 = radians, and radians × 180/π = degrees. Arc length s = rθ with θ in radians. Sector area = (1/2)r²θ.

**Ratios in a right triangle:** sin θ = opposite/hypotenuse, cos θ = adjacent/hypotenuse, tan θ = opposite/adjacent = sin θ/cos θ. Also cosec θ = 1/sin θ, sec θ = 1/cos θ, cot θ = 1/tan θ.

**Unit circle:** Circle radius 1 centred at origin. A point at angle θ is (cos θ, sin θ). Signs by quadrant: Quadrant I all positive; II sin positive; III tan positive; IV cos positive. Remember ASTC: All, Sin, Tan, Cos.

**Exact values:** sin 30° = 1/2, cos 30° = √3/2, tan 30° = 1/√3; sin 45° = cos 45° = √2/2, tan 45° = 1; sin 60° = √3/2, cos 60° = 1/2, tan 60° = √3.

**Graphs:** y = sin x and y = cos x have amplitude 1, period 360° (2π), range −1 to 1. y = tan x has period 180° (π) and asymptotes where cos x = 0. For y = A sin(Bx): amplitude = |A|, period = 360°/B. A vertical shift moves the graph up or down.

**Key identities:**
- sin²θ + cos²θ = 1
- 1 + tan²θ = sec²θ
- 1 + cot²θ = cosec²θ
- sin(90° − θ) = cos θ, cos(90° − θ) = sin θ
- sin(−θ) = −sin θ, cos(−θ) = cos θ
- sin(180° − θ) = sin θ, cos(180° − θ) = −cos θ
- sin 2θ = 2 sin θ cos θ; cos 2θ = cos²θ − sin²θ = 2cos²θ − 1 = 1 − 2sin²θ

**Solving trig equations:** Find the basic angle, use quadrant signs to find all angles in the given range, usually 0° ≤ θ < 360°.

**Worked Example 1:** Convert 150° to radians, and find arc length for radius 6 cm at this angle.
150 × π/180 = 5π/6 radians. s = rθ = 6 × 5π/6 = 5π ≈ 15.71 cm.

**Worked Example 2:** If sin θ = 3/5 and θ is acute, find cos θ and tan θ.
Use sin²θ + cos²θ = 1: cos²θ = 1 − 9/25 = 16/25, cos θ = 4/5 (positive, acute). tan θ = sin/cos = (3/5)/(4/5) = 3/4.

**Worked Example 3:** Solve sin θ = 1/2 for 0° ≤ θ < 360°.
Basic angle 30°. Sin positive in Quadrants I and II: θ = 30° or θ = 180° − 30° = 150°.

<!-- chapter 5: Circles -->
<!-- page g10_math_note_5: Circles -->
**Parts of a circle:** Centre, radius (centre to circumference), diameter (through centre, = 2 × radius), chord (joining two points on circumference), arc (part of circumference), sector (slice like pizza), segment (region between chord and arc), tangent (line touching at exactly one point).

**Symmetrical properties:**
- A line from the centre perpendicular to a chord bisects the chord. If OM ⊥ AB then AM = MB.
- Equal chords are the same distance from the centre; chords the same distance from the centre are equal.
- The perpendicular bisector of any chord passes through the centre. Use two chords to find the centre.
- Use Pythagoras: radius² = (half chord)² + (distance from centre to chord)².

**Angle properties:**
- Angle at centre = 2 × angle at circumference standing on the same arc.
- Angles in the same segment are equal (same arc, same side).
- Angle in a semicircle is a right angle (90°). Diameter as base.
- Opposite angles of a cyclic quadrilateral add to 180°. A cyclic quadrilateral has all four vertices on the circle.
- Exterior angle of a cyclic quadrilateral equals the interior opposite angle.
- Tangent is perpendicular to radius at point of contact: angle = 90°.
- Two tangents from the same external point are equal in length.
- Alternate segment theorem: angle between tangent and chord through point of contact equals angle in the alternate segment.

**Worked Example 1:** Angle at centre is 80°. Find angle at circumference on the same arc.
Angle at circumference = 80° ÷ 2 = 40°.

**Worked Example 2:** A chord is 6 cm from the centre of a circle of radius 10 cm. Find chord length.
Half chord = √(10² − 6²) = √(100 − 36) = √64 = 8 cm. Full chord = 2 × 8 = 16 cm.

**Worked Example 3:** In cyclic quadrilateral ABCD, angle A = 110°. Find angle C, and angle B if angle D = 95°.
Opposite angles sum to 180°: C = 180° − 110° = 70°. B = 180° − 95° = 85°.

<!-- chapter 6: Solid Figures -->
<!-- page g10_math_note_6: Solid Figures -->
Use π ≈ 3.14 unless the question says keep π. Volume is space inside (cm³). Surface area is total area of all faces (cm²). Always check units.

**Prism:** Same cross-section all along. Volume = area of cross-section × length. Surface area = sum of all faces. Cuboid: V = lwh, SA = 2(lw + lh + wh). Cube side a: V = a³, SA = 6a². Triangular prism: V = (1/2 × base × height of triangle) × length.

**Cylinder:** Radius r, height h. Volume = πr²h. Curved surface area = 2πrh. Total surface area = 2πr² + 2πrh = 2πr(r + h).

**Pyramid:** Volume = (1/3) × base area × vertical height. Surface area = base area + area of triangular faces. Square pyramid base side a, slant height l: SA = a² + 4 × (1/2 × a × l) = a² + 2al. Do not confuse slant height (up the face) with vertical height.

**Cone:** Radius r, vertical height h, slant height l = √(r² + h²). Volume = (1/3)πr²h. Curved surface area = πrl. Total SA = πr² + πrl = πr(r + l).

**Sphere:** Radius r. Volume = (4/3)πr³. Surface area = 4πr². Hemisphere (half sphere): V = (2/3)πr³, total SA = 3πr² (curved 2πr² + flat circle πr²).

**Frustum:** A cone or pyramid with top cut off parallel to base. Frustum of cone, radii R (big) and r (small), height h: Volume = (1/3)πh(R² + Rr + r²). Curved SA = π(R + r)l where l is slant height. Add both circular ends for total SA if closed.

**Similar solids:** If lengths scale by k, areas scale by k², volumes scale by k³.

**Worked Example 1:** Cylinder r = 3 cm, h = 5 cm. Find volume and total surface area.
V = π × 3² × 5 = 45π ≈ 141.3 cm³. SA = 2π × 3 × (3 + 5) = 48π ≈ 150.72 cm².

**Worked Example 2:** Cone r = 3 cm, h = 4 cm. Find slant height, volume, total SA.
l = √(3² + 4²) = √25 = 5 cm. V = (1/3)π × 9 × 4 = 12π ≈ 37.68 cm³. SA = π × 3 × (3 + 5) = 24π ≈ 75.36 cm².

**Worked Example 3:** Sphere r = 3 cm. Volume and SA.
V = (4/3)π × 27 = 36π ≈ 113.04 cm³. SA = 4π × 9 = 36π ≈ 113.04 cm². Same number, different units, only for r = 3.

<!-- chapter 7: Coordinate Geometry -->
<!-- page g10_math_note_7: Coordinate Geometry -->
**Distance between (x₁, y₁) and (x₂, y₂):** d = √[(x₂ − x₁)² + (y₂ − y₁)²]. It is Pythagoras in disguise.

**Midpoint:** ((x₁ + x₂)/2, (y₁ + y₂)/2). Average the x's, average the y's.

**Slope (gradient):** m = (y₂ − y₁)/(x₂ − x₁) = rise/run. Positive slope goes up to the right, negative goes down, zero is horizontal, undefined is vertical.

**Equation of a line:** y = mx + c, where m = slope, c = y-intercept (where it crosses y-axis). Point-slope form: y − y₁ = m(x − x₁). General form: ax + by + c = 0, slope = −a/b.

**Parallel lines:** Equal slopes, m₁ = m₂.
**Perpendicular lines:** Slopes multiply to −1, m₁ × m₂ = −1. So perpendicular slope is negative reciprocal: m = 2 → perpendicular m = −1/2.

**Circle equation:** Centre (h, k), radius r: (x − h)² + (y − k)² = r². Centre at origin: x² + y² = r². To read centre and radius from x² + y² + Dx + Ey + F = 0, complete the square, or centre = (−D/2, −E/2).

**Worked Example 1:** A(1, 2), B(4, 6). Distance and midpoint.
d = √[(4 − 1)² + (6 − 2)²] = √(9 + 16) = √25 = 5. Midpoint = ((1 + 4)/2, (2 + 6)/2) = (2.5, 4).

**Worked Example 2:** Line through (2, 3) with slope 2. Find its equation. Also slope of line perpendicular to it.
y − 3 = 2(x − 2) → y = 2x − 4 + 3 → y = 2x − 1. Perpendicular slope = −1/2.

**Worked Example 3:** Circle (x − 3)² + (y + 2)² = 25. Centre and radius. Is point (3, 3) on it?
Centre (3, −2), radius √25 = 5. Test (3, 3): (3 − 3)² + (3 + 2)² = 0 + 25 = 25. Yes, point is on the circle.
