<!-- chapter 1: Vectors and Vector Spaces -->
<!-- page lesson_FreshmanNaturalAppliedMathematics_1: Summary -->
### 1.1 Scalars and vectors in R² and R³
- Scalar: magnitude only (temperature, mass, speed). Vector: magnitude and direction (displacement, velocity, force).
- Component form: u = (u1, u2) in R², u = (u1, u2, u3) in R^3. Also u = u1 i + u2 j + u3 k.
- Vector from P to Q: PQ = Q - P (terminal minus initial).
- Equal vectors: same components. Zero vector: (0,0,0). Negative: -u reverses direction.
- Magnitude (norm): |u| = sqrt(u1²+u2²+u3²). Unit vector: u/|u| (u nonzero).
- Worked example: u=(3,4,0). |u|=sqrt(9+16)=5. Unit vector = (3/5,4/5,0).
- Worked example: P=(1,2,3), Q=(4,0,5). PQ=(3,-2,2), |PQ|=sqrt(9+4+4)=sqrt(17).

### 1.2 Vector addition and scalar multiplication
- Add/subtract componentwise: u+v=(u1+v1, u2+v2, u3+v3). Scalar multiple: c u=(c u1, c u2, c u3).
- Properties: u+v=v+u; (u+v)+w=u+(v+w); u+0=u; u+(-u)=0; c(u+v)=cu+cv; (c+d)u=cu+du; 1u=u.
- Parallel: v = c u for some scalar c. Same direction if c>0, opposite if c<0.
- Worked example: u=(1,-2,3), v=(4,0,-1). 2u-3v=(2-12, -4-0, 6+3)=(-10,-4,9).

### 1.3 Dot product, angle, projection, direction cosines
- Dot product: u.v = u1v1+u2v2+u3v3 = |u||v|cos(theta), theta angle between them (0 to 180 degrees).
- Orthogonal (perpendicular) iff u.v=0. Acute angle iff u.v>0; obtuse iff u.v<0.
- Properties: u.v=v.u; u.(v+w)=u.v+u.w; (cu).v=c(u.v); u.u=|u|^2.
- Projection of u onto v: proj_v u = ((u.v)/(v.v)) v. Scalar component = (u.v)/|v|.
- Direction cosines: cos alpha=u1/|u|, cos beta=u2/|u|, cos gamma=u3/|u|; squares sum to 1.
- Worked example: u=(1,2,2), v=(2,-1,2). u.v=2-2+4=4. |u|=3, |v|=3, cos theta=4/9, theta=arccos(4/9).
- Worked example: proj of u=(2,3) onto v=(1,0) is ((2)/1)(1,0)=(2,0).

### 1.4 Cross product and triple products
- u x v = (u2v3-u3v2, u3v1-u1v3, u1v2-u2v1). Determinant form with i,j,k first row.
- u x v is perpendicular to both u and v (right-hand rule). v x u = -(u x v). u x u = 0.
- |u x v| = |u||v|sin(theta) = area of parallelogram on u,v. Triangle area = half of that.
- Parallel iff u x v = 0 (in R³). i x j=k, j x k=i, k x i=j; reverse order gives negative.
- Scalar triple product: u.(v x w) = determinant of rows u,v,w. Absolute value = volume of parallelepiped. Zero iff coplanar.
- Worked example: u=(1,0,0), v=(0,1,0): u x v=(0,0,1)=k, area=1.
- Worked example: u=(1,2,0), v=(0,1,3): u x v=(2*3-0*1, 0*0-1*3, 1*1-2*0)=(6,-3,1).

