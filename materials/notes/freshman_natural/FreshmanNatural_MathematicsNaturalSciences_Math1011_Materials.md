# Mathematics for Natural Sciences (Math1011) — Freshman Natural Materials

## How to use this file, and an important source note

Simple notes first, then 500 flashcards, then 750 MCQs. Work each example with pen and paper before reading its last step.

The official Ethiopian Ministry of Science and Higher Education (MOSHE, September 2019) module *Mathematics for Natural Sciences* has four chapters: (1) Propositional Logic and Set Theory, (2) The Real and Complex Number Systems, (3) Functions, and (4) Analytic Geometry. Parts I–IV below follow that module.

The Temhro supplementary sequence supplied for this course, `freshman_nat_maths.md`, actually contains different material: vectors and vector spaces, matrices and determinants, limits and continuity, derivatives, and integrals (the Applied Mathematics I sequence). So that nothing in either source is lost, Parts V–IX cover every topic in that supplementary sequence as well, clearly labelled "(supplementary)". If your university follows the MOSHE module, Parts I–IV are your Math1011 exam core and Parts V–IX are a head start on the next course. All wording, examples and questions here are original.

Notation: `sqrt(x)` is the square root, `x^2` is x squared, `!=` means not equal, `<=`/`>=` mean less/greater than or equal, `R` is the real numbers, `Z` integers, `Q` rationals, `N` natural numbers, `C` complex numbers. Angles are in radians unless degrees are stated.

## Notes

### Part I — Chapter 1: Propositional Logic and Set Theory

#### 1.1 Propositions and logical connectives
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

