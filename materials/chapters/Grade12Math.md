<!-- chapter 1: Sequences and Series -->
<!-- page lesson_Grade12Math_1: Sequence -->
A sequence is a list of numbers in a fixed order: a₁, a₂, a₃, … Each number is a term. aₙ is the nth term.
- Explicit formula gives aₙ directly from n. Example: aₙ=2n+1 gives 3,5,7,9,…
- Recursive formula gives next term from previous. Example: a₁=3, aₙ=aₙ₋₁+2 gives same list.
- Finite sequence ends. Infinite sequence goes on forever.

**Worked example:** aₙ=n²-1. Find a₅. Solution: a₅=25-1=24.

<!-- page lesson_Grade12Math_1_2: Arithmetic and Geometric Sequences -->
**Arithmetic:** add same difference d each time. aₙ=a₁+(n-1)d, d=a₂-a₁.
Example: 4,7,10,13,… d=3, a₁₀=4+9(3)=31.

**Geometric:** multiply by same ratio r each time. aₙ=a₁ rⁿ⁻¹, r=a₂/a₁.
Example: 3,6,12,24,… r=2, a₆=3·2⁵=3·32=96.

**Arithmetic mean** between a and b is (a+b)/2. **Geometric mean** (positive) is √ab.

<!-- page lesson_Grade12Math_1_3: Sigma Notation and Partial Sums -->
Σ(k=1 to n) aₖ = a₁+a₂+…+aₙ. Read: sum from k=1 to n.
- Σ(k=1 to n) c = cn
- Σ(k=1 to n) k = n(n+1)/2
- Σ(k=1 to n) k² = n(n+1)(2n+1)/6
- Arithmetic sum: Sₙ=(n/2)(a₁+aₙ)=n/2[2a₁+(n-1)d]
- Geometric sum (r≠1): Sₙ=a₁(rⁿ-1)/(r-1)=a₁(1-rⁿ)/(1-r)

**Worked example:** Σ(k=1 to 10) k =10·11/2=55.
**Worked example:** Sum 2+5+8+… to 20 terms. a₁=2,d=3, S₂₀=10[4+19·3]=10·61=610.

<!-- page lesson_Grade12Math_1_4: Infinite Series -->
Infinite geometric series a₁+a₁r+a₁r²+…
- If |r|<1, it converges to S_∞=a₁/(1-r).
- If |r|≥1 (and a₁≠0), it diverges, no finite sum.

**Worked example:** 8+4+2+1+…, r=1/2, S_∞=8/(1-1/2)=16.
**Worked example:** 0.3̅=3/10+3/100+…=(3/10)/(1-1/10)=(3/10)/(9/10)=1/3.

<!-- page lesson_Grade12Math_1_5: Applications -->
- Saving same amount monthly: arithmetic.
- Population, bacteria, interest growing by percent: geometric.
- Stacking rows, seating, salary increase by fixed Birr: arithmetic sum.
- Loan balance shrinking by ratio, bouncing ball heights: geometric / infinite sum.

**Worked example:** Salary starts 10,000 Birr, rises 500 Birr yearly. Year 6 salary =10000+5(500)=12,500 Birr.
**Worked example:** Bacteria double hourly from 100. After 5 hours: 100·2⁵=3,200.

<!-- page lesson_Grade12Math_1_6: Recursive Sequences: Fibonacci and Mulatu -->
- A recursive sequence defines each term from earlier terms. Fibonacci: 1,1,2,3,5,8,… where each term is the sum of the two before it. The Mulatu sequence is an Ethiopian recursive sequence studied in the textbook in the same way: write the rule, then generate terms one by one.

<!-- page g12_math_note_1: More on this chapter -->
- A sequence is an arrangement of numbers in a definite order according to some rule. A sequence is a function whose domain is the collection of all integers greater than or equal to a given integer m (usually 0 or 1).
- Arithmetic Sequence: Each term except the first is obtained by adding a fixed number d (common difference) to the preceding term. Formula: A_n = A_1 + (n - 1)d.
- Geometric Sequence: The ratio between consecutive terms is a non-zero constant r (common ratio). Formula: G_n = G_1 * r^(n-1).