### 1.5 Lines and planes in R³
- Line through r0 direction d: r = r0 + t d (parametric). Symmetric form when components of d nonzero.
- Plane normal n=(a,b,c) through (x0,y0,z0): a(x-x0)+b(y-y0)+c(z-z0)=0, i.e. ax+by+cz=d.
- Distance from point to plane ax+by+cz=d: |ax0+by0+cz0-d|/sqrt(a²+b²+c²).
- Angle between planes = angle between normals. Parallel planes: normals parallel. Perpendicular: normals dot = 0.
- Worked example: line r=(1,0,2)+t(2,1,-1); t=3 gives (7,3,-1).
- Worked example: plane through origin normal (2,3,6): 2x+3y+6z=0. Distance from origin to 2x+3y+6z=14 is 14/7=2.

### 1.6 Vector spaces and subspaces
- Vector space: set with addition and scalar multiplication closed and satisfying axioms (commutativity, associativity, zero, negatives, distributive laws, 1u=u).
- Examples: R^n, polynomials P_n, m x n matrices, continuous functions, solutions of homogeneous system Ax=0.
- Subspace test: nonempty subset containing 0, closed under addition and scalar multiplication. Equivalently closed under all linear combinations.
- Not subspace example: {(x,y): x+y=1} does not contain (0,0). {(x,y): y=x²} not closed under addition.
- Worked example: {(x,y,z): x+y+z=0} is subspace: contains 0; sums and scalar multiples still sum to 0.

### 1.7 Linear dependence, independence, span
- Linear combination: c1v1+...+cnvn. Span: all such combinations.
- Independent: c1v1+...+cnvn=0 forces all ci=0. Dependent: some nontrivial combination is 0.
- Two vectors dependent iff one is multiple of other. Any set containing 0 is dependent. More vectors than dimension => dependent.
- Test: solve c1v1+...+cnvn=0; only trivial solution means independent. For n vectors in R^n, determinant nonzero iff independent.
- Worked example: (1,0),(0,1) independent. (1,2),(2,4) dependent since second = 2 x first.

### 1.8 Basis and dimension
- Basis: independent set that spans. Dimension: number of basis vectors (same for every basis).
- dim R^n=n; dim P_n=n+1 (basis 1,x,...,x^n); dim m x n matrices = mn.
- Coordinates: writing v as combination of basis vectors gives unique coordinates.
- Worked example: (5,1)=3(1,1)+2(1,-1), so coordinates in basis {(1,1),(1,-1)} are (3,2).

<!-- chapter 2: Matrices and Determinants -->
<!-- page lesson_FreshmanNaturalAppliedMathematics_2: Summary -->
### 2.1 Definition and basic operations
- Matrix: rectangular array, m rows, n columns. Entry aij row i column j. Square if m=n.
- Types: row, column, zero, diagonal, identity I, upper/lower triangular, symmetric (A^T=A).
- Add/subtract only same size, entrywise. Scalar multiplication entrywise.
- Worked example: [1,2;3,4]+[0,1;1,0]=[1,3;4,4].

### 2.2 Product of matrices and transpose
- AB defined when columns of A = rows of B. (AB)ij = row i of A dot column j of B. Size m x p if A m x n, B n x p.
- Properties: associative, distributive, but NOT commutative in general. AI=IA=A.
- Transpose: (A^T)ij=aji. (A+B)^T=A^T+B^T; (AB)^T=B^T A^T; (A^T)^T=A.
- Worked example: A=[1,2;3,4], B=[0,1;1,0]. AB=[2,1;4,3]. BA=[3,4;1,2]. Different, so order matters.

### 2.3 Elementary row operations and echelon form
- Operations: swap rows; multiply row by nonzero number; add multiple of one row to another. They do not change solution set of a system.
- Echelon form: leading entries step to the right, zero rows at bottom. Reduced form: leading entries 1 and only nonzero in their columns.
- Gaussian elimination: augmented matrix -> echelon -> back substitution. Gauss-Jordan: -> reduced form.
- Worked example: x+y=3, x-y=1. Add equations: 2x=4, x=2, y=1.