#### 1.2 Compound propositions, tautology and contradiction
- Build truth tables column by column, innermost brackets first. With n different propositions there are 2^n rows.
- A tautology is true in every row, e.g. p ∨ (not p), and (p -> q) <-> ((not q) -> (not p)).
- A contradiction is false in every row, e.g. p ∧ (not p). A proposition that is neither is a contingency.
- Two propositions are logically equivalent when they have identical truth tables, e.g. not(p ∧ q) ≡ (not p) ∨ (not q) and not(p ∨ q) ≡ (not p) ∧ (not q) (De Morgan's laws). Also not(p -> q) ≡ p ∧ (not q).
- Worked example: not(p -> q) with p=T, q=F gives not F = T, and p ∧ (not q) = T ∧ T = T. The other three rows give F for both, so they are equivalent.

#### 1.3 Open propositions and quantifiers
- An open proposition p(x) has a truth set: the values of x making it true. Example: p(x): x^2 = 9 over R has truth set {-3, 3}.
- Universal quantifier ∀ ("for all"): ∀x p(x) is true when p(x) holds for every x in the universe. Existential quantifier ∃ ("there exists"): ∃x p(x) is true when at least one x works. ∃! means exactly one.
- Negations swap the quantifier: not(∀x p(x)) ≡ ∃x (not p(x)); not(∃x p(x)) ≡ ∀x (not p(x)).
- Worked example: Over R, ∀x (x^2 >= 0) is true; ∃x (x^2 = -1) is false; ∃x (x^2 = 2) is true (x = sqrt(2)). Negation of "every student passed" is "some student did not pass", not "no student passed".
- Order of quantifiers matters: ∀x ∃y (y > x) is true over R, but ∃y ∀x (y > x) is false (no largest real number).

#### 1.4 Arguments and validity
- An argument is premises p1, ..., pn and a conclusion q. It is valid when (p1 ∧ ... ∧ pn) -> q is a tautology: true premises can never give a false conclusion. Validity is about form, not about whether the premises are actually true.
- Modus ponens: p -> q, p, therefore q. Modus tollens: p -> q, not q, therefore not p. Hypothetical syllogism: p -> q, q -> r, therefore p -> r. Disjunctive syllogism: p ∨ q, not p, therefore q.
- Fallacies: affirming the consequent (p -> q, q, therefore p) and denying the antecedent (p -> q, not p, therefore not q) are invalid.
- Worked example: "If it rains, the ground is wet. The ground is wet. Therefore it rained." Invalid: a sprinkler could wet the ground (affirming the consequent).
- Direct proof assumes p and derives q. Proof by contrapositive proves (not q) -> (not p). Proof by contradiction assumes p and not q and derives an impossibility. A counterexample disproves a ∀ statement with one failing case.

#### 1.5 Set theory: concept and description of sets
- A set is a well-defined collection of distinct objects (elements/members). a ∈ A means a is in A; a ∉ A means it is not. Order and repetition do not matter: {1,2,2,3} = {3,2,1}.
- Roster (listing) form: {2,4,6,8}. Set-builder form: {x ∈ N : x is even and x < 10}. The universal set U contains everything under discussion; the empty set ∅ = {} has no elements.
- A ⊆ B (subset): every element of A is in B. A ⊂ B (proper subset): A ⊆ B and A != B. ∅ is a subset of every set; every set is a subset of itself. A = B iff A ⊆ B and B ⊆ A.
- Cardinality |A| (or n(A)) is the number of elements. A set with n elements has 2^n subsets and 2^n - 1 proper subsets; the power set P(A) is the set of all subsets, so |P(A)| = 2^n.
- Number sets: N = {1,2,3,...} ⊂ Z = {...,-1,0,1,...} ⊂ Q = {p/q : p,q ∈ Z, q != 0} ⊂ R. Irrationals are reals that are not rational, e.g. sqrt(2), pi, e.
- Worked example: A = {1,2,3} has 2^3 = 8 subsets: ∅, {1},{2},{3},{1,2},{1,3},{2,3},{1,2,3}.

#### 1.6 Set operations and Venn diagrams
- Union A ∪ B: in A or B (or both). Intersection A ∩ B: in both. Difference A - B (A \ B): in A but not B. Complement A' = U - A: in U but not A. Symmetric difference A Δ B = (A-B) ∪ (B-A): in exactly one.
- A and B are disjoint when A ∩ B = ∅.
- Counting: |A ∪ B| = |A| + |B| - |A ∩ B|. For three sets add singles, subtract pairwise intersections, add back the triple intersection.
- De Morgan: (A ∪ B)' = A' ∩ B'; (A ∩ B)' = A' ∪ B'. Also A - B = A ∩ B'.
- Cartesian product A × B = {(a,b) : a ∈ A, b ∈ B}; |A × B| = |A|·|B|. Ordered pairs: (a,b) != (b,a) unless a = b.
- Venn diagrams: rectangle = U, overlapping circles = sets; shade the region the expression describes, working inside brackets first.
- Worked example: A = {1,2,3,4}, B = {3,4,5}. A ∪ B = {1,2,3,4,5}; A ∩ B = {3,4}; A - B = {1,2}; B - A = {5}; |A ∪ B| = 4 + 3 - 2 = 5. ✓

### Part II — Chapter 2: The Real and Complex Number Systems

#### 2.1 Natural numbers, mathematical induction, well-ordering
- Principle of mathematical induction: to prove P(n) for all n >= n0, (1) base case: prove P(n0); (2) inductive step: assume P(k) true (induction hypothesis) and prove P(k+1). Then P(n) holds for all n >= n0, like falling dominoes.
- Well-ordering axiom: every non-empty set of natural numbers has a least element. It is equivalent to induction and is used e.g. to prove every integer > 1 has a prime divisor.
- Key sums: 1+2+...+n = n(n+1)/2. Sum of squares 1^2+...+n^2 = n(n+1)(2n+1)/6. Sum of cubes = [n(n+1)/2]^2. Sum of first n odd numbers = n^2. Geometric sum a + ar + ... + ar^(n-1) = a(r^n - 1)/(r - 1), r != 1.
- Worked example (induction): Claim 1+...+n = n(n+1)/2. Base n=1: 1 = 1·2/2 ✓. Assume true for k. Then 1+...+k+(k+1) = k(k+1)/2 + (k+1) = (k+1)(k+2)/2, which is the formula at k+1. Done.
- Divisibility inductions work the same way: e.g. 3 divides n^3 - n for all n; in the step, (k+1)^3-(k+1) = (k^3-k) + 3(k^2+k), a multiple of 3 plus a multiple of 3.

#### 2.2 Integers and rational numbers
- Z is closed under addition, subtraction and multiplication, but not division. Q is closed under all four operations except division by zero. Every rational has a terminating or eventually repeating decimal; irrationals have non-repeating, non-terminating decimals.
- Between any two rationals there is another rational (density): the midpoint (a+b)/2 works. Q is dense in R but has "gaps" (sqrt(2) is missing).
- Worked example: 0.272727... = 27/99 = 3/11. Method: let x = 0.2727..., 100x = 27.2727..., subtract: 99x = 27.
- sqrt(2) is irrational: if sqrt(2) = p/q in lowest terms then p^2 = 2q^2, so p is even, p = 2m, then q^2 = 2m^2, so q is even too — contradicting lowest terms.

#### 2.3 Real numbers: bounds, supremum, infimum, completeness
- Order properties: trichotomy (exactly one of a<b, a=b, a>b); adding the same number preserves inequality; multiplying by a positive preserves it, by a negative reverses it. |x| = x if x >= 0, -x if x < 0; |x| < a (a>0) means -a < x < a; |x| > a means x > a or x < -a. Triangle inequality: |a+b| <= |a| + |b|.
- An upper bound of a set S is a number M with x <= M for all x ∈ S. The least upper bound (supremum, sup S) is the smallest such M. Lower bound and greatest lower bound (infimum, inf S) are mirror images. A maximum is a supremum that belongs to S; a minimum is an infimum in S.
- Examples: S = (2,5] has sup = max = 5, inf = 2 but no minimum. S = {1/n : n ∈ N} has sup = max = 1, inf = 0, no minimum. S = [3, ∞) has inf = min = 3 and no upper bound.
- Completeness property of R: every non-empty set of reals that is bounded above has a supremum in R. This is what Q lacks (e.g. {q ∈ Q : q^2 < 2} has no rational supremum) and it guarantees sqrt(2), limits, and the Intermediate Value Theorem.
- Archimedean property: for any real x there is a natural number n > x; equivalently 1/n can be made smaller than any positive epsilon.
- Worked example: Solve |x - 3| <= 2: -2 <= x-3 <= 2, so 1 <= x <= 5, i.e. x ∈ [1,5].

#### 2.4 Complex numbers: form, plotting, operations, conjugate
- i is defined by i^2 = -1. A complex number is z = a + bi with a = Re(z), b = Im(z) real. Plot z as the point (a,b) in the Argand plane: horizontal real axis, vertical imaginary axis.
- Equality: a+bi = c+di iff a=c and b=d. Addition/subtraction componentwise. Multiplication: (a+bi)(c+di) = (ac-bd) + (ad+bc)i (use i^2 = -1).
- Conjugate: z-bar = a - bi (reflect in the real axis). z + z-bar = 2a (real), z - z-bar = 2bi, z·z-bar = a^2 + b^2 (real, >= 0).
- Division: multiply top and bottom by the conjugate of the denominator: (a+bi)/(c+di) = (a+bi)(c-di)/(c^2+d^2).
- Powers of i cycle with period 4: i, -1, -i, 1, i, ... So i^n depends on n mod 4.
- Worked example: (3+2i)(1-4i) = 3 -12i +2i -8i^2 = 3 -10i +8 = 11 - 10i. And (5+i)/(2-i) = (5+i)(2+i)/5 = (10+5i+2i+i^2)/5 = (9+7i)/5.

#### 2.5 Modulus, inverses, argument and polar form
- Modulus |z| = sqrt(a^2+b^2): distance from origin. |z1 z2| = |z1||z2|; |z1/z2| = |z1|/|z2|; |z^n| = |z|^n; triangle inequality |z1+z2| <= |z1|+|z2|.
- Additive inverse of a+bi is -a-bi. Multiplicative inverse (z != 0): 1/z = z-bar/|z|^2 = (a-bi)/(a^2+b^2).
- Argument arg z = theta, the angle from the positive real axis, with cos theta = a/|z|, sin theta = b/|z| (watch the quadrant; principal value usually in (-pi, pi]).
- Polar (trigonometric) form: z = r(cos theta + i sin theta) = r·cis(theta), r = |z|. Multiply: multiply moduli, add arguments. Divide: divide moduli, subtract arguments.
- De Moivre's theorem: [r(cos theta + i sin theta)]^n = r^n (cos n·theta + i sin n·theta) for integer n.
- Worked example: z = 1 + i has r = sqrt(2), theta = pi/4, so z = sqrt(2)(cos pi/4 + i sin pi/4) and z^8 = (sqrt(2))^8 (cos 2pi + i sin 2pi) = 16.

#### 2.6 Extraction of roots of complex numbers
- The n distinct n-th roots of z = r(cos theta + i sin theta) are r^(1/n) [cos((theta + 2k·pi)/n) + i sin((theta + 2k·pi)/n)] for k = 0,1,...,n-1. They lie equally spaced on a circle of radius r^(1/n).
- Worked example: Cube roots of 8 = 8(cos 0 + i sin 0): modulus 2, angles 0, 2pi/3, 4pi/3. Roots: 2, 2(cos 120° + i sin 120°) = -1 + sqrt(3)i, and -1 - sqrt(3)i. Check: their sum is 0.
- Square roots of a negative number: sqrt(-9) = ±3i; solutions of x^2 + 4 = 0 are x = ±2i. Quadratic formula works with complex roots: x^2 - 2x + 5 = 0 gives x = [2 ± sqrt(4-20)]/2 = 1 ± 2i (conjugate pair).

### Part III — Chapter 3: Functions

#### 3.1 Relations and functions
- A relation from A to B is a subset of A × B. A function f: A -> B assigns to each x in the domain A exactly one output f(x) in the codomain B. The range (image) is {f(x) : x ∈ A}, a subset of B.
- Vertical line test: a graph is a function iff every vertical line meets it at most once.
- Domain rules: denominators != 0; even roots need radicand >= 0; logarithms need argument > 0. Unless stated, domain = all reals where the formula works.
- Worked example: f(x) = sqrt(x-2)/(x-5) needs x >= 2 and x != 5: domain [2,5) ∪ (5, ∞).

#### 3.2 Real-valued functions and their properties
- Even function: f(-x) = f(x) (graph symmetric about the y-axis), e.g. x^2, cos x. Odd: f(-x) = -f(x) (symmetric about origin), e.g. x^3, sin x. Most functions are neither.
- Increasing on an interval if x1 < x2 implies f(x1) < f(x2); decreasing if the inequality flips. A function can increase on one interval and decrease on another (x^2 decreases on (-∞,0], increases on [0,∞)).
- Bounded above/below if its values stay under/over some number. Periodic with period T if f(x+T) = f(x) for all x; sin and cos have period 2pi, tan has period pi.
- Composition: (f ∘ g)(x) = f(g(x)) — apply g first. In general f ∘ g != g ∘ f. Domain: x in domain of g with g(x) in domain of f.
- Worked example: f(x) = x^2, g(x) = x+3. (f∘g)(x) = (x+3)^2; (g∘f)(x) = x^2+3. At x=1: 16 versus 4.

#### 3.3 Types of functions and inverse functions
- One-to-one (injective): different inputs give different outputs; horizontal line test. Onto (surjective): range = codomain. Bijective: both. Only bijective functions (onto their range) have inverses.
- Inverse f^-1 undoes f: f^-1(f(x)) = x and f(f^-1(y)) = y. Find it by swapping x and y and solving for y. Graph of f^-1 is f reflected in the line y = x; domain and range swap.
- Worked example: f(x) = 2x - 6. y = 2x-6, swap: x = 2y-6, so y = (x+6)/2 = f^-1(x). Check f(5)=4 and f^-1(4)=5 ✓.
- Common families: constant, identity, linear ax+b, quadratic, polynomial, rational, root, absolute value, piecewise, greatest-integer (floor), signum, exponential, logarithmic, trigonometric, hyperbolic.

#### 3.4 Polynomials, zeros, rational functions and graphs
- Polynomial: a_n x^n + ... + a_0, degree n (a_n != 0), leading coefficient a_n. End behaviour is decided by the leading term: even degree both ends same way; odd degree opposite ways; sign of a_n flips them.
- Zero/root: c with f(c) = 0, equivalently (x - c) is a factor (factor theorem). Remainder theorem: remainder on dividing f(x) by (x - c) is f(c). A degree-n polynomial has at most n real zeros, exactly n complex zeros counting multiplicity.
- Rational root test: any rational zero p/q in lowest terms has p dividing the constant term and q dividing the leading coefficient.
- For quadratic ax^2+bx+c: roots [-b ± sqrt(b^2-4ac)]/(2a); discriminant D = b^2-4ac: D>0 two real roots, D=0 one repeated, D<0 complex pair. Sum of roots = -b/a, product = c/a. Vertex at x = -b/(2a).
- Rational function f(x) = P(x)/Q(x): vertical asymptotes where Q(x)=0 (and P(x) != 0); holes where both vanish with a common factor; horizontal asymptote from degree comparison (deg P < deg Q: y=0; equal: ratio of leading coefficients; deg P = deg Q + 1: oblique asymptote by division).
- Worked example: f(x) = (x^2-4)/(x-2) = x+2 for x != 2: a hole at (2,4), no vertical asymptote. g(x) = (2x^2+1)/(x^2-1): vertical asymptotes x = ±1, horizontal asymptote y = 2.

#### 3.5 Exponential, logarithmic, trigonometric and hyperbolic functions
- Exponential a^x (a>0, a != 1): domain R, range (0,∞), passes through (0,1), horizontal asymptote y=0. a^(x+y) = a^x a^y; (a^x)^y = a^(xy). e ≈ 2.71828 is the natural base; e^x grows faster than any polynomial.
- Logarithm log_a x is the inverse of a^x: log_a x = y iff a^y = x. Domain x>0, range R, vertical asymptote x=0, passes through (1,0). Laws: log(xy)=log x+log y; log(x/y)=log x-log y; log(x^n)=n log x; change of base log_a x = ln x / ln a. ln is log base e; log usually base 10.
- Solving: same base — equate exponents; otherwise take logs of both sides. Watch domains in log equations (arguments must stay positive).
- Trigonometric: sin, cos domain R, range [-1,1], period 2pi; tan period pi, undefined at pi/2 + k·pi. Identities: sin^2+cos^2=1; tan = sin/cos; sin(2x)=2 sin x cos x; cos(2x)=cos^2-sin^2=2cos^2-1=1-2sin^2. Exact values: sin(pi/6)=1/2, cos(pi/6)=sqrt(3)/2, sin(pi/4)=cos(pi/4)=sqrt(2)/2, sin(pi/3)=sqrt(3)/2, cos(pi/3)=1/2, tan(pi/4)=1.
- Amplitude/period/phase: y = A sin(Bx + C) + D has amplitude |A|, period 2pi/|B|, phase shift -C/B, midline y = D.
- Inverse trig: arcsin domain [-1,1], range [-pi/2, pi/2]; arccos range [0, pi]; arctan range (-pi/2, pi/2).
- Hyperbolic: sinh x = (e^x - e^-x)/2 (odd, domain/range R), cosh x = (e^x + e^-x)/2 (even, range [1,∞), minimum 1 at x=0), tanh x = sinh x / cosh x (range (-1,1)). Identity: cosh^2 x - sinh^2 x = 1 (note the minus, unlike trig). sinh 0 = 0, cosh 0 = 1.
- Worked example: Solve 2^(x+1) = 32: 2^(x+1) = 2^5, so x+1 = 5, x = 4. Solve log_2(x) + log_2(x-2) = 3: log_2[x(x-2)] = 3, x(x-2) = 8, x = 4 or x = -2; reject x = -2 (log undefined), so x = 4.
- Graph transformations: y = f(x) + k shifts up k; y = f(x - h) shifts right h; y = -f(x) reflects in x-axis; y = f(-x) reflects in y-axis; y = a·f(x) stretches vertically by |a|.

### Part IV — Chapter 4: Analytic Geometry

#### 4.1 Distance, division of segments, equations of lines
- Distance between (x1,y1) and (x2,y2): sqrt((x2-x1)^2 + (y2-y1)^2). Midpoint: ((x1+x2)/2, (y1+y2)/2).
- Section formula: point dividing P1P2 in ratio m:n (from P1) is ((n·x1 + m·x2)/(m+n), (n·y1 + m·y2)/(m+n)). Midpoint is m = n.
- Slope m = (y2-y1)/(x2-x1) = tan(theta), theta the inclination. Parallel lines: equal slopes. Perpendicular: m1·m2 = -1 (slopes negative reciprocals). Horizontal line slope 0; vertical line slope undefined.
- Line forms: slope-intercept y = mx + c; point-slope y - y1 = m(x - x1); two-point form; intercept form x/a + y/b = 1; general form ax + by + c = 0 with slope -a/b.
- Distance from point (x0,y0) to line ax+by+c=0: |a·x0 + b·y0 + c| / sqrt(a^2+b^2). Distance between parallel lines ax+by+c1=0 and ax+by+c2=0: |c1-c2|/sqrt(a^2+b^2).
- Angle between lines: tan(theta) = |(m1-m2)/(1+m1·m2)|.
- Worked example: Distance from (1,2) to 3x + 4y - 10 = 0 is |3+8-10|/5 = 1/5. Line through (2,3) with slope -1/2: y - 3 = -(1/2)(x - 2), i.e. x + 2y = 8.

#### 4.2 Circles
- Circle: set of points at fixed distance r (radius) from a centre (h,k). Equation (x-h)^2 + (y-k)^2 = r^2. Expand: x^2 + y^2 + Dx + Ey + F = 0 with centre (-D/2, -E/2) and r = sqrt((D^2+E^2)/4 - F) (needs the inside positive).
- Complete the square to read off centre and radius. Tangent at a point on the circle is perpendicular to the radius to that point. A line meets a circle in 0, 1 (tangent) or 2 points according as its distance from the centre is >, =, < r.
- Worked example: x^2 + y^2 - 6x + 4y - 12 = 0 -> (x-3)^2 + (y+2)^2 = 12 + 9 + 4 = 25. Centre (3,-2), radius 5.

#### 4.3 Parabolas
- Parabola: points equidistant from a focus and a directrix. Standard forms (vertex at origin): y^2 = 4ax (opens right if a>0, left if a<0; focus (a,0), directrix x = -a, axis y=0); x^2 = 4ay (opens up/down; focus (0,a), directrix y = -a). Latus rectum length = |4a|.
- Shifted vertex (h,k): (y-k)^2 = 4a(x-h) or (x-h)^2 = 4a(y-k). Eccentricity e = 1 for every parabola.
- Worked example: y^2 = 12x: 4a = 12, a = 3. Focus (3,0), directrix x = -3, latus rectum 12. Point (3,6) is on it since 36 = 36 ✓, and its distance to focus is 6, to directrix 3-(-3)=6 ✓.

#### 4.4 Ellipses
- Ellipse: points whose distances to two foci sum to a constant 2a. Standard form x^2/a^2 + y^2/b^2 = 1 (centre origin). If a > b: major axis horizontal, vertices (±a,0), minor endpoints (0,±b), foci (±c,0) with c^2 = a^2 - b^2. If b > a, swap roles. Eccentricity e = c/a, 0 <= e < 1. Directrices x = ±a/e (a>b case). Latus rectum = 2b^2/a.
- Shifted: (x-h)^2/a^2 + (y-k)^2/b^2 = 1, centre (h,k).
- Worked example: x^2/25 + y^2/9 = 1: a=5, b=3, c=sqrt(25-9)=4. Vertices (±5,0), foci (±4,0), e=4/5, major axis length 10, minor 6. Point (5,0): distances to foci 1 and 9, sum 10 = 2a ✓.

#### 4.5 Hyperbolas
- Hyperbola: points whose distances to two foci differ by a constant 2a. Standard form x^2/a^2 - y^2/b^2 = 1: transverse axis horizontal, vertices (±a,0), foci (±c,0) with c^2 = a^2 + b^2 (plus sign — opposite of ellipse), asymptotes y = ±(b/a)x, eccentricity e = c/a > 1. The form y^2/a^2 - x^2/b^2 = 1 opens up/down with asymptotes y = ±(a/b)x.
- Conjugate axis length 2b; latus rectum 2b^2/a. Rectangular hyperbola: a = b, asymptotes perpendicular, e = sqrt(2).
- Worked example: x^2/9 - y^2/16 = 1: a=3, b=4, c=5. Vertices (±3,0), foci (±5,0), asymptotes y = ±(4/3)x, e = 5/3.

#### 4.6 General second-degree equation and rotation of axes
- General conic: Ax^2 + Bxy + Cy^2 + Dx + Ey + F = 0. The discriminant B^2 - 4AC decides the type (for a non-degenerate conic): negative = ellipse (circle if also A = C and B = 0), zero = parabola, positive = hyperbola.
- The Bxy term means the axes of the conic are rotated relative to the coordinate axes. Rotating axes by theta with tan(2·theta) = B/(A - C) removes the xy term: x = x'cos(theta) - y'sin(theta), y = x'sin(theta) + y'cos(theta).
- Worked example: x^2 + 4xy + y^2 = 1: B^2 - 4AC = 16 - 4 = 12 > 0, hyperbola. x^2 - 4x + 4y = 0: B^2-4AC = 0, parabola. 4x^2 + 9y^2 = 36: negative, ellipse (x^2/9 + y^2/4 = 1).

### Part V — Vectors and Vector Spaces (supplementary, Chapter 1)

#### 5.1 Scalars and vectors in R^2 and R^3; addition and scalar multiplication
- Scalar: magnitude only (temperature, mass, speed). Vector: magnitude and direction (displacement, velocity, force). Components: u = (u1,u2) in R^2, u = (u1,u2,u3) in R^3, also u = u1 i + u2 j + u3 k with i=(1,0,0), j=(0,1,0), k=(0,0,1).
- Vector from P to Q is Q - P. Equal vectors have equal components. Position vector starts at the origin. Zero vector (0,0,0) has magnitude 0 and no definite direction; it is parallel to every vector.
- Add/subtract componentwise; scalar multiple c·u multiplies each component. |c·u| = |c|·|u|; negative c reverses direction. Parallel (collinear): one is a scalar multiple of the other.
- Properties: u+v = v+u; (u+v)+w = u+(v+w); u+0 = u; u+(-u) = 0; c(u+v) = cu+cv; (c+d)u = cu+du; 1u = u. Triangle and parallelogram laws picture addition.
- Worked example: u = (-1,0,1), v = (2,-1,5): u+v = (1,-1,6); v - 2u = (2+2, -1-0, 5-2) = (4,-1,3).

#### 5.2 Magnitude, dot product, angle, projection, direction cosines
- Magnitude |u| = sqrt(u1^2+u2^2+u3^2). Unit vector in direction of u (u != 0): u/|u|. Distance between points = magnitude of difference vector.
- Dot product u·v = u1v1+u2v2+u3v3 = |u||v|cos(theta), theta in [0, pi] the angle between them. So cos(theta) = (u·v)/(|u||v|). Orthogonal iff u·v = 0; acute angle iff u·v > 0; obtuse iff u·v < 0.
- Properties: u·v = v·u; u·(v+w) = u·v+u·w; (cu)·v = c(u·v); u·u = |u|^2. Pythagoras: u,v orthogonal implies |u+v|^2 = |u|^2+|v|^2.
- Projection of u onto v: proj_v(u) = ((u·v)/(v·v)) v. Scalar component (signed length) = (u·v)/|v|.
- Direction angles alpha, beta, gamma with the positive x, y, z axes: cos(alpha)=u1/|u|, cos(beta)=u2/|u|, cos(gamma)=u3/|u| (direction cosines); cos^2(alpha)+cos^2(beta)+cos^2(gamma) = 1.
- Worked example: u=(1,2,2), v=(2,-1,2): u·v = 2-2+4 = 4, |u|=|v|=3, cos(theta)=4/9. Projection of (2,3) onto (1,0) is (2,0).

#### 5.3 Cross product and triple products
- u × v = (u2v3-u3v2, u3v1-u1v3, u1v2-u2v1) (determinant with i,j,k in the first row). It is perpendicular to both u and v (right-hand rule); v × u = -(u × v); u × u = 0. i×j=k, j×k=i, k×i=j; reversed order gives the negative. Cross product is only for R^3.
- |u × v| = |u||v|sin(theta) = area of parallelogram on u,v; triangle area is half. Parallel iff u × v = 0. Also |u×v|^2 = |u|^2|v|^2 - (u·v)^2.
- Scalar triple product u·(v×w) = determinant of the three rows. Absolute value = volume of parallelepiped on u,v,w. Zero iff the three are coplanar.
- Worked example: u=(1,2,0), v=(0,1,3): u×v = (2·3-0·1, 0·0-1·3, 1·1-2·0) = (6,-3,1). Check: (6,-3,1)·u = 6-6+0 = 0 ✓.

#### 5.4 Lines and planes in R^3; distances
- Line through point r0 with direction d: r = r0 + t·d (parametric: x=x0+at, y=y0+bt, z=z0+ct). Symmetric form (x-x0)/a = (y-y0)/b = (z-z0)/c when a,b,c are nonzero; if a component is 0, that coordinate is constant.
- Plane with normal n=(a,b,c) through (x0,y0,z0): a(x-x0)+b(y-y0)+c(z-z0) = 0, i.e. ax+by+cz = d. Through three points: n = (P1-P0) × (P2-P0).
- Distance point (x0,y0,z0) to plane ax+by+cz=d: |ax0+by0+cz0-d|/sqrt(a^2+b^2+c^2). Distance point P1 to line (point P0, direction v): |v × (P1-P0)|/|v|. Distance between parallel planes: make normals equal, then |d1-d2|/|n|.
- Worked example: Plane through origin with normal (2,3,6): 2x+3y+6z=0. Distance from origin to 2x+3y+6z=14 is 14/sqrt(4+9+36) = 14/7 = 2.

#### 5.5 Vector spaces, subspaces, dependence, basis and dimension
- A vector space over a field F (usually R) is a set closed under addition and scalar multiplication satisfying: commutativity, associativity, zero vector, negatives, a(bu)=(ab)u, a(u+v)=au+av, (a+b)u=au+bu, 1u=u. Examples: R^n, polynomials of degree <= n, m×n matrices, continuous functions, solution set of Ax=0.
- Subspace test: non-empty subset containing 0 and closed under addition and scalar multiplication (equivalently closed under all linear combinations). {(x,y,z): x+y+z=0} is a subspace; {(x,y): x+y=1} is not (no zero vector).
- Linear combination c1v1+...+cnvn; span = all combinations. Independent: c1v1+...+cnvn=0 forces all ci=0. Dependent: some non-trivial combination is 0. Any set containing 0 is dependent; more vectors than the dimension is dependent; two vectors dependent iff one is a multiple of the other.
- Basis: independent set that spans. Dimension: number of basis vectors (same for every basis). dim R^n = n; dim P_n = n+1; dim of m×n matrices = mn. Coordinates of v in a basis are unique.
- Worked example: (5,1) = 3(1,1) + 2(1,-1), so coordinates in basis {(1,1),(1,-1)} are (3,2).

### Part VI — Matrices and Determinants (supplementary, Chapter 2)

#### 6.1 Matrices and basic operations; product and transpose
- Matrix: rectangular array, m rows, n columns, size m×n; entry a_ij is row i, column j. Types: row, column, zero, square, diagonal, identity I, upper/lower triangular, symmetric (A^T = A), skew-symmetric (A^T = -A, diagonal zeros).
- Add/subtract and scalar-multiply entrywise; addition needs equal sizes. Product AB needs (columns of A) = (rows of B); (AB)_ij = row i of A dot column j of B; result m×p from m×n times n×p.
- Properties: associative and distributive, AI = IA = A, but AB != BA in general; AB = 0 does not force A = 0 or B = 0. Transpose: (A^T)_ij = a_ji; (A+B)^T = A^T+B^T; (AB)^T = B^T A^T; (A^T)^T = A. Trace = sum of diagonal entries.
- Worked example: A=[1,2;3,4], B=[0,1;1,0]: AB=[2,1;4,3] but BA=[3,4;1,2]. Order matters.

#### 6.2 Elementary row operations, echelon form and rank
- Row operations: swap rows; multiply a row by a non-zero number; add a multiple of one row to another. They never change the solution set of a system. Matrices related this way are row-equivalent.
- Row echelon form: zero rows at the bottom; leading entry of each non-zero row is to the right of the one above (leading 1s in the module's convention). Reduced form: each leading 1 is the only non-zero entry in its column.
- Gaussian elimination: augmented matrix -> echelon form -> back substitution. Gauss-Jordan: -> reduced form, read off the solution.
- Rank: number of non-zero rows in echelon form = max number of independent rows = max number of independent columns. Rank <= min(m,n). Square n×n matrix has rank n iff invertible iff determinant non-zero.
- Worked example: [1,2;2,4] has rank 1 (row 2 = 2 × row 1); [1,0;0,1] has rank 2.

#### 6.3 Determinants and their properties
- 2×2: det[a,b;c,d] = ad - bc. 3×3: cofactor expansion along any row or column. Minor M_ij deletes row i, column j; cofactor C_ij = (-1)^(i+j) M_ij. Triangular/diagonal determinant = product of diagonal.
- Properties: det(AB) = det A · det B; det(A^T) = det A; det(kA) = k^n det A (n×n); swap two rows/columns flips sign; multiply a row by k multiplies det by k; adding a multiple of one row to another leaves det unchanged; equal or proportional rows, or a zero row, give det = 0.
- Worked example: det[2,3;1,4] = 8-3 = 5. det of upper triangular [1,2,0;0,3,1;0,0,2] = 1·3·2 = 6.

#### 6.4 Inverse of a matrix
- A is invertible (non-singular) iff some A^-1 has AA^-1 = A^-1A = I, iff det A != 0. Singular means det = 0, no inverse.
- 2×2: A^-1 = (1/(ad-bc)) [d,-b;-c,a]. General: A^-1 = adj(A)/det A, adj = transpose of cofactor matrix. Or row-reduce [A|I] to [I|A^-1].
- (AB)^-1 = B^-1 A^-1 (reverse order); (A^-1)^-1 = A; det(A^-1) = 1/det A; (A^T)^-1 = (A^-1)^T.
- Worked example: A=[2,1;1,1], det=1, A^-1=[1,-1;-1,2]. Check AA^-1 = [1,0;0,1] ✓.

#### 6.5 Systems of linear equations
- System Ax = b. Homogeneous if b = 0: always has x = 0; non-trivial solutions iff rank A < number of unknowns. Consistent = at least one solution; inconsistent = none.
- Rank test: rank A < rank[A|b] -> no solution. Equal ranks = n unknowns -> unique solution. Equal ranks < n -> infinitely many (free variables).
- Methods: Gaussian elimination (always works); inverse method x = A^-1 b (square, det != 0); Cramer's rule x_i = det(A_i)/det(A), A_i = A with column i replaced by b.
- Worked example: 2x + y = 5, x - y = 1. Add: 3x = 6, x = 2, y = 1.

#### 6.6 Eigenvalues and eigenvectors
- Ax = lambda·x with x != 0: lambda is an eigenvalue, x an eigenvector (direction unchanged, scaled by lambda). Find lambda from the characteristic equation det(A - lambda I) = 0; for each lambda solve (A - lambda I)x = 0.
- Triangular matrix: eigenvalues are the diagonal entries. Trace = sum of eigenvalues; determinant = product of eigenvalues.
- Worked example: A=[3,1;0,2] has eigenvalues 3 and 2. For lambda=2: [1,1;0,0]x=0 gives x+y=0, eigenvector (1,-1).

### Part VII — Limits and Continuity (supplementary, Chapter 3)

#### 7.1 Definition of limit and basic limit theorems
- lim(x->a) f(x) = L means f(x) gets arbitrarily close to L as x approaches a (x != a). Formally: for every epsilon > 0 there is delta > 0 such that 0 < |x-a| < delta implies |f(x)-L| < epsilon. The value f(a), if it exists, does not affect the limit.
- Two-sided limit exists iff left-hand and right-hand limits exist and are equal.
- Limit laws (when the separate limits exist): limit of sum/difference/product/quotient (denominator limit != 0), constant multiple, power, and root. Polynomials and rational functions (denominator non-zero at a): just substitute.
- Standard limits: sin(x)/x -> 1; (1-cos x)/x^2 -> 1/2; (e^x - 1)/x -> 1; ln(1+x)/x -> 1; (1 + x/n)^n type limits give e. Scaled versions: sin(ax)/x -> a.
- Techniques for 0/0: factor and cancel, rationalize with conjugate, common denominator, standard limits. Never cancel a factor that is still zero after cancelling — recheck.
- Worked example: lim(x->2) (x^2-4)/(x-2) = lim (x+2) = 4. lim(x->0) sin(5x)/x = 5.

#### 7.2 Infinite limits, limits at infinity and asymptotes
- lim(x->a) f(x) = ∞ means f grows without bound near a (vertical asymptote x = a, usually where a denominator vanishes and numerator does not). Sign depends on the side: check left and right separately.
- Limits at infinity for rational functions: compare degrees. deg num < deg den: limit 0. Equal: ratio of leading coefficients. deg num > deg den: ±∞ (sign from leading terms). Horizontal asymptote y = L when lim(x->±∞) f(x) = L.
- e^x -> ∞ as x -> ∞ and -> 0 as x -> -∞; ln x -> ∞ slowly; polynomials dominate logs, exponentials dominate polynomials.
- Worked example: lim(x->∞) (3x^2+1)/(x^2-5) = 3 (divide top and bottom by x^2). lim(x->2+) 1/(x-2) = +∞; from the left, -∞.

#### 7.3 Continuity, one-sided continuity, Intermediate Value Theorem
- f is continuous at a iff (1) f(a) defined, (2) lim(x->a) f(x) exists, (3) limit = f(a). Continuous on [a,b]: continuous inside, right-continuous at a, left-continuous at b.
- Polynomials, sin, cos, e^x are continuous everywhere; rational functions where denominator != 0; ln x for x > 0; sqrt(x) for x >= 0. Sums/products/quotients (denominator non-zero) and compositions of continuous functions are continuous.
- Removable discontinuity: limit exists but f(a) missing/wrong (a hole — redefine f(a)). Jump: left and right limits differ. Infinite: vertical asymptote.
- Intermediate Value Theorem: f continuous on [a,b], M between f(a) and f(b), then some c in (a,b) has f(c) = M. In particular a sign change guarantees a root.
- Worked example: f(x) = (x^2-9)/(x-3) for x != 3, f(3) = k. Limit at 3 is 6, so continuity needs k = 6.

### Part VIII — Derivatives and Applications (supplementary, Chapter 4)

#### 8.1 Definition and basic rules of differentiation
- f'(a) = lim(h->0) [f(a+h)-f(a)]/h = slope of tangent at (a, f(a)) = instantaneous rate of change. Tangent line: y - f(a) = f'(a)(x - a). Normal slope = -1/f'(a) (when f'(a) != 0).
- Differentiable at a implies continuous at a; continuous does not imply differentiable (corner |x| at 0, cusp, vertical tangent).
- Rules: (x^n)' = n·x^(n-1); (c)' = 0; (cf)' = c f'; sum/difference termwise; product (fg)' = f'g + fg'; quotient (f/g)' = (f'g - fg')/g^2; chain: [f(g(x))]' = f'(g(x))·g'(x) (outer derivative at inner, times inner derivative).
- Worked example: f(x) = x^3 - 4x: f'(x) = 3x^2 - 4; slope at x=2 is 8; tangent there: y - 0 = 8(x-2) since f(2)=0.

#### 8.2 Derivatives of trig, exponential, log, inverse and hyperbolic functions
- (sin x)' = cos x; (cos x)' = -sin x; (tan x)' = sec^2 x; (sec x)' = sec x tan x; (csc x)' = -csc x cot x; (cot x)' = -csc^2 x. Always chain-rule the inside.
- (e^x)' = e^x; (a^x)' = a^x ln a; (ln x)' = 1/x; (log_a x)' = 1/(x ln a); (ln|u|)' = u'/u.
- (arcsin x)' = 1/sqrt(1-x^2); (arccos x)' = -1/sqrt(1-x^2); (arctan x)' = 1/(1+x^2).
- (sinh x)' = cosh x; (cosh x)' = sinh x; (tanh x)' = sech^2 x = 1/cosh^2 x. (Note: no minus sign for cosh, unlike cos.)
- Implicit differentiation: differentiate both sides w.r.t. x, treating y as a function of x (every y-term gets a y' factor), then solve for y'. Logarithmic differentiation helps for x^x type functions.
- Worked example: x^2 + y^2 = 25: 2x + 2y·y' = 0, y' = -x/y. At (3,4): slope -3/4.

#### 8.3 Applications: related rates, extrema, Mean Value Theorem, curve sketching
- Related rates: name variables, write the relating equation, differentiate w.r.t. t, substitute known values/rates, solve. E.g. circle A = pi r^2 gives dA/dt = 2 pi r dr/dt.
- Critical numbers: f'(c) = 0 or f' undefined (c in domain). Absolute extrema on [a,b]: compare f at critical numbers and endpoints (Extreme Value Theorem: continuous on closed interval attains max and min).
- First derivative test: f' + to - = local max; - to + = local min. Second derivative test: f'(c)=0 and f''(c)<0 max, f''(c)>0 min, =0 inconclusive. Concave up where f''>0, down where f''<0; inflection point where concavity changes.
- Rolle's theorem: f continuous [a,b], differentiable (a,b), f(a)=f(b) -> some c with f'(c)=0. Mean Value Theorem: some c with f'(c) = [f(b)-f(a)]/(b-a). Consequences: f' = 0 everywhere -> f constant; f' > 0 -> increasing.
- L'Hôpital's rule: for 0/0 or ∞/∞ limits, lim f/g = lim f'/g' (when the latter exists). Reapply if still indeterminate; rewrite products/differences as quotients first.
- Curve sketching checklist: domain, intercepts, symmetry, asymptotes, f' sign (increase/decrease, extrema), f'' sign (concavity, inflection), key points, sketch.
- Optimization: write quantity as function of one variable using the constraint, differentiate, test critical points/endpoints, answer in context with units.
- Worked example: f(x) = x^3 - 3x: f'(x) = 3x^2-3 = 0 at x = ±1. f''=6x: at x=-1, f''<0 local max f(-1)=2; at x=1 local min f(1)=-2; inflection at (0,0).

### Part IX — Integrals and Applications (supplementary, Chapter 5)

#### 9.1 Indefinite integrals and techniques of integration
- Antiderivative: F' = f. Indefinite integral ∫f(x)dx = F(x) + C (C arbitrary constant — never forget it). ∫x^n dx = x^(n+1)/(n+1) + C for n != -1; ∫(1/x)dx = ln|x| + C; ∫e^x dx = e^x + C; ∫sin x dx = -cos x + C; ∫cos x dx = sin x + C; ∫sec^2 x dx = tan x + C; ∫a^x dx = a^x/ln a + C.
- Substitution (reverse chain rule): let u = inside function, du = its derivative dx; rewrite fully in u, integrate, substitute back. Look for a function times its derivative.
- Integration by parts (reverse product rule): ∫u dv = uv - ∫v du. Choose u by LIATE order (Log, Inverse trig, Algebraic, Trig, Exponential) — earlier = u.
- Partial fractions: proper rational function with factored denominator splits into simple pieces: linear factor A/(x-a); repeated factor also B/(x-a)^2; irreducible quadratic (Ax+B)/(x^2+bx+c). If improper (deg num >= deg den), do polynomial long division first.
- Trig integrals: use identities (sin^2 = (1-cos2x)/2 etc.); save one factor when a power is odd. Trig substitution: sqrt(a^2-x^2) -> x = a sin(theta); sqrt(a^2+x^2) -> x = a tan(theta); sqrt(x^2-a^2) -> x = a sec(theta).
- Inverse trig forms: ∫dx/sqrt(1-x^2) = arcsin x + C; ∫dx/(1+x^2) = arctan x + C; ∫dx/(x sqrt(x^2-1)) = arcsec|x| + C. Complete the square to reach these forms.
- Check any antiderivative by differentiating it.
- Worked example: ∫2x(x^2+1)^3 dx: u = x^2+1, du = 2x dx, integral = ∫u^3 du = (x^2+1)^4/4 + C. ∫x e^x dx = x e^x - e^x + C (parts, u=x).

#### 9.2 Definite integrals, properties, Fundamental Theorem
- Definite integral ∫_a^b f(x)dx = signed area (above x-axis positive, below negative). Properties: ∫_a^a = 0; swapping limits flips sign; ∫_a^b + ∫_b^c = ∫_a^c; constants factor out; sums split; if f >= 0 on [a,b] the integral is >= 0.
- FTC Part 1: d/dx ∫_a^x f(t)dt = f(x) (with chain rule if the top limit is a function of x). FTC Part 2: ∫_a^b f(x)dx = F(b) - F(a) for any antiderivative F.
- Average value of f on [a,b]: (1/(b-a)) ∫_a^b f(x)dx.
- Worked example: ∫_0^2 (3x^2+1)dx = [x^3+x]_0^2 = 8+2 = 10. Average value on [0,2] is 10/2 = 5.

#### 9.3 Improper integrals
- Infinite limit or infinite discontinuity: replace by a limit, e.g. ∫_1^∞ f = lim(T->∞) ∫_1^T f. Convergent if the limit is a finite number, divergent otherwise.
- Benchmark: ∫_1^∞ dx/x^p converges iff p > 1 (value 1/(p-1)); ∫_0^1 dx/x^p converges iff p < 1. ∫_0^∞ e^-x dx = 1.
- Worked example: ∫_1^∞ dx/x^2 = lim(T->∞) [-1/x]_1^T = lim (1 - 1/T) = 1, convergent. ∫_1^∞ dx/x = lim ln T = ∞, divergent.

#### 9.4 Applications of integrals
- Area under f >= 0: ∫_a^b f dx. Between curves: ∫_a^b (top - bottom) dx; find intersections for limits. W.r.t. y: ∫ (right - left) dy.
- Volume by disks about x-axis: V = pi ∫_a^b [f(x)]^2 dx. Washers: pi ∫ (outer^2 - inner^2) dx. Known cross-section area A(x): V = ∫ A(x) dx. Cylindrical shells about y-axis: V = 2pi ∫ x·f(x) dx.
- Arc length: L = ∫_a^b sqrt(1 + [f'(x)]^2) dx. Surface area of revolution about x-axis: S = 2pi ∫_a^b f(x) sqrt(1+[f'(x)]^2) dx.
- Worked example: Area between y=x and y=x^2 on [0,1]: ∫_0^1 (x-x^2)dx = 1/2 - 1/3 = 1/6. Revolving y=x (0<=x<=3) about x-axis: V = pi ∫_0^3 x^2 dx = 9pi.

### Exam strategy
- Logic/sets: truth tables row by row; contrapositive is the only free equivalent; Venn-shade inside brackets first; |A∪B| subtracts the overlap once.
- Numbers: induction needs base + step, both written; sup/inf may not belong to the set, max/min must; complex division always uses the conjugate.
- Functions: domain first (denominator, root, log); inverse only if one-to-one; log equations: reject roots outside the domain.
- Conics: complete the square; ellipse c^2 = a^2-b^2 but hyperbola c^2 = a^2+b^2; B^2-4AC sign classifies.
- Vectors/matrices (supplementary): dot for angle/orthogonal, cross for perpendicular/area, triple for volume; check matrix sizes before multiplying; det != 0 decides inverse, unique solution, independence.
- Calculus (supplementary): limits — substitute, factor, rationalize, standard limits; derivatives — name outer and inner functions; integrals — simplify, substitute, parts, partial fractions, then differentiate to check.


### Official module coverage

- Official table of contents checked: Official module chapters: 1 Propositional Logic and Set Theory, 2 The Real and Complex Number Systems, 3 Functions, 4 Analytic Geometry.
- Missing: none of the four official chapters; Parts I-IV cover them. Non-official/supplementary: Parts V-IX (vectors, matrices, limits, derivatives, integrals) are the Applied Mathematics I sequence from the supplementary sequence, not Math1011 module chapters, and the Exam strategy section.

## Flashcards

### Logic and Sets

1. Q: When is p -> q false? A: Only when p is true and q is false.
2. Q: When is p and q true? A: Only when both p and q are true.
3. Q: p: '14 is divisible by 5' (truth value?) and q: '21 > 22'. Evaluate p -> q. A: p is False, q is False; p -> q is True.
4. Q: Negation of exists x p(x)? A: For all x, not p(x).
5. Q: Subset vs proper subset? A: A subset B: every element of A is in B. Proper: also A != B.
6. Q: p: '18 is divisible by 5' (truth value?) and q: '25 > 26'. Evaluate p <-> q. A: p is False, q is False; p <-> q is True.
7. Q: When is p <-> q true? A: When p and q have the same truth value.
8. Q: Cartesian product size? A: |A x B| = |A| x |B|; elements are ordered pairs.
9. Q: A = {4, 5, 6, 7, 8}, B = {7, 8, 9, 10, 11}. Find A - B. A: {4, 5, 6}
10. Q: How many subsets and proper subsets has a set with 16 elements? A: 65536 subsets; 65535 proper subsets.
11. Q: Counting formula for |A union B|? A: |A| + |B| - |A intersect B|.
12. Q: p: '29 is divisible by 5' (truth value?) and q: '36 > 37'. Evaluate p and (not q). A: p is False, q is False; p and (not q) is False.
13. Q: Modus tollens? A: p -> q and not q, therefore not p.
14. Q: In mathematics for natural sciences, how many subsets has an n-element set? A: 2^n subsets, 2^n - 1 proper.
15. Q: What is a contradiction? Give an example. A: Always false; e.g. p and (not p).
16. Q: When is p or q false? A: Only when both p and q are false (inclusive or).
17. Q: Truth set of an open proposition? A: Values of the variable making it true.
18. Q: p: '31 is divisible by 5' (truth value?) and q: '38 > 39'. Evaluate q -> p. A: p is False, q is False; q -> p is True.
19. Q: A = {15, 16, 17, 18, 19}, B = {18, 19, 20, 21, 22}. Find A union B. A: {15, 16, 17, 18, 19, 20, 21, 22}
20. Q: p: '20 is divisible by 5' (truth value?) and q: '27 > 28'. Evaluate p and q. A: p is True, q is False; p and q is False.
21. Q: p: '25 is divisible by 5' (truth value?) and q: '32 > 33'. Evaluate not p. A: p is True, q is False; not p is False.
22. Q: p: '12 is divisible by 5' (truth value?) and q: '19 > 20'. Evaluate (not p) or q. A: p is False, q is False; (not p) or q is True.
23. Q: A = {8, 9, 10, 11, 12}, B = {11, 12, 13, 14, 15}. Find A symmetric difference B. A: {8, 9, 10, 13, 14, 15}
24. Q: What is a tautology? Give an example. A: Always true; e.g. p or (not p).
25. Q: p: '6 is divisible by 5' (truth value?) and q: '13 > 14'. Evaluate not (p and q). A: p is False, q is False; not (p and q) is True.
26. Q: Modus ponens? A: p -> q and p, therefore q.
27. Q: Define proposition as used in mathematics for natural sciences. A: A declarative sentence that is true or false, not both.
28. Q: p: '17 is divisible by 5' (truth value?) and q: '24 > 25'. Evaluate p or q. A: p is False, q is False; p or q is False.
29. Q: Union, intersection, difference? A: A union B: in either; A intersect B: in both; A-B: in A not B.
30. Q: Venn check: |A|=18, |B|=19, |A intersect B|=4. Find |A union B|. A: 18+19-4 = 33.
31. Q: A = {12, 13, 14, 15, 16}, B = {15, 16, 17, 18, 19}. Find B - A. A: {17, 18, 19}
32. Q: Converse, inverse, contrapositive of p -> q? A: Converse q->p; inverse (not p)->(not q); contrapositive (not q)->(not p), the equivalent one.
33. Q: De Morgan's laws? A: not(p and q) = (not p) or (not q); not(p or q) = (not p) and (not q).
34. Q: A = {7, 8, 9, 10, 11}, B = {10, 11, 12, 13, 14}. Find A intersect B. A: {10, 11}
35. Q: Number sets chain? A: N subset Z subset Q subset R subset C.
36. Q: What makes an argument valid? A: (All premises) -> conclusion is a tautology.
37. Q: p: '23 is divisible by 5' (truth value?) and q: '30 > 31'. Evaluate not (p or q). A: p is False, q is False; not (p or q) is True.
38. Q: p: '4 is divisible by 5' (truth value?) and q: '11 > 12'. Evaluate p -> q. A: p is False, q is False; p -> q is True.
39. Q: p: '28 is divisible by 5' (truth value?) and q: '35 > 36'. Evaluate p <-> q. A: p is False, q is False; p <-> q is True.
40. Q: A = {3, 4, 5, 6, 7}, B = {6, 7, 8, 9, 10}. Find A - B. A: {3, 4, 5}
41. Q: How many subsets and proper subsets has a set with 14 elements? A: 16384 subsets; 16383 proper subsets.
42. Q: p: '9 is divisible by 5' (truth value?) and q: '16 > 17'. Evaluate p and (not q). A: p is False, q is False; p and (not q) is False.
43. Q: p: '21 is divisible by 5' (truth value?) and q: '28 > 29'. Evaluate q -> p. A: p is False, q is False; q -> p is True.
44. Q: A = {10, 11, 12, 13, 14}, B = {13, 14, 15, 16, 17}. Find A union B. A: {10, 11, 12, 13, 14, 15, 16, 17}
45. Q: p: '10 is divisible by 5' (truth value?) and q: '17 > 18'. Evaluate p and q. A: p is True, q is False; p and q is False.
46. Q: p: '15 is divisible by 5' (truth value?) and q: '22 > 23'. Evaluate not p. A: p is True, q is False; not p is False.
47. Q: p: '32 is divisible by 5' (truth value?) and q: '39 > 40'. Evaluate (not p) or q. A: p is False, q is False; (not p) or q is True.
48. Q: A = {4, 5, 6, 7, 8}, B = {7, 8, 9, 10, 11}. Find A symmetric difference B. A: {4, 5, 6, 9, 10, 11}
49. Q: p: '26 is divisible by 5' (truth value?) and q: '33 > 34'. Evaluate not (p and q). A: p is False, q is False; not (p and q) is True.
50. Q: p: '7 is divisible by 5' (truth value?) and q: '14 > 15'. Evaluate p or q. A: p is False, q is False; p or q is False.
51. Q: Venn check: |A|=16, |B|=17, |A intersect B|=3. Find |A union B|. A: 16+17-3 = 30.
52. Q: A = {15, 16, 17, 18, 19}, B = {18, 19, 20, 21, 22}. Find B - A. A: {20, 21, 22}
53. Q: A = {3, 4, 5, 6, 7}, B = {6, 7, 8, 9, 10}. Find A intersect B. A: {6, 7}
54. Q: p: '33 is divisible by 5' (truth value?) and q: '40 > 41'. Evaluate not (p or q). A: p is False, q is False; not (p or q) is True.
55. Q: p: '34 is divisible by 5' (truth value?) and q: '41 > 42'. Evaluate p -> q. A: p is False, q is False; p -> q is True.
56. Q: p: '8 is divisible by 5' (truth value?) and q: '15 > 16'. Evaluate p <-> q. A: p is False, q is False; p <-> q is True.

### Real and Complex Numbers

57. Q: 1^2+...+12^2 = ? (formula and value) A: n(n+1)(2n+1)/6 = 650 for n=12.
58. Q: z = 7 - i. Find conjugate, Re(z), Im(z). A: Conjugate 7 + i; Re = 7, Im = -1.
59. Q: (1 - i) + (2i) = ? A: 1 + i
60. Q: (4 + 5i) + (-3 + 2i) = ? A: 1 + 7i
61. Q: Supremum vs maximum? A: Sup is least upper bound; max is a sup belonging to the set.
62. Q: Conjugate of a+bi and z x z-bar? A: a-bi; product a^2+b^2 = |z|^2.
63. Q: Sum 1 + 2 + ... + 28 = ? A: 28(29)/2 = 406.
64. Q: (-i) + (-2 + 2i) = ? A: -2 + i
65. Q: Infimum vs minimum? A: Inf is greatest lower bound; min is an inf belonging to the set.
66. Q: Sum of cubes 1^3+...+n^3? A: [n(n+1)/2]^2.
67. Q: (5 + i) + (2i) = ? A: 5 + 3i
68. Q: (-1 + 4i) + (2i) = ? A: -1 + 6i
69. Q: Archimedean property? A: Some natural n exceeds any given real x.
70. Q: Multiply polar forms? A: Multiply moduli, add arguments.
71. Q: Polar form of z? A: z = r(cos t + i sin t), r=|z|, t=arg z.
72. Q: (4 - 4i) + (-3 + 2i) = ? A: 1 - 2i
73. Q: How many distinct 2-th roots has a non-zero complex number of modulus 8, and what is each root's modulus? A: 2 roots, each of modulus 8^(1/2).
74. Q: (4i) + (-1 + 2i) = ? A: -1 + 6i
75. Q: z = 2. Find conjugate, Re(z), Im(z). A: Conjugate 2; Re = 2, Im = 0.
76. Q: (i) + (2 + 2i) = ? A: 2 + 3i
77. Q: z = -6i. Find conjugate, Re(z), Im(z). A: Conjugate 6i; Re = 0, Im = -6.
78. Q: S = [3, 11) : sup, inf, max, min? A: sup 11 (no max), inf = min = 3.
79. Q: (5) + (1 + 2i) = ? A: 6 + 2i
80. Q: z = i. Find conjugate, Re(z), Im(z). A: Conjugate -i; Re = 0, Im = 1.
81. Q: z = -1 + i. Find conjugate, Re(z), Im(z). A: Conjugate -1 - i; Re = -1, Im = 1.
82. Q: i^53 = ? (use period 4) A: i
83. Q: Repeating decimal is which type? A: Rational; terminating decimals are rational too.
84. Q: (-1 + i) + (3 + 2i) = ? A: 2 + 3i
85. Q: z = -i. Find conjugate, Re(z), Im(z). A: Conjugate i; Re = 0, Im = -1.
86. Q: z = -3 + 8i. Find conjugate, Re(z), Im(z). A: Conjugate -3 - 8i; Re = -3, Im = 8.
87. Q: (0) + (2i) = ? A: 2i
88. Q: (-2 - i) + (-3 + 2i) = ? A: -5 + i
89. Q: z = 5 - 4i. Find conjugate, Re(z), Im(z). A: Conjugate 5 + 4i; Re = 5, Im = -4.
90. Q: Induction steps? A: Prove P(n0); assume P(k), prove P(k+1).
91. Q: (-3i) + (2i) = ? A: -i
92. Q: n-th roots of complex z? A: n roots, modulus r^(1/n), angles (t+2k pi)/n, k=0..n-1.
93. Q: (-3 - 3i) + (2i) = ? A: -3 - i
94. Q: 1^2+...+10^2 = ? (formula and value) A: n(n+1)(2n+1)/6 = 385 for n=10.
95. Q: z = 1 - i. Find conjugate, Re(z), Im(z). A: Conjugate 1 + i; Re = 1, Im = -1.
96. Q: (4 - i) + (2i) = ? A: 4 + i
97. Q: (3 + 4i) + (-1 + 2i) = ? A: 2 + 6i
98. Q: Sum 1 + 2 + ... + 40 = ? A: 40(41)/2 = 820.
99. Q: (-i) + (1 + 2i) = ? A: 1 + i
100. Q: (-1 + i) + (2i) = ? A: -1 + 3i
101. Q: (3 + 3i) + (2i) = ? A: 3 + 5i
102. Q: (2 - 3i) + (4 + 2i) = ? A: 6 - i
103. Q: How many distinct 2-th roots has a non-zero complex number of modulus 9, and what is each root's modulus? A: 2 roots, each of modulus 9^(1/2).
104. Q: (-3i) + (3 + 2i) = ? A: 3 - i
105. Q: z = -3. Find conjugate, Re(z), Im(z). A: Conjugate -3; Re = -3, Im = 0.
106. Q: (i) + (-1 + 2i) = ? A: -1 + 3i
107. Q: z = -3i. Find conjugate, Re(z), Im(z). A: Conjugate 3i; Re = 0, Im = -3.
108. Q: S = [7, 9) : sup, inf, max, min? A: sup 9 (no max), inf = min = 7.
109. Q: (5) + (4 + 2i) = ? A: 9 + 2i
110. Q: z = 1 + i. Find conjugate, Re(z), Im(z). A: Conjugate 1 - i; Re = 1, Im = 1.
111. Q: i^16 = ? (use period 4) A: 1
112. Q: (-1 + i) + (-3 + 2i) = ? A: -4 + 3i

### Functions

113. Q: f(x) = 6x - 4; f(-2) = ? A: -16
114. Q: Vertex x-coordinate of y = -x^2-2x+1? A: x = -b/(2a) = -1.
115. Q: Vertex x-coordinate of y = -x^2+7x+1? A: x = -b/(2a) = 7/2.
116. Q: f(x) = x^2+2; remainder when divided by (x - (4))? A: f(4) = 18 (remainder theorem).
117. Q: f(x) = 6x^2+2; remainder when divided by (x - (-1))? A: f(-1) = 8 (remainder theorem).
118. Q: f(x) = 2; remainder when divided by (x - (0))? A: f(0) = 2 (remainder theorem).
119. Q: f(x) = 2x^2+6x+2; remainder when divided by (x - (2))? A: f(2) = 22 (remainder theorem).
120. Q: Vertex x-coordinate of y = 6x^2+4x+1? A: x = -b/(2a) = -1/3.
121. Q: Inverse of f(x) = 7x + 0? A: f^-1(x) = (x - (0))/7.
122. Q: Vertex x-coordinate of y = x^2-x+1? A: x = -b/(2a) = 1/2.
123. Q: Vertex x-coordinate of y = -x^2+x+1? A: x = -b/(2a) = 1/2.
124. Q: Amplitude/period of A sin(Bx)? A: Amplitude |A|; period 2pi/|B|.
125. Q: f(x) = 3x^2-x+2; remainder when divided by (x - (-2))? A: f(-2) = 16 (remainder theorem).
126. Q: Composition order (f o g)(x)? A: Apply g first, then f: f(g(x)).
127. Q: Vertex x-coordinate of y = -x^2-x+1? A: x = -b/(2a) = -1/2.
128. Q: Parity of x^5 + x^6? A: Neither: odd part plus even part.
129. Q: f(x) = -x^2+x+2; remainder when divided by (x - (0))? A: f(0) = 2 (remainder theorem).
130. Q: Vertex x-coordinate of y = x^2-4x+1? A: x = -b/(2a) = 2.
131. Q: f(x) = x^2-5x+2; remainder when divided by (x - (4))? A: f(4) = -2 (remainder theorem).
132. Q: f(x) = x^2-x+2; remainder when divided by (x - (0))? A: f(0) = 2 (remainder theorem).
133. Q: f(x)=x - 1, g(x)=x^2. (g o f)(x) = ? A: (x - 1)^2.
134. Q: Vertex x-coordinate of y = -x^2+1? A: x = -b/(2a) = 0.
135. Q: Vertex x-coordinate of y = -3x^2-4x+1? A: x = -b/(2a) = -2/3.
136. Q: Rational root test? A: p divides constant term, q divides leading coefficient for root p/q.
137. Q: Inverse of f(x) = 2x - 6? A: f^-1(x) = (x - (-6))/2.
138. Q: f(x) = -x+2; remainder when divided by (x - (1))? A: f(1) = 1 (remainder theorem).
139. Q: Even vs odd function? A: Even f(-x)=f(x); odd f(-x)=-f(x).
140. Q: f(x) = 4x^2-5x+2; remainder when divided by (x - (1))? A: f(1) = 1 (remainder theorem).
141. Q: f(x) = -x^2-x+2; remainder when divided by (x - (2))? A: f(2) = -4 (remainder theorem).
142. Q: Vertex x-coordinate of y = -2x^2-x+1? A: x = -b/(2a) = -1/4.
143. Q: f(x) = -x^2-3x+2; remainder when divided by (x - (4))? A: f(4) = -26 (remainder theorem).
144. Q: In mathematics for natural sciences: sinh x and cosh x definitions? A: sinh=(e^x-e^-x)/2; cosh=(e^x+e^-x)/2.
145. Q: Inverse function condition? A: f must be one-to-one (bijective onto its range).
146. Q: Exact sin/cos at pi/4? A: Both sqrt(2)/2.
147. Q: f(x) = x^2+x+2; remainder when divided by (x - (-2))? A: f(-2) = 4 (remainder theorem).
148. Q: Vertex x-coordinate of y = x^2+1? A: x = -b/(2a) = 0.
149. Q: f(x) = 3x + 8; f(-3) = ? A: -1
150. Q: Vertex x-coordinate of y = x^2+7x+1? A: x = -b/(2a) = -7/2.
151. Q: f(x) = x^2+2x+2; remainder when divided by (x - (2))? A: f(2) = 10 (remainder theorem).
152. Q: f(x) = x+2; remainder when divided by (x - (-1))? A: f(-1) = 1 (remainder theorem).
153. Q: End behaviour, even degree, positive leading coeff? A: Both ends go to +infinity.
154. Q: f(x) = -x^2+2; remainder when divided by (x - (1))? A: f(1) = 1 (remainder theorem).
155. Q: f(x) = 6x+2; remainder when divided by (x - (-1))? A: f(-1) = -4 (remainder theorem).
156. Q: Vertex x-coordinate of y = 4x^2+x+1? A: x = -b/(2a) = -1/8.
157. Q: log_3(6561) = ? and 3^8 = ? A: 8; 6561.
158. Q: f(x)=x + 0, g(x)=x^2. (g o f)(x) = ? A: (x + 0)^2.
159. Q: Log laws? A: log(xy)=log x+log y; log(x/y)=log x-log y; log(x^n)=n log x.
160. Q: Vertex x-coordinate of y = x^2+x+1? A: x = -b/(2a) = -1/2.
161. Q: f(x) = 5x^2+x+2; remainder when divided by (x - (-1))? A: f(-1) = 6 (remainder theorem).
162. Q: f(x) = -x^2+7x+2; remainder when divided by (x - (4))? A: f(4) = 14 (remainder theorem).
163. Q: Domain of log(x - 1)? A: x > 1, i.e. (1, infinity).
164. Q: Vertical/horizontal line tests? A: Vertical: function. Horizontal: one-to-one.
165. Q: Vertex x-coordinate of y = 3x^2+1? A: x = -b/(2a) = 0.
166. Q: f(x) = 3x - 6; f(3) = ? A: 3
167. Q: Vertex x-coordinate of y = -x^2-3x+1? A: x = -b/(2a) = -3/2.
168. Q: Vertex x-coordinate of y = -x^2+3x+1? A: x = -b/(2a) = 3/2.

### Analytic Geometry

169. Q: Distance formula? A: sqrt((x2-x1)^2+(y2-y1)^2).
170. Q: Classify 4x^2 + 0xy + 9y^2 + x = 0 by discriminant. A: B^2-4AC=-144: ellipse type.
171. Q: Asymptotes of hyperbola x^2/16 - y^2/9 = 1? A: y = ±(3/4)x.
172. Q: Distance from (0,0) to 8x + 15y = 102? A: 102/17 = 6.
173. Q: Midpoint of (-2,3) and (7,15)? A: (5/2, 9).
174. Q: Focus/directrix of x^2 = 20y? A: Focus (0,5); directrix y = -5.
175. Q: Circle general form centre/radius? A: x^2+y^2+Dx+Ey+F=0: centre (-D/2,-E/2), r=sqrt((D^2+E^2)/4-F).
176. Q: Line y = 4x + 4: slope, y-intercept, parallel slope? A: Slope 4, intercept 4, parallel slope 4.
177. Q: Point-line distance? A: |a x0+b y0+c|/sqrt(a^2+b^2) for ax+by+c=0.
178. Q: Centre and radius of (x - (3))^2 + (y - (1))^2 = 9? A: Centre (3,1), radius 3.
179. Q: Ellipse x^2/25 + y^2/16 = 1: a, b, c, eccentricity? A: a=5, b=4, c=3, e=3/5.
180. Q: Ellipse eccentricity range? A: 0 <= e < 1; circle e=0.
181. Q: Hyperbola eccentricity range? A: e > 1.
182. Q: Parabola y^2=4ax focus/directrix? A: Focus (a,0), directrix x=-a.
183. Q: Parallel/perpendicular slopes? A: Parallel equal; perpendicular product -1.
184. Q: Discriminant B^2-4AC signs? A: Negative ellipse, zero parabola, positive hyperbola.
185. Q: Classify 1x^2 + 0xy + 1y^2 + x = 0 by discriminant. A: B^2-4AC=-4: ellipse type.
186. Q: Distance from (0,0) to 8x + 15y = 17? A: 17/17 = 1.
187. Q: Midpoint of (1,2) and (4,6)? A: (5/2, 4).
188. Q: Focus/directrix of x^2 = 8y? A: Focus (0,2); directrix y = -2.
189. Q: Line y = -3x + 4: slope, y-intercept, parallel slope? A: Slope -3, intercept 4, parallel slope -3.
190. Q: Centre and radius of (x - (1))^2 + (y - (-1))^2 = 64? A: Centre (1,-1), radius 8.
191. Q: Ellipse x^2/169 + y^2/144 = 1: a, b, c, eccentricity? A: a=13, b=12, c=5, e=5/13.
192. Q: Classify 1x^2 + 6xy + 9y^2 + x = 0 by discriminant. A: B^2-4AC=0: parabola type.
193. Q: Distance from (0,0) to 8x + 15y = 68? A: 68/17 = 4.
194. Q: Midpoint of (4,-1) and (12,14)? A: (8, 13/2).
195. Q: Focus/directrix of x^2 = 12y? A: Focus (0,3); directrix y = -3.
196. Q: Line y = 7x + 4: slope, y-intercept, parallel slope? A: Slope 7, intercept 4, parallel slope 7.
197. Q: Centre and radius of (x - (-3))^2 + (y - (0))^2 = 16? A: Centre (-3,0), radius 4.
198. Q: Ellipse x^2/169 + y^2/25 = 1: a, b, c, eccentricity? A: a=13, b=5, c=12, e=12/13.
199. Q: Classify 1x^2 + 4xy + 1y^2 + x = 0 by discriminant. A: B^2-4AC=12: hyperbola type.
200. Q: Distance from (0,0) to 5x + 12y = 26? A: 26/13 = 2.
201. Q: Midpoint of (-2,3) and (5,27)? A: (3/2, 15).
202. Q: Focus/directrix of x^2 = 32y? A: Focus (0,8); directrix y = -8.
203. Q: Line y = 6x + 4: slope, y-intercept, parallel slope? A: Slope 6, intercept 4, parallel slope 6.
204. Q: Centre and radius of (x - (4))^2 + (y - (2))^2 = 16? A: Centre (4,2), radius 4.
205. Q: Ellipse x^2/625 + y^2/49 = 1: a, b, c, eccentricity? A: a=25, b=7, c=24, e=24/25.
206. Q: Classify 3x^2 + 1xy + 3y^2 + x = 0 by discriminant. A: B^2-4AC=-35: ellipse type.
207. Q: Distance from (0,0) to 6x + 8y = 20? A: 20/10 = 2.
208. Q: Midpoint of (0,0) and (6,8)? A: (3, 4).
209. Q: Focus/directrix of x^2 = 4y? A: Focus (0,1); directrix y = -1.
210. Q: Line y = 5x + 4: slope, y-intercept, parallel slope? A: Slope 5, intercept 4, parallel slope 5.
211. Q: Centre and radius of (x - (-2))^2 + (y - (1))^2 = 25? A: Centre (-2,1), radius 5.
212. Q: Ellipse x^2/625 + y^2/576 = 1: a, b, c, eccentricity? A: a=25, b=24, c=7, e=7/25.
213. Q: Classify 1x^2 + -3xy + 2y^2 + x = 0 by discriminant. A: B^2-4AC=1: hyperbola type.
214. Q: Distance from (0,0) to 8x + 15y = 85? A: 85/17 = 5.
215. Q: Midpoint of (4,-1) and (11,23)? A: (15/2, 11).
216. Q: Focus/directrix of x^2 = 40y? A: Focus (0,10); directrix y = -10.
217. Q: Line y = 1x + 4: slope, y-intercept, parallel slope? A: Slope 1, intercept 4, parallel slope 1.
218. Q: Centre and radius of (x - (6))^2 + (y - (-1))^2 = 36? A: Centre (6,-1), radius 6.
219. Q: Ellipse x^2/25 + y^2/9 = 1: a, b, c, eccentricity? A: a=5, b=3, c=4, e=4/5.
220. Q: Classify 1x^2 + 2xy + 1y^2 + x = 0 by discriminant. A: B^2-4AC=0: parabola type.
221. Q: Distance from (0,0) to 8x + 15y = 34? A: 34/17 = 2.
222. Q: Midpoint of (1,2) and (9,17)? A: (5, 19/2).
223. Q: Focus/directrix of x^2 = 24y? A: Focus (0,6); directrix y = -6.
224. Q: Line y = -5x + 4: slope, y-intercept, parallel slope? A: Slope -5, intercept 4, parallel slope -5.

### Vectors and Vector Spaces (supplementary)

225. Q: Subspace test? A: Contains 0, closed under addition and scalar multiplication.
226. Q: Unit vector in direction of (-4, 3)? A: (-4/5, 3/5).
227. Q: Triangle with sides (7,0) and (0,3) from one vertex: area? A: 21/2
228. Q: Line/plane equations? A: Line r=r0+t d; plane n.(r-r0)=0.
229. Q: Cross product formula? A: (u2v3-u3v2, u3v1-u1v3, u1v2-u2v1).
230. Q: 2u - v for u = (-2, 3, -4), v = (3, -4, -2)? A: (-7, 10, -6)
231. Q: Projection formula? A: proj_v u = ((u.v)/(v.v)) v.
232. Q: i x j, j x k, k x i? A: k, i, j (reverse gives negative).
233. Q: Dimension of 7 x 8 matrices space? A: 56
234. Q: Dot product formulas? A: u.v = sum ui vi = |u||v|cos(theta).
235. Q: dim R^n, dim P_n? A: n; n+1.
236. Q: Independent definition? A: c1v1+...+cnvn=0 forces all ci=0.
237. Q: Scalar component of (-4, 3) along (1, 0)? A: -4
238. Q: u = (6, 7, 5), v = (7, 5, 6): u + v = ? A: (13, 12, 11)
239. Q: Unit vector in direction of (4, 3)? A: (4/5, 3/5).
240. Q: Triangle with sides (6,0) and (0,2) from one vertex: area? A: 6
241. Q: 2u - v for u = (7, 3, -1), v = (3, -1, 7)? A: (11, 7, -9)
242. Q: Dimension of 9 x 10 matrices space? A: 90
243. Q: Scalar component of (4, 3) along (1, 0)? A: 4
244. Q: u = (6, 1, -1), v = (1, -1, 6): u + v = ? A: (7, 0, 5)
245. Q: Unit vector in direction of (0, 5)? A: (0/5, 5/5).
246. Q: Triangle with sides (3,0) and (0,6) from one vertex: area? A: 9
247. Q: 2u - v for u = (-5, -3, 2), v = (-3, 2, -5)? A: (-7, -8, 9)
248. Q: Dimension of 10 x 11 matrices space? A: 110
249. Q: Scalar component of (-1, 3) along (1, 0)? A: -1
250. Q: u = (-4, 5, -4), v = (5, -4, -4): u + v = ? A: (1, 1, -8)
251. Q: Unit vector in direction of (0, -5)? A: (0/5, -5/5).
252. Q: Triangle with sides (5,0) and (0,7) from one vertex: area? A: 35/2
253. Q: 2u - v for u = (-3, 7, -1), v = (7, -1, -3)? A: (-13, 15, 1)
254. Q: Dimension of 5 x 6 matrices space? A: 30
255. Q: Scalar component of (8, 3) along (1, 0)? A: 8
256. Q: u = (7, 3, 2), v = (3, 2, 7): u + v = ? A: (10, 5, 9)
257. Q: Unit vector in direction of (0, 7)? A: (0/7, 7/7).
258. Q: Triangle with sides (7,0) and (0,5) from one vertex: area? A: 35/2
259. Q: 2u - v for u = (5, 5, 5), v = (5, 5, 5)? A: (5, 5, 5)
260. Q: Dimension of 11 x 12 matrices space? A: 132
261. Q: Scalar component of (-5, 3) along (1, 0)? A: -5
262. Q: u = (2, -1, 2), v = (-1, 2, 2): u + v = ? A: (1, 1, 4)
263. Q: Unit vector in direction of (-4, -3)? A: (-4/5, -3/5).
264. Q: Triangle with sides (1,0) and (0,6) from one vertex: area? A: 3
265. Q: 2u - v for u = (1, 3, 2), v = (3, 2, 1)? A: (-1, 4, 3)
266. Q: Dimension of 6 x 7 matrices space? A: 42
267. Q: Scalar component of (6, 3) along (1, 0)? A: 6
268. Q: u = (5, -1, 5), v = (-1, 5, 5): u + v = ? A: (4, 4, 10)
269. Q: Unit vector in direction of (0, -3)? A: (0/3, -3/3).
270. Q: Triangle with sides (8,0) and (0,4) from one vertex: area? A: 16
271. Q: 2u - v for u = (7, -3, -4), v = (-3, -4, 7)? A: (17, -2, -15)
272. Q: Dimension of 3 x 4 matrices space? A: 12
273. Q: Scalar component of (5, 3) along (1, 0)? A: 5
274. Q: u = (0, -5, 2), v = (-5, 2, 0): u + v = ? A: (-5, -3, 2)
275. Q: Unit vector in direction of (4, -3)? A: (4/5, -3/5).
276. Q: Triangle with sides (8,0) and (0,2) from one vertex: area? A: 8
277. Q: 2u - v for u = (1, -3, -1), v = (-3, -1, 1)? A: (5, -5, -3)
278. Q: Dimension of 4 x 5 matrices space? A: 20
279. Q: Scalar component of (3, 3) along (1, 0)? A: 3
280. Q: u = (3, -5, -1), v = (-5, -1, 3): u + v = ? A: (-2, -6, 2)

### Matrices and Determinants (supplementary)

281. Q: Solve X+Y=1, X-Y=-3. A: X=-1, Y=2.
282. Q: In mathematics for natural sciences, characteristic equation? A: det(A - lam I) = 0.
283. Q: Row operations effect on solutions? A: None: solution set unchanged.
284. Q: Symmetric/skew-symmetric? A: A^T=A; A^T=-A (zero diagonal).
285. Q: A 3x8 times B 8x5: size of AB? A: 3 x 5.
286. Q: In mathematics for natural sciences, invertible iff? A: det A != 0 (full rank).
287. Q: det(kA) for n x n? A: k^n det A.
288. Q: Trace/det from eigenvalues 1, 4? A: Trace 5; det 4.
289. Q: Trace of [5, 4; 3, 6]? A: 11
290. Q: Transpose of [-3, 6; 0, 8]? A: [-3, 0; 6, 8].
291. Q: Gaussian elimination steps? A: Augmented matrix -> echelon -> back substitution.
292. Q: 2x2 inverse formula? A: 1/(ad-bc) [d,-b;-c,a].
293. Q: Rank test for system? A: rank A < rank[A|b]: none; equal=n: unique; equal<n: infinite.
294. Q: Solve X+Y=8, X-Y=4. A: X=6, Y=2.
295. Q: A 10x7 times B 7x12: size of AB? A: 10 x 12.
296. Q: Trace/det from eigenvalues -2, 0? A: Trace -2; det 0.
297. Q: Trace of [-5, -4; 6, -2]? A: -7
298. Q: Transpose of [1, -4; -3, -2]? A: [1, -3; -4, -2].
299. Q: Solve X+Y=-2, X-Y=-6. A: X=-4, Y=2.
300. Q: A 5x8 times B 8x7: size of AB? A: 5 x 7.
301. Q: Trace/det from eigenvalues 7, 6? A: Trace 13; det 42.
302. Q: Trace of [2, 4; 0, 6]? A: 8
303. Q: Transpose of [1, 2; 6, 4]? A: [1, 6; 2, 4].
304. Q: Solve X+Y=-3, X-Y=-7. A: X=-5, Y=2.
305. Q: A 9x4 times B 4x11: size of AB? A: 9 x 11.
306. Q: Trace/det from eigenvalues 4, 2? A: Trace 6; det 8.
307. Q: Trace of [2, 4; 3, 6]? A: 8
308. Q: Transpose of [2, 4; -3, 6]? A: [2, -3; 4, 6].
309. Q: Solve X+Y=6, X-Y=2. A: X=4, Y=2.
310. Q: A 5x1 times B 1x7: size of AB? A: 5 x 7.
311. Q: Trace/det from eigenvalues -2, 8? A: Trace 6; det -16.
312. Q: Trace of [1, 2; 3, 4]? A: 5
313. Q: Transpose of [0, 6; -3, 8]? A: [0, -3; 6, 8].
314. Q: Solve X+Y=2, X-Y=-2. A: X=0, Y=2.
315. Q: A 1x8 times B 8x3: size of AB? A: 1 x 3.
316. Q: Trace/det from eigenvalues 6, 0? A: Trace 6; det 0.
317. Q: Trace of [3, 0; -3, 2]? A: 5
318. Q: Transpose of [0, 0; -3, 2]? A: [0, -3; 0, 2].
319. Q: Solve X+Y=11, X-Y=7. A: X=9, Y=2.
320. Q: A 6x2 times B 2x8: size of AB? A: 6 x 8.
321. Q: Trace/det from eigenvalues -1, 8? A: Trace 7; det -8.
322. Q: Trace of [-1, -2; -3, 0]? A: -1
323. Q: Transpose of [4, 2; 0, 4]? A: [4, 0; 2, 4].
324. Q: Solve X+Y=9, X-Y=5. A: X=7, Y=2.
325. Q: A 2x7 times B 7x4: size of AB? A: 2 x 4.
326. Q: Trace/det from eigenvalues 0, -4? A: Trace -4; det 0.
327. Q: Trace of [-1, -2; 6, 0]? A: -1
328. Q: Transpose of [4, -4; -3, -2]? A: [4, -3; -4, -2].
329. Q: Solve X+Y=7, X-Y=3. A: X=5, Y=2.
330. Q: A 6x6 times B 6x8: size of AB? A: 6 x 8.
331. Q: Trace/det from eigenvalues -3, -2? A: Trace -5; det 6.
332. Q: Trace of [3, 6; 6, 8]? A: 11
333. Q: Transpose of [6, 6; 6, 8]? A: [6, 6; 6, 8].
334. Q: Solve X+Y=0, X-Y=-4. A: X=-2, Y=2.
335. Q: A 10x8 times B 8x12: size of AB? A: 10 x 12.

### Limits and Continuity (supplementary)

336. Q: lim f=2, lim g=8: lim(fg) and lim(f-g)? A: 16; -6.
337. Q: Epsilon-delta limit definition? A: For every eps>0 exists delta>0: 0<|x-a|<delta => |f(x)-L|<eps.
338. Q: lim(x->0) ln(1+2x)/x = ? A: 2
339. Q: lim(x->0) (e^(-3x)-1)/x = ? A: -3
340. Q: Standard limits sin, exp, log? A: sin x/x->1; (e^x-1)/x->1; ln(1+x)/x->1 as x->0.
341. Q: Horizontal asymptote of y = (11x^2)/(x^2+1)? A: y = 11.
342. Q: Continuity of polynomials? A: Continuous everywhere.
343. Q: IVT root version? A: Continuous + sign change on [a,b] => root inside.
344. Q: Vertical asymptote where? A: Denominator zero, numerator non-zero (sign by side).
345. Q: lim(x->5) (x^2 - 25)/(x - (5)) = ? A: 10
346. Q: Rational limit at infinity rule? A: Compare degrees; equal: leading coefficient ratio.
347. Q: lim f=3, lim g=-2: lim(fg) and lim(f-g)? A: -6; 5.
348. Q: lim(x->0) ln(1+9x)/x = ? A: 9
349. Q: lim(x->0) (e^(-2x)-1)/x = ? A: -2
350. Q: Horizontal asymptote of y = (12x^2)/(x^2+1)? A: y = 12.
351. Q: lim(x->7) (x^2 - 49)/(x - (7)) = ? A: 14
352. Q: lim f=8, lim g=2: lim(fg) and lim(f-g)? A: 16; 6.
353. Q: lim(x->0) ln(1+5x)/x = ? A: 5
354. Q: lim(x->0) (e^(9x)-1)/x = ? A: 9
355. Q: Horizontal asymptote of y = (9x^2)/(x^2+1)? A: y = 9.
356. Q: lim(x->6) (x^2 - 36)/(x - (6)) = ? A: 12
357. Q: lim f=6, lim g=8: lim(fg) and lim(f-g)? A: 48; -2.
358. Q: lim(x->0) ln(1+10x)/x = ? A: 10
359. Q: lim(x->0) (e^(-6x)-1)/x = ? A: -6
360. Q: Horizontal asymptote of y = (6x^2)/(x^2+1)? A: y = 6.
361. Q: lim(x->-6) (x^2 - 36)/(x - (-6)) = ? A: -12
362. Q: lim f=0, lim g=-2: lim(fg) and lim(f-g)? A: 0; 2.
363. Q: lim(x->0) ln(1+12x)/x = ? A: 12
364. Q: lim(x->0) (e^(8x)-1)/x = ? A: 8
365. Q: Horizontal asymptote of y = (10x^2)/(x^2+1)? A: y = 10.
366. Q: lim(x->-1) (x^2 - 1)/(x - (-1)) = ? A: -2
367. Q: lim f=7, lim g=4: lim(fg) and lim(f-g)? A: 28; 3.
368. Q: lim(x->0) ln(1+3x)/x = ? A: 3
369. Q: lim(x->0) (e^(7x)-1)/x = ? A: 7
370. Q: Horizontal asymptote of y = (1x^2)/(x^2+1)? A: y = 1.
371. Q: lim(x->8) (x^2 - 64)/(x - (8)) = ? A: 16
372. Q: lim f=-1, lim g=-4: lim(fg) and lim(f-g)? A: 4; 3.
373. Q: lim(x->0) ln(1+4x)/x = ? A: 4
374. Q: lim(x->0) (e^(1x)-1)/x = ? A: 1
375. Q: Horizontal asymptote of y = (7x^2)/(x^2+1)? A: y = 7.
376. Q: lim(x->-3) (x^2 - 9)/(x - (-3)) = ? A: -6
377. Q: lim f=8, lim g=4: lim(fg) and lim(f-g)? A: 32; 4.
378. Q: lim(x->0) ln(1+1x)/x = ? A: 1
379. Q: lim(x->0) (e^(10x)-1)/x = ? A: 10
380. Q: Horizontal asymptote of y = (3x^2)/(x^2+1)? A: y = 3.
381. Q: lim(x->1) (x^2 - 1)/(x - (1)) = ? A: 2
382. Q: lim f=3, lim g=2: lim(fg) and lim(f-g)? A: 6; 1.
383. Q: lim(x->0) ln(1+6x)/x = ? A: 6
384. Q: lim(x->0) (e^(6x)-1)/x = ? A: 6
385. Q: Horizontal asymptote of y = (8x^2)/(x^2+1)? A: y = 8.
386. Q: lim(x->4) (x^2 - 16)/(x - (4)) = ? A: 8
387. Q: lim f=0, lim g=-4: lim(fg) and lim(f-g)? A: 0; 4.
388. Q: lim(x->0) ln(1+7x)/x = ? A: 7
389. Q: lim(x->0) (e^(-1x)-1)/x = ? A: -1
390. Q: Horizontal asymptote of y = (4x^2)/(x^2+1)? A: y = 4.

### Derivatives and Applications (supplementary)

391. Q: Derivative of -x^2-6x+3? A: -2x - 6.
392. Q: In mathematics for natural sciences, second derivative of x^6? A: 30x^4.
393. Q: Derivative of -x^2+8x+3? A: -2x + 8.
394. Q: Related rates steps? A: Relate variables, differentiate w.r.t. t, substitute, solve.
395. Q: Concavity/inflection? A: f''>0 concave up, f''<0 down; inflection where concavity changes.
396. Q: Derivative of -2x^2+8x+3? A: -4x + 8.
397. Q: Derivative of -4x+3? A: 0x - 4.
398. Q: Derivative of x^2+8x+3? A: 2x + 8.
399. Q: Derivative of 8x^2-2x+3? A: 16x - 2.
400. Q: Trig derivatives sin/cos/tan? A: cos x; -sin x; sec^2 x.
401. Q: Derivative of x^6 and of 3e^x? A: 6x^5; 3e^x.
402. Q: Power/exp/log derivatives? A: (x^n)'=n x^(n-1); (e^x)'=e^x; (ln x)'=1/x.
403. Q: Derivative of -2x^2+3? A: -4x + 0.
404. Q: Derivative of ln(6x) (x>0)? A: 1/x (constant inside log cancels).
405. Q: Derivative of x^2-4x+3? A: 2x - 4.
406. Q: MVT statement? A: f'(c)=[f(b)-f(a)]/(b-a) for some c in (a,b).
407. Q: Derivative of -x^2+3? A: -2x + 0.
408. Q: Derivative of x^2+3? A: 2x + 0.
409. Q: In mathematics for natural sciences, derivative definition? A: f'(a)=lim(h->0)[f(a+h)-f(a)]/h; tangent slope.
410. Q: Critical point of f(x)=x^2-12x and type? A: x=6, local (global) minimum.
411. Q: In mathematics for natural sciences, implicit differentiation idea? A: Differentiate both sides w.r.t. x; y-terms get y' factor.
412. Q: Absolute extrema on [a,b]? A: Compare f at critical numbers and endpoints.
413. Q: Derivative of 3? A: 0x + 0.
414. Q: Derivative of -x^2-2x+3? A: -2x - 2.
415. Q: In mathematics for natural sciences, second derivative of x^8? A: 56x^6.
416. Q: Derivative of -x^2+4x+3? A: -2x + 4.
417. Q: Derivative of 2x^2+4x+3? A: 4x + 4.
418. Q: Derivative of 2x+3? A: 0x + 2.
419. Q: Derivative of x^2+6x+3? A: 2x + 6.
420. Q: Derivative of 3x^2-6x+3? A: 6x - 6.
421. Q: Derivative of x^9 and of 2e^x? A: 9x^8; 2e^x.
422. Q: Derivative of 2x^2+3? A: 4x + 0.
423. Q: Derivative of ln(4x) (x>0)? A: 1/x (constant inside log cancels).
424. Q: Derivative of x^2-6x+3? A: 2x - 6.
425. Q: Critical point of f(x)=x^2-2x and type? A: x=1, local (global) minimum.
426. Q: Derivative of -x^2-4x+3? A: -2x - 4.
427. Q: Second derivative of x^4? A: 12x^2.
428. Q: Derivative of -x^2+2x+3? A: -2x + 2.
429. Q: Derivative of 4x^2+8x+3? A: 8x + 8.
430. Q: Derivative of 4x+3? A: 0x + 4.
431. Q: Derivative of x^2+4x+3? A: 2x + 4.
432. Q: Derivative of 7x^2-2x+3? A: 14x - 2.
433. Q: Derivative of x^7 and of 2e^x? A: 7x^6; 2e^x.
434. Q: Derivative of 8x^2+3? A: 16x + 0.
435. Q: Derivative of ln(7x) (x>0)? A: 1/x (constant inside log cancels).
436. Q: Derivative of x^2-2x+3? A: 2x - 2.
437. Q: Critical point of f(x)=x^2-18x and type? A: x=9, local (global) minimum.
438. Q: In mathematics for natural sciences, second derivative of x^3? A: 6x^1.
439. Q: Derivative of -x^2+6x+3? A: -2x + 6.
440. Q: Derivative of 8x^2+4x+3? A: 16x + 4.
441. Q: Derivative of -2x+3? A: 0x - 2.
442. Q: Derivative of x^2+2x+3? A: 2x + 2.
443. Q: Derivative of 7x^2-4x+3? A: 14x - 4.
444. Q: Derivative of x^8 and of 1e^x? A: 8x^7; 1e^x.
445. Q: Derivative of -4x^2+3? A: -8x + 0.

### Integrals and Applications (supplementary)

446. Q: Integral_a^b f=7: integral_b^a f and integral_a^a f? A: -7; 0.
447. Q: Integral dx/sqrt(1-x^2)? A: arcsin x + C.
448. Q: Substitution idea? A: u = inner function, du = derivative dx; reverse chain rule.
449. Q: Integral dx/(1+x^2)? A: arctan x + C.
450. Q: Check antiderivative how? A: Differentiate it; must recover integrand.
451. Q: Indefinite integral of x^11 dx? A: x^12/12 + C.
452. Q: Washer volume? A: pi integral (outer^2 - inner^2) dx.
453. Q: Average value formula? A: (1/(b-a)) integral_a^b f dx.
454. Q: Basic integrals sin/cos/exp? A: -cos x+C; sin x+C; e^x+C.
455. Q: LIATE order for parts u? A: Log, Inverse trig, Algebraic, Trig, Exponential.
456. Q: Integral from 0 to 4 of 3x^2 dx? A: 64
457. Q: d/dx of integral from 0 to x of t^12 dt? A: x^12 (FTC Part 1).
458. Q: Integral_a^b f=1: integral_b^a f and integral_a^a f? A: -1; 0.
459. Q: Indefinite integral of x^12 dx? A: x^13/13 + C.
460. Q: Integral from 0 to 1 of 3x^2 dx? A: 1
461. Q: d/dx of integral from 0 to x of t^11 dt? A: x^11 (FTC Part 1).
462. Q: Integral_a^b f=-1: integral_b^a f and integral_a^a f? A: 1; 0.
463. Q: Indefinite integral of x^9 dx? A: x^10/10 + C.
464. Q: Integral from 0 to 2 of 3x^2 dx? A: 8
465. Q: d/dx of integral from 0 to x of t^1 dt? A: x^1 (FTC Part 1).
466. Q: Integral_a^b f=-3: integral_b^a f and integral_a^a f? A: 3; 0.
467. Q: Indefinite integral of x^7 dx? A: x^8/8 + C.
468. Q: Integral from 0 to 8 of 3x^2 dx? A: 512
469. Q: d/dx of integral from 0 to x of t^6 dt? A: x^6 (FTC Part 1).
470. Q: Integral_a^b f=9: integral_b^a f and integral_a^a f? A: -9; 0.
471. Q: Indefinite integral of x^0 dx? A: x^1/1 + C.
472. Q: Integral from 0 to 10 of 3x^2 dx? A: 1000
473. Q: d/dx of integral from 0 to x of t^3 dt? A: x^3 (FTC Part 1).
474. Q: Integral_a^b f=6: integral_b^a f and integral_a^a f? A: -6; 0.
475. Q: Indefinite integral of x^5 dx? A: x^6/6 + C.
476. Q: Integral from 0 to 12 of 3x^2 dx? A: 1728
477. Q: d/dx of integral from 0 to x of t^2 dt? A: x^2 (FTC Part 1).
478. Q: Integral_a^b f=2: integral_b^a f and integral_a^a f? A: -2; 0.
479. Q: Indefinite integral of x^6 dx? A: x^7/7 + C.
480. Q: Integral from 0 to 9 of 3x^2 dx? A: 729
481. Q: d/dx of integral from 0 to x of t^5 dt? A: x^5 (FTC Part 1).
482. Q: Integral_a^b f=-4: integral_b^a f and integral_a^a f? A: 4; 0.
483. Q: Indefinite integral of x^10 dx? A: x^11/11 + C.
484. Q: Integral from 0 to 3 of 3x^2 dx? A: 27
485. Q: d/dx of integral from 0 to x of t^8 dt? A: x^8 (FTC Part 1).
486. Q: Integral_a^b f=0: integral_b^a f and integral_a^a f? A: 0; 0.
487. Q: Indefinite integral of x^2 dx? A: x^3/3 + C.
488. Q: Integral from 0 to 6 of 3x^2 dx? A: 216
489. Q: d/dx of integral from 0 to x of t^7 dt? A: x^7 (FTC Part 1).
490. Q: Integral_a^b f=-2: integral_b^a f and integral_a^a f? A: 2; 0.
491. Q: Indefinite integral of x^1 dx? A: x^2/2 + C.
492. Q: Integral from 0 to 5 of 3x^2 dx? A: 125
493. Q: d/dx of integral from 0 to x of t^10 dt? A: x^10 (FTC Part 1).
494. Q: Integral_a^b f=5: integral_b^a f and integral_a^a f? A: -5; 0.
495. Q: Indefinite integral of x^8 dx? A: x^9/9 + C.
496. Q: Integral from 0 to 7 of 3x^2 dx? A: 343
497. Q: d/dx of integral from 0 to x of t^9 dt? A: x^9 (FTC Part 1).
498. Q: Integral_a^b f=3: integral_b^a f and integral_a^a f? A: -3; 0.
499. Q: Indefinite integral of x^3 dx? A: x^4/4 + C.
500. Q: Integral from 0 to 11 of 3x^2 dx? A: 1331

## MCQs

Choose the one correct option. The answer and a short worked reason follow each question.

### Logic and Sets

1. (A union B)' equals (De Morgan) A) A' minus B' in that exact order B) A intersect B without complements C) A' intersect B' D) A' union B' with complements joined **Answer: C** — Complement of union is intersection of complements.
2. The contrapositive of p -> q is A) (not p) -> (not q) B) (not q) -> (not p) as used in this course C) p -> (not q) D) q -> p **Answer: B** — Contrapositive negates and swaps; it is equivalent to p -> q.
3. If A = {12, 13, 14, 15, 16} and B = {15, 16, 17, 18, 19}, what is A intersect B? A) {12, 13, 14, 15, 16, 17, 18, 19} B) {17, 18, 19} C) {12, 13, 14} D) {15, 16} **Answer: D** — Apply the definition of A intersect B element by element to get {15, 16}.
4. 'p is sufficient for q' means A) p -> q B) not p -> not q C) q -> p D) p <-> q **Answer: A** — Sufficient condition p guarantees q: p -> q.
5. |A| = 19, |B| = 17 and |A intersect B| = 2. What is |A union B|? A) 36 B) 31 C) 39 D) 34 **Answer: D** — |A union B| = |A|+|B|-|A intersect B| = 19+17-2 = 34.
6. A and B are disjoint when A) A union B is the empty set here B) A minus B equals the whole of A C) A intersect B is empty in the sense used here D) A is a proper subset of B **Answer: C** — Disjoint means no common elements.
7. Let p: '18 is divisible by 3' and q: '25 > 26'. What is the truth value of q -> p? A) True B) False C) Neither D) Both **Answer: A** — p is True and q is False, so q -> p is True.
8. A set has 15 elements. How many proper subsets does it have? A) 3277 B) 32767 C) 3278 D) 3275 **Answer: B** — Proper subsets = 2^n - 1 = 2^15 - 1 = 32767.
9. If A = {2, 3, 4, 5, 6} and B = {5, 6, 7, 8, 9}, what is A - B? A) {7, 8, 9} B) {2, 3, 4} C) {2, 3, 4, 5, 6, 7, 8, 9} D) {5, 6} **Answer: B** — Apply the definition of A - B element by element to get {2, 3, 4}.
10. A tautology is a proposition that is A) true in exactly half of all the rows B) false in every truth-table row C) neither true nor false in any row D) true in every truth-table row under the stated conditions **Answer: D** — Tautology: always true, e.g. p or (not p).
11. A set has 10 elements. How many subsets does it have? A) 64 B) 115 C) 1024 D) 128 **Answer: C** — Subsets = 2^n = 2^10 = 1024.
12. Let p: '35 is divisible by 3' and q: '42 > 43'. What is the truth value of p <-> q? A) True B) Both C) False D) Neither **Answer: A** — p is False and q is False, so p <-> q is True.
13. Which is the power set of {1,2}? A) { {}, {1,2} } with singletons missing B) { {}, {1}, {2}, {1,2} } as described in the course module C) {1, 2} listed once as plain elements D) { {1} **Answer: B** — Power set lists all 2^2 = 4 subsets.
14. 'p only if q' means the same as A) p and q both true B) not p or not q in all of the rows C) p -> q D) q -> p **Answer: C** — p only if q: q is necessary for p, i.e. p -> q.
15. If A = {3, 4, 5, 6, 7} and B = {6, 7, 8, 9, 10}, what is A union B? A) {3, 4, 5, 6, 7, 8, 9, 10} B) {3, 4, 5} C) {8, 9, 10 } D) {6, 7} **Answer: A** — Apply the definition of A union B element by element to get {3, 4, 5, 6, 7, 8, 9, 10}.
16. Let p: '39 is divisible by 3' and q: '46 > 47'. What is the truth value of (not p) or q? A) Both B) True C) Neither D) False **Answer: D** — p is True and q is False, so (not p) or q is False.
17. Let p: '9 is divisible by 5' and q: '16 > 17'. What is the truth value of p and (not q)? A) Both B) False C) Neither D) True **Answer: B** — p is False and q is False, so p and (not q) is False.
18. |A| = 14 and |B| = 5. What is |A x B| (Cartesian product)? A) 88 B) 79 C) 70 D) 61 **Answer: C** — |A x B| = |A| x |B| = 14 x 5 = 70.
19. Which sentence is a proposition? A) What is your name today? B) Close the door please C) May you pass the exam! D) 7 is a prime number as used in this course **Answer: D** — Only a declarative sentence with a truth value is a proposition.
20. The empty set is a subset of A) every set whatsoever B) of itself and of no other set C) finite sets with few elements D) no set at all **Answer: A** — Empty set is subset of every set, vacuously.
21. not (p and q) is equivalent to A) (not p) -> q in every single case B) (not p) or (not q) in the sense used here C) (not p) and (not q) together here D) p or q with no negation at all **Answer: B** — De Morgan's law for conjunction.
22. Modus tollens is the valid argument A) p->q B) p->q, q, therefore p must hold C) p or q D) p->q, not q, therefore not p under the stated conditions **Answer: D** — Modus tollens: deny the conclusion to deny hypothesis.
23. Let p: '5 is divisible by 5' and q: '12 > 13'. What is the truth value of not p? A) Neither B) Both C) False D) True **Answer: C** — p is True and q is False, so not p is False.
24. A valid argument means A) true premises force true conclusion as described in the course module B) the conclusion is actually true here C) the premises are all actually false D) the premises are all actually true **Answer: A** — Validity is about form: (premises) -> conclusion is a tautology.
25. If A = {7, 8, 9, 10, 11} and B = {10, 11, 12, 13, 14}, what is A symmetric difference B? A) {7, 8, 9, 10, 11, 12, 13, 14} B) {7, 8, 9} C) {7, 8, 9, 12, 13, 14} as used in this course D) {10, 11} **Answer: C** — Apply the definition of A symmetric difference B element by element to get {7, 8, 9, 12, 13, 14}.
26. p -> q is false exactly when A) both p and q are true together B) p true and q false in the sense used here C) p false and q true in that row D) both p and q are false together **Answer: B** — Implication fails only for true hypothesis, false conclusion.
27. Let p: '7 is divisible by 3' and q: '14 > 15'. What is the truth value of p and q? A) False B) Both C) Neither D) True **Answer: A** — p is False and q is False, so p and q is False.
28. Let p: '30 is divisible by 2' and q: '37 > 38'. What is the truth value of not (p and q)? A) Neither B) Both C) False D) True **Answer: D** — p is True and q is False, so not (p and q) is True.
29. The negation of 'for all x, p(x)' is A) there is no x with not p(x) at all B) there exists x with not p(x) under the stated conditions C) for all x D) for all x, p(x) is false everywhere **Answer: B** — Negating forall gives exists with negated statement.
30. Affirming the consequent is A) the same as modus ponens B) a valid argument form always used C) a tautology in every truth table D) an invalid argument form as described in the course module **Answer: D** — p->q and q do not force p; other causes may give q.
31. In a class of 21 students, 12 study maths, 13 study physics and 4 study both. How many study neither? A) 0.0 B) 1.0 C) 2 D) -1 **Answer: A** — Study at least one: 12+13-4 = 21; neither = 21-21 = 0.
32. Let p: '13 is divisible by 5' and q: '20 > 21'. What is the truth value of not (p or q)? A) False B) Both C) True D) Neither **Answer: C** — p is False and q is False, so not (p or q) is True.
33. Let p: '7 is divisible by 5' and q: '14 > 15'. What is the truth value of p or q? A) False B) Neither C) Both D) True **Answer: A** — p is False and q is False, so p or q is False.
34. If A = {10, 11, 12, 13, 14} and B = {13, 14, 15, 16, 17}, what is B - A? A) {10, 11, 12} B) {13, 14} C) {15, 16, 17} D) {10, 11, 12, 13, 14, 15, 16, 17} **Answer: C** — Apply the definition of B - A element by element to get {15, 16, 17}.
35. Let p: '8 is divisible by 2' and q: '15 > 16'. What is the truth value of p -> q? A) Neither B) False C) True D) Both **Answer: B** — p is True and q is False, so p -> q is False.
36. If A = {3, 4, 5, 6, 7} and B = {6, 7, 8, 9, 10}, what is A intersect B? A) {3, 4, 5, 6, 7, 8, 9, 10} B) {8, 9, 10} C) {3, 4, 5} D) {6, 7} **Answer: D** — Apply the definition of A intersect B element by element to get {6, 7}.
37. |A| = 8, |B| = 6 and |A intersect B| = 3. What is |A union B|? A) 12 B) 10 C) 11 D) 13 **Answer: C** — |A union B| = |A|+|B|-|A intersect B| = 8+6-3 = 11.
38. Let p: '15 is divisible by 2' and q: '22 > 23'. What is the truth value of q -> p? A) Both B) False C) Neither D) True **Answer: D** — p is False and q is False, so q -> p is True.
39. A set has 12 elements. How many proper subsets does it have? A) 4095 B) 407 C) 408 D) 410 **Answer: A** — Proper subsets = 2^n - 1 = 2^12 - 1 = 4095.
40. If A = {5, 6, 7, 8, 9} and B = {8, 9, 10, 11, 12}, what is A - B? A) {5, 6, 7, 8, 9, 10, 11, 12} B) {5, 6, 7} C) {8, 9} D) {10, 11, 12} **Answer: B** — Apply the definition of A - B element by element to get {5, 6, 7}.
41. A set has 6 elements. How many subsets does it have? A) 72 B) 56 C) 64 D) 80 **Answer: C** — Subsets = 2^n = 2^6 = 64.
42. Let p: '5 is divisible by 3' and q: '12 > 13'. What is the truth value of p <-> q? A) False B) True C) Neither D) Both **Answer: B** — p is False and q is False, so p <-> q is True.
43. If A = {1, 2, 3, 4, 5} and B = {4, 5, 6, 7, 8}, what is A union B? A) {4, 5} B) {1, 2, 3 } C) {6, 7, 8} D) {1, 2, 3, 4, 5, 6, 7, 8} **Answer: D** — Apply the definition of A union B element by element to get {1, 2, 3, 4, 5, 6, 7, 8}.
44. Let p: '9 is divisible by 3' and q: '16 > 17'. What is the truth value of (not p) or q? A) False B) Neither C) True D) Both **Answer: A** — p is True and q is False, so (not p) or q is False.
45. Let p: '16 is divisible by 3' and q: '23 > 24'. What is the truth value of p and (not q)? A) Neither B) Both C) True D) False **Answer: D** — p is False and q is False, so p and (not q) is False.
46. |A| = 17 and |B| = 3. What is |A x B| (Cartesian product)? A) 36 B) 45 C) 51 D) 60 **Answer: C** — |A x B| = |A| x |B| = 17 x 3 = 51.
47. Let p: '15 is divisible by 5' and q: '22 > 23'. What is the truth value of not p? A) True B) False C) Neither D) Both **Answer: B** — p is True and q is False, so not p is False.
48. If A = {13, 14, 15, 16, 17} and B = {16, 17, 18, 19, 20}, what is A symmetric difference B? A) {13, 14, 15, 18, 19, 20} as used in this course B) {13, 14, 15} C) {13, 14, 15, 16, 17, 18, 19, 20} D) {16, 17} **Answer: A** — Apply the definition of A symmetric difference B element by element to get {13, 14, 15, 18, 19, 20}.
49. Let p: '4 is divisible by 2' and q: '11 > 12'. What is the truth value of p and q? A) True B) Neither C) Both D) False **Answer: D** — p is True and q is False, so p and q is False.
50. Let p: '13 is divisible by 3' and q: '20 > 21'. What is the truth value of not (p and q)? A) Neither B) True C) Both D) False **Answer: B** — p is False and q is False, so not (p and q) is True.
51. In a class of 21 students, 10 study maths, 11 study physics and 3 study both. How many study neither? A) 3.0 B) 9 C) 4.0 D) 6 **Answer: A** — Study at least one: 10+11-3 = 18; neither = 21-18 = 3.
52. Let p: '37 is divisible by 2' and q: '44 > 45'. What is the truth value of not (p or q)? A) False B) Neither C) True D) Both **Answer: C** — p is False and q is False, so not (p or q) is True.
53. Let p: '21 is divisible by 2' and q: '28 > 29'. What is the truth value of p or q? A) True B) Neither C) False D) Both **Answer: C** — p is False and q is False, so p or q is False.
54. If A = {6, 7, 8, 9, 10} and B = {9, 10, 11, 12, 13}, what is B - A? A) {9, 10} B) {6, 7, 8, 9, 10, 11, 12, 13} C) {6, 7, 8} D) {11, 12, 13} **Answer: D** — Apply the definition of B - A element by element to get {11, 12, 13}.
55. Let p: '31 is divisible by 3' and q: '38 > 39'. What is the truth value of p -> q? A) Both B) True C) False D) Neither **Answer: B** — p is False and q is False, so p -> q is True.
56. If A = {14, 15, 16, 17, 18} and B = {17, 18, 19, 20, 21}, what is A intersect B? A) {17, 18} B) {14, 15, 16} C) {19, 20, 21} D) {14, 15, 16, 17, 18, 19, 20, 21} **Answer: A** — Apply the definition of A intersect B element by element to get {17, 18}.
57. |A| = 9, |B| = 7 and |A intersect B| = 4. What is |A union B|? A) 12 B) 11 C) 10 D) 16 **Answer: A** — |A union B| = |A|+|B|-|A intersect B| = 9+7-4 = 12.
58. Let p: '8 is divisible by 3' and q: '15 > 16'. What is the truth value of q -> p? A) Neither B) True C) False D) Both **Answer: B** — p is False and q is False, so q -> p is True.
59. In mathematics for natural sciences, a set has 9 elements. How many proper subsets does it have? A) 52 B) 49 C) 53 D) 511 **Answer: D** — Proper subsets = 2^n - 1 = 2^9 - 1 = 511.
60. If A = {6, 7, 8, 9, 10} and B = {9, 10, 11, 12, 13}, what is A - B? A) {6, 7, 8, 9, 10, 11, 12, 13} B) {9, 10} C) {6, 7, 8} D) {11, 12, 13} **Answer: C** — Apply the definition of A - B element by element to get {6, 7, 8}.
61. In mathematics for natural sciences, a set has 3 elements. How many subsets does it have? A) 5 B) 9 C) 6 D) 8 **Answer: D** — Subsets = 2^n = 2^3 = 8.
62. Let p: '18 is divisible by 5' and q: '25 > 26'. What is the truth value of p <-> q? A) True B) Neither C) Both D) False **Answer: A** — p is False and q is False, so p <-> q is True.
63. If A = {7, 8, 9, 10, 11} and B = {10, 11, 12, 13, 14}, what is A union B? A) {12, 13, 14 } B) {7, 8, 9} C) {7, 8, 9, 10, 11, 12, 13, 14} D) {10, 11} **Answer: C** — Apply the definition of A union B element by element to get {7, 8, 9, 10, 11, 12, 13, 14}.
64. Let p: '6 is divisible by 2' and q: '13 > 14'. What is the truth value of (not p) or q? A) Both B) False C) True D) Neither **Answer: B** — p is True and q is False, so (not p) or q is False.
65. Let p: '33 is divisible by 2' and q: '40 > 41'. What is the truth value of p and (not q)? A) True B) False C) Neither D) Both **Answer: B** — p is False and q is False, so p and (not q) is False.
66. |A| = 16 and |B| = 7. What is |A x B| (Cartesian product)? A) 10 B) 12 C) 11 D) 112 **Answer: D** — |A x B| = |A| x |B| = 16 x 7 = 112.
67. Let p: '29 is divisible by 2' and q: '36 > 37'. What is the truth value of not p? A) False B) Neither C) True D) Both **Answer: C** — p is False and q is False, so not p is True.
68. If A = {12, 13, 14, 15, 16} and B = {15, 16, 17, 18, 19}, what is A symmetric difference B? A) {12, 13, 14, 17, 18, 19} in the sense used here B) {12, 13, 14, 15, 16, 17, 18, 19} C) {12, 13, 14} D) {15, 16} **Answer: A** — Apply the definition of A symmetric difference B element by element to get {12, 13, 14, 17, 18, 19}.
69. Let p: '30 is divisible by 5' and q: '37 > 38'. What is the truth value of p and q? A) True B) False C) Neither D) Both **Answer: B** — p is True and q is False, so p and q is False.
70. Let p: '23 is divisible by 3' and q: '30 > 31'. What is the truth value of not (p and q)? A) Neither B) False C) Both D) True **Answer: D** — p is False and q is False, so not (p and q) is True.
71. In a class of 31 students, 16 study maths, 17 study physics and 3 study both. How many study neither? A) 1.0 B) 2.0 C) 4 D) 3 **Answer: A** — Study at least one: 16+17-3 = 30; neither = 31-30 = 1.
72. Let p: '10 is divisible by 3' and q: '17 > 18'. What is the truth value of not (p or q)? A) Neither B) False C) True D) Both **Answer: C** — p is False and q is False, so not (p or q) is True.
73. Let p: '11 is divisible by 2' and q: '18 > 19'. What is the truth value of p or q? A) Both B) True C) Neither D) False **Answer: D** — p is False and q is False, so p or q is False.
74. If A = {13, 14, 15, 16, 17} and B = {16, 17, 18, 19, 20}, what is B - A? A) {16, 17} B) {13, 14, 15} C) {18, 19, 20} D) {13, 14, 15, 16, 17, 18, 19, 20} **Answer: C** — Apply the definition of B - A element by element to get {18, 19, 20}.
75. Let p: '14 is divisible by 5' and q: '21 > 22'. What is the truth value of p -> q? A) False B) True C) Both D) Neither **Answer: B** — p is False and q is False, so p -> q is True.
76. If A = {8, 9, 10, 11, 12} and B = {11, 12, 13, 14, 15}, what is A intersect B? A) {11, 12} B) {8, 9, 10, 11, 12, 13, 14, 15} C) {13, 14, 15} D) {8, 9, 10} **Answer: A** — Apply the definition of A intersect B element by element to get {11, 12}.
77. |A| = 15, |B| = 13 and |A intersect B| = 2. What is |A union B|? A) 26 B) 23 C) 32 D) 29 **Answer: A** — |A union B| = |A|+|B|-|A intersect B| = 15+13-2 = 26.
78. Let p: '35 is divisible by 2' and q: '42 > 43'. What is the truth value of q -> p? A) Neither B) True C) False D) Both **Answer: B** — p is False and q is False, so q -> p is True.
79. A set has 17 elements. How many proper subsets does it have? A) 13109 B) 13108 C) 131071 D) 13105 **Answer: C** — Proper subsets = 2^n - 1 = 2^17 - 1 = 131071.
80. If A = {1, 2, 3, 4, 5} and B = {4, 5, 6, 7, 8}, what is A - B? A) {6, 7, 8} B) {1, 2, 3, 4, 5, 6, 7, 8} C) {4, 5} D) {1, 2, 3} **Answer: D** — Apply the definition of A - B element by element to get {1, 2, 3}.
81. A set has 16 elements. How many subsets does it have? A) 65536 B) 9011 C) 4915 D) 2457 **Answer: A** — Subsets = 2^n = 2^16 = 65536.
82. Let p: '12 is divisible by 2' and q: '19 > 20'. What is the truth value of p <-> q? A) Neither B) True C) False D) Both **Answer: C** — p is True and q is False, so p <-> q is False.
83. If A = {5, 6, 7, 8, 9} and B = {8, 9, 10, 11, 12}, what is A union B? A) {10, 11, 12 } B) {5, 6, 7} C) {8, 9} D) {5, 6, 7, 8, 9, 10, 11, 12} **Answer: D** — Apply the definition of A union B element by element to get {5, 6, 7, 8, 9, 10, 11, 12}.
84. Let p: '36 is divisible by 2' and q: '43 > 44'. What is the truth value of (not p) or q? A) Both B) False C) True D) Neither **Answer: B** — p is True and q is False, so (not p) or q is False.

