<!-- chapter 1: Propositional Logic and Set Theory -->
<!-- page lesson_FreshmanNaturalMathematics_1: Propositions and logical connectives -->
- A proposition is a declarative sentence that is either true (T) or false (F), never both. "7 is prime" (T) and "7 is even" (F) are propositions. Questions, commands and exclamations are not. An open sentence such as "x + 2 = 5" becomes a proposition only when x is given a value or a quantifier.
- Negation `not p` (symbol ¬p or ~p): flips the truth value.
- Conjunction `p and q` (p ∧ q): true only when both are true.
- Disjunction `p or q` (p ∨ q): false only when both are false. In mathematics "or" is inclusive: both may be true.
- Implication `p -> q` ("if p then q"): false only in the case p true, q false. p is the hypothesis (antecedent), q the conclusion (consequent). "p only if q", "q if p", "p is sufficient for q" and "q is necessary for p" all mean p -> q.
- Bi-implication `p <-> q` ("p if and only if q", iff): true exactly when p and q have the same truth value.
- Truth table for p -> q: (T,T)=T, (T,F)=F, (F,T)=T, (F,F)=T. A false hypothesis makes the implication true whatever q is.
- Converse of p -> q is q -> p. Inverse is (not p) -> (not q). Contrapositive is (not q) -> (not p). Only the contrapositive is logically equivalent to the original.
- Worked example: p: "3 is odd" (T), q: "3 is even" (F). p ∧ q = F; p ∨ q = T; p -> q = F; q -> p = T; p <-> q = F; not p = F.
- Worked example: "If a number is divisible by 6 then it is divisible by 3." Contrapositive: "If a number is not divisible by 3 then it is not divisible by 6." Converse (not equivalent): "If divisible by 3 then divisible by 6" — false, e.g. 9.