<!-- chapter 2: Introductions to Calculus -->
<!-- page lesson_Grade12Math_2: Introduction to Derivatives -->
Derivative = rate of change = slope of tangent. f′(x)=lim(h→0) (f(x+h)-f(x))/h.
Rules:
- Constant: (c)′=0
- Power: (xⁿ)′=nxⁿ⁻¹
- (cf)′=cf′, (f±g)′=f′±g′
- Product: (uv)′=u′v+uv′
- Quotient: (u/v)′=(u′v-uv′)/v²
- Chain: [f(g(x))]′=f′(g(x))g′(x)
- (sin x)′=cos x, (cos x)′=-sin x, (eˣ)′=eˣ, (ln x)′=1/x

**Worked example:** f(x)=3x²+5x-2, f′(x)=6x+5, f′(2)=17.
**Worked example:** f(x)=(x²+1)³, f′(x)=3(x²+1)²(2x)=6x(x²+1)².

<!-- page lesson_Grade12Math_2_2: Application of Derivative -->
- Increasing where f′>0, decreasing where f′<0.
- Critical point: f′=0 or undefined. Local max if f′ changes +→-, min if -→+.
- Second derivative: f′′>0 concave up / local min at critical point; f′′<0 concave down / local max.
- Tangent at (a,f(a)): y-f(a)=f′(a)(x-a).
- Velocity v=s′, acceleration a=v′=s′′.
- Optimization: write quantity, differentiate, set to zero, check.

**Worked example:** f(x)=x²-6x+5, f′=2x-6=0⇒x=3, f(3)=-4 minimum.
**Worked example:** Rectangle perimeter 40, max area? Sides x,20-x, A=x(20-x)=20x-x², A′=20-2x=0⇒x=10, area 100.

<!-- page lesson_Grade12Math_2_3: Introduction to Integration -->
Integral is reverse of derivative and area under curve.
- ∫xⁿ dx=(xⁿ⁺¹)/(n+1)+C (n≠-1), ∫1/x dx=ln|x|+C
- ∫eˣ dx=eˣ+C, ∫sin x dx=-cos x+C, ∫cos x dx=sin x+C
- Definite: ∫ₐ^b f(x)dx=F(b)-F(a) where F′=f.
- Area between curve and x-axis (above axis): ∫ₐ^b f(x)dx.

**Worked example:** ∫(4x³-2x)dx=x⁴-x²+C.
**Worked example:** ∫₀² 3x²dx=[x³]₀²=8.

<!-- page lesson_Grade12Math_2_4: Limits: The Idea Behind Derivatives -->
- The limit of f(x) as x approaches a is the value f(x) gets close to. The derivative is the limit of the average rate of change: f′(x)=lim(h→0) (f(x+h)-f(x))/h, the slope of the tangent.

<!-- page g12_math_note_2: More on this chapter -->
- Rate of Change: A measure of how a function's value changes as its input changes. Average Rate of Change on [a, b]: Δy/Δx = (f(b) - f(a)) / (b - a).
- Applications: Finding instantaneous rates of change, approximate values, equations of tangent/normal lines. Optimization: Finding maximum and minimum values in fields like business (profit/loss), physics (velocity/acceleration), and biology (population growth).
- Integration: The process of finding a function from its derivative, also known as anti-differentiation.
- Riemann Sum: For a partition P = {x_0, x_1, ..., x_n} on [a, b], the sum Σ (k=1 to n) f(t_k)Δx_k is a Riemann sum.
- Definite Integral: If f is a function over [a, b] and F is any anti-derivative of f, then ∫ (a to b) f(x)dx = F(b) - F(a).

<!-- chapter 3: Statistics -->
<!-- page lesson_Grade12Math_3: Measures of Absolute Dispersions -->
Dispersion = how spread out data are. Absolute measures keep original units.
- Range = max - min.
- Quartile deviation =(Q₃-Q₁)/2. Interquartile range =Q₃-Q₁.
- Mean deviation =(Σ |x-x̄|)/n.
- Variance (population) σ²=(Σ (x-x̄)²)/n=(Σ x²)/n-x̄².
- Standard deviation σ=√variance. Sample variance uses n-1 denominator: s²=(Σ (x-x̄)²)/(n-1).