### Real and Complex Numbers

85. Compute (5 + i) x (2i). A) -2 + 10i B) 10i C) -2 + 7i D) 2 + 11i **Answer: A** — Multiply out using i^2=-1: real 5x0-1x2=-2, imag 5x2+1x0=10.
86. What is the modulus |-2|? A) 4 B) 0 C) 3 D) 2 **Answer: D** — |z| = sqrt(-2^2+0^2) = sqrt(4) = 2.
87. What is the modulus |-i|? A) 0 B) 3 C) 1 D) 5 **Answer: C** — |z| = sqrt(0^2+-1^2) = sqrt(1) = 1.
88. If z = 1, what is z x conjugate(z)? A) 3 B) 1 C) 4 D) 2 **Answer: B** — z z-bar = a^2+b^2 = 1+0 = 1.
89. If z = i, what is z x conjugate(z)? A) 7 B) 1.0 C) -8 D) 2.0 **Answer: B** — z z-bar = a^2+b^2 = 0+1 = 1.
90. z = a+bi equals c+di exactly when A) a+b = c+d B) |z| values of both are equal C) a=d and b=c D) a=c and b=d **Answer: D** — Real and imaginary parts must match separately.
91. What is the modulus |-4 - 3i|? A) 6 B) 2 C) 5 D) 7 **Answer: C** — |z| = sqrt(-4^2+-3^2) = sqrt(25) = 5.
92. Compute (-3 + 3i) x (2i). A) -6 - 6i B) -6 - 9i C) 6 - 5i D) -4 - 6i **Answer: A** — Multiply out using i^2=-1: real -3x0-3x2=-6, imag -3x2+3x0=-6.
93. If z = -i, what is z + conjugate(z)? A) 3 B) 6 C) 0 D) 2 **Answer: C** — z + z-bar = 2 Re(z) = 2x0 = 0.
94. Compute (3 - i) x (1 + 2i). A) 5 + 2i B) -5 + 6i C) 7 + 5i D) 5 + 5i **Answer: D** — Multiply out using i^2=-1: real 3x1--1x2=5, imag 3x2+-1x1=5.
95. |a+b| <= |a|+|b| is called A) the triangle inequality B) the completeness property of reals C) the well-ordering axiom for naturals D) the reverse triangle inequality form **Answer: A** — Triangle inequality for absolute value/modulus.
96. If z = 8i, what is z x conjugate(z)? A) 67 B) 64 C) 70 D) 55 **Answer: B** — z z-bar = a^2+b^2 = 0+64 = 64.
97. If z = -3 + i, what is z + conjugate(z)? A) -8 B) -2 C) -6 D) -7 **Answer: C** — z + z-bar = 2 Re(z) = 2x-3 = -6.
98. What is 1^2 + 2^2 + ... + 3^2? A) 14 B) 5 C) 20 D) 17 **Answer: A** — n(n+1)(2n+1)/6 with n=3 gives 14.
99. If z = i, what is z + conjugate(z)? A) 2 B) 0 C) 5 D) 3 **Answer: B** — z + z-bar = 2 Re(z) = 2x0 = 0.
100. De Moivre: (cos t + i sin t)^n equals A) cos(t^n) + i sin(t^n) with powers B) n cos t + i n sin t C) cos(nt) - i sin(nt) D) cos(nt) + i sin(nt) under the stated conditions **Answer: D** — Raise modulus to n and multiply argument by n.
101. Compute (-2 + i) x (4 + 2i). A) -8 B) -10 C) 10 + i D) -10 - 3i **Answer: B** — Multiply out using i^2=-1: real -2x4-1x2=-10, imag -2x2+1x4=0.
102. Sum of the first 17 odd numbers 1+3+...+33 equals? A) 290.0 B) 340 C) 255 D) 289.0 **Answer: D** — First n odd numbers sum to n^2 = 17^2 = 289.
103. Compute (-4 - 4i) x (-1 + 2i). A) 12 - 4i B) -12 - 3i C) 14 - 4i D) 12 - 7i **Answer: A** — Multiply out using i^2=-1: real -4x-1--4x2=12, imag -4x2+-4x-1=-4.
104. If z = 7 + 7i, what is z x conjugate(z)? A) 92 B) 96 C) 98 D) 95 **Answer: C** — z z-bar = a^2+b^2 = 49+49 = 98.
105. Between any two distinct rationals there is A) exactly one irrational and no more B) an integer in every single case C) no other rational number at all D) another rational number **Answer: D** — Midpoint of two rationals is rational: Q is dense.
106. If z = -5 - 5i, what is z + conjugate(z)? A) -13 B) -8 C) -10 D) -5 **Answer: C** — z + z-bar = 2 Re(z) = 2x-5 = -10.
107. Compute (3i) x (-3 + 2i). A) -6 - 12i B) -6 - 9i C) 6 - 8i D) -4 - 9i **Answer: B** — Multiply out using i^2=-1: real 0x-3-3x2=-6, imag 0x2+3x-3=-9.
108. Compute (i) x (2 + 2i). A) -2 + 2i B) -2 - i C) 2 + 3i D) 2i **Answer: A** — Multiply out using i^2=-1: real 0x2-1x2=-2, imag 0x2+1x2=2.
109. If z = 4 - i, what is z + conjugate(z)? A) 7 B) 8 C) 6 D) 9 **Answer: B** — z + z-bar = 2 Re(z) = 2x4 = 8.
110. Compute (-2 + 3i) x (2 + 2i). A) -8 + 2i B) 10 + 3i C) -10 - i D) -10 + 2i **Answer: D** — Multiply out using i^2=-1: real -2x2-3x2=-10, imag -2x2+3x2=2.
111. If z = -4, what is z + conjugate(z)? A) -8 B) -6 C) 2 D) -5 **Answer: A** — z + z-bar = 2 Re(z) = 2x-4 = -8.
112. Argument of z = -1 + i (principal) is A) pi/2 B) pi/4 C) 3pi/4 D) -3pi/4 **Answer: C** — Point (-1,1) is in quadrant II at angle 135 degrees = 3pi/4.
113. If z = -1 - 3i, what is z x conjugate(z)? A) 1 B) 16 C) 13 D) 10 **Answer: D** — z z-bar = a^2+b^2 = 1+9 = 10.
114. If z = -i, what is z x conjugate(z)? A) 4 B) 1 C) 7 D) 3 **Answer: B** — z z-bar = a^2+b^2 = 0+1 = 1.
115. What is i^30? A) -1 B) i C) -i D) 1 **Answer: A** — i powers cycle i,-1,-i,1 with period 4; 30 mod 4 = 2, so i^30 = -1.
116. If z = -5 + i, what is z x conjugate(z)? A) 20 B) 38 C) 26 D) 23 **Answer: C** — z z-bar = a^2+b^2 = 25+1 = 26.
117. If z = 2 + 3i, what is z + conjugate(z)? A) 4 B) 6 C) 5 D) 3 **Answer: A** — z + z-bar = 2 Re(z) = 2x2 = 4.
118. For S = (8, 10], what are sup S and inf S? A) no supremum and no infimum exist B) sup 10, inf 8 as described in the course module C) sup 8 D) sup 11 **Answer: B** — Values approach 8 from above and reach 10; sup=10 (also max), inf=8 (no min).
119. Compute (-2 - i) x (2i). A) 2 - 7i B) 4 - 4i C) 2 - 4i D) -2 - 3i **Answer: C** — Multiply out using i^2=-1: real -2x0--1x2=2, imag -2x2+-1x0=-4.
120. If z = 4 - i, what is z x conjugate(z)? A) 18.0 B) 23 C) 26 D) 17.0 **Answer: D** — z z-bar = a^2+b^2 = 16+1 = 17.
121. Compute (3i) x (2i). A) 6 + i B) -4 C) -6 D) -6 - 3i **Answer: C** — Multiply out using i^2=-1: real 0x0-3x2=-6, imag 0x2+3x0=0.
122. Compute (3) x (2i). A) 6i B) 3i C) 7i D) 2 + 6i **Answer: A** — Multiply out using i^2=-1: real 3x0-0x2=0, imag 3x2+0x0=6.
123. Which number is irrational? A) -5 B) 0.333... C) 22/7 D) sqrt(2) **Answer: D** — sqrt(2) cannot be written as p/q; the others are rational.
124. Compute (-3 - 3i) x (2i). A) 8 - 6i B) 6 - 6i C) 6 - 9i D) -6 - 5i **Answer: B** — Multiply out using i^2=-1: real -3x0--3x2=6, imag -3x2+-3x0=-6.
125. What is the modulus |-3 + 4i|? A) 5.0 B) 6.0 C) 4 D) 3 **Answer: A** — |z| = sqrt(-3^2+4^2) = sqrt(25) = 5.
126. Compute (-i) x (1 + 2i). A) 4 - i B) -2 C) 2 - 4i D) 2 - i **Answer: D** — Multiply out using i^2=-1: real 0x1--1x2=2, imag 0x2+-1x1=-1.
127. Compute (2) x (-2 + 2i). A) -2 + 4i B) -4 + i C) -4 + 4i D) 4 + 5i **Answer: C** — Multiply out using i^2=-1: real 2x-2-0x2=-4, imag 2x2+0x-2=4.
128. Completeness of R means A) every set of reals has a maximum element B) bounded-above sets have a supremum in R as used in this course C) every real number is a rational number D) rationals fill every gap on the line **Answer: B** — Completeness: non-empty bounded-above sets have sup in R.
129. Induction proof needs which two parts? A) Base case and inductive step in the sense used here B) Inductive step C) Two examples and a diagram drawn well D) Base case **Answer: A** — Base P(n0) plus P(k)->P(k+1) proves all n>=n0.
130. Multiplicative inverse of z != 0 is A) conjugate(z) x |z|^2 multiplied up B) conjugate(z)/|z|^2 C) z/|z|^2 without the conjugate part D) -z **Answer: B** — 1/z = z-bar/(z z-bar) = z-bar/|z|^2.
131. If z = -2i, what is z + conjugate(z)? A) 1 B) 2 C) 0 D) 3 **Answer: C** — z + z-bar = 2 Re(z) = 2x0 = 0.
132. What is 1 + 2 + ... + 16? A) 16 B) 10 C) 18 D) 136 **Answer: D** — n(n+1)/2 = 16x17/2 = 136.
133. What is the modulus |i|? A) 0 B) 1 C) 3 D) 2 **Answer: B** — |z| = sqrt(0^2+1^2) = sqrt(1) = 1.
134. What is the modulus |5i|? A) 7 B) 2 C) 6 D) 5 **Answer: D** — |z| = sqrt(0^2+5^2) = sqrt(25) = 5.
135. Well-ordering axiom says A) every non-empty set of naturals has a least element B) every set of reals has a least element exactly C) natural numbers have a largest element D) every integer is a natural number too **Answer: A** — Least element exists for non-empty subsets of N.
136. Solve |x - 8| <= 2: the solution interval length is? A) 7 B) 2 C) 4 D) 6 **Answer: C** — |x-8|<=2 gives [6, 10], length 4.
137. Compute (-1 + i) x (2i). A) 2 - i B) -2 - 2i C) -2 - 5i D) -2i **Answer: B** — Multiply out using i^2=-1: real -1x0-1x2=-2, imag -1x2+1x0=-2.
138. What is the modulus |2|? A) 5 B) 4 C) 2 D) 8 **Answer: C** — |z| = sqrt(2^2+0^2) = sqrt(4) = 2.
139. If z = -2, what is z x conjugate(z)? A) 4 B) 6 C) 2 D) 7 **Answer: A** — z z-bar = a^2+b^2 = 4+0 = 4.
140. What is the modulus |-3 - 4i|? A) 8 B) 2 C) 7 D) 5 **Answer: D** — |z| = sqrt(-3^2+-4^2) = sqrt(25) = 5.
141. Compute (-2 + 5i) x (2i). A) -8 - 4i B) -10 - 4i C) -10 - 7i D) 10 - 3i **Answer: B** — Multiply out using i^2=-1: real -2x0-5x2=-10, imag -2x2+5x0=-4.
142. Compute (5 - i) x (-1 + 2i). A) 3 + 12i B) -3 + 8i C) -3 + 11i D) -1 + 11i **Answer: C** — Multiply out using i^2=-1: real 5x-1--1x2=-3, imag 5x2+-1x-1=11.
143. If z = -6i, what is z x conjugate(z)? A) 33 B) 48 C) 30 D) 36 **Answer: D** — z z-bar = a^2+b^2 = 0+36 = 36.
144. If z = 2 + i, what is z + conjugate(z)? A) 4 B) 5 C) 1 D) 6 **Answer: A** — z + z-bar = 2 Re(z) = 2x2 = 4.
145. What is 1^2 + 2^2 + ... + 18^2? A) 216 B) 2109 C) 207 D) 201 **Answer: B** — n(n+1)(2n+1)/6 with n=18 gives 2109.
146. Compute (1 + i) x (-2 + 2i). A) -4 B) 4 + i C) -4 - 3i D) -2 **Answer: A** — Multiply out using i^2=-1: real 1x-2-1x2=-4, imag 1x2+1x-2=0.
147. Sum of the first 20 odd numbers 1+3+...+39 equals? A) 44 B) 34 C) 400 D) 50 **Answer: C** — First n odd numbers sum to n^2 = 20^2 = 400.
148. Compute (1 - 2i) x (-2 + 2i). A) 4 + 6i B) -2 + 7i C) 2 + 3i D) 2 + 6i **Answer: D** — Multiply out using i^2=-1: real 1x-2--2x2=2, imag 1x2+-2x-2=6.
149. If z = -1 + 6i, what is z x conjugate(z)? A) 37 B) 52 C) 43 D) 28 **Answer: A** — z z-bar = a^2+b^2 = 1+36 = 37.
150. If z = -5 - 2i, what is z + conjugate(z)? A) -6 B) -9.0 C) -10.0 D) -12 **Answer: C** — z + z-bar = 2 Re(z) = 2x-5 = -10.
151. Compute (4i) x (2 + 2i). A) -6 + 8i B) -8 + 8i C) 8 + 9i D) -8 + 5i **Answer: B** — Multiply out using i^2=-1: real 0x2-4x2=-8, imag 0x2+4x2=8.
152. Compute (i) x (-1 + 2i). A) 2 B) -i C) -2 - 4i D) -2 - i **Answer: D** — Multiply out using i^2=-1: real 0x-1-1x2=-2, imag 0x2+1x-1=-1.
153. If z = 6 - i, what is z + conjugate(z)? A) 9 B) 12 C) 14 D) 17 **Answer: B** — z + z-bar = 2 Re(z) = 2x6 = 12.
154. Compute (-2 + 4i) x (-2 + 2i). A) -4 - 12i B) -2 - 12i C) -4 - 15i D) 4 - 11i **Answer: A** — Multiply out using i^2=-1: real -2x-2-4x2=-4, imag -2x2+4x-2=-12.
155. If z = 2, what is z + conjugate(z)? A) 7 B) 6 C) 2 D) 4 **Answer: D** — z + z-bar = 2 Re(z) = 2x2 = 4.
156. If z = -2 - 3i, what is z x conjugate(z)? A) 25 B) 7 C) 13 D) 10 **Answer: C** — z z-bar = a^2+b^2 = 4+9 = 13.
157. What is i^42? A) i B) -i C) 1 D) -1 **Answer: D** — i powers cycle i,-1,-i,1 with period 4; 42 mod 4 = 2, so i^42 = -1.
158. If z = 2 + i, what is z x conjugate(z)? A) 2 B) 5.0 C) 6.0 D) 17 **Answer: B** — z z-bar = a^2+b^2 = 4+1 = 5.
159. If z = 3 + 7i, what is z + conjugate(z)? A) 4 B) 9 C) 6 D) 8 **Answer: C** — z + z-bar = 2 Re(z) = 2x3 = 6.
160. For S = (1, 6], what are sup S and inf S? A) sup 6, inf 1 under the stated conditions B) no supremum and no infimum exist C) sup 1 D) sup 7 **Answer: A** — Values approach 1 from above and reach 6; sup=6 (also max), inf=1 (no min).
161. Compute (1 - i) x (2i). A) 4 + 2i B) -2 + 3i C) 2 - i D) 2 + 2i **Answer: D** — Multiply out using i^2=-1: real 1x0--1x2=2, imag 1x2+-1x0=2.
162. If z = 5 - i, what is z x conjugate(z)? A) 32 B) 26 C) 20 D) 35 **Answer: B** — z z-bar = a^2+b^2 = 25+1 = 26.
163. Compute (-3i) x (2i). A) 6 B) 6 - 3i C) -6 + i D) 8 **Answer: A** — Multiply out using i^2=-1: real 0x0--3x2=6, imag 0x2+-3x0=0.
164. Compute (0) x (2i). A) -3i B) 2 C) 0 D) i **Answer: C** — Multiply out using i^2=-1: real 0x0-0x2=0, imag 0x2+0x0=0.
165. Compute (-1 - 2i) x (2i). A) 4 - 5i B) 6 - 2i C) 4 - 2i D) -4 - i **Answer: C** — Multiply out using i^2=-1: real -1x0--2x2=4, imag -1x2+-2x0=-2.
166. What is the modulus |4 + 3i|? A) 11 B) 5.0 C) 8 D) 6.0 **Answer: B** — |z| = sqrt(4^2+3^2) = sqrt(25) = 5.
167. Compute (-i) x (4 + 2i). A) 2 - 4i B) 4 - 4i C) 2 - 7i D) -2 - 3i **Answer: A** — Multiply out using i^2=-1: real 0x4--1x2=2, imag 0x2+-1x4=-4.
168. Compute (3) x (3 + 2i). A) 9 + 3i B) -9 + 7i C) 11 + 6i D) 9 + 6i **Answer: D** — Multiply out using i^2=-1: real 3x3-0x2=9, imag 3x2+0x3=6.

