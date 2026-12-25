# EUEE Natural Mathematics Materials

Simple plain-English notes, flashcards and practice questions for the Ethiopian
University Entrance Examination (EUEE), Natural Science stream.

How this file is organised:

- Part 1: Notes. Grade 12 units first (Sequences and Series, Introduction to
  Calculus, Statistics, Linear Programming, Mathematical Applications in
  Business), then the Grade 11 and earlier topics the exam still draws on
  (functions, rational functions, matrices, determinants, vectors,
  transformations, probability, trigonometry, exponentials and logarithms,
  coordinate geometry and conics, complex numbers, logic and proof, number
  system and algebra).
- Part 2: 500 flashcards. Say the answer out loud before you read it.
- Part 3: 750 multiple choice questions. Each has 4 options, the answer
  letter, and a one-line explanation.

All questions here are original practice questions written for this file.
They follow the topics and style of the Ethiopian curriculum and past EUEE
papers, but they are not copied from any paper. Sources are listed at the end.

Exam tip from past-paper analysis: calculus, exponential and logarithmic
functions, trigonometry, sequences and series, and matrices appear very
often, but questions are spread across Grades 9 to 12, so do not skip the
older algebra, geometry and number topics.

---

## Part 1: Notes

## 1. Sequences and Series (Grade 12 Unit 1)

A sequence is a list of numbers in a clear order: a1, a2, a3, ...
A series is the sum of the terms of a sequence.

Arithmetic sequence: you add the same number d each time (common difference).
- nth term: an = a1 + (n - 1)d
- Sum of first n terms: Sn = n/2 x (a1 + an) = n/2 x (2a1 + (n - 1)d)
- One arithmetic mean between a and b is (a + b)/2.
- To insert k arithmetic means between a and b, first find d = (b - a)/(k + 1).

Geometric sequence: you multiply by the same number r each time (common ratio).
- nth term: an = a1 x r^(n - 1)
- Sum of first n terms (r not 1): Sn = a1(1 - r^n)/(1 - r)
- Infinite sum, only when -1 < r < 1: S = a1/(1 - r). If |r| >= 1 it does not settle.
- One geometric mean between positive a and b is sqrt(ab).
- To insert k geometric means, r = (b/a)^(1/(k+1)).

Sigma notation: sum from k=1 to n of f(k) means put k = 1, 2, ..., n and add.
Useful sums:
- 1 + 2 + ... + n = n(n + 1)/2
- 1^2 + 2^2 + ... + n^2 = n(n + 1)(2n + 1)/6
- 1^3 + 2^3 + ... + n^3 = [n(n + 1)/2]^2
- Sum of a constant c, n times, is nc. Constants can come out of a sigma sum.

Recursive rule: each term is built from earlier terms, for example
a1 = 2, an = an-1 + 3. Write the first few terms one by one.

Applications: saving the same amount each month is arithmetic. Population or
money growing by the same percent each year is geometric. A bouncing ball
height is geometric. Loan and annuity problems also use geometric sums.

Common mistakes: using n instead of (n - 1) in the nth term; using the
infinite sum formula when |r| >= 1; forgetting that r can be negative.

Worked example: a1 = 3, d = 4. a10 = 3 + 9 x 4 = 39. S10 = 10/2 x (3 + 39) = 210.

## 2. Introduction to Calculus: Limits and Continuity (Grade 12 Unit 2)

A limit asks: what value does f(x) get close to as x gets close to a?
It does not ask what f(a) is. The function may not even be defined at a.

- First try direct substitution. If you get a normal number, that is the limit.
- If you get 0/0, factor and cancel, or rationalise, then substitute again.
- Limit at infinity: only the highest powers matter. For a ratio of
  polynomials of the same degree, the limit is (leading coef)/(leading coef).
  If the bottom degree is bigger, the limit is 0.
- Standard limits (x in radians): sin x / x -> 1, tan x / x -> 1,
  (1 - cos x)/x^2 -> 1/2, (e^x - 1)/x -> 1, ln(1 + x)/x -> 1, as x -> 0.
  So sin(ax)/x -> a and sin(ax)/sin(bx) -> a/b.

Continuity at x = a needs three things: f(a) exists, the limit exists
(left limit = right limit), and they are equal. A hole, a jump, or a
vertical asymptote means not continuous there.

Average rate of change on [a, b] is [f(b) - f(a)]/(b - a). It is the slope
of the secant line. The derivative is the limit of this as the interval
shrinks to one point: the slope of the tangent line.

Common mistakes: saying the limit equals f(a) when there is a hole;
using degrees in sin x / x; forgetting left and right limits for
piecewise functions.

## 3. Derivatives and Their Applications (Grade 12 Unit 2)

The derivative f'(x) is the rate of change, and the slope of the tangent.

Basic rules:
- d/dx (c) = 0 for a constant c
- d/dx (x^n) = n x^(n-1)  (power rule: bring power down, reduce power by 1)
- d/dx (e^x) = e^x;  d/dx (a^x) = a^x ln a
- d/dx (ln x) = 1/x
- d/dx (sin x) = cos x;  d/dx (cos x) = -sin x;  d/dx (tan x) = sec^2 x
- Sum rule: derivative of a sum is the sum of derivatives.
- Product rule: (uv)' = u'v + uv'
- Quotient rule: (u/v)' = (u'v - uv')/v^2
- Chain rule: derivative of f(g(x)) is f'(g(x)) x g'(x). Differentiate the
  outside, keep the inside, then multiply by the derivative of the inside.

Tangent line at x = a: slope m = f'(a), point (a, f(a)), line
y - f(a) = m(x - a). Normal line slope is -1/m.

Increasing and decreasing: f' > 0 means increasing, f' < 0 means decreasing.
Stationary points: f' = 0. Use a sign table of f' or the second derivative:
f'' > 0 gives a local minimum, f'' < 0 gives a local maximum.
Inflection point: f'' changes sign.

Applications: velocity is derivative of position; acceleration is derivative
of velocity. Marginal cost is derivative of total cost. For maximum/minimum
word problems: write one variable, differentiate, set to zero, check it makes
sense (for example lengths must be positive).

Common mistakes: forgetting the chain rule factor; sign error in derivative
of cos x; using f(a) as the slope instead of f'(a).

Worked example: f(x) = x^3 - 3x. f'(x) = 3x^2 - 3 = 0 gives x = 1 or x = -1.
f''(x) = 6x, so x = 1 is a local minimum and x = -1 is a local maximum.

## 4. Integrals and Their Applications (Grade 12 Unit 2)

Integration is the reverse of differentiation. The indefinite integral has
a constant + C. The definite integral from a to b is F(b) - F(a), where F
is an antiderivative, and it gives signed area under the curve.

Basic integrals:
- Integral of x^n dx = x^(n+1)/(n+1) + C, for n not equal to -1
- Integral of 1/x dx = ln|x| + C
- Integral of e^x dx = e^x + C
- Integral of sin x dx = -cos x + C; integral of cos x dx = sin x + C
- Integral of f(ax + b) dx = (1/a) F(ax + b) + C for linear inside functions.

Area between a curve and the x-axis: integrate, but if the curve goes below
the axis the integral is negative there, so split at the roots and take
absolute values for total area. Area between two curves: integral of
(top - bottom) dx between the meeting x-values.

Applications: distance from velocity (integrate velocity), total cost from
marginal cost, accumulated quantity from a rate.

Common mistakes: forgetting + C for indefinite integrals; forgetting to
divide by a in the linear chain rule; calling a negative integral an area.

Worked example: integral from 0 to 2 of 3x^2 dx = [x^3] from 0 to 2 = 8.

## 5. Statistics (Grade 11 Unit 7 and Grade 12 Unit 3)

Centre: mean = sum of values / number of values. Median = middle value
after sorting (average of two middle values if the count is even).
Mode = most frequent value. For grouped data use class midpoints:
mean = sum(f x)/sum(f).

Quartiles: Q1 is the 25% point, Q2 is the median, Q3 is the 75% point.
Interquartile range IQR = Q3 - Q1. It shows the spread of the middle half.
Deciles split data into 10 parts; percentiles into 100 parts.
A cumulative frequency curve (ogive) is used to read medians and quartiles
for grouped data.

Absolute dispersion (spread, in the units of the data):
- Range = maximum - minimum
- Mean deviation = average of |x - mean|
- Variance = average of (x - mean)^2. Population variance divides by N;
  sample variance divides by n - 1. Read the question wording.
- Standard deviation = sqrt(variance). It is in the original units.

Relative dispersion (no units, good for comparing different data sets):
- Coefficient of variation CV = (standard deviation / mean) x 100%.
  Smaller CV means more consistent data.
- Coefficient of range = (max - min)/(max + min).
- Quartile coefficient of dispersion = (Q3 - Q1)/(Q3 + Q1).

Skewness: mean > median usually means positively (right) skewed; mean <
median means negatively (left) skewed; mean = median suggests symmetry.
Pearson coefficient of skewness = 3(mean - median)/standard deviation.

Sampling: a population is everyone you study; a sample is a part of it.
Simple random sampling gives everyone equal chance. Systematic sampling
takes every kth person. Stratified sampling takes a fair share from each
group (stratum). Cluster sampling takes whole groups. Convenience sampling
is easy but biased. A good sample is random and representative.

Common mistakes: median without sorting first; variance without squaring;
comparing consistency using standard deviation when means are very different
(use CV instead).

## 6. Linear Programming (Grade 12 Unit 4)

Linear programming finds the best (maximum or minimum) value of a linear
objective function Z = ax + by, subject to linear constraints (inequalities),
usually with x >= 0 and y >= 0.

Method:
1. Name the variables clearly, for example x = number of tables.
2. Write the objective function: what you maximise (profit) or minimise (cost).
3. Write every constraint as an inequality.
4. Graph each boundary line. Test a point, often (0,0), to choose the side.
5. The overlap region is the feasible region. It is a polygon.
6. The best value always occurs at a corner (vertex) of the feasible region.
   Find each corner by solving pairs of boundary lines, then evaluate Z at
   every corner and choose the biggest or smallest as asked.

If the feasible region is unbounded, a maximum may not exist. If the answer
must be whole items, check nearby whole-number points if the corner is not
whole. Spreadsheet solvers do the same search, but the corner idea is the key.

Common mistakes: shading the wrong side; forgetting x >= 0, y >= 0;
evaluating Z at a point outside the feasible region; mixing up maximise
and minimise.

Worked example: maximise Z = 3x + 2y with corners (0,0), (4,0), (2,3), (0,4).
Z values are 0, 12, 12, 8, so the maximum is 12.

## 7. Mathematical Applications in Business (Grade 12 Unit 5)

Basic ideas: cost price, selling price, profit = selling price - cost price,
loss = cost price - selling price. Profit percent is usually on cost price
unless stated otherwise. Discount is a reduction on the marked price.
VAT is a tax added on price; in Ethiopia VAT is commonly 15% in problems.
Withholding tax is deducted before payment in some problems: read the order
carefully (tax before or after VAT changes the answer).

Break-even: total revenue = total cost. With fixed cost F, variable cost v
per unit and price p per unit, break-even quantity = F/(p - v).

Simple interest: I = Prt, amount A = P(1 + rt). P is principal, r is rate
per year as a decimal, t is time in years.
Compound interest: A = P(1 + r/n)^(nt), where n is compounds per year.
Effective annual rate = (1 + r/n)^n - 1.
Present value is the reverse: P = A/(1 + r)^t. Money today is worth more
than the same money later; this is the time value of money.

Annuity: equal payments at equal times. Future value of ordinary annuity
(payments at end of each period): FV = R[((1 + i)^n - 1)/i].
Annuity due (payments at start) is worth one extra period of interest:
multiply by (1 + i). Present value of ordinary annuity:
PV = R[(1 - (1 + i)^(-n))/i]. Loans and amortisation use present value:
each payment covers interest first, then reduces the balance.
Depreciation: straight line loses the same amount each year; reducing
balance loses the same percent each year, like compound decay.

Taxation ideas: income tax is often charged in bands (each band rate applies
only to income inside that band), VAT is added to price, and withholding tax
is deducted at source. Always state whether a price is before or after tax.

Common mistakes: using r as 8 instead of 0.08; mixing months and years;
forgetting a down payment in total amount paid; treating annuity due as
ordinary annuity.

Worked example: Birr 10,000 at 10% compound yearly for 2 years becomes
10,000 x 1.1^2 = Birr 12,100.

## 8. Relations and Functions (Grade 11 Unit 1; Grade 10 Unit 1)

A relation pairs inputs with outputs. A function gives exactly one output
for each input. Domain = allowed inputs. Range = outputs actually reached.
The vertical line test checks a graph: if a vertical line cuts it more than
once, it is not a function.

Types: polynomial, rational, absolute value |x|, signum, greatest integer
(floor), piecewise, exponential, logarithmic, trigonometric.
Even function: f(-x) = f(x), symmetric about the y-axis.
Odd function: f(-x) = -f(x), symmetric about the origin.
One-to-one: different inputs give different outputs (horizontal line test).
Onto: every value in the codomain is reached.

Composition: (f o g)(x) = f(g(x)). Do g first, then f. Order matters.
Inverse function f^-1 undoes f; it exists (as a function) when f is
one-to-one. To find it: write y = f(x), swap x and y, solve for y.
Graph of inverse is reflection in the line y = x. Note f^-1(x) is not 1/f(x).

Transformations of y = f(x): y = f(x) + k shifts up by k; y = f(x - h)
shifts right by h; y = -f(x) reflects in x-axis; y = f(-x) reflects in
y-axis; y = a f(x) stretches vertically.

Quadratic function f(x) = ax^2 + bx + c: vertex x = -b/(2a); opens up if
a > 0 (minimum), down if a < 0 (maximum). Roots from factorising or
x = [-b +/- sqrt(b^2 - 4ac)]/(2a). Discriminant D = b^2 - 4ac:
D > 0 two real roots, D = 0 one repeated root, D < 0 no real roots.
Sum of roots = -b/a, product of roots = c/a.

## 9. Rational Expressions and Rational Functions (Grade 11 Unit 2)

A rational expression is P(x)/Q(x) with polynomials P and Q, Q not zero.
Simplify by factorising top and bottom and cancelling common factors.
Never cancel terms that are only added or subtracted.

Domain excludes values making the denominator zero. Those x-values give
vertical asymptotes (or holes if the factor also cancels in the numerator).
Horizontal asymptote: compare degrees. Bottom degree bigger: y = 0.
Equal degrees: y = (leading coef top)/(leading coef bottom).
Top degree one bigger: oblique (slant) asymptote from polynomial division.
x-intercepts come from numerator = 0; y-intercept from x = 0.

Solving rational equations: multiply through by the common denominator,
solve, then reject any answer that makes an original denominator zero.
Partial fractions split a rational expression into simpler pieces, used
before integration: for example 1/[(x-1)(x+2)] = A/(x-1) + B/(x+2).

## 10. Matrices and Determinants (Grade 11 Units 3 and 4)

A matrix is a rectangular array. Order is rows x columns. Add or subtract
only same-order matrices, entry by entry. Scalar multiplication multiplies
every entry. Matrix multiplication AB needs columns of A = rows of B;
entry (i,j) is row i of A dotted with column j of B. In general AB is not BA.
Transpose A^T swaps rows and columns. Identity matrix I has 1s on the main
diagonal and 0s elsewhere; AI = IA = A.

Determinant of [[a,b],[c,d]] is ad - bc. For 3x3 use cofactor expansion
along any row or column, with checkerboard signs + - + / - + - / + - +.
Properties: det(AB) = det(A)det(B); det(A^T) = det(A); swapping two rows
changes the sign; a row of zeros or two equal rows gives determinant 0;
multiplying one row by k multiplies the determinant by k.

Inverse: A^-1 exists only if det(A) is not 0 (non-singular). For 2x2:
A^-1 = 1/(ad - bc) x [[d, -b],[-c, a]]. For larger matrices use adjoint:
A^-1 = adj(A)/det(A), or row reduction on [A | I]. Also (AB)^-1 = B^-1 A^-1
(order reverses).

Solving systems: write AX = B, then X = A^-1 B. Cramer's rule replaces one
column at a time with B and divides determinants. Row operations (swap rows,
multiply a row by a non-zero number, add a multiple of one row to another)
do not change the solution set.

Area of triangle with vertices (x1,y1), (x2,y2), (x3,y3) is
1/2 |det of rows (x1,y1,1), (x2,y2,1), (x3,y3,1)|. Determinant zero means
the three points are collinear.

Common mistakes: multiplying matrices entry by entry; forgetting to swap
b and c signs in the 2x2 inverse; trying to invert a singular matrix.


## 11. Vectors (Grade 11 Unit 5; 3D vectors from old Grade 12)

A vector has magnitude (length) and direction. In components, v = (x, y)
or xi + yj. Magnitude |v| = sqrt(x^2 + y^2). Unit vector = v/|v|.
Add and subtract component by component. Scalar multiplication stretches
or reverses the vector. Position vector of point P is OP; vector AB = B - A.

Dot (scalar) product: a . b = a1b1 + a2b2 = |a||b| cos(theta).
- a . b = 0 means a and b are perpendicular (for non-zero vectors).
- cos(theta) = (a . b)/(|a||b|) gives the angle between vectors.
- Projection of a onto b is (a . b)/|b| (scalar) in the direction of b.

Parallel vectors are scalar multiples of each other. A point dividing AB
in ratio m:n has position (nA + mB)/(m + n) (section formula); midpoint is
the average of endpoints. In 3D, v = (x, y, z), |v| = sqrt(x^2+y^2+z^2),
and the dot product adds the third component product. Direction cosines
are x/|v|, y/|v|, z/|v|.

Applications: displacement, velocity, force. Resultant of two vectors is
their sum; equilibrium means the sum is zero.

## 12. Transformations of the Plane (Grade 11 Unit 6)

- Translation by (a, b): (x, y) -> (x + a, y + b).
- Reflection in x-axis: (x, y) -> (x, -y). In y-axis: (x, y) -> (-x, y).
  In line y = x: (x, y) -> (y, x). In line y = -x: (x, y) -> (-y, -x).
- Rotation about origin: 90 degrees anticlockwise (x, y) -> (-y, x);
  180 degrees (x, y) -> (-x, -y); 90 degrees clockwise (x, y) -> (y, -x).
- Dilation (enlargement) centre origin, scale factor k: (x, y) -> (kx, ky).
  Areas scale by k^2. |k| > 1 enlarges, |k| < 1 shrinks.
- Shear and stretch change one coordinate by a multiple of the other or
  by a scale factor.
Rigid transformations (translation, reflection, rotation) keep lengths and
angles. Reflection reverses orientation; the others keep it.
Composition means do one transformation, then the next; order can matter.

## 13. Probability and Counting (Grade 11 Unit 8)

Probability P(E) = favourable outcomes / total equally likely outcomes.
Always 0 <= P(E) <= 1. Complement: P(not E) = 1 - P(E).
Addition rule: P(A or B) = P(A) + P(B) - P(A and B). If A and B are
mutually exclusive (cannot both happen), the last term is 0.
Conditional probability: P(A|B) = P(A and B)/P(B), the chance of A given B
already happened. Independent events: P(A and B) = P(A) x P(B); one does
not affect the other. Mutually exclusive and independent are different ideas.
Drawing without replacement changes the counts for the second draw.

Counting: multiplication principle (choices multiply). Permutations count
order: nPr = n!/(n-r)!. Combinations ignore order: nCr = n!/(r!(n-r)!).
Circular arrangements of n people: (n-1)!. Arrangements with repeated
letters divide by factorials of the repeats.
Binomial theorem: (a + b)^n expands with coefficients nCr; the term with
b^r is nCr a^(n-r) b^r. Pascal's triangle gives the coefficients.

Common mistakes: adding probabilities for "and" events; forgetting to
subtract the overlap in "or"; using permutations when order does not matter.

## 14. Trigonometry (Grade 10 Unit 4; further trig from old Grade 11)

In a right triangle: sin = opposite/hypotenuse, cos = adjacent/hypotenuse,
tan = opposite/adjacent. On the unit circle, point at angle theta is
(cos theta, sin theta). Signs by quadrant: All positive in Q1, Sin in Q2,
Tan in Q3, Cos in Q4 (ASTC).

Exact values: sin 30 = 1/2, cos 30 = sqrt(3)/2, tan 30 = 1/sqrt(3);
sin 45 = cos 45 = sqrt(2)/2, tan 45 = 1; sin 60 = sqrt(3)/2, cos 60 = 1/2,
tan 60 = sqrt(3). Radians: 180 degrees = pi radians; arc length s = r theta
(theta in radians); sector area = 1/2 r^2 theta.

Identities: sin^2 x + cos^2 x = 1; 1 + tan^2 x = sec^2 x;
sin(2x) = 2 sin x cos x; cos(2x) = cos^2 x - sin^2 x = 2cos^2 x - 1
= 1 - 2sin^2 x; sin(A+B) = sin A cos B + cos A sin B;
cos(A+B) = cos A cos B - sin A sin B;
tan(A+B) = (tan A + tan B)/(1 - tan A tan B).
Periods: sin and cos repeat every 360 degrees (2pi); tan every 180 degrees.
Graph y = a sin(bx + c) + d: amplitude |a|, period 360/b degrees, shift from c, d.

Solving triangles: sine rule a/sin A = b/sin B = c/sin C = 2R.
Cosine rule c^2 = a^2 + b^2 - 2ab cos C. Area = 1/2 ab sin C.
Angle of elevation is measured up from horizontal; depression down.

## 15. Exponential and Logarithmic Functions (Grade 10 Unit 3)

Exponent laws: a^m x a^n = a^(m+n); a^m/a^n = a^(m-n); (a^m)^n = a^(mn);
a^0 = 1; a^(-n) = 1/a^n; a^(1/n) is the nth root of a; a^(m/n) = (nth root of a)^m.
Exponential function y = a^x (a > 0, a not 1): always positive, passes
through (0,1), grows if a > 1, decays if 0 < a < 1. Horizontal asymptote y = 0.
Growth/decay model: A = A0 (1 + r)^t or A = A0 e^(kt).

Logarithm is the inverse: log_a y = x means a^x = y. Domain y > 0.
ln means log base e; log without base means base 10.
Laws: log(mn) = log m + log n; log(m/n) = log m - log n;
log(m^n) = n log m; change of base log_a b = ln b / ln a.
log_a a = 1; log_a 1 = 0. a^(log_a y) = y; log_a(a^x) = x.

Solving equations: make bases equal and equate exponents, or take logs of
both sides. Check answers are in the domain (inside a log must be positive).
Half-life problems: amount halves each period, so after k half-lives the
fraction left is (1/2)^k.

Common mistakes: log(m + n) is not log m + log n; (a + b)^n is not a^n + b^n;
forgetting domain checks.

## 16. Coordinate Geometry and Conic Sections (Grade 10 Unit 7; old Grade 11)

Distance between (x1,y1) and (x2,y2): sqrt((x2-x1)^2 + (y2-y1)^2).
Midpoint: ((x1+x2)/2, (y1+y2)/2). Slope m = (y2-y1)/(x2-x1).
Line: y = mx + c; point-slope y - y1 = m(x - x1); general ax + by + c = 0.
Parallel lines have equal slopes. Perpendicular slopes multiply to -1.
Distance from point (x0,y0) to line ax + by + c = 0 is
|a x0 + b y0 + c|/sqrt(a^2 + b^2). Angle between lines uses their slopes.

Circle: (x - h)^2 + (y - k)^2 = r^2 has centre (h,k), radius r. Complete
the square to read centre and radius from expanded form.
Parabola y = ax^2 + bx + c: axis x = -b/(2a). Standard y^2 = 4ax has focus
(a,0) and directrix x = -a.
Ellipse x^2/a^2 + y^2/b^2 = 1 (a > b): foci (+/-c, 0) with c^2 = a^2 - b^2,
eccentricity e = c/a < 1. Hyperbola x^2/a^2 - y^2/b^2 = 1: c^2 = a^2 + b^2,
e > 1, asymptotes y = +/- (b/a)x.
Conics come from cutting a cone; e = 0 circle, 0 < e < 1 ellipse,
e = 1 parabola, e > 1 hyperbola.

## 17. Complex Numbers, Logic and Proof (old curriculum; still seen in EUEE)

Complex number z = a + bi with i^2 = -1. Real part a, imaginary part b.
Conjugate of a + bi is a - bi. Modulus |z| = sqrt(a^2 + b^2).
Add/subtract part by part. Multiply using i^2 = -1:
(a+bi)(c+di) = (ac - bd) + (ad + bc)i. Divide by multiplying top and bottom
by the conjugate of the denominator. Powers of i cycle: i, -1, -i, 1, ...
Roots of quadratics with negative discriminant come in conjugate pairs.

Logic: a proposition is true or false. Negation "not p". Conjunction
"p and q" needs both true. Disjunction "p or q" needs at least one true.
Implication p -> q is false only when p is true and q is false.
Converse is q -> p; inverse is (not p) -> (not q); contrapositive is
(not q) -> (not p), and it is logically equal to p -> q.
Quantifiers: "for all" and "there exists". To disprove a "for all"
statement, one counterexample is enough.

Proof methods: direct proof, proof by contrapositive, proof by
contradiction (assume the opposite, reach an impossibility), and
mathematical induction: prove for n = 1, assume true for n = k, prove for
n = k + 1. Induction is used for sums, divisibility and inequalities.

## 18. Number System, Algebra and Geometry Foundations (Grades 9 and 10)

Sets: union A u B (in either), intersection A n B (in both), complement
(not in A), subset, empty set. n(A u B) = n(A) + n(B) - n(A n B).
Real numbers: natural, whole, integers, rational (p/q), irrational
(sqrt(2), pi). Surds: sqrt(ab) = sqrt(a)sqrt(b); rationalise denominators
by multiplying by the conjugate. Absolute value |x| is distance from 0;
|x| = a means x = a or x = -a (a >= 0). Inequalities: multiplying or
dividing by a negative number flips the sign.

Polynomials: degree is the highest power. Factor theorem: (x - a) is a
factor of P(x) exactly when P(a) = 0. Remainder theorem: remainder on
dividing by (x - a) is P(a). Synthetic division is fast division by (x - a).
Simultaneous equations: substitution, elimination, or matrices.
Ratio, proportion and percent: percent change = change/original x 100%.
Direct proportion y = kx; inverse proportion y = k/x.

Geometry and measurement: angles on a straight line add to 180 degrees;
triangle angles add to 180 degrees; exterior angle equals sum of the two
opposite interior angles. Pythagoras a^2 + b^2 = c^2. Similar triangles
have equal angles and proportional sides; areas scale by the square of the
side ratio, volumes by the cube. Circle: circumference 2 pi r, area pi r^2.
Volumes: prism = base area x height; cylinder pi r^2 h; cone 1/3 pi r^2 h;
sphere 4/3 pi r^3; pyramid 1/3 base area x height.
Work and rate: work = rate x time; combined rate is the sum of rates,
never the sum of times. Speed = distance/time; average speed is total
distance over total time, not the average of speeds.

## 19. Exam Method

- Read what is asked: maximum or minimum, population or sample, before or
  after tax, with or without replacement. These small words change formulas.
- Estimate first. If an option is far from your estimate, it is likely wrong.
- For calculus, name the rule you are using (power, product, chain) before
  writing. Most lost marks are a missing chain factor or a sign.
- For statistics, sort data before median and quartiles.
- For linear programming, list corner points and evaluate Z at each one.
- Check units: Birr, years versus months, degrees versus radians.
- If stuck, eliminate options that break a condition (domain, sign, size),
  then choose the best remaining one. Never leave a blank.

---


## Quick Revision Map (audit update)

Unit coverage in this file after audit (flashcards / MCQs). Use it to plan revision: weak units first, then mixed timed practice.

- Algebra: 35 flashcards, 60 MCQs
- Business Maths: 39 flashcards, 60 MCQs
- Calculus: 90 flashcards, 136 MCQs
- Complex Numbers: 4 flashcards, 8 MCQs
- Coordinate Geometry: 20 flashcards, 33 MCQs
- Exp and Log: 23 flashcards, 37 MCQs
- Functions: 34 flashcards, 50 MCQs
- Geometry: 6 flashcards, 7 MCQs
- Linear Programming: 20 flashcards, 33 MCQs
- Logic and Proof: 6 flashcards, 3 MCQs
- Matrices: 29 flashcards, 40 MCQs
- Probability: 35 flashcards, 56 MCQs
- Rational Functions: 9 flashcards, 8 MCQs
- Sequences: 45 flashcards, 70 MCQs
- Statistics: 50 flashcards, 78 MCQs
- Transformations: 8 flashcards, 8 MCQs
- Trigonometry: 27 flashcards, 34 MCQs
- Vectors: 20 flashcards, 29 MCQs

Audit notes: every flashcard and MCQ below is also in the app data with the same wording; reading passages are included inside each reading question so questions can be answered on their own. Check calculations in explanations when you mark your work; if an option looks like a rounded value, recompute before choosing.

## Part 2: Flashcards (500)

### Flashcard 1 [Sequences]

**Q:** What is the nth term of an arithmetic sequence with first term a1 and difference d?

**A:** an = a1 + (n-1)d

### Flashcard 2 [Sequences]

**Q:** What is the sum of the first n terms of an arithmetic sequence?

**A:** Sn = n/2 x (a1 + an)

### Flashcard 3 [Sequences]

**Q:** What is the nth term of a geometric sequence with first term a1 and ratio r?

**A:** an = a1 x r^(n-1)

### Flashcard 4 [Sequences]

**Q:** What is the sum of the first n terms of a geometric sequence (r not 1)?

**A:** Sn = a1(1 - r^n)/(1 - r)

### Flashcard 5 [Sequences]

**Q:** When does an infinite geometric series have a finite sum, and what is it?

**A:** When -1 < r < 1; S = a1/(1-r)

### Flashcard 6 [Sequences]

**Q:** What is 1 + 2 + ... + n?

**A:** n(n+1)/2

### Flashcard 7 [Sequences]

**Q:** What is 1^2 + 2^2 + ... + n^2?

**A:** n(n+1)(2n+1)/6

### Flashcard 8 [Sequences]

**Q:** What is one arithmetic mean between a and b?

**A:** (a+b)/2

### Flashcard 9 [Sequences]

**Q:** What is one geometric mean between positive a and b?

**A:** sqrt(ab)

### Flashcard 10 [Sequences]

**Q:** How do you find d when inserting k arithmetic means between a and b?

**A:** d = (b-a)/(k+1)

### Flashcard 11 [Calculus]

**Q:** What does a limit describe?

**A:** The value f(x) approaches as x approaches a, not necessarily f(a)

### Flashcard 12 [Calculus]

**Q:** What three conditions make f continuous at x = a?

**A:** f(a) exists, limit exists, and limit equals f(a)

### Flashcard 13 [Calculus]

**Q:** What is the limit of sin x / x as x approaches 0 (radians)?

**A:** 1

### Flashcard 14 [Calculus]

**Q:** What is the limit of (1 - cos x)/x^2 as x approaches 0?

**A:** 1/2

### Flashcard 15 [Calculus]

**Q:** For a ratio of polynomials of equal degree, what is the limit at infinity?

**A:** Ratio of the leading coefficients

### Flashcard 16 [Calculus]

**Q:** What is the derivative of x^n?

**A:** n x^(n-1)

### Flashcard 17 [Calculus]

**Q:** What is the derivative of e^x?

**A:** e^x

### Flashcard 18 [Calculus]

**Q:** What is the derivative of ln x?

**A:** 1/x

### Flashcard 19 [Calculus]

**Q:** What is the derivative of sin x and of cos x?

**A:** cos x and -sin x

### Flashcard 20 [Calculus]

**Q:** State the product rule for (uv)'.

**A:** u'v + uv'

### Flashcard 21 [Calculus]

**Q:** State the quotient rule for (u/v)'.

**A:** (u'v - uv')/v^2

### Flashcard 22 [Calculus]

**Q:** State the chain rule in words.

**A:** Derivative of outside (inside kept) times derivative of inside

### Flashcard 23 [Calculus]

**Q:** How do you find the tangent line at x = a?

**A:** Slope m = f'(a), point (a, f(a)), y - f(a) = m(x-a)

### Flashcard 24 [Calculus]

**Q:** If f'(x) > 0 on an interval, what is f doing?

**A:** Increasing

### Flashcard 25 [Calculus]

**Q:** At a stationary point, what does f''(x) > 0 tell you?

**A:** It is a local minimum

### Flashcard 26 [Calculus]

**Q:** At a stationary point, what does f''(x) < 0 tell you?

**A:** It is a local maximum

### Flashcard 27 [Calculus]

**Q:** What is an inflection point?

**A:** A point where concavity changes (f'' changes sign)

### Flashcard 28 [Calculus]

**Q:** What is the integral of x^n (n not -1)?

**A:** x^(n+1)/(n+1) + C

### Flashcard 29 [Calculus]

**Q:** What is the integral of 1/x?

**A:** ln|x| + C

### Flashcard 30 [Calculus]

**Q:** What is the integral of sin x and of cos x?

**A:** -cos x + C and sin x + C

### Flashcard 31 [Calculus]

**Q:** What does a definite integral from a to b give?

**A:** F(b) - F(a), the signed area under the curve

### Flashcard 32 [Calculus]

**Q:** How do you get total area when a curve dips below the x-axis?

**A:** Split at roots and add absolute values of the parts

### Flashcard 33 [Calculus]

**Q:** Velocity and acceleration from position s(t)?

**A:** v = s'(t) and a = v'(t) = s''(t)

### Flashcard 34 [Statistics]

**Q:** How is the mean of grouped data calculated?

**A:** Sum of (frequency x midpoint) divided by total frequency

### Flashcard 35 [Statistics]

**Q:** What are Q1, Q2 and Q3?

**A:** 25th, 50th (median) and 75th percentile points

### Flashcard 36 [Statistics]

**Q:** What is the interquartile range?

**A:** IQR = Q3 - Q1

### Flashcard 37 [Statistics]

**Q:** Define variance in words.

**A:** Average of squared distances from the mean

### Flashcard 38 [Statistics]

**Q:** Population variance divides by what, sample variance by what?

**A:** N for population, n-1 for sample

### Flashcard 39 [Statistics]

**Q:** What is the coefficient of variation and why use it?

**A:** CV = SD/mean x 100%; compares consistency across different means

### Flashcard 40 [Statistics]

**Q:** Mean greater than median usually means which skewness?

**A:** Positive (right) skewness

### Flashcard 41 [Statistics]

**Q:** Mean less than median usually means which skewness?

**A:** Negative (left) skewness

### Flashcard 42 [Statistics]

**Q:** What is stratified sampling?

**A:** Taking a fair proportional share from each subgroup

### Flashcard 43 [Statistics]

**Q:** What is systematic sampling?

**A:** Choosing every kth member of the population

### Flashcard 44 [Statistics]

**Q:** What is an ogive used for?

**A:** Reading median and quartiles from cumulative frequency

### Flashcard 45 [Statistics]

**Q:** Which is more affected by outliers, mean or median?

**A:** The mean

### Flashcard 46 [Linear Programming]

**Q:** Where does the optimum of a linear objective occur?

**A:** At a corner (vertex) of the feasible region

### Flashcard 47 [Linear Programming]

**Q:** What is the feasible region?

**A:** The overlap region satisfying all constraints

### Flashcard 48 [Linear Programming]

**Q:** How do you test which side of a boundary line to shade?

**A:** Substitute a test point such as (0,0) into the inequality

### Flashcard 49 [Linear Programming]

**Q:** What are the usual non-negativity constraints?

**A:** x >= 0 and y >= 0

### Flashcard 50 [Business Maths]

**Q:** State simple interest and amount formulas.

**A:** I = Prt and A = P(1+rt)

### Flashcard 51 [Business Maths]

**Q:** State compound amount with n compounds per year.

**A:** A = P(1 + r/n)^(nt)

### Flashcard 52 [Business Maths]

**Q:** What is break-even quantity with fixed cost F, price p, unit cost v?

**A:** F/(p - v)

### Flashcard 53 [Business Maths]

**Q:** Future value of an ordinary annuity?

**A:** FV = R[((1+i)^n - 1)/i]

### Flashcard 54 [Business Maths]

**Q:** How does an annuity due differ from ordinary annuity?

**A:** Payments at start; multiply future value by (1+i)

### Flashcard 55 [Business Maths]

**Q:** Present value of a future amount A after t years at rate r?

**A:** P = A/(1+r)^t

### Flashcard 56 [Business Maths]

**Q:** Profit percent is normally calculated on what?

**A:** Cost price, unless stated otherwise

### Flashcard 57 [Business Maths]

**Q:** Straight-line versus reducing-balance depreciation?

**A:** Same amount each year versus same percent each year

### Flashcard 58 [Functions]

**Q:** What makes a relation a function?

**A:** Each input has exactly one output

### Flashcard 59 [Functions]

**Q:** Domain and range mean what?

**A:** Allowed inputs and outputs actually reached

### Flashcard 60 [Functions]

**Q:** Even and odd function tests?

**A:** f(-x)=f(x) even; f(-x)=-f(x) odd

### Flashcard 61 [Functions]

**Q:** What does (f o g)(x) mean and which is done first?

**A:** f(g(x)); g is done first

### Flashcard 62 [Functions]

**Q:** How do you find an inverse function?

**A:** Swap x and y in y=f(x), then solve for y

### Flashcard 63 [Functions]

**Q:** Graph of f^-1 compared with f?

**A:** Reflection in the line y = x

### Flashcard 64 [Functions]

**Q:** Vertex x-coordinate of y = ax^2 + bx + c?

**A:** x = -b/(2a)

### Flashcard 65 [Functions]

**Q:** Discriminant cases for quadratic roots?

**A:** D>0 two real, D=0 repeated, D<0 no real roots

### Flashcard 66 [Functions]

**Q:** Sum and product of roots of ax^2+bx+c=0?

**A:** Sum = -b/a, product = c/a

### Flashcard 67 [Functions]

**Q:** Effect of y = f(x-h) and y = f(x)+k?

**A:** Shift right by h and up by k

### Flashcard 68 [Rational Functions]

**Q:** What x-values are excluded from the domain of P(x)/Q(x)?

**A:** Values making Q(x) = 0

### Flashcard 69 [Rational Functions]

**Q:** Horizontal asymptote when degrees are equal?

**A:** y = leading coefficient ratio

### Flashcard 70 [Rational Functions]

**Q:** Horizontal asymptote when denominator degree is bigger?

**A:** y = 0

### Flashcard 71 [Rational Functions]

**Q:** When is there an oblique asymptote?

**A:** Numerator degree is exactly one more than denominator

### Flashcard 72 [Rational Functions]

**Q:** What must you check after solving a rational equation?

**A:** Reject answers making any original denominator zero

### Flashcard 73 [Matrices]

**Q:** When can matrices A and B be multiplied as AB?

**A:** When columns of A equal rows of B

### Flashcard 74 [Matrices]

**Q:** Is AB always equal to BA?

**A:** No, matrix multiplication is not commutative

### Flashcard 75 [Matrices]

**Q:** Determinant of [[a,b],[c,d]]?

**A:** ad - bc

### Flashcard 76 [Matrices]

**Q:** When is a square matrix singular?

**A:** When its determinant is 0; it has no inverse

### Flashcard 77 [Matrices]

**Q:** Inverse of [[a,b],[c,d]]?

**A:** 1/(ad-bc) x [[d,-b],[-c,a]]

### Flashcard 78 [Matrices]

**Q:** What is (AB)^-1?

**A:** B^-1 A^-1 (order reverses)

### Flashcard 79 [Matrices]

**Q:** det(AB) equals what?

**A:** det(A) x det(B)

### Flashcard 80 [Matrices]

**Q:** Effect of swapping two rows on a determinant?

**A:** It changes the sign

### Flashcard 81 [Matrices]

**Q:** Cramer's rule idea?

**A:** Replace one column with constants, divide determinants

### Flashcard 82 [Vectors]

**Q:** Magnitude of vector (x,y)?

**A:** sqrt(x^2 + y^2)

### Flashcard 83 [Vectors]

**Q:** Dot product in components and in angle form?

**A:** a1b1+a2b2 and |a||b|cos(theta)

### Flashcard 84 [Vectors]

**Q:** What does a . b = 0 mean for non-zero vectors?

**A:** They are perpendicular

### Flashcard 85 [Vectors]

**Q:** How do you get a unit vector in direction v?

**A:** Divide v by |v|

### Flashcard 86 [Vectors]

**Q:** Vector AB in terms of position vectors?

**A:** B - A

### Flashcard 87 [Vectors]

**Q:** When are two vectors parallel?

**A:** One is a scalar multiple of the other

### Flashcard 88 [Transformations]

**Q:** Reflection in y = x sends (x,y) to what?

**A:** (y, x)

### Flashcard 89 [Transformations]

**Q:** Rotation 90 degrees anticlockwise about origin sends (x,y) to?

**A:** (-y, x)

### Flashcard 90 [Transformations]

**Q:** Dilation scale factor k does what to areas?

**A:** Multiplies areas by k^2

### Flashcard 91 [Transformations]

**Q:** Which transformations keep lengths and angles?

**A:** Translation, reflection and rotation (rigid)

### Flashcard 92 [Probability]

**Q:** P(A or B) formula?

**A:** P(A)+P(B)-P(A and B)

### Flashcard 93 [Probability]

**Q:** Conditional probability P(A|B)?

**A:** P(A and B)/P(B)

### Flashcard 94 [Probability]

**Q:** Independent events satisfy what?

**A:** P(A and B) = P(A) x P(B)

### Flashcard 95 [Probability]

**Q:** Mutually exclusive events satisfy what?

**A:** They cannot both happen; P(A and B)=0

### Flashcard 96 [Probability]

**Q:** nPr and nCr formulas?

**A:** n!/(n-r)! and n!/(r!(n-r)!)

### Flashcard 97 [Probability]

**Q:** General term of (a+b)^n with b^r?

**A:** nCr a^(n-r) b^r

### Flashcard 98 [Trigonometry]

**Q:** sin^2 x + cos^2 x = ?

**A:** 1

### Flashcard 99 [Trigonometry]

**Q:** sin(2x) and cos(2x) in basic form?

**A:** 2 sin x cos x and cos^2 x - sin^2 x

### Flashcard 100 [Trigonometry]

**Q:** Sine rule?

**A:** a/sin A = b/sin B = c/sin C

### Flashcard 101 [Trigonometry]

**Q:** Cosine rule for side c?

**A:** c^2 = a^2 + b^2 - 2ab cos C

### Flashcard 102 [Trigonometry]

**Q:** Area of triangle from two sides and included angle?

**A:** 1/2 ab sin C

### Flashcard 103 [Trigonometry]

**Q:** Arc length and sector area (radians)?

**A:** s = r theta and area = 1/2 r^2 theta

### Flashcard 104 [Trigonometry]

**Q:** Quadrant sign rule ASTC means what?

**A:** All, Sin, Tan, Cos positive in Q1, Q2, Q3, Q4

### Flashcard 105 [Exp and Log]

**Q:** log_a y = x means what?

**A:** a^x = y

### Flashcard 106 [Exp and Log]

**Q:** Log laws for product, quotient, power?

**A:** log(mn)=log m+log n; log(m/n)=log m-log n; log(m^n)=n log m

### Flashcard 107 [Exp and Log]

**Q:** Change of base formula?

**A:** log_a b = ln b / ln a

### Flashcard 108 [Exp and Log]

**Q:** Domain of log functions?

**A:** Argument must be positive

### Flashcard 109 [Exp and Log]

**Q:** After k half-lives, what fraction remains?

**A:** (1/2)^k

### Flashcard 110 [Coordinate Geometry]

**Q:** Slope formula and perpendicular condition?

**A:** m=(y2-y1)/(x2-x1); perpendicular slopes multiply to -1

### Flashcard 111 [Coordinate Geometry]

**Q:** Centre and radius of (x-h)^2+(y-k)^2=r^2?

**A:** Centre (h,k), radius r

### Flashcard 112 [Coordinate Geometry]

**Q:** Ellipse x^2/a^2+y^2/b^2=1 (a>b): c and e?

**A:** c^2=a^2-b^2 and e=c/a<1

### Flashcard 113 [Coordinate Geometry]

**Q:** Hyperbola x^2/a^2-y^2/b^2=1: c and asymptotes?

**A:** c^2=a^2+b^2; y = +/- (b/a)x

### Flashcard 114 [Complex Numbers]

**Q:** i^2, conjugate and modulus of a+bi?

**A:** -1; a-bi; sqrt(a^2+b^2)

### Flashcard 115 [Complex Numbers]

**Q:** Powers of i cycle?

**A:** i, -1, -i, 1, then repeat

### Flashcard 116 [Logic and Proof]

**Q:** Contrapositive of p -> q, and its truth?

**A:** (not q) -> (not p); logically equal to p -> q

### Flashcard 117 [Logic and Proof]

**Q:** When is p -> q false?

**A:** Only when p is true and q is false

### Flashcard 118 [Logic and Proof]

**Q:** Three steps of mathematical induction?

**A:** Base case, assume n=k, prove n=k+1

### Flashcard 119 [Algebra]

**Q:** Factor theorem statement?

**A:** (x-a) is a factor of P(x) exactly when P(a)=0

### Flashcard 120 [Algebra]

**Q:** Remainder on dividing P(x) by (x-a)?

**A:** P(a)

### Flashcard 121 [Algebra]

**Q:** What happens to an inequality when dividing by a negative?

**A:** The inequality sign flips

### Flashcard 122 [Algebra]

**Q:** n(A union B) formula?

**A:** n(A)+n(B)-n(A intersection B)

### Flashcard 123 [Geometry]

**Q:** Similar figures: side ratio k gives area and volume ratios?

**A:** k^2 for area and k^3 for volume

### Flashcard 124 [Geometry]

**Q:** Volumes of cone and sphere?

**A:** 1/3 pi r^2 h and 4/3 pi r^3

### Flashcard 125 [Matrices]

**Q:** For A = [[3, 6], [5, 8]], what is the top-left entry of A^-1?

**A:** -4/3. det(A) = -6; top-left entry of inverse is d/det = 8/-6 = -4/3.

### Flashcard 126 [Coordinate Geometry]

**Q:** What is the eccentricity of the ellipse x^2/169 + y^2/144 = 1?

**A:** 5/13. c = 5 and a = 13, so e = c/a = 5/13.

### Flashcard 127 [Probability]

**Q:** A bag has 2 red balls and 5 blue balls. One ball is drawn at random. What is the probability it is red?

**A:** 2/7. P(red) = 2/7 = 2/7.

### Flashcard 128 [Exp and Log]

**Q:** What is log base 2 of 16?

**A:** 4. 2^4 = 16, so log base 2 of 16 is 4.

### Flashcard 129 [Complex Numbers]

**Q:** What is the modulus of the complex number 6 + 8i?

**A:** 10. |z| = sqrt(6^2+8^2) = 10.

### Flashcard 130 [Sequences]

**Q:** Evaluate the sum of (2k + 5) for k = 1 to 20.

**A:** 520. 2 x 20(21)/2 + 5 x 20 = 520.

### Flashcard 131 [Calculus]

**Q:** Find the limit as x approaches 4 of (3x^2 + 5x + 9).

**A:** 77. Substitute x = 4: 3(4)^2 + 5(4) + 9 = 77.

### Flashcard 132 [Algebra]

**Q:** In a class, 42 students study Biology, 49 study Chemistry and 7 study both. How many study at least one of the two subjects?

**A:** 84. n(A union B) = 42+49-7 = 84.

### Flashcard 133 [Functions]

**Q:** For the equation x^2 - 4x + 3 = 0, what is the larger root?

**A:** 3. Factor as (x - 3)(x - 1)=0; roots are 3 and 1, so larger root is 3.

### Flashcard 134 [Sequences]

**Q:** Find the sum of the first 10 terms of the arithmetic sequence with first term 14 and common difference 5.

**A:** 365. an = 59, so Sn = 10/2 x (14+59) = 365.

### Flashcard 135 [Statistics]

**Q:** What is the mode of the data 17, 21, 29, 24, 41?

**A:** 21. 21 occurs twice, more often than any other value.

### Flashcard 136 [Matrices]

**Q:** In a matrix product AB, one row of A is (7, 8, 9) and the matching column of B is (4, -1, -2). What is the corresponding entry of AB?

**A:** 2. Dot the row with the column: 7(4)+8(-1)+9(-2) = 2.

### Flashcard 137 [Algebra]

**Q:** Simplify sqrt(54) in the form m sqrt(6). What is m?

**A:** 3. sqrt(54) = sqrt(9 x 6) = 3 sqrt(6), so m = 3.

### Flashcard 138 [Matrices]

**Q:** What is the area of the triangle with vertices (-2,5), (11,5) and (-2,14)?

**A:** 117/2. Base 13 and height 9 (or determinant formula): area = 1/2 x 13 x 9 = 117/2.

### Flashcard 139 [Statistics]

**Q:** A distribution has mean 11, median 25 and standard deviation 10. What is Pearson's coefficient of skewness 3(mean-median)/SD?

**A:** -21/5. 3(11-25)/10 = -21/5.

### Flashcard 140 [Calculus]

**Q:** For f(x) = 2x^3 - 12x^2 , one stationary point has x-coordinate 0. What is the x-coordinate of the other stationary point?

**A:** 4. f'(x) = 6(x)(x - 4), so stationary x values are 0 and 4.

### Flashcard 141 [Business Maths]

**Q:** A trader buys goods for Birr 400 and sells them at a 25% profit on cost. What is the selling price (in Birr)?

**A:** 500. 400 x (1+25/100) = 500 Birr.

### Flashcard 142 [Trigonometry]

**Q:** A circle has radius 10 cm. Using pi = 3.14, what is the arc length for a central angle of 60 degrees (in cm)?

**A:** 10.47. Arc = 60/360 x 2 x 3.14 x 10 = 10.47 cm.

### Flashcard 143 [Statistics]

**Q:** A student asks: a data set has mean 40 and standard deviation 4. What is its coefficient of variation?

**A:** 10%. CV = SD/mean x 100% = 4/40 x 100% = 10%.

### Flashcard 144 [Calculus]

**Q:** For homework practice, find the area under the line y = 4x above the x-axis from x = 0 to x = 3.

**A:** 18. Integral of 4x from 0 to 3 is 4x^2/2 evaluated = 18 square units.

### Flashcard 145 [Functions]

**Q:** If f(x) = 5x + 5 and g(x) = 2x , what is (f o g)(-2)?

**A:** -15. g(-2) = -4, then f(-4) = -15.

### Flashcard 146 [Calculus]

**Q:** Differentiate y = 9 cos(9x).

**A:** -81 sin(9x). Apply the standard derivative and chain rule to get -81 sin(9x).

### Flashcard 147 [Exp and Log]

**Q:** Solve 2^(4x) = 4096.

**A:** 3. Write RHS as 2^12; equate exponents 4x = 12, so x = 3.

### Flashcard 148 [Algebra]

**Q:** A bus travels 77 km in 2 hours, then 48 km in 4 hours. What is its average speed for the whole journey (in km/h)?

**A:** 125/6. Average speed = total distance/total time = 125/6 = 125/6 km/h.

### Flashcard 149 [Sequences]

**Q:** What is the arithmetic mean between 39 and 128?

**A:** 167/2. (39+128)/2 = 167/2.

### Flashcard 150 [Geometry]

**Q:** Two similar triangles have side ratio 1:3. The smaller has area 11 cm^2. What is the area of the larger (in cm^2)?

**A:** 99. Areas scale by k^2 = 9, so area = 11 x 9 = 99 cm^2.

### Flashcard 151 [Calculus]

**Q:** If f(x) = 3x^3 - 3x^2, find f''(1).

**A:** 12. f''(x) = 18x - 6, so f''(1) = 12.

### Flashcard 152 [Business Maths]

**Q:** A machine costs Birr 80000. A buyer pays 20% down payment, then 24 monthly payments of Birr 2000. What is the total amount paid (in Birr)?

**A:** 64000. Down payment 16000 + 24 x 2000 = 64000 Birr.

### Flashcard 153 [Calculus]

**Q:** The function f(x) = 8x + 7 for x not equal to 6, and f(6) = k, is continuous at x = 6. What is k?

**A:** 55. Continuity needs k = limit = 8(6) + 7 = 55.

### Flashcard 154 [Probability]

**Q:** P(A) = 9/20, P(B) = 9/20 and P(A and B) = 1/20. What is P(A or B)?

**A:** 17/20. P(A or B) = 9/20+9/20-1/20 = 17/20.

### Flashcard 155 [Algebra]

**Q:** Solve the inequality -3x + 20 > 14.

**A:** x < 2. Isolate x; dividing by a negative flips the sign: x < 2.

### Flashcard 156 [Calculus]

**Q:** A particle moves so its position is s(t) = 6t^2 + 7t metres. What is its velocity at t = 5 seconds (in m/s)?

**A:** 67. v(t) = s'(t) = 12t + 7; v(5) = 67 m/s.

### Flashcard 157 [Vectors]

**Q:** Vectors (4, 6) and (6, k) are perpendicular. What is k?

**A:** -4. Dot product zero: 4(6) + 6k = 0, so k = -4.

### Flashcard 158 [Algebra]

**Q:** Solve |x - 2| = 14.

**A:** x = 16 or x = -12. x - 2 = 14 or x - 2 = -14, so x = 16 or x = -12.

### Flashcard 159 [Algebra]

**Q:** A student asks: worker A alone finishes a job in 4 hours and worker B alone in 4 hours. Working together, how many hours do they take?

**A:** 2. Combined rate = 1/4+1/4; time = 1/(that rate) = 2 hours.

### Flashcard 160 [Business Maths]

**Q:** A price changes from Birr 200 to Birr 220. What is the percentage increase?

**A:** 10%. Change 20 on original 200: 20/200 x 100% = 10%.

### Flashcard 161 [Trigonometry]

**Q:** In a triangle, sides a = 8 and b = 9 include a 90 degree angle. What is c^2, where c is the opposite side?

**A:** 145. Cosine rule: c^2 = 8^2+9^2-2(8)(9)cos90 = 145.

### Flashcard 162 [Business Maths]

**Q:** In an exam-style question, a machine worth Birr 10000 depreciates by 20% of its value each year. What is its value after 2 years (in Birr)?

**A:** 6400. 10000 x (1-20/100)^2 = 6400 Birr.

### Flashcard 163 [Functions]

**Q:** What is the discriminant of 2x^2 + 2x + 1 = 0?

**A:** -4. D = b^2-4ac = 2^2-4(2)(1) = -4.

### Flashcard 164 [Rational Functions]

**Q:** What is the domain of f(x) = 1/[(x - 2)(x + 5)]?

**A:** All real x except 2 and -5. Denominator is zero at x = 2 and x = -5, so exclude both.

### Flashcard 165 [Linear Programming]

**Q:** The feasible region has corner points (0,0), (8,0), (3,4), (0,3). What is the maximum value of Z = 7x + 7y?

**A:** 56. Z at corners is 0, 56, 49, 21; maximum is 56.

### Flashcard 166 [Statistics]

**Q:** What is the population standard deviation of the two values 32 and 36?

**A:** 2. Mean is 34, deviations are +/-2, so SD = 2.

### Flashcard 167 [Probability]

**Q:** For revision practice, what is the coefficient of x^2 in the expansion of (1 + 2x)^9?

**A:** 144. Coefficient = 9C2 x 2^2 = 36 x 4 = 144.

### Flashcard 168 [Linear Programming]

**Q:** A workshop makes at most 15 items per day in total. Item A gives Birr 700 profit each and item B gives Birr 500 profit each, with no other limits except non-negative production. What is the maximum daily profit (in Birr)?

**A:** 10500. Make only the higher-profit item: 15 x 700 = 10500 Birr.

### Flashcard 169 [Business Maths]

**Q:** A saver deposits Birr 1000 at the start of each year for 3 years into an account paying 10% compounded annually. How much is in the account at the end of year 3 (in Birr, nearest Birr)?

**A:** 3641. Annuity due future value formula gives about 3641 Birr.

### Flashcard 170 [Exp and Log]

**Q:** A sample starts with 1000 units and halves every hour. How many units remain after 4 hours?

**A:** 62. After 4 halvings: 1000/2^4 = 62.

### Flashcard 171 [Statistics]

**Q:** Grouped data has midpoint 10 frequency 3; midpoint 20 frequency 2; midpoint 30 frequency 6; midpoint 40 frequency 5. What is the estimated mean?

**A:** 225/8. Mean = sum(fx)/sum(f) = 450/16 = 225/8.

### Flashcard 172 [Calculus]

**Q:** Find the limit as x approaches infinity of (9x^2 - 5x)/(2x^2 + 7x).

**A:** 9/2. Equal degrees: limit is leading ratio 9/2 = 9/2.

### Flashcard 173 [Functions]

**Q:** If f(x) = 3x^2 + x + 6, what is f(-4)?

**A:** 50. f(-4) = 3(-4)^2 + (-4) + 6 = 50.

### Flashcard 174 [Business Maths]

**Q:** A business has fixed costs of Birr 20000. Each unit sells for Birr 500 and costs Birr 300 to make. How many units must be sold to break even?

**A:** 100. Break-even = 20000/(500-300) = 100 units.

### Flashcard 175 [Sequences]

**Q:** A student saves Birr 369 in month 1 and increases the saving by Birr 100 each month. How much does the student save in month 15 (in Birr)?

**A:** 1769. Arithmetic: 369+14 x 100 = 1769 Birr.

### Flashcard 176 [Statistics]

**Q:** What is the median of the data 20, 15, 38, 2, 35, 30, 41?

**A:** 30. Sorted data middle (4th) value is 30.

### Flashcard 177 [Vectors]

**Q:** What is the sum of vectors (10, -7) and (-8, 1)?

**A:** (2, -6). Add components: (10- 8, -7+1) = (2, -6).

### Flashcard 178 [Calculus]

**Q:** Find the limit as x approaches 0 of sin(7x)/(4x) (x in radians).

**A:** 7/4. Use sin(kx)/x -> k, so the limit is 7/4 = 7/4.

### Flashcard 179 [Functions]

**Q:** What is the range of f(x) = 2(x + 6)^2 + 3?

**A:** y >= 3. Minimum value is 3 at x = -6 and parabola opens upward, so y >= 3.

### Flashcard 180 [Sequences]

**Q:** A sequence is defined by a1 = 6 and an = 2a(n-1) + 7. What is a5?

**A:** 201. Terms: 6, 19, 45, 97, 201, so a5 = 201.

### Flashcard 181 [Calculus]

**Q:** If f(x) = 3x^4 - 8x^2 + 14x, what is f'(x)?

**A:** 12x^3 - 16x. Power rule term by term gives 12x^3 - 16x.

### Flashcard 182 [Trigonometry]

**Q:** Angle x is acute and sin x = 9/15 and cos x = 12/15. What is tan x?

**A:** 3/4. tan x = sin x / cos x = (9/15)/(12/15) = 3/4.

### Flashcard 183 [Calculus]

**Q:** A rectangle has perimeter 116 cm. What is its maximum possible area (in cm^2)?

**A:** 841. Maximum when it is a square of side 29 cm, area 29^2 = 841 cm^2.

### Flashcard 184 [Calculus]

**Q:** Evaluate the definite integral of 6x^2 from x = 0 to x = 3.

**A:** 54. Antiderivative is 6x^3/3; evaluating 0 to 3 gives 54.

### Flashcard 185 [Transformations]

**Q:** The point (-5, 12) is reflected in the x-axis. What is its image?

**A:** (-5, -12). x stays, y changes sign: (-5, -12).

### Flashcard 186 [Business Maths]

**Q:** An item marked Birr 2000 is sold at a 10% discount. What is the selling price (in Birr)?

**A:** 1800. 2000 x (1-10/100) = 1800 Birr.

### Flashcard 187 [Probability]

**Q:** A bag has 7 red and 5 blue balls. Two balls are drawn without replacement. What is the probability both are red?

**A:** 7/22. P = 7/12 x 6/11 = 7/22.

### Flashcard 188 [Statistics]

**Q:** For the ordered data 2, 3, 14, 19, 24, 42, 63, 65, 66, using medians of the lower and upper halves as quartiles, what is the interquartile range?

**A:** 111/2. Q1 = 17/2 and Q3 = 64, so IQR = 111/2.

### Flashcard 189 [Sequences]

**Q:** Find the sum to infinity of the geometric series with first term 12 and common ratio 1/3.

**A:** 18. S = a1/(1-r) = 12/(1-(1/3)) = 18.

### Flashcard 190 [Coordinate Geometry]

**Q:** What is the centre of the circle (x - 1)^2 + (y - 7)^2 = 100?

**A:** (1, 7). Compare with (x-h)^2+(y-k)^2=r^2: centre is (1, 7).

### Flashcard 191 [Matrices]

**Q:** Solve the system 1x + 5y = -6 and 5x - 3y = 54. What is y?

**A:** -3. Solving simultaneously gives x = 9, y = -3, so y = -3.

### Flashcard 192 [Sequences]

**Q:** Find the sum of the first 8 terms of the geometric sequence with first term 9 and common ratio 3.

**A:** 29520. Sn = a1(r^n-1)/(r-1) = 9(3^8-1)/2 = 29520.

### Flashcard 193 [Coordinate Geometry]

**Q:** What is the slope of the line through (-2, -1) and (-4, -6)?

**A:** 5/2. Slope = (-6--1)/(-4--2) = -5/-2 = 5/2.

### Flashcard 194 [Algebra]

**Q:** Simplify 2^6 / 2^1.

**A:** 32. Subtract exponents: 2^(6-1) = 2^5 = 32.

### Flashcard 195 [Probability]

**Q:** In how many ways can 3 distinct prizes be awarded to 5 students if no student gets more than one prize?

**A:** 60. Order matters: 5P3 = 60.

### Flashcard 196 [Calculus]

**Q:** If f(x) = 8x(x^3 + 5), what is f'(x)?

**A:** 32x^3 + 40. Expand to 8x^4 + 40x, then differentiate: 32x^3 + 40.

### Flashcard 197 [Business Maths]

**Q:** Birr 5000 is invested at 10% per year compounded annually. What is the amount after 2 years (in Birr)?

**A:** 6050. A = 5000(1+10/100)^2 = 6050 Birr.

### Flashcard 198 [Algebra]

**Q:** What is the remainder when P(x) = 2x^3 + 4x - 1 is divided by (x - 6)?

**A:** 455. Remainder theorem: remainder is P(6) = 455.

### Flashcard 199 [Calculus]

**Q:** Find the slope of the tangent to y = 4x^3 + 8x at x = -2.

**A:** 56. y' = 12x^2 + 8; at x=-2, slope = 56.

### Flashcard 200 [Probability]

**Q:** Two fair dice are thrown. What is the probability that the sum is 7?

**A:** 1/6. There are 6 favourable pairs out of 36, so P = 6/36 = 1/6.

### Flashcard 201 [Trigonometry]

**Q:** What is the period, in degrees, of y = 9 sin(4x)?

**A:** 90. Period = 360/4 = 90 degrees.

### Flashcard 202 [Vectors]

**Q:** What is the dot product of vectors (9, -2) and (7, -4)?

**A:** 71. 9(7) + -2(-4) = 71.

### Flashcard 203 [Probability]

**Q:** Events A and B are independent with P(A) = 1/10 and P(B) = 3/4. What is P(A and B)?

**A:** 3/40. Independent: P(A and B) = 1/10 x 3/4 = 3/40.

### Flashcard 204 [Exp and Log]

**Q:** log(14) + log(15) equals log of what number?

**A:** 210. log m + log n = log(mn), so log(14)+log(15) = log(210).

### Flashcard 205 [Linear Programming]

**Q:** The feasible region has corner points (2,8), (8,3), (12,5). What is the minimum value of Z = 8x + 7y?

**A:** 72. Z at corners is 72, 85, 131; minimum is 72.

### Flashcard 206 [Linear Programming]

**Q:** For the constraint 4x + 3y <= 58 with x = 4, what is the largest allowed value of y?

**A:** 14. 3y <= 58-4(4) = 42, so y <= 14.

### Flashcard 207 [Statistics]

**Q:** What is the population variance of the data 11, 17, 23?

**A:** 24. Mean is 17; variance = (6^2+0+6^2)/3 = 24.

### Flashcard 208 [Calculus]

**Q:** Find the limit as x approaches -3 of (x^2 + 2x - 3)/(x + 3).

**A:** -4. Factor numerator as (x + 3)(x - 1), cancel, substitute x=-3: -4.

### Flashcard 209 [Statistics]

**Q:** What is the mean of the numbers 26, 14, 30, 22, 9?

**A:** 101/5. Sum is 101; mean = 101/5 = 101/5.

### Flashcard 210 [Coordinate Geometry]

**Q:** What is the distance between (6, -6) and (9, -2)?

**A:** 5. sqrt(3^2+4^2) = 5.

### Flashcard 211 [Matrices]

**Q:** What is the determinant of the matrix [[-8, 7], [8, -2]]?

**A:** -40. det = (-8)(-2) - (7)(8) = -40.

### Flashcard 212 [Sequences]

**Q:** An arithmetic sequence has first term 26 and common difference -5. What is term 16?

**A:** -49. an = a1+(n-1)d = 26+15(-5) = -49.

### Flashcard 213 [Calculus]

**Q:** Find the indefinite integral of (2x + 4) dx.

**A:** 1x^2 + 4x + C. Integrate term by term: 1x^2 + 4x + C.

### Flashcard 214 [Logic and Proof]

**Q:** What is the contrapositive of: If it rains, then the ground is wet?

**A:** If the ground is wet is false then it rains is false. Contrapositive negates and swaps: (not q) -> (not p), logically equal to the original.

### Flashcard 215 [Probability]

**Q:** A student asks: a committee of 2 students is chosen from 9 students. How many different committees are possible?

**A:** 36. Order does not matter: 9C2 = 36.

### Flashcard 216 [Business Maths]

**Q:** What is the simple interest on Birr 5000 at 15% per year for 4 years (in Birr)?

**A:** 3000. I = Prt = 5000 x 15/100 x 4 = 3000 Birr.

### Flashcard 217 [Sequences]

**Q:** A geometric sequence has first term 3 and common ratio 2. What is term 5?

**A:** 48. an = a1 r^(n-1) = 3 x 2^4 = 48.

### Flashcard 218 [Statistics]

**Q:** A school of 600 students has 3 equal grade groups. In a stratified sample of 45 students, how many are taken from each grade group?

**A:** 15. Equal strata share equally: 45/3 = 15 per group.

### Flashcard 219 [Trigonometry]

**Q:** What is the exact value of sin(780 degrees)?

**A:** sqrt(3)/2. 780 degrees is the same direction as 60 degrees; sin(60 degrees) = sqrt(3)/2.

### Flashcard 220 [Vectors]

**Q:** Try this practice item: what is the magnitude of the vector (9, 12)?

**A:** 15. sqrt(9^2+12^2) = sqrt(225) = 15.

### Flashcard 221 [Exp and Log]

**Q:** Solve log base 2 of (x - 8) = 3.

**A:** 16. x - 8 = 2^3 = 8, so x = 16.

### Flashcard 222 [Functions]

**Q:** If f(x) = 2x + 1, what is f^-1(19)?

**A:** 9. Solve 2x + 1 = 19, giving x = 9.

### Flashcard 223 [Calculus]

**Q:** Differentiate y = (7x + 5)^4 with respect to x.

**A:** 28(7x + 5)^3. Chain rule: 4(7x + 5)^3 x 7 = 28(7x + 5)^3.

### Flashcard 224 [Sequences]

**Q:** Evaluate the sum of (9k + 2) for k = 1 to 20.

**A:** 1930. 9 x 20(21)/2 + 2 x 20 = 1930.

### Flashcard 225 [Calculus]

**Q:** Find the limit as x approaches 1 of (x^2 + 2x - 3)/(x - 1).

**A:** 4. Factor numerator as (x - 1)(x + 3), cancel, substitute x=1: 4.

### Flashcard 226 [Calculus]

**Q:** Find the limit as x approaches 0 of sin(2x)/(12x) (x in radians).

**A:** 1/6. Use sin(kx)/x -> k, so the limit is 2/12 = 1/6.

### Flashcard 227 [Functions]

**Q:** For the equation x^2 + 3x - 4 = 0, what is the product of the roots?

**A:** -4. Factor as (x + 4)(x - 1)=0; roots are -4 and 1, so product of the roots is -4.

### Flashcard 228 [Calculus]

**Q:** Differentiate y = (6x + 6)^4 with respect to x.

**A:** 24(6x + 6)^3. Chain rule: 4(6x + 6)^3 x 6 = 24(6x + 6)^3.

### Flashcard 229 [Statistics]

**Q:** A distribution has mean 15, median 45 and standard deviation 10. What is Pearson's coefficient of skewness 3(mean-median)/SD?

**A:** -9. 3(15-45)/10 = -9.

### Flashcard 230 [Calculus]

**Q:** For f(x) = 4x^3 - 12x^2 , one stationary point has x-coordinate 0. What is the x-coordinate of the other stationary point?

**A:** 2. f'(x) = 12(x)(x - 2), so stationary x values are 0 and 2.

### Flashcard 231 [Linear Programming]

**Q:** A workshop makes at most 15 items per day in total. Item A gives Birr 900 profit each and item B gives Birr 200 profit each, with no other limits except non-negative production. What is the maximum daily profit (in Birr)?

**A:** 13500. Make only the higher-profit item: 15 x 900 = 13500 Birr.

### Flashcard 232 [Calculus]

**Q:** A particle moves so its position is s(t) = 5t^2 + 3t metres. What is its velocity at t = 3 seconds (in m/s)?

**A:** 33. v(t) = s'(t) = 10t + 3; v(3) = 33 m/s.

### Flashcard 233 [Vectors]

**Q:** What is the sum of vectors (-6, 7) and (2, 12)?

**A:** (-4, 19). Add components: (-6+2, 7+12) = (-4, 19).

### Flashcard 234 [Statistics]

**Q:** What is the mean of the numbers 16, 27, 13, 25, 8?

**A:** 89/5. Sum is 89; mean = 89/5 = 89/5.

### Flashcard 235 [Business Maths]

**Q:** A machine costs Birr 120000. A buyer pays 20% down payment, then 12 monthly payments of Birr 4000. What is the total amount paid (in Birr)?

**A:** 72000. Down payment 24000 + 12 x 4000 = 72000 Birr.

### Flashcard 236 [Business Maths]

**Q:** A saver deposits Birr 3000 at the start of each year for 3 years into an account paying 10% compounded annually. How much is in the account at the end of year 3 (in Birr, nearest Birr)?

**A:** 10923. Annuity due future value formula gives about 10923 Birr.

### Flashcard 237 [Sequences]

**Q:** Find the sum to infinity of the geometric series with first term 18 and common ratio 3/4.

**A:** 72. S = a1/(1-r) = 18/(1-(3/4)) = 72.

### Flashcard 238 [Sequences]

**Q:** Find the sum of the first 12 terms of the arithmetic sequence with first term 16 and common difference 6.

**A:** 588. an = 82, so Sn = 12/2 x (16+82) = 588.

### Flashcard 239 [Sequences]

**Q:** An arithmetic sequence has first term 13 and common difference 6. What is term 28?

**A:** 175. an = a1+(n-1)d = 13+27(6) = 175.

### Flashcard 240 [Matrices]

**Q:** For A = [[6, -1], [-4, 2]], what is the top-left entry of A^-1?

**A:** 1/4. det(A) = 8; top-left entry of inverse is d/det = 2/8 = 1/4.

### Flashcard 241 [Linear Programming]

**Q:** The feasible region has corner points (0,0), (9,0), (4,4), (0,6). What is the maximum value of Z = 6x + 3y?

**A:** 54. Z at corners is 0, 54, 36, 18; maximum is 54.

### Flashcard 242 [Business Maths]

**Q:** What is the simple interest on Birr 2000 at 5% per year for 5 years (in Birr)?

**A:** 500. I = Prt = 2000 x 5/100 x 5 = 500 Birr.

### Flashcard 243 [Calculus]

**Q:** Evaluate the definite integral of 4x^1 from x = 0 to x = 3.

**A:** 18. Antiderivative is 4x^2/2; evaluating 0 to 3 gives 18.

### Flashcard 244 [Exp and Log]

**Q:** Solve log base 2 of (x - 4) = 3.

**A:** 12. x - 4 = 2^3 = 8, so x = 12.

### Flashcard 245 [Algebra]

**Q:** Simplify sqrt(18) in the form m sqrt(2). What is m?

**A:** 3. sqrt(18) = sqrt(9 x 2) = 3 sqrt(2), so m = 3.

### Flashcard 246 [Algebra]

**Q:** In a class test, worker A alone finishes a job in 3 hours and worker B alone in 6 hours. Working together, how many hours do they take?

**A:** 2. Combined rate = 1/3+1/6; time = 1/(that rate) = 2 hours.

### Flashcard 247 [Statistics]

**Q:** For the ordered data 10, 14, 29, 35, 37, 39, 39, 39, 72, using medians of the lower and upper halves as quartiles, what is the interquartile range?

**A:** 35/2. Q1 = 43/2 and Q3 = 39, so IQR = 35/2.

### Flashcard 248 [Trigonometry]

**Q:** In a triangle, sides a = 18 and b = 6 include a 90 degree angle. What is c^2, where c is the opposite side?

**A:** 360. Cosine rule: c^2 = 18^2+6^2-2(18)(6)cos90 = 360.

### Flashcard 249 [Matrices]

**Q:** Solve the system 2x + 5y = 23 and 6x - 3y = 15. What is x?

**A:** 4. Solving simultaneously gives x = 4, y = 3, so x = 4.

### Flashcard 250 [Trigonometry]

**Q:** What is the period, in degrees, of y = 8 sin(4x)?

**A:** 90. Period = 360/4 = 90 degrees.

### Flashcard 251 [Probability]

**Q:** A bag has 8 red and 3 blue balls. Two balls are drawn without replacement. What is the probability both are red?

**A:** 28/55. P = 8/11 x 7/10 = 28/55.

### Flashcard 252 [Probability]

**Q:** A committee of 3 students is chosen from 12 students. How many different committees are possible?

**A:** 220. Order does not matter: 12C3 = 220.

### Flashcard 253 [Sequences]

**Q:** A student saves Birr 435 in month 1 and increases the saving by Birr 150 each month. How much does the student save in month 17 (in Birr)?

**A:** 2835. Arithmetic: 435+16 x 150 = 2835 Birr.

### Flashcard 254 [Algebra]

**Q:** What is the remainder when P(x) = 3x^3 - 8x  is divided by (x - 4)?

**A:** 160. Remainder theorem: remainder is P(4) = 160.

### Flashcard 255 [Calculus]

**Q:** Find the indefinite integral of (10x + 4) dx.

**A:** 5x^2 + 4x + C. Integrate term by term: 5x^2 + 4x + C.

### Flashcard 256 [Functions]

**Q:** If f(x) = 4x^2 + 3x - 7, what is f(4)?

**A:** 69. f(4) = 4(4)^2 + 3(4) - 7 = 69.

### Flashcard 257 [Vectors]

**Q:** Vectors (9, -3) and (3, k) are perpendicular. What is k?

**A:** 9. Dot product zero: 9(3) + -3k = 0, so k = 9.

### Flashcard 258 [Calculus]

**Q:** If f(x) = 4x^3 + 8x^2, find f''(3).

**A:** 88. f''(x) = 24x + 16, so f''(3) = 88.

### Flashcard 259 [Statistics]

**Q:** What is the range of the data 6, 14, 15, 12, 27?

**A:** 21. Range = maximum - minimum = 27 - 6 = 21.

### Flashcard 260 [Linear Programming]

**Q:** For the constraint 3x + 2y <= 50 with x = 5, what is the largest allowed value of y?

**A:** 35/2. 2y <= 50-3(5) = 35, so y <= 35/2.

### Flashcard 261 [Statistics]

**Q:** What is the population standard deviation of the two values 26 and 30?

**A:** 2. Mean is 28, deviations are +/-2, so SD = 2.

### Flashcard 262 [Functions]

**Q:** If f(x) = 6x + 1 and g(x) = 4x + 2, what is (f o g)(0)?

**A:** 13. g(0) = 2, then f(2) = 13.

### Flashcard 263 [Statistics]

**Q:** A data set has mean 100 and standard deviation 20. What is its coefficient of variation?

**A:** 20%. CV = SD/mean x 100% = 20/100 x 100% = 20%.

### Flashcard 264 [Exp and Log]

**Q:** A sample starts with 1600 units and halves every hour. How many units remain after 5 hours?

**A:** 50. After 5 halvings: 1600/2^5 = 50.

### Flashcard 265 [Transformations]

**Q:** The point (1, -4) is rotated 90 degrees anticlockwise about the origin. What is its image?

**A:** (4, 1). (x,y) -> (-y,x) gives (4, 1).

### Flashcard 266 [Linear Programming]

**Q:** The feasible region has corner points (6,5), (5,4), (13,7). What is the minimum value of Z = 8x + 5y?

**A:** 60. Z at corners is 73, 60, 139; minimum is 60.

### Flashcard 267 [Calculus]

**Q:** Find the limit as x approaches -2 of (1x^2 - 4x ).

**A:** 12. Substitute x = -2: 1(-2)^2 - 4(-2)  = 12.

### Flashcard 268 [Business Maths]

**Q:** A student asks: an item marked Birr 400 is sold at a 10% discount. What is the selling price (in Birr)?

**A:** 360. 400 x (1-10/100) = 360 Birr.

### Flashcard 269 [Matrices]

**Q:** What is the area of the triangle with vertices (1,-3), (4,-3) and (1,6)?

**A:** 27/2. Base 3 and height 9 (or determinant formula): area = 1/2 x 3 x 9 = 27/2.

### Flashcard 270 [Calculus]

**Q:** If f(x) = 3x^3 + 7x^2 + 7x, what is f'(x)?

**A:** 9x^2 + 14x. Power rule term by term gives 9x^2 + 14x.

### Flashcard 271 [Trigonometry]

**Q:** Try this practice item: a circle has radius 7 cm. Using pi = 3.14, what is the arc length for a central angle of 60 degrees (in cm)?

**A:** 7.33. Arc = 60/360 x 2 x 3.14 x 7 = 7.33 cm.

### Flashcard 272 [Vectors]

**Q:** What is the magnitude of the vector (-7, 24)?

**A:** 25. sqrt(-7^2+24^2) = sqrt(625) = 25.

### Flashcard 273 [Statistics]

**Q:** What is the median of the data 59, 13, 42, 5, 49, 4, 3?

**A:** 13. Sorted data middle (4th) value is 13.

### Flashcard 274 [Algebra]

**Q:** A bus travels 57 km in 4 hours, then 104 km in 4 hours. What is its average speed for the whole journey (in km/h)?

**A:** 161/8. Average speed = total distance/total time = 161/8 = 161/8 km/h.

### Flashcard 275 [Complex Numbers]

**Q:** What is the modulus of the complex number 5 + 12i?

**A:** 13. |z| = sqrt(5^2+12^2) = 13.

### Flashcard 276 [Coordinate Geometry]

**Q:** What is the slope of the line through (-3, -7) and (1, -5)?

**A:** 1/2. Slope = (-5--7)/(1--3) = 2/4 = 1/2.

### Flashcard 277 [Exp and Log]

**Q:** Solve 5^(4x) = 390625.

**A:** 2. Write RHS as 5^8; equate exponents 4x = 8, so x = 2.

### Flashcard 278 [Probability]

**Q:** A student asks: p(A) = 2/5, P(B) = 2/5 and P(A and B) = 1/5. What is P(A or B)?

**A:** 3/5. P(A or B) = 2/5+2/5-1/5 = 3/5.

### Flashcard 279 [Trigonometry]

**Q:** Angle x is acute and sin x = 6/10 and cos x = 8/10. What is tan x?

**A:** 3/4. tan x = sin x / cos x = (6/10)/(8/10) = 3/4.

### Flashcard 280 [Sequences]

**Q:** Find the sum of the first 6 terms of the geometric sequence with first term 20 and common ratio 3.

**A:** 7280. Sn = a1(r^n-1)/(r-1) = 20(3^6-1)/2 = 7280.

### Flashcard 281 [Exp and Log]

**Q:** log(3) + log(19) equals log of what number?

**A:** 57. log m + log n = log(mn), so log(3)+log(19) = log(57).

### Flashcard 282 [Calculus]

**Q:** Find the limit as x approaches infinity of (4x^2 + 4x)/(5x^2 - 4x).

**A:** 4/5. Equal degrees: limit is leading ratio 4/5 = 4/5.

### Flashcard 283 [Calculus]

**Q:** Find the slope of the tangent to y = 1x^3  at x = -3.

**A:** 27. y' = 3x^2 ; at x=-3, slope = 27.

### Flashcard 284 [Algebra]

**Q:** Solve the inequality -5x - 18 > 17.

**A:** x < -7. Isolate x; dividing by a negative flips the sign: x < -7.

### Flashcard 285 [Functions]

**Q:** If f(x) = 9x + 7, what is f^-1(79)?

**A:** 8. Solve 9x + 7 = 79, giving x = 8.

### Flashcard 286 [Algebra]

**Q:** Solve |x + 10| = 11.

**A:** x = 1 or x = -21. x + 10 = 11 or x + 10 = -11, so x = 1 or x = -21.

### Flashcard 287 [Functions]

**Q:** What is the discriminant of 3x^2 - 4x - 7 = 0?

**A:** 100. D = b^2-4ac = -4^2-4(3)(-7) = 100.

### Flashcard 288 [Business Maths]

**Q:** For revision practice, a machine worth Birr 10000 depreciates by 10% of its value each year. What is its value after 2 years (in Birr)?

**A:** 8100. 10000 x (1-10/100)^2 = 8100 Birr.

### Flashcard 289 [Matrices]

**Q:** In a matrix product AB, one row of A is (-3, -2, -4) and the matching column of B is (-5, -4, -4). What is the corresponding entry of AB?

**A:** 39. Dot the row with the column: -3(-5)- 2(-4)- 4(-4) = 39.

### Flashcard 290 [Statistics]

**Q:** What is the population variance of the data 6, 12, 18?

**A:** 24. Mean is 12; variance = (6^2+0+6^2)/3 = 24.

### Flashcard 291 [Trigonometry]

**Q:** What is the exact value of sin(405 degrees)?

**A:** sqrt(2)/2. 405 degrees is the same direction as 45 degrees; sin(45 degrees) = sqrt(2)/2.

### Flashcard 292 [Calculus]

**Q:** Differentiate y = 4 sin(4x).

**A:** 16 cos(4x). Apply the standard derivative and chain rule to get 16 cos(4x).

### Flashcard 293 [Probability]

**Q:** Events A and B are independent with P(A) = 2/5 and P(B) = 1/4. What is P(A and B)?

**A:** 1/10. Independent: P(A and B) = 2/5 x 1/4 = 1/10.

### Flashcard 294 [Calculus]

**Q:** The function f(x) = 8x + 4 for x not equal to 2, and f(2) = k, is continuous at x = 2. What is k?

**A:** 20. Continuity needs k = limit = 8(2) + 4 = 20.

### Flashcard 295 [Functions]

**Q:** What is the range of f(x) = 3(x - 2)^2 - 7?

**A:** y >= -7. Minimum value is -7 at x = 2 and parabola opens upward, so y >= -7.

### Flashcard 296 [Logic and Proof]

**Q:** What is the contrapositive of: If a student passes all subjects, then the student is promoted?

**A:** If the student is promoted is false then a student passes all subjects is false. Contrapositive negates and swaps: (not q) -> (not p), logically equal to the original.

### Flashcard 297 [Geometry]

**Q:** Two angles of a triangle are 55 degrees and 58 degrees. What is the third angle in degrees?

**A:** 67. Angles sum to 180: 180-55-58 = 67 degrees.

### Flashcard 298 [Matrices]

**Q:** What is the determinant of the matrix [[8, 8], [-8, -2]]?

**A:** 48. det = (8)(-2) - (8)(-8) = 48.

### Flashcard 299 [Statistics]

**Q:** Grouped data has midpoint 10 frequency 2; midpoint 20 frequency 4; midpoint 30 frequency 5; midpoint 40 frequency 2. What is the estimated mean?

**A:** 330/13. Mean = sum(fx)/sum(f) = 330/13 = 330/13.

### Flashcard 300 [Business Maths]

**Q:** Birr 2000 is invested at 20% per year compounded annually. What is the amount after 2 years (in Birr)?

**A:** 2880. A = 2000(1+20/100)^2 = 2880 Birr.

### Flashcard 301 [Algebra]

**Q:** Simplify 2^8 / 2^5.

**A:** 8. Subtract exponents: 2^(8-5) = 2^3 = 8.

### Flashcard 302 [Calculus]

**Q:** In an exam-style question, find the area under the line y = 6x above the x-axis from x = 0 to x = 4.

**A:** 48. Integral of 6x from 0 to 4 is 6x^2/2 evaluated = 48 square units.

### Flashcard 303 [Probability]

**Q:** A bag has 4 red balls and 4 blue balls. One ball is drawn at random. What is the probability it is red?

**A:** 1/2. P(red) = 4/8 = 1/2.

### Flashcard 304 [Coordinate Geometry]

**Q:** What is the distance between (-5, 6) and (0, 18)?

**A:** 13. sqrt(5^2+12^2) = 13.

### Flashcard 305 [Rational Functions]

**Q:** What is the domain of f(x) = 1/[(x - 3)(x - 6)]?

**A:** All real x except 3 and 6. Denominator is zero at x = 3 and x = 6, so exclude both.

### Flashcard 306 [Statistics]

**Q:** In an exam-style question, a school of 600 students has 3 equal grade groups. In a stratified sample of 60 students, how many are taken from each grade group?

**A:** 20. Equal strata share equally: 60/3 = 20 per group.

### Flashcard 307 [Vectors]

**Q:** What is the dot product of vectors (6, 4) and (-7, -4)?

**A:** -58. 6(-7) + 4(-4) = -58.

### Flashcard 308 [Calculus]

**Q:** A rectangle has perimeter 120 cm. What is its maximum possible area (in cm^2)?

**A:** 900. Maximum when it is a square of side 30 cm, area 30^2 = 900 cm^2.

### Flashcard 309 [Probability]

**Q:** A student asks: what is the coefficient of x^4 in the expansion of (1 + 3x)^6?

**A:** 1215. Coefficient = 6C4 x 3^4 = 15 x 81 = 1215.

### Flashcard 310 [Sequences]

**Q:** A sequence is defined by a1 = 3 and an = 3a(n-1) + 1. What is a5?

**A:** 283. Terms: 3, 10, 31, 94, 283, so a5 = 283.

### Flashcard 311 [Sequences]

**Q:** A geometric sequence has first term 3 and common ratio 2. What is term 9?

**A:** 768. an = a1 r^(n-1) = 3 x 2^8 = 768.

### Flashcard 312 [Algebra]

**Q:** In a class, 37 students study Biology, 21 study Chemistry and 4 study both. How many study at least one of the two subjects?

**A:** 54. n(A union B) = 37+21-4 = 54.

### Flashcard 313 [Calculus]

**Q:** If f(x) = 4x(x^3 + 8), what is f'(x)?

**A:** 16x^3 + 32. Expand to 4x^4 + 32x, then differentiate: 16x^3 + 32.

### Flashcard 314 [Sequences]

**Q:** What is the positive geometric mean between 25 and 100?

**A:** 50. sqrt(25 x 100) = sqrt(2500) = 50.

### Flashcard 315 [Coordinate Geometry]

**Q:** What is the eccentricity of the ellipse x^2/289 + y^2/225 = 1?

**A:** 8/17. c = 8 and a = 17, so e = c/a = 8/17.

### Flashcard 316 [Business Maths]

**Q:** A business has fixed costs of Birr 12000. Each unit sells for Birr 400 and costs Birr 250 to make. How many units must be sold to break even?

**A:** 80. Break-even = 12000/(400-250) = 80 units.

### Flashcard 317 [Exp and Log]

**Q:** Try this practice item: what is log base 5 of 125?

**A:** 3. 5^3 = 125, so log base 5 of 125 is 3.

### Flashcard 318 [Business Maths]

**Q:** A price changes from Birr 1000 to Birr 1200. What is the percentage increase?

**A:** 20%. Change 200 on original 1000: 200/1000 x 100% = 20%.

### Flashcard 319 [Coordinate Geometry]

**Q:** What is the radius of the circle (x + 6)^2 + (y + 1)^2 = 144?

**A:** 12. r^2 = 144, so r = 12.

### Flashcard 320 [Sequences]

**Q:** What is the positive geometric mean between 144 and 576?

**A:** 288. sqrt(144 x 576) = sqrt(82944) = 288.

### Flashcard 321 [Vectors]

**Q:** What is the sum of vectors (0, 2) and (-1, 6)?

**A:** (-1, 8). Add components: (0- 1, 2+6) = (-1, 8).

### Flashcard 322 [Matrices]

**Q:** Solve the system 6x + 1y = 57 and 6x - 3y = 21. What is y?

**A:** 9. Solving simultaneously gives x = 8, y = 9, so y = 9.

### Flashcard 323 [Functions]

**Q:** What is the discriminant of 2x^2 - 6x + 3 = 0?

**A:** 12. D = b^2-4ac = -6^2-4(2)(3) = 12.

### Flashcard 324 [Business Maths]

**Q:** What is the simple interest on Birr 6000 at 10% per year for 6 years (in Birr)?

**A:** 3600. I = Prt = 6000 x 10/100 x 6 = 3600 Birr.

### Flashcard 325 [Statistics]

**Q:** What is the mean of the numbers 2, 3, 20, 2, 15?

**A:** 42/5. Sum is 42; mean = 42/5 = 42/5.

### Flashcard 326 [Statistics]

**Q:** What is the median of the data 35, 58, 51, 32, 38, 47, 26?

**A:** 38. Sorted data middle (4th) value is 38.

### Flashcard 327 [Calculus]

**Q:** If f(x) = 3x^3 + 9x^2 + 19x, what is f'(x)?

**A:** 9x^2 + 18x. Power rule term by term gives 9x^2 + 18x.

### Flashcard 328 [Sequences]

**Q:** Find the sum of the first 12 terms of the arithmetic sequence with first term 24 and common difference 4.

**A:** 552. an = 68, so Sn = 12/2 x (24+68) = 552.

### Flashcard 329 [Calculus]

**Q:** The function f(x) = 6x - 3 for x not equal to 3, and f(3) = k, is continuous at x = 3. What is k?

**A:** 15. Continuity needs k = limit = 6(3) - 3 = 15.

### Flashcard 330 [Logic and Proof]

**Q:** What is the contrapositive of: If x is greater than 5, then x is positive?

**A:** If x is positive is false then x is greater than 5 is false. Contrapositive negates and swaps: (not q) -> (not p), logically equal to the original.

### Flashcard 331 [Trigonometry]

**Q:** A circle has radius 14 cm. Using pi = 3.14, what is the arc length for a central angle of 60 degrees (in cm)?

**A:** 14.65. Arc = 60/360 x 2 x 3.14 x 14 = 14.65 cm.

### Flashcard 332 [Statistics]

**Q:** A distribution has mean 12, median 42 and standard deviation 5. What is Pearson's coefficient of skewness 3(mean-median)/SD?

**A:** -18. 3(12-42)/5 = -18.

### Flashcard 333 [Linear Programming]

**Q:** The feasible region has corner points (0,0), (3,0), (6,6), (0,6). What is the maximum value of Z = 4x + 7y?

**A:** 66. Z at corners is 0, 12, 66, 42; maximum is 66.

### Flashcard 334 [Calculus]

**Q:** Differentiate y = (5x + 2)^4 with respect to x.

**A:** 20(5x + 2)^3. Chain rule: 4(5x + 2)^3 x 5 = 20(5x + 2)^3.

### Flashcard 335 [Calculus]

**Q:** Find the area under the line y = 6x above the x-axis from x = 0 to x = 6.

**A:** 108. Integral of 6x from 0 to 6 is 6x^2/2 evaluated = 108 square units.

### Flashcard 336 [Calculus]

**Q:** Differentiate y = 6 e^(6x).

**A:** 36 e^(6x). Apply the standard derivative and chain rule to get 36 e^(6x).

### Flashcard 337 [Rational Functions]

**Q:** What is the domain of f(x) = 1/[(x - 7)(x + 5)]?

**A:** All real x except 7 and -5. Denominator is zero at x = 7 and x = -5, so exclude both.

### Flashcard 338 [Algebra]

**Q:** Solve the inequality 2x - 2 > 18.

**A:** x > 10. Isolate x: x > 10.

### Flashcard 339 [Functions]

**Q:** What is the range of f(x) = 1(x - 1)^2 + 2?

**A:** y >= 2. Minimum value is 2 at x = 1 and parabola opens upward, so y >= 2.

### Flashcard 340 [Sequences]

**Q:** Find the sum of the first 7 terms of the geometric sequence with first term 3 and common ratio 2.

**A:** 381. Sn = a1(r^n-1)/(r-1) = 3(2^7-1)/1 = 381.

### Flashcard 341 [Exp and Log]

**Q:** log(15) + log(30) equals log of what number?

**A:** 450. log m + log n = log(mn), so log(15)+log(30) = log(450).

### Flashcard 342 [Algebra]

**Q:** In a class test, simplify 3^7 / 3^4.

**A:** 27. Subtract exponents: 3^(7-4) = 3^3 = 27.

### Flashcard 343 [Algebra]

**Q:** Solve |x + 8| = 10.

**A:** x = 2 or x = -18. x + 8 = 10 or x + 8 = -10, so x = 2 or x = -18.

### Flashcard 344 [Matrices]

**Q:** What is the area of the triangle with vertices (2,1), (15,1) and (2,8)?

**A:** 91/2. Base 13 and height 7 (or determinant formula): area = 1/2 x 13 x 7 = 91/2.

### Flashcard 345 [Statistics]

**Q:** A school of 1000 students has 5 equal grade groups. In a stratified sample of 150 students, how many are taken from each grade group?

**A:** 30. Equal strata share equally: 150/5 = 30 per group.

### Flashcard 346 [Trigonometry]

**Q:** What is the exact value of tan(750 degrees)?

**A:** 1/sqrt(3). 750 degrees is the same direction as 30 degrees; tan(30 degrees) = 1/sqrt(3).

### Flashcard 347 [Calculus]

**Q:** For revision practice, a rectangle has perimeter 36 cm. What is its maximum possible area (in cm^2)?

**A:** 81. Maximum when it is a square of side 9 cm, area 9^2 = 81 cm^2.

### Flashcard 348 [Trigonometry]

**Q:** Angle x is acute and sin x = 8/17 and cos x = 15/17. What is tan x?

**A:** 8/15. tan x = sin x / cos x = (8/17)/(15/17) = 8/15.

### Flashcard 349 [Calculus]

**Q:** Find the limit as x approaches infinity of (8x^2 + 9x)/(2x^2 + 2x).

**A:** 4. Equal degrees: limit is leading ratio 8/2 = 4.

### Flashcard 350 [Probability]

**Q:** P(A) = 1/4, P(B) = 3/20 and P(A and B) = 1/20. What is P(A or B)?

**A:** 7/20. P(A or B) = 1/4+3/20-1/20 = 7/20.

### Flashcard 351 [Functions]

**Q:** If f(x) = 9x - 9, what is f^-1(27)?

**A:** 4. Solve 9x - 9 = 27, giving x = 4.

### Flashcard 352 [Business Maths]

**Q:** A student asks: birr 10000 is invested at 20% per year compounded annually. What is the amount after 3 years (in Birr)?

**A:** 17280. A = 10000(1+20/100)^3 = 17280 Birr.

### Flashcard 353 [Business Maths]

**Q:** A trader buys goods for Birr 500 and sells them at a 30% profit on cost. What is the selling price (in Birr)?

**A:** 650. 500 x (1+30/100) = 650 Birr.

### Flashcard 354 [Matrices]

**Q:** What is the determinant of the matrix [[4, -8], [2, 8]]?

**A:** 48. det = (4)(8) - (-8)(2) = 48.

### Flashcard 355 [Probability]

**Q:** A student asks: two fair dice are thrown. What is the probability that the sum is 9?

**A:** 1/9. There are 4 favourable pairs out of 36, so P = 4/36 = 1/9.

### Flashcard 356 [Statistics]

**Q:** In a class test, a data set has mean 200 and standard deviation 20. What is its coefficient of variation?

**A:** 10%. CV = SD/mean x 100% = 20/200 x 100% = 10%.

### Flashcard 357 [Business Maths]

**Q:** A machine worth Birr 50000 depreciates by 20% of its value each year. What is its value after 2 years (in Birr)?

**A:** 32000. 50000 x (1-20/100)^2 = 32000 Birr.

### Flashcard 358 [Trigonometry]

**Q:** What is the period, in degrees, of y = 3 sin(3x)?

**A:** 120. Period = 360/3 = 120 degrees.

### Flashcard 359 [Sequences]

**Q:** A geometric sequence has first term 12 and common ratio 2. What is term 7?

**A:** 768. an = a1 r^(n-1) = 12 x 2^6 = 768.

### Flashcard 360 [Algebra]

**Q:** In a class, 56 students study Biology, 38 study Chemistry and 9 study both. How many study at least one of the two subjects?

**A:** 85. n(A union B) = 56+38-9 = 85.

### Flashcard 361 [Probability]

**Q:** Events A and B are independent with P(A) = 1/2 and P(B) = 3/4. What is P(A and B)?

**A:** 3/8. Independent: P(A and B) = 1/2 x 3/4 = 3/8.

### Flashcard 362 [Transformations]

**Q:** The point (7, 12) is reflected in the y-axis. What is its image?

**A:** (-7, 12). y stays, x changes sign: (-7, 12).

### Flashcard 363 [Vectors]

**Q:** What is the dot product of vectors (-7, 4) and (0, 5)?

**A:** 20. -7(0) + 4(5) = 20.

### Flashcard 364 [Sequences]

**Q:** A sequence is defined by a1 = 1 and an = 3a(n-1) + 5. What is a7?

**A:** 2549. Terms: 1, 8, 29, 92, 281, 848, 2549, so a7 = 2549.

### Flashcard 365 [Calculus]

**Q:** If f(x) = 3x^3 - 6x^2, find f''(-2).

**A:** -48. f''(x) = 18x - 12, so f''(-2) = -48.

### Flashcard 366 [Linear Programming]

**Q:** A workshop makes at most 30 items per day in total. Item A gives Birr 300 profit each and item B gives Birr 700 profit each, with no other limits except non-negative production. What is the maximum daily profit (in Birr)?

**A:** 21000. Make only the higher-profit item: 30 x 700 = 21000 Birr.

### Flashcard 367 [Statistics]

**Q:** For the ordered data 9, 28, 33, 43, 46, 55, 66, 68, 73, using medians of the lower and upper halves as quartiles, what is the interquartile range?

**A:** 73/2. Q1 = 61/2 and Q3 = 67, so IQR = 73/2.

### Flashcard 368 [Functions]

**Q:** If f(x) = 5x^2 + 4x , what is f(-4)?

**A:** 64. f(-4) = 5(-4)^2 + 4(-4)  = 64.

### Flashcard 369 [Calculus]

**Q:** Find the slope of the tangent to y = 3x^3 - 7x at x = 0.

**A:** -7. y' = 9x^2 - 7; at x=0, slope = -7.

### Flashcard 370 [Linear Programming]

**Q:** For the constraint 4x + 3y <= 56 with x = 1, what is the largest allowed value of y?

**A:** 52/3. 3y <= 56-4(1) = 52, so y <= 52/3.

### Flashcard 371 [Linear Programming]

**Q:** The feasible region has corner points (4,5), (6,1), (9,4). What is the minimum value of Z = 3x + 6y?

**A:** 24. Z at corners is 42, 24, 51; minimum is 24.

### Flashcard 372 [Statistics]

**Q:** What is the mode of the data 9, 13, 21, 11, 39?

**A:** 13. 13 occurs twice, more often than any other value.

### Flashcard 373 [Probability]

**Q:** A committee of 3 students is chosen from 13 students. How many different committees are possible?

**A:** 286. Order does not matter: 13C3 = 286.

### Flashcard 374 [Statistics]

**Q:** What is the population variance of the data 7, 10, 13?

**A:** 6. Mean is 10; variance = (3^2+0+3^2)/3 = 6.

### Flashcard 375 [Calculus]

**Q:** Evaluate the definite integral of 6x^1 from x = 0 to x = 3.

**A:** 27. Antiderivative is 6x^2/2; evaluating 0 to 3 gives 27.

### Flashcard 376 [Algebra]

**Q:** Simplify sqrt(125) in the form m sqrt(5). What is m?

**A:** 5. sqrt(125) = sqrt(25 x 5) = 5 sqrt(5), so m = 5.

### Flashcard 377 [Probability]

**Q:** Try this practice item: a bag has 4 red balls and 5 blue balls. One ball is drawn at random. What is the probability it is red?

**A:** 4/9. P(red) = 4/9 = 4/9.

### Flashcard 378 [Algebra]

**Q:** A bus travels 126 km in 2 hours, then 113 km in 4 hours. What is its average speed for the whole journey (in km/h)?

**A:** 239/6. Average speed = total distance/total time = 239/6 = 239/6 km/h.

### Flashcard 379 [Calculus]

**Q:** A particle moves so its position is s(t) = 7t^2 + 10t metres. What is its velocity at t = 8 seconds (in m/s)?

**A:** 122. v(t) = s'(t) = 14t + 10; v(8) = 122 m/s.

### Flashcard 380 [Exp and Log]

**Q:** A sample starts with 800 units and halves every hour. How many units remain after 3 hours?

**A:** 100. After 3 halvings: 800/2^3 = 100.

### Flashcard 381 [Calculus]

**Q:** For f(x) = 2x^3 - 15x^2 - 36x, one stationary point has x-coordinate -1. What is the x-coordinate of the other stationary point?

**A:** 6. f'(x) = 6(x + 1)(x - 6), so stationary x values are -1 and 6.

### Flashcard 382 [Probability]

**Q:** A bag has 8 red and 7 blue balls. Two balls are drawn without replacement. What is the probability both are red?

**A:** 4/15. P = 8/15 x 7/14 = 4/15.

### Flashcard 383 [Exp and Log]

**Q:** Solve log base 2 of (x - 9) = 4.

**A:** 25. x - 9 = 2^4 = 16, so x = 25.

### Flashcard 384 [Coordinate Geometry]

**Q:** For the ellipse x^2/100 + y^2/36 = 1, what is the distance from the centre to each focus?

**A:** 8. c^2 = a^2-b^2 = 100-36 = 64, so c = 8.

### Flashcard 385 [Business Maths]

**Q:** An item costs Birr 4000 before 10% VAT. What is the price including VAT (in Birr)?

**A:** 4400. 4000 x (1+10/100) = 4400 Birr.

### Flashcard 386 [Sequences]

**Q:** An arithmetic sequence has first term 5 and common difference 8. What is term 29?

**A:** 229. an = a1+(n-1)d = 5+28(8) = 229.

### Flashcard 387 [Sequences]

**Q:** A student saves Birr 369 in month 1 and increases the saving by Birr 200 each month. How much does the student save in month 10 (in Birr)?

**A:** 2169. Arithmetic: 369+9 x 200 = 2169 Birr.

### Flashcard 388 [Vectors]

**Q:** For revision practice, what is the magnitude of the vector (-8, 15)?

**A:** 17. sqrt(-8^2+15^2) = sqrt(289) = 17.

### Flashcard 389 [Probability]

**Q:** Work this out: in how many ways can 2 distinct prizes be awarded to 7 students if no student gets more than one prize?

**A:** 42. Order matters: 7P2 = 42.

### Flashcard 390 [Coordinate Geometry]

**Q:** What is the centre of the circle (x - 7)^2 + (y + 8)^2 = 9?

**A:** (7, -8). Compare with (x-h)^2+(y-k)^2=r^2: centre is (7, -8).

### Flashcard 391 [Statistics]

**Q:** Grouped data has midpoint 10 frequency 3; midpoint 20 frequency 5; midpoint 30 frequency 2; midpoint 40 frequency 1. What is the estimated mean?

**A:** 230/11. Mean = sum(fx)/sum(f) = 230/11 = 230/11.

### Flashcard 392 [Functions]

**Q:** If f(x) = 2x - 4 and g(x) = 6x - 3, what is (f o g)(-2)?

**A:** -34. g(-2) = -15, then f(-15) = -34.

### Flashcard 393 [Exp and Log]

**Q:** Solve 2^(2x) = 1024.

**A:** 5. Write RHS as 2^10; equate exponents 2x = 10, so x = 5.

### Flashcard 394 [Functions]

**Q:** For the equation x^2 - 36 = 0, what is the larger root?

**A:** 6. Factor as (x + 6)(x - 6)=0; roots are -6 and 6, so larger root is 6.

### Flashcard 395 [Business Maths]

**Q:** A business has fixed costs of Birr 20000. Each unit sells for Birr 300 and costs Birr 180 to make. How many units must be sold to break even?

**A:** 166. Break-even = 20000/(300-180) = 166 units.

### Flashcard 396 [Calculus]

**Q:** If f(x) = 2x(x^3 + 7), what is f'(x)?

**A:** 8x^3 + 14. Expand to 2x^4 + 14x, then differentiate: 8x^3 + 14.

### Flashcard 397 [Matrices]

**Q:** In a matrix product AB, one row of A is (-5, 1, 7) and the matching column of B is (3, -5, 7). What is the corresponding entry of AB?

**A:** 29. Dot the row with the column: -5(3)+1(-5)+7(7) = 29.

### Flashcard 398 [Calculus]

**Q:** Find the indefinite integral of (8x + 4) dx.

**A:** 4x^2 + 4x + C. Integrate term by term: 4x^2 + 4x + C.

### Flashcard 399 [Coordinate Geometry]

**Q:** What is the slope of the line through (3, 3) and (6, -6)?

**A:** -3. Slope = (-6-3)/(6-3) = -9/3 = -3.

### Flashcard 400 [Matrices]

**Q:** For A = [[8, 5], [3, 7]], what is the top-left entry of A^-1?

**A:** 7/41. det(A) = 41; top-left entry of inverse is d/det = 7/41 = 7/41.

### Flashcard 401 [Business Maths]

**Q:** A machine costs Birr 120000. A buyer pays 25% down payment, then 12 monthly payments of Birr 3000. What is the total amount paid (in Birr)?

**A:** 66000. Down payment 30000 + 12 x 3000 = 66000 Birr.

### Flashcard 402 [Calculus]

**Q:** Find the limit as x approaches 1 of (2x^2 - 6x - 5).

**A:** -9. Substitute x = 1: 2(1)^2 - 6(1) - 5 = -9.

### Flashcard 403 [Probability]

**Q:** What is the coefficient of x^2 in the expansion of (1 + 4x)^7?

**A:** 336. Coefficient = 7C2 x 4^2 = 21 x 16 = 336.

### Flashcard 404 [Exp and Log]

**Q:** What is log base 3 of 9?

**A:** 2. 3^2 = 9, so log base 3 of 9 is 2.

### Flashcard 405 [Sequences]

**Q:** Work this out: find the sum to infinity of the geometric series with first term 90 and common ratio 1/2.

**A:** 180. S = a1/(1-r) = 90/(1-(1/2)) = 180.

### Flashcard 406 [Vectors]

**Q:** Vectors (3, -6) and (8, k) are perpendicular. What is k?

**A:** 4. Dot product zero: 3(8) + -6k = 0, so k = 4.

### Flashcard 407 [Trigonometry]

**Q:** In a triangle, sides a = 5 and b = 11 include a 90 degree angle. What is c^2, where c is the opposite side?

**A:** 146. Cosine rule: c^2 = 5^2+11^2-2(5)(11)cos90 = 146.

### Flashcard 408 [Calculus]

**Q:** Find the limit as x approaches 0 of sin(4x)/sin(3x) (x in radians).

**A:** 4/3. Use sin(kx)/x -> k, so the limit is 4/3 = 4/3.

### Flashcard 409 [Coordinate Geometry]

**Q:** What is the distance between (3, -1) and (9, 7)?

**A:** 10. sqrt(6^2+8^2) = 10.

### Flashcard 410 [Sequences]

**Q:** Evaluate the sum of (2k + 8) for k = 1 to 15.

**A:** 360. 2 x 15(16)/2 + 8 x 15 = 360.

### Flashcard 411 [Calculus]

**Q:** Find the limit as x approaches -3 of (x^2 + 4x + 3)/(x + 3).

**A:** -2. Factor numerator as (x + 3)(x + 1), cancel, substitute x=-3: -2.

### Flashcard 412 [Geometry]

**Q:** Two angles of a triangle are 48 degrees and 45 degrees. What is the third angle in degrees?

**A:** 87. Angles sum to 180: 180-48-45 = 87 degrees.

### Flashcard 413 [Statistics]

**Q:** What is the population standard deviation of the two values 12 and 32?

**A:** 10. Mean is 22, deviations are +/-10, so SD = 10.

### Flashcard 414 [Algebra]

**Q:** What is the remainder when P(x) = 1x^3 - x + 9 is divided by (x + 3)?

**A:** -15. Remainder theorem: remainder is P(-3) = -15.

### Flashcard 415 [Business Maths]

**Q:** A saver deposits Birr 3000 at the end of each year for 3 years into an account paying 10% compounded annually. How much is in the account at the end of year 3 (in Birr, nearest Birr)?

**A:** 9930. Ordinary annuity future value formula gives about 9930 Birr.

### Flashcard 416 [Statistics]

**Q:** What is the population standard deviation of the two values 30 and 34?

**A:** 2. Mean is 32, deviations are +/-2, so SD = 2.

### Flashcard 417 [Vectors]

**Q:** What is the sum of vectors (5, 11) and (2, -7)?

**A:** (7, 4). Add components: (5+2, 11- 7) = (7, 4).

### Flashcard 418 [Calculus]

**Q:** For f(x) = 2x^3 - 150x, one stationary point has x-coordinate -5. What is the x-coordinate of the other stationary point?

**A:** 5. f'(x) = 6(x + 5)(x - 5), so stationary x values are -5 and 5.

### Flashcard 419 [Sequences]

**Q:** What is the arithmetic mean between 37 and 112?

**A:** 149/2. (37+112)/2 = 149/2.

### Flashcard 420 [Coordinate Geometry]

**Q:** What is the distance between (4, 8) and (9, 20)?

**A:** 13. sqrt(5^2+12^2) = 13.

### Flashcard 421 [Probability]

**Q:** What is the coefficient of x^4 in the expansion of (1 + 3x)^7?

**A:** 2835. Coefficient = 7C4 x 3^4 = 35 x 81 = 2835.

### Flashcard 422 [Coordinate Geometry]

**Q:** What is the slope of the line through (6, 5) and (7, 11)?

**A:** 6. Slope = (11-5)/(7-6) = 6/1 = 6.

### Flashcard 423 [Functions]

**Q:** For the equation x^2 - 6x - 27 = 0, what is the product of the roots?

**A:** -27. Factor as (x + 3)(x - 9)=0; roots are -3 and 9, so product of the roots is -27.

### Flashcard 424 [Business Maths]

**Q:** A business has fixed costs of Birr 12000. Each unit sells for Birr 300 and costs Birr 180 to make. How many units must be sold to break even?

**A:** 100. Break-even = 12000/(300-180) = 100 units.

### Flashcard 425 [Calculus]

**Q:** A particle moves so its position is s(t) = 4t^2 + 11t metres. What is its velocity at t = 8 seconds (in m/s)?

**A:** 75. v(t) = s'(t) = 8t + 11; v(8) = 75 m/s.

### Flashcard 426 [Functions]

**Q:** What is the range of f(x) = 3(x - 1)^2 + 5?

**A:** y >= 5. Minimum value is 5 at x = 1 and parabola opens upward, so y >= 5.

### Flashcard 427 [Geometry]

**Q:** Two angles of a triangle are 74 degrees and 53 degrees. What is the third angle in degrees?

**A:** 53. Angles sum to 180: 180-74-53 = 53 degrees.

### Flashcard 428 [Matrices]

**Q:** What is the area of the triangle with vertices (5,1), (12,1) and (5,7)?

**A:** 21. Base 7 and height 6 (or determinant formula): area = 1/2 x 7 x 6 = 21.

### Flashcard 429 [Business Maths]

**Q:** A student asks: a machine worth Birr 50000 depreciates by 10% of its value each year. What is its value after 2 years (in Birr)?

**A:** 40500. 50000 x (1-10/100)^2 = 40500 Birr.

### Flashcard 430 [Sequences]

**Q:** Find the sum of the first 7 terms of the geometric sequence with first term 18 and common ratio 2.

**A:** 2286. Sn = a1(r^n-1)/(r-1) = 18(2^7-1)/1 = 2286.

### Flashcard 431 [Calculus]

**Q:** The function f(x) = 6x - 6 for x not equal to 6, and f(6) = k, is continuous at x = 6. What is k?

**A:** 30. Continuity needs k = limit = 6(6) - 6 = 30.

### Flashcard 432 [Calculus]

**Q:** Find the area under the line y = 1x above the x-axis from x = 0 to x = 2.

**A:** 2. Integral of 1x from 0 to 2 is 1x^2/2 evaluated = 2 square units.

### Flashcard 433 [Probability]

**Q:** P(A) = 3/5, P(B) = 1/2 and P(A and B) = 1/5. What is P(A or B)?

**A:** 9/10. P(A or B) = 3/5+1/2-1/5 = 9/10.

### Flashcard 434 [Calculus]

**Q:** Find the limit as x approaches 0 of sin(12x)/(3x) (x in radians).

**A:** 4. Use sin(kx)/x -> k, so the limit is 12/3 = 4.

### Flashcard 435 [Probability]

**Q:** A bag has 6 red and 4 blue balls. Two balls are drawn without replacement. What is the probability both are red?

**A:** 1/3. P = 6/10 x 5/9 = 1/3.

### Flashcard 436 [Algebra]

**Q:** In a class, 31 students study Biology, 28 study Chemistry and 13 study both. How many study at least one of the two subjects?

**A:** 46. n(A union B) = 31+28-13 = 46.

### Flashcard 437 [Statistics]

**Q:** Work this out: a data set has mean 50 and standard deviation 5. What is its coefficient of variation?

**A:** 10%. CV = SD/mean x 100% = 5/50 x 100% = 10%.

### Flashcard 438 [Trigonometry]

**Q:** A circle has radius 6 cm. Using pi = 3.14, what is the arc length for a central angle of 60 degrees (in cm)?

**A:** 6.28. Arc = 60/360 x 2 x 3.14 x 6 = 6.28 cm.

### Flashcard 439 [Matrices]

**Q:** Solve the system 1x + 2y = -5 and 3x - 3y = 39. What is x?

**A:** 7. Solving simultaneously gives x = 7, y = -6, so x = 7.

### Flashcard 440 [Coordinate Geometry]

**Q:** What is the radius of the circle (x - 2)^2 + (y - 9)^2 = 81?

**A:** 9. r^2 = 81, so r = 9.

### Flashcard 441 [Matrices]

**Q:** For A = [[6, 1], [6, 2]], what is the top-left entry of A^-1?

**A:** 1/3. det(A) = 6; top-left entry of inverse is d/det = 2/6 = 1/3.

### Flashcard 442 [Probability]

**Q:** A bag has 7 red balls and 7 blue balls. One ball is drawn at random. What is the probability it is red?

**A:** 1/2. P(red) = 7/14 = 1/2.

### Flashcard 443 [Calculus]

**Q:** If f(x) = 4x^3 + 8x^2, find f''(4).

**A:** 112. f''(x) = 24x + 16, so f''(4) = 112.

### Flashcard 444 [Statistics]

**Q:** What is the population variance of the data 10, 13, 16?

**A:** 6. Mean is 13; variance = (3^2+0+3^2)/3 = 6.

### Flashcard 445 [Probability]

**Q:** A committee of 3 students is chosen from 11 students. How many different committees are possible?

**A:** 165. Order does not matter: 11C3 = 165.

### Flashcard 446 [Statistics]

**Q:** What is the mode of the data 14, 21, 24, 21, 41?

**A:** 21. 21 occurs twice, more often than any other value.

### Flashcard 447 [Calculus]

**Q:** If f(x) = 5x(x^3 + 8), what is f'(x)?

**A:** 20x^3 + 40. Expand to 5x^4 + 40x, then differentiate: 20x^3 + 40.

### Flashcard 448 [Statistics]

**Q:** A distribution has mean 18, median 45 and standard deviation 5. What is Pearson's coefficient of skewness 3(mean-median)/SD?

**A:** -81/5. 3(18-45)/5 = -81/5.

### Flashcard 449 [Sequences]

**Q:** An arithmetic sequence has first term 21 and common difference 3. What is term 10?

**A:** 48. an = a1+(n-1)d = 21+9(3) = 48.

### Flashcard 450 [Calculus]

**Q:** If f(x) = 7x^4 + 7x^2 + 4x, what is f'(x)?

**A:** 28x^3 + 14x. Power rule term by term gives 28x^3 + 14x.

### Flashcard 451 [Algebra]

**Q:** Try this practice item: worker A alone finishes a job in 4 hours and worker B alone in 12 hours. Working together, how many hours do they take?

**A:** 3. Combined rate = 1/4+1/12; time = 1/(that rate) = 3 hours.

### Flashcard 452 [Linear Programming]

**Q:** For the constraint 4x + 5y <= 25 with x = 5, what is the largest allowed value of y?

**A:** 1. 5y <= 25-4(5) = 5, so y <= 1.

### Flashcard 453 [Business Maths]

**Q:** Try this practice item: birr 5000 is invested at 20% per year compounded annually. What is the amount after 2 years (in Birr)?

**A:** 7200. A = 5000(1+20/100)^2 = 7200 Birr.

### Flashcard 454 [Algebra]

**Q:** Simplify 3^7 / 3^1.

**A:** 729. Subtract exponents: 3^(7-1) = 3^6 = 729.

### Flashcard 455 [Calculus]

**Q:** Differentiate y = 2 cos(2x).

**A:** -4 sin(2x). Apply the standard derivative and chain rule to get -4 sin(2x).

### Flashcard 456 [Coordinate Geometry]

**Q:** What is the eccentricity of the ellipse x^2/289 + y^2/64 = 1?

**A:** 15/17. c = 15 and a = 17, so e = c/a = 15/17.

### Flashcard 457 [Sequences]

**Q:** A student saves Birr 752 in month 1 and increases the saving by Birr 150 each month. How much does the student save in month 11 (in Birr)?

**A:** 2252. Arithmetic: 752+10 x 150 = 2252 Birr.

### Flashcard 458 [Trigonometry]

**Q:** A triangle has sides 5 and 8 with included angle 30 degrees. What is its area?

**A:** 10. Area = 1/2 x 5 x 8 x sin30 = 10.

### Flashcard 459 [Exp and Log]

**Q:** Solve log base 10 of (x - 6) = 2.

**A:** 106. x - 6 = 10^2 = 100, so x = 106.

### Flashcard 460 [Business Maths]

**Q:** A trader buys goods for Birr 1000 and sells them at a 25% profit on cost. What is the selling price (in Birr)?

**A:** 1250. 1000 x (1+25/100) = 1250 Birr.

### Flashcard 461 [Transformations]

**Q:** The point (0, -4) is enlarged from the origin with scale factor -2. What is its image?

**A:** (0, 8). Multiply coordinates by -2: (0, 8).

### Flashcard 462 [Functions]

**Q:** What is the discriminant of 4x^2 + 9x - 6 = 0?

**A:** 177. D = b^2-4ac = 9^2-4(4)(-6) = 177.

### Flashcard 463 [Statistics]

**Q:** What is the median of the data 24, 58, 28, 14, 24, 5, 11?

**A:** 24. Sorted data middle (4th) value is 24.

### Flashcard 464 [Algebra]

**Q:** A student asks: simplify sqrt(48) in the form m sqrt(3). What is m?

**A:** 4. sqrt(48) = sqrt(16 x 3) = 4 sqrt(3), so m = 4.

### Flashcard 465 [Linear Programming]

**Q:** A workshop makes at most 15 items per day in total. Item A gives Birr 800 profit each and item B gives Birr 400 profit each, with no other limits except non-negative production. What is the maximum daily profit (in Birr)?

**A:** 12000. Make only the higher-profit item: 15 x 800 = 12000 Birr.

### Flashcard 466 [Probability]

**Q:** A student asks: events A and B are independent with P(A) = 1/5 and P(B) = 4/5. What is P(A and B)?

**A:** 4/25. Independent: P(A and B) = 1/5 x 4/5 = 4/25.

### Flashcard 467 [Algebra]

**Q:** A bus travels 133 km in 2 hours, then 40 km in 4 hours. What is its average speed for the whole journey (in km/h)?

**A:** 173/6. Average speed = total distance/total time = 173/6 = 173/6 km/h.

### Flashcard 468 [Business Maths]

**Q:** An item marked Birr 1000 is sold at a 20% discount. What is the selling price (in Birr)?

**A:** 800. 1000 x (1-20/100) = 800 Birr.

### Flashcard 469 [Functions]

**Q:** If f(x) = 3x^2 + 9, what is f(-2)?

**A:** 21. f(-2) = 3(-2)^2 + 9 = 21.

### Flashcard 470 [Trigonometry]

**Q:** What is the exact value of sin(810 degrees)?

**A:** 1. 810 degrees is the same direction as 90 degrees; sin(90 degrees) = 1.

### Flashcard 471 [Functions]

**Q:** If f(x) = 6x - 5 and g(x) = 5x + 4, what is (f o g)(1)?

**A:** 49. g(1) = 9, then f(9) = 49.

### Flashcard 472 [Calculus]

**Q:** Find the indefinite integral of (6x + 2) dx.

**A:** 3x^2 + 2x + C. Integrate term by term: 3x^2 + 2x + C.

### Flashcard 473 [Exp and Log]

**Q:** log(10) + log(8) equals log of what number?

**A:** 80. log m + log n = log(mn), so log(10)+log(8) = log(80).

### Flashcard 474 [Statistics]

**Q:** What is the mean of the numbers 11, 27, 14, 19, 9?

**A:** 16. Sum is 80; mean = 80/5 = 16.

### Flashcard 475 [Sequences]

**Q:** A geometric sequence has first term 12 and common ratio -2. What is term 6?

**A:** -384. an = a1 r^(n-1) = 12 x -2^5 = -384.

### Flashcard 476 [Calculus]

**Q:** Try this practice item: a rectangle has perimeter 24 cm. What is its maximum possible area (in cm^2)?

**A:** 36. Maximum when it is a square of side 6 cm, area 6^2 = 36 cm^2.

### Flashcard 477 [Matrices]

**Q:** What is the determinant of the matrix [[5, 6], [-7, 7]]?

**A:** 77. det = (5)(7) - (6)(-7) = 77.

### Flashcard 478 [Matrices]

**Q:** In a matrix product AB, one row of A is (3, 4, -1) and the matching column of B is (3, 9, 3). What is the corresponding entry of AB?

**A:** 42. Dot the row with the column: 3(3)+4(9)- 1(3) = 42.

### Flashcard 479 [Calculus]

**Q:** Find the limit as x approaches 5 of (x^2 - 12x + 35)/(x - 5).

**A:** -2. Factor numerator as (x - 5)(x - 7), cancel, substitute x=5: -2.

### Flashcard 480 [Sequences]

**Q:** A sequence is defined by a1 = 2 and an = 3a(n-1) + 2. What is a5?

**A:** 242. Terms: 2, 8, 26, 80, 242, so a5 = 242.

### Flashcard 481 [Probability]

**Q:** Two fair dice are thrown. What is the probability that the sum is 6?

**A:** 5/36. There are 5 favourable pairs out of 36, so P = 5/36 = 5/36.

### Flashcard 482 [Vectors]

**Q:** What is the dot product of vectors (2, 1) and (6, 2)?

**A:** 14. 2(6) + 1(2) = 14.

### Flashcard 483 [Algebra]

**Q:** Solve the inequality -4x + 1 > -11.

**A:** x < 3. Isolate x; dividing by a negative flips the sign: x < 3.

### Flashcard 484 [Trigonometry]

**Q:** In a class test, what is the period, in degrees, of y = 7 sin(3x)?

**A:** 120. Period = 360/3 = 120 degrees.

### Flashcard 485 [Calculus]

**Q:** Evaluate the definite integral of 1x^2 from x = 0 to x = 2.

**A:** 8/3. Antiderivative is 1x^3/3; evaluating 0 to 2 gives 8/3.

### Flashcard 486 [Business Maths]

**Q:** What is the simple interest on Birr 8000 at 8% per year for 4 years (in Birr)?

**A:** 2560. I = Prt = 8000 x 8/100 x 4 = 2560 Birr.

### Flashcard 487 [Calculus]

**Q:** Find the limit as x approaches infinity of (10x^2 + 6x)/(2x^2 - 3x).

**A:** 5. Equal degrees: limit is leading ratio 10/2 = 5.

### Flashcard 488 [Algebra]

**Q:** What is the remainder when P(x) = 4x^3 + 7x - 8 is divided by (x - 4)?

**A:** 276. Remainder theorem: remainder is P(4) = 276.

### Flashcard 489 [Sequences]

**Q:** Find the sum of the first 20 terms of the arithmetic sequence with first term 17 and common difference 5.

**A:** 1290. an = 112, so Sn = 20/2 x (17+112) = 1290.

### Flashcard 490 [Calculus]

**Q:** Find the limit as x approaches 2 of (3x^2 - 5x - 5).

**A:** -3. Substitute x = 2: 3(2)^2 - 5(2) - 5 = -3.

### Flashcard 491 [Functions]

**Q:** If f(x) = 4x - 5, what is f^-1(31)?

**A:** 9. Solve 4x - 5 = 31, giving x = 9.

### Flashcard 492 [Sequences]

**Q:** Evaluate the sum of (7k + 5) for k = 1 to 20.

**A:** 1570. 7 x 20(21)/2 + 5 x 20 = 1570.

### Flashcard 493 [Calculus]

**Q:** Find the slope of the tangent to y = 5x^3 + 3x at x = 4.

**A:** 243. y' = 15x^2 + 3; at x=4, slope = 243.

### Flashcard 494 [Algebra]

**Q:** Solve |x + 2| = 12.

**A:** x = 10 or x = -14. x + 2 = 12 or x + 2 = -12, so x = 10 or x = -14.

### Flashcard 495 [Rational Functions]

**Q:** What is the domain of f(x) = 1/[(x + 3)(x - 6)]?

**A:** All real x except -3 and 6. Denominator is zero at x = -3 and x = 6, so exclude both.

### Flashcard 496 [Statistics]

**Q:** For the ordered data 9, 22, 28, 34, 36, 47, 52, 54, 55, using medians of the lower and upper halves as quartiles, what is the interquartile range?

**A:** 28. Q1 = 25 and Q3 = 53, so IQR = 28.

### Flashcard 497 [Trigonometry]

**Q:** Angle x is acute and sin x = 7/25. What is cos x?

**A:** 24/25. cos x = sqrt(1-(7/25)^2) = 24/25 (positive, acute).

### Flashcard 498 [Linear Programming]

**Q:** The feasible region has corner points (0,0), (6,0), (3,5), (0,3). What is the maximum value of Z = 7x + 9y?

**A:** 66. Z at corners is 0, 42, 66, 27; maximum is 66.

### Flashcard 499 [Exp and Log]

**Q:** A sample starts with 2000 units and halves every hour. How many units remain after 5 hours?

**A:** 62. After 5 halvings: 2000/2^5 = 62.

### Flashcard 500 [Linear Programming]

**Q:** The feasible region has corner points (2,6), (5,4), (9,3). What is the minimum value of Z = 2x + 6y?

**A:** 34. Z at corners is 40, 34, 36; minimum is 34.


---

## Part 3: Multiple Choice Questions (750)

### MCQ 1 [Calculus | Medium]

Differentiate y = 7 ln(7x).

A. 49/x
B. 1/(7x)
C. 7/x
D. 7x

**Answer: C** — Apply the standard derivative and chain rule to get 7/x.

### MCQ 2 [Sequences | Easy]

What is the positive geometric mean between 121 and 484?

A. 242
B. 239
C. 245
D. 248

**Answer: A** — sqrt(121 x 484) = sqrt(58564) = 242.

### MCQ 3 [Algebra | Medium]

Solve |x + 10| = 13.

A. x = 3 or x = 23
B. x = 3 or x = -21
C. x = 3 or x = -23
D. x = 23 or x = -23

**Answer: C** — x + 10 = 13 or x + 10 = -13, so x = 3 or x = -23.

### MCQ 4 [Calculus | Easy]

Find the limit as x approaches -4 of (2x^2 - x + 3).

A. 43
B. 39
C. 47
D. 35

**Answer: B** — Substitute x = -4: 2(-4)^2 - (-4) + 3 = 39.

### MCQ 5 [Statistics | Medium]

A data set has mean 100 and standard deviation 10. What is its coefficient of variation?

A. 15%
B. 20%
C. 10%
D. 5%

**Answer: C** — CV = SD/mean x 100% = 10/100 x 100% = 10%.

### MCQ 6 [Exp and Log | Medium]

A sample starts with 2000 units and halves every hour. How many units remain after 2 hours?

A. 625
B. 375
C. 750
D. 500

**Answer: D** — After 2 halvings: 2000/2^2 = 500.

### MCQ 7 [Matrices | Medium]

In a matrix product AB, one row of A is (6, -6, 5) and the matching column of B is (4, -6, 6). What is the corresponding entry of AB?

A. 106
B. 90
C. 98
D. 82

**Answer: B** — Dot the row with the column: 6(4)- 6(-6)+5(6) = 90.

### MCQ 8 [Calculus | Medium]

Find the area under the line y = 5x above the x-axis from x = 0 to x = 3.

A. 43/2
B. 45/2
C. 49/2
D. 47/2

**Answer: B** — Integral of 5x from 0 to 3 is 5x^2/2 evaluated = 45/2 square units.

### MCQ 9 [Business Maths | Easy]

A trader buys goods for Birr 1000 and sells them at a 30% profit on cost. What is the selling price (in Birr)?

A. 1300
B. 1500
C. 1200
D. 1400

**Answer: A** — 1000 x (1+30/100) = 1300 Birr.

### MCQ 10 [Coordinate Geometry | Easy]

What is the midpoint of the segment joining (-4, -6) and (8, -2)?

A. (3, -4)
B. (1, -5)
C. (2, -3)
D. (2, -4)

**Answer: D** — Average the coordinates: ((-4+8)/2, (-6- 2)/2) = (2, -4).

### MCQ 11 [Linear Programming | Medium]

The feasible region has corner points (6,5), (7,2), (14,8). What is the minimum value of Z = 2x + 5y?

A. 19
B. 34
C. 24
D. 29

**Answer: C** — Z at corners is 37, 24, 68; minimum is 24.

### MCQ 12 [Algebra | Medium]

In a class, 15 students study Biology, 26 study Chemistry and 11 study both. How many study at least one of the two subjects?

A. 41
B. 19
C. 52
D. 30

**Answer: D** — n(A union B) = 15+26-11 = 30.

### MCQ 13 [Sequences | Medium]

A student saves Birr 735 in month 1 and increases the saving by Birr 50 each month. How much does the student save in month 17 (in Birr)?

A. 1485
B. 1585
C. 1535
D. 1635

**Answer: C** — Arithmetic: 735+16 x 50 = 1535 Birr.

### MCQ 14 [Matrices | Hard]

For A = [[3, -6], [6, 2]], what is the top-left entry of A^-1?

A. 3/23
B. 2/21
C. 1/21
D. 1/22

**Answer: C** — det(A) = 42; top-left entry of inverse is d/det = 2/42 = 1/21.

### MCQ 15 [Complex Numbers | Medium]

What is (-2 + 2i)(-1 + 6i)?

A. -10 - 14i
B. 14 - 14i
C. -10 + 14i
D. -8 - 14i

**Answer: A** — Expand using i^2=-1: real -2(-1)-2(6)=-10, imaginary -2(6)+2(-1)=-14.

### MCQ 16 [Coordinate Geometry | Hard]

What is the eccentricity of the ellipse x^2/25 + y^2/9 = 1?

A. 2/3
B. 4/5
C. 6/7
D. 1

**Answer: B** — c = 4 and a = 5, so e = c/a = 4/5.

### MCQ 17 [Calculus | Easy]

If f(x) = 4x^3 - 6x^2 + 11x, what is f'(x)?

A. 12x^2 - 12x
B. 12x^2 - 6x
C. 12x^3 - 12x
D. 4x^2 - 12x

**Answer: A** — Power rule term by term gives 12x^2 - 12x.

### MCQ 18 [Algebra | Hard]

Worker A alone finishes a job in 6 hours and worker B alone in 3 hours. Working together, how many hours do they take?

A. 1
B. 4
C. 3
D. 2

**Answer: D** — Combined rate = 1/6+1/3; time = 1/(that rate) = 2 hours.

### MCQ 19 [Calculus | Medium]

A particle moves so its position is s(t) = 7t^2 + 10t metres. What is its velocity at t = 3 seconds (in m/s)?

A. 57
B. 47
C. 62
D. 52

**Answer: D** — v(t) = s'(t) = 14t + 10; v(3) = 52 m/s.

### MCQ 20 [Vectors | Easy]

What is the magnitude of the vector (-9, 12)?

A. 19
B. 17
C. 13
D. 15

**Answer: D** — sqrt(-9^2+12^2) = sqrt(225) = 15.

### MCQ 21 [Functions | Medium]

If f(x) = 5x + 4, what is f^-1(-16)?

A. -2
B. -6
C. -4
D. 0

**Answer: C** — Solve 5x + 4 = -16, giving x = -4.

### MCQ 22 [Algebra | Medium]

Solve the inequality -2x + 18 > 14.

A. x > -2
B. x < -2
C. x > 2
D. x < 2

**Answer: D** — Isolate x; dividing by a negative flips the sign: x < 2.

### MCQ 23 [Probability | Hard]

What is the coefficient of x^2 in the expansion of (1 + 3x)^6?

A. 157
B. 179
C. 135
D. 113

**Answer: C** — Coefficient = 6C2 x 3^2 = 15 x 9 = 135.

### MCQ 24 [Vectors | Medium]

Vectors (7, 1) and (2, k) are perpendicular. What is k?

A. -16
B. -14
C. -12
D. -10

**Answer: B** — Dot product zero: 7(2) + 1k = 0, so k = -14.

### MCQ 25 [Exp and Log | Easy]

What is log base 3 of 27?

A. 3
B. 2
C. 4
D. 5

**Answer: A** — 3^3 = 27, so log base 3 of 27 is 3.

### MCQ 26 [Calculus | Easy]

Find the indefinite integral of (8x + 6) dx.

A. 4x^2 + 6x + C
B. 4x + 6x + C
C. 4x^2 + 6 + C
D. 8x^2 + 6x + C

**Answer: A** — Integrate term by term: 4x^2 + 6x + C.

### MCQ 27 [Calculus | Hard]

The function f(x) = 8x - 5 for x not equal to 6, and f(6) = k, is continuous at x = 6. What is k?

A. 59
B. 35
C. 51
D. 43

**Answer: D** — Continuity needs k = limit = 8(6) - 5 = 43.

### MCQ 28 [Exp and Log | Easy]

log(2) + log(2) equals log of what number?

A. 2
B. 4
C. 8
D. 6

**Answer: B** — log m + log n = log(mn), so log(2)+log(2) = log(4).

### MCQ 29 [Statistics | Easy]

What is the median of the data 43, 30, 39, 52, 40, 46, 42?

A. 43
B. 40
C. 46
D. 42

**Answer: D** — Sorted data middle (4th) value is 42.

### MCQ 30 [Matrices | Hard]

What is the area of the triangle with vertices (-4,4), (-1,4) and (-4,17)?

A. 43/2
B. 41/2
C. 37/2
D. 39/2

**Answer: D** — Base 3 and height 13 (or determinant formula): area = 1/2 x 3 x 13 = 39/2.

### MCQ 31 [Business Maths | Easy]

What is the simple interest on Birr 2000 at 12% per year for 5 years (in Birr)?

A. 1300
B. 1100
C. 1200
D. 1400

**Answer: C** — I = Prt = 2000 x 12/100 x 5 = 1200 Birr.

### MCQ 32 [Matrices | Easy]

What is the determinant of the matrix [[-8, 4], [1, 0]]?

A. -10
B. 8
C. 2
D. -4

**Answer: D** — det = (-8)(0) - (4)(1) = -4.

### MCQ 33 [Trigonometry | Medium]

A circle has radius 6 cm. Using pi = 3.14, what is the arc length for a central angle of 60 degrees (in cm)?

A. 6.28
B. 9.28
C. 12.28
D. 3.28

**Answer: A** — Arc = 60/360 x 2 x 3.14 x 6 = 6.28 cm.

### MCQ 34 [Linear Programming | Medium]

The feasible region has corner points (0,0), (4,0), (2,5), (0,5). What is the maximum value of Z = 3x + 5y?

A. 41
B. 26
C. 36
D. 31

**Answer: D** — Z at corners is 0, 12, 31, 25; maximum is 31.

### MCQ 35 [Business Maths | Medium]

A machine worth Birr 50000 depreciates by 20% of its value each year. What is its value after 2 years (in Birr)?

A. 32000
B. 34500
C. 37000
D. 29500

**Answer: A** — 50000 x (1-20/100)^2 = 32000 Birr.

### MCQ 36 [Calculus | Medium]

Evaluate the definite integral of 1x^1 from x = 0 to x = 3.

A. 9/2
B. 11/2
C. 13/2
D. 7/2

**Answer: A** — Antiderivative is 1x^2/2; evaluating 0 to 3 gives 9/2.

### MCQ 37 [Sequences | Medium]

A sequence is defined by a1 = 2 and an = 3a(n-1) + 5. What is a6?

A. 1091
B. 1272
C. 1453
D. 910

**Answer: A** — Terms: 2, 11, 38, 119, 362, 1091, so a6 = 1091.

### MCQ 38 [Calculus | Medium]

If f(x) = 1x^3 - 6x^2, find f''(-1).

A. -12
B. -18
C. -24
D. -6

**Answer: B** — f''(x) = 6x - 12, so f''(-1) = -18.

### MCQ 39 [Linear Programming | Medium]

For the constraint 3x + 2y <= 41 with x = 6, what is the largest allowed value of y?

A. 25/2
B. 21/2
C. 27/2
D. 23/2

**Answer: D** — 2y <= 41-3(6) = 23, so y <= 23/2.

### MCQ 40 [Functions | Medium]

For the equation x^2 - 5x - 36 = 0, what is the larger root?

A. 12
B. 9
C. 6
D. 15

**Answer: B** — Factor as (x + 4)(x - 9)=0; roots are -4 and 9, so larger root is 9.

### MCQ 41 [Sequences | Medium]

Find the sum of the first 6 terms of the geometric sequence with first term 17 and common ratio 2.

A. 1343
B. 1615
C. 799
D. 1071

**Answer: D** — Sn = a1(r^n-1)/(r-1) = 17(2^6-1)/1 = 1071.

### MCQ 42 [Statistics | Hard]

For the ordered data 10, 18, 41, 42, 52, 60, 72, 74, 75, using medians of the lower and upper halves as quartiles, what is the interquartile range?

A. 91/2
B. 89/2
C. 85/2
D. 87/2

**Answer: D** — Q1 = 59/2 and Q3 = 73, so IQR = 87/2.

### MCQ 43 [Calculus | Hard]

For f(x) = 2x^3 - 9x^2 - 108x, one stationary point has x-coordinate -3. What is the x-coordinate of the other stationary point?

A. 6
B. -3
C. 8
D. -6

**Answer: A** — f'(x) = 6(x + 3)(x - 6), so stationary x values are -3 and 6.

### MCQ 44 [Sequences | Easy]

An arithmetic sequence has first term 5 and common difference 7. What is term 30?

A. 222
B. 208
C. 201
D. 215

**Answer: B** — an = a1+(n-1)d = 5+29(7) = 208.

### MCQ 45 [Calculus | Medium]

Differentiate y = (6x + 5)^3 with respect to x.

A. 18(6x + 5)^2
B. 3(6x + 5)^2
C. 18(6x + 5)^3
D. 6(6x + 5)^2

**Answer: A** — Chain rule: 3(6x + 5)^2 x 6 = 18(6x + 5)^2.

### MCQ 46 [Probability | Medium]

Events A and B are independent with P(A) = 1 and P(B) = 2/5. What is P(A and B)?

A. 1/3
B. 3/5
C. 2/5
D. 4/7

**Answer: C** — Independent: P(A and B) = 1 x 2/5 = 2/5.

### MCQ 47 [Algebra | Medium]

What is the remainder when P(x) = 3x^3 - 3x - 5 is divided by (x + 1)?

A. -5
B. -11
C. 7
D. 1

**Answer: A** — Remainder theorem: remainder is P(-1) = -5.

### MCQ 48 [Statistics | Easy]

What is the mean of the numbers 8, 4, 22, 25, 4?

A. 73/5
B. 63/5
C. 68/5
D. 58/5

**Answer: B** — Sum is 63; mean = 63/5 = 63/5.

### MCQ 49 [Probability | Medium]

P(A) = 2/5, P(B) = 3/5 and P(A and B) = 1/5. What is P(A or B)?

A. 4/5
B. 1
C. 6/7
D. 2/3

**Answer: A** — P(A or B) = 2/5+3/5-1/5 = 4/5.

### MCQ 50 [Sequences | Medium]

Find the sum of the first 15 terms of the arithmetic sequence with first term 17 and common difference 6.

A. 885
B. 900
C. 915
D. 870

**Answer: A** — an = 101, so Sn = 15/2 x (17+101) = 885.

### MCQ 51 [Business Maths | Hard]

A saver deposits Birr 2000 at the end of each year for 3 years into an account paying 10% compounded annually. How much is in the account at the end of year 3 (in Birr, nearest Birr)?

A. 6220
B. 7020
C. 6620
D. 7420

**Answer: C** — Ordinary annuity future value formula gives about 6620 Birr.

### MCQ 52 [Business Maths | Easy]

A price changes from Birr 800 to Birr 480. What is the percentage decrease?

A. 45%
B. 50%
C. 40%
D. 35%

**Answer: C** — Change 320 on original 800: 320/800 x 100% = 40%.

### MCQ 53 [Logic and Proof | Medium]

What is the contrapositive of: If a number is divisible by 4, then it is even?

A. If it is even then a number is divisible by 4
B. If a number is divisible by 4 is false then it is even is false
C. If it is even is false then a number is divisible by 4 is false
D. If it is even is false then a number is divisible by 4 is true

**Answer: C** — Contrapositive negates and swaps: (not q) -> (not p), logically equal to the original.

### MCQ 54 [Matrices | Medium]

Solve the system 6x + 1y = 38 and 6x - 3y = 54. What is y?

A. -6
B. -4
C. 0
D. -2

**Answer: B** — Solving simultaneously gives x = 7, y = -4, so y = -4.

### MCQ 55 [Algebra | Easy]

Simplify 5^6 / 5^1.

A. 5207
B. 4166
C. 3125
D. 2084

**Answer: C** — Subtract exponents: 5^(6-1) = 5^5 = 3125.

### MCQ 56 [Probability | Medium]

A committee of 5 students is chosen from 9 students. How many different committees are possible?

A. 126
B. 111
C. 141
D. 156

**Answer: A** — Order does not matter: 9C5 = 126.

### MCQ 57 [Business Maths | Medium]

A machine costs Birr 50000. A buyer pays 25% down payment, then 12 monthly payments of Birr 4000. What is the total amount paid (in Birr)?

A. 68500
B. 56500
C. 60500
D. 64500

**Answer: C** — Down payment 12500 + 12 x 4000 = 60500 Birr.

### MCQ 58 [Trigonometry | Medium]

What is the period, in degrees, of y = 3 sin(2x)?

A. 210
B. 150
C. 180
D. 240

**Answer: C** — Period = 360/2 = 180 degrees.

### MCQ 59 [Algebra | Medium]

A bus travels 43 km in 2 hours, then 98 km in 2 hours. What is its average speed for the whole journey (in km/h)?

A. 149/4
B. 137/4
C. 145/4
D. 141/4

**Answer: D** — Average speed = total distance/total time = 141/4 = 141/4 km/h.

### MCQ 60 [Linear Programming | Hard]

A workshop makes at most 22 items per day in total. Item A gives Birr 400 profit each and item B gives Birr 300 profit each, with no other limits except non-negative production. What is the maximum daily profit (in Birr)?

A. 10000
B. 8200
C. 8800
D. 9400

**Answer: C** — Make only the higher-profit item: 22 x 400 = 8800 Birr.

### MCQ 61 [Statistics | Medium]

A distribution has mean 40, median 16 and standard deviation 10. What is Pearson's coefficient of skewness 3(mean-median)/SD?

A. 41/5
B. 46/5
C. 36/5
D. 31/5

**Answer: C** — 3(40-16)/10 = 36/5.

### MCQ 62 [Calculus | Hard]

If f(x) = 8x(x^2 + 6), what is f'(x)?

A. 24x^2 + 6
B. 8x^2 + 48
C. 16x^2 + 48
D. 24x^2 + 48

**Answer: D** — Expand to 8x^3 + 48x, then differentiate: 24x^2 + 48.

### MCQ 63 [Statistics | Easy]

What is the mode of the data 16, 20, 25, 18, 39?

A. 20
B. 16
C. 25
D. 39

**Answer: A** — 20 occurs twice, more often than any other value.

### MCQ 64 [Calculus | Medium]

Find the limit as x approaches infinity of (6x^2 + 4x)/(7x^2 + 9x).

A. 3/4
B. 6/7
C. 8/9
D. 1

**Answer: B** — Equal degrees: limit is leading ratio 6/7 = 6/7.

### MCQ 65 [Algebra | Easy]

Simplify sqrt(125) in the form m sqrt(5). What is m?

A. 9
B. 5
C. 3
D. 7

**Answer: B** — sqrt(125) = sqrt(25 x 5) = 5 sqrt(5), so m = 5.

### MCQ 66 [Functions | Easy]

If f(x) = 4x^2 + 7x - 4, what is f(6)?

A. 192
B. 187
C. 177
D. 182

**Answer: D** — f(6) = 4(6)^2 + 7(6) - 4 = 182.

### MCQ 67 [Probability | Hard]

A bag has 6 red and 7 blue balls. Two balls are drawn without replacement. What is the probability both are red?

A. 3/13
B. 1/4
C. 5/26
D. 5/27

**Answer: C** — P = 6/13 x 5/12 = 5/26.

### MCQ 68 [Sequences | Medium]

Find the sum to infinity of the geometric series with first term 90 and common ratio 1/4.

A. 120
B. 156
C. 102
D. 138

**Answer: A** — S = a1/(1-r) = 90/(1-(1/4)) = 120.

### MCQ 69 [Functions | Easy]

What is the discriminant of 1x^2 - 3x - 6 = 0?

A. 41
B. 33
C. 49
D. 25

**Answer: B** — D = b^2-4ac = -3^2-4(1)(-6) = 33.

### MCQ 70 [Trigonometry | Medium]

Angle x is acute and sin x = 7/25. What is cos x?

A. 24/25
B. 26/27
C. 12/13
D. 1

**Answer: A** — cos x = sqrt(1-(7/25)^2) = 24/25 (positive, acute).

### MCQ 71 [Statistics | Hard]

Grouped data has midpoint 10 frequency 3; midpoint 20 frequency 5; midpoint 30 frequency 3; midpoint 40 frequency 3. What is the estimated mean?

A. 170/7
B. 163/7
C. 184/7
D. 177/7

**Answer: A** — Mean = sum(fx)/sum(f) = 340/14 = 170/7.

### MCQ 72 [Business Maths | Easy]

An item marked Birr 1200 is sold at a 25% discount. What is the selling price (in Birr)?

A. 900
B. 1140
C. 1020
D. 780

**Answer: A** — 1200 x (1-25/100) = 900 Birr.

### MCQ 73 [Probability | Medium]

In how many ways can 2 distinct prizes be awarded to 9 students if no student gets more than one prize?

A. 62
B. 72
C. 92
D. 82

**Answer: B** — Order matters: 9P2 = 72.

### MCQ 74 [Business Maths | Medium]

Birr 5000 is invested at 10% per year compounded annually. What is the amount after 3 years (in Birr)?

A. 6655
B. 7655
C. 7155
D. 6155

**Answer: A** — A = 5000(1+10/100)^3 = 6655 Birr.

### MCQ 75 [Calculus | Hard]

A rectangle has perimeter 96 cm. What is its maximum possible area (in cm^2)?

A. 600
B. 552
C. 624
D. 576

**Answer: D** — Maximum when it is a square of side 24 cm, area 24^2 = 576 cm^2.

### MCQ 76 [Calculus | Medium]

Find the slope of the tangent to y = 4x^3 - x at x = 4.

A. 191
B. 203
C. 185
D. 197

**Answer: A** — y' = 12x^2 - 1; at x=4, slope = 191.

### MCQ 77 [Business Maths | Medium]

A business has fixed costs of Birr 9000. Each unit sells for Birr 500 and costs Birr 300 to make. How many units must be sold to break even?

A. 45
B. 55
C. 65
D. 35

**Answer: A** — Break-even = 9000/(500-300) = 45 units.

### MCQ 78 [Trigonometry | Medium]

In a triangle, sides a = 7 and b = 8 include a 90 degree angle. What is c^2, where c is the opposite side?

A. 113
B. 123
C. 103
D. 133

**Answer: A** — Cosine rule: c^2 = 7^2+8^2-2(7)(8)cos90 = 113.

### MCQ 79 [Coordinate Geometry | Easy]

What is the slope of the line through (1, -6) and (-1, 3)?

A. -7/2
B. -9/2
C. -5/2
D. -11/2

**Answer: B** — Slope = (3--6)/(-1-1) = 9/-2 = -9/2.

### MCQ 80 [Statistics | Medium]

A school of 800 students has 4 equal grade groups. In a stratified sample of 120 students, how many are taken from each grade group?

A. 35
B. 30
C. 25
D. 40

**Answer: B** — Equal strata share equally: 120/4 = 30 per group.

### MCQ 81 [Statistics | Medium]

What is the population standard deviation of the two values 12 and 16?

A. 4
B. 0
C. 6
D. 2

**Answer: D** — Mean is 14, deviations are +/-2, so SD = 2.

### MCQ 82 [Exp and Log | Medium]

Solve log base 3 of (x - 3) = 3.

A. 33
B. 36
C. 27
D. 30

**Answer: D** — x - 3 = 3^3 = 27, so x = 30.

### MCQ 83 [Exp and Log | Medium]

Solve 5^(4x) = 390625.

A. 1
B. 4
C. 2
D. 3

**Answer: C** — Write RHS as 5^8; equate exponents 4x = 8, so x = 2.

### MCQ 84 [Calculus | Medium]

Find the limit as x approaches -1 of (x^2 + 5x + 4)/(x + 1).

A. 3
B. 5
C. 7
D. 1

**Answer: A** — Factor numerator as (x + 1)(x + 4), cancel, substitute x=-1: 3.

### MCQ 85 [Probability | Easy]

A bag has 4 red balls and 7 blue balls. One ball is drawn at random. What is the probability it is red?

A. 5/11
B. 6/13
C. 4/11
D. 1/3

**Answer: C** — P(red) = 4/11 = 4/11.

### MCQ 86 [Geometry | Medium]

Using pi = 22/7, what is the volume of a cone of radius 3 cm and height 4 cm (in cm^3)?

A. 48
B. 58
C. 38
D. 28

**Answer: C** — Volume = 1/3 pi r^2 h = 1/3 x 22/7 x 3^2 x 4 = 38 cm^3.

### MCQ 87 [Vectors | Easy]

What is the sum of vectors (6, -6) and (-4, -1)?

A. (2, -7)
B. (4, -7)
C. (10, -5)
D. (2, -9)

**Answer: A** — Add components: (6- 4, -6- 1) = (2, -7).

### MCQ 88 [Functions | Medium]

If f(x) = 3x - 4 and g(x) = 6x + 7, what is (f o g)(2)?

A. 53
B. 50
C. 56
D. 59

**Answer: A** — g(2) = 19, then f(19) = 53.

### MCQ 89 [Trigonometry | Easy]

What is the exact value of tan(0 degrees)?

A. sqrt(3)
B. 1/2
C. 0
D. 1/sqrt(3)

**Answer: C** — 0 degrees is the same direction as 0 degrees; tan(0 degrees) = 0.

### MCQ 90 [Sequences | Easy]

A geometric sequence has first term 6 and common ratio 2. What is term 7?

A. 576
B. 480
C. 384
D. 288

**Answer: C** — an = a1 r^(n-1) = 6 x 2^6 = 384.

### MCQ 91 [Sequences | Medium]

Evaluate the sum of (7k + 3) for k = 1 to 30.

A. 3135
B. 3765
C. 3345
D. 3555

**Answer: C** — 7 x 30(31)/2 + 3 x 30 = 3345.

### MCQ 92 [Rational Functions | Medium]

What is the domain of f(x) = 1/[(x - 4)(x - 9)]?

A. All real x except -4 and -9
B. All real x except 4 and -9
C. All real x except -4 and 9
D. All real x except 4 and 9

**Answer: D** — Denominator is zero at x = 4 and x = 9, so exclude both.

### MCQ 93 [Calculus | Medium]

Find the limit as x approaches 0 of sin(11x)/sin(6x) (x in radians).

A. 13/8
B. 2
C. 11/6
D. 11/7

**Answer: C** — Use sin(kx)/x -> k, so the limit is 11/6 = 11/6.

### MCQ 94 [Transformations | Medium]

The point (12, 1) is enlarged from the origin with scale factor 3. What is its image?

A. (36, -3)
B. (-36, 3)
C. (3, 36)
D. (36, 3)

**Answer: D** — Multiply coordinates by 3: (36, 3).

### MCQ 95 [Probability | Medium]

Two fair dice are thrown. What is the probability that the sum is 6?

A. 5/36
B. 1/6
C. 5/37
D. 7/38

**Answer: A** — There are 5 favourable pairs out of 36, so P = 5/36 = 5/36.

### MCQ 96 [Functions | Medium]

What is the range of f(x) = 1(x + 4)^2 + 7?

A. y >= -4
B. y <= -4
C. y <= 7
D. y >= 7

**Answer: D** — Minimum value is 7 at x = -4 and parabola opens upward, so y >= 7.

### MCQ 97 [Coordinate Geometry | Medium]

What is the centre of the circle (x - 4)^2 + (y + 1)^2 = 100?

A. (4, 1)
B. (4, -1)
C. (-1, 4)
D. (-4, -1)

**Answer: B** — Compare with (x-h)^2+(y-k)^2=r^2: centre is (4, -1).

### MCQ 98 [Statistics | Medium]

What is the population variance of the data 4, 7, 10?

A. 14
B. 10
C. 2
D. 6

**Answer: D** — Mean is 7; variance = (3^2+0+3^2)/3 = 6.

### MCQ 99 [Vectors | Easy]

What is the dot product of vectors (-7, -1) and (3, -8)?

A. -13
B. -6
C. -20
D. 1

**Answer: A** — -7(3) + -1(-8) = -13.

### MCQ 100 [Sequences | Easy]

In a class test, an arithmetic sequence has first term 25 and common difference 7. What is term 20?

A. 151
B. 158
C. 172
D. 165

**Answer: B** — an = a1+(n-1)d = 25+19(7) = 158.

### MCQ 101 [Sequences | Easy]

What is the arithmetic mean between 33 and 159?

A. 106
B. 91
C. 101
D. 96

**Answer: D** — (33+159)/2 = 96.

### MCQ 102 [Calculus | Medium]

In a class test, a particle moves so its position is s(t) = 7t^2 + 8t metres. What is its velocity at t = 8 seconds (in m/s)?

A. 120
B. 125
C. 115
D. 130

**Answer: A** — v(t) = s'(t) = 14t + 8; v(8) = 120 m/s.

### MCQ 103 [Statistics | Easy]

What is the range of the data 16, 23, 27, 24, 39?

A. 23
B. 29
C. 26
D. 20

**Answer: A** — Range = maximum - minimum = 39 - 16 = 23.

### MCQ 104 [Coordinate Geometry | Easy]

In a class test, what is the slope of the line through (-5, 2) and (-8, -6)?

A. 8/3
B. 11/3
C. 14/3
D. 5/3

**Answer: A** — Slope = (-6-2)/(-8--5) = -8/-3 = 8/3.

### MCQ 105 [Algebra | Easy]

Simplify 3^7 / 3^4.

A. 45
B. 18
C. 27
D. 36

**Answer: C** — Subtract exponents: 3^(7-4) = 3^3 = 27.

### MCQ 106 [Statistics | Medium]

A data set has mean 200 and standard deviation 20. What is its coefficient of variation?

A. 5%
B. 10%
C. 20%
D. 15%

**Answer: B** — CV = SD/mean x 100% = 20/200 x 100% = 10%.

### MCQ 107 [Vectors | Easy]

In a class test, what is the magnitude of the vector (3, 4)?

A. 3
B. 7
C. 9
D. 5

**Answer: D** — sqrt(3^2+4^2) = sqrt(25) = 5.

### MCQ 108 [Functions | Medium]

If f(x) = 6x  and g(x) = 2x + 7, what is (f o g)(-2)?

A. 12
B. 30
C. 18
D. 24

**Answer: C** — g(-2) = 3, then f(3) = 18.

### MCQ 109 [Coordinate Geometry | Hard]

For the ellipse x^2/169 + y^2/144 = 1, what is the distance from the centre to each focus?

A. 9
B. 3
C. 5
D. 7

**Answer: C** — c^2 = a^2-b^2 = 169-144 = 25, so c = 5.

### MCQ 110 [Geometry | Medium]

Two similar triangles have side ratio 1:3. The smaller has area 33 cm^2. What is the area of the larger (in cm^2)?

A. 198
B. 396
C. 495
D. 297

**Answer: D** — Areas scale by k^2 = 9, so area = 33 x 9 = 297 cm^2.

### MCQ 111 [Probability | Easy]

In a class test, a bag has 2 red balls and 7 blue balls. One ball is drawn at random. What is the probability it is red?

A. 1/5
B. 4/11
C. 1/3
D. 2/9

**Answer: D** — P(red) = 2/9 = 2/9.

### MCQ 112 [Functions | Medium]

In a class test, what is the range of f(x) = 3(x + 3)^2 + 13?

A. y >= 13
B. y <= -3
C. y >= -3
D. y <= 13

**Answer: A** — Minimum value is 13 at x = -3 and parabola opens upward, so y >= 13.

### MCQ 113 [Statistics | Easy]

In a class test, what is the mean of the numbers 25, 26, 3, 26, 8?

A. 88/5
B. 83/5
C. 93/5
D. 98/5

**Answer: A** — Sum is 88; mean = 88/5 = 88/5.

### MCQ 114 [Probability | Medium]

In a class test, two fair dice are thrown. What is the probability that the sum is 8?

A. 1/6
B. 7/38
C. 5/36
D. 5/37

**Answer: C** — There are 5 favourable pairs out of 36, so P = 5/36 = 5/36.

### MCQ 115 [Algebra | Hard]

Worker A alone finishes a job in 3 hours and worker B alone in 6 hours. Working together, how many hours do they take?

A. 4
B. 3
C. 1
D. 2

**Answer: D** — Combined rate = 1/3+1/6; time = 1/(that rate) = 2 hours.

### MCQ 116 [Calculus | Medium]

Differentiate y = 9 ln(9x).

A. 1/(9x)
B. 9x
C. 81/x
D. 9/x

**Answer: D** — Apply the standard derivative and chain rule to get 9/x.

### MCQ 117 [Functions | Medium]

For the equation x^2 - 8x - 48 = 0, what is the larger root?

A. 15
B. 9
C. 12
D. 18

**Answer: C** — Factor as (x + 4)(x - 12)=0; roots are -4 and 12, so larger root is 12.

### MCQ 118 [Algebra | Medium]

What is the remainder when P(x) = 4x^3 + 3x + 9 is divided by (x )?

A. 3
B. 21
C. 15
D. 9

**Answer: D** — Remainder theorem: remainder is P(0) = 9.

### MCQ 119 [Statistics | Medium]

In a class test, a distribution has mean 10, median 50 and standard deviation 5. What is Pearson's coefficient of skewness 3(mean-median)/SD?

A. -22
B. -24
C. -25
D. -23

**Answer: B** — 3(10-50)/5 = -24.

### MCQ 120 [Matrices | Medium]

In a class test, in a matrix product AB, one row of A is (1, 1, 8) and the matching column of B is (7, 8, -5). What is the corresponding entry of AB?

A. -25
B. -9
C. -33
D. -17

**Answer: A** — Dot the row with the column: 1(7)+1(8)+8(-5) = -25.

### MCQ 121 [Sequences | Medium]

In a class test, find the sum to infinity of the geometric series with first term 12 and common ratio 1/4.

A. 18
B. 14
C. 20
D. 16

**Answer: D** — S = a1/(1-r) = 12/(1-(1/4)) = 16.

### MCQ 122 [Business Maths | Medium]

In a class test, a business has fixed costs of Birr 15000. Each unit sells for Birr 500 and costs Birr 300 to make. How many units must be sold to break even?

A. 65
B. 95
C. 85
D. 75

**Answer: D** — Break-even = 15000/(500-300) = 75 units.

### MCQ 123 [Algebra | Medium]

In a class test, solve the inequality -5x - 8 > 17.

A. x > 5
B. x > -5
C. x < 5
D. x < -5

**Answer: D** — Isolate x; dividing by a negative flips the sign: x < -5.

### MCQ 124 [Calculus | Hard]

In a class test, for f(x) = 4x^3 - 18x^2 - 120x, one stationary point has x-coordinate -2. What is the x-coordinate of the other stationary point?

A. 7
B. 5
C. -2
D. -5

**Answer: B** — f'(x) = 12(x + 2)(x - 5), so stationary x values are -2 and 5.

### MCQ 125 [Probability | Medium]

In a class test, in how many ways can 4 distinct prizes be awarded to 7 students if no student gets more than one prize?

A. 735
B. 1050
C. 840
D. 945

**Answer: C** — Order matters: 7P4 = 840.

### MCQ 126 [Coordinate Geometry | Medium]

In a class test, what is the centre of the circle (x + 4)^2 + (y + 2)^2 = 100?

A. (-2, -4)
B. (4, -2)
C. (-4, 2)
D. (-4, -2)

**Answer: D** — Compare with (x-h)^2+(y-k)^2=r^2: centre is (-4, -2).

### MCQ 127 [Calculus | Medium]

In a class test, if f(x) = 1x^3 - 2x^2, find f''(-3).

A. -22
B. -16
C. -28
D. -10

**Answer: A** — f''(x) = 6x - 4, so f''(-3) = -22.

### MCQ 128 [Business Maths | Easy]

In a class test, an item marked Birr 1200 is sold at a 15% discount. What is the selling price (in Birr)?

A. 1260
B. 1140
C. 900
D. 1020

**Answer: D** — 1200 x (1-15/100) = 1020 Birr.

### MCQ 129 [Calculus | Medium]

In a class test, find the area under the line y = 6x above the x-axis from x = 0 to x = 5.

A. 75
B. 94
C. 56
D. 113

**Answer: A** — Integral of 6x from 0 to 5 is 6x^2/2 evaluated = 75 square units.

### MCQ 130 [Rational Functions | Medium]

In a class test, what is the domain of f(x) = 1/[(x + 2)(x + 8)]?

A. All real x except -2 and -8
B. All real x except 2 and 8
C. All real x except 2 and -8
D. All real x except -2 and 8

**Answer: A** — Denominator is zero at x = -2 and x = -8, so exclude both.

### MCQ 131 [Complex Numbers | Medium]

What is (7 + 5i)(-5 - 2i)?

A. -25 + 39i
B. -23 - 39i
C. -45 - 39i
D. -25 - 39i

**Answer: D** — Expand using i^2=-1: real 7(-5)-5(-2)=-25, imaginary 7(-2)+5(-5)=-39.

### MCQ 132 [Coordinate Geometry | Easy]

In a class test, what is the midpoint of the segment joining (1, -6) and (-1, -18)?

A. (0, -11)
B. (-1, -13)
C. (1, -12)
D. (0, -12)

**Answer: D** — Average the coordinates: ((1- 1)/2, (-6- 18)/2) = (0, -12).

### MCQ 133 [Business Maths | Easy]

In a class test, what is the simple interest on Birr 10000 at 15% per year for 6 years (in Birr)?

A. 10000
B. 9500
C. 9000
D. 8500

**Answer: C** — I = Prt = 10000 x 15/100 x 6 = 9000 Birr.

### MCQ 134 [Matrices | Easy]

In a class test, what is the determinant of the matrix [[-7, 0], [-6, -3]]?

A. 21
B. 33
C. 15
D. 27

**Answer: A** — det = (-7)(-3) - (0)(-6) = 21.

### MCQ 135 [Exp and Log | Easy]

In a class test, what is log base 5 of 25?

A. 3
B. 2
C. 1
D. 4

**Answer: B** — 5^2 = 25, so log base 5 of 25 is 2.

### MCQ 136 [Sequences | Medium]

In a class test, A student saves Birr 406 in month 1 and increases the saving by Birr 200 each month. How much does the student save in month 14 (in Birr)?

A. 2806
B. 3006
C. 3206
D. 3406

**Answer: B** — Arithmetic: 406+13 x 200 = 3006 Birr.

### MCQ 137 [Trigonometry | Medium]

Angle x is acute and sin x = 9/15. What is cos x?

A. 2/3
B. 4/5
C. 1
D. 6/7

**Answer: B** — cos x = sqrt(1-(9/15)^2) = 12/15 (positive, acute).

### MCQ 138 [Sequences | Medium]

In a class test, find the sum of the first 20 terms of the arithmetic sequence with first term 20 and common difference 5.

A. 1330
B. 1370
C. 1390
D. 1350

**Answer: D** — an = 115, so Sn = 20/2 x (20+115) = 1350.

### MCQ 139 [Calculus | Medium]

In a class test, evaluate the definite integral of 1x^3 from x = 0 to x = 5.

A. 625/4
B. 633/4
C. 621/4
D. 629/4

**Answer: A** — Antiderivative is 1x^4/4; evaluating 0 to 5 gives 625/4.

### MCQ 140 [Linear Programming | Medium]

In a class test, The feasible region has corner points (4,9), (10,4), (12,3). What is the minimum value of Z = 6x + 3y?

A. 63
B. 51
C. 45
D. 57

**Answer: B** — Z at corners is 51, 72, 81; minimum is 51.

### MCQ 141 [Matrices | Medium]

In a class test, solve the system 2x + 1y = 11 and 6x - 2y = 38. What is y?

A. -1
B. 1
C. -3
D. 3

**Answer: A** — Solving simultaneously gives x = 6, y = -1, so y = -1.

### MCQ 142 [Exp and Log | Medium]

In a class test, solve 3^(2x) = 729.

A. 4
B. 5
C. 2
D. 3

**Answer: D** — Write RHS as 3^6; equate exponents 2x = 6, so x = 3.

### MCQ 143 [Calculus | Medium]

In a class test, differentiate y = (3x - 4)^4 with respect to x.

A. 3(3x - 4)^3
B. 4(3x - 4)^3
C. 12(3x - 4)^4
D. 12(3x - 4)^3

**Answer: D** — Chain rule: 4(3x - 4)^3 x 3 = 12(3x - 4)^3.

### MCQ 144 [Probability | Medium]

Events A and B are independent with P(A) = 2/5 and P(B) = 3/10. What is P(A and B)?

A. 4/25
B. 3/25
C. 5/27
D. 3/26

**Answer: B** — Independent: P(A and B) = 2/5 x 3/10 = 3/25.

### MCQ 145 [Statistics | Medium]

In a class test, a school of 800 students has 4 equal grade groups. In a stratified sample of 80 students, how many are taken from each grade group?

A. 30
B. 20
C. 25
D. 15

**Answer: B** — Equal strata share equally: 80/4 = 20 per group.

### MCQ 146 [Calculus | Medium]

Find the slope of the tangent to y = 5x^3 + 3x at x = -3.

A. 150
B. 144
C. 132
D. 138

**Answer: D** — y' = 15x^2 + 3; at x=-3, slope = 138.

### MCQ 147 [Business Maths | Medium]

In a class test, a machine worth Birr 20000 depreciates by 10% of its value each year. What is its value after 2 years (in Birr)?

A. 18200
B. 16200
C. 15200
D. 17200

**Answer: B** — 20000 x (1-10/100)^2 = 16200 Birr.

### MCQ 148 [Statistics | Hard]

In a class test, grouped data has midpoint 10 frequency 2; midpoint 20 frequency 3; midpoint 30 frequency 3; midpoint 40 frequency 2. What is the estimated mean?

A. 22
B. 25
C. 31
D. 28

**Answer: B** — Mean = sum(fx)/sum(f) = 250/10 = 25.

### MCQ 149 [Probability | Medium]

In a class test, a committee of 4 students is chosen from 10 students. How many different committees are possible?

A. 262
B. 184
C. 236
D. 210

**Answer: D** — Order does not matter: 10C4 = 210.

### MCQ 150 [Exp and Log | Easy]

In a class test, log(26) + log(7) equals log of what number?

A. 156
B. 208
C. 182
D. 234

**Answer: C** — log m + log n = log(mn), so log(26)+log(7) = log(182).

### MCQ 151 [Calculus | Medium]

Find the limit as x approaches -1 of (x^2 - x - 2)/(x + 1).

A. -3
B. -1
C. -5
D. 1

**Answer: A** — Factor numerator as (x + 1)(x - 2), cancel, substitute x=-1: -3.

### MCQ 152 [Linear Programming | Medium]

In a class test, for the constraint 4x + 4y <= 36 with x = 1, what is the largest allowed value of y?

A. 10
B. 6
C. 8
D. 12

**Answer: C** — 4y <= 36-4(1) = 32, so y <= 8.

### MCQ 153 [Statistics | Easy]

In a class test, what is the median of the data 53, 23, 47, 40, 8, 16, 58?

A. 53
B. 23
C. 40
D. 47

**Answer: C** — Sorted data middle (4th) value is 40.

### MCQ 154 [Vectors | Easy]

In a class test, what is the sum of vectors (6, -8) and (12, -3)?

A. (18, -11)
B. (20, -11)
C. (-6, -5)
D. (18, -13)

**Answer: A** — Add components: (6+12, -8- 3) = (18, -11).

### MCQ 155 [Vectors | Medium]

In a class test, vectors (6, -1) and (8, k) are perpendicular. What is k?

A. 48
B. 52
C. 50
D. 46

**Answer: A** — Dot product zero: 6(8) + -1k = 0, so k = 48.

### MCQ 156 [Business Maths | Easy]

In a class test, a trader buys goods for Birr 500 and sells them at a 25% profit on cost. What is the selling price (in Birr)?

A. 725
B. 575
C. 675
D. 625

**Answer: D** — 500 x (1+25/100) = 625 Birr.

### MCQ 157 [Probability | Hard]

In a class test, what is the coefficient of x^3 in the expansion of (1 + 4x)^8?

A. 2987
B. 3584
C. 4778
D. 4181

**Answer: B** — Coefficient = 8C3 x 4^3 = 56 x 64 = 3584.

### MCQ 158 [Calculus | Medium]

In a class test, find the limit as x approaches infinity of (11x^2 - 8x)/(9x^2 - 4x).

A. 11/9
B. 4/3
C. 13/11
D. 11/10

**Answer: A** — Equal degrees: limit is leading ratio 11/9 = 11/9.

### MCQ 159 [Linear Programming | Medium]

In a class test, The feasible region has corner points (0,0), (8,0), (2,3), (0,7). What is the maximum value of Z = 8x + 2y?

A. 72
B. 56
C. 80
D. 64

**Answer: D** — Z at corners is 0, 64, 22, 14; maximum is 64.

### MCQ 160 [Matrices | Hard]

In a class test, for A = [[3, 6], [-1, 4]], what is the top-left entry of A^-1?

A. 4/11
B. 1/5
C. 1/3
D. 2/9

**Answer: D** — det(A) = 18; top-left entry of inverse is d/det = 4/18 = 2/9.

### MCQ 161 [Algebra | Medium]

In a class test, solve |x - 3| = 11.

A. x = 14 or x = -6
B. x = 14 or x = -8
C. x = 8 or x = -8
D. x = 14 or x = 8

**Answer: B** — x - 3 = 11 or x - 3 = -11, so x = 14 or x = -8.

### MCQ 162 [Algebra | Medium]

In a class test, in a class, 57 students study Biology, 58 study Chemistry and 4 study both. How many study at least one of the two subjects?

A. 119
B. 107
C. 115
D. 111

**Answer: D** — n(A union B) = 57+58-4 = 111.

### MCQ 163 [Functions | Medium]

In a class test, if f(x) = 6x - 7, what is f^-1(29)?

A. 4
B. 10
C. 6
D. 8

**Answer: C** — Solve 6x - 7 = 29, giving x = 6.

### MCQ 164 [Vectors | Easy]

In a class test, what is the dot product of vectors (-7, 7) and (3, -3)?

A. -42
B. -35
C. -49
D. -28

**Answer: A** — -7(3) + 7(-3) = -42.

### MCQ 165 [Functions | Easy]

In a class test, what is the discriminant of 5x^2 - 7x + 2 = 0?

A. 25
B. 17
C. 1
D. 9

**Answer: D** — D = b^2-4ac = -7^2-4(5)(2) = 9.

### MCQ 166 [Sequences | Easy]

In a class test, a geometric sequence has first term 3 and common ratio 3. What is term 5?

A. 243
B. 183
C. 303
D. 363

**Answer: A** — an = a1 r^(n-1) = 3 x 3^4 = 243.

### MCQ 167 [Sequences | Medium]

In a class test, find the sum of the first 7 terms of the geometric sequence with first term 16 and common ratio 3.

A. 25264
B. 13600
C. 17488
D. 21376

**Answer: C** — Sn = a1(r^n-1)/(r-1) = 16(3^7-1)/2 = 17488.

### MCQ 168 [Sequences | Medium]

In a class test, evaluate the sum of (9k + 6) for k = 1 to 30.

A. 4095
B. 4365
C. 4905
D. 4635

**Answer: B** — 9 x 30(31)/2 + 6 x 30 = 4365.

### MCQ 169 [Calculus | Easy]

In a class test, if f(x) = 2x^5 + 5x^2 + 4x, what is f'(x)?

A. 10x^5 + 10x
B. 10x^4 + 5x
C. 2x^4 + 10x
D. 10x^4 + 10x

**Answer: D** — Power rule term by term gives 10x^4 + 10x.

### MCQ 170 [Sequences | Medium]

In a class test, a sequence is defined by a1 = 2 and an = 2a(n-1) + 7. What is a5?

A. 137
B. 115
C. 181
D. 159

**Answer: A** — Terms: 2, 11, 29, 65, 137, so a5 = 137.

### MCQ 171 [Matrices | Hard]

In a class test, what is the area of the triangle with vertices (5,-2), (10,-2) and (5,6)?

A. 15
B. 30
C. 20
D. 25

**Answer: C** — Base 5 and height 8 (or determinant formula): area = 1/2 x 5 x 8 = 20.

### MCQ 172 [Algebra | Easy]

In a class test, simplify sqrt(294) in the form m sqrt(6). What is m?

A. 7
B. 5
C. 11
D. 9

**Answer: A** — sqrt(294) = sqrt(49 x 6) = 7 sqrt(6), so m = 7.

### MCQ 173 [Calculus | Hard]

In a class test, The function f(x) = 3x - 8 for x not equal to 2, and f(2) = k, is continuous at x = 2. What is k?

A. 4
B. 1
C. -5
D. -2

**Answer: D** — Continuity needs k = limit = 3(2) - 8 = -2.

### MCQ 174 [Business Maths | Medium]

In a class test, a machine costs Birr 80000. A buyer pays 25% down payment, then 36 monthly payments of Birr 3000. What is the total amount paid (in Birr)?

A. 125000
B. 131000
C. 128000
D. 134000

**Answer: C** — Down payment 20000 + 36 x 3000 = 128000 Birr.

### MCQ 175 [Calculus | Hard]

In a class test, a rectangle has perimeter 80 cm. What is its maximum possible area (in cm^2)?

A. 440
B. 420
C. 400
D. 380

**Answer: C** — Maximum when it is a square of side 20 cm, area 20^2 = 400 cm^2.

### MCQ 176 [Probability | Hard]

In a class test, a bag has 6 red and 9 blue balls. Two balls are drawn without replacement. What is the probability both are red?

A. 1/7
B. 1/3
C. 1/8
D. 2/7

**Answer: A** — P = 6/15 x 5/14 = 1/7.

### MCQ 177 [Calculus | Medium]

Find the limit as x approaches 0 of tan(5x)/tan(2x) (x in radians).

A. 5/2
B. 9/2
C. 7/2
D. 3/2

**Answer: A** — Use sin(kx)/x -> k, so the limit is 5/2 = 5/2.

### MCQ 178 [Algebra | Medium]

In a class test, a bus travels 111 km in 2 hours, then 115 km in 2 hours. What is its average speed for the whole journey (in km/h)?

A. 111/2
B. 115/2
C. 113/2
D. 117/2

**Answer: C** — Average speed = total distance/total time = 226/4 = 113/2 km/h.

### MCQ 179 [Calculus | Easy]

Find the limit as x approaches 5 of (1x^2 + 5x - 8).

A. 38
B. 42
C. 46
D. 50

**Answer: B** — Substitute x = 5: 1(5)^2 + 5(5) - 8 = 42.

### MCQ 180 [Business Maths | Easy]

In a class test, a price changes from Birr 400 to Birr 360. What is the percentage decrease?

A. 5%
B. 20%
C. 10%
D. 15%

**Answer: C** — Change 40 on original 400: 40/400 x 100% = 10%.

### MCQ 181 [Exp and Log | Medium]

In a class test, solve log base 3 of (x - 7) = 2.

A. 9
B. 30
C. 16
D. 23

**Answer: C** — x - 7 = 3^2 = 9, so x = 16.

### MCQ 182 [Trigonometry | Easy]

What is the exact value of cos(90 degrees)?

A. sqrt(3)
B. 0
C. sqrt(3)/2
D. 1/2

**Answer: B** — 90 degrees is the same direction as 90 degrees; cos(90 degrees) = 0.

### MCQ 183 [Calculus | Easy]

In a class test, find the indefinite integral of (10x + 12) dx.

A. 5x^2 + 12x + C
B. 10x^2 + 12x + C
C. 5x^2 + 12 + C
D. 5x + 12x + C

**Answer: A** — Integrate term by term: 5x^2 + 12x + C.

### MCQ 184 [Statistics | Medium]

In a class test, what is the population variance of the data 9, 15, 21?

A. 28
B. 24
C. 32
D. 20

**Answer: B** — Mean is 15; variance = (6^2+0+6^2)/3 = 24.

### MCQ 185 [Trigonometry | Medium]

In a class test, in a triangle, sides a = 15 and b = 15 include a 90 degree angle. What is c^2, where c is the opposite side?

A. 440
B. 450
C. 470
D. 460

**Answer: B** — Cosine rule: c^2 = 15^2+15^2-2(15)(15)cos90 = 450.

### MCQ 186 [Linear Programming | Hard]

In a class test, a workshop makes at most 29 items per day in total. Item A gives Birr 800 profit each and item B gives Birr 500 profit each, with no other limits except non-negative production. What is the maximum daily profit (in Birr)?

A. 23200
B. 25200
C. 22200
D. 24200

**Answer: A** — Make only the higher-profit item: 29 x 800 = 23200 Birr.

### MCQ 187 [Transformations | Medium]

The point (9, -5) is reflected in the y-axis. What is its image?

A. (-5, -9)
B. (-9, -5)
C. (-9, 5)
D. (9, -5)

**Answer: B** — y stays, x changes sign: (-9, -5).

### MCQ 188 [Business Maths | Medium]

In a class test, birr 2000 is invested at 10% per year compounded annually. What is the amount after 2 years (in Birr)?

A. 2220
B. 2820
C. 2420
D. 2620

**Answer: C** — A = 2000(1+10/100)^2 = 2420 Birr.

### MCQ 189 [Statistics | Hard]

In a class test, for the ordered data 4, 13, 28, 42, 51, 54, 54, 59, 74, using medians of the lower and upper halves as quartiles, what is the interquartile range?

A. 40
B. 36
C. 44
D. 32

**Answer: B** — Q1 = 41/2 and Q3 = 113/2, so IQR = 36.

### MCQ 190 [Statistics | Medium]

In a class test, what is the population standard deviation of the two values 21 and 31?

A. 3
B. 9
C. 7
D. 5

**Answer: D** — Mean is 26, deviations are +/-5, so SD = 5.

### MCQ 191 [Probability | Medium]

In a class test, p(A) = 3/5, P(B) = 2/5 and P(A and B) = 1/5. What is P(A or B)?

A. 1
B. 4/5
C. 6/7
D. 2/3

**Answer: B** — P(A or B) = 3/5+2/5-1/5 = 4/5.

### MCQ 192 [Calculus | Hard]

In a class test, if f(x) = 7x(x^2 + 8), what is f'(x)?

A. 14x^2 + 56
B. 21x^2 + 56
C. 21x^2 + 8
D. 7x^2 + 56

**Answer: B** — Expand to 7x^3 + 56x, then differentiate: 21x^2 + 56.

### MCQ 193 [Functions | Easy]

In a class test, if f(x) = 5x^2 - 8x - 9, what is f(-4)?

A. 103
B. 108
C. 98
D. 113

**Answer: A** — f(-4) = 5(-4)^2 - 8(-4) - 9 = 103.

### MCQ 194 [Algebra | Easy]

For revision practice, simplify 5^8 / 5^4.

A. 417
B. 833
C. 625
D. 1041

**Answer: C** — Subtract exponents: 5^(8-4) = 5^4 = 625.

### MCQ 195 [Calculus | Medium]

In a class test, find the slope of the tangent to y = 4x^3 - 8x at x = 2.

A. 34
B. 40
C. 52
D. 46

**Answer: B** — y' = 12x^2 - 8; at x=2, slope = 40.

### MCQ 196 [Statistics | Medium]

For revision practice, what is the population standard deviation of the two values 35 and 39?

A. 4
B. 0
C. 2
D. 6

**Answer: C** — Mean is 37, deviations are +/-2, so SD = 2.

### MCQ 197 [Calculus | Medium]

Find the limit as x approaches 0 of tan(12x)/tan(4x) (x in radians).

A. 3
B. 4
C. 5
D. 2

**Answer: A** — Use sin(kx)/x -> k, so the limit is 12/4 = 3.

### MCQ 198 [Coordinate Geometry | Easy]

What is the distance between (-6, 2) and (-1, 14)?

A. 11
B. 13
C. 17
D. 15

**Answer: B** — sqrt(5^2+12^2) = 13.

### MCQ 199 [Calculus | Medium]

Differentiate y = 8 sin(8x).

A. -64 cos(8x)
B. 64 sin(8x)
C. 8 cos(8x)
D. 64 cos(8x)

**Answer: D** — Apply the standard derivative and chain rule to get 64 cos(8x).

### MCQ 200 [Probability | Medium]

For revision practice, two fair dice are thrown. What is the probability that the sum is 10?

A. 1/12
B. 1/6
C. 3/14
D. 1/13

**Answer: A** — There are 3 favourable pairs out of 36, so P = 3/36 = 1/12.

### MCQ 201 [Sequences | Medium]

For revision practice, find the sum to infinity of the geometric series with first term 90 and common ratio -1/2.

A. 51
B. 78
C. 69
D. 60

**Answer: D** — S = a1/(1-r) = 90/(1-(-1/2)) = 60.

### MCQ 202 [Algebra | Medium]

For revision practice, in a class, 52 students study Biology, 38 study Chemistry and 7 study both. How many study at least one of the two subjects?

A. 76
B. 83
C. 90
D. 97

**Answer: B** — n(A union B) = 52+38-7 = 83.

### MCQ 203 [Calculus | Hard]

For revision practice, The function f(x) = 4x + 5 for x not equal to 4, and f(4) = k, is continuous at x = 4. What is k?

A. 29
B. 17
C. 25
D. 21

**Answer: D** — Continuity needs k = limit = 4(4) + 5 = 21.

### MCQ 204 [Business Maths | Medium]

For revision practice, a business has fixed costs of Birr 6000. Each unit sells for Birr 600 and costs Birr 400 to make. How many units must be sold to break even?

A. 30
B. 50
C. 20
D. 40

**Answer: A** — Break-even = 6000/(600-400) = 30 units.

### MCQ 205 [Statistics | Easy]

For revision practice, what is the mean of the numbers 30, 16, 10, 18, 11?

A. 21
B. 19
C. 15
D. 17

**Answer: D** — Sum is 85; mean = 85/5 = 17.

### MCQ 206 [Business Maths | Easy]

For revision practice, a trader buys goods for Birr 800 and sells them at a 15% profit on cost. What is the selling price (in Birr)?

A. 1080
B. 1000
C. 840
D. 920

**Answer: D** — 800 x (1+15/100) = 920 Birr.

### MCQ 207 [Sequences | Easy]

For revision practice, an arithmetic sequence has first term 27 and common difference 6. What is term 8?

A. 63
B. 81
C. 69
D. 75

**Answer: C** — an = a1+(n-1)d = 27+7(6) = 69.

### MCQ 208 [Exp and Log | Medium]

For revision practice, solve 2^(2x) = 256.

A. 6
B. 5
C. 4
D. 3

**Answer: C** — Write RHS as 2^8; equate exponents 2x = 8, so x = 4.

### MCQ 209 [Algebra | Medium]

For revision practice, solve |x + 3| = 11.

A. x = 14 or x = -14
B. x = 8 or x = 14
C. x = 8 or x = -12
D. x = 8 or x = -14

**Answer: D** — x + 3 = 11 or x + 3 = -11, so x = 8 or x = -14.

### MCQ 210 [Calculus | Medium]

For revision practice, find the area under the line y = 1x above the x-axis from x = 0 to x = 6.

A. 26
B. 18
C. 14
D. 22

**Answer: B** — Integral of 1x from 0 to 6 is 1x^2/2 evaluated = 18 square units.

### MCQ 211 [Calculus | Easy]

For revision practice, find the indefinite integral of (12x + 2) dx.

A. 6x + 2x + C
B. 6x^2 + 2x + C
C. 6x^2 + 2 + C
D. 12x^2 + 2x + C

**Answer: B** — Integrate term by term: 6x^2 + 2x + C.

### MCQ 212 [Algebra | Medium]

In a class test, what is the remainder when P(x) = 4x^3 + 5x + 1 is divided by (x - 3)?

A. 130
B. 118
C. 124
D. 136

**Answer: C** — Remainder theorem: remainder is P(3) = 124.

### MCQ 213 [Business Maths | Easy]

For revision practice, what is the simple interest on Birr 6000 at 15% per year for 4 years (in Birr)?

A. 3300
B. 4200
C. 3600
D. 3900

**Answer: C** — I = Prt = 6000 x 15/100 x 4 = 3600 Birr.

### MCQ 214 [Probability | Medium]

For revision practice, a committee of 4 students is chosen from 12 students. How many different committees are possible?

A. 495
B. 556
C. 434
D. 617

**Answer: A** — Order does not matter: 12C4 = 495.

### MCQ 215 [Functions | Medium]

For revision practice, what is the range of f(x) = 1(x - 3)^2 + 12?

A. y >= 12
B. y <= 3
C. y >= 3
D. y <= 12

**Answer: A** — Minimum value is 12 at x = 3 and parabola opens upward, so y >= 12.

### MCQ 216 [Transformations | Medium]

The point (8, -1) is translated by vector (4, 1). What is its image?

A. (13, 0)
B. (12, 0)
C. (12, 1)
D. (11, -1)

**Answer: B** — (8+4, -1+1) = (12, 0).

### MCQ 217 [Calculus | Medium]

In a class test, find the limit as x approaches 6 of (x^2 - 2x - 24)/(x - 6).

A. 12
B. 10
C. 14
D. 8

**Answer: B** — Factor numerator as (x - 6)(x + 4), cancel, substitute x=6: 10.

### MCQ 218 [Probability | Hard]

For revision practice, a bag has 3 red and 8 blue balls. Two balls are drawn without replacement. What is the probability both are red?

A. 3/56
B. 4/55
C. 5/57
D. 3/55

**Answer: D** — P = 3/11 x 2/10 = 3/55.

### MCQ 219 [Linear Programming | Medium]

For revision practice, The feasible region has corner points (0,0), (7,0), (6,3), (0,9). What is the maximum value of Z = 9x + 3y?

A. 81
B. 54
C. 63
D. 72

**Answer: C** — Z at corners is 0, 63, 63, 27; maximum is 63.

### MCQ 220 [Vectors | Easy]

For revision practice, what is the sum of vectors (3, 4) and (4, 7)?

A. (-1, -3)
B. (7, 9)
C. (7, 11)
D. (9, 11)

**Answer: C** — Add components: (3+4, 4+7) = (7, 11).

### MCQ 221 [Sequences | Medium]

For revision practice, find the sum of the first 15 terms of the arithmetic sequence with first term 7 and common difference 8.

A. 975
B. 960
C. 945
D. 930

**Answer: C** — an = 119, so Sn = 15/2 x (7+119) = 945.

### MCQ 222 [Functions | Medium]

For revision practice, if f(x) = 6x + 12, what is f^-1(66)?

A. 13
B. 11
C. 7
D. 9

**Answer: D** — Solve 6x + 12 = 66, giving x = 9.

### MCQ 223 [Exp and Log | Medium]

For revision practice, solve log base 2 of (x - 9) = 3.

A. 17
B. 8
C. 35
D. 26

**Answer: A** — x - 9 = 2^3 = 8, so x = 17.

### MCQ 224 [Sequences | Easy]

For revision practice, a geometric sequence has first term 6 and common ratio 3. What is term 9?

A. 49207
B. 29525
C. 39366
D. 59048

**Answer: C** — an = a1 r^(n-1) = 6 x 3^8 = 39366.

### MCQ 225 [Exp and Log | Easy]

For revision practice, log(24) + log(20) equals log of what number?

A. 504
B. 480
C. 528
D. 456

**Answer: B** — log m + log n = log(mn), so log(24)+log(20) = log(480).

### MCQ 226 [Exp and Log | Medium]

In a class test, a sample starts with 1600 units and halves every hour. How many units remain after 2 hours?

A. 600
B. 300
C. 400
D. 500

**Answer: C** — After 2 halvings: 1600/2^2 = 400.

### MCQ 227 [Statistics | Medium]

For revision practice, a distribution has mean 38, median 10 and standard deviation 10. What is Pearson's coefficient of skewness 3(mean-median)/SD?

A. 37/5
B. 42/5
C. 52/5
D. 47/5

**Answer: B** — 3(38-10)/10 = 42/5.

### MCQ 228 [Calculus | Medium]

If f(x) = 2x^3 , find f''(-4).

A. -42
B. -36
C. -48
D. -54

**Answer: C** — f''(x) = 12x , so f''(-4) = -48.

### MCQ 229 [Functions | Medium]

For the equation x^2 - 12x + 27 = 0, what is the larger root?

A. 9
B. 12
C. 6
D. 15

**Answer: A** — Factor as (x - 9)(x - 3)=0; roots are 9 and 3, so larger root is 9.

### MCQ 230 [Statistics | Hard]

For revision practice, for the ordered data 4, 17, 20, 27, 41, 47, 56, 66, 73, using medians of the lower and upper halves as quartiles, what is the interquartile range?

A. 89/2
B. 85/2
C. 83/2
D. 87/2

**Answer: B** — Q1 = 37/2 and Q3 = 61, so IQR = 85/2.

### MCQ 231 [Calculus | Hard]

For revision practice, for f(x) = 4x^3 + 24x^2 - 60x, one stationary point has x-coordinate -5. What is the x-coordinate of the other stationary point?

A. 3
B. -1
C. 1
D. -5

**Answer: C** — f'(x) = 12(x + 5)(x - 1), so stationary x values are -5 and 1.

### MCQ 232 [Calculus | Hard]

For revision practice, if f(x) = 4x(x^3 + 4), what is f'(x)?

A. 12x^3 + 16
B. 16x^3 + 16
C. 16x^3 + 4
D. 4x^3 + 16

**Answer: B** — Expand to 4x^4 + 16x, then differentiate: 16x^3 + 16.

### MCQ 233 [Statistics | Easy]

For revision practice, what is the median of the data 43, 49, 8, 21, 50, 11, 24?

A. 43
B. 49
C. 21
D. 24

**Answer: D** — Sorted data middle (4th) value is 24.

### MCQ 234 [Business Maths | Hard]

A saver deposits Birr 3000 at the start of each year for 3 years into an account paying 10% compounded annually. How much is in the account at the end of year 3 (in Birr, nearest Birr)?

A. 10923
B. 12123
C. 10323
D. 11523

**Answer: A** — Annuity due future value formula gives about 10923 Birr.

### MCQ 235 [Linear Programming | Medium]

For revision practice, for the constraint 3x + 4y <= 21 with x = 4, what is the largest allowed value of y?

A. 13/4
B. 9/4
C. 5/4
D. 17/4

**Answer: B** — 4y <= 21-3(4) = 9, so y <= 9/4.

### MCQ 236 [Trigonometry | Medium]

In a class test, a circle has radius 3 cm. Using pi = 3.14, what is the arc length for a central angle of 180 degrees (in cm)?

A. 9.42
B. 10.92
C. 7.92
D. 12.42

**Answer: A** — Arc = 180/360 x 2 x 3.14 x 3 = 9.42 cm.

### MCQ 237 [Sequences | Medium]

For revision practice, evaluate the sum of (9k + 9) for k = 1 to 10.

A. 585
B. 765
C. 495
D. 675

**Answer: A** — 9 x 10(11)/2 + 9 x 10 = 585.

### MCQ 238 [Complex Numbers | Easy]

What is the modulus of the complex number 6 + 8i?

A. 8
B. 10
C. 12
D. 14

**Answer: B** — |z| = sqrt(6^2+8^2) = 10.

### MCQ 239 [Trigonometry | Medium]

For revision practice, in a triangle, sides a = 17 and b = 20 include a 90 degree angle. What is c^2, where c is the opposite side?

A. 689
B. 699
C. 679
D. 709

**Answer: A** — Cosine rule: c^2 = 17^2+20^2-2(17)(20)cos90 = 689.

### MCQ 240 [Trigonometry | Easy]

What is the exact value of tan(765 degrees)?

A. 1/2
B. sqrt(2)/2
C. 1/sqrt(3)
D. 1

**Answer: D** — 765 degrees is the same direction as 45 degrees; tan(45 degrees) = 1.

### MCQ 241 [Functions | Medium]

In a class test, if f(x) = 6x + 4 and g(x) = 4x - 4, what is (f o g)(4)?

A. 82
B. 88
C. 70
D. 76

**Answer: D** — g(4) = 12, then f(12) = 76.

### MCQ 242 [Algebra | Medium]

For revision practice, solve the inequality 2x + 29 > 27.

A. x > -1
B. x > 1
C. x < 1
D. x < -1

**Answer: A** — Isolate x: x > -1.

### MCQ 243 [Statistics | Medium]

For revision practice, what is the population variance of the data 6, 9, 12?

A. 14
B. 6
C. 10
D. 2

**Answer: B** — Mean is 9; variance = (3^2+0+3^2)/3 = 6.

### MCQ 244 [Functions | Easy]

For revision practice, if f(x) = 5x^2 + 4x - 5, what is f(5)?

A. 145
B. 140
C. 135
D. 150

**Answer: B** — f(5) = 5(5)^2 + 4(5) - 5 = 140.

### MCQ 245 [Matrices | Hard]

For revision practice, for A = [[3, -6], [-6, 1]], what is the top-left entry of A^-1?

A. -1/34
B. -1/33
C. 0
D. 1/35

**Answer: B** — det(A) = -33; top-left entry of inverse is d/det = 1/-33 = -1/33.

### MCQ 246 [Coordinate Geometry | Medium]

For revision practice, what is the centre of the circle (x - 7)^2 + (y - 6)^2 = 16?

A. (-7, 6)
B. (6, 7)
C. (7, 6)
D. (7, -6)

**Answer: C** — Compare with (x-h)^2+(y-k)^2=r^2: centre is (7, 6).

### MCQ 247 [Vectors | Easy]

For revision practice, what is the dot product of vectors (8, 7) and (-2, -3)?

A. -37
B. -44
C. -23
D. -30

**Answer: A** — 8(-2) + 7(-3) = -37.

### MCQ 248 [Statistics | Easy]

What is the mode of the data 11, 16, 22, 14, 32?

A. 22
B. 32
C. 11
D. 16

**Answer: D** — 16 occurs twice, more often than any other value.

### MCQ 249 [Rational Functions | Medium]

For revision practice, what is the domain of f(x) = 1/[(x + 3)(x + 8)]?

A. All real x except -3 and 8
B. All real x except 3 and 8
C. All real x except 3 and -8
D. All real x except -3 and -8

**Answer: D** — Denominator is zero at x = -3 and x = -8, so exclude both.

### MCQ 250 [Probability | Medium]

In a class test, events A and B are independent with P(A) = 1/2 and P(B) = 1/10. What is P(A and B)?

A. 1/21
B. 1/10
C. 3/22
D. 1/20

**Answer: D** — Independent: P(A and B) = 1/2 x 1/10 = 1/20.

### MCQ 251 [Probability | Medium]

For revision practice, in how many ways can 4 distinct prizes be awarded to 5 students if no student gets more than one prize?

A. 105
B. 150
C. 120
D. 135

**Answer: C** — Order matters: 5P4 = 120.

### MCQ 252 [Functions | Easy]

For revision practice, what is the discriminant of 1x^2 - 6x + 5 = 0?

A. 32
B. 24
C. 16
D. 8

**Answer: C** — D = b^2-4ac = -6^2-4(1)(5) = 16.

### MCQ 253 [Probability | Hard]

What is the coefficient of x^2 in the expansion of (1 + 2x)^9?

A. 144
B. 192
C. 168
D. 120

**Answer: A** — Coefficient = 9C2 x 2^2 = 36 x 4 = 144.

### MCQ 254 [Matrices | Easy]

For revision practice, what is the determinant of the matrix [[-4, 5], [-6, 1]]?

A. 38
B. 26
C. 20
D. 32

**Answer: B** — det = (-4)(1) - (5)(-6) = 26.

### MCQ 255 [Probability | Medium]

For revision practice, p(A) = 2/5, P(B) = 2/5 and P(A and B) = 1/10. What is P(A or B)?

A. 7/10
B. 3/4
C. 7/11
D. 4/5

**Answer: A** — P(A or B) = 2/5+2/5-1/10 = 7/10.

### MCQ 256 [Statistics | Hard]

For revision practice, grouped data has midpoint 10 frequency 5; midpoint 20 frequency 1; midpoint 30 frequency 6; midpoint 40 frequency 5. What is the estimated mean?

A. 433/17
B. 484/17
C. 450/17
D. 467/17

**Answer: C** — Mean = sum(fx)/sum(f) = 450/17 = 450/17.

### MCQ 257 [Calculus | Easy]

For revision practice, if f(x) = 2x^4 + 8x^2 + 13x, what is f'(x)?

A. 8x^3 + 16x
B. 8x^3 + 8x
C. 2x^3 + 16x
D. 8x^4 + 16x

**Answer: A** — Power rule term by term gives 8x^3 + 16x.

### MCQ 258 [Calculus | Easy]

In a class test, find the limit as x approaches -2 of (2x^2 - 6x + 7).

A. 23
B. 31
C. 35
D. 27

**Answer: D** — Substitute x = -2: 2(-2)^2 - 6(-2) + 7 = 27.

### MCQ 259 [Business Maths | Easy]

For revision practice, an item marked Birr 4000 is sold at a 10% discount. What is the selling price (in Birr)?

A. 3200
B. 3600
C. 4400
D. 4000

**Answer: B** — 4000 x (1-10/100) = 3600 Birr.

### MCQ 260 [Probability | Easy]

For revision practice, a bag has 7 red balls and 9 blue balls. One ball is drawn at random. What is the probability it is red?

A. 7/17
B. 1/2
C. 7/16
D. 4/9

**Answer: C** — P(red) = 7/16 = 7/16.

### MCQ 261 [Calculus | Medium]

Find the limit as x approaches infinity of (11x^2 - 9x)/(5x^2 + x).

A. 11/5
B. 21/5
C. 16/5
D. 6/5

**Answer: A** — Equal degrees: limit is leading ratio 11/5 = 11/5.

### MCQ 262 [Coordinate Geometry | Easy]

For revision practice, what is the slope of the line through (8, -4) and (11, -2)?

A. 4/5
B. 1/2
C. 2/3
D. 1

**Answer: C** — Slope = (-2--4)/(11-8) = 2/3 = 2/3.

### MCQ 263 [Algebra | Easy]

For revision practice, simplify sqrt(20) in the form m sqrt(5). What is m?

A. 0
B. 2
C. 4
D. 6

**Answer: B** — sqrt(20) = sqrt(4 x 5) = 2 sqrt(5), so m = 2.

### MCQ 264 [Sequences | Medium]

For revision practice, find the sum of the first 7 terms of the geometric sequence with first term 14 and common ratio 3.

A. 22106
B. 18704
C. 11900
D. 15302

**Answer: D** — Sn = a1(r^n-1)/(r-1) = 14(3^7-1)/2 = 15302.

### MCQ 265 [Business Maths | Medium]

A machine worth Birr 10000 depreciates by 10% of its value each year. What is its value after 2 years (in Birr)?

A. 7600
B. 8100
C. 8600
D. 9100

**Answer: B** — 10000 x (1-10/100)^2 = 8100 Birr.

### MCQ 266 [Calculus | Medium]

For revision practice, evaluate the definite integral of 1x^2 from x = 0 to x = 4.

A. 70/3
B. 67/3
C. 64/3
D. 61/3

**Answer: C** — Antiderivative is 1x^3/3; evaluating 0 to 4 gives 64/3.

### MCQ 267 [Vectors | Medium]

For revision practice, vectors (5, -2) and (2, k) are perpendicular. What is k?

A. 9
B. 3
C. 5
D. 7

**Answer: C** — Dot product zero: 5(2) + -2k = 0, so k = 5.

### MCQ 268 [Geometry | Easy]

Using pi = 22/7, what is the area of a circle of radius 21 cm (in cm^2)?

A. 1386
B. 1554
C. 1302
D. 1470

**Answer: A** — Area = pi r^2 = 22/7 x 21^2 = 1386 cm^2.

### MCQ 269 [Algebra | Medium]

For revision practice, a bus travels 74 km in 2 hours, then 104 km in 2 hours. What is its average speed for the whole journey (in km/h)?

A. 93/2
B. 87/2
C. 91/2
D. 89/2

**Answer: D** — Average speed = total distance/total time = 178/4 = 89/2 km/h.

### MCQ 270 [Matrices | Medium]

For revision practice, in a matrix product AB, one row of A is (9, 7, -3) and the matching column of B is (1, 1, -3). What is the corresponding entry of AB?

A. 33
B. 41
C. 17
D. 25

**Answer: D** — Dot the row with the column: 9(1)+7(1)- 3(-3) = 25.

### MCQ 271 [Sequences | Medium]

For revision practice, a sequence is defined by a1 = 3 and an = 2a(n-1) + 1. What is a5?

A. 73
B. 53
C. 83
D. 63

**Answer: D** — Terms: 3, 7, 15, 31, 63, so a5 = 63.

### MCQ 272 [Matrices | Hard]

For revision practice, what is the area of the triangle with vertices (-5,-5), (-2,-5) and (-5,0)?

A. 15/2
B. 13/2
C. 17/2
D. 19/2

**Answer: A** — Base 3 and height 5 (or determinant formula): area = 1/2 x 3 x 5 = 15/2.

### MCQ 273 [Statistics | Medium]

For revision practice, a school of 600 students has 3 equal grade groups. In a stratified sample of 90 students, how many are taken from each grade group?

A. 40
B. 30
C. 35
D. 25

**Answer: B** — Equal strata share equally: 90/3 = 30 per group.

### MCQ 274 [Calculus | Medium]

For revision practice, a particle moves so its position is s(t) = 7t^2 + 19t metres. What is its velocity at t = 3 seconds (in m/s)?

A. 61
B. 71
C. 56
D. 66

**Answer: A** — v(t) = s'(t) = 14t + 19; v(3) = 61 m/s.

### MCQ 275 [Business Maths | Medium]

For revision practice, a machine costs Birr 100000. A buyer pays 25% down payment, then 36 monthly payments of Birr 4000. What is the total amount paid (in Birr)?

A. 169000
B. 165000
C. 177000
D. 173000

**Answer: A** — Down payment 25000 + 36 x 4000 = 169000 Birr.

### MCQ 276 [Trigonometry | Medium]

Angle x is acute and sin x = 7/25 and cos x = 24/25. What is tan x?

A. 7/25
B. 1/3
C. 7/24
D. 9/26

**Answer: C** — tan x = sin x / cos x = (7/25)/(24/25) = 7/24.

### MCQ 277 [Statistics | Medium]

For revision practice, a data set has mean 50 and standard deviation 10. What is its coefficient of variation?

A. 30%
B. 20%
C. 25%
D. 15%

**Answer: B** — CV = SD/mean x 100% = 10/50 x 100% = 20%.

### MCQ 278 [Coordinate Geometry | Hard]

For the ellipse x^2/25 + y^2/16 = 1, what is the distance from the centre to each focus?

A. 5
B. 7
C. 1
D. 3

**Answer: D** — c^2 = a^2-b^2 = 25-16 = 9, so c = 3.

### MCQ 279 [Matrices | Medium]

For revision practice, solve the system 4x + 3y = -18 and 2x + 3y = -6. What is y?

A. 0
B. 2
C. 6
D. 4

**Answer: B** — Solving simultaneously gives x = -6, y = 2, so y = 2.

### MCQ 280 [Exp and Log | Easy]

For revision practice, what is log base 3 of 81?

A. 4
B. 5
C. 3
D. 6

**Answer: A** — 3^4 = 81, so log base 3 of 81 is 4.

### MCQ 281 [Sequences | Medium]

For revision practice, A student saves Birr 694 in month 1 and increases the saving by Birr 200 each month. How much does the student save in month 18 (in Birr)?

A. 4094
B. 4294
C. 3894
D. 4494

**Answer: A** — Arithmetic: 694+17 x 200 = 4094 Birr.

### MCQ 282 [Linear Programming | Medium]

For revision practice, The feasible region has corner points (5,5), (6,3), (13,3). What is the minimum value of Z = 8x + 5y?

A. 63
B. 71
C. 79
D. 55

**Answer: A** — Z at corners is 65, 63, 119; minimum is 63.

### MCQ 283 [Business Maths | Medium]

For revision practice, birr 2000 is invested at 10% per year compounded annually. What is the amount after 3 years (in Birr)?

A. 3062
B. 2662
C. 2862
D. 2462

**Answer: B** — A = 2000(1+10/100)^3 = 2662 Birr.

### MCQ 284 [Linear Programming | Hard]

For revision practice, a workshop makes at most 25 items per day in total. Item A gives Birr 500 profit each and item B gives Birr 700 profit each, with no other limits except non-negative production. What is the maximum daily profit (in Birr)?

A. 18500
B. 19500
C. 16500
D. 17500

**Answer: D** — Make only the higher-profit item: 25 x 700 = 17500 Birr.

### MCQ 285 [Coordinate Geometry | Hard]

What is the eccentricity of the ellipse x^2/100 + y^2/36 = 1?

A. 1
B. 6/7
C. 4/5
D. 2/3

**Answer: C** — c = 8 and a = 10, so e = c/a = 4/5.

### MCQ 286 [Probability | Medium]

P(A) = 2/5, P(B) = 2/5 and P(A and B) = 1/5. What is P(A or B)?

A. 1/2
B. 5/7
C. 4/5
D. 3/5

**Answer: D** — P(A or B) = 2/5+2/5-1/5 = 3/5.

### MCQ 287 [Functions | Easy]

A student asks: what is the discriminant of 5x^2 - 7x - 6 = 0?

A. 169
B. 185
C. 177
D. 161

**Answer: A** — D = b^2-4ac = -7^2-4(5)(-6) = 169.

### MCQ 288 [Sequences | Medium]

A student asks: a sequence is defined by a1 = 4 and an = 3a(n-1) + 5. What is a5?

A. 524
B. 698
C. 611
D. 437

**Answer: A** — Terms: 4, 17, 56, 173, 524, so a5 = 524.

### MCQ 289 [Trigonometry | Medium]

Angle x is acute and sin x = 3/5. What is cos x?

A. 4/5
B. 6/7
C. 2/3
D. 1

**Answer: A** — cos x = sqrt(1-(3/5)^2) = 4/5 (positive, acute).

### MCQ 290 [Statistics | Medium]

A student asks: what is the population standard deviation of the two values 24 and 28?

A. 4
B. 0
C. 6
D. 2

**Answer: D** — Mean is 26, deviations are +/-2, so SD = 2.

### MCQ 291 [Calculus | Hard]

A student asks: The function f(x) = 6x - 8 for x not equal to 4, and f(4) = k, is continuous at x = 4. What is k?

A. 16
B. 28
C. 22
D. 10

**Answer: A** — Continuity needs k = limit = 6(4) - 8 = 16.

### MCQ 292 [Trigonometry | Medium]

A triangle has sides 5 and 6 with included angle 30 degrees. What is its area?

A. 17/2
B. 19/2
C. 15/2
D. 13/2

**Answer: C** — Area = 1/2 x 5 x 6 x sin30 = 15/2.

### MCQ 293 [Trigonometry | Medium]

What is the period, in degrees, of y = 7 sin(3x)?

A. 90
B. 180
C. 150
D. 120

**Answer: D** — Period = 360/3 = 120 degrees.

### MCQ 294 [Sequences | Medium]

A student asks: evaluate the sum of (3k + 10) for k = 1 to 30.

A. 1875
B. 1695
C. 1785
D. 1605

**Answer: B** — 3 x 30(31)/2 + 10 x 30 = 1695.

### MCQ 295 [Matrices | Easy]

A student asks: what is the determinant of the matrix [[8, 6], [8, 2]]?

A. -38
B. -20
C. -32
D. -26

**Answer: C** — det = (8)(2) - (6)(8) = -32.

### MCQ 296 [Coordinate Geometry | Medium]

What is the radius of the circle (x )^2 + (y + 4)^2 = 144?

A. 14
B. 16
C. 12
D. 10

**Answer: C** — r^2 = 144, so r = 12.

### MCQ 297 [Calculus | Medium]

A student asks: a particle moves so its position is s(t) = 4t^2 + 20t metres. What is its velocity at t = 3 seconds (in m/s)?

A. 39
B. 54
C. 44
D. 49

**Answer: C** — v(t) = s'(t) = 8t + 20; v(3) = 44 m/s.

### MCQ 298 [Vectors | Easy]

A student asks: what is the sum of vectors (-7, -9) and (10, 5)?

A. (-17, -14)
B. (3, -4)
C. (5, -4)
D. (3, -6)

**Answer: B** — Add components: (-7+10, -9+5) = (3, -4).

### MCQ 299 [Statistics | Easy]

A student asks: what is the median of the data 55, 44, 24, 8, 34, 55, 37?

A. 37
B. 34
C. 44
D. 55

**Answer: A** — Sorted data middle (4th) value is 37.

### MCQ 300 [Sequences | Easy]

A student asks: an arithmetic sequence has first term 30 and common difference 7. What is term 30?

A. 233
B. 240
C. 247
D. 226

**Answer: A** — an = a1+(n-1)d = 30+29(7) = 233.

### MCQ 301 [Statistics | Medium]

A student asks: a distribution has mean 40, median 15 and standard deviation 10. What is Pearson's coefficient of skewness 3(mean-median)/SD?

A. 13/2
B. 17/2
C. 15/2
D. 19/2

**Answer: C** — 3(40-15)/10 = 15/2.

### MCQ 302 [Coordinate Geometry | Easy]

A student asks: what is the slope of the line through (-6, 7) and (-4, 6)?

A. 1/4
B. 0
C. -1/3
D. -1/2

**Answer: D** — Slope = (6-7)/(-4--6) = -1/2 = -1/2.

### MCQ 303 [Probability | Medium]

A committee of 2 students is chosen from 9 students. How many different committees are possible?

A. 31
B. 46
C. 36
D. 41

**Answer: C** — Order does not matter: 9C2 = 36.

### MCQ 304 [Calculus | Medium]

Find the limit as x approaches 0 of sin(8x)/sin(9x) (x in radians).

A. 1
B. 8/9
C. 4/5
D. 10/11

**Answer: B** — Use sin(kx)/x -> k, so the limit is 8/9 = 8/9.

### MCQ 305 [Probability | Hard]

A student asks: a bag has 6 red and 3 blue balls. Two balls are drawn without replacement. What is the probability both are red?

A. 3/7
B. 5/13
C. 5/12
D. 1/2

**Answer: C** — P = 6/9 x 5/8 = 5/12.

### MCQ 306 [Functions | Medium]

A student asks: if f(x) = 4x + 6, what is f^-1(-6)?

A. -1
B. -5
C. 1
D. -3

**Answer: D** — Solve 4x + 6 = -6, giving x = -3.

### MCQ 307 [Exp and Log | Medium]

A student asks: solve 3^(4x) = 531441.

A. 2
B. 4
C. 5
D. 3

**Answer: D** — Write RHS as 3^12; equate exponents 4x = 12, so x = 3.

### MCQ 308 [Algebra | Medium]

A student asks: a bus travels 64 km in 2 hours, then 86 km in 2 hours. What is its average speed for the whole journey (in km/h)?

A. 77/2
B. 73/2
C. 79/2
D. 75/2

**Answer: D** — Average speed = total distance/total time = 150/4 = 75/2 km/h.

### MCQ 309 [Matrices | Medium]

A student asks: in a matrix product AB, one row of A is (-3, 7, -3) and the matching column of B is (6, 1, 2). What is the corresponding entry of AB?

A. -17
B. -1
C. -25
D. -9

**Answer: A** — Dot the row with the column: -3(6)+7(1)- 3(2) = -17.

### MCQ 310 [Probability | Medium]

For revision practice, events A and B are independent with P(A) = 2/3 and P(B) = 1/2. What is P(A and B)?

A. 2/3
B. 1/3
C. 3/5
D. 1/4

**Answer: B** — Independent: P(A and B) = 2/3 x 1/2 = 1/3.

### MCQ 311 [Calculus | Easy]

For revision practice, find the limit as x approaches 0 of (2x^2 - 4x - 9).

A. -5
B. -9
C. -1
D. -13

**Answer: B** — Substitute x = 0: 2(0)^2 - 4(0) - 9 = -9.

### MCQ 312 [Matrices | Medium]

A student asks: solve the system 3x + 5y = -34 and 1x - 3y = 12. What is y?

A. -3
B. -1
C. -7
D. -5

**Answer: D** — Solving simultaneously gives x = -3, y = -5, so y = -5.

### MCQ 313 [Trigonometry | Easy]

What is the exact value of sin(765 degrees)?

A. 1/2
B. 1
C. 1/sqrt(3)
D. sqrt(2)/2

**Answer: D** — 765 degrees is the same direction as 45 degrees; sin(45 degrees) = sqrt(2)/2.

### MCQ 314 [Matrices | Hard]

A student asks: for A = [[4, -3], [1, 2]], what is the top-left entry of A^-1?

A. 1/6
B. 2/11
C. 3/11
D. 4/13

**Answer: B** — det(A) = 11; top-left entry of inverse is d/det = 2/11 = 2/11.

### MCQ 315 [Business Maths | Medium]

A student asks: a business has fixed costs of Birr 6000. Each unit sells for Birr 400 and costs Birr 250 to make. How many units must be sold to break even?

A. 60
B. 40
C. 50
D. 30

**Answer: B** — Break-even = 6000/(400-250) = 40 units.

### MCQ 316 [Functions | Medium]

For the equation x^2 + 13x + 40 = 0, what is the larger root?

A. -2
B. -8
C. 1
D. -5

**Answer: D** — Factor as (x + 5)(x + 8)=0; roots are -5 and -8, so larger root is -5.

### MCQ 317 [Transformations | Medium]

The point (12, 10) is reflected in the y-axis. What is its image?

A. (12, 10)
B. (10, -12)
C. (-12, 10)
D. (-12, -10)

**Answer: C** — y stays, x changes sign: (-12, 10).

### MCQ 318 [Functions | Easy]

A student asks: if f(x) = 2x^2 + 8x + 5, what is f(-1)?

A. -6
B. -1
C. 4
D. 9

**Answer: B** — f(-1) = 2(-1)^2 + 8(-1) + 5 = -1.

### MCQ 319 [Statistics | Medium]

A student asks: what is the population variance of the data 15, 18, 21?

A. 2
B. 14
C. 6
D. 10

**Answer: C** — Mean is 18; variance = (3^2+0+3^2)/3 = 6.

### MCQ 320 [Probability | Easy]

A student asks: a bag has 5 red balls and 10 blue balls. One ball is drawn at random. What is the probability it is red?

A. 1/4
B. 3/5
C. 1/3
D. 2/3

**Answer: C** — P(red) = 5/15 = 1/3.

### MCQ 321 [Linear Programming | Medium]

A student asks: The feasible region has corner points (6,8), (7,2), (9,3). What is the minimum value of Z = 3x + 3y?

A. 27
B. 33
C. 24
D. 30

**Answer: A** — Z at corners is 42, 27, 36; minimum is 27.

### MCQ 322 [Linear Programming | Medium]

A student asks: The feasible region has corner points (0,0), (4,0), (6,6), (0,6). What is the maximum value of Z = 5x + 5y?

A. 55
B. 65
C. 70
D. 60

**Answer: D** — Z at corners is 0, 20, 60, 30; maximum is 60.

### MCQ 323 [Algebra | Easy]

Simplify sqrt(48) in the form m sqrt(3). What is m?

A. 8
B. 4
C. 6
D. 2

**Answer: B** — sqrt(48) = sqrt(16 x 3) = 4 sqrt(3), so m = 4.

### MCQ 324 [Business Maths | Medium]

A student asks: a machine costs Birr 120000. A buyer pays 20% down payment, then 12 monthly payments of Birr 2000. What is the total amount paid (in Birr)?

A. 52000
B. 46000
C. 48000
D. 50000

**Answer: C** — Down payment 24000 + 12 x 2000 = 48000 Birr.

### MCQ 325 [Algebra | Medium]

For revision practice, what is the remainder when P(x) = 4x^3 - 8x + 3 is divided by (x + 3)?

A. -81
B. -69
C. -75
D. -87

**Answer: A** — Remainder theorem: remainder is P(-3) = -81.

### MCQ 326 [Exp and Log | Medium]

A student asks: solve log base 3 of (x - 9) = 3.

A. 54
B. 27
C. 45
D. 36

**Answer: D** — x - 9 = 3^3 = 27, so x = 36.

### MCQ 327 [Algebra | Easy]

A student asks: simplify 3^4 / 3^1.

A. 45
B. 27
C. 18
D. 36

**Answer: B** — Subtract exponents: 3^(4-1) = 3^3 = 27.

### MCQ 328 [Algebra | Medium]

A student asks: solve the inequality -3x - 12 > -24.

A. x < -4
B. x > 4
C. x > -4
D. x < 4

**Answer: D** — Isolate x; dividing by a negative flips the sign: x < 4.

### MCQ 329 [Statistics | Hard]

A student asks: grouped data has midpoint 10 frequency 3; midpoint 20 frequency 3; midpoint 30 frequency 6; midpoint 40 frequency 6. What is the estimated mean?

A. 85/3
B. 91/3
C. 88/3
D. 82/3

**Answer: A** — Mean = sum(fx)/sum(f) = 510/18 = 85/3.

### MCQ 330 [Calculus | Hard]

A student asks: if f(x) = 6x(x^3 + 5), what is f'(x)?

A. 6x^3 + 30
B. 18x^3 + 30
C. 24x^3 + 5
D. 24x^3 + 30

**Answer: D** — Expand to 6x^4 + 30x, then differentiate: 24x^3 + 30.

### MCQ 331 [Statistics | Medium]

A student asks: a school of 800 students has 4 equal grade groups. In a stratified sample of 100 students, how many are taken from each grade group?

A. 20
B. 25
C. 30
D. 35

**Answer: B** — Equal strata share equally: 100/4 = 25 per group.

### MCQ 332 [Algebra | Medium]

A student asks: solve |x + 6| = 15.

A. x = 9 or x = -19
B. x = 21 or x = -21
C. x = 9 or x = -21
D. x = 9 or x = 21

**Answer: C** — x + 6 = 15 or x + 6 = -15, so x = 9 or x = -21.

### MCQ 333 [Matrices | Hard]

A student asks: what is the area of the triangle with vertices (2,-2), (6,-2) and (2,2)?

A. 18
B. 3
C. 8
D. 13

**Answer: C** — Base 4 and height 4 (or determinant formula): area = 1/2 x 4 x 4 = 8.

### MCQ 334 [Sequences | Medium]

A student asks: find the sum of the first 30 terms of the arithmetic sequence with first term 4 and common difference 5.

A. 2265
B. 2295
C. 2355
D. 2325

**Answer: B** — an = 149, so Sn = 30/2 x (4+149) = 2295.

### MCQ 335 [Calculus | Easy]

A student asks: if f(x) = 6x^3 - 4x^2 + 16x, what is f'(x)?

A. 18x^2 - 4x
B. 6x^2 - 8x
C. 18x^2 - 8x
D. 18x^3 - 8x

**Answer: C** — Power rule term by term gives 18x^2 - 8x.

### MCQ 336 [Functions | Medium]

For revision practice, if f(x) = 4x + 6 and g(x) = 5x - 5, what is (f o g)(6)?

A. 102
B. 106
C. 114
D. 110

**Answer: B** — g(6) = 25, then f(25) = 106.

### MCQ 337 [Linear Programming | Hard]

A student asks: a workshop makes at most 24 items per day in total. Item A gives Birr 700 profit each and item B gives Birr 200 profit each, with no other limits except non-negative production. What is the maximum daily profit (in Birr)?

A. 17600
B. 16800
C. 17200
D. 16400

**Answer: B** — Make only the higher-profit item: 24 x 700 = 16800 Birr.

### MCQ 338 [Complex Numbers | Easy]

What is the modulus of the complex number 3 + 4i?

A. 5
B. 9
C. 3
D. 7

**Answer: A** — |z| = sqrt(3^2+4^2) = 5.

### MCQ 339 [Sequences | Medium]

A student asks: A student saves Birr 222 in month 1 and increases the saving by Birr 150 each month. How much does the student save in month 13 (in Birr)?

A. 2322
B. 1872
C. 2172
D. 2022

**Answer: D** — Arithmetic: 222+12 x 150 = 2022 Birr.

### MCQ 340 [Linear Programming | Medium]

A student asks: for the constraint 2x + 3y <= 47 with x = 1, what is the largest allowed value of y?

A. 17
B. 19
C. 15
D. 13

**Answer: C** — 3y <= 47-2(1) = 45, so y <= 15.

### MCQ 341 [Vectors | Medium]

A student asks: vectors (7, 7) and (5, k) are perpendicular. What is k?

A. -5
B. -7
C. -3
D. -1

**Answer: A** — Dot product zero: 7(5) + 7k = 0, so k = -5.

### MCQ 342 [Calculus | Medium]

For revision practice, if f(x) = 6x^3 - 4x^2, find f''(-1).

A. -38
B. -44
C. -32
D. -50

**Answer: B** — f''(x) = 36x - 8, so f''(-1) = -44.

### MCQ 343 [Business Maths | Easy]

For revision practice, a price changes from Birr 400 to Birr 320. What is the percentage decrease?

A. 15%
B. 25%
C. 20%
D. 30%

**Answer: C** — Change 80 on original 400: 80/400 x 100% = 20%.

### MCQ 344 [Algebra | Medium]

A student asks: in a class, 58 students study Biology, 20 study Chemistry and 9 study both. How many study at least one of the two subjects?

A. 69
B. 60
C. 87
D. 78

**Answer: A** — n(A union B) = 58+20-9 = 69.

### MCQ 345 [Exp and Log | Easy]

A student asks: log(20) + log(15) equals log of what number?

A. 320
B. 280
C. 300
D. 340

**Answer: C** — log m + log n = log(mn), so log(20)+log(15) = log(300).

### MCQ 346 [Calculus | Medium]

A student asks: find the area under the line y = 4x above the x-axis from x = 0 to x = 4.

A. 48
B. 32
C. 24
D. 40

**Answer: B** — Integral of 4x from 0 to 4 is 4x^2/2 evaluated = 32 square units.

### MCQ 347 [Statistics | Hard]

A student asks: for the ordered data 22, 23, 27, 36, 48, 50, 61, 64, 76, using medians of the lower and upper halves as quartiles, what is the interquartile range?

A. 73/2
B. 75/2
C. 79/2
D. 77/2

**Answer: B** — Q1 = 25 and Q3 = 125/2, so IQR = 75/2.

### MCQ 348 [Calculus | Hard]

A rectangle has perimeter 36 cm. What is its maximum possible area (in cm^2)?

A. 81
B. 99
C. 72
D. 90

**Answer: A** — Maximum when it is a square of side 9 cm, area 9^2 = 81 cm^2.

### MCQ 349 [Statistics | Easy]

What is the range of the data 14, 22, 26, 17, 38?

A. 27
B. 24
C. 21
D. 30

**Answer: B** — Range = maximum - minimum = 38 - 14 = 24.

### MCQ 350 [Business Maths | Hard]

A saver deposits Birr 1000 at the start of each year for 3 years into an account paying 10% compounded annually. How much is in the account at the end of year 3 (in Birr, nearest Birr)?

A. 3641
B. 4041
C. 3441
D. 3841

**Answer: A** — Annuity due future value formula gives about 3641 Birr.

### MCQ 351 [Calculus | Medium]

For revision practice, differentiate y = (6x - 4)^5 with respect to x.

A. 6(6x - 4)^4
B. 30(6x - 4)^4
C. 30(6x - 4)^5
D. 5(6x - 4)^4

**Answer: B** — Chain rule: 5(6x - 4)^4 x 6 = 30(6x - 4)^4.

### MCQ 352 [Calculus | Medium]

Find the limit as x approaches infinity of (6x^2 - 8x)/(6x^2 - x).

A. 2
B. 2/3
C. 1/2
D. 1

**Answer: D** — Equal degrees: limit is leading ratio 6/6 = 1.

### MCQ 353 [Sequences | Medium]

A student asks: find the sum of the first 5 terms of the geometric sequence with first term 16 and common ratio 2.

A. 368
B. 624
C. 752
D. 496

**Answer: D** — Sn = a1(r^n-1)/(r-1) = 16(2^5-1)/1 = 496.

### MCQ 354 [Vectors | Easy]

What is the magnitude of the vector (-8, 15)?

A. 21
B. 15
C. 19
D. 17

**Answer: D** — sqrt(-8^2+15^2) = sqrt(289) = 17.

### MCQ 355 [Calculus | Easy]

A student asks: find the indefinite integral of (10x + 3) dx.

A. 10x^2 + 3x + C
B. 5x^2 + 3x + C
C. 5x^2 + 3 + C
D. 5x + 3x + C

**Answer: B** — Integrate term by term: 5x^2 + 3x + C.

### MCQ 356 [Rational Functions | Medium]

A student asks: what is the domain of f(x) = 1/[(x - 4)(x + 4)]?

A. All real x except -4 and -4
B. All real x except 4 and 4
C. All real x except -4 and 4
D. All real x except 4 and -4

**Answer: D** — Denominator is zero at x = 4 and x = -4, so exclude both.

### MCQ 357 [Probability | Hard]

What is the coefficient of x^4 in the expansion of (1 + 3x)^6?

A. 1619
B. 1215
C. 1417
D. 1013

**Answer: B** — Coefficient = 6C4 x 3^4 = 15 x 81 = 1215.

### MCQ 358 [Calculus | Medium]

Differentiate y = 9 sin(9x).

A. 9 cos(9x)
B. -81 cos(9x)
C. 81 sin(9x)
D. 81 cos(9x)

**Answer: D** — Apply the standard derivative and chain rule to get 81 cos(9x).

### MCQ 359 [Calculus | Medium]

A student asks: evaluate the definite integral of 3x^1 from x = 0 to x = 3.

A. 29/2
B. 27/2
C. 31/2
D. 25/2

**Answer: B** — Antiderivative is 3x^2/2; evaluating 0 to 3 gives 27/2.

### MCQ 360 [Calculus | Medium]

For revision practice, find the slope of the tangent to y = 5x^3 + 5x at x = 1.

A. 26
B. 32
C. 14
D. 20

**Answer: D** — y' = 15x^2 + 5; at x=1, slope = 20.

### MCQ 361 [Calculus | Medium]

Find the limit as x approaches -2 of (x^2 + 2x )/(x + 2).

A. -2
B. -4
C. 2
D. 0

**Answer: A** — Factor numerator as (x + 2)(x), cancel, substitute x=-2: -2.

### MCQ 362 [Vectors | Easy]

A student asks: what is the dot product of vectors (4, -4) and (0, 8)?

A. -32
B. -18
C. -39
D. -25

**Answer: A** — 4(0) + -4(8) = -32.

### MCQ 363 [Probability | Medium]

A student asks: in how many ways can 4 distinct prizes be awarded to 10 students if no student gets more than one prize?

A. 5670
B. 5040
C. 4410
D. 6300

**Answer: B** — Order matters: 10P4 = 5040.

### MCQ 364 [Geometry | Medium]

Two similar triangles have side ratio 1:3. The smaller has area 23 cm^2. What is the area of the larger (in cm^2)?

A. 207
B. 345
C. 276
D. 138

**Answer: A** — Areas scale by k^2 = 9, so area = 23 x 9 = 207 cm^2.

### MCQ 365 [Business Maths | Easy]

A student asks: what is the simple interest on Birr 3000 at 5% per year for 5 years (in Birr)?

A. 1050
B. 750
C. 600
D. 900

**Answer: B** — I = Prt = 3000 x 5/100 x 5 = 750 Birr.

### MCQ 366 [Business Maths | Medium]

Birr 10000 is invested at 20% per year compounded annually. What is the amount after 3 years (in Birr)?

A. 19280
B. 18280
C. 17280
D. 16280

**Answer: C** — A = 10000(1+20/100)^3 = 17280 Birr.

### MCQ 367 [Statistics | Medium]

A data set has mean 40 and standard deviation 4. What is its coefficient of variation?

A. 10%
B. 5%
C. 20%
D. 15%

**Answer: A** — CV = SD/mean x 100% = 4/40 x 100% = 10%.

### MCQ 368 [Functions | Medium]

A student asks: what is the range of f(x) = 2(x - 5)^2 - 3?

A. y <= -3
B. y >= -3
C. y <= 5
D. y >= 5

**Answer: B** — Minimum value is -3 at x = 5 and parabola opens upward, so y >= -3.

### MCQ 369 [Logic and Proof | Medium]

What is the contrapositive of: If x is greater than 5, then x is positive?

A. If x is positive is false then x is greater than 5 is true
B. If x is positive then x is greater than 5
C. If x is greater than 5 is false then x is positive is false
D. If x is positive is false then x is greater than 5 is false

**Answer: D** — Contrapositive negates and swaps: (not q) -> (not p), logically equal to the original.

### MCQ 370 [Sequences | Easy]

A student asks: a geometric sequence has first term 5 and common ratio 2. What is term 8?

A. 800
B. 480
C. 640
D. 960

**Answer: C** — an = a1 r^(n-1) = 5 x 2^7 = 640.

### MCQ 371 [Sequences | Medium]

A student asks: find the sum to infinity of the geometric series with first term 48 and common ratio -1/2.

A. 27
B. 37
C. 42
D. 32

**Answer: D** — S = a1/(1-r) = 48/(1-(-1/2)) = 32.

### MCQ 372 [Trigonometry | Medium]

For revision practice, a circle has radius 3 cm. Using pi = 3.14, what is the arc length for a central angle of 90 degrees (in cm)?

A. 4.71
B. 6.21
C. 3.21
D. 7.71

**Answer: A** — Arc = 90/360 x 2 x 3.14 x 3 = 4.71 cm.

### MCQ 373 [Exp and Log | Medium]

For revision practice, a sample starts with 4000 units and halves every hour. How many units remain after 4 hours?

A. 312
B. 374
C. 250
D. 188

**Answer: C** — After 4 halvings: 4000/2^4 = 250.

### MCQ 374 [Statistics | Easy]

A student asks: what is the mean of the numbers 13, 21, 23, 2, 27?

A. 96/5
B. 86/5
C. 91/5
D. 81/5

**Answer: B** — Sum is 86; mean = 86/5 = 86/5.

### MCQ 375 [Business Maths | Easy]

An item costs Birr 600 before 25% VAT. What is the price including VAT (in Birr)?

A. 750
B. 810
C. 690
D. 870

**Answer: A** — 600 x (1+25/100) = 750 Birr.

### MCQ 376 [Coordinate Geometry | Easy]

For revision practice, what is the midpoint of the segment joining (-3, -5) and (5, 5)?

A. (2, 0)
B. (1, 1)
C. (0, -1)
D. (1, 0)

**Answer: D** — Average the coordinates: ((-3+5)/2, (-5+5)/2) = (1, 0).

### MCQ 377 [Calculus | Hard]

A student asks: for f(x) = 4x^3 + 6x^2 - 24x, one stationary point has x-coordinate -2. What is the x-coordinate of the other stationary point?

A. -2
B. 1
C. -1
D. 3

**Answer: B** — f'(x) = 12(x + 2)(x - 1), so stationary x values are -2 and 1.

### MCQ 378 [Sequences | Easy]

What is the arithmetic mean between 43 and 160?

A. 207/2
B. 203/2
C. 201/2
D. 205/2

**Answer: B** — (43+160)/2 = 203/2.

### MCQ 379 [Algebra | Hard]

For revision practice, worker A alone finishes a job in 5 hours and worker B alone in 20 hours. Working together, how many hours do they take?

A. 5
B. 4
C. 6
D. 3

**Answer: B** — Combined rate = 1/5+1/20; time = 1/(that rate) = 4 hours.

### MCQ 380 [Matrices | Easy]

Try this practice item: what is the determinant of the matrix [[-2, 4], [7, 6]]?

A. -28
B. -34
C. -46
D. -40

**Answer: D** — det = (-2)(6) - (4)(7) = -40.

### MCQ 381 [Vectors | Easy]

Try this practice item: what is the dot product of vectors (5, -8) and (-1, -3)?

A. 33
B. 26
C. 19
D. 12

**Answer: C** — 5(-1) + -8(-3) = 19.

### MCQ 382 [Vectors | Easy]

Try this practice item: what is the sum of vectors (9, 1) and (9, 10)?

A. (18, 11)
B. (18, 9)
C. (20, 11)
D. (0, -9)

**Answer: A** — Add components: (9+9, 1+10) = (18, 11).

### MCQ 383 [Matrices | Medium]

Try this practice item: in a matrix product AB, one row of A is (-4, 6, 3) and the matching column of B is (6, -6, -5). What is the corresponding entry of AB?

A. -59
B. -75
C. -83
D. -67

**Answer: B** — Dot the row with the column: -4(6)+6(-6)+3(-5) = -75.

### MCQ 384 [Business Maths | Easy]

A student asks: a trader buys goods for Birr 2000 and sells them at a 30% profit on cost. What is the selling price (in Birr)?

A. 3000
B. 2400
C. 2800
D. 2600

**Answer: D** — 2000 x (1+30/100) = 2600 Birr.

### MCQ 385 [Linear Programming | Medium]

Try this practice item: The feasible region has corner points (2,4), (9,2), (9,3). What is the minimum value of Z = 2x + 4y?

A. 24
B. 28
C. 20
D. 16

**Answer: C** — Z at corners is 20, 26, 30; minimum is 20.

### MCQ 386 [Algebra | Medium]

Try this practice item: in a class, 51 students study Biology, 36 study Chemistry and 11 study both. How many study at least one of the two subjects?

A. 98
B. 87
C. 65
D. 76

**Answer: D** — n(A union B) = 51+36-11 = 76.

### MCQ 387 [Algebra | Easy]

Try this practice item: simplify 2^7 / 2^2.

A. 42
B. 32
C. 22
D. 52

**Answer: B** — Subtract exponents: 2^(7-2) = 2^5 = 32.

### MCQ 388 [Calculus | Easy]

A student asks: find the limit as x approaches -1 of (1x^2 + 6x + 3).

A. -2
B. -6
C. 2
D. 6

**Answer: A** — Substitute x = -1: 1(-1)^2 + 6(-1) + 3 = -2.

### MCQ 389 [Sequences | Medium]

Try this practice item: evaluate the sum of (8k + 12) for k = 1 to 25.

A. 3100
B. 2700
C. 3300
D. 2900

**Answer: D** — 8 x 25(26)/2 + 12 x 25 = 2900.

### MCQ 390 [Probability | Medium]

Two fair dice are thrown. What is the probability that the sum is 9?

A. 1/10
B. 2/9
C. 1/9
D. 3/11

**Answer: C** — There are 4 favourable pairs out of 36, so P = 4/36 = 1/9.

### MCQ 391 [Sequences | Easy]

What is the arithmetic mean between 22 and 145?

A. 165/2
B. 171/2
C. 169/2
D. 167/2

**Answer: D** — (22+145)/2 = 167/2.

### MCQ 392 [Trigonometry | Medium]

For revision practice, what is the period, in degrees, of y = 6 sin(4x)?

A. 90
B. 150
C. 120
D. 60

**Answer: A** — Period = 360/4 = 90 degrees.

### MCQ 393 [Statistics | Easy]

Try this practice item: what is the median of the data 30, 48, 44, 26, 58, 47, 52?

A. 48
B. 52
C. 47
D. 44

**Answer: C** — Sorted data middle (4th) value is 47.

### MCQ 394 [Calculus | Hard]

Try this practice item: The function f(x) = 4x - 1 for x not equal to 6, and f(6) = k, is continuous at x = 6. What is k?

A. 23
B. 27
C. 19
D. 31

**Answer: A** — Continuity needs k = limit = 4(6) - 1 = 23.

### MCQ 395 [Business Maths | Medium]

Try this practice item: a machine costs Birr 100000. A buyer pays 20% down payment, then 24 monthly payments of Birr 4000. What is the total amount paid (in Birr)?

A. 124000
B. 116000
C. 112000
D. 120000

**Answer: B** — Down payment 20000 + 24 x 4000 = 116000 Birr.

### MCQ 396 [Business Maths | Easy]

Try this practice item: what is the simple interest on Birr 2000 at 8% per year for 3 years (in Birr)?

A. 680
B. 480
C. 580
D. 380

**Answer: B** — I = Prt = 2000 x 8/100 x 3 = 480 Birr.

### MCQ 397 [Matrices | Medium]

Try this practice item: solve the system 2x + 2y = 20 and 1x - 3y = -30. What is y?

A. 14
B. 8
C. 12
D. 10

**Answer: D** — Solving simultaneously gives x = 0, y = 10, so y = 10.

### MCQ 398 [Exp and Log | Easy]

Try this practice item: log(27) + log(20) equals log of what number?

A. 594
B. 540
C. 513
D. 567

**Answer: B** — log m + log n = log(mn), so log(27)+log(20) = log(540).

### MCQ 399 [Functions | Medium]

Try this practice item: what is the range of f(x) = 3(x + 2)^2 + 11?

A. y <= -2
B. y >= 11
C. y <= 11
D. y >= -2

**Answer: B** — Minimum value is 11 at x = -2 and parabola opens upward, so y >= 11.

### MCQ 400 [Calculus | Medium]

Try this practice item: a particle moves so its position is s(t) = 7t^2 + 3t metres. What is its velocity at t = 7 seconds (in m/s)?

A. 101
B. 106
C. 111
D. 96

**Answer: A** — v(t) = s'(t) = 14t + 3; v(7) = 101 m/s.

### MCQ 401 [Coordinate Geometry | Hard]

For the ellipse x^2/289 + y^2/64 = 1, what is the distance from the centre to each focus?

A. 17
B. 19
C. 13
D. 15

**Answer: D** — c^2 = a^2-b^2 = 289-64 = 225, so c = 15.

### MCQ 402 [Statistics | Easy]

Try this practice item: what is the mean of the numbers 7, 13, 25, 4, 23?

A. 67/5
B. 77/5
C. 72/5
D. 82/5

**Answer: C** — Sum is 72; mean = 72/5 = 72/5.

### MCQ 403 [Statistics | Medium]

Try this practice item: what is the population standard deviation of the two values 14 and 22?

A. 6
B. 4
C. 8
D. 2

**Answer: B** — Mean is 18, deviations are +/-4, so SD = 4.

### MCQ 404 [Calculus | Medium]

Find the limit as x approaches -6 of (x^2 + 6x )/(x + 6).

A. -6
B. -8
C. -4
D. -2

**Answer: A** — Factor numerator as (x + 6)(x), cancel, substitute x=-6: -6.

### MCQ 405 [Coordinate Geometry | Easy]

Try this practice item: what is the slope of the line through (4, -4) and (7, -11)?

A. -7/3
B. -1/3
C. -4/3
D. -10/3

**Answer: A** — Slope = (-11--4)/(7-4) = -7/3 = -7/3.

### MCQ 406 [Algebra | Medium]

A student asks: what is the remainder when P(x) = 5x^3 + 8x + 9 is divided by (x - 1)?

A. 16
B. 22
C. 34
D. 28

**Answer: B** — Remainder theorem: remainder is P(1) = 22.

### MCQ 407 [Geometry | Medium]

Using pi = 22/7, what is the volume of a cone of radius 6 cm and height 7 cm (in cm^3)?

A. 220
B. 264
C. 352
D. 308

**Answer: B** — Volume = 1/3 pi r^2 h = 1/3 x 22/7 x 6^2 x 7 = 264 cm^3.

### MCQ 408 [Statistics | Hard]

Try this practice item: grouped data has midpoint 10 frequency 5; midpoint 20 frequency 2; midpoint 30 frequency 2; midpoint 40 frequency 6. What is the estimated mean?

A. 29
B. 32
C. 23
D. 26

**Answer: D** — Mean = sum(fx)/sum(f) = 390/15 = 26.

### MCQ 409 [Statistics | Medium]

Try this practice item: a data set has mean 25 and standard deviation 5. What is its coefficient of variation?

A. 20%
B. 30%
C. 15%
D. 25%

**Answer: A** — CV = SD/mean x 100% = 5/25 x 100% = 20%.

### MCQ 410 [Calculus | Medium]

Try this practice item: evaluate the definite integral of 7x^2 from x = 0 to x = 2.

A. 62/3
B. 53/3
C. 56/3
D. 59/3

**Answer: C** — Antiderivative is 7x^3/3; evaluating 0 to 2 gives 56/3.

### MCQ 411 [Calculus | Medium]

Try this practice item: find the area under the line y = 1x above the x-axis from x = 0 to x = 4.

A. 10
B. 6
C. 12
D. 8

**Answer: D** — Integral of 1x from 0 to 4 is 1x^2/2 evaluated = 8 square units.

### MCQ 412 [Exp and Log | Medium]

A student asks: a sample starts with 4000 units and halves every hour. How many units remain after 2 hours?

A. 750
B. 1500
C. 1250
D. 1000

**Answer: D** — After 2 halvings: 4000/2^2 = 1000.

### MCQ 413 [Calculus | Hard]

Try this practice item: for f(x) = 4x^3 - 6x^2 - 72x, one stationary point has x-coordinate -2. What is the x-coordinate of the other stationary point?

A. 3
B. -2
C. 5
D. -3

**Answer: A** — f'(x) = 12(x + 2)(x - 3), so stationary x values are -2 and 3.

### MCQ 414 [Algebra | Hard]

Worker A alone finishes a job in 4 hours and worker B alone in 4 hours. Working together, how many hours do they take?

A. 2
B. 4
C. 3
D. 1

**Answer: A** — Combined rate = 1/4+1/4; time = 1/(that rate) = 2 hours.

### MCQ 415 [Probability | Medium]

Try this practice item: p(A) = 1/2, P(B) = 1/5 and P(A and B) = 1/10. What is P(A or B)?

A. 3/5
B. 5/7
C. 4/5
D. 1/2

**Answer: A** — P(A or B) = 1/2+1/5-1/10 = 3/5.

### MCQ 416 [Coordinate Geometry | Easy]

What is the distance between (4, 3) and (9, 15)?

A. 11
B. 15
C. 17
D. 13

**Answer: D** — sqrt(5^2+12^2) = 13.

### MCQ 417 [Statistics | Easy]

What is the mode of the data 18, 23, 28, 26, 47?

A. 18
B. 28
C. 23
D. 47

**Answer: C** — 23 occurs twice, more often than any other value.

### MCQ 418 [Business Maths | Hard]

A saver deposits Birr 3000 at the end of each year for 3 years into an account paying 10% compounded annually. How much is in the account at the end of year 3 (in Birr, nearest Birr)?

A. 9930
B. 9330
C. 11130
D. 10530

**Answer: A** — Ordinary annuity future value formula gives about 9930 Birr.

### MCQ 419 [Probability | Easy]

A bag has 4 red balls and 5 blue balls. One ball is drawn at random. What is the probability it is red?

A. 4/9
B. 2/5
C. 5/9
D. 6/11

**Answer: A** — P(red) = 4/9 = 4/9.

### MCQ 420 [Transformations | Medium]

The point (-8, 11) is enlarged from the origin with scale factor -2. What is its image?

A. (-16, -22)
B. (16, -22)
C. (16, 22)
D. (-22, 16)

**Answer: B** — Multiply coordinates by -2: (16, -22).

### MCQ 421 [Algebra | Medium]

Try this practice item: a bus travels 124 km in 4 hours, then 158 km in 4 hours. What is its average speed for the whole journey (in km/h)?

A. 149/4
B. 145/4
C. 141/4
D. 137/4

**Answer: C** — Average speed = total distance/total time = 282/8 = 141/4 km/h.

### MCQ 422 [Statistics | Medium]

Try this practice item: a distribution has mean 15, median 31 and standard deviation 5. What is Pearson's coefficient of skewness 3(mean-median)/SD?

A. -48/5
B. -38/5
C. -43/5
D. -53/5

**Answer: A** — 3(15-31)/5 = -48/5.

### MCQ 423 [Calculus | Medium]

If f(x) = 4x^3 + x^2, find f''(-3).

A. -76
B. -58
C. -64
D. -70

**Answer: D** — f''(x) = 24x + 2, so f''(-3) = -70.

### MCQ 424 [Functions | Medium]

For the equation x^2 + x - 56 = 0, what is the sum of the roots?

A. 5
B. -4
C. -1
D. 2

**Answer: C** — Factor as (x + 8)(x - 7)=0; roots are -8 and 7, so sum of the roots is -1.

### MCQ 425 [Sequences | Easy]

Try this practice item: an arithmetic sequence has first term 6 and common difference -6. What is term 15?

A. -84
B. -72
C. -66
D. -78

**Answer: D** — an = a1+(n-1)d = 6+14(-6) = -78.

### MCQ 426 [Calculus | Easy]

If f(x) = 2x^5 + x^2 + 16x, what is f'(x)?

A. 2x^4 + 2x
B. 10x^5 + 2x
C. 10x^4 + x
D. 10x^4 + 2x

**Answer: D** — Power rule term by term gives 10x^4 + 2x.

### MCQ 427 [Sequences | Medium]

Try this practice item: a sequence is defined by a1 = 3 and an = 3a(n-1) + 9. What is a5?

A. 603
B. 703
C. 803
D. 503

**Answer: A** — Terms: 3, 18, 63, 198, 603, so a5 = 603.

### MCQ 428 [Sequences | Medium]

Try this practice item: A student saves Birr 285 in month 1 and increases the saving by Birr 100 each month. How much does the student save in month 8 (in Birr)?

A. 885
B. 1085
C. 1185
D. 985

**Answer: D** — Arithmetic: 285+7 x 100 = 985 Birr.

### MCQ 429 [Exp and Log | Medium]

Try this practice item: solve log base 2 of (x - 6) = 3.

A. 8
B. 14
C. 26
D. 20

**Answer: B** — x - 6 = 2^3 = 8, so x = 14.

### MCQ 430 [Sequences | Medium]

Try this practice item: find the sum of the first 5 terms of the geometric sequence with first term 2 and common ratio 2.

A. 46
B. 94
C. 62
D. 78

**Answer: C** — Sn = a1(r^n-1)/(r-1) = 2(2^5-1)/1 = 62.

### MCQ 431 [Linear Programming | Medium]

Try this practice item: The feasible region has corner points (0,0), (5,0), (2,2), (0,8). What is the maximum value of Z = 5x + 7y?

A. 49
B. 56
C. 63
D. 70

**Answer: B** — Z at corners is 0, 25, 24, 56; maximum is 56.

### MCQ 432 [Vectors | Medium]

Try this practice item: vectors (7, 1) and (5, k) are perpendicular. What is k?

A. -35
B. -33
C. -37
D. -31

**Answer: A** — Dot product zero: 7(5) + 1k = 0, so k = -35.

### MCQ 433 [Matrices | Hard]

Try this practice item: for A = [[8, 6], [4, 4]], what is the top-left entry of A^-1?

A. 3/4
B. 1
C. 1/2
D. 1/3

**Answer: C** — det(A) = 8; top-left entry of inverse is d/det = 4/8 = 1/2.

### MCQ 434 [Calculus | Medium]

For revision practice, find the limit as x approaches infinity of (11x^2 + 4x)/(1x^2 + 8x).

A. 10
B. 12
C. 13
D. 11

**Answer: D** — Equal degrees: limit is leading ratio 11/1 = 11.

### MCQ 435 [Linear Programming | Medium]

Try this practice item: for the constraint 5x + 5y <= 46 with x = 4, what is the largest allowed value of y?

A. 36/5
B. 26/5
C. 21/5
D. 31/5

**Answer: B** — 5y <= 46-5(4) = 26, so y <= 26/5.

### MCQ 436 [Sequences | Medium]

Try this practice item: find the sum to infinity of the geometric series with first term 60 and common ratio 1/4.

A. 104
B. 80
C. 68
D. 92

**Answer: B** — S = a1/(1-r) = 60/(1-(1/4)) = 80.

### MCQ 437 [Calculus | Medium]

Find the limit as x approaches 0 of tan(4x)/tan(6x) (x in radians).

A. 1
B. 2/3
C. 1/2
D. 4/5

**Answer: B** — Use sin(kx)/x -> k, so the limit is 4/6 = 2/3.

### MCQ 438 [Coordinate Geometry | Medium]

A student asks: what is the centre of the circle (x - 3)^2 + (y - 8)^2 = 49?

A. (3, 8)
B. (3, -8)
C. (8, 3)
D. (-3, 8)

**Answer: A** — Compare with (x-h)^2+(y-k)^2=r^2: centre is (3, 8).

### MCQ 439 [Business Maths | Medium]

A machine worth Birr 50000 depreciates by 10% of its value each year. What is its value after 2 years (in Birr)?

A. 40500
B. 38000
C. 45500
D. 43000

**Answer: A** — 50000 x (1-10/100)^2 = 40500 Birr.

### MCQ 440 [Calculus | Hard]

A student asks: a rectangle has perimeter 68 cm. What is its maximum possible area (in cm^2)?

A. 323
B. 289
C. 306
D. 272

**Answer: B** — Maximum when it is a square of side 17 cm, area 17^2 = 289 cm^2.

### MCQ 441 [Functions | Medium]

Try this practice item: if f(x) = 7x + 11, what is f^-1(4)?

A. -3
B. 1
C. -1
D. 3

**Answer: C** — Solve 7x + 11 = 4, giving x = -1.

### MCQ 442 [Exp and Log | Easy]

A student asks: what is log base 2 of 64?

A. 7
B. 8
C. 5
D. 6

**Answer: D** — 2^6 = 64, so log base 2 of 64 is 6.

### MCQ 443 [Calculus | Easy]

Try this practice item: find the indefinite integral of (12x + 11) dx.

A. 6x^2 + 11x + C
B. 6x^2 + 11 + C
C. 12x^2 + 11x + C
D. 6x + 11x + C

**Answer: A** — Integrate term by term: 6x^2 + 11x + C.

### MCQ 444 [Calculus | Hard]

Try this practice item: if f(x) = 6x(x^3 + 2), what is f'(x)?

A. 24x^3 + 2
B. 6x^3 + 12
C. 24x^3 + 12
D. 18x^3 + 12

**Answer: C** — Expand to 6x^4 + 12x, then differentiate: 24x^3 + 12.

### MCQ 445 [Sequences | Medium]

Try this practice item: find the sum of the first 12 terms of the arithmetic sequence with first term 13 and common difference 2.

A. 300
B. 288
C. 276
D. 312

**Answer: B** — an = 35, so Sn = 12/2 x (13+35) = 288.

### MCQ 446 [Probability | Hard]

Try this practice item: a bag has 8 red and 8 blue balls. Two balls are drawn without replacement. What is the probability both are red?

A. 7/30
B. 4/15
C. 7/31
D. 9/32

**Answer: A** — P = 8/16 x 7/15 = 7/30.

### MCQ 447 [Matrices | Hard]

Try this practice item: what is the area of the triangle with vertices (3,-2), (11,-2) and (3,4)?

A. 29
B. 24
C. 19
D. 34

**Answer: B** — Base 8 and height 6 (or determinant formula): area = 1/2 x 8 x 6 = 24.

### MCQ 448 [Calculus | Medium]

Differentiate y = 6 e^(6x).

A. 6 e^(6x)
B. 6 e^(x)
C. 36 e^(x)
D. 36 e^(6x)

**Answer: D** — Apply the standard derivative and chain rule to get 36 e^(6x).

### MCQ 449 [Trigonometry | Easy]

What is the exact value of sin(720 degrees)?

A. 1/sqrt(3)
B. sqrt(3)/2
C. 0
D. sqrt(3)

**Answer: C** — 720 degrees is the same direction as 0 degrees; sin(0 degrees) = 0.

### MCQ 450 [Calculus | Medium]

A student asks: find the slope of the tangent to y = 2x^3 - 7x at x = -2.

A. 11
B. 23
C. 17
D. 29

**Answer: C** — y' = 6x^2 - 7; at x=-2, slope = 17.

### MCQ 451 [Probability | Medium]

Try this practice item: in how many ways can 3 distinct prizes be awarded to 6 students if no student gets more than one prize?

A. 105
B. 150
C. 135
D. 120

**Answer: D** — Order matters: 6P3 = 120.

### MCQ 452 [Statistics | Medium]

Try this practice item: what is the population variance of the data 12, 15, 18?

A. 6
B. 14
C. 10
D. 2

**Answer: A** — Mean is 15; variance = (3^2+0+3^2)/3 = 6.

### MCQ 453 [Algebra | Medium]

Try this practice item: solve the inequality -2x + 11 > -1.

A. x < -6
B. x > 6
C. x > -6
D. x < 6

**Answer: D** — Isolate x; dividing by a negative flips the sign: x < 6.

### MCQ 454 [Functions | Easy]

Try this practice item: what is the discriminant of 4x^2 + 5x - 5 = 0?

A. 113
B. 121
C. 97
D. 105

**Answer: D** — D = b^2-4ac = 5^2-4(4)(-5) = 105.

### MCQ 455 [Complex Numbers | Medium]

What is (6 - 6i)(9 + 3i)?

A. 72 - 36i
B. 74 - 36i
C. 72 + 36i
D. 36 - 36i

**Answer: A** — Expand using i^2=-1: real 6(9)--6(3)=72, imaginary 6(3)- 6(9)=-36.

### MCQ 456 [Trigonometry | Medium]

Angle x is acute and sin x = 8/17 and cos x = 15/17. What is tan x?

A. 10/17
B. 3/5
C. 1/2
D. 8/15

**Answer: D** — tan x = sin x / cos x = (8/17)/(15/17) = 8/15.

### MCQ 457 [Probability | Medium]

Events A and B are independent with P(A) = 1/5 and P(B) = 4/5. What is P(A and B)?

A. 1/5
B. 4/25
C. 2/9
D. 2/13

**Answer: B** — Independent: P(A and B) = 1/5 x 4/5 = 4/25.

### MCQ 458 [Functions | Medium]

A student asks: if f(x) = 3x + 4 and g(x) = 6x + 5, what is (f o g)(3)?

A. 70
B. 76
C. 79
D. 73

**Answer: D** — g(3) = 23, then f(23) = 73.

### MCQ 459 [Business Maths | Medium]

Birr 5000 is invested at 20% per year compounded annually. What is the amount after 2 years (in Birr)?

A. 7700
B. 6700
C. 7200
D. 8200

**Answer: C** — A = 5000(1+20/100)^2 = 7200 Birr.

### MCQ 460 [Probability | Medium]

Try this practice item: a committee of 2 students is chosen from 10 students. How many different committees are possible?

A. 50
B. 55
C. 40
D. 45

**Answer: D** — Order does not matter: 10C2 = 45.

### MCQ 461 [Calculus | Medium]

A student asks: differentiate y = (5x - 5)^4 with respect to x.

A. 5(5x - 5)^3
B. 20(5x - 5)^4
C. 4(5x - 5)^3
D. 20(5x - 5)^3

**Answer: D** — Chain rule: 4(5x - 5)^3 x 5 = 20(5x - 5)^3.

### MCQ 462 [Exp and Log | Medium]

Try this practice item: solve 3^(4x) = 6561.

A. 2
B. 1
C. 4
D. 3

**Answer: A** — Write RHS as 3^8; equate exponents 4x = 8, so x = 2.

### MCQ 463 [Linear Programming | Hard]

Try this practice item: a workshop makes at most 29 items per day in total. Item A gives Birr 300 profit each and item B gives Birr 700 profit each, with no other limits except non-negative production. What is the maximum daily profit (in Birr)?

A. 19700
B. 20300
C. 20900
D. 21500

**Answer: B** — Make only the higher-profit item: 29 x 700 = 20300 Birr.

### MCQ 464 [Business Maths | Easy]

An item costs Birr 1200 before 20% VAT. What is the price including VAT (in Birr)?

A. 1680
B. 1560
C. 1320
D. 1440

**Answer: D** — 1200 x (1+20/100) = 1440 Birr.

### MCQ 465 [Business Maths | Easy]

A student asks: a price changes from Birr 1000 to Birr 900. What is the percentage decrease?

A. 5%
B. 20%
C. 10%
D. 15%

**Answer: C** — Change 100 on original 1000: 100/1000 x 100% = 10%.

### MCQ 466 [Logic and Proof | Medium]

What is the contrapositive of: If a student passes all subjects, then the student is promoted?

A. If the student is promoted is false then a student passes all subjects is true
B. If the student is promoted then a student passes all subjects
C. If the student is promoted is false then a student passes all subjects is false
D. If a student passes all subjects is false then the student is promoted is false

**Answer: C** — Contrapositive negates and swaps: (not q) -> (not p), logically equal to the original.

### MCQ 467 [Rational Functions | Medium]

Try this practice item: what is the domain of f(x) = 1/[(x - 6)(x - 10)]?

A. All real x except 6 and -10
B. All real x except -6 and 10
C. All real x except 6 and 10
D. All real x except -6 and -10

**Answer: C** — Denominator is zero at x = 6 and x = 10, so exclude both.

### MCQ 468 [Statistics | Hard]

Try this practice item: for the ordered data 19, 25, 31, 37, 40, 41, 46, 53, 69, using medians of the lower and upper halves as quartiles, what is the interquartile range?

A. 41/2
B. 47/2
C. 45/2
D. 43/2

**Answer: D** — Q1 = 28 and Q3 = 99/2, so IQR = 43/2.

### MCQ 469 [Functions | Easy]

Try this practice item: if f(x) = 4x^2 - 6x + 5, what is f(3)?

A. 33
B. 28
C. 23
D. 18

**Answer: C** — f(3) = 4(3)^2 - 6(3) + 5 = 23.

### MCQ 470 [Functions | Easy]

What is the discriminant of 4x^2 + 10x  = 0?

A. 116
B. 100
C. 92
D. 108

**Answer: B** — D = b^2-4ac = 10^2-4(4)(0) = 100.

### MCQ 471 [Sequences | Easy]

What is the positive geometric mean between 225 and 361?

A. 291
B. 285
C. 288
D. 282

**Answer: B** — sqrt(225 x 361) = sqrt(81225) = 285.

### MCQ 472 [Calculus | Easy]

In an exam-style question, find the indefinite integral of (6x + 6) dx.

A. 3x^2 + 6x + C
B. 3x + 6x + C
C. 3x^2 + 6 + C
D. 6x^2 + 6x + C

**Answer: A** — Integrate term by term: 3x^2 + 6x + C.

### MCQ 473 [Calculus | Medium]

Try this practice item: find the slope of the tangent to y = 3x^3 - 2x at x = 3.

A. 91
B. 85
C. 79
D. 73

**Answer: C** — y' = 9x^2 - 2; at x=3, slope = 79.

### MCQ 474 [Statistics | Medium]

In an exam-style question, a distribution has mean 16, median 39 and standard deviation 10. What is Pearson's coefficient of skewness 3(mean-median)/SD?

A. -79/10
B. -49/10
C. -69/10
D. -59/10

**Answer: C** — 3(16-39)/10 = -69/10.

### MCQ 475 [Calculus | Hard]

A rectangle has perimeter 24 cm. What is its maximum possible area (in cm^2)?

A. 42
B. 30
C. 48
D. 36

**Answer: D** — Maximum when it is a square of side 6 cm, area 6^2 = 36 cm^2.

### MCQ 476 [Sequences | Easy]

Try this practice item: a geometric sequence has first term 5 and common ratio -2. What is term 5?

A. 80
B. 100
C. 120
D. 60

**Answer: A** — an = a1 r^(n-1) = 5 x -2^4 = 80.

### MCQ 477 [Complex Numbers | Medium]

What is (9 - i)(-3 + 9i)?

A. -18 + 84i
B. -18 - 84i
C. -36 + 84i
D. -16 + 84i

**Answer: A** — Expand using i^2=-1: real 9(-3)--1(9)=-18, imaginary 9(9)- 1(-3)=84.

### MCQ 478 [Sequences | Medium]

In an exam-style question, find the sum of the first 7 terms of the geometric sequence with first term 2 and common ratio 2.

A. 382
B. 318
C. 254
D. 190

**Answer: C** — Sn = a1(r^n-1)/(r-1) = 2(2^7-1)/1 = 254.

### MCQ 479 [Exp and Log | Medium]

Try this practice item: a sample starts with 800 units and halves every hour. How many units remain after 2 hours?

A. 250
B. 200
C. 150
D. 300

**Answer: B** — After 2 halvings: 800/2^2 = 200.

### MCQ 480 [Calculus | Medium]

Differentiate y = 3 cos(3x).

A. 9 sin(3x)
B. -3 sin(3x)
C. -9 cos(3x)
D. -9 sin(3x)

**Answer: D** — Apply the standard derivative and chain rule to get -9 sin(3x).

### MCQ 481 [Coordinate Geometry | Easy]

In an exam-style question, what is the slope of the line through (8, 8) and (10, -2)?

A. -3
B. -5
C. -4
D. -6

**Answer: B** — Slope = (-2-8)/(10-8) = -10/2 = -5.

### MCQ 482 [Statistics | Medium]

In an exam-style question, a data set has mean 20 and standard deviation 2. What is its coefficient of variation?

A. 5%
B. 10%
C. 15%
D. 20%

**Answer: B** — CV = SD/mean x 100% = 2/20 x 100% = 10%.

### MCQ 483 [Calculus | Medium]

For revision practice, find the limit as x approaches -6 of (x^2 + 8x + 12)/(x + 6).

A. -4
B. -6
C. -2
D. 0

**Answer: A** — Factor numerator as (x + 6)(x + 2), cancel, substitute x=-6: -4.

### MCQ 484 [Matrices | Medium]

Solve the system 6x + 1y = 14 and 1x + 3y = 8. What is x?

A. 2
B. 0
C. 4
D. 6

**Answer: A** — Solving simultaneously gives x = 2, y = 2, so x = 2.

### MCQ 485 [Algebra | Medium]

In an exam-style question, a bus travels 92 km in 2 hours, then 112 km in 4 hours. What is its average speed for the whole journey (in km/h)?

A. 39
B. 44
C. 29
D. 34

**Answer: D** — Average speed = total distance/total time = 204/6 = 34 km/h.

### MCQ 486 [Linear Programming | Medium]

In an exam-style question, The feasible region has corner points (4,7), (8,4), (10,3). What is the minimum value of Z = 4x + 2y?

A. 38
B. 34
C. 30
D. 26

**Answer: C** — Z at corners is 30, 40, 46; minimum is 30.

### MCQ 487 [Calculus | Easy]

Find the limit as x approaches -4 of (4x^2 + x - 3).

A. 57
B. 61
C. 65
D. 53

**Answer: A** — Substitute x = -4: 4(-4)^2 + (-4) - 3 = 57.

### MCQ 488 [Statistics | Medium]

In an exam-style question, what is the population variance of the data 8, 11, 14?

A. 14
B. 2
C. 6
D. 10

**Answer: C** — Mean is 11; variance = (3^2+0+3^2)/3 = 6.

### MCQ 489 [Sequences | Medium]

In an exam-style question, find the sum of the first 10 terms of the arithmetic sequence with first term 21 and common difference 5.

A. 425
B. 435
C. 445
D. 455

**Answer: B** — an = 66, so Sn = 10/2 x (21+66) = 435.

### MCQ 490 [Trigonometry | Medium]

A student asks: what is the period, in degrees, of y = 5 sin(4x)?

A. 150
B. 120
C. 60
D. 90

**Answer: D** — Period = 360/4 = 90 degrees.

### MCQ 491 [Algebra | Medium]

Try this practice item: what is the remainder when P(x) = 4x^3 - 7x - 9 is divided by (x + 4)?

A. -237
B. -243
C. -225
D. -231

**Answer: A** — Remainder theorem: remainder is P(-4) = -237.

### MCQ 492 [Linear Programming | Hard]

In an exam-style question, a workshop makes at most 16 items per day in total. Item A gives Birr 900 profit each and item B gives Birr 800 profit each, with no other limits except non-negative production. What is the maximum daily profit (in Birr)?

A. 16000
B. 14400
C. 17600
D. 12800

**Answer: B** — Make only the higher-profit item: 16 x 900 = 14400 Birr.

### MCQ 493 [Matrices | Hard]

In an exam-style question, what is the area of the triangle with vertices (2,1), (6,1) and (2,7)?

A. 12
B. 17
C. 7
D. 22

**Answer: A** — Base 4 and height 6 (or determinant formula): area = 1/2 x 4 x 6 = 12.

### MCQ 494 [Algebra | Medium]

Try this practice item: solve |x - 8| = 12.

A. x = 4 or x = -4
B. x = 20 or x = -4
C. x = 20 or x = -2
D. x = 20 or x = 4

**Answer: B** — x - 8 = 12 or x - 8 = -12, so x = 20 or x = -4.

### MCQ 495 [Business Maths | Easy]

Try this practice item: a trader buys goods for Birr 800 and sells them at a 30% profit on cost. What is the selling price (in Birr)?

A. 1200
B. 960
C. 1120
D. 1040

**Answer: D** — 800 x (1+30/100) = 1040 Birr.

### MCQ 496 [Sequences | Easy]

In an exam-style question, an arithmetic sequence has first term 10 and common difference 6. What is term 14?

A. 100
B. 88
C. 82
D. 94

**Answer: B** — an = a1+(n-1)d = 10+13(6) = 88.

### MCQ 497 [Statistics | Medium]

In an exam-style question, what is the population standard deviation of the two values 35 and 45?

A. 9
B. 5
C. 3
D. 7

**Answer: B** — Mean is 40, deviations are +/-5, so SD = 5.

### MCQ 498 [Functions | Medium]

In an exam-style question, what is the range of f(x) = 3(x + 1)^2 + 5?

A. y <= 5
B. y >= 5
C. y >= -1
D. y <= -1

**Answer: B** — Minimum value is 5 at x = -1 and parabola opens upward, so y >= 5.

### MCQ 499 [Coordinate Geometry | Medium]

Try this practice item: what is the centre of the circle (x - 3)^2 + (y + 7)^2 = 4?

A. (-3, -7)
B. (3, 7)
C. (-7, 3)
D. (3, -7)

**Answer: D** — Compare with (x-h)^2+(y-k)^2=r^2: centre is (3, -7).

### MCQ 500 [Transformations | Medium]

The point (-8, -7) is reflected in the x-axis. What is its image?

A. (7, -8)
B. (8, 7)
C. (-8, 7)
D. (-8, -7)

**Answer: C** — x stays, y changes sign: (-8, 7).

### MCQ 501 [Calculus | Medium]

In an exam-style question, a particle moves so its position is s(t) = 2t^2 + 19t metres. What is its velocity at t = 2 seconds (in m/s)?

A. 32
B. 37
C. 27
D. 22

**Answer: C** — v(t) = s'(t) = 4t + 19; v(2) = 27 m/s.

### MCQ 502 [Rational Functions | Medium]

In an exam-style question, what is the domain of f(x) = 1/[(x + 5)(x - 6)]?

A. All real x except -5 and -6
B. All real x except 5 and 6
C. All real x except 5 and -6
D. All real x except -5 and 6

**Answer: D** — Denominator is zero at x = -5 and x = 6, so exclude both.

### MCQ 503 [Functions | Medium]

Try this practice item: if f(x) = 2x - 4 and g(x) = 6x - 1, what is (f o g)(6)?

A. 64
B. 70
C. 68
D. 66

**Answer: D** — g(6) = 35, then f(35) = 66.

### MCQ 504 [Matrices | Easy]

In an exam-style question, what is the determinant of the matrix [[1, 8], [7, -4]]?

A. -60
B. -48
C. -66
D. -54

**Answer: A** — det = (1)(-4) - (8)(7) = -60.

### MCQ 505 [Algebra | Easy]

In an exam-style question, simplify 5^5 / 5^1.

A. 625
B. 1041
C. 833
D. 417

**Answer: A** — Subtract exponents: 5^(5-1) = 5^4 = 625.

### MCQ 506 [Trigonometry | Medium]

Angle x is acute and sin x = 3/5 and cos x = 4/5. What is tan x?

A. 1
B. 3/5
C. 5/6
D. 3/4

**Answer: D** — tan x = sin x / cos x = (3/5)/(4/5) = 3/4.

### MCQ 507 [Calculus | Medium]

Find the limit as x approaches 0 of sin(6x)/(7x) (x in radians).

A. 1
B. 6/7
C. 3/4
D. 8/9

**Answer: B** — Use sin(kx)/x -> k, so the limit is 6/7 = 6/7.

### MCQ 508 [Linear Programming | Medium]

In an exam-style question, The feasible region has corner points (0,0), (6,0), (2,5), (0,5). What is the maximum value of Z = 9x + 5y?

A. 72
B. 63
C. 45
D. 54

**Answer: D** — Z at corners is 0, 54, 43, 25; maximum is 54.

### MCQ 509 [Business Maths | Medium]

In an exam-style question, a machine costs Birr 50000. A buyer pays 20% down payment, then 36 monthly payments of Birr 2000. What is the total amount paid (in Birr)?

A. 84000
B. 82000
C. 86000
D. 80000

**Answer: B** — Down payment 10000 + 36 x 2000 = 82000 Birr.

### MCQ 510 [Algebra | Medium]

In an exam-style question, solve the inequality -3x + 9 > -6.

A. x > -5
B. x > 5
C. x < 5
D. x < -5

**Answer: C** — Isolate x; dividing by a negative flips the sign: x < 5.

### MCQ 511 [Business Maths | Easy]

Try this practice item: a price changes from Birr 500 to Birr 300. What is the percentage decrease?

A. 35%
B. 50%
C. 40%
D. 45%

**Answer: C** — Change 200 on original 500: 200/500 x 100% = 40%.

### MCQ 512 [Exp and Log | Easy]

In an exam-style question, log(23) + log(24) equals log of what number?

A. 552
B. 598
C. 529
D. 575

**Answer: A** — log m + log n = log(mn), so log(23)+log(24) = log(552).

### MCQ 513 [Vectors | Easy]

In an exam-style question, what is the dot product of vectors (-8, -1) and (-2, 3)?

A. 27
B. 13
C. 6
D. 20

**Answer: B** — -8(-2) + -1(3) = 13.

### MCQ 514 [Sequences | Medium]

In an exam-style question, find the sum to infinity of the geometric series with first term 72 and common ratio -1/2.

A. 41
B. 55
C. 48
D. 62

**Answer: C** — S = a1/(1-r) = 72/(1-(-1/2)) = 48.

### MCQ 515 [Matrices | Medium]

In an exam-style question, in a matrix product AB, one row of A is (-4, 7, 1) and the matching column of B is (-6, -4, -5). What is the corresponding entry of AB?

A. 7
B. -17
C. -9
D. -1

**Answer: C** — Dot the row with the column: -4(-6)+7(-4)+1(-5) = -9.

### MCQ 516 [Calculus | Medium]

In an exam-style question, evaluate the definite integral of 2x^3 from x = 0 to x = 5.

A. 623/2
B. 625/2
C. 629/2
D. 627/2

**Answer: B** — Antiderivative is 2x^4/4; evaluating 0 to 5 gives 625/2.

### MCQ 517 [Coordinate Geometry | Easy]

A student asks: what is the midpoint of the segment joining (6, -5) and (4, 1)?

A. (5, -1)
B. (4, -3)
C. (6, -2)
D. (5, -2)

**Answer: D** — Average the coordinates: ((6+4)/2, (-5+1)/2) = (5, -2).

### MCQ 518 [Vectors | Easy]

In an exam-style question, what is the sum of vectors (-2, -3) and (11, 2)?

A. (-13, -5)
B. (11, -1)
C. (9, -1)
D. (9, -3)

**Answer: C** — Add components: (-2+11, -3+2) = (9, -1).

### MCQ 519 [Calculus | Medium]

Try this practice item: differentiate y = (7x + 9)^3 with respect to x.

A. 3(7x + 9)^2
B. 21(7x + 9)^2
C. 7(7x + 9)^2
D. 21(7x + 9)^3

**Answer: B** — Chain rule: 3(7x + 9)^2 x 7 = 21(7x + 9)^2.

### MCQ 520 [Calculus | Hard]

For f(x) = 2x^3 - 3x^2 , one stationary point has x-coordinate 0. What is the x-coordinate of the other stationary point?

A. 3
B. 1
C. 0
D. -1

**Answer: B** — f'(x) = 6(x)(x - 1), so stationary x values are 0 and 1.

### MCQ 521 [Functions | Medium]

In an exam-style question, if f(x) = 4x + 4, what is f^-1(44)?

A. 14
B. 12
C. 8
D. 10

**Answer: D** — Solve 4x + 4 = 44, giving x = 10.

### MCQ 522 [Exp and Log | Medium]

In an exam-style question, solve 2^(1x) = 8.

A. 3
B. 2
C. 4
D. 5

**Answer: A** — Write RHS as 2^3; equate exponents 1x = 3, so x = 3.

### MCQ 523 [Probability | Medium]

Try this practice item: events A and B are independent with P(A) = 3/5 and P(B) = 2/5. What is P(A and B)?

A. 7/25
B. 8/27
C. 6/25
D. 3/13

**Answer: C** — Independent: P(A and B) = 3/5 x 2/5 = 6/25.

### MCQ 524 [Statistics | Hard]

In an exam-style question, for the ordered data 14, 14, 15, 24, 36, 42, 49, 54, 61, using medians of the lower and upper halves as quartiles, what is the interquartile range?

A. 45
B. 33
C. 41
D. 37

**Answer: D** — Q1 = 29/2 and Q3 = 103/2, so IQR = 37.

### MCQ 525 [Algebra | Hard]

Worker A alone finishes a job in 4 hours and worker B alone in 12 hours. Working together, how many hours do they take?

A. 2
B. 3
C. 5
D. 4

**Answer: B** — Combined rate = 1/4+1/12; time = 1/(that rate) = 3 hours.

### MCQ 526 [Statistics | Hard]

In an exam-style question, grouped data has midpoint 10 frequency 6; midpoint 20 frequency 2; midpoint 30 frequency 5; midpoint 40 frequency 5. What is the estimated mean?

A. 25
B. 28
C. 31
D. 22

**Answer: A** — Mean = sum(fx)/sum(f) = 450/18 = 25.

### MCQ 527 [Algebra | Easy]

Try this practice item: simplify sqrt(150) in the form m sqrt(6). What is m?

A. 7
B. 9
C. 3
D. 5

**Answer: D** — sqrt(150) = sqrt(25 x 6) = 5 sqrt(6), so m = 5.

### MCQ 528 [Calculus | Medium]

A student asks: if f(x) = 2x^3 - 7x^2, find f''(4).

A. 28
B. 46
C. 40
D. 34

**Answer: D** — f''(x) = 12x - 14, so f''(4) = 34.

### MCQ 529 [Matrices | Hard]

In an exam-style question, for A = [[8, -3], [-2, 8]], what is the top-left entry of A^-1?

A. 4/29
B. 2/15
C. 5/29
D. 6/31

**Answer: A** — det(A) = 58; top-left entry of inverse is d/det = 8/58 = 4/29.

### MCQ 530 [Calculus | Medium]

Find the area under the line y = 6x above the x-axis from x = 0 to x = 4.

A. 36
B. 72
C. 48
D. 60

**Answer: C** — Integral of 6x from 0 to 4 is 6x^2/2 evaluated = 48 square units.

### MCQ 531 [Business Maths | Medium]

In an exam-style question, birr 5000 is invested at 20% per year compounded annually. What is the amount after 3 years (in Birr)?

A. 9140
B. 8640
C. 9640
D. 8140

**Answer: B** — A = 5000(1+20/100)^3 = 8640 Birr.

### MCQ 532 [Functions | Medium]

For the equation x^2 + 6x + 5 = 0, what is the sum of the roots?

A. -9
B. 0
C. -6
D. -3

**Answer: C** — Factor as (x + 5)(x + 1)=0; roots are -5 and -1, so sum of the roots is -6.

### MCQ 533 [Probability | Medium]

In an exam-style question, a committee of 3 students is chosen from 10 students. How many different committees are possible?

A. 150
B. 105
C. 135
D. 120

**Answer: D** — Order does not matter: 10C3 = 120.

### MCQ 534 [Exp and Log | Medium]

In an exam-style question, solve log base 2 of (x - 1) = 3.

A. 10
B. 8
C. 9
D. 11

**Answer: C** — x - 1 = 2^3 = 8, so x = 9.

### MCQ 535 [Calculus | Hard]

In an exam-style question, if f(x) = 3x(x^3 + 6), what is f'(x)?

A. 9x^3 + 18
B. 12x^3 + 18
C. 12x^3 + 6
D. 3x^3 + 18

**Answer: B** — Expand to 3x^4 + 18x, then differentiate: 12x^3 + 18.

### MCQ 536 [Statistics | Easy]

In an exam-style question, what is the mean of the numbers 22, 21, 12, 5, 5?

A. 17
B. 15
C. 11
D. 13

**Answer: D** — Sum is 65; mean = 65/5 = 13.

### MCQ 537 [Vectors | Medium]

In an exam-style question, vectors (2, -2) and (5, k) are perpendicular. What is k?

A. 9
B. 7
C. 3
D. 5

**Answer: D** — Dot product zero: 2(5) + -2k = 0, so k = 5.

### MCQ 538 [Statistics | Easy]

What is the mode of the data 17, 19, 29, 19, 45?

A. 45
B. 17
C. 19
D. 29

**Answer: C** — 19 occurs twice, more often than any other value.

### MCQ 539 [Probability | Medium]

In an exam-style question, p(A) = 1/5, P(B) = 1/5 and P(A and B) = 1/10. What is P(A or B)?

A. 3/10
B. 2/5
C. 5/12
D. 3/11

**Answer: A** — P(A or B) = 1/5+1/5-1/10 = 3/10.

### MCQ 540 [Geometry | Medium]

Using pi = 22/7, what is the volume of a cone of radius 3 cm and height 7 cm (in cm^3)?

A. 77
B. 55
C. 88
D. 66

**Answer: D** — Volume = 1/3 pi r^2 h = 1/3 x 22/7 x 3^2 x 7 = 66 cm^3.

### MCQ 541 [Probability | Medium]

Try this practice item: two fair dice are thrown. What is the probability that the sum is 5?

A. 1/10
B. 2/9
C. 1/9
D. 3/11

**Answer: C** — There are 4 favourable pairs out of 36, so P = 4/36 = 1/9.

### MCQ 542 [Sequences | Medium]

In an exam-style question, evaluate the sum of (6k + 12) for k = 1 to 25.

A. 2250
B. 2100
C. 2550
D. 2400

**Answer: A** — 6 x 25(26)/2 + 12 x 25 = 2250.

### MCQ 543 [Linear Programming | Medium]

In an exam-style question, for the constraint 6x + 4y <= 39 with x = 3, what is the largest allowed value of y?

A. 29/4
B. 21/4
C. 17/4
D. 25/4

**Answer: B** — 4y <= 39-6(3) = 21, so y <= 21/4.

### MCQ 544 [Algebra | Medium]

In an exam-style question, in a class, 28 students study Biology, 21 study Chemistry and 4 study both. How many study at least one of the two subjects?

A. 49
B. 45
C. 53
D. 41

**Answer: B** — n(A union B) = 28+21-4 = 45.

### MCQ 545 [Trigonometry | Medium]

A student asks: a circle has radius 7 cm. Using pi = 3.14, what is the arc length for a central angle of 120 degrees (in cm)?

A. 18.15
B. 11.15
C. 14.65
D. 21.65

**Answer: C** — Arc = 120/360 x 2 x 3.14 x 7 = 14.65 cm.

### MCQ 546 [Functions | Easy]

In an exam-style question, if f(x) = 5x^2 - 8x + 4, what is f(1)?

A. 11
B. -4
C. 6
D. 1

**Answer: D** — f(1) = 5(1)^2 - 8(1) + 4 = 1.

### MCQ 547 [Probability | Easy]

In an exam-style question, a bag has 8 red balls and 7 blue balls. One ball is drawn at random. What is the probability it is red?

A. 1/2
B. 10/17
C. 8/15
D. 3/5

**Answer: C** — P(red) = 8/15 = 8/15.

### MCQ 548 [Sequences | Medium]

In an exam-style question, A student saves Birr 496 in month 1 and increases the saving by Birr 250 each month. How much does the student save in month 6 (in Birr)?

A. 1996
B. 1496
C. 1746
D. 2246

**Answer: C** — Arithmetic: 496+5 x 250 = 1746 Birr.

### MCQ 549 [Trigonometry | Medium]

A student asks: in a triangle, sides a = 16 and b = 16 include a 90 degree angle. What is c^2, where c is the opposite side?

A. 532
B. 512
C. 522
D. 502

**Answer: B** — Cosine rule: c^2 = 16^2+16^2-2(16)(16)cos90 = 512.

### MCQ 550 [Business Maths | Easy]

In an exam-style question, what is the simple interest on Birr 12000 at 5% per year for 6 years (in Birr)?

A. 4200
B. 4800
C. 3000
D. 3600

**Answer: D** — I = Prt = 12000 x 5/100 x 6 = 3600 Birr.

### MCQ 551 [Calculus | Hard]

In an exam-style question, The function f(x) = 7x + 8 for x not equal to 1, and f(1) = k, is continuous at x = 1. What is k?

A. 8
B. 15
C. 22
D. 29

**Answer: B** — Continuity needs k = limit = 7(1) + 8 = 15.

### MCQ 552 [Calculus | Medium]

A student asks: find the limit as x approaches infinity of (7x^2 + 9x)/(8x^2 + 5x).

A. 7/9
B. 7/8
C. 1
D. 9/10

**Answer: B** — Equal degrees: limit is leading ratio 7/8 = 7/8.

### MCQ 553 [Functions | Medium]

In an exam-style question, if f(x) = 3x - 4 and g(x) = 6x - 1, what is (f o g)(5)?

A. 80
B. 89
C. 83
D. 86

**Answer: C** — g(5) = 29, then f(29) = 83.

### MCQ 554 [Business Maths | Medium]

Try this practice item: a business has fixed costs of Birr 12000. Each unit sells for Birr 500 and costs Birr 300 to make. How many units must be sold to break even?

A. 60
B. 70
C. 80
D. 50

**Answer: A** — Break-even = 12000/(500-300) = 60 units.

### MCQ 555 [Calculus | Medium]

Try this practice item: find the limit as x approaches infinity of (9x^2 + 6x)/(3x^2 + 5x).

A. 2
B. 5
C. 3
D. 4

**Answer: C** — Equal degrees: limit is leading ratio 9/3 = 3.

### MCQ 556 [Algebra | Easy]

Work this out: simplify 3^7 / 3^2.

A. 162
B. 243
C. 405
D. 324

**Answer: B** — Subtract exponents: 3^(7-2) = 3^5 = 243.

### MCQ 557 [Statistics | Easy]

Work this out: what is the mean of the numbers 20, 13, 30, 16, 21?

A. 22
B. 18
C. 24
D. 20

**Answer: D** — Sum is 100; mean = 100/5 = 20.

### MCQ 558 [Functions | Medium]

Work this out: if f(x) = 5x - 8, what is f^-1(-3)?

A. 5
B. 1
C. 3
D. -1

**Answer: B** — Solve 5x - 8 = -3, giving x = 1.

### MCQ 559 [Matrices | Medium]

In an exam-style question, solve the system 6x + 1y = -14 and 1x + 2y = 16. What is y?

A. 12
B. 14
C. 8
D. 10

**Answer: D** — Solving simultaneously gives x = -4, y = 10, so y = 10.

### MCQ 560 [Statistics | Medium]

Work this out: a distribution has mean 13, median 58 and standard deviation 10. What is Pearson's coefficient of skewness 3(mean-median)/SD?

A. -27/2
B. -29/2
C. -23/2
D. -25/2

**Answer: A** — 3(13-58)/10 = -27/2.

### MCQ 561 [Algebra | Medium]

In an exam-style question, what is the remainder when P(x) = 5x^3 + 2x - 5 is divided by (x - 4)?

A. 323
B. 317
C. 329
D. 335

**Answer: A** — Remainder theorem: remainder is P(4) = 323.

### MCQ 562 [Probability | Hard]

Try this practice item: what is the coefficient of x^3 in the expansion of (1 + 4x)^5?

A. 534
B. 852
C. 746
D. 640

**Answer: D** — Coefficient = 5C3 x 4^3 = 10 x 64 = 640.

### MCQ 563 [Matrices | Medium]

Work this out: in a matrix product AB, one row of A is (9, -4, 5) and the matching column of B is (9, 8, -5). What is the corresponding entry of AB?

A. 16
B. 24
C. 32
D. 40

**Answer: B** — Dot the row with the column: 9(9)- 4(8)+5(-5) = 24.

### MCQ 564 [Algebra | Medium]

Work this out: in a class, 23 students study Biology, 17 study Chemistry and 12 study both. How many study at least one of the two subjects?

A. 28
B. 40
C. 16
D. 52

**Answer: A** — n(A union B) = 23+17-12 = 28.

### MCQ 565 [Linear Programming | Medium]

Work this out: The feasible region has corner points (6,9), (9,1), (10,7). What is the minimum value of Z = 5x + 6y?

A. 57
B. 51
C. 63
D. 45

**Answer: B** — Z at corners is 84, 51, 92; minimum is 51.

### MCQ 566 [Matrices | Hard]

Work this out: for A = [[3, -2], [6, 1]], what is the top-left entry of A^-1?

A. 1/16
B. 3/17
C. 1/15
D. 2/15

**Answer: C** — det(A) = 15; top-left entry of inverse is d/det = 1/15 = 1/15.

### MCQ 567 [Business Maths | Easy]

A price changes from Birr 250 to Birr 312. What is the percentage increase?

A. 174/5%
B. 149/5%
C. 124/5%
D. 99/5%

**Answer: C** — Change 62 on original 250: 62/250 x 100% = 124/5%.

### MCQ 568 [Exp and Log | Easy]

Work this out: log(18) + log(13) equals log of what number?

A. 252
B. 216
C. 270
D. 234

**Answer: D** — log m + log n = log(mn), so log(18)+log(13) = log(234).

### MCQ 569 [Statistics | Medium]

Work this out: what is the population standard deviation of the two values 18 and 38?

A. 14
B. 8
C. 12
D. 10

**Answer: D** — Mean is 28, deviations are +/-10, so SD = 10.

### MCQ 570 [Coordinate Geometry | Easy]

Work this out: what is the slope of the line through (5, 5) and (6, -2)?

A. -6
B. -8
C. -5
D. -7

**Answer: D** — Slope = (-2-5)/(6-5) = -7/1 = -7.

### MCQ 571 [Calculus | Medium]

Differentiate y = 8 e^(8x).

A. 64 e^(8x)
B. 8 e^(8x)
C. 64 e^(x)
D. 8 e^(x)

**Answer: A** — Apply the standard derivative and chain rule to get 64 e^(8x).

### MCQ 572 [Sequences | Easy]

Work this out: an arithmetic sequence has first term 24 and common difference 3. What is term 26?

A. 96
B. 105
C. 99
D. 102

**Answer: C** — an = a1+(n-1)d = 24+25(3) = 99.

### MCQ 573 [Functions | Easy]

In an exam-style question, what is the discriminant of 3x^2 - 5x - 3 = 0?

A. 61
B. 77
C. 53
D. 69

**Answer: A** — D = b^2-4ac = -5^2-4(3)(-3) = 61.

### MCQ 574 [Statistics | Hard]

Work this out: for the ordered data 4, 19, 26, 29, 34, 40, 56, 66, 70, using medians of the lower and upper halves as quartiles, what is the interquartile range?

A. 79/2
B. 75/2
C. 77/2
D. 81/2

**Answer: C** — Q1 = 45/2 and Q3 = 61, so IQR = 77/2.

### MCQ 575 [Sequences | Medium]

In an exam-style question, a sequence is defined by a1 = 3 and an = 3a(n-1) + 9. What is a7?

A. 5463
B. 4553
C. 7283
D. 6373

**Answer: A** — Terms: 3, 18, 63, 198, 603, 1818, 5463, so a7 = 5463.

### MCQ 576 [Calculus | Hard]

For f(x) = 4x^3 - 12x^2 , one stationary point has x-coordinate 0. What is the x-coordinate of the other stationary point?

A. 4
B. 0
C. 2
D. -2

**Answer: C** — f'(x) = 12(x)(x - 2), so stationary x values are 0 and 2.

### MCQ 577 [Calculus | Medium]

Work this out: a particle moves so its position is s(t) = 2t^2 + 12t metres. What is its velocity at t = 5 seconds (in m/s)?

A. 27
B. 42
C. 37
D. 32

**Answer: D** — v(t) = s'(t) = 4t + 12; v(5) = 32 m/s.

### MCQ 578 [Exp and Log | Medium]

Work this out: solve log base 3 of (x - 7) = 3.

A. 48
B. 34
C. 41
D. 27

**Answer: B** — x - 7 = 3^3 = 27, so x = 34.

### MCQ 579 [Linear Programming | Hard]

Work this out: a workshop makes at most 26 items per day in total. Item A gives Birr 300 profit each and item B gives Birr 500 profit each, with no other limits except non-negative production. What is the maximum daily profit (in Birr)?

A. 12400
B. 13000
C. 13600
D. 14200

**Answer: B** — Make only the higher-profit item: 26 x 500 = 13000 Birr.

### MCQ 580 [Sequences | Medium]

Work this out: find the sum of the first 12 terms of the arithmetic sequence with first term 23 and common difference 7.

A. 750
B. 738
C. 762
D. 726

**Answer: B** — an = 100, so Sn = 12/2 x (23+100) = 738.

### MCQ 581 [Calculus | Hard]

Work this out: The function f(x) = 5x + 6 for x not equal to 2, and f(2) = k, is continuous at x = 2. What is k?

A. 11
B. 21
C. 26
D. 16

**Answer: D** — Continuity needs k = limit = 5(2) + 6 = 16.

### MCQ 582 [Sequences | Easy]

In an exam-style question, a geometric sequence has first term 2 and common ratio -2. What is term 7?

A. 192
B. 128
C. 96
D. 160

**Answer: B** — an = a1 r^(n-1) = 2 x -2^6 = 128.

### MCQ 583 [Vectors | Medium]

Work this out: vectors (6, -1) and (2, k) are perpendicular. What is k?

A. 16
B. 14
C. 10
D. 12

**Answer: D** — Dot product zero: 6(2) + -1k = 0, so k = 12.

### MCQ 584 [Business Maths | Medium]

Work this out: a machine costs Birr 50000. A buyer pays 25% down payment, then 12 monthly payments of Birr 2000. What is the total amount paid (in Birr)?

A. 34500
B. 36500
C. 38500
D. 40500

**Answer: B** — Down payment 12500 + 12 x 2000 = 36500 Birr.

### MCQ 585 [Business Maths | Easy]

An item marked Birr 400 is sold at a 10% discount. What is the selling price (in Birr)?

A. 440
B. 400
C. 360
D. 320

**Answer: C** — 400 x (1-10/100) = 360 Birr.

### MCQ 586 [Sequences | Medium]

Find the sum to infinity of the geometric series with first term 90 and common ratio 1/2.

A. 180
B. 234
C. 207
D. 153

**Answer: A** — S = a1/(1-r) = 90/(1-(1/2)) = 180.

### MCQ 587 [Functions | Medium]

For the equation x^2 - x - 6 = 0, what is the sum of the roots?

A. 1
B. 7
C. -2
D. 4

**Answer: A** — Factor as (x - 3)(x + 2)=0; roots are 3 and -2, so sum of the roots is 1.

### MCQ 588 [Statistics | Easy]

In an exam-style question, what is the median of the data 19, 48, 33, 41, 29, 10, 28?

A. 29
B. 33
C. 28
D. 41

**Answer: A** — Sorted data middle (4th) value is 29.

### MCQ 589 [Sequences | Easy]

What is the positive geometric mean between 169 and 289?

A. 224
B. 218
C. 227
D. 221

**Answer: D** — sqrt(169 x 289) = sqrt(48841) = 221.

### MCQ 590 [Vectors | Easy]

Work this out: what is the sum of vectors (-2, -2) and (11, -2)?

A. (11, -4)
B. (-13, 0)
C. (9, -6)
D. (9, -4)

**Answer: D** — Add components: (-2+11, -2- 2) = (9, -4).

### MCQ 591 [Calculus | Hard]

Work this out: if f(x) = 2x(x^3 + 3), what is f'(x)?

A. 8x^3 + 3
B. 6x^3 + 6
C. 8x^3 + 6
D. 2x^3 + 6

**Answer: C** — Expand to 2x^4 + 6x, then differentiate: 8x^3 + 6.

### MCQ 592 [Calculus | Medium]

Find the limit as x approaches 0 of sin(4x)/sin(8x) (x in radians).

A. 1
B. 3/4
C. 1/2
D. 1/3

**Answer: C** — Use sin(kx)/x -> k, so the limit is 4/8 = 1/2.

### MCQ 593 [Vectors | Easy]

A student asks: what is the magnitude of the vector (-5, 12)?

A. 11
B. 15
C. 17
D. 13

**Answer: D** — sqrt(-5^2+12^2) = sqrt(169) = 13.

### MCQ 594 [Linear Programming | Medium]

Work this out: The feasible region has corner points (0,0), (7,0), (2,2), (0,5). What is the maximum value of Z = 4x + 3y?

A. 36
B. 32
C. 28
D. 24

**Answer: C** — Z at corners is 0, 28, 14, 15; maximum is 28.

### MCQ 595 [Trigonometry | Medium]

A triangle has sides 8 and 5 with included angle 30 degrees. What is its area?

A. 7
B. 13
C. 10
D. 16

**Answer: C** — Area = 1/2 x 8 x 5 x sin30 = 10.

### MCQ 596 [Sequences | Medium]

Work this out: A student saves Birr 544 in month 1 and increases the saving by Birr 50 each month. How much does the student save in month 13 (in Birr)?

A. 1094
B. 1144
C. 1244
D. 1194

**Answer: B** — Arithmetic: 544+12 x 50 = 1144 Birr.

### MCQ 597 [Transformations | Medium]

The point (-4, 9) is reflected in the y-axis. What is its image?

A. (4, -9)
B. (4, 9)
C. (9, 4)
D. (-4, 9)

**Answer: B** — y stays, x changes sign: (4, 9).

### MCQ 598 [Linear Programming | Medium]

Work this out: for the constraint 2x + 4y <= 41 with x = 2, what is the largest allowed value of y?

A. 37/4
B. 33/4
C. 45/4
D. 41/4

**Answer: A** — 4y <= 41-2(2) = 37, so y <= 37/4.

### MCQ 599 [Statistics | Medium]

Try this practice item: a school of 1200 students has 4 equal grade groups. In a stratified sample of 120 students, how many are taken from each grade group?

A. 40
B. 25
C. 35
D. 30

**Answer: D** — Equal strata share equally: 120/4 = 30 per group.

### MCQ 600 [Statistics | Medium]

Work this out: what is the population variance of the data 2, 5, 8?

A. 2
B. 10
C. 14
D. 6

**Answer: D** — Mean is 5; variance = (3^2+0+3^2)/3 = 6.

### MCQ 601 [Sequences | Medium]

Work this out: find the sum of the first 8 terms of the geometric sequence with first term 11 and common ratio 2.

A. 2101
B. 3509
C. 4213
D. 2805

**Answer: D** — Sn = a1(r^n-1)/(r-1) = 11(2^8-1)/1 = 2805.

### MCQ 602 [Algebra | Medium]

Work this out: a bus travels 87 km in 4 hours, then 143 km in 4 hours. What is its average speed for the whole journey (in km/h)?

A. 115/4
B. 111/4
C. 123/4
D. 119/4

**Answer: A** — Average speed = total distance/total time = 230/8 = 115/4 km/h.

### MCQ 603 [Statistics | Easy]

What is the range of the data 9, 13, 23, 12, 33?

A. 27
B. 24
C. 30
D. 21

**Answer: B** — Range = maximum - minimum = 33 - 9 = 24.

### MCQ 604 [Functions | Easy]

Work this out: if f(x) = 1x^2 - 7x - 9, what is f(-3)?

A. 31
B. 16
C. 26
D. 21

**Answer: D** — f(-3) = 1(-3)^2 - 7(-3) - 9 = 21.

### MCQ 605 [Calculus | Easy]

Try this practice item: if f(x) = 9x^5 + 7x^2 + 17x, what is f'(x)?

A. 9x^4 + 14x
B. 45x^5 + 14x
C. 45x^4 + 14x
D. 45x^4 + 7x

**Answer: C** — Power rule term by term gives 45x^4 + 14x.

### MCQ 606 [Calculus | Medium]

Work this out: evaluate the definite integral of 3x^2 from x = 0 to x = 5.

A. 175
B. 150
C. 100
D. 125

**Answer: D** — Antiderivative is 3x^3/3; evaluating 0 to 5 gives 125.

### MCQ 607 [Sequences | Medium]

Work this out: evaluate the sum of (4k + 13) for k = 1 to 10.

A. 310
B. 430
C. 350
D. 390

**Answer: C** — 4 x 10(11)/2 + 13 x 10 = 350.

### MCQ 608 [Business Maths | Medium]

Work this out: birr 1000 is invested at 20% per year compounded annually. What is the amount after 3 years (in Birr)?

A. 1728
B. 1628
C. 1928
D. 1828

**Answer: A** — A = 1000(1+20/100)^3 = 1728 Birr.

### MCQ 609 [Business Maths | Medium]

Try this practice item: a machine worth Birr 20000 depreciates by 20% of its value each year. What is its value after 2 years (in Birr)?

A. 12800
B. 13800
C. 14800
D. 11800

**Answer: A** — 20000 x (1-20/100)^2 = 12800 Birr.

### MCQ 610 [Probability | Medium]

In an exam-style question, events A and B are independent with P(A) = 1/2 and P(B) = 4/5. What is P(A and B)?

A. 3/5
B. 1/3
C. 2/5
D. 4/7

**Answer: C** — Independent: P(A and B) = 1/2 x 4/5 = 2/5.

### MCQ 611 [Coordinate Geometry | Hard]

What is the eccentricity of the ellipse x^2/169 + y^2/25 = 1?

A. 1
B. 14/15
C. 12/13
D. 6/7

**Answer: C** — c = 12 and a = 13, so e = c/a = 12/13.

### MCQ 612 [Coordinate Geometry | Easy]

Try this practice item: what is the midpoint of the segment joining (3, 6) and (-7, 2)?

A. (-2, 4)
B. (-2, 5)
C. (-3, 3)
D. (-1, 4)

**Answer: A** — Average the coordinates: ((3- 7)/2, (6+2)/2) = (-2, 4).

### MCQ 613 [Statistics | Hard]

Work this out: grouped data has midpoint 10 frequency 4; midpoint 20 frequency 6; midpoint 30 frequency 6; midpoint 40 frequency 1. What is the estimated mean?

A. 363/17
B. 414/17
C. 380/17
D. 397/17

**Answer: C** — Mean = sum(fx)/sum(f) = 380/17 = 380/17.

### MCQ 614 [Complex Numbers | Medium]

What is (-2 + 7i)(1 - 3i)?

A. 19 - 13i
B. 21 + 13i
C. 19 + 13i
D. -23 + 13i

**Answer: C** — Expand using i^2=-1: real -2(1)-7(-3)=19, imaginary -2(-3)+7(1)=13.

### MCQ 615 [Calculus | Easy]

Work this out: find the indefinite integral of (2x + 9) dx.

A. 1x^2 + 9 + C
B. 1x^2 + 9x + C
C. 1x + 9x + C
D. 2x^2 + 9x + C

**Answer: B** — Integrate term by term: 1x^2 + 9x + C.

### MCQ 616 [Matrices | Hard]

Work this out: what is the area of the triangle with vertices (-4,1), (4,1) and (-4,15)?

A. 51
B. 61
C. 56
D. 66

**Answer: C** — Base 8 and height 14 (or determinant formula): area = 1/2 x 8 x 14 = 56.

### MCQ 617 [Calculus | Medium]

A student asks: find the limit as x approaches -1 of (x^2 + 4x + 3)/(x + 1).

A. 6
B. 0
C. 2
D. 4

**Answer: C** — Factor numerator as (x + 1)(x + 3), cancel, substitute x=-1: 2.

### MCQ 618 [Probability | Easy]

Work this out: a bag has 7 red balls and 6 blue balls. One ball is drawn at random. What is the probability it is red?

A. 8/13
B. 3/5
C. 1/2
D. 7/13

**Answer: D** — P(red) = 7/13 = 7/13.

### MCQ 619 [Algebra | Medium]

Work this out: solve the inequality 3x + 8 > 29.

A. x > -7
B. x < -7
C. x < 7
D. x > 7

**Answer: D** — Isolate x: x > 7.

### MCQ 620 [Functions | Medium]

Work this out: what is the range of f(x) = 3(x - 3)^2 + 6?

A. y <= 3
B. y >= 3
C. y >= 6
D. y <= 6

**Answer: C** — Minimum value is 6 at x = 3 and parabola opens upward, so y >= 6.

### MCQ 621 [Coordinate Geometry | Medium]

In an exam-style question, what is the centre of the circle (x - 7)^2 + (y + 5)^2 = 64?

A. (7, 5)
B. (7, -5)
C. (-7, -5)
D. (-5, 7)

**Answer: B** — Compare with (x-h)^2+(y-k)^2=r^2: centre is (7, -5).

### MCQ 622 [Rational Functions | Medium]

Work this out: what is the domain of f(x) = 1/[(x + 3)(x + 7)]?

A. All real x except 3 and -7
B. All real x except -3 and 7
C. All real x except -3 and -7
D. All real x except 3 and 7

**Answer: C** — Denominator is zero at x = -3 and x = -7, so exclude both.

### MCQ 623 [Algebra | Easy]

In an exam-style question, simplify sqrt(320) in the form m sqrt(5). What is m?

A. 12
B. 6
C. 8
D. 10

**Answer: C** — sqrt(320) = sqrt(64 x 5) = 8 sqrt(5), so m = 8.

### MCQ 624 [Exp and Log | Medium]

Work this out: solve 2^(4x) = 65536.

A. 3
B. 5
C. 4
D. 6

**Answer: C** — Write RHS as 2^16; equate exponents 4x = 16, so x = 4.

### MCQ 625 [Calculus | Medium]

In an exam-style question, find the slope of the tangent to y = 4x^3 - 6x at x = 2.

A. 42
B. 36
C. 54
D. 48

**Answer: A** — y' = 12x^2 - 6; at x=2, slope = 42.

### MCQ 626 [Trigonometry | Easy]

What is the exact value of cos(810 degrees)?

A. sqrt(2)/2
B. sqrt(3)/2
C. sqrt(3)
D. 0

**Answer: D** — 810 degrees is the same direction as 90 degrees; cos(90 degrees) = 0.

### MCQ 627 [Exp and Log | Medium]

In an exam-style question, a sample starts with 2000 units and halves every hour. How many units remain after 4 hours?

A. 125
B. 94
C. 187
D. 156

**Answer: A** — After 4 halvings: 2000/2^4 = 125.

### MCQ 628 [Matrices | Easy]

Work this out: what is the determinant of the matrix [[6, -5], [1, 3]]?

A. 29
B. 35
C. 17
D. 23

**Answer: D** — det = (6)(3) - (-5)(1) = 23.

### MCQ 629 [Probability | Medium]

In an exam-style question, in how many ways can 4 distinct prizes be awarded to 8 students if no student gets more than one prize?

A. 1470
B. 2100
C. 1890
D. 1680

**Answer: D** — Order matters: 8P4 = 1680.

### MCQ 630 [Probability | Medium]

Work this out: p(A) = 9/20, P(B) = 3/20 and P(A and B) = 1/20. What is P(A or B)?

A. 3/5
B. 11/21
C. 13/22
D. 11/20

**Answer: D** — P(A or B) = 9/20+3/20-1/20 = 11/20.

### MCQ 631 [Business Maths | Hard]

A saver deposits Birr 1000 at the end of each year for 3 years into an account paying 10% compounded annually. How much is in the account at the end of year 3 (in Birr, nearest Birr)?

A. 3310
B. 3710
C. 3110
D. 3510

**Answer: A** — Ordinary annuity future value formula gives about 3310 Birr.

### MCQ 632 [Trigonometry | Medium]

A circle has radius 7 cm. Using pi = 3.14, what is the arc length for a central angle of 60 degrees (in cm)?

A. 7.33
B. 14.33
C. 10.83
D. 3.83

**Answer: A** — Arc = 60/360 x 2 x 3.14 x 7 = 7.33 cm.

### MCQ 633 [Probability | Hard]

In an exam-style question, a bag has 8 red and 5 blue balls. Two balls are drawn without replacement. What is the probability both are red?

A. 16/41
B. 7/20
C. 14/39
D. 5/13

**Answer: C** — P = 8/13 x 7/12 = 14/39.

### MCQ 634 [Calculus | Easy]

Try this practice item: find the limit as x approaches 5 of (5x^2 - 6x - 1).

A. 90
B. 98
C. 102
D. 94

**Answer: D** — Substitute x = 5: 5(5)^2 - 6(5) - 1 = 94.

### MCQ 635 [Calculus | Medium]

Try this practice item: if f(x) = 4x^3 + 9x^2, find f''(3).

A. 102
B. 96
C. 90
D. 84

**Answer: C** — f''(x) = 24x + 18, so f''(3) = 90.

### MCQ 636 [Vectors | Easy]

Work this out: what is the dot product of vectors (3, -8) and (6, 7)?

A. -31
B. -45
C. -24
D. -38

**Answer: D** — 3(6) + -8(7) = -38.

### MCQ 637 [Calculus | Medium]

Work this out: find the area under the line y = 6x above the x-axis from x = 0 to x = 3.

A. 27
B. 20
C. 34
D. 41

**Answer: A** — Integral of 6x from 0 to 3 is 6x^2/2 evaluated = 27 square units.

### MCQ 638 [Trigonometry | Medium]

Try this practice item: what is the period, in degrees, of y = 9 sin(3x)?

A. 150
B. 180
C. 90
D. 120

**Answer: D** — Period = 360/3 = 120 degrees.

### MCQ 639 [Matrices | Medium]

Solve the system 4x + 2y = 10 and 6x - 2y = 0. What is x?

A. -1
B. 3
C. 5
D. 1

**Answer: D** — Solving simultaneously gives x = 1, y = 3, so x = 1.

### MCQ 640 [Coordinate Geometry | Easy]

For homework practice, what is the slope of the line through (-1, -6) and (-3, -1)?

A. -1/2
B. -5/2
C. -3/2
D. -7/2

**Answer: B** — Slope = (-1--6)/(-3--1) = 5/-2 = -5/2.

### MCQ 641 [Business Maths | Medium]

For homework practice, a machine costs Birr 80000. A buyer pays 10% down payment, then 36 monthly payments of Birr 3000. What is the total amount paid (in Birr)?

A. 113000
B. 119000
C. 116000
D. 122000

**Answer: C** — Down payment 8000 + 36 x 3000 = 116000 Birr.

### MCQ 642 [Probability | Medium]

Work this out: events A and B are independent with P(A) = 1/5 and P(B) = 1/5. What is P(A and B)?

A. 2/25
B. 1/25
C. 1/9
D. 1/26

**Answer: B** — Independent: P(A and B) = 1/5 x 1/5 = 1/25.

### MCQ 643 [Algebra | Medium]

Work this out: what is the remainder when P(x) = 5x^3 + 5x - 3 is divided by (x - 1)?

A. 7
B. 13
C. 1
D. 19

**Answer: A** — Remainder theorem: remainder is P(1) = 7.

### MCQ 644 [Sequences | Medium]

For homework practice, evaluate the sum of (4k + 8) for k = 1 to 15.

A. 600
B. 660
C. 540
D. 720

**Answer: A** — 4 x 15(16)/2 + 8 x 15 = 600.

### MCQ 645 [Sequences | Easy]

For homework practice, an arithmetic sequence has first term 24 and common difference -3. What is term 21?

A. -30
B. -39
C. -36
D. -33

**Answer: C** — an = a1+(n-1)d = 24+20(-3) = -36.

### MCQ 646 [Sequences | Easy]

What is the positive geometric mean between 4 and 16?

A. 5
B. 11
C. 8
D. 14

**Answer: C** — sqrt(4 x 16) = sqrt(64) = 8.

### MCQ 647 [Trigonometry | Medium]

In an exam-style question, a circle has radius 6 cm. Using pi = 3.14, what is the arc length for a central angle of 180 degrees (in cm)?

A. 15.84
B. 21.84
C. 18.84
D. 24.84

**Answer: C** — Arc = 180/360 x 2 x 3.14 x 6 = 18.84 cm.

### MCQ 648 [Statistics | Easy]

For homework practice, what is the mean of the numbers 20, 13, 20, 19, 5?

A. 77/5
B. 72/5
C. 82/5
D. 87/5

**Answer: A** — Sum is 77; mean = 77/5 = 77/5.

### MCQ 649 [Coordinate Geometry | Easy]

What is the distance between (5, -3) and (10, 9)?

A. 15
B. 13
C. 11
D. 17

**Answer: B** — sqrt(5^2+12^2) = 13.

### MCQ 650 [Algebra | Medium]

For homework practice, a bus travels 87 km in 2 hours, then 128 km in 4 hours. What is its average speed for the whole journey (in km/h)?

A. 209/6
B. 215/6
C. 221/6
D. 227/6

**Answer: B** — Average speed = total distance/total time = 215/6 = 215/6 km/h.

### MCQ 651 [Calculus | Medium]

Find the limit as x approaches 0 of sin(6x)/sin(9x) (x in radians).

A. 4/5
B. 1
C. 2/3
D. 1/2

**Answer: C** — Use sin(kx)/x -> k, so the limit is 6/9 = 2/3.

### MCQ 652 [Statistics | Hard]

For homework practice, grouped data has midpoint 10 frequency 4; midpoint 20 frequency 1; midpoint 30 frequency 5; midpoint 40 frequency 6. What is the estimated mean?

A. 241/8
B. 233/8
C. 225/8
D. 217/8

**Answer: C** — Mean = sum(fx)/sum(f) = 450/16 = 225/8.

### MCQ 653 [Functions | Easy]

Work this out: what is the discriminant of 2x^2 + 7x - 9 = 0?

A. 137
B. 129
C. 121
D. 113

**Answer: C** — D = b^2-4ac = 7^2-4(2)(-9) = 121.

### MCQ 654 [Complex Numbers | Easy]

What is the modulus of the complex number 8 + 15i?

A. 17
B. 19
C. 15
D. 21

**Answer: A** — |z| = sqrt(8^2+15^2) = 17.

### MCQ 655 [Calculus | Medium]

In an exam-style question, if f(x) = 3x^3 - 3x^2, find f''(5).

A. 78
B. 96
C. 90
D. 84

**Answer: D** — f''(x) = 18x - 6, so f''(5) = 84.

### MCQ 656 [Linear Programming | Medium]

For homework practice, for the constraint 5x + 6y <= 50 with x = 2, what is the largest allowed value of y?

A. 20/3
B. 17/3
C. 23/3
D. 26/3

**Answer: A** — 6y <= 50-5(2) = 40, so y <= 20/3.

### MCQ 657 [Trigonometry | Medium]

Angle x is acute and sin x = 9/15 and cos x = 12/15. What is tan x?

A. 1
B. 3/4
C. 3/5
D. 5/6

**Answer: B** — tan x = sin x / cos x = (9/15)/(12/15) = 3/4.

### MCQ 658 [Algebra | Medium]

In an exam-style question, solve |x - 1| = 14.

A. x = 13 or x = -13
B. x = 15 or x = -13
C. x = 15 or x = -11
D. x = 15 or x = 13

**Answer: B** — x - 1 = 14 or x - 1 = -14, so x = 15 or x = -13.

### MCQ 659 [Algebra | Medium]

For homework practice, in a class, 50 students study Biology, 19 study Chemistry and 9 study both. How many study at least one of the two subjects?

A. 69
B. 78
C. 51
D. 60

**Answer: D** — n(A union B) = 50+19-9 = 60.

### MCQ 660 [Matrices | Medium]

For homework practice, in a matrix product AB, one row of A is (-1, -1, 2) and the matching column of B is (2, -3, -2). What is the corresponding entry of AB?

A. 13
B. -11
C. -3
D. 5

**Answer: C** — Dot the row with the column: -1(2)- 1(-3)+2(-2) = -3.

### MCQ 661 [Probability | Medium]

Work this out: a committee of 4 students is chosen from 7 students. How many different committees are possible?

A. 35
B. 45
C. 40
D. 30

**Answer: A** — Order does not matter: 7C4 = 35.

### MCQ 662 [Probability | Medium]

For homework practice, p(A) = 7/20, P(B) = 9/20 and P(A and B) = 1/20. What is P(A or B)?

A. 3/4
B. 3/5
C. 1
D. 5/6

**Answer: A** — P(A or B) = 7/20+9/20-1/20 = 3/4.

### MCQ 663 [Business Maths | Easy]

In an exam-style question, a trader buys goods for Birr 800 and sells them at a 25% profit on cost. What is the selling price (in Birr)?

A. 1000
B. 1160
C. 1080
D. 920

**Answer: A** — 800 x (1+25/100) = 1000 Birr.

### MCQ 664 [Calculus | Medium]

Try this practice item: find the limit as x approaches 4 of (x^2 - 5x + 4)/(x - 4).

A. 7
B. 3
C. 1
D. 5

**Answer: B** — Factor numerator as (x - 4)(x - 1), cancel, substitute x=4: 3.

### MCQ 665 [Sequences | Medium]

For homework practice, find the sum to infinity of the geometric series with first term 24 and common ratio 1/3.

A. 41
B. 31
C. 46
D. 36

**Answer: D** — S = a1/(1-r) = 24/(1-(1/3)) = 36.

### MCQ 666 [Functions | Medium]

For homework practice, if f(x) = 6x + 7, what is f^-1(31)?

A. 4
B. 2
C. 6
D. 8

**Answer: A** — Solve 6x + 7 = 31, giving x = 4.

### MCQ 667 [Exp and Log | Easy]

What is log base 5 of 125?

A. 2
B. 3
C. 5
D. 4

**Answer: B** — 5^3 = 125, so log base 5 of 125 is 3.

### MCQ 668 [Trigonometry | Easy]

What is the exact value of cos(30 degrees)?

A. sqrt(3)/2
B. 1/sqrt(3)
C. sqrt(3)
D. 0

**Answer: A** — 30 degrees is the same direction as 30 degrees; cos(30 degrees) = sqrt(3)/2.

### MCQ 669 [Vectors | Medium]

For homework practice, vectors (8, -4) and (9, k) are perpendicular. What is k?

A. 22
B. 20
C. 16
D. 18

**Answer: D** — Dot product zero: 8(9) + -4k = 0, so k = 18.

### MCQ 670 [Probability | Easy]

For homework practice, a bag has 10 red balls and 9 blue balls. One ball is drawn at random. What is the probability it is red?

A. 11/19
B. 10/19
C. 4/7
D. 1/2

**Answer: B** — P(red) = 10/19 = 10/19.

### MCQ 671 [Statistics | Medium]

For homework practice, a distribution has mean 51, median 12 and standard deviation 10. What is Pearson's coefficient of skewness 3(mean-median)/SD?

A. 117/10
B. 127/10
C. 107/10
D. 137/10

**Answer: A** — 3(51-12)/10 = 117/10.

### MCQ 672 [Exp and Log | Medium]

For homework practice, solve 3^(2x) = 81.

A. 1
B. 4
C. 2
D. 3

**Answer: C** — Write RHS as 3^4; equate exponents 2x = 4, so x = 2.

### MCQ 673 [Trigonometry | Medium]

Try this practice item: in a triangle, sides a = 13 and b = 6 include a 90 degree angle. What is c^2, where c is the opposite side?

A. 225
B. 205
C. 215
D. 195

**Answer: B** — Cosine rule: c^2 = 13^2+6^2-2(13)(6)cos90 = 205.

### MCQ 674 [Functions | Easy]

For homework practice, if f(x) = 4x^2 + 2x - 2, what is f(3)?

A. 35
B. 40
C. 45
D. 50

**Answer: B** — f(3) = 4(3)^2 + 2(3) - 2 = 40.

### MCQ 675 [Exp and Log | Easy]

For homework practice, log(8) + log(7) equals log of what number?

A. 56
B. 72
C. 48
D. 64

**Answer: A** — log m + log n = log(mn), so log(8)+log(7) = log(56).

### MCQ 676 [Sequences | Medium]

Work this out: a sequence is defined by a1 = 1 and an = 2a(n-1) + 4. What is a6?

A. 130
B. 208
C. 156
D. 182

**Answer: C** — Terms: 1, 6, 16, 36, 76, 156, so a6 = 156.

### MCQ 677 [Statistics | Medium]

For homework practice, what is the population variance of the data 11, 14, 17?

A. 10
B. 6
C. 14
D. 2

**Answer: B** — Mean is 14; variance = (3^2+0+3^2)/3 = 6.

### MCQ 678 [Functions | Medium]

For homework practice, what is the range of f(x) = 1(x - 2)^2 - 1?

A. y >= 2
B. y >= -1
C. y <= 2
D. y <= -1

**Answer: B** — Minimum value is -1 at x = 2 and parabola opens upward, so y >= -1.

### MCQ 679 [Statistics | Easy]

What is the range of the data 3, 8, 14, 7, 29?

A. 26
B. 23
C. 29
D. 32

**Answer: A** — Range = maximum - minimum = 29 - 3 = 26.

### MCQ 680 [Transformations | Medium]

The point (-1, -5) is translated by vector (-4, 2). What is its image?

A. (-3, -5)
B. (-5, -3)
C. (-5, 3)
D. (5, -3)

**Answer: B** — (-1- 4, -5+2) = (-5, -3).

### MCQ 681 [Linear Programming | Medium]

For homework practice, The feasible region has corner points (3,5), (5,1), (11,3). What is the minimum value of Z = 8x + 4y?

A. 36
B. 44
C. 52
D. 60

**Answer: B** — Z at corners is 44, 44, 100; minimum is 44.

### MCQ 682 [Business Maths | Easy]

Work this out: what is the simple interest on Birr 2000 at 15% per year for 4 years (in Birr)?

A. 1200
B. 1100
C. 1300
D. 1400

**Answer: A** — I = Prt = 2000 x 15/100 x 4 = 1200 Birr.

### MCQ 683 [Sequences | Medium]

For homework practice, find the sum of the first 6 terms of the geometric sequence with first term 3 and common ratio 2.

A. 285
B. 189
C. 237
D. 141

**Answer: B** — Sn = a1(r^n-1)/(r-1) = 3(2^6-1)/1 = 189.

### MCQ 684 [Statistics | Hard]

For homework practice, for the ordered data 16, 18, 28, 31, 31, 34, 39, 53, 74, using medians of the lower and upper halves as quartiles, what is the interquartile range?

A. 19
B. 23
C. 31
D. 27

**Answer: B** — Q1 = 23 and Q3 = 46, so IQR = 23.

### MCQ 685 [Probability | Medium]

In how many ways can 2 distinct prizes be awarded to 7 students if no student gets more than one prize?

A. 42
B. 52
C. 62
D. 32

**Answer: A** — Order matters: 7P2 = 42.

### MCQ 686 [Matrices | Hard]

For homework practice, for A = [[3, -2], [-6, 2]], what is the top-left entry of A^-1?

A. -1/4
B. 0
C. -1/3
D. 1/5

**Answer: C** — det(A) = -6; top-left entry of inverse is d/det = 2/-6 = -1/3.

### MCQ 687 [Statistics | Medium]

A school of 600 students has 3 equal grade groups. In a stratified sample of 60 students, how many are taken from each grade group?

A. 15
B. 30
C. 20
D. 25

**Answer: C** — Equal strata share equally: 60/3 = 20 per group.

### MCQ 688 [Calculus | Easy]

In an exam-style question, find the limit as x approaches -1 of (2x^2 + 6x - 7).

A. -7
B. -11
C. -15
D. -3

**Answer: B** — Substitute x = -1: 2(-1)^2 + 6(-1) - 7 = -11.

### MCQ 689 [Functions | Medium]

Work this out: if f(x) = 5x + 6 and g(x) = 6x + 1, what is (f o g)(6)?

A. 196
B. 201
C. 186
D. 191

**Answer: D** — g(6) = 37, then f(37) = 191.

### MCQ 690 [Calculus | Medium]

For homework practice, a particle moves so its position is s(t) = 7t^2 + 17t metres. What is its velocity at t = 5 seconds (in m/s)?

A. 82
B. 97
C. 87
D. 92

**Answer: C** — v(t) = s'(t) = 14t + 17; v(5) = 87 m/s.

### MCQ 691 [Calculus | Medium]

Differentiate y = 8 cos(8x).

A. -8 sin(8x)
B. -64 sin(8x)
C. -64 cos(8x)
D. 64 sin(8x)

**Answer: B** — Apply the standard derivative and chain rule to get -64 sin(8x).

### MCQ 692 [Business Maths | Medium]

In an exam-style question, a business has fixed costs of Birr 20000. Each unit sells for Birr 600 and costs Birr 400 to make. How many units must be sold to break even?

A. 120
B. 90
C. 110
D. 100

**Answer: D** — Break-even = 20000/(600-400) = 100 units.

### MCQ 693 [Calculus | Easy]

For homework practice, find the indefinite integral of (6x + 15) dx.

A. 3x^2 + 15x + C
B. 3x^2 + 15 + C
C. 3x + 15x + C
D. 6x^2 + 15x + C

**Answer: A** — Integrate term by term: 3x^2 + 15x + C.

### MCQ 694 [Calculus | Easy]

In an exam-style question, if f(x) = 5x^4 - 6x^2 + 14x, what is f'(x)?

A. 20x^4 - 12x
B. 20x^3 - 6x
C. 20x^3 - 12x
D. 5x^3 - 12x

**Answer: C** — Power rule term by term gives 20x^3 - 12x.

### MCQ 695 [Sequences | Easy]

Work this out: a geometric sequence has first term 10 and common ratio 2. What is term 5?

A. 240
B. 200
C. 120
D. 160

**Answer: D** — an = a1 r^(n-1) = 10 x 2^4 = 160.

### MCQ 696 [Vectors | Easy]

For homework practice, what is the dot product of vectors (-7, -3) and (6, 2)?

A. -55
B. -34
C. -41
D. -48

**Answer: D** — -7(6) + -3(2) = -48.

### MCQ 697 [Business Maths | Easy]

Try this practice item: an item marked Birr 400 is sold at a 20% discount. What is the selling price (in Birr)?

A. 320
B. 400
C. 360
D. 280

**Answer: A** — 400 x (1-20/100) = 320 Birr.

### MCQ 698 [Matrices | Hard]

For homework practice, what is the area of the triangle with vertices (-5,0), (-2,0) and (-5,6)?

A. 9
B. 14
C. 4
D. 19

**Answer: A** — Base 3 and height 6 (or determinant formula): area = 1/2 x 3 x 6 = 9.

### MCQ 699 [Algebra | Easy]

For homework practice, simplify 3^3 / 3^1.

A. 6
B. 12
C. 15
D. 9

**Answer: D** — Subtract exponents: 3^(3-1) = 3^2 = 9.

### MCQ 700 [Linear Programming | Medium]

For homework practice, The feasible region has corner points (0,0), (7,0), (2,3), (0,8). What is the maximum value of Z = 4x + 3y?

A. 36
B. 28
C. 24
D. 32

**Answer: B** — Z at corners is 0, 28, 17, 24; maximum is 28.

### MCQ 701 [Calculus | Hard]

In an exam-style question, for f(x) = 4x^3 + 12x^2 - 180x, one stationary point has x-coordinate -5. What is the x-coordinate of the other stationary point?

A. 3
B. -3
C. -5
D. 5

**Answer: A** — f'(x) = 12(x + 5)(x - 3), so stationary x values are -5 and 3.

### MCQ 702 [Business Maths | Medium]

A machine worth Birr 10000 depreciates by 20% of its value each year. What is its value after 2 years (in Birr)?

A. 7400
B. 5900
C. 6400
D. 6900

**Answer: C** — 10000 x (1-20/100)^2 = 6400 Birr.

### MCQ 703 [Statistics | Medium]

A data set has mean 50 and standard deviation 5. What is its coefficient of variation?

A. 5%
B. 10%
C. 20%
D. 15%

**Answer: B** — CV = SD/mean x 100% = 5/50 x 100% = 10%.

### MCQ 704 [Exp and Log | Medium]

Work this out: a sample starts with 800 units and halves every hour. How many units remain after 4 hours?

A. 74
B. 38
C. 62
D. 50

**Answer: D** — After 4 halvings: 800/2^4 = 50.

### MCQ 705 [Calculus | Hard]

For homework practice, if f(x) = 3x(x^3 + 7), what is f'(x)?

A. 12x^3 + 21
B. 3x^3 + 21
C. 9x^3 + 21
D. 12x^3 + 7

**Answer: A** — Expand to 3x^4 + 21x, then differentiate: 12x^3 + 21.

### MCQ 706 [Algebra | Easy]

Work this out: simplify sqrt(252) in the form m sqrt(7). What is m?

A. 10
B. 6
C. 4
D. 8

**Answer: B** — sqrt(252) = sqrt(36 x 7) = 6 sqrt(7), so m = 6.

### MCQ 707 [Sequences | Medium]

For homework practice, find the sum of the first 20 terms of the arithmetic sequence with first term 24 and common difference 7.

A. 1790
B. 1850
C. 1810
D. 1830

**Answer: C** — an = 157, so Sn = 20/2 x (24+157) = 1810.

### MCQ 708 [Exp and Log | Medium]

For homework practice, solve log base 2 of (x - 5) = 4.

A. 16
B. 26
C. 21
D. 31

**Answer: C** — x - 5 = 2^4 = 16, so x = 21.

### MCQ 709 [Coordinate Geometry | Medium]

What is the radius of the circle (x + 6)^2 + (y - 5)^2 = 49?

A. 9
B. 7
C. 5
D. 11

**Answer: B** — r^2 = 49, so r = 7.

### MCQ 710 [Statistics | Medium]

For homework practice, what is the population standard deviation of the two values 1 and 21?

A. 14
B. 10
C. 8
D. 12

**Answer: B** — Mean is 11, deviations are +/-10, so SD = 10.

### MCQ 711 [Business Maths | Easy]

In an exam-style question, a price changes from Birr 200 to Birr 160. What is the percentage decrease?

A. 15%
B. 25%
C. 20%
D. 30%

**Answer: C** — Change 40 on original 200: 40/200 x 100% = 20%.

### MCQ 712 [Algebra | Medium]

For homework practice, solve the inequality -5x + 19 > 14.

A. x < -1
B. x > -1
C. x < 1
D. x > 1

**Answer: C** — Isolate x; dividing by a negative flips the sign: x < 1.

### MCQ 713 [Calculus | Hard]

In an exam-style question, a rectangle has perimeter 72 cm. What is its maximum possible area (in cm^2)?

A. 306
B. 342
C. 324
D. 360

**Answer: C** — Maximum when it is a square of side 18 cm, area 18^2 = 324 cm^2.

### MCQ 714 [Calculus | Medium]

In an exam-style question, find the limit as x approaches infinity of (11x^2 - 2x)/(3x^2 + 6x).

A. 17/3
B. 11/3
C. 8/3
D. 14/3

**Answer: B** — Equal degrees: limit is leading ratio 11/3 = 11/3.

### MCQ 715 [Vectors | Easy]

For homework practice, what is the sum of vectors (1, 8) and (6, -1)?

A. (7, 7)
B. (7, 5)
C. (9, 7)
D. (-5, 9)

**Answer: A** — Add components: (1+6, 8- 1) = (7, 7).

### MCQ 716 [Functions | Medium]

For the equation x^2 - 3x + 2 = 0, what is the sum of the roots?

A. 3
B. 0
C. 6
D. 9

**Answer: A** — Factor as (x - 1)(x - 2)=0; roots are 1 and 2, so sum of the roots is 3.

### MCQ 717 [Calculus | Hard]

For homework practice, The function f(x) = 3x - 9 for x not equal to 2, and f(2) = k, is continuous at x = 2. What is k?

A. -6
B. 3
C. -3
D. 0

**Answer: C** — Continuity needs k = limit = 3(2) - 9 = -3.

### MCQ 718 [Probability | Hard]

Work this out: a bag has 4 red and 6 blue balls. Two balls are drawn without replacement. What is the probability both are red?

A. 1/5
B. 2/15
C. 4/17
D. 1/8

**Answer: B** — P = 4/10 x 3/9 = 2/15.

### MCQ 719 [Probability | Hard]

In an exam-style question, what is the coefficient of x^2 in the expansion of (1 + 4x)^10?

A. 960
B. 720
C. 600
D. 840

**Answer: B** — Coefficient = 10C2 x 4^2 = 45 x 16 = 720.

### MCQ 720 [Linear Programming | Hard]

For homework practice, a workshop makes at most 21 items per day in total. Item A gives Birr 800 profit each and item B gives Birr 300 profit each, with no other limits except non-negative production. What is the maximum daily profit (in Birr)?

A. 17400
B. 16200
C. 18000
D. 16800

**Answer: D** — Make only the higher-profit item: 21 x 800 = 16800 Birr.

### MCQ 721 [Statistics | Easy]

Work this out: what is the median of the data 50, 44, 55, 32, 7, 13, 27?

A. 32
B. 50
C. 44
D. 27

**Answer: A** — Sorted data middle (4th) value is 32.

### MCQ 722 [Calculus | Medium]

Work this out: find the slope of the tangent to y = 5x^3 - 5x at x = 0.

A. -11
B. -5
C. 1
D. 7

**Answer: B** — y' = 15x^2 - 5; at x=0, slope = -5.

### MCQ 723 [Matrices | Easy]

For homework practice, what is the determinant of the matrix [[-5, 4], [0, 6]]?

A. -30
B. -36
C. -24
D. -18

**Answer: A** — det = (-5)(6) - (4)(0) = -30.

### MCQ 724 [Coordinate Geometry | Hard]

What is the eccentricity of the ellipse x^2/25 + y^2/16 = 1?

A. 4/5
B. 5/7
C. 3/5
D. 1/2

**Answer: C** — c = 3 and a = 5, so e = c/a = 3/5.

### MCQ 725 [Calculus | Medium]

For homework practice, evaluate the definite integral of 7x^2 from x = 0 to x = 5.

A. 872/3
B. 878/3
C. 875/3
D. 881/3

**Answer: C** — Antiderivative is 7x^3/3; evaluating 0 to 5 gives 875/3.

### MCQ 726 [Rational Functions | Medium]

For homework practice, what is the domain of f(x) = 1/[(x - 2)(x - 6)]?

A. All real x except -2 and 6
B. All real x except 2 and 6
C. All real x except 2 and -6
D. All real x except -2 and -6

**Answer: B** — Denominator is zero at x = 2 and x = 6, so exclude both.

### MCQ 727 [Sequences | Medium]

For homework practice, A student saves Birr 824 in month 1 and increases the saving by Birr 100 each month. How much does the student save in month 16 (in Birr)?

A. 2424
B. 2224
C. 2324
D. 2524

**Answer: C** — Arithmetic: 824+15 x 100 = 2324 Birr.

### MCQ 728 [Calculus | Medium]

Find the area under the line y = 4x above the x-axis from x = 0 to x = 3.

A. 22
B. 14
C. 18
D. 26

**Answer: C** — Integral of 4x from 0 to 3 is 4x^2/2 evaluated = 18 square units.

### MCQ 729 [Functions | Easy]

If f(x) = 2x^2 - 3x , what is f(0)?

A. 0
B. -5
C. 10
D. 5

**Answer: A** — f(0) = 2(0)^2 - 3(0)  = 0.

### MCQ 730 [Algebra | Medium]

A teacher asks: in a class, 28 students study Biology, 58 study Chemistry and 10 study both. How many study at least one of the two subjects?

A. 86
B. 66
C. 96
D. 76

**Answer: D** — n(A union B) = 28+58-10 = 76.

### MCQ 731 [Coordinate Geometry | Easy]

What is the distance between (3, -2) and (9, 6)?

A. 8
B. 10
C. 14
D. 12

**Answer: B** — sqrt(6^2+8^2) = 10.

### MCQ 732 [Statistics | Easy]

A teacher asks: what is the mean of the numbers 30, 15, 4, 29, 21?

A. 104/5
B. 109/5
C. 99/5
D. 94/5

**Answer: C** — Sum is 99; mean = 99/5 = 99/5.

### MCQ 733 [Business Maths | Medium]

A teacher asks: a machine costs Birr 120000. A buyer pays 25% down payment, then 36 monthly payments of Birr 3000. What is the total amount paid (in Birr)?

A. 141000
B. 144000
C. 135000
D. 138000

**Answer: D** — Down payment 30000 + 36 x 3000 = 138000 Birr.

### MCQ 734 [Sequences | Easy]

What is the arithmetic mean between 50 and 104?

A. 72
B. 77
C. 87
D. 82

**Answer: B** — (50+104)/2 = 77.

### MCQ 735 [Trigonometry | Medium]

In an exam-style question, in a triangle, sides a = 10 and b = 5 include a 90 degree angle. What is c^2, where c is the opposite side?

A. 135
B. 145
C. 115
D. 125

**Answer: D** — Cosine rule: c^2 = 10^2+5^2-2(10)(5)cos90 = 125.

### MCQ 736 [Coordinate Geometry | Easy]

A teacher asks: what is the slope of the line through (-2, 7) and (-1, -2)?

A. -7
B. -8
C. -9
D. -10

**Answer: C** — Slope = (-2-7)/(-1--2) = -9/1 = -9.

### MCQ 737 [Calculus | Hard]

A teacher asks: The function f(x) = 4x + 1 for x not equal to 2, and f(2) = k, is continuous at x = 2. What is k?

A. 5
B. 17
C. 9
D. 13

**Answer: C** — Continuity needs k = limit = 4(2) + 1 = 9.

### MCQ 738 [Calculus | Hard]

Work this out: for f(x) = 4x^3 - 30x^2 - 72x, one stationary point has x-coordinate -1. What is the x-coordinate of the other stationary point?

A. 8
B. -6
C. 6
D. -1

**Answer: C** — f'(x) = 12(x + 1)(x - 6), so stationary x values are -1 and 6.

### MCQ 739 [Calculus | Medium]

Find the limit as x approaches 0 of sin(12x)/(9x) (x in radians).

A. 4/3
B. 1
C. 6/5
D. 5/3

**Answer: A** — Use sin(kx)/x -> k, so the limit is 12/9 = 4/3.

### MCQ 740 [Statistics | Hard]

A teacher asks: grouped data has midpoint 10 frequency 5; midpoint 20 frequency 5; midpoint 30 frequency 5; midpoint 40 frequency 1. What is the estimated mean?

A. 93/4
B. 85/4
C. 81/4
D. 89/4

**Answer: B** — Mean = sum(fx)/sum(f) = 340/16 = 85/4.

### MCQ 741 [Vectors | Easy]

What is the magnitude of the vector (9, 12)?

A. 13
B. 17
C. 15
D. 19

**Answer: C** — sqrt(9^2+12^2) = sqrt(225) = 15.

### MCQ 742 [Calculus | Medium]

Find the limit as x approaches 5 of (x^2 - x - 20)/(x - 5).

A. 11
B. 13
C. 9
D. 7

**Answer: C** — Factor numerator as (x - 5)(x + 4), cancel, substitute x=5: 9.

### MCQ 743 [Calculus | Hard]

A teacher asks: if f(x) = 7x(x^2 + 7), what is f'(x)?

A. 21x^2 + 7
B. 14x^2 + 49
C. 7x^2 + 49
D. 21x^2 + 49

**Answer: D** — Expand to 7x^3 + 49x, then differentiate: 21x^2 + 49.

### MCQ 744 [Functions | Easy]

For homework practice, what is the discriminant of 1x^2 + 10x - 1 = 0?

A. 104
B. 112
C. 120
D. 96

**Answer: A** — D = b^2-4ac = 10^2-4(1)(-1) = 104.

### MCQ 745 [Geometry | Medium]

Two similar triangles have side ratio 1:4. The smaller has area 26 cm^2. What is the area of the larger (in cm^2)?

A. 520
B. 416
C. 624
D. 312

**Answer: B** — Areas scale by k^2 = 16, so area = 26 x 16 = 416 cm^2.

### MCQ 746 [Trigonometry | Easy]

What is the exact value of cos(750 degrees)?

A. 1
B. sqrt(3)/2
C. sqrt(2)/2
D. 1/2

**Answer: B** — 750 degrees is the same direction as 30 degrees; cos(30 degrees) = sqrt(3)/2.

### MCQ 747 [Exp and Log | Easy]

In an exam-style question, what is log base 10 of 100?

A. 2
B. 1
C. 4
D. 3

**Answer: A** — 10^2 = 100, so log base 10 of 100 is 2.

### MCQ 748 [Linear Programming | Medium]

A teacher asks: The feasible region has corner points (6,9), (7,2), (8,6). What is the minimum value of Z = 6x + 3y?

A. 54
B. 42
C. 48
D. 60

**Answer: C** — Z at corners is 63, 48, 66; minimum is 48.

### MCQ 749 [Calculus | Medium]

If f(x) = 6x^3 , find f''(5).

A. 174
B. 180
C. 192
D. 186

**Answer: B** — f''(x) = 36x , so f''(5) = 180.

### MCQ 750 [Algebra | Easy]

For homework practice, simplify sqrt(216) in the form m sqrt(6). What is m?

A. 6
B. 4
C. 10
D. 8

**Answer: A** — sqrt(216) = sqrt(36 x 6) = 6 sqrt(6), so m = 6.


---

## Sources

Topic coverage and order follow the Ethiopian Ministry of Education
curriculum textbooks and EUEE topic analyses below. Notes are summarized in
simple words and all practice questions are original; no textbook or past
paper text is copied.

- Grade 12 Mathematics student textbook (Ministry of Education edition, PDF):
  https://content.temari.et/textbooks/8219351c/Grade-12-Mathematics_Student-Textbook_English.pdf
- Grade 12 Mathematics revision cards by textbook chapter (Temari):
  https://temari.et/study/grade-12-mathematics
- Grade 11 Mathematics revision cards by textbook chapter (Temari):
  https://temari.et/study/grade-11-mathematics
- Ethiopian Grade 11 Mathematics textbook contents, Natural Science (Exam Galaxy):
  https://books.examgalaxy.com/books/grade-11-math-natural/
- Ethiopian Grade 12 Mathematics textbook contents, Natural Science (Exam Galaxy):
  https://books.examgalaxy.com/books/grade-12-math-natural/
- EUEE Natural Science high-yield topics, 2015-2018 E.C. papers (Abrari):
  https://abrari.app/guides/euee-natural-science-topics
- Grade 12 Mathematics past papers overview, Ethiopian curriculum (PrepX):
  https://prepx.temaribet.io/grade-12/mathematics/past-papers
- Ethiopian Grade 12 Mathematics student textbook, old curriculum units (Kehulum):
  https://kehulum.com/student-textbook/old/grade-12/mathematics
- Mathematics trainees module, secondary teacher training, curriculum unit map (2024):
  http://www.ethiopiafederalmejlis.org/downloads/Special_Capacity_Building_Training_Mathematics_Trainees%E2%80%99_Module.pdf