### 2.4 Rank of a matrix
- Rank: number of nonzero rows in echelon form = maximum independent rows = maximum independent columns.
- Rank <= min(m,n). Square n x n full rank n iff invertible iff det nonzero.
- Worked example: [1,2;2,4] rank 1 (row2=2 row1). [1,0;0,1] rank 2.

### 2.5 Determinant and properties
- 2x2: det[a,b;c,d]=ad-bc. 3x3: cofactor expansion along any row/column.
- Minor Mij: determinant after deleting row i column j. Cofactor Cij=(-1)^(i+j)Mij.
- det(AB)=det A det B; det(A^T)=det A; det(kA)=k^n det A for n x n; triangular det = product of diagonal.
- Swap rows: sign flips. Multiply row by k: det multiplied by k. Add multiple of row to another: det unchanged. Equal/proportional rows: det=0.
- Worked example: det[2,3;1,4]=8-3=5. det[1,2,0;0,3,1;0,0,2]=1*3*2=6 (triangular).

### 2.6 Inverse of a matrix
- A invertible (nonsingular) iff exists A⁻¹ with AA⁻¹=A^-1A=I iff det A != 0.
- 2x2 inverse: 1/(ad-bc) [d,-b;-c,a]. General: A⁻¹=adj(A)/det A, adj = transpose of cofactor matrix.
- Also find inverse by row-reducing [A|I] to [I|A⁻¹]. (AB)⁻¹=B⁻¹ A^-1. (A⁻¹)⁻¹=A.
- Worked example: A=[2,1;1,1], det=1, A⁻¹=[1,-1;-1,2]. Check AA⁻¹=I.

### 2.7 Systems of linear equations
- System Ax=b. Homogeneous if b=0 (always x=0 solution; nontrivial iff rank < unknowns). Non-homogeneous otherwise.
- Consistent: at least one solution. Inconsistent: none (row 0 = nonzero in echelon form).
- Rank test: rank A < rank [A|b] => no solution. Equal ranks = n unknowns => unique. Equal ranks < n => infinitely many.
- Methods: Gaussian elimination, inverse method x=A⁻¹ b (square, det nonzero), Cramer's rule xi=det(Ai)/det(A).
- Worked example: 2x+y=5, x-y=1 => add: 3x=6, x=2, y=1.

### 2.8 Eigenvalues and eigenvectors
- Ax = lambda x, x nonzero. Lambda eigenvalue, x eigenvector (direction unchanged, scaled by lambda).
- Find lambda from characteristic equation det(A-lambda I)=0. For each lambda solve (A-lambda I)x=0.
- Triangular matrix: eigenvalues are diagonal entries. Trace = sum eigenvalues. Det = product eigenvalues.
- Worked example: A=[2,0;0,3]. Eigenvalues 2 (vector (1,0)) and 3 (vector (0,1)).
- Worked example: A=[3,1;0,2]. Eigenvalues 3,2. For lambda=2: [1,1;0,0]x=0 => x+y=0, vector (1,-1).

<!-- chapter 3: Limits and Continuity -->
<!-- page lesson_FreshmanNaturalAppliedMathematics_3: Summary -->
### 3.1 Definition of limit
- lim x->a f(x)=L: f(x) arbitrarily close to L when x close to a, x != a. Value at a does not matter for limit.
- Estimate from table/graph; prove with epsilon-delta in theory. If values approach different numbers from sides, limit does not exist.

### 3.2 Basic limit theorems
- Sum, difference, product, quotient (denominator limit nonzero), constant multiple, power/root laws.
- Direct substitution works for polynomials and rational functions where denominator nonzero.
- Factor and cancel for 0/0 rational forms. Rationalize with conjugate for roots.
- Standard: lim x->0 sin x/x=1; lim x->0 (1-cos x)/x=0; lim x->0 (e^x-1)/x=1; lim x->inf (1+1/x)^x=e.
- Squeeze theorem: g<=f<=h and g,h->L implies f->L.
- Worked example: lim x->2 (x²-4)/(x-2)=lim (x+2)=4.
- Worked example: lim x->0 sin(5x)/x=5 lim sin(5x)/(5x)=5.