### Functions

169. f(x) = x^2-5x+2. What is f(4)? A) 0 B) 4 C) 1 D) -2 **Answer: D** — Substitute x=4: 1x4^2 - 5x4 + 2 = -2.
170. f(x) = -x^2-4x+2. What is f(0)? A) 4 B) 2 C) 0 D) 8 **Answer: B** — Substitute x=0: -1x0^2 - 4x0 + 2 = 2.
171. f(x) = 5x - 6. What is f^-1(9)? A) 6 B) 9 C) 3 D) 0 **Answer: C** — Solve 5x - 6 = 9: x = (9 - (-6))/5 = 3.
172. Quadratic -x^2+3x+3 = 0: sum of roots is? A) 3 B) 5 C) 1 D) 6 **Answer: A** — Sum of roots = -b/a = -(3)/-1 = 3.
173. f(x) = 2. What is f(0)? A) 8 B) 4 C) 0 D) 2 **Answer: D** — Substitute x=0: 0x0^2 + 0x0 + 2 = 2.
174. Domain of ln x is A) x > 0 B) x < 0 on the negative side C) all real x without restriction D) x >= 0 including zero itself **Answer: A** — Log argument must be positive.
175. Solve 2^(x) = 2. x = ? A) 5 B) 0 C) 1 D) 3 **Answer: C** — 2 = 2^1, so x = 1.
176. f(x) = -3x^2+2. What is f(3)? A) -34 B) -25 C) -19 D) -10 **Answer: B** — Substitute x=3: -3x3^2 + 0x3 + 2 = -25.
177. Quadratic x^2+3 = 0: sum of roots is? A) -5 B) 0.0 C) 5 D) 1.0 **Answer: B** — Sum of roots = -b/a = -(0)/1 = 0.
178. Quadratic x^2+7x+3 = 0: sum of roots is? A) -7 B) 3 C) -5 D) -2 **Answer: A** — Sum of roots = -b/a = -(7)/1 = -7.
179. Horizontal asymptote of (2x^2+1)/(x^2-1) is A) y = 0 B) none C) y = 1 D) y = 2 **Answer: D** — Equal degrees: ratio of leading coefficients 2/1.
180. Quadratic 3x^2+7x+6 = 0: product of roots is? A) 7 B) 4 C) 2 D) 0 **Answer: C** — Product of roots = c/a = 6/3 = 2.
181. Domain of f(x) = sqrt(x - 8) starts at x = ? A) 5 B) 6 C) 8 D) 9 **Answer: C** — Need x - 8 >= 0, so x >= 8; domain [8, infinity).
182. Quadratic 4x^2+x+3 = 0: sum of roots is? A) -1/4 B) 3/4 C) 7/4 D) -13/4 **Answer: A** — Sum of roots = -b/a = -(1)/4 = -1/4.
183. Quadratic -x^2-x+3 = 0: sum of roots is? A) 2 B) -4 C) 5 D) -1 **Answer: D** — Sum of roots = -b/a = -(-1)/-1 = -1.
184. Quadratic -x^2-3x+6 = 0: product of roots is? A) -2 B) -6 C) -8 D) -7 **Answer: B** — Product of roots = c/a = 6/-1 = -6.
185. f(x) = x+2. What is f(-1)? A) 2.0 B) -2 C) 7 D) 1.0 **Answer: D** — Substitute x=-1: 0x-1^2 + 1x-1 + 2 = 1.
186. Quadratic 2x^2-x+6 = 0: product of roots is? A) 4 B) 3 C) 5 D) 2 **Answer: B** — Product of roots = c/a = 6/2 = 3.
187. f(x) = -x^2-x+2. What is f(2)? A) -2 B) 5 C) -4 D) -6 **Answer: C** — Substitute x=2: -1x2^2 - 1x2 + 2 = -4.
188. f(x) = 3x^2+x+2. What is f(1)? A) 6.0 B) 7.0 C) 12 D) 3 **Answer: A** — Substitute x=1: 3x1^2 + 1x1 + 2 = 6.
189. Quadratic -x^2+3 = 0: sum of roots is? A) 2 B) 0 C) 3 D) 5 **Answer: B** — Sum of roots = -b/a = -(0)/-1 = 0.
190. Remainder dividing f(x) by (x-c) is A) f'(c) B) c itself C) f(c) D) 0 in every case without exception **Answer: C** — Remainder theorem.
191. cosh^2 x - sinh^2 x equals A) 1 B) e^(2x) C) 0 D) 3 **Answer: A** — Hyperbolic identity has a minus: cosh^2-sinh^2=1.
192. One-to-one means A) the graph passes the vertical line test B) domain equals codomain exactly here C) every output is hit at least once D) different inputs give different outputs as described in the course module **Answer: D** — Injective: f(a)=f(b) forces a=b; horizontal line test.
193. f(x) = -3x+2. What is f(3)? A) -4 B) -1 C) -5 D) -7 **Answer: D** — Substitute x=3: 0x3^2 - 3x3 + 2 = -7.
194. f(x) = -2x + 6. What is f^-1(0)? A) 3.0 B) 4.0 C) 2 D) 5 **Answer: A** — Solve -2x + 6 = 0: x = (0 - (6))/-2 = 3.
195. Quadratic x^2+6 = 0: product of roots is? A) 3 B) 6 C) 8 D) 4 **Answer: B** — Product of roots = c/a = 6/1 = 6.
196. f(x) = x^2+2. What is f(-1)? A) 5 B) 6 C) 3 D) 9 **Answer: C** — Substitute x=-1: 1x-1^2 + 0x-1 + 2 = 3.
197. Quadratic -3x^2-4x+3 = 0: sum of roots is? A) -19/3 B) -4/3 C) 5/3 D) -10/3 **Answer: B** — Sum of roots = -b/a = -(-4)/-3 = -4/3.
198. f(x) = 1x - 2. What is f(1)? A) 9 B) -6 C) -1 D) 4 **Answer: C** — f(1) = 1x1 - 2 = -1.
199. f(x) = x^2+x+2. What is f(3)? A) 23 B) 8 C) 20 D) 14 **Answer: D** — Substitute x=3: 1x3^2 + 1x3 + 2 = 14.
200. Quadratic -x^2-x+6 = 0: product of roots is? A) -6 B) -4 C) -9 D) -5 **Answer: A** — Product of roots = c/a = 6/-1 = -6.
201. f(x) = -x+2. What is f(1)? A) 3 B) 4 C) 2 D) 1 **Answer: D** — Substitute x=1: 0x1^2 - 1x1 + 2 = 1.
202. Quadratic 2x^2-2x+6 = 0: product of roots is? A) 0 B) 3 C) 5 D) 4 **Answer: B** — Product of roots = c/a = 6/2 = 3.
203. Quadratic 3x^2+3 = 0: sum of roots is? A) 5 B) 2 C) 0 D) 3 **Answer: C** — Sum of roots = -b/a = -(0)/3 = 0.
204. Quadratic x^2-x+6 = 0: product of roots is? A) 6 B) 9 C) 3 D) 8 **Answer: A** — Product of roots = c/a = 6/1 = 6.
205. Quadratic 3x^2+6x+3 = 0: sum of roots is? A) 1 B) -2 C) -4 D) -7 **Answer: B** — Sum of roots = -b/a = -(6)/3 = -2.
206. A function assigns to each input A) at least two output values B) every output value C) no output value in most cases D) exactly one output value as used in this course **Answer: D** — Function: one output per input; vertical line test.
207. Range of e^x is A) all real numbers without exception B) (-1, 1) like the tanh function C) (0, infinity) D) [0 **Answer: C** — Exponential is always positive, never zero.
208. f(x) = -x^2+x+2. What is f(0)? A) 2 B) 4 C) 5 D) 8 **Answer: A** — Substitute x=0: -1x0^2 + 1x0 + 2 = 2.
209. f(x) = -3x^2+4x+2. What is f(4)? A) -30 B) -24 C) -27 D) -39 **Answer: A** — Substitute x=4: -3x4^2 + 4x4 + 2 = -30.
210. Period of y = sin(3x) is 2pi/k where k = ? A) 5 B) 1 C) 8 D) 3 **Answer: D** — Period = 2pi/3, so 2pi/period = 3.
211. y = f(x - 3) shifts graph of f A) up by 3 along the y-axis instead B) down by 3 along the y-axis here C) right by 3 D) left by 3 along the x-axis here **Answer: C** — f(x-h) shifts right by h.
212. f(x) = -5x + 8. What is f(-3)? A) 20 B) 23 C) 24 D) 25 **Answer: B** — f(-3) = -5x-3 + 8 = 23.
213. Quadratic x^2-x+3 = 0: sum of roots is? A) 1 B) 4 C) 3 D) 2 **Answer: A** — Sum of roots = -b/a = -(-1)/1 = 1.
214. Quadratic -x^2+x+3 = 0: sum of roots is? A) 4 B) 3 C) 1 D) 2 **Answer: C** — Sum of roots = -b/a = -(1)/-1 = 1.
215. Quadratic -x^2+6 = 0: product of roots is? A) -4 B) -1 C) -9 D) -6 **Answer: D** — Product of roots = c/a = 6/-1 = -6.
216. Quadratic 6x^2-x+3 = 0: sum of roots is? A) 31/6 B) 1/6 C) -17/6 D) 13/6 **Answer: B** — Sum of roots = -b/a = -(-1)/6 = 1/6.
217. Quadratic -x^2+x+6 = 0: product of roots is? A) -5.0 B) -8 C) -3 D) -6.0 **Answer: D** — Product of roots = c/a = 6/-1 = -6.
218. Discriminant b^2-4ac < 0 means quadratic has A) two non-real complex roots in the sense used here B) two distinct real roots C) no roots of any kind whatsoever D) one repeated real root **Answer: A** — Negative discriminant: conjugate complex pair.
219. sin(pi/6) equals A) sqrt(3)/2 B) 1 C) 1/2 D) sqrt(2)/2 **Answer: C** — Exact value sin 30 degrees = 1/2.
220. f(x) = x^7 is which type of function? A) neither even nor odd at all B) odd C) both even and odd together D) even **Answer: B** — f(-x) = (-x)^7 = -f(x), so f is odd.
221. f(x)=x^2, g(x)=x + 6. (f o g)(9) = ? A) 225 B) 23 C) 24 D) 21 **Answer: A** — g(9) = 15; f(15) = 15^2 = 225.
222. f(x) = x^2-x+2. What is f(0)? A) 3.0 B) 8 C) 11 D) 2.0 **Answer: D** — Substitute x=0: 1x0^2 - 1x0 + 2 = 2.
223. Quadratic x^2+x+3 = 0: sum of roots is? A) 2 B) -1 C) -6 D) -3 **Answer: B** — Sum of roots = -b/a = -(1)/1 = -1.
224. Quadratic x^2-3x+3 = 0: sum of roots is? A) 0 B) 5 C) 3.0 D) 4.0 **Answer: C** — Sum of roots = -b/a = -(-3)/1 = 3.
225. Quadratic x^2-5x+6 = 0: product of roots is? A) 6 B) 1 C) 8 D) 4 **Answer: A** — Product of roots = c/a = 6/1 = 6.
226. f(x) = -x^2+5x+2. What is f(1)? A) 8 B) 6 C) 4 D) 9 **Answer: B** — Substitute x=1: -1x1^2 + 5x1 + 2 = 6.
227. Quadratic 3x^2+x+6 = 0: product of roots is? A) 4 B) 5 C) 2 D) 0 **Answer: C** — Product of roots = c/a = 6/3 = 2.
228. Quadratic -4x^2+6 = 0: product of roots is? A) -1 / 2 B) 1/2 C) -9/2 D) -3/2 **Answer: D** — Product of roots = c/a = 6/-4 = -3/2.
229. Quadratic -x^2-4x+3 = 0: sum of roots is? A) -3 B) -4 C) -2 D) -5 **Answer: B** — Sum of roots = -b/a = -(-4)/-1 = -4.
230. Quadratic -x^2+6x+6 = 0: product of roots is? A) -9 B) -3 C) -6 D) 0 **Answer: C** — Product of roots = c/a = 6/-1 = -6.
231. Graph of f^-1 is f reflected in A) the x-axis B) the line y = -x through the origin C) the y-axis D) the line y = x under the stated conditions **Answer: D** — Inverse swaps coordinates: reflection in y=x.
232. f(x) = 5x^2-3x+2. What is f(-2)? A) 28 B) 37 C) 22 D) 13 **Answer: A** — Substitute x=-2: 5x-2^2 - 3x-2 + 2 = 28.
233. Amplitude of y = 4 sin(3x) is? A) 6 B) 1 C) 4 D) 7 **Answer: C** — Amplitude = |A| = 4.
234. Vertical asymptote of f(x) = 1/(x - 4) is x = ? A) 2 B) 6 C) 7 D) 4 **Answer: D** — Denominator zero at x = 4 with numerator non-zero: vertical asymptote x = 4.
235. log_2(16) = ? A) 5 B) 4 C) 3 D) 6 **Answer: B** — 2^4 = 16, so log_2(16) = 4.
236. f(x) = 3x^2-x+2. What is f(3)? A) 26 B) 20 C) 35 D) 11 **Answer: A** — Substitute x=3: 3x3^2 - 1x3 + 2 = 26.
237. f(x) = x^2+6x+2. What is f(3)? A) 23 B) 30.0 C) 38 D) 29.0 **Answer: D** — Substitute x=3: 1x3^2 + 6x3 + 2 = 29.
238. Period of tan x is A) pi B) 4pi C) pi/2 D) 2pi **Answer: A** — tan repeats every pi.
239. f(x) = -x^2+2. What is f(1)? A) 2.0 B) -2 C) 1.0 D) -5 **Answer: C** — Substitute x=1: -1x1^2 + 0x1 + 2 = 1.
240. Quadratic x^2+6x+6 = 0: product of roots is? A) 3 B) 6 C) 8 D) 7 **Answer: B** — Product of roots = c/a = 6/1 = 6.
241. f(x)=x^2, g(x)=x - 2. (f o g)(1) = ? A) 6 B) 1 C) 3 D) 4 **Answer: B** — g(1) = -1; f(-1) = -1^2 = 1.
242. Quadratic x^2+x+6 = 0: product of roots is? A) 9 B) 7.0 C) 6.0 D) 12 **Answer: C** — Product of roots = c/a = 6/1 = 6.
243. f(x) = x^2-2x+2. What is f(1)? A) 3 B) 4 C) 2 D) 1 **Answer: D** — Substitute x=1: 1x1^2 - 2x1 + 2 = 1.
244. f(x) = -x^2-2x+2. What is f(-2)? A) 2 B) 4 C) 0 D) 5 **Answer: A** — Substitute x=-2: -1x-2^2 - 2x-2 + 2 = 2.
245. f(x) = 3x - 4. What is f^-1(5)? A) 4.0 B) 1 C) 6 D) 3.0 **Answer: D** — Solve 3x - 4 = 5: x = (5 - (-4))/3 = 3.
246. Quadratic -x^2+6x+3 = 0: sum of roots is? A) 9 B) 4 C) 6 D) 1 **Answer: C** — Sum of roots = -b/a = -(6)/-1 = 6.
247. Solve 2^(x) = 4. x = ? A) 2 B) 5 C) 4 D) 8 **Answer: A** — 4 = 2^2, so x = 2.
248. f(x) = 2x^2+2. What is f(3)? A) 5 B) 20 C) 14 D) 29 **Answer: B** — Substitute x=3: 2x3^2 + 0x3 + 2 = 20.
249. Quadratic x^2+5x+3 = 0: sum of roots is? A) -3 B) -5 C) 0 D) -8 **Answer: B** — Sum of roots = -b/a = -(5)/1 = -5.
250. Quadratic 4x^2+2x+6 = 0: product of roots is? A) -1/2 B) 9/2 C) 7/2 D) 3/2 **Answer: D** — Product of roots = c/a = 6/4 = 3/2.
251. Domain of f(x) = sqrt(x - 3) starts at x = ? A) 3 B) 6 C) 0 D) 9 **Answer: A** — Need x - 3 >= 0, so x >= 3; domain [3, infinity).
252. Quadratic -3x^2+x+3 = 0: sum of roots is? A) -8/3 B) 10/3 C) 1/3 D) 19/3 **Answer: C** — Sum of roots = -b/a = -(1)/-3 = 1/3.

