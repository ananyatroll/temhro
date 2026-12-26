<!-- chapter 1: Sequences and Series (Grade 12 ) -->
<!-- page lesson_EueeNaturalMathematics_1: Sequences and Series (Grade 12 ) -->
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
- 1² + 2² + ... + n² = n(n + 1)(2n + 1)/6
- 1³ + 2³ + ... + n³ = [n(n + 1)/2]²
- Sum of a constant c, n times, is nc. Constants can come out of a sigma sum.

Recursive rule: each term is built from earlier terms, for example
a1 = 2, an = an-1 + 3. Write the first few terms one by one.

Applications: saving the same amount each month is arithmetic. Population or
money growing by the same percent each year is geometric. A bouncing ball
height is geometric. Loan and annuity problems also use geometric sums.

Common mistakes: using n instead of (n - 1) in the nth term; using the
infinite sum formula when |r| >= 1; forgetting that r can be negative.

Worked example: a1 = 3, d = 4. a10 = 3 + 9 x 4 = 39. S10 = 10/2 x (3 + 39) = 210.

<!-- chapter 2: Introduction to Calculus: Limits and Continuity (Grade 12 ) -->
<!-- page lesson_EueeNaturalMathematics_2: Introduction to Calculus: Limits and Continuity (Grade 12 ) -->
A limit asks: what value does f(x) get close to as x gets close to a?
It does not ask what f(a) is. The function may not even be defined at a.

- First try direct substitution. If you get a normal number, that is the limit.
- If you get 0/0, factor and cancel, or rationalise, then substitute again.
- Limit at infinity: only the highest powers matter. For a ratio of
  polynomials of the same degree, the limit is (leading coef)/(leading coef).
  If the bottom degree is bigger, the limit is 0.
- Standard limits (x in radians): sin x / x -> 1, tan x / x -> 1,
  (1 - cos x)/x² -> 1/2, (e^x - 1)/x -> 1, ln(1 + x)/x -> 1, as x -> 0.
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

<!-- chapter 3: Derivatives and Their Applications (Grade 12 ) -->
<!-- page lesson_EueeNaturalMathematics_3: Derivatives and Their Applications (Grade 12 ) -->
The derivative f'(x) is the rate of change, and the slope of the tangent.

Basic rules:
- d/dx (c) = 0 for a constant c
- d/dx (x^n) = n x^(n-1)  (power rule: bring power down, reduce power by 1)
- d/dx (e^x) = e^x;  d/dx (a^x) = a^x ln a
- d/dx (ln x) = 1/x
- d/dx (sin x) = cos x;  d/dx (cos x) = -sin x;  d/dx (tan x) = sec² x
- Sum rule: derivative of a sum is the sum of derivatives.
- Product rule: (uv)' = u'v + uv'
- Quotient rule: (u/v)' = (u'v - uv')/v²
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

Worked example: f(x) = x³ - 3x. f'(x) = 3x² - 3 = 0 gives x = 1 or x = -1.
f''(x) = 6x, so x = 1 is a local minimum and x = -1 is a local maximum.

<!-- chapter 4: Integrals and Their Applications (Grade 12 ) -->
<!-- page lesson_EueeNaturalMathematics_4: Integrals and Their Applications (Grade 12 ) -->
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

Worked example: integral from 0 to 2 of 3x² dx = [x³] from 0 to 2 = 8.

<!-- chapter 5: Statistics (Grade 11 and Grade 12 ) -->
<!-- page lesson_EueeNaturalMathematics_5: Statistics (Grade 11 and Grade 12 ) -->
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

<!-- chapter 6: Linear Programming (Grade 12 ) -->
<!-- page lesson_EueeNaturalMathematics_6: Linear Programming (Grade 12 ) -->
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

<!-- chapter 7: Mathematical Applications in Business (Grade 12 ) -->
<!-- page lesson_EueeNaturalMathematics_7: Mathematical Applications in Business (Grade 12 ) -->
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
10,000 x 1.1² = Birr 12,100.

<!-- chapter 8: Relations and Functions (Grade 11 ; Grade 10 ) -->
<!-- page lesson_EueeNaturalMathematics_8: Relations and Functions (Grade 11 ; Grade 10 ) -->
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
Inverse function f⁻¹ undoes f; it exists (as a function) when f is
one-to-one. To find it: write y = f(x), swap x and y, solve for y.
Graph of inverse is reflection in the line y = x. Note f^-1(x) is not 1/f(x).