<!-- page lesson_FreshmanNaturalMathematics_2: Compound propositions, tautology and contradiction -->
- Build truth tables column by column, innermost brackets first. With n different propositions there are 2^n rows.
- A tautology is true in every row, e.g. p ∨ (not p), and (p -> q) <-> ((not q) -> (not p)).
- A contradiction is false in every row, e.g. p ∧ (not p). A proposition that is neither is a contingency.
- Two propositions are logically equivalent when they have identical truth tables, e.g. not(p ∧ q) ≡ (not p) ∨ (not q) and not(p ∨ q) ≡ (not p) ∧ (not q) (De Morgan's laws). Also not(p -> q) ≡ p ∧ (not q).
- Worked example: not(p -> q) with p=T, q=F gives not F = T, and p ∧ (not q) = T ∧ T = T. The other three rows give F for both, so they are equivalent.

<!-- page lesson_FreshmanNaturalMathematics_3: Open propositions and quantifiers -->
- An open proposition p(x) has a truth set: the values of x making it true. Example: p(x): x² = 9 over R has truth set {-3, 3}.
- Universal quantifier ∀ ("for all"): ∀x p(x) is true when p(x) holds for every x in the universe. Existential quantifier ∃ ("there exists"): ∃x p(x) is true when at least one x works. ∃! means exactly one.
- Negations swap the quantifier: not(∀x p(x)) ≡ ∃x (not p(x)); not(∃x p(x)) ≡ ∀x (not p(x)).
- Worked example: Over R, ∀x (x² >= 0) is true; ∃x (x² = -1) is false; ∃x (x² = 2) is true (x = sqrt(2)). Negation of "every student passed" is "some student did not pass", not "no student passed".
- Order of quantifiers matters: ∀x ∃y (y > x) is true over R, but ∃y ∀x (y > x) is false (no largest real number).

<!-- page lesson_FreshmanNaturalMathematics_4: Arguments and validity -->
- An argument is premises p1, ..., pn and a conclusion q. It is valid when (p1 ∧ ... ∧ pn) -> q is a tautology: true premises can never give a false conclusion. Validity is about form, not about whether the premises are actually true.
- Modus ponens: p -> q, p, therefore q. Modus tollens: p -> q, not q, therefore not p. Hypothetical syllogism: p -> q, q -> r, therefore p -> r. Disjunctive syllogism: p ∨ q, not p, therefore q.
- Fallacies: affirming the consequent (p -> q, q, therefore p) and denying the antecedent (p -> q, not p, therefore not q) are invalid.
- Worked example: "If it rains, the ground is wet. The ground is wet. Therefore it rained." Invalid: a sprinkler could wet the ground (affirming the consequent).
- Direct proof assumes p and derives q. Proof by contrapositive proves (not q) -> (not p). Proof by contradiction assumes p and not q and derives an impossibility. A counterexample disproves a ∀ statement with one failing case.

<!-- page lesson_FreshmanNaturalMathematics_5: Set theory: concept and description of sets -->
- A set is a well-defined collection of distinct objects (elements/members). a ∈ A means a is in A; a ∉ A means it is not. Order and repetition do not matter: {1,2,2,3} = {3,2,1}.
- Roster (listing) form: {2,4,6,8}. Set-builder form: {x ∈ N : x is even and x < 10}. The universal set U contains everything under discussion; the empty set ∅ = {} has no elements.
- A ⊆ B (subset): every element of A is in B. A ⊂ B (proper subset): A ⊆ B and A != B. ∅ is a subset of every set; every set is a subset of itself. A = B iff A ⊆ B and B ⊆ A.
- Cardinality |A| (or n(A)) is the number of elements. A set with n elements has 2^n subsets and 2^n - 1 proper subsets; the power set P(A) is the set of all subsets, so |P(A)| = 2^n.
- Number sets: N = {1,2,3,...} ⊂ Z = {...,-1,0,1,...} ⊂ Q = {p/q : p,q ∈ Z, q != 0} ⊂ R. Irrationals are reals that are not rational, e.g. sqrt(2), pi, e.
- Worked example: A = {1,2,3} has 2³ = 8 subsets: ∅, {1},{2},{3},{1,2},{1,3},{2,3},{1,2,3}.

<!-- page lesson_FreshmanNaturalMathematics_6: Set operations and Venn diagrams -->
- Union A ∪ B: in A or B (or both). Intersection A ∩ B: in both. Difference A - B (A \ B): in A but not B. Complement A' = U - A: in U but not A. Symmetric difference A Δ B = (A-B) ∪ (B-A): in exactly one.
- A and B are disjoint when A ∩ B = ∅.
- Counting: |A ∪ B| = |A| + |B| - |A ∩ B|. For three sets add singles, subtract pairwise intersections, add back the triple intersection.
- De Morgan: (A ∪ B)' = A' ∩ B'; (A ∩ B)' = A' ∪ B'. Also A - B = A ∩ B'.
- Cartesian product A × B = {(a,b) : a ∈ A, b ∈ B}; |A × B| = |A|·|B|. Ordered pairs: (a,b) != (b,a) unless a = b.
- Venn diagrams: rectangle = U, overlapping circles = sets; shade the region the expression describes, working inside brackets first.
- Worked example: A = {1,2,3,4}, B = {3,4,5}. A ∪ B = {1,2,3,4,5}; A ∩ B = {3,4}; A - B = {1,2}; B - A = {5}; |A ∪ B| = 4 + 3 - 2 = 5. ✓

<!-- chapter 2: The Real and Complex Number Systems -->
<!-- page lesson_FreshmanNaturalMathematics_7: Natural numbers, mathematical induction, well-ordering -->
- Principle of mathematical induction: to prove P(n) for all n >= n0, (1) base case: prove P(n0); (2) inductive step: assume P(k) true (induction hypothesis) and prove P(k+1). Then P(n) holds for all n >= n0, like falling dominoes.
- Well-ordering axiom: every non-empty set of natural numbers has a least element. It is equivalent to induction and is used e.g. to prove every integer > 1 has a prime divisor.
- Key sums: 1+2+...+n = n(n+1)/2. Sum of squares 1²+...+n² = n(n+1)(2n+1)/6. Sum of cubes = [n(n+1)/2]^2. Sum of first n odd numbers = n^2. Geometric sum a + ar + ... + ar^(n-1) = a(r^n - 1)/(r - 1), r != 1.
- Worked example (induction): Claim 1+...+n = n(n+1)/2. Base n=1: 1 = 1·2/2 ✓. Assume true for k. Then 1+...+k+(k+1) = k(k+1)/2 + (k+1) = (k+1)(k+2)/2, which is the formula at k+1. Done.
- Divisibility inductions work the same way: e.g. 3 divides n³ - n for all n; in the step, (k+1)³-(k+1) = (k³-k) + 3(k²+k), a multiple of 3 plus a multiple of 3.

<!-- page lesson_FreshmanNaturalMathematics_8: Integers and rational numbers -->
- Z is closed under addition, subtraction and multiplication, but not division. Q is closed under all four operations except division by zero. Every rational has a terminating or eventually repeating decimal; irrationals have non-repeating, non-terminating decimals.
- Between any two rationals there is another rational (density): the midpoint (a+b)/2 works. Q is dense in R but has "gaps" (sqrt(2) is missing).
- Worked example: 0.272727... = 27/99 = 3/11. Method: let x = 0.2727..., 100x = 27.2727..., subtract: 99x = 27.
- sqrt(2) is irrational: if sqrt(2) = p/q in lowest terms then p² = 2q², so p is even, p = 2m, then q² = 2m², so q is even too — contradicting lowest terms.

<!-- page lesson_FreshmanNaturalMathematics_9: Real numbers: bounds, supremum, infimum, completeness -->
- Order properties: trichotomy (exactly one of a<b, a=b, a>b); adding the same number preserves inequality; multiplying by a positive preserves it, by a negative reverses it. |x| = x if x >= 0, -x if x < 0; |x| < a (a>0) means -a < x < a; |x| > a means x > a or x < -a. Triangle inequality: |a+b| <= |a| + |b|.
- An upper bound of a set S is a number M with x <= M for all x ∈ S. The least upper bound (supremum, sup S) is the smallest such M. Lower bound and greatest lower bound (infimum, inf S) are mirror images. A maximum is a supremum that belongs to S; a minimum is an infimum in S.
- Examples: S = (2,5] has sup = max = 5, inf = 2 but no minimum. S = {1/n : n ∈ N} has sup = max = 1, inf = 0, no minimum. S = [3, ∞) has inf = min = 3 and no upper bound.
- Completeness property of R: every non-empty set of reals that is bounded above has a supremum in R. This is what Q lacks (e.g. {q ∈ Q : q² < 2} has no rational supremum) and it guarantees sqrt(2), limits, and the Intermediate Value Theorem.
- Archimedean property: for any real x there is a natural number n > x; equivalently 1/n can be made smaller than any positive epsilon.
- Worked example: Solve |x - 3| <= 2: -2 <= x-3 <= 2, so 1 <= x <= 5, i.e. x ∈ [1,5].

<!-- page lesson_FreshmanNaturalMathematics_10: Complex numbers: form, plotting, operations, conjugate -->
- i is defined by i² = -1. A complex number is z = a + bi with a = Re(z), b = Im(z) real. Plot z as the point (a,b) in the Argand plane: horizontal real axis, vertical imaginary axis.
- Equality: a+bi = c+di iff a=c and b=d. Addition/subtraction componentwise. Multiplication: (a+bi)(c+di) = (ac-bd) + (ad+bc)i (use i² = -1).
- Conjugate: z-bar = a - bi (reflect in the real axis). z + z-bar = 2a (real), z - z-bar = 2bi, z·z-bar = a² + b² (real, >= 0).
- Division: multiply top and bottom by the conjugate of the denominator: (a+bi)/(c+di) = (a+bi)(c-di)/(c²+d²).
- Powers of i cycle with period 4: i, -1, -i, 1, i, ... So i^n depends on n mod 4.
- Worked example: (3+2i)(1-4i) = 3 -12i +2i -8i² = 3 -10i +8 = 11 - 10i. And (5+i)/(2-i) = (5+i)(2+i)/5 = (10+5i+2i+i²)/5 = (9+7i)/5.

<!-- page lesson_FreshmanNaturalMathematics_11: Modulus, inverses, argument and polar form -->
- Modulus |z| = sqrt(a²+b²): distance from origin. |z1 z2| = |z1||z2|; |z1/z2| = |z1|/|z2|; |z^n| = |z|^n; triangle inequality |z1+z2| <= |z1|+|z2|.
- Additive inverse of a+bi is -a-bi. Multiplicative inverse (z != 0): 1/z = z-bar/|z|^2 = (a-bi)/(a²+b²).
- Argument arg z = theta, the angle from the positive real axis, with cos theta = a/|z|, sin theta = b/|z| (watch the quadrant; principal value usually in (-pi, pi]).
- Polar (trigonometric) form: z = r(cos theta + i sin theta) = r·cis(theta), r = |z|. Multiply: multiply moduli, add arguments. Divide: divide moduli, subtract arguments.
- De Moivre's theorem: [r(cos theta + i sin theta)]^n = r^n (cos n·theta + i sin n·theta) for integer n.
- Worked example: z = 1 + i has r = sqrt(2), theta = pi/4, so z = sqrt(2)(cos pi/4 + i sin pi/4) and z⁸ = (sqrt(2))⁸ (cos 2pi + i sin 2pi) = 16.

<!-- page lesson_FreshmanNaturalMathematics_12: Extraction of roots of complex numbers -->
- The n distinct n-th roots of z = r(cos theta + i sin theta) are r^(1/n) [cos((theta + 2k·pi)/n) + i sin((theta + 2k·pi)/n)] for k = 0,1,...,n-1. They lie equally spaced on a circle of radius r^(1/n).
- Worked example: Cube roots of 8 = 8(cos 0 + i sin 0): modulus 2, angles 0, 2pi/3, 4pi/3. Roots: 2, 2(cos 120° + i sin 120°) = -1 + sqrt(3)i, and -1 - sqrt(3)i. Check: their sum is 0.
- Square roots of a negative number: sqrt(-9) = ±3i; solutions of x² + 4 = 0 are x = ±2i. Quadratic formula works with complex roots: x² - 2x + 5 = 0 gives x = [2 ± sqrt(4-20)]/2 = 1 ± 2i (conjugate pair).

<!-- chapter 3: Functions -->
<!-- page lesson_FreshmanNaturalMathematics_13: Relations and functions -->
- A relation from A to B is a subset of A × B. A function f: A -> B assigns to each x in the domain A exactly one output f(x) in the codomain B. The range (image) is {f(x) : x ∈ A}, a subset of B.
- Vertical line test: a graph is a function iff every vertical line meets it at most once.
- Domain rules: denominators != 0; even roots need radicand >= 0; logarithms need argument > 0. Unless stated, domain = all reals where the formula works.
- Worked example: f(x) = sqrt(x-2)/(x-5) needs x >= 2 and x != 5: domain [2,5) ∪ (5, ∞).

<!-- page lesson_FreshmanNaturalMathematics_14: Real-valued functions and their properties -->
- Even function: f(-x) = f(x) (graph symmetric about the y-axis), e.g. x², cos x. Odd: f(-x) = -f(x) (symmetric about origin), e.g. x³, sin x. Most functions are neither.
- Increasing on an interval if x1 < x2 implies f(x1) < f(x2); decreasing if the inequality flips. A function can increase on one interval and decrease on another (x² decreases on (-∞,0], increases on [0,∞)).
- Bounded above/below if its values stay under/over some number. Periodic with period T if f(x+T) = f(x) for all x; sin and cos have period 2pi, tan has period pi.
- Composition: (f ∘ g)(x) = f(g(x)) — apply g first. In general f ∘ g != g ∘ f. Domain: x in domain of g with g(x) in domain of f.
- Worked example: f(x) = x², g(x) = x+3. (f∘g)(x) = (x+3)²; (g∘f)(x) = x²+3. At x=1: 16 versus 4.

<!-- page lesson_FreshmanNaturalMathematics_15: Types of functions and inverse functions -->
- One-to-one (injective): different inputs give different outputs; horizontal line test. Onto (surjective): range = codomain. Bijective: both. Only bijective functions (onto their range) have inverses.
- Inverse f⁻¹ undoes f: f^-1(f(x)) = x and f(f^-1(y)) = y. Find it by swapping x and y and solving for y. Graph of f⁻¹ is f reflected in the line y = x; domain and range swap.
- Worked example: f(x) = 2x - 6. y = 2x-6, swap: x = 2y-6, so y = (x+6)/2 = f^-1(x). Check f(5)=4 and f^-1(4)=5 ✓.
- Common families: constant, identity, linear ax+b, quadratic, polynomial, rational, root, absolute value, piecewise, greatest-integer (floor), signum, exponential, logarithmic, trigonometric, hyperbolic.

<!-- page lesson_FreshmanNaturalMathematics_16: Polynomials, zeros, rational functions and graphs -->
- Polynomial: a_n x^n + ... + a_0, degree n (a_n != 0), leading coefficient a_n. End behaviour is decided by the leading term: even degree both ends same way; odd degree opposite ways; sign of a_n flips them.
- Zero/root: c with f(c) = 0, equivalently (x - c) is a factor (factor theorem). Remainder theorem: remainder on dividing f(x) by (x - c) is f(c). A degree-n polynomial has at most n real zeros, exactly n complex zeros counting multiplicity.
- Rational root test: any rational zero p/q in lowest terms has p dividing the constant term and q dividing the leading coefficient.
- For quadratic ax²+bx+c: roots [-b ± sqrt(b²-4ac)]/(2a); discriminant D = b²-4ac: D>0 two real roots, D=0 one repeated, D<0 complex pair. Sum of roots = -b/a, product = c/a. Vertex at x = -b/(2a).
- Rational function f(x) = P(x)/Q(x): vertical asymptotes where Q(x)=0 (and P(x) != 0); holes where both vanish with a common factor; horizontal asymptote from degree comparison (deg P < deg Q: y=0; equal: ratio of leading coefficients; deg P = deg Q + 1: oblique asymptote by division).
- Worked example: f(x) = (x²-4)/(x-2) = x+2 for x != 2: a hole at (2,4), no vertical asymptote. g(x) = (2x²+1)/(x²-1): vertical asymptotes x = ±1, horizontal asymptote y = 2.

<!-- page lesson_FreshmanNaturalMathematics_17: Exponential, logarithmic, trigonometric and hyperbolic functions -->
- Exponential a^x (a>0, a != 1): domain R, range (0,∞), passes through (0,1), horizontal asymptote y=0. a^(x+y) = a^x a^y; (a^x)^y = a^(xy). e ≈ 2.71828 is the natural base; e^x grows faster than any polynomial.
- Logarithm log_a x is the inverse of a^x: log_a x = y iff a^y = x. Domain x>0, range R, vertical asymptote x=0, passes through (1,0). Laws: log(xy)=log x+log y; log(x/y)=log x-log y; log(x^n)=n log x; change of base log_a x = ln x / ln a. ln is log base e; log usually base 10.
- Solving: same base — equate exponents; otherwise take logs of both sides. Watch domains in log equations (arguments must stay positive).
- Trigonometric: sin, cos domain R, range [-1,1], period 2pi; tan period pi, undefined at pi/2 + k·pi. Identities: sin²+cos²=1; tan = sin/cos; sin(2x)=2 sin x cos x; cos(2x)=cos²-sin²=2cos²-1=1-2sin^2. Exact values: sin(pi/6)=1/2, cos(pi/6)=sqrt(3)/2, sin(pi/4)=cos(pi/4)=sqrt(2)/2, sin(pi/3)=sqrt(3)/2, cos(pi/3)=1/2, tan(pi/4)=1.
- Amplitude/period/phase: y = A sin(Bx + C) + D has amplitude |A|, period 2pi/|B|, phase shift -C/B, midline y = D.
- Inverse trig: arcsin domain [-1,1], range [-pi/2, pi/2]; arccos range [0, pi]; arctan range (-pi/2, pi/2).
- Hyperbolic: sinh x = (e^x - e^-x)/2 (odd, domain/range R), cosh x = (e^x + e^-x)/2 (even, range [1,∞), minimum 1 at x=0), tanh x = sinh x / cosh x (range (-1,1)). Identity: cosh² x - sinh² x = 1 (note the minus, unlike trig). sinh 0 = 0, cosh 0 = 1.
- Worked example: Solve 2^(x+1) = 32: 2^(x+1) = 2⁵, so x+1 = 5, x = 4. Solve log_2(x) + log_2(x-2) = 3: log_2[x(x-2)] = 3, x(x-2) = 8, x = 4 or x = -2; reject x = -2 (log undefined), so x = 4.
- Graph transformations: y = f(x) + k shifts up k; y = f(x - h) shifts right h; y = -f(x) reflects in x-axis; y = f(-x) reflects in y-axis; y = a·f(x) stretches vertically by |a|.

<!-- chapter 4: Analytic Geometry -->
<!-- page lesson_FreshmanNaturalMathematics_18: Summary -->
### 4.1 Distance, division of segments, equations of lines
- Distance between (x1,y1) and (x2,y2): sqrt((x2-x1)² + (y2-y1)²). Midpoint: ((x1+x2)/2, (y1+y2)/2).
- Section formula: point dividing P1P2 in ratio m:n (from P1) is ((n·x1 + m·x2)/(m+n), (n·y1 + m·y2)/(m+n)). Midpoint is m = n.
- Slope m = (y2-y1)/(x2-x1) = tan(theta), theta the inclination. Parallel lines: equal slopes. Perpendicular: m1·m2 = -1 (slopes negative reciprocals). Horizontal line slope 0; vertical line slope undefined.
- Line forms: slope-intercept y = mx + c; point-slope y - y1 = m(x - x1); two-point form; intercept form x/a + y/b = 1; general form ax + by + c = 0 with slope -a/b.
- Distance from point (x0,y0) to line ax+by+c=0: |a·x0 + b·y0 + c| / sqrt(a²+b²). Distance between parallel lines ax+by+c1=0 and ax+by+c2=0: |c1-c2|/sqrt(a²+b²).
- Angle between lines: tan(theta) = |(m1-m2)/(1+m1·m2)|.
- Worked example: Distance from (1,2) to 3x + 4y - 10 = 0 is |3+8-10|/5 = 1/5. Line through (2,3) with slope -1/2: y - 3 = -(1/2)(x - 2), i.e. x + 2y = 8.

### 4.2 Circles
- Circle: set of points at fixed distance r (radius) from a centre (h,k). Equation (x-h)² + (y-k)² = r^2. Expand: x² + y² + Dx + Ey + F = 0 with centre (-D/2, -E/2) and r = sqrt((D²+E²)/4 - F) (needs the inside positive).
- Complete the square to read off centre and radius. Tangent at a point on the circle is perpendicular to the radius to that point. A line meets a circle in 0, 1 (tangent) or 2 points according as its distance from the centre is >, =, < r.
- Worked example: x² + y² - 6x + 4y - 12 = 0 -> (x-3)² + (y+2)² = 12 + 9 + 4 = 25. Centre (3,-2), radius 5.

### 4.3 Parabolas
- Parabola: points equidistant from a focus and a directrix. Standard forms (vertex at origin): y² = 4ax (opens right if a>0, left if a<0; focus (a,0), directrix x = -a, axis y=0); x² = 4ay (opens up/down; focus (0,a), directrix y = -a). Latus rectum length = |4a|.
- Shifted vertex (h,k): (y-k)² = 4a(x-h) or (x-h)² = 4a(y-k). Eccentricity e = 1 for every parabola.
- Worked example: y² = 12x: 4a = 12, a = 3. Focus (3,0), directrix x = -3, latus rectum 12. Point (3,6) is on it since 36 = 36 ✓, and its distance to focus is 6, to directrix 3-(-3)=6 ✓.

### 4.4 Ellipses
- Ellipse: points whose distances to two foci sum to a constant 2a. Standard form x^2/a² + y^2/b² = 1 (centre origin). If a > b: major axis horizontal, vertices (±a,0), minor endpoints (0,±b), foci (±c,0) with c² = a² - b^2. If b > a, swap roles. Eccentricity e = c/a, 0 <= e < 1. Directrices x = ±a/e (a>b case). Latus rectum = 2b^2/a.
- Shifted: (x-h)^2/a² + (y-k)^2/b² = 1, centre (h,k).
- Worked example: x^2/25 + y^2/9 = 1: a=5, b=3, c=sqrt(25-9)=4. Vertices (±5,0), foci (±4,0), e=4/5, major axis length 10, minor 6. Point (5,0): distances to foci 1 and 9, sum 10 = 2a ✓.

### 4.5 Hyperbolas
- Hyperbola: points whose distances to two foci differ by a constant 2a. Standard form x^2/a² - y^2/b² = 1: transverse axis horizontal, vertices (±a,0), foci (±c,0) with c² = a² + b² (plus sign — opposite of ellipse), asymptotes y = ±(b/a)x, eccentricity e = c/a > 1. The form y^2/a² - x^2/b² = 1 opens up/down with asymptotes y = ±(a/b)x.
- Conjugate axis length 2b; latus rectum 2b^2/a. Rectangular hyperbola: a = b, asymptotes perpendicular, e = sqrt(2).
- Worked example: x^2/9 - y^2/16 = 1: a=3, b=4, c=5. Vertices (±3,0), foci (±5,0), asymptotes y = ±(4/3)x, e = 5/3.

### 4.6 General second-degree equation and rotation of axes
- General conic: Ax² + Bxy + Cy² + Dx + Ey + F = 0. The discriminant B² - 4AC decides the type (for a non-degenerate conic): negative = ellipse (circle if also A = C and B = 0), zero = parabola, positive = hyperbola.
- The Bxy term means the axes of the conic are rotated relative to the coordinate axes. Rotating axes by theta with tan(2·theta) = B/(A - C) removes the xy term: x = x'cos(theta) - y'sin(theta), y = x'sin(theta) + y'cos(theta).
- Worked example: x² + 4xy + y² = 1: B² - 4AC = 16 - 4 = 12 > 0, hyperbola. x² - 4x + 4y = 0: B²-4AC = 0, parabola. 4x² + 9y² = 36: negative, ellipse (x^2/9 + y^2/4 = 1).

<!-- chapter 5: Vectors and Vector Spaces -->
<!-- page lesson_FreshmanNaturalMathematics_19: Summary -->
### 5.1 Scalars and vectors in R² and R³; addition and scalar multiplication
- Scalar: magnitude only (temperature, mass, speed). Vector: magnitude and direction (displacement, velocity, force). Components: u = (u1,u2) in R², u = (u1,u2,u3) in R³, also u = u1 i + u2 j + u3 k with i=(1,0,0), j=(0,1,0), k=(0,0,1).
- Vector from P to Q is Q - P. Equal vectors have equal components. Position vector starts at the origin. Zero vector (0,0,0) has magnitude 0 and no definite direction; it is parallel to every vector.
- Add/subtract componentwise; scalar multiple c·u multiplies each component. |c·u| = |c|·|u|; negative c reverses direction. Parallel (collinear): one is a scalar multiple of the other.
- Properties: u+v = v+u; (u+v)+w = u+(v+w); u+0 = u; u+(-u) = 0; c(u+v) = cu+cv; (c+d)u = cu+du; 1u = u. Triangle and parallelogram laws picture addition.
- Worked example: u = (-1,0,1), v = (2,-1,5): u+v = (1,-1,6); v - 2u = (2+2, -1-0, 5-2) = (4,-1,3).

### 5.2 Magnitude, dot product, angle, projection, direction cosines
- Magnitude |u| = sqrt(u1²+u2²+u3²). Unit vector in direction of u (u != 0): u/|u|. Distance between points = magnitude of difference vector.
- Dot product u·v = u1v1+u2v2+u3v3 = |u||v|cos(theta), theta in [0, pi] the angle between them. So cos(theta) = (u·v)/(|u||v|). Orthogonal iff u·v = 0; acute angle iff u·v > 0; obtuse iff u·v < 0.
- Properties: u·v = v·u; u·(v+w) = u·v+u·w; (cu)·v = c(u·v); u·u = |u|^2. Pythagoras: u,v orthogonal implies |u+v|^2 = |u|^2+|v|^2.
- Projection of u onto v: proj_v(u) = ((u·v)/(v·v)) v. Scalar component (signed length) = (u·v)/|v|.
- Direction angles alpha, beta, gamma with the positive x, y, z axes: cos(alpha)=u1/|u|, cos(beta)=u2/|u|, cos(gamma)=u3/|u| (direction cosines); cos^2(alpha)+cos^2(beta)+cos^2(gamma) = 1.
- Worked example: u=(1,2,2), v=(2,-1,2): u·v = 2-2+4 = 4, |u|=|v|=3, cos(theta)=4/9. Projection of (2,3) onto (1,0) is (2,0).

### 5.3 Cross product and triple products
- u × v = (u2v3-u3v2, u3v1-u1v3, u1v2-u2v1) (determinant with i,j,k in the first row). It is perpendicular to both u and v (right-hand rule); v × u = -(u × v); u × u = 0. i×j=k, j×k=i, k×i=j; reversed order gives the negative. Cross product is only for R^3.
- |u × v| = |u||v|sin(theta) = area of parallelogram on u,v; triangle area is half. Parallel iff u × v = 0. Also |u×v|^2 = |u|^2|v|^2 - (u·v)^2.
- Scalar triple product u·(v×w) = determinant of the three rows. Absolute value = volume of parallelepiped on u,v,w. Zero iff the three are coplanar.
- Worked example: u=(1,2,0), v=(0,1,3): u×v = (2·3-0·1, 0·0-1·3, 1·1-2·0) = (6,-3,1). Check: (6,-3,1)·u = 6-6+0 = 0 ✓.

### 5.4 Lines and planes in R³; distances
- Line through point r0 with direction d: r = r0 + t·d (parametric: x=x0+at, y=y0+bt, z=z0+ct). Symmetric form (x-x0)/a = (y-y0)/b = (z-z0)/c when a,b,c are nonzero; if a component is 0, that coordinate is constant.
- Plane with normal n=(a,b,c) through (x0,y0,z0): a(x-x0)+b(y-y0)+c(z-z0) = 0, i.e. ax+by+cz = d. Through three points: n = (P1-P0) × (P2-P0).
- Distance point (x0,y0,z0) to plane ax+by+cz=d: |ax0+by0+cz0-d|/sqrt(a²+b²+c²). Distance point P1 to line (point P0, direction v): |v × (P1-P0)|/|v|. Distance between parallel planes: make normals equal, then |d1-d2|/|n|.
- Worked example: Plane through origin with normal (2,3,6): 2x+3y+6z=0. Distance from origin to 2x+3y+6z=14 is 14/sqrt(4+9+36) = 14/7 = 2.

### 5.5 Vector spaces, subspaces, dependence, basis and dimension
- A vector space over a field F (usually R) is a set closed under addition and scalar multiplication satisfying: commutativity, associativity, zero vector, negatives, a(bu)=(ab)u, a(u+v)=au+av, (a+b)u=au+bu, 1u=u. Examples: R^n, polynomials of degree <= n, m×n matrices, continuous functions, solution set of Ax=0.
- Subspace test: non-empty subset containing 0 and closed under addition and scalar multiplication (equivalently closed under all linear combinations). {(x,y,z): x+y+z=0} is a subspace; {(x,y): x+y=1} is not (no zero vector).
- Linear combination c1v1+...+cnvn; span = all combinations. Independent: c1v1+...+cnvn=0 forces all ci=0. Dependent: some non-trivial combination is 0. Any set containing 0 is dependent; more vectors than the dimension is dependent; two vectors dependent iff one is a multiple of the other.
- Basis: independent set that spans. Dimension: number of basis vectors (same for every basis). dim R^n = n; dim P_n = n+1; dim of m×n matrices = mn. Coordinates of v in a basis are unique.
- Worked example: (5,1) = 3(1,1) + 2(1,-1), so coordinates in basis {(1,1),(1,-1)} are (3,2).

<!-- chapter 6: Matrices and Determinants -->
<!-- page lesson_FreshmanNaturalMathematics_20: Summary -->
### 6.1 Matrices and basic operations; product and transpose
- Matrix: rectangular array, m rows, n columns, size m×n; entry a_ij is row i, column j. Types: row, column, zero, square, diagonal, identity I, upper/lower triangular, symmetric (A^T = A), skew-symmetric (A^T = -A, diagonal zeros).
- Add/subtract and scalar-multiply entrywise; addition needs equal sizes. Product AB needs (columns of A) = (rows of B); (AB)_ij = row i of A dot column j of B; result m×p from m×n times n×p.
- Properties: associative and distributive, AI = IA = A, but AB != BA in general; AB = 0 does not force A = 0 or B = 0. Transpose: (A^T)_ij = a_ji; (A+B)^T = A^T+B^T; (AB)^T = B^T A^T; (A^T)^T = A. Trace = sum of diagonal entries.
- Worked example: A=[1,2;3,4], B=[0,1;1,0]: AB=[2,1;4,3] but BA=[3,4;1,2]. Order matters.

### 6.2 Elementary row operations, echelon form and rank
- Row operations: swap rows; multiply a row by a non-zero number; add a multiple of one row to another. They never change the solution set of a system. Matrices related this way are row-equivalent.
- Row echelon form: zero rows at the bottom; leading entry of each non-zero row is to the right of the one above (leading 1s in the module's convention). Reduced form: each leading 1 is the only non-zero entry in its column.
- Gaussian elimination: augmented matrix -> echelon form -> back substitution. Gauss-Jordan: -> reduced form, read off the solution.
- Rank: number of non-zero rows in echelon form = max number of independent rows = max number of independent columns. Rank <= min(m,n). Square n×n matrix has rank n iff invertible iff determinant non-zero.
- Worked example: [1,2;2,4] has rank 1 (row 2 = 2 × row 1); [1,0;0,1] has rank 2.

### 6.3 Determinants and their properties
- 2×2: det[a,b;c,d] = ad - bc. 3×3: cofactor expansion along any row or column. Minor M_ij deletes row i, column j; cofactor C_ij = (-1)^(i+j) M_ij. Triangular/diagonal determinant = product of diagonal.
- Properties: det(AB) = det A · det B; det(A^T) = det A; det(kA) = k^n det A (n×n); swap two rows/columns flips sign; multiply a row by k multiplies det by k; adding a multiple of one row to another leaves det unchanged; equal or proportional rows, or a zero row, give det = 0.
- Worked example: det[2,3;1,4] = 8-3 = 5. det of upper triangular [1,2,0;0,3,1;0,0,2] = 1·3·2 = 6.

### 6.4 Inverse of a matrix
- A is invertible (non-singular) iff some A⁻¹ has AA⁻¹ = A^-1A = I, iff det A != 0. Singular means det = 0, no inverse.
- 2×2: A⁻¹ = (1/(ad-bc)) [d,-b;-c,a]. General: A⁻¹ = adj(A)/det A, adj = transpose of cofactor matrix. Or row-reduce [A|I] to [I|A⁻¹].
- (AB)⁻¹ = B⁻¹ A⁻¹ (reverse order); (A⁻¹)⁻¹ = A; det(A⁻¹) = 1/det A; (A^T)⁻¹ = (A⁻¹)^T.
- Worked example: A=[2,1;1,1], det=1, A⁻¹=[1,-1;-1,2]. Check AA⁻¹ = [1,0;0,1] ✓.

### 6.5 Systems of linear equations
- System Ax = b. Homogeneous if b = 0: always has x = 0; non-trivial solutions iff rank A < number of unknowns. Consistent = at least one solution; inconsistent = none.
- Rank test: rank A < rank[A|b] -> no solution. Equal ranks = n unknowns -> unique solution. Equal ranks < n -> infinitely many (free variables).
- Methods: Gaussian elimination (always works); inverse method x = A⁻¹ b (square, det != 0); Cramer's rule x_i = det(A_i)/det(A), A_i = A with column i replaced by b.
- Worked example: 2x + y = 5, x - y = 1. Add: 3x = 6, x = 2, y = 1.

### 6.6 Eigenvalues and eigenvectors
- Ax = lambda·x with x != 0: lambda is an eigenvalue, x an eigenvector (direction unchanged, scaled by lambda). Find lambda from the characteristic equation det(A - lambda I) = 0; for each lambda solve (A - lambda I)x = 0.
- Triangular matrix: eigenvalues are the diagonal entries. Trace = sum of eigenvalues; determinant = product of eigenvalues.
- Worked example: A=[3,1;0,2] has eigenvalues 3 and 2. For lambda=2: [1,1;0,0]x=0 gives x+y=0, eigenvector (1,-1).

<!-- chapter 7: Limits and Continuity -->
<!-- page lesson_FreshmanNaturalMathematics_21: Summary -->
### 7.1 Definition of limit and basic limit theorems
- lim(x->a) f(x) = L means f(x) gets arbitrarily close to L as x approaches a (x != a). Formally: for every epsilon > 0 there is delta > 0 such that 0 < |x-a| < delta implies |f(x)-L| < epsilon. The value f(a), if it exists, does not affect the limit.
- Two-sided limit exists iff left-hand and right-hand limits exist and are equal.
- Limit laws (when the separate limits exist): limit of sum/difference/product/quotient (denominator limit != 0), constant multiple, power, and root. Polynomials and rational functions (denominator non-zero at a): just substitute.
- Standard limits: sin(x)/x -> 1; (1-cos x)/x² -> 1/2; (e^x - 1)/x -> 1; ln(1+x)/x -> 1; (1 + x/n)^n type limits give e. Scaled versions: sin(ax)/x -> a.
- Techniques for 0/0: factor and cancel, rationalize with conjugate, common denominator, standard limits. Never cancel a factor that is still zero after cancelling — recheck.
- Worked example: lim(x->2) (x²-4)/(x-2) = lim (x+2) = 4. lim(x->0) sin(5x)/x = 5.

### 7.2 Infinite limits, limits at infinity and asymptotes
- lim(x->a) f(x) = ∞ means f grows without bound near a (vertical asymptote x = a, usually where a denominator vanishes and numerator does not). Sign depends on the side: check left and right separately.
- Limits at infinity for rational functions: compare degrees. deg num < deg den: limit 0. Equal: ratio of leading coefficients. deg num > deg den: ±∞ (sign from leading terms). Horizontal asymptote y = L when lim(x->±∞) f(x) = L.
- e^x -> ∞ as x -> ∞ and -> 0 as x -> -∞; ln x -> ∞ slowly; polynomials dominate logs, exponentials dominate polynomials.
- Worked example: lim(x->∞) (3x²+1)/(x²-5) = 3 (divide top and bottom by x²). lim(x->2+) 1/(x-2) = +∞; from the left, -∞.

### 7.3 Continuity, one-sided continuity, Intermediate Value Theorem
- f is continuous at a iff (1) f(a) defined, (2) lim(x->a) f(x) exists, (3) limit = f(a). Continuous on [a,b]: continuous inside, right-continuous at a, left-continuous at b.
- Polynomials, sin, cos, e^x are continuous everywhere; rational functions where denominator != 0; ln x for x > 0; sqrt(x) for x >= 0. Sums/products/quotients (denominator non-zero) and compositions of continuous functions are continuous.
- Removable discontinuity: limit exists but f(a) missing/wrong (a hole — redefine f(a)). Jump: left and right limits differ. Infinite: vertical asymptote.
- Intermediate Value Theorem: f continuous on [a,b], M between f(a) and f(b), then some c in (a,b) has f(c) = M. In particular a sign change guarantees a root.
- Worked example: f(x) = (x²-9)/(x-3) for x != 3, f(3) = k. Limit at 3 is 6, so continuity needs k = 6.

<!-- chapter 8: Derivatives and Applications -->
<!-- page lesson_FreshmanNaturalMathematics_22: Summary -->
### 8.1 Definition and basic rules of differentiation
- f'(a) = lim(h->0) [f(a+h)-f(a)]/h = slope of tangent at (a, f(a)) = instantaneous rate of change. Tangent line: y - f(a) = f'(a)(x - a). Normal slope = -1/f'(a) (when f'(a) != 0).
- Differentiable at a implies continuous at a; continuous does not imply differentiable (corner |x| at 0, cusp, vertical tangent).
- Rules: (x^n)' = n·x^(n-1); (c)' = 0; (cf)' = c f'; sum/difference termwise; product (fg)' = f'g + fg'; quotient (f/g)' = (f'g - fg')/g²; chain: [f(g(x))]' = f'(g(x))·g'(x) (outer derivative at inner, times inner derivative).
- Worked example: f(x) = x³ - 4x: f'(x) = 3x² - 4; slope at x=2 is 8; tangent there: y - 0 = 8(x-2) since f(2)=0.

### 8.2 Derivatives of trig, exponential, log, inverse and hyperbolic functions
- (sin x)' = cos x; (cos x)' = -sin x; (tan x)' = sec² x; (sec x)' = sec x tan x; (csc x)' = -csc x cot x; (cot x)' = -csc² x. Always chain-rule the inside.
- (e^x)' = e^x; (a^x)' = a^x ln a; (ln x)' = 1/x; (log_a x)' = 1/(x ln a); (ln|u|)' = u'/u.
- (arcsin x)' = 1/sqrt(1-x²); (arccos x)' = -1/sqrt(1-x²); (arctan x)' = 1/(1+x²).
- (sinh x)' = cosh x; (cosh x)' = sinh x; (tanh x)' = sech² x = 1/cosh² x. (Note: no minus sign for cosh, unlike cos.)
- Implicit differentiation: differentiate both sides w.r.t. x, treating y as a function of x (every y-term gets a y' factor), then solve for y'. Logarithmic differentiation helps for x^x type functions.
- Worked example: x² + y² = 25: 2x + 2y·y' = 0, y' = -x/y. At (3,4): slope -3/4.

### 8.3 Applications: related rates, extrema, Mean Value Theorem, curve sketching
- Related rates: name variables, write the relating equation, differentiate w.r.t. t, substitute known values/rates, solve. E.g. circle A = pi r² gives dA/dt = 2 pi r dr/dt.
- Critical numbers: f'(c) = 0 or f' undefined (c in domain). Absolute extrema on [a,b]: compare f at critical numbers and endpoints (Extreme Value Theorem: continuous on closed interval attains max and min).
- First derivative test: f' + to - = local max; - to + = local min. Second derivative test: f'(c)=0 and f''(c)<0 max, f''(c)>0 min, =0 inconclusive. Concave up where f''>0, down where f''<0; inflection point where concavity changes.
- Rolle's theorem: f continuous [a,b], differentiable (a,b), f(a)=f(b) -> some c with f'(c)=0. Mean Value Theorem: some c with f'(c) = [f(b)-f(a)]/(b-a). Consequences: f' = 0 everywhere -> f constant; f' > 0 -> increasing.
- L'Hôpital's rule: for 0/0 or ∞/∞ limits, lim f/g = lim f'/g' (when the latter exists). Reapply if still indeterminate; rewrite products/differences as quotients first.
- Curve sketching checklist: domain, intercepts, symmetry, asymptotes, f' sign (increase/decrease, extrema), f'' sign (concavity, inflection), key points, sketch.
- Optimization: write quantity as function of one variable using the constraint, differentiate, test critical points/endpoints, answer in context with units.
- Worked example: f(x) = x³ - 3x: f'(x) = 3x²-3 = 0 at x = ±1. f''=6x: at x=-1, f''<0 local max f(-1)=2; at x=1 local min f(1)=-2; inflection at (0,0).

<!-- chapter 9: Integrals and Applications -->
<!-- page lesson_FreshmanNaturalMathematics_23: Summary -->
### 9.1 Indefinite integrals and techniques of integration
- Antiderivative: F' = f. Indefinite integral ∫f(x)dx = F(x) + C (C arbitrary constant — never forget it). ∫x^n dx = x^(n+1)/(n+1) + C for n != -1; ∫(1/x)dx = ln|x| + C; ∫e^x dx = e^x + C; ∫sin x dx = -cos x + C; ∫cos x dx = sin x + C; ∫sec² x dx = tan x + C; ∫a^x dx = a^x/ln a + C.
- Substitution (reverse chain rule): let u = inside function, du = its derivative dx; rewrite fully in u, integrate, substitute back. Look for a function times its derivative.
- Integration by parts (reverse product rule): ∫u dv = uv - ∫v du. Choose u by LIATE order (Log, Inverse trig, Algebraic, Trig, Exponential) — earlier = u.
- Partial fractions: proper rational function with factored denominator splits into simple pieces: linear factor A/(x-a); repeated factor also B/(x-a)²; irreducible quadratic (Ax+B)/(x²+bx+c). If improper (deg num >= deg den), do polynomial long division first.
- Trig integrals: use identities (sin² = (1-cos2x)/2 etc.); save one factor when a power is odd. Trig substitution: sqrt(a²-x²) -> x = a sin(theta); sqrt(a²+x²) -> x = a tan(theta); sqrt(x²-a²) -> x = a sec(theta).
- Inverse trig forms: ∫dx/sqrt(1-x²) = arcsin x + C; ∫dx/(1+x²) = arctan x + C; ∫dx/(x sqrt(x²-1)) = arcsec|x| + C. Complete the square to reach these forms.
- Check any antiderivative by differentiating it.
- Worked example: ∫2x(x²+1)³ dx: u = x²+1, du = 2x dx, integral = ∫u³ du = (x²+1)^4/4 + C. ∫x e^x dx = x e^x - e^x + C (parts, u=x).

### 9.2 Definite integrals, properties, Fundamental Theorem
- Definite integral ∫_a^b f(x)dx = signed area (above x-axis positive, below negative). Properties: ∫_a^a = 0; swapping limits flips sign; ∫_a^b + ∫_b^c = ∫_a^c; constants factor out; sums split; if f >= 0 on [a,b] the integral is >= 0.
- FTC Part 1: d/dx ∫_a^x f(t)dt = f(x) (with chain rule if the top limit is a function of x). FTC Part 2: ∫_a^b f(x)dx = F(b) - F(a) for any antiderivative F.
- Average value of f on [a,b]: (1/(b-a)) ∫_a^b f(x)dx.
- Worked example: ∫_0² (3x²+1)dx = [x³+x]_0² = 8+2 = 10. Average value on [0,2] is 10/2 = 5.

### 9.3 Improper integrals
- Infinite limit or infinite discontinuity: replace by a limit, e.g. ∫_1^∞ f = lim(T->∞) ∫_1^T f. Convergent if the limit is a finite number, divergent otherwise.
- Benchmark: ∫_1^∞ dx/x^p converges iff p > 1 (value 1/(p-1)); ∫_0¹ dx/x^p converges iff p < 1. ∫_0^∞ e^-x dx = 1.
- Worked example: ∫_1^∞ dx/x² = lim(T->∞) [-1/x]_1^T = lim (1 - 1/T) = 1, convergent. ∫_1^∞ dx/x = lim ln T = ∞, divergent.

### 9.4 Applications of integrals
- Area under f >= 0: ∫_a^b f dx. Between curves: ∫_a^b (top - bottom) dx; find intersections for limits. W.r.t. y: ∫ (right - left) dy.
- Volume by disks about x-axis: V = pi ∫_a^b [f(x)]² dx. Washers: pi ∫ (outer² - inner²) dx. Known cross-section area A(x): V = ∫ A(x) dx. Cylindrical shells about y-axis: V = 2pi ∫ x·f(x) dx.
- Arc length: L = ∫_a^b sqrt(1 + [f'(x)]²) dx. Surface area of revolution about x-axis: S = 2pi ∫_a^b f(x) sqrt(1+[f'(x)]²) dx.
- Worked example: Area between y=x and y=x² on [0,1]: ∫_0¹ (x-x²)dx = 1/2 - 1/3 = 1/6. Revolving y=x (0<=x<=3) about x-axis: V = pi ∫_0³ x² dx = 9pi.

### Exam strategy
- Logic/sets: truth tables row by row; contrapositive is the only free equivalent; Venn-shade inside brackets first; |A∪B| subtracts the overlap once.
- Numbers: induction needs base + step, both written; sup/inf may not belong to the set, max/min must; complex division always uses the conjugate.
- Functions: domain first (denominator, root, log); inverse only if one-to-one; log equations: reject roots outside the domain.
- Conics: complete the square; ellipse c² = a²-b² but hyperbola c² = a²+b²; B²-4AC sign classifies.
- Vectors/matrices (supplementary): dot for angle/orthogonal, cross for perpendicular/area, triple for volume; check matrix sizes before multiplying; det != 0 decides inverse, unique solution, independence.
- Calculus (supplementary): limits — substitute, factor, rationalize, standard limits; derivatives — name outer and inner functions; integrals — simplify, substitute, parts, partial fractions, then differentiate to check.