### Analytic Geometry

253. Eccentricity of hyperbola x^2/16 - y^2/9 = 1 is? A) 5/4 B) 13/4 C) 9/4 D) -7/4 **Answer: A** — e = c/a = 5/4 = 5/4 (>1 for hyperbola).
254. Major axis length of ellipse x^2/169 + y^2/25 = 1 is? A) 24 B) 26 C) 28 D) 30 **Answer: B** — Major axis = 2a = 2x13 = 26.
255. Tangent to circle at a point is A) parallel to the radius at that point B) at 45 degrees to radius C) through the centre of the circle D) perpendicular to radius there as described in the course module **Answer: D** — Radius to point of tangency is perpendicular to tangent.
256. Section formula midpoint is the case A) ratio 0:1 at the second endpoint B) ratio 1:2 from the first point C) ratio 1:1 D) ratio 2:1 from the first point **Answer: C** — Midpoint divides segment equally.
257. Rotation removing xy term uses A) sin(theta) = B/(A-C) in its place B) tan(theta) = B/(A+C) as the rule C) theta = B/(A-C) with no tangent D) tan(2 theta) = B/(A-C) as used in this course **Answer: D** — Rotate axes by theta with tan(2theta)=B/(A-C).
258. Distance from origin to line 8x + 15y - 17 = 0 is? A) 1.0 B) -2 C) 3 D) 2.0 **Answer: A** — |-17|/sqrt(8^2+15^2) = 17/17 = 1.
259. Ellipse x^2/25 + y^2/16 = 1: distance from centre to each focus c = ? A) 2 B) 7 C) 3 D) 1 **Answer: C** — c^2 = a^2-b^2 = 25-16 = 9, so c = 3; e = 3/5.
260. Eccentricity of a parabola is A) greater than 1 B) 1 C) 0 D) less than 1 **Answer: B** — Parabola: e=1 by definition (focus-directrix).
261. Latus rectum length of y^2 = 24x is? A) 32 B) 20 C) 24 D) 28 **Answer: C** — Latus rectum = |4a| = 24.
262. Ellipse c^2 in terms of a and b (a>b) A) c^2 = a^2 + b^2 B) c^2 = a^2 - b^2 in the sense used here C) c^2 = b^2 - a^2 with roles swapped D) c^2 = a x b **Answer: B** — Ellipse: c^2=a^2-b^2; hyperbola uses plus.
263. Distance between (0,0) and (6,8) is? A) 10 B) 7 C) 15 D) 12 **Answer: A** — sqrt(6^2+8^2) = sqrt(100) = 10.
264. Parabola y^2 = 4x has focus x-coordinate? A) 2 B) 3 C) 0 D) 1 **Answer: D** — y^2=4ax with 4a=4 gives a=1; focus (1,0), directrix x=-1.
265. Line L has slope -3. Slope of a line perpendicular to L is? A) 4/3 B) 1/3 C) -2/3 D) 7/3 **Answer: B** — Perpendicular slopes multiply to -1: m2 = -1/-3 = 1/3.
266. Hyperbola x^2/16 - y^2/9 = 1: focal distance c = ? A) 7 B) 2 C) 5 D) 8 **Answer: C** — c^2 = a^2+b^2 = 16+9 = 25, so c = 5; e = 5/4.
267. Hyperbola asymptotes for x^2/a^2 - y^2/b^2=1 A) y = ±(b/a)x B) y = ±a x C) x = ±(b/a)y D) y = ±(a/b)x **Answer: A** — Asymptotes from setting RHS to 0: y=±(b/a)x.
268. Slope of line through (1,2) and (7,10) is? A) -11/3 B) 13/3 C) -2/3 D) 4/3 **Answer: D** — Slope = (10-2)/(7-1) = 8/6 = 4/3.
269. Circle (x - (0))^2 + (y - (-2))^2 = 49 has radius? A) 9 B) 4 C) 5 D) 7 **Answer: D** — Standard form radius^2 = 49, so radius = 7; centre (0,-2).
270. Major axis length of ellipse x^2/25 + y^2/9 = 1 is? A) 4 B) 10 C) 14 D) 12 **Answer: B** — Major axis = 2a = 2x5 = 10.
271. Distance from origin to line 5x + 12y - 13 = 0 is? A) 3 B) 4 C) 1 D) 6 **Answer: C** — |-13|/sqrt(5^2+12^2) = 13/13 = 1.
272. Ellipse x^2/289 + y^2/64 = 1: distance from centre to each focus c = ? A) 15 B) 13 C) 14 D) 19 **Answer: A** — c^2 = a^2-b^2 = 289-64 = 225, so c = 15; e = 15/17.
273. Latus rectum length of y^2 = 44x is? A) 44 B) 52 C) 32 D) 64 **Answer: A** — Latus rectum = |4a| = 44.
274. Distance between (0,0) and (8,15) is? A) 19 B) 18.0 C) 14 D) 17.0 **Answer: D** — sqrt(8^2+15^2) = sqrt(289) = 17.
275. Parabola y^2 = 12x has focus x-coordinate? A) 8 B) 3 C) 5 D) 1 **Answer: B** — y^2=4ax with 4a=12 gives a=3; focus (3,0), directrix x=-3.
276. Line L has slope 3. Slope of a line perpendicular to L is? A) -4 / 3 B) -7/3 C) -1/3 D) 11/3 **Answer: C** — Perpendicular slopes multiply to -1: m2 = -1/3 = -1/3.
277. Slope of line through (-2,3) and (1,7) is? A) 10/3 B) 4/3 C) -5/3 D) 7/3 **Answer: B** — Slope = (7-3)/(1--2) = 4/3 = 4/3.
278. Circle (x - (-2))^2 + (y - (1))^2 = 25 has radius? A) 5 B) 9 C) 4 D) 3 **Answer: A** — Standard form radius^2 = 25, so radius = 5; centre (-2,1).
279. Major axis length of ellipse x^2/625 + y^2/49 = 1 is? A) 52 B) 48 C) 50 D) 54 **Answer: C** — Major axis = 2a = 2x25 = 50.
280. Distance from origin to line 5x + 12y - 39 = 0 is? A) 2 B) 4 C) 5 D) 3 **Answer: D** — |-39|/sqrt(5^2+12^2) = 39/13 = 3.
281. Ellipse x^2/625 + y^2/49 = 1: distance from centre to each focus c = ? A) 29 B) 26 C) 24 D) 21 **Answer: C** — c^2 = a^2-b^2 = 625-49 = 576, so c = 24; e = 24/25.
282. Latus rectum length of y^2 = 48x is? A) 40 B) 48.0 C) 60 D) 49.0 **Answer: B** — Latus rectum = |4a| = 48.
283. Distance between (-2,3) and (4,11) is? A) 13 B) 7 C) 16 D) 10 **Answer: D** — sqrt(6^2+8^2) = sqrt(100) = 10.
284. Parabola y^2 = 32x has focus x-coordinate? A) 8 B) 7 C) 6 D) 5 **Answer: A** — y^2=4ax with 4a=32 gives a=8; focus (8,0), directrix x=-8.
285. Line L has slope -5. Slope of a line perpendicular to L is? A) -24/5 B) 1/5 C) 51/5 D) 26/5 **Answer: B** — Perpendicular slopes multiply to -1: m2 = -1/-5 = 1/5.
286. Slope of line through (0,0) and (5,12) is? A) 7/5 B) 22 / 5 C) 17/5 D) 12/5 **Answer: D** — Slope = (12-0)/(5-0) = 12/5 = 12/5.
287. Circle (x - (-3))^2 + (y - (0))^2 = 16 has radius? A) 4 B) 2 C) 6 D) 7 **Answer: A** — Standard form radius^2 = 16, so radius = 4; centre (-3,0).
288. Major axis length of ellipse x^2/100 + y^2/36 = 1 is? A) 24 B) 14 C) 20.0 D) 21.0 **Answer: C** — Major axis = 2a = 2x10 = 20.
289. Distance from origin to line 6x + 8y - 10 = 0 is? A) 0 B) 3 C) 1 D) 2 **Answer: C** — |-10|/sqrt(6^2+8^2) = 10/10 = 1.
290. Ellipse x^2/169 + y^2/144 = 1: distance from centre to each focus c = ? A) 7 B) 8 C) 3 D) 5 **Answer: D** — c^2 = a^2-b^2 = 169-144 = 25, so c = 5; e = 5/13.
291. Latus rectum length of y^2 = 4x is? A) 4 B) 6 C) 2 D) 7 **Answer: A** — Latus rectum = |4a| = 4.
292. Distance between (0,0) and (5,12) is? A) 18 B) 13 C) 15 D) 10 **Answer: B** — sqrt(5^2+12^2) = sqrt(169) = 13.
293. Parabola y^2 = 48x has focus x-coordinate? A) 15 B) 14 C) 12 D) 10 **Answer: C** — y^2=4ax with 4a=48 gives a=12; focus (12,0), directrix x=-12.
294. Line L has slope -6. Slope of a line perpendicular to L is? A) 1/6 B) -5/6 C) 25/6 D) -11/6 **Answer: A** — Perpendicular slopes multiply to -1: m2 = -1/-6 = 1/6.
295. Slope of line through (4,-1) and (10,7) is? A) 34/3 B) 19/3 C) -11/3 D) 4/3 **Answer: D** — Slope = (7--1)/(10-4) = 8/6 = 4/3.
296. Circle (x - (3))^2 + (y - (1))^2 = 9 has radius? A) 4 B) 3 C) 5 D) 0 **Answer: B** — Standard form radius^2 = 9, so radius = 3; centre (3,1).
297. Major axis length of ellipse x^2/625 + y^2/576 = 1 is? A) 40 B) 56 C) 46 D) 50 **Answer: D** — Major axis = 2a = 2x25 = 50.
298. Distance from origin to line 5x + 12y - 52 = 0 is? A) 4 B) 7 C) 6 D) 2 **Answer: A** — |-52|/sqrt(5^2+12^2) = 52/13 = 4.
299. Ellipse x^2/169 + y^2/25 = 1: distance from centre to each focus c = ? A) 9 B) 12.0 C) 14 D) 13.0 **Answer: B** — c^2 = a^2-b^2 = 169-25 = 144, so c = 12; e = 12/13.
300. Latus rectum length of y^2 = 16x is? A) 8 B) 28 C) 16 D) -4 **Answer: C** — Latus rectum = |4a| = 16.
301. Distance between (0,0) and (20,21) is? A) 31 B) 34 C) 29 D) 26 **Answer: C** — sqrt(20^2+21^2) = sqrt(841) = 29.
302. Parabola y^2 = 16x has focus x-coordinate? A) 5.0 B) 2 C) 6 D) 4.0 **Answer: D** — y^2=4ax with 4a=16 gives a=4; focus (4,0), directrix x=-4.
303. Line L has slope 6. Slope of a line perpendicular to L is? A) 11 / 6 B) -1/6 C) 5/6 D) -7/6 **Answer: B** — Perpendicular slopes multiply to -1: m2 = -1/6 = -1/6.
304. Slope of line through (1,2) and (6,14) is? A) 12/5 B) -13/5 C) 27/5 D) 2/5 **Answer: A** — Slope = (14-2)/(6-1) = 12/5 = 12/5.
305. Circle (x - (-1))^2 + (y - (2))^2 = 36 has radius? A) 5 B) 6 C) 8 D) 7 **Answer: B** — Standard form radius^2 = 36, so radius = 6; centre (-1,2).
306. Major axis length of ellipse x^2/169 + y^2/144 = 1 is? A) 32 B) 22 C) 16 D) 26 **Answer: D** — Major axis = 2a = 2x13 = 26.
307. Distance from origin to line 3x + 4y - 20 = 0 is? A) 5.0 B) 2 C) 4.0 D) 3 **Answer: C** — |-20|/sqrt(3^2+4^2) = 20/5 = 4.
308. Ellipse x^2/100 + y^2/36 = 1: distance from centre to each focus c = ? A) 8 B) 5 C) 6 D) 9 **Answer: A** — c^2 = a^2-b^2 = 100-36 = 64, so c = 8; e = 8/10.
309. Latus rectum length of y^2 = 8x is? A) 16 B) 8.0 C) 9.0 D) -4 **Answer: B** — Latus rectum = |4a| = 8.
310. Distance between (1,2) and (8,26) is? A) 23 B) 28 C) 25 D) 27 **Answer: C** — sqrt(7^2+24^2) = sqrt(625) = 25.
311. Parabola y^2 = 28x has focus x-coordinate? A) 9 B) 5 C) 2 D) 7 **Answer: D** — y^2=4ax with 4a=28 gives a=7; focus (7,0), directrix x=-7.
312. Line L has slope 7. Slope of a line perpendicular to L is? A) -1/7 B) 20/7 C) -15/7 D) 13/7 **Answer: A** — Perpendicular slopes multiply to -1: m2 = -1/7 = -1/7.
313. Slope of line through (1,2) and (10,14) is? A) 4/3 B) 13/3 C) -11/3 D) -2/3 **Answer: A** — Slope = (14-2)/(10-1) = 12/9 = 4/3.
314. Circle (x - (-4))^2 + (y - (-1))^2 = 9 has radius? A) 0 B) 5 C) 3.0 D) 4.0 **Answer: C** — Standard form radius^2 = 9, so radius = 3; centre (-4,-1).
315. Major axis length of ellipse x^2/25 + y^2/16 = 1 is? A) 30 B) 10 C) 0 D) 20 **Answer: B** — Major axis = 2a = 2x5 = 10.
316. Distance from origin to line 6x + 8y - 40 = 0 is? A) 1 B) 6 C) 7 D) 4 **Answer: D** — |-40|/sqrt(6^2+8^2) = 40/10 = 4.
317. Ellipse x^2/625 + y^2/576 = 1: distance from centre to each focus c = ? A) 5 B) 9 C) 7.0 D) 8.0 **Answer: C** — c^2 = a^2-b^2 = 625-576 = 49, so c = 7; e = 7/25.
318. Latus rectum length of y^2 = 40x is? A) 40 B) 48 C) 28 D) 44 **Answer: A** — Latus rectum = |4a| = 40.
319. Distance between (1,2) and (6,14) is? A) 16 B) 15 C) 11 D) 13 **Answer: D** — sqrt(5^2+12^2) = sqrt(169) = 13.
320. Parabola y^2 = 40x has focus x-coordinate? A) 13 B) 10 C) 7 D) 16 **Answer: B** — y^2=4ax with 4a=40 gives a=10; focus (10,0), directrix x=-10.
321. Line L has slope 4. Slope of a line perpendicular to L is? A) -21/4 B) 39/4 C) -1/4 D) 19/4 **Answer: C** — Perpendicular slopes multiply to -1: m2 = -1/4 = -1/4.
322. Slope of line through (4,-1) and (24,20) is? A) 21/20 B) 221/20 C) 121/20 D) -79/20 **Answer: A** — Slope = (20--1)/(24-4) = 21/20 = 21/20.
323. Circle (x - (1))^2 + (y - (-1))^2 = 64 has radius? A) 9.0 B) 3 C) 13 D) 8.0 **Answer: D** — Standard form radius^2 = 64, so radius = 8; centre (1,-1).
324. Major axis length of ellipse x^2/289 + y^2/64 = 1 is? A) 24 B) 34 C) 44 D) 54 **Answer: B** — Major axis = 2a = 2x17 = 34.
325. Distance from origin to line 3x + 4y - 15 = 0 is? A) 3 B) 5 C) 4 D) 0 **Answer: A** — |-15|/sqrt(3^2+4^2) = 15/5 = 3.
326. Ellipse x^2/25 + y^2/9 = 1: distance from centre to each focus c = ? A) 7 B) 6 C) 4 D) 1 **Answer: C** — c^2 = a^2-b^2 = 25-9 = 16, so c = 4; e = 4/5.
327. Latus rectum length of y^2 = 36x is? A) 48 B) 36 C) 44 D) 28 **Answer: B** — Latus rectum = |4a| = 36.
328. Distance between (4,-1) and (12,14) is? A) 21 B) 16 C) 15 D) 17 **Answer: D** — sqrt(8^2+15^2) = sqrt(289) = 17.
329. Parabola y^2 = 36x has focus x-coordinate? A) 9.0 B) 8 C) 8.0 D) 11 **Answer: A** — y^2=4ax with 4a=36 gives a=9; focus (9,0), directrix x=-9.
330. Line L has slope 5. Slope of a line perpendicular to L is? A) 9/5 B) 24/5 C) -16/5 D) -1/5 **Answer: D** — Perpendicular slopes multiply to -1: m2 = -1/5 = -1/5.
331. Slope of line through (-2,3) and (10,19) is? A) -5/3 B) 4/3 C) 7/3 D) 10/3 **Answer: B** — Slope = (19-3)/(10--2) = 16/12 = 4/3.
332. Circle (x - (2))^2 + (y - (0))^2 = 4 has radius? A) 5 B) 0 C) 2 D) 4 **Answer: C** — Standard form radius^2 = 4, so radius = 2; centre (2,0).
333. Distance from origin to line 8x + 15y - 68 = 0 is? A) 6 B) 1 C) 4 D) 9 **Answer: C** — |-68|/sqrt(8^2+15^2) = 68/17 = 4.
334. Latus rectum length of y^2 = 28x is? A) 29.0 B) 40 C) 52 D) 28.0 **Answer: D** — Latus rectum = |4a| = 28.
335. Distance between (4,-1) and (16,15) is? A) 20 B) 19 C) 24 D) 18 **Answer: A** — sqrt(12^2+16^2) = sqrt(400) = 20.

