<!-- chapter 1: Relations and Functions -->
<!-- page lesson_Grade11Math_1: Relations and Functions -->
**Relations.** A relation is a set of ordered pairs (x,y). The **domain** is the set of first values (x). The **range** is the set of second values (y).
- Example: R={(1,2),(3,4),(1,5)}. Domain ={1,3}, Range ={2,4,5}.

**Functions.** A function is a relation where each x has exactly one y. Test on a graph: a vertical line cuts it at most once.
- Example: y=x² is a function. x=y² is not, because x=4 gives y=2 and y=-2.

**Function notation.** f(x) means the output when input is x.
- Example: f(x)=2x+3, so f(4)=2(4)+3=11.

**Inverse relations.** Swap x and y. R⁻¹={(y,x):(x,y)∈R}. Domain and range swap.
- For f(x)=2x+3: write y=2x+3, swap: x=2y+3, so y=(x-3)/2. Thus f⁻¹(x)=(x-3)/2.
- Check: f⁻¹(f(x))=x and f(f⁻¹(x))=x.

**Types of functions.**
- **One-to-one (injective):** different x give different y. Horizontal line test.
- **Onto (surjective):** range = codomain; every target value is hit.
- **Bijective:** one-to-one and onto. Only bijective functions have an inverse function.
- **Even:** f(-x)=f(x), symmetric about y-axis. Example x².
- **Odd:** f(-x)=-f(x), symmetric about origin. Example x³.
- **Constant:** f(x)=c. **Linear:** f(x)=mx+b. **Quadratic:** f(x)=ax²+bx+c, a≠0.
- **Identity:** f(x)=x. **Absolute value:** f(x)=|x|.

**Composition.** (f∘g)(x)=f(g(x)): do g first, then f. Order matters: f∘g≠g∘f in general.
- Example: f(x)=x+1, g(x)=x². (f∘g)(3)=f(9)=10. (g∘f)(3)=g(4)=16.

**Applications.** Functions model cost, distance, temperature conversion, etc.
- Example: taxi fare C(x)=50+20x Birr for x km. For 5 km: C(5)=50+100=150 Birr.

**More detail**
- **Special functions:** Power functions f(x) = x^n; absolute value |x| is distance from zero; signum gives the sign of x; greatest integer [x] is the largest integer not greater than x. Composition (f o g)(x) = f(g(x)) applies g first, then f. Real-life applications model cost, distance and growth.

<!-- page g11_math_note_1: Relations, Inverse Relations, and Types of Functions -->
- Relations and Cartesian Products: Given sets A and B, the Cartesian product A × B is the set of all ordered pairs (a, b) where a ∈ A and b ∈ B. A relation R from A to B is a subset of A × B.
- Inverse of a Relation: The inverse of a relation R, denoted by R⁻¹, is defined as R⁻¹ = {(y, x) | (x, y) ∈ R}. The graph of R⁻¹ is the reflection of the graph of R across the line y = x.
- One-to-One (Injective) Function: Distinct domain elements map to distinct range elements (f(x₁) = f(x₂) ⇒ x₁ = x₂).
- Constant, Linear, Quadratic, Polynomial, Rational, Exponential, and Logarithmic Functions.
More detail:

<!-- page g11_math_note_2: Composition of Functions and Applications -->
- Composition of Functions: Given functions f: A → B and g: B → C, the composite function g ∘ f is defined by (g ∘ f)(x) = g(f(x)), provided the range of f is a subset of the domain of g.
- Properties of Composition: In general, composition of functions is not commutative (g ∘ f ≠ f ∘ g). However, composition is associative.
- Applications of Relations and Functions: Modeling real-world situations, cost-revenue-profit functions, growth and decay models.

<!-- chapter 2: Rational Expressions and Rational Functions -->
<!-- page lesson_Grade11Math_2: Rational Expressions and Rational Functions -->
**Rational expression:** a fraction (P(x))/(Q(x)) where P,Q are polynomials and Q(x)≠0.
- **Excluded values:** values making the denominator zero.
- Example: (x+1)/(x-2) is undefined at x=2.