Transformations of y = f(x): y = f(x) + k shifts up by k; y = f(x - h)
shifts right by h; y = -f(x) reflects in x-axis; y = f(-x) reflects in
y-axis; y = a f(x) stretches vertically.

Quadratic function f(x) = ax² + bx + c: vertex x = -b/(2a); opens up if
a > 0 (minimum), down if a < 0 (maximum). Roots from factorising or
x = [-b +/- sqrt(b² - 4ac)]/(2a). Discriminant D = b² - 4ac:
D > 0 two real roots, D = 0 one repeated root, D < 0 no real roots.
Sum of roots = -b/a, product of roots = c/a.

<!-- chapter 9: Rational Expressions and Rational Functions (Grade 11 ) -->
<!-- page lesson_EueeNaturalMathematics_9: Rational Expressions and Rational Functions (Grade 11 ) -->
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

<!-- chapter 10: Matrices and Determinants (Grade 11 Units 3 and 4) -->
<!-- page lesson_EueeNaturalMathematics_10: Matrices and Determinants (Grade 11 Units 3 and 4) -->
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

Inverse: A⁻¹ exists only if det(A) is not 0 (non-singular). For 2x2:
A⁻¹ = 1/(ad - bc) x [[d, -b],[-c, a]]. For larger matrices use adjoint:
A⁻¹ = adj(A)/det(A), or row reduction on [A | I]. Also (AB)⁻¹ = B⁻¹ A⁻¹
(order reverses).

Solving systems: write AX = B, then X = A⁻¹ B. Cramer's rule replaces one
column at a time with B and divides determinants. Row operations (swap rows,
multiply a row by a non-zero number, add a multiple of one row to another)
do not change the solution set.

Area of triangle with vertices (x1,y1), (x2,y2), (x3,y3) is
1/2 |det of rows (x1,y1,1), (x2,y2,1), (x3,y3,1)|. Determinant zero means
the three points are collinear.

Common mistakes: multiplying matrices entry by entry; forgetting to swap
b and c signs in the 2x2 inverse; trying to invert a singular matrix.

<!-- chapter 11: Vectors (Grade 11 ; 3D vectors from old Grade 12) -->
<!-- page lesson_EueeNaturalMathematics_11: Vectors (Grade 11 ; 3D vectors from old Grade 12) -->
A vector has magnitude (length) and direction. In components, v = (x, y)
or xi + yj. Magnitude |v| = sqrt(x² + y²). Unit vector = v/|v|.
Add and subtract component by component. Scalar multiplication stretches
or reverses the vector. Position vector of point P is OP; vector AB = B - A.

Dot (scalar) product: a . b = a1b1 + a2b2 = |a||b| cos(theta).
- a . b = 0 means a and b are perpendicular (for non-zero vectors).
- cos(theta) = (a . b)/(|a||b|) gives the angle between vectors.
- Projection of a onto b is (a . b)/|b| (scalar) in the direction of b.

Parallel vectors are scalar multiples of each other. A point dividing AB
in ratio m:n has position (nA + mB)/(m + n) (section formula); midpoint is
the average of endpoints. In 3D, v = (x, y, z), |v| = sqrt(x²+y²+z²),
and the dot product adds the third component product. Direction cosines
are x/|v|, y/|v|, z/|v|.

Applications: displacement, velocity, force. Resultant of two vectors is
their sum; equilibrium means the sum is zero.

<!-- chapter 12: Transformations of the Plane (Grade 11 ) -->
<!-- page lesson_EueeNaturalMathematics_12: Transformations of the Plane (Grade 11 ) -->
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

<!-- chapter 13: Probability and Counting (Grade 11 ) -->
<!-- page lesson_EueeNaturalMathematics_13: Probability and Counting (Grade 11 ) -->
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

<!-- chapter 14: Trigonometry (Grade 10 ; further trig from old Grade 11) -->
<!-- page lesson_EueeNaturalMathematics_14: Trigonometry (Grade 10 ; further trig from old Grade 11) -->
In a right triangle: sin = opposite/hypotenuse, cos = adjacent/hypotenuse,
tan = opposite/adjacent. On the unit circle, point at angle theta is
(cos theta, sin theta). Signs by quadrant: All positive in Q1, Sin in Q2,
Tan in Q3, Cos in Q4 (ASTC).