### Vectors and Vector Spaces (supplementary)

336. Basis of a vector space is A) any independent set B) independent and spanning set under the stated conditions C) the set of all vectors in the space D) any spanning set **Answer: B** — Basis: independent + spans; dimension = its size.
337. u . v = 0 for non-zero u,v means A) u and v have the same magnitude B) u parallel to v in same direction C) u equal to v component by component D) u perpendicular to v as described in the course module **Answer: D** — Orthogonal iff dot product zero.
338. Volume of box with edges (4,0,0), (0,2,0), (0,0,3) is? A) 42 B) -6 C) 24 D) 12 **Answer: C** — Triple product = 4x2x3 = 24.
339. Distance from origin to plane 7x + 0y + 0z = 7 is? A) 1 B) 3 C) 4 D) 6 **Answer: A** — Plane x = 1 after dividing by 7; distance from origin = 1.
340. Three vectors coplanar iff A) dot product of first two is zero B) scalar triple product is 0 as used in this course C) magnitudes of all three are equal D) cross product of first two is zero **Answer: B** — Volume zero means coplanar.
341. Vectors (2, 2) and (3, x) are orthogonal. x = ? A) -2 B) -3 C) -1 D) -4 **Answer: B** — Dot = 2x3 + 2x = 0, so x = -3.
342. u = (3, 1, 2), v = (1, 2, 3). u . v = ? A) 26 B) 2 C) 17 D) 11 **Answer: D** — Dot = 3x1 + 1x2 + 2x3 = 11.
343. Set containing zero vector is A) linearly dependent always B) a basis for the whole space here C) linearly independent in all cases D) never a spanning set for anything **Answer: A** — 0 can take a non-zero coefficient in zero combination.
344. Plane normal vector is A) parallel to every line in plane B) always of unit length by definition C) perpendicular to plane D) lying inside the plane itself here **Answer: C** — Normal n satisfies n.(r-r0)=0.
345. Direction cosines satisfy A) each cosine is always positive here B) squares sum to 1 in the sense used here C) product of cosines equals exactly 1 D) sum of cosines equals exactly 1 **Answer: B** — cos^2 a+cos^2 b+cos^2 g = 1.
346. Dimension of space of polynomials of degree at most 2 is? A) 3 B) 2 C) 7 D) 1 **Answer: A** — Basis 1,x,...,x^2 has 3 vectors.
347. u = (0, 7, 2), v = (7, 2, 0). First component of u x v is? A) -2 B) 5 C) -4 D) -7 **Answer: C** — (u x v)1 = u2v3-u3v2 = 7x0 - 2x2 = -4.
348. Direction cosine cos(alpha) for vector (7, 0, 0) is? A) 2 B) 3 C) 4 D) 1 **Answer: D** — Vector along +x axis: cos(alpha)=1, cos(beta)=cos(gamma)=0.
349. Line r = (1,2,3) + t(8,3,-1). At t=2, x-coordinate is? A) 19 B) 17 C) 11 D) 21 **Answer: B** — x = 1 + 2x8 = 17.
350. {(x,y): x+y=1} is not subspace because A) it contains too many vectors in it B) its vectors are all of length one C) it is not closed under subtraction D) it does not contain (0,0) under the stated conditions **Answer: D** — Subspace must contain zero vector.
351. Projection of (7, 5) onto (1, 0) is (7, t). t = ? A) 2 B) 1 C) 0 D) 3 **Answer: C** — Proj onto x-axis keeps x-component, drops y: (7, 0), so t=0.
352. Parallelogram sides u=(5,0), v=(0,4) (in plane). Its area is? A) 20 B) 45 C) -5 D) 70 **Answer: A** — Area = |u x v| = 5x4 = 20 (perpendicular sides).
353. Magnitude of vector (0, 3) is? A) 6 B) 5 C) 1 D) 3 **Answer: D** — sqrt(0^2+3^2) = sqrt(9) = 3.
354. |u x v| equals A) dot product of u with v itself here B) sum of magnitudes |u| plus |v| C) area of parallelogram on u,v as described in the course module D) volume of parallelepiped on u and v **Answer: C** — |u x v|=|u||v|sin(theta)=parallelogram area.
355. Volume of box with edges (5,0,0), (0,2,0), (0,0,3) is? A) 30 B) 12 C) 36 D) 42 **Answer: A** — Triple product = 5x2x3 = 30.
356. Distance from origin to plane 4x + 0y + 0z = 12 is? A) 2 B) 3 C) 1 D) 7 **Answer: B** — Plane x = 3 after dividing by 4; distance from origin = 3.
357. Vectors (-2, 2) and (3, x) are orthogonal. x = ? A) 8 B) 0 C) 3 D) 5 **Answer: C** — Dot = -2x3 + 2x = 0, so x = 3.
358. u = (5, 5, -1), v = (5, -1, 5). u . v = ? A) 15 B) 18 C) 21 D) 6 **Answer: A** — Dot = 5x5 + 5x-1 + -1x5 = 15.
359. Dimension of space of polynomials of degree at most 10 is? A) 9 B) 10 C) 15 D) 11 **Answer: D** — Basis 1,x,...,x^10 has 11 vectors.
360. u = (6, 7, -1), v = (7, -1, 6). First component of u x v is? A) 43 B) 41 C) 39 D) 38 **Answer: B** — (u x v)1 = u2v3-u3v2 = 7x6 - -1x-1 = 41.
361. Direction cosine cos(alpha) for vector (1, 0, 0) is? A) 2 B) 3 C) 4 D) 1 **Answer: D** — Vector along +x axis: cos(alpha)=1, cos(beta)=cos(gamma)=0.
362. Line r = (1,2,3) + t(4,4,-1). At t=2, x-coordinate is? A) 9 B) 7 C) 6 D) 3 **Answer: A** — x = 1 + 2x4 = 9.
363. Projection of (-6, 5) onto (1, 0) is (-6, t). t = ? A) 1 B) 3 C) 0 D) 2 **Answer: C** — Proj onto x-axis keeps x-component, drops y: (-6, 0), so t=0.
364. Parallelogram sides u=(5,0), v=(0,7) (in plane). Its area is? A) 20 B) 35 C) 45 D) 60 **Answer: B** — Area = |u x v| = 5x7 = 35 (perpendicular sides).
365. Magnitude of vector (0, 5) is? A) 2 B) 8 C) 7 D) 5 **Answer: D** — sqrt(0^2+5^2) = sqrt(25) = 5.
366. Volume of box with edges (10,0,0), (0,2,0), (0,0,3) is? A) 62 B) 30 C) 60 D) 90 **Answer: C** — Triple product = 10x2x3 = 60.
367. Distance from origin to plane 6x + 0y + 0z = 12 is? A) 5 B) 2 C) 4 D) 0 **Answer: B** — Plane x = 2 after dividing by 6; distance from origin = 2.
368. Vectors (-3, 2) and (3, x) are orthogonal. x = ? A) 9/2 B) 11/2 C) 3/2 D) 13/2 **Answer: A** — Dot = -3x3 + 2x = 0, so x = 9/2.
369. u = (0, 1, 2), v = (1, 2, 0). u . v = ? A) 8 B) -1 C) 3.0 D) 2.0 **Answer: D** — Dot = 0x1 + 1x2 + 2x0 = 2.
370. Dimension of space of polynomials of degree at most 9 is? A) 7 B) 10 C) 13 D) 16 **Answer: B** — Basis 1,x,...,x^9 has 10 vectors.
371. u = (3, 7, 2), v = (7, 2, 3). First component of u x v is? A) 17 B) 15 C) 19 D) 14 **Answer: A** — (u x v)1 = u2v3-u3v2 = 7x3 - 2x2 = 17.
372. Direction cosine cos(alpha) for vector (8, 0, 0) is? A) 2 B) 3 C) 1 D) 4 **Answer: C** — Vector along +x axis: cos(alpha)=1, cos(beta)=cos(gamma)=0.
373. Line r = (1,2,3) + t(7,7,-1). At t=2, x-coordinate is? A) 15.0 B) 13 C) 19 D) 16.0 **Answer: A** — x = 1 + 2x7 = 15.
374. Projection of (-2, 5) onto (1, 0) is (-2, t). t = ? A) 1 B) 2 C) 0 D) 3 **Answer: C** — Proj onto x-axis keeps x-component, drops y: (-2, 0), so t=0.
375. Parallelogram sides u=(8,0), v=(0,1) (in plane). Its area is? A) 0 B) 9.0 C) -8 D) 8.0 **Answer: D** — Area = |u x v| = 8x1 = 8 (perpendicular sides).
376. Magnitude of vector (4, 3) is? A) 0 B) 5 C) 7 D) 3 **Answer: B** — sqrt(4^2+3^2) = sqrt(25) = 5.
377. Volume of box with edges (11,0,0), (0,2,0), (0,0,3) is? A) 66 B) 78 C) 60 D) 72 **Answer: A** — Triple product = 11x2x3 = 66.
378. Distance from origin to plane 5x + 0y + 0z = 15 is? A) 1 B) 7 C) 2 D) 3 **Answer: D** — Plane x = 3 after dividing by 5; distance from origin = 3.
379. Vectors (5, 2) and (3, x) are orthogonal. x = ? A) -19 / 2 B) -11/2 C) -15/2 D) -9/2 **Answer: C** — Dot = 5x3 + 2x = 0, so x = -15/2.
380. u = (-5, -3, 2), v = (-3, 2, -5). u . v = ? A) 5 B) -1 C) 1 D) 2 **Answer: B** — Dot = -5x-3 + -3x2 + 2x-5 = -1.
381. Dimension of space of polynomials of degree at most 8 is? A) 6 B) 8 C) 9 D) 7 **Answer: C** — Basis 1,x,...,x^8 has 9 vectors.
382. u = (6, -5, -4), v = (-5, -4, 6). First component of u x v is? A) -46 B) -44 C) 47 D) -49 **Answer: A** — (u x v)1 = u2v3-u3v2 = -5x6 - -4x-4 = -46.
383. Direction cosine cos(alpha) for vector (5, 0, 0) is? A) 3 B) 1.0 C) 0 D) 2.0 **Answer: B** — Vector along +x axis: cos(alpha)=1, cos(beta)=cos(gamma)=0.
384. Line r = (1,2,3) + t(7,4,-1). At t=2, x-coordinate is? A) 19 B) 9 C) 25 D) 15 **Answer: D** — x = 1 + 2x7 = 15.
385. Projection of (8, 5) onto (1, 0) is (8, t). t = ? A) 1.0 B) 3 C) 0.0 D) 6 **Answer: C** — Proj onto x-axis keeps x-component, drops y: (8, 0), so t=0.
386. Parallelogram sides u=(6,0), v=(0,6) (in plane). Its area is? A) 48 B) 18 C) 42 D) 36 **Answer: D** — Area = |u x v| = 6x6 = 36 (perpendicular sides).
387. Magnitude of vector (4, -3) is? A) 3 B) 5 C) 8 D) 7 **Answer: B** — sqrt(4^2+-3^2) = sqrt(25) = 5.
388. Volume of box with edges (3,0,0), (0,2,0), (0,0,3) is? A) 18.0 B) 12 C) 19.0 D) 30 **Answer: A** — Triple product = 3x2x3 = 18.
389. Distance from origin to plane 3x + 0y + 0z = 6 is? A) 0 B) 2.0 C) 3.0 D) 5 **Answer: B** — Plane x = 2 after dividing by 3; distance from origin = 2.
390. Vectors (1, 2) and (3, x) are orthogonal. x = ? A) -5 / 2 B) -7/2 C) 5/2 D) -3/2 **Answer: D** — Dot = 1x3 + 2x = 0, so x = -3/2.
391. u = (7, 3, 2), v = (3, 2, 7). u . v = ? A) 47 B) 50 C) 41 D) 35 **Answer: C** — Dot = 7x3 + 3x2 + 2x7 = 41.
392. Dimension of space of polynomials of degree at most 6 is? A) 7.0 B) 6 C) 8.0 D) 5 **Answer: A** — Basis 1,x,...,x^6 has 7 vectors.
393. u = (6, 7, 2), v = (7, 2, 6). First component of u x v is? A) 35 B) 36 C) 40 D) 38 **Answer: D** — (u x v)1 = u2v3-u3v2 = 7x6 - 2x2 = 38.
394. Direction cosine cos(alpha) for vector (6, 0, 0) is? A) 0 B) 1 C) 5 D) 3 **Answer: B** — Vector along +x axis: cos(alpha)=1, cos(beta)=cos(gamma)=0.
395. Line r = (1,2,3) + t(9,7,-1). At t=2, x-coordinate is? A) 19 B) 23 C) 17 D) 21 **Answer: A** — x = 1 + 2x9 = 19.
396. Projection of (-3, 5) onto (1, 0) is (-3, t). t = ? A) 1.0 B) -2 C) 0.0 D) 4 **Answer: C** — Proj onto x-axis keeps x-component, drops y: (-3, 0), so t=0.
397. Parallelogram sides u=(1,0), v=(0,4) (in plane). Its area is? A) 9 B) 6 C) 4 D) 2 **Answer: C** — Area = |u x v| = 1x4 = 4 (perpendicular sides).
398. Magnitude of vector (0, -3) is? A) 1 B) 3 C) 7 D) 2 **Answer: B** — sqrt(0^2+-3^2) = sqrt(9) = 3.
399. Volume of box with edges (7,0,0), (0,2,0), (0,0,3) is? A) 54 B) 48 C) 36 D) 42 **Answer: D** — Triple product = 7x2x3 = 42.
400. Distance from origin to plane 7x + 0y + 0z = 28 is? A) 4 B) 3 C) 6 D) 5 **Answer: A** — Plane x = 4 after dividing by 7; distance from origin = 4.
401. Vectors (8, 2) and (3, x) are orthogonal. x = ? A) -17 B) -14 C) -9 D) -12 **Answer: D** — Dot = 8x3 + 2x = 0, so x = -12.
402. u = (5, -1, -1), v = (-1, -1, 5). u . v = ? A) -3 B) -9 C) -7 D) -6 **Answer: B** — Dot = 5x-1 + -1x-1 + -1x5 = -9.
403. Dimension of space of polynomials of degree at most 7 is? A) 8 B) 6 C) 5 D) 9 **Answer: A** — Basis 1,x,...,x^7 has 8 vectors.
404. u = (-5, -3, -1), v = (-3, -1, -5). First component of u x v is? A) 11 B) 12 C) 14 D) 16 **Answer: C** — (u x v)1 = u2v3-u3v2 = -3x-5 - -1x-1 = 14.
405. Direction cosine cos(alpha) for vector (4, 0, 0) is? A) 4 B) 1 C) 7 D) 3 **Answer: B** — Vector along +x axis: cos(alpha)=1, cos(beta)=cos(gamma)=0.
406. Line r = (1,2,3) + t(7,8,-1). At t=2, x-coordinate is? A) 15 B) 9 C) 27 D) 21 **Answer: A** — x = 1 + 2x7 = 15.
407. Projection of (1, 5) onto (1, 0) is (1, t). t = ? A) 2 B) 5 C) 3 D) 0 **Answer: D** — Proj onto x-axis keeps x-component, drops y: (1, 0), so t=0.
408. Parallelogram sides u=(10,0), v=(0,3) (in plane). Its area is? A) 60 B) 0 C) 30 D) 90 **Answer: C** — Area = |u x v| = 10x3 = 30 (perpendicular sides).
409. Magnitude of vector (0, -5) is? A) 2 B) 5 C) 7 D) 6 **Answer: B** — sqrt(0^2+-5^2) = sqrt(25) = 5.
410. Volume of box with edges (6,0,0), (0,2,0), (0,0,3) is? A) 36 B) 6 C) 66 D) 96 **Answer: A** — Triple product = 6x2x3 = 36.
411. Distance from origin to plane 9x + 0y + 0z = 27 is? A) 7 B) 2 C) 1 D) 3 **Answer: D** — Plane x = 3 after dividing by 9; distance from origin = 3.
412. Vectors (3, 2) and (3, x) are orthogonal. x = ? A) 3/2 B) -3/2 C) -9/2 D) -15/2 **Answer: C** — Dot = 3x3 + 2x = 0, so x = -9/2.
413. u = (6, 7, 5), v = (7, 5, 6). u . v = ? A) 10 B) 9 C) 107 D) 11 **Answer: C** — Dot = 6x7 + 7x5 + 5x6 = 107.
414. Dimension of space of polynomials of degree at most 5 is? A) 6 B) 9 C) 3 D) 8 **Answer: A** — Basis 1,x,...,x^5 has 6 vectors.
415. u = (-4, 5, -1), v = (5, -1, -4). First component of u x v is? A) -19 B) -24 C) 22 D) -21 **Answer: D** — (u x v)1 = u2v3-u3v2 = 5x-4 - -1x-1 = -21.
416. Direction cosine cos(alpha) for vector (3, 0, 0) is? A) 3 B) 1 C) 6 D) 4 **Answer: B** — Vector along +x axis: cos(alpha)=1, cos(beta)=cos(gamma)=0.
417. Line r = (1,2,3) + t(3,2,-1). At t=2, x-coordinate is? A) 9 B) 7 C) 5 D) 3 **Answer: B** — x = 1 + 2x3 = 7.
418. Projection of (6, 5) onto (1, 0) is (6, t). t = ? A) 4 B) 2 C) 3 D) 0 **Answer: D** — Proj onto x-axis keeps x-component, drops y: (6, 0), so t=0.

### Matrices and Determinants (supplementary)