**Simplify:** factor top and bottom, cancel common factors (never cancel terms).
- Example: (x²-9)/(x-3)=((x-3)(x+3))/(x-3)=x+3, for x≠3.

**Multiply / divide:** multiply numerators and denominators; division = multiply by reciprocal.
- a/b·c/d=ac/bd, a/b÷c/d=a/b·d/c.

**Add / subtract:** use a common denominator.
- Example: 1/x+1/2=(2+x)/2x.

**Rational equations:** multiply by the LCD, solve, then **check** — reject values that make any denominator zero (extraneous).
- Example: 2/x=4 ⇒2=4x ⇒x=1/2. Check: denominator ≠0, OK.

**Rational inequalities:** move all to one side, find critical values (zeros of numerator and denominator), sign chart. Denominator zeros are never included.
- Example: (x-1)/(x+2)>0 is positive when both parts have same sign: x>1 or x<-2.

**Rational functions:** f(x)=(P(x))/(Q(x)).
- **Vertical asymptote:** x=a where denominator =0 (after simplifying).
- **Horizontal asymptote:** compare degrees. If °P<°Q: y=0. If equal: y=(lead coeff of P)/(lead coeff of Q). If °P>°Q: none (slant possible).
- **x-intercept:** numerator =0. **y-intercept:** f(0).
- Example: f(x)=(2x+1)/(x-3). Vertical: x=3. Horizontal: y=2. x-intercept: x=-1/2. y-intercept: f(0)=-1/3.

### More from the textbook
- Rational Functions and Their Graphs: Functions of the form f(x) = P(x)/Q(x). Determining domains, vertical asymptotes (where denominator is zero), horizontal asymptotes (based on degrees of P(x) and Q(x)), x and y intercepts, and sketching graphs.
- Applications: Solving word problems involving work rates, speed-distance-time, and mixing solutions using rational equations.

<!-- chapter 3: Matrices -->
<!-- page lesson_Grade11Math_3: Matrices -->
**Matrix:** a rectangular array of numbers. **Order** = rows × columns. Entry a_(ij) is in row i, column j.
- Example: A=[1 2; 3 4] is 2×2, a₁₂=2, a₂₁=3.

**Operations.**
- **Add/subtract:** same order only; add matching entries.
- **Scalar multiply:** multiply every entry by the number: kA.
- **Multiply:** A (m×n) times B (n×p) gives m×p. Row of A dot column of B. In general AB≠BA.
- Example: [1 2; 3 4][5; 6]=[1(5)+2(6); 3(5)+4(6)]=[17; 39].
- **Transpose** A^T: swap rows and columns.

**Special types.**
- **Square:** rows = columns. **Diagonal:** non-zero only on main diagonal. **Identity** I: diagonal 1s, else 0; AI=IA=A. **Zero matrix** O: all entries 0.
- **Symmetric:** A^T=A. **Skew-symmetric:** A^T=-A (diagonal entries 0).
- **Upper triangular:** zeros below diagonal. **Lower triangular:** zeros above diagonal.

**Row operations** (do not change the solution set):
1. Swap two rows. 2. Multiply a row by a non-zero number. 3. Add a multiple of one row to another.
- Goal: **row echelon form** — leading 1s step to the right, zeros below them.

**Systems of linear equations.** Write as AX=B or an augmented matrix [A|B], then use row operations (Gaussian elimination) and back-substitution.
- Example: x+y=5, x-y=1. Add: 2x=6, x=3, then y=2.

**Inverse.** A⁻¹ satisfies AA⁻¹=A⁻¹A=I. Exists only if det A≠0 (non-singular).
- For 2×2: A=[a b; c d], A⁻¹=1/(ad-bc)[d -b; -c a].
- Example: A=[2 1; 1 1], det=2(1)-1(1)=1, so A⁻¹=[1 -1; -1 2].
- Solve AX=B by X=A⁻¹B when A⁻¹ exists.

**More detail**
- **Inverse and systems:** A square matrix with non-zero determinant has an inverse; A inverse times A gives the identity. Matrices solve systems of linear equations in two or three variables.