**Worked example:** Data 2, 4, 6, 8, 10. Mean =30/5=6. Range =8. Squared deviations: 16+4+0+4+16=40. Variance =40/5=8, SD =√8≈2.83.
**Worked example:** Mean deviation above: (4+2+0+2+4)/5=12/5=2.4.

<!-- page lesson_Grade12Math_3_2: Interpretation of Relative Dispersions -->
Relative measures have no unit, good to compare different units or means.
- Coefficient of variation: CV=σ/(x̄)×100%. Smaller CV = more consistent.
- Coefficient of range =(max-min)/(max+min).
- Coefficient of quartile deviation =(Q₃-Q₁)/(Q₃+Q₁).
- Coefficient of mean deviation =(mean deviation)/(x̄).

**Worked example:** Mean 50, SD 5 ⇒CV=10%. Mean 20, SD 4 ⇒CV=20%. First data is more consistent, even though SD is bigger.

<!-- page lesson_Grade12Math_3_3: Use of Frequency Curves -->
- Histogram: bars over class intervals, height = frequency.
- Frequency polygon: join midpoints of histogram tops.
- Frequency curve: smooth curve through polygon points. Shows shape.
- Ogive: cumulative frequency curve, used to read median and quartiles.
- Symmetric: mean ≈ median ≈ mode. Right-skewed (positive): mean > median > mode, long right tail. Left-skewed: mean < median < mode.
- Normal curve: bell shaped, symmetric about mean.

**Worked example:** Scores mostly 40-60 with few 90s: right-skewed, mean pulled up by high scores.

<!-- page lesson_Grade12Math_3_4: Sampling Techniques -->
Population = whole group. Sample = part studied. Parameter describes population, statistic describes sample.
- Simple random: every member equal chance (lottery, random numbers).
- Systematic: every kth, k=N/n.
- Stratified: divide into strata (e.g. grade, sex), random sample from each, proportional.
- Cluster: divide into clusters (e.g. classes), pick whole clusters randomly.
- Convenience / quota / judgement: non-probability, faster but biased.
Good sample: representative, enough size, no bias.

**Worked example:** School 1000 students, sample 100 systematically: k=1000/100=10, pick random start 1-10, then every 10th.

<!-- page lesson_Grade12Math_3_5: Skewness and Frequency Curves -->
- A frequency curve smooths a histogram. If the tail stretches right, the distribution is positively skewed and mean > median; if the tail stretches left, it is negatively skewed and mean < median. A symmetric curve has mean, median and mode together.

<!-- page g12_math_note_3: More on this chapter -->
- Measure of Dispersion: The degree to which numerical data tends to spread about an average value.
- Range: The difference between the highest and lowest values in a data set.
- Coefficient of Range: CR = (L - S) / (L + S), where L is the largest and S is the smallest value.
- Sampling: The collection of data from a subset (sample) of a population. Random Sampling: Every individual has an equal chance of selection (e.g., lottery method).
- Importance: Statistics is used in schools, business forecasting, weather forecasting, and health insurance.

<!-- chapter 4: Introduction to Linear Programming -->
<!-- page lesson_Grade12Math_4: Graphical Solutions of System of Linear Inequalities -->
Linear inequality: ax+by≤c etc. Steps:
1. Draw boundary line ax+by=c (solid for ≤,≥; dashed for <,>).
2. Test a point, usually (0,0) if not on line, shade side that works.
3. For a system, feasible region = overlap of all shadings. Also x≥0,y≥0 in most real problems.
Corner points (vertices) are intersections of boundary lines.

**Worked example:** x+y≤4, x≥0, y≥0. Triangle with corners (0,0),(4,0),(0,4).
**Worked example:** Test (0,0) in 2x+y≤6: 0≤6 true, shade side containing origin.

<!-- page lesson_Grade12Math_4_2: Maximum and Minimum Values -->
Objective function: Z=ax+by to maximize (profit) or minimize (cost).
Key idea: optimum occurs at a corner point of feasible region (if bounded).
Steps: graph constraints, list corners, evaluate Z at each, pick max/min.

**Worked example:** Maximize Z=3x+2y with x+y≤4,x≥0,y≥0. Corners: (0,0):0, (4,0):12, (0,4):8. Maximum 12 at (4,0).
**Worked example:** Minimize Z=x+2y with x+y≥3,x≥0,y≥0. Corners (3,0):3, (0,3):6. Minimum 3 at (3,0).