419. Matrix multiplication AB is defined when A) rows of A = rows of B exactly here B) A and B are both square matrices C) columns of A = rows of B as used in this course D) columns of A = columns of B here **Answer: C** — Inner dimensions must match.
420. Determinant of matrix [4, 2; 3, 6] equals? A) 18 B) 48 C) 20 D) 78 **Answer: A** — det = 4x6 - 2x3 = 18 (singular exactly when this is 0).
421. (AB)^T equals A) B A with no transposes at all B) AB itself in every single case C) A^T B^T in the same order kept D) B^T A^T **Answer: D** — Transpose reverses product order.
422. A is 3x3 with det A = 1. det(2A) = ? A) 8 B) 6 C) 5 D) 9 **Answer: A** — det(kA)=k^n det A = 2^3 x 1 = 8.
423. System: X + Y = 6, X - Y = 0. X = ? A) 6 B) 3 C) 9 D) 0 **Answer: B** — Add equations: 2X = 6, X = 3 (then Y=3).
424. Cramer's rule needs A) A to be a triangular matrix B) det A equal to zero exactly here C) det A non-zero D) b to be the zero vector itself **Answer: C** — x_i = det(A_i)/det(A) requires det A != 0.
425. det[0, 0; 6, 2] = ? A) 6 B) 2 C) 3 D) 0 **Answer: D** — det = 0x2 - 0x6 = 0.
426. A is 8 x 4, B is 4 x 10. AB has how many entries? A) 64 B) 80 C) 82 D) 40 **Answer: B** — AB is 8 x 10, entries = 8x10 = 80.
427. Rank of a matrix is A) non-zero rows in echelon form in the sense used here B) determinant of the matrix itself C) number of columns of the matrix D) number of rows of the matrix itself **Answer: A** — Rank = independent rows = independent columns.
428. det A = 2, det B = 5 (same size). det(AB) = ? A) 0 B) 30 C) 10 D) 20 **Answer: C** — det(AB) = det A x det B = 2x5 = 10.
429. Swapping two rows of a matrix A) multiplies determinant by two here B) leaves determinant unchanged C) flips determinant sign D) makes determinant equal to zero **Answer: C** — Row swap: det changes sign.
430. Upper triangular matrix [-3, 5; 0, 6] has eigenvalues -3 and ? A) 6 B) 4 C) 8 D) 3 **Answer: A** — Triangular matrix eigenvalues are diagonal entries: -3 and 6.
431. Eigenvalues -4 and 4: determinant of matrix is? A) -13 B) -16 C) -10 D) -19 **Answer: B** — Det = product of eigenvalues = -4x4 = -16.
432. A = [-5, -4; -3, -2]. Entry (AB)11 where B = [1,0;2,1] is? A) -10 B) -15 C) -18 D) -13 **Answer: D** — Row1 of A dot col1 of B: -5x1 + -4x2 = -13.
433. (AB)^-1 equals A) (BA)^-1 with factors swapped over B) A B with no inverses taken at all C) A^-1 B^-1 in the same order kept D) B^-1 A^-1 **Answer: D** — Inverse reverses order, like transpose.
434. Eigenvector x for eigenvalue lam satisfies A) Ax = x + lam B) Ax = lam x, x non-zero under the stated conditions C) x = lam A D) Ax = 0 for every eigenvector x **Answer: B** — Direction unchanged, scaled by lam.
435. Homogeneous system Ax=0 always has A) exactly one non-trivial solution B) infinitely many solutions C) the trivial solution x=0 as described in the course module D) no solution of any kind at all **Answer: C** — x=0 always works; non-trivial iff rank < unknowns.
436. Determinant of matrix [5, 2; 3, 6] equals? A) 24 B) 18 C) 30 D) 36 **Answer: A** — det = 5x6 - 2x3 = 24 (singular exactly when this is 0).
437. A is 3x3 with det A = 9. det(2A) = ? A) 73.0 B) 72.0 C) 84 D) 96 **Answer: B** — det(kA)=k^n det A = 2^3 x 9 = 72.
438. System: X + Y = 8, X - Y = 2. X = ? A) 2 B) 3 C) 7 D) 5 **Answer: D** — Add equations: 2X = 10, X = 5 (then Y=3).
439. det[-2, 2; 3, 4] = ? A) -14 B) -17 C) -2 D) -20 **Answer: A** — det = -2x4 - 2x3 = -14.
440. A is 3 x 7, B is 7 x 5. AB has how many entries? A) 24 B) 6 C) 15 D) 33 **Answer: C** — AB is 3 x 5, entries = 3x5 = 15.
441. det A = 9, det B = 4 (same size). det(AB) = ? A) 63 B) 9 C) 90 D) 36 **Answer: D** — det(AB) = det A x det B = 9x4 = 36.
442. Upper triangular matrix [4, 5; 0, 2] has eigenvalues 4 and ? A) 3.0 B) 2.0 C) 0 D) 1 **Answer: B** — Triangular matrix eigenvalues are diagonal entries: 4 and 2.
443. Eigenvalues 6 and 0: determinant of matrix is? A) 0 B) 6 C) 2 D) 3 **Answer: A** — Det = product of eigenvalues = 6x0 = 0.
444. A = [-3, 6; 0, 8]. Entry (AB)11 where B = [1,0;2,1] is? A) 8.0 B) 6 C) 9.0 D) 11 **Answer: C** — Row1 of A dot col1 of B: -3x1 + 6x2 = 9.
445. Determinant of matrix [-6, 2; 3, 6] equals? A) -42 B) -72 C) -54 D) -24 **Answer: A** — det = -6x6 - 2x3 = -42 (singular exactly when this is 0).
446. A is 3x3 with det A = 3. det(2A) = ? A) 48 B) 36 C) 12 D) 24 **Answer: D** — det(kA)=k^n det A = 2^3 x 3 = 24.
447. System: X + Y = 1, X - Y = -5. X = ? A) 0 B) 1 C) -2 D) -4 **Answer: C** — Add equations: 2X = -4, X = -2 (then Y=3).
448. det[3, 6; 3, 8] = ? A) 8 B) 6 C) 3 D) 0 **Answer: B** — det = 3x8 - 6x3 = 6.
449. A is 7 x 3, B is 3 x 9. AB has how many entries? A) 42 B) 63 C) 98 D) 77 **Answer: B** — AB is 7 x 9, entries = 7x9 = 63.
450. det A = 2, det B = 6 (same size). det(AB) = ? A) 12 B) 18 C) 16 D) 8 **Answer: A** — det(AB) = det A x det B = 2x6 = 12.
451. Upper triangular matrix [1, 5; 0, -2] has eigenvalues 1 and ? A) 3 B) 0 C) -2 D) -5 **Answer: C** — Triangular matrix eigenvalues are diagonal entries: 1 and -2.
452. Eigenvalues -1 and 4: determinant of matrix is? A) -2 B) 5 C) -6 D) -4 **Answer: D** — Det = product of eigenvalues = -1x4 = -4.
453. A = [-3, 0; 3, 2]. Entry (AB)11 where B = [1,0;2,1] is? A) 7 B) -3 C) 2 D) -8 **Answer: B** — Row1 of A dot col1 of B: -3x1 + 0x2 = -3.
454. Determinant of matrix [2, 2; 3, 6] equals? A) 8 B) 4 C) 6 D) 9 **Answer: C** — det = 2x6 - 2x3 = 6 (singular exactly when this is 0).
455. A is 3x3 with det A = 8. det(2A) = ? A) 76 B) 88 C) 52 D) 64 **Answer: D** — det(kA)=k^n det A = 2^3 x 8 = 64.
456. System: X + Y = -2, X - Y = -8. X = ? A) -5 B) -8 C) -2 D) 1 **Answer: A** — Add equations: 2X = -10, X = -5 (then Y=3).
457. det[7, -4; -3, -2] = ? A) -17 B) -32 C) -26 D) -20 **Answer: C** — det = 7x-2 - -4x-3 = -26.
458. A is 4 x 4, B is 4 x 6. AB has how many entries? A) 4 B) 36 C) 16 D) 24 **Answer: D** — AB is 4 x 6, entries = 4x6 = 24.
459. det A = 1, det B = 8 (same size). det(AB) = ? A) 6 B) 8 C) 9 D) 5 **Answer: B** — det(AB) = det A x det B = 1x8 = 8.
460. Upper triangular matrix [5, 5; 0, 8] has eigenvalues 5 and ? A) 8.0 B) 6 C) 9.0 D) 11 **Answer: A** — Triangular matrix eigenvalues are diagonal entries: 5 and 8.
461. Eigenvalues 7 and 0: determinant of matrix is? A) 2 B) 0 C) 3 D) 1 **Answer: B** — Det = product of eigenvalues = 7x0 = 0.
462. A = [8, -2; -3, 0]. Entry (AB)11 where B = [1,0;2,1] is? A) 2 B) 7 C) 4 D) 6 **Answer: C** — Row1 of A dot col1 of B: 8x1 + -2x2 = 4.
463. Determinant of matrix [-2, 2; 3, 6] equals? A) -18.0 B) -17.0 C) -30 D) 0 **Answer: A** — det = -2x6 - 2x3 = -18 (singular exactly when this is 0).
464. A is 3x3 with det A = 5. det(2A) = ? A) 52 B) 64 C) 28 D) 40 **Answer: D** — det(kA)=k^n det A = 2^3 x 5 = 40.
465. System: X + Y = 9, X - Y = 3. X = ? A) 7.0 B) 9 C) 4 D) 6.0 **Answer: D** — Add equations: 2X = 12, X = 6 (then Y=3).
466. det[6, 6; -3, 8] = ? A) 66 B) 72 C) 75 D) 60 **Answer: A** — det = 6x8 - 6x-3 = 66.
467. A is 2 x 7, B is 7 x 4. AB has how many entries? A) 2 B) 8 C) 6 D) 5 **Answer: B** — AB is 2 x 4, entries = 2x4 = 8.
468. det A = 4, det B = 2 (same size). det(AB) = ? A) 4 B) 0 C) 8 D) 6 **Answer: C** — det(AB) = det A x det B = 4x2 = 8.
469. Upper triangular matrix [-3, 5; 0, -2] has eigenvalues -3 and ? A) -5 B) -2 C) 3 D) 0 **Answer: B** — Triangular matrix eigenvalues are diagonal entries: -3 and -2.
470. Eigenvalues -5 and -2: determinant of matrix is? A) 1 B) 16 C) 13 D) 10 **Answer: D** — Det = product of eigenvalues = -5x-2 = 10.
471. A = [5, 4; -3, 6]. Entry (AB)11 where B = [1,0;2,1] is? A) 13 B) 11 C) 8 D) 16 **Answer: A** — Row1 of A dot col1 of B: 5x1 + 4x2 = 13.
472. Determinant of matrix [-1, 2; 3, 6] equals? A) 0 B) -6 C) -12 D) -30 **Answer: C** — det = -1x6 - 2x3 = -12 (singular exactly when this is 0).
473. A is 3x3 with det A = 6. det(2A) = ? A) 72 B) 60 C) 36 D) 48 **Answer: D** — det(kA)=k^n det A = 2^3 x 6 = 48.
474. System: X + Y = 0, X - Y = -6. X = ? A) 2 B) -1 C) -3 D) -6 **Answer: C** — Add equations: 2X = -6, X = -3 (then Y=3).
475. det[5, -2; 3, 0] = ? A) 3 B) 6 C) 8 D) 0 **Answer: B** — det = 5x0 - -2x3 = 6.
476. A is 2 x 3, B is 3 x 4. AB has how many entries? A) 8 B) 6 C) 5 D) 2 **Answer: A** — AB is 2 x 4, entries = 2x4 = 8.
477. det A = 2, det B = 4 (same size). det(AB) = ? A) 9.0 B) 20 C) 14 D) 8.0 **Answer: D** — det(AB) = det A x det B = 2x4 = 8.
478. Upper triangular matrix [-1, 5; 0, -2] has eigenvalues -1 and ? A) 1 B) 4 C) -2 D) -5 **Answer: C** — Triangular matrix eigenvalues are diagonal entries: -1 and -2.
479. Eigenvalues -5 and 8: determinant of matrix is? A) -40 B) -25 C) -55 D) -10 **Answer: A** — Det = product of eigenvalues = -5x8 = -40.
480. A = [-5, 2; -3, 4]. Entry (AB)11 where B = [1,0;2,1] is? A) 2 B) -1 C) -6 D) -3 **Answer: B** — Row1 of A dot col1 of B: -5x1 + 2x2 = -1.
481. Determinant of matrix [8, 2; 3, 6] equals? A) 72 B) 12 C) 42.0 D) 43.0 **Answer: C** — det = 8x6 - 2x3 = 42 (singular exactly when this is 0).
482. A is 3x3 with det A = 7. det(2A) = ? A) 56 B) 68 C) 44 D) 80 **Answer: A** — det(kA)=k^n det A = 2^3 x 7 = 56.
483. System: X + Y = 11, X - Y = 5. X = ? A) 5 B) 6 C) 7 D) 8 **Answer: D** — Add equations: 2X = 16, X = 8 (then Y=3).
484. det[-1, -2; 0, 0] = ? A) 2 B) 0 C) 9 D) 3 **Answer: B** — det = -1x0 - -2x0 = 0.
485. A is 2 x 2, B is 2 x 4. AB has how many entries? A) 8 B) 2 C) 6 D) 5 **Answer: A** — AB is 2 x 4, entries = 2x4 = 8.
486. det A = 1, det B = 7 (same size). det(AB) = ? A) 4 B) 8.0 C) 9 D) 7.0 **Answer: D** — det(AB) = det A x det B = 1x7 = 7.
487. Upper triangular matrix [9, 5; 0, -4] has eigenvalues 9 and ? A) -6 B) 0 C) -4 D) -5 **Answer: C** — Triangular matrix eigenvalues are diagonal entries: 9 and -4.
488. Eigenvalues -5 and 0: determinant of matrix is? A) 2 B) 0 C) 3 D) 1 **Answer: B** — Det = product of eigenvalues = -5x0 = 0.
489. A = [7, 2; 3, 4]. Entry (AB)11 where B = [1,0;2,1] is? A) 21 B) 11 C) 16 D) 6 **Answer: B** — Row1 of A dot col1 of B: 7x1 + 2x2 = 11.
490. Determinant of matrix [9, 2; 3, 6] equals? A) 48 B) 42 C) 54 D) 60 **Answer: A** — det = 9x6 - 2x3 = 48 (singular exactly when this is 0).
491. A is 3x3 with det A = 10. det(2A) = ? A) 92 B) 68 C) 80 D) 82 **Answer: C** — det(kA)=k^n det A = 2^3 x 10 = 80.
492. System: X + Y = -1, X - Y = -7. X = ? A) -3.0 B) -5 C) 0 D) -4.0 **Answer: D** — Add equations: 2X = -8, X = -4 (then Y=3).
493. det[-4, -2; 6, 0] = ? A) 18 B) 12 C) 27 D) 3 **Answer: B** — det = -4x0 - -2x6 = 12.
494. A is 3 x 6, B is 6 x 5. AB has how many entries? A) 12 B) 21 C) 18 D) 15 **Answer: D** — AB is 3 x 5, entries = 3x5 = 15.
495. det A = 3, det B = 4 (same size). det(AB) = ? A) 12 B) 3 C) 30 D) 21 **Answer: A** — det(AB) = det A x det B = 3x4 = 12.
496. Upper triangular matrix [6, 5; 0, 2] has eigenvalues 6 and ? A) 4 B) 0 C) 2 D) 5 **Answer: C** — Triangular matrix eigenvalues are diagonal entries: 6 and 2.
497. Eigenvalues 8 and 6: determinant of matrix is? A) 33 B) 57 C) 48 D) 42 **Answer: C** — Det = product of eigenvalues = 8x6 = 48.
498. A = [5, -2; 6, 0]. Entry (AB)11 where B = [1,0;2,1] is? A) 3 B) 1 C) 2 D) 0 **Answer: B** — Row1 of A dot col1 of B: 5x1 + -2x2 = 1.
499. Determinant of matrix [-5, 2; 3, 6] equals? A) -36 B) -30 C) -54 D) -24 **Answer: A** — det = -5x6 - 2x3 = -36 (singular exactly when this is 0).
500. A is 3x3 with det A = 2. det(2A) = ? A) 28 B) 4 C) 40 D) 16 **Answer: D** — det(kA)=k^n det A = 2^3 x 2 = 16.
501. System: X + Y = 2, X - Y = -4. X = ? A) -4 B) 5 C) -1 D) 2 **Answer: C** — Add equations: 2X = -2, X = -1 (then Y=3).

### Limits and Continuity (supplementary)

502. lim f = -3, lim g = 2 (same point). lim (f + 2g) = ? A) 3 B) 4 C) 2 D) 1 **Answer: D** — Limit laws: -3 + 2x2 = 1.
503. Differentiable at a implies A) continuous at a B) f has a maximum at the point a C) f'(a) equal to zero at that point D) discontinuous at a in general here **Answer: A** — Converse false: |x| at 0.
504. IVT guarantees, for continuous f on [a,b] A) a maximum at an endpoint of interval B) every intermediate value is attained as used in this course C) derivative zero somewhere inside it D) f is increasing on the whole interval **Answer: B** — Sign change implies a root: special case M=0.
505. lim(x->0) (1-cos(7x))/x^2 = ? A) 45 / 2 B) 39/2 C) 55/2 D) 49/2 **Answer: D** — (1-cos kx)/x^2 -> k^2/2 = 49/2 = 49/2.
506. As x -> 3 from the right, 1/(x-3) tends to A) +infinity B) -infinity C) 1 D) 0 **Answer: A** — Denominator -> 0+ so reciprocal -> +infinity; vertical asymptote x=3.
507. Two-sided limit exists iff A) left limit alone exists and is finite B) left and right limits exist and are equal C) function is continuous at the point D) f(a) is defined at the point itself **Answer: B** — Both one-sided limits must agree.
508. lim(x->0) sin x / x equals A) infinity B) 0 C) 1 D) pi/2 **Answer: C** — Standard trig limit (x in radians).
509. lim f = -3, lim g = -2. lim (f/g) = ? A) -3/2 B) 7/2 C) 13/2 D) 3/2 **Answer: D** — Quotient law (denominator limit non-zero): -3/-2 = 3/2.
510. Continuity at a requires A) that f(a) is defined there B) that the limit exists there C) f(a) defined, limit exists, equal in the sense used here D) function differentiable at a as well **Answer: C** — All three conditions; differentiable is stronger.
511. f(x) = (x^2-36)/(x-(-6)) for x!=-6, f(-6)=k. Continuity at -6 needs k = ? A) -12.0 B) -8 C) -11.0 D) -14 **Answer: A** — Limit at -6 is -12; continuity needs f(-6) = limit = -12.
512. lim(x->infinity) (7x^2+1)/(x^2-5) = ? A) 6 B) 7 C) 8 D) 9 **Answer: B** — Equal degrees: ratio of leading coefficients 7/1 = 7.
513. Removable discontinuity is A) limit exists, f(a) missing/wrong under the stated conditions B) vertical asymptote at the point here C) left and right limits both infinite D) jump between left and right limits **Answer: A** — A hole that redefining f(a) can fix.
514. lim(x->infinity) (11x+1)/(x^2+3) = ? A) 4 B) 1.0 C) 0.0 D) -1 **Answer: C** — Numerator degree lower than denominator: limit 0.
515. lim(x->0) sin(-5x)/x = ? A) -8 B) -5 C) -3 D) 0 **Answer: B** — sin(kx)/x -> k, here k = -5.
516. lim(x->-6) (x^2 - 36)/(x - (-6)) = ? A) -6 B) -9 C) -15 D) -12 **Answer: D** — Factor: (x--6)(x+-6)/(x--6) = x+-6 -> -12.
517. lim f = 8, lim g = 2 (same point). lim (f + 2g) = ? A) 14 B) 11 C) 13 D) 12 **Answer: D** — Limit laws: 8 + 2x2 = 12.
518. lim(x->0) (1-cos(4x))/x^2 = ? A) 9.0 B) 10 C) 8.0 D) 6 **Answer: C** — (1-cos kx)/x^2 -> k^2/2 = 16/2 = 8.
519. As x -> 9 from the right, 1/(x-9) tends to A) 1 B) +infinity C) -infinity D) 0 **Answer: B** — Denominator -> 0+ so reciprocal -> +infinity; vertical asymptote x=9.
520. lim f = -4, lim g = -2. lim (f/g) = ? A) 2 B) 0 C) 4 D) 5 **Answer: A** — Quotient law (denominator limit non-zero): -4/-2 = 2.
521. f(x) = (x^2-49)/(x-(7)) for x!=7, f(7)=k. Continuity at 7 needs k = ? A) 14 B) 11 C) 16 D) 15 **Answer: A** — Limit at 7 is 14; continuity needs f(7) = limit = 14.
522. lim(x->infinity) (10x^2+1)/(x^2-5) = ? A) 13 B) 10 C) 8 D) 12 **Answer: B** — Equal degrees: ratio of leading coefficients 10/1 = 10.
523. lim(x->infinity) (1x+1)/(x^2+3) = ? A) 1.0 B) -3 C) 0.0 D) 2 **Answer: C** — Numerator degree lower than denominator: limit 0.
524. lim(x->0) sin(1x)/x = ? A) 4 B) 3 C) 2.0 D) 1.0 **Answer: D** — sin(kx)/x -> k, here k = 1.
525. lim(x->-1) (x^2 - 1)/(x - (-1)) = ? A) -4 B) 1 C) -2 D) -7 **Answer: C** — Factor: (x--1)(x+-1)/(x--1) = x+-1 -> -2.
526. lim f = -1, lim g = 2 (same point). lim (f + 2g) = ? A) 0 B) 3 C) 9 D) 6 **Answer: B** — Limit laws: -1 + 2x2 = 3.
527. lim(x->0) (1-cos(5x))/x^2 = ? A) 19 / 2 B) 29/2 C) 27/2 D) 25/2 **Answer: D** — (1-cos kx)/x^2 -> k^2/2 = 25/2 = 25/2.
528. As x -> 6 from the right, 1/(x-6) tends to A) +infinity B) 1 C) -infinity D) 0 **Answer: A** — Denominator -> 0+ so reciprocal -> +infinity; vertical asymptote x=6.
529. lim f = -2, lim g = 4. lim (f/g) = ? A) -1/2 B) 3/2 C) -5 / 2 D) 5/2 **Answer: A** — Quotient law (denominator limit non-zero): -2/4 = -1/2.
530. f(x) = (x^2-25)/(x-(-5)) for x!=-5, f(-5)=k. Continuity at -5 needs k = ? A) -8 B) -9 C) -11 D) -10 **Answer: D** — Limit at -5 is -10; continuity needs f(-5) = limit = -10.
531. lim(x->infinity) (5x^2+1)/(x^2-5) = ? A) 8 B) 0 C) 5 D) 3 **Answer: C** — Equal degrees: ratio of leading coefficients 5/1 = 5.
532. lim(x->infinity) (8x+1)/(x^2+3) = ? A) 3 B) 0 C) 1 D) 2 **Answer: B** — Numerator degree lower than denominator: limit 0.
533. lim(x->0) sin(5x)/x = ? A) 9 B) 3 C) 5 D) 4 **Answer: C** — sin(kx)/x -> k, here k = 5.
534. lim(x->2) (x^2 - 4)/(x - (2)) = ? A) 6 B) 4 C) 1 D) 7 **Answer: B** — Factor: (x-2)(x+2)/(x-2) = x+2 -> 4.
535. lim f = 0, lim g = -4 (same point). lim (f + 2g) = ? A) -2 B) -7.0 C) -5 D) -8.0 **Answer: D** — Limit laws: 0 + 2x-4 = -8.
536. lim(x->0) (1-cos(6x))/x^2 = ? A) 18 B) 23 C) 15 D) 20 **Answer: A** — (1-cos kx)/x^2 -> k^2/2 = 36/2 = 18.
537. As x -> 7 from the right, 1/(x-7) tends to A) +infinity B) 1 C) 0 D) -infinity **Answer: A** — Denominator -> 0+ so reciprocal -> +infinity; vertical asymptote x=7.
538. lim f = 6, lim g = 6. lim (f/g) = ? A) 4 B) 1 C) 3 D) 7 **Answer: B** — Quotient law (denominator limit non-zero): 6/6 = 1.
539. f(x) = (x^2-16)/(x-(4)) for x!=4, f(4)=k. Continuity at 4 needs k = ? A) 9.0 B) 14 C) 11 D) 8.0 **Answer: D** — Limit at 4 is 8; continuity needs f(4) = limit = 8.
540. lim(x->infinity) (12x^2+1)/(x^2-5) = ? A) 9 B) 14 C) 12 D) 17 **Answer: C** — Equal degrees: ratio of leading coefficients 12/1 = 12.
541. lim(x->infinity) (7x+1)/(x^2+3) = ? A) 1 B) 0 C) 2 D) 3 **Answer: B** — Numerator degree lower than denominator: limit 0.
542. lim(x->0) sin(2x)/x = ? A) 2 B) 4 C) 3 D) 0 **Answer: A** — sin(kx)/x -> k, here k = 2.
543. lim(x->5) (x^2 - 25)/(x - (5)) = ? A) 11 B) 7 C) 10 D) 12 **Answer: C** — Factor: (x-5)(x+5)/(x-5) = x+5 -> 10.
544. lim f = 7, lim g = 0 (same point). lim (f + 2g) = ? A) 8.0 B) 10 C) 5 D) 7.0 **Answer: D** — Limit laws: 7 + 2x0 = 7.
545. lim(x->0) (1-cos(11x))/x^2 = ? A) 141 / 2 B) 121/2 C) 111/2 D) 131/2 **Answer: B** — (1-cos kx)/x^2 -> k^2/2 = 121/2 = 121/2.
546. As x -> 4 from the right, 1/(x-4) tends to A) +infinity B) 0 C) 1 D) -infinity **Answer: A** — Denominator -> 0+ so reciprocal -> +infinity; vertical asymptote x=4.
547. lim f = 9, lim g = -2. lim (f/g) = ? A) -3/2 B) -15/2 C) -9/2 D) 3/2 **Answer: C** — Quotient law (denominator limit non-zero): 9/-2 = -9/2.
548. f(x) = (x^2-9)/(x-(3)) for x!=3, f(3)=k. Continuity at 3 needs k = ? A) 5 B) 8 C) 7 D) 6 **Answer: D** — Limit at 3 is 6; continuity needs f(3) = limit = 6.
549. lim(x->infinity) (8x^2+1)/(x^2-5) = ? A) 11 B) 14 C) 9.0 D) 8.0 **Answer: D** — Equal degrees: ratio of leading coefficients 8/1 = 8.
550. lim(x->infinity) (4x+1)/(x^2+3) = ? A) 2 B) 0 C) 3 D) 1 **Answer: B** — Numerator degree lower than denominator: limit 0.
551. lim(x->0) sin(-6x)/x = ? A) -6 B) -5 C) -9 D) -4 **Answer: A** — sin(kx)/x -> k, here k = -6.
552. lim(x->10) (x^2 - 100)/(x - (10)) = ? A) 17 B) 23 C) 20 D) 26 **Answer: C** — Factor: (x-10)(x+10)/(x-10) = x+10 -> 20.
553. lim f = 2, lim g = 8 (same point). lim (f + 2g) = ? A) 20 B) 18 C) 19 D) 17 **Answer: B** — Limit laws: 2 + 2x8 = 18.
554. lim(x->0) (1-cos(1x))/x^2 = ? A) 5/2 B) 3/2 C) -1/2 D) 1/2 **Answer: D** — (1-cos kx)/x^2 -> k^2/2 = 1/2 = 1/2.
555. As x -> 1 from the right, 1/(x-1) tends to A) 0 B) -infinity C) +infinity D) 1 **Answer: C** — Denominator -> 0+ so reciprocal -> +infinity; vertical asymptote x=1.
556. lim f = 8, lim g = 2. lim (f/g) = ? A) 4.0 B) 5.0 C) 2 D) 7 **Answer: A** — Quotient law (denominator limit non-zero): 8/2 = 4.
557. f(x) = (x^2-16)/(x-(-4)) for x!=-4, f(-4)=k. Continuity at -4 needs k = ? A) -6 B) -2 C) -5 D) -8 **Answer: D** — Limit at -4 is -8; continuity needs f(-4) = limit = -8.
558. lim(x->infinity) (3x^2+1)/(x^2-5) = ? A) 3.0 B) 4.0 C) 0 D) 5 **Answer: A** — Equal degrees: ratio of leading coefficients 3/1 = 3.
559. lim(x->infinity) (5x+1)/(x^2+3) = ? A) 2 B) 0 C) 3 D) 6 **Answer: B** — Numerator degree lower than denominator: limit 0.
560. lim(x->0) sin(4x)/x = ? A) 2 B) 7 C) 4 D) 6 **Answer: C** — sin(kx)/x -> k, here k = 4.
561. lim(x->1) (x^2 - 1)/(x - (1)) = ? A) 2 B) 3 C) 1 D) 4 **Answer: A** — Factor: (x-1)(x+1)/(x-1) = x+1 -> 2.
562. lim f = 6, lim g = 6 (same point). lim (f + 2g) = ? A) 21 B) 18 C) 16 D) 13 **Answer: B** — Limit laws: 6 + 2x6 = 18.
563. lim(x->0) (1-cos(2x))/x^2 = ? A) 4 B) 8 C) 5 D) 2 **Answer: D** — (1-cos kx)/x^2 -> k^2/2 = 4/2 = 2.
564. As x -> 11 from the right, 1/(x-11) tends to A) -infinity B) 0 C) +infinity D) 1 **Answer: C** — Denominator -> 0+ so reciprocal -> +infinity; vertical asymptote x=11.
565. lim f = -1, lim g = 4. lim (f/g) = ? A) 39/4 B) -21/4 C) 19/4 D) -1/4 **Answer: D** — Quotient law (denominator limit non-zero): -1/4 = -1/4.
566. f(x) = (x^2-9)/(x-(-3)) for x!=-3, f(-3)=k. Continuity at -3 needs k = ? A) -4 B) -6 C) 4 D) -1 **Answer: B** — Limit at -3 is -6; continuity needs f(-3) = limit = -6.
567. lim(x->infinity) (4x^2+1)/(x^2-5) = ? A) 9 B) 1 C) 4 D) 6 **Answer: C** — Equal degrees: ratio of leading coefficients 4/1 = 4.
568. lim(x->infinity) (10x+1)/(x^2+3) = ? A) 0 B) 2 C) 1 D) 3 **Answer: A** — Numerator degree lower than denominator: limit 0.
569. lim(x->0) sin(3x)/x = ? A) 3 B) 8 C) 5 D) 1 **Answer: A** — sin(kx)/x -> k, here k = 3.
570. lim(x->-2) (x^2 - 4)/(x - (-2)) = ? A) -2 B) -4.0 C) -3.0 D) -7 **Answer: B** — Factor: (x--2)(x+-2)/(x--2) = x+-2 -> -4.
571. lim f = 7, lim g = -4 (same point). lim (f + 2g) = ? A) 9 B) 4 C) -6 D) -1 **Answer: D** — Limit laws: 7 + 2x-4 = -1.
572. lim(x->0) (1-cos(3x))/x^2 = ? A) -1/2 B) 19/2 C) 9/2 D) 29/2 **Answer: C** — (1-cos kx)/x^2 -> k^2/2 = 9/2 = 9/2.
573. As x -> 5 from the right, 1/(x-5) tends to A) +infinity B) -infinity C) 1 D) 0 **Answer: A** — Denominator -> 0+ so reciprocal -> +infinity; vertical asymptote x=5.
574. lim f = -4, lim g = 4. lim (f/g) = ? A) -4 B) 4 C) 1 D) -1 **Answer: D** — Quotient law (denominator limit non-zero): -4/4 = -1.
575. f(x) = (x^2-36)/(x-(6)) for x!=6, f(6)=k. Continuity at 6 needs k = ? A) 15 B) 12 C) 14 D) 10 **Answer: B** — Limit at 6 is 12; continuity needs f(6) = limit = 12.
576. lim(x->infinity) (2x^2+1)/(x^2-5) = ? A) 4 B) 5 C) 2 D) 0 **Answer: C** — Equal degrees: ratio of leading coefficients 2/1 = 2.
577. lim(x->infinity) (12x+1)/(x^2+3) = ? A) 1 B) 2 C) 0 D) 3 **Answer: C** — Numerator degree lower than denominator: limit 0.
578. lim(x->0) sin(9x)/x = ? A) 6 B) 8 C) 7 D) 9 **Answer: D** — sin(kx)/x -> k, here k = 9.
579. lim(x->6) (x^2 - 36)/(x - (6)) = ? A) 12 B) 9 C) 17 D) 14 **Answer: A** — Factor: (x-6)(x+6)/(x-6) = x+6 -> 12.
580. lim f = 0, lim g = 4 (same point). lim (f + 2g) = ? A) 6 B) 8 C) 5 D) 3 **Answer: B** — Limit laws: 0 + 2x4 = 8.
581. lim(x->0) (1-cos(9x))/x^2 = ? A) 83 / 2 B) 81/2 C) 85/2 D) 79/2 **Answer: B** — (1-cos kx)/x^2 -> k^2/2 = 81/2 = 81/2.
582. As x -> 2 from the right, 1/(x-2) tends to A) +infinity B) 1 C) 0 D) -infinity **Answer: A** — Denominator -> 0+ so reciprocal -> +infinity; vertical asymptote x=2.
583. lim f = 5, lim g = -4. lim (f/g) = ? A) 11/4 B) -13/4 C) -5/4 D) -9/4 **Answer: C** — Quotient law (denominator limit non-zero): 5/-4 = -5/4.
584. f(x) = (x^2-81)/(x-(9)) for x!=9, f(9)=k. Continuity at 9 needs k = ? A) 21 B) 16 C) 19.0 D) 18.0 **Answer: D** — Limit at 9 is 18; continuity needs f(9) = limit = 18.

### Derivatives and Applications (supplementary)