### More from the textbook
- Addition and Subtraction: Defined for matrices of the same dimensions by adding/subtracting corresponding elements.
- Elementary Row Operations (EROs):
  1. Interchange two rows (R_i ↔ R_j).
  2. Multiply a row by a non-zero scalar (kR_i).
  3. Add a scalar multiple of one row to another row (R_i + kR_j).

### More from the textbook
- Solutions of Systems: Using Gaussian elimination and Gauss-Jordan elimination (row reduction) to find unique, infinitely many, or no solutions.

<!-- chapter 4: Determinants and Their Properties -->
<!-- page lesson_Grade11Math_4: Determinants and Their Properties -->
**Determinant** det A is a number from a square matrix.
- 2×2: det[a b; c d]=ad-bc.
- Example: det[4 1; 2 3]=4(3)-1(2)=10.

**Minors.** Minor M_(ij) = determinant left after deleting row i and column j.
- Example: for [1 2; 3 4], M₁₁=4, M₁₂=3.

**Cofactors.** C_(ij)=(-1)^(i+j)M_(ij). Sign pattern: [+ -; - +] for 2×2; [+ - +; - + -; + - +] for 3×3.

**Expansion (cofactor expansion):** expand along any row or column: det A=Σ a_(ij)C_(ij).
- Example: det[2 0; 1 3] along row 1: 2(3)+0(-1)=6. Check: 2(3)-0(1)=6. ✓

**Properties.**
1. det(A^T)=det A.
2. Swapping two rows (or columns) changes the sign.
3. Two identical rows/columns ⇒det=0.
4. Multiplying a row by k multiplies det by k. So det(kA)=kⁿ det A for n×n.
5. Adding a multiple of one row to another does not change det.
6. Triangular/diagonal matrix: det = product of diagonal entries.
7. det(AB)=det A·det B.
8. det(A⁻¹)=1/(det A).

**Applications.**
- **Invertibility:** A⁻¹ exists iff det A≠0.
- **Area:** area of parallelogram from vectors (a,b),(c,d) is |ad-bc|. Triangle area =1/2|x₁(y₂-y₃)+x₂(y₃-y₁)+x₃(y₁-y₂)|.
- **Cramer's rule** for ax+by=e, cx+dy=f: x=(det[e b; f d])/(det[a b; c d]), y=(det[a e; c f])/(det[a b; c d]) (denominator ≠0).
- Example: x+y=5, x-y=1. det=1(-1)-1(1)=-2. x=(5(-1)-1(1))/-2=-6/-2=3, y=(1(1)-5(1))/-2=-4/-2=2.

### More from the textbook
- Cramer's Rule: Solving systems of linear equations using determinants (x_i = det(A_i)/det(A)).

<!-- chapter 5: Vectors -->
<!-- page lesson_Grade11Math_5: Vectors -->
**Vector:** a quantity with magnitude (size) and direction. Written AB (from A to B) or as components [x; y] / xi+yj.
- AB=B-A. Example: A(1,2), B(4,6): AB=[3; 4].
- **Magnitude:** |a|=√(x²+y²). Example: |[3; 4]|=√(9+16)=5.
- **Unit vector:** â=a/|a| (magnitude 1, same direction).
- **Zero vector:** magnitude 0, no direction. **Equal vectors:** same magnitude and direction. **Parallel:** one is a scalar multiple of the other.

**Operations.**
- **Add:** add components; geometrically tip-to-tail (triangle) or parallelogram law. AB+BC=AC.
- **Subtract:** a-b=a+(-b).
- **Scalar multiply:** ka stretches by |k|; negative k reverses direction.
- **Position vector** of point P: OP from origin. **Midpoint** of AB: (a+b)/2.

**Dot (scalar) product:** a·b=x₁x₂+y₁y₂=|a||b|cosθ.
- Example: [1; 2]·[3; 4]=1(3)+2(4)=11.
- Perpendicular ⇔a·b=0. Angle: cosθ=(a·b)/(|a||b|).

