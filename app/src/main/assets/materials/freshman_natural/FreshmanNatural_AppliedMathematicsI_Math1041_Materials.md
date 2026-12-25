# Applied Mathematics I (Math1041) — Temhro Materials

## Notes

Simple notes for Ethiopian freshman Applied Mathematics I. Work each example, then use the flashcards and MCQs. Notation: vectors in bold style are written as components, e.g. u = (1, 2, 3); |u| is magnitude; u.v is dot product; u x v is cross product.

### Chapter 1: Vectors and Vector Spaces

#### 1.1 Scalars and vectors in R^2 and R^3
- Scalar: magnitude only (temperature, mass, speed). Vector: magnitude and direction (displacement, velocity, force).
- Component form: u = (u1, u2) in R^2, u = (u1, u2, u3) in R^3. Also u = u1 i + u2 j + u3 k.
- Vector from P to Q: PQ = Q - P (terminal minus initial).
- Equal vectors: same components. Zero vector: (0,0,0). Negative: -u reverses direction.
- Magnitude (norm): |u| = sqrt(u1^2+u2^2+u3^2). Unit vector: u/|u| (u nonzero).
- Worked example: u=(3,4,0). |u|=sqrt(9+16)=5. Unit vector = (3/5,4/5,0).
- Worked example: P=(1,2,3), Q=(4,0,5). PQ=(3,-2,2), |PQ|=sqrt(9+4+4)=sqrt(17).

#### 1.2 Vector addition and scalar multiplication
- Add/subtract componentwise: u+v=(u1+v1, u2+v2, u3+v3). Scalar multiple: c u=(c u1, c u2, c u3).
- Properties: u+v=v+u; (u+v)+w=u+(v+w); u+0=u; u+(-u)=0; c(u+v)=cu+cv; (c+d)u=cu+du; 1u=u.
- Parallel: v = c u for some scalar c. Same direction if c>0, opposite if c<0.
- Worked example: u=(1,-2,3), v=(4,0,-1). 2u-3v=(2-12, -4-0, 6+3)=(-10,-4,9).

#### 1.3 Dot product, angle, projection, direction cosines
- Dot product: u.v = u1v1+u2v2+u3v3 = |u||v|cos(theta), theta angle between them (0 to 180 degrees).
- Orthogonal (perpendicular) iff u.v=0. Acute angle iff u.v>0; obtuse iff u.v<0.
- Properties: u.v=v.u; u.(v+w)=u.v+u.w; (cu).v=c(u.v); u.u=|u|^2.
- Projection of u onto v: proj_v u = ((u.v)/(v.v)) v. Scalar component = (u.v)/|v|.
- Direction cosines: cos alpha=u1/|u|, cos beta=u2/|u|, cos gamma=u3/|u|; squares sum to 1.
- Worked example: u=(1,2,2), v=(2,-1,2). u.v=2-2+4=4. |u|=3, |v|=3, cos theta=4/9, theta=arccos(4/9).
- Worked example: proj of u=(2,3) onto v=(1,0) is ((2)/1)(1,0)=(2,0).

#### 1.4 Cross product and triple products
- u x v = (u2v3-u3v2, u3v1-u1v3, u1v2-u2v1). Determinant form with i,j,k first row.
- u x v is perpendicular to both u and v (right-hand rule). v x u = -(u x v). u x u = 0.
- |u x v| = |u||v|sin(theta) = area of parallelogram on u,v. Triangle area = half of that.
- Parallel iff u x v = 0 (in R^3). i x j=k, j x k=i, k x i=j; reverse order gives negative.
- Scalar triple product: u.(v x w) = determinant of rows u,v,w. Absolute value = volume of parallelepiped. Zero iff coplanar.
- Worked example: u=(1,0,0), v=(0,1,0): u x v=(0,0,1)=k, area=1.
- Worked example: u=(1,2,0), v=(0,1,3): u x v=(2*3-0*1, 0*0-1*3, 1*1-2*0)=(6,-3,1).

#### 1.5 Lines and planes in R^3
- Line through r0 direction d: r = r0 + t d (parametric). Symmetric form when components of d nonzero.
- Plane normal n=(a,b,c) through (x0,y0,z0): a(x-x0)+b(y-y0)+c(z-z0)=0, i.e. ax+by+cz=d.
- Distance from point to plane ax+by+cz=d: |ax0+by0+cz0-d|/sqrt(a^2+b^2+c^2).
- Angle between planes = angle between normals. Parallel planes: normals parallel. Perpendicular: normals dot = 0.
- Worked example: line r=(1,0,2)+t(2,1,-1); t=3 gives (7,3,-1).
- Worked example: plane through origin normal (2,3,6): 2x+3y+6z=0. Distance from origin to 2x+3y+6z=14 is 14/7=2.

#### 1.6 Vector spaces and subspaces
- Vector space: set with addition and scalar multiplication closed and satisfying axioms (commutativity, associativity, zero, negatives, distributive laws, 1u=u).
- Examples: R^n, polynomials P_n, m x n matrices, continuous functions, solutions of homogeneous system Ax=0.
- Subspace test: nonempty subset containing 0, closed under addition and scalar multiplication. Equivalently closed under all linear combinations.
- Not subspace example: {(x,y): x+y=1} does not contain (0,0). {(x,y): y=x^2} not closed under addition.
- Worked example: {(x,y,z): x+y+z=0} is subspace: contains 0; sums and scalar multiples still sum to 0.

#### 1.7 Linear dependence, independence, span
- Linear combination: c1v1+...+cnvn. Span: all such combinations.
- Independent: c1v1+...+cnvn=0 forces all ci=0. Dependent: some nontrivial combination is 0.
- Two vectors dependent iff one is multiple of other. Any set containing 0 is dependent. More vectors than dimension => dependent.
- Test: solve c1v1+...+cnvn=0; only trivial solution means independent. For n vectors in R^n, determinant nonzero iff independent.
- Worked example: (1,0),(0,1) independent. (1,2),(2,4) dependent since second = 2 x first.

#### 1.8 Basis and dimension
- Basis: independent set that spans. Dimension: number of basis vectors (same for every basis).
- dim R^n=n; dim P_n=n+1 (basis 1,x,...,x^n); dim m x n matrices = mn.
- Coordinates: writing v as combination of basis vectors gives unique coordinates.
- Worked example: (5,1)=3(1,1)+2(1,-1), so coordinates in basis {(1,1),(1,-1)} are (3,2).

### Chapter 2: Matrices and Determinants

#### 2.1 Definition and basic operations
- Matrix: rectangular array, m rows, n columns. Entry aij row i column j. Square if m=n.
- Types: row, column, zero, diagonal, identity I, upper/lower triangular, symmetric (A^T=A).
- Add/subtract only same size, entrywise. Scalar multiplication entrywise.
- Worked example: [1,2;3,4]+[0,1;1,0]=[1,3;4,4].

#### 2.2 Product of matrices and transpose
- AB defined when columns of A = rows of B. (AB)ij = row i of A dot column j of B. Size m x p if A m x n, B n x p.
- Properties: associative, distributive, but NOT commutative in general. AI=IA=A.
- Transpose: (A^T)ij=aji. (A+B)^T=A^T+B^T; (AB)^T=B^T A^T; (A^T)^T=A.
- Worked example: A=[1,2;3,4], B=[0,1;1,0]. AB=[2,1;4,3]. BA=[3,4;1,2]. Different, so order matters.

#### 2.3 Elementary row operations and echelon form
- Operations: swap rows; multiply row by nonzero number; add multiple of one row to another. They do not change solution set of a system.
- Echelon form: leading entries step to the right, zero rows at bottom. Reduced form: leading entries 1 and only nonzero in their columns.
- Gaussian elimination: augmented matrix -> echelon -> back substitution. Gauss-Jordan: -> reduced form.
- Worked example: x+y=3, x-y=1. Add equations: 2x=4, x=2, y=1.

#### 2.4 Rank of a matrix
- Rank: number of nonzero rows in echelon form = maximum independent rows = maximum independent columns.
- Rank <= min(m,n). Square n x n full rank n iff invertible iff det nonzero.
- Worked example: [1,2;2,4] rank 1 (row2=2 row1). [1,0;0,1] rank 2.

#### 2.5 Determinant and properties
- 2x2: det[a,b;c,d]=ad-bc. 3x3: cofactor expansion along any row/column.
- Minor Mij: determinant after deleting row i column j. Cofactor Cij=(-1)^(i+j)Mij.
- det(AB)=det A det B; det(A^T)=det A; det(kA)=k^n det A for n x n; triangular det = product of diagonal.
- Swap rows: sign flips. Multiply row by k: det multiplied by k. Add multiple of row to another: det unchanged. Equal/proportional rows: det=0.
- Worked example: det[2,3;1,4]=8-3=5. det[1,2,0;0,3,1;0,0,2]=1*3*2=6 (triangular).

#### 2.6 Inverse of a matrix
- A invertible (nonsingular) iff exists A^-1 with AA^-1=A^-1A=I iff det A != 0.
- 2x2 inverse: 1/(ad-bc) [d,-b;-c,a]. General: A^-1=adj(A)/det A, adj = transpose of cofactor matrix.
- Also find inverse by row-reducing [A|I] to [I|A^-1]. (AB)^-1=B^-1 A^-1. (A^-1)^-1=A.
- Worked example: A=[2,1;1,1], det=1, A^-1=[1,-1;-1,2]. Check AA^-1=I.

#### 2.7 Systems of linear equations
- System Ax=b. Homogeneous if b=0 (always x=0 solution; nontrivial iff rank < unknowns). Non-homogeneous otherwise.
- Consistent: at least one solution. Inconsistent: none (row 0 = nonzero in echelon form).
- Rank test: rank A < rank [A|b] => no solution. Equal ranks = n unknowns => unique. Equal ranks < n => infinitely many.
- Methods: Gaussian elimination, inverse method x=A^-1 b (square, det nonzero), Cramer's rule xi=det(Ai)/det(A).
- Worked example: 2x+y=5, x-y=1 => add: 3x=6, x=2, y=1.

#### 2.8 Eigenvalues and eigenvectors
- Ax = lambda x, x nonzero. Lambda eigenvalue, x eigenvector (direction unchanged, scaled by lambda).
- Find lambda from characteristic equation det(A-lambda I)=0. For each lambda solve (A-lambda I)x=0.
- Triangular matrix: eigenvalues are diagonal entries. Trace = sum eigenvalues. Det = product eigenvalues.
- Worked example: A=[2,0;0,3]. Eigenvalues 2 (vector (1,0)) and 3 (vector (0,1)).
- Worked example: A=[3,1;0,2]. Eigenvalues 3,2. For lambda=2: [1,1;0,0]x=0 => x+y=0, vector (1,-1).

### Chapter 3: Limits and Continuity

#### 3.1 Definition of limit
- lim x->a f(x)=L: f(x) arbitrarily close to L when x close to a, x != a. Value at a does not matter for limit.
- Estimate from table/graph; prove with epsilon-delta in theory. If values approach different numbers from sides, limit does not exist.

#### 3.2 Basic limit theorems
- Sum, difference, product, quotient (denominator limit nonzero), constant multiple, power/root laws.
- Direct substitution works for polynomials and rational functions where denominator nonzero.
- Factor and cancel for 0/0 rational forms. Rationalize with conjugate for roots.
- Standard: lim x->0 sin x/x=1; lim x->0 (1-cos x)/x=0; lim x->0 (e^x-1)/x=1; lim x->inf (1+1/x)^x=e.
- Squeeze theorem: g<=f<=h and g,h->L implies f->L.
- Worked example: lim x->2 (x^2-4)/(x-2)=lim (x+2)=4.
- Worked example: lim x->0 sin(5x)/x=5 lim sin(5x)/(5x)=5.

#### 3.3 One-sided limits
- Left lim x->a- and right lim x->a+. Two-sided limit exists iff both exist and equal.
- Worked example: |x|/x is -1 from left of 0, +1 from right, so limit at 0 does not exist.

#### 3.4 Infinite limits, limits at infinity, asymptotes
- Infinite limit: f grows without bound near a => vertical asymptote x=a (denominator zero, numerator nonzero).
- Limit at infinity: behavior as x-> +/-infinity. Rational: compare degrees. Equal degrees: ratio leading coefficients. Numerator degree smaller: 0. Larger: +/-infinity.
- Horizontal asymptote y=L if f->L at infinity. Exponential beats polynomial beats logarithm growth.
- Worked example: lim x->inf (3x^2+x)/(2x^2-1)=3/2. lim x->inf 5/x=0. lim x->3+ 1/(x-3)=+infinity.

#### 3.5 Continuity and Intermediate Value Theorem
- Continuous at a: f(a) defined, limit exists, limit=f(a). Continuous on interval: continuous at each point (one-sided at endpoints).
- Polynomials, sin, cos, exponential continuous everywhere. Rational/log/root continuous on domain.
- Discontinuities: removable (hole, limit exists), jump (one-sided limits differ), infinite (asymptote).
- IVT: continuous on [a,b] attains every value between f(a) and f(b); sign change guarantees a root.
- Worked example: f(x)=x+2 for x!=1, f(1)=k. Continuous at 1 iff k=3.
- Worked example: f(x)=x^3-x-1, f(1)=-1, f(2)=5, so root in (1,2) by IVT.

### Chapter 4: Derivatives and Applications

#### 4.1 Tangent, derivative, basic rules
- Tangent slope at a: f'(a). Tangent line: y=f(a)+f'(a)(x-a). Normal line slope -1/f'(a).
- Derivative: f'(x)=lim h->0 [f(x+h)-f(x)]/h. Instantaneous rate; velocity from position.
- Differentiable => continuous. Continuous need not be differentiable (corner, cusp, vertical tangent).
- Rules: constant 0; power n x^(n-1); constant multiple; sum/difference; product f'g+fg'; quotient (f'g-fg')/g^2.
- Worked example: f(x)=x^3-2x. f'(x)=3x^2-2. At x=2 slope=10, f(2)=4, tangent y=4+10(x-2).
- Worked example from definition: f(x)=x^2, [(x+h)^2-x^2]/h=2x+h -> 2x.

#### 4.2 Inverse, trigonometric, hyperbolic derivatives
- Inverse: (f^-1)'(y)=1/f'(x) where y=f(x).
- sin'=cos, cos'=-sin, tan'=sec^2, cot'=-csc^2, sec'=sec tan, csc'=-csc cot.
- arcsin'=1/sqrt(1-x^2), arccos'=-1/sqrt(1-x^2), arctan'=1/(1+x^2), arccot'=-1/(1+x^2).
- e^x'=e^x, a^x'=a^x ln a, ln x'=1/x, log_a x'=1/(x ln a).
- sinh x=(e^x-e^-x)/2, cosh x=(e^x+e^-x)/2, tanh=sinh/cosh. cosh^2-sinh^2=1.
- sinh'=cosh, cosh'=sinh, tanh'=sech^2. Inverse hyperbolic: arsinh'=1/sqrt(x^2+1), artanh'=1/(1-x^2).
- Worked example: d/dx arctan(3x)=3/(1+9x^2). d/dx sinh(2x)=2cosh(2x).