<!-- page g12_math_note_4: More on this chapter -->
- Linear Inequality: A statement involving signs like <, >, ≤, or ≥.
- Graphical Solution: Finding the region of points that satisfy a set of inequalities by plotting them on a coordinate plane.
- Linear Programming (LP): A field of mathematics dealing with finding max/min values of an objective function.

<!-- chapter 5: Mathematical Applications in Business -->
<!-- page lesson_Grade12Math_5: Basic Mathematical Concepts in Business -->
- Cost price CP, selling price SP. Profit =SP-CP if SP>CP. Loss =CP-SP.
- Profit % =profit/CP×100, Loss % =loss/CP×100.
- Discount = marked price - selling price. Discount % on marked price.
- Revenue = price × quantity. Total cost = fixed cost + variable cost per unit × quantity. Break-even: revenue = total cost.

**Worked example:** Buy 800 Birr, sell 1000 Birr. Profit 200, profit % =200/800×100=25%.
**Worked example:** Fixed cost 5000, variable 30/unit, price 80/unit. Break-even 80q=5000+30q⇒50q=5000⇒q=100 units.

<!-- page lesson_Grade12Math_5_2: Time Value of Money -->
Money today is worth more than same money later, because it can earn interest.
- Simple interest: I=Prt, Amount A=P(1+rt). P principal, r yearly rate as decimal, t years.
- Compound interest: A=P(1+r)^t yearly; m times/year: A=P(1+r/m)^(mt).
- Present value: PV=FV/((1+r)^t). Future value: FV=PV(1+r)^t.

**Worked example:** P=10,000 Birr, r=10%, t=2 simple: I=10000(0.10)(2)=2,000, A=12,000 Birr.
**Worked example:** Compound same: A=10000(1.10)²=12,100 Birr. Extra 100 is interest on interest.

<!-- page lesson_Grade12Math_5_3: Saving, Investing and Borrowing Money -->
- Saving: deposit regularly, earn interest. Annuity future value (end of period): FV=PMT((1+r)ⁿ-1)/r.
- Investing: return % =gain/investment×100. Higher return usually higher risk.
- Borrowing: loan repaid with interest. Simple loan amount A=P(1+rt). Monthly payment ≈ total repaid / number of months (simple case). Real bank loans use amortization: payment =P(r(1+r)ⁿ)/((1+r)ⁿ-1) with monthly r,n.

**Worked example:** Save 1000 Birr yearly, r=10%, n=2: FV=1000(1.1²-1)/0.1=10000.21/0.1=2,100 Birr.
**Worked example:** Borrow 20,000 Birr at 12% simple for 1 year: repay 20000(1.12)=22,400 Birr.

<!-- page lesson_Grade12Math_5_4: Taxation -->
Tax pays for public services. Know the base and rate.
- Income tax: often progressive, higher income taxed at higher rates in brackets.
- VAT: tax on value added / selling price. Price with VAT = price ×(1+VAT rate). Ethiopia standard VAT is commonly 15% — always check current law for exams.
- Tax amount = taxable amount × rate. After-tax income = income - tax.

**Worked example:** Item 2000 Birr + 15% VAT: VAT =300, total 2,300 Birr.
**Worked example:** Income 20,000 Birr, flat tax 10%: tax 2,000, take-home 18,000 Birr.

<!-- page g12_math_note_5: More on this chapter -->
- Ratio: A comparison of two numbers by division. Rate: A comparison of two quantities with different units. Proportion: A statement that two ratios are equal. Percentage: A ratio whose second term is 100.
- Compound Interest: A = P(1 + r/100)^n, where interest is calculated on both principal and accumulated interest.
- Saving and Investing: Using money to gain future benefits through interest or asset growth. Borrowing: Taking money from a creditor with the obligation to pay it back with interest.
- Taxation: A compulsory financial charge imposed by the government to fund public spending. Government Functions: Divided into Allocation (services), Distribution (welfare), and Stabilization (economic growth).
- Federal Tax System: In Ethiopia, tax powers are divided between the federal government and regional states.