**Vector (cross) product:** for a=(a₁,a₂,a₃), b=(b₁,b₂,b₃) in 3D:
a×b=[a₂b₃-a₃b₂; a₃b₁-a₁b₃; a₁b₂-a₂b₁], |a×b|=|a||b|sinθ
- Result is perpendicular to both a and b. a×b=-b×a. a×a=0.
- Unit vectors: i×j=k, j×k=i, k×i=j (reverse order gives minus).
- Example: [1; 0; 0]×[0; 1; 0]=[0(0)-0(1); 0(0)-1(0); 1(1)-0(0)]=[0; 0; 1].
- **Area** of parallelogram =|a×b|; triangle =1/2|a×b|.

**More detail**
- **Applications:** Scalar (dot) product gives work and angles between vectors; vector (cross) product gives area of a parallelogram and a perpendicular vector.

### More from the textbook
- Revision on Vectors and Scalars: Scalars have magnitude only; vectors have both magnitude and direction. Geometric and algebraic representation of vectors in 2D and 3D coordinate systems (v = ⟨x, y, z⟩ = xî + yĵ + zk̂).
- Vector Product (Cross Product): Defined for 3D vectors yielding a vector orthogonal to both factors:

<!-- chapter 6: Transformations of the Plane -->
<!-- page lesson_Grade11Math_6: Transformations of the Plane -->
A transformation moves every point (x,y) to a new point (x′,y′). The original is the **object**, the result is the **image**. Translation, reflection and rotation are **isometries**: size and shape stay the same.

**Translation:** slide by vector [a; b]: (x,y)→(x+a, y+b).
- Example: (2,3) by [4; -1] gives (6,2).

**Reflection:** flip in a mirror line.
- In x-axis: (x,y)→(x,-y).
- In y-axis: (x,y)→(-x,y).
- In line y=x: (x,y)→(y,x).
- In line y=-x: (x,y)→(-y,-x).
- Example: (3,5) in y-axis gives (-3,5); in y=x gives (5,3).

**Rotation:** turn about a centre by an angle (positive = anticlockwise). About the origin:
- 90° anticlockwise: (x,y)→(-y,x).
- 90° clockwise: (x,y)→(y,-x).
- 180°: (x,y)→(-x,-y).
- 270° anticlockwise: (x,y)→(y,-x) (same as 90° clockwise).
- General: (x′,y′)=(x cosθ-y sinθ, x sinθ+y cosθ).
- Example: (2,1) rotated 90° anticlockwise about origin gives (-1,2).

**Composition:** do one transformation, then another. Order can matter.
- Example: (1,2) reflect in x-axis →(1,-2), then translate by [3; 0] →(4,-2).

**Invariant points** stay fixed: e.g. points on a mirror line under reflection; the centre under rotation.

**More detail**
- **Dilation:** A dilation enlarges or reduces a figure from a centre by a scale factor k; lengths multiply by |k| and areas by k squared. Translation, reflection and rotation are isometries; dilation is not.

<!-- page g11_math_note_8: Translation, Reflection, and Rotation -->
- Introduction to Transformations: A transformation is a mapping of a geometric figure onto a new position in the plane (isometries / rigid motions preserve distance and angles).
- Translation: Sliding a figure horizontally and/or vertically by a translation vector v = ⟨h, k⟩, mapping point (x, y) to (x + h, y + k).
- Reflection: Flipping a figure across a line of reflection (e.g., x-axis, y-axis, line y = x), mapping points to their symmetric counterparts.

<!-- chapter 7: Statistics -->
<!-- page lesson_Grade11Math_7: Statistics -->
**Grouped data.** When data are many, group them into classes. **Class width** h = upper limit - lower limit. **Midpoint (class mark)** x=(lower+upper)/2. **Frequency** f = how many values in the class. **Cumulative frequency** = running total of frequencies.
- Example table:

| Class | f | Midpoint x | fx | Cumulative f |
|---|---|---|---|---|
| 0–10 | 2 | 5 | 10 | 2 |
| 10–20 | 5 | 15 | 75 | 7 |
| 20–30 | 3 | 25 | 75 | 10 |

Total n=10, Σ fx=160.