#### 4.3 Chain rule, implicit differentiation, rates
- Chain rule: d/dx f(g(x))=f'(g(x))g'(x). Work outside-in.
- Implicit: differentiate both sides w.r.t. x, y treated as function of x (d/dx y^2=2y y'), solve for y'.
- Logarithmic differentiation: take ln both sides for products/powers like x^x (derivative x^x(ln x+1)).
- Worked example: d/dx (x^2+1)^5=5(x^2+1)^4(2x)=10x(x^2+1)^4.
- Worked example: x^2+y^2=25 => 2x+2y y'=0 => y'=-x/y. At (3,4), y'=-3/4.

#### 4.4 Related rates, extrema, MVT, curve sketching
- Related rates: write relation, differentiate w.r.t. t, substitute values. Example: A=s^2 => dA/dt=2s ds/dt.
- Absolute extrema: largest/smallest values. Local extrema: largest/smallest nearby. Critical numbers: f'=0 or undefined in domain.
- EVT: continuous on [a,b] attains absolute extrema; check critical points and endpoints.
- Mean Value Theorem (MVT) and Rolle's theorem: Rolle: f(a)=f(b) => f'(c)=0 somewhere. MVT: f'(c)=(f(b)-f(a))/(b-a) somewhere.
- Increasing where f'>0, decreasing where f'<0. First derivative test: sign change decides local max/min.
- Concave up where f''>0, down where f''<0. Inflection: concavity changes. Second derivative test at critical point.
- Curve sketching: domain, intercepts, symmetry, asymptotes, f' sign (rise/fall, extrema), f'' sign (concavity, inflection), plot key points.
- Optimization: model in one variable, differentiate, critical points, check endpoints/context. Fixed perimeter rectangle: square maximizes area.
- Worked example: f(x)=x^3-3x. f'=3x^2-3=0 at x=+/-1. Local max f(-1)=2, local min f(1)=-2. f''=6x, inflection at 0.
- Worked example: s(t)=t^2-4t position. v=2t-4, zero at t=2; a=2 constant.

#### 4.5 Indeterminate forms and L'Hopital's rule
- Forms: 0/0, inf/inf directly; rewrite 0*inf, inf-inf as quotient; powers 0^0,1^inf,inf^0 via logarithm.
- L'Hopital: if f,g -> 0 or both -> +/-inf and lim f'/g' exists, then lim f/g = lim f'/g'. May repeat. Check form first.
- Worked example: lim x->0 sin x/x: derivatives cos x/1 -> 1.
- Worked example: lim x->inf ln x/x: (1/x)/1 -> 0.
- Worked example: lim x->0+ x ln x = lim ln x/(1/x) -> lim (1/x)/(-1/x^2)=lim -x=0.

### Chapter 5: Integration and Applications

#### 5.1 Indefinite integrals
- Antiderivative F: F'=f. Indefinite integral int f(x)dx=F(x)+C. Always include +C.
- Formulas: int x^n dx=x^(n+1)/(n+1)+C (n!=-1); int 1/x dx=ln|x|+C; int e^x dx=e^x+C; int a^x dx=a^x/ln a+C.
- int sin x dx=-cos x+C; int cos x dx=sin x+C; int sec^2 x dx=tan x+C; int csc^2 x dx=-cot x+C.
- Linearity: integral of sum/difference and constant multiples termwise. Check by differentiating.
- Worked example: int (3x^2-2x+5)dx=x^3-x^2+5x+C.

#### 5.2 Techniques of integration
- Substitution (reverse chain rule): u=g(x), du=g'(x)dx. Look for function times its derivative.
- By parts (reverse product rule): int u dv=uv-int v du. LIATE helps choose u. May repeat (e.g. x^2 e^x).
- Trig integrals: use identities; sin^2=(1-cos2x)/2, cos^2=(1+cos2x)/2; save one sin/cos factor when odd power.
- Partial fractions: proper rational function split by denominator factors: linear A/(x-a), repeated powers, irreducible quadratic (Ax+B)/(x^2+bx+c). Divide first if improper.
- Trig substitution: sqrt(a^2-x^2): x=a sin theta; sqrt(a^2+x^2): x=a tan theta; sqrt(x^2-a^2): x=a sec theta.
- Worked example: int 2x(x^2+1)^3 dx, u=x^2+1 => int u^3 du=u^4/4+C=(x^2+1)^4/4+C.
- Worked example: int x e^x dx by parts = x e^x - e^x + C.
- Worked example: int dx/(x(x+1)) = int [1/x - 1/(x+1)]dx = ln|x/(x+1)|+C.

#### 5.3 Integrals giving inverse trigonometric functions
- int dx/sqrt(a^2-x^2)=arcsin(x/a)+C. int dx/(a^2+x^2)=(1/a)arctan(x/a)+C.
- int dx/(x sqrt(x^2-a^2))=(1/a)arcsec(|x|/a)+C. Complete the square to reach these forms.
- By parts: int arcsin x dx=x arcsin x+sqrt(1-x^2)+C. int arctan x dx=x arctan x-(1/2)ln(1+x^2)+C. int ln x dx=x ln x-x+C.
- Worked example: int dx/(x^2+9)=(1/3)arctan(x/3)+C.

#### 5.4 Definite integral and Fundamental Theorem
- Definite integral: signed area, limit of Riemann sums. Below x-axis counts negative.
- Properties: int_a^a=0; reversing limits flips sign; int_a^b+int_b^c=int_a^c; linearity; if f>=g then int f>=int g.
- FTC1: d/dx int_a^x f(t)dt=f(x). With upper limit g(x): f(g(x))g'(x).
- FTC2: int_a^b f(x)dx=F(b)-F(a). Average value=(1/(b-a))int_a^b f.
- Worked example: int_0^2 x^2 dx=[x^3/3]_0^2=8/3. Average on [0,2] is (1/2)(8/3)=4/3.
- Worked example: d/dx int_0^(x^2) cos t dt=cos(x^2)(2x).

#### 5.5 Improper integrals
- Infinite interval: int_a^inf f=lim t->inf int_a^t f. Unbounded integrand: limit toward singular point.
- Converges if limit finite; diverges otherwise. p-test: int_1^inf dx/x^p converges iff p>1, value 1/(p-1) when p>1.
- int_0^1 dx/x^p converges iff p<1. Comparison test for positive functions.
- Worked example: int_1^inf dx/x^2=lim (1-1/t)=1, converges. int_1^inf dx/x=lim ln t, diverges.

#### 5.6 Applications: area, volume, arc length
- Area under curve (f>=0): int_a^b f dx. Between curves: int_a^b (top-bottom)dx. Find intersections for limits.
- Volume by disks about x-axis: V=pi int_a^b [f(x)]^2 dx. Washers: pi int (outer^2-inner^2)dx. Cross-section area A(x): V=int A(x)dx.
- Arc length: L=int_a^b sqrt(1+[f'(x)]^2)dx. Surface area of revolution: 2pi int f(x)sqrt(1+[f']^2)dx.
- Worked example: area between y=x and y=x^2 on [0,1]: int_0^1 (x-x^2)dx=1/2-1/3=1/6.
- Worked example: revolve y=x, 0<=x<=3, about x-axis: V=pi int_0^3 x^2 dx=9pi.
- Worked example: arc length y=3x, 0<=x<=1: int_0^1 sqrt(1+9)dx=sqrt(10).

### Exam strategy
- Vectors: dot for angle/orthogonal, cross for perpendicular/area, triple for volume/coplanar.
- Matrices: check sizes first; det nonzero decides inverse, unique solution, independence.
- Limits: substitute, factor, rationalize, degrees at infinity, standard trig limits, L'Hopital only for indeterminate quotients.
- Derivatives: identify outer/inner functions; sign charts for extrema and concavity; check endpoints on closed intervals.
- Integrals: try simplify, substitution, parts, partial fractions, trig substitution in that order; differentiate answer to check; definite: substitute limits carefully.


### Official module coverage

- Official table of contents checked: No MoSHE freshman common-course module for Math1041 was found online; the nationally harmonised engineering syllabus lists: 1 Vectors and Vector Spaces, 2 Matrices and Determinants, 3 Limit and Continuity, 4 Derivatives and Applications, 5 Integration, 6 Application of Integrals.
- Missing: none at chapter level; Chapter 5 here combines syllabus Chapters 5 and 6 (integration and its applications, including improper integrals, area, volume, arc length and surface area). Non-official/supplementary: Exam strategy section. Sequences and series appear in some harmonised aims statements but not in the chapter contents checked, so they are not presented as a chapter here.

## Flashcards

1. Q: What is a scalar? A: A quantity described by magnitude only, e.g. temperature, mass, speed.
2. Q: What is a vector? A: A quantity with both magnitude and direction, represented by components or an arrow.
3. Q: When are two vectors equal? A: When they have the same magnitude and same direction (same components), regardless of position.
4. Q: What is the zero vector? A: Vector with all components 0; magnitude 0, no definite direction.
5. Q: What is a unit vector? A: A vector of magnitude 1; u/|u| is the unit vector in direction of nonzero u.
6. Q: Standard unit vectors i, j, k? A: i=(1,0,0), j=(0,1,0), k=(0,0,1).
7. Q: Formula for magnitude of (a,b,c)? A: sqrt(a^2+b^2+c^2).
8. Q: Dot product formula in components? A: u.v = u1v1+u2v2+u3v3.
9. Q: Dot product geometric formula? A: u.v = |u||v|cos(theta).
10. Q: When are nonzero vectors orthogonal? A: Exactly when u.v = 0.
11. Q: Cross product direction? A: Perpendicular to both vectors, by right-hand rule.
12. Q: Magnitude of u x v? A: |u||v|sin(theta); equals area of parallelogram on u and v.
13. Q: u x v = ? in terms of v x u A: u x v = -(v x u) (anticommutative).
14. Q: Scalar triple product meaning? A: u.(v x w); absolute value is volume of parallelepiped on u,v,w.
15. Q: When are three vectors coplanar? A: When scalar triple product u.(v x w)=0.
16. Q: Parametric equation of a line? A: r = r0 + t d, where d is direction vector.
17. Q: Equation of a plane with normal n through r0? A: n.(r-r0)=0, i.e. ax+by+cz=d.
18. Q: Distance point to plane formula? A: |ax0+by0+cz0-d|/sqrt(a^2+b^2+c^2) for plane ax+by+cz=d.
19. Q: What is a vector space? A: A set closed under addition and scalar multiplication satisfying the vector space axioms.
20. Q: What is a subspace? A: A subset that is itself a vector space: contains 0, closed under addition and scalar multiplication.
21. Q: Linear combination definition? A: c1v1+...+cnvn with scalars ci.
22. Q: Linearly independent definition? A: c1v1+...+cnvn=0 only when all ci=0.
23. Q: Linearly dependent definition? A: Some nontrivial combination equals 0 (not all coefficients zero).
24. Q: What does span mean? A: Set of all linear combinations of the given vectors.
25. Q: Basis definition? A: Linearly independent set that spans the space.
26. Q: Dimension definition? A: Number of vectors in any basis.
27. Q: Dimension of R^n? A: n.
28. Q: Direction cosines? A: cos alpha, cos beta, cos gamma = components divided by magnitude; squares sum to 1.
29. Q: Projection formula proj_v u? A: ((u.v)/(v.v)) v.
30. Q: Parallel vectors condition? A: One is a scalar multiple of the other (cross product zero in R^3).
31. Q: What is a matrix? A: Rectangular array of numbers with m rows and n columns, size m x n.
32. Q: When can matrices be added? A: Only when same size; add corresponding entries.
33. Q: When is AB defined? A: When columns of A equal rows of B.
34. Q: Is matrix multiplication commutative? A: No, in general AB != BA.
35. Q: Transpose definition? A: (A^T)ij = Aji; rows become columns.
36. Q: (AB)^T equals? A: B^T A^T (order reverses).
37. Q: Identity matrix property? A: AI = IA = A.
38. Q: What is a diagonal matrix? A: Square matrix with zeros off the main diagonal.
39. Q: Symmetric matrix condition? A: A^T = A.
40. Q: Elementary row operations? A: Swap rows, multiply row by nonzero scalar, add multiple of one row to another.
41. Q: Row echelon form key feature? A: Leading entries move right as rows go down; zero rows at bottom.
42. Q: Rank definition? A: Number of nonzero rows in echelon form; max number of independent rows/columns.
43. Q: Determinant of 2x2 [a,b;c,d]? A: ad - bc.
44. Q: det(AB) equals? A: det(A)det(B).
45. Q: det(A^T) equals? A: det(A).
46. Q: Effect of swapping two rows on det? A: Sign changes.
47. Q: Effect of multiplying a row by k on det? A: Determinant multiplied by k.
48. Q: Cofactor definition? A: Cij = (-1)^(i+j) Mij where Mij is minor determinant.
49. Q: Adjoint (adjugate) definition? A: Transpose of cofactor matrix.
50. Q: Inverse formula via adjoint? A: A^-1 = adj(A)/det(A), when det != 0.
51. Q: Invertible iff? A: det(A) != 0 (square matrix).
52. Q: (AB)^-1 equals? A: B^-1 A^-1.
53. Q: Homogeneous system? A: Ax=0; always has trivial solution x=0.
54. Q: Consistent system? A: System with at least one solution.
55. Q: Cramer's rule formula? A: xi = det(Ai)/det(A), Ai replaces column i by b, det(A)!=0.
56. Q: Eigenvalue/eigenvector definition? A: Ax = lambda x with x nonzero; lambda eigenvalue, x eigenvector.
57. Q: Characteristic equation? A: det(A - lambda I)=0.
58. Q: Trace equals? A: Sum of diagonal entries; also sum of eigenvalues.
59. Q: Determinant and eigenvalues? A: det A = product of eigenvalues.
60. Q: What does limit x->a f(x)=L mean? A: f(x) gets arbitrarily close to L as x approaches a (x != a).
61. Q: One-sided limits and limit existence? A: Limit exists iff left and right limits exist and are equal.
62. Q: Basic limit laws? A: Limit of sum/product/quotient is sum/product/quotient of limits (denominator limit nonzero).
63. Q: Squeeze theorem? A: If g<=f<=h near a and g,h -> L, then f -> L.
64. Q: lim x->0 sin x / x? A: 1.
65. Q: lim x->0 (1-cos x)/x? A: 0.
66. Q: Vertical asymptote definition? A: Line x=a where f -> +/-infinity from at least one side.
67. Q: Horizontal asymptote definition? A: Line y=L where f(x)->L as x-> +/-infinity.
68. Q: Continuity at a: three conditions? A: f(a) defined, lim x->a f(x) exists, and limit equals f(a).
69. Q: Types of discontinuity? A: Removable, jump, infinite (essential).
70. Q: Intermediate Value Theorem? A: Continuous on [a,b] takes every value between f(a) and f(b).
71. Q: Polynomial continuity? A: Polynomials are continuous everywhere.
72. Q: Rational function continuity? A: Continuous wherever denominator is nonzero.
73. Q: Derivative definition? A: f'(x)=lim h->0 [f(x+h)-f(x)]/h.
74. Q: Derivative meaning geometrically? A: Slope of tangent line; instantaneous rate of change.
75. Q: Differentiable implies? A: Continuous (converse false, e.g. |x| at 0).
76. Q: Power rule? A: d/dx x^n = n x^(n-1).
77. Q: Product rule? A: (fg)' = f'g + fg'.
78. Q: Quotient rule? A: (f/g)' = (f'g - fg')/g^2.
79. Q: Chain rule? A: d/dx f(g(x)) = f'(g(x)) g'(x).
80. Q: Derivative of sin x, cos x? A: cos x and -sin x.
81. Q: Derivative of tan x? A: sec^2 x.
82. Q: Derivative of e^x, a^x? A: e^x and a^x ln a.
83. Q: Derivative of ln x? A: 1/x for x>0.
84. Q: Derivative of arcsin x? A: 1/sqrt(1-x^2).
85. Q: Derivative of arccos x? A: -1/sqrt(1-x^2).
86. Q: Derivative of arctan x? A: 1/(1+x^2).
87. Q: sinh x and cosh x definitions? A: sinh x=(e^x-e^-x)/2, cosh x=(e^x+e^-x)/2.
88. Q: cosh^2 x - sinh^2 x equals? A: 1.
89. Q: Derivative of sinh x, cosh x? A: cosh x and sinh x.
90. Q: Inverse function derivative? A: (f^-1)'(y) = 1/f'(x) where y=f(x).
91. Q: Implicit differentiation idea? A: Differentiate both sides w.r.t. x, treating y as function of x, solve for dy/dx.
92. Q: Critical number definition? A: c in domain where f'(c)=0 or f'(c) undefined.
93. Q: Fermat's theorem? A: Local extremum at interior c implies f'(c)=0 or undefined.
94. Q: Extreme Value Theorem? A: Continuous on closed bounded [a,b] attains absolute max and min.
95. Q: Rolle's theorem? A: Continuous [a,b], differentiable (a,b), f(a)=f(b) => some c with f'(c)=0.
96. Q: Mean Value Theorem? A: Some c in (a,b) with f'(c)=(f(b)-f(a))/(b-a).
97. Q: Increasing/decreasing test? A: f'>0 increasing, f'<0 decreasing on interval.
98. Q: First derivative test? A: Sign change + to -: local max; - to +: local min.
99. Q: Second derivative test? A: f'(c)=0 and f''(c)>0 local min; f''(c)<0 local max.
100. Q: Concavity test? A: f''>0 concave up, f''<0 concave down.
101. Q: Inflection point? A: Point where concavity changes (and tangent exists).
102. Q: L'Hopital's rule conditions? A: 0/0 or infinity/infinity form; limit of f/g equals limit of f'/g' when latter exists.
103. Q: Indeterminate forms list? A: 0/0, inf/inf, 0*inf, inf-inf, 0^0, 1^inf, inf^0.
104. Q: Antiderivative definition? A: F with F'=f; general form F+C on an interval.
105. Q: Integral of x^n (n!=-1)? A: x^(n+1)/(n+1)+C.
106. Q: Integral of 1/x? A: ln|x|+C.
107. Q: Integral of e^x? A: e^x+C.
108. Q: Integral of sin x, cos x? A: -cos x+C and sin x+C.
109. Q: Integral of sec^2 x? A: tan x+C.
110. Q: Substitution rule idea? A: Reverse chain rule: let u=g(x), du=g'(x)dx.
111. Q: Integration by parts formula? A: int u dv = uv - int v du.
112. Q: LIATE guideline? A: Choose u: Logarithmic, Inverse trig, Algebraic, Trig, Exponential.
113. Q: Partial fractions idea? A: Split rational function into simpler fractions over factors of denominator.
114. Q: Trig substitution for sqrt(a^2-x^2)? A: x=a sin theta.
115. Q: Trig substitution for sqrt(a^2+x^2)? A: x=a tan theta.
116. Q: Trig substitution for sqrt(x^2-a^2)? A: x=a sec theta.
117. Q: Integral of 1/(1+x^2)? A: arctan x+C.
118. Q: Integral of 1/sqrt(1-x^2)? A: arcsin x+C.
119. Q: Definite integral meaning? A: Signed area under curve; limit of Riemann sums.
120. Q: FTC Part 1? A: d/dx int_a^x f(t)dt = f(x).
121. Q: FTC Part 2? A: int_a^b f(x)dx = F(b)-F(a) for antiderivative F.
122. Q: Reversing integral limits? A: int_b^a = - int_a^b.
123. Q: Integral over zero width? A: int_a^a f = 0.
124. Q: Improper integral type 1? A: Infinite interval, e.g. int_a^inf f = lim t->inf int_a^t f.
125. Q: p-integral at infinity convergence? A: int_1^inf dx/x^p converges iff p>1.
126. Q: Area between curves? A: int_a^b [top - bottom] dx.
127. Q: Disk method volume? A: V = pi int_a^b [f(x)]^2 dx about x-axis.
128. Q: Washer method volume? A: V = pi int [outer^2 - inner^2] dx.
129. Q: Arc length formula? A: L = int_a^b sqrt(1+[f'(x)]^2) dx.
130. Q: Average value of f on [a,b]? A: (1/(b-a)) int_a^b f(x)dx.
131. Q: Normal line slope vs tangent slope m? A: -1/m (perpendicular), if m nonzero.
132. Q: Velocity and acceleration from position s(t)? A: v=s'(t), a=v'(t)=s''(t).
133. Q: Related rates method? A: Relate quantities, differentiate w.r.t. time, substitute known values/rates.
134. Q: Optimization method? A: Model quantity in one variable, find critical points, check endpoints/context.
135. Q: Compute u x v for u=(-5, 6, 3), v=(4, -2, -1). A: (0, 7, -14)
136. Q: Dimension of space of 2x2 matrices? A: 4
137. Q: Evaluate lim x->infinity (7x^2+1)/(x^2+3). A: 7
138. Q: Integrate e^(6x) dx. A: e^(6x)/6+C
139. Q: Evaluate lim x->8 (x^2-64)/(x-8). A: 16
140. Q: Arc length of y=8x from 0 to 1? A: sqrt(65)
141. Q: Inflection x-value of f(x)=x^3-12x^2? A: 4
142. Q: Differentiate tan(2x). A: 2sec^2(2x)
143. Q: Differentiate cos(5x). A: -5sin(5x)
144. Q: Integrate 16x(x^2+1)^7 dx. A: (x^2+1)^8+C
145. Q: Evaluate lim x->0 sin(5x)/x. A: 5
146. Q: Vector from P=(2, 4, -5) to Q=(2, 0, -3)? A: (0, -4, 2)
147. Q: Scalar projection of (8,8) onto (1,0)? A: 8
148. Q: Inflection x-value of f(x)=x^3-15x^2? A: 5
149. Q: Integrate x^5 dx. A: x^6/6+C
150. Q: Eigenvalues of triangular matrix [3,5;0,-1]? A: 3 and -1
151. Q: Determinant of triangular matrix [-5,1,2;0,3,3;0,0,0]? A: 0
152. Q: Evaluate lim x->0 sin(4x)/x. A: 4
153. Q: Evaluate improper integral 1 to infinity of dx/x^6. A: 1/5
154. Q: Compute u . v for u=(6, -2, 1), v=(-6, -6, 2). A: -22
155. Q: Differentiate f(x)=x^2+(1)x. A: 2x+(1)
156. Q: Volume revolving y=x, 0<=x<=5, about x-axis? A: 125/3pi
157. Q: Differentiate ln(7x) for x>0. A: 1/x
158. Q: Integrate sec^2(4x) dx. A: tan(4x)/4+C
159. Q: Eigenvalues of triangular matrix [5,4;0,4]? A: 5 and 4
160. Q: Differentiate sin(3x). A: 3cos(3x)
161. Q: Differentiate f(x)=x^3+(-2)x. A: 3x^2+(-2)
162. Q: Evaluate lim x->-1 (x^2+(2)x). A: -1
163. Q: Evaluate lim x->7 (x^2-49)/(x-7). A: 14
164. Q: Compute -3u for u=(-6, -6, -5). A: (18, 18, 15)
165. Q: Integrate x^1 dx. A: x^2/2+C
166. Q: Dimension of space of 7x7 matrices? A: 49
167. Q: Average value of f(x)=6x on [0,2]? A: 6
168. Q: Differentiate sin(6x). A: 6cos(6x)
169. Q: Differentiate tan(8x). A: 8sec^2(8x)
170. Q: Integrate 8x(x^2+1)^3 dx. A: (x^2+1)^4+C
171. Q: Integrate cos(3x) dx. A: sin(3x)/3+C
172. Q: Integrate cos(2x) dx. A: sin(2x)/2+C
173. Q: Second derivative of x^7? A: 42x^5
174. Q: Second derivative of x^3? A: 6x^1
175. Q: Compute u . v for u=(-6, 5, -3), v=(-6, -3, -2). A: 27
176. Q: Differentiate tan(5x). A: 5sec^2(5x)
177. Q: Integrate 1/(x^2+9) dx. A: (1/3)arctan(x/3)+C
178. Q: Derivative of arcsin(4x)? A: 4/sqrt(1-16x^2)
179. Q: Integrate 1/(x^2+4) dx. A: (1/2)arctan(x/2)+C
180. Q: Find critical number of f(x)=x^2-12x. A: x=6 (minimum)
181. Q: Volume revolving y=x, 0<=x<=3, about x-axis? A: 9pi
182. Q: Integrate 6x(x^2+1)^2 dx. A: (x^2+1)^3+C
183. Q: Compute u . v for u=(-6, 3, -3), v=(-5, 3, 0). A: 39
184. Q: Solve 0x+(3)y=9, -2x+(1)y=1. A: x=1, y=3
185. Q: Integrate x^6 dx. A: x^7/7+C
186. Q: Integrate sin(5x) dx. A: -cos(5x)/5+C
187. Q: Find magnitude of (-9,12,0). A: 15
188. Q: Evaluate lim x->0 sin(6x)/x. A: 6
189. Q: Evaluate improper integral 1 to infinity of dx/x^2. A: 1
190. Q: Compute 6u for u=(5, 6, 0). A: (30, 36, 0)
191. Q: Integrate 1/(x^2+25) dx. A: (1/5)arctan(x/5)+C
192. Q: d/dx of integral 0 to x of t^2 dt? A: x^2
193. Q: Integrate sec^2(8x) dx. A: tan(8x)/8+C
194. Q: Evaluate lim x->infinity (6x+1)/(3x+2). A: 2
195. Q: Compute u . v for u=(-5, -5, -4), v=(-3, 0, -3). A: 27
196. Q: Find magnitude of (3,4,0). A: 5
197. Q: Compute u x v for u=(1, -5, -1), v=(4, -5, -5). A: (20, 1, 15)
198. Q: d/dx of integral 0 to x of t^5 dt? A: x^5
199. Q: Compute u x v for u=(4, 4, -2), v=(1, 0, -5). A: (-20, 18, -4)
200. Q: Compute u x v for u=(5, 5, 5), v=(0, 0, -2). A: (-10, 10, 0)
201. Q: Differentiate (x^2+1)^3. A: 6x(x^2+1)^2
202. Q: Find critical number of f(x)=x^2-6x. A: x=3 (minimum)
203. Q: Differentiate cos(3x). A: -3sin(3x)
204. Q: Average value of f(x)=2x on [0,2]? A: 2
205. Q: Find critical number of f(x)=x^2-8x. A: x=4 (minimum)
206. Q: Evaluate improper integral 1 to infinity of dx/x^4. A: 1/3
207. Q: Evaluate lim x->infinity (7x+1)/(8x+2). A: 7/8
208. Q: Evaluate lim x->0 sin(8x)/x. A: 8
209. Q: Derivative of arcsin(3x)? A: 3/sqrt(1-9x^2)
210. Q: Evaluate lim x->infinity (4x+1)/(5x+2). A: 4/5
211. Q: Evaluate lim x->infinity (6x+1)/(4x+2). A: 3/2
212. Q: Evaluate lim x->infinity (4x^2+1)/(x^2+3). A: 4
213. Q: Differentiate f(x)=x^5+(-1)x. A: 5x^4+(-1)
214. Q: Evaluate lim x->5 (x^2-25)/(x-5). A: 10
215. Q: Slope of tangent to y=x^2 at x=5? A: 10
216. Q: Solve -3x+(-1)y=-19, 1x+(-1)y=1. A: x=5, y=4
217. Q: Determinant of triangular matrix [-1,1,2;0,-2,3;0,0,-1]? A: -2
218. Q: d/dx of integral 0 to x of t^7 dt? A: x^7
219. Q: Integrate 1/(x^2+16) dx. A: (1/4)arctan(x/4)+C
220. Q: Average value of f(x)=8x on [0,2]? A: 8
221. Q: Differentiate ln(3x) for x>0. A: 1/x
222. Q: Volume revolving y=x, 0<=x<=6, about x-axis? A: 72pi
223. Q: Differentiate tan(4x). A: 4sec^2(4x)
224. Q: Vector from P=(-1, -5, 5) to Q=(-2, -2, -3)? A: (-1, 3, -8)
225. Q: Scalar projection of (6,5) onto (1,0)? A: 6
226. Q: Integrate cos(5x) dx. A: sin(5x)/5+C
227. Q: Differentiate (x^2+1)^4. A: 8x(x^2+1)^3
228. Q: Slope of tangent to y=x^2 at x=8? A: 16
229. Q: Evaluate lim x->infinity (1x^2+1)/(x^2+3). A: 1
230. Q: Evaluate lim x->infinity (2x^2+1)/(x^2+3). A: 2
231. Q: Derivative of arctan(4x)? A: 4/(1+16x^2)
232. Q: Evaluate lim x->infinity (1x+1)/(5x+2). A: 1/5
233. Q: Vector from P=(-2, 2, -4) to Q=(-2, -3, -2)? A: (0, -5, 2)
234. Q: Integrate sec^2(5x) dx. A: tan(5x)/5+C
235. Q: Scalar projection of (3,8) onto (1,0)? A: 3
236. Q: Evaluate lim x->4 (x^2-16)/(x-4). A: 8
237. Q: Find magnitude of (9,12,0). A: 15
238. Q: Determinant of triangular matrix [5,1,2;0,4,3;0,0,4]? A: 80
239. Q: Scalar projection of (7,3) onto (1,0)? A: 7
240. Q: Differentiate (x^2+1)^8. A: 16x(x^2+1)^7
241. Q: Eigenvalues of triangular matrix [1,3;0,0]? A: 1 and 0
242. Q: Derivative of arcsin(5x)? A: 5/sqrt(1-25x^2)
243. Q: Evaluate lim x->-3 (x^2+(-3)x). A: 18
244. Q: Arc length of y=7x from 0 to 1? A: sqrt(50)
245. Q: Determinant of triangular matrix [-4,1,2;0,-1,3;0,0,0]? A: 0
246. Q: Area between y=x and y=x^2 scaled: evaluate integral 0 to 1 of 8(x-x^2) dx. A: 4/3
247. Q: What is the trace of [-2, -1; -4, -5]? A: -7
248. Q: Integrate sin(2x) dx. A: -cos(2x)/2+C
249. Q: Evaluate lim x->-5 (x^2+(1)x). A: 20
250. Q: Integrate x^8 dx. A: x^9/9+C
251. Q: Compute u x v for u=(-3, -3, -4), v=(3, 1, 0). A: (4, -12, 6)
252. Q: Differentiate (x^2+1)^7. A: 14x(x^2+1)^6
253. Q: Average value of f(x)=4x on [0,2]? A: 4
254. Q: Determinant of triangular matrix [1,1,2;0,-1,3;0,0,2]? A: -2
255. Q: Differentiate sin(4x). A: 4cos(4x)
256. Q: Differentiate f(x)=x^2+(-4)x. A: 2x+(-4)
257. Q: Evaluate lim x->infinity (5x+1)/(7x+2). A: 5/7
258. Q: Differentiate sin(2x). A: 2cos(2x)
259. Q: Scalar projection of (1,8) onto (1,0)? A: 1
260. Q: Differentiate ln(2x) for x>0. A: 1/x
261. Q: Eigenvalues of triangular matrix [-3,-5;0,3]? A: -3 and 3
262. Q: Integrate 1/(x+3) dx. A: ln|x+3|+C
263. Q: Inflection x-value of f(x)=x^3-21x^2? A: 7
264. Q: Second derivative of x^6? A: 30x^4
265. Q: Dimension of space of 8x8 matrices? A: 64
266. Q: Differentiate (x^2+1)^2. A: 4x(x^2+1)^1
267. Q: Slope of tangent to y=x^2 at x=3? A: 6
268. Q: Compute -3u for u=(6, -2, 3). A: (-18, 6, -9)
269. Q: Compute 2u for u=(0, -3, 0). A: (0, -6, 0)
270. Q: Eigenvalues of triangular matrix [2,-2;0,-1]? A: 2 and -1
271. Q: Evaluate integral from 0 to 3 of x^2 dx. A: 9
272. Q: Integrate e^(7x) dx. A: e^(7x)/7+C
273. Q: What is the trace of [1, 4; 3, 3]? A: 4
274. Q: Integrate 12x(x^2+1)^5 dx. A: (x^2+1)^6+C
275. Q: What is the trace of [3, -2; 0, 3]? A: 6
276. Q: Evaluate lim x->2 (x^2-4)/(x-2). A: 4
277. Q: Evaluate lim x->4 (x^2+(-1)x). A: 12
278. Q: d/dx of integral 0 to x of t^3 dt? A: x^3
279. Q: Determinant of triangular matrix [-4,1,2;0,4,3;0,0,-4]? A: 64
280. Q: Inflection x-value of f(x)=x^3-3x^2? A: 1
281. Q: Integrate e^(2x) dx. A: e^(2x)/2+C
282. Q: Evaluate lim x->0 sin(2x)/x. A: 2
283. Q: Integrate x^3 dx. A: x^4/4+C
284. Q: Eigenvalues of triangular matrix [0,-4;0,0]? A: 0 and 0
285. Q: Evaluate lim x->infinity (6x+1)/(7x+2). A: 6/7
286. Q: Compute 1u for u=(-3, 1, -2). A: (-3, 1, -2)
287. Q: Evaluate lim x->infinity (5x+1)/(2x+2). A: 5/2
288. Q: Derivative of arctan(2x)? A: 2/(1+4x^2)
289. Q: Scalar projection of (1,1) onto (1,0)? A: 1
290. Q: Evaluate integral from 0 to 6 of x^2 dx. A: 72
291. Q: Inflection x-value of f(x)=x^3-6x^2? A: 2
292. Q: Evaluate lim x->infinity (7x+1)/(6x+2). A: 7/6
293. Q: Differentiate f(x)=x^7+(-3)x. A: 7x^6+(-3)
294. Q: Integrate x^9 dx. A: x^10/10+C
295. Q: Integrate sin(7x) dx. A: -cos(7x)/7+C
296. Q: Integrate e^(5x) dx. A: e^(5x)/5+C
297. Q: Area between y=x and y=x^2 scaled: evaluate integral 0 to 1 of 5(x-x^2) dx. A: 5/6
298. Q: Average value of f(x)=5x on [0,2]? A: 5
299. Q: Evaluate improper integral 1 to infinity of dx/x^3. A: 1/2
300. Q: What is the trace of [-3, 1; -1, 5]? A: 2
301. Q: Compute 1u for u=(6, -5, -4). A: (6, -5, -4)
302. Q: Determinant of triangular matrix [2,1,2;0,-4,3;0,0,-2]? A: 16
303. Q: Integrate 1/(x^2+64) dx. A: (1/8)arctan(x/8)+C
304. Q: Eigenvalues of triangular matrix [2,3;0,-4]? A: 2 and -4
305. Q: Compute -2u for u=(3, 1, 3). A: (-6, -2, -6)
306. Q: Second derivative of x^2? A: 2
307. Q: Compute u x v for u=(-2, 5, 4), v=(-4, -4, -5). A: (-9, -26, 28)
308. Q: Eigenvalues of triangular matrix [6,2;0,2]? A: 6 and 2
309. Q: Area between y=x and y=x^2 scaled: evaluate integral 0 to 1 of 4(x-x^2) dx. A: 2/3
310. Q: Derivative of arctan(8x)? A: 8/(1+64x^2)
311. Q: Compute u . v for u=(-1, -1, -5), v=(3, -3, -4). A: 20
312. Q: Find magnitude of (6,8,0). A: 10
313. Q: Eigenvalues of triangular matrix [6,5;0,-1]? A: 6 and -1
314. Q: Solve 1x+(0)y=-1, 2x+(-2)y=-12. A: x=-1, y=5
315. Q: Compute u x v for u=(-2, -3, 0), v=(4, 0, -4). A: (12, -8, 12)
316. Q: Scalar projection of (4,5) onto (1,0)? A: 4
317. Q: Integrate x^7 dx. A: x^8/8+C
318. Q: Evaluate lim x->infinity (6x^2+1)/(x^2+3). A: 6
319. Q: Find magnitude of (-8,15,0). A: 17
320. Q: Integrate e^(8x) dx. A: e^(8x)/8+C
321. Q: Evaluate integral from 0 to 2 of x^2 dx. A: 8/3
322. Q: Evaluate lim x->infinity (5x^2+1)/(x^2+3). A: 5
323. Q: Differentiate cos(6x). A: -6sin(6x)
324. Q: Derivative of arctan(5x)? A: 5/(1+25x^2)
325. Q: Integrate 1/(x^2+36) dx. A: (1/6)arctan(x/6)+C
326. Q: Evaluate integral from 0 to 7 of x^2 dx. A: 343/3
327. Q: Evaluate lim x->infinity (1x+1)/(2x+2). A: 1/2
328. Q: Scalar projection of (2,5) onto (1,0)? A: 2
329. Q: Compute -6u for u=(-3, 4, 6). A: (18, -24, -36)
330. Q: Arc length of y=5x from 0 to 1? A: sqrt(26)
331. Q: Derivative of arctan(1x)? A: 1/(1+1x^2)
332. Q: Differentiate tan(6x). A: 6sec^2(6x)
333. Q: Evaluate improper integral 1 to infinity of dx/x^8. A: 1/7
334. Q: Vector from P=(1, 4, 5) to Q=(5, 4, 5)? A: (4, 0, 0)
335. Q: Evaluate lim x->infinity (8x+1)/(2x+2). A: 4
336. Q: Area between y=x and y=x^2 scaled: evaluate integral 0 to 1 of 2(x-x^2) dx. A: 1/3
337. Q: Evaluate integral from 0 to 5 of x^2 dx. A: 125/3
338. Q: Evaluate lim x->3 (x^2+(5)x). A: 24
339. Q: Derivative of arcsin(2x)? A: 2/sqrt(1-4x^2)
340. Q: Scalar projection of (5,8) onto (1,0)? A: 5
341. Q: Integrate sin(6x) dx. A: -cos(6x)/6+C
342. Q: Eigenvalues of triangular matrix [2,0;0,-4]? A: 2 and -4
343. Q: Integrate e^(4x) dx. A: e^(4x)/4+C
344. Q: Area between y=x and y=x^2 scaled: evaluate integral 0 to 1 of 7(x-x^2) dx. A: 7/6
345. Q: Differentiate tan(7x). A: 7sec^2(7x)
346. Q: Integrate sec^2(2x) dx. A: tan(2x)/2+C
347. Q: Average value of f(x)=3x on [0,2]? A: 3
348. Q: Compute u x v for u=(-1, 5, 3), v=(-2, 4, -5). A: (-37, -11, 6)
349. Q: Integrate cos(7x) dx. A: sin(7x)/7+C
350. Q: Eigenvalues of triangular matrix [-2,0;0,0]? A: -2 and 0
351. Q: Eigenvalues of triangular matrix [4,-5;0,4]? A: 4 and 4
352. Q: Integrate cos(4x) dx. A: sin(4x)/4+C
353. Q: Differentiate tan(3x). A: 3sec^2(3x)
354. Q: Evaluate lim x->-3 (x^2+(-2)x). A: 15
355. Q: Dimension of space of 3x3 matrices? A: 9
356. Q: Evaluate lim x->infinity (3x+1)/(8x+2). A: 3/8
357. Q: Find critical number of f(x)=x^2-2x. A: x=1 (minimum)
358. Q: Differentiate cos(7x). A: -7sin(7x)
359. Q: Volume revolving y=x, 0<=x<=1, about x-axis? A: 1/3pi
360. Q: Compute -4u for u=(3, -3, -5). A: (-12, 12, 20)
361. Q: Evaluate integral from 0 to 1 of x^2 dx. A: 1/3
362. Q: Evaluate lim x->infinity (4x+1)/(2x+2). A: 2
363. Q: Differentiate (x^2+1)^5. A: 10x(x^2+1)^4
364. Q: Find critical number of f(x)=x^2-10x. A: x=5 (minimum)
365. Q: Integrate e^(3x) dx. A: e^(3x)/3+C
366. Q: Volume revolving y=x, 0<=x<=2, about x-axis? A: 8/3pi
367. Q: Determinant of triangular matrix [2,1,2;0,-3,3;0,0,4]? A: -24
368. Q: Derivative of arctan(6x)? A: 6/(1+36x^2)
369. Q: Compute u x v for u=(2, 2, 0), v=(1, -1, 4). A: (8, -8, -4)
370. Q: Solve -3x+(2)y=14, -1x+(2)y=10. A: x=-2, y=4
371. Q: Differentiate ln(6x) for x>0. A: 1/x
372. Q: Integrate sec^2(6x) dx. A: tan(6x)/6+C
373. Q: Compute det of [2, 5; -1, -1]. A: 3
374. Q: Compute 2u for u=(1, 3, 5). A: (2, 6, 10)
375. Q: Evaluate lim x->3 (x^2+(1)x). A: 12
376. Q: Compute det of [1, 4; -2, 0]. A: 8
377. Q: Differentiate sin(8x). A: 8cos(8x)
378. Q: Integrate sec^2(3x) dx. A: tan(3x)/3+C
379. Q: Differentiate cos(4x). A: -4sin(4x)
380. Q: Derivative of arcsin(8x)? A: 8/sqrt(1-64x^2)
381. Q: Evaluate improper integral 1 to infinity of dx/x^7. A: 1/6
382. Q: Dimension of space of 6x6 matrices? A: 36
383. Q: Vector from P=(-2, -4, 0) to Q=(-1, -1, 0)? A: (1, 3, 0)
384. Q: Integrate 1/(x^2+49) dx. A: (1/7)arctan(x/7)+C
385. Q: Integrate 4x(x^2+1)^1 dx. A: (x^2+1)^2+C
386. Q: Compute det of [5, -3; -1, 0]. A: -3
387. Q: Integrate sin(4x) dx. A: -cos(4x)/4+C
388. Q: Compute det of [2, -4; 2, -1]. A: 6
389. Q: Compute u x v for u=(5, -3, -6), v=(-5, 4, -2). A: (30, 40, 5)
390. Q: Compute u x v for u=(4, -1, 4), v=(-4, 2, -1). A: (-7, -12, 4)
391. Q: Evaluate lim x->infinity (3x^2+1)/(x^2+3). A: 3
392. Q: Scalar projection of (6,6) onto (1,0)? A: 6
393. Q: Compute det of [-3, -4; -2, -4]. A: 4
394. Q: Compute -3u for u=(5, 6, 1). A: (-15, -18, -3)
395. Q: Differentiate cos(2x). A: -2sin(2x)
396. Q: Vector from P=(-1, 0, 0) to Q=(1, -2, 1)? A: (2, -2, 1)
397. Q: Evaluate lim x->3 (x^2-9)/(x-3). A: 6
398. Q: Evaluate lim x->infinity (3x+1)/(7x+2). A: 3/7
399. Q: Inflection x-value of f(x)=x^3-18x^2? A: 6
400. Q: Compute u x v for u=(0, -5, -2), v=(4, -3, -5). A: (19, -8, 20)
401. Q: Evaluate lim x->3 (x^2+(0)x). A: 9
402. Q: Second derivative of x^8? A: 56x^6
403. Q: Scalar projection of (5,3) onto (1,0)? A: 5
404. Q: Compute u . v for u=(-3, 4, -4), v=(-2, 4, 1). A: 18
405. Q: Compute u x v for u=(6, 6, -2), v=(-3, -3, -6). A: (-42, 42, 0)
406. Q: Volume revolving y=x, 0<=x<=4, about x-axis? A: 64/3pi
407. Q: Scalar projection of (8,3) onto (1,0)? A: 8
408. Q: Solve -1x+(1)y=-2, -3x+(-2)y=-16. A: x=4, y=2
409. Q: Differentiate f(x)=x^2+(0)x. A: 2x+(0)
410. Q: Integrate 1/(x+6) dx. A: ln|x+6|+C
411. Q: Integrate x^4 dx. A: x^5/5+C
412. Q: Differentiate f(x)=x^9+(0)x. A: 9x^8+(0)
413. Q: Integrate 10x(x^2+1)^4 dx. A: (x^2+1)^5+C
414. Q: Compute u x v for u=(4, 0, 1), v=(-3, -3, -6). A: (3, 21, -12)
415. Q: Scalar projection of (8,1) onto (1,0)? A: 8
416. Q: What is the trace of [-3, -2; 0, 5]? A: 2
417. Q: Compute det of [-5, 4; 1, 5]. A: -29
418. Q: Evaluate improper integral 1 to infinity of dx/x^5. A: 1/4
419. Q: Evaluate lim x->infinity (8x^2+1)/(x^2+3). A: 8
420. Q: Scalar projection of (7,4) onto (1,0)? A: 7
421. Q: Compute det of [2, -4; -4, -4]. A: -24
422. Q: Differentiate f(x)=x^6+(3)x. A: 6x^5+(3)
423. Q: Compute 2u for u=(6, -5, 5). A: (12, -10, 10)
424. Q: Eigenvalues of triangular matrix [1,5;0,6]? A: 1 and 6
425. Q: Slope of tangent to y=x^2 at x=2? A: 4
426. Q: Evaluate lim x->0 sin(3x)/x. A: 3
427. Q: Compute -1u for u=(5, -4, 2). A: (-5, 4, -2)
428. Q: d/dx of integral 0 to x of t^8 dt? A: x^8
429. Q: Second derivative of x^5? A: 20x^3
430. Q: Solve -1x+(3)y=9, 2x+(3)y=0. A: x=-3, y=2
431. Q: Solve 3x+(-3)y=-24, 0x+(-2)y=-8. A: x=-4, y=4
432. Q: Inflection x-value of f(x)=x^3-9x^2? A: 3
433. Q: What is the trace of [4, 2; 4, 0]? A: 4
434. Q: What is the trace of [-1, -4; 1, -2]? A: -3
435. Q: What is the trace of [-2, 1; -5, 2]? A: 0
436. Q: Arc length of y=6x from 0 to 1? A: sqrt(37)
437. Q: Differentiate (x^2+1)^6. A: 12x(x^2+1)^5
438. Q: What is the trace of [4, -5; 5, 5]? A: 9
439. Q: Differentiate sin(5x). A: 5cos(5x)
440. Q: Solve 0x+(3)y=-6, -2x+(-1)y=0. A: x=1, y=-2
441. Q: d/dx of integral 0 to x of t^4 dt? A: x^4
442. Q: Vector from P=(-1, 2, -3) to Q=(-5, -2, -1)? A: (-4, -4, 2)
443. Q: Evaluate lim x->4 (x^2+(-3)x). A: 4
444. Q: Integrate 1/(x+7) dx. A: ln|x+7|+C
445. Q: Compute u . v for u=(3, 1, 1), v=(0, -2, 4). A: 2
446. Q: Integrate 1/(x+8) dx. A: ln|x+8|+C
447. Q: Vector from P=(-4, -2, -5) to Q=(-2, -4, -2)? A: (2, -2, 3)
448. Q: Compute -6u for u=(-3, 3, 3). A: (18, -18, -18)
449. Q: Integrate cos(6x) dx. A: sin(6x)/6+C
450. Q: Eigenvalues of triangular matrix [-2,4;0,3]? A: -2 and 3
451. Q: Vector from P=(-5, 3, -5) to Q=(0, 1, 2)? A: (5, -2, 7)
452. Q: Arc length of y=3x from 0 to 1? A: sqrt(10)
453. Q: Find critical number of f(x)=x^2-4x. A: x=2 (minimum)
454. Q: Differentiate f(x)=x^5+(-4)x. A: 5x^4+(-4)
455. Q: Vector from P=(0, 5, 2) to Q=(2, -5, 2)? A: (2, -10, 0)
456. Q: Differentiate f(x)=x^9+(-4)x. A: 9x^8+(-4)
457. Q: Integrate 14x(x^2+1)^6 dx. A: (x^2+1)^7+C
458. Q: Determinant of triangular matrix [2,1,2;0,-5,3;0,0,-2]? A: 20
459. Q: Evaluate lim x->0 sin(7x)/x. A: 7
460. Q: Compute det of [4, -4; 5, -1]. A: 16
461. Q: Integrate cos(8x) dx. A: sin(8x)/8+C
462. Q: Compute u . v for u=(-5, 1, -2), v=(0, -4, 1). A: -6
463. Q: Vector from P=(1, 3, 1) to Q=(1, 2, 1)? A: (0, -1, 0)
464. Q: Evaluate lim x->2 (x^2+(5)x). A: 14
465. Q: Compute u . v for u=(2, -4, -1), v=(6, 5, -4). A: -4
466. Q: Determinant of triangular matrix [3,1,2;0,-4,3;0,0,0]? A: 0
467. Q: Vector from P=(2, -3, -5) to Q=(-2, -2, -3)? A: (-4, 1, 2)
468. Q: Evaluate lim x->-1 (x^2+(-3)x). A: 4
469. Q: Evaluate lim x->-5 (x^2+(0)x). A: 25
470. Q: Evaluate lim x->6 (x^2-36)/(x-6). A: 12
471. Q: Slope of tangent to y=x^2 at x=7? A: 14
472. Q: Differentiate sin(7x). A: 7cos(7x)
473. Q: Area between y=x and y=x^2 scaled: evaluate integral 0 to 1 of 6(x-x^2) dx. A: 1
474. Q: What is the trace of [-2, -2; -2, 4]? A: 2
475. Q: Compute det of [0, -2; 2, 0]. A: 4
476. Q: Differentiate f(x)=x^3+(0)x. A: 3x^2+(0)
477. Q: Compute det of [-2, -5; -1, 4]. A: -13
478. Q: Compute u . v for u=(-3, 1, -2), v=(-4, 0, -1). A: 14
479. Q: Find magnitude of (-6,8,0). A: 10
480. Q: Evaluate lim x->-5 (x^2+(-2)x). A: 35
481. Q: What is the trace of [3, -3; -3, 0]? A: 3
482. Q: d/dx of integral 0 to x of t^6 dt? A: x^6
483. Q: Arc length of y=4x from 0 to 1? A: sqrt(17)
484. Q: Vector from P=(2, -1, -5) to Q=(-1, 2, -1)? A: (-3, 3, 4)
485. Q: What is the trace of [2, 3; 2, -3]? A: -1
486. Q: Differentiate f(x)=x^5+(1)x. A: 5x^4+(1)
487. Q: Determinant of triangular matrix [2,1,2;0,-2,3;0,0,3]? A: -12
488. Q: Vector from P=(3, 0, 3) to Q=(-1, 2, -4)? A: (-4, 2, -7)
489. Q: Compute u . v for u=(-4, -1, -6), v=(-6, 5, 6). A: -17
490. Q: Evaluate lim x->-4 (x^2+(3)x). A: 4
491. Q: Determinant of triangular matrix [-1,1,2;0,2,3;0,0,-2]? A: 4
492. Q: Integrate 1/(x+4) dx. A: ln|x+4|+C
493. Q: Compute det of [-3, 4; 3, 0]. A: -12
494. Q: What is the trace of [0, 2; -4, 3]? A: 3
495. Q: What is the trace of [-3, 1; 1, 4]? A: 1
496. Q: Derivative of arctan(7x)? A: 7/(1+49x^2)
497. Q: Differentiate f(x)=x^7+(3)x. A: 7x^6+(3)
498. Q: Derivative of arcsin(7x)? A: 7/sqrt(1-49x^2)
499. Q: Solve -3x+(-2)y=-5, 2x+(3)y=0. A: x=3, y=-2
500. Q: Determinant of triangular matrix [-3,1,2;0,-5,3;0,0,2]? A: 30

## MCQs

1. What is the magnitude of vector (8, -15, 0)? A) 18 B) 16 C) 17 D) 19 **Answer: C** — sqrt(8^2+15^2)=sqrt(289)=17.
2. How many vectors are in a basis of R^3? A) 4 B) 3 C) 2 D) 5 **Answer: B** — Standard basis of R^3 has 3 vectors; every basis has the same size.
3. A plane has normal vector (3, 4, 2) and passes through the origin. Its equation is: A) 3x + 4y + 2z = 0 B) 3x + 4y + 2z = 1 C) x/3 + y/4 + z/2 = 0 D) 2x + 4y + 3z = 0 **Answer: A** — Plane: n . (r - r0)=0 with r0=0 gives the stated equation.
4. If |u| = 4 and theta is a direction angle of u, cos(theta) equals the corresponding component of u divided by: A) 5 B) 3 C) 6 D) 4 **Answer: D** — Direction cosine = component/|u| = component/4.
5. If |u| = 3 and theta is a direction angle of u, cos(theta) equals the corresponding component of u divided by: A) 4 B) 3 C) 2 D) 5 **Answer: B** — Direction cosine = component/|u| = component/3.
6. If u . v = 0 with u, v nonzero, and |u| = 8, |v| = 7, then |u + v| equals: A) 15 B) sqrt(15) C) sqrt(113) D) 56 **Answer: C** — Perpendicular vectors: |u+v|^2=|u|^2+|v|^2=113.
7. If u . v = 0 with u, v nonzero, and |u| = 7, |v| = 3, then |u + v| equals: A) sqrt(58) B) 10 C) sqrt(40) D) 21 **Answer: A** — Perpendicular vectors: |u+v|^2=|u|^2+|v|^2=58.
8. What is the dimension of the vector space of all 6 x 6 matrices over R? A) 37 B) 35 C) 42 D) 36 **Answer: D** — Each of the 36 entries is free, so dimension is 6^2=36.
9. If |u| = 7 and theta is a direction angle of u, cos(theta) equals the corresponding component of u divided by: A) 8 B) 6 C) 7 D) 9 **Answer: C** — Direction cosine = component/|u| = component/7.
10. A unit vector in the direction of (5, 12, 0) is: A) (5/13, 12/13, 0) B) (12/13, 5/13, 0) C) (5, 12, 0) D) (5/169, 12/169, 0) **Answer: A** — Divide by magnitude 13: (5/13, 12/13, 0).
11. A plane has normal vector (5, 2, 2) and passes through the origin. Its equation is: A) 5x + 2y + 2z = 1 B) x/5 + y/2 + z/2 = 0 C) 2x + 2y + 5z = 0 D) 5x + 2y + 2z = 0 **Answer: D** — Plane: n . (r - r0)=0 with r0=0 gives the stated equation.
12. A plane has normal vector (2, 2, 3) and passes through the origin. Its equation is: A) 2x + 2y + 3z = 1 B) 2x + 2y + 3z = 0 C) x/2 + y/2 + z/3 = 0 D) 3x + 2y + 2z = 0 **Answer: B** — Plane: n . (r - r0)=0 with r0=0 gives the stated equation.
13. If P = (0, 1, -3) and Q = (-1, -2, 4), the vector PQ (from P to Q) is: A) (1, 3, -7) B) (-1, -3, 7) C) (-1, -1, 1) D) (0, 1, -3) **Answer: B** — PQ = Q - P = (-1, -3, 7).
14. What is the dimension of the vector space of all 3 x 3 matrices over R? A) 10 B) 8 C) 9 D) 12 **Answer: C** — Each of the 9 entries is free, so dimension is 3^2=9.
15. Vectors u and v are perpendicular and |u| = 2, |v| = 5. What is |u x v|? A) 12 B) 8 C) 13 D) 10 **Answer: D** — |u x v|=|u||v|sin90 = 2 x 5 = 10, the parallelogram area.
16. If u . v = 0 and |u||v| = 10, the angle between u and v is: A) 90 degrees B) 0 degrees C) 60 degrees D) 120 degrees **Answer: A** — cos(theta)=0/10=0, so theta=90 degrees.
17. If u . v = 0 with u, v nonzero, and |u| = 5, |v| = 6, then |u + v| equals: A) 11 B) sqrt(61) C) sqrt(11) D) 30 **Answer: B** — Perpendicular vectors: |u+v|^2=|u|^2+|v|^2=61.
18. What is u x v for u = (-2, 1, -5) and v = (3, 4, 4)? A) (-24, 7, 11) B) (-16, -23, -5) C) (-6, 4, -20) D) (24, -7, -11) **Answer: D** — Cross product components give (24, -7, -11); it is perpendicular to both u and v.
19. What is the orthogonal projection of u = (5, 5, 0) onto v = (1, 0, 0)? A) (5, 0, 0) B) (5, 5, 0) C) (25, 25, 0) D) (0, 0, 0) **Answer: A** — proj_v u = ((u.v)/(v.v))v = (5/1)v = (5, 0, 0).
20. What is the orthogonal projection of u = (3, 3, 0) onto v = (0, 1, 0)? A) (3, 3, 0) B) (9, 9, 0) C) (0, 3, 0) D) (0, 0, 0) **Answer: C** — proj_v u = ((u.v)/(v.v))v = (3/1)v = (0, 3, 0).
21. What is the scalar triple product u . (v x w) for u = (-1, 3, -6), v = (6, 3, -4), w = (-4, 2, -5)? A) 2 B) 0 C) 1 D) 3 **Answer: C** — v x w = (-7, 46, 24), then dot with u gives 1. Its absolute value is the parallelepiped volume.
22. A plane has normal vector (4, 4, 4) and passes through the origin. Its equation is: A) 4x + 4y + 4z = 1 B) x/4 + y/4 + z/4 = 0 C) 4x - 4y + 4z = 0 D) 4x + 4y + 4z = 0 **Answer: D** — Plane: n . (r - r0)=0 with r0=0 gives the stated equation.
23. Writing (-3, -3) as alpha(1,1) + beta(1,-1), the pair (alpha, beta) is: A) (-3, 0) B) (0, -3) C) (-3, -3) D) (3, 0) **Answer: A** — alpha+beta=-3, alpha-beta=-3, so alpha=-3, beta=0.
24. What is u x v for u = (-4, 1, -2) and v = (-5, -2, -2)? A) (6, -2, -13) B) (-6, 2, 13) C) (2, 18, 3) D) (20, -2, 4) **Answer: B** — Cross product components give (-6, 2, 13); it is perpendicular to both u and v.
25. What is the orthogonal projection of u = (4, 5, 0) onto v = (1, 0, 0)? A) (4, 5, 0) B) (4, 0, 0) C) (16, 20, 0) D) (0, 0, 0) **Answer: B** — proj_v u = ((u.v)/(v.v))v = (4/1)v = (4, 0, 0).
26. A plane has normal vector (2, 2, 4) and passes through the origin. Its equation is: A) 2x + 2y + 4z = 0 B) 2x + 2y + 4z = 1 C) x/2 + y/2 + z/4 = 0 D) 4x + 2y + 2z = 0 **Answer: A** — Plane: n . (r - r0)=0 with r0=0 gives the stated equation.
27. What is the dimension of P_1, the space of polynomials of degree at most 1? A) 3 B) 1 C) 2 D) 4 **Answer: C** — Basis 1, x, ..., x^1 has 2 elements.
28. If P = (-5, -1, 2) and Q = (0, -1, 1), the vector PQ (from P to Q) is: A) (-5, 0, 1) B) (-5, -2, 3) C) (-5, -1, 2) D) (5, 0, -1) **Answer: D** — PQ = Q - P = (5, 0, -1).
29. A line is r = (2, 0, 1) + t(0, 3, -1). Which point lies on it when t = -2? A) (2, 0, 1) B) (2, -6, 3) C) (2, 6, -1) D) (2, 3, 0) **Answer: B** — Substitute t=-2: (2, 0, 1)+-2(0, 3, -1)=(2, -6, 3).
30. Vectors u and v are perpendicular and |u| = 8, |v| = 11. What is |u x v|? A) 96 B) 80 C) 88 D) 91 **Answer: C** — |u x v|=|u||v|sin90 = 8 x 11 = 88, the parallelogram area.
31. What is the dimension of P_6, the space of polynomials of degree at most 6? A) 7 B) 8 C) 6 D) 9 **Answer: A** — Basis 1, x, ..., x^6 has 7 elements.
32. If P = (-1, -3, 3) and Q = (1, -3, -3), the vector PQ (from P to Q) is: A) (-2, 0, 6) B) (0, -6, 0) C) (-1, -3, 3) D) (2, 0, -6) **Answer: D** — PQ = Q - P = (2, 0, -6).
33. If |u| = 5 and theta is a direction angle of u, cos(theta) equals the corresponding component of u divided by: A) 6 B) 4 C) 5 D) 7 **Answer: C** — Direction cosine = component/|u| = component/5.
34. A unit vector in the direction of (6, 8, 0) is: A) (3/5, 4/5, 0) B) (4/5, 3/5, 0) C) (6, 8, 0) D) (3/50, 2/25, 0) **Answer: A** — Divide by magnitude 10: (6/10, 8/10, 0).
35. If |u| = 8 and theta is a direction angle of u, cos(theta) equals the corresponding component of u divided by: A) 9 B) 8 C) 7 D) 10 **Answer: B** — Direction cosine = component/|u| = component/8.
36. A unit vector in the direction of (3, 4, 0) is: A) (4/5, 3/5, 0) B) (3, 4, 0) C) (3/25, 4/25, 0) D) (3/5, 4/5, 0) **Answer: D** — Divide by magnitude 5: (3/5, 4/5, 0).
37. For which value of k are vectors (1, 2) and (k, 4) linearly dependent in R^2? A) 1 B) 2 C) -2 D) 3 **Answer: B** — Dependent when second is a multiple of first: (4)/2=2, so k=2 x 1=2.
38. A plane has normal vector (1, 5, 4) and passes through the origin. Its equation is: A) 1x + 5y + 4z = 0 B) 1x + 5y + 4z = 1 C) x/1 + y/5 + z/4 = 0 D) 4x + 5y + 1z = 0 **Answer: A** — Plane: n . (r - r0)=0 with r0=0 gives the stated equation.
39. What is the magnitude of vector (-20, 21, 0)? A) 30 B) 28 C) 31 D) 29 **Answer: D** — sqrt(20^2+21^2)=sqrt(841)=29.
40. What is the orthogonal projection of u = (6, 1, 0) onto v = (1, 0, 0)? A) (6, 1, 0) B) (36, 6, 0) C) (6, 0, 0) D) (0, 0, 0) **Answer: C** — proj_v u = ((u.v)/(v.v))v = (6/1)v = (6, 0, 0).
41. For which value of k are vectors (1, 3) and (k, 6) linearly dependent in R^2? A) 1 B) -2 C) 3 D) 2 **Answer: D** — Dependent when second is a multiple of first: (6)/3=2, so k=2 x 1=2.
42. What is u x v for u = (-2, 1, 1) and v = (0, -6, -4)? A) (-2, 8, -12) B) (-10, 8, 12) C) (2, -8, 12) D) (0, -6, -4) **Answer: C** — Cross product components give (2, -8, 12); it is perpendicular to both u and v.
43. What is u x v for u = (5, -6, 5) and v = (-4, 0, 0)? A) (0, 20, 24) B) (0, -20, -24) C) (0, -20, 24) D) (-20, 0, 0) **Answer: B** — Cross product components give (0, -20, -24); it is perpendicular to both u and v.
44. A plane has normal vector (2, 1, 2) and passes through the origin. Its equation is: A) 2x + 1y + 2z = 0 B) 2x + 1y + 2z = 1 C) x/2 + y/1 + z/2 = 0 D) 2x - 1y + 2z = 0 **Answer: A** — Plane: n . (r - r0)=0 with r0=0 gives the stated equation.
45. The distance from the origin to the plane 1x + 2y + 2z = 12 is: A) 4/3 B) 4 C) 12 D) 1/4 **Answer: B** — Distance = |12|/sqrt(1^2+2^2+2^2) = 12/3.
46. What is the dimension of the vector space of all 2 x 2 matrices over R? A) 5 B) 3 C) 4 D) 6 **Answer: C** — Each of the 4 entries is free, so dimension is 2^2=4.
47. If u = (6, 2, 1) and v = (2, 3, 6), what is -1u + (3)v? A) (-12, -11, -19) B) (8, 5, 7) C) (16, 3, -3) D) (0, 7, 17) **Answer: D** — Multiply each component: -1u+(3)v = (0, 7, 17).
48. If u . v = 0 with u, v nonzero, and |u| = 2, |v| = 6, then |u + v| equals: A) sqrt(40) B) 8 C) sqrt(32) D) 12 **Answer: A** — Perpendicular vectors: |u+v|^2=|u|^2+|v|^2=40.
49. For which value of k are vectors (1, 5) and (k, 10) linearly dependent in R^2? A) 1 B) -2 C) 2 D) 5 **Answer: C** — Dependent when second is a multiple of first: (10)/5=2, so k=2 x 1=2.
50. What is u x v for u = (1, 0, -4) and v = (6, -3, 4)? A) (12, 28, 3) B) (12, -20, -3) C) (6, 0, -16) D) (-12, -28, -3) **Answer: D** — Cross product components give (-12, -28, -3); it is perpendicular to both u and v.
51. What is the magnitude of vector (9, -12, 0)? A) 16 B) 15 C) 14 D) 17 **Answer: B** — sqrt(9^2+12^2)=sqrt(225)=15.
52. If u . v = 6 and |u||v| = 12, the angle between u and v is: A) 60 degrees B) 0 degrees C) 90 degrees D) 120 degrees **Answer: A** — cos(theta)=6/12=1/2, so theta=60 degrees.
53. What is the scalar triple product u . (v x w) for u = (5, 2, 5), v = (-6, 2, 0), w = (-2, 6, 4)? A) -71 B) -72 C) -73 D) -70 **Answer: B** — v x w = (8, 24, -32), then dot with u gives -72. Its absolute value is the parallelepiped volume.
54. What is u . v for u = (0, 5, -2) and v = (5, -4, -5)? A) -9 B) -11 C) -8 D) -10 **Answer: D** — u.v = 0(5)+5(-4)+-2(-5) = -10.
55. What is the magnitude of vector (-7, 24, 0)? A) 25 B) 26 C) 24 D) 27 **Answer: A** — sqrt(7^2+24^2)=sqrt(625)=25.
56. A plane has normal vector (4, 5, 1) and passes through the origin. Its equation is: A) 4x + 5y + 1z = 1 B) x/4 + y/5 + z/1 = 0 C) 4x + 5y + 1z = 0 D) 1x + 5y + 4z = 0 **Answer: C** — Plane: n . (r - r0)=0 with r0=0 gives the stated equation.
57. What is u . v for u = (-5, 1, 1) and v = (3, 1, -6)? A) -19 B) -21 C) -18 D) -20 **Answer: D** — u.v = -5(3)+1(1)+1(-6) = -20.
58. A line is r = (0, -1, -2) + t(-3, 1, 1). Which point lies on it when t = 3? A) (-9, 2, 1) B) (0, -1, -2) C) (9, -4, -5) D) (-3, 0, -1) **Answer: A** — Substitute t=3: (0, -1, -2)+3(-3, 1, 1)=(-9, 2, 1).
59. If u . v = 0 with u, v nonzero, and |u| = 4, |v| = 3, then |u + v| equals: A) 7 B) sqrt(25) C) sqrt(7) D) 12 **Answer: B** — Perpendicular vectors: |u+v|^2=|u|^2+|v|^2=25.
60. For which value of k are vectors (1, 6) and (k, 12) linearly dependent in R^2? A) 1 B) -2 C) 2 D) 6 **Answer: C** — Dependent when second is a multiple of first: (12)/6=2, so k=2 x 1=2.
61. If u . v = 0 with u, v nonzero, and |u| = 5, |v| = 2, then |u + v| equals: A) 7 B) sqrt(21) C) sqrt(29) D) 10 **Answer: C** — Perpendicular vectors: |u+v|^2=|u|^2+|v|^2=29.
62. If P = (-5, -3, 1) and Q = (5, 5, 2), the vector PQ (from P to Q) is: A) (10, 8, 1) B) (-10, -8, -1) C) (0, 2, 3) D) (-5, -3, 1) **Answer: A** — PQ = Q - P = (10, 8, 1).
63. How many vectors are in a basis of R^6? A) 7 B) 5 C) 8 D) 6 **Answer: D** — Standard basis of R^6 has 6 vectors; every basis has the same size.
64. What is the scalar triple product u . (v x w) for u = (-1, 6, 2), v = (-1, 0, 3), w = (-3, 6, 2)? A) -35 B) -36 C) -37 D) -34 **Answer: B** — v x w = (-18, -7, -6), then dot with u gives -36. Its absolute value is the parallelepiped volume.
65. Vectors u and v are perpendicular and |u| = 3, |v| = 6. What is |u x v|? A) 21 B) 15 C) 18 D) 19 **Answer: C** — |u x v|=|u||v|sin90 = 3 x 6 = 18, the parallelogram area.
66. If |u| = 9 and theta is a direction angle of u, cos(theta) equals the corresponding component of u divided by: A) 9 B) 10 C) 8 D) 11 **Answer: A** — Direction cosine = component/|u| = component/9.
67. If u . v = 0 with u, v nonzero, and |u| = 7, |v| = 7, then |u + v| equals: A) 14 B) sqrt(0) C) 49 D) sqrt(98) **Answer: D** — Perpendicular vectors: |u+v|^2=|u|^2+|v|^2=98.
68. Vectors u and v are perpendicular and |u| = 7, |v| = 10. What is |u x v|? A) 77 B) 70 C) 63 D) 73 **Answer: B** — |u x v|=|u||v|sin90 = 7 x 10 = 70, the parallelogram area.
69. The distance from the origin to the plane 1x + 2y + 2z = 6 is: A) 2/3 B) 6 C) 2 D) 1/2 **Answer: C** — Distance = |6|/sqrt(1^2+2^2+2^2) = 6/3.
70. What is the orthogonal projection of u = (5, 2, 0) onto v = (0, 1, 0)? A) (5, 2, 0) B) (0, 2, 0) C) (10, 4, 0) D) (0, 0, 0) **Answer: B** — proj_v u = ((u.v)/(v.v))v = (2/1)v = (0, 2, 0).
71. What is the scalar triple product u . (v x w) for u = (-6, 1, 3), v = (-6, 4, -1), w = (-5, 1, -5)? A) 131 B) 132 C) 130 D) 133 **Answer: A** — v x w = (-19, -25, 14), then dot with u gives 131. Its absolute value is the parallelepiped volume.
72. Writing (-1, 1) as alpha(1,1) + beta(1,-1), the pair (alpha, beta) is: A) (-1, 0) B) (-1, 1) C) (0, 1) D) (0, -1) **Answer: D** — alpha+beta=-1, alpha-beta=1, so alpha=0, beta=-1.
73. If u = (5, 2, 6) and v = (2, -4, -6), what is -3u + (2)v? A) (-19, 2, -6) B) (7, -2, 0) C) (-11, -14, -30) D) (4, 16, 30) **Answer: C** — Multiply each component: -3u+(2)v = (-11, -14, -30).
74. If |u| = 6 and theta is a direction angle of u, cos(theta) equals the corresponding component of u divided by: A) 7 B) 6 C) 5 D) 8 **Answer: B** — Direction cosine = component/|u| = component/6.
75. The distance from the origin to the plane 3x + 4y + 0z = 10 is: A) 2 B) 2/5 C) 10 D) 1/2 **Answer: A** — Distance = |10|/sqrt(3^2+4^2+0^2) = 10/5.
76. If |u| = 2 and theta is a direction angle of u, cos(theta) equals the corresponding component of u divided by: A) 3 B) 1 C) 4 D) 2 **Answer: D** — Direction cosine = component/|u| = component/2.
77. What is the magnitude of vector (20, 21, 0)? A) 30 B) 28 C) 31 D) 29 **Answer: D** — sqrt(20^2+21^2)=sqrt(841)=29.
78. If P = (2, -5, 5) and Q = (2, 2, -5), the vector PQ (from P to Q) is: A) (0, 7, -10) B) (0, -7, 10) C) (4, -3, 0) D) (2, -5, 5) **Answer: A** — PQ = Q - P = (0, 7, -10).
79. If P = (-5, -1, 5) and Q = (-3, -3, 3), the vector PQ (from P to Q) is: A) (-2, 2, 2) B) (-8, -4, 8) C) (2, -2, -2) D) (-5, -1, 5) **Answer: C** — PQ = Q - P = (2, -2, -2).
80. If P = (5, -1, 1) and Q = (4, -4, -2), the vector PQ (from P to Q) is: A) (1, 3, 3) B) (-1, -3, -3) C) (9, -5, -1) D) (5, -1, 1) **Answer: B** — PQ = Q - P = (-1, -3, -3).
81. A plane has normal vector (4, 2, 5) and passes through the origin. Its equation is: A) 4x + 2y + 5z = 1 B) x/4 + y/2 + z/5 = 0 C) 4x + 2y + 5z = 0 D) 5x + 2y + 4z = 0 **Answer: C** — Plane: n . (r - r0)=0 with r0=0 gives the stated equation.
82. Writing (2, -4) as alpha(1,1) + beta(1,-1), the pair (alpha, beta) is: A) (3, -1) B) (-1, 3) C) (2, -4) D) (1, -3) **Answer: B** — alpha+beta=2, alpha-beta=-4, so alpha=-1, beta=3.
83. If P = (-2, -1, 2) and Q = (-5, 3, 2), the vector PQ (from P to Q) is: A) (-3, 4, 0) B) (3, -4, 0) C) (-7, 2, 4) D) (-2, -1, 2) **Answer: A** — PQ = Q - P = (-3, 4, 0).
84. Writing (-1, 5) as alpha(1,1) + beta(1,-1), the pair (alpha, beta) is: A) (-3, 2) B) (-1, 5) C) (-2, 3) D) (2, -3) **Answer: D** — alpha+beta=-1, alpha-beta=5, so alpha=2, beta=-3.
85. What is the dimension of P_8, the space of polynomials of degree at most 8? A) 9 B) 10 C) 8 D) 11 **Answer: A** — Basis 1, x, ..., x^8 has 9 elements.
86. A plane has normal vector (1, 4, 3) and passes through the origin. Its equation is: A) 1x + 4y + 3z = 1 B) 1x + 4y + 3z = 0 C) x/1 + y/4 + z/3 = 0 D) 3x + 4y + 1z = 0 **Answer: B** — Plane: n . (r - r0)=0 with r0=0 gives the stated equation.
87. What is the scalar triple product u . (v x w) for u = (2, -4, -5), v = (3, -1, 4), w = (6, -3, 0)? A) -56 B) -58 C) -57 D) -55 **Answer: C** — v x w = (12, 24, -3), then dot with u gives -57. Its absolute value is the parallelepiped volume.
88. What is the scalar triple product u . (v x w) for u = (-1, -2, -1), v = (-4, -2, 2), w = (3, 0, -3)? A) 1 B) -1 C) 2 D) 0 **Answer: D** — v x w = (6, -6, 6), then dot with u gives 0. Its absolute value is the parallelepiped volume.
89. What is u . v for u = (1, 2, -3) and v = (4, -1, -2)? A) 9 B) 8 C) 7 D) 10 **Answer: B** — u.v = 1(4)+2(-1)+-3(-2) = 8.
90. What is u . v for u = (-4, 0, -1) and v = (0, 1, -4)? A) 4 B) 5 C) 3 D) 6 **Answer: A** — u.v = -4(0)+0(1)+-1(-4) = 4.
91. If P = (3, -2, -4) and Q = (2, 4, 5), the vector PQ (from P to Q) is: A) (1, -6, -9) B) (5, 2, 1) C) (3, -2, -4) D) (-1, 6, 9) **Answer: D** — PQ = Q - P = (-1, 6, 9).
92. How many vectors are in a basis of R^2? A) 3 B) 1 C) 2 D) 4 **Answer: C** — Standard basis of R^2 has 2 vectors; every basis has the same size.
93. What is the scalar triple product u . (v x w) for u = (-5, 1, -3), v = (2, -6, 3), w = (1, 0, 6)? A) 154 B) 153 C) 152 D) 155 **Answer: B** — v x w = (-36, -9, 6), then dot with u gives 153. Its absolute value is the parallelepiped volume.
94. What is the magnitude of vector (-8, -15, 0)? A) 18 B) 16 C) 17 D) 19 **Answer: C** — sqrt(8^2+15^2)=sqrt(289)=17.
95. The distance from the origin to the plane 6x + 2y + 3z = 28 is: A) 4/7 B) 28 C) 1/4 D) 4 **Answer: D** — Distance = |28|/sqrt(6^2+2^2+3^2) = 28/7.
96. If u = (-1, -1, -3) and v = (3, 3, 1), what is 3u + (2)v? A) (3, 3, -7) B) (-9, -9, -11) C) (2, 2, -2) D) (7, 7, -3) **Answer: A** — Multiply each component: 3u+(2)v = (3, 3, -7).
97. If u . v = 0 with u, v nonzero, and |u| = 2, |v| = 3, then |u + v| equals: A) 5 B) sqrt(13) C) sqrt(5) D) 6 **Answer: B** — Perpendicular vectors: |u+v|^2=|u|^2+|v|^2=13.
98. The distance from the origin to the plane 2x + 3y + 6z = 21 is: A) 3/7 B) 21 C) 1/3 D) 3 **Answer: D** — Distance = |21|/sqrt(2^2+3^2+6^2) = 21/7.
99. What is u . v for u = (-6, -3, 0) and v = (0, 2, -1)? A) -6 B) -5 C) -7 D) -4 **Answer: A** — u.v = -6(0)+-3(2)+0(-1) = -6.
100. What is u . v for u = (4, -2, -3) and v = (2, -2, 5)? A) -2 B) -4 C) -3 D) -1 **Answer: C** — u.v = 4(2)+-2(-2)+-3(5) = -3.
101. A plane has normal vector (1, 2, 2) and passes through the origin. Its equation is: A) 1x + 2y + 2z = 1 B) x/1 + y/2 + z/2 = 0 C) 2x + 2y + 1z = 0 D) 1x + 2y + 2z = 0 **Answer: D** — Plane: n . (r - r0)=0 with r0=0 gives the stated equation.
102. What is the dimension of the vector space of all 5 x 5 matrices over R? A) 25 B) 26 C) 24 D) 30 **Answer: A** — Each of the 25 entries is free, so dimension is 5^2=25.
103. What is the dimension of P_7, the space of polynomials of degree at most 7? A) 9 B) 8 C) 7 D) 10 **Answer: B** — Basis 1, x, ..., x^7 has 8 elements.
104. A plane has normal vector (3, 5, 5) and passes through the origin. Its equation is: A) 3x + 5y + 5z = 1 B) x/3 + y/5 + z/5 = 0 C) 3x + 5y + 5z = 0 D) 5x + 5y + 3z = 0 **Answer: C** — Plane: n . (r - r0)=0 with r0=0 gives the stated equation.
105. What is the orthogonal projection of u = (4, 2, 0) onto v = (0, 1, 0)? A) (0, 2, 0) B) (4, 2, 0) C) (8, 4, 0) D) (0, 0, 0) **Answer: A** — proj_v u = ((u.v)/(v.v))v = (2/1)v = (0, 2, 0).
106. If u . v = 10 and |u||v| = 20, the angle between u and v is: A) 0 degrees B) 60 degrees C) 90 degrees D) 120 degrees **Answer: B** — cos(theta)=10/20=1/2, so theta=60 degrees.
107. Writing (5, -3) as alpha(1,1) + beta(1,-1), the pair (alpha, beta) is: A) (4, 1) B) (5, -3) C) (-1, -4) D) (1, 4) **Answer: D** — alpha+beta=5, alpha-beta=-3, so alpha=1, beta=4.
108. What is u x v for u = (-1, 2, 1) and v = (-6, -2, -5)? A) (8, 11, -14) B) (-12, -1, -10) C) (-8, -11, 14) D) (6, -4, -5) **Answer: C** — Cross product components give (-8, -11, 14); it is perpendicular to both u and v.
109. If P = (-2, -1, -1) and Q = (1, 0, 5), the vector PQ (from P to Q) is: A) (-3, -1, -6) B) (-1, -1, 4) C) (-2, -1, -1) D) (3, 1, 6) **Answer: D** — PQ = Q - P = (3, 1, 6).
110. What is u x v for u = (-1, -6, -6) and v = (-5, -5, 0)? A) (30, -30, 25) B) (-30, 30, -25) C) (30, 30, 35) D) (5, 30, 0) **Answer: B** — Cross product components give (-30, 30, -25); it is perpendicular to both u and v.
111. What is the dimension of the vector space of all 7 x 7 matrices over R? A) 50 B) 48 C) 49 D) 56 **Answer: C** — Each of the 49 entries is free, so dimension is 7^2=49.
112. Vectors u and v are perpendicular and |u| = 5, |v| = 8. What is |u x v|? A) 40 B) 45 C) 35 D) 43 **Answer: A** — |u x v|=|u||v|sin90 = 5 x 8 = 40, the parallelogram area.
113. What is the scalar triple product u . (v x w) for u = (5, 0, -6), v = (0, -6, 4), w = (5, 6, 0)? A) -299 B) -301 C) -298 D) -300 **Answer: D** — v x w = (-24, 20, 30), then dot with u gives -300. Its absolute value is the parallelepiped volume.
114. A plane has normal vector (2, 3, 3) and passes through the origin. Its equation is: A) 2x + 3y + 3z = 0 B) 2x + 3y + 3z = 1 C) x/2 + y/3 + z/3 = 0 D) 3x + 3y + 2z = 0 **Answer: A** — Plane: n . (r - r0)=0 with r0=0 gives the stated equation.
115. What is the orthogonal projection of u = (3, 2, 0) onto v = (1, 1, 0)? A) (3, 2, 0) B) (15/2, 5, 0) C) (5/2, 5/2, 0) D) (0, 0, 0) **Answer: C** — proj_v u = ((u.v)/(v.v))v = (5/2)v = (5/2, 5/2, 0).
116. What is the magnitude of vector (-3, 4, 0)? A) 6 B) 5 C) 4 D) 7 **Answer: B** — sqrt(3^2+4^2)=sqrt(25)=5.
117. For which value of k are vectors (1, 4) and (k, 8) linearly dependent in R^2? A) 1 B) -2 C) 4 D) 2 **Answer: D** — Dependent when second is a multiple of first: (8)/4=2, so k=2 x 1=2.
118. If u . v = 0 with u, v nonzero, and |u| = 3, |v| = 6, then |u + v| equals: A) 9 B) sqrt(45) C) sqrt(27) D) 18 **Answer: B** — Perpendicular vectors: |u+v|^2=|u|^2+|v|^2=45.
119. Writing (-4, 2) as alpha(1,1) + beta(1,-1), the pair (alpha, beta) is: A) (-1, -3) B) (-3, -1) C) (-4, 2) D) (1, 3) **Answer: A** — alpha+beta=-4, alpha-beta=2, so alpha=-1, beta=-3.
120. If P = (5, -2, 3) and Q = (-2, -2, -4), the vector PQ (from P to Q) is: A) (7, 0, 7) B) (3, -4, -1) C) (-7, 0, -7) D) (5, -2, 3) **Answer: C** — PQ = Q - P = (-7, 0, -7).
121. What is the orthogonal projection of u = (4, 2, 0) onto v = (1, 1, 0)? A) (4, 2, 0) B) (12, 6, 0) C) (3, 3, 0) D) (0, 0, 0) **Answer: C** — proj_v u = ((u.v)/(v.v))v = (6/2)v = (3, 3, 0).
122. If u . v = 0 with u, v nonzero, and |u| = 4, |v| = 6, then |u + v| equals: A) 10 B) sqrt(52) C) sqrt(20) D) 24 **Answer: B** — Perpendicular vectors: |u+v|^2=|u|^2+|v|^2=52.
123. What is the scalar triple product u . (v x w) for u = (-5, -1, 0), v = (4, 6, 1), w = (-6, 3, 5)? A) -109 B) -108 C) -110 D) -107 **Answer: A** — v x w = (27, -26, 48), then dot with u gives -109. Its absolute value is the parallelepiped volume.
124. What is the magnitude of vector (-8, 15, 0)? A) 18 B) 16 C) 19 D) 17 **Answer: D** — sqrt(8^2+15^2)=sqrt(289)=17.
125. The distance from the origin to the plane 1x + 2y + 2z = 9 is: A) 1 B) 3 C) 9 D) 1/3 **Answer: B** — Distance = |9|/sqrt(1^2+2^2+2^2) = 9/3.
126. A plane has normal vector (2, 4, 2) and passes through the origin. Its equation is: A) 2x + 4y + 2z = 1 B) x/2 + y/4 + z/2 = 0 C) 2x - 4y + 2z = 0 D) 2x + 4y + 2z = 0 **Answer: D** — Plane: n . (r - r0)=0 with r0=0 gives the stated equation.
127. A plane has normal vector (2, 5, 3) and passes through the origin. Its equation is: A) 2x + 5y + 3z = 1 B) x/2 + y/5 + z/3 = 0 C) 2x + 5y + 3z = 0 D) 3x + 5y + 2z = 0 **Answer: C** — Plane: n . (r - r0)=0 with r0=0 gives the stated equation.
128. The distance from the origin to the plane 3x + 4y + 0z = 20 is: A) 4 B) 4/5 C) 20 D) 1/4 **Answer: A** — Distance = |20|/sqrt(3^2+4^2+0^2) = 20/5.
129. If u . v = 0 with u, v nonzero, and |u| = 3, |v| = 3, then |u + v| equals: A) 6 B) sqrt(0) C) 9 D) sqrt(18) **Answer: D** — Perpendicular vectors: |u+v|^2=|u|^2+|v|^2=18.
130. What is the magnitude of vector (-3, -4, 0)? A) 5 B) 6 C) 4 D) 7 **Answer: A** — sqrt(3^2+4^2)=sqrt(25)=5.
131. What is u x v for u = (-2, 5, -5) and v = (3, 0, 4)? A) (-20, 7, 15) B) (20, -23, 15) C) (20, -7, -15) D) (-6, 0, -20) **Answer: C** — Cross product components give (20, -7, -15); it is perpendicular to both u and v.
132. If u . v = -6 and |u||v| = 12, the angle between u and v is: A) 0 degrees B) 120 degrees C) 60 degrees D) 90 degrees **Answer: B** — cos(theta)=-6/12=-1/2, so theta=120 degrees.
133. What is the scalar triple product u . (v x w) for u = (-5, 5, -4), v = (6, 0, 0), w = (-2, -6, 0)? A) 145 B) 143 C) 144 D) 146 **Answer: C** — v x w = (0, 0, -36), then dot with u gives 144. Its absolute value is the parallelepiped volume.
134. Vectors u and v are perpendicular and |u| = 9, |v| = 12. What is |u x v|? A) 117 B) 99 C) 111 D) 108 **Answer: D** — |u x v|=|u||v|sin90 = 9 x 12 = 108, the parallelogram area.
135. If u = (-2, -6, -1) and v = (3, -1, -5), what is 3u + (2)v? A) (-12, -16, 7) B) (0, -20, -13) C) (1, -7, -6) D) (5, -15, -17) **Answer: B** — Multiply each component: 3u+(2)v = (0, -20, -13).
136. If P = (1, 5, 4) and Q = (2, -3, 0), the vector PQ (from P to Q) is: A) (1, -8, -4) B) (-1, 8, 4) C) (3, 2, 4) D) (1, 5, 4) **Answer: A** — PQ = Q - P = (1, -8, -4).
137. What is the dimension of P_5, the space of polynomials of degree at most 5? A) 7 B) 5 C) 6 D) 8 **Answer: C** — Basis 1, x, ..., x^5 has 6 elements.
138. If u = (0, -3, -2) and v = (6, -5, 1), what is 1u + (-4)v? A) (24, -23, 2) B) (6, -8, -1) C) (6, 7, 9) D) (-24, 17, -6) **Answer: D** — Multiply each component: 1u+(-4)v = (-24, 17, -6).
139. A line is r = (0, 2, 2) + t(2, -1, 0). Which point lies on it when t = 3? A) (6, -1, 2) B) (0, 2, 2) C) (-6, 5, 2) D) (2, 1, 2) **Answer: A** — Substitute t=3: (0, 2, 2)+3(2, -1, 0)=(6, -1, 2).
140. What is the magnitude of vector (7, 24, 0)? A) 26 B) 25 C) 24 D) 27 **Answer: B** — sqrt(7^2+24^2)=sqrt(625)=25.
141. What is u . v for u = (-4, -3, -2) and v = (3, 2, -3)? A) -12 B) -11 C) -13 D) -10 **Answer: A** — u.v = -4(3)+-3(2)+-2(-3) = -12.
142. If u = (-2, 0, 4) and v = (4, -2, -5), what is 3u + (-4)v? A) (10, -8, -8) B) (-22, 8, 32) C) (2, -2, -1) D) (20, -6, -31) **Answer: B** — Multiply each component: 3u+(-4)v = (-22, 8, 32).
143. If u . v = 0 with u, v nonzero, and |u| = 7, |v| = 4, then |u + v| equals: A) 11 B) sqrt(33) C) sqrt(65) D) 28 **Answer: C** — Perpendicular vectors: |u+v|^2=|u|^2+|v|^2=65.
144. If u . v = -10 and |u||v| = 20, the angle between u and v is: A) 0 degrees B) 60 degrees C) 90 degrees D) 120 degrees **Answer: D** — cos(theta)=-10/20=-1/2, so theta=120 degrees.
145. What is the scalar triple product u . (v x w) for u = (-3, 2, -6), v = (3, 5, 2), w = (-2, -1, -4)? A) 28 B) 29 C) 27 D) 30 **Answer: A** — v x w = (-18, 8, 7), then dot with u gives 28. Its absolute value is the parallelepiped volume.
146. What is the scalar triple product u . (v x w) for u = (5, 3, 3), v = (3, 0, 4), w = (4, 0, 1)? A) 40 B) 38 C) 41 D) 39 **Answer: D** — v x w = (0, 13, 0), then dot with u gives 39. Its absolute value is the parallelepiped volume.
147. What is the dimension of P_3, the space of polynomials of degree at most 3? A) 5 B) 4 C) 3 D) 6 **Answer: B** — Basis 1, x, ..., x^3 has 4 elements.
148. If P = (-4, -3, 4) and Q = (3, 0, -1), the vector PQ (from P to Q) is: A) (-7, -3, 5) B) (-1, -3, 3) C) (7, 3, -5) D) (-4, -3, 4) **Answer: C** — PQ = Q - P = (7, 3, -5).
149. What is u x v for u = (6, 4, -1) and v = (1, -4, -6)? A) (28, -35, 28) B) (-20, -37, -20) C) (-28, 35, -28) D) (6, -16, 6) **Answer: C** — Cross product components give (-28, 35, -28); it is perpendicular to both u and v.
150. If P = (2, 3, -5) and Q = (3, 2, 4), the vector PQ (from P to Q) is: A) (-1, 1, -9) B) (1, -1, 9) C) (5, 5, -1) D) (2, 3, -5) **Answer: B** — PQ = Q - P = (1, -1, 9).
151. For A = [3, -1, -3; -4, 4, 4; -4, -3, 0], the cofactor C33 (row 3, column 3) equals: A) 8 B) 9 C) 7 D) 10 **Answer: A** — Cofactor = (-1)^(3+3) x minor determinant = 8.
152. The transpose of A = [1, -2; -5, 3] is: A) [1, -2; -5, 3] B) [-1, 2; 5, -3] C) [3, -5; -2, 1] D) [1, -5; -2, 3] **Answer: D** — Transpose swaps rows and columns: (A^T)ij = Aji.
153. Matrix [0, k; 2, 1] is symmetric when k equals: A) 2 B) 3 C) 1 D) 4 **Answer: A** — Symmetric means A^T=A, so entry (1,2) must equal entry (2,1)=2.
154. If det(A) = 3 and det(B) = -1 for square matrices of the same size, det(AB) equals: A) 2 B) -2 C) -4 D) -3 **Answer: D** — det(AB)=det(A)det(B)=3 x -1=-3.
155. The eigenvalues of the upper triangular matrix [-1, -2; 0, 4] are: A) 0 and 4 B) -1 and 5 C) -1 and 4 D) 1 and 6 **Answer: C** — Eigenvalues of a triangular matrix are its diagonal entries.
156. If A is invertible and Ax = 0, then x must be: A) any vector with entries 1 B) the zero vector C) an eigenvector with eigenvalue 1 D) undefined **Answer: B** — Multiply by A^-1: x = A^-1 0 = 0.
157. The rank of diagonal matrix [1, 0; 0, -4] is: A) 2 B) 0 C) 1 D) 3 **Answer: A** — Both diagonal entries nonzero, rows independent: rank 2.
158. The rank of diagonal matrix [-4, 0; 0, 4] is: A) 0 B) 2 C) 1 D) 3 **Answer: B** — Both diagonal entries nonzero, rows independent: rank 2.
159. A homogeneous system of 2 equations in 4 unknowns always has: A) the zero solution B) no solution C) exactly one nonzero solution D) a nontrivial solution **Answer: D** — More unknowns than equations gives a free variable, hence nontrivial solutions.
160. If det(A) = 5 and det(B) = -3 for square matrices of the same size, det(AB) equals: A) 2 B) -14 C) -15 D) -16 **Answer: C** — det(AB)=det(A)det(B)=5 x -3=-15.
161. The rank of diagonal matrix [-5, 0; 0, 3] is: A) 0 B) 1 C) 2 D) 3 **Answer: C** — Both diagonal entries nonzero, rows independent: rank 2.
162. If A is 2x2 with det(A) = -5, then det(5A) equals: A) -150 B) -125 C) -124 D) -126 **Answer: B** — Scaling a 2x2 matrix by 5 scales det by 5^2: 25 x -5 = -125.
163. The trace of A = [0, -2; 0, 2] is: A) 2 B) 3 C) 1 D) 4 **Answer: A** — Trace = sum of diagonal = 0+2=2.
164. If det(A) = 3 (nonzero), the system Ax = b (A square) has: A) no solution B) infinitely many solutions for each b C) a solution when b = 0 D) exactly one solution for each b **Answer: D** — Nonzero determinant means A is invertible, so x=A^-1 b is unique.
165. For A = [-1, 2; 0, 1], an eigenvector for eigenvalue -1 is: A) (0, 1) B) (1, 0) C) (1, 1) D) (2, 1) **Answer: B** — (A--1I)v=0 gives 2y=0 so y=0, x free: (1,0).
166. Matrix [2, k; -3, 3] is symmetric when k equals: A) -2 B) -4 C) -3 D) -1 **Answer: C** — Symmetric means A^T=A, so entry (1,2) must equal entry (2,1)=-3.
167. What is det(A) for A = [-2, -5; 0, 1] (rows separated by semicolons)? A) -2 B) -1 C) -3 D) 0 **Answer: A** — det = -2(1) - -5(0) = -2.
168. If A = [0, -1; 4, -5] and B = [3, 3; 5, -5], the (1,1) entry of AB is: A) -4 B) -6 C) -3 D) -5 **Answer: D** — Row 1 of A dot column 1 of B: 0(3)+-1(5)=-5.
169. The transpose of A = [-1, 3; 4, -1] is: A) [-1, 3; 4, -1] B) [-1, 4; 3, -1] C) [1, -3; -4, 1] D) [0, 0; 0, 0] **Answer: B** — Transpose swaps rows and columns: (A^T)ij = Aji.
170. If A = [3, -5; -2, -3] and B = [5, 1; -4, 2], A + B equals: A) [-2, -6; 2, -5] B) [15, -5; 8, -6] C) [5, 1; -4, 2] D) [8, -4; -6, -1] **Answer: D** — Add corresponding entries.
171. If A = [-4, -5; 2, 3] and B = [-1, 5; 2, 2], A + B equals: A) [-5, 0; 4, 5] B) [-3, -10; 0, 1] C) [4, -25; 4, 6] D) [-1, 5; 2, 2] **Answer: A** — Add corresponding entries.
172. The inverse of A = [-1, 5; -5, 0] is: A) [-1/25, -1/5; 1/5, 0] B) [0, -5; 5, -1] C) [0, -1/5; 1/5, -1/25] D) [0, 1/5; -1/5, 1/25] **Answer: C** — det A=25; swap diagonal, negate off-diagonal, divide by det.
173. The solution of 3x + (-2)y = 1 and 0x + (-3)y = 6 is (x, y) = A) (-1, -2) B) (-2, -1) C) (1, 2) D) (0, -2) **Answer: A** — Solving (e.g. elimination/Cramer) gives x=-1, y=-2; check by substitution.
174. The rank of matrix [2, 2; 8, 8] is: A) 0 B) 2 C) 1 D) 3 **Answer: C** — Second row is a multiple of the first, so only one independent row: rank 1.
175. If A is 2x2 with det(A) = 11, then det(2A) equals: A) 66 B) 45 C) 43 D) 44 **Answer: D** — Scaling a 2x2 matrix by 2 scales det by 2^2: 4 x 11 = 44.
176. The transpose of A = [2, -3; 2, -4] is: A) [2, -3; 2, -4] B) [2, 2; -3, -4] C) [-2, 3; -2, 4] D) [-4, 2; -3, 2] **Answer: B** — Transpose swaps rows and columns: (A^T)ij = Aji.
177. A homogeneous system of 5 equations in 7 unknowns always has: A) the zero solution B) a nontrivial solution C) no solution D) exactly one nonzero solution **Answer: B** — More unknowns than equations gives a free variable, hence nontrivial solutions.
178. If A = [2, -2; 4, -5] and B = [-2, -3; 3, -1], A + B equals: A) [4, 1; 1, -4] B) [-4, 6; 12, 5] C) [-2, -3; 3, -1] D) [0, -5; 7, -6] **Answer: D** — Add corresponding entries.
179. The trace of A = [2, 0; -1, 3] is: A) 5 B) 6 C) 4 D) 7 **Answer: A** — Trace = sum of diagonal = 2+3=5.
180. The rank of matrix [2, 4; 8, 16] is: A) 0 B) 2 C) 1 D) 3 **Answer: C** — Second row is a multiple of the first, so only one independent row: rank 1.
181. If A is 4x3 and B is 3x2, then AB has size: A) 3x3 B) 4x3 C) 2x4 D) 4x2 **Answer: D** — Inner dimensions match (n); result is outer dimensions m x p.
182. The transpose of A = [3, -5; 2, 1] is: A) [3, -5; 2, 1] B) [-3, 5; -2, -1] C) [3, 2; -5, 1] D) [1, 2; -5, 3] **Answer: C** — Transpose swaps rows and columns: (A^T)ij = Aji.
183. A homogeneous system of 6 equations in 8 unknowns always has: A) a nontrivial solution B) the zero solution C) no solution D) exactly one nonzero solution **Answer: A** — More unknowns than equations gives a free variable, hence nontrivial solutions.
184. If A = [-1, 5; 1, 3] and B = [0, 4; -2, 1], the (1,1) entry of AB is: A) -9 B) -10 C) -11 D) -8 **Answer: B** — Row 1 of A dot column 1 of B: -1(0)+5(-2)=-10.
185. If A = [-2, -4; 2, -5] and B = [5, -3; 2, 5], A + B equals: A) [-7, -1; 0, -10] B) [-10, 12; 4, -25] C) [5, -3; 2, 5] D) [3, -7; 4, 0] **Answer: D** — Add corresponding entries.
186. The trace of A = [4, 0; 5, -4] is: A) 1 B) -1 C) 0 D) 2 **Answer: C** — Trace = sum of diagonal = 4+-4=0.
187. If A is 2x2 with det(A) = -21, then det(3A) equals: A) -189 B) -252 C) -188 D) -190 **Answer: A** — Scaling a 2x2 matrix by 3 scales det by 3^2: 9 x -21 = -189.
188. The trace of A = [-1, 4; 1, -4] is: A) -4 B) -5 C) -6 D) -3 **Answer: B** — Trace = sum of diagonal = -1+-4=-5.
189. The solution of 2x + (0)y = -6 and 3x + (-1)y = -7 is (x, y) = A) (-3, -2) B) (-2, -3) C) (3, 2) D) (-2, -2) **Answer: A** — Solving (e.g. elimination/Cramer) gives x=-3, y=-2; check by substitution.
190. If A = [0, 2; -2, -3] and B = [-1, -2; 3, 4], the (1,1) entry of AB is: A) 7 B) 5 C) 8 D) 6 **Answer: D** — Row 1 of A dot column 1 of B: 0(-1)+2(3)=6.
191. If A = [2, 0; -4, 2] and B = [3, 4; -3, 1], the (1,1) entry of AB is: A) 7 B) 6 C) 5 D) 8 **Answer: B** — Row 1 of A dot column 1 of B: 2(3)+0(-3)=6.
192. If A = [3, -5; -5, -1] and B = [1, -1; -5, -2], A + B equals: A) [2, -4; 0, 1] B) [3, 5; 25, 2] C) [4, -6; -10, -3] D) [1, -1; -5, -2] **Answer: C** — Add corresponding entries.
193. If det(A) = -3 and det(B) = 2 for square matrices of the same size, det(AB) equals: A) -1 B) -6 C) -5 D) -7 **Answer: B** — det(AB)=det(A)det(B)=-3 x 2=-6.
194. The trace of A = [-3, -4; 2, -3] is: A) -5 B) -7 C) -6 D) -4 **Answer: C** — Trace = sum of diagonal = -3+-3=-6.
195. The eigenvalues of the upper triangular matrix [4, 0; 0, 5] are: A) 4 and 5 B) 5 and 5 C) 4 and 6 D) 6 and 7 **Answer: A** — Eigenvalues of a triangular matrix are its diagonal entries.
196. If A = [5, 1; 1, 5] and B = [-1, -5; 4, -1], A + B equals: A) [6, 6; -3, 6] B) [-5, -5; 4, -5] C) [-1, -5; 4, -1] D) [4, -4; 5, 4] **Answer: D** — Add corresponding entries.
197. The rank of diagonal matrix [-1, 0; 0, -5] is: A) 0 B) 2 C) 1 D) 3 **Answer: B** — Both diagonal entries nonzero, rows independent: rank 2.
198. The inverse of A = [-4, 5; 4, 2] is: A) [-1/14, 5/28; 1/7, 1/7] B) [1/7, 5/28; 1/7, -1/14] C) [2, -5; -4, -4] D) [1/14, -5/28; -1/7, -1/7] **Answer: A** — det A=-28; swap diagonal, negate off-diagonal, divide by det.
199. The rank of matrix [2, 4; 4, 8] is: A) 0 B) 2 C) 1 D) 3 **Answer: C** — Second row is a multiple of the first, so only one independent row: rank 1.
200. The rank of diagonal matrix [-3, 0; 0, 3] is: A) 0 B) 1 C) 3 D) 2 **Answer: D** — Both diagonal entries nonzero, rows independent: rank 2.
201. What is det(A) for A = [0, 0; 3, 2] (rows separated by semicolons)? A) 1 B) -1 C) 0 D) 2 **Answer: C** — det = 0(2) - 0(3) = 0.
202. For A = [-4, 1, -4; -4, 4, 1; 1, -1, 4], the cofactor C12 (row 1, column 2) equals: A) 17 B) 18 C) 16 D) 19 **Answer: A** — Cofactor = (-1)^(1+2) x minor determinant = 17.
203. For A = [0, 2, 4; 3, -1, -1; 3, 4, -1], the cofactor C11 (row 1, column 1) equals: A) 6 B) 5 C) 4 D) 7 **Answer: B** — Cofactor = (-1)^(1+1) x minor determinant = 5.
204. The rank of matrix [5, 1; 20, 4] is: A) 0 B) 2 C) 3 D) 1 **Answer: D** — Second row is a multiple of the first, so only one independent row: rank 1.
205. The eigenvalues of the upper triangular matrix [5, -1; 0, 4] are: A) 6 and 4 B) 5 and 4 C) 5 and 5 D) 7 and 6 **Answer: B** — Eigenvalues of a triangular matrix are its diagonal entries.
206. If det(A) = 4 (nonzero), the system Ax = b (A square) has: A) no solution B) infinitely many solutions for each b C) a solution when b = 0 D) exactly one solution for each b **Answer: D** — Nonzero determinant means A is invertible, so x=A^-1 b is unique.
207. A homogeneous system of 3 equations in 5 unknowns always has: A) a nontrivial solution B) the zero solution C) no solution D) exactly one nonzero solution **Answer: A** — More unknowns than equations gives a free variable, hence nontrivial solutions.
208. The transpose of A = [2, -2; 4, -1] is: A) [2, -2; 4, -1] B) [-2, 2; -4, 1] C) [2, 4; -2, -1] D) [-1, 4; -2, 2] **Answer: C** — Transpose swaps rows and columns: (A^T)ij = Aji.
209. If A = [1, -2; 0, -1] and B = [1, -2; 0, -4], the (1,1) entry of AB is: A) 1 B) 2 C) 0 D) 3 **Answer: A** — Row 1 of A dot column 1 of B: 1(1)+-2(0)=1.
210. If det(A) = 6 (nonzero), the system Ax = b (A square) has: A) no solution B) infinitely many solutions for each b C) exactly one solution for each b D) a solution when b = 0 **Answer: C** — Nonzero determinant means A is invertible, so x=A^-1 b is unique.
211. The trace of A = [-3, 2; -5, -5] is: A) -7 B) -9 C) -6 D) -8 **Answer: D** — Trace = sum of diagonal = -3+-5=-8.
212. A 2x2 matrix has eigenvalues 4 and -3. Its determinant equals: A) 1 B) -12 C) -11 D) -13 **Answer: B** — det = product of eigenvalues = 4 x -3 = -12; trace = sum = 1.
213. The inverse of A = [-2, 3; 0, -3] is: A) [-1/3, -1/2; 0, -1/2] B) [-3, -3; 0, -2] C) [1/2, 1/2; 0, 1/3] D) [-1/2, -1/2; 0, -1/3] **Answer: D** — det A=6; swap diagonal, negate off-diagonal, divide by det.
214. If det(A) = 2 and det(B) = -4 for square matrices of the same size, det(AB) equals: A) -2 B) -8 C) -7 D) -9 **Answer: B** — det(AB)=det(A)det(B)=2 x -4=-8.
215. The eigenvalues of the upper triangular matrix [0, -5; 0, 4] are: A) 1 and 4 B) 0 and 5 C) 0 and 4 D) 2 and 6 **Answer: C** — Eigenvalues of a triangular matrix are its diagonal entries.
216. Matrix [-5, k; -3, -4] is symmetric when k equals: A) -3 B) -2 C) -4 D) -1 **Answer: A** — Symmetric means A^T=A, so entry (1,2) must equal entry (2,1)=-3.
217. Matrix [4, k; -3, 5] is symmetric when k equals: A) -3 B) -2 C) -4 D) -1 **Answer: A** — Symmetric means A^T=A, so entry (1,2) must equal entry (2,1)=-3.
218. The eigenvalues of the upper triangular matrix [-3, -2; 0, 0] are: A) -2 and 0 B) -3 and 1 C) -1 and 2 D) -3 and 0 **Answer: D** — Eigenvalues of a triangular matrix are its diagonal entries.
219. If det(A) = 7 (nonzero), the system Ax = b (A square) has: A) no solution B) exactly one solution for each b C) infinitely many solutions for each b D) a solution when b = 0 **Answer: B** — Nonzero determinant means A is invertible, so x=A^-1 b is unique.
220. The solution of -4x + (-2)y = 0 and -4x + (3)y = 10 is (x, y) = A) (2, -1) B) (1, -2) C) (-1, 2) D) (0, 2) **Answer: C** — Solving (e.g. elimination/Cramer) gives x=-1, y=2; check by substitution.
221. If det(A) = 4 and det(B) = -6 for square matrices of the same size, det(AB) equals: A) -2 B) -23 C) -24 D) -25 **Answer: C** — det(AB)=det(A)det(B)=4 x -6=-24.
222. The rank of matrix [3, 5; 9, 15] is: A) 0 B) 1 C) 2 D) 3 **Answer: B** — Second row is a multiple of the first, so only one independent row: rank 1.
223. Matrix [-3, k; -1, -2] is symmetric when k equals: A) -1 B) 0 C) -2 D) 1 **Answer: A** — Symmetric means A^T=A, so entry (1,2) must equal entry (2,1)=-1.
224. If A = [-5, 1; -3, 3] and B = [0, 0; -4, 2], the (1,1) entry of AB is: A) -3 B) -5 C) -2 D) -4 **Answer: D** — Row 1 of A dot column 1 of B: -5(0)+1(-4)=-4.
225. The solution of -4x + (2)y = 0 and 3x + (-3)y = 6 is (x, y) = A) (-4, -2) B) (-2, -4) C) (2, 4) D) (-1, -4) **Answer: B** — Solving (e.g. elimination/Cramer) gives x=-2, y=-4; check by substitution.
226. The trace of A = [5, 1; 2, -4] is: A) 1 B) 2 C) 0 D) 3 **Answer: A** — Trace = sum of diagonal = 5+-4=1.
227. The rank of matrix [2, 2; 4, 4] is: A) 0 B) 2 C) 1 D) 3 **Answer: C** — Second row is a multiple of the first, so only one independent row: rank 1.
228. If det(A) = 5 (nonzero), the system Ax = b (A square) has: A) no solution B) infinitely many solutions for each b C) a solution when b = 0 D) exactly one solution for each b **Answer: D** — Nonzero determinant means A is invertible, so x=A^-1 b is unique.
229. Matrix [1, k; -4, 2] is symmetric when k equals: A) -3 B) -5 C) -4 D) -2 **Answer: C** — Symmetric means A^T=A, so entry (1,2) must equal entry (2,1)=-4.
230. The inverse of A = [4, 2; 3, 3] is: A) [2/3, -1/3; -1/2, 1/2] B) [3, -2; -3, 4] C) [-1/2, 1/3; 1/2, -2/3] D) [1/2, -1/3; -1/2, 2/3] **Answer: D** — det A=6; swap diagonal, negate off-diagonal, divide by det.
231. A 2x2 matrix has eigenvalues 4 and 4. Its determinant equals: A) 8 B) 16 C) 17 D) 15 **Answer: B** — det = product of eigenvalues = 4 x 4 = 16; trace = sum = 8.
232. The trace of A = [2, 3; 1, -5] is: A) -3 B) -2 C) -4 D) -1 **Answer: A** — Trace = sum of diagonal = 2+-5=-3.
233. If det(A) = -5 and det(B) = 0 for square matrices of the same size, det(AB) equals: A) -5 B) 1 C) -1 D) 0 **Answer: D** — det(AB)=det(A)det(B)=-5 x 0=0.
234. The solution of 2x + (1)y = 4 and -3x + (1)y = -6 is (x, y) = A) (0, 2) B) (2, 0) C) (-2, 0) D) (3, 0) **Answer: B** — Solving (e.g. elimination/Cramer) gives x=2, y=0; check by substitution.
235. The trace of A = [3, 5; 5, 0] is: A) 3 B) 4 C) 2 D) 5 **Answer: A** — Trace = sum of diagonal = 3+0=3.
236. The rank of matrix [4, 5; 12, 15] is: A) 0 B) 2 C) 1 D) 3 **Answer: C** — Second row is a multiple of the first, so only one independent row: rank 1.
237. What is det(A) for A = [1, -1; -2, -4] (rows separated by semicolons)? A) -5 B) -7 C) -4 D) -6 **Answer: D** — det = 1(-4) - -1(-2) = -6.
238. The rank of diagonal matrix [1, 0; 0, 5] is: A) 0 B) 2 C) 1 D) 3 **Answer: B** — Both diagonal entries nonzero, rows independent: rank 2.
239. Matrix [-5, k; 4, -4] is symmetric when k equals: A) 5 B) 3 C) 4 D) 6 **Answer: C** — Symmetric means A^T=A, so entry (1,2) must equal entry (2,1)=4.
240. If A is 2x2 with det(A) = 1, then det(3A) equals: A) 9 B) 12 C) 10 D) 8 **Answer: A** — Scaling a 2x2 matrix by 3 scales det by 3^2: 9 x 1 = 9.
241. If A is 2x2 with det(A) = -1, then det(5A) equals: A) -30 B) -25 C) -24 D) -26 **Answer: B** — Scaling a 2x2 matrix by 5 scales det by 5^2: 25 x -1 = -25.
242. The solution of -1x + (0)y = 0 and 1x + (-4)y = 20 is (x, y) = A) (0, -5) B) (-5, 0) C) (0, 5) D) (1, -5) **Answer: A** — Solving (e.g. elimination/Cramer) gives x=0, y=-5; check by substitution.
243. The rank of diagonal matrix [5, 0; 0, -5] is: A) 0 B) 1 C) 2 D) 3 **Answer: C** — Both diagonal entries nonzero, rows independent: rank 2.
244. If A = [3, 5; 2, 0] and B = [-2, -3; -2, 0], A + B equals: A) [5, 8; 4, 0] B) [-6, -15; -4, 0] C) [-2, -3; -2, 0] D) [1, 2; 0, 0] **Answer: D** — Add corresponding entries.
245. Matrix [5, k; 1, 6] is symmetric when k equals: A) 2 B) 0 C) 1 D) 3 **Answer: C** — Symmetric means A^T=A, so entry (1,2) must equal entry (2,1)=1.
246. If A is 2x2 with det(A) = -9, then det(2A) equals: A) -54 B) -36 C) -35 D) -37 **Answer: B** — Scaling a 2x2 matrix by 2 scales det by 2^2: 4 x -9 = -36.
247. For A = [6, 5; 0, 8], an eigenvector for eigenvalue 6 is: A) (1, 0) B) (0, 1) C) (1, 1) D) (5, 1) **Answer: A** — (A-6I)v=0 gives 5y=0 so y=0, x free: (1,0).
248. The solution of -4x + (-1)y = 20 and 1x + (4)y = -5 is (x, y) = A) (0, -5) B) (5, 0) C) (-4, 0) D) (-5, 0) **Answer: D** — Solving (e.g. elimination/Cramer) gives x=-5, y=0; check by substitution.
249. For A = [4, -1, 0; -1, 4, 1; 4, 3, 3], the cofactor C11 (row 1, column 1) equals: A) 10 B) 8 C) 9 D) 11 **Answer: C** — Cofactor = (-1)^(1+1) x minor determinant = 9.
250. If A = [4, -5; -2, 2] and B = [5, 3; 3, -4], A + B equals: A) [9, -2; 1, -2] B) [-1, -8; -5, 6] C) [20, -15; -6, -8] D) [5, 3; 3, -4] **Answer: A** — Add corresponding entries.
251. If A is 2x2 with det(A) = 0, then det(2A) equals: A) 1 B) -1 C) 2 D) 0 **Answer: D** — Scaling a 2x2 matrix by 2 scales det by 2^2: 4 x 0 = 0.
252. For A = [2, 2, 0; 0, 1, 0; -4, 1, 1], the cofactor C23 (row 2, column 3) equals: A) -9 B) -10 C) -11 D) -8 **Answer: B** — Cofactor = (-1)^(2+3) x minor determinant = -10.
253. The rank of diagonal matrix [3, 0; 0, 1] is: A) 2 B) 0 C) 1 D) 3 **Answer: A** — Both diagonal entries nonzero, rows independent: rank 2.
254. For A = [-1, 5; 0, 1], an eigenvector for eigenvalue -1 is: A) (0, 1) B) (1, 1) C) (1, 0) D) (5, 1) **Answer: C** — (A--1I)v=0 gives 5y=0 so y=0, x free: (1,0).
255. The rank of diagonal matrix [3, 0; 0, 5] is: A) 0 B) 2 C) 1 D) 3 **Answer: B** — Both diagonal entries nonzero, rows independent: rank 2.
256. What is det(A) for A = [-5, -4; 1, -2] (rows separated by semicolons)? A) 15 B) 13 C) 16 D) 14 **Answer: D** — det = -5(-2) - -4(1) = 14.
257. If A = [2, -1; 1, 1] and B = [2, -3; 4, 3], A + B equals: A) [0, 2; -3, -2] B) [4, 3; 4, 3] C) [4, -4; 5, 4] D) [2, -3; 4, 3] **Answer: C** — Add corresponding entries.
258. The transpose of A = [4, -1; 3, -1] is: A) [4, 3; -1, -1] B) [4, -1; 3, -1] C) [-4, 1; -3, 1] D) [-1, 3; -1, 4] **Answer: A** — Transpose swaps rows and columns: (A^T)ij = Aji.
259. The eigenvalues of the upper triangular matrix [1, -4; 0, -1] are: A) 2 and -1 B) 1 and 0 C) 3 and 1 D) 1 and -1 **Answer: D** — Eigenvalues of a triangular matrix are its diagonal entries.
260. The transpose of A = [0, 1; -3, 0] is: A) [0, 1; -3, 0] B) [0, -3; 1, 0] C) [0, -1; 3, 0] D) [0, 0; 0, 0] **Answer: B** — Transpose swaps rows and columns: (A^T)ij = Aji.
261. If A is 2x2 with det(A) = -7, then det(2A) equals: A) -42 B) -27 C) -29 D) -28 **Answer: D** — Scaling a 2x2 matrix by 2 scales det by 2^2: 4 x -7 = -28.
262. The inverse of A = [4, 2; -2, -5] is: A) [-1/4, 1/8; -1/8, 5/16] B) [5/16, 1/8; -1/8, -1/4] C) [-5, -2; 2, 4] D) [-5/16, -1/8; 1/8, 1/4] **Answer: B** — det A=-16; swap diagonal, negate off-diagonal, divide by det.
263. For A = [1, 1, 4; 2, 1, 1; -4, -3, 4], the cofactor C33 (row 3, column 3) equals: A) 0 B) -2 C) -1 D) 1 **Answer: C** — Cofactor = (-1)^(3+3) x minor determinant = -1.
264. The trace of A = [4, 0; -1, 4] is: A) 8 B) 9 C) 7 D) 10 **Answer: A** — Trace = sum of diagonal = 4+4=8.
265. The solution of -2x + (3)y = 5 and -3x + (1)y = 11 is (x, y) = A) (-1, -4) B) (-4, -1) C) (4, 1) D) (-3, -1) **Answer: B** — Solving (e.g. elimination/Cramer) gives x=-4, y=-1; check by substitution.
266. If A is 2x2 with det(A) = 30, then det(5A) equals: A) 900 B) 751 C) 749 D) 750 **Answer: D** — Scaling a 2x2 matrix by 5 scales det by 5^2: 25 x 30 = 750.
267. The eigenvalues of the upper triangular matrix [2, 4; 0, 3] are: A) 3 and 3 B) 2 and 4 C) 2 and 3 D) 4 and 5 **Answer: C** — Eigenvalues of a triangular matrix are its diagonal entries.
268. If A = [-4, -3; 0, 1] and B = [1, 2; 4, -5], the (1,1) entry of AB is: A) -16 B) -15 C) -17 D) -14 **Answer: A** — Row 1 of A dot column 1 of B: -4(1)+-3(4)=-16.
269. The eigenvalues of the upper triangular matrix [1, -2; 0, -1] are: A) 2 and -1 B) 1 and -1 C) 1 and 0 D) 3 and 1 **Answer: B** — Eigenvalues of a triangular matrix are its diagonal entries.
270. A 2x2 matrix has eigenvalues 6 and 0. Its determinant equals: A) 0 B) 6 C) 1 D) -1 **Answer: A** — det = product of eigenvalues = 6 x 0 = 0; trace = sum = 6.
271. The solution of 3x + (4)y = -5 and 2x + (-1)y = 4 is (x, y) = A) (-2, 1) B) (-1, 2) C) (2, -2) D) (1, -2) **Answer: D** — Solving (e.g. elimination/Cramer) gives x=1, y=-2; check by substitution.
272. A 2x2 matrix has eigenvalues 5 and 6. Its determinant equals: A) 11 B) 31 C) 30 D) 29 **Answer: C** — det = product of eigenvalues = 5 x 6 = 30; trace = sum = 11.
273. The eigenvalues of the upper triangular matrix [1, 4; 0, -3] are: A) 2 and -3 B) 1 and -3 C) 1 and -2 D) 3 and -1 **Answer: B** — Eigenvalues of a triangular matrix are its diagonal entries.
274. The transpose of A = [-3, -1; 3, 2] is: A) [-3, 3; -1, 2] B) [-3, -1; 3, 2] C) [3, 1; -3, -2] D) [2, 3; -1, -3] **Answer: A** — Transpose swaps rows and columns: (A^T)ij = Aji.
275. If A = [-1, 1; -2, -5] and B = [5, 2; 4, -3], the (1,1) entry of AB is: A) 0 B) -2 C) 1 D) -1 **Answer: D** — Row 1 of A dot column 1 of B: -1(5)+1(4)=-1.
276. The rank of diagonal matrix [4, 0; 0, -3] is: A) 0 B) 1 C) 2 D) 3 **Answer: C** — Both diagonal entries nonzero, rows independent: rank 2.
277. The rank of matrix [3, 4; 12, 16] is: A) 0 B) 1 C) 2 D) 3 **Answer: B** — Second row is a multiple of the first, so only one independent row: rank 1.
278. If A = [3, -4; 5, 1] and B = [-5, 3; 0, -2], A + B equals: A) [8, -7; 5, 3] B) [-15, -12; 0, -2] C) [-5, 3; 0, -2] D) [-2, -1; 5, -1] **Answer: D** — Add corresponding entries.
279. If A is 4x5 and B is 5x2, then AB has size: A) 5x5 B) 4x5 C) 4x2 D) 2x4 **Answer: C** — Inner dimensions match (n); result is outer dimensions m x p.
280. If A = [0, 3; -2, -4] and B = [-1, 4; 1, -1], A + B equals: A) [-1, 7; -1, -5] B) [1, -1; -3, -3] C) [0, 12; -2, 4] D) [-1, 4; 1, -1] **Answer: A** — Add corresponding entries.
281. If A = [5, 4; -1, -1] and B = [3, -5; 3, 3], A + B equals: A) [8, -1; 2, 2] B) [2, 9; -4, -4] C) [15, -20; -3, -3] D) [3, -5; 3, 3] **Answer: A** — Add corresponding entries.
282. For A = [1, 2, -3; 0, -2, 2; -3, 0, -3], the cofactor C32 (row 3, column 2) equals: A) -1 B) -3 C) 0 D) -2 **Answer: D** — Cofactor = (-1)^(3+2) x minor determinant = -2.
283. Matrix [-1, k; -3, 0] is symmetric when k equals: A) -2 B) -3 C) -4 D) -1 **Answer: B** — Symmetric means A^T=A, so entry (1,2) must equal entry (2,1)=-3.
284. For A = [-2, -3, -4; 4, 4, 2; -3, -1, -1], the cofactor C33 (row 3, column 3) equals: A) 5 B) 3 C) 4 D) 6 **Answer: C** — Cofactor = (-1)^(3+3) x minor determinant = 4.
285. If A is 2x2 with det(A) = -1, then det(4A) equals: A) -20 B) -15 C) -16 D) -17 **Answer: C** — Scaling a 2x2 matrix by 4 scales det by 4^2: 16 x -1 = -16.
286. If A = [-3, 0; 4, 2] and B = [1, -1; -3, 3], the (1,1) entry of AB is: A) -3 B) -2 C) -4 D) -1 **Answer: A** — Row 1 of A dot column 1 of B: -3(1)+0(-3)=-3.
287. The eigenvalues of the upper triangular matrix [-2, -3; 0, 3] are: A) -1 and 3 B) -2 and 3 C) -2 and 4 D) 0 and 5 **Answer: B** — Eigenvalues of a triangular matrix are its diagonal entries.
288. What is det(A) for A = [-5, -1; 5, 2] (rows separated by semicolons)? A) -4 B) -6 C) -3 D) -5 **Answer: D** — det = -5(2) - -1(5) = -5.
289. If A = [5, 2; 3, -5] and B = [2, -3; -5, -1], the (1,1) entry of AB is: A) 0 B) 1 C) -1 D) 2 **Answer: A** — Row 1 of A dot column 1 of B: 5(2)+2(-5)=0.
290. A 2x2 matrix has eigenvalues 2 and 5. Its determinant equals: A) 7 B) 11 C) 10 D) 9 **Answer: C** — det = product of eigenvalues = 2 x 5 = 10; trace = sum = 7.
291. If A is 2x5 and B is 5x3, then AB has size: A) 5x5 B) 2x5 C) 3x2 D) 2x3 **Answer: D** — Inner dimensions match (n); result is outer dimensions m x p.
292. The rank of matrix [2, 2; 6, 6] is: A) 0 B) 1 C) 2 D) 3 **Answer: B** — Second row is a multiple of the first, so only one independent row: rank 1.
293. If det(A) = -5 and det(B) = -5 for square matrices of the same size, det(AB) equals: A) -10 B) 25 C) 26 D) 24 **Answer: B** — det(AB)=det(A)det(B)=-5 x -5=25.
294. Matrix [3, k; 5, 4] is symmetric when k equals: A) 6 B) 4 C) 7 D) 5 **Answer: D** — Symmetric means A^T=A, so entry (1,2) must equal entry (2,1)=5.
295. A square matrix A with det(A) = 0 is called: A) singular (not invertible) B) orthogonal C) the identity D) symmetric **Answer: A** — det=0 iff A has no inverse; such A is singular.
296. For A = [3, 0, 4; 2, -2, -1; 0, -4, -4], the cofactor C12 (row 1, column 2) equals: A) 9 B) 7 C) 8 D) 10 **Answer: C** — Cofactor = (-1)^(1+2) x minor determinant = 8.
297. The rank of diagonal matrix [-4, 0; 0, -4] is: A) 0 B) 1 C) 3 D) 2 **Answer: D** — Both diagonal entries nonzero, rows independent: rank 2.
298. If A = [-3, 2; -1, -4] and B = [-5, 5; 1, 0], the (1,1) entry of AB is: A) 18 B) 17 C) 16 D) 19 **Answer: B** — Row 1 of A dot column 1 of B: -3(-5)+2(1)=17.
299. If det(A) = 0 and det(B) = -5 for square matrices of the same size, det(AB) equals: A) -5 B) 1 C) 0 D) -1 **Answer: C** — det(AB)=det(A)det(B)=0 x -5=0.
300. The eigenvalues of the upper triangular matrix [-2, -2; 0, -4] are: A) -2 and -4 B) -1 and -4 C) -2 and -3 D) 0 and -2 **Answer: A** — Eigenvalues of a triangular matrix are its diagonal entries.
301. f(x) = x + (3) for x != 2, and f(2) = k. f is continuous at x = 2 when k equals: A) 6 B) 4 C) 7 D) 5 **Answer: D** — Continuity needs k = lim = 2+(3) = 5.
302. lim x->2- of 1/(x - 2) equals: A) infinity B) -infinity C) 0 D) 2 **Answer: B** — Denominator approaches 0 through negative values, so quotient tends to -infinity.
303. lim x->0 of (1 - cos(6x))/x^2 equals: A) -18 B) 19 C) 18 D) 17 **Answer: C** — Known limit (1-cos u)/u^2 -> 1/2 with u=6x gives 6^2/2.
304. lim x->5+ of 1/(x - 5) equals: A) infinity B) -infinity C) 0 D) does not exist (finite) **Answer: A** — Denominator approaches 0 through positive values, so quotient grows to +infinity.
305. lim x->0 of (e^(5x) - 1)/x equals: A) 5 B) 6 C) 4 D) 7 **Answer: A** — This is derivative of e^(5x) at 0, equal to 5.
306. lim x->0 of sin(4x)/x equals: A) 5 B) 4 C) 3 D) 6 **Answer: B** — sin(4x)/x = 4 x sin(4x)/(4x) -> 4 x 1 = 4.
307. If f is continuous on [0, 4], f(0) = -4 and f(4) = 4, the Intermediate Value Theorem guarantees: A) f is differentiable B) f is increasing C) a root c in (0, 4) with f(c) = 0 D) f(c) = 0 for every c **Answer: C** — 0 lies between f(0) and f(a), so IVT gives c with f(c)=0.
308. lim x->-1 of (x^3 - (-1))/(x - (-1)) equals: A) 4 B) 2 C) 5 D) 3 **Answer: D** — Factor x^3-a^3=(x-a)(x^2+ax+a^2); limit = 3a^2 = 3.
309. lim x->infinity of (3x^2 + 3x + 1)/(3x^2 - x + 5) equals: A) -1 B) 2 C) 0 D) 1 **Answer: D** — Divide by x^2; limit is ratio of leading coefficients 3/3.
310. lim x->infinity of (1x + 1)/(5x^2 + 1) equals: A) infinity B) 1/5 C) 0 D) 1 **Answer: C** — Denominator degree higher, so limit is 0.
311. lim x->infinity of (4x^2 + 3x + 1)/(3x^2 - x + 5) equals: A) 4/3 B) -4/3 C) 7/3 D) 1/3 **Answer: A** — Divide by x^2; limit is ratio of leading coefficients 4/3.
312. lim x->0 of sin(7x)/x equals: A) 8 B) 7 C) 6 D) 9 **Answer: B** — sin(7x)/x = 7 x sin(7x)/(7x) -> 7 x 1 = 7.
313. lim x->infinity of (2x + 1)/(5x^2 + 1) equals: A) infinity B) 2/5 C) 0 D) 1 **Answer: C** — Denominator degree higher, so limit is 0.
314. lim x->infinity of x^2/(4^x) equals: A) 0 B) infinity C) 1 D) 4 **Answer: A** — Exponential growth beats polynomial growth, so ratio tends to 0.
315. If f is continuous on [0, 5], f(0) = -5 and f(5) = 5, the Intermediate Value Theorem guarantees: A) f is differentiable B) f is increasing C) f(c) = 0 for every c D) a root c in (0, 5) with f(c) = 0 **Answer: D** — 0 lies between f(0) and f(a), so IVT gives c with f(c)=0.
316. lim x->infinity of (3x^2 + 3x + 1)/(1x^2 - x + 5) equals: A) -3 B) 3 C) 4 D) 2 **Answer: B** — Divide by x^2; limit is ratio of leading coefficients 3/1.
317. Which function is discontinuous at x = 2? A) f(x) = x^2 + 1 B) f(x) = 1/(x - 2) C) f(x) = sin x D) f(x) = e^x **Answer: B** — 1/(x-2) is undefined and unbounded near x=2; the others are continuous everywhere.
318. Which function is discontinuous at x = 6? A) f(x) = x^2 + 1 B) f(x) = sin x C) f(x) = e^x D) f(x) = 1/(x - 6) **Answer: D** — 1/(x-6) is undefined and unbounded near x=6; the others are continuous everywhere.
319. lim x->-2 of (x^3 - (-8))/(x - (-2)) equals: A) 13 B) 11 C) 12 D) 14 **Answer: C** — Factor x^3-a^3=(x-a)(x^2+ax+a^2); limit = 3a^2 = 12.
320. lim x->-1 of (x^2 + (2)x + (1)) equals: A) 0 B) 1 C) -1 D) 2 **Answer: A** — Polynomials are continuous: substitute x=-1: 1+-2+1=0.
321. The vertical asymptote of f(x) = 1/(x - 3) is the line: A) x = 3 B) x = -3 C) y = 0 D) y = 3 **Answer: A** — Denominator zero at x=3 and |f| grows without bound there.
322. lim x->3- of 1/(x - 3) equals: A) infinity B) -infinity C) 0 D) 3 **Answer: B** — Denominator approaches 0 through negative values, so quotient tends to -infinity.
323. If f is continuous on [0, 1], f(0) = -1 and f(1) = 1, the Intermediate Value Theorem guarantees: A) f is differentiable B) f is increasing C) a root c in (0, 1) with f(c) = 0 D) f(c) = 0 for every c **Answer: C** — 0 lies between f(0) and f(a), so IVT gives c with f(c)=0.
324. f(x) = x + (-5) for x != -2, and f(-2) = k. f is continuous at x = -2 when k equals: A) -6 B) -8 C) -5 D) -7 **Answer: D** — Continuity needs k = lim = -2+(-5) = -7.
325. lim x->6 of (x^2 - 36)/(x - 6) equals: A) 13 B) 11 C) 14 D) 12 **Answer: D** — Factor: (x-6)(x+6)/(x-6)=x+6 -> 12.
326. lim x->infinity of x^2/(7^x) equals: A) infinity B) 1 C) 0 D) 7 **Answer: C** — Exponential growth beats polynomial growth, so ratio tends to 0.
327. The horizontal asymptote of f(x) = (5x + 1)/(x + 2) as x -> infinity is: A) y = 0 B) y = 5 C) y = 1 D) x = -2 **Answer: B** — Ratio of leading coefficients is 5/1, so y=5.
328. lim x->infinity of (1 + 5/x)^x equals: A) e^5 B) 1 C) e D) e^25 **Answer: A** — Standard limit (1+a/x)^x -> e^a, here a=5.
329. lim x->0 of (1 - cos(5x))/x^2 equals: A) -25/2 B) 27/2 C) 23/2 D) 25/2 **Answer: D** — Known limit (1-cos u)/u^2 -> 1/2 with u=5x gives 5^2/2.
330. lim x->0 of (e^(2x) - 1)/x equals: A) 3 B) 2 C) 1 D) 4 **Answer: B** — This is derivative of e^(2x) at 0, equal to 2.
331. lim x->6- of 1/(x - 6) equals: A) -infinity B) infinity C) 0 D) 6 **Answer: A** — Denominator approaches 0 through negative values, so quotient tends to -infinity.
332. The vertical asymptote of f(x) = 1/(x - 6) is the line: A) x = -6 B) y = 0 C) x = 6 D) y = 6 **Answer: C** — Denominator zero at x=6 and |f| grows without bound there.
333. lim x->5- of 1/(x - 5) equals: A) infinity B) 0 C) 5 D) -infinity **Answer: D** — Denominator approaches 0 through negative values, so quotient tends to -infinity.
334. lim x->0 of (x^3 - (0))/(x - (0)) equals: A) 1 B) -1 C) 0 D) 2 **Answer: C** — Factor x^3-a^3=(x-a)(x^2+ax+a^2); limit = 3a^2 = 0.
335. lim x->6+ of 1/(x - 6) equals: A) infinity B) -infinity C) 0 D) does not exist (finite) **Answer: A** — Denominator approaches 0 through positive values, so quotient grows to +infinity.
336. lim x->infinity of (6x^2 + 3x + 1)/(6x^2 - x + 5) equals: A) -1 B) 1 C) 2 D) 0 **Answer: B** — Divide by x^2; limit is ratio of leading coefficients 6/6.
337. lim x->infinity of (3x + 1)/(2x^2 + 1) equals: A) 0 B) infinity C) 3/2 D) 1 **Answer: A** — Denominator degree higher, so limit is 0.
338. lim x->0 of (1 - cos(1x))/x^2 equals: A) -1/2 B) 3/2 C) 1/2 D) 2 **Answer: C** — Known limit (1-cos u)/u^2 -> 1/2 with u=1x gives 1^2/2.
339. f(x) = x + (1) for x != 4, and f(4) = k. f is continuous at x = 4 when k equals: A) 6 B) 5 C) 4 D) 7 **Answer: B** — Continuity needs k = lim = 4+(1) = 5.
340. lim x->4 of (x^2 + (-1)x + (5)) equals: A) 18 B) 16 C) 19 D) 17 **Answer: D** — Polynomials are continuous: substitute x=4: 16+-4+5=17.
341. lim x->0 of (1 - cos(2x))/x^2 equals: A) -2 B) 2 C) 3 D) 1 **Answer: B** — Known limit (1-cos u)/u^2 -> 1/2 with u=2x gives 2^2/2.
342. lim x->1 of (x^2 - 1)/(x - 1) equals: A) 3 B) 1 C) 4 D) 2 **Answer: D** — Factor: (x-1)(x+1)/(x-1)=x+1 -> 2.
343. f(x) = x + (-4) for x != 3, and f(3) = k. f is continuous at x = 3 when k equals: A) 0 B) -2 C) -1 D) 1 **Answer: C** — Continuity needs k = lim = 3+(-4) = -1.
344. lim x->infinity of 2/x equals: A) 0 B) infinity C) 2 D) 1 **Answer: A** — A constant over a growing denominator tends to 0.
345. lim x->2+ of 1/(x - 2) equals: A) -infinity B) infinity C) 0 D) does not exist (finite) **Answer: B** — Denominator approaches 0 through positive values, so quotient grows to +infinity.
346. lim x->infinity of x^2/(3^x) equals: A) infinity B) 1 C) 3 D) 0 **Answer: D** — Exponential growth beats polynomial growth, so ratio tends to 0.
347. lim x->-1 of (x^2 + (5)x + (3)) equals: A) 0 B) -2 C) -1 D) 1 **Answer: C** — Polynomials are continuous: substitute x=-1: 1+-5+3=-1.
348. f(x) = x + (-2) for x != 2, and f(2) = k. f is continuous at x = 2 when k equals: A) 0 B) 1 C) -1 D) 2 **Answer: A** — Continuity needs k = lim = 2+(-2) = 0.
349. lim x->4- of 1/(x - 4) equals: A) infinity B) 0 C) 4 D) -infinity **Answer: D** — Denominator approaches 0 through negative values, so quotient tends to -infinity.
350. lim x->0 of sin(3x)/x equals: A) 4 B) 2 C) 3 D) 5 **Answer: C** — sin(3x)/x = 3 x sin(3x)/(3x) -> 3 x 1 = 3.
351. lim x->infinity of (5x + 1)/(6x^2 + 1) equals: A) 0 B) infinity C) 5/6 D) 1 **Answer: A** — Denominator degree higher, so limit is 0.
352. Which function is discontinuous at x = 3? A) f(x) = x^2 + 1 B) f(x) = 1/(x - 3) C) f(x) = sin x D) f(x) = e^x **Answer: B** — 1/(x-3) is undefined and unbounded near x=3; the others are continuous everywhere.
353. lim x->0 of (e^(3x) - 1)/x equals: A) 4 B) 3 C) 2 D) 5 **Answer: B** — This is derivative of e^(3x) at 0, equal to 3.
354. lim x->3 of (x^2 - 9)/(x - 3) equals: A) 6 B) 7 C) 5 D) 8 **Answer: A** — Factor: (x-3)(x+3)/(x-3)=x+3 -> 6.
355. lim x->0 of (1 - cos(3x))/x^2 equals: A) -9/2 B) 11/2 C) 7/2 D) 9/2 **Answer: D** — Known limit (1-cos u)/u^2 -> 1/2 with u=3x gives 3^2/2.
356. lim x->infinity of x^2/(5^x) equals: A) infinity B) 1 C) 0 D) 5 **Answer: C** — Exponential growth beats polynomial growth, so ratio tends to 0.
357. lim x->infinity of x^2/(6^x) equals: A) 0 B) infinity C) 1 D) 6 **Answer: A** — Exponential growth beats polynomial growth, so ratio tends to 0.
358. lim x->infinity of (5x^2 + 3x + 1)/(1x^2 - x + 5) equals: A) -5 B) 6 C) 4 D) 5 **Answer: D** — Divide by x^2; limit is ratio of leading coefficients 5/1.
359. lim x->-5 of (x^2 + (4)x + (2)) equals: A) 8 B) 6 C) 7 D) 9 **Answer: C** — Polynomials are continuous: substitute x=-5: 25+-20+2=7.
360. lim x->4 of (x^2 - 16)/(x - 4) equals: A) 9 B) 8 C) 7 D) 10 **Answer: B** — Factor: (x-4)(x+4)/(x-4)=x+4 -> 8.
361. lim x->infinity of (4x^2 + 3x + 1)/(2x^2 - x + 5) equals: A) -2 B) 3 C) 2 D) 1 **Answer: C** — Divide by x^2; limit is ratio of leading coefficients 4/2.
362. lim x->infinity of (1 + 3/x)^x equals: A) 1 B) e^3 C) e D) e^9 **Answer: B** — Standard limit (1+a/x)^x -> e^a, here a=3.
363. The horizontal asymptote of f(x) = (1x + -4)/(x + 2) as x -> infinity is: A) y = 1 B) y = 0 C) y = -4 D) x = -2 **Answer: A** — Ratio of leading coefficients is 1/1, so y=1.
364. lim x->2 of (x^2 + (4)x + (-3)) equals: A) 10 B) 8 C) 11 D) 9 **Answer: D** — Polynomials are continuous: substitute x=2: 4+8+-3=9.
365. f(x) = x + (-3) for x != -1, and f(-1) = k. f is continuous at x = -1 when k equals: A) -4 B) -3 C) -5 D) -2 **Answer: A** — Continuity needs k = lim = -1+(-3) = -4.
366. lim x->infinity of 4/x equals: A) infinity B) 4 C) 0 D) 1 **Answer: C** — A constant over a growing denominator tends to 0.
367. lim x->infinity of (1 + 4/x)^x equals: A) 1 B) e^4 C) e D) e^16 **Answer: B** — Standard limit (1+a/x)^x -> e^a, here a=4.
368. The horizontal asymptote of f(x) = (3x + -2)/(x + 2) as x -> infinity is: A) y = 0 B) y = -2 C) x = -2 D) y = 3 **Answer: D** — Ratio of leading coefficients is 3/1, so y=3.
369. lim x->-4 of (x^2 + (4)x + (-1)) equals: A) 0 B) -2 C) 1 D) -1 **Answer: D** — Polynomials are continuous: substitute x=-4: 16+-16+-1=-1.
370. lim x->2 of (x^2 - 4)/(x - 2) equals: A) 4 B) 5 C) 3 D) 6 **Answer: A** — Factor: (x-2)(x+2)/(x-2)=x+2 -> 4.
371. The vertical asymptote of f(x) = 1/(x - 2) is the line: A) x = -2 B) y = 0 C) x = 2 D) y = 2 **Answer: C** — Denominator zero at x=2 and |f| grows without bound there.
372. lim x->-3 of (x^3 - (-27))/(x - (-3)) equals: A) 28 B) 27 C) 26 D) 29 **Answer: B** — Factor x^3-a^3=(x-a)(x^2+ax+a^2); limit = 3a^2 = 27.
373. Which function is discontinuous at x = 5? A) f(x) = x^2 + 1 B) f(x) = 1/(x - 5) C) f(x) = sin x D) f(x) = e^x **Answer: B** — 1/(x-5) is undefined and unbounded near x=5; the others are continuous everywhere.
374. lim x->2 of (x^3 - (8))/(x - (2)) equals: A) 13 B) 11 C) 12 D) 14 **Answer: C** — Factor x^3-a^3=(x-a)(x^2+ax+a^2); limit = 3a^2 = 12.
375. lim x->0 of (1 - cos(4x))/x^2 equals: A) -8 B) 9 C) 7 D) 8 **Answer: D** — Known limit (1-cos u)/u^2 -> 1/2 with u=4x gives 4^2/2.
376. lim x->0 of (x^2 + (3)x + (-5)) equals: A) -5 B) -4 C) -6 D) -3 **Answer: A** — Polynomials are continuous: substitute x=0: 0+0+-5=-5.
377. lim x->0 of sin(6x)/x equals: A) 6 B) 7 C) 5 D) 8 **Answer: A** — sin(6x)/x = 6 x sin(6x)/(6x) -> 6 x 1 = 6.
378. lim x->infinity of (5x^2 + 3x + 1)/(5x^2 - x + 5) equals: A) -1 B) 1 C) 2 D) 0 **Answer: B** — Divide by x^2; limit is ratio of leading coefficients 5/5.
379. lim x->infinity of 3/x equals: A) infinity B) 3 C) 1 D) 0 **Answer: D** — A constant over a growing denominator tends to 0.
380. lim x->infinity of (4x^2 + 3x + 1)/(1x^2 - x + 5) equals: A) -4 B) 5 C) 4 D) 3 **Answer: C** — Divide by x^2; limit is ratio of leading coefficients 4/1.
381. f(x) = x + (-5) for x != 2, and f(2) = k. f is continuous at x = 2 when k equals: A) -2 B) -4 C) -3 D) -1 **Answer: C** — Continuity needs k = lim = 2+(-5) = -3.
382. If f is continuous on [0, 6], f(0) = -6 and f(6) = 6, the Intermediate Value Theorem guarantees: A) f is differentiable B) f is increasing C) f(c) = 0 for every c D) a root c in (0, 6) with f(c) = 0 **Answer: D** — 0 lies between f(0) and f(a), so IVT gives c with f(c)=0.
383. lim x->0 of sin(2x)/x equals: A) 3 B) 2 C) 1 D) 4 **Answer: B** — sin(2x)/x = 2 x sin(2x)/(2x) -> 2 x 1 = 2.
384. f(x) = x + (-5) for x != 0, and f(0) = k. f is continuous at x = 0 when k equals: A) -5 B) -4 C) -6 D) -3 **Answer: A** — Continuity needs k = lim = 0+(-5) = -5.
385. f(x) = x + (5) for x != -1, and f(-1) = k. f is continuous at x = -1 when k equals: A) 5 B) 3 C) 4 D) 6 **Answer: C** — Continuity needs k = lim = -1+(5) = 4.
386. lim x->4+ of 1/(x - 4) equals: A) -infinity B) infinity C) 0 D) does not exist (finite) **Answer: B** — Denominator approaches 0 through positive values, so quotient grows to +infinity.
387. lim x->infinity of (1x + 1)/(4x^2 + 1) equals: A) 0 B) infinity C) 1/4 D) 1 **Answer: A** — Denominator degree higher, so limit is 0.
388. lim x->3+ of 1/(x - 3) equals: A) -infinity B) 0 C) does not exist (finite) D) infinity **Answer: D** — Denominator approaches 0 through positive values, so quotient grows to +infinity.
389. lim x->infinity of (1 + 2/x)^x equals: A) 1 B) e C) e^4 D) e^2 **Answer: D** — Standard limit (1+a/x)^x -> e^a, here a=2.
390. lim x->infinity of (6x^2 + 3x + 1)/(4x^2 - x + 5) equals: A) 3/2 B) -3/2 C) 5/2 D) 1/2 **Answer: A** — Divide by x^2; limit is ratio of leading coefficients 6/4.
391. lim x->infinity of (6x^2 + 3x + 1)/(3x^2 - x + 5) equals: A) -2 B) 3 C) 2 D) 1 **Answer: C** — Divide by x^2; limit is ratio of leading coefficients 6/3.
392. lim x->-3 of (x^2 + (2)x + (3)) equals: A) 7 B) 6 C) 5 D) 8 **Answer: B** — Polynomials are continuous: substitute x=-3: 9+-6+3=6.
393. The vertical asymptote of f(x) = 1/(x - 4) is the line: A) x = -4 B) x = 4 C) y = 0 D) y = 4 **Answer: B** — Denominator zero at x=4 and |f| grows without bound there.
394. lim x->infinity of x^2/(8^x) equals: A) 0 B) infinity C) 1 D) 8 **Answer: A** — Exponential growth beats polynomial growth, so ratio tends to 0.
395. The horizontal asymptote of f(x) = (2x + -2)/(x + 2) as x -> infinity is: A) y = 0 B) y = -2 C) y = 2 D) x = -2 **Answer: C** — Ratio of leading coefficients is 2/1, so y=2.
396. lim x->0 of (e^(1x) - 1)/x equals: A) 2 B) 0 C) 3 D) 1 **Answer: D** — This is derivative of e^(1x) at 0, equal to 1.
397. The vertical asymptote of f(x) = 1/(x - 5) is the line: A) x = -5 B) y = 0 C) x = 5 D) y = 5 **Answer: C** — Denominator zero at x=5 and |f| grows without bound there.
398. If f is continuous on [0, 3], f(0) = -3 and f(3) = 3, the Intermediate Value Theorem guarantees: A) f is differentiable B) f is increasing C) f(c) = 0 for every c D) a root c in (0, 3) with f(c) = 0 **Answer: D** — 0 lies between f(0) and f(a), so IVT gives c with f(c)=0.
399. lim x->-1 of (x^2 + (-3)x + (-2)) equals: A) 2 B) 3 C) 1 D) 4 **Answer: A** — Polynomials are continuous: substitute x=-1: 1+3+-2=2.
400. lim x->5 of (x^2 - 25)/(x - 5) equals: A) 11 B) 10 C) 9 D) 12 **Answer: B** — Factor: (x-5)(x+5)/(x-5)=x+5 -> 10.
401. lim x->infinity of (1x^2 + 3x + 1)/(4x^2 - x + 5) equals: A) -1/4 B) 5/4 C) -3/4 D) 1/4 **Answer: D** — Divide by x^2; limit is ratio of leading coefficients 1/4.
402. lim x->infinity of 5/x equals: A) infinity B) 0 C) 5 D) 1 **Answer: B** — A constant over a growing denominator tends to 0.
403. lim x->infinity of (1x^2 + 3x + 1)/(3x^2 - x + 5) equals: A) -1/3 B) 4/3 C) 1/3 D) -2/3 **Answer: C** — Divide by x^2; limit is ratio of leading coefficients 1/3.
404. f(x) = x + (-2) for x != 4, and f(4) = k. f is continuous at x = 4 when k equals: A) 2 B) 3 C) 1 D) 4 **Answer: A** — Continuity needs k = lim = 4+(-2) = 2.
405. Which function is discontinuous at x = 1? A) f(x) = x^2 + 1 B) f(x) = sin x C) f(x) = e^x D) f(x) = 1/(x - 1) **Answer: D** — 1/(x-1) is undefined and unbounded near x=1; the others are continuous everywhere.
406. lim x->5 of (x^2 + (-4)x + (-5)) equals: A) 1 B) 0 C) -1 D) 2 **Answer: B** — Polynomials are continuous: substitute x=5: 25+-20+-5=0.
407. The vertical asymptote of f(x) = 1/(x - 1) is the line: A) x = -1 B) y = 0 C) x = 1 D) y = 1 **Answer: C** — Denominator zero at x=1 and |f| grows without bound there.
408. lim x->3 of (x^2 + (-2)x + (-2)) equals: A) 1 B) 2 C) 0 D) 3 **Answer: A** — Polynomials are continuous: substitute x=3: 9+-6+-2=1.
409. lim x->1 of (x^3 - (1))/(x - (1)) equals: A) 3 B) 4 C) 2 D) 5 **Answer: A** — Factor x^3-a^3=(x-a)(x^2+ax+a^2); limit = 3a^2 = 3.
410. lim x->0 of (e^(4x) - 1)/x equals: A) 5 B) 3 C) 4 D) 6 **Answer: C** — This is derivative of e^(4x) at 0, equal to 4.
411. lim x->infinity of (3x + 1)/(6x^2 + 1) equals: A) infinity B) 0 C) 1/2 D) 1 **Answer: B** — Denominator degree higher, so limit is 0.
412. lim x->-2 of (x^2 + (-2)x + (-1)) equals: A) 8 B) 6 C) 9 D) 7 **Answer: D** — Polynomials are continuous: substitute x=-2: 4+4+-1=7.
413. lim x->infinity of (1 + 6/x)^x equals: A) 1 B) e C) e^6 D) e^36 **Answer: C** — Standard limit (1+a/x)^x -> e^a, here a=6.
414. lim x->infinity of (6x + 1)/(2x^2 + 1) equals: A) infinity B) 3 C) 1 D) 0 **Answer: D** — Denominator degree higher, so limit is 0.
415. lim x->infinity of (1x^2 + 3x + 1)/(5x^2 - x + 5) equals: A) 1/5 B) -1/5 C) 6/5 D) -4/5 **Answer: A** — Divide by x^2; limit is ratio of leading coefficients 1/5.
416. f(x) = x + (-3) for x != 4, and f(4) = k. f is continuous at x = 4 when k equals: A) 2 B) 1 C) 0 D) 3 **Answer: B** — Continuity needs k = lim = 4+(-3) = 1.
417. f(x) = x + (-2) for x != -4, and f(-4) = k. f is continuous at x = -4 when k equals: A) -6 B) -5 C) -7 D) -4 **Answer: A** — Continuity needs k = lim = -4+(-2) = -6.
418. lim x->0 of (x^2 + (1)x + (4)) equals: A) 5 B) 3 C) 4 D) 6 **Answer: C** — Polynomials are continuous: substitute x=0: 0+0+4=4.
419. lim x->-3 of (x^2 + (-5)x + (4)) equals: A) 29 B) 27 C) 30 D) 28 **Answer: D** — Polynomials are continuous: substitute x=-3: 9+15+4=28.
420. lim x->4 of (x^2 + (0)x + (-3)) equals: A) 14 B) 13 C) 12 D) 15 **Answer: B** — Polynomials are continuous: substitute x=4: 16+0+-3=13.
421. lim x->0 of sin(6x)/(6x) by L'Hopital's rule (or standard limit) equals: A) 6 B) 0 C) 1/6 D) 1 **Answer: D** — 0/0 form; derivative ratio a cos(ax)/a -> 1.
422. f(x) = x^2 - 6x has its minimum at x = A) 4 B) 2 C) 3 D) 5 **Answer: C** — f'(x)=2x-6=0 gives x=3; parabola opens upward.
423. f(x) = x^3 - 27x has critical numbers: A) x = 3, not x = -3 B) x = 3 and x = -3 C) x = 9 and x = -9 D) no critical numbers **Answer: B** — f'(x)=3x^2-27=3(x^2-9)=0 at x=+/-3.
424. The derivative of sinh(5x) is: A) 5cosh(5x) B) cosh(5x) C) -5cosh(5x) D) 5sinh(5x) **Answer: A** — Derivative of sinh u is cosh u times u'.
425. The inflection point of f(x) = x^3 - 6x^2 is at x = A) 2 B) 3 C) 1 D) 4 **Answer: A** — f''(x)=6x-12=0 at x=2, and concavity changes there.
426. The slope of the tangent to y = x^2 + (-3) at x = 2 is: A) 5 B) 3 C) 4 D) 6 **Answer: C** — y'=2x; at x=2 slope=4.
427. f(x) = x^2 - 10x has its minimum at x = A) 6 B) 4 C) 7 D) 5 **Answer: D** — f'(x)=2x-10=0 gives x=5; parabola opens upward.
428. The inflection point of f(x) = x^3 - 3x^2 is at x = A) 2 B) 1 C) 0 D) 3 **Answer: B** — f''(x)=6x-6=0 at x=1, and concavity changes there.
429. The derivative of (x^2 + 1)^5 is: A) 10x(x^2 + 1)^4 B) 5(x^2 + 1)^4 C) 2x(x^2 + 1)^5 D) 5x(x^2 + 1)^4 **Answer: A** — Chain rule: 5(x^2+1)^4 x 2x.
430. If f(x) = x^7, then f'(0) equals: A) 1 B) -1 C) 0 D) 2 **Answer: C** — f'(x)=7x^6; at x=0: 7(0)^6=0.
431. f(x) = x^2 - 4x has its minimum at x = A) 3 B) 1 C) 4 D) 2 **Answer: D** — f'(x)=2x-4=0 gives x=2; parabola opens upward.
432. A square's side s = 6 cm grows at ds/dt = 6 cm/s. The area grows at (cm^2/s): A) 108 B) 72 C) 73 D) 71 **Answer: B** — A=s^2, dA/dt=2s ds/dt=2(6)(6)=72.
433. For f(x) = x^3 on [1, 7], the Mean Value Theorem slope (f(7)-f(1))/(7-1) equals: A) 57 B) 58 C) 56 D) 59 **Answer: A** — (343-1)/6=57; some c in (1,7) has f'(c) equal to this.
434. The derivative of cosh(3x) is: A) sinh(3x) B) -3sinh(3x) C) 3cosh(3x) D) 3sinh(3x) **Answer: D** — Derivative of cosh u is sinh u times u' (no minus sign, unlike cos).
435. If f(x) = x^2 + (-3)x, then f'(x) equals: A) x^1 + (-3) B) 2x^2 + (-3) C) 2x + (-3) D) 2x^1 **Answer: C** — Power rule: derivative of x^n is n x^(n-1); derivative of a x is a.
436. For the circle x^2 + y^2 = 100, dy/dx at (6, 8) equals: A) 3/4 B) -3/4 C) 1/4 D) -7/4 **Answer: B** — Implicit: 2x+2y y'=0 so y'=-x/y=-6/8.
437. The derivative of (x^2 + 1)^3 is: A) 6x(x^2 + 1)^2 B) 3(x^2 + 1)^2 C) 2x(x^2 + 1)^3 D) 3x(x^2 + 1)^2 **Answer: A** — Chain rule: 3(x^2+1)^2 x 2x.
438. On which interval is f(x) = x^2 - 2x decreasing? A) (1, infinity) B) (-infinity, infinity) C) (-infinity, 1) D) (-1, 1) **Answer: C** — f'(x)=2x-2<0 when x<1.
439. lim x->infinity of ln(x)/x^4 equals: A) infinity B) 0 C) 1 D) 4 **Answer: B** — L'Hopital: (1/x)/(a x^(a-1)) -> 0; logarithm grows slower than any power.
440. A square's side s = 6 cm grows at ds/dt = 2 cm/s. The area grows at (cm^2/s): A) 36 B) 25 C) 23 D) 24 **Answer: D** — A=s^2, dA/dt=2s ds/dt=2(6)(2)=24.
441. The slope of the tangent to y = x^2 + (4) at x = 2 is: A) 5 B) 3 C) 6 D) 4 **Answer: D** — y'=2x; at x=2 slope=4.
442. The derivative of (x^2 + 1)^4 is: A) 4(x^2 + 1)^3 B) 8x(x^2 + 1)^3 C) 2x(x^2 + 1)^4 D) 4x(x^2 + 1)^3 **Answer: B** — Chain rule: 4(x^2+1)^3 x 2x.
443. If f(x) = x^5, then f'(1) equals: A) 6 B) 4 C) 5 D) 7 **Answer: C** — f'(x)=5x^4; at x=1: 5(1)^4=5.
444. The derivative of tan(4x) is: A) 4sec^2(4x) B) sec^2(4x) C) -4sec^2(4x) D) 4tan(4x)sec(4x) **Answer: A** — d/dx tan u = sec^2 u times u'.
445. If f(x) = x^4, then f'(2) equals: A) 33 B) 31 C) 34 D) 32 **Answer: D** — f'(x)=4x^3; at x=2: 4(2)^3=32.
446. The derivative of arcsin(4x) is: A) 1/sqrt(1 - 16x^2) B) 4/sqrt(1 - 16x^2) C) 4/(1 + 16x^2) D) -4/sqrt(1 - 16x^2) **Answer: B** — d/dx arcsin u = u'/sqrt(1-u^2) with u=ax.
447. lim x->infinity of ln(x)/x^3 equals: A) 0 B) infinity C) 1 D) 3 **Answer: A** — L'Hopital: (1/x)/(a x^(a-1)) -> 0; logarithm grows slower than any power.
448. If f(x) = x^3 + (-1)x, then f'(x) equals: A) x^2 + (-1) B) 3x^3 + (-1) C) 3x^2 + (-1) D) 3x^2 **Answer: C** — Power rule: derivative of x^n is n x^(n-1); derivative of a x is a.
449. If f(x) = 6^x, then f'(x) equals: A) x6^(x-1) B) 6^x C) 6^x ln 6 D) 6^x / ln 6 **Answer: C** — Derivative of a^x is a^x ln a.
450. If f(x) = x^7 + (4)x, then f'(x) equals: A) 7x^6 + (4) B) x^6 + (4) C) 7x^7 + (4) D) 7x^6 **Answer: A** — Power rule: derivative of x^n is n x^(n-1); derivative of a x is a.
451. The inflection point of f(x) = x^3 - 9x^2 is at x = A) 4 B) 2 C) 5 D) 3 **Answer: D** — f''(x)=6x-18=0 at x=3, and concavity changes there.
452. The derivative of x^3 e^(6x) is: A) 3x^2e^(6x) B) e^(6x)(3x^2 + 6x^3) C) 6x^3e^(6x) D) e^(6x)(3x^3 + 6x^2) **Answer: B** — Product rule: derivative of first times second plus first times derivative of second.
453. For f(x) = x^3 on [2, 6], the Mean Value Theorem slope (f(6)-f(2))/(6-2) equals: A) 53 B) 51 C) 54 D) 52 **Answer: D** — (216-8)/4=52; some c in (2,6) has f'(c) equal to this.
454. The derivative of e^(5x) is: A) 5e^(5x) B) e^(5x) C) 5e^x D) e^(5x)/5 **Answer: A** — Chain rule multiplies by derivative of exponent, a.
455. lim x->0 of sin(5x)/(5x) by L'Hopital's rule (or standard limit) equals: A) 5 B) 0 C) 1 D) 1/5 **Answer: C** — 0/0 form; derivative ratio a cos(ax)/a -> 1.
456. On which interval is f(x) = x^2 - 6x decreasing? A) (3, infinity) B) (-infinity, 3) C) (-infinity, infinity) D) (-3, 3) **Answer: B** — f'(x)=2x-6<0 when x<3.
457. The derivative of e^(3x) is: A) e^(3x) B) 3e^x C) e^(3x)/3 D) 3e^(3x) **Answer: D** — Chain rule multiplies by derivative of exponent, a.
458. A square's side s = 7 cm grows at ds/dt = 4 cm/s. The area grows at (cm^2/s): A) 56 B) 84 C) 57 D) 55 **Answer: A** — A=s^2, dA/dt=2s ds/dt=2(7)(4)=56.
459. The derivative of sinh(6x) is: A) cosh(6x) B) 6cosh(6x) C) -6cosh(6x) D) 6sinh(6x) **Answer: B** — Derivative of sinh u is cosh u times u'.
460. The inflection point of f(x) = x^3 - 12x^2 is at x = A) 5 B) 3 C) 4 D) 6 **Answer: C** — f''(x)=6x-24=0 at x=4, and concavity changes there.
461. The derivative of sin(6x) is: A) 6cos(6x) B) cos(6x) C) -6cos(6x) D) 6sin(6x) **Answer: A** — Chain rule: cos(ax) times derivative of ax, which is a.
462. If f(x) = x^3, then f'(0) equals: A) 1 B) 0 C) -1 D) 2 **Answer: B** — f'(x)=3x^2; at x=0: 3(0)^2=0.
463. On which interval is f(x) = x^2 - 12x decreasing? A) (6, infinity) B) (-infinity, infinity) C) (-6, 6) D) (-infinity, 6) **Answer: D** — f'(x)=2x-12<0 when x<6.
464. If f(x) = x^7 + (1)x, then f'(x) equals: A) x^6 + (1) B) 7x^7 + (1) C) 7x^6 + (1) D) 7x^6 **Answer: C** — Power rule: derivative of x^n is n x^(n-1); derivative of a x is a.
465. The derivative of ln(6x) for x > 0 is: A) 1/x B) 6/x C) 1/(6x) D) 6ln x **Answer: A** — Chain rule: (6)/(6x)=1/x.
466. The derivative of sin(7x) is: A) cos(7x) B) 7cos(7x) C) -7cos(7x) D) 7sin(7x) **Answer: B** — Chain rule: cos(ax) times derivative of ax, which is a.
467. The derivative of ln(7x) for x > 0 is: A) 7/x B) 1/(7x) C) 1/x D) 7ln x **Answer: C** — Chain rule: (7)/(7x)=1/x.
468. The derivative of ln(3x) for x > 0 is: A) 3/x B) 1/(3x) C) 3ln x D) 1/x **Answer: D** — Chain rule: (3)/(3x)=1/x.
469. A square's side s = 8 cm grows at ds/dt = 3 cm/s. The area grows at (cm^2/s): A) 72 B) 49 C) 48 D) 47 **Answer: C** — A=s^2, dA/dt=2s ds/dt=2(8)(3)=48.
470. The derivative of arcsin(3x) is: A) 1/sqrt(1 - 9x^2) B) 3/(1 + 9x^2) C) -3/sqrt(1 - 9x^2) D) 3/sqrt(1 - 9x^2) **Answer: D** — d/dx arcsin u = u'/sqrt(1-u^2) with u=ax.
471. For f(x) = x^3 on [3, 5], the Mean Value Theorem slope (f(5)-f(3))/(5-3) equals: A) 49 B) 50 C) 48 D) 51 **Answer: A** — (125-27)/2=49; some c in (3,5) has f'(c) equal to this.
472. The derivative of arcsin(6x) is: A) 1/sqrt(1 - 36x^2) B) 6/sqrt(1 - 36x^2) C) 6/(1 + 36x^2) D) -6/sqrt(1 - 36x^2) **Answer: B** — d/dx arcsin u = u'/sqrt(1-u^2) with u=ax.
473. The derivative of x^4 e^(2x) is: A) 4x^3e^(2x) B) 2x^4e^(2x) C) e^(2x)(4x^3 + 2x^4) D) e^(2x)(4x^4 + 2x^3) **Answer: C** — Product rule: derivative of first times second plus first times derivative of second.
474. A square's side s = 4 cm grows at ds/dt = 2 cm/s. The area grows at (cm^2/s): A) 24 B) 17 C) 15 D) 16 **Answer: D** — A=s^2, dA/dt=2s ds/dt=2(4)(2)=16.
475. The derivative of sinh(2x) is: A) 2cosh(2x) B) cosh(2x) C) -2cosh(2x) D) 2sinh(2x) **Answer: A** — Derivative of sinh u is cosh u times u'.
476. lim x->infinity of ln(x)/x^6 equals: A) infinity B) 0 C) 1 D) 6 **Answer: B** — L'Hopital: (1/x)/(a x^(a-1)) -> 0; logarithm grows slower than any power.
477. The derivative of ln(4x) for x > 0 is: A) 4/x B) 1/(4x) C) 1/x D) 4ln x **Answer: C** — Chain rule: (4)/(4x)=1/x.
478. The derivative of cosh(5x) is: A) sinh(5x) B) -5sinh(5x) C) 5cosh(5x) D) 5sinh(5x) **Answer: D** — Derivative of cosh u is sinh u times u' (no minus sign, unlike cos).
479. The derivative of sinh(3x) is: A) cosh(3x) B) 3cosh(3x) C) -3cosh(3x) D) 3sinh(3x) **Answer: B** — Derivative of sinh u is cosh u times u'.
480. For the circle x^2 + y^2 = 25, dy/dx at (3, 4) equals: A) -3/4 B) 3/4 C) 1/4 D) -7/4 **Answer: A** — Implicit: 2x+2y y'=0 so y'=-x/y=-3/4.
481. The derivative of (x^2 + 1)^2 is: A) 2(x^2 + 1)^1 B) 2x(x^2 + 1)^2 C) 4x(x^2 + 1)^1 D) 2x(x^2 + 1)^1 **Answer: C** — Chain rule: 2(x^2+1)^1 x 2x.
482. A rectangle has perimeter 8. Its maximum area (a square) is: A) 6 B) 4 C) 2 D) 5 **Answer: B** — Side = perimeter/4 = 2; max area = 2^2=4.
483. The derivative of sin(5x) is: A) cos(5x) B) -5cos(5x) C) 5sin(5x) D) 5cos(5x) **Answer: D** — Chain rule: cos(ax) times derivative of ax, which is a.
484. For f(x) = x^3 on [3, 6], the Mean Value Theorem slope (f(6)-f(3))/(6-3) equals: A) 63 B) 64 C) 62 D) 65 **Answer: A** — (216-27)/3=63; some c in (3,6) has f'(c) equal to this.
485. A square's side s = 3 cm grows at ds/dt = 2 cm/s. The area grows at (cm^2/s): A) 18 B) 12 C) 13 D) 11 **Answer: B** — A=s^2, dA/dt=2s ds/dt=2(3)(2)=12.
486. If f(x) = 3^x, then f'(x) equals: A) 3^x ln 3 B) x3^(x-1) C) 3^x D) 3^x / ln 3 **Answer: A** — Derivative of a^x is a^x ln a.
487. The slope of the tangent to y = x^2 + (1) at x = 2 is: A) 5 B) 3 C) 6 D) 4 **Answer: D** — y'=2x; at x=2 slope=4.
488. The derivative of tan(3x) is: A) sec^2(3x) B) -3sec^2(3x) C) 3sec^2(3x) D) 3tan(3x)sec(3x) **Answer: C** — d/dx tan u = sec^2 u times u'.
489. A rectangle has perimeter 32. Its maximum area (a square) is: A) 72 B) 64 C) 56 D) 65 **Answer: B** — Side = perimeter/4 = 8; max area = 8^2=64.
490. If f(x) = x^4 + (-5)x, then f'(x) equals: A) 4x^3 + (-5) B) x^3 + (-5) C) 4x^4 + (-5) D) 4x^3 **Answer: A** — Power rule: derivative of x^n is n x^(n-1); derivative of a x is a.
491. The derivative of cosh(1x) is: A) sinh(1x) B) -1sinh(1x) C) 1sinh(1x) D) 1cosh(1x) **Answer: C** — Derivative of cosh u is sinh u times u' (no minus sign, unlike cos).
492. For the circle x^2 + y^2 = 169, dy/dx at (5, 12) equals: A) 5/12 B) 7/12 C) -17/12 D) -5/12 **Answer: D** — Implicit: 2x+2y y'=0 so y'=-x/y=-5/12.
493. The derivative of tan(2x) is: A) sec^2(2x) B) 2sec^2(2x) C) -2sec^2(2x) D) 2tan(2x)sec(2x) **Answer: B** — d/dx tan u = sec^2 u times u'.
494. f(x) = x^2 - 8x has its minimum at x = A) 5 B) 3 C) 4 D) 6 **Answer: C** — f'(x)=2x-8=0 gives x=4; parabola opens upward.
495. The derivative of tan(6x) is: A) sec^2(6x) B) -6sec^2(6x) C) 6tan(6x)sec(6x) D) 6sec^2(6x) **Answer: D** — d/dx tan u = sec^2 u times u'.
496. f(x) = x^3 - 75x has critical numbers: A) x = 5 and x = -5 B) x = 5, not x = -5 C) x = 15 and x = -15 D) no critical numbers **Answer: A** — f'(x)=3x^2-75=3(x^2-25)=0 at x=+/-5.
497. If f(x) = x^4, then f'(-2) equals: A) -31 B) -32 C) -33 D) -30 **Answer: B** — f'(x)=4x^3; at x=-2: 4(-2)^3=-32.
498. f(x) = x^3 - 48x has critical numbers: A) x = 4 and x = -4 B) x = 4, not x = -4 C) x = 12 and x = -12 D) no critical numbers **Answer: A** — f'(x)=3x^2-48=3(x^2-16)=0 at x=+/-4.
499. The slope of the tangent to y = x^2 + (0) at x = 5 is: A) 11 B) 9 C) 12 D) 10 **Answer: D** — y'=2x; at x=5 slope=10.
500. If f(x) = x^4 + (5)x, then f'(x) equals: A) x^3 + (5) B) 4x^4 + (5) C) 4x^3 + (5) D) 4x^3 **Answer: C** — Power rule: derivative of x^n is n x^(n-1); derivative of a x is a.
501. If f(x) = 7^x, then f'(x) equals: A) 7^x ln 7 B) x7^(x-1) C) 7^x D) 7^x / ln 7 **Answer: A** — Derivative of a^x is a^x ln a.
502. f(x) = x^3 - 3x has critical numbers: A) x = 1, not x = -1 B) x = 3 and x = -3 C) x = 1 and x = -1 D) no critical numbers **Answer: C** — f'(x)=3x^2-3=3(x^2-1)=0 at x=+/-1.
503. The derivative of arctan(4x) is: A) 1/(1 + 16x^2) B) 4/sqrt(1 - 16x^2) C) -4/(1 + 16x^2) D) 4/(1 + 16x^2) **Answer: D** — d/dx arctan u = u'/(1+u^2) with u=ax.
504. lim x->0 of sin(3x)/(3x) by L'Hopital's rule (or standard limit) equals: A) 3 B) 1 C) 0 D) 1/3 **Answer: B** — 0/0 form; derivative ratio a cos(ax)/a -> 1.
505. The derivative of sinh(4x) is: A) cosh(4x) B) -4cosh(4x) C) 4cosh(4x) D) 4sinh(4x) **Answer: C** — Derivative of sinh u is cosh u times u'.
506. If f(x) = x^6, then f'(-1) equals: A) -5 B) -7 C) -4 D) -6 **Answer: D** — f'(x)=6x^5; at x=-1: 6(-1)^5=-6.
507. The slope of the tangent to y = x^2 + (-1) at x = 3 is: A) 7 B) 6 C) 5 D) 8 **Answer: B** — y'=2x; at x=3 slope=6.
508. The derivative of sin(3x) is: A) 3cos(3x) B) cos(3x) C) -3cos(3x) D) 3sin(3x) **Answer: A** — Chain rule: cos(ax) times derivative of ax, which is a.
509. A square's side s = 4 cm grows at ds/dt = 3 cm/s. The area grows at (cm^2/s): A) 36 B) 25 C) 24 D) 23 **Answer: C** — A=s^2, dA/dt=2s ds/dt=2(4)(3)=24.
510. On which interval is f(x) = x^2 - 10x decreasing? A) (-infinity, 5) B) (5, infinity) C) (-infinity, infinity) D) (-5, 5) **Answer: A** — f'(x)=2x-10<0 when x<5.
511. If f(x) = x^5, then f'(2) equals: A) 81 B) 80 C) 79 D) 82 **Answer: B** — f'(x)=5x^4; at x=2: 5(2)^4=80.
512. lim x->infinity of ln(x)/x^2 equals: A) infinity B) 1 C) 2 D) 0 **Answer: D** — L'Hopital: (1/x)/(a x^(a-1)) -> 0; logarithm grows slower than any power.
513. For f(x) = x^3 on [0, 6], the Mean Value Theorem slope (f(6)-f(0))/(6-0) equals: A) 36 B) 37 C) 35 D) 38 **Answer: A** — (216-0)/6=36; some c in (0,6) has f'(c) equal to this.
514. The derivative of sin(2x) is: A) cos(2x) B) -2cos(2x) C) 2cos(2x) D) 2sin(2x) **Answer: C** — Chain rule: cos(ax) times derivative of ax, which is a.
515. The derivative of arctan(6x) is: A) 1/(1 + 36x^2) B) 6/(1 + 36x^2) C) 6/sqrt(1 - 36x^2) D) -6/(1 + 36x^2) **Answer: B** — d/dx arctan u = u'/(1+u^2) with u=ax.
516. The derivative of arctan(5x) is: A) 1/(1 + 25x^2) B) 5/sqrt(1 - 25x^2) C) -5/(1 + 25x^2) D) 5/(1 + 25x^2) **Answer: D** — d/dx arctan u = u'/(1+u^2) with u=ax.
517. The derivative of (x^2 + 1)^6 is: A) 6(x^2 + 1)^5 B) 12x(x^2 + 1)^5 C) 2x(x^2 + 1)^6 D) 6x(x^2 + 1)^5 **Answer: B** — Chain rule: 6(x^2+1)^5 x 2x.
518. A square's side s = 7 cm grows at ds/dt = 2 cm/s. The area grows at (cm^2/s): A) 42 B) 29 C) 27 D) 28 **Answer: D** — A=s^2, dA/dt=2s ds/dt=2(7)(2)=28.
519. The derivative of ln(5x) for x > 0 is: A) 5/x B) 1/(5x) C) 1/x D) 5ln x **Answer: C** — Chain rule: (5)/(5x)=1/x.
520. For f(x) = x^3 on [3, 7], the Mean Value Theorem slope (f(7)-f(3))/(7-3) equals: A) 79 B) 80 C) 78 D) 81 **Answer: A** — (343-27)/4=79; some c in (3,7) has f'(c) equal to this.
521. lim x->infinity of ln(x)/x^5 equals: A) infinity B) 1 C) 5 D) 0 **Answer: D** — L'Hopital: (1/x)/(a x^(a-1)) -> 0; logarithm grows slower than any power.
522. The slope of the tangent to y = x^2 + (-2) at x = 2 is: A) 5 B) 3 C) 4 D) 6 **Answer: C** — y'=2x; at x=2 slope=4.
523. The derivative of arcsin(5x) is: A) 5/sqrt(1 - 25x^2) B) 1/sqrt(1 - 25x^2) C) 5/(1 + 25x^2) D) -5/sqrt(1 - 25x^2) **Answer: A** — d/dx arcsin u = u'/sqrt(1-u^2) with u=ax.
524. The inflection point of f(x) = x^3 - 15x^2 is at x = A) 6 B) 5 C) 4 D) 7 **Answer: B** — f''(x)=6x-30=0 at x=5, and concavity changes there.
525. The slope of the tangent to y = x^2 + (0) at x = 2 is: A) 5 B) 3 C) 6 D) 4 **Answer: D** — y'=2x; at x=2 slope=4.
526. If f(x) = 2^x, then f'(x) equals: A) x2^(x-1) B) 2^x C) 2^x ln 2 D) 2^x / ln 2 **Answer: C** — Derivative of a^x is a^x ln a.
527. The derivative of arcsin(2x) is: A) 1/sqrt(1 - 4x^2) B) 2/sqrt(1 - 4x^2) C) 2/(1 + 4x^2) D) -2/sqrt(1 - 4x^2) **Answer: B** — d/dx arcsin u = u'/sqrt(1-u^2) with u=ax.
528. On which interval is f(x) = x^2 - 8x decreasing? A) (-infinity, 4) B) (4, infinity) C) (-infinity, infinity) D) (-4, 4) **Answer: A** — f'(x)=2x-8<0 when x<4.
529. The derivative of sinh(1x) is: A) 1cosh(1x) B) cosh(1x) C) -1cosh(1x) D) 1sinh(1x) **Answer: A** — Derivative of sinh u is cosh u times u'.
530. f(x) = x^2 - 2x has its minimum at x = A) 2 B) 0 C) 1 D) 3 **Answer: C** — f'(x)=2x-2=0 gives x=1; parabola opens upward.
531. For f(x) = x^3 on [1, 4], the Mean Value Theorem slope (f(4)-f(1))/(4-1) equals: A) 22 B) 20 C) 23 D) 21 **Answer: D** — (64-1)/3=21; some c in (1,4) has f'(c) equal to this.
532. If f(x) = x^6 + (-3)x, then f'(x) equals: A) x^5 + (-3) B) 6x^5 + (-3) C) 6x^6 + (-3) D) 6x^5 **Answer: B** — Power rule: derivative of x^n is n x^(n-1); derivative of a x is a.
533. For the circle x^2 + y^2 = 289, dy/dx at (8, 15) equals: A) 8/15 B) 7/15 C) -23/15 D) -8/15 **Answer: D** — Implicit: 2x+2y y'=0 so y'=-x/y=-8/15.
534. A rectangle has perimeter 20. Its maximum area (a square) is: A) 30 B) 25 C) 20 D) 26 **Answer: B** — Side = perimeter/4 = 5; max area = 5^2=25.
535. A rectangle has perimeter 28. Its maximum area (a square) is: A) 49 B) 56 C) 42 D) 50 **Answer: A** — Side = perimeter/4 = 7; max area = 7^2=49.
536. The slope of the tangent to y = x^2 + (0) at x = 4 is: A) 9 B) 7 C) 8 D) 10 **Answer: C** — y'=2x; at x=4 slope=8.
537. A rectangle has perimeter 36. Its maximum area (a square) is: A) 81 B) 90 C) 72 D) 82 **Answer: A** — Side = perimeter/4 = 9; max area = 9^2=81.
538. The derivative of x^3 e^(3x) is: A) 3x^2e^(3x) B) 3x^3e^(3x) C) e^(3x)(3x^2 + 3x^3) D) e^(3x)(3x^3 + 3x^2) **Answer: C** — Product rule: derivative of first times second plus first times derivative of second.
539. If f(x) = 5^x, then f'(x) equals: A) x5^(x-1) B) 5^x ln 5 C) 5^x D) 5^x / ln 5 **Answer: B** — Derivative of a^x is a^x ln a.
540. The derivative of x^1 e^(3x) is: A) 1x^0e^(3x) B) 3x^1e^(3x) C) e^(3x)(1x^1 + 3x^0) D) e^(3x)(1 + 3x) **Answer: D** — Product rule: derivative of first times second plus first times derivative of second.
541. The derivative of sin(4x) is: A) 4cos(4x) B) cos(4x) C) -4cos(4x) D) 4sin(4x) **Answer: A** — Chain rule: cos(ax) times derivative of ax, which is a.
542. The derivative of cosh(2x) is: A) sinh(2x) B) -2sinh(2x) C) 2sinh(2x) D) 2cosh(2x) **Answer: C** — Derivative of cosh u is sinh u times u' (no minus sign, unlike cos).
543. The derivative of cosh(4x) is: A) sinh(4x) B) 4sinh(4x) C) -4sinh(4x) D) 4cosh(4x) **Answer: B** — Derivative of cosh u is sinh u times u' (no minus sign, unlike cos).
544. If f(x) = x^2 + (-5)x, then f'(x) equals: A) x^1 + (-5) B) 2x^2 + (-5) C) 2x^1 D) 2x + (-5) **Answer: D** — Power rule: derivative of x^n is n x^(n-1); derivative of a x is a.
545. A square's side s = 7 cm grows at ds/dt = 6 cm/s. The area grows at (cm^2/s): A) 126 B) 84 C) 85 D) 83 **Answer: B** — A=s^2, dA/dt=2s ds/dt=2(7)(6)=84.
546. If f(x) = x^6 + (-2)x, then f'(x) equals: A) 6x^5 + (-2) B) x^5 + (-2) C) 6x^6 + (-2) D) 6x^5 **Answer: A** — Power rule: derivative of x^n is n x^(n-1); derivative of a x is a.
547. If f(x) = x^4, then f'(0) equals: A) 1 B) -1 C) 2 D) 0 **Answer: D** — f'(x)=4x^3; at x=0: 4(0)^3=0.
548. A rectangle has perimeter 12. Its maximum area (a square) is: A) 12 B) 6 C) 9 D) 10 **Answer: C** — Side = perimeter/4 = 3; max area = 3^2=9.
549. A rectangle has perimeter 16. Its maximum area (a square) is: A) 20 B) 16 C) 12 D) 17 **Answer: B** — Side = perimeter/4 = 4; max area = 4^2=16.
550. If f(x) = x^2, then f'(3) equals: A) 7 B) 5 C) 8 D) 6 **Answer: D** — f'(x)=2x^1; at x=3: 2(3)^1=6.
551. If f(x) = x^2, then f'(2) equals: A) 5 B) 3 C) 4 D) 6 **Answer: C** — f'(x)=2x^1; at x=2: 2(2)^1=4.
552. If f(x) = x^6 + (4)x, then f'(x) equals: A) 6x^5 + (4) B) x^5 + (4) C) 6x^6 + (4) D) 6x^5 **Answer: A** — Power rule: derivative of x^n is n x^(n-1); derivative of a x is a.
553. The derivative of tan(5x) is: A) sec^2(5x) B) -5sec^2(5x) C) 5sec^2(5x) D) 5tan(5x)sec(5x) **Answer: C** — d/dx tan u = sec^2 u times u'.
554. For f(x) = x^3 on [0, 5], the Mean Value Theorem slope (f(5)-f(0))/(5-0) equals: A) 26 B) 25 C) 24 D) 27 **Answer: B** — (125-0)/5=25; some c in (0,5) has f'(c) equal to this.
555. A square's side s = 2 cm grows at ds/dt = 3 cm/s. The area grows at (cm^2/s): A) 18 B) 13 C) 11 D) 12 **Answer: D** — A=s^2, dA/dt=2s ds/dt=2(2)(3)=12.
556. The derivative of e^(4x) is: A) 4e^(4x) B) e^(4x) C) 4e^x D) e^(4x)/4 **Answer: A** — Chain rule multiplies by derivative of exponent, a.
557. The derivative of arctan(2x) is: A) 1/(1 + 4x^2) B) 2/(1 + 4x^2) C) 2/sqrt(1 - 4x^2) D) -2/(1 + 4x^2) **Answer: B** — d/dx arctan u = u'/(1+u^2) with u=ax.
558. The derivative of arctan(3x) is: A) 1/(1 + 9x^2) B) 3/sqrt(1 - 9x^2) C) -3/(1 + 9x^2) D) 3/(1 + 9x^2) **Answer: D** — d/dx arctan u = u'/(1+u^2) with u=ax.
559. The derivative of cosh(6x) is: A) sinh(6x) B) -6sinh(6x) C) 6sinh(6x) D) 6cosh(6x) **Answer: C** — Derivative of cosh u is sinh u times u' (no minus sign, unlike cos).
560. lim x->infinity of ln(x)/x^7 equals: A) 0 B) infinity C) 1 D) 7 **Answer: A** — L'Hopital: (1/x)/(a x^(a-1)) -> 0; logarithm grows slower than any power.
561. For f(x) = x^3 on [0, 4], the Mean Value Theorem slope (f(4)-f(0))/(4-0) equals: A) 17 B) 15 C) 18 D) 16 **Answer: D** — (64-0)/4=16; some c in (0,4) has f'(c) equal to this.
562. For f(x) = x^3 on [0, 7], the Mean Value Theorem slope (f(7)-f(0))/(7-0) equals: A) 50 B) 49 C) 48 D) 51 **Answer: B** — (343-0)/7=49; some c in (0,7) has f'(c) equal to this.
563. A square's side s = 2 cm grows at ds/dt = 4 cm/s. The area grows at (cm^2/s): A) 24 B) 17 C) 16 D) 15 **Answer: C** — A=s^2, dA/dt=2s ds/dt=2(2)(4)=16.
564. The derivative of x^4 e^(3x) is: A) e^(3x)(4x^3 + 3x^4) B) 4x^3e^(3x) C) 3x^4e^(3x) D) e^(3x)(4x^4 + 3x^3) **Answer: A** — Product rule: derivative of first times second plus first times derivative of second.
565. A square's side s = 6 cm grows at ds/dt = 4 cm/s. The area grows at (cm^2/s): A) 72 B) 49 C) 47 D) 48 **Answer: D** — A=s^2, dA/dt=2s ds/dt=2(6)(4)=48.
566. The derivative of x^1 e^(4x) is: A) 1x^0e^(4x) B) e^(4x)(1 + 4x) C) 4x^1e^(4x) D) e^(4x)(1x^1 + 4x^0) **Answer: B** — Product rule: derivative of first times second plus first times derivative of second.
567. lim x->0 of sin(4x)/(4x) by L'Hopital's rule (or standard limit) equals: A) 1 B) 4 C) 0 D) 1/4 **Answer: A** — 0/0 form; derivative ratio a cos(ax)/a -> 1.
568. A square's side s = 5 cm grows at ds/dt = 4 cm/s. The area grows at (cm^2/s): A) 60 B) 41 C) 40 D) 39 **Answer: C** — A=s^2, dA/dt=2s ds/dt=2(5)(4)=40.
569. The derivative of tan(1x) is: A) sec^2(1x) B) -1sec^2(1x) C) 1sec^2(1x) D) 1tan(1x)sec(1x) **Answer: C** — d/dx tan u = sec^2 u times u'.
570. A square's side s = 7 cm grows at ds/dt = 3 cm/s. The area grows at (cm^2/s): A) 63 B) 42 C) 43 D) 41 **Answer: B** — A=s^2, dA/dt=2s ds/dt=2(7)(3)=42.
571. The derivative of e^(7x) is: A) e^(7x) B) 7e^x C) e^(7x)/7 D) 7e^(7x) **Answer: D** — Chain rule multiplies by derivative of exponent, a.
572. If f(x) = x^3 + (-2)x, then f'(x) equals: A) 3x^2 + (-2) B) x^2 + (-2) C) 3x^3 + (-2) D) 3x^2 **Answer: A** — Power rule: derivative of x^n is n x^(n-1); derivative of a x is a.
573. If f(x) = x^3, then f'(-3) equals: A) 28 B) 26 C) 29 D) 27 **Answer: D** — f'(x)=3x^2; at x=-3: 3(-3)^2=27.
574. The derivative of x^3 e^(4x) is: A) e^(4x)(3x^2 + 4x^3) B) 3x^2e^(4x) C) 4x^3e^(4x) D) e^(4x)(3x^3 + 4x^2) **Answer: A** — Product rule: derivative of first times second plus first times derivative of second.
575. The derivative of x^5 e^(4x) is: A) 5x^4e^(4x) B) 4x^5e^(4x) C) e^(4x)(5x^4 + 4x^5) D) e^(4x)(5x^5 + 4x^4) **Answer: C** — Product rule: derivative of first times second plus first times derivative of second.
576. The derivative of x^6 e^(3x) is: A) 6x^5e^(3x) B) e^(3x)(6x^5 + 3x^6) C) 3x^6e^(3x) D) e^(3x)(6x^6 + 3x^5) **Answer: B** — Product rule: derivative of first times second plus first times derivative of second.
577. For f(x) = x^3 on [2, 7], the Mean Value Theorem slope (f(7)-f(2))/(7-2) equals: A) 67 B) 68 C) 66 D) 69 **Answer: A** — (343-8)/5=67; some c in (2,7) has f'(c) equal to this.
578. The derivative of ln(2x) for x > 0 is: A) 2/x B) 1/x C) 1/(2x) D) 2ln x **Answer: B** — Chain rule: (2)/(2x)=1/x.
579. If f(x) = x^3 + (5)x, then f'(x) equals: A) x^2 + (5) B) 3x^3 + (5) C) 3x^2 D) 3x^2 + (5) **Answer: D** — Power rule: derivative of x^n is n x^(n-1); derivative of a x is a.
580. If f(x) = x^4 + (-3)x, then f'(x) equals: A) x^3 + (-3) B) 4x^4 + (-3) C) 4x^3 + (-3) D) 4x^3 **Answer: C** — Power rule: derivative of x^n is n x^(n-1); derivative of a x is a.
581. A rectangle has perimeter 24. Its maximum area (a square) is: A) 42 B) 30 C) 37 D) 36 **Answer: D** — Side = perimeter/4 = 6; max area = 6^2=36.
582. If f(x) = x^5 + (-5)x, then f'(x) equals: A) 5x^4 + (-5) B) x^4 + (-5) C) 5x^5 + (-5) D) 5x^4 **Answer: A** — Power rule: derivative of x^n is n x^(n-1); derivative of a x is a.
583. If f(x) = x^6, then f'(-2) equals: A) -191 B) -193 C) -192 D) -190 **Answer: C** — f'(x)=6x^5; at x=-2: 6(-2)^5=-192.
584. The derivative of x^6 e^(6x) is: A) 6x^5e^(6x) B) e^(6x)(6x^5 + 6x^6) C) 6x^6e^(6x) D) e^(6x)(6x^6 + 6x^5) **Answer: B** — Product rule: derivative of first times second plus first times derivative of second.
585. The slope of the tangent to y = x^2 + (2) at x = 5 is: A) 11 B) 9 C) 10 D) 12 **Answer: C** — y'=2x; at x=5 slope=10.
586. For sqrt(9 - x^2), the standard trigonometric substitution is: A) x = 3tan(theta) B) x = 3sin(theta) C) x = 3sec(theta) D) x = 3cosh(theta) **Answer: B** — a^2-x^2 suggests x=a sin theta, giving a cos theta under root.
587. By FTC with chain rule, d/dx of the integral from 0 to x^2 of t^2 dt equals: A) x^(22) B) 2x^(22) C) x^2 D) 2x*x^(22) **Answer: D** — Integrand at x^2 is (x^2)^2=x^(22); multiply by derivative of x^2, which is 2x.
588. The indefinite integral of sec^2(4x) dx equals: A) tan(4x)/4 + C B) tan(4x) + C C) -tan(4x)/4 + C D) sec(4x)tan(4x) + C **Answer: A** — Integral of sec^2 u is tan u; divide by a.
589. The indefinite integral of 1/sqrt(16 - x^2) dx equals: A) arctan(x/4) + C B) (1/4)arcsin(x/4) + C C) arcsin(x/4) + C D) -arcsin(x/4) + C **Answer: C** — Standard form int dx/sqrt(a^2-x^2)=arcsin(x/a)+C.
590. The indefinite integral of e^(6x) dx equals: A) 6e^(6x) + C B) e^(6x)/6 + C C) e^x + C D) e^(6x) + C **Answer: B** — Substitute u=ax; integral is e^(ax)/a + C.
591. The indefinite integral of cos(5x) dx equals: A) -sin(5x)/5 + C B) 5sin(5x) + C C) cos(5x)/5 + C D) sin(5x)/5 + C **Answer: D** — Integral of cos u is sin u; divide by a.
592. Integration by parts: the integral of x e^(6x) dx equals: A) e^(6x)(6x - 1)/36 + C B) x e^(6x)/6 + C C) e^(6x)(6x + 1)/36 + C D) e^(6x)/6 + C **Answer: A** — Parts with u=x, dv=e^(ax)dx gives the stated result; differentiate to check.
593. The definite integral from 2 to 5 of x^2 dx equals: A) -39 B) 39 C) 40 D) 38 **Answer: B** — [x^3/3] from 2 to 5 = (125-8)/3 = 39.
594. Using substitution, the integral of 12x(x^2 + 1)^5 dx equals: A) (x^2 + 1)^6 + C B) (x^2 + 1)^5 + C C) 6(x^2 + 1)^6 + C D) x(x^2 + 1)^6 + C **Answer: A** — Let u=x^2+1, du=2x dx; integral becomes 6 int u^5 du = u^6+C.
595. If the integral from 1 to 8 of f(x) dx = 8, then the integral from 8 to 1 of f(x) dx equals: A) -7 B) -9 C) -8 D) -6 **Answer: C** — Reversing limits changes the sign.
596. The area under y = 7 - x above the x-axis from x = 0 to x = 7 is: A) -49/2 B) 51/2 C) 47/2 D) 49/2 **Answer: D** — Triangle base 7 height 7: area 7^2/2=49/2; also by integral.
597. The indefinite integral of 1/(x + 2) dx equals: A) ln|x + 2| + C B) 1/(x + 2)^2 + C C) ln|x| + 2 + C D) (x + 2)^2/2 + C **Answer: A** — Substitute u=x+a; integral of 1/u is ln|u|+C.
598. For sqrt(4 - x^2), the standard trigonometric substitution is: A) x = 2tan(theta) B) x = 2sec(theta) C) x = 2cosh(theta) D) x = 2sin(theta) **Answer: D** — a^2-x^2 suggests x=a sin theta, giving a cos theta under root.
599. By FTC with chain rule, d/dx of the integral from 0 to x^2 of t^7 dt equals: A) x^(27) B) 2x^(27) C) 2x*x^(27) D) x^7 **Answer: C** — Integrand at x^2 is (x^2)^7=x^(27); multiply by derivative of x^2, which is 2x.
600. If the integral from 1 to 9 of f(x) dx = 9, then the integral from 9 to 1 of f(x) dx equals: A) -8 B) -9 C) -10 D) -7 **Answer: B** — Reversing limits changes the sign.
601. By FTC, d/dx of the integral from 0 to x of t^2 dt equals: A) x^3/3 B) 2x^1 C) 0 D) x^2 **Answer: D** — FTC Part 1: derivative of integral to x is integrand at x.
602. The average value of f(x) = 3x on [0, 2] is: A) 4 B) 3 C) 2 D) 5 **Answer: B** — Average = (1/2) int_0^2 3x dx = (1/2)(6) = 3.
603. By FTC, d/dx of the integral from 0 to x of t^4 dt equals: A) x^5/5 B) 4x^3 C) x^4 D) 0 **Answer: C** — FTC Part 1: derivative of integral to x is integrand at x.
604. By FTC, d/dx of the integral from 0 to x of t^3 dt equals: A) x^3 B) x^4/4 C) 3x^2 D) 0 **Answer: A** — FTC Part 1: derivative of integral to x is integrand at x.
605. Integration by parts: the integral of x e^(5x) dx equals: A) x e^(5x)/5 + C B) e^(5x)(5x + 1)/25 + C C) e^(5x)(5x - 1)/25 + C D) e^(5x)/5 + C **Answer: C** — Parts with u=x, dv=e^(ax)dx gives the stated result; differentiate to check.
606. The indefinite integral of sec^2(2x) dx equals: A) tan(2x) + C B) tan(2x)/2 + C C) -tan(2x)/2 + C D) sec(2x)tan(2x) + C **Answer: B** — Integral of sec^2 u is tan u; divide by a.
607. The indefinite integral of x^7 dx equals: A) 7x^6 + C B) x^8 + C C) x^7/7 + C D) x^8/8 + C **Answer: D** — Power rule for integrals: raise exponent by 1, divide by new exponent.
608. By FTC with chain rule, d/dx of the integral from 0 to x^2 of t^4 dt equals: A) 2x*x^(24) B) x^(24) C) 2x^(24) D) x^4 **Answer: A** — Integrand at x^2 is (x^2)^4=x^(24); multiply by derivative of x^2, which is 2x.
609. The average value of f(x) = 5x on [0, 2] is: A) 6 B) 5 C) 4 D) 7 **Answer: B** — Average = (1/2) int_0^2 5x dx = (1/2)(10) = 5.
610. The definite integral from 3 to 2 of x^2 dx equals: A) -19/3 B) 19/3 C) -16/3 D) -22/3 **Answer: A** — [x^3/3] from 3 to 2 = (8-27)/3 = -19/3.
611. The improper integral from 1 to infinity of dx/x^(1/2) : A) converges to 1 B) converges to 0 C) converges to 2 D) diverges **Answer: D** — p-integral at infinity converges only for p>1; here p<1 so it diverges.
612. The definite integral from 1 to 2 of x^2 dx equals: A) -7/3 B) 10/3 C) 7/3 D) 4/3 **Answer: C** — [x^3/3] from 1 to 2 = (8-1)/3 = 7/3.
613. The indefinite integral of sec^2(3x) dx equals: A) tan(3x) + C B) -tan(3x)/3 + C C) sec(3x)tan(3x) + C D) tan(3x)/3 + C **Answer: D** — Integral of sec^2 u is tan u; divide by a.
614. The improper integral from 1 to infinity of dx/x^4 equals: A) -1/3 B) 1/3 C) 4/3 D) -2/3 **Answer: B** — Antiderivative x^(1-4)/(1-4); limit at infinity 0, value 1/3.
615. In partial fractions, 1/((x - 5)(x - 1)) = A/(x - 5) + B/(x - 1) with A equal to: A) 1/4 B) -1/4 C) 5/4 D) -3/4 **Answer: A** — Cover-up: A = 1/(5-1) = 1/4.
616. Using substitution, the integral of 10x(x^2 + 1)^4 dx equals: A) (x^2 + 1)^4 + C B) 5(x^2 + 1)^5 + C C) (x^2 + 1)^5 + C D) x(x^2 + 1)^5 + C **Answer: C** — Let u=x^2+1, du=2x dx; integral becomes 5 int u^4 du = u^5+C.
617. The average value of f(x) = 6x on [0, 2] is: A) 6 B) 7 C) 5 D) 8 **Answer: A** — Average = (1/2) int_0^2 6x dx = (1/2)(12) = 6.
618. The improper integral from 1 to infinity of dx/x^(2/3) : A) converges to 1 B) converges to 0 C) converges to 2 D) diverges **Answer: D** — p-integral at infinity converges only for p>1; here p<1 so it diverges.
619. For sqrt(x^2 + 25), the standard trigonometric substitution is: A) x = 5sin(theta) B) x = 5tan(theta) C) x = 5sec(theta) D) x = 5cos(theta) **Answer: B** — x^2+a^2 suggests x=a tan theta, using 1+tan^2=sec^2.
620. For sqrt(x^2 + 4), the standard trigonometric substitution is: A) x = 2sin(theta) B) x = 2sec(theta) C) x = 2tan(theta) D) x = 2cos(theta) **Answer: C** — x^2+a^2 suggests x=a tan theta, using 1+tan^2=sec^2.
621. The area under y = 2 - x above the x-axis from x = 0 to x = 2 is: A) -2 B) 2 C) 3 D) 1 **Answer: B** — Triangle base 2 height 2: area 2^2/2=2; also by integral.
622. The indefinite integral of sin(5x) dx equals: A) cos(5x)/5 + C B) -5cos(5x) + C C) -cos(5x)/5 + C D) sin(5x)/5 + C **Answer: C** — Integral of sin u is -cos u; chain factor divides by a.
623. If the integral from 4 to 9 of f(x) dx = 36, then the integral from 9 to 4 of f(x) dx equals: A) -36 B) -35 C) -37 D) -34 **Answer: A** — Reversing limits changes the sign.
624. The indefinite integral of 1/(x + 5) dx equals: A) 1/(x + 5)^2 + C B) ln|x| + 5 + C C) (x + 5)^2/2 + C D) ln|x + 5| + C **Answer: D** — Substitute u=x+a; integral of 1/u is ln|u|+C.
625. If the integral from 4 to 7 of f(x) dx = 28, then the integral from 7 to 4 of f(x) dx equals: A) -27 B) -29 C) -26 D) -28 **Answer: D** — Reversing limits changes the sign.
626. The definite integral from 0 to 3 of 5x dx equals: A) -45/2 B) 45/2 C) 47/2 D) 43/2 **Answer: B** — Antiderivative 5x^2/2 evaluated 0 to 3 gives 45/2.
627. The indefinite integral of x^3 dx equals: A) x^4/4 + C B) 3x^2 + C C) x^4 + C D) x^3/3 + C **Answer: A** — Power rule for integrals: raise exponent by 1, divide by new exponent.
628. If the integral from 1 to 7 of f(x) dx = 7, then the integral from 7 to 1 of f(x) dx equals: A) -6 B) -8 C) -7 D) -5 **Answer: C** — Reversing limits changes the sign.
629. For sqrt(25 - x^2), the standard trigonometric substitution is: A) x = 5tan(theta) B) x = 5sec(theta) C) x = 5cosh(theta) D) x = 5sin(theta) **Answer: D** — a^2-x^2 suggests x=a sin theta, giving a cos theta under root.
630. The area under y = 6 - x above the x-axis from x = 0 to x = 6 is: A) -18 B) 18 C) 19 D) 17 **Answer: B** — Triangle base 6 height 6: area 6^2/2=18; also by integral.
631. In partial fractions, 1/((x - 1)(x - 2)) = A/(x - 1) + B/(x - 2) with A equal to: A) 1 B) 0 C) -1 D) -2 **Answer: C** — Cover-up: A = 1/(1-2) = -1.
632. The improper integral from 1 to infinity of dx/x^7 equals: A) 1/6 B) -1/6 C) 7/6 D) -5/6 **Answer: A** — Antiderivative x^(1-7)/(1-7); limit at infinity 0, value 1/6.
633. The indefinite integral of sin(2x) dx equals: A) cos(2x)/2 + C B) -cos(2x)/2 + C C) -2cos(2x) + C D) sin(2x)/2 + C **Answer: B** — Integral of sin u is -cos u; chain factor divides by a.
634. The indefinite integral of sin(3x) dx equals: A) cos(3x)/3 + C B) -3cos(3x) + C C) sin(3x)/3 + C D) -cos(3x)/3 + C **Answer: D** — Integral of sin u is -cos u; chain factor divides by a.
635. By FTC with chain rule, d/dx of the integral from 0 to x^2 of t^6 dt equals: A) 2x*x^(26) B) x^(26) C) 2x^(26) D) x^6 **Answer: A** — Integrand at x^2 is (x^2)^6=x^(26); multiply by derivative of x^2, which is 2x.
636. The arc length of y = 6x from x = 0 to x = 1 is: A) 6 B) sqrt(35) C) sqrt(37) D) 7 **Answer: C** — L=int_0^1 sqrt(1+(6)^2) dx = sqrt(37).
637. The indefinite integral of 1/sqrt(64 - x^2) dx equals: A) arcsin(x/8) + C B) arctan(x/8) + C C) (1/8)arcsin(x/8) + C D) -arcsin(x/8) + C **Answer: A** — Standard form int dx/sqrt(a^2-x^2)=arcsin(x/a)+C.
638. The indefinite integral of 1/sqrt(36 - x^2) dx equals: A) arctan(x/6) + C B) (1/6)arcsin(x/6) + C C) arcsin(x/6) + C D) -arcsin(x/6) + C **Answer: C** — Standard form int dx/sqrt(a^2-x^2)=arcsin(x/a)+C.
639. The indefinite integral of 1/sqrt(4 - x^2) dx equals: A) arctan(x/2) + C B) arcsin(x/2) + C C) (1/2)arcsin(x/2) + C D) -arcsin(x/2) + C **Answer: B** — Standard form int dx/sqrt(a^2-x^2)=arcsin(x/a)+C.
640. The indefinite integral of sec^2(6x) dx equals: A) tan(6x) + C B) -tan(6x)/6 + C C) sec(6x)tan(6x) + C D) tan(6x)/6 + C **Answer: D** — Integral of sec^2 u is tan u; divide by a.
641. For sqrt(36 - x^2), the standard trigonometric substitution is: A) x = 6sin(theta) B) x = 6tan(theta) C) x = 6sec(theta) D) x = 6cosh(theta) **Answer: A** — a^2-x^2 suggests x=a sin theta, giving a cos theta under root.
642. If the integral from 2 to 6 of f(x) dx = 12, then the integral from 6 to 2 of f(x) dx equals: A) -11 B) -13 C) -12 D) -10 **Answer: C** — Reversing limits changes the sign.
643. The indefinite integral of sin(4x) dx equals: A) cos(4x)/4 + C B) -4cos(4x) + C C) sin(4x)/4 + C D) -cos(4x)/4 + C **Answer: D** — Integral of sin u is -cos u; chain factor divides by a.
644. The indefinite integral of cos(8x) dx equals: A) -sin(8x)/8 + C B) sin(8x)/8 + C C) 8sin(8x) + C D) cos(8x)/8 + C **Answer: B** — Integral of cos u is sin u; divide by a.
645. Using substitution, the integral of 4x(x^2 + 1)^1 dx equals: A) (x^2 + 1)^2 + C B) (x^2 + 1)^1 + C C) 2(x^2 + 1)^2 + C D) x(x^2 + 1)^2 + C **Answer: A** — Let u=x^2+1, du=2x dx; integral becomes 2 int u^1 du = u^2+C.
646. The indefinite integral of sin(8x) dx equals: A) cos(8x)/8 + C B) -8cos(8x) + C C) -cos(8x)/8 + C D) sin(8x)/8 + C **Answer: C** — Integral of sin u is -cos u; chain factor divides by a.
647. Revolving y = x (0 <= x <= 5) about the x-axis gives volume: A) 125pi B) 25/2pi C) 10pi D) 125/3pi **Answer: D** — Disk method: pi int_0^5 x^2 dx = pi 5^3/3.
648. The definite integral from 0 to 4 of 1x dx equals: A) -8 B) 8 C) 9 D) 7 **Answer: B** — Antiderivative 1x^2/2 evaluated 0 to 4 gives 8.
649. Integration by parts: the integral of x e^(4x) dx equals: A) x e^(4x)/4 + C B) e^(4x)(4x - 1)/16 + C C) e^(4x)(4x + 1)/16 + C D) e^(4x)/4 + C **Answer: B** — Parts with u=x, dv=e^(ax)dx gives the stated result; differentiate to check.
650. Using substitution, the integral of 8x(x^2 + 1)^3 dx equals: A) (x^2 + 1)^3 + C B) 4(x^2 + 1)^4 + C C) (x^2 + 1)^4 + C D) x(x^2 + 1)^4 + C **Answer: C** — Let u=x^2+1, du=2x dx; integral becomes 4 int u^3 du = u^4+C.
651. The indefinite integral of 1/sqrt(9 - x^2) dx equals: A) arcsin(x/3) + C B) arctan(x/3) + C C) (1/3)arcsin(x/3) + C D) -arcsin(x/3) + C **Answer: A** — Standard form int dx/sqrt(a^2-x^2)=arcsin(x/a)+C.
652. The definite integral from 1 to 4 of x^2 dx equals: A) -21 B) 22 C) 20 D) 21 **Answer: D** — [x^3/3] from 1 to 4 = (64-1)/3 = 21.
653. The indefinite integral of e^(8x) dx equals: A) 8e^(8x) + C B) e^x + C C) e^(8x)/8 + C D) e^(8x) + C **Answer: C** — Substitute u=ax; integral is e^(ax)/a + C.
654. For sqrt(x^2 + 49), the standard trigonometric substitution is: A) x = 7sin(theta) B) x = 7tan(theta) C) x = 7sec(theta) D) x = 7cos(theta) **Answer: B** — x^2+a^2 suggests x=a tan theta, using 1+tan^2=sec^2.
655. The average value of f(x) = 2x on [0, 2] is: A) 2 B) 3 C) 1 D) 4 **Answer: A** — Average = (1/2) int_0^2 2x dx = (1/2)(4) = 2.
656. The definite integral from 3 to 6 of x^2 dx equals: A) -63 B) 64 C) 62 D) 63 **Answer: D** — [x^3/3] from 3 to 6 = (216-27)/3 = 63.
657. The indefinite integral of cos(7x) dx equals: A) -sin(7x)/7 + C B) 7sin(7x) + C C) sin(7x)/7 + C D) cos(7x)/7 + C **Answer: C** — Integral of cos u is sin u; divide by a.
658. Revolving y = x (0 <= x <= 2) about the x-axis gives volume: A) 8pi B) 8/3pi C) 2pi D) 4pi **Answer: B** — Disk method: pi int_0^2 x^2 dx = pi 2^3/3.
659. In partial fractions, 1/((x - 3)(x - 2)) = A/(x - 3) + B/(x - 2) with A equal to: A) 1 B) -1 C) 2 D) 0 **Answer: A** — Cover-up: A = 1/(3-2) = 1.
660. By FTC with chain rule, d/dx of the integral from 0 to x^2 of t^3 dt equals: A) x^(23) B) 2x^(23) C) x^3 D) 2x*x^(23) **Answer: D** — Integrand at x^2 is (x^2)^3=x^(23); multiply by derivative of x^2, which is 2x.
661. The indefinite integral of sec^2(5x) dx equals: A) tan(5x) + C B) -tan(5x)/5 + C C) tan(5x)/5 + C D) sec(5x)tan(5x) + C **Answer: C** — Integral of sec^2 u is tan u; divide by a.
662. The arc length of y = 2x from x = 0 to x = 1 is: A) 2 B) sqrt(3) C) 3 D) sqrt(5) **Answer: D** — L=int_0^1 sqrt(1+(2)^2) dx = sqrt(5).
663. The indefinite integral of x^4 dx equals: A) 4x^3 + C B) x^5/5 + C C) x^5 + C D) x^4/4 + C **Answer: B** — Power rule for integrals: raise exponent by 1, divide by new exponent.
664. The indefinite integral of x^8 dx equals: A) x^9/9 + C B) 8x^7 + C C) x^9 + C D) x^8/8 + C **Answer: A** — Power rule for integrals: raise exponent by 1, divide by new exponent.
665. The indefinite integral of 1/(x^2 + 49) dx equals: A) arctan(x/7) + C B) (1/7)arcsin(x/7) + C C) (1/7)arctan(x/7) + C D) ln(x^2 + 49) + C **Answer: C** — Standard form int dx/(x^2+a^2) = (1/a)arctan(x/a)+C.
666. If the integral from 4 to 8 of f(x) dx = 32, then the integral from 8 to 4 of f(x) dx equals: A) -31 B) -33 C) -30 D) -32 **Answer: D** — Reversing limits changes the sign.
667. The definite integral from 1 to 6 of x^2 dx equals: A) 215/3 B) -215/3 C) 218/3 D) 212/3 **Answer: A** — [x^3/3] from 1 to 6 = (216-1)/3 = 215/3.
668. Using substitution, the integral of 6x(x^2 + 1)^2 dx equals: A) (x^2 + 1)^2 + C B) (x^2 + 1)^3 + C C) 3(x^2 + 1)^3 + C D) x(x^2 + 1)^3 + C **Answer: B** — Let u=x^2+1, du=2x dx; integral becomes 3 int u^2 du = u^3+C.
669. In partial fractions, 1/((x - 5)(x - 4)) = A/(x - 5) + B/(x - 4) with A equal to: A) 1 B) -1 C) 2 D) 0 **Answer: A** — Cover-up: A = 1/(5-4) = 1.
670. For sqrt(16 - x^2), the standard trigonometric substitution is: A) x = 4tan(theta) B) x = 4sec(theta) C) x = 4sin(theta) D) x = 4cosh(theta) **Answer: C** — a^2-x^2 suggests x=a sin theta, giving a cos theta under root.
671. The improper integral from 1 to infinity of dx/x^3 equals: A) -1/2 B) 3/2 C) 2 D) 1/2 **Answer: D** — Antiderivative x^(1-3)/(1-3); limit at infinity 0, value 1/2.
672. The indefinite integral of e^(2x) dx equals: A) 2e^(2x) + C B) e^(2x)/2 + C C) e^x + C D) e^(2x) + C **Answer: B** — Substitute u=ax; integral is e^(ax)/a + C.
673. The indefinite integral of cos(2x) dx equals: A) -sin(2x)/2 + C B) 2sin(2x) + C C) sin(2x)/2 + C D) cos(2x)/2 + C **Answer: C** — Integral of cos u is sin u; divide by a.
674. The improper integral from 1 to infinity of dx/x^6 equals: A) 1/5 B) -1/5 C) 6/5 D) -4/5 **Answer: A** — Antiderivative x^(1-6)/(1-6); limit at infinity 0, value 1/5.
675. The indefinite integral of e^(4x) dx equals: A) 4e^(4x) + C B) e^x + C C) e^(4x) + C D) e^(4x)/4 + C **Answer: D** — Substitute u=ax; integral is e^(ax)/a + C.
676. The definite integral from 0 to 5 of 7x dx equals: A) -175/2 B) 175/2 C) 177/2 D) 173/2 **Answer: B** — Antiderivative 7x^2/2 evaluated 0 to 5 gives 175/2.
677. In partial fractions, 1/((x - 2)(x - 5)) = A/(x - 2) + B/(x - 5) with A equal to: A) 1/3 B) 2/3 C) -4/3 D) -1/3 **Answer: D** — Cover-up: A = 1/(2-5) = -1/3.
678. The indefinite integral of 1/sqrt(49 - x^2) dx equals: A) arctan(x/7) + C B) (1/7)arcsin(x/7) + C C) arcsin(x/7) + C D) -arcsin(x/7) + C **Answer: C** — Standard form int dx/sqrt(a^2-x^2)=arcsin(x/a)+C.
679. The definite integral from 0 to 5 of 6x dx equals: A) -75 B) 75 C) 76 D) 74 **Answer: B** — Antiderivative 6x^2/2 evaluated 0 to 5 gives 75.
680. The indefinite integral of 1/(x + 7) dx equals: A) ln|x + 7| + C B) 1/(x + 7)^2 + C C) ln|x| + 7 + C D) (x + 7)^2/2 + C **Answer: A** — Substitute u=x+a; integral of 1/u is ln|u|+C.
681. The indefinite integral of 1/(x + 6) dx equals: A) 1/(x + 6)^2 + C B) ln|x| + 6 + C C) (x + 6)^2/2 + C D) ln|x + 6| + C **Answer: D** — Substitute u=x+a; integral of 1/u is ln|u|+C.
682. The indefinite integral of 1/(x + 4) dx equals: A) ln|x + 4| + C B) 1/(x + 4)^2 + C C) ln|x| + 4 + C D) (x + 4)^2/2 + C **Answer: A** — Substitute u=x+a; integral of 1/u is ln|u|+C.
683. If the integral from 3 to 9 of f(x) dx = 27, then the integral from 9 to 3 of f(x) dx equals: A) -26 B) -27 C) -28 D) -25 **Answer: B** — Reversing limits changes the sign.
684. The indefinite integral of 1/(x + 8) dx equals: A) 1/(x + 8)^2 + C B) ln|x| + 8 + C C) ln|x + 8| + C D) (x + 8)^2/2 + C **Answer: C** — Substitute u=x+a; integral of 1/u is ln|u|+C.
685. The indefinite integral of ln x dx (by parts) equals: A) 1/x + C B) x ln x - x + C C) x ln x + C D) ln x / x + C **Answer: B** — Parts u=ln x, dv=dx: x ln x - int dx = x ln x - x + C.
686. The indefinite integral of 1/(x^2 + 25) dx equals: A) arctan(x/5) + C B) (1/5)arcsin(x/5) + C C) (1/5)arctan(x/5) + C D) ln(x^2 + 25) + C **Answer: C** — Standard form int dx/(x^2+a^2) = (1/a)arctan(x/a)+C.
687. The indefinite integral of cos(6x) dx equals: A) -sin(6x)/6 + C B) 6sin(6x) + C C) cos(6x)/6 + C D) sin(6x)/6 + C **Answer: D** — Integral of cos u is sin u; divide by a.
688. The area under y = 4 - x above the x-axis from x = 0 to x = 4 is: A) 8 B) -8 C) 9 D) 7 **Answer: A** — Triangle base 4 height 4: area 4^2/2=8; also by integral.
689. The indefinite integral of e^(5x) dx equals: A) e^(5x)/5 + C B) 5e^(5x) + C C) e^x + C D) e^(5x) + C **Answer: A** — Substitute u=ax; integral is e^(ax)/a + C.
690. The definite integral from 0 to 1 of 2x dx equals: A) -1 B) 1 C) 2 D) 0 **Answer: B** — Antiderivative 2x^2/2 evaluated 0 to 1 gives 1.
691. The indefinite integral of 1/(x^2 + 16) dx equals: A) arctan(x/4) + C B) (1/4)arcsin(x/4) + C C) (1/4)arctan(x/4) + C D) ln(x^2 + 16) + C **Answer: C** — Standard form int dx/(x^2+a^2) = (1/a)arctan(x/a)+C.
692. The definite integral from 0 to 2 of 4x dx equals: A) -8 B) 9 C) 7 D) 8 **Answer: D** — Antiderivative 4x^2/2 evaluated 0 to 2 gives 8.
693. By FTC, d/dx of the integral from 0 to x of t^5 dt equals: A) x^6/6 B) 5x^4 C) 0 D) x^5 **Answer: D** — FTC Part 1: derivative of integral to x is integrand at x.
694. Integration by parts: the integral of x e^(1x) dx equals: A) x e^(1x)/1 + C B) e^(1x)(1x - 1)/1 + C C) e^(1x)(1x + 1)/1 + C D) e^(1x)/1 + C **Answer: B** — Parts with u=x, dv=e^(ax)dx gives the stated result; differentiate to check.
695. The definite integral from 4 to 3 of x^2 dx equals: A) -37/3 B) 37/3 C) -34/3 D) -40/3 **Answer: A** — [x^3/3] from 4 to 3 = (27-64)/3 = -37/3.
696. The improper integral from 1 to infinity of dx/x^(1/3) : A) converges to 1 B) converges to 0 C) diverges D) converges to 2 **Answer: C** — p-integral at infinity converges only for p>1; here p<1 so it diverges.
697. The indefinite integral of cos(3x) dx equals: A) sin(3x)/3 + C B) -sin(3x)/3 + C C) 3sin(3x) + C D) cos(3x)/3 + C **Answer: A** — Integral of cos u is sin u; divide by a.
698. The definite integral from 3 to 4 of x^2 dx equals: A) -37/3 B) 37/3 C) 40/3 D) 34/3 **Answer: B** — [x^3/3] from 3 to 4 = (64-27)/3 = 37/3.
699. The indefinite integral of e^(7x) dx equals: A) 7e^(7x) + C B) e^x + C C) e^(7x) + C D) e^(7x)/7 + C **Answer: D** — Substitute u=ax; integral is e^(ax)/a + C.
700. The arc length of y = 4x from x = 0 to x = 1 is: A) 4 B) sqrt(15) C) sqrt(17) D) 5 **Answer: C** — L=int_0^1 sqrt(1+(4)^2) dx = sqrt(17).
701. Revolving y = x (0 <= x <= 3) about the x-axis gives volume: A) 9pi B) 27pi C) 9/2pi D) 6pi **Answer: A** — Disk method: pi int_0^3 x^2 dx = pi 3^3/3.
702. The indefinite integral of x^5 dx equals: A) 5x^4 + C B) x^6 + C C) x^6/6 + C D) x^5/5 + C **Answer: C** — Power rule for integrals: raise exponent by 1, divide by new exponent.
703. The indefinite integral of 1/(x + 3) dx equals: A) 1/(x + 3)^2 + C B) ln|x| + 3 + C C) (x + 3)^2/2 + C D) ln|x + 3| + C **Answer: D** — Substitute u=x+a; integral of 1/u is ln|u|+C.
704. The indefinite integral of e^(3x) dx equals: A) 3e^(3x) + C B) e^(3x)/3 + C C) e^x + C D) e^(3x) + C **Answer: B** — Substitute u=ax; integral is e^(ax)/a + C.
705. By FTC with chain rule, d/dx of the integral from 0 to x^2 of t^5 dt equals: A) x^(25) B) 2x^(25) C) x^5 D) 2x*x^(25) **Answer: D** — Integrand at x^2 is (x^2)^5=x^(25); multiply by derivative of x^2, which is 2x.
706. The indefinite integral of 1/(x^2 + 9) dx equals: A) (1/3)arctan(x/3) + C B) arctan(x/3) + C C) (1/3)arcsin(x/3) + C D) ln(x^2 + 9) + C **Answer: A** — Standard form int dx/(x^2+a^2) = (1/a)arctan(x/a)+C.
707. The definite integral from 4 to 4 of x^2 dx equals: A) 1 B) -1 C) 0 D) 2 **Answer: C** — [x^3/3] from 4 to 4 = (64-64)/3 = 0.
708. If the integral from 3 to 8 of f(x) dx = 24, then the integral from 8 to 3 of f(x) dx equals: A) -23 B) -24 C) -25 D) -22 **Answer: B** — Reversing limits changes the sign.
709. In partial fractions, 1/((x - 4)(x - 5)) = A/(x - 4) + B/(x - 5) with A equal to: A) 1 B) 0 C) -2 D) -1 **Answer: D** — Cover-up: A = 1/(4-5) = -1.
710. The indefinite integral of 1/sqrt(25 - x^2) dx equals: A) arcsin(x/5) + C B) arctan(x/5) + C C) (1/5)arcsin(x/5) + C D) -arcsin(x/5) + C **Answer: A** — Standard form int dx/sqrt(a^2-x^2)=arcsin(x/a)+C.
711. The definite integral from 0 to 0 of 7x dx equals: A) 1 B) 0 C) -1 D) 2 **Answer: B** — Antiderivative 7x^2/2 evaluated 0 to 0 gives 0.
712. In partial fractions, 1/((x - 3)(x - 5)) = A/(x - 3) + B/(x - 5) with A equal to: A) 1/2 B) -3/2 C) -1/2 D) -2 **Answer: C** — Cover-up: A = 1/(3-5) = -1/2.
713. The indefinite integral of x^2 dx equals: A) 2x^1 + C B) x^3 + C C) x^3/3 + C D) x^2/2 + C **Answer: C** — Power rule for integrals: raise exponent by 1, divide by new exponent.
714. For sqrt(x^2 + 9), the standard trigonometric substitution is: A) x = 3tan(theta) B) x = 3sin(theta) C) x = 3sec(theta) D) x = 3cos(theta) **Answer: A** — x^2+a^2 suggests x=a tan theta, using 1+tan^2=sec^2.
715. The definite integral from 0 to 3 of 2x dx equals: A) -9 B) 9 C) 10 D) 8 **Answer: B** — Antiderivative 2x^2/2 evaluated 0 to 3 gives 9.
716. The area under y = 3 - x above the x-axis from x = 0 to x = 3 is: A) -9/2 B) 11/2 C) 7/2 D) 9/2 **Answer: D** — Triangle base 3 height 3: area 3^2/2=9/2; also by integral.
717. The indefinite integral of sin(6x) dx equals: A) cos(6x)/6 + C B) -cos(6x)/6 + C C) -6cos(6x) + C D) sin(6x)/6 + C **Answer: B** — Integral of sin u is -cos u; chain factor divides by a.
718. In partial fractions, 1/((x - 3)(x - 4)) = A/(x - 3) + B/(x - 4) with A equal to: A) 1 B) 0 C) -2 D) -1 **Answer: D** — Cover-up: A = 1/(3-4) = -1.
719. The indefinite integral of 1/(x^2 + 36) dx equals: A) (1/6)arctan(x/6) + C B) arctan(x/6) + C C) (1/6)arcsin(x/6) + C D) ln(x^2 + 36) + C **Answer: A** — Standard form int dx/(x^2+a^2) = (1/a)arctan(x/a)+C.
720. The definite integral from 2 to 6 of x^2 dx equals: A) -208/3 B) 211/3 C) 208/3 D) 205/3 **Answer: C** — [x^3/3] from 2 to 6 = (216-8)/3 = 208/3.
721. The indefinite integral of sin(7x) dx equals: A) cos(7x)/7 + C B) -cos(7x)/7 + C C) -7cos(7x) + C D) sin(7x)/7 + C **Answer: B** — Integral of sin u is -cos u; chain factor divides by a.
722. The indefinite integral of x^1 dx equals: A) 1 + C B) x^2 + C C) x^2/2 + C D) x^1/1 + C **Answer: C** — Power rule for integrals: raise exponent by 1, divide by new exponent.
723. For sqrt(x^2 + 16), the standard trigonometric substitution is: A) x = 4tan(theta) B) x = 4sin(theta) C) x = 4sec(theta) D) x = 4cos(theta) **Answer: A** — x^2+a^2 suggests x=a tan theta, using 1+tan^2=sec^2.
724. The indefinite integral of 1/(x^2 + 64) dx equals: A) arctan(x/8) + C B) (1/8)arcsin(x/8) + C C) ln(x^2 + 64) + C D) (1/8)arctan(x/8) + C **Answer: D** — Standard form int dx/(x^2+a^2) = (1/a)arctan(x/a)+C.
725. The definite integral from 0 to 1 of 7x dx equals: A) -7/2 B) 9/2 C) 7/2 D) 5/2 **Answer: C** — Antiderivative 7x^2/2 evaluated 0 to 1 gives 7/2.
726. If the integral from 2 to 8 of f(x) dx = 16, then the integral from 8 to 2 of f(x) dx equals: A) -15 B) -17 C) -14 D) -16 **Answer: D** — Reversing limits changes the sign.
727. The improper integral from 1 to infinity of dx/x^2 equals: A) -1 B) 1 C) 2 D) 0 **Answer: B** — Antiderivative x^(1-2)/(1-2); limit at infinity 0, value 1/1.
728. Using substitution, the integral of 14x(x^2 + 1)^6 dx equals: A) (x^2 + 1)^7 + C B) (x^2 + 1)^6 + C C) 7(x^2 + 1)^7 + C D) x(x^2 + 1)^7 + C **Answer: A** — Let u=x^2+1, du=2x dx; integral becomes 7 int u^6 du = u^7+C.
729. The indefinite integral of x^6 dx equals: A) x^7/7 + C B) 6x^5 + C C) x^7 + C D) x^6/6 + C **Answer: A** — Power rule for integrals: raise exponent by 1, divide by new exponent.
730. For sqrt(49 - x^2), the standard trigonometric substitution is: A) x = 7tan(theta) B) x = 7sin(theta) C) x = 7sec(theta) D) x = 7cosh(theta) **Answer: B** — a^2-x^2 suggests x=a sin theta, giving a cos theta under root.
731. If the integral from 3 to 7 of f(x) dx = 21, then the integral from 7 to 3 of f(x) dx equals: A) -20 B) -22 C) -19 D) -21 **Answer: D** — Reversing limits changes the sign.
732. In partial fractions, 1/((x - 2)(x - 1)) = A/(x - 2) + B/(x - 1) with A equal to: A) -1 B) 2 C) 1 D) 0 **Answer: C** — Cover-up: A = 1/(2-1) = 1.
733. The definite integral from 2 to 4 of x^2 dx equals: A) -56/3 B) 59/3 C) 56/3 D) 53/3 **Answer: C** — [x^3/3] from 2 to 4 = (64-8)/3 = 56/3.
734. If the integral from 1 to 6 of f(x) dx = 6, then the integral from 6 to 1 of f(x) dx equals: A) -5 B) -7 C) -4 D) -6 **Answer: D** — Reversing limits changes the sign.
735. The indefinite integral of cos(4x) dx equals: A) -sin(4x)/4 + C B) sin(4x)/4 + C C) 4sin(4x) + C D) cos(4x)/4 + C **Answer: B** — Integral of cos u is sin u; divide by a.
736. By FTC, d/dx of the integral from 0 to x of t^6 dt equals: A) x^6 B) x^7/7 C) 6x^5 D) 0 **Answer: A** — FTC Part 1: derivative of integral to x is integrand at x.
737. The arc length of y = 5x from x = 0 to x = 1 is: A) sqrt(26) B) 5 C) sqrt(24) D) 6 **Answer: A** — L=int_0^1 sqrt(1+(5)^2) dx = sqrt(26).
738. The average value of f(x) = 7x on [0, 2] is: A) 8 B) 7 C) 6 D) 9 **Answer: B** — Average = (1/2) int_0^2 7x dx = (1/2)(14) = 7.
739. By FTC, d/dx of the integral from 0 to x of t^7 dt equals: A) x^8/8 B) 7x^6 C) x^7 D) 0 **Answer: C** — FTC Part 1: derivative of integral to x is integrand at x.
740. The definite integral from 0 to 4 of 5x dx equals: A) -40 B) 41 C) 39 D) 40 **Answer: D** — Antiderivative 5x^2/2 evaluated 0 to 4 gives 40.
741. Revolving y = x (0 <= x <= 1) about the x-axis gives volume: A) 1pi B) 1/2pi C) 1/3pi D) 2pi **Answer: C** — Disk method: pi int_0^1 x^2 dx = pi 1^3/3.
742. The area under y = 5 - x above the x-axis from x = 0 to x = 5 is: A) 25/2 B) -25/2 C) 27/2 D) 23/2 **Answer: A** — Triangle base 5 height 5: area 5^2/2=25/2; also by integral.
743. The definite integral from 5 to 4 of x^2 dx equals: A) 61/3 B) -61/3 C) -58/3 D) -64/3 **Answer: B** — [x^3/3] from 5 to 4 = (64-125)/3 = -61/3.
744. In partial fractions, 1/((x - 1)(x - 5)) = A/(x - 1) + B/(x - 5) with A equal to: A) 1/4 B) 3/4 C) -5/4 D) -1/4 **Answer: D** — Cover-up: A = 1/(1-5) = -1/4.
745. In partial fractions, 1/((x - 5)(x - 2)) = A/(x - 5) + B/(x - 2) with A equal to: A) -1/3 B) 4/3 C) 1/3 D) -2/3 **Answer: C** — Cover-up: A = 1/(5-2) = 1/3.
746. The definite integral from 0 to 4 of 3x dx equals: A) -24 B) 24 C) 25 D) 23 **Answer: B** — Antiderivative 3x^2/2 evaluated 0 to 4 gives 24.
747. The arc length of y = 3x from x = 0 to x = 1 is: A) sqrt(10) B) 3 C) sqrt(8) D) 4 **Answer: A** — L=int_0^1 sqrt(1+(3)^2) dx = sqrt(10).
748. The improper integral from 1 to infinity of dx/x^5 equals: A) -1/4 B) 5/4 C) -3/4 D) 1/4 **Answer: D** — Antiderivative x^(1-5)/(1-5); limit at infinity 0, value 1/4.
749. Integration by parts: the integral of x e^(2x) dx equals: A) e^(2x)(2x - 1)/4 + C B) x e^(2x)/2 + C C) e^(2x)(2x + 1)/4 + C D) e^(2x)/2 + C **Answer: A** — Parts with u=x, dv=e^(ax)dx gives the stated result; differentiate to check.
750. The indefinite integral of 1/(x^2 + 4) dx equals: A) arctan(x/2) + C B) (1/2)arctan(x/2) + C C) (1/2)arcsin(x/2) + C D) ln(x^2 + 4) + C **Answer: B** — Standard form int dx/(x^2+a^2) = (1/a)arctan(x/a)+C.