585. f(x) = x^2+2x. f'(-3) = ? A) -2 B) -6 C) -1 D) -4 **Answer: D** — f'(x) = 2x + 2; at x=-3: -4.
586. MVT for f(x)=x^2 on [0,7]: c satisfies 2c = ? A) 7 B) 9 C) 5 D) 2 **Answer: A** — Average slope = 49/7 = 7; f'(c)=2c=7, c=7/2.
587. Derivative of cosh x is A) tanh x B) sinh x C) cosh x itself D) -sinh x **Answer: B** — No minus sign for hyperbolic cosh.
588. L'Hopital's rule applies to limits of form A) 0 x infinity directly with no rewrite B) 1^infinity directly with no logarithm C) 0/0 or infinity/infinity D) any limit whatsoever without condition **Answer: C** — Indeterminate quotients only (rewrite others first).
589. Product rule: (fg)' equals A) f'g' B) (f'/g') quotient of derivatives C) f'g - fg' D) f'g + fg' **Answer: D** — Product rule: derivative of first times second plus first times derivative of second.
590. f(x) = -x^2. f'(1) = ? A) -2.0 B) -1.0 C) -4 D) 2 **Answer: A** — f'(x) = -2x + 0; at x=1: -2.
591. f(x) = 2x. f'(-2) = ? A) 3.0 B) 2.0 C) 0 D) 1 **Answer: B** — f'(x) = 0x + 2; at x=-2: 2.
592. Slope of tangent to y = x^2 + 8x at x = 5 is? A) 19 B) 15 C) 18 D) 20 **Answer: C** — y' = 2x + 8; at x=5 slope = 18.
593. f'(c)=0 and f''(c)<0 implies A) local maximum at c as described in the course module B) absolute maximum on whole domain C) inflection point at c necessarily D) local minimum at c in this case **Answer: A** — Second derivative test: concave down at critical point.
594. f(x) = 0. f'(4) = ? A) 3 B) 0 C) 2 D) 6 **Answer: B** — f'(x) = 0x + 0; at x=4: 0.
595. f(x) = sin(2x). f'(0) = ? A) 5 B) 4 C) 2 D) 0 **Answer: C** — f'(x) = 2cos(2x); f'(0) = 2.
596. Rolle's theorem needs f(a) equal to A) the maximum value on the interval B) f'(a) C) 0 at both endpoints of interval D) f(b) **Answer: D** — Then some c in (a,b) has f'(c)=0.
597. Derivative of 3x^7 at x=1 is? A) 21.0 B) 12 C) 22.0 D) 27 **Answer: A** — (3x^7)' = 21x^6; at x=1 value 21.
598. Circle radius r=2, dr/dt=2. dA/dt = k pi where k = ? A) 0 B) 9.0 C) 8.0 D) 16 **Answer: C** — A=pi r^2, dA/dt=2 pi r dr/dt = 2 pi x2x2 = 8 pi.
599. Chain rule for f(g(x)) is A) f'(x) x g'(x) at the same x value B) f'(g(x)) x g'(x) C) f(g'(x)) with derivative inside D) f'(g'(x)) composed derivatives **Answer: B** — Outer derivative at inner value, times inner derivative.
600. f(x) = x^2-6x. f'(-3) = ? A) -14 B) -8 C) -13 D) -12 **Answer: D** — f'(x) = 2x - 6; at x=-3: -12.
601. Slope of tangent to y = x^2 - 4x at x = -1 is? A) -6 B) -4 C) -9 D) -5 **Answer: A** — y' = 2x - 4; at x=-1 slope = -6.
602. f(x) = -3x^2. f'(-1) = ? A) 5 B) 4 C) 8 D) 6 **Answer: D** — f'(x) = -6x + 0; at x=-1: 6.
603. f(x) = e^(5x). f'(0) = ? A) 8 B) 7 C) 5 D) 2 **Answer: C** — f'(x) = 5e^(5x); f'(0) = 5.
604. f(x) = -2x^2+6x. f'(4) = ? A) -5 B) -10 C) -8 D) -13 **Answer: B** — f'(x) = -4x + 6; at x=4: -10.
605. f(x) = x^2. f'(-1) = ? A) -4 B) -3 C) 2 D) -2 **Answer: D** — f'(x) = 2x + 0; at x=-1: -2.
606. f(x) = 2x^2-2x. f'(4) = ? A) 14 B) 16 C) 19 D) 11 **Answer: A** — f'(x) = 4x - 2; at x=4: 14.
607. f(x) = -x^2-2x. f'(-1) = ? A) 2 B) 3 C) 0 D) 5 **Answer: C** — f'(x) = -2x - 2; at x=-1: 0.
608. f(x) = -x^2+6x. f'(3) = ? A) 4 B) 0 C) 2 D) 3 **Answer: B** — f'(x) = -2x + 6; at x=3: 0.
609. Normal slope to curve with tangent slope 10 is? A) -1/10 B) -31/10 C) 29/10 D) 59/10 **Answer: A** — Normal slope = -1/(tangent slope) = -1/10.
610. Derivative of arctan x is A) 1/sqrt(1-x^2) B) 1/(1+x^2) C) -1/(1+x^2) with sign reversed here D) sec^2 x **Answer: B** — Standard inverse trig derivative.
611. Quotient rule numerator is A) fg' - f'g B) f' - g' C) f'g + fg' D) f'g - fg' **Answer: D** — Quotient: (f'g - fg')/g^2, order matters.
612. f(x) = x^2 - 16x has minimum value? A) -56 B) -72 C) -64 D) -48 **Answer: C** — f'(x)=2x-16=0 at x=8; f(8) = 64-128 = -64.
613. f(x) = x^2+8x. f'(-1) = ? A) 4 B) 9 C) 6 D) 8 **Answer: C** — f'(x) = 2x + 8; at x=-1: 6.
614. MVT for f(x)=x^2 on [0,5]: c satisfies 2c = ? A) 0 B) 5 C) 7 D) 3 **Answer: B** — Average slope = 25/5 = 5; f'(c)=2c=5, c=5/2.
615. f(x) = -x^2. f'(5) = ? A) -8 B) -13 C) -5 D) -10 **Answer: D** — f'(x) = -2x + 0; at x=5: -10.
616. f(x) = 8x. f'(0) = ? A) 8 B) 6 C) 5 D) 9 **Answer: A** — f'(x) = 0x + 8; at x=0: 8.
617. Slope of tangent to y = x^2 + 8x at x = 2 is? A) 13 B) 9 C) 14 D) 12 **Answer: D** — y' = 2x + 8; at x=2 slope = 12.
618. f(x) = 0. f'(0) = ? A) 2 B) 1 C) 0 D) 3 **Answer: C** — f'(x) = 0x + 0; at x=0: 0.
619. f(x) = sin(5x). f'(0) = ? A) 5 B) 0 C) 8 D) 3 **Answer: A** — f'(x) = 5cos(5x); f'(0) = 5.
620. Derivative of 6x^4 at x=1 is? A) 54 B) 24 C) -6 D) 84 **Answer: B** — (6x^4)' = 24x^3; at x=1 value 24.
621. Circle radius r=5, dr/dt=2. dA/dt = k pi where k = ? A) 12 B) 20 C) 36 D) 16 **Answer: B** — A=pi r^2, dA/dt=2 pi r dr/dt = 2 pi x5x2 = 20 pi.
622. f(x) = x^2-2x. f'(1) = ? A) 1 B) 3 C) 0 D) 2 **Answer: C** — f'(x) = 2x - 2; at x=1: 0.
623. Slope of tangent to y = x^2 - 4x at x = 5 is? A) 8 B) 4 C) 1 D) 6 **Answer: D** — y' = 2x - 4; at x=5 slope = 6.
624. f(x) = 3x^2. f'(5) = ? A) 30 B) 32 C) 35 D) 27 **Answer: A** — f'(x) = 6x + 0; at x=5: 30.
625. f(x) = e^(2x). f'(0) = ? A) 4 B) 2 C) 5 D) 0 **Answer: B** — f'(x) = 2e^(2x); f'(0) = 2.
626. f(x) = -5x^2+2x. f'(3) = ? A) -28 B) -25 C) -31 D) -22 **Answer: A** — f'(x) = -10x + 2; at x=3: -28.
627. f(x) = x^2. f'(3) = ? A) 4 B) 8 C) 6 D) 3 **Answer: C** — f'(x) = 2x + 0; at x=3: 6.
628. f(x) = -5x^2-6x. f'(-1) = ? A) 5.0 B) 2 C) 8 D) 4.0 **Answer: D** — f'(x) = -10x - 6; at x=-1: 4.
629. f(x) = -x^2-6x. f'(3) = ? A) -15 B) -10 C) -12 D) -7 **Answer: C** — f'(x) = -2x - 6; at x=3: -12.
630. f(x) = -x^2+4x. f'(-3) = ? A) 10 B) 8 C) 9 D) 14 **Answer: A** — f'(x) = -2x + 4; at x=-3: 10.
631. Normal slope to curve with tangent slope 1 is? A) -4 B) -1 C) 1 D) 4 **Answer: B** — Normal slope = -1/(tangent slope) = -1/1.
632. f(x) = x^2 - 4x has minimum value? A) -6 B) 0 C) -2 D) -4 **Answer: D** — f'(x)=2x-4=0 at x=2; f(2) = 4-8 = -4.
633. f(x) = x^2+2x. f'(5) = ? A) 12.0 B) 13.0 C) 16 D) 11 **Answer: A** — f'(x) = 2x + 2; at x=5: 12.
634. MVT for f(x)=x^2 on [0,1]: c satisfies 2c = ? A) 3 B) 6 C) 1 D) 4 **Answer: C** — Average slope = 1/1 = 1; f'(c)=2c=1, c=1/2.
635. f(x) = -x^2. f'(-3) = ? A) 9 B) 6 C) 8 D) 3 **Answer: B** — f'(x) = -2x + 0; at x=-3: 6.
636. f(x) = -2x. f'(2) = ? A) -5 B) 0 C) 3 D) -2 **Answer: D** — f'(x) = 0x - 2; at x=2: -2.
637. Slope of tangent to y = x^2 + 6x at x = 0 is? A) 1 B) 8 C) 4 D) 6 **Answer: D** — y' = 2x + 6; at x=0 slope = 6.
638. f(x) = sin(4x). f'(0) = ? A) 1 B) 9 C) 4 D) 6 **Answer: C** — f'(x) = 4cos(4x); f'(0) = 4.
639. Derivative of 2x^9 at x=1 is? A) 18 B) 24 C) 30 D) 12 **Answer: A** — (2x^9)' = 18x^8; at x=1 value 18.
640. Circle radius r=10, dr/dt=2. dA/dt = k pi where k = ? A) 48 B) 40 C) 32 D) 52 **Answer: B** — A=pi r^2, dA/dt=2 pi r dr/dt = 2 pi x10x2 = 40 pi.
641. f(x) = x^2-2x. f'(-3) = ? A) -5 B) -6 C) -8 D) -3 **Answer: C** — f'(x) = 2x - 2; at x=-3: -8.
642. Slope of tangent to y = x^2 - 4x at x = -2 is? A) -6 B) -5 C) 2 D) -8 **Answer: D** — y' = 2x - 4; at x=-2 slope = -8.
643. f(x) = 8x^2. f'(4) = ? A) 61 B) 64 C) 67 D) 70 **Answer: B** — f'(x) = 16x + 0; at x=4: 64.
644. f(x) = e^(3x). f'(0) = ? A) 3 B) 2 C) 7 D) 1 **Answer: A** — f'(x) = 3e^(3x); f'(0) = 3.
645. f(x) = 4x^2+8x. f'(0) = ? A) 8 B) 5 C) 6 D) 9 **Answer: A** — f'(x) = 8x + 8; at x=0: 8.
646. f(x) = -4x^2-4x. f'(0) = ? A) -6 B) -1 C) -2 D) -4 **Answer: D** — f'(x) = -8x - 4; at x=0: -4.
647. f(x) = -x^2-4x. f'(-3) = ? A) 5 B) 0 C) 2 D) 4 **Answer: C** — f'(x) = -2x - 4; at x=-3: 2.
648. f(x) = -x^2+8x. f'(1) = ? A) 7.0 B) 6.0 C) 8 D) 9 **Answer: B** — f'(x) = -2x + 8; at x=1: 6.
649. Normal slope to curve with tangent slope 2 is? A) -7 / 2 B) -1/2 C) 11/2 D) 5/2 **Answer: B** — Normal slope = -1/(tangent slope) = -1/2.
650. f(x) = x^2 - 20x has minimum value? A) -8 B) -9 C) -11 D) -100 **Answer: D** — f'(x)=2x-20=0 at x=10; f(10) = 100-200 = -100.
651. f(x) = x^2+6x. f'(-3) = ? A) 6 B) 2 C) 0 D) 3 **Answer: C** — f'(x) = 2x + 6; at x=-3: 0.
652. MVT for f(x)=x^2 on [0,3]: c satisfies 2c = ? A) 3.0 B) -2 C) 8 D) 4.0 **Answer: A** — Average slope = 9/3 = 3; f'(c)=2c=3, c=3/2.
653. f(x) = -4x. f'(4) = ? A) -1 B) 2 C) -4.0 D) -3.0 **Answer: C** — f'(x) = 0x - 4; at x=4: -4.
654. Slope of tangent to y = x^2 + 8x at x = -3 is? A) 4 B) 1 C) 3.0 D) 2.0 **Answer: D** — y' = 2x + 8; at x=-3 slope = 2.
655. f(x) = sin(6x). f'(0) = ? A) 7.0 B) 6.0 C) 4 D) 5 **Answer: B** — f'(x) = 6cos(6x); f'(0) = 6.
656. Derivative of 4x^9 at x=1 is? A) 36.0 B) 37.0 C) 28 D) 44 **Answer: A** — (4x^9)' = 36x^8; at x=1 value 36.
657. Circle radius r=1, dr/dt=2. dA/dt = k pi where k = ? A) 4 B) 6 C) 0 D) 2 **Answer: A** — A=pi r^2, dA/dt=2 pi r dr/dt = 2 pi x1x2 = 4 pi.
658. f(x) = x^2-4x. f'(3) = ? A) 0 B) 2 C) 1 D) 6 **Answer: B** — f'(x) = 2x - 4; at x=3: 2.
659. Slope of tangent to y = x^2 - 6x at x = 2 is? A) -3 B) -1 C) -2 D) 0 **Answer: C** — y' = 2x - 6; at x=2 slope = -2.
660. f(x) = 2x^2. f'(2) = ? A) 14 B) 9.0 C) 11 D) 8.0 **Answer: D** — f'(x) = 4x + 0; at x=2: 8.
661. f(x) = e^(7x). f'(0) = ? A) 7 B) 5 C) 9 D) 4 **Answer: A** — f'(x) = 7e^(7x); f'(0) = 7.
662. f(x) = 6x^2+8x. f'(-2) = ? A) -18 B) -16 C) -13 D) -14 **Answer: B** — f'(x) = 12x + 8; at x=-2: -16.
663. f(x) = 8x^2-6x. f'(-2) = ? A) -34 B) -40 C) -38 D) -39 **Answer: C** — f'(x) = 16x - 6; at x=-2: -38.
664. f(x) = -x^2-4x. f'(5) = ? A) -16 B) -15 C) -10 D) -14 **Answer: D** — f'(x) = -2x - 4; at x=5: -14.
665. f(x) = -x^2+4x. f'(1) = ? A) 4 B) 3.0 C) 2.0 D) -1 **Answer: C** — f'(x) = -2x + 4; at x=1: 2.
666. Normal slope to curve with tangent slope 8 is? A) -25/8 B) -1/8 C) 23/8 D) 47/8 **Answer: B** — Normal slope = -1/(tangent slope) = -1/8.
667. f(x) = x^2 - 8x has minimum value? A) -16 B) -12 C) -8 D) -20 **Answer: A** — f'(x)=2x-8=0 at x=4; f(4) = 16-32 = -16.

### Integrals and Applications (supplementary)

668. Partial fractions needs first, if improper A) integration by parts applied at once B) trig substitution for the denominator C) differentiating numerator and denominator D) polynomial long division **Answer: D** — Make degree numerator < denominator first.
669. FTC Part 2 says integral_a^b f = A) F(b) + F(a) B) F(a) - F(b) C) F(b) - F(a) D) f(b) - f(a), values not antiderivative **Answer: C** — Antiderivative evaluated top minus bottom.
670. Integral of 2x(x^2+1)^2 dx = (x^2+1)^3/k + C where k = ? A) 3 B) 2 C) 1 D) 7 **Answer: A** — u=x^2+1, du=2x dx: integral u^2 du = u^3/3 + C.
671. Revolving y=x, 0<=x<=9, about x-axis: volume = k pi, k = ? A) 25 B) 243 C) 26 D) 23 **Answer: B** — V = pi integral_0^9 x^2 dx = pi x 9^3/3, so k = 243.
672. Disk volume about x-axis is A) pi integral f(x) dx without square B) integral [f(x)]^2 dx without pi C) 2pi integral f(x) dx D) pi integral [f(x)]^2 dx as used in this course **Answer: D** — Disks: pi r^2 thickness, r=f(x).
673. Improper integral from 1 to infinity of dx/x^12 = ? A) 1/11 B) 34/11 C) -21/11 D) 23/11 **Answer: A** — p=12>1 converges to 1/(p-1) = 1/11.
674. Integral from 0 to 6 of 2x dx = ? A) 30 B) 36 C) 60 D) 24 **Answer: B** — Antiderivative x^2; 6^2 - 0 = 36.
675. Integral_a^b f = -4, integral_a^b g = 5. Integral_a^b (f+2g) = ? A) 3 B) 7 C) 8 D) 6 **Answer: D** — Linearity: -4 + 2x5 = 6.
676. Area under y = x from 0 to 6 is? A) 0 B) 30 C) 18.0 D) 19.0 **Answer: C** — Integral_0^6 x dx = 6^2/2 = 18.
677. Integral_1^infinity dx/x^p converges iff A) p > 1 B) p < 1 C) all p D) p = 1 exactly **Answer: A** — Benchmark p-integral at infinity.
678. Integral of 1/x dx is A) 1/x^2 + C by power rule misuse B) x ln x + C without the -x term C) ln|x| + C D) e^x + C **Answer: C** — Power rule excludes n=-1; answer ln|x|+C.
679. Integral from 0 to 1 of 2x^11 dx = ? A) 61/6 B) 31/6 C) -29/6 D) 1/6 **Answer: D** — Antiderivative 2x^12/12; evaluate 0 to 1: 2/12.
680. Average value of f(x)=2x on [0,11] is? A) 8 B) 11 C) 13 D) 16 **Answer: B** — Integral = 121; divide by length 11: average 11.
681. Area between curves top T, bottom B is A) integral (T + B) dx C) integral T x B dx D) integral (T - B) dx **Answer: D** — Integrate top minus bottom over the interval.
682. Arc length of y=f(x) integrand is A) sqrt(f(x)^2 + f'(x)^2) mixed terms B) sqrt(1 + [f'(x)]^2) C) sqrt(1 + f(x)^2) without derivative D) 1 + [f'(x)]^2 without square root **Answer: B** — L = integral sqrt(1+(f')^2) dx.
683. Integration by parts formula is A) integral u dv = uv + integral v du B) integral u dv = (uv)' with no remainder C) integral u dv = uv - integral v du in the sense used here D) integral u dv = u'v - integral u v' **Answer: C** — Reverse product rule.
684. Integral of 2x(x^2+1)^3 dx = (x^2+1)^4/k + C where k = ? A) 4 B) 2 C) 8 D) 3 **Answer: A** — u=x^2+1, du=2x dx: integral u^3 du = u^4/4 + C.
685. Revolving y=x, 0<=x<=7, about x-axis: volume = k pi, k = ? A) 343/3 B) 238 / 3 C) 553/3 D) 448/3 **Answer: A** — V = pi integral_0^7 x^2 dx = pi x 7^3/3, so k = 343/3.
686. Improper integral from 1 to infinity of dx/x^2 = ? A) 3 B) 4 C) 1 D) 6 **Answer: C** — p=2>1 converges to 1/(p-1) = 1/1.
687. Integral from 0 to 9 of 2x dx = ? A) 90 B) 99 C) 54 D) 81 **Answer: D** — Antiderivative x^2; 9^2 - 0 = 81.
688. Integral_a^b f = -3, integral_a^b g = 5. Integral_a^b (f+2g) = ? A) 9 B) 7 C) 2 D) 5 **Answer: B** — Linearity: -3 + 2x5 = 7.
689. Area under y = x from 0 to 5 is? A) 5/2 B) 25/2 C) -25/2 D) 55/2 **Answer: B** — Integral_0^5 x dx = 5^2/2 = 25/2.
690. Integral from 0 to 1 of 3x^5 dx = ? A) 1/2 B) -1/2 C) 5/2 D) 3/2 **Answer: A** — Antiderivative 3x^6/6; evaluate 0 to 1: 3/6.
691. Average value of f(x)=2x on [0,5] is? A) 7 B) 8 C) 3 D) 5 **Answer: D** — Integral = 25; divide by length 5: average 5.
692. Integral of 2x(x^2+1)^4 dx = (x^2+1)^5/k + C where k = ? A) 6.0 B) 9 C) 5.0 D) 3 **Answer: C** — u=x^2+1, du=2x dx: integral u^4 du = u^5/5 + C.
693. Revolving y=x, 0<=x<=4, about x-axis: volume = k pi, k = ? A) 28/3 B) 88/3 C) 124/3 D) 64/3 **Answer: D** — V = pi integral_0^4 x^2 dx = pi x 4^3/3, so k = 64/3.
694. Improper integral from 1 to infinity of dx/x^13 = ? A) 121/12 B) -59/12 C) 1/12 D) 61/12 **Answer: C** — p=13>1 converges to 1/(p-1) = 1/12.
695. Integral from 0 to 4 of 2x dx = ? A) 16 B) 28 C) 4 D) 40 **Answer: A** — Antiderivative x^2; 4^2 - 0 = 16.
696. Integral_a^b f = 7, integral_a^b g = 1. Integral_a^b (f+2g) = ? A) 7 B) 9 C) 6 D) 8 **Answer: B** — Linearity: 7 + 2x1 = 9.
697. Area under y = x from 0 to 9 is? A) 171/2 B) 81/2 C) -9/2 D) 261/2 **Answer: B** — Integral_0^9 x dx = 9^2/2 = 81/2.
698. Integral from 0 to 1 of 6x^11 dx = ? A) 1/2 B) -9/2 C) 21/2 D) 11/2 **Answer: A** — Antiderivative 6x^12/12; evaluate 0 to 1: 6/12.
699. Average value of f(x)=2x on [0,4] is? A) 5 B) 1 C) 4 D) 6 **Answer: C** — Integral = 16; divide by length 4: average 4.
700. Integral of 2x(x^2+1)^8 dx = (x^2+1)^9/k + C where k = ? A) 8 B) 7 C) 6 D) 9 **Answer: D** — u=x^2+1, du=2x dx: integral u^8 du = u^9/9 + C.
701. Revolving y=x, 0<=x<=1, about x-axis: volume = k pi, k = ? A) 7/3 B) 4/3 C) 1/3 D) -2/3 **Answer: C** — V = pi integral_0^1 x^2 dx = pi x 1^3/3, so k = 1/3.
702. Improper integral from 1 to infinity of dx/x^6 = ? A) 31/5 B) -14/5 C) 16/5 D) 1/5 **Answer: D** — p=6>1 converges to 1/(p-1) = 1/5.
703. Integral from 0 to 11 of 2x dx = ? A) 121 B) 23 C) 6 D) 17 **Answer: A** — Antiderivative x^2; 11^2 - 0 = 121.
704. Integral_a^b f = -3, integral_a^b g = 7. Integral_a^b (f+2g) = ? A) 14 B) 11 C) 8 D) 17 **Answer: B** — Linearity: -3 + 2x7 = 11.
705. Area under y = x from 0 to 3 is? A) 9/2 B) 15/2 C) 21/2 D) 3/2 **Answer: A** — Integral_0^3 x dx = 3^2/2 = 9/2.
706. Integral from 0 to 1 of 1x^11 dx = ? A) -35/12 B) 25/12 C) 1/12 D) 13/12 **Answer: C** — Antiderivative 1x^12/12; evaluate 0 to 1: 1/12.
707. Average value of f(x)=2x on [0,10] is? A) 13 B) 10 C) 5 D) 8 **Answer: B** — Integral = 100; divide by length 10: average 10.
708. Integral of 2x(x^2+1)^12 dx = (x^2+1)^13/k + C where k = ? A) 12 B) 17 C) 11 D) 13 **Answer: D** — u=x^2+1, du=2x dx: integral u^12 du = u^13/13 + C.
709. Revolving y=x, 0<=x<=8, about x-axis: volume = k pi, k = ? A) 656 / 3 B) 512/3 C) 440/3 D) 584/3 **Answer: B** — V = pi integral_0^8 x^2 dx = pi x 8^3/3, so k = 512/3.
710. Improper integral from 1 to infinity of dx/x^11 = ? A) 11/10 B) 21/10 C) 1/10 D) -29/10 **Answer: C** — p=11>1 converges to 1/(p-1) = 1/10.
711. Integral from 0 to 7 of 2x dx = ? A) 49 B) 35 C) 70 D) 14 **Answer: A** — Antiderivative x^2; 7^2 - 0 = 49.
712. Integral_a^b f = -2, integral_a^b g = 5. Integral_a^b (f+2g) = ? A) 7 B) 9 C) 6 D) 8 **Answer: D** — Linearity: -2 + 2x5 = 8.
713. Area under y = x from 0 to 4 is? A) 0 B) 9.0 C) 8.0 D) 4 **Answer: C** — Integral_0^4 x dx = 4^2/2 = 8.
714. Integral from 0 to 1 of 6x^3 dx = ? A) 3/2 B) 13/2 C) 23/2 D) -7/2 **Answer: A** — Antiderivative 6x^4/4; evaluate 0 to 1: 6/4.
715. Average value of f(x)=2x on [0,3] is? A) 5 B) 3 C) 0 D) 8 **Answer: B** — Integral = 9; divide by length 3: average 3.
716. Integral of 2x(x^2+1)^6 dx = (x^2+1)^7/k + C where k = ? A) 5 B) 9 C) 6 D) 7 **Answer: D** — u=x^2+1, du=2x dx: integral u^6 du = u^7/7 + C.
717. Revolving y=x, 0<=x<=3, about x-axis: volume = k pi, k = ? A) 3 B) 7 C) 9 D) 6 **Answer: C** — V = pi integral_0^3 x^2 dx = pi x 3^3/3, so k = 9.
718. Improper integral from 1 to infinity of dx/x^3 = ? A) 1/2 B) 5/2 C) 3/2 D) -5/2 **Answer: A** — p=3>1 converges to 1/(p-1) = 1/2.
719. Integral from 0 to 12 of 2x dx = ? A) 10 B) 144 C) 21 D) 18 **Answer: B** — Antiderivative x^2; 12^2 - 0 = 144.
720. Integral_a^b f = 1, integral_a^b g = -1. Integral_a^b (f+2g) = ? A) -4 B) 4 C) 1 D) -1 **Answer: D** — Linearity: 1 + 2x-1 = -1.
721. Area under y = x from 0 to 8 is? A) 32.0 B) 33.0 C) 56 D) 16 **Answer: A** — Integral_0^8 x dx = 8^2/2 = 32.
722. Integral from 0 to 1 of 5x^12 dx = ? A) 31/13 B) -34/13 C) 18/13 D) 5/13 **Answer: D** — Antiderivative 5x^13/13; evaluate 0 to 1: 5/13.
723. Average value of f(x)=2x on [0,6] is? A) 8 B) 6 C) 4 D) 1 **Answer: B** — Integral = 36; divide by length 6: average 6.
724. Integral of 2x(x^2+1)^9 dx = (x^2+1)^10/k + C where k = ? A) 11.0 B) 8 C) 10.0 D) 9 **Answer: C** — u=x^2+1, du=2x dx: integral u^9 du = u^10/10 + C.
725. Revolving y=x, 0<=x<=2, about x-axis: volume = k pi, k = ? A) 2/3 B) 8/3 C) -4/3 D) 32/3 **Answer: B** — V = pi integral_0^2 x^2 dx = pi x 2^3/3, so k = 8/3.
726. Improper integral from 1 to infinity of dx/x^7 = ? A) 1/6 B) 7/6 C) -5/6 D) 13/6 **Answer: A** — p=7>1 converges to 1/(p-1) = 1/6.
727. Integral from 0 to 2 of 2x dx = ? A) 8 B) 0 C) 4 D) 6 **Answer: C** — Antiderivative x^2; 2^2 - 0 = 4.
728. Integral_a^b f = -1, integral_a^b g = -3. Integral_a^b (f+2g) = ? A) -9 B) -4 C) -5 D) -7 **Answer: D** — Linearity: -1 + 2x-3 = -7.
729. Area under y = x from 0 to 1 is? A) 21/2 B) 11/2 C) 1/2 D) -9/2 **Answer: C** — Integral_0^1 x dx = 1^2/2 = 1/2.
730. Integral from 0 to 1 of 7x^10 dx = ? A) 18/11 B) 7/11 C) 29/11 D) -4/11 **Answer: B** — Antiderivative 7x^11/11; evaluate 0 to 1: 7/11.
731. Average value of f(x)=2x on [0,12] is? A) 12 B) 14 C) 13 D) 9 **Answer: A** — Integral = 144; divide by length 12: average 12.
732. Integral of 2x(x^2+1)^11 dx = (x^2+1)^12/k + C where k = ? A) 11 B) 16 C) 10 D) 12 **Answer: D** — u=x^2+1, du=2x dx: integral u^11 du = u^12/12 + C.
733. Revolving y=x, 0<=x<=5, about x-axis: volume = k pi, k = ? A) 155 / 3 B) 140/3 C) 125/3 D) 80/3 **Answer: C** — V = pi integral_0^5 x^2 dx = pi x 5^3/3, so k = 125/3.
734. Improper integral from 1 to infinity of dx/x^4 = ? A) 1/3 B) 7/3 C) -5/3 D) 10/3 **Answer: A** — p=4>1 converges to 1/(p-1) = 1/3.
735. Integral from 0 to 10 of 2x dx = ? A) 13 B) 100 C) 12 D) 8 **Answer: B** — Antiderivative x^2; 10^2 - 0 = 100.
736. Integral_a^b f = 6, integral_a^b g = -1. Integral_a^b (f+2g) = ? A) 2 B) 3 C) 8 D) 4 **Answer: D** — Linearity: 6 + 2x-1 = 4.
737. Area under y = x from 0 to 7 is? A) 49/2 B) 63 / 2 C) 77/2 D) 7/2 **Answer: A** — Integral_0^7 x dx = 7^2/2 = 49/2.
738. Integral from 0 to 1 of 1x^5 dx = ? A) -17/6 B) 13/6 C) 1/6 D) 7/6 **Answer: C** — Antiderivative 1x^6/6; evaluate 0 to 1: 1/6.
739. Average value of f(x)=2x on [0,9] is? A) 7 B) 9 C) 6 D) 8 **Answer: B** — Integral = 81; divide by length 9: average 9.
740. Integral of 2x(x^2+1)^7 dx = (x^2+1)^8/k + C where k = ? A) 6 B) 5 C) 7 D) 8 **Answer: D** — u=x^2+1, du=2x dx: integral u^7 du = u^8/8 + C.
741. Revolving y=x, 0<=x<=6, about x-axis: volume = k pi, k = ? A) 60 B) 90 C) 72 D) 84 **Answer: C** — V = pi integral_0^6 x^2 dx = pi x 6^3/3, so k = 72.
742. Improper integral from 1 to infinity of dx/x^5 = ? A) 1/4 B) 21/4 C) 41/4 D) -19/4 **Answer: A** — p=5>1 converges to 1/(p-1) = 1/4.
743. Integral from 0 to 5 of 2x dx = ? A) 35 B) 30 C) 20 D) 25 **Answer: D** — Antiderivative x^2; 5^2 - 0 = 25.
744. Integral_a^b f = 7, integral_a^b g = -3. Integral_a^b (f+2g) = ? A) 3 B) 1 C) 2 D) 4 **Answer: B** — Linearity: 7 + 2x-3 = 1.
745. Area under y = x from 0 to 10 is? A) 80 B) 110 C) 50.0 D) 51.0 **Answer: C** — Integral_0^10 x dx = 10^2/2 = 50.
746. Integral from 0 to 1 of 5x^5 dx = ? A) 17/6 B) 11/6 C) -13/6 D) 5/6 **Answer: D** — Antiderivative 5x^6/6; evaluate 0 to 1: 5/6.
747. Average value of f(x)=2x on [0,2] is? A) 5 B) 2 C) 0 D) 4 **Answer: B** — Integral = 4; divide by length 2: average 2.
748. Integral of 2x(x^2+1)^1 dx = (x^2+1)^2/k + C where k = ? A) 2 B) 0 C) 1 D) 6 **Answer: A** — u=x^2+1, du=2x dx: integral u^1 du = u^2/2 + C.
749. Revolving y=x, 0<=x<=11, about x-axis: volume = k pi, k = ? A) 1265 / 3 B) 1430/3 C) 1166/3 D) 1331/3 **Answer: D** — V = pi integral_0^11 x^2 dx = pi x 11^3/3, so k = 1331/3.
750. Improper integral from 1 to infinity of dx/x^10 = ? A) 19/9 B) 1/9 C) 46/9 D) -26/9 **Answer: B** — p=10>1 converges to 1/(p-1) = 1/9.

## Sources

- Temhro app source file supplied for this course: the app freshman notes — vectors and vector spaces, matrices and determinants, limits and continuity, derivatives, and integrals (covered in Parts V–IX above; this content matches the Applied Mathematics I sequence rather than the MOSHE Math1011 module, as noted at the top of this file).
- Ministry of Science and Higher Education (MOSHE), Ethiopia, *Mathematics for Natural Sciences* module, September 2019, prepared by Ato Arbsie Yasin, Dr. Berhanu Bekele, Dr. Berhanu Guta and Ato Wondwosen Zemene — Chapter 1 Propositional Logic and Set Theory, Chapter 2 The Real and Complex Number Systems, Chapter 3 Functions, Chapter 4 Analytic Geometry (covered in Parts I–IV above). Copy consulted online: https://quizizz-static.s3.amazonaws.com/_media/_quizizzAIGenDocs/ed1b43d8-23c9-4f2c-814b-61f62c1aa87a-v2

All notes are written in original wording, and all flashcard and MCQ questions, numbers and worked examples in this file are original; no questions were copied from either source. Calculation answers were generated and checked programmatically.
- Official module (audit): *Mathematics for Natural Sciences*, Ministry of Science and Higher Education, September 2019 — https://drive.google.com/file/d/1hkBbgv-4GsPR2dIXrot8_X2_aSnIXT04/view