### 3.3 One-sided limits
- Left lim x->a- and right lim x->a+. Two-sided limit exists iff both exist and equal.
- Worked example: |x|/x is -1 from left of 0, +1 from right, so limit at 0 does not exist.

### 3.4 Infinite limits, limits at infinity, asymptotes
- Infinite limit: f grows without bound near a => vertical asymptote x=a (denominator zero, numerator nonzero).
- Limit at infinity: behavior as x-> +/-infinity. Rational: compare degrees. Equal degrees: ratio leading coefficients. Numerator degree smaller: 0. Larger: +/-infinity.
- Horizontal asymptote y=L if f->L at infinity. Exponential beats polynomial beats logarithm growth.
- Worked example: lim x->inf (3x²+x)/(2x²-1)=3/2. lim x->inf 5/x=0. lim x->3+ 1/(x-3)=+infinity.

### 3.5 Continuity and Intermediate Value Theorem
- Continuous at a: f(a) defined, limit exists, limit=f(a). Continuous on interval: continuous at each point (one-sided at endpoints).
- Polynomials, sin, cos, exponential continuous everywhere. Rational/log/root continuous on domain.
- Discontinuities: removable (hole, limit exists), jump (one-sided limits differ), infinite (asymptote).
- IVT: continuous on [a,b] attains every value between f(a) and f(b); sign change guarantees a root.
- Worked example: f(x)=x+2 for x!=1, f(1)=k. Continuous at 1 iff k=3.
- Worked example: f(x)=x³-x-1, f(1)=-1, f(2)=5, so root in (1,2) by IVT.

<!-- chapter 4: Derivatives and Applications -->
<!-- page lesson_FreshmanNaturalAppliedMathematics_4: Summary -->
### 4.1 Tangent, derivative, basic rules
- Tangent slope at a: f'(a). Tangent line: y=f(a)+f'(a)(x-a). Normal line slope -1/f'(a).
- Derivative: f'(x)=lim h->0 [f(x+h)-f(x)]/h. Instantaneous rate; velocity from position.
- Differentiable => continuous. Continuous need not be differentiable (corner, cusp, vertical tangent).
- Rules: constant 0; power n x^(n-1); constant multiple; sum/difference; product f'g+fg'; quotient (f'g-fg')/g^2.
- Worked example: f(x)=x³-2x. f'(x)=3x²-2. At x=2 slope=10, f(2)=4, tangent y=4+10(x-2).
- Worked example from definition: f(x)=x², [(x+h)²-x²]/h=2x+h -> 2x.

### 4.2 Inverse, trigonometric, hyperbolic derivatives
- Inverse: (f⁻¹)'(y)=1/f'(x) where y=f(x).
- sin'=cos, cos'=-sin, tan'=sec², cot'=-csc², sec'=sec tan, csc'=-csc cot.
- arcsin'=1/sqrt(1-x²), arccos'=-1/sqrt(1-x²), arctan'=1/(1+x²), arccot'=-1/(1+x²).
- e^x'=e^x, a^x'=a^x ln a, ln x'=1/x, log_a x'=1/(x ln a).
- sinh x=(e^x-e^-x)/2, cosh x=(e^x+e^-x)/2, tanh=sinh/cosh. cosh²-sinh²=1.
- sinh'=cosh, cosh'=sinh, tanh'=sech^2. Inverse hyperbolic: arsinh'=1/sqrt(x²+1), artanh'=1/(1-x²).
- Worked example: d/dx arctan(3x)=3/(1+9x²). d/dx sinh(2x)=2cosh(2x).