## Sources

- App freshman notes supplied in the Temhro repository: `freshman_nat_applied_maths.md`, `Applied Mathematics I Notes (Chapters 1–5).md`, and `Applied Note(C1-5).md` (local files, read as text; summarized in own words).
- Addis Ababa University, College of Natural and Computational Sciences, Department of Mathematics — Applied Mathematics I Module (Math 1041): http://www.ethiopiafederalmejlis.org/downloads/Applied%20Mathematics%20I%20Module(Math%201041).pdf
- Debre Tabor University, Faculty of Natural and Computational Sciences — Applied Mathematics I Course Module (Scribd): https://www.scribd.com/document/570765331/Applied-Math-1
- Bahir Dar Institute of Technology — Nationally Harmonized Curriculum / Course Syllabus for Civil Engineering (Math 1041 Applied Mathematics I outline): http://www.bdu.edu.et/fcwre/sites/default/files/2025-01/Course%20Syllabus%20for%20Civil%20Engineering.pdf
- Jimma Institute of Technology — Freshman and Non-Institute Courses (MATH 1041 description): https://ju.edu.et/jit/faculties-and-schools/freshman-and-non-institute-courses/

All notes are summarized in own words and all flashcard/MCQ questions are original; no large verbatim copying.
- Official/harmonised syllabus (audit): *Applied Mathematics I Course Syllabus for pre-engineering students (Math1041)* — https://study-notes-pdfs.s3.us-west-2.amazonaws.com/22900509.pdf ; *Nationally Harmonized Curriculum, BSc Civil Engineering (Math 1041 Applied Mathematics I outline)*, Bahir Dar Institute of Technology — http://www.bdu.edu.et/fcwre/sites/default/files/2025-01/Course%20Syllabus%20for%20Civil%20Engineering.pdf