**Graphical representation.**
- **Histogram:** bars over classes, height = frequency (for equal widths), bars touch.
- **Frequency polygon:** join points (midpoint, f) with straight lines.
- **Ogive:** cumulative frequency plotted against upper class limit; use it to read median/quartiles.
- **Bar chart:** separate bars for categories. **Pie chart:** sector angle =f/n×360°.
- Example: f=5 out of n=10 gives pie angle 5/10×360°=180°.

**Measures of central tendency.**
- **Mean (grouped):** x̄=(Σ fx)/(Σ f). Example above: x̄=160/10=16.
- **Mean (raw):** x̄=(Σ x)/n. Example: 2,4,9 mean =15/3=5.
- **Median (raw):** middle value when ordered; for even n, average of the two middle values.
- **Median (grouped):** Median=L+((n/2-cf)/f_m)h, where L = lower limit of median class, cf = cumulative frequency before it, f_m = its frequency.
  - Example above: n/2=5, median class 10–20: 10+((5-2)/5)10=10+6=16.
- **Mode (raw):** most frequent value. **Modal class:** class with highest frequency.
- **Mode (grouped):** Mode=L+(d₁/(d₁+d₂))h, d₁=f_m-f_(before), d₂=f_m-f_(after).
  - Example above: L=10, d₁=5-2=3, d₂=5-3=2: Mode =10+(3/5)(10)=16.

**More detail**
- **Types of data and dispersion:** Data may be qualitative or quantitative, discrete or continuous. Variance is the mean of squared deviations from the mean; standard deviation is its square root and measures spread in the original units.

<!-- page g11_math_note_9: Grouped Data, Graphical Representation, and Measures of Central Tendency -->
- Types of Data: Quantitative (discrete and continuous) versus qualitative data; primary and secondary data sources.
- Introduction to Grouped Data: Organizing raw data into frequency distributions, class intervals, class boundaries, class mark (x_i), and cumulative frequency.
- Real-life Application of Statistics: Interpreting statistical data in economic, social, and scientific contexts.
More detail:

<!-- chapter 8: Probability -->
<!-- page lesson_Grade11Math_8: Probability -->
**Counting principles.**
- **Addition:** if A can happen in m ways OR B in n ways (not both), total =m+n.
- **Multiplication:** if stage 1 has m ways AND stage 2 has n ways, total =m×n.
- Example: 3 shirts and 2 trousers give 3×2=6 outfits.

**Factorial:** n!=n(n-1)…2·1, and 0!=1. Example: 4!=24.

**Permutations** (order matters): ⁿP_r=(n!)/((n-r)!).
- Example: arrange 3 of 5 books: ⁵P₃=5×4×3=60.

**Combinations** (order does not matter): ⁿC_r=C(n, r)=(n!)/(r!(n-r)!). Note ⁿC_r=ⁿC_(n-r).
- Example: choose 2 of 5: ⁵C₂=(5×4)/(2×1)=10.

**Binomial theorem:** (a+b)ⁿ=Σ(r=0 to n) C(n, r)a^(n-r)b^r. General term: T_(r+1)=C(n, r)a^(n-r)b^r. There are n+1 terms.
- Example: (x+1)³=x³+3x²+3x+1.
- Coefficient of x² in (1+x)⁵ is C(5, 2)=10.

**Probability.** P(E)=(favourable outcomes)/(total outcomes), with 0≤P(E)≤1. P(not E)=1-P(E).
- Example: fair die, P(even)=3/6=1/2.
- **Mutually exclusive** (cannot both happen): P(A or B)=P(A)+P(B).
- **General addition:** P(A or B)=P(A)+P(B)-P(A and B).
- **Independent** events: P(A and B)=P(A)×P(B).
- Example: two coins, P(two heads)=1/2×1/2=1/4.

**More detail**
- **Counting and binomial:** Fundamental counting principle, permutations (order matters), combinations (order does not matter) and the binomial theorem expand (a + b)^n.

### More from the textbook
- Random Experiments and Events: Sample space (S), events, probability of an event P(A) = n(A)/n(S), axioms of probability, addition rule, and conditional probability.
More detail:
