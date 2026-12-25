# EUEE Social Mathematics — Temhro Materials

Simple notes for Ethiopian Social Science stream students preparing for EUEE. This file follows the Ethiopian Grade 11 Social Science Mathematics units (relations and functions, rational functions, matrices, determinants, vectors, transformations, statistics, probability) and Grade 12 units (sequences and series, introduction to calculus, statistics, linear programming, mathematical applications in business), with Grade 9 to 10 foundations that past EUEE papers also test (sets, numbers, exponents and logarithms, coordinate geometry, measurement). Examples use school, market, transport, farm and bank situations. All questions here are original practice, written in EUEE style. Summaries are in simple words; see Sources at the end.

How to use: read one unit, cover flashcard answers and say them aloud, then do MCQs without looking. Check explanations, redo wrong ones next day.

## Unit 1: Foundations — Sets, Numbers, Algebra, Geometry

- Set: collection of distinct objects. Union = in A or B or both. Intersection = in both. Complement = in universal set but not in A. Empty set has no elements; power set of a set with n elements has 2^n subsets.
- Number types: natural (1,2,3...), whole (0,1,2...), integers (..., -1,0,1...), rational (p/q, q nonzero), irrational (sqrt2, pi; nonterminating nonrepeating decimal), real = rational + irrational.
- Exponents: a^m x a^n = a^(m+n); a^m/a^n = a^(m-n); (a^m)^n = a^(mn); a^0=1 (a nonzero); a^(-n)=1/a^n; sqrt(a)=a^(1/2).
- Logarithm: log base b of y = x means b^x=y. log(ab)=log a+log b; log(a/b)=log a-log b; log(a^n)=n log a. Example: log base 2 of 32 = 5 because 2^5=32.
- Surds: simplify by taking out square factors: sqrt(50)=sqrt(25x2)=5sqrt2. Rationalise denominator by multiplying top and bottom by conjugate/surd.
- Quadratic x^2+bx+c=0: factor, complete square, or formula x=[-b +- sqrt(b^2-4ac)]/(2a). Discriminant D=b^2-4ac: D>0 two distinct real roots, D=0 repeated root, D<0 no real roots.
- Inequalities: solving like equations, but multiplying/dividing by negative number flips sign. Absolute value |x-a|=d means x=a+d or x=a-d.
- Coordinate geometry: slope m=(y2-y1)/(x2-x1); parallel lines equal slopes; perpendicular slopes multiply to -1. Line y=mx+c. Distance sqrt((x2-x1)^2+(y2-y1)^2). Midpoint average of coordinates. Circle (x-h)^2+(y-k)^2=r^2.
- Measurement/trigonometry basics: triangle area half base x height; trapezium half sum of parallel sides x height; circle area pi r^2, circumference 2 pi r. Right triangle: sin=opp/hyp, cos=adj/hyp, tan=opp/adj; Pythagoras a^2+b^2=c^2.
- Worked example: A triangular plot base 20 m, height 12 m: area = 0.5x20x12=120 square metres.

## Unit 2: Relations, Functions and Rational Functions

- Relation pairs inputs with outputs. Function: each input has exactly one output. Vertical line test on graph.
- Domain = allowed inputs; range = outputs. For sqrt(u), need u>=0. For fraction, denominator nonzero.
- f(a) means substitute x=a. Composition f(g(x)): do g first. Inverse undoes function; find by swapping x,y and solving.
- Linear f(x)=mx+c: slope m, y-intercept c, zero at x=-c/m.
- Quadratic f(x)=a(x-h)^2+k: vertex (h,k); opens up if a>0 (range y>=k), down if a<0 (range y<=k); axis x=h.
- Even: f(-x)=f(x), symmetric about y-axis. Odd: f(-x)=-f(x), symmetric about origin.
- Exponential f(x)=a b^x grows if b>1, decays if 0<b<1. Population/money percent growth: multiply by (1+r) each period.
- Rational function: polynomial/polynomial. Vertical asymptote where denominator zero (and numerator nonzero). Horizontal asymptote: compare degrees; equal degrees give ratio of leading coefficients; numerator degree smaller gives y=0.
- Piecewise function: choose rule by condition on x. Absolute value function graph is V-shaped.
- Worked example: Taxi fare f(x)=50+30x Birr for x km. f(10)=50+300=350 Birr. Inverse: x=(fare-50)/30 km.

## Unit 3: Matrices and Determinants

- Matrix is rectangular array; size rows by columns. Entry a_ij is row i, column j.
- Add/subtract/scalar multiply entry by entry; addition needs same size.
- Multiply AB: row of A dot column of B. (m by n)(n by p) = m by p. Generally AB is not BA.
- Transpose: rows become columns. Identity I leaves matrix unchanged. Zero matrix all entries 0.
- Determinant [[a,b],[c,d]] = ad-bc. Triangular determinant = product of diagonal. Row swap flips sign; common factor of a row can be factored out.
- Singular: determinant 0, no inverse. Inverse of [[a,b],[c,d]] = 1/(ad-bc) [[d,-b],[-c,a]].
- Solve linear systems by inverse matrix or Cramer rule: replace column with constants, divide determinants.
- Applications: tables of sales by shop/month, input-output, solving price/quantity systems.
- Worked example: det [[3,2],[1,4]]=3x4-2x1=10, so invertible.

## Unit 4: Vectors and Transformations of the Plane

- Vector has magnitude and direction; components (a,b). Add/subtract/scalar multiply componentwise. AB = B-A.
- Magnitude |(a,b)|=sqrt(a^2+b^2). Unit vector = vector/magnitude.
- Dot product (a,b).(c,d)=ac+bd = |u||v|cos(theta). Perpendicular iff dot=0. Parallel iff one is scalar multiple of other.
- Position vector, midpoint average. Map displacement: east/north components add.
- Transformations: translation add vector; reflection flips over line (x-axis: (x,-y); y-axis: (-x,y); y=x: (y,x)); rotation about origin 90 deg anticlockwise (x,y)->(-y,x), 180 deg ->(-x,-y); enlargement scale k from origin (x,y)->(kx,ky), areas scale by k^2.
- Worked example: Walk 3 km east then 4 km north: displacement (3,4), distance from start 5 km.

## Unit 5: Statistics

- Data types: qualitative (categories) vs quantitative (numbers); discrete (counts) vs continuous (measurements). Population = all; sample = part. Random sample gives equal chance, reduces bias.
- Frequency tables, class limits, class mark = midpoint of class, cumulative frequency. Bar chart, histogram (continuous classes, area/height frequency), frequency polygon, pie chart angle = fraction x 360 degrees.
- Mean = sum/n; frequency mean = sum(fx)/sum(f); weighted mean weights importance. Median middle after ordering; mode most frequent.
- Dispersion: range=max-min; quartiles Q1,Q3; IQR=Q3-Q1; variance mean squared deviation; standard deviation sqrt(variance); coefficient of variation = sd/mean x100%.
- Skew: mean > median > mode often positive skew (long right tail); reverse for negative; equal approx symmetric. Mean is pulled by outliers; median is resistant.
- Sampling: simple random, stratified (groups represented), systematic (every kth). Good sample represents population.
- Worked example: Scores 60,70,80: mean 70, median 70, range 20.

## Unit 6: Probability

- P(event)=favourable/total for equally likely outcomes; always 0 to 1. Complement P(not A)=1-P(A).
- Mutually exclusive: cannot both happen; P(A or B)=P(A)+P(B). General: P(A or B)=P(A)+P(B)-P(A and B).
- Independent: P(A and B)=P(A)P(B). Conditional P(A|B)=P(A and B)/P(B). Without replacement changes probabilities.
- Counting: multiplication principle; permutations nPr=n!/(n-r)! order matters; combinations nCr=n!/(r!(n-r)!) order does not matter.
- Tree diagrams for two stages. Expected value = sum(value x probability). Binomial idea: repeated independent trials, P(all success)=p^n.
- Worked example: Bag 3 red, 2 blue: P(red)=3/5; P(not red)=2/5.

## Unit 7: Sequences and Series

- Sequence ordered list; series is sum of terms. Recursive vs explicit formula.
- Arithmetic: constant difference d; a_n=a1+(n-1)d; S_n=n/2(a1+a_n). Salary/saving fixed increase.
- Geometric: constant ratio r; a_n=a1 r^(n-1); S_n=a1(r^n-1)/(r-1), r nonzero difference from 1. Population/interest percent growth.
- Arithmetic mean (a+b)/2; geometric mean sqrt(ab) for positive a,b.
- Sigma: sum k=1..n k=n(n+1)/2; sum k^2=n(n+1)(2n+1)/6; sum constant c over n terms = cn.
- Infinite geometric: converges iff |r|<1, sum=a1/(1-r); otherwise diverges.
- Worked example: Save 1000 Birr month 1, +200 monthly: month 10 saves 1000+9x200=2800 Birr.

## Unit 8: Introduction to Calculus

- Limit: value approached as x nears a point; polynomials substitute directly; rational may factor and cancel; at infinity compare leading terms.
- Continuity at a point: function defined there, limit exists, equal. Removable discontinuity is a hole.
- Derivative f'(x): instantaneous rate, tangent slope. Power rule: derivative x^n = n x^(n-1). Sum/constant multiple rules. Standard: sin->cos, cos->-sin, e^x->e^x, ln x->1/x.
- Applications: tangent slope, increasing where f'>0, decreasing where f'<0, critical points f'=0, max/min test, marginal cost/revenue/profit in business, optimisation (max profit, min cost).
- Integral reverses derivative: integral x^n dx=x^(n+1)/(n+1)+C (n not -1). Definite integral F(b)-F(a); area under curve above axis; total change from rate.
- Worked example: C(x)=x^2+20x+500 Birr. Marginal cost C'(x)=2x+20; at x=10, 40 Birr per extra item approx.

## Unit 9: Introduction to Linear Programming

- Model: decision variables x,y >=0; objective Z=ax+by maximise profit or minimise cost; constraints linear inequalities from limited labour, land, materials, money, demand.
- Graph each constraint half-plane using boundary line and test point; feasible region satisfies all.
- Corner point theorem: bounded feasible region optimum occurs at a corner. Evaluate Z at all corners, choose best.
- Slack = unused resource in <= constraint. Infeasible = no feasible point. Unbounded = objective can grow without limit.
- Applications: farm crop mix, factory products, diet, transport, study time allocation.
- Worked example: Maximise Z=30x+40y at corners (0,10),(10,5),(15,0): values 400,500,450; best 500 at (10,5).

## Unit 10: Mathematical Applications in Business

- Cost C(x)=fixed+variable per unit x; revenue R(x)=price x; profit P=R-C. Break-even: R=C, quantity=fixed/(price-variable cost).
- Percent: increase multiply (1+r), decrease multiply (1-r). Discount, markup, profit/loss percent on cost unless stated.
- Simple interest I=Prt/100. Compound A=P(1+r/100)^t. Present value discounts future: PV=FV/(1+r)^t. Annuity: equal regular payments; ignoring interest total=payment x number.
- Tax and VAT: Ethiopia VAT commonly 15% in textbook problems, total=115% of pre-VAT price; withholding/income tax percent of stated base, read question carefully.
- Depreciation: straight line equal yearly loss; reducing balance percent of current value.
- Exchange rates, commission, salary, ratio sharing, unit price comparisons.
- Worked example: Buy 800 Birr, sell 1000 Birr: profit 200, profit percent=200/800x100=25%.

## Exam Tips for EUEE Social Mathematics

- Past papers mix Grade 9 to 12; do not skip foundations. Show formula first, substitute carefully, check units (Birr, kg, degrees).
- Common traps: median after ordering, probability without replacement, discriminant sign, denominator zero, percent base (cost vs selling price), corner points including axes intercepts, |r|<1 for infinite sum.
- Estimate answer size; eliminate impossible options (probability above 1, negative length, price after discount above marked price).

---

## Quick Revision Map (audit update)

Unit coverage in this file after audit (flashcards / MCQs). Use it to plan revision: weak units first, then mixed timed practice.

- Foundations: Sets, Numbers, Algebra, Coordinate Geometry and Measurement: 55 flashcards, 70 MCQs
- Introduction to Calculus: 55 flashcards, 80 MCQs
- Introduction to Linear Programming: 30 flashcards, 60 MCQs
- Mathematical Applications in Business: 35 flashcards, 70 MCQs
- Matrices and Determinants: 55 flashcards, 80 MCQs
- Probability: 55 flashcards, 80 MCQs
- Relations, Functions and Rational Functions: 60 flashcards, 80 MCQs
- Sequences and Series: 45 flashcards, 70 MCQs
- Statistics: 60 flashcards, 90 MCQs
- Vectors and Transformations of the Plane: 50 flashcards, 70 MCQs

Audit notes: every flashcard and MCQ below is also in the app data with the same wording; reading passages are included inside each reading question so questions can be answered on their own. Check calculations in explanations when you mark your work; if an option looks like a rounded value, recompute before choosing.

## Flashcards (500)

**FC001.** [Foundations: Sets, Numbers, Algebra, Coordinate Geometry and Measurement] Q: What is a set?
A: A collection of distinct objects.

**FC002.** [Foundations: Sets, Numbers, Algebra, Coordinate Geometry and Measurement] Q: What does A union B contain?
A: Elements in A or B or both.

**FC003.** [Foundations: Sets, Numbers, Algebra, Coordinate Geometry and Measurement] Q: What does A intersection B contain?
A: Elements common to A and B.

**FC004.** [Foundations: Sets, Numbers, Algebra, Coordinate Geometry and Measurement] Q: When is a number rational?
A: It can be written as p/q with integers, q nonzero.

**FC005.** [Foundations: Sets, Numbers, Algebra, Coordinate Geometry and Measurement] Q: Rule for a^m x a^n?
A: a^(m+n).

**FC006.** [Foundations: Sets, Numbers, Algebra, Coordinate Geometry and Measurement] Q: Rule for (a^m)^n?
A: a^(mn).

**FC007.** [Foundations: Sets, Numbers, Algebra, Coordinate Geometry and Measurement] Q: Meaning of log base b of y?
A: Power to which b is raised to get y.

**FC008.** [Foundations: Sets, Numbers, Algebra, Coordinate Geometry and Measurement] Q: Slope formula?
A: (y2-y1)/(x2-x1).

**FC009.** [Foundations: Sets, Numbers, Algebra, Coordinate Geometry and Measurement] Q: In social-science mathematics, distance formula?
A: sqrt((x2-x1)^2+(y2-y1)^2).

**FC010.** [Foundations: Sets, Numbers, Algebra, Coordinate Geometry and Measurement] Q: Circle equation centre (h,k) radius r?
A: (x-h)^2+(y-k)^2=r^2.

**FC011.** [Foundations: Sets, Numbers, Algebra, Coordinate Geometry and Measurement] Q: SOH CAH TOA meaning?
A: sin=opp/hyp, cos=adj/hyp, tan=opp/adj.

**FC012.** [Foundations: Sets, Numbers, Algebra, Coordinate Geometry and Measurement] Q: Area of a triangle from base and height?
A: Half base times height.

**FC013.** [Foundations: Sets, Numbers, Algebra, Coordinate Geometry and Measurement] Q: A trapezium has parallel sides 6 cm and 16 cm, height 8 cm. Its area is:
A: 88 square units  |  Area = (1/2)(6+16) x 8 = 88 square cm.

**FC014.** [Foundations: Sets, Numbers, Algebra, Coordinate Geometry and Measurement] Q: The circle (x - 1)^2 + (y + 3)^2 = 49 has centre and radius:
A: Centre (1,-3), radius 7  |  Compare with (x-h)^2+(y-k)^2=r^2: h=1, k=-3, r=sqrt(49)=7.

**FC015.** [Foundations: Sets, Numbers, Algebra, Coordinate Geometry and Measurement] Q: The circle (x - 3)^2 + (y - 5)^2 = 64 has centre and radius:
A: Centre (3,5), radius 8  |  Compare with (x-h)^2+(y-k)^2=r^2: h=3, k=5, r=sqrt(64)=8.

**FC016.** [Foundations: Sets, Numbers, Algebra, Coordinate Geometry and Measurement] Q: In a right triangle, opposite side is 5, adjacent side is 12 and hypotenuse is 13. What is cos of the angle?
A: 12/13  |  Use SOH CAH TOA: cos = 12/13 for these sides.

**FC017.** [Foundations: Sets, Numbers, Algebra, Coordinate Geometry and Measurement] Q: What is log base 10 of 100?
A: 2  |  10^2=100, so the logarithm is 2.

**FC018.** [Foundations: Sets, Numbers, Algebra, Coordinate Geometry and Measurement] Q: A parallelogram has base 19 cm and vertical height 13 cm. Its area is:
A: 247 square units  |  Area = base x height = 19 x 13 = 247 square cm.

**FC019.** [Foundations: Sets, Numbers, Algebra, Coordinate Geometry and Measurement] Q: Write 75% as a fraction in lowest terms.
A: 3/4  |  75% = 75/100 = 3/4 after cancelling.

**FC020.** [Foundations: Sets, Numbers, Algebra, Coordinate Geometry and Measurement] Q: If A = {1, 4, 14, 16} and B = {2, 3, 12, 16}, what is A union B?
A: {1, 2, 3, 4, 12, 14, 16}  |  Apply the set operation element by element: the result is {1, 2, 3, 4, 12, 14, 16}.

**FC021.** [Foundations: Sets, Numbers, Algebra, Coordinate Geometry and Measurement] Q: Write 45% as a fraction in lowest terms.
A: 9/20  |  45% = 45/100 = 9/20 after cancelling.

**FC022.** [Foundations: Sets, Numbers, Algebra, Coordinate Geometry and Measurement] Q: What is log base 5 of 3125?
A: 5  |  5^5=3125, so the logarithm is 5.

**FC023.** [Foundations: Sets, Numbers, Algebra, Coordinate Geometry and Measurement] Q: Solve 2x - 6 > 6.
A: x > 6  |  Subtract -6: 2x > 12. Divide by positive 2: x > 6.

**FC024.** [Foundations: Sets, Numbers, Algebra, Coordinate Geometry and Measurement] Q: Solve 3x - 6 > 18.
A: x > 8  |  Subtract -6: 3x > 24. Divide by positive 3: x > 8.

**FC025.** [Foundations: Sets, Numbers, Algebra, Coordinate Geometry and Measurement] Q: Solve 3^(x+1) = 27.
A: 2  |  Equal bases give x+1=3, so x=2.

**FC026.** [Foundations: Sets, Numbers, Algebra, Coordinate Geometry and Measurement] Q: In a class test, solve 3^(x+1) = 729.
A: 5  |  Equal bases give x+1=6, so x=5.

**FC027.** [Foundations: Sets, Numbers, Algebra, Coordinate Geometry and Measurement] Q: What is the distance between (3,3) and (21,27)?
A: 30  |  Distance = sqrt(18^2+24^2)=sqrt(900)=30.

**FC028.** [Foundations: Sets, Numbers, Algebra, Coordinate Geometry and Measurement] Q: What is (5^5)^3 as a power of 5?
A: 5^15  |  Multiply exponents: 5 x 3=15.

**FC029.** [Foundations: Sets, Numbers, Algebra, Coordinate Geometry and Measurement] Q: In a right triangle, opposite side is 3, adjacent side is 4 and hypotenuse is 5. What is cos of the angle?
A: 4/5  |  Use SOH CAH TOA: cos = 4/5 for these sides.

**FC030.** [Foundations: Sets, Numbers, Algebra, Coordinate Geometry and Measurement] Q: Simplify sqrt(567).
A: 9sqrt(7)  |  567=81 x 7, so sqrt(567)=9sqrt(7).

**FC031.** [Foundations: Sets, Numbers, Algebra, Coordinate Geometry and Measurement] Q: Kebede and a friend share 90 Birr in the ratio 9:6. How much does the first person get?
A: 54 Birr  |  There are 15 parts, each 6 Birr, so first share is 9 x 6 = 54 Birr.

**FC032.** [Foundations: Sets, Numbers, Algebra, Coordinate Geometry and Measurement] Q: What is the slope of the line through (-3,4) and (-1,0)?
A: -2  |  Slope = (0-4)/(-1--3) = -4/2 = -2.

**FC033.** [Foundations: Sets, Numbers, Algebra, Coordinate Geometry and Measurement] Q: For revision practice, solve 5^(x+3) = 3125.
A: 2  |  Equal bases give x+3=5, so x=2.

**FC034.** [Foundations: Sets, Numbers, Algebra, Coordinate Geometry and Measurement] Q: Write 10% as a fraction in lowest terms.
A: 1/10  |  10% = 10/100 = 1/10 after cancelling.

**FC035.** [Foundations: Sets, Numbers, Algebra, Coordinate Geometry and Measurement] Q: A trapezium has parallel sides 10 cm and 19 cm, height 6 cm. Its area is:
A: 87 square units  |  Area = (1/2)(10+19) x 6 = 87 square cm.

**FC036.** [Foundations: Sets, Numbers, Algebra, Coordinate Geometry and Measurement] Q: What is the distance between (2,0) and (20,24)?
A: 30  |  Distance = sqrt(18^2+24^2)=sqrt(900)=30.

**FC037.** [Foundations: Sets, Numbers, Algebra, Coordinate Geometry and Measurement] Q: Simplify sqrt(324).
A: 6sqrt(9)  |  324=36 x 9, so sqrt(324)=6sqrt(9).

**FC038.** [Foundations: Sets, Numbers, Algebra, Coordinate Geometry and Measurement] Q: The number pi is best classified as a/an:
A: irrational number  |  pi fits the definition of irrational number.

**FC039.** [Foundations: Sets, Numbers, Algebra, Coordinate Geometry and Measurement] Q: If A = {1, 2, 3, 4} and B = {1, 9, 14, 16}, what is A union B?
A: {1, 2, 3, 4, 9, 14, 16}  |  Apply the set operation element by element: the result is {1, 2, 3, 4, 9, 14, 16}.

**FC040.** [Foundations: Sets, Numbers, Algebra, Coordinate Geometry and Measurement] Q: Samuel and a friend share 48 Birr in the ratio 3:9. How much does the first person get?
A: 12 Birr  |  There are 12 parts, each 4 Birr, so first share is 3 x 4 = 12 Birr.

**FC041.** [Foundations: Sets, Numbers, Algebra, Coordinate Geometry and Measurement] Q: What is the distance between (0,-2) and (10,22)?
A: 26  |  Distance = sqrt(10^2+24^2)=sqrt(676)=26.

**FC042.** [Foundations: Sets, Numbers, Algebra, Coordinate Geometry and Measurement] Q: If A = {4, 13, 17, 18} and B = {2, 4, 8, 15}, what is A union B?
A: {2, 4, 8, 13, 15, 17, 18}  |  Apply the set operation element by element: the result is {2, 4, 8, 13, 15, 17, 18}.

**FC043.** [Foundations: Sets, Numbers, Algebra, Coordinate Geometry and Measurement] Q: A student asks: solve 3^(x+2) = 243.
A: 3  |  Equal bases give x+2=5, so x=3.

**FC044.** [Foundations: Sets, Numbers, Algebra, Coordinate Geometry and Measurement] Q: Solve 2x + 2 > -2.
A: x > -2  |  Subtract 2: 2x > -4. Divide by positive 2: x > -2.

**FC045.** [Foundations: Sets, Numbers, Algebra, Coordinate Geometry and Measurement] Q: Try this practice item: solve 5^(x+3) = 390625.
A: 5  |  Equal bases give x+3=8, so x=5.

**FC046.** [Foundations: Sets, Numbers, Algebra, Coordinate Geometry and Measurement] Q: The number 7/3 is best classified as a/an:
A: rational number  |  7/3 fits the definition of rational number.

**FC047.** [Foundations: Sets, Numbers, Algebra, Coordinate Geometry and Measurement] Q: Simplify sqrt(900).
A: 15sqrt(4)  |  900=225 x 4, so sqrt(900)=15sqrt(4).

**FC048.** [Foundations: Sets, Numbers, Algebra, Coordinate Geometry and Measurement] Q: Dereje and a friend share 39 Birr in the ratio 4:9. How much does the first person get?
A: 12 Birr  |  There are 13 parts, each 3 Birr, so first share is 4 x 3 = 12 Birr.

**FC049.** [Foundations: Sets, Numbers, Algebra, Coordinate Geometry and Measurement] Q: If A = {8, 11, 12, 14} and B = {3, 4, 5, 15}, what is A minus B?
A: {8, 11, 12, 14}  |  Apply the set operation element by element: the result is {8, 11, 12, 14}.

**FC050.** [Foundations: Sets, Numbers, Algebra, Coordinate Geometry and Measurement] Q: What is the distance between (-3,1) and (6,13)?
A: 15  |  Distance = sqrt(9^2+12^2)=sqrt(225)=15.

**FC051.** [Foundations: Sets, Numbers, Algebra, Coordinate Geometry and Measurement] Q: The solutions of x^2 - 14x + 48 = 0 are:
A: x = 8 or x = 6  |  Factor as (x-(8))(x-(6))=0, so x=8 or x=6.

**FC052.** [Foundations: Sets, Numbers, Algebra, Coordinate Geometry and Measurement] Q: The circle (x - 2)^2 + (y + 2)^2 = 16 has centre and radius:
A: Centre (2,-2), radius 4  |  Compare with (x-h)^2+(y-k)^2=r^2: h=2, k=-2, r=sqrt(16)=4.

**FC053.** [Foundations: Sets, Numbers, Algebra, Coordinate Geometry and Measurement] Q: Hanna and a friend share 60 Birr in the ratio 8:4. How much does the first person get?
A: 40 Birr  |  There are 12 parts, each 5 Birr, so first share is 8 x 5 = 40 Birr.

**FC054.** [Foundations: Sets, Numbers, Algebra, Coordinate Geometry and Measurement] Q: What is the slope of the line through (4,-2) and (8,-8)?
A: -3/2  |  Slope = (-8--2)/(8-4) = -6/4 = -3/2.

**FC055.** [Foundations: Sets, Numbers, Algebra, Coordinate Geometry and Measurement] Q: In an exam-style question, solve 5^(x+1) = 3125.
A: 4  |  Equal bases give x+1=5, so x=4.

**FC056.** [Relations, Functions and Rational Functions] Q: What is a function?
A: Each input has exactly one output.

**FC057.** [Relations, Functions and Rational Functions] Q: Domain of a function?
A: Set of allowed input values.

**FC058.** [Relations, Functions and Rational Functions] Q: Range of a function?
A: Set of output values obtained.

**FC059.** [Relations, Functions and Rational Functions] Q: How to find inverse of linear function?
A: Swap x and y, then solve for y.

**FC060.** [Relations, Functions and Rational Functions] Q: Even function test?
A: f(-x)=f(x).

**FC061.** [Relations, Functions and Rational Functions] Q: Odd function test?
A: f(-x)=-f(x).

**FC062.** [Relations, Functions and Rational Functions] Q: Vertical asymptote occurs where?
A: Denominator zero and function undefined (often).

**FC063.** [Relations, Functions and Rational Functions] Q: Vertex form of quadratic?
A: a(x-h)^2+k, vertex (h,k).

**FC064.** [Relations, Functions and Rational Functions] Q: Zero of function?
A: Input where output is 0.

**FC065.** [Relations, Functions and Rational Functions] Q: Composition f(g(x)) means?
A: Apply g first, then f.

**FC066.** [Relations, Functions and Rational Functions] Q: For x^2 - 5x + 4 = 0, discriminant and roots are:
A: discriminant 9, two distinct real roots  |  Discriminant = (-5)^2-4(4)=9>0, so two distinct real roots.

**FC067.** [Relations, Functions and Rational Functions] Q: If f(x) = 4x^2 + 1x - 7, what is f(2)?
A: 11  |  Substitute x=2: 4(2)^2 + 1(2) - 7 = 11.

**FC068.** [Relations, Functions and Rational Functions] Q: What is the range of f(x) = 1(x - (-5))^2 + 4?
A: y >= 4  |  Vertex y-value is 4 and parabola opens up, so y >= 4.

**FC069.** [Relations, Functions and Rational Functions] Q: For x^2 + 3x + 2 = 0, discriminant and roots are:
A: discriminant 1, two distinct real roots  |  Discriminant = (3)^2-4(2)=1>0, so two distinct real roots.

**FC070.** [Relations, Functions and Rational Functions] Q: The zero of f(x) = 6x + 18 is:
A: -3  |  Set 6x+18=0, so x=-3.

**FC071.** [Relations, Functions and Rational Functions] Q: If f(x)=3x-5 and g(x)=4x-1, what is f(g(2))?
A: 16  |  g(2)=7; then f(7)=3(7)-5=16.

**FC072.** [Relations, Functions and Rational Functions] Q: For f(x) = (1x - 3)/(x - (2)), the vertical asymptote is:
A: x = 2  |  Denominator is zero at x=2, giving vertical asymptote x=2.

**FC073.** [Relations, Functions and Rational Functions] Q: If f(x) = 4x + 0, what is f(4)?
A: 16  |  f(4)=4(4)+0=16.

**FC074.** [Relations, Functions and Rational Functions] Q: If f(x)=4x+2 for x>-1 and f(x)=x^2 for x<=-1, what is f(3)?
A: 14  |  Since 3>-1, use first rule: 4(3)+2=14.

**FC075.** [Relations, Functions and Rational Functions] Q: The function f(x)=|x| is a/an:
A: even function  |  Check f(-x): it equals f(x) for even, -f(x) for odd; here it gives even function.

**FC076.** [Relations, Functions and Rational Functions] Q: What is the domain of f(x) = sqrt(x - (-2))?
A: x >= -2  |  Inside a square root must be nonnegative: x-(-2)>=0, so x>=-2.

**FC077.** [Relations, Functions and Rational Functions] Q: The horizontal asymptote of f(x)=(2x+4)/(7x+2) is:
A: y = 2/7  |  Degrees are equal, so ratio of leading coefficients is 2/7=2/7.

**FC078.** [Relations, Functions and Rational Functions] Q: What is the range of f(x) = -3(x - (-5))^2 + 2?
A: y <= 2  |  Vertex y-value is 2 and parabola opens down, so y <= 2.

**FC079.** [Relations, Functions and Rational Functions] Q: If f(x) = 5x - 4, what is f(8)?
A: 36  |  f(8)=5(8)-4=36.

**FC080.** [Relations, Functions and Rational Functions] Q: What is the range of f(x) = 3(x - (1))^2 + 6?
A: y >= 6  |  Vertex y-value is 6 and parabola opens up, so y >= 6.

**FC081.** [Relations, Functions and Rational Functions] Q: If f(x) = 2x - 1, what is f inverse of x?
A: (x + 1)/2  |  Set y=2x-1, swap and solve: inverse is (x + 1)/2.

**FC082.** [Relations, Functions and Rational Functions] Q: In a class test, The zero of f(x) = 5x - 20 is:
A: 4  |  Set 5x-20=0, so x=4.

**FC083.** [Relations, Functions and Rational Functions] Q: In a class test, for f(x) = (3x - 4)/(x - (-5)), the vertical asymptote is:
A: x = -5  |  Denominator is zero at x=-5, giving vertical asymptote x=-5.

**FC084.** [Relations, Functions and Rational Functions] Q: What is the domain of f(x) = sqrt(x - (8))?
A: x >= 8  |  Inside a square root must be nonnegative: x-(8)>=0, so x>=8.

**FC085.** [Relations, Functions and Rational Functions] Q: For f(x) = 2(x - (-3))^2 - 2, the vertex is:
A: (-3,-2)  |  Vertex form a(x-h)^2+k has vertex (h,k)=(-3,-2).

**FC086.** [Relations, Functions and Rational Functions] Q: If f(x)=4x+0 and g(x)=5x-3, what is f(g(4))?
A: 68  |  g(4)=17; then f(17)=4(17)+0=68.

**FC087.** [Relations, Functions and Rational Functions] Q: For revision practice, The zero of f(x) = 4x - 12 is:
A: 3  |  Set 4x-12=0, so x=3.

**FC088.** [Relations, Functions and Rational Functions] Q: What is the domain of f(x) = 4/(x - (1))?
A: all real x except 1  |  Denominator cannot be zero: x-(1) is not 0, so x is not 1.

**FC089.** [Relations, Functions and Rational Functions] Q: In a class test, if f(x)=5x+5 for x>5 and f(x)=x^2 for x<=5, what is f(9)?
A: 50  |  Since 9>5, use first rule: 5(9)+5=50.

**FC090.** [Relations, Functions and Rational Functions] Q: For revision practice, if f(x)=4x-4 for x>0 and f(x)=x^2 for x<=0, what is f(1)?
A: 0  |  Since 1>0, use first rule: 4(1)-4=0.

**FC091.** [Relations, Functions and Rational Functions] Q: In a class test, what is the domain of f(x) = 5/(x - (-8))?
A: all real x except -8  |  Denominator cannot be zero: x-(-8) is not 0, so x is not -8.

**FC092.** [Relations, Functions and Rational Functions] Q: If f(x) = 4x - 7, what is f inverse of x?
A: (x + 7)/4  |  Set y=4x-7, swap and solve: inverse is (x + 7)/4.

**FC093.** [Relations, Functions and Rational Functions] Q: What is the domain of f(x) = sqrt(x - (-5))?
A: x >= -5  |  Inside a square root must be nonnegative: x-(-5)>=0, so x>=-5.

**FC094.** [Relations, Functions and Rational Functions] Q: The function f(x)=x^2+x is a/an:
A: neither even nor odd  |  Check f(-x): it equals f(x) for even, -f(x) for odd; here it gives neither even nor odd.

**FC095.** [Relations, Functions and Rational Functions] Q: A student asks: if f(x)=5x+4 for x>4 and f(x)=x^2 for x<=4, what is f(7)?
A: 39  |  Since 7>4, use first rule: 5(7)+4=39.

**FC096.** [Relations, Functions and Rational Functions] Q: If f(x) = 5x + 2, what is f(6)?
A: 32  |  f(6)=5(6)+2=32.

**FC097.** [Relations, Functions and Rational Functions] Q: If f(x)=2x+2 and g(x)=2x+5, what is f(g(-1))?
A: 8  |  g(-1)=3; then f(3)=2(3)+2=8.

**FC098.** [Relations, Functions and Rational Functions] Q: In a class test, for f(x) = -1(x - (3))^2 + 2, the vertex is:
A: (3,2)  |  Vertex form a(x-h)^2+k has vertex (h,k)=(3,2).

**FC099.** [Relations, Functions and Rational Functions] Q: For revision practice, what is the domain of f(x) = 4/(x - (-4))?
A: all real x except -4  |  Denominator cannot be zero: x-(-4) is not 0, so x is not -4.

**FC100.** [Relations, Functions and Rational Functions] Q: For revision practice, for f(x) = (5x + 5)/(x - (6)), the vertical asymptote is:
A: x = 6  |  Denominator is zero at x=6, giving vertical asymptote x=6.

**FC101.** [Relations, Functions and Rational Functions] Q: What is the domain of f(x) = sqrt(x - (3))?
A: x >= 3  |  Inside a square root must be nonnegative: x-(3)>=0, so x>=3.

**FC102.** [Relations, Functions and Rational Functions] Q: A student asks: for f(x) = (4x + 4)/(x - (-7)), the vertical asymptote is:
A: x = -7  |  Denominator is zero at x=-7, giving vertical asymptote x=-7.

**FC103.** [Relations, Functions and Rational Functions] Q: A student asks: The zero of f(x) = 2x - 12 is:
A: 6  |  Set 2x-12=0, so x=6.

**FC104.** [Relations, Functions and Rational Functions] Q: Try this practice item: The zero of f(x) = 6x - 24 is:
A: 4  |  Set 6x-24=0, so x=4.

**FC105.** [Relations, Functions and Rational Functions] Q: For revision practice, for f(x) = -2(x - (-5))^2 - 3, the vertex is:
A: (-5,-3)  |  Vertex form a(x-h)^2+k has vertex (h,k)=(-5,-3).

**FC106.** [Relations, Functions and Rational Functions] Q: Try this practice item: if f(x)=2x+2 for x>4 and f(x)=x^2 for x<=4, what is f(7)?
A: 16  |  Since 7>4, use first rule: 2(7)+2=16.

**FC107.** [Relations, Functions and Rational Functions] Q: What is the range of f(x) = 3(x - (3))^2 + 1?
A: y >= 1  |  Vertex y-value is 1 and parabola opens up, so y >= 1.

**FC108.** [Relations, Functions and Rational Functions] Q: For x^2 + 1x - 30 = 0, discriminant and roots are:
A: discriminant 121, two distinct real roots  |  Discriminant = (1)^2-4(-30)=121>0, so two distinct real roots.

**FC109.** [Relations, Functions and Rational Functions] Q: A student asks: for f(x) = 2(x - (-1))^2 - 3, the vertex is:
A: (-1,-3)  |  Vertex form a(x-h)^2+k has vertex (h,k)=(-1,-3).

**FC110.** [Relations, Functions and Rational Functions] Q: A shop charges 30 Birr delivery plus 120 Birr per kg of cooking oil. Cost of 7 kg delivered is:
A: 870 Birr  |  Cost = 30+120 x 7 = 870 Birr.

**FC111.** [Relations, Functions and Rational Functions] Q: A student asks: what is the domain of f(x) = 2/(x - (-6))?
A: all real x except -6  |  Denominator cannot be zero: x-(-6) is not 0, so x is not -6.

**FC112.** [Relations, Functions and Rational Functions] Q: Try this practice item: what is the domain of f(x) = 3/(x - (-5))?
A: all real x except -5  |  Denominator cannot be zero: x-(-5) is not 0, so x is not -5.

**FC113.** [Relations, Functions and Rational Functions] Q: A shop charges 10 Birr delivery plus 60 Birr per kg of cooking oil. Cost of 9 kg delivered is:
A: 550 Birr  |  Cost = 10+60 x 9 = 550 Birr.

**FC114.** [Relations, Functions and Rational Functions] Q: Try this practice item: for f(x) = 2(x - (2))^2 + 6, the vertex is:
A: (2,6)  |  Vertex form a(x-h)^2+k has vertex (h,k)=(2,6).

**FC115.** [Relations, Functions and Rational Functions] Q: Try this practice item: for f(x) = (3x - 3)/(x - (-2)), the vertical asymptote is:
A: x = -2  |  Denominator is zero at x=-2, giving vertical asymptote x=-2.

**FC116.** [Matrices and Determinants] Q: Matrix size m by n means?
A: m rows and n columns.

**FC117.** [Matrices and Determinants] Q: When can matrices be added?
A: When sizes are the same.

**FC118.** [Matrices and Determinants] Q: In social-science mathematics, determinant of [[a,b],[c,d]]?
A: ad-bc.

**FC119.** [Matrices and Determinants] Q: Singular matrix means?
A: Determinant zero, no inverse.

**FC120.** [Matrices and Determinants] Q: Transpose of matrix?
A: Rows become columns.

**FC121.** [Matrices and Determinants] Q: Identity matrix property?
A: AI=IA=A when sizes fit.

**FC122.** [Matrices and Determinants] Q: Inverse exists when?
A: Determinant is nonzero.

**FC123.** [Matrices and Determinants] Q: Trace of square matrix?
A: Sum of diagonal entries.

**FC124.** [Matrices and Determinants] Q: What is determinant of [[3, 1, 5], [0, 2, 1], [0, 0, 0]]?
A: 0  |  Upper triangular determinant is product of diagonal: 3x2x0=0.

**FC125.** [Matrices and Determinants] Q: The trace of [[8, 1], [4, 5]] is:
A: 13  |  Trace adds diagonal entries: 8+5=13.

**FC126.** [Matrices and Determinants] Q: If A=[[-3, -3], [5, 4]], entry (2,2) of inverse of A is:
A: -1  |  det A=3; adjugate entry there is -3, so inverse entry is -3/3=-1.

**FC127.** [Matrices and Determinants] Q: Using Cramer rule for 2x+y=2, x+3y=-4, determinant of coefficient matrix is:
A: 5  |  det = 2x3-1x1=5; then x=2, y=-2.

**FC128.** [Matrices and Determinants] Q: In a class test, what is determinant of [[3, 3, 5], [0, 0, 3], [0, 0, 1]]?
A: 0  |  Upper triangular determinant is product of diagonal: 3x0x1=0.

**FC129.** [Matrices and Determinants] Q: For revision practice, what is determinant of [[3, -3, 4], [0, 0, -3], [0, 0, -1]]?
A: 0  |  Upper triangular determinant is product of diagonal: 3x0x-1=0.

**FC130.** [Matrices and Determinants] Q: Solve 2x+2y=4 and 3x+2y=5. What is x?
A: 1  |  Solving the system (for example by elimination or Cramer rule) gives x=1, y=1, so x=1.

**FC131.** [Matrices and Determinants] Q: A is 2 by 3 and B is 3 by 5. Size of AB is:
A: 2 by 5  |  Inner sizes 3 match; outer sizes give 2 by 5.

**FC132.** [Matrices and Determinants] Q: A student asks: what is determinant of [[1, 1, 4], [0, -2, 1], [0, 0, 3]]?
A: -6  |  Upper triangular determinant is product of diagonal: 1x-2x3=-6.

**FC133.** [Matrices and Determinants] Q: In a class test, a is 4 by 5 and B is 5 by 3. Size of AB is:
A: 4 by 3  |  Inner sizes 5 match; outer sizes give 4 by 3.

**FC134.** [Matrices and Determinants] Q: In matrix work, if det A = 0, then A is:
A: singular, no inverse  |  Standard matrix rule: singular, no inverse.

**FC135.** [Matrices and Determinants] Q: If A=[[2, -3], [0, -2]], entry (2,1) of inverse of A is:
A: 0  |  det A=-4; adjugate entry there is 0, so inverse entry is 0/-4=0.

**FC136.** [Matrices and Determinants] Q: If A=[[5, -5], [-4, 7]], entry (1,2) of -3A is:
A: 15  |  Multiply entry by -3: -3 x -5 = 15.

**FC137.** [Matrices and Determinants] Q: In a class test, The trace of [[4, -5], [3, 3]] is:
A: 7  |  Trace adds diagonal entries: 4+3=7.

**FC138.** [Matrices and Determinants] Q: For what x is [[2, 8], [2, x]] singular?
A: 8  |  Singular means determinant 0: 2x-8x2=0, so x=8.

**FC139.** [Matrices and Determinants] Q: If A=[[-2, -2], [-3, -3]] and B=[[5, 6], [8, 5]], entry (2,2) of AB is:
A: -33  |  Row 2 of A dot column 2 of B: -3x6+-3x5=-33.

**FC140.** [Matrices and Determinants] Q: If A=[[6, 0], [6, 3]] and B=[[4, -4], [0, -4]], entry (1,1) of A+B is:
A: 10  |  Add matching entries: 6+(4)=10.

**FC141.** [Matrices and Determinants] Q: In a class test, if A=[[-2, 6], [-5, -1]] and B=[[4, 1], [8, -2]], entry (2,1) of A+B is:
A: 3  |  Add matching entries: -5+(8)=3.

**FC142.** [Matrices and Determinants] Q: If A = [[4, 0], [1, 7]], what is entry a21?
A: 1  |  Row 2, column 1 of A is 1.

**FC143.** [Matrices and Determinants] Q: For revision practice, if A=[[7, -4], [8, 6]] and B=[[3, 5], [-4, -1]], entry (1,1) of A+B is:
A: 10  |  Add matching entries: 7+(3)=10.

**FC144.** [Matrices and Determinants] Q: For revision practice, a is 4 by 4 and B is 4 by 3. Size of AB is:
A: 4 by 3  |  Inner sizes 4 match; outer sizes give 4 by 3.

**FC145.** [Matrices and Determinants] Q: A student asks: a is 4 by 2 and B is 2 by 2. Size of AB is:
A: 4 by 2  |  Inner sizes 2 match; outer sizes give 4 by 2.

**FC146.** [Matrices and Determinants] Q: Solve 1x+2y=-2 and 3x+0y=6. What is x?
A: 2  |  Solving the system (for example by elimination or Cramer rule) gives x=2, y=-2, so x=2.

**FC147.** [Matrices and Determinants] Q: If A=[[1, -5], [1, -1]] and B=[[1, 0], [1, -1]], entry (2,1) of AB is:
A: 0  |  Row 2 of A dot column 1 of B: 1x1+-1x1=0.

**FC148.** [Matrices and Determinants] Q: Try this practice item: a is 3 by 3 and B is 3 by 2. Size of AB is:
A: 3 by 2  |  Inner sizes 3 match; outer sizes give 3 by 2.

**FC149.** [Matrices and Determinants] Q: Solve 4x+2y=4 and 4x-1y=-8. What is x?
A: -1  |  Solving the system (for example by elimination or Cramer rule) gives x=-1, y=4, so x=-1.

**FC150.** [Matrices and Determinants] Q: Solve 2x+4y=26 and 1x-2y=-3. What is y?
A: 4  |  Solving the system (for example by elimination or Cramer rule) gives x=5, y=4, so y=4.

**FC151.** [Matrices and Determinants] Q: If A=[[4, 7], [-3, 5]] and B=[[-2, 7], [-5, 7]], entry (1,2) of AB is:
A: 77  |  Row 1 of A dot column 2 of B: 4x7+7x7=77.

**FC152.** [Matrices and Determinants] Q: A student asks: if A=[[3, 8], [0, -5]] and B=[[1, 6], [7, 4]], entry (1,1) of A+B is:
A: 4  |  Add matching entries: 3+(1)=4.

**FC153.** [Matrices and Determinants] Q: For revision practice, The trace of [[-5, -3], [2, -2]] is:
A: -7  |  Trace adds diagonal entries: -5+-2=-7.

**FC154.** [Matrices and Determinants] Q: Recall: matrix addition is possible only when matrices have:
A: the same size  |  Standard matrix rule: the same size.

**FC155.** [Matrices and Determinants] Q: If A=[[7, -5], [7, -3]] and B=[[-1, 0], [7, -4]], entry (1,2) of AB is:
A: 20  |  Row 1 of A dot column 2 of B: 7x0+-5x-4=20.

**FC156.** [Matrices and Determinants] Q: In matrix work, matrix addition is possible only when matrices have:
A: the same size  |  Standard matrix rule: the same size.

**FC157.** [Matrices and Determinants] Q: For what x is [[5, 20], [5, x]] singular?
A: 20  |  Singular means determinant 0: 5x-20x5=0, so x=20.

**FC158.** [Matrices and Determinants] Q: Try this practice item: if A=[[-3, 0], [5, 7]] and B=[[7, -3], [-1, 3]], entry (2,1) of A+B is:
A: 4  |  Add matching entries: 5+(-1)=4.

**FC159.** [Matrices and Determinants] Q: In an exam-style question, if A=[[-4, -5], [-4, -2]] and B=[[0, -3], [0, -4]], entry (1,2) of A+B is:
A: -8  |  Add matching entries: -5+(-3)=-8.

**FC160.** [Matrices and Determinants] Q: What is the determinant of [[0, 3], [1, 2]]?
A: -3  |  det = 0x2 - 3x1 = -3.

**FC161.** [Matrices and Determinants] Q: If A=[[8, 5], [-2, 7]], entry (2,1) of 4A is:
A: -8  |  Multiply entry by 4: 4 x -2 = -8.

**FC162.** [Matrices and Determinants] Q: If A = [[4, -2], [8, -2]], what is entry a11?
A: 4  |  Row 1, column 1 of A is 4.

**FC163.** [Matrices and Determinants] Q: If A=[[8, -1], [-4, 4]], entry (2,1) of inverse of A is:
A: 1/7  |  det A=28; adjugate entry there is 4, so inverse entry is 4/28=1/7.

**FC164.** [Matrices and Determinants] Q: A student asks: The trace of [[-1, 6], [-3, 3]] is:
A: 2  |  Trace adds diagonal entries: -1+3=2.

**FC165.** [Matrices and Determinants] Q: If A = [[8, 8], [2, 6]], what is entry a12?
A: 8  |  Row 1, column 2 of A is 8.

**FC166.** [Matrices and Determinants] Q: Try this practice item: The trace of [[-3, 6], [6, -2]] is:
A: -5  |  Trace adds diagonal entries: -3+-2=-5.

**FC167.** [Matrices and Determinants] Q: Try this practice item: what is determinant of [[3, 2, 5], [0, 1, 2], [0, 0, 0]]?
A: 0  |  Upper triangular determinant is product of diagonal: 3x1x0=0.

**FC168.** [Matrices and Determinants] Q: In an exam-style question, The trace of [[4, 2], [7, 8]] is:
A: 12  |  Trace adds diagonal entries: 4+8=12.

**FC169.** [Matrices and Determinants] Q: Using Cramer rule for 2x+y=5, x+3y=-5, determinant of coefficient matrix is:
A: 5  |  det = 2x3-1x1=5; then x=4, y=-3.

**FC170.** [Matrices and Determinants] Q: Work this out: The trace of [[3, -4], [-3, 5]] is:
A: 8  |  Trace adds diagonal entries: 3+5=8.

**FC171.** [Vectors and Transformations of the Plane] Q: Vector has what two features?
A: Magnitude and direction.

**FC172.** [Vectors and Transformations of the Plane] Q: Magnitude of (a,b)?
A: sqrt(a^2+b^2).

**FC173.** [Vectors and Transformations of the Plane] Q: Dot product (a,b).(c,d)?
A: ac+bd.

**FC174.** [Vectors and Transformations of the Plane] Q: Perpendicular vectors dot product?
A: Zero.

**FC175.** [Vectors and Transformations of the Plane] Q: Unit vector formula?
A: Vector divided by its magnitude.

**FC176.** [Vectors and Transformations of the Plane] Q: Translation effect?
A: Every point moves same vector.

**FC177.** [Vectors and Transformations of the Plane] Q: Reflection in x-axis: (x,y) to?
A: (x,-y).

**FC178.** [Vectors and Transformations of the Plane] Q: Rotation 180 degrees about origin: (x,y) to?
A: (-x,-y).

**FC179.** [Vectors and Transformations of the Plane] Q: Point (1,-7) is translated by vector (-1,0). Image is:
A: (0, -7)  |  Add translation: (1+-1, -7+0)=(0, -7).

**FC180.** [Vectors and Transformations of the Plane] Q: Vectors (2, 2) and (x, 2) are perpendicular. What is x?
A: -2  |  Dot must be 0: 2x+2x2=0, so x=-2.

**FC181.** [Vectors and Transformations of the Plane] Q: Magnitude of vector (6, -8) is:
A: 10  |  Magnitude = sqrt(6^2+8^2)=10.

**FC182.** [Vectors and Transformations of the Plane] Q: If u=(-6, 4), what is 2u?
A: (-12, 8)  |  Multiply each component by 2: (-12, 8).

**FC183.** [Vectors and Transformations of the Plane] Q: Cosine of angle between u=(2,0) and v=(4,3) is:
A: 4/5  |  cos = (u dot v)/(|u||v|) = 8/(2x5)=4/5.

**FC184.** [Vectors and Transformations of the Plane] Q: Reflection of point (-3,-4) in the y-axis is:
A: (3, -4)  |  Reflection in y-axis sends (-3,-4) to (3, -4).

**FC185.** [Vectors and Transformations of the Plane] Q: Midpoint of segment joining (8, 0) and (8, -2) is:
A: (8, -1)  |  Average coordinates: (8, -1).

**FC186.** [Vectors and Transformations of the Plane] Q: Point (-6,-7) rotated 90 degrees anticlockwise about origin becomes:
A: (7, -6)  |  Rotation rule for 90 degrees gives (7, -6).

**FC187.** [Vectors and Transformations of the Plane] Q: Vectors (5, 6) and (x, 24) are parallel. What is x?
A: 20  |  Second vector is 4 times first in y, so x=4x5=20.

**FC188.** [Vectors and Transformations of the Plane] Q: Vectors (2, 3) and (x, 12) are parallel. What is x?
A: 8  |  Second vector is 4 times first in y, so x=4x2=8.

**FC189.** [Vectors and Transformations of the Plane] Q: A unit vector in direction of (6, 8) is:
A: (3/5, 4/5)  |  Magnitude is 10; divide components by 10: (3/5, 4/5).

**FC190.** [Vectors and Transformations of the Plane] Q: In a class test, midpoint of segment joining (-7, 8) and (5, 0) is:
A: (-1, 4)  |  Average coordinates: (-1, 4).

**FC191.** [Vectors and Transformations of the Plane] Q: Point (2,-8) rotated 90 degrees anticlockwise about origin becomes:
A: (8, 2)  |  Rotation rule for 90 degrees gives (8, 2).

**FC192.** [Vectors and Transformations of the Plane] Q: If u=(-1, 3) and v=(-5, -5), what is u+v?
A: (-6, -2)  |  Add components: (-1+-5, 3+-5)=(-6, -2).

**FC193.** [Vectors and Transformations of the Plane] Q: Point (-4,-7) rotated 180 degrees anticlockwise about origin becomes:
A: (4, 7)  |  Rotation rule for 180 degrees gives (4, 7).

**FC194.** [Vectors and Transformations of the Plane] Q: Point (4,5) is translated by vector (-2,-6). Image is:
A: (2, -1)  |  Add translation: (4+-2, 5+-6)=(2, -1).

**FC195.** [Vectors and Transformations of the Plane] Q: Point (6,-4) is translated by vector (5,-1). Image is:
A: (11, -5)  |  Add translation: (6+5, -4+-1)=(11, -5).

**FC196.** [Vectors and Transformations of the Plane] Q: If u=(1, 8) and v=(7, -1), what is u dot v?
A: -1  |  Dot = 1x7+8x-1=-1.

**FC197.** [Vectors and Transformations of the Plane] Q: Cosine of angle between u=(5,0) and v=(3,4) is:
A: 3/5  |  cos = (u dot v)/(|u||v|) = 15/(5x5)=3/5.

**FC198.** [Vectors and Transformations of the Plane] Q: For revision practice, midpoint of segment joining (-8, -2) and (8, -6) is:
A: (0, -4)  |  Average coordinates: (0, -4).

**FC199.** [Vectors and Transformations of the Plane] Q: A unit vector in direction of (5, 12) is:
A: (5/13, 12/13)  |  Magnitude is 13; divide components by 13: (5/13, 12/13).

**FC200.** [Vectors and Transformations of the Plane] Q: In a class test, if u=(-2, -2), what is 4u?
A: (-8, -8)  |  Multiply each component by 4: (-8, -8).

**FC201.** [Vectors and Transformations of the Plane] Q: A traveller goes from A(7, -2) to B(1, -3) on a map grid. Displacement vector AB is:
A: (-6, -1)  |  AB = B-A = (-6, -1).

**FC202.** [Vectors and Transformations of the Plane] Q: A traveller goes from A(0, 7) to B(4, -2) on a map grid. Displacement vector AB is:
A: (4, -9)  |  AB = B-A = (4, -9).

**FC203.** [Vectors and Transformations of the Plane] Q: For revision practice, if u=(-1, -6), what is -2u?
A: (2, 12)  |  Multiply each component by -2: (2, 12).

**FC204.** [Vectors and Transformations of the Plane] Q: Cosine of angle between u=(2,0) and v=(3,4) is:
A: 3/5  |  cos = (u dot v)/(|u||v|) = 6/(2x5)=3/5.

**FC205.** [Vectors and Transformations of the Plane] Q: Point (8,-4) enlarged from origin with scale factor 3 becomes:
A: (24, -12)  |  Multiply coordinates by 3: (24, -12).

**FC206.** [Vectors and Transformations of the Plane] Q: Vectors (3, 5) and (x, 15) are parallel. What is x?
A: 9  |  Second vector is 3 times first in y, so x=3x3=9.

**FC207.** [Vectors and Transformations of the Plane] Q: A traveller goes from A(-7, -1) to B(3, 1) on a map grid. Displacement vector AB is:
A: (10, 2)  |  AB = B-A = (10, 2).

**FC208.** [Vectors and Transformations of the Plane] Q: Point (7,3) enlarged from origin with scale factor -2 becomes:
A: (-14, -6)  |  Multiply coordinates by -2: (-14, -6).

**FC209.** [Vectors and Transformations of the Plane] Q: Point (3,-1) is translated by vector (-2,4). Image is:
A: (1, 3)  |  Add translation: (3+-2, -1+4)=(1, 3).

**FC210.** [Vectors and Transformations of the Plane] Q: Point (-2,5) rotated 270 degrees anticlockwise about origin becomes:
A: (5, 2)  |  Rotation rule for 270 degrees gives (5, 2).

**FC211.** [Vectors and Transformations of the Plane] Q: Point (5,4) enlarged from origin with scale factor 2 becomes:
A: (10, 8)  |  Multiply coordinates by 2: (10, 8).

**FC212.** [Vectors and Transformations of the Plane] Q: A student asks: midpoint of segment joining (4, 4) and (2, 4) is:
A: (3, 4)  |  Average coordinates: (3, 4).

**FC213.** [Vectors and Transformations of the Plane] Q: Point (-4,3) enlarged from origin with scale factor 3 becomes:
A: (-12, 9)  |  Multiply coordinates by 3: (-12, 9).

**FC214.** [Vectors and Transformations of the Plane] Q: Try this practice item: midpoint of segment joining (7, 0) and (1, -2) is:
A: (4, -1)  |  Average coordinates: (4, -1).

**FC215.** [Vectors and Transformations of the Plane] Q: Reflection of point (7,8) in the line y=x is:
A: (8, 7)  |  Reflection in line y=x sends (7,8) to (8, 7).

**FC216.** [Vectors and Transformations of the Plane] Q: Cosine of angle between u=(6,0) and v=(6,8) is:
A: 3/5  |  cos = (u dot v)/(|u||v|) = 36/(6x10)=3/5.

**FC217.** [Vectors and Transformations of the Plane] Q: A student asks: if u=(6, 7), what is -3u?
A: (-18, -21)  |  Multiply each component by -3: (-18, -21).

**FC218.** [Vectors and Transformations of the Plane] Q: Try this practice item: if u=(6, 8), what is 3u?
A: (18, 24)  |  Multiply each component by 3: (18, 24).

**FC219.** [Vectors and Transformations of the Plane] Q: A traveller goes from A(-5, -5) to B(-3, -4) on a map grid. Displacement vector AB is:
A: (2, 1)  |  AB = B-A = (2, 1).

**FC220.** [Vectors and Transformations of the Plane] Q: If u=(-5, 7) and v=(3, -4), what is u+v?
A: (-2, 3)  |  Add components: (-5+3, 7+-4)=(-2, 3).

**FC221.** [Statistics] Q: Mean formula?
A: Sum of values divided by number of values.

**FC222.** [Statistics] Q: Median?
A: Middle value after ordering.

**FC223.** [Statistics] Q: Mode of a data set?
A: Most frequent value.

**FC224.** [Statistics] Q: Range of a data set?
A: Maximum minus minimum.

**FC225.** [Statistics] Q: Variance?
A: Mean of squared deviations from mean.

**FC226.** [Statistics] Q: Standard deviation?
A: Square root of variance.

**FC227.** [Statistics] Q: Interquartile range?
A: Q3 minus Q1.

**FC228.** [Statistics] Q: Coefficient of variation?
A: Standard deviation divided by mean, often as percent.

**FC229.** [Statistics] Q: Qualitative data example?
A: Favourite subject, eye colour.

**FC230.** [Statistics] Q: Random sample?
A: Every member has equal chance of selection.

**FC231.** [Statistics] Q: A distribution has mean 45, median 40, mode 35. It is most likely:
A: positively skewed  |  Compare mean, median, mode order: distribution is positively skewed.

**FC232.** [Statistics] Q: In statistics, which is a qualitative variable?
A: favourite subject  |  Correct choice: favourite subject.

**FC233.** [Statistics] Q: In statistics, which measure is most affected by an extreme outlier?
A: mean  |  Correct choice: mean.

**FC234.** [Statistics] Q: Population variance of data [6, 8, 10] is:
A: 2.6667  |  Mean=8; squared deviations sum to 8; divide by 3 gives 2.6667.

**FC235.** [Statistics] Q: Recall: which is a qualitative variable?
A: favourite subject  |  Correct choice: favourite subject.

**FC236.** [Statistics] Q: Using lower/upper half medians, interquartile range of [14, 30, 10, 18, 22, 26, 34, 6] is:
A: 16  |  Ordered [6, 10, 14, 18, 22, 26, 30, 34]; Q1=12, Q3=28, IQR=28-12=16.

**FC237.** [Statistics] Q: In a pie chart of 36 students, 34 choose History. Sector angle for History is:
A: 340 degrees  |  Angle = 34/36 x 360 = 340 degrees.

**FC238.** [Statistics] Q: Mode of data [18, 18, 2, 18, 25, 7, 22] is:
A: 18  |  18 occurs most often (3 times), so mode is 18.

**FC239.** [Statistics] Q: Five exam scores have mean 75. Four scores are [87, 78, 65, 62]. Fifth score is:
A: 83  |  Total needed=5x75=375; known sum=292; fifth=83.

**FC240.** [Statistics] Q: Data have mean 80 and standard deviation 4. Coefficient of variation is:
A: 5%  |  CV = sd/mean x100 = 4/80x100=5%.

**FC241.** [Statistics] Q: Five exam scores have mean 84. Four scores are [86, 74, 76, 89]. Fifth score is:
A: 95  |  Total needed=5x84=420; known sum=325; fifth=95.

**FC242.** [Statistics] Q: Median of data [9, 57, 15, 38, 17, 19] is:
A: 18  |  Ordered [9, 15, 17, 19, 38, 57]; median is average of 17 and 19 = 18.

**FC243.** [Statistics] Q: Values [9, 5, 6] have frequencies [5, 1, 2]. Mean is:
A: 31/4  |  Mean = sum fx / sum f = 62/8 = 31/4.

**FC244.** [Statistics] Q: Data have mean 80 and standard deviation 10. Coefficient of variation is:
A: 12%  |  CV = sd/mean x100 = 10/80x100=12%.

**FC245.** [Statistics] Q: Range of data [61, 67, 2, 34, 6, 80] is:
A: 78  |  Range = maximum-minimum = 80-2=78.

**FC246.** [Statistics] Q: For data handling, which measure is most affected by an extreme outlier?
A: mean  |  Correct choice: mean.

**FC247.** [Statistics] Q: Mean of quiz scores [11, 2, 15, 29, 13] is:
A: 14  |  Sum=70; divide by 5 gives 14.

**FC248.** [Statistics] Q: Mode of data [23, 11, 4, 17, 4, 4, 2] is:
A: 4  |  4 occurs most often (3 times), so mode is 4.

**FC249.** [Statistics] Q: Population standard deviation of data [5, 5, 13, 13] is:
A: 4  |  Mean=9, variance=16, so standard deviation=sqrt(16)=4.

**FC250.** [Statistics] Q: Mean of rainfall in mm [23, 22, 26, 4, 15, 30] is:
A: 20  |  Sum=120; divide by 6 gives 20.

**FC251.** [Statistics] Q: Range of data [47, 73, 28, 84, 29, 60] is:
A: 56  |  Range = maximum-minimum = 84-28=56.

**FC252.** [Statistics] Q: For data handling, a sample chosen so every member has equal chance is a:
A: random sample  |  Correct choice: random sample.

**FC253.** [Statistics] Q: In a pie chart of 20 students, 7 choose History. Sector angle for History is:
A: 126 degrees  |  Angle = 7/20 x 360 = 126 degrees.

**FC254.** [Statistics] Q: Mode of data [8, 23, 17, 17, 13, 17, 12] is:
A: 17  |  17 occurs most often (3 times), so mode is 17.

**FC255.** [Statistics] Q: Mean of bus waiting times in minutes [6, 3, 18, 29] is:
A: 14  |  Sum=56; divide by 4 gives 14.

**FC256.** [Statistics] Q: Class frequencies are [4, 5, 6, 5]. Cumulative frequency up to class 4 is:
A: 20  |  Add first 4 frequencies: 4+5+6+5=20.

**FC257.** [Statistics] Q: Data have mean 20 and standard deviation 4. Coefficient of variation is:
A: 20%  |  CV = sd/mean x100 = 4/20x100=20%.

**FC258.** [Statistics] Q: Values [6, 1, 2] have frequencies [2, 1, 2]. Mean is:
A: 17/5  |  Mean = sum fx / sum f = 17/5 = 17/5.

**FC259.** [Statistics] Q: In a class test, class frequencies are [10, 10, 12, 6]. Cumulative frequency up to class 3 is:
A: 32  |  Add first 3 frequencies: 10+10+12=32.

**FC260.** [Statistics] Q: In statistics, the class mark of class 20-30 is:
A: 25  |  Correct choice: 25.

**FC261.** [Statistics] Q: Median of data [8, 15, 24, 20, 14, 33, 43] is:
A: 20  |  Ordered data [8, 14, 15, 20, 24, 33, 43]; middle value is 20.

**FC262.** [Statistics] Q: For revision practice, class frequencies are [3, 2, 5, 7]. Cumulative frequency up to class 4 is:
A: 17  |  Add first 4 frequencies: 3+2+5+7=17.

**FC263.** [Statistics] Q: Values [7, 1, 3] have frequencies [2, 6, 4]. Mean is:
A: 8/3  |  Mean = sum fx / sum f = 32/12 = 8/3.

**FC264.** [Statistics] Q: Mean of quiz scores [25, 6, 25, 2, 2] is:
A: 12  |  Sum=60; divide by 5 gives 12.

**FC265.** [Statistics] Q: Range of data [41, 11, 8, 53, 66, 79] is:
A: 71  |  Range = maximum-minimum = 79-8=71.

**FC266.** [Statistics] Q: Data have mean 25 and standard deviation 4. Coefficient of variation is:
A: 16%  |  CV = sd/mean x100 = 4/25x100=16%.

**FC267.** [Statistics] Q: In a pie chart of 60 students, 40 choose History. Sector angle for History is:
A: 240 degrees  |  Angle = 40/60 x 360 = 240 degrees.

**FC268.** [Statistics] Q: Population variance of data [8, 10, 12] is:
A: 2.6667  |  Mean=10; squared deviations sum to 8; divide by 3 gives 2.6667.

**FC269.** [Statistics] Q: Mode of data [12, 13, 12, 12, 10, 17, 2] is:
A: 12  |  12 occurs most often (3 times), so mode is 12.

**FC270.** [Statistics] Q: Using lower/upper half medians, interquartile range of [10, 25, 7, 16, 28, 22, 19, 13] is:
A: 12  |  Ordered [7, 10, 13, 16, 19, 22, 25, 28]; Q1=11.5, Q3=23.5, IQR=23.5-11.5=12.

**FC271.** [Statistics] Q: A student asks: class frequencies are [2, 6, 2, 12]. Cumulative frequency up to class 2 is:
A: 8  |  Add first 2 frequencies: 2+6=8.

**FC272.** [Statistics] Q: Getachew scores 58 with weight 3 and 82 with weight 1. Weighted mean is:
A: 64  |  Weighted mean=(3x58+1x82)/(3+1)=64.

**FC273.** [Statistics] Q: Five exam scores have mean 85. Four scores are [84, 95, 77, 85]. Fifth score is:
A: 84  |  Total needed=5x85=425; known sum=341; fifth=84.

**FC274.** [Statistics] Q: Try this practice item: class frequencies are [3, 4, 9, 3]. Cumulative frequency up to class 2 is:
A: 7  |  Add first 2 frequencies: 3+4=7.

**FC275.** [Statistics] Q: Five exam scores have mean 79. Four scores are [80, 78, 80, 86]. Fifth score is:
A: 71  |  Total needed=5x79=395; known sum=324; fifth=71.

**FC276.** [Statistics] Q: In an exam-style question, class frequencies are [12, 9, 4, 4]. Cumulative frequency up to class 2 is:
A: 21  |  Add first 2 frequencies: 12+9=21.

**FC277.** [Statistics] Q: Population standard deviation of data [17, 13, 17, 13] is:
A: 2  |  Mean=15, variance=4, so standard deviation=sqrt(4)=2.

**FC278.** [Statistics] Q: Values [4, 1, 5] have frequencies [1, 5, 2]. Mean is:
A: 19/8  |  Mean = sum fx / sum f = 19/8 = 19/8.

**FC279.** [Statistics] Q: Median of data [42, 15, 5, 2, 20, 38, 9, 57, 22] is:
A: 20  |  Ordered data [2, 5, 9, 15, 20, 22, 38, 42, 57]; middle value is 20.

**FC280.** [Statistics] Q: Population variance of data [4, 6, 8] is:
A: 2.6667  |  Mean=6; squared deviations sum to 8; divide by 3 gives 2.6667.

**FC281.** [Probability] Q: Probability formula for equally likely outcomes?
A: Favourable outcomes divided by total outcomes.

**FC282.** [Probability] Q: Complement rule?
A: P(not A)=1-P(A).

**FC283.** [Probability] Q: Independent events both occur?
A: Multiply probabilities.

**FC284.** [Probability] Q: Mutually exclusive events or rule?
A: Add probabilities.

**FC285.** [Probability] Q: Permutation vs combination?
A: Permutation order matters; combination order does not.

**FC286.** [Probability] Q: n! meaning?
A: n x (n-1) x ... x 1.

**FC287.** [Probability] Q: Expected value?
A: Sum of value times its probability.

**FC288.** [Probability] Q: Probability range?
A: Between 0 and 1 inclusive.

**FC289.** [Probability] Q: A fair die is rolled once. Probability of rolling an odd number is:
A: 1/2  |  Count favourable faces out of 6: probability 1/2.

**FC290.** [Probability] Q: Mutually exclusive events A and B have P(A)=1/10, P(B)=5/10. P(A or B) is:
A: 3/5  |  Add because mutually exclusive: 1/10+5/10=3/5.

**FC291.** [Probability] Q: In a class, 11 girls and 17 boys; 9 girls play football. Given a randomly chosen student is a girl, probability she plays football is:
A: 9/11  |  Restrict to 11 girls: 9/11=9/11.

**FC292.** [Probability] Q: Probability values always lie between:
A: 0 and 1 inclusive  |  Definition: 0 and 1 inclusive.

**FC293.** [Probability] Q: If P(A)=1, event A is:
A: certain  |  Definition: certain.

**FC294.** [Probability] Q: A fair coin is tossed 5 times. Probability of all heads is:
A: 1/32  |  (1/2)^5=1/32.

**FC295.** [Probability] Q: How many ways can 2 different officers be chosen in order from 5 students?
A: 20  |  Permutation 5P2=20.

**FC296.** [Probability] Q: A fair coin is tossed 2 times. Probability of all heads is:
A: 1/4  |  (1/2)^2=1/4.

**FC297.** [Probability] Q: What is 4! ?
A: 24  |  4! = 4 x 3 x 2 x 1 = 24.

**FC298.** [Probability] Q: In a class, 20 girls and 9 boys; 3 girls play football. Given a randomly chosen student is a girl, probability she plays football is:
A: 3/20  |  Restrict to 20 girls: 3/20=3/20.

**FC299.** [Probability] Q: In a class, 8 girls and 9 boys; 4 girls play football. Given a randomly chosen student is a girl, probability she plays football is:
A: 1/2  |  Restrict to 8 girls: 4/8=1/2.

**FC300.** [Probability] Q: If probability of rain tomorrow is 1/5, probability of no rain is:
A: 4/5  |  Complement = 1-1/5=4/5.

**FC301.** [Probability] Q: A fair coin is tossed 2 times. Probability of at least one head is:
A: 3/4  |  1-P(no heads)=1-(1/2)^2=3/4.

**FC302.** [Probability] Q: What is 8! ?
A: 40320  |  8! = 8 x 7 x 6 x 5 x 4 x 3 x 2 x 1 = 40320.

**FC303.** [Probability] Q: How many committees of 3 can be formed from 11 students?
A: 165  |  Combination 11C3=165; order does not matter.

**FC304.** [Probability] Q: A game pays 500 Birr with probability 1/20, otherwise 0. Expected payout is:
A: 25 Birr  |  Expected value=500 x 1/20=25 Birr.

**FC305.** [Probability] Q: Order matters in:
A: permutations  |  Definition: permutations.

**FC306.** [Probability] Q: A bag has 6 red and 8 blue pens. Probability of choosing red is:
A: 3/7  |  Favourable/total = 6/(6+8)=3/7.

**FC307.** [Probability] Q: In a class test, how many ways can 2 different officers be chosen in order from 9 students?
A: 72  |  Permutation 9P2=72.

**FC308.** [Probability] Q: A bag has 8 red and 6 blue pens. Probability of choosing red is:
A: 4/7  |  Favourable/total = 8/(8+6)=4/7.

**FC309.** [Probability] Q: In a class test, mutually exclusive events A and B have P(A)=3/20, P(B)=3/20. P(A or B) is:
A: 3/10  |  Add because mutually exclusive: 3/20+3/20=3/10.

**FC310.** [Probability] Q: If probability of rain tomorrow is 3/10, probability of no rain is:
A: 7/10  |  Complement = 1-3/10=7/10.

**FC311.** [Probability] Q: For revision practice, mutually exclusive events A and B have P(A)=4/12, P(B)=3/12. P(A or B) is:
A: 7/12  |  Add because mutually exclusive: 4/12+3/12=7/12.

**FC312.** [Probability] Q: If probability of rain tomorrow is 2/5, probability of no rain is:
A: 3/5  |  Complement = 1-2/5=3/5.

**FC313.** [Probability] Q: A fair coin is tossed 3 times. Probability of all heads is:
A: 1/8  |  (1/2)^3=1/8.

**FC314.** [Probability] Q: A fair coin is tossed 4 times. Probability of at least one head is:
A: 15/16  |  1-P(no heads)=1-(1/2)^4=15/16.

**FC315.** [Probability] Q: How many committees of 4 can be formed from 9 students?
A: 126  |  Combination 9C4=126; order does not matter.

**FC316.** [Probability] Q: What is 6! ?
A: 720  |  6! = 6 x 5 x 4 x 3 x 2 x 1 = 720.

**FC317.** [Probability] Q: A fair die is rolled once. Probability of rolling a prime number is:
A: 1/2  |  Count favourable faces out of 6: probability 1/2.

**FC318.** [Probability] Q: How many committees of 2 can be formed from 7 students?
A: 21  |  Combination 7C2=21; order does not matter.

**FC319.** [Probability] Q: A student asks: mutually exclusive events A and B have P(A)=3/20, P(B)=4/20. P(A or B) is:
A: 7/20  |  Add because mutually exclusive: 3/20+4/20=7/20.

**FC320.** [Probability] Q: A bag has 3 red and 4 blue balls. Two balls drawn without replacement are both red with probability:
A: 1/7  |  P=3/7 x 2/6=1/7.

**FC321.** [Probability] Q: Try this practice item: mutually exclusive events A and B have P(A)=2/20, P(B)=5/20. P(A or B) is:
A: 7/20  |  Add because mutually exclusive: 2/20+5/20=7/20.

**FC322.** [Probability] Q: If probability of rain tomorrow is 2/8, probability of no rain is:
A: 3/4  |  Complement = 1-2/8=3/4.

**FC323.** [Probability] Q: One card is drawn from 52 cards. Probability it is a club card (suit clubs) is:
A: 1/4  |  13 cards of suit out of 52: 13/52=1/4.

**FC324.** [Probability] Q: For revision practice, how many ways can 2 different officers be chosen in order from 7 students?
A: 42  |  Permutation 7P2=42.

**FC325.** [Probability] Q: A fair coin is tossed 3 times. Probability of at least one head is:
A: 7/8  |  1-P(no heads)=1-(1/2)^3=7/8.

**FC326.** [Probability] Q: One card is drawn from 52 cards. Probability it is a spade card (suit spades) is:
A: 1/4  |  13 cards of suit out of 52: 13/52=1/4.

**FC327.** [Probability] Q: In an exam-style question, mutually exclusive events A and B have P(A)=4/20, P(B)=4/20. P(A or B) is:
A: 2/5  |  Add because mutually exclusive: 4/20+4/20=2/5.

**FC328.** [Probability] Q: A student asks: how many ways can 4 different officers be chosen in order from 9 students?
A: 3024  |  Permutation 9P4=3024.

**FC329.** [Probability] Q: Try this practice item: how many ways can 4 different officers be chosen in order from 6 students?
A: 360  |  Permutation 6P4=360.

**FC330.** [Probability] Q: A bag has 5 red and 3 blue balls. Two balls drawn without replacement are both red with probability:
A: 5/14  |  P=5/8 x 4/7=5/14.

**FC331.** [Probability] Q: A game pays 200 Birr with probability 1/20, otherwise 0. Expected payout is:
A: 10 Birr  |  Expected value=200 x 1/20=10 Birr.

**FC332.** [Probability] Q: How many committees of 3 can be formed from 7 students?
A: 35  |  Combination 7C3=35; order does not matter.

**FC333.** [Probability] Q: Work this out: mutually exclusive events A and B have P(A)=1/10, P(B)=3/10. P(A or B) is:
A: 2/5  |  Add because mutually exclusive: 1/10+3/10=2/5.

**FC334.** [Probability] Q: Two independent events have probabilities 1/4 and 1/3. Probability both happen is:
A: 1/12  |  Multiply: 1/4 x 1/3 = 1/12.

**FC335.** [Probability] Q: In an exam-style question, how many ways can 4 different officers be chosen in order from 7 students?
A: 840  |  Permutation 7P4=840.

**FC336.** [Sequences and Series] Q: Arithmetic nth term?
A: a1+(n-1)d.

**FC337.** [Sequences and Series] Q: Geometric nth term?
A: a1 r^(n-1).

**FC338.** [Sequences and Series] Q: Arithmetic sum?
A: n/2 (first+last).

**FC339.** [Sequences and Series] Q: Infinite geometric sum condition?
A: |r|<1; sum=a1/(1-r).

**FC340.** [Sequences and Series] Q: Sigma notation means?
A: Add terms over stated index values.

**FC341.** [Sequences and Series] Q: Common difference?
A: Constant added each step.

**FC342.** [Sequences and Series] Q: Common ratio?
A: Constant multiplied each step.

**FC343.** [Sequences and Series] Q: Geometric sequence starts 2, ratio -2. Term 6 is:
A: -64  |  a6=2 x -2^5=-64.

**FC344.** [Sequences and Series] Q: Sum of first 20 terms of arithmetic sequence with first term 4 and difference 6 is:
A: 1220  |  S20=20/2[2x4+19x6]=1220.

**FC345.** [Sequences and Series] Q: Infinite geometric series with first term 9 and ratio 1/2 has sum:
A: 18  |  |r|<1, so sum=9/(1-1/2)=18.

**FC346.** [Sequences and Series] Q: Infinite geometric series with ratio r=2/3 (first term nonzero):
A: converges  |  Convergence needs |r|<1; here |r|=2/3, so it converges.

**FC347.** [Sequences and Series] Q: In a class test, infinite geometric series with first term 8 and ratio 1/4 has sum:
A: 32/3  |  |r|<1, so sum=8/(1-1/4)=32/3.

**FC348.** [Sequences and Series] Q: What is sum of k^2 for k=1 to 12?
A: 650  |  n(n+1)(2n+1)/6 with n=12 gives 650.

**FC349.** [Sequences and Series] Q: Arithmetic sequence starts -3, common difference -4. Term 15 is:
A: -59  |  a15=-3+(15-1)(-4)=-59.

**FC350.** [Sequences and Series] Q: For revision practice, infinite geometric series with first term 9 and ratio 1/3 has sum:
A: 27/2  |  |r|<1, so sum=9/(1-1/3)=27/2.

**FC351.** [Sequences and Series] Q: What is sum of k for k=1 to 27?
A: 378  |  n(n+1)/2=27x28/2=378.

**FC352.** [Sequences and Series] Q: The geometric mean of 4 and 25 is:
A: 10  |  sqrt(ab) gives 10.

**FC353.** [Sequences and Series] Q: Arithmetic sequence starts 11, common difference -4. Term 17 is:
A: -53  |  a17=11+(17-1)(-4)=-53.

**FC354.** [Sequences and Series] Q: Sequence defined by a1=3, a(n)=4a(n-1)+5. Fourth term is:
A: 297  |  Terms: 3, 17, 73, 297.

**FC355.** [Sequences and Series] Q: Arithmetic sequence starts 0, common difference -2. Term 11 is:
A: -20  |  a11=0+(11-1)(-2)=-20.

**FC356.** [Sequences and Series] Q: What is sum of k for k=1 to 9?
A: 45  |  n(n+1)/2=9x10/2=45.

**FC357.** [Sequences and Series] Q: Bereket saves 1,000 Birr in month 1, increasing saving by 500 Birr monthly. Saving in month 15 is:
A: 8,000 Birr  |  Arithmetic: 1000+(15-1)500=8,000 Birr.

**FC358.** [Sequences and Series] Q: What is sum of k^2 for k=1 to 4?
A: 30  |  n(n+1)(2n+1)/6 with n=4 gives 30.

**FC359.** [Sequences and Series] Q: What is sum of k for k=1 to 20?
A: 210  |  n(n+1)/2=20x21/2=210.

**FC360.** [Sequences and Series] Q: A student asks: infinite geometric series with first term 27 and ratio 1/3 has sum:
A: 81/2  |  |r|<1, so sum=27/(1-1/3)=81/2.

**FC361.** [Sequences and Series] Q: In arithmetic sequence 12, 18, 24, ..., which term equals 144?
A: term 23  |  144=12+(n-1)6 gives n=23.

**FC362.** [Sequences and Series] Q: In arithmetic sequence 2, 8, 14, ..., which term equals 110?
A: term 19  |  110=2+(n-1)6 gives n=19.

**FC363.** [Sequences and Series] Q: Sum of first 7 terms of geometric sequence 2, 6, 18, ... is:
A: 2186  |  S7=2(3^7-1)/(3-1)=2186.

**FC364.** [Sequences and Series] Q: Infinite geometric series with ratio r=-1/3 (first term nonzero):
A: converges  |  Convergence needs |r|<1; here |r|=1/3, so it converges.

**FC365.** [Sequences and Series] Q: Sum of first 10 terms of arithmetic sequence with first term 4 and difference 2 is:
A: 130  |  S10=10/2[2x4+9x2]=130.

**FC366.** [Sequences and Series] Q: The geometric mean of 25 and 16 is:
A: 20  |  sqrt(ab) gives 20.

**FC367.** [Sequences and Series] Q: Almaz saves 500 Birr in month 1, increasing saving by 200 Birr monthly. Saving in month 12 is:
A: 2,700 Birr  |  Arithmetic: 500+(12-1)200=2,700 Birr.

**FC368.** [Sequences and Series] Q: Sum of first 6 terms of geometric sequence 3, 9, 27, ... is:
A: 1092  |  S6=3(3^6-1)/(3-1)=1092.

**FC369.** [Sequences and Series] Q: The arithmetic mean of 16 and 49 is:
A: 65/2  |  Average (a+b)/2 gives 65/2.

**FC370.** [Sequences and Series] Q: Sum of first 4 terms of geometric sequence 5, 10, 20, ... is:
A: 75  |  S4=5(2^4-1)/(2-1)=75.

**FC371.** [Sequences and Series] Q: Arithmetic sequence starts 11, common difference -2. Term 16 is:
A: -19  |  a16=11+(16-1)(-2)=-19.

**FC372.** [Sequences and Series] Q: Sum of first 12 terms of arithmetic sequence with first term 3 and difference 6 is:
A: 432  |  S12=12/2[2x3+11x6]=432.

**FC373.** [Sequences and Series] Q: What is sum of k^2 for k=1 to 11?
A: 506  |  n(n+1)(2n+1)/6 with n=11 gives 506.

**FC374.** [Sequences and Series] Q: Dawit saves 2,000 Birr in month 1, increasing saving by 500 Birr monthly. Saving in month 12 is:
A: 7,500 Birr  |  Arithmetic: 2000+(12-1)500=7,500 Birr.

**FC375.** [Sequences and Series] Q: Try this practice item: infinite geometric series with first term 16 and ratio 1/2 has sum:
A: 32  |  |r|<1, so sum=16/(1-1/2)=32.

**FC376.** [Sequences and Series] Q: The arithmetic mean of 4 and 25 is:
A: 29/2  |  Average (a+b)/2 gives 29/2.

**FC377.** [Sequences and Series] Q: What is sum of k^2 for k=1 to 9?
A: 285  |  n(n+1)(2n+1)/6 with n=9 gives 285.

**FC378.** [Sequences and Series] Q: In arithmetic sequence 12, 18, 24, ..., which term equals 108?
A: term 17  |  108=12+(n-1)6 gives n=17.

**FC379.** [Sequences and Series] Q: Infinite geometric series with ratio r=1 (first term nonzero):
A: diverges  |  Convergence needs |r|<1; here |r|=1, so it diverges.

**FC380.** [Sequences and Series] Q: Sequence defined by a1=6, a(n)=4a(n-1)+4. Fourth term is:
A: 468  |  Terms: 6, 28, 116, 468.

**FC381.** [Introduction to Calculus] Q: Limit idea?
A: Value function approaches near a point.

**FC382.** [Introduction to Calculus] Q: Derivative meaning?
A: Instantaneous rate of change, tangent slope.

**FC383.** [Introduction to Calculus] Q: Power rule derivative of x^n?
A: n x^(n-1).

**FC384.** [Introduction to Calculus] Q: Derivative of sin x?
A: cos x.

**FC385.** [Introduction to Calculus] Q: Derivative of ln x?
A: 1/x for x>0.

**FC386.** [Introduction to Calculus] Q: Integral of x^n (n not -1)?
A: x^(n+1)/(n+1)+C.

**FC387.** [Introduction to Calculus] Q: Definite integral can represent?
A: Signed area under curve.

**FC388.** [Introduction to Calculus] Q: Critical point where?
A: Derivative zero or undefined (inside domain).

**FC389.** [Introduction to Calculus] Q: Marginal cost?
A: Derivative of cost function.

**FC390.** [Introduction to Calculus] Q: If f(x)=1x^3 + 3x, second derivative f''(1) is:
A: 6  |  f'(x)=3x^2+3, f''(x)=6x, so f''(1)=6.

**FC391.** [Introduction to Calculus] Q: Function f(x)=x^2 - 4x + 4 has critical point at x =
A: 2  |  f'(x)=2x-4=0 gives x=2.

**FC392.** [Introduction to Calculus] Q: Average rate of change of f(x)=1x^2 from x=0 to x=4 is:
A: 4  |  (1x4^2-1x0^2)/(4-0)=4.

**FC393.** [Introduction to Calculus] Q: Cost of making x items is C(x)=4x^2+9x+538 Birr. Marginal cost at x=18 is:
A: 153 Birr  |  C'(x)=8x+9; at x=18, marginal cost=153 Birr per item.

**FC394.** [Introduction to Calculus] Q: In a class test, if f(x)=1x^3 - 6x, second derivative f''(1) is:
A: 6  |  f'(x)=3x^2-6, f''(x)=6x, so f''(1)=6.

**FC395.** [Introduction to Calculus] Q: Limit as x approaches -2 of (2x^2 + 6x + 5) is:
A: 1  |  Polynomial is continuous; substitute x=-2 to get 1.

**FC396.** [Introduction to Calculus] Q: Limit as x approaches 6 of (x^2 - 13x + 42)/(x - (6)) is:
A: 13  |  Numerator factors as (x-(6))(x-(7)); cancel and substitute x=6: 6+7=13.

**FC397.** [Introduction to Calculus] Q: Function f(x)=(x-(-1))^2 is increasing when:
A: x > -1  |  Parabola vertex at x=-1; to its right function increases.

**FC398.** [Introduction to Calculus] Q: In a class test, limit as x approaches 5 of (4x^2 + 0x - 4) is:
A: 96  |  Polynomial is continuous; substitute x=5 to get 96.

**FC399.** [Introduction to Calculus] Q: Function f(x)=(x-(-6))^2 is increasing when:
A: x > -6  |  Parabola vertex at x=-6; to its right function increases.

**FC400.** [Introduction to Calculus] Q: In a class test, average rate of change of f(x)=1x^2 from x=1 to x=4 is:
A: 5  |  (1x4^2-1x1^2)/(4-1)=5.

**FC401.** [Introduction to Calculus] Q: For revision practice, limit as x approaches 1 of (4x^2 - 3x - 1) is:
A: 0  |  Polynomial is continuous; substitute x=1 to get 0.

**FC402.** [Introduction to Calculus] Q: If f(x)=3x^3 + 4x^2 - 3, f'(5) is:
A: 265  |  f'(x)=9x^2 + 8x; substitute x=5 gives 265.

**FC403.** [Introduction to Calculus] Q: Limit as x approaches 5 of (x^2 - 11x + 30)/(x - (5)) is:
A: 11  |  Numerator factors as (x-(5))(x-(6)); cancel and substitute x=5: 5+6=11.

**FC404.** [Introduction to Calculus] Q: Area under y=1x from x=0 to x=2 (above x-axis) is:
A: 2  |  Integral 0 to 2 of 1x dx = 1x^2/2 evaluated = 2.

**FC405.** [Introduction to Calculus] Q: A student asks: limit as x approaches -1 of (2x^2 + 1x - 1) is:
A: 0  |  Polynomial is continuous; substitute x=-1 to get 0.

**FC406.** [Introduction to Calculus] Q: Function f(x)=(x^2-25)/(x-(5)) at x=5 is:
A: not defined there, removable discontinuity  |  Check definition and limit at the point: not defined there, removable discontinuity.

**FC407.** [Introduction to Calculus] Q: The derivative of sin x is:
A: cos x  |  Standard derivative: cos x.

**FC408.** [Introduction to Calculus] Q: Cost of making x items is C(x)=3x^2+34x+175 Birr. Marginal cost at x=9 is:
A: 88 Birr  |  C'(x)=6x+34; at x=9, marginal cost=88 Birr per item.

**FC409.** [Introduction to Calculus] Q: The derivative of a constant is:
A: 0  |  Standard derivative: 0.

**FC410.** [Introduction to Calculus] Q: Area under y=2x from x=0 to x=6 (above x-axis) is:
A: 36  |  Integral 0 to 6 of 2x dx = 2x^2/2 evaluated = 36.

**FC411.** [Introduction to Calculus] Q: Function f(x)=(x^2-36)/(x-(-6)) at x=-6 is:
A: not defined there, removable discontinuity  |  Check definition and limit at the point: not defined there, removable discontinuity.

**FC412.** [Introduction to Calculus] Q: For revision practice, if f(x)=3x^3 - 2x, second derivative f''(1) is:
A: 18  |  f'(x)=9x^2-2, f''(x)=18x, so f''(1)=18.

**FC413.** [Introduction to Calculus] Q: The derivative of e^x is:
A: e^x  |  Standard derivative: e^x.

**FC414.** [Introduction to Calculus] Q: For revision practice, average rate of change of f(x)=3x^2 from x=0 to x=2 is:
A: 6  |  (3x2^2-3x0^2)/(2-0)=6.

**FC415.** [Introduction to Calculus] Q: Indefinite integral of 6x^3 dx is:
A: 3/2x^4 + C  |  Increase power by 1 and divide by 4: 3/2x^4 + C.

**FC416.** [Introduction to Calculus] Q: Integral from 0 to 5 of 1x^1 dx equals:
A: 25/2  |  Antiderivative 1x^2/2; evaluate 0 to 5: 25/2.

**FC417.** [Introduction to Calculus] Q: Function f(x)=x^2 + 0x - 8 has critical point at x =
A: 0  |  f'(x)=2x+0=0 gives x=0.

**FC418.** [Introduction to Calculus] Q: Try this practice item: limit as x approaches 4 of (4x^2 - 2x - 8) is:
A: 48  |  Polynomial is continuous; substitute x=4 to get 48.

**FC419.** [Introduction to Calculus] Q: Indefinite integral of 9x^3 dx is:
A: 9/4x^4 + C  |  Increase power by 1 and divide by 4: 9/4x^4 + C.

**FC420.** [Introduction to Calculus] Q: Function f(x)=x^2 - 10x + 22 has critical point at x =
A: 5  |  f'(x)=2x-10=0 gives x=5.

**FC421.** [Introduction to Calculus] Q: Integral from 0 to 3 of 3x^2 dx equals:
A: 27  |  Antiderivative 3x^3/3; evaluate 0 to 3: 27.

**FC422.** [Introduction to Calculus] Q: A student asks: if f(x)=1x^3 + 6x, second derivative f''(1) is:
A: 6  |  f'(x)=3x^2+6, f''(x)=6x, so f''(1)=6.

**FC423.** [Introduction to Calculus] Q: Function f(x)=(x^2-1)/(x-(-1)) at x=-1 is:
A: not defined there, removable discontinuity  |  Check definition and limit at the point: not defined there, removable discontinuity.

**FC424.** [Introduction to Calculus] Q: Indefinite integral of 3x^2 dx is:
A: 1x^3 + C  |  Increase power by 1 and divide by 3: 1x^3 + C.

**FC425.** [Introduction to Calculus] Q: A student asks: average rate of change of f(x)=2x^2 from x=2 to x=4 is:
A: 12  |  (2x4^2-2x2^2)/(4-2)=12.

**FC426.** [Introduction to Calculus] Q: Try this practice item: average rate of change of f(x)=1x^2 from x=1 to x=5 is:
A: 6  |  (1x5^2-1x1^2)/(5-1)=6.

**FC427.** [Introduction to Calculus] Q: If f(x)=5x^5, what is f'(1)?
A: 25  |  f'(x)=25x^4; at x=1, value is 25.

**FC428.** [Introduction to Calculus] Q: Cost of making x items is C(x)=2x^2+17x+213 Birr. Marginal cost at x=10 is:
A: 57 Birr  |  C'(x)=4x+17; at x=10, marginal cost=57 Birr per item.

**FC429.** [Introduction to Calculus] Q: Integral from 0 to 3 of 3x^1 dx equals:
A: 27/2  |  Antiderivative 3x^2/2; evaluate 0 to 3: 27/2.

**FC430.** [Introduction to Calculus] Q: If f(x)=4x^3 - 1x^2 - 1, f'(-1) is:
A: 14  |  f'(x)=12x^2 - 2x; substitute x=-1 gives 14.

**FC431.** [Introduction to Calculus] Q: Function f(x)=(x-(0))^2 is increasing when:
A: x > 0  |  Parabola vertex at x=0; to its right function increases.

**FC432.** [Introduction to Calculus] Q: Limit as x approaches 6 of (x^2 + 0x - 36)/(x - (6)) is:
A: 0  |  Numerator factors as (x-(6))(x-(-6)); cancel and substitute x=6: 6+-6=0.

**FC433.** [Introduction to Calculus] Q: Try this practice item: if f(x)=4x^3 - 1x, second derivative f''(1) is:
A: 24  |  f'(x)=12x^2-1, f''(x)=24x, so f''(1)=24.

**FC434.** [Introduction to Calculus] Q: Cost of making x items is C(x)=4x^2+29x+815 Birr. Marginal cost at x=19 is:
A: 181 Birr  |  C'(x)=8x+29; at x=19, marginal cost=181 Birr per item.

**FC435.** [Introduction to Calculus] Q: Function f(x)=(x-(4))^2 is increasing when:
A: x > 4  |  Parabola vertex at x=4; to its right function increases.

**FC436.** [Introduction to Linear Programming] Q: Linear programming goal?
A: Best value of linear objective under linear constraints.

**FC437.** [Introduction to Linear Programming] Q: Feasible region?
A: Points satisfying all constraints.

**FC438.** [Introduction to Linear Programming] Q: Corner point method?
A: Check objective at feasible region corners.

**FC439.** [Introduction to Linear Programming] Q: Objective function form?
A: Z=ax+by to maximise or minimise.

**FC440.** [Introduction to Linear Programming] Q: Nonnegativity constraints?
A: x>=0 and y>=0.

**FC441.** [Introduction to Linear Programming] Q: Slack?
A: Unused amount of a <= resource.

**FC442.** [Introduction to Linear Programming] Q: Minimise Z=3x+3y over corner points [(4, 4), (9, 2), (2, 11)]. Minimum Z is:
A: 24  |  Corner values are [24, 33, 39]; smallest is 24.

**FC443.** [Introduction to Linear Programming] Q: Maximise Z=4x+8y over corner points [(0, 6), (3, 3), (14, 0), (0, 0)]. Maximum Z is:
A: 56  |  Corner values are [48, 36, 56, 0]; largest is 56.

**FC444.** [Introduction to Linear Programming] Q: Objective function in two variables usually has form:
A: Z = ax + by  |  Linear programming rule: Z = ax + by.

**FC445.** [Introduction to Linear Programming] Q: At (2,7), constraint 3x+3y <= 31 has slack:
A: 4  |  Used=27; slack=31-27=4.

**FC446.** [Introduction to Linear Programming] Q: Point (7,4) tested in constraint 1x+3y <= 29 is:
A: feasible for this constraint  |  1x7+3x4=19, which is <= 29, so feasible for this constraint.

**FC447.** [Introduction to Linear Programming] Q: Which point satisfies y <= x + 6?
A: (0,5)  |  Test (0,5): 5 <= 0+6, true; others fail.

**FC448.** [Introduction to Linear Programming] Q: In a class test, minimise Z=4x+2y over corner points [(6, 10), (9, 4), (3, 10)]. Minimum Z is:
A: 32  |  Corner values are [44, 44, 32]; smallest is 32.

**FC449.** [Introduction to Linear Programming] Q: Point (10,5) tested in constraint 3x+3y <= 10 is:
A: not feasible for this constraint  |  3x10+3x5=45, which is > 10, so not feasible for this constraint.

**FC450.** [Introduction to Linear Programming] Q: Maximise Z=7x+2y over corner points [(0, 7), (4, 2), (9, 0), (0, 0)]. Maximum Z is:
A: 63  |  Corner values are [14, 32, 63, 0]; largest is 63.

**FC451.** [Introduction to Linear Programming] Q: Objective Z=8x+2y at corner point (6,0) equals:
A: 48  |  Z=8x6+2x0=48.

**FC452.** [Introduction to Linear Programming] Q: At (1,6), constraint 3x+3y <= 38 has slack:
A: 17  |  Used=21; slack=38-21=17.

**FC453.** [Introduction to Linear Programming] Q: A workshop uses 6 hours for each chair x and 5 hours for each table y, with at most 120 hours. Constraint is:
A: 6x + 5y <= 120  |  Total hours 6x+5y cannot exceed 120: 6x + 5y <= 120.

**FC454.** [Introduction to Linear Programming] Q: A workshop uses 5 hours for each chair x and 3 hours for each table y, with at most 120 hours. Constraint is:
A: 5x + 3y <= 120  |  Total hours 5x+3y cannot exceed 120: 5x + 3y <= 120.

**FC455.** [Introduction to Linear Programming] Q: Point (0,6) tested in constraint 4x+3y <= 10 is:
A: not feasible for this constraint  |  4x0+3x6=18, which is > 10, so not feasible for this constraint.

**FC456.** [Introduction to Linear Programming] Q: In linear programming, optimum of a bounded feasible region occurs at:
A: a corner point  |  Linear programming rule: a corner point.

**FC457.** [Introduction to Linear Programming] Q: Objective Z=7x+7y at corner point (12,9) equals:
A: 147  |  Z=7x12+7x9=147.

**FC458.** [Introduction to Linear Programming] Q: Objective Z=6x+8y at corner point (12,6) equals:
A: 120  |  Z=6x12+8x6=120.

**FC459.** [Introduction to Linear Programming] Q: For revision practice, minimise Z=5x+6y over corner points [(7, 8), (7, 3), (2, 8)]. Minimum Z is:
A: 53  |  Corner values are [83, 53, 58]; smallest is 53.

**FC460.** [Introduction to Linear Programming] Q: A student asks: minimise Z=3x+7y over corner points [(3, 4), (12, 1), (3, 8)]. Minimum Z is:
A: 37  |  Corner values are [37, 43, 65]; smallest is 37.

**FC461.** [Introduction to Linear Programming] Q: Try this practice item: minimise Z=2x+6y over corner points [(5, 9), (6, 3), (4, 8)]. Minimum Z is:
A: 30  |  Corner values are [64, 30, 56]; smallest is 30.

**FC462.** [Introduction to Linear Programming] Q: Corner point where x+y=17 and x-y=1 meet is:
A: (9,8)  |  Add equations: 2x=18, x=9; then y=8.

**FC463.** [Introduction to Linear Programming] Q: At (5,8), constraint 4x+2y <= 42 has slack:
A: 6  |  Used=36; slack=42-36=6.

**FC464.** [Introduction to Linear Programming] Q: A producer makes 13 units of A (profit 30 Birr each) and 6 units of B (profit 40 Birr each). Total profit is:
A: 630 Birr  |  Profit=30x13+40x6=630 Birr.

**FC465.** [Introduction to Linear Programming] Q: Maximise Z=3x+3y over corner points [(0, 7), (8, 3), (12, 0), (0, 0)]. Maximum Z is:
A: 36  |  Corner values are [21, 33, 36, 0]; largest is 36.

**FC466.** [Mathematical Applications in Business] Q: In social-science mathematics, simple interest formula?
A: I=Prt/100 when r is percent.

**FC467.** [Mathematical Applications in Business] Q: Compound amount formula?
A: A=P(1+r/100)^t for yearly compounding.

**FC468.** [Mathematical Applications in Business] Q: Profit formula?
A: Revenue minus cost.

**FC469.** [Mathematical Applications in Business] Q: Break even point?
A: Revenue equals cost, profit zero.

**FC470.** [Mathematical Applications in Business] Q: Discount price?
A: Marked price minus discount.

**FC471.** [Mathematical Applications in Business] Q: VAT total with 15%?
A: 115% of price before VAT.

**FC472.** [Mathematical Applications in Business] Q: Depreciation?
A: Loss of value over time.

**FC473.** [Mathematical Applications in Business] Q: Present value idea?
A: Future money discounted to today value.

**FC474.** [Mathematical Applications in Business] Q: Present value of 1,100 Birr due in 1 year(s) at 10% yearly discount is:
A: 999 Birr  |  PV=1100/(1.10)^1=999 Birr.

**FC475.** [Mathematical Applications in Business] Q: Tax at 10% on taxable income 30,000 Birr is:
A: 3,000 Birr  |  Tax=10% of 30,000=3,000 Birr.

**FC476.** [Mathematical Applications in Business] Q: Price before VAT is 200 Birr. With 15% VAT, total price is:
A: 230 Birr  |  Total=115% of 200=230 Birr.

**FC477.** [Mathematical Applications in Business] Q: Price before VAT is 1,000 Birr. With 15% VAT, total price is:
A: 1,150 Birr  |  Total=115% of 1000=1,150 Birr.

**FC478.** [Mathematical Applications in Business] Q: Machine costing 20,000 Birr depreciates straight line over 20 years, no scrap value. Value after 2 years is:
A: 18,000 Birr  |  Yearly depreciation=1,000; after 2 years value=20,000-2x1,000=18,000 Birr.

**FC479.** [Mathematical Applications in Business] Q: 1,000 Birr invested at 10% compound interest yearly for 2 years becomes:
A: 1,210 Birr  |  A=1000(1+10/100)^2=1,210 Birr.

**FC480.** [Mathematical Applications in Business] Q: Machine costing 50,000 Birr depreciates straight line over 20 years, no scrap value. Value after 3 years is:
A: 42,500 Birr  |  Yearly depreciation=2,500; after 3 years value=50,000-3x2,500=42,500 Birr.

**FC481.** [Mathematical Applications in Business] Q: Machine costing 100,000 Birr depreciates straight line over 20 years, no scrap value. Value after 2 years is:
A: 90,000 Birr  |  Yearly depreciation=5,000; after 2 years value=100,000-2x5,000=90,000 Birr.

**FC482.** [Mathematical Applications in Business] Q: Salesperson gets base 3,000 Birr plus 5% commission on sales of 20,000 Birr. Total pay is:
A: 4,000 Birr  |  Commission=1,000; total=3,000+that=4,000 Birr.

**FC483.** [Mathematical Applications in Business] Q: An item marked 500 Birr gets 15% discount. Sale price is:
A: 425 Birr  |  Pay 85% of 500: 425 Birr.

**FC484.** [Mathematical Applications in Business] Q: Simple interest on 10,000 Birr at 15% per year for 4 years is:
A: 6,000 Birr  |  I=Prt/100=10000x15x4/100=6,000 Birr.

**FC485.** [Mathematical Applications in Business] Q: Simple interest on 1,000 Birr at 15% per year for 2 years is:
A: 300 Birr  |  I=Prt/100=1000x15x2/100=300 Birr.

**FC486.** [Mathematical Applications in Business] Q: Simple interest on 1,000 Birr at 15% per year for 5 years is:
A: 750 Birr  |  I=Prt/100=1000x15x5/100=750 Birr.

**FC487.** [Mathematical Applications in Business] Q: Simple interest on 10,000 Birr at 10% per year for 2 years is:
A: 2,000 Birr  |  I=Prt/100=10000x10x2/100=2,000 Birr.

**FC488.** [Mathematical Applications in Business] Q: Exchange rate is 1 US dollar = 150 Birr. 100 dollars equals:
A: 15,000 Birr  |  100 x 150 = 15,000 Birr.

**FC489.** [Mathematical Applications in Business] Q: Tax at 25% on taxable income 10,000 Birr is:
A: 2,500 Birr  |  Tax=25% of 10,000=2,500 Birr.

**FC490.** [Mathematical Applications in Business] Q: Fixed cost 10,000 Birr, selling price 50 Birr, variable cost 25 Birr per unit. Break even quantity is:
A: 400 units  |  Contribution per unit=25; break even=10000/25=400 units.

**FC491.** [Mathematical Applications in Business] Q: A trader buys for 500 Birr and sells for 750 Birr. Profit percent on cost is:
A: 50%  |  Profit=250; 250/500x100=50%.

**FC492.** [Mathematical Applications in Business] Q: Saving 2,000 Birr at end of each month for 24 months, ignoring interest, total saved is:
A: 48,000 Birr  |  Total=2,000x24=48,000 Birr before interest.

**FC493.** [Mathematical Applications in Business] Q: An item marked 400 Birr gets 20% discount. Sale price is:
A: 320 Birr  |  Pay 80% of 400: 320 Birr.

**FC494.** [Mathematical Applications in Business] Q: Salesperson gets base 5,000 Birr plus 5% commission on sales of 50,000 Birr. Total pay is:
A: 7,500 Birr  |  Commission=2,500; total=5,000+that=7,500 Birr.

**FC495.** [Mathematical Applications in Business] Q: Exchange rate is 1 US dollar = 150 Birr. 200 dollars equals:
A: 30,000 Birr  |  200 x 150 = 30,000 Birr.

**FC496.** [Mathematical Applications in Business] Q: Present value of 11,000 Birr due in 1 year(s) at 10% yearly discount is:
A: 10,000 Birr  |  PV=11000/(1.10)^1=10,000 Birr.

**FC497.** [Mathematical Applications in Business] Q: 10,000 Birr invested at 10% compound interest yearly for 3 years becomes:
A: 13,310 Birr  |  A=10000(1+10/100)^3=13,310 Birr.

**FC498.** [Mathematical Applications in Business] Q: Tax at 15% on taxable income 20,000 Birr is:
A: 3,000 Birr  |  Tax=15% of 20,000=3,000 Birr.

**FC499.** [Mathematical Applications in Business] Q: Saving 500 Birr at end of each month for 6 months, ignoring interest, total saved is:
A: 3,000 Birr  |  Total=500x6=3,000 Birr before interest.

**FC500.** [Mathematical Applications in Business] Q: A trader buys for 400 Birr and sells for 520 Birr. Profit percent on cost is:
A: 30%  |  Profit=120; 120/400x100=30%.


---

## Multiple Choice Questions (750)

**Q001.** [Probability] In a class, 19 girls and 13 boys; 17 girls play football. Given a randomly chosen student is a girl, probability she plays football is:
A) 17/38
B) 2/19
C) 83/114
D) 17/19
**Answer: D**
*Explanation:* Restrict to 19 girls: 17/19=17/19.

**Q002.** [Foundations: Sets, Numbers, Algebra, Coordinate Geometry and Measurement] What is log base 5 of 3125?
A) 10
B) 5
C) 3
D) 6
**Answer: B**
*Explanation:* 5^5=3125, so the logarithm is 5.

**Q003.** [Sequences and Series] Sum of first 12 terms of arithmetic sequence with first term 3 and difference 5 is:
A) 386
B) 356
C) 366
D) -366
**Answer: C**
*Explanation:* S12=12/2[2x3+11x5]=366.

**Q004.** [Introduction to Linear Programming] Objective Z=6x+7y at corner point (5,0) equals:
A) 30
B) 60
C) 40
D) 35
**Answer: A**
*Explanation:* Z=6x5+7x0=30.

**Q005.** [Statistics] Median of data [9, 27, 52, 46, 53, 29, 15, 35, 14] is:
A) 31
B) 27
C) 29
D) 34
**Answer: C**
*Explanation:* Ordered data [9, 14, 15, 27, 29, 35, 46, 52, 53]; middle value is 29.

**Q006.** [Introduction to Calculus] Indefinite integral of 3x^3 dx is:
A) 9x^2 + C
B) 3/4x^3 + C
C) 3/4x^4 + C
D) 3x^4 + C
**Answer: C**
*Explanation:* Increase power by 1 and divide by 4: 3/4x^4 + C.

**Q007.** [Introduction to Calculus] If f(x)=4x^3 + 5x^2 - 9, f'(-2) is:
A) 33
B) 30
C) 23
D) 28
**Answer: D**
*Explanation:* f'(x)=12x^2 + 10x; substitute x=-2 gives 28.

**Q008.** [Probability] In a class test, in a class, 13 girls and 10 boys; 7 girls play football. Given a randomly chosen student is a girl, probability she plays football is:
A) 55/78
B) 7/13
C) 6/13
D) 7/26
**Answer: B**
*Explanation:* Restrict to 13 girls: 7/13=7/13.

**Q009.** [Sequences and Series] Sum of first 7 terms of geometric sequence 5, 15, 45, ... is:
A) 5460
B) 10930
C) 5465
D) 5485
**Answer: C**
*Explanation:* S7=5(3^7-1)/(3-1)=5465.

**Q010.** [Vectors and Transformations of the Plane] A traveller goes from A(-4, -2) to B(8, -7) on a map grid. Displacement vector AB is:
A) (-5, 12)
B) (4, -9)
C) (12, -5)
D) (-12, 5)
**Answer: C**
*Explanation:* AB = B-A = (12, -5).

**Q011.** [Foundations: Sets, Numbers, Algebra, Coordinate Geometry and Measurement] What is the distance between (-3,3) and (3,11)?
A) 12
B) 8
C) -10
D) 10
**Answer: D**
*Explanation:* Distance = sqrt(6^2+8^2)=sqrt(100)=10.

**Q012.** [Vectors and Transformations of the Plane] Vectors (2, 6) and (x, 18) are parallel. What is x?
A) 6
B) -6
C) 12
D) 7
**Answer: A**
*Explanation:* Second vector is 3 times first in y, so x=3x2=6.

**Q013.** [Introduction to Linear Programming] Corner point where x+y=7 and x-y=-1 meet is:
A) (4,3)
B) (3,5)
C) (3,4)
D) (4,4)
**Answer: C**
*Explanation:* Add equations: 2x=6, x=3; then y=4.

**Q014.** [Mathematical Applications in Business] Simple interest on 1,000 Birr at 15% per year for 3 years is:
A) 1,450 Birr
B) 550 Birr
C) 225 Birr
D) 450 Birr
**Answer: D**
*Explanation:* I=Prt/100=1000x15x3/100=450 Birr.

**Q015.** [Statistics] In a class test, median of data [46, 38, 23, 20, 48, 14, 35, 18, 36] is:
A) 30
B) 37
C) 33
D) 35
**Answer: D**
*Explanation:* Ordered data [14, 18, 20, 23, 35, 36, 38, 46, 48]; middle value is 35.

**Q016.** [Foundations: Sets, Numbers, Algebra, Coordinate Geometry and Measurement] The solutions of x^2 - 2x - 15 = 0 are:
A) x = -3 or x = 5
B) x = -3 or x = -5
C) x = 3 or x = 5
D) x = 3 or x = -5
**Answer: A**
*Explanation:* Factor as (x-(-3))(x-(5))=0, so x=-3 or x=5.

**Q017.** [Matrices and Determinants] If A=[[-2, 0], [0, -2]], entry (1,2) of transpose of A is:
A) 10
B) -1
C) 5
D) 0
**Answer: D**
*Explanation:* Transpose swaps rows and columns, so entry comes from A row 2, column 1: 0.

**Q018.** [Statistics] A distribution has mean 39, median 39, mode 39. It is most likely:
A) approximately symmetric
B) bimodal for sure
C) positively skewed
D) negatively skewed
**Answer: A**
*Explanation:* Compare mean, median, mode order: distribution is approximately symmetric.

**Q019.** [Matrices and Determinants] Using Cramer rule for 2x+y=-9, x+3y=-7, determinant of coefficient matrix is:
A) 5
B) 10
C) 3
D) -5
**Answer: A**
*Explanation:* det = 2x3-1x1=5; then x=-4, y=-1.

**Q020.** [Vectors and Transformations of the Plane] If u=(-1, -6) and v=(8, -1), what is u+v?
A) (-9, -5)
B) (8, -7)
C) (-7, 7)
D) (7, -7)
**Answer: D**
*Explanation:* Add components: (-1+8, -6+-1)=(7, -7).

**Q021.** [Introduction to Calculus] In a class test, if f(x)=2x^3 - 2x^2 - 4, f'(-1) is:
A) 20
B) 8
C) 5
D) 10
**Answer: D**
*Explanation:* f'(x)=6x^2 - 4x; substitute x=-1 gives 10.

**Q022.** [Sequences and Series] In a class test, sum of first 20 terms of arithmetic sequence with first term 6 and difference 6 is:
A) 1280
B) 1310
C) 1260
D) -1260
**Answer: C**
*Explanation:* S20=20/2[2x6+19x6]=1260.

**Q023.** [Relations, Functions and Rational Functions] The horizontal asymptote of f(x)=(8x+8)/(4x+4) is:
A) y = 12
B) y = 2
C) y = 1/2
D) x = 2
**Answer: B**
*Explanation:* Degrees are equal, so ratio of leading coefficients is 8/4=2.

**Q024.** [Statistics] Data have mean 20 and standard deviation 8. Coefficient of variation is:
A) 80%
B) 35%
C) 40%
D) -40%
**Answer: C**
*Explanation:* CV = sd/mean x100 = 8/20x100=40%.

**Q025.** [Matrices and Determinants] If A=[[8, 7], [8, 8]] and B=[[-5, 1], [2, -5]], entry (2,2) of AB is:
A) -64
B) -30
C) -37
D) -32
**Answer: D**
*Explanation:* Row 2 of A dot column 2 of B: 8x1+8x-5=-32.

**Q026.** [Introduction to Linear Programming] A producer makes 2 units of A (profit 120 Birr each) and 6 units of B (profit 90 Birr each). Total profit is:
A) 690 Birr
B) 240 Birr
C) 780 Birr
D) 900 Birr
**Answer: C**
*Explanation:* Profit=120x2+90x6=780 Birr.

**Q027.** [Introduction to Linear Programming] Constraints x>=0, y>=0 are called:
A) slack variables
B) objective functions
C) nonnegativity constraints
D) corner points
**Answer: C**
*Explanation:* Linear programming rule: nonnegativity constraints.

**Q028.** [Sequences and Series] Sequence defined by a1=5, a(n)=3a(n-1)+4. Fourth term is:
A) 192
B) 197
C) 187
D) 185
**Answer: C**
*Explanation:* Terms: 5, 19, 61, 187.

**Q029.** [Statistics] Values [5, 3, 7] have frequencies [4, 2, 1]. Mean is:
A) 33/7
B) -33/7
C) 59/14
D) 73/14
**Answer: A**
*Explanation:* Mean = sum fx / sum f = 33/7 = 33/7.

**Q030.** [Probability] What is 8! ?
A) 40330
B) 80640
C) 40320
D) 40420
**Answer: C**
*Explanation:* 8! = 8 x 7 x 6 x 5 x 4 x 3 x 2 x 1 = 40320.

**Q031.** [Relations, Functions and Rational Functions] If f(x)=2x-2 for x>2 and f(x)=x^2 for x<=2, what is f(6)?
A) 9
B) 20
C) 10
D) 8
**Answer: C**
*Explanation:* Since 6>2, use first rule: 2(6)-2=10.

**Q032.** [Matrices and Determinants] In a class test, using Cramer rule for 2x+y=13, x+3y=24, determinant of coefficient matrix is:
A) 10
B) 4
C) 7
D) 5
**Answer: D**
*Explanation:* det = 2x3-1x1=5; then x=3, y=7.

**Q033.** [Relations, Functions and Rational Functions] What is the range of f(x) = -1(x - (-5))^2 - 1?
A) y >= -1
B) y >= -5
C) all real y
D) y <= -1
**Answer: D**
*Explanation:* Vertex y-value is -1 and parabola opens down, so y <= -1.

**Q034.** [Introduction to Linear Programming] Maximise Z=8x+6y over corner points [(0, 6), (10, 3), (9, 0), (0, 0)]. Maximum Z is:
A) 196
B) 108
C) 98
D) -98
**Answer: C**
*Explanation:* Corner values are [36, 98, 72, 0]; largest is 98.

**Q035.** [Relations, Functions and Rational Functions] If f(x) = 4x^2 + 2x + 1, what is f(2)?
A) 42
B) -21
C) 16
D) 21
**Answer: D**
*Explanation:* Substitute x=2: 4(2)^2 + 2(2) + 1 = 21.

**Q036.** [Matrices and Determinants] The trace of [[-2, 0], [-2, 7]] is:
A) 7
B) 6
C) 4
D) 5
**Answer: D**
*Explanation:* Trace adds diagonal entries: -2+7=5.

**Q037.** [Statistics] For revision practice, median of data [51, 21, 59, 4, 47, 7, 36, 2, 20] is:
A) -21
B) 21
C) 42
D) 26
**Answer: B**
*Explanation:* Ordered data [2, 4, 7, 20, 21, 36, 47, 51, 59]; middle value is 21.

**Q038.** [Introduction to Calculus] If f(x)=2x^3 - 6x, second derivative f''(1) is:
A) 24
B) 11
C) 12
D) -12
**Answer: C**
*Explanation:* f'(x)=6x^2-6, f''(x)=12x, so f''(1)=12.

**Q039.** [Probability] For revision practice, in a class, 18 girls and 17 boys; 7 girls play football. Given a randomly chosen student is a girl, probability she plays football is:
A) 11/18
B) 5/9
C) 7/18
D) 7/36
**Answer: C**
*Explanation:* Restrict to 18 girls: 7/18=7/18.

**Q040.** [Sequences and Series] For revision practice, sum of first 20 terms of arithmetic sequence with first term 5 and difference 2 is:
A) 490
B) 460
C) 500
D) 480
**Answer: D**
*Explanation:* S20=20/2[2x5+19x2]=480.

**Q041.** [Mathematical Applications in Business] Present value of 1,210 Birr due in 2 year(s) at 10% yearly discount is:
A) 211 Birr
B) 1,000 Birr
C) 1,099 Birr
D) 1,210 Birr
**Answer: B**
*Explanation:* PV=1210/(1.10)^2=1,000 Birr.

**Q042.** [Statistics] A student asks: median of data [39, 51, 53, 20, 55, 58, 16] is:
A) -51
B) 56
C) 46
D) 51
**Answer: D**
*Explanation:* Ordered data [16, 20, 39, 51, 53, 55, 58]; middle value is 51.

**Q043.** [Statistics] Try this practice item: median of data [45, 51, 31, 14, 53, 19] is:
A) 38
B) 43
C) -38
D) 33
**Answer: A**
*Explanation:* Ordered [14, 19, 31, 45, 51, 53]; median is average of 31 and 45 = 38.

**Q044.** [Sequences and Series] What is sum of k for k=1 to 21?
A) 462
B) 231
C) 236
D) 221
**Answer: B**
*Explanation:* n(n+1)/2=21x22/2=231.

**Q045.** [Foundations: Sets, Numbers, Algebra, Coordinate Geometry and Measurement] Solve 2^(x+4) = 256.
A) -4
B) 6
C) 8
D) 4
**Answer: D**
*Explanation:* Equal bases give x+4=8, so x=4.

**Q046.** [Sequences and Series] What is sum of k for k=1 to 11?
A) 61
B) 86
C) 66
D) -66
**Answer: C**
*Explanation:* n(n+1)/2=11x12/2=66.

**Q047.** [Foundations: Sets, Numbers, Algebra, Coordinate Geometry and Measurement] In a class test, solve 5^(x+3) = 3125.
A) 4
B) 1
C) 2
D) -2
**Answer: C**
*Explanation:* Equal bases give x+3=5, so x=2.

**Q048.** [Statistics] In an exam-style question, median of data [27, 10, 36, 59, 51, 56, 6] is:
A) 36
B) 41
C) 46
D) -36
**Answer: A**
*Explanation:* Ordered data [6, 10, 27, 36, 51, 56, 59]; middle value is 36.

**Q049.** [Mathematical Applications in Business] Price changes from 1,000 Birr to 700 Birr. Percentage decrease is:
A) 60%
B) 30%
C) 25%
D) -30%
**Answer: B**
*Explanation:* Change=300; divide by original 1000 and x100 gives 30%.

**Q050.** [Mathematical Applications in Business] Fixed cost 5,000 Birr, selling price 50 Birr, variable cost 25 Birr per unit. Break even quantity is:
A) 400 units
B) 205 units
C) 200 units
D) 195 units
**Answer: C**
*Explanation:* Contribution per unit=25; break even=5000/25=200 units.

**Q051.** [Foundations: Sets, Numbers, Algebra, Coordinate Geometry and Measurement] In a class test, what is the distance between (2,3) and (20,27)?
A) -30
B) 29
C) 31
D) 30
**Answer: D**
*Explanation:* Distance = sqrt(18^2+24^2)=sqrt(900)=30.

**Q052.** [Introduction to Linear Programming] Minimise Z=5x+3y over corner points [(2, 8), (9, 2), (3, 6)]. Minimum Z is:
A) 33
B) 28
C) 43
D) 53
**Answer: A**
*Explanation:* Corner values are [34, 51, 33]; smallest is 33.

**Q053.** [Foundations: Sets, Numbers, Algebra, Coordinate Geometry and Measurement] Ibrahim and a friend share 50 Birr in the ratio 6:4. How much does the first person get?
A) 30 Birr
B) 35 Birr
C) 20 Birr
D) 44 Birr
**Answer: A**
*Explanation:* There are 10 parts, each 5 Birr, so first share is 6 x 5 = 30 Birr.

**Q054.** [Matrices and Determinants] In a class test, if A=[[4, -1], [8, 6]], entry (1,2) of transpose of A is:
A) -8
B) 8
C) 16
D) 7
**Answer: B**
*Explanation:* Transpose swaps rows and columns, so entry comes from A row 2, column 1: 8.

**Q055.** [Matrices and Determinants] In a class test, if A=[[8, 5], [7, -4]] and B=[[2, -1], [4, 0]], entry (1,1) of AB is:
A) 36
B) 41
C) 38
D) -36
**Answer: A**
*Explanation:* Row 1 of A dot column 1 of B: 8x2+5x4=36.

**Q056.** [Statistics] Mode of data [26, 24, 23, 5, 9, 9, 9] is:
A) 23
B) 9
C) 10
D) 5
**Answer: B**
*Explanation:* 9 occurs most often (3 times), so mode is 9.

**Q057.** [Introduction to Linear Programming] In a class test, objective Z=2x+5y at corner point (3,1) equals:
A) 6
B) -11
C) 31
D) 11
**Answer: D**
*Explanation:* Z=2x3+5x1=11.

**Q058.** [Statistics] Class frequencies are [11, 2, 6, 7]. Cumulative frequency up to class 4 is:
A) 26
B) 21
C) 28
D) -26
**Answer: A**
*Explanation:* Add first 4 frequencies: 11+2+6+7=26.

**Q059.** [Probability] A fair coin is tossed 5 times. Probability of all heads is:
A) 1/64
B) 19/96
C) 31/32
D) 1/32
**Answer: D**
*Explanation:* (1/2)^5=1/32.

**Q060.** [Probability] A student asks: in a class, 10 girls and 9 boys; 6 girls play football. Given a randomly chosen student is a girl, probability she plays football is:
A) 2/5
B) 23/30
C) 3/5
D) 3/10
**Answer: C**
*Explanation:* Restrict to 10 girls: 6/10=3/5.

**Q061.** [Vectors and Transformations of the Plane] Point (-1,7) is translated by vector (2,-3). Image is:
A) (4, 1)
B) (-4, 9)
C) (-3, 10)
D) (1, 4)
**Answer: D**
*Explanation:* Add translation: (-1+2, 7+-3)=(1, 4).

**Q062.** [Foundations: Sets, Numbers, Algebra, Coordinate Geometry and Measurement] What is (5^2)^2 as a power of 5?
A) 5^4
B) 6^4
C) 5^5
D) 5^3
**Answer: A**
*Explanation:* Multiply exponents: 2 x 2=4.

**Q063.** [Statistics] Work this out: median of data [28, 40, 49, 45, 7, 15] is:
A) 36
B) 32
C) 34
D) 39
**Answer: C**
*Explanation:* Ordered [7, 15, 28, 40, 45, 49]; median is average of 28 and 40 = 34.

**Q064.** [Sequences and Series] Geometric sequence starts 1, ratio -2. Term 7 is:
A) 54
B) 59
C) 74
D) 64
**Answer: D**
*Explanation:* a7=1 x -2^6=64.

**Q065.** [Statistics] In a class test, values [9, 8, 7] have frequencies [2, 4, 5]. Mean is:
A) 85/11
B) -85/11
C) 159/22
D) 181/22
**Answer: A**
*Explanation:* Mean = sum fx / sum f = 85/11 = 85/11.

**Q066.** [Introduction to Linear Programming] In a class test, corner point where x+y=17 and x-y=5 meet is:
A) (11,6)
B) (11,7)
C) (6,11)
D) (12,6)
**Answer: A**
*Explanation:* Add equations: 2x=22, x=11; then y=6.

**Q067.** [Vectors and Transformations of the Plane] In a class test, point (4,-3) is translated by vector (-3,-6). Image is:
A) (-9, 1)
B) (7, 3)
C) (1, -9)
D) (-2, -6)
**Answer: C**
*Explanation:* Add translation: (4+-3, -3+-6)=(1, -9).

**Q068.** [Introduction to Calculus] In a class test, if f(x)=1x^3 + 3x, second derivative f''(1) is:
A) 12
B) 7
C) 6
D) 5
**Answer: C**
*Explanation:* f'(x)=3x^2+3, f''(x)=6x, so f''(1)=6.

**Q069.** [Vectors and Transformations of the Plane] For revision practice, point (-2,0) is translated by vector (0,4). Image is:
A) (-2, -4)
B) (2, 0)
C) (4, -2)
D) (-2, 4)
**Answer: D**
*Explanation:* Add translation: (-2+0, 0+4)=(-2, 4).

**Q070.** [Probability] How many committees of 2 can be formed from 8 students?
A) 28
B) 18
C) 23
D) 33
**Answer: A**
*Explanation:* Combination 8C2=28; order does not matter.

**Q071.** [Statistics] In a class test, data have mean 40 and standard deviation 5. Coefficient of variation is:
A) 22%
B) 7%
C) 17%
D) 12%
**Answer: D**
*Explanation:* CV = sd/mean x100 = 5/40x100=12%.

**Q072.** [Introduction to Linear Programming] Which point satisfies y <= x + 2?
A) (0,4)
B) (0,1)
C) (0,7)
D) (-5,0)
**Answer: B**
*Explanation:* Test (0,1): 1 <= 0+2, true; others fail.

**Q073.** [Matrices and Determinants] Recall: if det A = 0, then A is:
A) singular, no inverse
B) identity matrix
C) zero matrix
D) nonsingular, inverse exists
**Answer: A**
*Explanation:* Standard matrix rule: singular, no inverse.

**Q074.** [Matrices and Determinants] For revision practice, if A=[[4, 8], [-1, -5]], entry (2,1) of transpose of A is:
A) 9
B) -8
C) 16
D) 8
**Answer: D**
*Explanation:* Transpose swaps rows and columns, so entry comes from A row 1, column 2: 8.

**Q075.** [Mathematical Applications in Business] Revenue R=80x, cost C=10x+500. Profit when x=42 units is:
A) 2,440 Birr
B) 3,360 Birr
C) 2,020 Birr
D) 2,940 Birr
**Answer: A**
*Explanation:* Profit=(80-10)x42-500=2,440 Birr.

**Q076.** [Statistics] For homework practice, median of data [2, 53, 21, 38, 57, 50] is:
A) 88
B) 44
C) 46
D) 42
**Answer: B**
*Explanation:* Ordered [2, 21, 38, 50, 53, 57]; median is average of 38 and 50 = 44.

**Q077.** [Vectors and Transformations of the Plane] In a class test, vectors (3, 6) and (x, 24) are parallel. What is x?
A) 14
B) 12
C) 10
D) 11
**Answer: B**
*Explanation:* Second vector is 4 times first in y, so x=4x3=12.

**Q078.** [Relations, Functions and Rational Functions] What is the range of f(x) = 3(x - (0))^2 + 9?
A) y >= 0
B) all real y
C) y >= 9
D) y <= 9
**Answer: C**
*Explanation:* Vertex y-value is 9 and parabola opens up, so y >= 9.

**Q079.** [Statistics] In a class test, a distribution has mean 31, median 26, mode 21. It is most likely:
A) negatively skewed
B) bimodal for sure
C) approximately symmetric
D) positively skewed
**Answer: D**
*Explanation:* Compare mean, median, mode order: distribution is positively skewed.

**Q080.** [Sequences and Series] The arithmetic mean of 9 and 9 is:
A) 19/2
B) 9
C) 17/2
D) -9
**Answer: B**
*Explanation:* Average (a+b)/2 gives 9.

**Q081.** [Introduction to Linear Programming] For revision practice, corner point where x+y=19 and x-y=5 meet is:
A) (12,8)
B) (13,7)
C) (7,12)
D) (12,7)
**Answer: D**
*Explanation:* Add equations: 2x=24, x=12; then y=7.

**Q082.** [Mathematical Applications in Business] Machine costing 100,000 Birr depreciates straight line over 10 years, no scrap value. Value after 4 years is:
A) 40,000 Birr
B) 70,000 Birr
C) 90,000 Birr
D) 60,000 Birr
**Answer: D**
*Explanation:* Yearly depreciation=10,000; after 4 years value=100,000-4x10,000=60,000 Birr.

**Q083.** [Sequences and Series] In arithmetic sequence 14, 20, 26, ..., which term equals 104?
A) term 21
B) term 15
C) term 16
D) term 17
**Answer: C**
*Explanation:* 104=14+(n-1)6 gives n=16.

**Q084.** [Introduction to Linear Programming] Point (4,1) tested in constraint 2x+4y <= 21 is:
A) always optimal
B) feasible for this constraint
C) a corner point for sure
D) not feasible for this constraint
**Answer: B**
*Explanation:* 2x4+4x1=12, which is <= 21, so feasible for this constraint.

**Q085.** [Relations, Functions and Rational Functions] In a class test, if f(x)=2x-4 for x>-2 and f(x)=x^2 for x<=-2, what is f(2)?
A) -1
B) 2
C) 0
D) 5
**Answer: C**
*Explanation:* Since 2>-2, use first rule: 2(2)-4=0.

**Q086.** [Foundations: Sets, Numbers, Algebra, Coordinate Geometry and Measurement] In a right triangle, opposite side is 9, adjacent side is 12 and hypotenuse is 15. What is tan of the angle?
A) 11/12
B) 3/8
C) 3/4
D) 1/4
**Answer: C**
*Explanation:* Use SOH CAH TOA: tan = 3/4 for these sides.

**Q087.** [Introduction to Linear Programming] At (8,1), constraint 2x+2y <= 31 has slack:
A) 13
B) -13
C) 15
D) 12
**Answer: A**
*Explanation:* Used=18; slack=31-18=13.

**Q088.** [Vectors and Transformations of the Plane] Point (-1,-7) rotated 270 degrees anticlockwise about origin becomes:
A) (1, 7)
B) (-7, 1)
C) (7, -1)
D) (-1, -7)
**Answer: B**
*Explanation:* Rotation rule for 270 degrees gives (-7, 1).

**Q089.** [Vectors and Transformations of the Plane] Reflection of point (4,1) in the x-axis is:
A) (1, 4)
B) (4, -1)
C) (-4, -1)
D) (4, 1)
**Answer: B**
*Explanation:* Reflection in x-axis sends (4,1) to (4, -1).

**Q090.** [Statistics] For revision practice, data have mean 25 and standard deviation 8. Coefficient of variation is:
A) -32%
B) 27%
C) 47%
D) 32%
**Answer: D**
*Explanation:* CV = sd/mean x100 = 8/25x100=32%.

**Q091.** [Relations, Functions and Rational Functions] What is the domain of f(x) = sqrt(x - (6))?
A) all real x
B) x >= 6
C) x <= 6
D) x > 6
**Answer: B**
*Explanation:* Inside a square root must be nonnegative: x-(6)>=0, so x>=6.

**Q092.** [Relations, Functions and Rational Functions] What is the domain of f(x) = 3/(x - (7))?
A) all real x except 7
B) x >= 7
C) all real x except -7
D) x > 7
**Answer: A**
*Explanation:* Denominator cannot be zero: x-(7) is not 0, so x is not 7.

**Q093.** [Introduction to Calculus] In a class test, indefinite integral of 9x^2 dx is:
A) 18x^1 + C
B) 3x^3 + C
C) 3x^2 + C
D) 9x^3 + C
**Answer: B**
*Explanation:* Increase power by 1 and divide by 3: 3x^3 + C.

**Q094.** [Probability] One card is drawn from 52 cards. Probability it is a spade card (suit spades) is:
A) 1/4
B) 1/8
C) 3/4
D) 5/12
**Answer: A**
*Explanation:* 13 cards of suit out of 52: 13/52=1/4.

**Q095.** [Statistics] In a class test, mode of data [27, 18, 15, 22, 19, 19, 19] is:
A) 20
B) 19
C) 18
D) 27
**Answer: B**
*Explanation:* 19 occurs most often (3 times), so mode is 19.

**Q096.** [Foundations: Sets, Numbers, Algebra, Coordinate Geometry and Measurement] For revision practice, solve 2^(x+4) = 64.
A) 1
B) -2
C) 2
D) 7
**Answer: C**
*Explanation:* Equal bases give x+4=6, so x=2.

**Q097.** [Matrices and Determinants] For what x is [[3, 12], [5, x]] singular?
A) 30
B) 25
C) 22
D) 20
**Answer: D**
*Explanation:* Singular means determinant 0: 3x-12x5=0, so x=20.

**Q098.** [Mathematical Applications in Business] In a class test, simple interest on 1,000 Birr at 10% per year for 4 years is:
A) 200 Birr
B) 1,400 Birr
C) 400 Birr
D) 500 Birr
**Answer: C**
*Explanation:* I=Prt/100=1000x10x4/100=400 Birr.

**Q099.** [Mathematical Applications in Business] In a class test, revenue R=80x, cost C=10x+500. Profit when x=47 units is:
A) 2,790 Birr
B) 2,320 Birr
C) 3,290 Birr
D) 3,760 Birr
**Answer: A**
*Explanation:* Profit=(80-10)x47-500=2,790 Birr.

**Q100.** [Vectors and Transformations of the Plane] Midpoint of segment joining (-8, -8) and (8, -6) is:
A) (0, -14)
B) (0, -7)
C) (-7, 0)
D) (1, -7)
**Answer: B**
*Explanation:* Average coordinates: (0, -7).

**Q101.** [Introduction to Calculus] Limit as x approaches infinity of (7x+7)/(8x-4) is:
A) 7/16
B) 17/24
C) 1/8
D) 7/8
**Answer: D**
*Explanation:* Divide by x; leading coefficient ratio is 7/8=7/8.

**Q102.** [Mathematical Applications in Business] 2,000 Birr invested at 10% compound interest yearly for 3 years becomes:
A) 2,662 Birr
B) 2,600 Birr
C) 2,862 Birr
D) 2,462 Birr
**Answer: A**
*Explanation:* A=2000(1+10/100)^3=2,662 Birr.

**Q103.** [Relations, Functions and Rational Functions] For x^2 + 5x + 4 = 0, discriminant and roots are:
A) discriminant 9, two distinct real roots
B) discriminant 41, two distinct real roots
C) discriminant 9, one repeated root
D) discriminant -9, two distinct real roots
**Answer: A**
*Explanation:* Discriminant = (5)^2-4(4)=9>0, so two distinct real roots.

**Q104.** [Vectors and Transformations of the Plane] Cosine of angle between u=(6,0) and v=(4,3) is:
A) 4/5
B) 29/30
C) 2/5
D) 1/5
**Answer: A**
*Explanation:* cos = (u dot v)/(|u||v|) = 24/(6x5)=4/5.

**Q105.** [Relations, Functions and Rational Functions] If f(x) = 4x - 5, what is f inverse of x?
A) x/4 - 5
B) (x + 5)/4
C) 4x + 5
D) (x - 5)/4
**Answer: B**
*Explanation:* Set y=4x-5, swap and solve: inverse is (x + 5)/4.

**Q106.** [Foundations: Sets, Numbers, Algebra, Coordinate Geometry and Measurement] In a right triangle, opposite side is 9, adjacent side is 12 and hypotenuse is 15. What is sin of the angle?
A) 2/5
B) 3/10
C) 3/5
D) 23/30
**Answer: C**
*Explanation:* Use SOH CAH TOA: sin = 3/5 for these sides.

**Q107.** [Relations, Functions and Rational Functions] A town population of 5,000 grows by 20% each year. Population after 2 years is:
A) 7,000
B) 12,200
C) 12,000
D) 7,200
**Answer: D**
*Explanation:* Multiply by 1.2 each year: 5,000 x 1.2^2 = 7,200.

**Q108.** [Foundations: Sets, Numbers, Algebra, Coordinate Geometry and Measurement] In a class test, what is log base 5 of 625?
A) 9
B) 4
C) 2
D) 5
**Answer: B**
*Explanation:* 5^4=625, so the logarithm is 4.

**Q109.** [Introduction to Calculus] Average rate of change of f(x)=3x^2 from x=3 to x=6 is:
A) 29
B) 37
C) 27
D) -27
**Answer: C**
*Explanation:* (3x6^2-3x3^2)/(6-3)=27.

**Q110.** [Vectors and Transformations of the Plane] If u=(-2, -4) and v=(-4, 3), what is u dot v?
A) -9
B) -6
C) -4
D) 4
**Answer: C**
*Explanation:* Dot = -2x-4+-4x3=-4.

**Q111.** [Sequences and Series] Infinite geometric series with first term 6 and ratio 1/4 has sum:
A) 15/2
B) 17/2
C) -8
D) 8
**Answer: D**
*Explanation:* |r|<1, so sum=6/(1-1/4)=8.

**Q112.** [Relations, Functions and Rational Functions] What is the range of f(x) = -2(x - (3))^2 - 6?
A) y >= -6
B) y <= -6
C) all real y
D) y >= 3
**Answer: B**
*Explanation:* Vertex y-value is -6 and parabola opens down, so y <= -6.

**Q113.** [Introduction to Calculus] Polynomial x^2+3x at x=-3 is:
A) not defined there, removable discontinuity
B) continuous there
C) infinite jump only
D) undefined everywhere
**Answer: B**
*Explanation:* Check definition and limit at the point: continuous there.

**Q114.** [Introduction to Linear Programming] In a class test, point (4,5) tested in constraint 2x+2y <= 27 is:
A) feasible for this constraint
B) always optimal
C) not feasible for this constraint
D) a corner point for sure
**Answer: A**
*Explanation:* 2x4+2x5=18, which is <= 27, so feasible for this constraint.

**Q115.** [Statistics] In a class test, class frequencies are [3, 9, 4, 6]. Cumulative frequency up to class 2 is:
A) 12
B) 24
C) 10
D) 17
**Answer: A**
*Explanation:* Add first 2 frequencies: 3+9=12.

**Q116.** [Introduction to Calculus] Limit as x approaches 6 of (x^2 - 11x + 30)/(x - (6)) is:
A) 9
B) 10
C) 11
D) 12
**Answer: C**
*Explanation:* Numerator factors as (x-(6))(x-(5)); cancel and substitute x=6: 6+5=11.

**Q117.** [Probability] A bag has 8 red and 2 blue balls. Two balls drawn without replacement are both red with probability:
A) 17/45
B) 14/45
C) 28/45
D) 71/90
**Answer: C**
*Explanation:* P=8/10 x 7/9=28/45.

**Q118.** [Mathematical Applications in Business] For revision practice, revenue R=50x, cost C=25x+1000. Profit when x=40 units is:
A) 2,000 Birr
B) 1,000 Birr
C) -1,000 Birr
D) 0 Birr
**Answer: D**
*Explanation:* Profit=(50-25)x40-1000=0 Birr.

**Q119.** [Sequences and Series] In a class test, in arithmetic sequence 8, 14, 20, ..., which term equals 56?
A) term 10
B) term 9
C) term 14
D) term 8
**Answer: B**
*Explanation:* 56=8+(n-1)6 gives n=9.

**Q120.** [Sequences and Series] Arithmetic sequence starts 2, common difference 3. Term 12 is:
A) -35
B) 35
C) 33
D) 70
**Answer: B**
*Explanation:* a12=2+(12-1)(3)=35.

**Q121.** [Statistics] Population standard deviation of data [9, 15, 9, 15] is:
A) 2
B) -3
C) 3
D) 5
**Answer: C**
*Explanation:* Mean=12, variance=9, so standard deviation=sqrt(9)=3.

**Q122.** [Matrices and Determinants] In matrix work, matrix addition is possible only when matrices have:
A) same entries
B) same determinant
C) square shape only
D) the same size
**Answer: D**
*Explanation:* Standard matrix rule: the same size.

**Q123.** [Foundations: Sets, Numbers, Algebra, Coordinate Geometry and Measurement] In a class test, The solutions of x^2 - 11x + 28 = 0 are:
A) x = -7 or x = 4
B) x = 7 or x = -4
C) x = -7 or x = -4
D) x = 7 or x = 4
**Answer: D**
*Explanation:* Factor as (x-(7))(x-(4))=0, so x=7 or x=4.

**Q124.** [Relations, Functions and Rational Functions] In a class test, what is the domain of f(x) = 4/(x - (5))?
A) x > 5
B) all real x except -5
C) all real x except 5
D) x >= 5
**Answer: C**
*Explanation:* Denominator cannot be zero: x-(5) is not 0, so x is not 5.

**Q125.** [Mathematical Applications in Business] A student asks: revenue R=80x, cost C=10x+2000. Profit when x=46 units is:
A) 760 Birr
B) 3,220 Birr
C) 3,680 Birr
D) 1,220 Birr
**Answer: D**
*Explanation:* Profit=(80-10)x46-2000=1,220 Birr.

**Q126.** [Sequences and Series] The arithmetic mean of 16 and 36 is:
A) 26
B) 51/2
C) 53/2
D) -26
**Answer: A**
*Explanation:* Average (a+b)/2 gives 26.

**Q127.** [Probability] In a class test, how many committees of 4 can be formed from 7 students?
A) 55
B) 35
C) 70
D) 30
**Answer: B**
*Explanation:* Combination 7C4=35; order does not matter.

**Q128.** [Vectors and Transformations of the Plane] In a class test, if u=(7, -1) and v=(8, 7), what is u+v?
A) (6, 15)
B) (15, 6)
C) (16, 6)
D) (-1, -8)
**Answer: B**
*Explanation:* Add components: (7+8, -1+7)=(15, 6).

**Q129.** [Statistics] For revision practice, class frequencies are [5, 10, 7, 2]. Cumulative frequency up to class 2 is:
A) 15
B) 30
C) 13
D) 20
**Answer: A**
*Explanation:* Add first 2 frequencies: 5+10=15.

**Q130.** [Introduction to Linear Programming] In a class test, a producer makes 10 units of A (profit 30 Birr each) and 13 units of B (profit 40 Birr each). Total profit is:
A) 300 Birr
B) 850 Birr
C) 780 Birr
D) 820 Birr
**Answer: D**
*Explanation:* Profit=30x10+40x13=820 Birr.

**Q131.** [Probability] If P(A)=1, event A is:
A) mutually exclusive
B) unlikely
C) certain
D) impossible
**Answer: C**
*Explanation:* Definition: certain.

**Q132.** [Introduction to Linear Programming] For revision practice, point (6,1) tested in constraint 1x+1y <= 23 is:
A) feasible for this constraint
B) a corner point for sure
C) not feasible for this constraint
D) always optimal
**Answer: A**
*Explanation:* 1x6+1x1=7, which is <= 23, so feasible for this constraint.

**Q133.** [Statistics] In a class test, population standard deviation of data [6, 6, 10, 10] is:
A) 4
B) -2
C) 3
D) 2
**Answer: D**
*Explanation:* Mean=8, variance=4, so standard deviation=sqrt(4)=2.

**Q134.** [Sequences and Series] A student asks: sum of first 15 terms of arithmetic sequence with first term 2 and difference 4 is:
A) 440
B) 900
C) 450
D) -450
**Answer: C**
*Explanation:* S15=15/2[2x2+14x4]=450.

**Q135.** [Foundations: Sets, Numbers, Algebra, Coordinate Geometry and Measurement] Write 25% as a fraction in lowest terms.
A) 1/4
B) 5/2
C) 4
D) 3/10
**Answer: A**
*Explanation:* 25% = 25/100 = 1/4 after cancelling.

**Q136.** [Statistics] A student asks: class frequencies are [8, 5, 10, 4]. Cumulative frequency up to class 4 is:
A) -27
B) 32
C) 37
D) 27
**Answer: D**
*Explanation:* Add first 4 frequencies: 8+5+10+4=27.

**Q137.** [Foundations: Sets, Numbers, Algebra, Coordinate Geometry and Measurement] What is (4^3)^3 as a power of 4?
A) 4^8
B) 5^9
C) 4^10
D) 4^9
**Answer: D**
*Explanation:* Multiply exponents: 3 x 3=9.

**Q138.** [Relations, Functions and Rational Functions] For f(x) = (5x - 6)/(x - (3)), the vertical asymptote is:
A) y = 5
B) x = 3
C) y = 3
D) x = -3
**Answer: B**
*Explanation:* Denominator is zero at x=3, giving vertical asymptote x=3.

**Q139.** [Probability] Order matters in:
A) combinations
B) median
C) mean
D) permutations
**Answer: D**
*Explanation:* Definition: permutations.

**Q140.** [Introduction to Linear Programming] Which point satisfies y <= x + 5?
A) (0,4)
B) (0,10)
C) (0,7)
D) (-8,0)
**Answer: A**
*Explanation:* Test (0,4): 4 <= 0+5, true; others fail.

**Q141.** [Probability] A fair die is rolled once. Probability of rolling a number greater than 3 is:
A) 2/3
B) 1/4
C) 1/3
D) 1/2
**Answer: D**
*Explanation:* Count favourable faces out of 6: probability 1/2.

**Q142.** [Matrices and Determinants] A student asks: if A=[[8, 5], [7, 3]], entry (2,1) of transpose of A is:
A) 4
B) 5
C) 10
D) 7
**Answer: B**
*Explanation:* Transpose swaps rows and columns, so entry comes from A row 1, column 2: 5.

**Q143.** [Matrices and Determinants] Try this practice item: if A=[[2, 5], [-3, 5]], entry (2,2) of transpose of A is:
A) 3
B) 10
C) 5
D) 7
**Answer: C**
*Explanation:* Transpose swaps rows and columns, so entry comes from A row 2, column 2: 5.

**Q144.** [Vectors and Transformations of the Plane] In a class test, a traveller goes from A(-8, -5) to B(0, 7) on a map grid. Displacement vector AB is:
A) (8, 12)
B) (-8, -12)
C) (12, 8)
D) (-8, 2)
**Answer: A**
*Explanation:* AB = B-A = (8, 12).

**Q145.** [Introduction to Calculus] The derivative of cos x is:
A) 1/x
B) -sin x
C) e^x
D) cos x
**Answer: B**
*Explanation:* Standard derivative: -sin x.

**Q146.** [Matrices and Determinants] For revision practice, if A=[[1, 2], [7, 7]] and B=[[-1, -4], [7, -3]], entry (2,1) of AB is:
A) 52
B) 47
C) 42
D) 84
**Answer: C**
*Explanation:* Row 2 of A dot column 1 of B: 7x-1+7x7=42.

**Q147.** [Statistics] For revision practice, values [1, 8, 5] have frequencies [4, 1, 3]. Mean is:
A) 31/8
B) 23/8
C) 27/8
D) -27/8
**Answer: C**
*Explanation:* Mean = sum fx / sum f = 27/8 = 27/8.

**Q148.** [Statistics] Hirut scores 77 with weight 3 and 83 with weight 1. Weighted mean is:
A) 78
B) -157/2
C) 79
D) 157/2
**Answer: D**
*Explanation:* Weighted mean=(3x77+1x83)/(3+1)=157/2.

**Q149.** [Mathematical Applications in Business] An item marked 400 Birr gets 25% discount. Sale price is:
A) 340 Birr
B) 100 Birr
C) 430 Birr
D) 300 Birr
**Answer: D**
*Explanation:* Pay 75% of 400: 300 Birr.

**Q150.** [Vectors and Transformations of the Plane] In a class test, midpoint of segment joining (-6, -4) and (-6, 4) is:
A) (-5, 0)
B) (0, -6)
C) (-12, 0)
D) (-6, 0)
**Answer: D**
*Explanation:* Average coordinates: (-6, 0).

**Q151.** [Introduction to Linear Programming] A student asks: corner point where x+y=10 and x-y=-4 meet is:
A) (3,7)
B) (7,3)
C) (4,7)
D) (3,8)
**Answer: A**
*Explanation:* Add equations: 2x=6, x=3; then y=7.

**Q152.** [Mathematical Applications in Business] For revision practice, simple interest on 5,000 Birr at 8% per year for 4 years is:
A) 2,100 Birr
B) 6,600 Birr
C) 1,600 Birr
D) 800 Birr
**Answer: C**
*Explanation:* I=Prt/100=5000x8x4/100=1,600 Birr.

**Q153.** [Statistics] A teacher asks: median of data [44, 56, 23, 35, 2, 16, 54] is:
A) 70
B) 37
C) 45
D) 35
**Answer: D**
*Explanation:* Ordered data [2, 16, 23, 35, 44, 54, 56]; middle value is 35.

**Q154.** [Sequences and Series] In a class test, sequence defined by a1=4, a(n)=2a(n-1)+4. Fourth term is:
A) 65
B) 62
C) 58
D) 60
**Answer: D**
*Explanation:* Terms: 4, 12, 28, 60.

**Q155.** [Sequences and Series] Try this practice item: sum of first 10 terms of arithmetic sequence with first term 12 and difference 5 is:
A) 345
B) 395
C) 365
D) 325
**Answer: A**
*Explanation:* S10=10/2[2x12+9x5]=345.

**Q156.** [Matrices and Determinants] For revision practice, using Cramer rule for 2x+y=-1, x+3y=-8, determinant of coefficient matrix is:
A) 6
B) 5
C) 10
D) -5
**Answer: B**
*Explanation:* det = 2x3-1x1=5; then x=1, y=-3.

**Q157.** [Introduction to Calculus] For revision practice, indefinite integral of 12x^1 dx is:
A) 12x^2 + C
B) 6x^1 + C
C) 6x^2 + C
D) 12x^0 + C
**Answer: C**
*Explanation:* Increase power by 1 and divide by 2: 6x^2 + C.

**Q158.** [Statistics] Try this practice item: class frequencies are [3, 6, 4, 3]. Cumulative frequency up to class 2 is:
A) 11
B) 9
C) 19
D) 7
**Answer: B**
*Explanation:* Add first 2 frequencies: 3+6=9.

**Q159.** [Foundations: Sets, Numbers, Algebra, Coordinate Geometry and Measurement] In a right triangle, opposite side is 6, adjacent side is 8 and hypotenuse is 10. What is sin of the angle?
A) 3/10
B) 2/5
C) 23/30
D) 3/5
**Answer: D**
*Explanation:* Use SOH CAH TOA: sin = 3/5 for these sides.

**Q160.** [Introduction to Calculus] Limit as x approaches -2 of (1x^2 + 4x - 4) is:
A) -3
B) -8
C) -13
D) -16
**Answer: B**
*Explanation:* Polynomial is continuous; substitute x=-2 to get -8.

**Q161.** [Vectors and Transformations of the Plane] For revision practice, a traveller goes from A(-3, -2) to B(5, -7) on a map grid. Displacement vector AB is:
A) (-8, 5)
B) (-5, 8)
C) (8, -5)
D) (2, -9)
**Answer: C**
*Explanation:* AB = B-A = (8, -5).

**Q162.** [Introduction to Linear Programming] Objective function in two variables usually has form:
A) Z = sin x
B) Z = 1/x
C) Z = ax + by
D) Z = x^2+y^2 only
**Answer: C**
*Explanation:* Linear programming rule: Z = ax + by.

**Q163.** [Relations, Functions and Rational Functions] For f(x) = -1(x - (-2))^2 + 1, the vertex is:
A) (-2,-1)
B) (2,1)
C) (-2,1)
D) (1,-2)
**Answer: C**
*Explanation:* Vertex form a(x-h)^2+k has vertex (h,k)=(-2,1).

**Q164.** [Mathematical Applications in Business] Price before VAT is 400 Birr. With 15% VAT, total price is:
A) 60 Birr
B) 500 Birr
C) 340 Birr
D) 460 Birr
**Answer: D**
*Explanation:* Total=115% of 400=460 Birr.

**Q165.** [Introduction to Calculus] For revision practice, if f(x)=4x^3 + 3x^2 + 7, f'(-1) is:
A) -6
B) 6
C) 8
D) 1
**Answer: B**
*Explanation:* f'(x)=12x^2 + 6x; substitute x=-1 gives 6.

**Q166.** [Probability] Mutually exclusive events A and B have P(A)=1/10, P(B)=2/10. P(A or B) is:
A) 3/10
B) 7/15
C) 7/10
D) 3/20
**Answer: A**
*Explanation:* Add because mutually exclusive: 1/10+2/10=3/10.

**Q167.** [Matrices and Determinants] In a class test, for what x is [[3, 12], [3, x]] singular?
A) 12
B) 22
C) 24
D) 7
**Answer: A**
*Explanation:* Singular means determinant 0: 3x-12x3=0, so x=12.

**Q168.** [Introduction to Calculus] Integral from 0 to 2 of 3x^2 dx equals:
A) -8
B) 17/2
C) 15/2
D) 8
**Answer: D**
*Explanation:* Antiderivative 3x^3/3; evaluate 0 to 2: 8.

**Q169.** [Matrices and Determinants] If A=[[-2, -3], [-5, 0]] and B=[[5, 5], [-3, 4]], entry (2,1) of A+B is:
A) -8
B) -7
C) -16
D) -6
**Answer: A**
*Explanation:* Add matching entries: -5+(-3)=-8.

**Q170.** [Statistics] Using lower/upper half medians, interquartile range of [32, 29, 20, 14, 26, 17, 23, 35] is:
A) 12.0
B) 30.5
C) 18.5
D) 15.0
**Answer: A**
*Explanation:* Ordered [14, 17, 20, 23, 26, 29, 32, 35]; Q1=18.5, Q3=30.5, IQR=30.5-18.5=12.

**Q171.** [Relations, Functions and Rational Functions] In a class test, if f(x) = 5x + 0, what is f inverse of x?
A) (x - 0)/5
B) (x + 0)/5
C) x/5 + 0
D) 5x - 0
**Answer: A**
*Explanation:* Set y=5x+0, swap and solve: inverse is (x - 0)/5.

**Q172.** [Probability] What is 7! ?
A) 10080
B) 5040
C) 4990
D) 5030
**Answer: B**
*Explanation:* 7! = 7 x 6 x 5 x 4 x 3 x 2 x 1 = 5040.

**Q173.** [Statistics] Dereje scores 62 with weight 1 and 74 with weight 2. Weighted mean is:
A) -70
B) 70
C) 141/2
D) 139/2
**Answer: B**
*Explanation:* Weighted mean=(1x62+2x74)/(1+2)=70.

**Q174.** [Matrices and Determinants] What is the determinant of [[7, 1], [3, -2]]?
A) -12
B) -15
C) -22
D) -17
**Answer: D**
*Explanation:* det = 7x-2 - 1x3 = -17.

**Q175.** [Relations, Functions and Rational Functions] The zero of f(x) = 4x - 24 is:
A) 4
B) 11
C) 7
D) 6
**Answer: D**
*Explanation:* Set 4x-24=0, so x=6.

**Q176.** [Introduction to Calculus] Function f(x)=(x-(-3))^2 is increasing when:
A) x > 3
B) x > -3
C) all real x
D) x < -3
**Answer: B**
*Explanation:* Parabola vertex at x=-3; to its right function increases.

**Q177.** [Introduction to Calculus] In a class test, limit as x approaches infinity of (4x+2)/(9x-2) is:
A) 4/9
B) 5/9
C) 2/9
D) 11/18
**Answer: A**
*Explanation:* Divide by x; leading coefficient ratio is 4/9=4/9.

**Q178.** [Probability] How many ways can 4 different officers be chosen in order from 5 students?
A) 110
B) 120
C) 140
D) 240
**Answer: B**
*Explanation:* Permutation 5P4=120.

**Q179.** [Matrices and Determinants] If A=[[-3, 3], [1, 0]], entry (2,1) of -3A is:
A) -1
B) -3
C) -7
D) 3
**Answer: B**
*Explanation:* Multiply entry by -3: -3 x 1 = -3.

**Q180.** [Probability] A bag has 9 red and 2 blue pens. Probability of choosing red is:
A) 9/11
B) 9/22
C) 2/11
D) 65/66
**Answer: A**
*Explanation:* Favourable/total = 9/(9+2)=9/11.

**Q181.** [Probability] Try this practice item: in a class, 13 girls and 11 boys; 5 girls play football. Given a randomly chosen student is a girl, probability she plays football is:
A) 8/13
B) 5/26
C) 5/13
D) 43/78
**Answer: C**
*Explanation:* Restrict to 13 girls: 5/13=5/13.

**Q182.** [Introduction to Linear Programming] At (7,6), constraint 1x+4y <= 33 has slack:
A) 4
B) 7
C) 0
D) 2
**Answer: D**
*Explanation:* Used=31; slack=33-31=2.

**Q183.** [Introduction to Linear Programming] In a class test, maximise Z=2x+3y over corner points [(0, 9), (9, 6), (9, 0), (0, 0)]. Maximum Z is:
A) 46
B) 36
C) 41
D) -36
**Answer: B**
*Explanation:* Corner values are [27, 36, 18, 0]; largest is 36.

**Q184.** [Introduction to Calculus] Area under y=3x from x=0 to x=5 (above x-axis) is:
A) 75/2
B) -75/2
C) 38
D) 37
**Answer: A**
*Explanation:* Integral 0 to 5 of 3x dx = 3x^2/2 evaluated = 75/2.

**Q185.** [Matrices and Determinants] In an exam-style question, if A=[[-1, -5], [-3, 2]], entry (1,2) of transpose of A is:
A) 3
B) -3
C) -4
D) -1
**Answer: B**
*Explanation:* Transpose swaps rows and columns, so entry comes from A row 2, column 1: -3.

**Q186.** [Relations, Functions and Rational Functions] For revision practice, if f(x)=3x+4 for x>3 and f(x)=x^2 for x<=3, what is f(4)?
A) 17
B) 16
C) 18
D) 32
**Answer: B**
*Explanation:* Since 4>3, use first rule: 3(4)+4=16.

**Q187.** [Matrices and Determinants] In a class test, if A=[[5, 0], [3, -4]] and B=[[8, 2], [-3, 7]], entry (2,2) of A+B is:
A) 5
B) 1
C) 2
D) 3
**Answer: D**
*Explanation:* Add matching entries: -4+(7)=3.

**Q188.** [Relations, Functions and Rational Functions] If f(x) = 2x + 6, what is f(3)?
A) 12
B) 14
C) -12
D) 10
**Answer: A**
*Explanation:* f(3)=2(3)+6=12.

**Q189.** [Foundations: Sets, Numbers, Algebra, Coordinate Geometry and Measurement] Write 30% as a fraction in lowest terms.
A) 7/20
B) 10/3
C) 3
D) 3/10
**Answer: D**
*Explanation:* 30% = 30/100 = 3/10 after cancelling.

**Q190.** [Matrices and Determinants] For revision practice, for what x is [[4, 20], [3, x]] singular?
A) 15
B) 20
C) 13
D) 30
**Answer: A**
*Explanation:* Singular means determinant 0: 4x-20x3=0, so x=15.

**Q191.** [Probability] In a class test, mutually exclusive events A and B have P(A)=4/12, P(B)=5/12. P(A or B) is:
A) 1/4
B) 3/4
C) 3/8
D) 11/12
**Answer: B**
*Explanation:* Add because mutually exclusive: 4/12+5/12=3/4.

**Q192.** [Foundations: Sets, Numbers, Algebra, Coordinate Geometry and Measurement] Solve 2x + 2 > -6.
A) x > -2
B) x < -4
C) x >= -4
D) x > -4
**Answer: D**
*Explanation:* Subtract 2: 2x > -8. Divide by positive 2: x > -4.

**Q193.** [Probability] In a class test, how many ways can 3 different officers be chosen in order from 6 students?
A) 140
B) 125
C) 120
D) 240
**Answer: C**
*Explanation:* Permutation 6P3=120.

**Q194.** [Introduction to Calculus] A student asks: indefinite integral of 4x^1 dx is:
A) 2x^2 + C
B) 2x^1 + C
C) 4x^2 + C
D) 4x^0 + C
**Answer: A**
*Explanation:* Increase power by 1 and divide by 2: 2x^2 + C.

**Q195.** [Relations, Functions and Rational Functions] In a class test, The horizontal asymptote of f(x)=(2x-5)/(4x+4) is:
A) y = 1/2
B) y = 2
C) x = 1/2
D) y = 6
**Answer: A**
*Explanation:* Degrees are equal, so ratio of leading coefficients is 2/4=1/2.

**Q196.** [Sequences and Series] For revision practice, sequence defined by a1=6, a(n)=3a(n-1)+3. Fourth term is:
A) 211
B) -201
C) 402
D) 201
**Answer: D**
*Explanation:* Terms: 6, 21, 66, 201.

**Q197.** [Introduction to Calculus] Integral from 0 to 4 of 2x^2 dx equals:
A) -128/3
B) 259/6
C) 128/3
D) 253/6
**Answer: C**
*Explanation:* Antiderivative 2x^3/3; evaluate 0 to 4: 128/3.

**Q198.** [Matrices and Determinants] A student asks: using Cramer rule for 2x+y=17, x+3y=21, determinant of coefficient matrix is:
A) -5
B) 4
C) 7
D) 5
**Answer: D**
*Explanation:* det = 2x3-1x1=5; then x=6, y=5.

**Q199.** [Probability] For revision practice, how many ways can 4 different officers be chosen in order from 8 students?
A) 1685
B) 1700
C) 1680
D) -1680
**Answer: C**
*Explanation:* Permutation 8P4=1680.

**Q200.** [Probability] In a class test, a bag has 8 red and 6 blue balls. Two balls drawn without replacement are both red with probability:
A) 37/78
B) 2/13
C) 9/13
D) 4/13
**Answer: D**
*Explanation:* P=8/14 x 7/13=4/13.

**Q201.** [Introduction to Calculus] Function f(x)=x^2 + 6x + 15 has critical point at x =
A) -3
B) 2
C) -6
D) 3
**Answer: A**
*Explanation:* f'(x)=2x+6=0 gives x=-3.

**Q202.** [Vectors and Transformations of the Plane] Reflection of point (-2,-5) in the line y=x is:
A) (5, 2)
B) (-2, -5)
C) (-5, -2)
D) (2, 5)
**Answer: C**
*Explanation:* Reflection in line y=x sends (-2,-5) to (-5, -2).

**Q203.** [Matrices and Determinants] What is determinant of [[4, 4, 1], [0, 2, 4], [0, 0, 6]]?
A) 43
B) -48
C) 48
D) 53
**Answer: C**
*Explanation:* Upper triangular determinant is product of diagonal: 4x2x6=48.

**Q204.** [Relations, Functions and Rational Functions] In a class test, The zero of f(x) = 5x + 0 is:
A) -1
B) 2
C) 0
D) -2
**Answer: C**
*Explanation:* Set 5x+0=0, so x=0.

**Q205.** [Mathematical Applications in Business] Exchange rate is 1 US dollar = 100 Birr. 200 dollars equals:
A) 20,000 Birr
B) 19,900 Birr
C) 2,000 Birr
D) 20,100 Birr
**Answer: A**
*Explanation:* 200 x 100 = 20,000 Birr.

**Q206.** [Introduction to Linear Programming] Which point satisfies y <= x + 4?
A) (0,9)
B) (-7,0)
C) (0,6)
D) (0,3)
**Answer: D**
*Explanation:* Test (0,3): 3 <= 0+4, true; others fail.

**Q207.** [Vectors and Transformations of the Plane] If u=(-3, 5), what is -2u?
A) (-10, 6)
B) (6, -10)
C) (-5, 3)
D) (-6, -10)
**Answer: B**
*Explanation:* Multiply each component by -2: (6, -10).

**Q208.** [Vectors and Transformations of the Plane] Reflection of point (8,3) in the line y=x is:
A) (3, 8)
B) (-3, -8)
C) (8, 3)
D) (-8, -3)
**Answer: A**
*Explanation:* Reflection in line y=x sends (8,3) to (3, 8).

**Q209.** [Sequences and Series] In a class test, infinite geometric series with first term 27 and ratio 1/3 has sum:
A) 40
B) 41
C) 81/2
D) -81/2
**Answer: C**
*Explanation:* |r|<1, so sum=27/(1-1/3)=81/2.

**Q210.** [Relations, Functions and Rational Functions] The function f(x)=x^2+x is a/an:
A) neither even nor odd
B) constant function
C) even function
D) odd function
**Answer: A**
*Explanation:* Check f(-x): it equals f(x) for even, -f(x) for odd; here it gives neither even nor odd.

**Q211.** [Introduction to Linear Programming] A student asks: point (6,3) tested in constraint 4x+2y <= 16 is:
A) a corner point for sure
B) not feasible for this constraint
C) feasible for this constraint
D) always optimal
**Answer: B**
*Explanation:* 4x6+2x3=30, which is > 16, so not feasible for this constraint.

**Q212.** [Relations, Functions and Rational Functions] For revision practice, The horizontal asymptote of f(x)=(2x-8)/(1x-2) is:
A) y = 3
B) x = 2
C) y = 2
D) y = 1/2
**Answer: C**
*Explanation:* Degrees are equal, so ratio of leading coefficients is 2/1=2.

**Q213.** [Matrices and Determinants] What is the determinant of [[1, 7], [2, 7]]?
A) -7
B) -2
C) -12
D) 3
**Answer: A**
*Explanation:* det = 1x7 - 7x2 = -7.

**Q214.** [Introduction to Linear Programming] For revision practice, a producer makes 7 units of A (profit 50 Birr each) and 13 units of B (profit 70 Birr each). Total profit is:
A) 1,310 Birr
B) 1,260 Birr
C) 350 Birr
D) 1,190 Birr
**Answer: B**
*Explanation:* Profit=50x7+70x13=1,260 Birr.

**Q215.** [Foundations: Sets, Numbers, Algebra, Coordinate Geometry and Measurement] Kebede and a friend share 72 Birr in the ratio 5:4. How much does the first person get?
A) 48 Birr
B) 32 Birr
C) 40 Birr
D) 67 Birr
**Answer: C**
*Explanation:* There are 9 parts, each 8 Birr, so first share is 5 x 8 = 40 Birr.

**Q216.** [Mathematical Applications in Business] Price changes from 2,000 Birr to 1,400 Birr. Percentage decrease is:
A) 35%
B) 25%
C) 20%
D) 30%
**Answer: D**
*Explanation:* Change=600; divide by original 2000 and x100 gives 30%.

**Q217.** [Introduction to Calculus] In a class test, limit as x approaches 7 of (x^2 - 4x - 21)/(x - (7)) is:
A) 8
B) 9
C) 3
D) 4
**Answer: D**
*Explanation:* Numerator factors as (x-(7))(x-(-3)); cancel and substitute x=7: 7+-3=4.

**Q218.** [Sequences and Series] In a class test, geometric sequence starts 2, ratio 2. Term 4 is:
A) 11
B) 21
C) 16
D) 32
**Answer: C**
*Explanation:* a4=2 x 2^3=16.

**Q219.** [Matrices and Determinants] Try this practice item: using Cramer rule for 2x+y=7, x+3y=11, determinant of coefficient matrix is:
A) 5
B) -5
C) 10
D) 4
**Answer: A**
*Explanation:* det = 2x3-1x1=5; then x=2, y=3.

**Q220.** [Mathematical Applications in Business] A trader buys for 200 Birr and sells for 220 Birr. Profit percent on cost is:
A) 0%
B) 5%
C) 10%
D) 20%
**Answer: C**
*Explanation:* Profit=20; 20/200x100=10%.

**Q221.** [Sequences and Series] In a class test, arithmetic sequence starts -1, common difference 6. Term 14 is:
A) 87
B) 77
C) 79
D) -77
**Answer: B**
*Explanation:* a14=-1+(14-1)(6)=77.

**Q222.** [Introduction to Calculus] Slope of tangent to y=4x^2 at x=1 is:
A) 9
B) 10
C) 8
D) 13
**Answer: C**
*Explanation:* dy/dx=8x; at x=1, slope=8.

**Q223.** [Mathematical Applications in Business] Salesperson gets base 5,000 Birr plus 2% commission on sales of 50,000 Birr. Total pay is:
A) 10,000 Birr
B) 11,000 Birr
C) 1,000 Birr
D) 6,000 Birr
**Answer: D**
*Explanation:* Commission=1,000; total=5,000+that=6,000 Birr.

**Q224.** [Foundations: Sets, Numbers, Algebra, Coordinate Geometry and Measurement] What is the slope of the line through (3,-1) and (7,2)?
A) 3/8
B) 11/12
C) 3/4
D) 1/4
**Answer: C**
*Explanation:* Slope = (2--1)/(7-3) = 3/4 = 3/4.

**Q225.** [Introduction to Linear Programming] A workshop uses 5 hours for each chair x and 3 hours for each table y, with at most 60 hours. Constraint is:
A) 5x + 3y >= 60
B) 5x + 3y <= 60
C) 5x + 3y = 60 only
D) 3x + 5y <= 60
**Answer: B**
*Explanation:* Total hours 5x+3y cannot exceed 60: 5x + 3y <= 60.

**Q226.** [Probability] A game pays 100 Birr with probability 1/5, otherwise 0. Expected payout is:
A) 20 Birr
B) 80 Birr
C) 30 Birr
D) 40 Birr
**Answer: A**
*Explanation:* Expected value=100 x 1/5=20 Birr.

**Q227.** [Relations, Functions and Rational Functions] In a class test, if f(x) = 6x - 8, what is f(-3)?
A) -24
B) 26
C) -28
D) -26
**Answer: D**
*Explanation:* f(-3)=6(-3)-8=-26.

**Q228.** [Probability] If probability of rain tomorrow is 3/5, probability of no rain is:
A) 17/30
B) 2/5
C) 1/5
D) 3/5
**Answer: B**
*Explanation:* Complement = 1-3/5=2/5.

**Q229.** [Foundations: Sets, Numbers, Algebra, Coordinate Geometry and Measurement] The number -5 is best classified as a/an:
A) positive fraction
B) irrational number
C) integer
D) natural number
**Answer: C**
*Explanation:* -5 fits the definition of integer.

**Q230.** [Vectors and Transformations of the Plane] In a class test, point (8,2) rotated 270 degrees anticlockwise about origin becomes:
A) (8, 2)
B) (2, -8)
C) (-8, -2)
D) (-2, 8)
**Answer: B**
*Explanation:* Rotation rule for 270 degrees gives (2, -8).

**Q231.** [Vectors and Transformations of the Plane] In a class test, if u=(3, -3) and v=(-1, 8), what is u dot v?
A) -29
B) -32
C) -27
D) -17
**Answer: C**
*Explanation:* Dot = 3x-1+-3x8=-27.

**Q232.** [Vectors and Transformations of the Plane] A student asks: point (5,-3) is translated by vector (-1,5). Image is:
A) (6, -8)
B) (2, 4)
C) (10, -4)
D) (4, 2)
**Answer: D**
*Explanation:* Add translation: (5+-1, -3+5)=(4, 2).

**Q233.** [Sequences and Series] A student asks: sequence defined by a1=2, a(n)=2a(n-1)+1. Fourth term is:
A) 21
B) 28
C) 46
D) 23
**Answer: D**
*Explanation:* Terms: 2, 5, 11, 23.

**Q234.** [Mathematical Applications in Business] Fixed cost 1,000 Birr, selling price 80 Birr, variable cost 40 Birr per unit. Break even quantity is:
A) 20 units
B) 50 units
C) 30 units
D) 25 units
**Answer: D**
*Explanation:* Contribution per unit=40; break even=1000/40=25 units.

**Q235.** [Foundations: Sets, Numbers, Algebra, Coordinate Geometry and Measurement] A student asks: solve 3^(x+2) = 243.
A) -3
B) 4
C) 3
D) 2
**Answer: C**
*Explanation:* Equal bases give x+2=5, so x=3.

**Q236.** [Introduction to Calculus] In a class test, average rate of change of f(x)=4x^2 from x=1 to x=5 is:
A) 22
B) 29
C) -24
D) 24
**Answer: D**
*Explanation:* (4x5^2-4x1^2)/(5-1)=24.

**Q237.** [Sequences and Series] For revision practice, geometric sequence starts 4, ratio 3. Term 5 is:
A) 319
B) -324
C) 324
D) 314
**Answer: C**
*Explanation:* a5=4 x 3^4=324.

**Q238.** [Statistics] For data handling, in a histogram, bar height usually shows:
A) cumulative angle
B) class midpoint only
C) frequency
D) range
**Answer: C**
*Explanation:* Correct choice: frequency.

**Q239.** [Matrices and Determinants] Work this out: if A=[[2, -5], [4, 1]], entry (2,2) of transpose of A is:
A) 3
B) 1
C) -1
D) 2
**Answer: B**
*Explanation:* Transpose swaps rows and columns, so entry comes from A row 2, column 2: 1.

**Q240.** [Foundations: Sets, Numbers, Algebra, Coordinate Geometry and Measurement] Solve 2x + 0 > -6.
A) x < -3
B) x >= -3
C) x > -3
D) x > -1
**Answer: C**
*Explanation:* Subtract 0: 2x > -6. Divide by positive 2: x > -3.

**Q241.** [Probability] In an exam-style question, in a class, 13 girls and 20 boys; 6 girls play football. Given a randomly chosen student is a girl, probability she plays football is:
A) 49/78
B) 6/13
C) 7/13
D) 3/13
**Answer: B**
*Explanation:* Restrict to 13 girls: 6/13=6/13.

**Q242.** [Vectors and Transformations of the Plane] Magnitude of vector (16, -30) is:
A) 39
B) 35
C) 34
D) 33
**Answer: C**
*Explanation:* Magnitude = sqrt(16^2+30^2)=34.

**Q243.** [Foundations: Sets, Numbers, Algebra, Coordinate Geometry and Measurement] The number 7/3 is best classified as a/an:
A) rational number
B) whole number only
C) integer
D) irrational number
**Answer: A**
*Explanation:* 7/3 fits the definition of rational number.

**Q244.** [Mathematical Applications in Business] In a class test, 2,000 Birr invested at 10% compound interest yearly for 2 years becomes:
A) 2,220 Birr
B) 2,400 Birr
C) 2,620 Birr
D) 2,420 Birr
**Answer: D**
*Explanation:* A=2000(1+10/100)^2=2,420 Birr.

**Q245.** [Matrices and Determinants] A student asks: for what x is [[4, 12], [2, x]] singular?
A) 11
B) 12
C) 16
D) 6
**Answer: D**
*Explanation:* Singular means determinant 0: 4x-12x2=0, so x=6.

**Q246.** [Matrices and Determinants] If A = [[3, -2], [2, 4]], what is entry a21?
A) 0
B) 4
C) 2
D) 3
**Answer: C**
*Explanation:* Row 2, column 1 of A is 2.

**Q247.** [Matrices and Determinants] In an exam-style question, using Cramer rule for 2x+y=3, x+3y=-6, determinant of coefficient matrix is:
A) 4
B) 3
C) 10
D) 5
**Answer: D**
*Explanation:* det = 2x3-1x1=5; then x=3, y=-3.

**Q248.** [Foundations: Sets, Numbers, Algebra, Coordinate Geometry and Measurement] For revision practice, what is log base 10 of 10000?
A) 6
B) 4
C) 3
D) 5
**Answer: B**
*Explanation:* 10^4=10000, so the logarithm is 4.

**Q249.** [Sequences and Series] A student asks: geometric sequence starts 1, ratio -2. Term 8 is:
A) -133
B) 128
C) -128
D) -108
**Answer: C**
*Explanation:* a8=1 x -2^7=-128.

**Q250.** [Probability] A fair coin is tossed 2 times. Probability of all heads is:
A) 1/4
B) 5/12
C) 1/8
D) 3/4
**Answer: A**
*Explanation:* (1/2)^2=1/4.

**Q251.** [Introduction to Linear Programming] At (2,4), constraint 1x+1y <= 13 has slack:
A) 7
B) 14
C) 12
D) 5
**Answer: A**
*Explanation:* Used=6; slack=13-6=7.

**Q252.** [Matrices and Determinants] In a class test, if A = [[-4, 0], [2, -1]], what is entry a21?
A) 1
B) 2
C) 7
D) 4
**Answer: B**
*Explanation:* Row 2, column 1 of A is 2.

**Q253.** [Vectors and Transformations of the Plane] A unit vector in direction of (3, 4) is:
A) (3, 4)
B) (3/5, 4/5)
C) (3/7, 4/7)
D) (4/5, 3/5)
**Answer: B**
*Explanation:* Magnitude is 5; divide components by 5: (3/5, 4/5).

**Q254.** [Mathematical Applications in Business] Exchange rate is 1 US dollar = 100 Birr. 50 dollars equals:
A) 500 Birr
B) 5,100 Birr
C) 4,900 Birr
D) 5,000 Birr
**Answer: D**
*Explanation:* 50 x 100 = 5,000 Birr.

**Q255.** [Vectors and Transformations of the Plane] Reflection of point (-2,-7) in the y-axis is:
A) (-7, -2)
B) (2, 7)
C) (2, -7)
D) (-2, -7)
**Answer: C**
*Explanation:* Reflection in y-axis sends (-2,-7) to (2, -7).

**Q256.** [Foundations: Sets, Numbers, Algebra, Coordinate Geometry and Measurement] A parallelogram has base 9 cm and vertical height 5 cm. Its area is:
A) 45 square units
B) 55 square units
C) 50 square units
D) 40 square units
**Answer: A**
*Explanation:* Area = base x height = 9 x 5 = 45 square cm.

**Q257.** [Statistics] In an exam-style question, class frequencies are [5, 2, 10, 12]. Cumulative frequency up to class 2 is:
A) 17
B) 2
C) 7
D) 5
**Answer: C**
*Explanation:* Add first 2 frequencies: 5+2=7.

**Q258.** [Vectors and Transformations of the Plane] Point (8,7) enlarged from origin with scale factor -2 becomes:
A) (-14, -16)
B) (16, -14)
C) (-16, -14)
D) (6, 5)
**Answer: C**
*Explanation:* Multiply coordinates by -2: (-16, -14).

**Q259.** [Foundations: Sets, Numbers, Algebra, Coordinate Geometry and Measurement] A student asks: what is log base 3 of 9?
A) 3
B) 2
C) 0
D) -2
**Answer: B**
*Explanation:* 3^2=9, so the logarithm is 2.

**Q260.** [Relations, Functions and Rational Functions] For revision practice, if f(x) = 2x - 6, what is f inverse of x?
A) x/2 - 6
B) 2x + 6
C) (x + 6)/2
D) (x - 6)/2
**Answer: C**
*Explanation:* Set y=2x-6, swap and solve: inverse is (x + 6)/2.

**Q261.** [Relations, Functions and Rational Functions] If f(x)=3x+4 and g(x)=2x-2, what is f(g(0))?
A) 3
B) 2
C) -4
D) -2
**Answer: D**
*Explanation:* g(0)=-2; then f(-2)=3(-2)+4=-2.

**Q262.** [Probability] A fair coin is tossed 4 times. Probability of all heads is:
A) 1/32
B) 15/16
C) 11/48
D) 1/16
**Answer: D**
*Explanation:* (1/2)^4=1/16.

**Q263.** [Foundations: Sets, Numbers, Algebra, Coordinate Geometry and Measurement] A triangular farm plot has base 10 m and height 4 m. Its area is:
A) 30 square units
B) -20 square units
C) 25 square units
D) 20 square units
**Answer: D**
*Explanation:* Area = (1/2) x 10 x 4 = 20 square metres.

**Q264.** [Mathematical Applications in Business] For revision practice, 5,000 Birr invested at 10% compound interest yearly for 3 years becomes:
A) 6,155 Birr
B) 7,155 Birr
C) 6,655 Birr
D) 6,500 Birr
**Answer: C**
*Explanation:* A=5000(1+10/100)^3=6,655 Birr.

**Q265.** [Mathematical Applications in Business] Price before VAT is 1,000 Birr. With 15% VAT, total price is:
A) 150 Birr
B) 1,150 Birr
C) 1,250 Birr
D) 850 Birr
**Answer: B**
*Explanation:* Total=115% of 1000=1,150 Birr.

**Q266.** [Foundations: Sets, Numbers, Algebra, Coordinate Geometry and Measurement] Try this practice item: solve 3^(x+1) = 2187.
A) 6
B) -6
C) 12
D) 4
**Answer: A**
*Explanation:* Equal bases give x+1=7, so x=6.

**Q267.** [Relations, Functions and Rational Functions] In a class test, what is the domain of f(x) = sqrt(x - (1))?
A) x >= 1
B) x <= 1
C) all real x
D) x > 1
**Answer: A**
*Explanation:* Inside a square root must be nonnegative: x-(1)>=0, so x>=1.

**Q268.** [Introduction to Calculus] For revision practice, limit as x approaches -1 of (x^2 - 7x - 8)/(x - (-1)) is:
A) 5
B) 7
C) 6
D) 12
**Answer: B**
*Explanation:* Numerator factors as (x-(-1))(x-(8)); cancel and substitute x=-1: -1+8=7.

**Q269.** [Sequences and Series] Infinite geometric series with ratio r=-1/3 (first term nonzero):
A) has sum first term
B) converges
C) always sums to zero
D) diverges
**Answer: B**
*Explanation:* Convergence needs |r|<1; here |r|=1/3, so it converges.

**Q270.** [Vectors and Transformations of the Plane] Magnitude of vector (-9, 12) is:
A) -15
B) 30
C) 20
D) 15
**Answer: D**
*Explanation:* Magnitude = sqrt(9^2+12^2)=15.

**Q271.** [Introduction to Linear Programming] For revision practice, maximise Z=2x+4y over corner points [(0, 9), (4, 5), (7, 0), (0, 0)]. Maximum Z is:
A) 26
B) 36
C) 56
D) -36
**Answer: B**
*Explanation:* Corner values are [36, 28, 14, 0]; largest is 36.

**Q272.** [Sequences and Series] For revision practice, infinite geometric series with first term 27 and ratio 1/4 has sum:
A) 36
B) 71/2
C) -36
D) 73/2
**Answer: A**
*Explanation:* |r|<1, so sum=27/(1-1/4)=36.

**Q273.** [Relations, Functions and Rational Functions] A student asks: if f(x)=4x-4 for x>5 and f(x)=x^2 for x<=5, what is f(9)?
A) 34
B) 32
C) 64
D) -32
**Answer: B**
*Explanation:* Since 9>5, use first rule: 4(9)-4=32.

**Q274.** [Foundations: Sets, Numbers, Algebra, Coordinate Geometry and Measurement] A trapezium has parallel sides 5 cm and 14 cm, height 10 cm. Its area is:
A) 97 square units
B) 190 square units
C) 100 square units
D) 95 square units
**Answer: D**
*Explanation:* Area = (1/2)(5+14) x 10 = 95 square cm.

**Q275.** [Matrices and Determinants] Try this practice item: for what x is [[5, 10], [4, x]] singular?
A) 10
B) 8
C) 16
D) -8
**Answer: B**
*Explanation:* Singular means determinant 0: 5x-10x4=0, so x=8.

**Q276.** [Introduction to Calculus] Try this practice item: indefinite integral of 12x^3 dx is:
A) 36x^2 + C
B) 3x^3 + C
C) 3x^4 + C
D) 12x^4 + C
**Answer: C**
*Explanation:* Increase power by 1 and divide by 4: 3x^4 + C.

**Q277.** [Relations, Functions and Rational Functions] Try this practice item: if f(x)=5x+1 for x>1 and f(x)=x^2 for x<=1, what is f(5)?
A) 26
B) -26
C) 27
D) 24
**Answer: A**
*Explanation:* Since 5>1, use first rule: 5(5)+1=26.

**Q278.** [Statistics] For revision practice, mode of data [12, 7, 7, 9, 15, 29, 7] is:
A) 7
B) 8
C) 15
D) 12
**Answer: A**
*Explanation:* 7 occurs most often (3 times), so mode is 7.

**Q279.** [Relations, Functions and Rational Functions] The function f(x)=|x| is a/an:
A) constant function
B) odd function
C) even function
D) neither even nor odd
**Answer: C**
*Explanation:* Check f(-x): it equals f(x) for even, -f(x) for odd; here it gives even function.

**Q280.** [Introduction to Calculus] Cost of making x items is C(x)=3x^2+27x+759 Birr. Marginal cost at x=18 is:
A) 2,217 Birr
B) 162 Birr
C) 135 Birr
D) 33 Birr
**Answer: C**
*Explanation:* C'(x)=6x+27; at x=18, marginal cost=135 Birr per item.

**Q281.** [Probability] A student asks: how many ways can 3 different officers be chosen in order from 9 students?
A) 1008
B) 494
C) 524
D) 504
**Answer: D**
*Explanation:* Permutation 9P3=504.

**Q282.** [Statistics] In a class test, median of data [36, 10, 38, 54, 55, 52] is:
A) 47
B) 90
C) 43
D) 45
**Answer: D**
*Explanation:* Ordered [10, 36, 38, 52, 54, 55]; median is average of 38 and 52 = 45.

**Q283.** [Mathematical Applications in Business] Machine costing 20,000 Birr depreciates straight line over 10 years, no scrap value. Value after 4 years is:
A) 12,000 Birr
B) 8,000 Birr
C) 18,000 Birr
D) 14,000 Birr
**Answer: A**
*Explanation:* Yearly depreciation=2,000; after 4 years value=20,000-4x2,000=12,000 Birr.

**Q284.** [Sequences and Series] Infinite geometric series with ratio r=2/3 (first term nonzero):
A) has sum first term
B) diverges
C) converges
D) always sums to zero
**Answer: C**
*Explanation:* Convergence needs |r|<1; here |r|=2/3, so it converges.

**Q285.** [Introduction to Calculus] In a class test, area under y=3x from x=0 to x=2 (above x-axis) is:
A) 11/2
B) 13/2
C) 6
D) -6
**Answer: C**
*Explanation:* Integral 0 to 2 of 3x dx = 3x^2/2 evaluated = 6.

**Q286.** [Statistics] For data handling, which is a qualitative variable?
A) exam score
B) favourite subject
C) height in cm
D) number of children
**Answer: B**
*Explanation:* Correct choice: favourite subject.

**Q287.** [Probability] A game pays 500 Birr with probability 1/10, otherwise 0. Expected payout is:
A) 50 Birr
B) 60 Birr
C) 450 Birr
D) 100 Birr
**Answer: A**
*Explanation:* Expected value=500 x 1/10=50 Birr.

**Q288.** [Statistics] For revision practice, a distribution has mean 23, median 23, mode 23. It is most likely:
A) bimodal for sure
B) approximately symmetric
C) negatively skewed
D) positively skewed
**Answer: B**
*Explanation:* Compare mean, median, mode order: distribution is approximately symmetric.

**Q289.** [Introduction to Linear Programming] A student asks: maximise Z=5x+8y over corner points [(0, 9), (4, 2), (7, 0), (0, 0)]. Maximum Z is:
A) 92
B) 72
C) 77
D) 67
**Answer: B**
*Explanation:* Corner values are [72, 36, 35, 0]; largest is 72.

**Q290.** [Mathematical Applications in Business] A student asks: simple interest on 5,000 Birr at 8% per year for 3 years is:
A) 1,700 Birr
B) 600 Birr
C) 1,200 Birr
D) 6,200 Birr
**Answer: C**
*Explanation:* I=Prt/100=5000x8x3/100=1,200 Birr.

**Q291.** [Mathematical Applications in Business] Try this practice item: simple interest on 10,000 Birr at 12% per year for 4 years is:
A) 14,800 Birr
B) 5,800 Birr
C) 4,800 Birr
D) 2,400 Birr
**Answer: C**
*Explanation:* I=Prt/100=10000x12x4/100=4,800 Birr.

**Q292.** [Statistics] A student asks: data have mean 25 and standard deviation 4. Coefficient of variation is:
A) -16%
B) 26%
C) 32%
D) 16%
**Answer: D**
*Explanation:* CV = sd/mean x100 = 4/25x100=16%.

**Q293.** [Matrices and Determinants] Solve 4x+4y=24 and 3x+2y=12. What is x?
A) 1
B) 2
C) 10
D) 0
**Answer: D**
*Explanation:* Solving the system (for example by elimination or Cramer rule) gives x=0, y=6, so x=0.

**Q294.** [Vectors and Transformations of the Plane] In a class test, cosine of angle between u=(6,0) and v=(5,12) is:
A) 5/13
B) 8/13
C) 5/26
D) 43/78
**Answer: A**
*Explanation:* cos = (u dot v)/(|u||v|) = 30/(6x13)=5/13.

**Q295.** [Matrices and Determinants] Work this out: using Cramer rule for 2x+y=5, x+3y=20, determinant of coefficient matrix is:
A) 7
B) -5
C) 5
D) 4
**Answer: C**
*Explanation:* det = 2x3-1x1=5; then x=-1, y=7.

**Q296.** [Mathematical Applications in Business] Tax at 15% on taxable income 20,000 Birr is:
A) 17,000 Birr
B) 3,000 Birr
C) 4,000 Birr
D) 2,000 Birr
**Answer: B**
*Explanation:* Tax=15% of 20,000=3,000 Birr.

**Q297.** [Probability] A fair coin is tossed 2 times. Probability of at least one head is:
A) 1/4
B) 11/12
C) 3/4
D) 3/8
**Answer: C**
*Explanation:* 1-P(no heads)=1-(1/2)^2=3/4.

**Q298.** [Relations, Functions and Rational Functions] A student asks: The horizontal asymptote of f(x)=(9x+3)/(2x-3) is:
A) y = 2/9
B) x = 9/2
C) y = 11
D) y = 9/2
**Answer: D**
*Explanation:* Degrees are equal, so ratio of leading coefficients is 9/2=9/2.

**Q299.** [Relations, Functions and Rational Functions] In a class test, if f(x)=5x+0 and g(x)=2x+3, what is f(g(5))?
A) 64
B) 65
C) 70
D) -65
**Answer: B**
*Explanation:* g(5)=13; then f(13)=5(13)+0=65.

**Q300.** [Probability] A fair die is rolled once. Probability of rolling a number greater than 5 is:
A) 1/6
B) 1/12
C) 5/6
D) 1/3
**Answer: A**
*Explanation:* Count favourable faces out of 6: probability 1/6.

**Q301.** [Vectors and Transformations of the Plane] Point (2,7) enlarged from origin with scale factor 3 becomes:
A) (5, 10)
B) (6, 21)
C) (-6, 21)
D) (21, 6)
**Answer: B**
*Explanation:* Multiply coordinates by 3: (6, 21).

**Q302.** [Introduction to Linear Programming] For revision practice, objective Z=4x+2y at corner point (4,10) equals:
A) 56
B) 26
C) -36
D) 36
**Answer: D**
*Explanation:* Z=4x4+2x10=36.

**Q303.** [Sequences and Series] Try this practice item: sequence defined by a1=2, a(n)=3a(n-1)+2. Fourth term is:
A) 160
B) 80
C) 75
D) 78
**Answer: B**
*Explanation:* Terms: 2, 8, 26, 80.

**Q304.** [Foundations: Sets, Numbers, Algebra, Coordinate Geometry and Measurement] For revision practice, The solutions of x^2 - 4x - 32 = 0 are:
A) x = -8 or x = -4
B) x = -8 or x = 4
C) x = 8 or x = 4
D) x = 8 or x = -4
**Answer: D**
*Explanation:* Factor as (x-(8))(x-(-4))=0, so x=8 or x=-4.

**Q305.** [Vectors and Transformations of the Plane] For revision practice, vectors (5, 2) and (x, 4) are parallel. What is x?
A) 9
B) 20
C) 11
D) 10
**Answer: D**
*Explanation:* Second vector is 2 times first in y, so x=2x5=10.

**Q306.** [Probability] For revision practice, a bag has 7 red and 3 blue balls. Two balls drawn without replacement are both red with probability:
A) 8/15
B) 7/30
C) 19/30
D) 7/15
**Answer: D**
*Explanation:* P=7/10 x 6/9=7/15.

**Q307.** [Sequences and Series] The geometric mean of 9 and 36 is:
A) -18
B) 18
C) 37/2
D) 35/2
**Answer: B**
*Explanation:* sqrt(ab) gives 18.

**Q308.** [Introduction to Calculus] For revision practice, area under y=3x from x=0 to x=3 (above x-axis) is:
A) 27/2
B) 14
C) 13
D) -27/2
**Answer: A**
*Explanation:* Integral 0 to 3 of 3x dx = 3x^2/2 evaluated = 27/2.

**Q309.** [Introduction to Calculus] A student asks: if f(x)=3x^3 + 3x^2 - 2, f'(1) is:
A) 17
B) 10
C) 30
D) 15
**Answer: D**
*Explanation:* f'(x)=9x^2 + 6x; substitute x=1 gives 15.

**Q310.** [Probability] In a class test, a bag has 9 red and 3 blue pens. Probability of choosing red is:
A) 3/4
B) 11/12
C) 3/8
D) 1/4
**Answer: A**
*Explanation:* Favourable/total = 9/(9+3)=3/4.

**Q311.** [Introduction to Calculus] Try this practice item: if f(x)=4x^3 - 2x^2 + 8, f'(4) is:
A) 186
B) 176
C) 178
D) 171
**Answer: B**
*Explanation:* f'(x)=12x^2 - 4x; substitute x=4 gives 176.

**Q312.** [Matrices and Determinants] Recall: matrix addition is possible only when matrices have:
A) square shape only
B) same determinant
C) same entries
D) the same size
**Answer: D**
*Explanation:* Standard matrix rule: the same size.

**Q313.** [Introduction to Linear Programming] A student asks: a producer makes 10 units of A (profit 80 Birr each) and 3 units of B (profit 60 Birr each). Total profit is:
A) 800 Birr
B) 1,060 Birr
C) 980 Birr
D) 920 Birr
**Answer: C**
*Explanation:* Profit=80x10+60x3=980 Birr.

**Q314.** [Relations, Functions and Rational Functions] In a class test, a town population of 1,000 grows by 20% each year. Population after 3 years is:
A) 1,728
B) 2,727
C) 1,600
D) 3,600
**Answer: A**
*Explanation:* Multiply by 1.2 each year: 1,000 x 1.2^3 = 1,728.

**Q315.** [Introduction to Calculus] The derivative of ln x (x>0) is:
A) 1/x
B) cos x
C) -sin x
D) e^x
**Answer: A**
*Explanation:* Standard derivative: 1/x.

**Q316.** [Mathematical Applications in Business] Price before VAT is 200 Birr. With 15% VAT, total price is:
A) 230 Birr
B) 250 Birr
C) 30 Birr
D) 170 Birr
**Answer: A**
*Explanation:* Total=115% of 200=230 Birr.

**Q317.** [Foundations: Sets, Numbers, Algebra, Coordinate Geometry and Measurement] What is the slope of the line through (-1,2) and (1,8)?
A) 5/2
B) 7/2
C) 3
D) -3
**Answer: C**
*Explanation:* Slope = (8-2)/(1--1) = 6/2 = 3.

**Q318.** [Mathematical Applications in Business] Try this practice item: revenue R=40x, cost C=10x+2000. Profit when x=67 units is:
A) 10 Birr
B) -660 Birr
C) 2,010 Birr
D) 2,680 Birr
**Answer: A**
*Explanation:* Profit=(40-10)x67-2000=10 Birr.

**Q319.** [Vectors and Transformations of the Plane] A student asks: a traveller goes from A(-2, -5) to B(-7, -7) on a map grid. Displacement vector AB is:
A) (-9, -12)
B) (5, 2)
C) (-2, -5)
D) (-5, -2)
**Answer: D**
*Explanation:* AB = B-A = (-5, -2).

**Q320.** [Introduction to Calculus] Polynomial x^2+8x at x=8 is:
A) continuous there
B) not defined there, removable discontinuity
C) undefined everywhere
D) infinite jump only
**Answer: A**
*Explanation:* Check definition and limit at the point: continuous there.

**Q321.** [Relations, Functions and Rational Functions] For x^2 - 11x + 30 = 0, discriminant and roots are:
A) discriminant 1, two distinct real roots
B) discriminant -1, two distinct real roots
C) discriminant 241, two distinct real roots
D) discriminant 1, one repeated root
**Answer: A**
*Explanation:* Discriminant = (-11)^2-4(30)=1>0, so two distinct real roots.

**Q322.** [Introduction to Calculus] In a class test, limit as x approaches -2 of (1x^2 - 5x - 8) is:
A) 12
B) -6
C) 6
D) 4
**Answer: C**
*Explanation:* Polynomial is continuous; substitute x=-2 to get 6.

**Q323.** [Relations, Functions and Rational Functions] For f(x) = -2(x - (2))^2 + 1, the vertex is:
A) (1,2)
B) (2,1)
C) (-2,1)
D) (2,-1)
**Answer: B**
*Explanation:* Vertex form a(x-h)^2+k has vertex (h,k)=(2,1).

**Q324.** [Introduction to Linear Programming] In a class test, minimise Z=4x+3y over corner points [(7, 10), (6, 3), (2, 11)]. Minimum Z is:
A) 38
B) 66
C) 33
D) -33
**Answer: C**
*Explanation:* Corner values are [58, 33, 41]; smallest is 33.

**Q325.** [Introduction to Calculus] In a class test, cost of making x items is C(x)=1x^2+28x+731 Birr. Marginal cost at x=7 is:
A) 30 Birr
B) 70 Birr
C) 42 Birr
D) 976 Birr
**Answer: C**
*Explanation:* C'(x)=2x+28; at x=7, marginal cost=42 Birr per item.

**Q326.** [Introduction to Calculus] For revision practice, limit as x approaches infinity of (6x+6)/(5x-1) is:
A) 7/10
B) 17/10
C) -6/5
D) 6/5
**Answer: D**
*Explanation:* Divide by x; leading coefficient ratio is 6/5=6/5.

**Q327.** [Sequences and Series] Sum of first 6 terms of geometric sequence 5, 15, 45, ... is:
A) 3640
B) 1820
C) 1810
D) 1840
**Answer: B**
*Explanation:* S6=5(3^6-1)/(3-1)=1820.

**Q328.** [Matrices and Determinants] In a class test, what is determinant of [[2, 1, -5], [0, -4, 1], [0, 0, 4]]?
A) -64
B) 32
C) -32
D) -37
**Answer: C**
*Explanation:* Upper triangular determinant is product of diagonal: 2x-4x4=-32.

**Q329.** [Relations, Functions and Rational Functions] In a class test, if f(x) = 4x^2 + 2x + 6, what is f(-3)?
A) 34
B) 38
C) 36
D) 72
**Answer: C**
*Explanation:* Substitute x=-3: 4(-3)^2 + 2(-3) + 6 = 36.

**Q330.** [Matrices and Determinants] In a class test, The trace of [[2, 2], [-3, 6]] is:
A) 13
B) 6
C) 9
D) 8
**Answer: D**
*Explanation:* Trace adds diagonal entries: 2+6=8.

**Q331.** [Statistics] Mean of rainfall in mm [21, 26, 19, 14] is:
A) 19
B) 20
C) 25
D) -20
**Answer: B**
*Explanation:* Sum=80; divide by 4 gives 20.

**Q332.** [Matrices and Determinants] For revision practice, what is determinant of [[3, 1, 0], [0, 3, 1], [0, 0, 3]]?
A) 54
B) 32
C) 47
D) 27
**Answer: D**
*Explanation:* Upper triangular determinant is product of diagonal: 3x3x3=27.

**Q333.** [Sequences and Series] A student asks: infinite geometric series with first term 12 and ratio 1/2 has sum:
A) -24
B) 24
C) 49/2
D) 47/2
**Answer: B**
*Explanation:* |r|<1, so sum=12/(1-1/2)=24.

**Q334.** [Probability] Work this out: in a class, 15 girls and 10 boys; 5 girls play football. Given a randomly chosen student is a girl, probability she plays football is:
A) 1/3
B) 2/3
C) 1/2
D) 1/6
**Answer: A**
*Explanation:* Restrict to 15 girls: 5/15=1/3.

**Q335.** [Mathematical Applications in Business] In an exam-style question, revenue R=80x, cost C=10x+2000. Profit when x=45 units is:
A) 1,150 Birr
B) 3,150 Birr
C) 3,600 Birr
D) 700 Birr
**Answer: A**
*Explanation:* Profit=(80-10)x45-2000=1,150 Birr.

**Q336.** [Statistics] For revision practice, population standard deviation of data [17, 13, 17, 13] is:
A) -2
B) 7
C) 4
D) 2
**Answer: D**
*Explanation:* Mean=15, variance=4, so standard deviation=sqrt(4)=2.

**Q337.** [Vectors and Transformations of the Plane] Vectors (4, 6) and (x, 4) are perpendicular. What is x?
A) -4
B) -6
C) -8
D) 6
**Answer: B**
*Explanation:* Dot must be 0: 4x+6x4=0, so x=-6.

**Q338.** [Relations, Functions and Rational Functions] For x^2 + 3x - 4 = 0, discriminant and roots are:
A) discriminant 25, one repeated root
B) discriminant 25, two distinct real roots
C) discriminant -25, two distinct real roots
D) discriminant -7, two distinct real roots
**Answer: B**
*Explanation:* Discriminant = (3)^2-4(-4)=25>0, so two distinct real roots.

**Q339.** [Introduction to Linear Programming] For revision practice, minimise Z=7x+7y over corner points [(4, 7), (10, 4), (1, 7)]. Minimum Z is:
A) 76
B) 46
C) 56
D) -56
**Answer: C**
*Explanation:* Corner values are [77, 98, 56]; smallest is 56.

**Q340.** [Introduction to Linear Programming] Try this practice item: a producer makes 2 units of A (profit 120 Birr each) and 2 units of B (profit 90 Birr each). Total profit is:
A) 240 Birr
B) 330 Birr
C) 540 Birr
D) 420 Birr
**Answer: D**
*Explanation:* Profit=120x2+90x2=420 Birr.

**Q341.** [Statistics] A student asks: a distribution has mean 37, median 32, mode 27. It is most likely:
A) positively skewed
B) negatively skewed
C) approximately symmetric
D) bimodal for sure
**Answer: A**
*Explanation:* Compare mean, median, mode order: distribution is positively skewed.

**Q342.** [Introduction to Linear Programming] At (3,4), constraint 4x+1y <= 26 has slack:
A) 20
B) 8
C) 15
D) 10
**Answer: D**
*Explanation:* Used=16; slack=26-16=10.

**Q343.** [Statistics] A student asks: mode of data [5, 24, 28, 20, 10, 5, 5] is:
A) 24
B) 20
C) 5
D) 6
**Answer: C**
*Explanation:* 5 occurs most often (3 times), so mode is 5.

**Q344.** [Matrices and Determinants] For revision practice, The trace of [[6, 3], [-3, 5]] is:
A) 10
B) 22
C) 9
D) 11
**Answer: D**
*Explanation:* Trace adds diagonal entries: 6+5=11.

**Q345.** [Vectors and Transformations of the Plane] Vectors (2, 4) and (x, 2) are perpendicular. What is x?
A) -4
B) -3
C) -8
D) -2
**Answer: A**
*Explanation:* Dot must be 0: 2x+4x2=0, so x=-4.

**Q346.** [Probability] One card is drawn from 52 cards. Probability it is a club card (suit clubs) is:
A) 1/4
B) 1/8
C) 5/12
D) 3/4
**Answer: A**
*Explanation:* 13 cards of suit out of 52: 13/52=1/4.

**Q347.** [Introduction to Calculus] For revision practice, limit as x approaches 5 of (4x^2 - 5x - 1) is:
A) 84
B) 79
C) 74
D) 148
**Answer: C**
*Explanation:* Polynomial is continuous; substitute x=5 to get 74.

**Q348.** [Mathematical Applications in Business] A student asks: 1,000 Birr invested at 20% compound interest yearly for 3 years becomes:
A) 1,827 Birr
B) 1,627 Birr
C) 1,600 Birr
D) 1,728 Birr
**Answer: D**
*Explanation:* A=1000(1+20/100)^3=1,728 Birr.

**Q349.** [Foundations: Sets, Numbers, Algebra, Coordinate Geometry and Measurement] Solve |x - (4)| = 7.
A) x = 11 only
B) x = 3 or x = -11
C) x = 11 or x = -3
D) x = 4 or x = 7
**Answer: C**
*Explanation:* x-4=7 or x-4=-7, giving x=11 or x=-3.

**Q350.** [Introduction to Calculus] A student asks: area under y=2x from x=0 to x=5 (above x-axis) is:
A) 49/2
B) 25
C) -25
D) 51/2
**Answer: B**
*Explanation:* Integral 0 to 5 of 2x dx = 2x^2/2 evaluated = 25.

**Q351.** [Mathematical Applications in Business] In a class test, tax at 15% on taxable income 30,000 Birr is:
A) 25,500 Birr
B) 4,500 Birr
C) 5,500 Birr
D) 3,000 Birr
**Answer: B**
*Explanation:* Tax=15% of 30,000=4,500 Birr.

**Q352.** [Foundations: Sets, Numbers, Algebra, Coordinate Geometry and Measurement] Simplify sqrt(144).
A) sqrt(36)
B) 16sqrt(9)
C) 4sqrt(9)
D) 9sqrt(4)
**Answer: C**
*Explanation:* 144=16 x 9, so sqrt(144)=4sqrt(9).

**Q353.** [Statistics] Dawit scores 75 with weight 2 and 90 with weight 1. Weighted mean is:
A) 161/2
B) -80
C) 80
D) 159/2
**Answer: C**
*Explanation:* Weighted mean=(2x75+1x90)/(2+1)=80.

**Q354.** [Mathematical Applications in Business] In an exam-style question, simple interest on 1,000 Birr at 15% per year for 2 years is:
A) 300 Birr
B) 150 Birr
C) 400 Birr
D) 1,300 Birr
**Answer: A**
*Explanation:* I=Prt/100=1000x15x2/100=300 Birr.

**Q355.** [Probability] Two independent events have probabilities 1/4 and 2/5. Probability both happen is:
A) 4/15
B) 1/20
C) 1/10
D) 9/10
**Answer: C**
*Explanation:* Multiply: 1/4 x 2/5 = 1/10.

**Q356.** [Mathematical Applications in Business] Work this out: simple interest on 2,000 Birr at 15% per year for 3 years is:
A) 2,900 Birr
B) 900 Birr
C) 450 Birr
D) 1,100 Birr
**Answer: B**
*Explanation:* I=Prt/100=2000x15x3/100=900 Birr.

**Q357.** [Mathematical Applications in Business] For revision practice, tax at 15% on taxable income 50,000 Birr is:
A) 7,500 Birr
B) 8,500 Birr
C) 42,500 Birr
D) 5,000 Birr
**Answer: A**
*Explanation:* Tax=15% of 50,000=7,500 Birr.

**Q358.** [Mathematical Applications in Business] Price changes from 200 Birr to 150 Birr. Percentage decrease is:
A) 25%
B) 15%
C) 50%
D) 40%
**Answer: A**
*Explanation:* Change=50; divide by original 200 and x100 gives 25%.

**Q359.** [Foundations: Sets, Numbers, Algebra, Coordinate Geometry and Measurement] A parallelogram has base 19 cm and vertical height 4 cm. Its area is:
A) 81 square units
B) -76 square units
C) 76 square units
D) 74 square units
**Answer: C**
*Explanation:* Area = base x height = 19 x 4 = 76 square cm.

**Q360.** [Vectors and Transformations of the Plane] For revision practice, point (6,4) rotated 90 degrees anticlockwise about origin becomes:
A) (6, 4)
B) (4, -6)
C) (-6, -4)
D) (-4, 6)
**Answer: D**
*Explanation:* Rotation rule for 90 degrees gives (-4, 6).

**Q361.** [Matrices and Determinants] Solve 1x+1y=-4 and 1x+2y=-8. What is x?
A) 10
B) -1
C) 5
D) 0
**Answer: D**
*Explanation:* Solving the system (for example by elimination or Cramer rule) gives x=0, y=-4, so x=0.

**Q362.** [Vectors and Transformations of the Plane] A student asks: vectors (3, 4) and (x, 8) are parallel. What is x?
A) 6
B) 5
C) 8
D) 7
**Answer: A**
*Explanation:* Second vector is 2 times first in y, so x=2x3=6.

**Q363.** [Vectors and Transformations of the Plane] Vectors (5, 2) and (x, 5) are perpendicular. What is x?
A) 3
B) 0
C) -3
D) -2
**Answer: D**
*Explanation:* Dot must be 0: 5x+2x5=0, so x=-2.

**Q364.** [Foundations: Sets, Numbers, Algebra, Coordinate Geometry and Measurement] Solve 2x - 3 > 9.
A) x > 6
B) x >= 6
C) x > 8
D) x < 6
**Answer: A**
*Explanation:* Subtract -3: 2x > 12. Divide by positive 2: x > 6.

**Q365.** [Probability] Try this practice item: how many ways can 3 different officers be chosen in order from 5 students?
A) 60
B) 70
C) 120
D) 80
**Answer: A**
*Explanation:* Permutation 5P3=60.

**Q366.** [Foundations: Sets, Numbers, Algebra, Coordinate Geometry and Measurement] A student asks: The solutions of x^2 + 0x - 9 = 0 are:
A) x = -3 or x = -3
B) x = 3 or x = 3
C) x = 3 or x = -3
D) x = -3 or x = 3
**Answer: D**
*Explanation:* Factor as (x-(-3))(x-(3))=0, so x=-3 or x=3.

**Q367.** [Relations, Functions and Rational Functions] What is the range of f(x) = 3(x - (-3))^2 + 5?
A) y <= 5
B) y >= 5
C) y >= -3
D) all real y
**Answer: B**
*Explanation:* Vertex y-value is 5 and parabola opens up, so y >= 5.

**Q368.** [Sequences and Series] Try this practice item: infinite geometric series with first term 20 and ratio 1/2 has sum:
A) 40
B) -40
C) 79/2
D) 81/2
**Answer: A**
*Explanation:* |r|<1, so sum=20/(1-1/2)=40.

**Q369.** [Probability] A fair coin is tossed 3 times. Probability of at least one head is:
A) 17/24
B) 7/8
C) 7/16
D) 1/8
**Answer: B**
*Explanation:* 1-P(no heads)=1-(1/2)^3=7/8.

**Q370.** [Foundations: Sets, Numbers, Algebra, Coordinate Geometry and Measurement] What is 5^8 / 5^4 as a power of 5?
A) 5^4
B) 5^3
C) 5^5
D) 6^4
**Answer: A**
*Explanation:* Subtract exponents: 8-4=4.

**Q371.** [Probability] If probability of rain tomorrow is 1/5, probability of no rain is:
A) 4/5
B) 2/5
C) 1/5
D) 29/30
**Answer: A**
*Explanation:* Complement = 1-1/5=4/5.

**Q372.** [Sequences and Series] What is sum of k^2 for k=1 to 10?
A) 435
B) 375
C) 385
D) -385
**Answer: C**
*Explanation:* n(n+1)(2n+1)/6 with n=10 gives 385.

**Q373.** [Relations, Functions and Rational Functions] For revision practice, what is the domain of f(x) = 2/(x - (-8))?
A) x > -8
B) all real x except -8
C) x >= -8
D) all real x except 8
**Answer: B**
*Explanation:* Denominator cannot be zero: x-(-8) is not 0, so x is not -8.

**Q374.** [Foundations: Sets, Numbers, Algebra, Coordinate Geometry and Measurement] If A = {2, 10, 16, 17} and B = {2, 3, 11, 15}, what is A intersection B?
A) {2, 3, 10, 11, 15, 16, 17}
B) {10, 16, 17}
C) {3, 11, 15}
D) {2}
**Answer: D**
*Explanation:* Apply the set operation element by element: the result is {2}.

**Q375.** [Matrices and Determinants] For revision practice, if A=[[-4, -1], [8, 7]] and B=[[1, 4], [0, -1]], entry (1,1) of A+B is:
A) -5
B) -3
C) 3
D) 2
**Answer: B**
*Explanation:* Add matching entries: -4+(1)=-3.

**Q376.** [Introduction to Linear Programming] Try this practice item: corner point where x+y=23 and x-y=1 meet is:
A) (13,11)
B) (11,12)
C) (12,11)
D) (12,12)
**Answer: C**
*Explanation:* Add equations: 2x=24, x=12; then y=11.

**Q377.** [Mathematical Applications in Business] Work this out: revenue R=100x, cost C=10x+2000. Profit when x=60 units is:
A) 2,800 Birr
B) 5,400 Birr
C) 3,400 Birr
D) 6,000 Birr
**Answer: C**
*Explanation:* Profit=(100-10)x60-2000=3,400 Birr.

**Q378.** [Sequences and Series] For revision practice, in arithmetic sequence 13, 18, 23, ..., which term equals 63?
A) term 11
B) term 12
C) term 16
D) term 10
**Answer: A**
*Explanation:* 63=13+(n-1)5 gives n=11.

**Q379.** [Relations, Functions and Rational Functions] In an exam-style question, if f(x)=5x-3 for x>2 and f(x)=x^2 for x<=2, what is f(5)?
A) -22
B) 24
C) 21
D) 22
**Answer: D**
*Explanation:* Since 5>2, use first rule: 5(5)-3=22.

**Q380.** [Introduction to Linear Programming] In an exam-style question, corner point where x+y=11 and x-y=-7 meet is:
A) (3,9)
B) (9,2)
C) (2,10)
D) (2,9)
**Answer: D**
*Explanation:* Add equations: 2x=4, x=2; then y=9.

**Q381.** [Introduction to Linear Programming] A student asks: objective Z=7x+8y at corner point (2,9) equals:
A) 81
B) 106
C) 86
D) 96
**Answer: C**
*Explanation:* Z=7x2+8x9=86.

**Q382.** [Probability] One card is drawn from 52 cards. Probability it is a heart card (suit hearts) is:
A) 1/8
B) 5/12
C) 1/4
D) 3/4
**Answer: C**
*Explanation:* 13 cards of suit out of 52: 13/52=1/4.

**Q383.** [Introduction to Calculus] For revision practice, cost of making x items is C(x)=2x^2+36x+412 Birr. Marginal cost at x=18 is:
A) 144 Birr
B) 1,708 Birr
C) 108 Birr
D) 40 Birr
**Answer: C**
*Explanation:* C'(x)=4x+36; at x=18, marginal cost=108 Birr per item.

**Q384.** [Statistics] Work this out: class frequencies are [8, 8, 9, 5]. Cumulative frequency up to class 2 is:
A) 11
B) -16
C) 26
D) 16
**Answer: D**
*Explanation:* Add first 2 frequencies: 8+8=16.

**Q385.** [Foundations: Sets, Numbers, Algebra, Coordinate Geometry and Measurement] In a class test, simplify sqrt(18).
A) sqrt(6)
B) 9sqrt(2)
C) 2sqrt(3)
D) 3sqrt(2)
**Answer: D**
*Explanation:* 18=9 x 2, so sqrt(18)=3sqrt(2).

**Q386.** [Introduction to Linear Programming] A student asks: minimise Z=2x+5y over corner points [(7, 6), (8, 1), (3, 8)]. Minimum Z is:
A) 42
B) -21
C) 21
D) 31
**Answer: C**
*Explanation:* Corner values are [44, 21, 46]; smallest is 21.

**Q387.** [Relations, Functions and Rational Functions] A student asks: if f(x) = 5x - 5, what is f inverse of x?
A) (x + 5)/5
B) x/5 - 5
C) (x - 5)/5
D) 5x + 5
**Answer: A**
*Explanation:* Set y=5x-5, swap and solve: inverse is (x + 5)/5.

**Q388.** [Statistics] A student asks: values [3, 6, 9] have frequencies [5, 3, 5]. Mean is:
A) -6
B) 6
C) 13/2
D) 11/2
**Answer: B**
*Explanation:* Mean = sum fx / sum f = 78/13 = 6.

**Q389.** [Introduction to Calculus] For revision practice, if f(x)=6x^2, what is f'(2)?
A) 29
B) 19
C) 34
D) 24
**Answer: D**
*Explanation:* f'(x)=12x^1; at x=2, value is 24.

**Q390.** [Probability] For homework practice, in a class, 19 girls and 10 boys; 6 girls play football. Given a randomly chosen student is a girl, probability she plays football is:
A) 55/114
B) 13/19
C) 6/19
D) 3/19
**Answer: C**
*Explanation:* Restrict to 19 girls: 6/19=6/19.

**Q391.** [Introduction to Calculus] Try this practice item: area under y=3x from x=0 to x=4 (above x-axis) is:
A) 49/2
B) 47/2
C) 24
D) -24
**Answer: C**
*Explanation:* Integral 0 to 4 of 3x dx = 3x^2/2 evaluated = 24.

**Q392.** [Foundations: Sets, Numbers, Algebra, Coordinate Geometry and Measurement] In social-science mathematics, what is log base 5 of 125?
A) -3
B) 4
C) 3
D) 8
**Answer: C**
*Explanation:* 5^3=125, so the logarithm is 3.

**Q393.** [Sequences and Series] A student asks: in arithmetic sequence 2, 7, 12, ..., which term equals 52?
A) term 16
B) term 10
C) term 12
D) term 11
**Answer: D**
*Explanation:* 52=2+(n-1)5 gives n=11.

**Q394.** [Matrices and Determinants] For homework practice, if A=[[1, 0], [2, -1]], entry (1,2) of transpose of A is:
A) 3
B) 2
C) 4
D) 7
**Answer: B**
*Explanation:* Transpose swaps rows and columns, so entry comes from A row 2, column 1: 2.

**Q395.** [Probability] A student asks: a bag has 7 red and 7 blue balls. Two balls drawn without replacement are both red with probability:
A) 31/78
B) 3/13
C) 10/13
D) 3/26
**Answer: B**
*Explanation:* P=7/14 x 6/13=3/13.

**Q396.** [Relations, Functions and Rational Functions] A student asks: if f(x) = 6x - 2, what is f(-1)?
A) -10
B) -3
C) -7
D) -8
**Answer: D**
*Explanation:* f(-1)=6(-1)-2=-8.

**Q397.** [Introduction to Calculus] For revision practice, if f(x)=4x^3 + 2x, second derivative f''(1) is:
A) 24
B) 22
C) 25
D) -24
**Answer: A**
*Explanation:* f'(x)=12x^2+2, f''(x)=24x, so f''(1)=24.

**Q398.** [Relations, Functions and Rational Functions] Try this practice item: if f(x) = 2x - 8, what is f(-5)?
A) -17
B) 18
C) -13
D) -18
**Answer: D**
*Explanation:* f(-5)=2(-5)-8=-18.

**Q399.** [Sequences and Series] In an exam-style question, sequence defined by a1=6, a(n)=2a(n-1)+1. Fourth term is:
A) 110
B) 60
C) 55
D) -55
**Answer: C**
*Explanation:* Terms: 6, 13, 27, 55.

**Q400.** [Mathematical Applications in Business] Saving 2,000 Birr at end of each month for 6 months, ignoring interest, total saved is:
A) 10,000 Birr
B) 12,000 Birr
C) 24,000 Birr
D) 14,000 Birr
**Answer: B**
*Explanation:* Total=2,000x6=12,000 Birr before interest.

**Q401.** [Introduction to Calculus] A student asks: cost of making x items is C(x)=3x^2+9x+600 Birr. Marginal cost at x=8 is:
A) 15 Birr
B) 57 Birr
C) 864 Birr
D) 66 Birr
**Answer: B**
*Explanation:* C'(x)=6x+9; at x=8, marginal cost=57 Birr per item.

**Q402.** [Relations, Functions and Rational Functions] For revision practice, The zero of f(x) = 2x + 8 is:
A) -4
B) -2
C) -3
D) 4
**Answer: A**
*Explanation:* Set 2x+8=0, so x=-4.

**Q403.** [Relations, Functions and Rational Functions] For revision practice, a town population of 10,000 grows by 10% each year. Population after 2 years is:
A) 22,000
B) 22,100
C) 12,000
D) 12,100
**Answer: D**
*Explanation:* Multiply by 1.1 each year: 10,000 x 1.1^2 = 12,100.

**Q404.** [Sequences and Series] In an exam-style question, infinite geometric series with first term 9 and ratio 1/4 has sum:
A) -12
B) 12
C) 23/2
D) 25/2
**Answer: B**
*Explanation:* |r|<1, so sum=9/(1-1/4)=12.

**Q405.** [Mathematical Applications in Business] For homework practice, simple interest on 20,000 Birr at 10% per year for 5 years is:
A) 30,000 Birr
B) 10,000 Birr
C) 12,000 Birr
D) 5,000 Birr
**Answer: B**
*Explanation:* I=Prt/100=20000x10x5/100=10,000 Birr.

**Q406.** [Foundations: Sets, Numbers, Algebra, Coordinate Geometry and Measurement] Try this practice item: The solutions of x^2 + 3x + 2 = 0 are:
A) x = -2 or x = -1
B) x = -2 or x = 1
C) x = 2 or x = -1
D) x = 2 or x = 1
**Answer: A**
*Explanation:* Factor as (x-(-2))(x-(-1))=0, so x=-2 or x=-1.

**Q407.** [Vectors and Transformations of the Plane] Magnitude of vector (18, 24) is:
A) 30
B) 60
C) 29
D) 35
**Answer: A**
*Explanation:* Magnitude = sqrt(18^2+24^2)=30.

**Q408.** [Relations, Functions and Rational Functions] In an exam-style question, if f(x) = 5x - 7, what is f(7)?
A) -28
B) 30
C) 28
D) 29
**Answer: C**
*Explanation:* f(7)=5(7)-7=28.

**Q409.** [Introduction to Calculus] A student asks: if f(x)=2x^3 - 1x, second derivative f''(1) is:
A) 24
B) 12
C) 13
D) -12
**Answer: B**
*Explanation:* f'(x)=6x^2-1, f''(x)=12x, so f''(1)=12.

**Q410.** [Sequences and Series] The arithmetic mean of 16 and 9 is:
A) -25/2
B) 12
C) 13
D) 25/2
**Answer: D**
*Explanation:* Average (a+b)/2 gives 25/2.

**Q411.** [Foundations: Sets, Numbers, Algebra, Coordinate Geometry and Measurement] If A = {4, 7, 16, 17} and B = {2, 6, 9, 18}, what is A minus B?
A) {2, 4, 6, 7, 9, 16, 17, 18}
B) {4, 7, 16, 17}
C) empty set
D) {2, 6, 9, 18}
**Answer: B**
*Explanation:* Apply the set operation element by element: the result is {4, 7, 16, 17}.

**Q412.** [Mathematical Applications in Business] Salesperson gets base 3,000 Birr plus 8% commission on sales of 80,000 Birr. Total pay is:
A) 9,400 Birr
B) 12,400 Birr
C) 6,400 Birr
D) 11,000 Birr
**Answer: A**
*Explanation:* Commission=6,400; total=3,000+that=9,400 Birr.

**Q413.** [Foundations: Sets, Numbers, Algebra, Coordinate Geometry and Measurement] If A = {1, 3, 7, 18} and B = {7, 8, 10, 18}, what is A minus B?
A) {8, 10}
B) {7, 18}
C) {1, 3}
D) {1, 3, 7, 8, 10, 18}
**Answer: C**
*Explanation:* Apply the set operation element by element: the result is {1, 3}.

**Q414.** [Relations, Functions and Rational Functions] A student asks: what is the domain of f(x) = 4/(x - (-5))?
A) all real x except -5
B) all real x except 5
C) x > -5
D) x >= -5
**Answer: A**
*Explanation:* Denominator cannot be zero: x-(-5) is not 0, so x is not -5.

**Q415.** [Sequences and Series] Try this practice item: geometric sequence starts 4, ratio 2. Term 5 is:
A) 74
B) 64
C) 54
D) 69
**Answer: B**
*Explanation:* a5=4 x 2^4=64.

**Q416.** [Matrices and Determinants] For revision practice, if A = [[3, -4], [0, 6]], what is entry a11?
A) 5
B) 6
C) 3
D) 1
**Answer: C**
*Explanation:* Row 1, column 1 of A is 3.

**Q417.** [Introduction to Linear Programming] Try this practice item: point (0,9) tested in constraint 2x+4y <= 11 is:
A) always optimal
B) a corner point for sure
C) feasible for this constraint
D) not feasible for this constraint
**Answer: D**
*Explanation:* 2x0+4x9=36, which is > 11, so not feasible for this constraint.

**Q418.** [Mathematical Applications in Business] Present value of 11,000 Birr due in 1 year(s) at 10% yearly discount is:
A) 10,100 Birr
B) 11,000 Birr
C) 1,000 Birr
D) 10,000 Birr
**Answer: D**
*Explanation:* PV=11000/(1.10)^1=10,000 Birr.

**Q419.** [Vectors and Transformations of the Plane] If u=(1, 2), what is -2u?
A) (-2, -4)
B) (-1, 0)
C) (2, -4)
D) (-4, -2)
**Answer: A**
*Explanation:* Multiply each component by -2: (-2, -4).

**Q420.** [Introduction to Calculus] In an exam-style question, if f(x)=1x^3 + 3x^2 - 2, f'(-2) is:
A) 0
B) 5
C) 10
D) 2
**Answer: A**
*Explanation:* f'(x)=3x^2 + 6x; substitute x=-2 gives 0.

**Q421.** [Introduction to Linear Programming] Try this practice item: minimise Z=2x+6y over corner points [(8, 9), (9, 4), (1, 7)]. Minimum Z is:
A) 52
B) 62
C) -42
D) 42
**Answer: D**
*Explanation:* Corner values are [70, 42, 44]; smallest is 42.

**Q422.** [Foundations: Sets, Numbers, Algebra, Coordinate Geometry and Measurement] The number sqrt(2) is best classified as a/an:
A) integer
B) rational number
C) irrational number
D) natural number
**Answer: C**
*Explanation:* sqrt(2) fits the definition of irrational number.

**Q423.** [Sequences and Series] Work this out: sequence defined by a1=5, a(n)=2a(n-1)+6. Fourth term is:
A) 84
B) 92
C) -82
D) 82
**Answer: D**
*Explanation:* Terms: 5, 16, 38, 82.

**Q424.** [Relations, Functions and Rational Functions] For revision practice, what is the domain of f(x) = sqrt(x - (-3))?
A) x >= -3
B) x > -3
C) x <= -3
D) all real x
**Answer: A**
*Explanation:* Inside a square root must be nonnegative: x-(-3)>=0, so x>=-3.

**Q425.** [Matrices and Determinants] A student asks: if A = [[1, -3], [6, 2]], what is entry a21?
A) 7
B) 11
C) 4
D) 6
**Answer: D**
*Explanation:* Row 2, column 1 of A is 6.

**Q426.** [Vectors and Transformations of the Plane] Reflection of point (5,8) in the x-axis is:
A) (5, 8)
B) (5, -8)
C) (8, 5)
D) (-5, -8)
**Answer: B**
*Explanation:* Reflection in x-axis sends (5,8) to (5, -8).

**Q427.** [Sequences and Series] For homework practice, sequence defined by a1=7, a(n)=3a(n-1)+1. Fourth term is:
A) 212
B) 207
C) 202
D) -202
**Answer: C**
*Explanation:* Terms: 7, 22, 67, 202.

**Q428.** [Vectors and Transformations of the Plane] For revision practice, midpoint of segment joining (-4, -7) and (-4, -3) is:
A) (-4, -5)
B) (-5, -4)
C) (-8, -10)
D) (-3, -5)
**Answer: A**
*Explanation:* Average coordinates: (-4, -5).

**Q429.** [Introduction to Linear Programming] Try this practice item: maximise Z=8x+7y over corner points [(0, 8), (7, 6), (8, 0), (0, 0)]. Maximum Z is:
A) 98
B) -98
C) 108
D) 103
**Answer: A**
*Explanation:* Corner values are [56, 98, 64, 0]; largest is 98.

**Q430.** [Introduction to Calculus] Work this out: if f(x)=4x^3 + 2x^2 + 2, f'(5) is:
A) 640
B) 320
C) 325
D) 330
**Answer: B**
*Explanation:* f'(x)=12x^2 + 4x; substitute x=5 gives 320.

**Q431.** [Vectors and Transformations of the Plane] For revision practice, if u=(5, 0) and v=(-1, -1), what is u+v?
A) (6, 1)
B) (4, -1)
C) (-1, 4)
D) (5, -1)
**Answer: B**
*Explanation:* Add components: (5+-1, 0+-1)=(4, -1).

**Q432.** [Foundations: Sets, Numbers, Algebra, Coordinate Geometry and Measurement] Dereje and a friend share 128 Birr in the ratio 9:7. How much does the first person get?
A) 119 Birr
B) 56 Birr
C) 72 Birr
D) 80 Birr
**Answer: C**
*Explanation:* There are 16 parts, each 8 Birr, so first share is 9 x 8 = 72 Birr.

**Q433.** [Matrices and Determinants] A student asks: The trace of [[4, -5], [2, 0]] is:
A) 4
B) 3
C) 2
D) 9
**Answer: A**
*Explanation:* Trace adds diagonal entries: 4+0=4.

**Q434.** [Foundations: Sets, Numbers, Algebra, Coordinate Geometry and Measurement] For revision practice, what is the distance between (-1,-2) and (14,34)?
A) 37
B) 44
C) 38
D) 39
**Answer: D**
*Explanation:* Distance = sqrt(15^2+36^2)=sqrt(1521)=39.

**Q435.** [Foundations: Sets, Numbers, Algebra, Coordinate Geometry and Measurement] A trapezium has parallel sides 3 cm and 14 cm, height 10 cm. Its area is:
A) 170 square units
B) -85 square units
C) 85 square units
D) 83 square units
**Answer: C**
*Explanation:* Area = (1/2)(3+14) x 10 = 85 square cm.

**Q436.** [Introduction to Calculus] A student asks: limit as x approaches 3 of (3x^2 - 4x - 2) is:
A) -13
B) 8
C) 13
D) 15
**Answer: C**
*Explanation:* Polynomial is continuous; substitute x=3 to get 13.

**Q437.** [Relations, Functions and Rational Functions] A student asks: The zero of f(x) = 3x + 3 is:
A) -3
B) -1
C) -2
D) 4
**Answer: B**
*Explanation:* Set 3x+3=0, so x=-1.

**Q438.** [Probability] A teacher asks: in a class, 9 girls and 18 boys; 3 girls play football. Given a randomly chosen student is a girl, probability she plays football is:
A) 1/3
B) 1/2
C) 2/3
D) 1/6
**Answer: A**
*Explanation:* Restrict to 9 girls: 3/9=1/3.

**Q439.** [Vectors and Transformations of the Plane] For revision practice, cosine of angle between u=(6,0) and v=(3,4) is:
A) 2/5
B) 23/30
C) 3/5
D) 3/10
**Answer: C**
*Explanation:* cos = (u dot v)/(|u||v|) = 18/(6x5)=3/5.

**Q440.** [Introduction to Calculus] Function f(x)=x^2 - 14x + 42 has critical point at x =
A) 7
B) 12
C) -7
D) 8
**Answer: A**
*Explanation:* f'(x)=2x-14=0 gives x=7.

**Q441.** [Sequences and Series] Infinite geometric series with ratio r=1 (first term nonzero):
A) always sums to zero
B) converges
C) has sum first term
D) diverges
**Answer: D**
*Explanation:* Convergence needs |r|<1; here |r|=1, so it diverges.

**Q442.** [Statistics] Five exam scores have mean 82. Four scores are [77, 93, 79, 76]. Fifth score is:
A) 85
B) 90
C) -85
D) 95
**Answer: A**
*Explanation:* Total needed=5x82=410; known sum=325; fifth=85.

**Q443.** [Mathematical Applications in Business] A trader buys for 500 Birr and sells for 650 Birr. Profit percent on cost is:
A) 45%
B) 60%
C) 30%
D) 20%
**Answer: C**
*Explanation:* Profit=150; 150/500x100=30%.

**Q444.** [Vectors and Transformations of the Plane] Try this practice item: a traveller goes from A(8, -2) to B(-6, 5) on a map grid. Displacement vector AB is:
A) (14, -7)
B) (7, -14)
C) (2, 3)
D) (-14, 7)
**Answer: D**
*Explanation:* AB = B-A = (-14, 7).

**Q445.** [Introduction to Linear Programming] In an exam-style question, a producer makes 4 units of A (profit 30 Birr each) and 8 units of B (profit 40 Birr each). Total profit is:
A) 400 Birr
B) 120 Birr
C) 470 Birr
D) 440 Birr
**Answer: D**
*Explanation:* Profit=30x4+40x8=440 Birr.

**Q446.** [Foundations: Sets, Numbers, Algebra, Coordinate Geometry and Measurement] A parallelogram has base 15 cm and vertical height 4 cm. Its area is:
A) 60 square units
B) 120 square units
C) 70 square units
D) 55 square units
**Answer: A**
*Explanation:* Area = base x height = 15 x 4 = 60 square cm.

**Q447.** [Sequences and Series] A teacher asks: sequence defined by a1=3, a(n)=2a(n-1)+5. Fourth term is:
A) -59
B) 61
C) 118
D) 59
**Answer: D**
*Explanation:* Terms: 3, 11, 27, 59.

**Q448.** [Relations, Functions and Rational Functions] For revision practice, if f(x) = 1x^2 + 4x + 6, what is f(3)?
A) 37
B) 25
C) -27
D) 27
**Answer: D**
*Explanation:* Substitute x=3: 1(3)^2 + 4(3) + 6 = 27.

**Q449.** [Matrices and Determinants] A student asks: if A=[[7, 0], [4, -5]] and B=[[3, -5], [-3, 5]], entry (2,2) of A+B is:
A) 0
B) 5
C) -1
D) -2
**Answer: A**
*Explanation:* Add matching entries: -5+(5)=0.

**Q450.** [Relations, Functions and Rational Functions] Work this out: if f(x) = 7x + 3, what is f(-1)?
A) -4
B) 1
C) -5
D) 4
**Answer: A**
*Explanation:* f(-1)=7(-1)+3=-4.

**Q451.** [Foundations: Sets, Numbers, Algebra, Coordinate Geometry and Measurement] Try this practice item: what is log base 3 of 243?
A) 5
B) 3
C) -5
D) 6
**Answer: A**
*Explanation:* 3^5=243, so the logarithm is 5.

**Q452.** [Relations, Functions and Rational Functions] The function f(x)=x^4-3x^2 is a/an:
A) constant function
B) neither even nor odd
C) even function
D) odd function
**Answer: C**
*Explanation:* Check f(-x): it equals f(x) for even, -f(x) for odd; here it gives even function.

**Q453.** [Matrices and Determinants] What is the determinant of [[-4, -3], [-4, 0]]?
A) -17
B) -12
C) -7
D) -14
**Answer: B**
*Explanation:* det = -4x0 - -3x-4 = -12.

**Q454.** [Introduction to Linear Programming] In an exam-style question, point (1,7) tested in constraint 4x+1y <= 30 is:
A) always optimal
B) feasible for this constraint
C) not feasible for this constraint
D) a corner point for sure
**Answer: B**
*Explanation:* 4x1+1x7=11, which is <= 30, so feasible for this constraint.

**Q455.** [Probability] If probability of rain tomorrow is 1/10, probability of no rain is:
A) 11/15
B) 9/20
C) 1/10
D) 9/10
**Answer: D**
*Explanation:* Complement = 1-1/10=9/10.

**Q456.** [Relations, Functions and Rational Functions] A student asks: what is the domain of f(x) = sqrt(x - (-4))?
A) x >= -4
B) all real x
C) x <= -4
D) x > -4
**Answer: A**
*Explanation:* Inside a square root must be nonnegative: x-(-4)>=0, so x>=-4.

**Q457.** [Sequences and Series] In a class test, sequence defined by a1=2, a(n)=4a(n-1)+6. Fourth term is:
A) 264
B) 254
C) -254
D) 252
**Answer: B**
*Explanation:* Terms: 2, 14, 62, 254.

**Q458.** [Vectors and Transformations of the Plane] In an exam-style question, a traveller goes from A(-3, 4) to B(-7, -5) on a map grid. Displacement vector AB is:
A) (-10, -1)
B) (-4, -9)
C) (4, 9)
D) (-9, -4)
**Answer: B**
*Explanation:* AB = B-A = (-4, -9).

**Q459.** [Mathematical Applications in Business] Saving 2,000 Birr at end of each month for 12 months, ignoring interest, total saved is:
A) 48,000 Birr
B) 24,000 Birr
C) 22,000 Birr
D) 26,000 Birr
**Answer: B**
*Explanation:* Total=2,000x12=24,000 Birr before interest.

**Q460.** [Introduction to Calculus] For revision practice, average rate of change of f(x)=3x^2 from x=3 to x=7 is:
A) 28
B) 25
C) -30
D) 30
**Answer: D**
*Explanation:* (3x7^2-3x3^2)/(7-3)=30.

**Q461.** [Vectors and Transformations of the Plane] A student asks: midpoint of segment joining (-7, 2) and (-1, -6) is:
A) (-4, -2)
B) (-3, -2)
C) (-8, -4)
D) (-2, -4)
**Answer: A**
*Explanation:* Average coordinates: (-4, -2).

**Q462.** [Statistics] Mean of daily sales in thousands of Birr [29, 30, 6, 23] is:
A) 20
B) 44
C) 22
D) 21
**Answer: C**
*Explanation:* Sum=88; divide by 4 gives 22.

**Q463.** [Statistics] Try this practice item: values [9, 7, 4] have frequencies [1, 1, 6]. Mean is:
A) 11/2
B) -5
C) 5
D) 9/2
**Answer: C**
*Explanation:* Mean = sum fx / sum f = 40/8 = 5.

**Q464.** [Matrices and Determinants] For matrices, matrix addition is possible only when matrices have:
A) square shape only
B) the same size
C) same entries
D) same determinant
**Answer: B**
*Explanation:* Standard matrix rule: the same size.

**Q465.** [Introduction to Calculus] In an exam-style question, area under y=2x from x=0 to x=4 (above x-axis) is:
A) 31/2
B) -16
C) 33/2
D) 16
**Answer: D**
*Explanation:* Integral 0 to 4 of 2x dx = 2x^2/2 evaluated = 16.

**Q466.** [Statistics] Population variance of data [11, 13, 15] is:
A) 3.6667
B) 5.3333
C) 1.6330
D) 2.6667
**Answer: D**
*Explanation:* Mean=13; squared deviations sum to 8; divide by 3 gives 2.6667.

**Q467.** [Introduction to Calculus] A student asks: average rate of change of f(x)=4x^2 from x=4 to x=7 is:
A) -44
B) 44
C) 54
D) 49
**Answer: B**
*Explanation:* (4x7^2-4x4^2)/(7-4)=44.

**Q468.** [Mathematical Applications in Business] Price changes from 2,000 Birr to 3,000 Birr. Percentage increase is:
A) 40%
B) 50%
C) 100%
D) 60%
**Answer: B**
*Explanation:* Change=1000; divide by original 2000 and x100 gives 50%.

**Q469.** [Introduction to Linear Programming] A workshop uses 4 hours for each chair x and 5 hours for each table y, with at most 100 hours. Constraint is:
A) 5x + 4y <= 100
B) 4x + 5y >= 100
C) 4x + 5y <= 100
D) 4x + 5y = 100 only
**Answer: C**
*Explanation:* Total hours 4x+5y cannot exceed 100: 4x + 5y <= 100.

**Q470.** [Vectors and Transformations of the Plane] A student asks: cosine of angle between u=(2,0) and v=(3,4) is:
A) 3/5
B) 2/5
C) 3/10
D) 23/30
**Answer: A**
*Explanation:* cos = (u dot v)/(|u||v|) = 6/(2x5)=3/5.

**Q471.** [Relations, Functions and Rational Functions] For revision practice, if f(x)=4x-4 and g(x)=5x+2, what is f(g(5))?
A) 103
B) 104
C) 105
D) 102
**Answer: B**
*Explanation:* g(5)=27; then f(27)=4(27)-4=104.

**Q472.** [Probability] In an exam-style question, how many ways can 2 different officers be chosen in order from 5 students?
A) 20
B) 30
C) 10
D) 40
**Answer: A**
*Explanation:* Permutation 5P2=20.

**Q473.** [Matrices and Determinants] If A=[[5, 0], [3, -1]], entry (2,2) of inverse of A is:
A) -1/2
B) 1
C) -3/2
D) -1
**Answer: D**
*Explanation:* det A=-5; adjugate entry there is 5, so inverse entry is 5/-5=-1.

**Q474.** [Mathematical Applications in Business] Cost price 400 Birr with 20% markup gives selling price:
A) 520 Birr
B) 480 Birr
C) 320 Birr
D) 80 Birr
**Answer: B**
*Explanation:* Selling=120% of 400=480 Birr.

**Q475.** [Vectors and Transformations of the Plane] Try this practice item: cosine of angle between u=(2,0) and v=(6,8) is:
A) 23/30
B) 3/10
C) 3/5
D) 2/5
**Answer: C**
*Explanation:* cos = (u dot v)/(|u||v|) = 12/(2x10)=3/5.

**Q476.** [Statistics] Try this practice item: data have mean 40 and standard deviation 10. Coefficient of variation is:
A) 50%
B) 25%
C) 20%
D) -25%
**Answer: B**
*Explanation:* CV = sd/mean x100 = 10/40x100=25%.

**Q477.** [Probability] For revision practice, how many committees of 3 can be formed from 6 students?
A) 20
B) 40
C) 25
D) 15
**Answer: A**
*Explanation:* Combination 6C3=20; order does not matter.

**Q478.** [Probability] A game pays 100 Birr with probability 1/4, otherwise 0. Expected payout is:
A) 25 Birr
B) 35 Birr
C) 50 Birr
D) 75 Birr
**Answer: A**
*Explanation:* Expected value=100 x 1/4=25 Birr.

**Q479.** [Matrices and Determinants] In a class test, if A=[[-2, 1], [-5, -5]], entry (2,1) of -2A is:
A) 16
B) 10
C) 12
D) -10
**Answer: B**
*Explanation:* Multiply entry by -2: -2 x -5 = 10.

**Q480.** [Probability] A game pays 200 Birr with probability 1/4, otherwise 0. Expected payout is:
A) 150 Birr
B) 60 Birr
C) 50 Birr
D) 100 Birr
**Answer: C**
*Explanation:* Expected value=200 x 1/4=50 Birr.

**Q481.** [Relations, Functions and Rational Functions] In a class test, for f(x) = (6x + 4)/(x - (3)), the vertical asymptote is:
A) y = 6
B) y = 3
C) x = -3
D) x = 3
**Answer: D**
*Explanation:* Denominator is zero at x=3, giving vertical asymptote x=3.

**Q482.** [Matrices and Determinants] For revision practice, if A=[[7, 6], [-2, 7]], entry (2,2) of 2A is:
A) 14
B) 16
C) 12
D) 28
**Answer: A**
*Explanation:* Multiply entry by 2: 2 x 7 = 14.

**Q483.** [Introduction to Calculus] For homework practice, if f(x)=5x^2, what is f'(-2)?
A) -15
B) -20
C) -40
D) -10
**Answer: B**
*Explanation:* f'(x)=10x^1; at x=-2, value is -20.

**Q484.** [Relations, Functions and Rational Functions] A student asks: a town population of 10,000 grows by 20% each year. Population after 2 years is:
A) 24,400
B) 14,000
C) 24,000
D) 14,400
**Answer: D**
*Explanation:* Multiply by 1.2 each year: 10,000 x 1.2^2 = 14,400.

**Q485.** [Matrices and Determinants] A student asks: if A=[[-2, 2], [2, -1]] and B=[[-1, 8], [7, 2]], entry (1,2) of AB is:
A) -12
B) -7
C) -24
D) -10
**Answer: A**
*Explanation:* Row 1 of A dot column 2 of B: -2x8+2x2=-12.

**Q486.** [Matrices and Determinants] In a class test, if A=[[8, 2], [-2, -1]], entry (1,2) of inverse of A is:
A) 1/4
B) 2/3
C) 1/2
D) 1/3
**Answer: C**
*Explanation:* det A=-4; adjugate entry there is -2, so inverse entry is -2/-4=1/2.

**Q487.** [Matrices and Determinants] What is the determinant of [[6, 4], [6, 1]]?
A) -36
B) -16
C) -13
D) -18
**Answer: D**
*Explanation:* det = 6x1 - 4x6 = -18.

**Q488.** [Sequences and Series] Work this out: infinite geometric series with first term 6 and ratio 1/3 has sum:
A) -9
B) 17/2
C) 19/2
D) 9
**Answer: D**
*Explanation:* |r|<1, so sum=6/(1-1/3)=9.

**Q489.** [Mathematical Applications in Business] For homework practice, revenue R=80x, cost C=15x+2000. Profit when x=64 units is:
A) 1,200 Birr
B) 4,160 Birr
C) 2,160 Birr
D) 5,120 Birr
**Answer: C**
*Explanation:* Profit=(80-15)x64-2000=2,160 Birr.

**Q490.** [Probability] Work this out: how many ways can 2 different officers be chosen in order from 8 students?
A) 112
B) 56
C) 76
D) 66
**Answer: B**
*Explanation:* Permutation 8P2=56.

**Q491.** [Probability] A student asks: how many committees of 3 can be formed from 11 students?
A) 175
B) 170
C) 185
D) 165
**Answer: D**
*Explanation:* Combination 11C3=165; order does not matter.

**Q492.** [Introduction to Calculus] A student asks: limit as x approaches -6 of (x^2 + 10x + 24)/(x - (-6)) is:
A) -10
B) -11
C) -8
D) -9
**Answer: A**
*Explanation:* Numerator factors as (x-(-6))(x-(-4)); cancel and substitute x=-6: -6+-4=-10.

**Q493.** [Statistics] In a pie chart of 40 students, 37 choose History. Sector angle for History is:
A) 333 degrees
B) 370 degrees
C) 363 degrees
D) 303 degrees
**Answer: A**
*Explanation:* Angle = 37/40 x 360 = 333 degrees.

**Q494.** [Matrices and Determinants] Solve 2x+2y=4 and 3x-3y=12. What is y?
A) -3
B) -2
C) -1
D) 0
**Answer: C**
*Explanation:* Solving the system (for example by elimination or Cramer rule) gives x=3, y=-1, so y=-1.

**Q495.** [Statistics] A student asks: population standard deviation of data [12, 6, 12, 6] is:
A) 3
B) 4
C) -3
D) 1
**Answer: A**
*Explanation:* Mean=9, variance=9, so standard deviation=sqrt(9)=3.

**Q496.** [Introduction to Calculus] Try this practice item: limit as x approaches 2 of (2x^2 + 1x + 4) is:
A) 16
B) 9
C) 14
D) 12
**Answer: C**
*Explanation:* Polynomial is continuous; substitute x=2 to get 14.

**Q497.** [Probability] A fair coin is tossed 3 times. Probability of all heads is:
A) 1/8
B) 7/24
C) 7/8
D) 1/16
**Answer: A**
*Explanation:* (1/2)^3=1/8.

**Q498.** [Introduction to Calculus] Try this practice item: cost of making x items is C(x)=2x^2+32x+611 Birr. Marginal cost at x=8 is:
A) 64 Birr
B) 96 Birr
C) 36 Birr
D) 995 Birr
**Answer: A**
*Explanation:* C'(x)=4x+32; at x=8, marginal cost=64 Birr per item.

**Q499.** [Vectors and Transformations of the Plane] Work this out: a traveller goes from A(6, 8) to B(2, -3) on a map grid. Displacement vector AB is:
A) (-11, -4)
B) (8, 5)
C) (-4, -11)
D) (4, 11)
**Answer: C**
*Explanation:* AB = B-A = (-4, -11).

**Q500.** [Sequences and Series] For revision practice, sequence defined by a1=5, a(n)=2a(n-1)+2. Fourth term is:
A) -54
B) 54
C) 49
D) 59
**Answer: B**
*Explanation:* Terms: 5, 12, 26, 54.

**Q501.** [Mathematical Applications in Business] Fixed cost 10,000 Birr, selling price 100 Birr, variable cost 50 Birr per unit. Break even quantity is:
A) 200 units
B) 205 units
C) 195 units
D) 400 units
**Answer: A**
*Explanation:* Contribution per unit=50; break even=10000/50=200 units.

**Q502.** [Mathematical Applications in Business] Saving 500 Birr at end of each month for 18 months, ignoring interest, total saved is:
A) 8,500 Birr
B) 9,500 Birr
C) 18,000 Birr
D) 9,000 Birr
**Answer: D**
*Explanation:* Total=500x18=9,000 Birr before interest.

**Q503.** [Introduction to Calculus] In an exam-style question, limit as x approaches 3 of (4x^2 + 3x + 7) is:
A) 52
B) 50
C) 54
D) 104
**Answer: A**
*Explanation:* Polynomial is continuous; substitute x=3 to get 52.

**Q504.** [Vectors and Transformations of the Plane] Try this practice item: midpoint of segment joining (6, -2) and (-8, 8) is:
A) (0, 3)
B) (-2, 6)
C) (-1, 3)
D) (3, -1)
**Answer: C**
*Explanation:* Average coordinates: (-1, 3).

**Q505.** [Mathematical Applications in Business] A teacher asks: simple interest on 20,000 Birr at 5% per year for 4 years is:
A) 6,000 Birr
B) 4,000 Birr
C) 24,000 Birr
D) 2,000 Birr
**Answer: B**
*Explanation:* I=Prt/100=20000x5x4/100=4,000 Birr.

**Q506.** [Vectors and Transformations of the Plane] A student asks: point (7,-5) rotated 90 degrees anticlockwise about origin becomes:
A) (7, -5)
B) (-7, 5)
C) (5, 7)
D) (-5, -7)
**Answer: C**
*Explanation:* Rotation rule for 90 degrees gives (5, 7).

**Q507.** [Matrices and Determinants] A teacher asks: if A=[[2, 6], [5, -5]], entry (2,2) of transpose of A is:
A) -3
B) -5
C) 0
D) -7
**Answer: B**
*Explanation:* Transpose swaps rows and columns, so entry comes from A row 2, column 2: -5.

**Q508.** [Relations, Functions and Rational Functions] A student asks: if f(x)=2x+1 and g(x)=2x+3, what is f(g(-1))?
A) 2
B) 3
C) 1
D) 8
**Answer: B**
*Explanation:* g(-1)=1; then f(1)=2(1)+1=3.

**Q509.** [Statistics] For revision practice, median of data [5, 26, 35, 20, 2, 27] is:
A) 18
B) 23
C) 28
D) 46
**Answer: B**
*Explanation:* Ordered [2, 5, 20, 26, 27, 35]; median is average of 20 and 26 = 23.

**Q510.** [Matrices and Determinants] A student asks: what is determinant of [[-1, 4, -1], [0, -3, 4], [0, 0, 3]]?
A) 4
B) -9
C) 29
D) 9
**Answer: D**
*Explanation:* Upper triangular determinant is product of diagonal: -1x-3x3=9.

**Q511.** [Introduction to Calculus] Work this out: limit as x approaches 5 of (4x^2 + 4x - 2) is:
A) 116
B) 118
C) 120
D) 128
**Answer: B**
*Explanation:* Polynomial is continuous; substitute x=5 to get 118.

**Q512.** [Introduction to Calculus] For homework practice, limit as x approaches -3 of (3x^2 + 1x + 5) is:
A) 34
B) 29
C) 24
D) -29
**Answer: B**
*Explanation:* Polynomial is continuous; substitute x=-3 to get 29.

**Q513.** [Probability] What is 5! ?
A) 130
B) 110
C) 170
D) 120
**Answer: D**
*Explanation:* 5! = 5 x 4 x 3 x 2 x 1 = 120.

**Q514.** [Mathematical Applications in Business] Price changes from 400 Birr to 200 Birr. Percentage decrease is:
A) 65%
B) 40%
C) 50%
D) -50%
**Answer: C**
*Explanation:* Change=200; divide by original 400 and x100 gives 50%.

**Q515.** [Foundations: Sets, Numbers, Algebra, Coordinate Geometry and Measurement] In an exam-style question, The solutions of x^2 - 12x + 32 = 0 are:
A) x = 4 or x = -8
B) x = -4 or x = -8
C) x = 4 or x = 8
D) x = -4 or x = 8
**Answer: C**
*Explanation:* Factor as (x-(4))(x-(8))=0, so x=4 or x=8.

**Q516.** [Relations, Functions and Rational Functions] Try this practice item: what is the domain of f(x) = 3/(x - (-1))?
A) x >= -1
B) all real x except -1
C) x > -1
D) all real x except 1
**Answer: B**
*Explanation:* Denominator cannot be zero: x-(-1) is not 0, so x is not -1.

**Q517.** [Probability] For revision practice, mutually exclusive events A and B have P(A)=5/10, P(B)=4/10. P(A or B) is:
A) 9/10
B) 11/15
C) 9/20
D) 1/10
**Answer: A**
*Explanation:* Add because mutually exclusive: 5/10+4/10=9/10.

**Q518.** [Matrices and Determinants] Try this practice item: if A=[[2, -5], [-4, 7]] and B=[[6, 6], [-3, 0]], entry (1,1) of AB is:
A) 25
B) 32
C) 27
D) 22
**Answer: C**
*Explanation:* Row 1 of A dot column 1 of B: 2x6+-5x-3=27.

**Q519.** [Introduction to Linear Programming] In linear programming, optimum of a bounded feasible region occurs at:
A) a corner point
B) centre only
C) origin always
D) any infeasible point
**Answer: A**
*Explanation:* Linear programming rule: a corner point.

**Q520.** [Statistics] Try this practice item: population standard deviation of data [9, 9, 13, 13] is:
A) 2
B) 1
C) 4
D) 3
**Answer: A**
*Explanation:* Mean=11, variance=4, so standard deviation=sqrt(4)=2.

**Q521.** [Mathematical Applications in Business] A trader buys for 1,000 Birr and sells for 1,300 Birr. Profit percent on cost is:
A) 20%
B) 45%
C) 30%
D) 60%
**Answer: C**
*Explanation:* Profit=300; 300/1000x100=30%.

**Q522.** [Vectors and Transformations of the Plane] A student asks: if u=(-1, -3) and v=(2, 2), what is u+v?
A) (2, -1)
B) (1, -1)
C) (-1, 1)
D) (-3, -5)
**Answer: B**
*Explanation:* Add components: (-1+2, -3+2)=(1, -1).

**Q523.** [Statistics] Frehiwot scores 83 with weight 3 and 83 with weight 1. Weighted mean is:
A) 83
B) -83
C) 165/2
D) 167/2
**Answer: A**
*Explanation:* Weighted mean=(3x83+1x83)/(3+1)=83.

**Q524.** [Statistics] Population variance of data [8, 10, 12] is:
A) 3.6667
B) 2.6667
C) 1.6330
D) 5.3333
**Answer: B**
*Explanation:* Mean=10; squared deviations sum to 8; divide by 3 gives 2.6667.

**Q525.** [Mathematical Applications in Business] An item marked 400 Birr gets 20% discount. Sale price is:
A) 320 Birr
B) 80 Birr
C) 360 Birr
D) 432 Birr
**Answer: A**
*Explanation:* Pay 80% of 400: 320 Birr.

**Q526.** [Probability] A student asks: mutually exclusive events A and B have P(A)=3/12, P(B)=2/12. P(A or B) is:
A) 5/24
B) 5/12
C) 7/12
D) 1/4
**Answer: B**
*Explanation:* Add because mutually exclusive: 3/12+2/12=5/12.

**Q527.** [Vectors and Transformations of the Plane] In an exam-style question, midpoint of segment joining (3, 7) and (3, -7) is:
A) (3, 0)
B) (4, 0)
C) (0, 3)
D) (6, 0)
**Answer: A**
*Explanation:* Average coordinates: (3, 0).

**Q528.** [Introduction to Linear Programming] Work this out: point (1,10) tested in constraint 1x+1y <= 26 is:
A) feasible for this constraint
B) always optimal
C) a corner point for sure
D) not feasible for this constraint
**Answer: A**
*Explanation:* 1x1+1x10=11, which is <= 26, so feasible for this constraint.

**Q529.** [Sequences and Series] In an exam-style question, geometric sequence starts 1, ratio 3. Term 7 is:
A) 729
B) 724
C) -729
D) 734
**Answer: A**
*Explanation:* a7=1 x 3^6=729.

**Q530.** [Probability] In a class test, in a class, 15 girls and 11 boys; 6 girls play football. Given a randomly chosen student is a girl, probability she plays football is:
A) 3/5
B) 17/30
C) 1/5
D) 2/5
**Answer: D**
*Explanation:* Restrict to 15 girls: 6/15=2/5.

**Q531.** [Foundations: Sets, Numbers, Algebra, Coordinate Geometry and Measurement] A student asks: what is the distance between (3,0) and (11,15)?
A) 17
B) 16
C) 15
D) 19
**Answer: A**
*Explanation:* Distance = sqrt(8^2+15^2)=sqrt(289)=17.

**Q532.** [Vectors and Transformations of the Plane] For revision practice, if u=(3, -8) and v=(4, -5), what is u dot v?
A) 104
B) 52
C) 54
D) 57
**Answer: B**
*Explanation:* Dot = 3x4+-8x-5=52.

**Q533.** [Introduction to Linear Programming] Work this out: a producer makes 7 units of A (profit 50 Birr each) and 10 units of B (profit 70 Birr each). Total profit is:
A) 980 Birr
B) 1,100 Birr
C) 1,050 Birr
D) 350 Birr
**Answer: C**
*Explanation:* Profit=50x7+70x10=1,050 Birr.

**Q534.** [Vectors and Transformations of the Plane] Try this practice item: point (3,6) is translated by vector (0,6). Image is:
A) (12, 3)
B) (3, 12)
C) (3, 0)
D) (9, 6)
**Answer: B**
*Explanation:* Add translation: (3+0, 6+6)=(3, 12).

**Q535.** [Foundations: Sets, Numbers, Algebra, Coordinate Geometry and Measurement] For revision practice, simplify sqrt(320).
A) 5sqrt(8)
B) 64sqrt(5)
C) sqrt(40)
D) 8sqrt(5)
**Answer: D**
*Explanation:* 320=64 x 5, so sqrt(320)=8sqrt(5).

**Q536.** [Matrices and Determinants] Try this practice item: The trace of [[8, 0], [1, 2]] is:
A) 12
B) 20
C) 8
D) 10
**Answer: D**
*Explanation:* Trace adds diagonal entries: 8+2=10.

**Q537.** [Sequences and Series] What is sum of k for k=1 to 27?
A) -378
B) 383
C) 398
D) 378
**Answer: D**
*Explanation:* n(n+1)/2=27x28/2=378.

**Q538.** [Mathematical Applications in Business] Price before VAT is 2,000 Birr. With 15% VAT, total price is:
A) 2,300 Birr
B) 2,500 Birr
C) 1,700 Birr
D) 300 Birr
**Answer: A**
*Explanation:* Total=115% of 2000=2,300 Birr.

**Q539.** [Statistics] A student asks: median of data [4, 59, 58, 18, 31, 3, 5] is:
A) 36
B) 20
C) 16
D) 18
**Answer: D**
*Explanation:* Ordered data [3, 4, 5, 18, 31, 58, 59]; middle value is 18.

**Q540.** [Relations, Functions and Rational Functions] Try this practice item: a town population of 2,000 grows by 50% each year. Population after 2 years is:
A) 4,000
B) 6,500
C) 6,000
D) 4,500
**Answer: D**
*Explanation:* Multiply by 1.5 each year: 2,000 x 1.5^2 = 4,500.

**Q541.** [Probability] For revision practice, a bag has 5 red and 3 blue pens. Probability of choosing red is:
A) 5/16
B) 19/24
C) 5/8
D) 3/8
**Answer: C**
*Explanation:* Favourable/total = 5/(5+3)=5/8.

**Q542.** [Introduction to Calculus] For homework practice, if f(x)=3x^3 - 6x^2 + 0, f'(1) is:
A) -1
B) -3
C) -6
D) 3
**Answer: B**
*Explanation:* f'(x)=9x^2 - 12x; substitute x=1 gives -3.

**Q543.** [Mathematical Applications in Business] A teacher asks: revenue R=50x, cost C=25x+2000. Profit when x=64 units is:
A) -400 Birr
B) -2,000 Birr
C) 1,600 Birr
D) 3,200 Birr
**Answer: A**
*Explanation:* Profit=(50-25)x64-2000=-400 Birr.

**Q544.** [Probability] Try this practice item: mutually exclusive events A and B have P(A)=4/10, P(B)=3/10. P(A or B) is:
A) 13/15
B) 7/10
C) 3/10
D) 7/20
**Answer: B**
*Explanation:* Add because mutually exclusive: 4/10+3/10=7/10.

**Q545.** [Introduction to Linear Programming] Which point satisfies y <= x + 7?
A) (0,12)
B) (0,6)
C) (0,9)
D) (-10,0)
**Answer: B**
*Explanation:* Test (0,6): 6 <= 0+7, true; others fail.

**Q546.** [Matrices and Determinants] In an exam-style question, for what x is [[6, 18], [6, x]] singular?
A) 18
B) 20
C) 13
D) 16
**Answer: A**
*Explanation:* Singular means determinant 0: 6x-18x6=0, so x=18.

**Q547.** [Relations, Functions and Rational Functions] Try this practice item: if f(x) = 2x - 8, what is f inverse of x?
A) (x + 8)/2
B) x/2 - 8
C) 2x + 8
D) (x - 8)/2
**Answer: A**
*Explanation:* Set y=2x-8, swap and solve: inverse is (x + 8)/2.

**Q548.** [Sequences and Series] In an exam-style question, sum of first 10 terms of arithmetic sequence with first term 6 and difference 5 is:
A) 570
B) 295
C) 285
D) -285
**Answer: C**
*Explanation:* S10=10/2[2x6+9x5]=285.

**Q549.** [Matrices and Determinants] For revision practice, if A=[[8, 7], [-4, 0]], entry (2,2) of inverse of A is:
A) 19/42
B) 5/7
C) 2/7
D) 1/7
**Answer: C**
*Explanation:* det A=28; adjugate entry there is 8, so inverse entry is 8/28=2/7.

**Q550.** [Relations, Functions and Rational Functions] For revision practice, for f(x) = (3x + 6)/(x - (-6)), the vertical asymptote is:
A) x = 6
B) x = -6
C) y = 3
D) y = -6
**Answer: B**
*Explanation:* Denominator is zero at x=-6, giving vertical asymptote x=-6.

**Q551.** [Probability] A fair die is rolled once. Probability of rolling an odd number is:
A) 1/4
B) 1/2
C) 1/3
D) 2/3
**Answer: B**
*Explanation:* Count favourable faces out of 6: probability 1/2.

**Q552.** [Probability] What is 6! ?
A) -720
B) 720
C) 820
D) 1440
**Answer: B**
*Explanation:* 6! = 6 x 5 x 4 x 3 x 2 x 1 = 720.

**Q553.** [Sequences and Series] Infinite geometric series with ratio r=3/2 (first term nonzero):
A) converges
B) always sums to zero
C) has sum first term
D) diverges
**Answer: D**
*Explanation:* Convergence needs |r|<1; here |r|=3/2, so it diverges.

**Q554.** [Relations, Functions and Rational Functions] A teacher asks: if f(x) = 4x + 7, what is f(4)?
A) 25
B) 23
C) 22
D) 46
**Answer: B**
*Explanation:* f(4)=4(4)+7=23.

**Q555.** [Mathematical Applications in Business] Cost price 1,000 Birr with 40% markup gives selling price:
A) 400 Birr
B) 600 Birr
C) 1,500 Birr
D) 1,400 Birr
**Answer: D**
*Explanation:* Selling=140% of 1000=1,400 Birr.

**Q556.** [Vectors and Transformations of the Plane] In an exam-style question, cosine of angle between u=(4,0) and v=(3,4) is:
A) 3/5
B) 3/10
C) 2/5
D) 23/30
**Answer: A**
*Explanation:* cos = (u dot v)/(|u||v|) = 12/(4x5)=3/5.

**Q557.** [Statistics] Try this practice item: mode of data [20, 10, 19, 10, 7, 6, 10] is:
A) 11
B) 10
C) 7
D) 19
**Answer: B**
*Explanation:* 10 occurs most often (3 times), so mode is 10.

**Q558.** [Sequences and Series] Work this out: sum of first 20 terms of arithmetic sequence with first term 12 and difference 2 is:
A) 630
B) 620
C) 1240
D) 640
**Answer: B**
*Explanation:* S20=20/2[2x12+19x2]=620.

**Q559.** [Vectors and Transformations of the Plane] Point (6,7) enlarged from origin with scale factor 2 becomes:
A) (8, 9)
B) (-12, 14)
C) (12, 14)
D) (14, 12)
**Answer: C**
*Explanation:* Multiply coordinates by 2: (12, 14).

**Q560.** [Vectors and Transformations of the Plane] Try this practice item: vectors (2, 4) and (x, 8) are parallel. What is x?
A) -4
B) 5
C) 4
D) 8
**Answer: C**
*Explanation:* Second vector is 2 times first in y, so x=2x2=4.

**Q561.** [Matrices and Determinants] Try this practice item: if A=[[4, 8], [3, 5]] and B=[[-2, 6], [6, 5]], entry (1,2) of A+B is:
A) 28
B) 19
C) 15
D) 14
**Answer: D**
*Explanation:* Add matching entries: 8+(6)=14.

**Q562.** [Relations, Functions and Rational Functions] Try this practice item: if f(x)=2x+2 and g(x)=4x-1, what is f(g(2))?
A) 32
B) 16
C) 15
D) 21
**Answer: B**
*Explanation:* g(2)=7; then f(7)=2(7)+2=16.

**Q563.** [Matrices and Determinants] Try this practice item: what is determinant of [[3, 0, 5], [0, 0, 0], [0, 0, 5]]?
A) 20
B) 10
C) 0
D) -5
**Answer: C**
*Explanation:* Upper triangular determinant is product of diagonal: 3x0x5=0.

**Q564.** [Introduction to Calculus] Function f(x)=(x-(-1))^2 is increasing when:
A) x > -1
B) x < -1
C) x > 1
D) all real x
**Answer: A**
*Explanation:* Parabola vertex at x=-1; to its right function increases.

**Q565.** [Introduction to Linear Programming] In an exam-style question, maximise Z=8x+2y over corner points [(0, 5), (5, 8), (10, 0), (0, 0)]. Maximum Z is:
A) -80
B) 85
C) 80
D) 75
**Answer: C**
*Explanation:* Corner values are [10, 56, 80, 0]; largest is 80.

**Q566.** [Sequences and Series] Try this practice item: in arithmetic sequence 7, 14, 21, ..., which term equals 91?
A) term 14
B) term 18
C) term 13
D) term 12
**Answer: C**
*Explanation:* 91=7+(n-1)7 gives n=13.

**Q567.** [Statistics] In an exam-style question, mode of data [25, 9, 15, 15, 27, 22, 15] is:
A) 9
B) 16
C) 15
D) 25
**Answer: C**
*Explanation:* 15 occurs most often (3 times), so mode is 15.

**Q568.** [Relations, Functions and Rational Functions] Try this practice item: The zero of f(x) = 6x + 36 is:
A) -6
B) -8
C) -12
D) -1
**Answer: A**
*Explanation:* Set 6x+36=0, so x=-6.

**Q569.** [Mathematical Applications in Business] A trader buys for 800 Birr and sells for 1,200 Birr. Profit percent on cost is:
A) 50%
B) 60%
C) 65%
D) 55%
**Answer: A**
*Explanation:* Profit=400; 400/800x100=50%.

**Q570.** [Statistics] In an exam-style question, population standard deviation of data [5, 11, 5, 11] is:
A) 2
B) 5
C) 6
D) 3
**Answer: D**
*Explanation:* Mean=8, variance=9, so standard deviation=sqrt(9)=3.

**Q571.** [Foundations: Sets, Numbers, Algebra, Coordinate Geometry and Measurement] In an exam-style question, solve 2^(x+3) = 32.
A) 2
B) 3
C) 4
D) 7
**Answer: A**
*Explanation:* Equal bases give x+3=5, so x=2.

**Q572.** [Probability] A student asks: a bag has 2 red and 4 blue pens. Probability of choosing red is:
A) 1/2
B) 2/3
C) 1/6
D) 1/3
**Answer: D**
*Explanation:* Favourable/total = 2/(2+4)=1/3.

**Q573.** [Probability] Try this practice item: a bag has 3 red and 2 blue balls. Two balls drawn without replacement are both red with probability:
A) 7/10
B) 3/10
C) 3/20
D) 7/15
**Answer: B**
*Explanation:* P=3/5 x 2/4=3/10.

**Q574.** [Statistics] In statistics, in a histogram, bar height usually shows:
A) cumulative angle
B) class midpoint only
C) range
D) frequency
**Answer: D**
*Explanation:* Correct choice: frequency.

**Q575.** [Statistics] Range of data [81, 54, 30, 11, 47, 56] is:
A) -70
B) 68
C) 70
D) 80
**Answer: C**
*Explanation:* Range = maximum-minimum = 81-11=70.

**Q576.** [Statistics] Work this out: mode of data [7, 7, 7, 4, 18, 6, 19] is:
A) 8
B) 7
C) 18
D) 6
**Answer: B**
*Explanation:* 7 occurs most often (3 times), so mode is 7.

**Q577.** [Statistics] Try this practice item: a distribution has mean 22, median 27, mode 32. It is most likely:
A) positively skewed
B) negatively skewed
C) approximately symmetric
D) bimodal for sure
**Answer: B**
*Explanation:* Compare mean, median, mode order: distribution is negatively skewed.

**Q578.** [Statistics] Tigist scores 79 with weight 1 and 78 with weight 2. Weighted mean is:
A) 473/6
B) -235/3
C) 235/3
D) 467/6
**Answer: C**
*Explanation:* Weighted mean=(1x79+2x78)/(1+2)=235/3.

**Q579.** [Introduction to Calculus] Try this practice item: average rate of change of f(x)=4x^2 from x=0 to x=5 is:
A) 30
B) 40
C) 18
D) 20
**Answer: D**
*Explanation:* (4x5^2-4x0^2)/(5-0)=20.

**Q580.** [Probability] In an exam-style question, mutually exclusive events A and B have P(A)=2/20, P(B)=5/20. P(A or B) is:
A) 13/20
B) 7/20
C) 31/60
D) 7/40
**Answer: B**
*Explanation:* Add because mutually exclusive: 2/20+5/20=7/20.

**Q581.** [Introduction to Calculus] A student asks: limit as x approaches infinity of (7x+2)/(5x-9) is:
A) 19/10
B) 7/5
C) 9/10
D) -7/5
**Answer: B**
*Explanation:* Divide by x; leading coefficient ratio is 7/5=7/5.

**Q582.** [Sequences and Series] For homework practice, infinite geometric series with first term 9 and ratio 1/3 has sum:
A) 14
B) -27/2
C) 27/2
D) 13
**Answer: C**
*Explanation:* |r|<1, so sum=9/(1-1/3)=27/2.

**Q583.** [Sequences and Series] Sum of first 4 terms of geometric sequence 7, 14, 28, ... is:
A) 105
B) 115
C) 110
D) 210
**Answer: A**
*Explanation:* S4=7(2^4-1)/(2-1)=105.

**Q584.** [Probability] Two independent events have probabilities 1/2 and 1/3. Probability both happen is:
A) 1/12
B) 1/6
C) 1/3
D) 5/6
**Answer: B**
*Explanation:* Multiply: 1/2 x 1/3 = 1/6.

**Q585.** [Statistics] Mean of bus waiting times in minutes [29, 3, 22, 22] is:
A) 24
B) 18
C) 38
D) 19
**Answer: D**
*Explanation:* Sum=76; divide by 4 gives 19.

**Q586.** [Relations, Functions and Rational Functions] In an exam-style question, The zero of f(x) = 3x + 9 is:
A) -4
B) -3
C) -6
D) -5
**Answer: B**
*Explanation:* Set 3x+9=0, so x=-3.

**Q587.** [Statistics] In an exam-style question, a distribution has mean 23, median 28, mode 33. It is most likely:
A) approximately symmetric
B) negatively skewed
C) bimodal for sure
D) positively skewed
**Answer: B**
*Explanation:* Compare mean, median, mode order: distribution is negatively skewed.

**Q588.** [Sequences and Series] In an exam-style question, in arithmetic sequence 2, 8, 14, ..., which term equals 44?
A) term 7
B) term 8
C) term 9
D) term 13
**Answer: B**
*Explanation:* 44=2+(n-1)6 gives n=8.

**Q589.** [Introduction to Calculus] In an exam-style question, average rate of change of f(x)=2x^2 from x=1 to x=5 is:
A) 12
B) 17
C) -12
D) 22
**Answer: A**
*Explanation:* (2x5^2-2x1^2)/(5-1)=12.

**Q590.** [Foundations: Sets, Numbers, Algebra, Coordinate Geometry and Measurement] A student asks: simplify sqrt(245).
A) 49sqrt(5)
B) 7sqrt(5)
C) 5sqrt(7)
D) sqrt(35)
**Answer: B**
*Explanation:* 245=49 x 5, so sqrt(245)=7sqrt(5).

**Q591.** [Introduction to Calculus] Integral from 0 to 3 of 4x^2 dx equals:
A) 73/2
B) 36
C) -36
D) 71/2
**Answer: B**
*Explanation:* Antiderivative 4x^3/3; evaluate 0 to 3: 36.

**Q592.** [Introduction to Linear Programming] Try this practice item: objective Z=8x+5y at corner point (5,3) equals:
A) 75
B) -55
C) 60
D) 55
**Answer: D**
*Explanation:* Z=8x5+5x3=55.

**Q593.** [Statistics] For homework practice, class frequencies are [9, 4, 11, 3]. Cumulative frequency up to class 4 is:
A) 37
B) 54
C) 27
D) 29
**Answer: C**
*Explanation:* Add first 4 frequencies: 9+4+11+3=27.

**Q594.** [Foundations: Sets, Numbers, Algebra, Coordinate Geometry and Measurement] Try this practice item: simplify sqrt(1575).
A) sqrt(105)
B) 7sqrt(15)
C) 15sqrt(7)
D) 225sqrt(7)
**Answer: C**
*Explanation:* 1575=225 x 7, so sqrt(1575)=15sqrt(7).

**Q595.** [Mathematical Applications in Business] In a class test, simple interest on 2,000 Birr at 5% per year for 4 years is:
A) 2,400 Birr
B) 400 Birr
C) 600 Birr
D) 200 Birr
**Answer: B**
*Explanation:* I=Prt/100=2000x5x4/100=400 Birr.

**Q596.** [Statistics] Mean of rainfall in mm [30, 11, 19, 26, 24] is:
A) 21
B) 20
C) 22
D) 24
**Answer: C**
*Explanation:* Sum=110; divide by 5 gives 22.

**Q597.** [Relations, Functions and Rational Functions] Try this practice item: The horizontal asymptote of f(x)=(8x-1)/(7x+7) is:
A) x = 8/7
B) y = 15
C) y = 7/8
D) y = 8/7
**Answer: D**
*Explanation:* Degrees are equal, so ratio of leading coefficients is 8/7=8/7.

**Q598.** [Mathematical Applications in Business] Salesperson gets base 5,000 Birr plus 8% commission on sales of 20,000 Birr. Total pay is:
A) 7,000 Birr
B) 11,600 Birr
C) 6,600 Birr
D) 1,600 Birr
**Answer: C**
*Explanation:* Commission=1,600; total=5,000+that=6,600 Birr.

**Q599.** [Foundations: Sets, Numbers, Algebra, Coordinate Geometry and Measurement] What is the slope of the line through (-2,2) and (1,-1)?
A) -1
B) 1
C) -3/2
D) -1/2
**Answer: A**
*Explanation:* Slope = (-1-2)/(1--2) = -3/3 = -1.

**Q600.** [Sequences and Series] For homework practice, sum of first 15 terms of arithmetic sequence with first term 7 and difference 4 is:
A) 525
B) 505
C) 1050
D) 515
**Answer: A**
*Explanation:* S15=15/2[2x7+14x4]=525.

**Q601.** [Foundations: Sets, Numbers, Algebra, Coordinate Geometry and Measurement] In an exam-style question, what is log base 10 of 100000?
A) 4
B) 3
C) 5
D) -5
**Answer: C**
*Explanation:* 10^5=100000, so the logarithm is 5.

**Q602.** [Sequences and Series] A teacher asks: infinite geometric series with first term 16 and ratio 1/2 has sum:
A) 63/2
B) 32
C) -32
D) 65/2
**Answer: B**
*Explanation:* |r|<1, so sum=16/(1-1/2)=32.

**Q603.** [Mathematical Applications in Business] Try this practice item: 10,000 Birr invested at 10% compound interest yearly for 2 years becomes:
A) 13,100 Birr
B) 11,100 Birr
C) 12,000 Birr
D) 12,100 Birr
**Answer: D**
*Explanation:* A=10000(1+10/100)^2=12,100 Birr.

**Q604.** [Introduction to Linear Programming] For homework practice, a producer makes 2 units of A (profit 50 Birr each) and 10 units of B (profit 70 Birr each). Total profit is:
A) 100 Birr
B) 800 Birr
C) 850 Birr
D) 730 Birr
**Answer: B**
*Explanation:* Profit=50x2+70x10=800 Birr.

**Q605.** [Vectors and Transformations of the Plane] In an exam-style question, vectors (3, 3) and (x, 12) are parallel. What is x?
A) -12
B) 12
C) 24
D) 11
**Answer: B**
*Explanation:* Second vector is 4 times first in y, so x=4x3=12.

**Q606.** [Matrices and Determinants] A student asks: if A=[[1, 1], [-4, 5]], entry (1,1) of 4A is:
A) 6
B) -4
C) 0
D) 4
**Answer: D**
*Explanation:* Multiply entry by 4: 4 x 1 = 4.

**Q607.** [Introduction to Calculus] In an exam-style question, indefinite integral of 2x^2 dx is:
A) 2/3x^3 + C
B) 2/3x^2 + C
C) 4x^1 + C
D) 2x^3 + C
**Answer: A**
*Explanation:* Increase power by 1 and divide by 3: 2/3x^3 + C.

**Q608.** [Probability] Probability values always lie between:
A) 0 and 100 only
B) 0 and 1 inclusive
C) -1 and 1
D) 1 and 10
**Answer: B**
*Explanation:* Definition: 0 and 1 inclusive.

**Q609.** [Statistics] A teacher asks: class frequencies are [10, 3, 3, 8]. Cumulative frequency up to class 4 is:
A) 26
B) 24
C) 22
D) 48
**Answer: B**
*Explanation:* Add first 4 frequencies: 10+3+3+8=24.

**Q610.** [Probability] For revision practice, in a class, 18 girls and 20 boys; 6 girls play football. Given a randomly chosen student is a girl, probability she plays football is:
A) 1/6
B) 1/2
C) 2/3
D) 1/3
**Answer: D**
*Explanation:* Restrict to 18 girls: 6/18=1/3.

**Q611.** [Foundations: Sets, Numbers, Algebra, Coordinate Geometry and Measurement] Work this out: solve 5^(x+1) = 15625.
A) 5
B) 7
C) 6
D) 10
**Answer: A**
*Explanation:* Equal bases give x+1=6, so x=5.

**Q612.** [Statistics] In a class test, class frequencies are [11, 2, 8, 3]. Cumulative frequency up to class 3 is:
A) -21
B) 26
C) 21
D) 42
**Answer: C**
*Explanation:* Add first 3 frequencies: 11+2+8=21.

**Q613.** [Introduction to Calculus] In a class test, if f(x)=3x^4, what is f'(1)?
A) 17
B) 12
C) 7
D) 22
**Answer: B**
*Explanation:* f'(x)=12x^3; at x=1, value is 12.

**Q614.** [Mathematical Applications in Business] Salesperson gets base 3,000 Birr plus 2% commission on sales of 10,000 Birr. Total pay is:
A) 200 Birr
B) 4,000 Birr
C) 6,200 Birr
D) 3,200 Birr
**Answer: D**
*Explanation:* Commission=200; total=3,000+that=3,200 Birr.

**Q615.** [Statistics] Range of data [40, 20, 14, 47, 84, 61] is:
A) 70
B) 140
C) -70
D) 72
**Answer: A**
*Explanation:* Range = maximum-minimum = 84-14=70.

**Q616.** [Statistics] Work this out: a distribution has mean 24, median 29, mode 34. It is most likely:
A) approximately symmetric
B) bimodal for sure
C) negatively skewed
D) positively skewed
**Answer: C**
*Explanation:* Compare mean, median, mode order: distribution is negatively skewed.

**Q617.** [Foundations: Sets, Numbers, Algebra, Coordinate Geometry and Measurement] If A = {3, 7, 9, 16} and B = {3, 5, 12, 13}, what is A union B?
A) {3, 5, 7, 9, 12, 13, 16}
B) {5, 12, 13}
C) {3}
D) {7, 9, 16}
**Answer: A**
*Explanation:* Apply the set operation element by element: the result is {3, 5, 7, 9, 12, 13, 16}.

**Q618.** [Foundations: Sets, Numbers, Algebra, Coordinate Geometry and Measurement] Hanna and a friend share 66 Birr in the ratio 3:8. How much does the first person get?
A) 48 Birr
B) 63 Birr
C) 24 Birr
D) 18 Birr
**Answer: D**
*Explanation:* There are 11 parts, each 6 Birr, so first share is 3 x 6 = 18 Birr.

**Q619.** [Probability] Try this practice item: a bag has 2 red and 2 blue pens. Probability of choosing red is:
A) 1/3
B) 1/2
C) 1/4
D) 2/3
**Answer: B**
*Explanation:* Favourable/total = 2/(2+2)=1/2.

**Q620.** [Mathematical Applications in Business] For revision practice, simple interest on 5,000 Birr at 5% per year for 4 years is:
A) 1,500 Birr
B) 6,000 Birr
C) 500 Birr
D) 1,000 Birr
**Answer: D**
*Explanation:* I=Prt/100=5000x5x4/100=1,000 Birr.

**Q621.** [Relations, Functions and Rational Functions] In an exam-style question, if f(x) = 2x + 6, what is f inverse of x?
A) (x - 6)/2
B) (x + 6)/2
C) 2x - 6
D) x/2 + 6
**Answer: A**
*Explanation:* Set y=2x+6, swap and solve: inverse is (x - 6)/2.

**Q622.** [Mathematical Applications in Business] Saving 1,000 Birr at end of each month for 24 months, ignoring interest, total saved is:
A) 23,000 Birr
B) 24,000 Birr
C) 25,000 Birr
D) 48,000 Birr
**Answer: B**
*Explanation:* Total=1,000x24=24,000 Birr before interest.

**Q623.** [Probability] A fair coin is tossed 4 times. Probability of at least one head is:
A) 15/16
B) 1/16
C) 37/48
D) 15/32
**Answer: A**
*Explanation:* 1-P(no heads)=1-(1/2)^4=15/16.

**Q624.** [Mathematical Applications in Business] Saving 2,000 Birr at end of each month for 24 months, ignoring interest, total saved is:
A) 48,000 Birr
B) 46,000 Birr
C) 50,000 Birr
D) 96,000 Birr
**Answer: A**
*Explanation:* Total=2,000x24=48,000 Birr before interest.

**Q625.** [Introduction to Calculus] A teacher asks: if f(x)=2x^3 + 6x^2 + 2, f'(-3) is:
A) 13
B) 23
C) 36
D) 18
**Answer: D**
*Explanation:* f'(x)=6x^2 + 12x; substitute x=-3 gives 18.

**Q626.** [Statistics] In an exam-style question, values [7, 3, 4] have frequencies [3, 6, 2]. Mean is:
A) 47/11
B) 105/22
C) 83/22
D) -47/11
**Answer: A**
*Explanation:* Mean = sum fx / sum f = 47/11 = 47/11.

**Q627.** [Matrices and Determinants] In an exam-style question, what is determinant of [[3, -2, 4], [0, 1, -2], [0, 0, 0]]?
A) 0
B) 20
C) -5
D) -10
**Answer: A**
*Explanation:* Upper triangular determinant is product of diagonal: 3x1x0=0.

**Q628.** [Sequences and Series] In a class test, infinite geometric series with first term 9 and ratio 1/2 has sum:
A) -18
B) 18
C) 37/2
D) 35/2
**Answer: B**
*Explanation:* |r|<1, so sum=9/(1-1/2)=18.

**Q629.** [Matrices and Determinants] A student asks: if A=[[7, 3], [-5, 2]], entry (1,2) of inverse of A is:
A) 23/58
B) -35/58
C) 3/29
D) -3/29
**Answer: D**
*Explanation:* det A=29; adjugate entry there is -3, so inverse entry is -3/29=-3/29.

**Q630.** [Introduction to Calculus] Try this practice item: limit as x approaches 5 of (x^2 - 5x + 0)/(x - (5)) is:
A) 4
B) 5
C) 10
D) 6
**Answer: B**
*Explanation:* Numerator factors as (x-(5))(x-(0)); cancel and substitute x=5: 5+0=5.

**Q631.** [Matrices and Determinants] Solve 1x+4y=-4 and 1x-1y=6. What is x?
A) 3
B) 4
C) -4
D) 5
**Answer: B**
*Explanation:* Solving the system (for example by elimination or Cramer rule) gives x=4, y=-2, so x=4.

**Q632.** [Probability] One card is drawn from 52 cards. Probability it is a diamond card (suit diamonds) is:
A) 5/12
B) 3/4
C) 1/4
D) 1/8
**Answer: C**
*Explanation:* 13 cards of suit out of 52: 13/52=1/4.

**Q633.** [Vectors and Transformations of the Plane] Try this practice item: point (-2,7) rotated 90 degrees anticlockwise about origin becomes:
A) (-2, 7)
B) (-7, -2)
C) (2, -7)
D) (7, 2)
**Answer: B**
*Explanation:* Rotation rule for 90 degrees gives (-7, -2).

**Q634.** [Probability] Two independent events have probabilities 2/3 and 1/3. Probability both happen is:
A) 7/18
B) 2/9
C) 7/9
D) 1/9
**Answer: B**
*Explanation:* Multiply: 2/3 x 1/3 = 2/9.

**Q635.** [Foundations: Sets, Numbers, Algebra, Coordinate Geometry and Measurement] Try this practice item: what is the distance between (0,2) and (16,32)?
A) 36
B) 39
C) 34
D) 33
**Answer: C**
*Explanation:* Distance = sqrt(16^2+30^2)=sqrt(1156)=34.

**Q636.** [Introduction to Linear Programming] In an exam-style question, minimise Z=5x+6y over corner points [(8, 5), (11, 3), (4, 10)]. Minimum Z is:
A) 60
B) 80
C) 70
D) -70
**Answer: C**
*Explanation:* Corner values are [70, 73, 80]; smallest is 70.

**Q637.** [Foundations: Sets, Numbers, Algebra, Coordinate Geometry and Measurement] Write 15% as a fraction in lowest terms.
A) 20/3
B) 1/5
C) 3/2
D) 3/20
**Answer: D**
*Explanation:* 15% = 15/100 = 3/20 after cancelling.

**Q638.** [Relations, Functions and Rational Functions] In an exam-style question, if f(x)=5x+4 and g(x)=2x+0, what is f(g(0))?
A) 2
B) 5
C) 9
D) 4
**Answer: D**
*Explanation:* g(0)=0; then f(0)=5(0)+4=4.

**Q639.** [Statistics] Ibrahim scores 51 with weight 1 and 78 with weight 2. Weighted mean is:
A) -69
B) 69
C) 137/2
D) 139/2
**Answer: B**
*Explanation:* Weighted mean=(1x51+2x78)/(1+2)=69.

**Q640.** [Probability] In an exam-style question, a bag has 4 red and 4 blue balls. Two balls drawn without replacement are both red with probability:
A) 8/21
B) 3/28
C) 11/14
D) 3/14
**Answer: D**
*Explanation:* P=4/8 x 3/7=3/14.

**Q641.** [Mathematical Applications in Business] Price before VAT is 5,000 Birr. With 15% VAT, total price is:
A) 4,250 Birr
B) 750 Birr
C) 6,250 Birr
D) 5,750 Birr
**Answer: D**
*Explanation:* Total=115% of 5000=5,750 Birr.

**Q642.** [Sequences and Series] A teacher asks: sum of first 12 terms of arithmetic sequence with first term 13 and difference 2 is:
A) -288
B) 288
C) 278
D) 298
**Answer: B**
*Explanation:* S12=12/2[2x13+11x2]=288.

**Q643.** [Probability] A student asks: in a class, 11 girls and 15 boys; 8 girls play football. Given a randomly chosen student is a girl, probability she plays football is:
A) 8/11
B) 3/11
C) 4/11
D) 59/66
**Answer: A**
*Explanation:* Restrict to 11 girls: 8/11=8/11.

**Q644.** [Vectors and Transformations of the Plane] In an exam-style question, point (-5,7) is translated by vector (-1,0). Image is:
A) (-4, 7)
B) (7, -6)
C) (-5, 6)
D) (-6, 7)
**Answer: D**
*Explanation:* Add translation: (-5+-1, 7+0)=(-6, 7).

**Q645.** [Probability] Work this out: mutually exclusive events A and B have P(A)=1/20, P(B)=2/20. P(A or B) is:
A) 3/40
B) 19/60
C) 17/20
D) 3/20
**Answer: D**
*Explanation:* Add because mutually exclusive: 1/20+2/20=3/20.

**Q646.** [Statistics] Five exam scores have mean 80. Four scores are [85, 84, 78, 68]. Fifth score is:
A) 83
B) 85
C) 95
D) 80
**Answer: B**
*Explanation:* Total needed=5x80=400; known sum=315; fifth=85.

**Q647.** [Vectors and Transformations of the Plane] Work this out: vectors (3, 4) and (x, 12) are parallel. What is x?
A) 7
B) 9
C) 8
D) 14
**Answer: B**
*Explanation:* Second vector is 3 times first in y, so x=3x3=9.

**Q648.** [Vectors and Transformations of the Plane] Work this out: midpoint of segment joining (7, -6) and (-3, 8) is:
A) (2, 1)
B) (3, 1)
C) (4, 2)
D) (1, 2)
**Answer: A**
*Explanation:* Average coordinates: (2, 1).

**Q649.** [Introduction to Calculus] Try this practice item: if f(x)=3x^3 + 6x, second derivative f''(1) is:
A) 18
B) 17
C) 36
D) 23
**Answer: A**
*Explanation:* f'(x)=9x^2+6, f''(x)=18x, so f''(1)=18.

**Q650.** [Probability] Try this practice item: how many committees of 3 can be formed from 12 students?
A) 440
B) 215
C) 220
D) 225
**Answer: C**
*Explanation:* Combination 12C3=220; order does not matter.

**Q651.** [Introduction to Calculus] In an exam-style question, cost of making x items is C(x)=1x^2+22x+734 Birr. Marginal cost at x=17 is:
A) 1,397 Birr
B) 56 Birr
C) 78 Birr
D) 24 Birr
**Answer: B**
*Explanation:* C'(x)=2x+22; at x=17, marginal cost=56 Birr per item.

**Q652.** [Foundations: Sets, Numbers, Algebra, Coordinate Geometry and Measurement] Solve |x - (4)| = 5.
A) x = 1 or x = -9
B) x = 9 or x = -1
C) x = 9 only
D) x = 4 or x = 5
**Answer: B**
*Explanation:* x-4=5 or x-4=-5, giving x=9 or x=-1.

**Q653.** [Matrices and Determinants] Solve 1x+1y=4 and 1x-2y=-14. What is y?
A) 8
B) 6
C) 11
D) 7
**Answer: B**
*Explanation:* Solving the system (for example by elimination or Cramer rule) gives x=-2, y=6, so y=6.

**Q654.** [Vectors and Transformations of the Plane] A student asks: if u=(-3, 2) and v=(-1, 5), what is u dot v?
A) 8
B) 26
C) 11
D) 13
**Answer: D**
*Explanation:* Dot = -3x-1+2x5=13.

**Q655.** [Foundations: Sets, Numbers, Algebra, Coordinate Geometry and Measurement] Getachew and a friend share 105 Birr in the ratio 8:7. How much does the first person get?
A) 56 Birr
B) 97 Birr
C) 49 Birr
D) 63 Birr
**Answer: A**
*Explanation:* There are 15 parts, each 7 Birr, so first share is 8 x 7 = 56 Birr.

**Q656.** [Vectors and Transformations of the Plane] Try this practice item: if u=(-2, 4) and v=(-8, 6), what is u dot v?
A) 38
B) 40
C) 42
D) 45
**Answer: B**
*Explanation:* Dot = -2x-8+4x6=40.

**Q657.** [Introduction to Linear Programming] Work this out: corner point where x+y=6 and x-y=-4 meet is:
A) (1,6)
B) (2,5)
C) (1,5)
D) (5,1)
**Answer: C**
*Explanation:* Add equations: 2x=2, x=1; then y=5.

**Q658.** [Relations, Functions and Rational Functions] In an exam-style question, The horizontal asymptote of f(x)=(4x-4)/(9x+4) is:
A) y = 9/4
B) x = 4/9
C) y = 4/9
D) y = 13
**Answer: C**
*Explanation:* Degrees are equal, so ratio of leading coefficients is 4/9=4/9.

**Q659.** [Introduction to Calculus] For revision practice, if f(x)=6x^3, what is f'(-1)?
A) 13
B) 20
C) 18
D) 36
**Answer: C**
*Explanation:* f'(x)=18x^2; at x=-1, value is 18.

**Q660.** [Statistics] Work this out: values [4, 8, 7] have frequencies [5, 2, 6]. Mean is:
A) 6
B) 11/2
C) 13/2
D) -6
**Answer: A**
*Explanation:* Mean = sum fx / sum f = 78/13 = 6.

**Q661.** [Sequences and Series] For revision practice, arithmetic sequence starts 19, common difference -3. Term 8 is:
A) 3
B) -7
C) -2
D) -4
**Answer: C**
*Explanation:* a8=19+(8-1)(-3)=-2.

**Q662.** [Introduction to Linear Programming] A workshop uses 5 hours for each chair x and 4 hours for each table y, with at most 100 hours. Constraint is:
A) 5x + 4y = 100 only
B) 5x + 4y >= 100
C) 5x + 4y <= 100
D) 4x + 5y <= 100
**Answer: C**
*Explanation:* Total hours 5x+4y cannot exceed 100: 5x + 4y <= 100.

**Q663.** [Matrices and Determinants] In an exam-style question, if A=[[7, 7], [6, -5]] and B=[[-3, 8], [3, 3]], entry (1,1) of AB is:
A) -2
B) -5
C) 5
D) 0
**Answer: D**
*Explanation:* Row 1 of A dot column 1 of B: 7x-3+7x3=0.

**Q664.** [Introduction to Calculus] Work this out: area under y=3x from x=0 to x=6 (above x-axis) is:
A) 109/2
B) -54
C) 107/2
D) 54
**Answer: D**
*Explanation:* Integral 0 to 6 of 3x dx = 3x^2/2 evaluated = 54.

**Q665.** [Foundations: Sets, Numbers, Algebra, Coordinate Geometry and Measurement] For homework practice, solve 5^(x+1) = 78125.
A) -6
B) 5
C) 6
D) 11
**Answer: C**
*Explanation:* Equal bases give x+1=7, so x=6.

**Q666.** [Probability] In an exam-style question, a bag has 7 red and 2 blue pens. Probability of choosing red is:
A) 7/9
B) 2/9
C) 17/18
D) 7/18
**Answer: A**
*Explanation:* Favourable/total = 7/(7+2)=7/9.

**Q667.** [Statistics] For homework practice, a distribution has mean 29, median 24, mode 19. It is most likely:
A) positively skewed
B) approximately symmetric
C) bimodal for sure
D) negatively skewed
**Answer: A**
*Explanation:* Compare mean, median, mode order: distribution is positively skewed.

**Q668.** [Relations, Functions and Rational Functions] A student asks: if f(x) = 2x^2 + 0x + 0, what is f(-2)?
A) 3
B) 8
C) 6
D) -8
**Answer: B**
*Explanation:* Substitute x=-2: 2(-2)^2 + 0(-2) + 0 = 8.

**Q669.** [Sequences and Series] What is sum of k for k=1 to 23?
A) 271
B) 266
C) 276
D) 286
**Answer: C**
*Explanation:* n(n+1)/2=23x24/2=276.

**Q670.** [Mathematical Applications in Business] A student asks: simple interest on 5,000 Birr at 5% per year for 5 years is:
A) 1,750 Birr
B) 625 Birr
C) 6,250 Birr
D) 1,250 Birr
**Answer: D**
*Explanation:* I=Prt/100=5000x5x5/100=1,250 Birr.

**Q671.** [Introduction to Linear Programming] A teacher asks: a producer makes 8 units of A (profit 50 Birr each) and 7 units of B (profit 70 Birr each). Total profit is:
A) 940 Birr
B) 820 Birr
C) 890 Birr
D) 400 Birr
**Answer: C**
*Explanation:* Profit=50x8+70x7=890 Birr.

**Q672.** [Probability] Work this out: a bag has 5 red and 7 blue balls. Two balls drawn without replacement are both red with probability:
A) 5/33
B) 7/22
C) 5/66
D) 28/33
**Answer: A**
*Explanation:* P=5/12 x 4/11=5/33.

**Q673.** [Sequences and Series] What is sum of k^2 for k=1 to 12?
A) 670
B) 650
C) -650
D) 640
**Answer: B**
*Explanation:* n(n+1)(2n+1)/6 with n=12 gives 650.

**Q674.** [Vectors and Transformations of the Plane] Try this practice item: if u=(-3, 4) and v=(-1, -1), what is u+v?
A) (-2, 5)
B) (-4, 3)
C) (-3, 3)
D) (3, -4)
**Answer: B**
*Explanation:* Add components: (-3+-1, 4+-1)=(-4, 3).

**Q675.** [Sequences and Series] In a class test, sum of first 15 terms of arithmetic sequence with first term 10 and difference 3 is:
A) 455
B) 930
C) 485
D) 465
**Answer: D**
*Explanation:* S15=15/2[2x10+14x3]=465.

**Q676.** [Relations, Functions and Rational Functions] Try this practice item: if f(x) = 3x^2 + 3x - 7, what is f(-1)?
A) 7
B) -7
C) -12
D) -14
**Answer: B**
*Explanation:* Substitute x=-1: 3(-1)^2 + 3(-1) - 7 = -7.

**Q677.** [Statistics] Try this practice item: median of data [50, 57, 45, 9, 34, 26, 46, 39, 37] is:
A) 49
B) 39
C) 37
D) 34
**Answer: B**
*Explanation:* Ordered data [9, 26, 34, 37, 39, 45, 46, 50, 57]; middle value is 39.

**Q678.** [Matrices and Determinants] Try this practice item: if A=[[-2, 1], [4, -1]], entry (1,1) of 3A is:
A) -12
B) -2
C) 6
D) -6
**Answer: D**
*Explanation:* Multiply entry by 3: 3 x -2 = -6.

**Q679.** [Introduction to Calculus] Try this practice item: limit as x approaches infinity of (5x+7)/(7x-9) is:
A) 5/7
B) 2/7
C) 37/42
D) 5/14
**Answer: A**
*Explanation:* Divide by x; leading coefficient ratio is 5/7=5/7.

**Q680.** [Mathematical Applications in Business] Exchange rate is 1 US dollar = 50 Birr. 200 dollars equals:
A) 2,000 Birr
B) 9,950 Birr
C) 10,050 Birr
D) 10,000 Birr
**Answer: D**
*Explanation:* 200 x 50 = 10,000 Birr.

**Q681.** [Statistics] In an exam-style question, median of data [50, 2, 34, 32, 58, 11, 8, 6, 49] is:
A) 30
B) 37
C) 27
D) 32
**Answer: D**
*Explanation:* Ordered data [2, 6, 8, 11, 32, 34, 49, 50, 58]; middle value is 32.

**Q682.** [Introduction to Calculus] In a class test, if f(x)=1x^3 - 2x^2 + 9, f'(1) is:
A) 1
B) -3
C) -1
D) 9
**Answer: C**
*Explanation:* f'(x)=3x^2 - 4x; substitute x=1 gives -1.

**Q683.** [Introduction to Calculus] Work this out: average rate of change of f(x)=1x^2 from x=4 to x=9 is:
A) 11
B) 13
C) -13
D) 23
**Answer: B**
*Explanation:* (1x9^2-1x4^2)/(9-4)=13.

**Q684.** [Relations, Functions and Rational Functions] Work this out: if f(x)=5x+2 for x>5 and f(x)=x^2 for x<=5, what is f(6)?
A) 34
B) 31
C) 64
D) 32
**Answer: D**
*Explanation:* Since 6>5, use first rule: 5(6)+2=32.

**Q685.** [Matrices and Determinants] In a class test, if A=[[3, 0], [2, -1]], entry (1,2) of transpose of A is:
A) 7
B) 3
C) 2
D) 0
**Answer: C**
*Explanation:* Transpose swaps rows and columns, so entry comes from A row 2, column 1: 2.

**Q686.** [Statistics] For homework practice, values [3, 1, 9] have frequencies [4, 5, 1]. Mean is:
A) 13/5
B) 31/10
C) 21/10
D) -13/5
**Answer: A**
*Explanation:* Mean = sum fx / sum f = 26/10 = 13/5.

**Q687.** [Mathematical Applications in Business] Fixed cost 3,000 Birr, selling price 80 Birr, variable cost 40 Birr per unit. Break even quantity is:
A) 75 units
B) 80 units
C) 70 units
D) 150 units
**Answer: A**
*Explanation:* Contribution per unit=40; break even=3000/40=75 units.

**Q688.** [Statistics] Work this out: population standard deviation of data [10, 16, 10, 16] is:
A) -3
B) 4
C) 3
D) 8
**Answer: C**
*Explanation:* Mean=13, variance=9, so standard deviation=sqrt(9)=3.

**Q689.** [Matrices and Determinants] In an exam-style question, if A=[[4, -2], [6, 1]] and B=[[5, 5], [7, -4]], entry (2,1) of A+B is:
A) 13
B) 15
C) 12
D) 26
**Answer: A**
*Explanation:* Add matching entries: 6+(7)=13.

**Q690.** [Statistics] Work this out: median of data [51, 53, 5, 2, 4] is:
A) 5
B) 7
C) 10
D) 0
**Answer: A**
*Explanation:* Ordered data [2, 4, 5, 51, 53]; middle value is 5.

**Q691.** [Vectors and Transformations of the Plane] For homework practice, vectors (4, 4) and (x, 8) are parallel. What is x?
A) 6
B) -8
C) 7
D) 8
**Answer: D**
*Explanation:* Second vector is 2 times first in y, so x=2x4=8.

**Q692.** [Introduction to Calculus] In an exam-style question, if f(x)=2x^3 - 3x, second derivative f''(1) is:
A) 24
B) 11
C) 12
D) -12
**Answer: C**
*Explanation:* f'(x)=6x^2-3, f''(x)=12x, so f''(1)=12.

**Q693.** [Introduction to Linear Programming] Work this out: minimise Z=2x+7y over corner points [(4, 9), (5, 5), (2, 7)]. Minimum Z is:
A) 65
B) 40
C) 55
D) 45
**Answer: D**
*Explanation:* Corner values are [71, 45, 53]; smallest is 45.

**Q694.** [Sequences and Series] A student asks: arithmetic sequence starts 0, common difference -3. Term 16 is:
A) -43
B) -50
C) -35
D) -45
**Answer: D**
*Explanation:* a16=0+(16-1)(-3)=-45.

**Q695.** [Matrices and Determinants] Work this out: for what x is [[2, 8], [5, x]] singular?
A) 20
B) 25
C) 30
D) 40
**Answer: A**
*Explanation:* Singular means determinant 0: 2x-8x5=0, so x=20.

**Q696.** [Relations, Functions and Rational Functions] A student asks: if f(x) = 3x - 6, what is f(-4)?
A) 18
B) -18
C) -20
D) -19
**Answer: B**
*Explanation:* f(-4)=3(-4)-6=-18.

**Q697.** [Matrices and Determinants] Try this practice item: if A=[[1, 4], [3, -5]], entry (1,1) of inverse of A is:
A) 5/34
B) 47/102
C) 12/17
D) 5/17
**Answer: D**
*Explanation:* det A=-17; adjugate entry there is -5, so inverse entry is -5/-17=5/17.

**Q698.** [Statistics] For homework practice, median of data [9, 13, 46, 59, 54, 17, 43] is:
A) 86
B) -43
C) 53
D) 43
**Answer: D**
*Explanation:* Ordered data [9, 13, 17, 43, 46, 54, 59]; middle value is 43.

**Q699.** [Introduction to Linear Programming] In an exam-style question, objective Z=7x+2y at corner point (4,0) equals:
A) 38
B) -28
C) 28
D) 48
**Answer: C**
*Explanation:* Z=7x4+2x0=28.

**Q700.** [Sequences and Series] Try this practice item: arithmetic sequence starts 19, common difference -3. Term 6 is:
A) 4
B) 9
C) 2
D) 8
**Answer: A**
*Explanation:* a6=19+(6-1)(-3)=4.

**Q701.** [Mathematical Applications in Business] A student asks: tax at 20% on taxable income 30,000 Birr is:
A) 7,000 Birr
B) 24,000 Birr
C) 3,000 Birr
D) 6,000 Birr
**Answer: D**
*Explanation:* Tax=20% of 30,000=6,000 Birr.

**Q702.** [Introduction to Calculus] The derivative of a constant is:
A) -sin x
B) 0
C) cos x
D) e^x
**Answer: B**
*Explanation:* Standard derivative: 0.

**Q703.** [Probability] Two independent events have probabilities 2/3 and 2/5. Probability both happen is:
A) 13/30
B) 11/15
C) 2/15
D) 4/15
**Answer: D**
*Explanation:* Multiply: 2/3 x 2/5 = 4/15.

**Q704.** [Sequences and Series] For revision practice, sum of first 10 terms of arithmetic sequence with first term 1 and difference 6 is:
A) 300
B) 280
C) -280
D) 560
**Answer: B**
*Explanation:* S10=10/2[2x1+9x6]=280.

**Q705.** [Foundations: Sets, Numbers, Algebra, Coordinate Geometry and Measurement] In a right triangle, opposite side is 6, adjacent side is 8 and hypotenuse is 10. What is cos of the angle?
A) 4/5
B) 2/5
C) 1/5
D) 29/30
**Answer: A**
*Explanation:* Use SOH CAH TOA: cos = 4/5 for these sides.

**Q706.** [Relations, Functions and Rational Functions] A student asks: for f(x) = (5x - 5)/(x - (7)), the vertical asymptote is:
A) y = 7
B) y = 5
C) x = 7
D) x = -7
**Answer: C**
*Explanation:* Denominator is zero at x=7, giving vertical asymptote x=7.

**Q707.** [Vectors and Transformations of the Plane] For homework practice, a traveller goes from A(-3, -2) to B(-2, 4) on a map grid. Displacement vector AB is:
A) (-5, 2)
B) (1, 6)
C) (6, 1)
D) (-1, -6)
**Answer: B**
*Explanation:* AB = B-A = (1, 6).

**Q708.** [Matrices and Determinants] Solve 4x+3y=-3 and 2x-1y=1. What is x?
A) 0
B) 5
C) 1
D) 2
**Answer: A**
*Explanation:* Solving the system (for example by elimination or Cramer rule) gives x=0, y=-1, so x=0.

**Q709.** [Relations, Functions and Rational Functions] Work this out: if f(x)=4x-3 and g(x)=2x+4, what is f(g(5))?
A) 53
B) 54
C) 51
D) 55
**Answer: A**
*Explanation:* g(5)=14; then f(14)=4(14)-3=53.

**Q710.** [Matrices and Determinants] For homework practice, using Cramer rule for 2x+y=8, x+3y=19, determinant of coefficient matrix is:
A) 7
B) 4
C) 10
D) 5
**Answer: D**
*Explanation:* det = 2x3-1x1=5; then x=1, y=6.

**Q711.** [Sequences and Series] The geometric mean of 16 and 36 is:
A) 24
B) 49/2
C) -24
D) 47/2
**Answer: A**
*Explanation:* sqrt(ab) gives 24.

**Q712.** [Matrices and Determinants] Work this out: if A=[[1, 1], [-1, -4]] and B=[[0, 5], [1, -4]], entry (1,1) of A+B is:
A) 1
B) 11
C) 3
D) -1
**Answer: A**
*Explanation:* Add matching entries: 1+(0)=1.

**Q713.** [Introduction to Linear Programming] For homework practice, minimise Z=3x+5y over corner points [(3, 10), (9, 2), (1, 11)]. Minimum Z is:
A) 57
B) -37
C) 37
D) 74
**Answer: C**
*Explanation:* Corner values are [59, 37, 58]; smallest is 37.

**Q714.** [Probability] Work this out: a bag has 3 red and 5 blue pens. Probability of choosing red is:
A) 13/24
B) 5/8
C) 3/8
D) 3/16
**Answer: C**
*Explanation:* Favourable/total = 3/(3+5)=3/8.

**Q715.** [Foundations: Sets, Numbers, Algebra, Coordinate Geometry and Measurement] A teacher asks: solve 2^(x+3) = 256.
A) 5
B) 4
C) 10
D) -5
**Answer: A**
*Explanation:* Equal bases give x+3=8, so x=5.

**Q716.** [Introduction to Calculus] Integral from 0 to 5 of 5x^2 dx equals:
A) 1247/6
B) 625/3
C) -625/3
D) 1253/6
**Answer: B**
*Explanation:* Antiderivative 5x^3/3; evaluate 0 to 5: 625/3.

**Q717.** [Foundations: Sets, Numbers, Algebra, Coordinate Geometry and Measurement] In an exam-style question, simplify sqrt(50).
A) sqrt(10)
B) 25sqrt(2)
C) 5sqrt(2)
D) 2sqrt(5)
**Answer: C**
*Explanation:* 50=25 x 2, so sqrt(50)=5sqrt(2).

**Q718.** [Sequences and Series] Sum of first 4 terms of geometric sequence 5, 10, 20, ... is:
A) -75
B) 75
C) 85
D) 65
**Answer: B**
*Explanation:* S4=5(2^4-1)/(2-1)=75.

**Q719.** [Relations, Functions and Rational Functions] The function f(x)=x^3+2x is a/an:
A) odd function
B) even function
C) constant function
D) neither even nor odd
**Answer: A**
*Explanation:* Check f(-x): it equals f(x) for even, -f(x) for odd; here it gives odd function.

**Q720.** [Mathematical Applications in Business] In an exam-style question, 2,000 Birr invested at 20% compound interest yearly for 3 years becomes:
A) 3,200 Birr
B) 3,255 Birr
C) 3,455 Birr
D) 3,655 Birr
**Answer: C**
*Explanation:* A=2000(1+20/100)^3=3,455 Birr.

**Q721.** [Vectors and Transformations of the Plane] If u=(-6, 3), what is -2u?
A) (12, -6)
B) (-8, 1)
C) (-12, -6)
D) (-6, 12)
**Answer: A**
*Explanation:* Multiply each component by -2: (12, -6).

**Q722.** [Statistics] For homework practice, population standard deviation of data [10, 14, 10, 14] is:
A) 0
B) 2
C) 3
D) 7
**Answer: B**
*Explanation:* Mean=12, variance=4, so standard deviation=sqrt(4)=2.

**Q723.** [Relations, Functions and Rational Functions] In an exam-style question, a town population of 5,000 grows by 10% each year. Population after 2 years is:
A) 6,050
B) 6,000
C) 11,000
D) 11,050
**Answer: A**
*Explanation:* Multiply by 1.1 each year: 5,000 x 1.1^2 = 6,050.

**Q724.** [Vectors and Transformations of the Plane] Point (2,6) enlarged from origin with scale factor -2 becomes:
A) (-4, -12)
B) (0, 4)
C) (4, -12)
D) (-12, -4)
**Answer: A**
*Explanation:* Multiply coordinates by -2: (-4, -12).

**Q725.** [Probability] Events that cannot happen together are called:
A) independent
B) complementary always
C) mutually exclusive
D) equally likely
**Answer: C**
*Explanation:* Definition: mutually exclusive.

**Q726.** [Probability] In an exam-style question, how many committees of 3 can be formed from 8 students?
A) 51
B) 56
C) 76
D) -56
**Answer: B**
*Explanation:* Combination 8C3=56; order does not matter.

**Q727.** [Matrices and Determinants] Work this out: what is determinant of [[4, 2, -4], [0, 2, 2], [0, 0, 4]]?
A) 32
B) 22
C) 37
D) 64
**Answer: A**
*Explanation:* Upper triangular determinant is product of diagonal: 4x2x4=32.

**Q728.** [Introduction to Calculus] Slope of tangent to y=1x^2 at x=-3 is:
A) -12
B) -6
C) -5
D) 6
**Answer: B**
*Explanation:* dy/dx=2x; at x=-3, slope=-6.

**Q729.** [Introduction to Linear Programming] Work this out: maximise Z=3x+3y over corner points [(0, 11), (6, 5), (13, 0), (0, 0)]. Maximum Z is:
A) 34
B) 39
C) 59
D) 78
**Answer: B**
*Explanation:* Corner values are [33, 33, 39, 0]; largest is 39.

**Q730.** [Statistics] A teacher asks: median of data [31, 48, 19, 35, 55, 37, 6] is:
A) -35
B) 35
C) 40
D) 30
**Answer: B**
*Explanation:* Ordered data [6, 19, 31, 35, 37, 48, 55]; middle value is 35.

**Q731.** [Introduction to Linear Programming] For homework practice, corner point where x+y=15 and x-y=9 meet is:
A) (13,3)
B) (12,4)
C) (12,3)
D) (3,12)
**Answer: C**
*Explanation:* Add equations: 2x=24, x=12; then y=3.

**Q732.** [Foundations: Sets, Numbers, Algebra, Coordinate Geometry and Measurement] The circle x^2 + (y + 3)^2 = 64 has centre and radius:
A) Centre (0,-3), radius 64
B) Centre (0,-3), radius 8
C) Centre (-3,0), radius 8
D) Centre (0,3), radius 8
**Answer: B**
*Explanation:* Compare with (x-h)^2+(y-k)^2=r^2: h=0, k=-3, r=sqrt(64)=8.

**Q733.** [Sequences and Series] What is sum of k^2 for k=1 to 7?
A) 140
B) 280
C) 160
D) 130
**Answer: A**
*Explanation:* n(n+1)(2n+1)/6 with n=7 gives 140.

**Q734.** [Relations, Functions and Rational Functions] Try this practice item: what is the domain of f(x) = sqrt(x - (10))?
A) x <= 10
B) all real x
C) x > 10
D) x >= 10
**Answer: D**
*Explanation:* Inside a square root must be nonnegative: x-(10)>=0, so x>=10.

**Q735.** [Statistics] For revision practice, class frequencies are [9, 5, 7, 2]. Cumulative frequency up to class 4 is:
A) 33
B) -23
C) 23
D) 21
**Answer: C**
*Explanation:* Add first 4 frequencies: 9+5+7+2=23.

**Q736.** [Introduction to Linear Programming] A teacher asks: corner point where x+y=18 and x-y=-4 meet is:
A) (7,11)
B) (8,11)
C) (11,7)
D) (7,12)
**Answer: A**
*Explanation:* Add equations: 2x=14, x=7; then y=11.

**Q737.** [Matrices and Determinants] Try this practice item: if A = [[4, 5], [-3, 2]], what is entry a12?
A) 3
B) 6
C) 5
D) 10
**Answer: C**
*Explanation:* Row 1, column 2 of A is 5.

**Q738.** [Statistics] In a class test, median of data [46, 30, 40, 3, 49, 52] is:
A) 43
B) 45
C) 41
D) 53
**Answer: A**
*Explanation:* Ordered [3, 30, 40, 46, 49, 52]; median is average of 40 and 46 = 43.

**Q739.** [Probability] For homework practice, how many ways can 4 different officers be chosen in order from 9 students?
A) 3024
B) -3024
C) 3044
D) 3029
**Answer: A**
*Explanation:* Permutation 9P4=3024.

**Q740.** [Vectors and Transformations of the Plane] A teacher asks: vectors (5, 6) and (x, 18) are parallel. What is x?
A) 15
B) 17
C) 16
D) 20
**Answer: A**
*Explanation:* Second vector is 3 times first in y, so x=3x5=15.

**Q741.** [Statistics] Recall: the class mark of class 20-30 is:
A) 30
B) 20
C) 10
D) 25
**Answer: D**
*Explanation:* Correct choice: 25.

**Q742.** [Relations, Functions and Rational Functions] Try this practice item: for f(x) = (1x + 2)/(x - (-1)), the vertical asymptote is:
A) y = 1
B) x = 1
C) y = -1
D) x = -1
**Answer: D**
*Explanation:* Denominator is zero at x=-1, giving vertical asymptote x=-1.

**Q743.** [Introduction to Calculus] For revision practice, if f(x)=3x^3 - 7x^2 + 3, f'(2) is:
A) 18
B) 8
C) 16
D) 10
**Answer: B**
*Explanation:* f'(x)=9x^2 - 14x; substitute x=2 gives 8.

**Q744.** [Statistics] A teacher asks: values [4, 1, 3] have frequencies [3, 6, 1]. Mean is:
A) -21/10
B) 8/5
C) 21/10
D) 13/5
**Answer: C**
*Explanation:* Mean = sum fx / sum f = 21/10 = 21/10.

**Q745.** [Sequences and Series] A student asks: sequence defined by a1=8, a(n)=2a(n-1)+4. Fourth term is:
A) 97
B) 102
C) 92
D) 87
**Answer: C**
*Explanation:* Terms: 8, 20, 44, 92.

**Q746.** [Statistics] Mean of bus waiting times in minutes [19, 25, 11, 10, 25] is:
A) 16
B) 36
C) 18
D) 17
**Answer: C**
*Explanation:* Sum=90; divide by 5 gives 18.

**Q747.** [Mathematical Applications in Business] Try this practice item: tax at 25% on taxable income 30,000 Birr is:
A) 8,500 Birr
B) 3,000 Birr
C) 22,500 Birr
D) 7,500 Birr
**Answer: D**
*Explanation:* Tax=25% of 30,000=7,500 Birr.

**Q748.** [Relations, Functions and Rational Functions] For homework practice, if f(x)=4x+2 for x>3 and f(x)=x^2 for x<=3, what is f(4)?
A) 18
B) 16
C) 36
D) 17
**Answer: A**
*Explanation:* Since 4>3, use first rule: 4(4)+2=18.

**Q749.** [Matrices and Determinants] A teacher asks: using Cramer rule for 2x+y=3, x+3y=9, determinant of coefficient matrix is:
A) 3
B) 4
C) 5
D) 10
**Answer: C**
*Explanation:* det = 2x3-1x1=5; then x=0, y=3.

**Q750.** [Statistics] A teacher asks: population standard deviation of data [16, 12, 16, 12] is:
A) 7
B) 3
C) 2
D) 4
**Answer: C**
*Explanation:* Mean=14, variance=4, so standard deviation=sqrt(4)=2.


## Sources

Used to check syllabus order, unit names and EUEE style (summarised in simple words; questions are original, no large text copied):

- Ethiopian Grade 11 Mathematics (Social Science) textbook contents listing units 1 to 8: https://books.examgalaxy.com/books/grade-11-math-social/
- Ethiopian Grade 12 Mathematics Teacher Guide (new curriculum) listing units 1 to 5: https://kehulum.com/teachers-guide/new/grade-12/mathematics
- Ministry of Education pre-university remedial Mathematics module outline for Social Science stream (chapter list): https://www.scribd.com/document/637577363/Untitled
- EUEE Mathematics past papers, Social Science stream, 2014 E.C.: https://kehulum.com/entrance-exam/social-science/2014/mathematics-167
- EUEE Mathematics past papers, Social Science stream, 2015 E.C.: https://kehulum.com/entrance-exam/social-science/2015/mathematics-174
- EUEE Mathematics past papers, Social Science stream, 2016 E.C.: https://kehulum.com/entrance-exam/social-science/2016/mathematics-181
- Unofficial EUEE Mathematics topic analysis by textbook unit, Social stream: https://abrari.app/papers/math
- Grade 12 Mathematics Unit 4 linear programming study guide based on Ethiopian textbook: https://abrari.app/textbooks/grade-12-mathematics/unit-4