Exact values: sin 30 = 1/2, cos 30 = sqrt(3)/2, tan 30 = 1/sqrt(3);
sin 45 = cos 45 = sqrt(2)/2, tan 45 = 1; sin 60 = sqrt(3)/2, cos 60 = 1/2,
tan 60 = sqrt(3). Radians: 180 degrees = pi radians; arc length s = r theta
(theta in radians); sector area = 1/2 r² theta.

Identities: sin² x + cos² x = 1; 1 + tan² x = sec² x;
sin(2x) = 2 sin x cos x; cos(2x) = cos² x - sin² x = 2cos² x - 1
= 1 - 2sin² x; sin(A+B) = sin A cos B + cos A sin B;
cos(A+B) = cos A cos B - sin A sin B;
tan(A+B) = (tan A + tan B)/(1 - tan A tan B).
Periods: sin and cos repeat every 360 degrees (2pi); tan every 180 degrees.
Graph y = a sin(bx + c) + d: amplitude |a|, period 360/b degrees, shift from c, d.

Solving triangles: sine rule a/sin A = b/sin B = c/sin C = 2R.
Cosine rule c² = a² + b² - 2ab cos C. Area = 1/2 ab sin C.
Angle of elevation is measured up from horizontal; depression down.

<!-- chapter 15: Exponential and Logarithmic Functions (Grade 10 ) -->
<!-- page lesson_EueeNaturalMathematics_15: Exponential and Logarithmic Functions (Grade 10 ) -->
Exponent laws: a^m x a^n = a^(m+n); a^m/a^n = a^(m-n); (a^m)^n = a^(mn);
a⁰ = 1; a^(-n) = 1/a^n; a^(1/n) is the nth root of a; a^(m/n) = (nth root of a)^m.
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

<!-- chapter 16: Coordinate Geometry and Conic Sections (Grade 10 ; old Grade 11) -->
<!-- page lesson_EueeNaturalMathematics_16: Coordinate Geometry and Conic Sections -->
Distance between (x1,y1) and (x2,y2): sqrt((x2-x1)² + (y2-y1)²).
Midpoint: ((x1+x2)/2, (y1+y2)/2). Slope m = (y2-y1)/(x2-x1).
Line: y = mx + c; point-slope y - y1 = m(x - x1); general ax + by + c = 0.
Parallel lines have equal slopes. Perpendicular slopes multiply to -1.
Distance from point (x0,y0) to line ax + by + c = 0 is
|a x0 + b y0 + c|/sqrt(a² + b²). Angle between lines uses their slopes.

Circle: (x - h)² + (y - k)² = r² has centre (h,k), radius r. Complete
the square to read centre and radius from expanded form.
Parabola y = ax² + bx + c: axis x = -b/(2a). Standard y² = 4ax has focus
(a,0) and directrix x = -a.
Ellipse x^2/a² + y^2/b² = 1 (a > b): foci (+/-c, 0) with c² = a² - b²,
eccentricity e = c/a < 1. Hyperbola x^2/a² - y^2/b² = 1: c² = a² + b²,
e > 1, asymptotes y = +/- (b/a)x.
Conics come from cutting a cone; e = 0 circle, 0 < e < 1 ellipse,
e = 1 parabola, e > 1 hyperbola.

<!-- chapter 17: Complex Numbers, Logic and Proof (old curriculum; still seen in EUEE) -->
<!-- page lesson_EueeNaturalMathematics_17: Complex Numbers, Logic and Proof (old curriculum; still seen in EUEE) -->
Complex number z = a + bi with i² = -1. Real part a, imaginary part b.
Conjugate of a + bi is a - bi. Modulus |z| = sqrt(a² + b²).
Add/subtract part by part. Multiply using i² = -1:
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

<!-- chapter 18: Number System, Algebra and Geometry Foundations (Grades 9 and 10) -->
<!-- page lesson_EueeNaturalMathematics_18: Number System, Algebra and Geometry Foundations (Grades 9 and 10) -->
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
opposite interior angles. Pythagoras a² + b² = c^2. Similar triangles
have equal angles and proportional sides; areas scale by the square of the
side ratio, volumes by the cube. Circle: circumference 2 pi r, area pi r^2.
Volumes: prism = base area x height; cylinder pi r² h; cone 1/3 pi r² h;
sphere 4/3 pi r³; pyramid 1/3 base area x height.
Work and rate: work = rate x time; combined rate is the sum of rates,
never the sum of times. Speed = distance/time; average speed is total
distance over total time, not the average of speeds.

<!-- chapter 19: Exam Method -->
<!-- page lesson_EueeNaturalMathematics_19: Exam Method -->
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