### 4.3 Chain rule, implicit differentiation, rates
- Chain rule: d/dx f(g(x))=f'(g(x))g'(x). Work outside-in.
- Implicit: differentiate both sides w.r.t. x, y treated as function of x (d/dx y²=2y y'), solve for y'.
- Logarithmic differentiation: take ln both sides for products/powers like x^x (derivative x^x(ln x+1)).
- Worked example: d/dx (x²+1)⁵=5(x²+1)^4(2x)=10x(x²+1)^4.
- Worked example: x²+y²=25 => 2x+2y y'=0 => y'=-x/y. At (3,4), y'=-3/4.

### 4.4 Related rates, extrema, MVT, curve sketching
- Related rates: write relation, differentiate w.r.t. t, substitute values. Example: A=s² => dA/dt=2s ds/dt.
- Absolute extrema: largest/smallest values. Local extrema: largest/smallest nearby. Critical numbers: f'=0 or undefined in domain.
- EVT: continuous on [a,b] attains absolute extrema; check critical points and endpoints.
- Mean Value Theorem (MVT) and Rolle's theorem: Rolle: f(a)=f(b) => f'(c)=0 somewhere. MVT: f'(c)=(f(b)-f(a))/(b-a) somewhere.
- Increasing where f'>0, decreasing where f'<0. First derivative test: sign change decides local max/min.
- Concave up where f''>0, down where f''<0. Inflection: concavity changes. Second derivative test at critical point.
- Curve sketching: domain, intercepts, symmetry, asymptotes, f' sign (rise/fall, extrema), f'' sign (concavity, inflection), plot key points.
- Optimization: model in one variable, differentiate, critical points, check endpoints/context. Fixed perimeter rectangle: square maximizes area.
- Worked example: f(x)=x³-3x. f'=3x²-3=0 at x=+/-1. Local max f(-1)=2, local min f(1)=-2. f''=6x, inflection at 0.
- Worked example: s(t)=t²-4t position. v=2t-4, zero at t=2; a=2 constant.

### 4.5 Indeterminate forms and L'Hopital's rule
- Forms: 0/0, inf/inf directly; rewrite 0*inf, inf-inf as quotient; powers 0⁰,1^inf,inf⁰ via logarithm.
- L'Hopital: if f,g -> 0 or both -> +/-inf and lim f'/g' exists, then lim f/g = lim f'/g'. May repeat. Check form first.
- Worked example: lim x->0 sin x/x: derivatives cos x/1 -> 1.
- Worked example: lim x->inf ln x/x: (1/x)/1 -> 0.
- Worked example: lim x->0+ x ln x = lim ln x/(1/x) -> lim (1/x)/(-1/x²)=lim -x=0.

<!-- chapter 5: Integration and Applications -->
<!-- page lesson_FreshmanNaturalAppliedMathematics_5: Summary -->
### 5.1 Indefinite integrals
- Antiderivative F: F'=f. Indefinite integral int f(x)dx=F(x)+C. Always include +C.
- Formulas: int x^n dx=x^(n+1)/(n+1)+C (n!=-1); int 1/x dx=ln|x|+C; int e^x dx=e^x+C; int a^x dx=a^x/ln a+C.
- int sin x dx=-cos x+C; int cos x dx=sin x+C; int sec² x dx=tan x+C; int csc² x dx=-cot x+C.
- Linearity: integral of sum/difference and constant multiples termwise. Check by differentiating.
- Worked example: int (3x²-2x+5)dx=x³-x²+5x+C.

### 5.2 Techniques of integration
- Substitution (reverse chain rule): u=g(x), du=g'(x)dx. Look for function times its derivative.
- By parts (reverse product rule): int u dv=uv-int v du. LIATE helps choose u. May repeat (e.g. x² e^x).
- Trig integrals: use identities; sin²=(1-cos2x)/2, cos²=(1+cos2x)/2; save one sin/cos factor when odd power.
- Partial fractions: proper rational function split by denominator factors: linear A/(x-a), repeated powers, irreducible quadratic (Ax+B)/(x²+bx+c). Divide first if improper.
- Trig substitution: sqrt(a²-x²): x=a sin theta; sqrt(a²+x²): x=a tan theta; sqrt(x²-a²): x=a sec theta.
- Worked example: int 2x(x²+1)³ dx, u=x²+1 => int u³ du=u^4/4+C=(x²+1)^4/4+C.
- Worked example: int x e^x dx by parts = x e^x - e^x + C.
- Worked example: int dx/(x(x+1)) = int [1/x - 1/(x+1)]dx = ln|x/(x+1)|+C.

### 5.3 Integrals giving inverse trigonometric functions
- int dx/sqrt(a²-x²)=arcsin(x/a)+C. int dx/(a²+x²)=(1/a)arctan(x/a)+C.
- int dx/(x sqrt(x²-a²))=(1/a)arcsec(|x|/a)+C. Complete the square to reach these forms.
- By parts: int arcsin x dx=x arcsin x+sqrt(1-x²)+C. int arctan x dx=x arctan x-(1/2)ln(1+x²)+C. int ln x dx=x ln x-x+C.
- Worked example: int dx/(x²+9)=(1/3)arctan(x/3)+C.

### 5.4 Definite integral and Fundamental Theorem
- Definite integral: signed area, limit of Riemann sums. Below x-axis counts negative.
- Properties: int_a^a=0; reversing limits flips sign; int_a^b+int_b^c=int_a^c; linearity; if f>=g then int f>=int g.
- FTC1: d/dx int_a^x f(t)dt=f(x). With upper limit g(x): f(g(x))g'(x).
- FTC2: int_a^b f(x)dx=F(b)-F(a). Average value=(1/(b-a))int_a^b f.
- Worked example: int_0² x² dx=[x^3/3]_0²=8/3. Average on [0,2] is (1/2)(8/3)=4/3.
- Worked example: d/dx int_0^(x²) cos t dt=cos(x²)(2x).

### 5.5 Improper integrals
- Infinite interval: int_a^inf f=lim t->inf int_a^t f. Unbounded integrand: limit toward singular point.
- Converges if limit finite; diverges otherwise. p-test: int_1^inf dx/x^p converges iff p>1, value 1/(p-1) when p>1.
- int_0¹ dx/x^p converges iff p<1. Comparison test for positive functions.
- Worked example: int_1^inf dx/x²=lim (1-1/t)=1, converges. int_1^inf dx/x=lim ln t, diverges.

### 5.6 Applications: area, volume, arc length
- Area under curve (f>=0): int_a^b f dx. Between curves: int_a^b (top-bottom)dx. Find intersections for limits.
- Volume by disks about x-axis: V=pi int_a^b [f(x)]² dx. Washers: pi int (outer²-inner²)dx. Cross-section area A(x): V=int A(x)dx.
- Arc length: L=int_a^b sqrt(1+[f'(x)]²)dx. Surface area of revolution: 2pi int f(x)sqrt(1+[f']²)dx.
- Worked example: area between y=x and y=x² on [0,1]: int_0¹ (x-x²)dx=1/2-1/3=1/6.
- Worked example: revolve y=x, 0<=x<=3, about x-axis: V=pi int_0³ x² dx=9pi.
- Worked example: arc length y=3x, 0<=x<=1: int_0¹ sqrt(1+9)dx=sqrt(10).

### Exam strategy
- Vectors: dot for angle/orthogonal, cross for perpendicular/area, triple for volume/coplanar.
- Matrices: check sizes first; det nonzero decides inverse, unique solution, independence.
- Limits: substitute, factor, rationalize, degrees at infinity, standard trig limits, L'Hopital only for indeterminate quotients.
- Derivatives: identify outer/inner functions; sign charts for extrema and concavity; check endpoints on closed intervals.
- Integrals: try simplify, substitution, parts, partial fractions, trig substitution in that order; differentiate answer to check; definite: substitute limits carefully.
