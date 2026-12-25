# Grade 12 Mathematics — Temhro Materials

Cool, simple notes for Ethiopian students. Learn the idea, see a worked example, test yourself with flashcards and MCQs.

---

## Unit 1: Sequences and Series

### Sequence
A sequence is a list of numbers in a fixed order: $a_1, a_2, a_3, \dots$ Each number is a term. $a_n$ is the $n$th term.
- Explicit formula gives $a_n$ directly from $n$. Example: $a_n=2n+1$ gives $3,5,7,9,\dots$
- Recursive formula gives next term from previous. Example: $a_1=3,\ a_{n}=a_{n-1}+2$ gives same list.
- Finite sequence ends. Infinite sequence goes on forever.

**Worked example:** $a_n=n^2-1$. Find $a_5$. Solution: $a_5=25-1=24$.

### Arithmetic and Geometric Sequences
**Arithmetic:** add same difference $d$ each time. $a_n=a_1+(n-1)d$, $d=a_2-a_1$.
Example: $4,7,10,13,\dots$ $d=3$, $a_{10}=4+9(3)=31$.

**Geometric:** multiply by same ratio $r$ each time. $a_n=a_1 r^{\,n-1}$, $r=a_2/a_1$.
Example: $3,6,12,24,\dots$ $r=2$, $a_6=3\cdot2^5=3\cdot32=96$.

**Arithmetic mean** between $a$ and $b$ is $(a+b)/2$. **Geometric mean** (positive) is $\sqrt{ab}$.

### Sigma Notation and Partial Sums
$\sum_{k=1}^{n} a_k = a_1+a_2+\dots+a_n$. Read: sum from $k=1$ to $n$.
- $\sum_{k=1}^{n} c = cn$
- $\sum_{k=1}^{n} k = n(n+1)/2$
- $\sum_{k=1}^{n} k^2 = n(n+1)(2n+1)/6$
- Arithmetic sum: $S_n=\frac n2(a_1+a_n)=\frac n2[2a_1+(n-1)d]$
- Geometric sum ($r\ne1$): $S_n=a_1\frac{r^n-1}{r-1}=a_1\frac{1-r^n}{1-r}$

**Worked example:** $\sum_{k=1}^{10} k =10\cdot11/2=55$.
**Worked example:** Sum $2+5+8+\dots$ to 20 terms. $a_1=2,d=3$, $S_{20}=10[4+19\cdot3]=10\cdot61=610$.

### Infinite Series
Infinite geometric series $a_1+a_1r+a_1r^2+\dots$
- If $|r|<1$, it converges to $S_\infty=\frac{a_1}{1-r}$.
- If $|r|\ge1$ (and $a_1\ne0$), it diverges, no finite sum.

**Worked example:** $8+4+2+1+\dots$, $r=1/2$, $S_\infty=8/(1-1/2)=16$.
**Worked example:** $0.\overline{3}=3/10+3/100+\dots=(3/10)/(1-1/10)=(3/10)/(9/10)=1/3$.

### Applications
- Saving same amount monthly: arithmetic.
- Population, bacteria, interest growing by percent: geometric.
- Stacking rows, seating, salary increase by fixed Birr: arithmetic sum.
- Loan balance shrinking by ratio, bouncing ball heights: geometric / infinite sum.

**Worked example:** Salary starts 10,000 Birr, rises 500 Birr yearly. Year 6 salary $=10000+5(500)=12{,}500$ Birr.
**Worked example:** Bacteria double hourly from 100. After 5 hours: $100\cdot2^5=3{,}200$.

### Recursive Sequences: Fibonacci and Mulatu

- A recursive sequence defines each term from earlier terms. Fibonacci: $1,1,2,3,5,8,\dots$ where each term is the sum of the two before it. The Mulatu sequence is an Ethiopian recursive sequence studied in the textbook in the same way: write the rule, then generate terms one by one.

### Flashcards — Unit 1
1. Q: What is a sequence? A: Numbers listed in a fixed order.
2. Q: Arithmetic $a_n$ formula? A: $a_n=a_1+(n-1)d$.
3. Q: Geometric $a_n$ formula? A: $a_n=a_1r^{n-1}$.
4. Q: Common difference $d$? A: $a_2-a_1$, same for all steps.
5. Q: Common ratio $r$? A: $a_2/a_1$, same for all steps.
6. Q: Arithmetic sum $S_n$? A: $\frac n2(a_1+a_n)$.
7. Q: Geometric sum $S_n$? A: $a_1(1-r^n)/(1-r)$, $r\ne1$.
8. Q: $\sum_{k=1}^{n}k$? A: $n(n+1)/2$.
9. Q: Infinite geometric sum condition? A: $|r|<1$.
10. Q: $S_\infty$ formula? A: $a_1/(1-r)$.
11. Q: Next term of 5, 9, 13, ...? A: 17.
12. Q: Next term of 81, 27, 9, ...? A: 3.
13. Q: Arithmetic mean of 6 and 14? A: 10.
14. Q: Geometric mean of 4 and 25? A: 10.
15. Q: Does $1+2+4+8+\dots$ converge? A: No, $r=2$, diverges.

### MCQs — Unit 1
1. $a_n=3n-2$, $a_7=$? A) 23 B) 21 C) 17 D) 19. **Answer: D** — $21-2=19$.
2. Arithmetic 2, 6, 10, ... $a_{12}=$? A) 48 B) 46 C) 44 D) 42. **Answer: B** — $2+11(4)=46$.
3. Geometric 5, 15, 45, ... $a_5=$? A) 405 B) 135 C) 1215 D) 270. **Answer: A** — $5\cdot3^4=405$.
4. $d$ for 20, 17, 14, ...? A) 17 B) -17 C) 3 D) -3. **Answer: D** — $17-20=-3$.
5. $r$ for 64, 32, 16, ...? A) -32 B) 32 C) 2 D) 1/2. **Answer: D** — $32/64=1/2$.
6. Sum 1 to 20? A) 210 B) 200 C) 220 D) 190. **Answer: A** — $20\cdot21/2=210$.
7. $S_{10}$ for arithmetic $a_1=3,d=2$? A) 140 B) 130 C) 110 D) 120. **Answer: D** — $5[6+9\cdot2]=5\cdot24=120$.
8. $S_4$ for 1+3+9+27? A) 81 B) 39 C) 36 D) 40. **Answer: D** — $1+3+9+27=40$.
9. $S_\infty$ for 12+6+3+...? A) 36 B) 18 C) 24 D) 20. **Answer: C** — $12/(1-1/2)=24$.
10. Which converges? A) $r=-1/3$ B) $r=1$ C) $r=-2$ D) $r=2$. **Answer: A** — $|r|<1$.
11. Arithmetic mean of 8 and 20? A) 14 B) 28 C) 12 D) 16. **Answer: A** — $28/2=14$.
12. Geometric mean of 9 and 16? A) 12.5 B) 144 C) 12 D) 25. **Answer: C** — $\sqrt{144}=12$.
13. $\sum_{k=1}^{5}2k=$? A) 20 B) 35 C) 25 D) 30. **Answer: D** — $2(15)=30$.
14. Salary 8000 Birr, +400 yearly, year 5? A) 9200 B) 8800 C) 9600 D) 10000. **Answer: C** — $8000+4(400)=9600$.
15. Population 1000 grows 10% yearly, after 2 years? A) 1100 B) 1210 C) 2100 D) 1200. **Answer: B** — $1000(1.1)^2=1210$.

---

## Unit 2: Introductions to Calculus

### Introduction to Derivatives
Derivative = rate of change = slope of tangent. $f'(x)=\lim_{h\to0}\frac{f(x+h)-f(x)}{h}$.
Rules:
- Constant: $(c)'=0$
- Power: $(x^n)'=nx^{n-1}$
- $(cf)'=cf'$, $(f\pm g)'=f'\pm g'$
- Product: $(uv)'=u'v+uv'$
- Quotient: $(u/v)'=(u'v-uv')/v^2$
- Chain: $[f(g(x))]'=f'(g(x))g'(x)$
- $(\sin x)'=\cos x$, $(\cos x)'=-\sin x$, $(e^x)'=e^x$, $(\ln x)'=1/x$

**Worked example:** $f(x)=3x^2+5x-2$, $f'(x)=6x+5$, $f'(2)=17$.
**Worked example:** $f(x)=(x^2+1)^3$, $f'(x)=3(x^2+1)^2(2x)=6x(x^2+1)^2$.

### Application of Derivative
- Increasing where $f'>0$, decreasing where $f'<0$.
- Critical point: $f'=0$ or undefined. Local max if $f'$ changes $+\to-$, min if $-\to+$.
- Second derivative: $f''>0$ concave up / local min at critical point; $f''<0$ concave down / local max.
- Tangent at $(a,f(a))$: $y-f(a)=f'(a)(x-a)$.
- Velocity $v=s'$, acceleration $a=v'=s''$.
- Optimization: write quantity, differentiate, set to zero, check.

**Worked example:** $f(x)=x^2-6x+5$, $f'=2x-6=0\Rightarrow x=3$, $f(3)=-4$ minimum.
**Worked example:** Rectangle perimeter 40, max area? Sides $x,20-x$, $A=x(20-x)=20x-x^2$, $A'=20-2x=0\Rightarrow x=10$, area $100$.

### Introduction to Integration
Integral is reverse of derivative and area under curve.
- $\int x^n dx=\frac{x^{n+1}}{n+1}+C$ ($n\ne-1$), $\int \frac1x dx=\ln|x|+C$
- $\int e^x dx=e^x+C$, $\int\sin x dx=-\cos x+C$, $\int\cos x dx=\sin x+C$
- Definite: $\int_a^b f(x)dx=F(b)-F(a)$ where $F'=f$.
- Area between curve and x-axis (above axis): $\int_a^b f(x)dx$.

**Worked example:** $\int(4x^3-2x)dx=x^4-x^2+C$.
**Worked example:** $\int_0^2 3x^2dx=[x^3]_0^2=8$.

### Limits: The Idea Behind Derivatives

- The limit of $f(x)$ as $x$ approaches $a$ is the value $f(x)$ gets close to. The derivative is the limit of the average rate of change: $f'(x)=\lim_{h\to0}\frac{f(x+h)-f(x)}{h}$, the slope of the tangent.

### Flashcards — Unit 2
1. Q: Derivative meaning? A: Instant rate of change / tangent slope.
2. Q: $(x^5)'$? A: $5x^4$.
3. Q: $(7)'$? A: 0.
4. Q: $(\sin x)'$? A: $\cos x$.
5. Q: $(\cos x)'$? A: $-\sin x$.
6. Q: $(e^x)'$? A: $e^x$.
7. Q: Product rule? A: $(uv)'=u'v+uv'$.
8. Q: $f'>0$ means? A: Function increasing.
9. Q: Critical point? A: $f'=0$ or undefined.
10. Q: $f''(a)>0$ at critical point? A: Local minimum.
11. Q: Tangent equation? A: $y-f(a)=f'(a)(x-a)$.
12. Q: $\int x^3dx$? A: $x^4/4+C$.
13. Q: $\int \cos x\,dx$? A: $\sin x+C$.
14. Q: Definite integral formula? A: $F(b)-F(a)$.
15. Q: Velocity from position $s(t)$? A: $v=s'(t)$.

### MCQs — Unit 2
1. $(x^4)'=$? A) $x^5/5$ B) $4x^3$ C) $x^3$ D) $4x^4$. **Answer: B** — power rule.
2. $f=2x^3-x$, $f'=$? A) $6x-1$ B) $6x^2$ C) $2x^2-1$ D) $6x^2-1$. **Answer: D** — differentiate termwise.
3. $f=x^2+3x$, $f'(1)=$? A) 2 B) 3 C) 7 D) 5. **Answer: D** — $2+3=5$.
4. $(\ln x)'=$? A) $1/x$ B) $\ln x$ C) $e^x$ D) $x$. **Answer: A** — standard rule.
5. $f=x^2-4x$, critical $x=$? A) -2 B) 2 C) 4 D) 0. **Answer: B** — $2x-4=0$.
6. Minimum value of $x^2-4x+7$? A) 4 B) 7 C) 2 D) 3. **Answer: D** — at $x=2$, $4-8+7=3$.
7. $f'=3x^2$, $f$ is? A) increasing for $x\ne0$ B) constant C) decreasing D) none. **Answer: A** — $f'\ge0$.
8. Tangent slope to $y=x^3$ at $x=2$? A) 6 B) 4 C) 12 D) 8. **Answer: C** — $3(4)=12$.
9. $s=t^3$, $v$ at $t=2$? A) 12 B) 8 C) 6 D) 24. **Answer: A** — $3t^2=12$.
10. $\int 6x^2dx=$? A) $3x^3+C$ B) $6x^3+C$ C) $2x^3+C$ D) $12x+C$. **Answer: C** — $6x^3/3=2x^3$.
11. $\int_1^3 2x\,dx=$? A) 6 B) 4 C) 8 D) 9. **Answer: C** — $[x^2]_1^3=9-1=8$.
12. $\int \sin x\,dx=$? A) $\sin x+C$ B) $-\sin x+C$ C) $\cos x+C$ D) $-\cos x+C$. **Answer: D** — reverse of cosine derivative.
13. Chain: $[(2x+1)^2]'=$? A) $(2x+1)^2$ B) $4(2x+1)$ C) 4 D) $2(2x+1)$. **Answer: B** — $2(2x+1)(2)$.
14. Area under $y=x$ from 0 to 4? A) 4 B) 12 C) 16 D) 8. **Answer: D** — $[x^2/2]_0^4=8$.
15. $f''<0$ means graph is? A) concave down B) increasing C) straight D) concave up. **Answer: A** — second derivative sign.

---

## Unit 3: Statistics

### Measures of Absolute Dispersions
Dispersion = how spread out data are. Absolute measures keep original units.
- Range $=$ max $-$ min.
- Quartile deviation $=(Q_3-Q_1)/2$. Interquartile range $=Q_3-Q_1$.
- Mean deviation $=\frac{\sum|x-\bar x|}{n}$.
- Variance (population) $\sigma^2=\frac{\sum(x-\bar x)^2}{n}=\frac{\sum x^2}{n}-\bar x^2$.
- Standard deviation $\sigma=\sqrt{\text{variance}}$. Sample variance uses $n-1$ denominator: $s^2=\frac{\sum(x-\bar x)^2}{n-1}$.

**Worked example:** Data 2, 4, 6, 8, 10. Mean $=30/5=6$. Range $=8$. Squared deviations: $16+4+0+4+16=40$. Variance $=40/5=8$, SD $=\sqrt8\approx2.83$.
**Worked example:** Mean deviation above: $(4+2+0+2+4)/5=12/5=2.4$.

### Interpretation of Relative Dispersions
Relative measures have no unit, good to compare different units or means.
- Coefficient of variation: $CV=\frac{\sigma}{\bar x}\times100\%$. Smaller CV = more consistent.
- Coefficient of range $=\frac{\text{max}-\text{min}}{\text{max}+\text{min}}$.
- Coefficient of quartile deviation $=\frac{Q_3-Q_1}{Q_3+Q_1}$.
- Coefficient of mean deviation $=\frac{\text{mean deviation}}{\bar x}$.

**Worked example:** Mean 50, SD 5 $\Rightarrow CV=10\%$. Mean 20, SD 4 $\Rightarrow CV=20\%$. First data is more consistent, even though SD is bigger.

### Use of Frequency Curves
- Histogram: bars over class intervals, height = frequency.
- Frequency polygon: join midpoints of histogram tops.
- Frequency curve: smooth curve through polygon points. Shows shape.
- Ogive: cumulative frequency curve, used to read median and quartiles.
- Symmetric: mean $\approx$ median $\approx$ mode. Right-skewed (positive): mean $>$ median $>$ mode, long right tail. Left-skewed: mean $<$ median $<$ mode.
- Normal curve: bell shaped, symmetric about mean.

**Worked example:** Scores mostly 40-60 with few 90s: right-skewed, mean pulled up by high scores.

### Sampling Techniques
Population = whole group. Sample = part studied. Parameter describes population, statistic describes sample.
- Simple random: every member equal chance (lottery, random numbers).
- Systematic: every $k$th, $k=N/n$.
- Stratified: divide into strata (e.g. grade, sex), random sample from each, proportional.
- Cluster: divide into clusters (e.g. classes), pick whole clusters randomly.
- Convenience / quota / judgement: non-probability, faster but biased.
Good sample: representative, enough size, no bias.

**Worked example:** School 1000 students, sample 100 systematically: $k=1000/100=10$, pick random start 1-10, then every 10th.

### Skewness and Frequency Curves

- A frequency curve smooths a histogram. If the tail stretches right, the distribution is positively skewed and mean > median; if the tail stretches left, it is negatively skewed and mean < median. A symmetric curve has mean, median and mode together.

### Flashcards — Unit 3
1. Q: Range formula? A: Max minus min.
2. Q: Interquartile range? A: $Q_3-Q_1$.
3. Q: Quartile deviation? A: $(Q_3-Q_1)/2$.
4. Q: Population variance? A: $\sum(x-\bar x)^2/n$.
5. Q: Standard deviation? A: Square root of variance.
6. Q: Sample variance denominator? A: $n-1$.
7. Q: Mean deviation? A: $\sum|x-\bar x|/n$.
8. Q: CV formula? A: $\sigma/\bar x\times100\%$.
9. Q: Smaller CV means? A: More consistent data.
10. Q: Ogive shows? A: Cumulative frequency.
11. Q: Right-skewed order? A: Mean > median > mode.
12. Q: Stratified sampling? A: Random from each subgroup/stratum.
13. Q: Systematic interval $k$? A: $N/n$.
14. Q: Cluster sampling? A: Pick whole groups randomly.
15. Q: Parameter vs statistic? A: Parameter = population, statistic = sample.

### MCQs — Unit 3
1. Range of 5, 9, 3, 12? A) 12 B) 7 C) 9 D) 15. **Answer: C** — $12-3=9$.
2. Mean of 2, 4, 6, 8? A) 5 B) 6 C) 20 D) 4. **Answer: A** — $20/4=5$.
3. Variance of 2, 4, 6, 8 (population)? A) 6 B) 20 C) 4 D) 5. **Answer: D** — deviations squared $9+1+1+9=20$, $20/4=5$.
4. SD if variance is 25? A) 12.5 B) 25 C) 5 D) 625. **Answer: C** — $\sqrt{25}=5$.
5. $Q_1=10,Q_3=30$, quartile deviation? A) 10 B) 5 C) 40 D) 20. **Answer: A** — $(30-10)/2=10$.
6. Mean 40, SD 8, CV? A) 500% B) 5% C) 32% D) 20%. **Answer: D** — $8/40=20\%$.
7. More consistent: A) equal B) CV 10% C) CV 50% D) CV 30%. **Answer: B** — smallest CV.
8. Coefficient of range, max 30 min 10? A) 0.5 B) 20 C) 0.25 D) 2. **Answer: A** — $20/40=0.5$.
9. Mean deviation of 3, 5, 7? A) 5 B) 1.33 C) 4 D) 2. **Answer: B** — mean 5, $(2+0+2)/3\approx1.33$.
10. Ogive is used to find? A) variance B) range C) median/quartiles D) mode only. **Answer: C** — cumulative reading.
11. Left-skewed means? A) mean<median B) mean>median C) no tail D) mean=mode always. **Answer: A** — long left tail pulls mean down.
12. Every 5th student selected is? A) stratified B) convenience C) cluster D) systematic. **Answer: D** — fixed interval.
13. Sample from each grade proportionally is? A) quota only B) stratified C) judgement D) cluster. **Answer: B** — strata are grades.
14. $N=600,n=60$, systematic $k=$? A) 10 B) 540 C) 6 D) 60. **Answer: A** — $600/60=10$.
15. Whole classes randomly chosen is? A) simple random B) cluster C) systematic D) stratified. **Answer: B** — clusters are classes.

---

## Unit 4: Introduction to Linear Programming

### Graphical Solutions of System of Linear Inequalities
Linear inequality: $ax+by\le c$ etc. Steps:
1. Draw boundary line $ax+by=c$ (solid for $\le,\ge$; dashed for $<,>$).
2. Test a point, usually $(0,0)$ if not on line, shade side that works.
3. For a system, feasible region = overlap of all shadings. Also $x\ge0,y\ge0$ in most real problems.
Corner points (vertices) are intersections of boundary lines.

**Worked example:** $x+y\le4,\ x\ge0,\ y\ge0$. Triangle with corners $(0,0),(4,0),(0,4)$.
**Worked example:** Test $(0,0)$ in $2x+y\le6$: $0\le6$ true, shade side containing origin.

### Maximum and Minimum Values
Objective function: $Z=ax+by$ to maximize (profit) or minimize (cost).
Key idea: optimum occurs at a corner point of feasible region (if bounded).
Steps: graph constraints, list corners, evaluate $Z$ at each, pick max/min.

**Worked example:** Maximize $Z=3x+2y$ with $x+y\le4,x\ge0,y\ge0$. Corners: $(0,0):0$, $(4,0):12$, $(0,4):8$. Maximum $12$ at $(4,0)$.
**Worked example:** Minimize $Z=x+2y$ with $x+y\ge3,x\ge0,y\ge0$. Corners $(3,0):3$, $(0,3):6$. Minimum $3$ at $(3,0)$.

### Flashcards — Unit 4
1. Q: Feasible region? A: Overlap satisfying all inequalities.
2. Q: Solid boundary for? A: $\le$ or $\ge$.
3. Q: Dashed boundary for? A: $<$ or $>$.
4. Q: How choose shading side? A: Test a point like $(0,0)$.
5. Q: Objective function? A: $Z=ax+by$ to max/min.
6. Q: Where is optimum? A: At a corner point.
7. Q: Corner point? A: Intersection of boundary lines.
8. Q: $x\ge0,y\ge0$ means? A: First quadrant, non-negative.
9. Q: Maximize usually means? A: Profit/revenue.
10. Q: Minimize usually means? A: Cost.
11. Q: Point (1,1) satisfy $x+y\le4$? A: Yes, $2\le4$.
12. Q: Point (3,3) satisfy $x+y\le4$? A: No, $6>4$.
13. Q: Unbounded region risk? A: May have no maximum.
14. Q: Constraints are? A: Limiting inequalities.
15. Q: First step graphing inequality? A: Draw boundary line.

### MCQs — Unit 4
1. $(0,0)$ satisfies $x+y\ge2$? A) Only x B) Only y C) No D) Yes. **Answer: C** — $0\ge2$ false.
2. Boundary of $x<5$ is? A) dashed B) none C) solid D) curved. **Answer: A** — strict inequality.
3. Corners of $x\ge0,y\ge0,x+y\le6$ include? A) (6,0) B) (3,4) C) (-1,0) D) (6,6). **Answer: A** — on both boundaries.
4. Maximize $Z=x+y$, $x+y\le6,x,y\ge0$: max? A) 0 B) 12 C) 3 D) 6. **Answer: D** — at (6,0) or (0,6).
5. Maximize $Z=2x+3y$ at corners (0,0),(4,0),(0,4): max? A) 20 B) 8 C) 0 D) 12. **Answer: D** — $(0,4):12$ beats $(4,0):8$.
6. Minimize $Z=x+y$ with $x+y\ge5,x,y\ge0$: min? A) 5 B) none C) 0 D) 10. **Answer: A** — on line $x+y=5$.
7. $Z=5x+4y$ at (2,3)? A) 20 B) 22 C) 30 D) 24. **Answer: B** — $10+12=22$.
8. Feasible point for $x\ge1,y\ge1,x+y\le5$? A) (1,5) B) (2,2) C) (0,0) D) (4,4). **Answer: B** — sum 4, both $\ge1$.
9. Intersection of $x=2$ and $x+y=5$? A) (5,2) B) (2,5) C) (3,2) D) (2,3). **Answer: D** — $y=3$.
10. Optimum of linear objective occurs at? A) any interior B) center C) origin always D) corner. **Answer: D** — corner point theorem.
11. $2x+y\le8$, x-intercept? A) 8 B) 16 C) 2 D) 4. **Answer: D** — $y=0\Rightarrow x=4$.
12. $x+2y\le8$, y-intercept? A) 4 B) 16 C) 8 D) 2. **Answer: A** — $x=0\Rightarrow y=4$.
13. Which is constraint? A) profit B) $Z=3x+y$ C) maximum D) $x+y\le10$. **Answer: D** — inequality limit.
14. Maximize $Z=4x+y$, corners (0,0),(5,0),(0,5): max? A) 25 B) 5 C) 20 D) 0. **Answer: C** — $(5,0):20$.
15. Minimize $Z=3x+2y$, corners (4,0),(0,6): min? A) 10 B) 12 C) 18 D) 0. **Answer: B** — $(4,0):12$, $(0,6):12$, minimum value 12.

---

## Unit 5: Mathematical Applications in Business

### Basic Mathematical Concepts in Business
- Cost price CP, selling price SP. Profit $=SP-CP$ if SP>CP. Loss $=CP-SP$.
- Profit % $=\frac{\text{profit}}{CP}\times100$, Loss % $=\frac{\text{loss}}{CP}\times100$.
- Discount $=$ marked price $-$ selling price. Discount % on marked price.
- Revenue $=$ price $\times$ quantity. Total cost $=$ fixed cost $+$ variable cost per unit $\times$ quantity. Break-even: revenue $=$ total cost.

**Worked example:** Buy 800 Birr, sell 1000 Birr. Profit $200$, profit % $=200/800\times100=25\%$.
**Worked example:** Fixed cost 5000, variable 30/unit, price 80/unit. Break-even $80q=5000+30q\Rightarrow50q=5000\Rightarrow q=100$ units.

### Time Value of Money
Money today is worth more than same money later, because it can earn interest.
- Simple interest: $I=Prt$, Amount $A=P(1+rt)$. $P$ principal, $r$ yearly rate as decimal, $t$ years.
- Compound interest: $A=P(1+r)^t$ yearly; $m$ times/year: $A=P(1+r/m)^{mt}$.
- Present value: $PV=\frac{FV}{(1+r)^t}$. Future value: $FV=PV(1+r)^t$.

**Worked example:** $P=10{,}000$ Birr, $r=10\%$, $t=2$ simple: $I=10000(0.10)(2)=2{,}000$, $A=12{,}000$ Birr.
**Worked example:** Compound same: $A=10000(1.10)^2=12{,}100$ Birr. Extra 100 is interest on interest.

### Saving, Investing and Borrowing Money
- Saving: deposit regularly, earn interest. Annuity future value (end of period): $FV=PMT\frac{(1+r)^n-1}{r}$.
- Investing: return % $=\frac{\text{gain}}{\text{investment}}\times100$. Higher return usually higher risk.
- Borrowing: loan repaid with interest. Simple loan amount $A=P(1+rt)$. Monthly payment $\approx$ total repaid / number of months (simple case). Real bank loans use amortization: payment $=P\frac{r(1+r)^n}{(1+r)^n-1}$ with monthly $r,n$.

**Worked example:** Save 1000 Birr yearly, $r=10\%$, $n=2$: $FV=1000\frac{1.1^2-1}{0.1}=1000\frac{0.21}{0.1}=2{,}100$ Birr.
**Worked example:** Borrow 20,000 Birr at 12% simple for 1 year: repay $20000(1.12)=22{,}400$ Birr.

### Taxation
Tax pays for public services. Know the base and rate.
- Income tax: often progressive, higher income taxed at higher rates in brackets.
- VAT: tax on value added / selling price. Price with VAT $=$ price $\times(1+\text{VAT rate})$. Ethiopia standard VAT is commonly 15% — always check current law for exams.
- Tax amount $=$ taxable amount $\times$ rate. After-tax income $=$ income $-$ tax.

**Worked example:** Item 2000 Birr + 15% VAT: VAT $=300$, total $2{,}300$ Birr.
**Worked example:** Income 20,000 Birr, flat tax 10%: tax $2{,}000$, take-home $18{,}000$ Birr.

### Flashcards — Unit 5
1. Q: Profit formula? A: Selling price minus cost price.
2. Q: Profit percent base? A: Cost price.
3. Q: Discount formula? A: Marked price minus selling price.
4. Q: Break-even meaning? A: Revenue equals total cost.
5. Q: Simple interest? A: $I=Prt$.
6. Q: Compound amount yearly? A: $A=P(1+r)^t$.
7. Q: Present value? A: $FV/(1+r)^t$.
8. Q: Time value idea? A: Money today worth more than later.
9. Q: Annuity FV formula? A: $PMT[(1+r)^n-1]/r$.
10. Q: Return percent? A: Gain/investment $\times100$.
11. Q: Borrowing cost is? A: Interest paid to lender.
12. Q: VAT added price? A: Price $\times(1+$ VAT rate$)$.
13. Q: Progressive tax? A: Higher income, higher rate brackets.
14. Q: After-tax income? A: Income minus tax.
15. Q: Revenue formula? A: Price times quantity.

### MCQs — Unit 5
1. CP 500, SP 600, profit %? A) 10% B) 25% C) 100% D) 20%. **Answer: D** — $100/500=20\%$.
2. CP 1000, SP 900, loss? A) 100 B) 90 C) 1900 D) 10. **Answer: A** — $1000-900=100$.
3. Marked 2000, discount 10%, SP? A) 200 B) 2200 C) 1900 D) 1800. **Answer: D** — $2000-200=1800$.
4. Simple interest on 5000 at 8% for 3 years? A) 1200 B) 6200 C) 800 D) 400. **Answer: A** — $5000(0.08)(3)=1200$.
5. Compound 10000 at 10% for 2 years amount? A) 21000 B) 12100 C) 11000 D) 12000. **Answer: B** — $10000(1.21)=12100$.
6. PV of 12100 in 2 years at 10%? A) 13310 B) 11000 C) 10000 D) 12100. **Answer: C** — $12100/1.21=10000$.
7. FV of 2000 at 5% simple for 4 years? A) 2800 B) 400 C) 2400 D) 2100. **Answer: C** — interest $400$, total $2400$.
8. Revenue: 50 units at 120 Birr? A) 12000 B) 600 C) 170 D) 6000. **Answer: D** — $50\times120=6000$.
9. Break-even: fixed 3000, price 50, variable 20. Units? A) 100 B) 60 C) 30 D) 150. **Answer: A** — $30q=3000$.
10. Save 500 yearly, 10%, 2 years annuity FV? A) 2100 B) 1000 C) 1100 D) 1050. **Answer: D** — $500(0.21/0.1)=1050$.
11. Invest 4000, gain 600, return %? A) 6% B) 25% C) 15% D) 60%. **Answer: C** — $600/4000=15\%$.
12. Borrow 10000 at 12% simple 1 year, repay? A) 12000 B) 11200 C) 22000 D) 10120. **Answer: B** — $10000(1.12)=11200$.
13. Price 4000 + 15% VAT total? A) 4150 B) 4600 C) 3400 D) 600. **Answer: B** — VAT $600$, total $4600$.
14. Income 30000, tax 10%, take-home? A) 3000 B) 20000 C) 27000 D) 33000. **Answer: C** — $30000-3000=27000$.
15. Tax on 15000 at 20%? A) 1500 B) 3000 C) 18000 D) 12000. **Answer: B** — $15000(0.20)=3000$.

---

## Expansion Practice — More Flashcards and MCQs

Extra practice for every unit, in simple words. Numbering continues from the cards and questions above, so each unit ends with 100 flashcards and 150 MCQs.

### Expansion Flashcards — Unit 1: Sequences and Series (16-100)
16. Q: If $a_n=2n+3$, what is $a_{7}$? A: $17$ by putting $n=7$ in the formula.
17. Q: If $a_n=n^2-4$, what is $a_{6}$? A: $32$ by putting $n=6$ in the formula.
18. Q: If $a_n=5n-1$, what is $a_{9}$? A: $44$ by putting $n=9$ in the formula.
19. Q: If $a_n=n^2+2n$, what is $a_{4}$? A: $24$ by putting $n=4$ in the formula.
20. Q: If $a_n=3^n-1$, what is $a_{4}$? A: $80$ by putting $n=4$ in the formula.
21. Q: If $a_n=20-3n$, what is $a_{6}$? A: $2$ by putting $n=6$ in the formula.
22. Q: What term comes next in 7, 11, 15, 19, ...? A: 23, because you add 4 each time.
23. Q: What term comes next in -5, -1, 3, 7, ...? A: 11, because you add 4 each time.
24. Q: What term comes next in 1.5, 2.5, 3.5, 4.5, ...? A: 5.5, because you add 1 each time.
25. Q: Find the next term of 2, 6, 18, 54, ... A: 162, because you multiply by 3 each time.
26. Q: Find the next term of 80, 40, 20, 10, ... A: 5, because you multiply by 1/2 each time.
27. Q: Find the next term of 3, -6, 12, -24, ... A: 48, because you multiply by -2 each time.
28. Q: Find the next term of 1, 1/3, 1/9, 1/27, ... A: 1/81, because you multiply by 1/3 each time.
29. Q: What is the next number in 1, 4, 9, 16, 25, ...? A: 36, because these are square numbers.
30. Q: What is the next number in 1, 8, 27, 64, ...? A: 125, because these are cube numbers.
31. Q: What is the next number in 1, 3, 6, 10, 15, ...? A: 21, because add 2, then 3, then 4, then 5, then 6.
32. Q: What is the next number in 1, 1, 2, 3, 5, 8, ...? A: 13, because add the two terms before it.
33. Q: What is the next number in 2, -4, 6, -8, 10, ...? A: -12, because the size rises by 2 and the sign changes.
34. Q: What is the next number in 3, 5, 7, 11, 13, ...? A: 17, because these are prime numbers in order.
35. Q: An arithmetic sequence has $a_1=4$ and $a_{6}=24$. What is $d$? A: $d=(24-4)/5=4$.
36. Q: An arithmetic sequence has $a_1=20$ and $a_{6}=5$. What is $d$? A: $d=(5-20)/5=-3$.
37. Q: An arithmetic sequence has $a_1=-2$ and $a_{5}=18$. What is $d$? A: $d=(18--2)/4=5$.
38. Q: An arithmetic sequence has $a_1=7$ and $a_{11}=37$. What is $d$? A: $d=(37-7)/10=3$.
39. Q: An arithmetic sequence has $a_1=50$ and $a_{10}=14$. What is $d$? A: $d=(14-50)/9=-4$.
40. Q: A geometric sequence starts 2 and its term 5 is 162. What is $r$? A: $r=3$, since 2 multiplied by $r$ 4 times gives 162.
41. Q: A geometric sequence starts 81 and its term 4 is 3. What is $r$? A: $r=1/3$, since 81 multiplied by $r$ 3 times gives 3.
42. Q: A geometric sequence starts 5 and its term 5 is 80. What is $r$? A: $r=2$, since 5 multiplied by $r$ 4 times gives 80.
43. Q: A geometric sequence starts 7 and its term 4 is 7. What is $r$? A: $r=1$, since 7 multiplied by $r$ 3 times gives 7.
44. Q: A geometric sequence starts 3 and its term 4 is -24. What is $r$? A: $r=-2$, since 3 multiplied by $r$ 3 times gives -24.
45. Q: A hall has 12 seats in row 1 and 3 more seats in each next row. How many seats are in row 10? A: 39 seats, from $12+9(3)$.
46. Q: Meron saves 200 Birr in week 1 and 50 Birr more each week. How much does she save in week 8? A: 550 Birr, from $200+7(50)$.
47. Q: A worker earns 9,000 Birr in month 1, with a rise of 300 Birr each month. What is the month 12 pay? A: 12,300 Birr, from $9,000+11(300)$.
48. Q: A book club reads 15 pages on day 1 and 5 more pages each day. How many pages on day 9? A: 55 pages, from $15+8(5)$.
49. Q: Bricks are stacked with 20 in the bottom layer and 2 fewer in each higher layer. How many are in layer 7? A: 8 bricks, from $20+6(-2)$.
50. Q: Water in a tank falls from 500 litres by 25 litres each hour. How much is left after the level at hour 6, counting hour 1 as 500 litres? A: 375 litres, from $500+5(-25)$.
51. Q: Bacteria start at 50 and triple every hour. How many are there after 4 hours, if the start is hour 0? A: 4,050 bacteria, from $50(3)^4$.
52. Q: A town of 20,000 people grows by 5% each year. About how many people after 2 years? A: 22,050 people, from $20,000(1.05)^2$.
53. Q: A phone worth 16,000 Birr loses half its value each year. What is it worth after 3 years? A: 2,000 Birr, from $16,000(0.5)^3$.
54. Q: A ball drops from 81 cm and each bounce reaches one third of the last height. How high is the third bounce? A: 3 cm, from $81(0.33)^3$.
55. Q: Followers of a page start at 100 and double each month. How many after 6 months? A: 6,400 followers, from $100(2)^6$.
56. Q: A salary of 10,000 Birr rises by 10% each year. What is it after 2 rises? A: 12,100 Birr, from $10,000(1.1)^2$.
57. Q: Find the sum of the first 10 terms of the arithmetic sequence starting 3 with difference 4. A: $210$, using $S_{10}=\frac{10}2(3+39)$.
58. Q: Find the sum of the first 20 terms of the arithmetic sequence starting 5 with difference 5. A: $1050$, using $S_{20}=\frac{20}2(5+100)$.
59. Q: Find the sum of the first 10 terms of the arithmetic sequence starting 100 with difference -5. A: $775$, using $S_{10}=\frac{10}2(100+55)$.
60. Q: Find the sum of the first 50 terms of the arithmetic sequence starting 1 with difference 2. A: $2500$, using $S_{50}=\frac{50}2(1+99)$.
61. Q: Find the sum of the first 15 terms of the arithmetic sequence starting 7 with difference 3. A: $420$, using $S_{15}=\frac{15}2(7+49)$.
62. Q: Add the first 8 terms of the geometric sequence with first term 1 and ratio 2. A: $255$, from the geometric sum formula.
63. Q: Add the first 5 terms of the geometric sequence with first term 3 and ratio 3. A: $363$, from the geometric sum formula.
64. Q: Add the first 5 terms of the geometric sequence with first term 16 and ratio 1/2. A: $31$, from the geometric sum formula.
65. Q: Add the first 6 terms of the geometric sequence with first term 5 and ratio 2. A: $315$, from the geometric sum formula.
66. Q: Add the first 4 terms of the geometric sequence with first term 2 and ratio 4. A: $170$, from the geometric sum formula.
67. Q: What is $\sum_{k=1}^{12}k$? A: $78$, since $12(13)/2=78$.
68. Q: What is $\sum_{k=1}^{10}3k$? A: $165$, since $3(55)=165$.
69. Q: What is $\sum_{k=1}^{6}k^2$? A: $91$, since $1+4+9+16+25+36=91$.
70. Q: What is $\sum_{k=1}^{8}(k+2)$? A: $52$, since $36+16=52$.
71. Q: What is $\sum_{k=0}^{4}2^k$? A: $31$, since $1+2+4+8+16=31$.
72. Q: What is the sum to infinity of a geometric series with first term 10 and ratio 1/2? A: $20$, from $10/(1-(1/2))$.
73. Q: What is the sum to infinity of a geometric series with first term 9 and ratio 1/3? A: $27/2$, from $9/(1-(1/3))$.
74. Q: What is the sum to infinity of a geometric series with first term 20 and ratio 3/4? A: $80$, from $20/(1-(3/4))$.
75. Q: What is the sum to infinity of a geometric series with first term 6 and ratio -1/2? A: $4$, from $6/(1-(-1/2))$.
76. Q: What is the sum to infinity of a geometric series with first term 100 and ratio 9/10? A: $1000$, from $100/(1-(9/10))$.
77. Q: Does an infinite geometric series with ratio 0.9 converge? A: Yes, it converges because $|0.9|<1$.
78. Q: Does an infinite geometric series with ratio -1 converge? A: No, it does not settle to one sum.
79. Q: Does an infinite geometric series with ratio 1.01 converge? A: No, it diverges because $|r|>1$.
80. Q: Does an infinite geometric series with ratio -0.5 converge? A: Yes, it converges because $|-0.5|<1$.
81. Q: What number goes between 10 and 30 to make an arithmetic sequence? A: 20, the arithmetic mean $(10+30)/2$.
82. Q: What positive number goes between 2 and 50 to make a geometric sequence? A: 10, since $\sqrt{2\times50}=10$.
83. Q: In 4, __, 16, the terms are arithmetic. What is the missing term? A: 10, halfway between 4 and 16.
84. Q: In 4, __, 16, the terms are geometric and positive. What is the missing term? A: 8, since $4,8,16$ multiplies by 2.
85. Q: Insert one arithmetic mean between -6 and 14. What is it? A: 4, since $(-6+14)/2=4$.
86. Q: The arithmetic mean of two numbers is 15 and one number is 9. What is the other? A: 21, since the two numbers add to 30.
87. Q: In 5, 9, 13, ..., which term is 49? A: The 12th term, since $5+4(n-1)=49$ gives $n=12$.
88. Q: In 3, 6, 12, ..., which term is 192? A: The 7th term, since $3(2^{6})=192$.
89. Q: How many terms are in 2, 5, 8, ..., 50? A: 17 terms, since $2+3(n-1)=50$ gives $n=17$.
90. Q: A sequence is $a_1=2$, $a_n=a_{n-1}+3$. What is $a_5$? A: 14, from 2, 5, 8, 11, 14.
91. Q: A sequence is $a_1=3$, $a_n=2a_{n-1}-1$. What is $a_4$? A: 17, from 3, 5, 9, 17.
92. Q: If $a_1=1$ and each term is the last term plus its position, so $a_2=1+2$, what is $a_4$? A: 10, from 1, 3, 6, 10.
93. Q: How is a series different from a sequence? A: A sequence lists terms; a series adds the terms.
94. Q: What does the top number in $\sum_{k=1}^{n}a_k$ tell you? A: It is the last value of $k$, so where the adding stops.
95. Q: What is a partial sum $S_n$? A: The sum of the first $n$ terms only.
96. Q: Why can the geometric sum formula not be used when $r=1$? A: It would divide by $1-r=0$; instead the sum is $na_1$.
97. Q: What makes a formula recursive? A: It uses earlier terms to build the next term.
98. Q: What makes a formula explicit? A: It gives $a_n$ directly from $n$, with no earlier terms.
99. Q: Can an arithmetic sequence also be geometric? Give an example. A: Yes. A constant sequence like 5, 5, 5 has $d=0$ and $r=1$.
100. Q: If $d$ is negative, what happens to arithmetic terms? A: They get smaller by the same amount each step.

### Expansion MCQs — Unit 1: Sequences and Series (16-150)
16. If $a_n=4n-3$, then $a_{8}$ equals? A) 29 B) 31 C) 33 D) 27. **Answer: A** — Put $n=8$ into the formula to get 29.
17. If $a_n=n^2+3$, then $a_{7}$ equals? A) 52 B) 55 C) 58 D) 61. **Answer: A** — Put $n=7$ into the formula to get 52.
18. If $a_n=2^n+1$, then $a_{6}$ equals? A) 57 B) 61 C) 65 D) 69. **Answer: C** — Put $n=6$ into the formula to get 65.
19. If $a_n=30-2n$, then $a_{9}$ equals? A) 12 B) 10 C) 8 D) 14. **Answer: A** — Put $n=9$ into the formula to get 12.
20. If $a_n=n(n+1)/2$, then $a_{10}$ equals? A) 60 B) 65 C) 55 D) 50. **Answer: C** — Put $n=10$ into the formula to get 55.
21. The next term of the arithmetic sequence 6, 10, 14, 18, ... is? A) 27 B) 22 C) 37 D) 32. **Answer: B** — Keep adding the same difference.
22. The next term of the arithmetic sequence 45, 40, 35, 30, ... is? A) 25 B) 15 C) 20 D) 30. **Answer: A** — Keep adding the same difference.
23. The next term of the arithmetic sequence -3, 1, 5, 9, ... is? A) 11 B) 12 C) 14 D) 13. **Answer: D** — Keep adding the same difference.
24. The next term of the arithmetic sequence 2.5, 4, 5.5, 7, ... is? A) 7.5 B) 10.5 C) 8.5 D) 9.5. **Answer: C** — Keep adding the same difference.
25. The next term of the geometric sequence 4, 12, 36, 108, ... is? A) 344 B) 354 C) 334 D) 324. **Answer: D** — Keep multiplying by the same ratio.
26. The next term of the geometric sequence 64, 16, 4, 1, ... is? A) 1 B) 0.12 C) 0.5 D) 0.25. **Answer: D** — Keep multiplying by the same ratio.
27. The next term of the geometric sequence 2, -4, 8, -16, ... is? A) 28 B) 34 C) 32 D) 30. **Answer: C** — Keep multiplying by the same ratio.
28. The next term of the geometric sequence 10, 5, 2.5, 1.25, ... is? A) 2.5 B) 1.25 C) 0.31 D) 0.62. **Answer: D** — Keep multiplying by the same ratio.
29. Which number continues 1, 9, 25, 49, ...? A) 81 B) 96 C) 91 D) 86. **Answer: A** — The pattern is odd square numbers.
30. Which number continues 2, 3, 5, 8, 13, ...? A) 21 B) 17 C) 19 D) 23. **Answer: A** — The pattern is add the two terms before.
31. Which number continues 1, 2, 4, 7, 11, ...? A) 14 B) 18 C) 16 D) 12. **Answer: C** — The pattern is add 1, 2, 3, 4, then 5.
32. Which number continues 5, 10, 20, 35, ...? A) 55 B) 50 C) 60 D) 65. **Answer: A** — The pattern is add 5, 10, 15, then 20.
33. An arithmetic sequence starts at 6 with difference 4. Its term 15 is? A) 64 B) 66 C) 68 D) 62. **Answer: D** — $6+14(4)=62$.
34. An arithmetic sequence starts at 3 with difference 7. Its term 12 is? A) 80 B) 78 C) 82 D) 76. **Answer: A** — $3+11(7)=80$.
35. An arithmetic sequence starts at 50 with difference -3. Its term 20 is? A) -11 B) -9 C) -5 D) -7. **Answer: D** — $50+19(-3)=-7$.
36. An arithmetic sequence starts at 9 with difference 6. Its term 25 is? A) 163 B) 173 C) 153 D) 143. **Answer: C** — $9+24(6)=153$.
37. An arithmetic sequence starts at 1 with difference 9. Its term 30 is? A) 292 B) 272 C) 282 D) 262. **Answer: D** — $1+29(9)=262$.
38. A geometric sequence starts at 2 with ratio 3. Its term 7 is? A) 1,438 B) 1,468 C) 1,458 D) 1,448. **Answer: C** — $2(3)^{6}=1458$.
39. A geometric sequence starts at 5 with ratio 2. Its term 8 is? A) 630 B) 640 C) 620 D) 650. **Answer: B** — $5(2)^{7}=640$.
40. A geometric sequence starts at 1 with ratio 4. Its term 6 is? A) 1,014 B) 1,024 C) 1,034 D) 1,044. **Answer: B** — $1(4)^{5}=1024$.
41. A geometric sequence starts at 100 with ratio 1/2. Its term 6 is? A) 25/16 B) 25/8 C) 25/4 D) 25/2. **Answer: B** — $100(1/2)^{5}=25/8$.
42. A geometric sequence starts at 3 with ratio -2. Its term 7 is? A) 192 B) 188 C) 184 D) 196. **Answer: A** — $3(-2)^{6}=192$.
43. If $a_1=5$ and $a_{9}=45$ in an arithmetic sequence, then $d$ is? A) 3 B) 4 C) 5 D) 6. **Answer: C** — $d=(45-5)/8=5$.
44. If $a_1=30$ and $a_{9}=6$ in an arithmetic sequence, then $d$ is? A) -2 B) -1 C) -3 D) -4. **Answer: C** — $d=(6-30)/8=-3$.
45. If $a_1=-4$ and $a_{11}=26$ in an arithmetic sequence, then $d$ is? A) 5 B) 3 C) 4 D) 6. **Answer: B** — $d=(26--4)/10=3$.
46. If $a_1=8$ and $a_{13}=68$ in an arithmetic sequence, then $d$ is? A) 5 B) 6 C) 3 D) 4. **Answer: A** — $d=(68-8)/12=5$.
47. If $a_1=3$ and $a_{6}=243$ in a geometric sequence, then $r$ is? A) 4 B) -2 C) 3 D) 1/3. **Answer: C** — Multiplying 3 by 3 a total of 5 times gives 243.
48. If $a_1=2$ and $a_{7}=128$ in a geometric sequence, then $r$ is? A) -2 B) 2 C) 4 D) 1/3. **Answer: B** — Multiplying 2 by 2 a total of 6 times gives 128.
49. If $a_1=160$ and $a_{5}=10$ in a geometric sequence, then $r$ is? A) 4 B) 1/4 C) -2 D) 1/2. **Answer: D** — Multiplying 160 by 1/2 a total of 4 times gives 10.
50. If $a_1=4$ and $a_{4}=-32$ in a geometric sequence, then $r$ is? A) 1/3 B) -2 C) 4 D) 2. **Answer: B** — Multiplying 4 by -2 a total of 3 times gives -32.
51. The sum of the first 20 terms of an arithmetic sequence with $a_1=2$ and $d=3$ is? A) 620 B) 600 C) 590 D) 610. **Answer: D** — Last term is 59, so $S=\frac{20}2(2+59)=610$.
52. The sum of the first 15 terms of an arithmetic sequence with $a_1=5$ and $d=4$ is? A) 495 B) 505 C) 485 D) 515. **Answer: A** — Last term is 61, so $S=\frac{15}2(5+61)=495$.
53. The sum of the first 12 terms of an arithmetic sequence with $a_1=10$ and $d=10$ is? A) 810 B) 780 C) 800 D) 790. **Answer: B** — Last term is 120, so $S=\frac{12}2(10+120)=780$.
54. The sum of the first 15 terms of an arithmetic sequence with $a_1=100$ and $d=-4$ is? A) 980 B) 1,030 C) 1,130 D) 1,080. **Answer: D** — Last term is 44, so $S=\frac{15}2(100+44)=1080$.
55. The sum of the first 20 terms of an arithmetic sequence with $a_1=7$ and $d=6$ is? A) 1,180 B) 1,330 C) 1,230 D) 1,280. **Answer: D** — Last term is 121, so $S=\frac{20}2(7+121)=1280$.
56. The sum of the first 6 terms of a geometric sequence with $a_1=1$ and $r=3$ is? A) 374 B) 354 C) 364 D) 384. **Answer: C** — Use $S_n=a_1(1-r^n)/(1-r)$.
57. The sum of the first 10 terms of a geometric sequence with $a_1=2$ and $r=2$ is? A) 2,096 B) 2,046 C) 2,146 D) 2,196. **Answer: B** — Use $S_n=a_1(1-r^n)/(1-r)$.
58. The sum of the first 5 terms of a geometric sequence with $a_1=5$ and $r=3$ is? A) 605 B) 615 C) 595 D) 585. **Answer: A** — Use $S_n=a_1(1-r^n)/(1-r)$.
59. The sum of the first 4 terms of a geometric sequence with $a_1=27$ and $r=1/3$ is? A) 30 B) 50 C) 20 D) 40. **Answer: D** — Use $S_n=a_1(1-r^n)/(1-r)$.
60. The sum of the first 8 terms of a geometric sequence with $a_1=4$ and $r=2$ is? A) 1,070 B) 970 C) 1,120 D) 1,020. **Answer: D** — Use $S_n=a_1(1-r^n)/(1-r)$.
61. What is $\sum_{k=1}^{30}k$? A) 480 B) 495 C) 465 D) 510. **Answer: C** — $30(31)/2=465$.
62. What is $\sum_{k=1}^{15}2k$? A) 220 B) 260 C) 200 D) 240. **Answer: D** — $2(120)=240$.
63. What is $\sum_{k=1}^{7}k^2$? A) 120 B) 130 C) 150 D) 140. **Answer: D** — $7(8)(15)/6=140$.
64. What is $\sum_{k=1}^{25}4$? A) 110 B) 100 C) 120 D) 90. **Answer: B** — 4 added 25 times is 100.
65. What is $\sum_{k=1}^{10}(2k-1)$? A) 110 B) 100 C) 120 D) 130. **Answer: B** — This adds the first ten odd numbers, giving $10^2$.
66. What is $\sum_{k=0}^{5}3^k$? A) 364 B) 324 C) 344 D) 384. **Answer: A** — $1+3+9+27+81+243=364$.
67. The sum to infinity of a geometric series with first term 15 and ratio 1/2 is? A) 32 B) 30 C) 28 D) 26. **Answer: B** — $15/(1-(1/2))=30$.
68. The sum to infinity of a geometric series with first term 12 and ratio 1/3 is? A) 20 B) 16 C) 18 D) 22. **Answer: C** — $12/(1-(1/3))=18$.
69. The sum to infinity of a geometric series with first term 40 and ratio 3/5 is? A) 110 B) 100 C) 120 D) 130. **Answer: B** — $40/(1-(3/5))=100$.
70. The sum to infinity of a geometric series with first term 8 and ratio -1/3 is? A) 2 B) 4 C) 6 D) 8. **Answer: C** — $8/(1-(-1/3))=6$.
71. The sum to infinity of a geometric series with first term 50 and ratio 4/5 is? A) 250 B) 260 C) 230 D) 240. **Answer: A** — $50/(1-(4/5))=250$.
72. An infinite geometric series has ratio 2/3. What happens to its sum? A) It becomes exactly zero at the end B) It grows then stops at term ten C) It converges to a finite sum value D) It always equals the first term. **Answer: C** — It converges only when $|r|<1$.
73. An infinite geometric series has ratio -4/5. What happens to its sum? A) It always equals the first term B) It grows then stops at term ten C) It converges to a finite sum value D) It becomes exactly zero at the end. **Answer: C** — It converges only when $|r|<1$.
74. An infinite geometric series has ratio 1. What happens to its sum? A) It diverges with no finite sum value B) It always equals the first term C) It becomes exactly zero at the end D) It converges to a finite sum value. **Answer: A** — It converges only when $|r|<1$.
75. An infinite geometric series has ratio -1.2. What happens to its sum? A) It converges to a finite sum value B) It always equals the first term C) It becomes exactly zero at the end D) It diverges with no finite sum value. **Answer: D** — It converges only when $|r|<1$.
76. What is the arithmetic mean of 14 and 34? A) 24 B) 26 C) 22 D) 28. **Answer: A** — $(14+34)/2=24$.
77. What is the positive geometric mean of 8 and 18? A) 16 B) 18 C) 12 D) 14. **Answer: C** — $\sqrt{144}=12$.
78. A missing arithmetic term in 7, __, 25 is? A) 16 B) 14 C) 12 D) 18. **Answer: A** — Halfway between 7 and 25.
79. A positive missing geometric term in 9, __, 25 is? A) 17 B) 11 C) 13 D) 15. **Answer: D** — $\sqrt{9\times25}=15$.
80. Two numbers have arithmetic mean 20 and one is 13. The other is? A) 31 B) 25 C) 29 D) 27. **Answer: D** — They add to 40, so $40-13=27$.
81. Which term of 4, 7, 10, ... is 61? A) 21 B) 20 C) 23 D) 22. **Answer: B** — $4+3(n-1)=61$ gives $n=20$.
82. How many terms are in 10, 14, 18, ..., 70? A) 17 B) 14 C) 15 D) 16. **Answer: D** — $10+4(n-1)=70$ gives $n=16$.
83. Which term of 2, 4, 8, ... is 256? A) 7 B) 9 C) 8 D) 6. **Answer: C** — $2^8=256$, so it is term 8.
84. A salary starts at 12,000 Birr and rises 600 Birr yearly. In which year is it 15,000 Birr? A) 5 B) 6 C) 7 D) 8. **Answer: B** — It needs five rises of 600, so year 6.
85. If $a_1=4$ and $a_n=a_{n-1}+5$, then $a_6$ is? A) 29 B) 33 C) 31 D) 35. **Answer: A** — Terms are 4, 9, 14, 19, 24, 29.
86. If $a_1=2$ and $a_n=3a_{n-1}$, then $a_5$ is? A) 182 B) 142 C) 122 D) 162. **Answer: D** — Terms are 2, 6, 18, 54, 162.
87. If $a_1=10$ and $a_n=a_{n-1}-3$, then $a_4$ is? A) -1 B) 1 C) 3 D) -3. **Answer: B** — Terms are 10, 7, 4, 1.
88. If $a_1=1$, $a_2=2$ and each later term adds the two before it, then $a_6$ is? A) 17 B) 13 C) 11 D) 15. **Answer: B** — Terms are 1, 2, 3, 5, 8, 13.
89. Rows of chairs hold 18, 21, 24, ... chairs. How many chairs are in the first 10 rows in total? A) 345 B) 330 C) 360 D) 315. **Answer: D** — Last row 45, sum $5(18+45)=315$.
90. A saver puts in 500 Birr in month 1 and 100 Birr more each month. Total saved after 12 months? A) 12,600 B) 12,000 C) 11,400 D) 13,200. **Answer: A** — Last month 1600, sum $6(500+1600)=12,600$ Birr.
91. Bacteria start at 200 and double each hour. How many after 5 hours? A) 6,400 B) 6,000 C) 6,800 D) 5,600. **Answer: A** — $200(2^5)=6400$.
92. A car worth 800,000 Birr loses 20% of its value each year. Its value after 2 years is? A) 492,000 B) 552,000 C) 532,000 D) 512,000. **Answer: D** — $800000(0.8)^2=512,000$ Birr.
93. A ball bounces to half its last height, starting from 64 cm. Total distance of the falling heights $64+32+16+\dots$ to infinity is? A) 176 B) 128 C) 160 D) 144. **Answer: B** — $64/(1-1/2)=128$ cm.
94. A town grows from 50,000 by 4% a year. Its population after 1 year is? A) 52,000 B) 50,000 C) 53,000 D) 51,000. **Answer: A** — $50000(1.04)=52,000$.
95. Pages read each day are 10, 14, 18, ... How many pages in the first 7 days? A) 154 B) 126 C) 168 D) 140. **Answer: A** — Last day 34, sum $7(10+34)/2=154$.
96. A loan balance is 10,000 Birr and each month 90% remains. Balance after 2 months? A) 8,100 B) 7,600 C) 9,100 D) 8,600. **Answer: A** — $10000(0.9)^2=8100$ Birr.
97. Which list is geometric but not arithmetic? A) 10, 8, 6, 4, 2 B) 3, 6, 9, 12, 15 C) 3, 6, 12, 24, 48 D) 5, 5, 5, 5, 5. **Answer: C** — It multiplies by 2; differences are not equal.
98. Which list is arithmetic but not geometric? A) 2, 4, 8, 16, 32 B) 4, 9, 14, 19, 24 C) 1, 3, 9, 27, 81 D) 7, 7, 7, 7, 7. **Answer: B** — It adds 5 each time; ratios are not equal.
99. What does $S_6$ mean for a sequence? A) Six times the first term always B) The sum of the first six terms C) The sum of all terms to infinity D) The sixth term of the sequence. **Answer: B** — The small number shows how many terms are added.
100. In $\sum_{k=3}^{8}a_k$, which term is added first? A) The term $a_k$ is added first B) The term $a_1$ is added first C) The term $a_3$ is added first D) The term $a_8$ is added first. **Answer: C** — Adding starts at the bottom value $k=3$.
101. A geometric sequence has $r=1$ and $a_1=7$. The sum of 9 terms is? A) 7, since the ratio is one B) 0, since nothing changes C) 70, since nine plus sixty-one D) 63, since every term is seven. **Answer: D** — Nine terms of 7 add to 63.
102. If $d=0$ in an arithmetic sequence, the terms are? A) All equal to zero always B) Doubling at every step C) Getting smaller each step D) All equal to the first term. **Answer: D** — Adding zero never changes the term.
103. Which formula is recursive? A) $a_n=4n-1$ for all $n$ values B) $a_n=3(2^{n-1})$ for all $n$ C) $a_n=n^2+2$ for all $n$ values D) $a_n=a_{n-1}+4$ with $a_1=3$. **Answer: D** — It builds each term from the term before.
104. A repeating decimal $0.\overline{6}$ equals which fraction? A) $1/6$ as a simple fraction B) $6/100$ as a simple fraction C) $2/3$ as a simple fraction D) $6/9$ is not simplified here. **Answer: C** — It is a geometric series summing to $2/3$.
105. Arithmetic $a_3=11$ and $a_7=27$. What is $a_1$? A) 4 B) 5 C) 3 D) 6. **Answer: C** — $d=(27-11)/4=4$, so $a_1=11-8=3$.
106. Arithmetic $a_4=20$ and $d=3$. What is $a_{10}$? A) 40 B) 36 C) 38 D) 34. **Answer: C** — $20+6(3)=38$.
107. Geometric $a_3=12$ and $r=2$. What is $a_1$? A) 4 B) 3 C) 1 D) 2. **Answer: B** — $a_3=a_1(4)$, so $a_1=3$.
108. Geometric $a_2=10$ and $a_4=40$ with positive ratio. What is $a_3$? A) 20 B) 15 C) 25 D) 30. **Answer: A** — Ratio is 2, so $a_3=20$.
109. The first term is 6 and $S_3=30$ in an arithmetic sequence. What is $d$? A) 9 B) 7 C) 8 D) 6. **Answer: D** — $6+(6+d)+(6+2d)=30$ gives $d=6$.
110. Sum of $1+1/2+1/4+\dots$ to infinity is? A) 0 B) 1 C) 2 D) 3. **Answer: C** — $1/(1-1/2)=2$.
111. If $a_n=3n+2$, what is $a_5+a_6$? A) 35 B) 33 C) 39 D) 37. **Answer: D** — $17+20=37$.
112. Arithmetic terms are 8, $x$, 20, $y$. What is $y$? A) 28 B) 30 C) 24 D) 26. **Answer: D** — Difference is 6, so terms are 8, 14, 20, 26.
113. Geometric terms are 5, $x$, 45 with positive $x$. What is $x$? A) 20 B) 15 C) 30 D) 25. **Answer: B** — Ratio is 3, so $x=15$.
114. What is $10+20+30+\dots+200$? A) 1,900 B) 2,100 C) 2,200 D) 2,000. **Answer: B** — 20 terms, average 105, product 2100.
115. In an arithmetic sequence with $a_1=2$, $d=3$, the sum $a_{5}+\dots+a_{12}$ is? A) 196 B) 206 C) 186 D) 176. **Answer: A** — Terms run from 14 to 35; average times 8 terms gives 196.
116. In an arithmetic sequence with $a_1=10$, $d=4$, the sum $a_{3}+\dots+a_{10}$ is? A) 266 B) 276 C) 246 D) 256. **Answer: D** — Terms run from 18 to 46; average times 8 terms gives 256.
117. In an arithmetic sequence with $a_1=5$, $d=5$, the sum $a_{4}+\dots+a_{15}$ is? A) 720 B) 570 C) 670 D) 620. **Answer: B** — Terms run from 20 to 75; average times 12 terms gives 570.
118. In an arithmetic sequence with $a_1=100$, $d=-6$, the sum $a_{2}+\dots+a_{9}$ is? A) 584 B) 534 C) 634 D) 484. **Answer: A** — Terms run from 94 to 52; average times 8 terms gives 584.
119. In an arithmetic sequence with $a_1=7$, $d=2$, the sum $a_{6}+\dots+a_{20}$ is? A) 465 B) 445 C) 455 D) 475. **Answer: A** — Terms run from 17 to 45; average times 15 terms gives 465.
120. In an arithmetic sequence with $a_1=3$, $d=8$, the sum $a_{2}+\dots+a_{11}$ is? A) 470 B) 490 C) 460 D) 480. **Answer: A** — Terms run from 11 to 83; average times 10 terms gives 470.
121. Insert 3 arithmetic means between 2 and 22. The second inserted mean is? A) 14 B) 18 C) 12 D) 16. **Answer: C** — Common difference is $(22-2)/4=5$, so means start 7, 12.
122. Insert 4 arithmetic means between 5 and 35. The second inserted mean is? A) 13 B) 17 C) 15 D) 19. **Answer: B** — Common difference is $(35-5)/5=6$, so means start 11, 17.
123. Insert 5 arithmetic means between 10 and 46. The second inserted mean is? A) 22 B) 24 C) 18 D) 20. **Answer: A** — Common difference is $(46-10)/6=6$, so means start 16, 22.
124. Insert 3 arithmetic means between -4 and 20. The second inserted mean is? A) 10 B) 8 C) 6 D) 12. **Answer: B** — Common difference is $(20--4)/4=6$, so means start 2, 8.
125. Insert 5 arithmetic means between 7 and 43. The second inserted mean is? A) 19 B) 25 C) 23 D) 21. **Answer: A** — Common difference is $(43-7)/6=6$, so means start 13, 19.
126. A geometric sequence has $a_2=6$ and $a_5=162$ (positive ratio). Then $a_6$ is? A) 476 B) 496 C) 486 D) 466. **Answer: C** — Ratio is 3 and $a_1=2$, so $a_6=2(3^5)=486$.
127. A geometric sequence has $a_2=4$ and $a_5=32$ (positive ratio). Then $a_6$ is? A) 54 B) 74 C) 44 D) 64. **Answer: D** — Ratio is 2 and $a_1=2$, so $a_6=2(2^5)=64$.
128. A geometric sequence has $a_2=10$ and $a_5=80$ (positive ratio). Then $a_6$ is? A) 180 B) 160 C) 150 D) 170. **Answer: B** — Ratio is 2 and $a_1=5$, so $a_6=5(2^5)=160$.
129. A geometric sequence has $a_2=3$ and $a_5=81$ (positive ratio). Then $a_6$ is? A) 273 B) 243 C) 253 D) 263. **Answer: B** — Ratio is 3 and $a_1=1$, so $a_6=1(3^5)=243$.
130. A geometric sequence has $a_2=20$ and $a_5=160$ (positive ratio). Then $a_6$ is? A) 300 B) 330 C) 320 D) 310. **Answer: C** — Ratio is 2 and $a_1=10$, so $a_6=10(2^5)=320$.
131. Arithmetic sequence: $a_{3}=11$, $a_{7}=27$. Then $a_{10}$ is? A) 35 B) 39 C) 37 D) 41. **Answer: B** — $d=4$ and $a_1=3$, so $a_{10}=39$.
132. Arithmetic sequence: $a_{4}=20$, $a_{8}=44$. Then $a_{12}$ is? A) 68 B) 66 C) 70 D) 72. **Answer: A** — $d=6$ and $a_1=2$, so $a_{12}=68$.
133. Arithmetic sequence: $a_{2}=5$, $a_{6}=29$. Then $a_{9}$ is? A) 49 B) 47 C) 51 D) 53. **Answer: B** — $d=6$ and $a_1=-1$, so $a_{9}=47$.
134. Arithmetic sequence: $a_{5}=50$, $a_{9}=26$. Then $a_{15}$ is? A) -14 B) -12 C) -8 D) -10. **Answer: D** — $d=-6$ and $a_1=74$, so $a_{15}=-10$.
135. Arithmetic sequence: $a_{3}=8$, $a_{8}=38$. Then $a_{11}$ is? A) 52 B) 54 C) 58 D) 56. **Answer: D** — $d=6$ and $a_1=-4$, so $a_{11}=56$.
136. What is $\sum_{k=5}^{12}k$? A) 68. B) 78 C) 88 D) 58 **Answer: A** — Add $k$ from 5 to 12 to get 68.
137. What is $\sum_{k=3}^{10}2k$? A) 124 B) 134 C) 114 D) 104. **Answer: D** — Add $k$ from 3 to 10 and multiply by 2 to get 104.
138. What is $\sum_{k=6}^{15}k$? A) 85 B) 105 C) 115 D) 95. **Answer: B** — Add $k$ from 6 to 15 to get 105.
139. What is $\sum_{k=4}^{9}3k$? A) 97 B) 117 C) 127 D) 107. **Answer: B** — Add $k$ from 4 to 9 and multiply by 3 to get 117.
140. What is $\sum_{k=7}^{20}k$? A) 179 B) 199 C) 189 D) 209. **Answer: C** — Add $k$ from 7 to 20 to get 189.
141. The infinite sum $18+9+4.5+\dots$ equals? A) 48 B) 36 C) 40 D) 44. **Answer: B** — First term 18, ratio 1/2, sum $18/(1-1/2)=36$.
142. The infinite sum $27+9+3+\dots$ equals? A) 36 B) 32 C) 40 D) 44. **Answer: C** — First term 27, ratio 1/3, sum $27/(1-1/3)=81/2$.
143. The infinite sum $40+10+2.5+\dots$ equals? A) 53 B) 45 C) 57 D) 49. **Answer: A** — First term 40, ratio 1/4, sum $40/(1-1/4)=160/3$.
144. The infinite sum $12+8+16/3+\dots$ equals? A) 44 B) 36 C) 40 D) 32. **Answer: B** — First term 12, ratio 2/3, sum $12/(1-2/3)=36$.
145. The infinite sum $5+5/2+5/4+\dots$ equals? A) 18 B) 14 C) 22 D) 10. **Answer: D** — First term 5, ratio 1/2, sum $5/(1-1/2)=10$.
146. A plant is 12 cm tall and grows 3 cm each week. Height after 9 weeks of growth? A) 42 B) 33 C) 36 D) 39. **Answer: D** — $12+9(3)=39$ cm.
147. Savings of 10,000 Birr grow 8% yearly. Amount after 2 years is? A) 11,664 B) 10,664 C) 12,164 D) 11,164. **Answer: A** — $10000(1.08)^2=11,664$ Birr.
148. Seats in rows are 14, 17, 20, ... Total seats in 8 rows? A) 196 B) 224 C) 210 D) 182. **Answer: A** — Last row 35; sum $4(14+35)=196$.
149. A debt of 8,000 Birr is paid by 500 Birr each month, no interest. Months to clear it? A) 20 B) 22 C) 16 D) 18. **Answer: C** — $8000/500=16$ months.
150. Bacteria start at 30 and multiply by 4 each hour. Number after 3 hours? A) 2,120 B) 1,520 C) 1,920 D) 1,720. **Answer: C** — $30(4^3)=1920$.

### Expansion Flashcards — Unit 2: Introductions to Calculus (16-100)
16. Q: Differentiate: $(x^7)'$ A: $7x^6$.
17. Q: Differentiate: $(5x^3)'$ A: $15x^2$.
18. Q: Differentiate: $(x^{-2})'$ A: $-2x^{-3}$, or $-2/x^3$.
19. Q: Differentiate: $(\sqrt{x})'$ A: $1/(2\sqrt{x})$.
20. Q: Differentiate: $(4x^2-3x+9)'$ A: $8x-3$.
21. Q: If $f(x)=x^3-2x$, what is $f'(2)$? A: 10, since $f'(x)=3x^2-2$ and $12-2=10$..
22. Q: If $f(x)=6x-11$, what is $f'(100)$? A: 6, the slope of a straight line is constant..
23. Q: Differentiate: $(1/x)'$ A: $-1/x^2$.
24. Q: Differentiate: $(x^4+x^2)'$ A: $4x^3+2x$.
25. Q: If $f(x)=2x^2+5$, what is $f'(-1)$? A: $-4$, since $f'(x)=4x$..
26. Q: Differentiate: $(\frac{x^3}{3})'$ A: $x^2$.
27. Q: What is the derivative of a constant times $x$, $kx$? A: $k$, the constant slope..
28. Q: Find the derivative $[(x+1)(x+2)]'$. A: $2x+3$, since the product is $x^2+3x+2$.
29. Q: Find the derivative $[x\sin x]'$. A: $\sin x+x\cos x$, by the product rule.
30. Q: Find the derivative $[x e^x]'$. A: $e^x+xe^x=e^x(1+x)$, by the product rule.
31. Q: Find the derivative $[(3x+1)^4]'$. A: $12(3x+1)^3$, using the chain rule with inner derivative 3.
32. Q: Find the derivative $[\sin(5x)]'$. A: $5\cos(5x)$, using the chain rule.
33. Q: Find the derivative $[e^{2x}]'$. A: $2e^{2x}$, using the chain rule.
34. Q: Find the derivative $[\ln(3x)]'$. A: $1/x$, since $3/(3x)=1/x$.
35. Q: Find the derivative $[\cos(x^2)]'$. A: $-2x\sin(x^2)$, using the chain rule.
36. Q: Find the derivative $\left[\frac{x}{x+1}\right]'$. A: $1/(x+1)^2$, by the quotient rule.
37. Q: Find the derivative $\left[\frac{1}{x^2+1}\right]'$. A: $-2x/(x^2+1)^2$, by the chain or quotient rule.
38. Q: Find the derivative If $f(x)=(2x-1)^3$, what is $f'(1)$?. A: 6, since $f'(x)=6(2x-1)^2$ and at $x=1$ this is 6.
39. Q: Find the derivative $[(x^2+4)^2]'$. A: $4x(x^2+4)$, using the chain rule.
40. Q: What is $(\tan x)'$ in terms of cosine? A: $1/\cos^2 x$, also written $\sec^2 x$.
41. Q: What is $(2\sin x-3\cos x)'$? A: $2\cos x+3\sin x$.
42. Q: What is $(e^x+\ln x)'$ for $x>0$? A: $e^x+1/x$.
43. Q: What is the derivative of $\ln|x|$? A: $1/x$.
44. Q: At what $x$ is the slope of $y=e^x$ equal to 1? A: At $x=0$, since $e^0=1$.
45. Q: What is $(\cos x+\sin x)'$ at $x=0$? A: 1, since the derivative is $-\sin x+\cos x$.
46. Q: Why must angles be in radians for $(\sin x)'=\cos x$? A: The standard derivative rules are built using radian measure.
47. Q: What is $(5e^x)'$? A: $5e^x$, the constant 5 stays.
48. Q: Find the tangent line to $y=x^2$ at $x=3$. A: $y-9=6(x-3)$, or $y=6x-9$.
49. Q: What is the slope of $y=x^3-2x$ at $x=2$? A: 10, since $3x^2-2=12-2$.
50. Q: Where is the tangent to $y=x^2-8x$ horizontal? A: At $x=4$, where $2x-8=0$.
51. Q: Find the tangent line to $y=1/x$ at $x=1$. A: $y-1=-(x-1)$, or $y=2-x$.
52. Q: A curve passes through $(2,5)$ with slope 3 there. Write its tangent line. A: $y-5=3(x-2)$.
53. Q: What point on $y=x^2$ has tangent slope 8? A: $(4,16)$, since $2x=8$ gives $x=4$.
54. Q: Where does $f(x)=x^2+6x$ decrease? A: For $x<-3$, where $f'(x)=2x+6$ is negative.
55. Q: Find the local maximum point of $f(x)=-x^2+4x+1$. A: $(2,5)$, since $f'=0$ at $x=2$ and the parabola opens down.
56. Q: Find the minimum value of $f(x)=x^2-10x+30$. A: 5, at $x=5$, since $25-50+30=5$.
57. Q: If $f'$ changes from positive to negative at a point, what is that point? A: A local maximum point.
58. Q: If $f''(x)=6x$, where is $f$ concave up? A: For $x>0$, where $f''$ is positive.
59. Q: What is a point where concavity changes called? A: An inflection point.
60. Q: For $f(x)=x^3$, what is $f''(x)$? A: $6x$.
61. Q: At a critical point with $f''<0$, what do you conclude? A: It is a local maximum, if the test applies.
62. Q: Where is $f(x)=x^3-3x$ increasing? A: For $x<-1$ and $x>1$, where $3x^2-3>0$.
63. Q: What are the critical points of $f(x)=x^3-3x$? A: $x=-1$ and $x=1$.
64. Q: On a closed interval, where can the biggest value occur? A: At a critical point inside or at an end point.
65. Q: If $f'(x)<0$ on an interval, what is $f$ doing there? A: It is decreasing as $x$ increases.
66. Q: Position is $s(t)=t^2+3t$ metres. What is velocity at $t=4$ seconds? A: 11 m/s, since $v=2t+3$.
67. Q: Velocity is $v(t)=6t-2$. What is acceleration? A: 6, in the same units per second squared.
68. Q: Position is $s(t)=t^3$. What is acceleration at $t=2$? A: 12, since $a=s''=6t$.
69. Q: When is an object at rest if $v(t)=2t-8$? A: At $t=4$, where velocity is zero.
70. Q: Cost is $C(x)=x^2+10x$. What is marginal cost at $x=5$? A: 20, since $C'(x)=2x+10$.
71. Q: Revenue is $R(x)=100x-x^2$. At what $x$ is marginal revenue zero? A: At $x=50$, since $100-2x=0$.
72. Q: What does a derivative tell a business about cost? A: About how much cost changes when one more unit is made.
73. Q: If height is $h(t)=20t-5t^2$, when is the top reached? A: At $t=2$, where $h'=20-10t=0$.
74. Q: Two numbers add to 20. What pair gives the largest product? A: 10 and 10, giving product 100.
75. Q: A rectangle has perimeter 36. What sides give the largest area? A: 9 by 9, a square with area 81.
76. Q: A farmer has 60 m of fence for three sides of a rectangle against a wall. What width along the wall gives max area? A: 30 m along the wall and 15 m out, area 450 square metres.
77. Q: Profit is $P(x)=-x^2+40x$. How many units give maximum profit? A: 20 units, where $P'=40-2x=0$.
78. Q: What is the first step in an optimization problem? A: Write the quantity to maximize or minimize using one variable.
79. Q: Why check end points in optimization on a closed interval? A: The largest value may be at an end, not where derivative is zero.
80. Q: Integrate: $\int x^5dx$ A: $x^6/6+C$
81. Q: Integrate: $\int 8x^3dx$ A: $2x^4+C$
82. Q: Integrate: $\int (6x^2-4x+1)dx$ A: $2x^3-2x^2+x+C$
83. Q: Integrate: $\int \frac{3}{x}dx$ A: $3\ln|x|+C$
84. Q: Integrate: $\int e^{3x}dx$ A: $e^{3x}/3+C$
85. Q: Integrate: $\int \sin(2x)dx$ A: $-\cos(2x)/2+C$
86. Q: Integrate: $\int \cos(4x)dx$ A: $\sin(4x)/4+C$
87. Q: Integrate: $\int \sqrt{x}dx$ A: $(2/3)x^{3/2}+C$
88. Q: Integrate: $\int 7dx$ A: $7x+C$
89. Q: Find $F$ with $F'(x)=2x$ and $F(0)=5$. A: $F(x)=x^2+5$.
90. Q: What is $\int_0^3 x^2dx$? A: 9, since $[x^3/3]_0^3=27/3$.
91. Q: What is $\int_1^4 2x\,dx$? A: 15, since $[x^2]_1^4=16-1$.
92. Q: What is $\int_0^2 (3x^2+1)dx$? A: 10, since $[x^3+x]_0^2=8+2$.
93. Q: What is $\int_2^2 f(x)dx$ for any $f$? A: 0, the interval has no width.
94. Q: What is $\int_3^1 2x\,dx$? A: $-8$, reversing limits changes the sign of 8.
95. Q: Area under $y=2x$ from 0 to 3 is? A: 9, a triangle with base 3 and height 6.
96. Q: Area between $y=x^2$ and the x-axis from 0 to 2 is? A: $8/3$, from $\int_0^2x^2dx$.
97. Q: Velocity is $v(t)=3t^2$. How far does it move from $t=0$ to $t=2$? A: 8 units, since $\int_0^2 3t^2dt=8$.
98. Q: What is $\int_0^1 e^xdx$ in exact form? A: $e-1$.
99. Q: If $\int_0^5 f(x)dx=12$, what is $\int_5^0 f(x)dx$? A: $-12$, reversing limits changes sign.
100. Q: Why can a definite integral be negative? A: Parts of the graph below the x-axis count as negative area.

### Expansion MCQs — Unit 2: Introductions to Calculus (16-150)
16. The derivative $(x^6)'$ is? A) $6x^6$ B) $x^7/7$ C) $x^5$ D) $6x^5$. **Answer: D** — Use the power rule on each term.
17. The derivative $(4x^3)'$ is? A) $4x^2$ B) $x^4$ C) $12x^2$ D) $12x^3$. **Answer: C** — Use the power rule on each term.
18. The derivative $(x^{-3})'$ is? A) $-x^{-4}$ B) $-3x^{-4}$ C) $-3x^{-2}$ D) $3x^{-4}$. **Answer: B** — Use the power rule on each term.
19. The derivative $(\sqrt{x})'$ is? A) $\sqrt{x}/2$ B) $2\sqrt{x}$ C) $1/\sqrt{x}$ D) $1/(2\sqrt{x})$. **Answer: D** — Use the power rule on each term.
20. The derivative $(3x^2-7x+2)'$ is? A) $6x^2-7$ B) $6x+2$ C) $3x-7$ D) $6x-7$. **Answer: D** — Use the power rule on each term.
21. The derivative $(1/x^2)'$ is? A) $-2/x^3$ B) $2/x^3$ C) $-1/x^3$ D) $-2/x$. **Answer: A** — Use the power rule on each term.
22. The derivative $(x^5+x)'$ is? A) $5x^5+1$ B) $5x^4+1$ C) $5x^4$ D) $x^4+1$. **Answer: B** — Use the power rule on each term.
23. The derivative $(9)'$ is? A) $9$ exactly B) $1$ exactly C) $0$ exactly D) $x$ exactly. **Answer: C** — Use the power rule on each term.
24. If $f(x)=x^3-4x$, then $f'(2)$ is? A) 8 B) 6 C) 10 D) 12. **Answer: A** — Differentiate first, then put in the value.
25. If $f(x)=2x^2+3x$, then $f'(3)$ is? A) 19 B) 17 C) 15 D) 21. **Answer: C** — Differentiate first, then put in the value.
26. If $f(x)=x^4$, then $f'(1)$ is? A) 4 B) 6 C) 2 D) 0. **Answer: A** — Differentiate first, then put in the value.
27. If $f(x)=5x^2-2$, then $f'(-2)$ is? A) -20 B) -25 C) -15 D) -30. **Answer: A** — Differentiate first, then put in the value.
28. If $f(x)=x^3+6x$, then $f'(0)$ is? A) 10 B) 8 C) 4 D) 6. **Answer: D** — Differentiate first, then put in the value.
29. The derivative $[x\cos x]'$ is? A) $-\sin x$ only B) $\cos x+x\sin x$ C) $\cos x-x\sin x$ D) $-x\sin x$ only. **Answer: C** — Use the product, quotient, or chain rule as needed.
30. The derivative $[(2x+3)^5]'$ is? A) $10(2x+3)^5$ B) $2(2x+3)^4$ C) $10(2x+3)^4$ D) $5(2x+3)^4$. **Answer: C** — Use the product, quotient, or chain rule as needed.
31. The derivative $[\sin(3x)]'$ is? A) $3\cos(3x)$ B) $-3\cos(3x)$ C) $3\sin(3x)$ D) $\cos(3x)$ only. **Answer: A** — Use the product, quotient, or chain rule as needed.
32. The derivative $[e^{-x}]'$ is? A) $e^{x}$ exactly B) $e^{-x}$ exactly C) $-xe^{-x}$ D) $-e^{-x}$ exactly. **Answer: D** — Use the product, quotient, or chain rule as needed.
33. The derivative $[\ln(5x)]'$ is? A) $1/x$ exactly B) $\ln 5$ only C) $5/x$ exactly D) $1/(5x)$. **Answer: A** — Use the product, quotient, or chain rule as needed.
34. The derivative $[\cos(2x)]'$ is? A) $2\cos(2x)$ B) $-\sin(2x)$ C) $2\sin(2x)$ D) $-2\sin(2x)$. **Answer: D** — Use the product, quotient, or chain rule as needed.
35. The derivative $\left[\frac{x+1}{x}\right]'$ is? A) $-1/x$ only B) $-1/x^2$ exactly C) $1$ exactly D) $1/x^2$ exactly. **Answer: B** — Use the product, quotient, or chain rule as needed.
36. The derivative $[(x^2-1)^3]'$ is? A) $6x(x^2-1)^2$ B) $6x(x^2-1)^3$ C) $2x(x^2-1)^2$ D) $3(x^2-1)^2$. **Answer: A** — Use the product, quotient, or chain rule as needed.
37. The value of $(3\sin x)'$ is? A) $3\sin x$ B) $3\cos x$ C) $-3\cos x$ D) $\cos x$. **Answer: B** — Use the standard derivatives of sine, cosine, $e^x$, and $\ln x$.
38. The value of $(\sin x+\cos x)'$ is? A) $\cos x+\sin x$ B) $-\cos x-\sin x$ C) $\sin x-\cos x$ D) $\cos x-\sin x$. **Answer: D** — Use the standard derivatives of sine, cosine, $e^x$, and $\ln x$.
39. The value of $(e^x-\ln x)'$ is? A) $xe^x-1/x$ B) $e^x-\ln x$ C) $e^x-1/x$ D) $e^x+1/x$. **Answer: C** — Use the standard derivatives of sine, cosine, $e^x$, and $\ln x$.
40. The value of $(2e^x)'$ at $x=0$ is? A) $e$ exactly B) $0$ exactly C) $2$ exactly D) $1$ exactly. **Answer: C** — Use the standard derivatives of sine, cosine, $e^x$, and $\ln x$.
41. Slope of $y=x^2+4x$ at $x=1$ is? A) 8 B) 6 C) 10 D) 12. **Answer: B** — $2x+4$ at $x=1$ is 6.
42. Slope of $y=x^3$ at $x=-2$ is? A) 12 B) 14 C) 8 D) 10. **Answer: A** — $3x^2=3(4)=12$.
43. Tangent to $y=x^2$ at $x=2$ has y-intercept? A) -2 B) -8 C) -4 D) -6. **Answer: C** — Tangent is $y=4x-4$.
44. Where is tangent to $y=x^2-12x$ horizontal, $x=$? A) 8 B) 10 C) 4 D) 6. **Answer: D** — $2x-12=0$.
45. The tangent line to $y=3x^2$ at $x=1$ is? A) $y=6x-3$ exactly B) $y=6x-6$ exactly C) $y=6x+3$ exactly D) $y=3x-3$ exactly. **Answer: A** — Point $(1,3)$, slope 6, so $y-3=6(x-1)$.
46. If $f'(x)>0$ on an interval, then $f$ is? A) Decreasing on that interval B) Constant on that interval C) Increasing on that interval D) Concave up on that interval. **Answer: C** — Positive derivative means the graph rises.
47. If $f'$ changes from negative to positive, the point is a? A) End point of the graph B) Local maximum point there C) Local minimum point there D) Point of inflection always. **Answer: C** — The graph stops falling and starts rising.
48. If $f''(x)<0$ on an interval, the graph is? A) Increasing on that interval B) Concave up on that interval C) A straight line on that interval D) Concave down on that interval. **Answer: D** — Negative second derivative bends the graph down.
49. A critical point of $f$ is where? A) $f''$ is zero or undefined B) $x$ is zero or undefined C) $f$ is zero or undefined D) $f'$ is zero or undefined. **Answer: D** — That is the definition used to find turning points.
50. The minimum value of $f(x)=x^2-8x+20$ is? A) 5 B) 4 C) 3 D) 2. **Answer: B** — It occurs at $x=4$; put that into $f$.
51. The maximum value of $f(x)=-x^2+6x$ is? A) 9 B) 7 C) 10 D) 8. **Answer: A** — It occurs at $x=3$; put that into $f$.
52. The minimum value of $f(x)=x^2+2x+5$ is? A) 3 B) 4 C) 6 D) 5. **Answer: B** — It occurs at $x=-1$; put that into $f$.
53. The maximum value of $f(x)=-2x^2+8x-3$ is? A) 8 B) 7 C) 5 D) 6. **Answer: C** — It occurs at $x=2$; put that into $f$.
54. Critical points of $x^3-12x$ are $x=\pm$? A) 3 B) 0 C) 2 D) 1. **Answer: C** — $3x^2-12=0$ gives $x^2=4$.
55. For $f(x)=x^3$, $f''(2)$ is? A) 11 B) 12 C) 10 D) 13. **Answer: B** — $f''(x)=6x$, so $f''(2)=12$.
56. Minimum of $x^2-6x+14$ occurs at $x=$? A) 3 B) 5 C) 2 D) 4. **Answer: A** — $2x-6=0$.
57. Maximum profit for $P(x)=-x^2+30x$ is at $x=$? A) 18 B) 15 C) 16 D) 17. **Answer: B** — $30-2x=0$.
58. Two numbers add to 30. Largest possible product is? A) 215 B) 225 C) 205 D) 235. **Answer: B** — Use 15 and 15, product 225.
59. Rectangle perimeter 44. Largest possible area is? A) 111 B) 101 C) 131 D) 121. **Answer: D** — Use an 11 by 11 square.
60. Position $s=t^3-3t$. Velocity at $t=2$ is? A) 9 B) 13 C) 11 D) 7. **Answer: A** — $v=3t^2-3=12-3=9$.
61. Position $s=5t^2$. Acceleration is? A) 16 B) 10 C) 14 D) 12. **Answer: B** — $v=10t$, so $a=10$.
62. Velocity $v=4t-12$. Object is at rest at $t=$? A) 3 B) 1 C) 4 D) 2. **Answer: A** — $4t-12=0$.
63. Height $h=30t-5t^2$. Greatest height is? A) 45 B) 40 C) 50 D) 35. **Answer: A** — Top at $t=3$, height $90-45=45$.
64. Cost $C=x^2+20x+100$. Marginal cost at $x=10$ is? A) 50 B) 35 C) 40 D) 45. **Answer: C** — $C'=2x+20=40$.
65. Revenue $R=80x-2x^2$. Marginal revenue is zero at $x=$? A) 22 B) 20 C) 26 D) 24. **Answer: B** — $80-4x=0$.
66. The integral $\int x^4dx$ equals? A) $4x^3+C$ B) $x^5/5+C$ C) $x^4/4+C$ D) $x^5+C$. **Answer: B** — Reverse the derivative rules and add $C$.
67. The integral $\int 9x^2dx$ equals? A) $18x+C$ B) $9x^3+C$ C) $x^3+C$ D) $3x^3+C$. **Answer: D** — Reverse the derivative rules and add $C$.
68. The integral $\int (4x-3)dx$ equals? A) $2x^2-3+C$ B) $2x^2-3x+C$ C) $4x-3x+C$ D) $4x^2-3x+C$. **Answer: B** — Reverse the derivative rules and add $C$.
69. The integral $\int \frac{5}{x}dx$ equals? A) $\ln|5x|+C$ B) $5/x^2+C$ C) $5\ln|x|+C$ D) $5x\ln x+C$. **Answer: C** — Reverse the derivative rules and add $C$.
70. The integral $\int e^{2x}dx$ equals? A) $2e^{2x}+C$ B) $e^{2x}/2+C$ C) $e^x/2+C$ D) $e^{2x}+C$. **Answer: B** — Reverse the derivative rules and add $C$.
71. The integral $\int \sin(3x)dx$ equals? A) $-3\cos(3x)+C$ B) $\cos(3x)/3+C$ C) $\sin(3x)/3+C$ D) $-\cos(3x)/3+C$. **Answer: D** — Reverse the derivative rules and add $C$.
72. The integral $\int \cos(2x)dx$ equals? A) $\cos(2x)/2+C$ B) $\sin(2x)/2+C$ C) $2\sin(2x)+C$ D) $-\sin(2x)/2+C$. **Answer: B** — Reverse the derivative rules and add $C$.
73. The integral $\int 12dx$ equals? A) $x+C$ only B) $12x+C$ only C) $12+C$ only D) $6x^2+C$. **Answer: B** — Reverse the derivative rules and add $C$.
74. What is $\int_0^4 x\,dx$? A) 8 B) 6 C) 10 D) 4. **Answer: A** — $[x^2/2]_0^4=8$.
75. What is $\int_1^3 3x^2dx$? A) 24 B) 26 C) 22 D) 28. **Answer: B** — $[x^3]_1^3=27-1=26$.
76. What is $\int_0^2 (2x+1)dx$? A) 6 B) 7 C) 8 D) 5. **Answer: A** — $[x^2+x]_0^2=4+2=6$.
77. What is $\int_0^3 5dx$? A) 18 B) 21 C) 24 D) 15. **Answer: D** — A rectangle 3 wide and 5 high.
78. Area under $y=x^2$ from 0 to 3 is? A) 11 B) 7 C) 9 D) 5. **Answer: C** — $\int_0^3x^2dx=27/3=9$.
79. Area under $y=4-x$ from 0 to 4 is? A) 10 B) 4 C) 6 D) 8. **Answer: D** — Triangle with base 4 and height 4.
80. Velocity $v=2t+1$. Distance moved from $t=0$ to $t=3$ is? A) 14 B) 12 C) 16 D) 10. **Answer: B** — $\int_0^3(2t+1)dt=9+3=12$.
81. What is $\int_2^5 3dx$? A) 18 B) 12 C) 15 D) 9. **Answer: D** — 3 times width 3.
82. What is $\int_1^2 6x\,dx$? A) 9 B) 11 C) 7 D) 5. **Answer: A** — $[3x^2]_1^2=12-3=9$.
83. If $\int_0^4 f(x)dx=20$, then $\int_4^0 f(x)dx$ is? A) -25 B) -20 C) -15 D) -30. **Answer: B** — Reversing limits changes the sign.
84. If $f(x)=(x^2+1)^2$, then $f'(1)$ is? A) 6 B) 8 C) 10 D) 12. **Answer: B** — $f'(x)=4x(x^2+1)$, at $x=1$ gives 8.
85. If $f(x)=x e^x$, then $f'(0)$ is? A) 1 B) 4 C) 3 D) 2. **Answer: A** — $f'=e^x(1+x)$, at 0 gives 1.
86. The slope of $y=\ln x$ at $x=2$ is? A) 0.75 B) 0 C) 0.5 D) 0.25. **Answer: C** — Derivative $1/x$ gives $1/2$.
87. Find $F(2)$ if $F'(x)=3x^2$ and $F(0)=4$. A) 14 B) 10 C) 8 D) 12. **Answer: D** — $F(x)=x^3+4$, so $F(2)=12$.
88. Area between $y=2x$ and x-axis from 1 to 3 is? A) 6 B) 10 C) 8 D) 12. **Answer: C** — $[x^2]_1^3=9-1=8$.
89. If $s(t)=t^2-6t$, velocity is zero at $t=$? A) 6 B) 3 C) 5 D) 4. **Answer: B** — $2t-6=0$.
90. Maximum value of $-x^2+10x-16$ is? A) 9 B) 11 C) 7 D) 5. **Answer: A** — At $x=5$: $-25+50-16=9$.
91. A function has $f'(x)=x-5$. It is decreasing when? A) $x=5$ only there B) $x<5$ on that side C) $x>5$ on that side D) For every $x$ value. **Answer: B** — Derivative is negative when $x<5$.
92. The derivative of $\sin^2 x$ is? A) $-2\sin x\cos x$ B) $2\sin x\cos x$ C) $\cos^2 x$ only D) $2\cos^2 x$ only. **Answer: B** — Chain rule: $2\sin x$ times $\cos x$.
93. What is $\int_0^1 (x^2+x)dx$? A) $1/2$ exactly B) $5/6$ exactly C) $2/3$ exactly D) $7/6$ exactly. **Answer: B** — $1/3+1/2=5/6$.
94. For $f(x)=x^3-5x$, the value $f'(3)$ is? A) 24 B) 20 C) 22 D) 18. **Answer: C** — $f'(x)=3x^2-5$, so at $x=3$ it is 22.
95. For $f(x)=2x^4-x^2$, the value $f'(1)$ is? A) 8 B) 2 C) 4 D) 6. **Answer: D** — $f'(x)=8x^3-2x$, so at $x=1$ it is 6.
96. For $f(x)=x^2+7x-3$, the value $f'(-2)$ is? A) 3 B) 7 C) 5 D) 1. **Answer: A** — $f'(x)=2x+7$, so at $x=-2$ it is 3.
97. For $f(x)=5x^3+2x$, the value $f'(1)$ is? A) 23 B) 19 C) 21 D) 17. **Answer: D** — $f'(x)=15x^2+2$, so at $x=1$ it is 17.
98. For $f(x)=x^5$, the value $f'(1)$ is? A) 3 B) 7 C) 5 D) 1. **Answer: C** — $f'(x)=5x^4$, so at $x=1$ it is 5.
99. Derivative of $4\sin x$ at $x=0$ is? A) 5 B) 4 C) 2 D) 3. **Answer: B** — Derivative $4\cos x$ gives 4 at 0.
100. Derivative of $3e^x$ at $x=0$ is? A) 4 B) 3 C) 5 D) 2. **Answer: B** — Derivative $3e^x$ gives 3 at 0.
101. Derivative of $2\ln x$ at $x=1$ is? A) 4 B) 3 C) 2 D) 5. **Answer: C** — Derivative $2/x$ gives 2 at $x=1$.
102. Derivative of $\cos x$ at $x=0$ is? A) -2 B) -1 C) 1 D) 0. **Answer: D** — Derivative $-\sin x$ gives 0 at 0.
103. Slope of $y=e^x$ at $x=0$ is? A) 1 B) 0 C) 2 D) -1. **Answer: A** — Derivative $e^x$ gives 1 at 0.
104. Tangent slope to $y=x^2+2x$ at $x=3$ is? A) 10 B) 12 C) 8 D) 6. **Answer: C** — Differentiate, then substitute the x-value.
105. Tangent slope to $y=x^3-3x$ at $x=2$ is? A) 11 B) 9 C) 13 D) 15. **Answer: B** — Differentiate, then substitute the x-value.
106. Tangent slope to $y=4x^2$ at $x=-1$ is? A) -10 B) -12 C) -8 D) -6. **Answer: C** — Differentiate, then substitute the x-value.
107. Tangent slope to $y=x^2-5x$ at $x=5$ is? A) 5 B) 1 C) 7 D) 3. **Answer: A** — Differentiate, then substitute the x-value.
108. Tangent slope to $y=2x^3$ at $x=2$ is? A) 24 B) 28 C) 22 D) 26. **Answer: A** — Differentiate, then substitute the x-value.
109. Tangent to $y=x^2$ at $x=-1$ is? A) $y=-2x+1$ exactly B) $y=-2x-1$ exactly C) $y=-x-1$ exactly D) $y=2x-1$ exactly. **Answer: B** — Point $(-1,1)$, slope $-2$.
110. Tangent to $y=x^3$ at $x=1$ is? A) $y=3x-1$ exactly B) $y=3x+2$ exactly C) $y=3x-2$ exactly D) $y=x-2$ exactly. **Answer: C** — Point $(1,1)$, slope 3.
111. Where is tangent to $y=x^2+4x+1$ horizontal? A) At $x=2$ on graph B) At $x=0$ on graph C) At $x=-4$ on graph D) At $x=-2$ on graph. **Answer: D** — $2x+4=0$ gives $x=-2$.
112. The turning point of $f(x)=x^2-14x+50$ is at $x=$? A) 7 B) 8 C) 6 D) 9. **Answer: A** — Set $f'(x)=0$ and solve.
113. The turning point of $f(x)=x^2+8x+20$ is at $x=$? A) -2 B) -1 C) -4 D) -3. **Answer: C** — Set $f'(x)=0$ and solve.
114. The turning point of $f(x)=-x^2+12x-20$ is at $x=$? A) 5 B) 4 C) 7 D) 6. **Answer: D** — Set $f'(x)=0$ and solve.
115. The turning point of $f(x)=3x^2-18x+10$ is at $x=$? A) 4 B) 1 C) 2 D) 3. **Answer: D** — Set $f'(x)=0$ and solve.
116. The turning point of $f(x)=-2x^2+16x$ is at $x=$? A) 5 B) 3 C) 4 D) 6. **Answer: C** — Set $f'(x)=0$ and solve.
117. If $f'(2)=0$ and $f''(2)>0$, then at $x=2$ there is a? A) Local minimum point there B) Horizontal line everywhere C) Local maximum point there D) Point of inflection always. **Answer: A** — Second derivative test: positive means minimum.
118. If $f'(3)=0$ and $f''(3)<0$, then at $x=3$ there is a? A) Vertical tangent line there B) Local maximum point there C) Point of inflection always D) Local minimum point there. **Answer: B** — Second derivative test: negative means maximum.
119. Function with $f'(x)=2x+6$ is increasing when? A) For all real $x$ values B) $x= -3$ only there C) $x<-3$ on that side D) $x>-3$ on that side. **Answer: D** — Derivative positive when $x>-3$.
120. Function with $f'(x)=10-2x$ is decreasing when? A) $x>5$ on that side B) $x=5$ only there C) $x<5$ on that side D) For all real $x$ values. **Answer: A** — Derivative negative when $x>5$.
121. Graph with $f''(x)=4$ everywhere is? A) Concave down everywhere here B) Decreasing everywhere here C) Increasing everywhere here D) Concave up everywhere here. **Answer: D** — Positive second derivative bends up.
122. What is $\int_0^2(4x)dx$? A) 8 B) 10 C) 4 D) 6. **Answer: A** — Find an antiderivative and subtract end values.
123. What is $\int_1^2(3x^2)dx$? A) 5 B) 3 C) 9 D) 7. **Answer: D** — Find an antiderivative and subtract end values.
124. What is $\int_0^3(2x+2)dx$? A) 16 B) 12 C) 14 D) 10. **Answer: B** — Find an antiderivative and subtract end values.
125. What is $\int_2^4(x)dx$? A) 10 B) 8 C) 6 D) 12. **Answer: C** — Find an antiderivative and subtract end values.
126. What is $\int_0^1(6x^2)dx$? A) 4 B) 2 C) 0 D) -2. **Answer: B** — Find an antiderivative and subtract end values.
127. What is $\int_1^3(4x)dx$? A) 14 B) 16 C) 12 D) 18. **Answer: B** — Find an antiderivative and subtract end values.
128. What is $\int_0^4(3)dx$? A) 10 B) 14 C) 12 D) 16. **Answer: C** — Find an antiderivative and subtract end values.
129. What is $\int_0^2(x^2+1)dx$? A) 10/3 exactly here B) 8/3 exactly here C) 14/3 exactly here D) 16/3 exactly here. **Answer: C** — Antiderivative $x^3/3+x$ from 0 to 2 gives $8/3+2=14/3$.
130. What is $\int_1^4(2x-1)dx$? A) 14 B) 8 C) 10 D) 12. **Answer: D** — Find an antiderivative and subtract end values.
131. What is $\int_0^5(2x)dx$? A) 25 B) 21 C) 27 D) 23. **Answer: A** — Find an antiderivative and subtract end values.
132. Area under $y=3x$ from 0 to 4 is? A) 20 B) 24 C) 28 D) 32. **Answer: B** — Triangle base 4, height 12, area 24.
133. Velocity $v=6t$. Distance from $t=0$ to $t=2$ is? A) 15 B) 12 C) 21 D) 18. **Answer: B** — $\int_0^2 6t\,dt=12$.
134. Velocity $v=3t^2+1$. Distance from $t=0$ to $t=1$ is? A) 1 B) 0 C) 3 D) 2. **Answer: D** — $[t^3+t]_0^1=2$.
135. Marginal cost for $C=2x^2+5x$ at $x=4$ is? A) 21 B) 24 C) 15 D) 18. **Answer: A** — $C'=4x+5=21$.
136. Marginal revenue for $R=60x-x^2$ at $x=10$ is? A) 50 B) 35 C) 40 D) 45. **Answer: C** — $R'=60-2x=40$.
137. Profit $P=-2x^2+80x$. Best number of units is? A) 22 B) 26 C) 20 D) 24. **Answer: C** — $P'=-4x+80=0$ gives $x=20$.
138. Two numbers add to 24. Largest product is? A) 156 B) 120 C) 132 D) 144. **Answer: D** — Use 12 and 12.
139. Rectangle perimeter 60. Largest area is? A) 210 B) 195 C) 240 D) 225. **Answer: D** — Use 15 by 15 square.
140. Area under $y=x^2$ from 1 to 2 is? A) 5/3 exactly here B) 7/2 exactly here C) 7/3 exactly here D) 8/3 exactly here. **Answer: C** — $[x^3/3]_1^2=(8-1)/3=7/3$.
141. The derivative $[(x+2)^3]'$ at $x=0$ is? A) 6 exactly here B) 8 exactly here C) 24 exactly here D) 12 exactly here. **Answer: D** — Use chain, product, or quotient rule carefully.
142. The derivative $[\sin(2x)]'$ at $x=0$ is? A) 0 exactly here B) 1 exactly here C) 2 exactly here D) -2 exactly here. **Answer: C** — Use chain, product, or quotient rule carefully.
143. The derivative $[e^{3x}]'$ at $x=0$ is? A) 1 exactly here B) 3 exactly here C) e exactly here D) 0 exactly here. **Answer: B** — Use chain, product, or quotient rule carefully.
144. The derivative $[x^2\sin x]'$ is? A) $2x\sin x-x^2\cos x$ B) $x^2\cos x$ only here C) $2x\sin x+x^2\cos x$ D) $2x\cos x$ only here. **Answer: C** — Use chain, product, or quotient rule carefully.
145. The derivative $\left[\frac{2x}{x+1}\right]'$ is? A) $2/(x+1)^2$ exactly B) $-2/(x+1)^2$ exactly C) $2/(x+1)$ exactly D) $1/(x+1)^2$ exactly. **Answer: A** — Use chain, product, or quotient rule carefully.
146. The derivative $[(3x-1)^2]'$ is? A) $18x+6$ exactly B) $18x-6$ exactly C) $6x-2$ exactly D) $9x-6$ exactly. **Answer: B** — Use chain, product, or quotient rule carefully.
147. The derivative $[\ln(x^2+1)]'$ is? A) $1/(x^2+1)$ exactly B) $2x/(x^2+1)$ exactly C) $2x/(x^2)$ exactly D) $x/(x^2+1)$ exactly. **Answer: B** — Use chain, product, or quotient rule carefully.
148. The derivative $[\cos(5x)]'$ is? A) $-\sin(5x)$ exactly B) $5\cos(5x)$ exactly C) $5\sin(5x)$ exactly D) $-5\sin(5x)$ exactly. **Answer: D** — Use chain, product, or quotient rule carefully.
149. The derivative $[x\ln x]'$ is? A) $\ln x+1$ exactly B) $x\ln x+1$ here C) $1/x$ only here D) $\ln x$ only here. **Answer: A** — Use chain, product, or quotient rule carefully.
150. The derivative $[(2x+1)(x-3)]'$ is? A) $2x-5$ exactly B) $4x-5$ exactly C) $4x+5$ exactly D) $2x-3$ exactly. **Answer: B** — Use chain, product, or quotient rule carefully.

### Expansion Flashcards — Unit 3: Statistics (16-100)
16. Q: For the scores 4, 6, 8, 10, 12, what is the mean? A: 8, since the total is 40 divided by 5.
17. Q: What is the median of 4, 6, 8, 10, 12? A: 8, the middle value after ordering.
18. Q: What is the range of 4, 6, 8, 10, 12? A: 8, from 12 minus 4.
19. Q: For the marks 3, 5, 5, 7, 10, what is the mean? A: 6, since the total is 30 divided by 5.
20. Q: What is the median of 3, 5, 5, 7, 10? A: 5, the middle value after ordering.
21. Q: What is the range of 3, 5, 5, 7, 10? A: 7, from 10 minus 3.
22. Q: For the prices in Birr 10, 20, 30, 40, what is the mean? A: 25, since the total is 100 divided by 4.
23. Q: What is the median of 10, 20, 30, 40? A: 25, the middle value after ordering.
24. Q: What is the range of 10, 20, 30, 40? A: 30, from 40 minus 10.
25. Q: For the goals 2, 4, 4, 4, 6, 8, what is the mean? A: 4.67, since the total is 28 divided by 6.
26. Q: What is the median of 2, 4, 4, 4, 6, 8? A: 4, the middle value after ordering.
27. Q: What is the range of 2, 4, 4, 4, 6, 8? A: 6, from 8 minus 2.
28. Q: For the ages 15, 18, 21, 24, 27, what is the mean? A: 21, since the total is 105 divided by 5.
29. Q: What is the median of 15, 18, 21, 24, 27? A: 21, the middle value after ordering.
30. Q: What is the range of 15, 18, 21, 24, 27? A: 12, from 27 minus 15.
31. Q: What is the mode of 2, 3, 3, 5, 3, 7? A: 3, it appears most often.
32. Q: What is the mode of 1, 2, 3, 4? A: There is no mode; each value appears once.
33. Q: Data are 5, 7, 9, 11, 13. If $Q_1=6$ and $Q_3=12$, what is the interquartile range? A: 6, from $12-6$.
34. Q: If $Q_1=20$ and $Q_3=44$, what is the quartile deviation? A: 12, from $(44-20)/2$.
35. Q: What percent of data lies between $Q_1$ and $Q_3$? A: About 50%, the middle half.
36. Q: What is the median also called in quartile language? A: $Q_2$, the second quartile.
37. Q: If the smallest value is an outlier, which spread measure is safer: range or IQR? A: IQR, because it uses the middle half and ignores extremes.
38. Q: Mean deviation of 4, 6, 8 is? A: $4/3\approx1.33$; mean is 6 and absolute deviations add to 4.
39. Q: Mean deviation of 10, 10, 10 is? A: 0, there is no spread.
40. Q: Why use absolute values in mean deviation? A: So positive and negative deviations do not cancel out.
41. Q: Population variance of 1, 3, 5 is? A: $8/3\approx2.67$; squared deviations from mean 3 add to 8.
42. Q: Population standard deviation of 2, 4, 6, 8, 10 is? A: $\sqrt{8}\approx2.83$.
43. Q: If variance is 49, what is standard deviation? A: 7, the square root of 49.
44. Q: If standard deviation is 6, what is variance? A: 36, since $6^2=36$.
45. Q: Sample variance of 2, 4, 6 is? A: 4; squared deviations add to 8 and $8/(3-1)=4$.
46. Q: Why does sample variance divide by $n-1$? A: It gives a better estimate of the population variance.
47. Q: Mean is 80 and SD is 8. What is CV? A: 10%, from $8/80\times100$.
48. Q: Mean is 25 and SD is 5. What is CV? A: 20%, from $5/25\times100$.
49. Q: Class A has CV 12% and class B has CV 18%. Which is more consistent? A: Class A, because its CV is smaller.
50. Q: Coefficient of range when max is 50 and min is 30? A: 0.25, from $(50-30)/(50+30)=20/80$.
51. Q: Coefficient of quartile deviation when $Q_1=10$, $Q_3=30$? A: 0.5, from $(30-10)/(30+10)$.
52. Q: Mean deviation is 4 and mean is 20. Coefficient of mean deviation? A: 0.2, from $4/20$.
53. Q: Why is CV useful when units differ? A: It has no unit, so different kinds of data can be compared.
54. Q: SD of heights is 5 cm and SD of weights is 5 kg. Can you compare them directly? A: No. Use CV, because the units and means differ.
55. Q: If all values are equal, what are variance and SD? A: Both are zero; there is no spread.
56. Q: Adding 10 to every value does what to the mean and SD? A: Mean rises by 10; SD stays the same.
57. Q: Multiplying every value by 3 does what to mean and SD? A: Both mean and SD are multiplied by 3.
58. Q: Multiplying every value by 3 does what to variance? A: Variance is multiplied by $3^2=9$.
59. Q: Which measure is pulled most by one very large outlier: mean or median? A: The mean is pulled more.
60. Q: Data: 10, 11, 12, 13, 100. Which centre best describes a typical value? A: Median 12, because 100 pulls the mean up.
61. Q: If SD is small, what does that say about values? A: They are close to the mean.
62. Q: Two groups have same mean. Group X SD 2, group Y SD 9. Which is more spread? A: Group Y.
63. Q: What happens to range if the maximum increases? A: Range increases by the same amount.
64. Q: Can standard deviation be negative? A: No. It is a square root, so it is zero or positive.
65. Q: Can variance be smaller than SD? Give an example. A: Yes. If SD is 0.5, variance is 0.25.
66. Q: In a histogram, what does bar height show? A: Frequency of the class.
67. Q: How is a frequency polygon drawn? A: Join points above class midpoints at their frequencies.
68. Q: What is a frequency curve? A: A smooth curve showing the shape of the frequency distribution.
69. Q: What does an ogive plot against class boundaries? A: Cumulative frequency.
70. Q: How can an ogive give the median? A: Read the value at cumulative frequency $n/2$.
71. Q: In a right-skewed distribution, where is the long tail? A: On the right, toward large values.
72. Q: In a left-skewed distribution, how do mean and median compare? A: Mean is usually less than median.
73. Q: In a symmetric distribution, how do mean and median compare? A: They are about equal.
74. Q: What shape is a normal curve? A: Bell shaped and symmetric about the mean.
75. Q: Most students score high but a few score very low. What skew is this? A: Left-skewed, with a tail toward low scores.
76. Q: Why must histogram bars touch for grouped continuous data? A: Classes join each other with no gaps.
77. Q: What is the midpoint of class 20-30? A: 25, halfway between 20 and 30.
78. Q: What is a population in statistics? A: The whole group you want to learn about.
79. Q: What is a sample? A: A part of the population that you actually study.
80. Q: A school picks students by lottery from the full list. What sampling is this? A: Simple random sampling.
81. Q: A factory checks every 20th bottle. What sampling is this? A: Systematic sampling.
82. Q: Students are sampled from each grade in proportion to grade size. What sampling is this? A: Stratified sampling.
83. Q: Whole villages are chosen at random and everyone in them is asked. What sampling is this? A: Cluster sampling.
84. Q: Asking only friends at the gate is what kind of sampling? A: Convenience sampling, which can be biased.
85. Q: What is sampling bias? A: When some members are more likely to be chosen, so the sample is unfair.
86. Q: Population 2,000, sample 200. Systematic interval $k$ is? A: 10, from $2000/200$.
87. Q: A population has 600 boys and 400 girls. In a stratified sample of 100, how many girls? A: 40, since girls are 40% of the population.
88. Q: What is a parameter? A: A number describing the whole population.
89. Q: What is a statistic in sampling language? A: A number describing the sample.
90. Q: Why use a sample instead of the whole population? A: It is faster and cheaper, and sometimes the population is too large.
91. Q: What makes a sample representative? A: It reflects the population well, with no group left out unfairly.
92. Q: Quota sampling fills set numbers from groups but chooses people how? A: By convenience, not at random, so it is non-probability sampling.
93. Q: Class frequencies are 5, 8, 7. What is cumulative frequency after the second class? A: 13, from $5+8$.
94. Q: 20 students, 5 choose football. Relative frequency of football is? A: 0.25, or 25%.
95. Q: Class 40-50 has frequency 12 out of 60. What percent is that? A: 20%, from $12/60\times100$.
96. Q: What is the class width of 30-40? A: 10.
97. Q: Frequencies total 50. Cumulative frequency of the last class is? A: 50, all observations are included.
98. Q: Midpoint of class 15-25 is? A: 20.
99. Q: If a histogram bar is twice as tall as another with same width, what does it mean? A: It has twice the frequency.
100. Q: Total frequency is 80. For an ogive median, read at cumulative frequency what? A: 40, half of 80.

### Expansion MCQs — Unit 3: Statistics (16-150)
16. The mean of 6, 8, 10, 12 is? A) 10 B) 9 C) 8 D) 11. **Answer: B** — Total 36 divided by 4.
17. The median of 6, 8, 10, 12 is? A) 11 B) 10 C) 9 D) 12. **Answer: C** — Order the values and take the middle.
18. The range of 6, 8, 10, 12 is? A) 2 B) 6 C) 8 D) 4. **Answer: B** — 12 minus 6.
19. The mean of 5, 5, 10, 20 is? A) 11 B) 10 C) 8 D) 9. **Answer: B** — Total 40 divided by 4.
20. The median of 5, 5, 10, 20 is? A) 9.5 B) 7.5 C) 8.5 D) 6.5. **Answer: B** — Order the values and take the middle.
21. The range of 5, 5, 10, 20 is? A) 21 B) 17 C) 19 D) 15. **Answer: D** — 20 minus 5.
22. The mean of 12, 15, 18, 21, 24 is? A) 16 B) 18 C) 19 D) 17. **Answer: B** — Total 90 divided by 5.
23. The median of 12, 15, 18, 21, 24 is? A) 19 B) 16 C) 18 D) 17. **Answer: C** — Order the values and take the middle.
24. The range of 12, 15, 18, 21, 24 is? A) 14 B) 16 C) 10 D) 12. **Answer: D** — 24 minus 12.
25. The mean of 3, 7, 7, 9, 14 is? A) 8 B) 11 C) 10 D) 9. **Answer: A** — Total 40 divided by 5.
26. The median of 3, 7, 7, 9, 14 is? A) 8 B) 5 C) 7 D) 6. **Answer: C** — Order the values and take the middle.
27. The range of 3, 7, 7, 9, 14 is? A) 9 B) 7 C) 13 D) 11. **Answer: D** — 14 minus 3.
28. The mean of 20, 25, 30, 35, 40, 45 is? A) 30.5 B) 32.5 C) 36.5 D) 34.5. **Answer: B** — Total 195 divided by 6.
29. The median of 20, 25, 30, 35, 40, 45 is? A) 36.5 B) 34.5 C) 32.5 D) 38.5. **Answer: C** — Order the values and take the middle.
30. The range of 20, 25, 30, 35, 40, 45 is? A) 27 B) 25 C) 23 D) 21. **Answer: B** — 45 minus 20.
31. The mode of 2, 4, 4, 6, 7 is? A) 3 B) 2 C) 5 D) 4. **Answer: D** — It appears most often.
32. The mode of 1, 3, 3, 3, 5, 8 is? A) 2 B) 3 C) 4 D) 5. **Answer: B** — It appears most often.
33. The mode of 10, 20, 20, 30, 40 is? A) 25 B) 20 C) 30 D) 35. **Answer: B** — It appears most often.
34. If $Q_1=12$ and $Q_3=28$, the interquartile range is? A) 14 B) 12 C) 18 D) 16. **Answer: D** — $28-12=16$.
35. If $Q_1=12$ and $Q_3=28$, quartile deviation is? A) 8 B) 10 C) 6 D) 4. **Answer: A** — $(28-12)/2=8$.
36. If $Q_1=5$ and $Q_3=17$, the interquartile range is? A) 14 B) 12 C) 16 D) 10. **Answer: B** — $17-5=12$.
37. If $Q_1=5$ and $Q_3=17$, quartile deviation is? A) 12 B) 8 C) 6 D) 10. **Answer: C** — $(17-5)/2=6$.
38. If $Q_1=40$ and $Q_3=70$, the interquartile range is? A) 20 B) 35 C) 30 D) 25. **Answer: C** — $70-40=30$.
39. If $Q_1=40$ and $Q_3=70$, quartile deviation is? A) 15 B) 13 C) 17 D) 11. **Answer: A** — $(70-40)/2=15$.
40. If $Q_1=18$ and $Q_3=30$, the interquartile range is? A) 10 B) 12 C) 14 D) 16. **Answer: B** — $30-18=12$.
41. If $Q_1=18$ and $Q_3=30$, quartile deviation is? A) 6 B) 8 C) 10 D) 12. **Answer: A** — $(30-18)/2=6$.
42. The mean deviation of 2, 4, 6 is? A) 2.33 B) 1.33 C) 0.5 D) 3.33. **Answer: B** — Average the absolute deviations from the mean.
43. The population variance of 2, 4, 6 is? A) 6.67 B) 4.67 C) 1.67 D) 2.67. **Answer: D** — Average the squared deviations from the mean.
44. The mean deviation of 5, 10, 15 is? A) 4.33 B) 3.33 C) 5.33 D) 2.33. **Answer: B** — Average the absolute deviations from the mean.
45. The population variance of 5, 10, 15 is? A) 20.67 B) 15.67 C) 18.67 D) 16.67. **Answer: D** — Average the squared deviations from the mean.
46. The mean deviation of 1, 2, 3, 4, 5 is? A) 0.5 B) 2.2 C) 1.2 D) 3.2. **Answer: C** — Average the absolute deviations from the mean.
47. The population variance of 1, 2, 3, 4, 5 is? A) 1 B) 4 C) 2 D) 6. **Answer: C** — Average the squared deviations from the mean.
48. The mean deviation of 10, 20, 30 is? A) 5.67 B) 7.67 C) 8.67 D) 6.67. **Answer: D** — Average the absolute deviations from the mean.
49. The population variance of 10, 20, 30 is? A) 65.67 B) 70.67 C) 68.67 D) 66.67. **Answer: D** — Average the squared deviations from the mean.
50. If variance is 36, standard deviation is? A) 6 B) 7 C) 4 D) 5. **Answer: A** — Take the square root of variance.
51. If variance is 81, standard deviation is? A) 8 B) 9 C) 10 D) 7. **Answer: B** — Take the square root of variance.
52. If variance is 144, standard deviation is? A) 12 B) 13 C) 14 D) 11. **Answer: A** — Take the square root of variance.
53. If variance is 6.25, standard deviation is? A) 5.5 B) 4.5 C) 3.5 D) 2.5. **Answer: D** — Take the square root of variance.
54. If standard deviation is 4, variance is? A) 12 B) 8 C) 16 D) 20. **Answer: C** — $4^2=16$.
55. If standard deviation is 9, variance is? A) 71 B) 91 C) 81 D) 61. **Answer: C** — $9^2=81$.
56. If standard deviation is 12, variance is? A) 154 B) 144 C) 134 D) 164. **Answer: B** — $12^2=144$.
57. Mean 60 and SD 6. Coefficient of variation is? A) 10% B) 20% C) 15% D) 25%. **Answer: A** — $6/60\times100=10$%.
58. Mean 45 and SD 9. Coefficient of variation is? A) 10% B) 15% C) 25% D) 20%. **Answer: D** — $9/45\times100=20$%.
59. Mean 120 and SD 12. Coefficient of variation is? A) 10% B) 0% C) 5% D) 15%. **Answer: A** — $12/120\times100=10$%.
60. Mean 30 and SD 12. Coefficient of variation is? A) 40% B) 50% C) 45% D) 35%. **Answer: A** — $12/30\times100=40$%.
61. Mean 200 and SD 10. Coefficient of variation is? A) 15% B) 10% C) 5% D) 20%. **Answer: C** — $10/200\times100=5$%.
62. Coefficient of range for max 60 and min 20 is? A) 0.6 B) 0.75 C) 0.25 D) 0.5. **Answer: D** — $(60-20)/(60+20)=0.5$.
63. Coefficient of range for max 45 and min 15 is? A) 0.6 B) 0.5 C) 0.25 D) 0.75. **Answer: B** — $(45-15)/(45+15)=0.5$.
64. Coefficient of range for max 100 and min 60 is? A) 0 B) 0.35 C) 0.5 D) 0.25. **Answer: D** — $(100-60)/(100+60)=0.25$.
65. Coefficient of range for max 36 and min 12 is? A) 0.6 B) 0.75 C) 0.25 D) 0.5. **Answer: D** — $(36-12)/(36+12)=0.5$.
66. Coefficient of quartile deviation for $Q_1=10$, $Q_3=30$ is? A) 0.25 B) 0.75 C) 0.5 D) 0.6. **Answer: C** — $(30-10)/(30+10)=0.5$.
67. Coefficient of quartile deviation for $Q_1=20$, $Q_3=60$ is? A) 0.6 B) 0.75 C) 0.5 D) 0.25. **Answer: C** — $(60-20)/(60+20)=0.5$.
68. Coefficient of quartile deviation for $Q_1=15$, $Q_3=45$ is? A) 0.75 B) 0.5 C) 0.25 D) 0.6. **Answer: B** — $(45-15)/(45+15)=0.5$.
69. Mean deviation 3 and mean 15. Coefficient of mean deviation is? A) 0.4 B) 0.1 C) 0.2 D) 0.6. **Answer: C** — $3/15=0.2$.
70. Mean deviation 8 and mean 40. Coefficient of mean deviation is? A) 0.4 B) 0.6 C) 0.1 D) 0.2. **Answer: D** — $8/40=0.2$.
71. Mean deviation 5 and mean 25. Coefficient of mean deviation is? A) 0.2 B) 0.1 C) 0.4 D) 0.6. **Answer: A** — $5/25=0.2$.
72. Group A: mean 50, SD 5. Group B: mean 20, SD 4. Which is more consistent? A) Cannot tell from mean and SD B) Both equal, SD values are close C) Group A, CV 10% against 20% D) Group B, CV 10% against 20%. **Answer: C** — Compare CV, not SD alone.
73. Which data set is most spread out relative to its mean? A) Mean 20, SD 4, CV 20% B) Mean 40, SD 4, CV 10% C) Mean 40, SD 16, CV 40% D) Mean 80, SD 8, CV 10%. **Answer: C** — Largest CV means most relative spread.
74. Adding 5 to every score will change which measure? A) Range rises by exactly 5 B) Mean rises, SD stays same C) SD rises, mean stays same D) Mean and SD both rise by 5. **Answer: B** — Shifting data does not change spread.
75. Doubling every score will do what to variance? A) Multiply variance by four B) Leave variance unchanged C) Multiply variance by two D) Add two to the variance. **Answer: A** — Variance scales by the square of the factor.
76. One huge outlier is added. Which is safest for centre? A) Range, it shows extremes B) Mean, it uses every value C) Median, it resists outliers D) Mode, it is most frequent. **Answer: C** — Median is not pulled by extremes.
77. A histogram is best used to show? A) Frequency in each class B) Exact value of every item C) Cumulative frequency only D) Order of data over time. **Answer: A** — Bar height gives class frequency.
78. An ogive is a graph of? A) Cumulative frequency curve B) Mean against median values C) Frequency of single values D) Class width against height. **Answer: A** — It plots cumulative frequency.
79. A frequency polygon joins points at? A) Class boundaries and totals B) Highest and lowest values C) Mean and standard deviation D) Class midpoints and frequencies. **Answer: D** — Points sit above midpoints.
80. Right-skewed data usually has? A) Mean equal to mode always B) Mean greater than median C) Mean smaller than median D) No values on the right side. **Answer: B** — Large values pull the mean right.
81. Left-skewed data usually has? A) Mean smaller than median B) No values on the left side C) Mean greater than median D) Median greater than mode always. **Answer: A** — Small values pull the mean left.
82. A normal curve is? A) Skewed far to the right B) Bell shaped and symmetric C) Shaped like a straight line D) Flat across all values. **Answer: B** — It is symmetric about the mean.
83. Most incomes are modest, a few are huge. Income shape is? A) Uniform across all incomes B) Left-skewed with long tail C) Perfectly symmetric in shape D) Right-skewed with long tail. **Answer: D** — Huge incomes form a right tail.
84. Midpoint of class 50-60 is? A) 55, halfway between ends B) 60, the upper class limit C) 50, the lower class limit D) 10, the class width value. **Answer: A** — Average the two class limits.
85. Names are drawn by lottery from all students. This is? A) Simple random sampling method B) Convenience sampling method C) Systematic sampling method D) Cluster sampling method. **Answer: A** — Every student has an equal chance.
86. Every 15th customer is surveyed. This is? A) Cluster sampling method B) Judgement sampling method C) Systematic sampling method D) Stratified sampling method. **Answer: C** — A fixed interval is used.
87. Random samples are taken from each department. This is? A) Cluster sampling method B) Systematic sampling method C) Stratified sampling method D) Convenience sampling method. **Answer: C** — Departments are the strata.
88. Random whole schools are chosen and all pupils asked. This is? A) Quota sampling method here B) Systematic sampling method C) Stratified sampling method D) Cluster sampling method here. **Answer: D** — Whole groups are the clusters.
89. Asking people nearest to you is? A) Convenience sampling method B) Simple random sampling method C) Stratified sampling method D) Systematic sampling method. **Answer: A** — It is easy but can be biased.
90. A number describing the whole population is a? A) Parameter of the population B) Frequency of the class C) Midpoint of the class D) Statistic of the sample. **Answer: A** — Parameters belong to populations.
91. A number describing only the sample is a? A) Class boundary of data B) Cumulative frequency value C) Parameter of the population D) Statistic of the sample. **Answer: D** — Statistics belong to samples.
92. Which sample is most likely biased? A) Only students at the library B) Every tenth name on list C) Proportional sample by grade D) Random names from full list. **Answer: A** — Library users may not represent all.
93. Population 900, sample 90. Systematic interval $k$ is? A) 10 B) 14 C) 12 D) 16. **Answer: A** — $900/90=10$.
94. Population 1,500, sample 100. Systematic interval $k$ is? A) 17 B) 11 C) 13 D) 15. **Answer: D** — $1,500/100=15$.
95. Population 480, sample 40. Systematic interval $k$ is? A) 10 B) 8 C) 12 D) 14. **Answer: C** — $480/40=12$.
96. Population 2,000, sample 250. Systematic interval $k$ is? A) 12 B) 10 C) 6 D) 8. **Answer: D** — $2,000/250=8$.
97. A group is 300 of 1,000 people. In a stratified sample of 100, how many from this group? A) 40 B) 35 C) 30 D) 45. **Answer: C** — Keep the same proportion as in the population.
98. A group is 200 of 800 people. In a stratified sample of 80, how many from this group? A) 10 B) 15 C) 25 D) 20. **Answer: D** — Keep the same proportion as in the population.
99. A group is 900 of 1,200 people. In a stratified sample of 120, how many from this group? A) 85 B) 90 C) 95 D) 80. **Answer: B** — Keep the same proportion as in the population.
100. Class frequencies are 4, 6, 10. Cumulative frequency after class 2 is? A) 12 B) 14 C) 8 D) 10. **Answer: D** — Add the first two frequencies.
101. Class frequencies are 4, 6, 10. Total frequency is? A) 35 B) 30 C) 25 D) 20. **Answer: D** — Add all class frequencies.
102. Class frequencies are 7, 13, 20. Cumulative frequency after class 2 is? A) 16 B) 22 C) 20 D) 18. **Answer: C** — Add the first two frequencies.
103. Class frequencies are 7, 13, 20. Total frequency is? A) 40 B) 35 C) 30 D) 45. **Answer: A** — Add all class frequencies.
104. Class frequencies are 12, 18, 30. Cumulative frequency after class 2 is? A) 32 B) 34 C) 28 D) 30. **Answer: D** — Add the first two frequencies.
105. Class frequencies are 12, 18, 30. Total frequency is? A) 75 B) 60 C) 65 D) 70. **Answer: B** — Add all class frequencies.
106. 15 of 60 students chose science. That is what percent? A) 15% B) 25% C) 30% D) 20%. **Answer: B** — $15/60\times100$.
107. 9 of 36 students chose science. That is what percent? A) 30% B) 15% C) 25% D) 20%. **Answer: C** — $9/36\times100$.
108. 28 of 80 students chose science. That is what percent? A) 45% B) 35% C) 30% D) 40%. **Answer: B** — $28/80\times100$.
109. Scores are 8, 10, 12, 14, 16. Their mean score is? A) 13 B) 15 C) 12 D) 14. **Answer: C** — Total 60 divided by 5.
110. Scores are 8, 10, 12, 14, 16. Their population variance is? A) 8 B) 4 C) 12 D) 16. **Answer: A** — Average squared deviations from the mean.
111. Scores are 4, 4, 6, 8, 8, 10. Their mean score is? A) 4.67 B) 5.67 C) 6.67 D) 7.67. **Answer: C** — Total 40 divided by 6.
112. Scores are 4, 4, 6, 8, 8, 10. Their population variance is? A) 12.89 B) 1 C) 8.89 D) 4.89. **Answer: D** — Average squared deviations from the mean.
113. Scores are 15, 20, 25, 30. Their mean score is? A) 22.5 B) 32.5 C) 27.5 D) 37.5. **Answer: A** — Total 90 divided by 4.
114. Scores are 15, 20, 25, 30. Their population variance is? A) 27.25 B) 39.25 C) 31.25 D) 35.25. **Answer: C** — Average squared deviations from the mean.
115. Scores are 7, 9, 11, 13, 15, 17. Their mean score is? A) 13 B) 12 C) 10 D) 11. **Answer: B** — Total 72 divided by 6.
116. Scores are 7, 9, 11, 13, 15, 17. Their population variance is? A) 15.67 B) 19.67 C) 11.67 D) 7.67. **Answer: C** — Average squared deviations from the mean.
117. Scores are 30, 40, 50, 60, 70. Their mean score is? A) 50 B) 55 C) 60 D) 65. **Answer: A** — Total 250 divided by 5.
118. Scores are 30, 40, 50, 60, 70. Their population variance is? A) 204 B) 200 C) 208 D) 196. **Answer: B** — Average squared deviations from the mean.
119. Scores are 2, 5, 8, 11. Their mean score is? A) 7.5 B) 6.5 C) 4.5 D) 5.5. **Answer: B** — Total 26 divided by 4.
120. Scores are 2, 5, 8, 11. Their population variance is? A) 15.25 B) 7.25 C) 11.25 D) 19.25. **Answer: C** — Average squared deviations from the mean.
121. With $Q_1=22$ and $Q_3=38$, coefficient of quartile deviation is? A) 0.27 B) 0.17 C) 0.47 D) 0.67. **Answer: A** — $(38-22)/(38+22)$.
122. With $Q_1=22$ and $Q_3=38$, quartile deviation is? A) 8 B) 4 C) 10 D) 6. **Answer: A** — $(38-22)/2$.
123. With $Q_1=14$ and $Q_3=26$, coefficient of quartile deviation is? A) 0.2 B) 0.5 C) 0.7 D) 0.3. **Answer: D** — $(26-14)/(26+14)$.
124. With $Q_1=14$ and $Q_3=26$, quartile deviation is? A) 10 B) 8 C) 4 D) 6. **Answer: D** — $(26-14)/2$.
125. With $Q_1=55$ and $Q_3=85$, coefficient of quartile deviation is? A) 0.21 B) 0.61 C) 0.11 D) 0.41. **Answer: A** — $(85-55)/(85+55)$.
126. With $Q_1=55$ and $Q_3=85$, quartile deviation is? A) 17 B) 15 C) 13 D) 11. **Answer: B** — $(85-55)/2$.
127. With $Q_1=9$ and $Q_3=21$, coefficient of quartile deviation is? A) 0.6 B) 0.3 C) 0.4 D) 0.8. **Answer: C** — $(21-9)/(21+9)$.
128. With $Q_1=9$ and $Q_3=21$, quartile deviation is? A) 8 B) 10 C) 4 D) 6. **Answer: D** — $(21-9)/2$.
129. A class has mean 90 and SD 18. Its CV is? A) 30% B) 25% C) 35% D) 20%. **Answer: D** — $18/90\times100$.
130. A class has mean 70 and SD 7. Its CV is? A) 5% B) 10% C) 15% D) 0%. **Answer: B** — $7/70\times100$.
131. A class has mean 55 and SD 11. Its CV is? A) 10% B) 20% C) 25% D) 15%. **Answer: B** — $11/55\times100$.
132. Surveying every student in one randomly chosen class is? A) Stratified sampling method B) Systematic sampling method C) Simple random sampling method D) Cluster sampling method here. **Answer: D** — The class is a whole cluster.
133. Choosing random students from each year group is? A) Convenience sampling method B) Cluster sampling method here C) Systematic sampling method D) Stratified sampling method. **Answer: D** — Year groups are strata.
134. Checking every 25th phone from a production line is? A) Cluster sampling method here B) Judgement sampling method C) Systematic sampling method D) Stratified sampling method. **Answer: C** — Fixed interval of 25.
135. Asking shoppers who agree to stop at a mall is? A) Simple random sampling method B) Systematic sampling method C) Stratified sampling method D) Convenience sampling method. **Answer: D** — Easy to reach, may be biased.
136. Which sample best represents a school? A) Random sample from all grades B) Only friends of the researcher C) Only Grade 12 students here D) Only students in library. **Answer: A** — All grades should have a chance.
137. A biased sample leads to results that are? A) Unfair and not representative B) Always exactly correct values C) Always larger than population D) Free from any error at all. **Answer: A** — Bias distorts the picture.
138. Population mean is called a? A) Midpoint of the class B) Frequency of the class C) Parameter of the population D) Statistic of the sample. **Answer: C** — It describes the whole population.
139. Sample standard deviation is called a? A) Parameter of the population B) Class width of the data C) Statistic of the sample D) Cumulative frequency value. **Answer: C** — It describes only the sample.
140. Histogram bars for classes 0-10, 10-20 should? A) Touch each other, no gaps B) Overlap each other fully C) Be drawn as a circle D) Have wide gaps between. **Answer: A** — Continuous classes join up.
141. Ogive reaches total frequency at? A) Midpoint of middle class B) Mean of all the classes C) Upper boundary of last class D) Lower boundary of first class. **Answer: C** — Cumulative frequency ends at total.
142. Data with mean 30, median 25, mode 20 is likely? A) Uniform in its shape B) Right-skewed in its shape C) Left-skewed in its shape D) Symmetric in its shape. **Answer: B** — Mean > median > mode means right skew.
143. Data with mean 18, median 22, mode 26 is likely? A) Symmetric in its shape B) Uniform in its shape C) Left-skewed in its shape D) Right-skewed in its shape. **Answer: C** — Mean < median < mode means left skew.
144. Subtracting 3 from every value changes SD how? A) SD stays exactly the same B) SD rises by three units C) SD falls by three units D) SD becomes zero at once. **Answer: A** — Shifting does not change spread.
145. Multiplying values by 2 changes range how? A) Range is doubled in size B) Range becomes zero at once C) Range stays exactly same D) Range rises by two units. **Answer: A** — Spread scales with the factor.
146. Which spread measure ignores extreme values most? A) Standard deviation measure B) Range of the data set C) Variance of the data set D) Interquartile range measure. **Answer: D** — IQR uses middle half only.
147. Frequency curve shows mainly what? A) Names of people surveyed B) Order of items over time C) Exact value of each item D) Shape of the distribution. **Answer: D** — It is a smoothed shape.
148. Frequencies are 6, 9, 15, 10. Cumulative frequency up to class 3 is? A) 35 B) 45 C) 30 D) 40. **Answer: C** — Add frequencies up to that class.
149. Frequencies are 8, 12, 20, 10. Cumulative frequency up to class 2 is? A) 25 B) 20 C) 10 D) 15. **Answer: B** — Add frequencies up to that class.
150. Midpoint of class 60-70 is? A) 70 B) 60 C) 75 D) 65. **Answer: D** — $(60+70)/2$.

### Expansion Flashcards — Unit 4: Introduction to Linear Programming (16-100)
16. Q: What is a linear inequality in two variables? A: An inequality like $ax+by\le c$, whose boundary is a straight line.
17. Q: What is the feasible region? A: All points that satisfy every constraint at the same time.
18. Q: What is an objective function? A: The quantity $Z=ax+by$ that you want to maximize or minimize.
19. Q: What is a constraint? A: A limit that must be obeyed, written as an inequality.
20. Q: Why draw a solid line for $x+y\le5$? A: Points on the line are allowed because equality is included.
21. Q: Why draw a dashed line for $x+y<5$? A: Points on the line are not allowed.
22. Q: How do you choose which side to shade? A: Test a point not on the line, often $(0,0)$, and shade the side that works.
23. Q: What is a corner point? A: A vertex of the feasible region where boundary lines meet.
24. Q: Where does the optimum of a linear objective occur? A: At a corner point of the feasible region, when an optimum exists.
25. Q: What do $x\ge0$ and $y\ge0$ usually mean in business problems? A: You cannot make a negative number of items.
26. Q: What is an unbounded feasible region? A: A region that goes on forever in some direction.
27. Q: Can an unbounded region fail to have a maximum? A: Yes, if $Z$ keeps growing as you go further out.
28. Q: What is a binding constraint at the optimum? A: A constraint that holds as equality at the optimum point.
29. Q: What is slack in a constraint like $x+y\le10$ at $(3,4)$? A: 3 units unused, since $10-(3+4)=3$.
30. Q: What is the first step in solving a linear programming problem? A: Write variables, objective, and constraints, then graph the constraints.
31. Q: Does point $(2,3)$ satisfy $x+y\le6$? A: Yes, $5\le6$.
32. Q: Does point $(4,4)$ satisfy $x+y\le6$? A: No, $8>6$.
33. Q: Does point $(0,0)$ satisfy $2x+3y\ge5$? A: No, $0\ge5$ is false.
34. Q: Does point $(3,1)$ satisfy $2x-y\le5$? A: Yes, $6-1=5\le5$.
35. Q: Does point $(1,5)$ satisfy $x+2y\le10$? A: No, $1+10=11>10$.
36. Q: Does point $(-1,2)$ satisfy $x\ge0$? A: No, $x$ is negative.
37. Q: Does point $(5,0)$ satisfy $x-y\ge3$? A: Yes, $5\ge3$.
38. Q: Does point $(2,2)$ satisfy $3x+y<8$? A: No, $8<8$ is false.
39. Q: Does point $(2,1)$ satisfy $3x+y<8$? A: Yes, $7<8$.
40. Q: Does point $(0,4)$ satisfy $x+2y\ge8$? A: Yes, $8\ge8$.
41. Q: Does point $(6,2)$ satisfy $x-2y\le1$? A: No, $6-4=2>1$.
42. Q: Does point $(4,3)$ satisfy $2x+2y\le14$? A: Yes, $8+6=14\le14$.
43. Q: What are the intercepts of $x+y=7$? A: $(7,0)$ and $(0,7)$.
44. Q: What is the x-intercept of $3x+2y=12$? A: 4, from setting $y=0$.
45. Q: What is the y-intercept of $3x+2y=12$? A: 6, from setting $x=0$.
46. Q: Where do $x=3$ and $2x+y=10$ meet? A: $(3,4)$, since $6+y=10$.
47. Q: Where do $y=2$ and $x+y=9$ meet? A: $(7,2)$.
48. Q: Where do $x+y=6$ and $x-y=2$ meet? A: $(4,2)$, adding gives $2x=8$.
49. Q: Where do $2x+y=8$ and $x+y=5$ meet? A: $(3,2)$, subtracting gives $x=3$.
50. Q: Corners of $x\ge0,y\ge0,x+y\le8$ are? A: $(0,0)$, $(8,0)$ and $(0,8)$.
51. Q: Corners of $0\le x\le4$, $0\le y\le3$ are? A: $(0,0)$, $(4,0)$, $(4,3)$ and $(0,3)$.
52. Q: What is the slope of boundary line $x+y=5$? A: $-1$, since $y=5-x$.
53. Q: What is the slope of boundary line $2x+y=6$? A: $-2$, since $y=6-2x$.
54. Q: Are lines $x+y=4$ and $x+y=9$ parallel? A: Yes, both have slope $-1$.
55. Q: If $Z=3x+2y$, what is $Z$ at $(4,5)$? A: 22, from $3(4)+2(5)$.
56. Q: If $Z=5x+1y$, what is $Z$ at $(2,7)$? A: 17, from $5(2)+1(7)$.
57. Q: If $Z=2x+6y$, what is $Z$ at $(3,3)$? A: 24, from $2(3)+6(3)$.
58. Q: If $Z=10x+4y$, what is $Z$ at $(5,5)$? A: 70, from $10(5)+4(5)$.
59. Q: If $Z=7x+7y$, what is $Z$ at $(2,2)$? A: 28, from $7(2)+7(2)$.
60. Q: If $Z=4x+9y$, what is $Z$ at $(1,4)$? A: 40, from $4(1)+9(4)$.
61. Q: If $Z=6x+3y$, what is $Z$ at $(0,8)$? A: 24, from $6(0)+3(8)$.
62. Q: If $Z=8x+2y$, what is $Z$ at $(6,0)$? A: 48, from $8(6)+2(0)$.
63. Q: If $Z=1x+5y$, what is $Z$ at $(9,2)$? A: 19, from $1(9)+5(2)$.
64. Q: If $Z=12x+5y$, what is $Z$ at $(2,3)$? A: 39, from $12(2)+5(3)$.
65. Q: If $Z=9x+4y$, what is $Z$ at $(4,4)$? A: 52, from $9(4)+4(4)$.
66. Q: If $Z=15x+10y$, what is $Z$ at $(3,2)$? A: 65, from $15(3)+10(2)$.
67. Q: Maximize $Z=2x+3y$ with $x+y\le6,x,y\ge0$. Best corner and value? A: $(0,6)$ with $Z=18$, beating $(6,0)$ with 12.
68. Q: Maximize $Z=5x+2y$ with $x+y\le10,x,y\ge0$. Maximum value? A: 50 at $(10,0)$.
69. Q: Minimize $Z=3x+y$ with $x+y\ge4,x,y\ge0$. Minimum value? A: 4 at $(0,4)$.
70. Q: Minimize $Z=x+4y$ with $x+y\ge6,x,y\ge0$. Minimum value? A: 6 at $(6,0)$.
71. Q: Maximize $Z=x+y$ with $x\le3,y\le5,x,y\ge0$. Maximum value? A: 8 at $(3,5)$.
72. Q: Maximize $Z=4x+3y$ at corners $(0,0),(5,0),(0,5)$. Maximum? A: 20 at $(5,0)$, since $(0,5)$ gives 15.
73. Q: Minimize $Z=2x+5y$ at corners $(6,0),(0,4),(3,3)$. Minimum? A: 12 at $(6,0)$; others give 20 and 21.
74. Q: A profit of 30 Birr per table and 20 Birr per chair, making $x$ tables and $y$ chairs. Objective? A: Maximize $Z=30x+20y$.
75. Q: Cost is 50 Birr per unit of A and 80 Birr per unit of B. Objective to minimize? A: Minimize $Z=50x+80y$.
76. Q: Each item uses 2 hours and 30 hours are available. Constraint for $x$ items? A: $2x\le30$.
77. Q: Two products use 3 kg and 5 kg of material, with 60 kg available. Constraint? A: $3x+5y\le60$.
78. Q: At least 100 units total must be made from $x$ and $y$. Constraint? A: $x+y\ge100$.
79. Q: If optimum is at two corners with same $Z$, what about points between them? A: They also give the same optimum value.
80. Q: Why test every corner instead of only the origin? A: The optimum may be at any corner, not always the origin.
81. Q: A bakery makes bread $x$ and cakes $y$. Bread uses 1 kg flour, cake 2 kg, flour total 40 kg. Constraint? A: $x+2y\le40$.
82. Q: Bread profit is 15 Birr and cake profit is 25 Birr. Objective? A: Maximize $Z=15x+25y$.
83. Q: A farmer plants $x$ hectares of maize and $y$ of wheat on 50 hectares. Constraint? A: $x+y\le50$, with $x,y\ge0$.
84. Q: Maize earns 8,000 Birr per hectare and wheat 6,000 Birr. Objective? A: Maximize $Z=8000x+6000y$.
85. Q: A diet needs at least 60 units of protein. Food A gives 5 and food B gives 3 per serving. Constraint? A: $5x+3y\ge60$.
86. Q: Food A costs 20 Birr and food B costs 15 Birr per serving. Objective for cheapest diet? A: Minimize $Z=20x+15y$.
87. Q: Machine time: product X takes 2 hours, Y takes 4 hours, 80 hours available. Constraint? A: $2x+4y\le80$.
88. Q: At most 30 workers can be hired, $x$ skilled and $y$ unskilled. Constraint? A: $x+y\le30$.
89. Q: A shop must stock at least twice as many pens $x$ as pencils $y$. Constraint? A: $x\ge2y$.
90. Q: What do variables $x$ and $y$ stand for in a word problem? A: The amounts of the two choices you can control.
91. Q: Constraint $x+y\le10$ at optimum $(6,4)$: binding or not? A: Binding, since $6+4=10$ uses all of it.
92. Q: Constraint $x+y\le10$ at point $(2,3)$ has slack how much? A: 5, since $10-5=5$.
93. Q: If $x\le5$ and optimum has $x=3$, is that constraint binding? A: No, there is slack of 2.
94. Q: What happens if constraints have no overlap? A: There is no feasible region and no solution.
95. Q: Give constraints with no feasible point. A: For example $x\ge5$ and $x\le2$ cannot both hold.
96. Q: What is a redundant constraint? A: One that does not change the feasible region because others already imply it.
97. Q: Is $x+y\le100$ redundant if $x+y\le10$ is also a constraint? A: Yes, the tighter limit 10 already ensures it.
98. Q: Maximizing $Z=x+y$ with only $x,y\ge0$: is there a maximum? A: No, $x$ and $y$ can grow without limit.
99. Q: Minimizing $Z=x+y$ with $x,y\ge0$: minimum value? A: 0 at $(0,0)$.
100. Q: Why can the optimum be found without checking inside points? A: For a linear objective, moving toward better values pushes you to a corner.

### Expansion MCQs — Unit 4: Introduction to Linear Programming (16-150)
16. Point $(3,2)$ satisfies $x+y\le7$? A) No, it fails it B) Yes, it satisfies it C) Only the y part works D) Only the x part works. **Answer: B** — Put the point into the inequality and check.
17. Point $(5,4)$ satisfies $x+y\le7$? A) Only the x part works B) No, it fails it C) Yes, it satisfies it D) Only the y part works. **Answer: B** — Put the point into the inequality and check.
18. Point $(0,0)$ satisfies $x+2y\ge3$? A) Only the y part works B) Only the x part works C) No, it fails it D) Yes, it satisfies it. **Answer: C** — Put the point into the inequality and check.
19. Point $(2,2)$ satisfies $x+2y\ge3$? A) Only the y part works B) Yes, it satisfies it C) No, it fails it D) Only the x part works. **Answer: B** — Put the point into the inequality and check.
20. Point $(4,1)$ satisfies $2x-y\le6$? A) Only the x part works B) Yes, it satisfies it C) Only the y part works D) No, it fails it. **Answer: D** — Put the point into the inequality and check.
21. Point $(3,1)$ satisfies $2x-y\le6$? A) Only the x part works B) Yes, it satisfies it C) Only the y part works D) No, it fails it. **Answer: B** — Put the point into the inequality and check.
22. Point $(-2,5)$ satisfies $x\ge0$? A) Only the y part works B) Only the x part works C) Yes, it satisfies it D) No, it fails it. **Answer: D** — Put the point into the inequality and check.
23. Point $(6,6)$ satisfies $x-y\ge1$? A) No, it fails it B) Only the x part works C) Yes, it satisfies it D) Only the y part works. **Answer: A** — Put the point into the inequality and check.
24. The boundary line of $x+y\le9$ should be drawn? A) Solid, points allowed B) Dotted, points allowed C) Dashed, points excluded D) Curved, points allowed. **Answer: A** — Solid for $\le$ or $\ge$; dashed for $<$ or $>$.
25. The boundary line of $x-y>2$ should be drawn? A) Solid, points allowed B) Dashed, points excluded C) Double, points excluded D) Curved, points excluded. **Answer: B** — Solid for $\le$ or $\ge$; dashed for $<$ or $>$.
26. The boundary line of $2x+y\ge8$ should be drawn? A) Curved, points allowed B) Dashed, points excluded C) Solid, points allowed D) Dotted, points allowed. **Answer: C** — Solid for $\le$ or $\ge$; dashed for $<$ or $>$.
27. The boundary line of $x<7$ should be drawn? A) Dashed, points excluded B) Curved, points excluded C) Solid, points allowed D) Double, points excluded. **Answer: A** — Solid for $\le$ or $\ge$; dashed for $<$ or $>$.
28. For line $1x+1y=9$, the x-intercept is? A) 9 B) 8 C) 10 D) 11. **Answer: A** — Set $y=0$, so $x=9/1$.
29. For line $1x+1y=9$, the y-intercept is? A) 11 B) 12 C) 10 D) 9. **Answer: D** — Set $x=0$, so $y=9/1$.
30. For line $2x+1y=10$, the x-intercept is? A) 5 B) 6 C) 3 D) 4. **Answer: A** — Set $y=0$, so $x=10/2$.
31. For line $2x+1y=10$, the y-intercept is? A) 8 B) 9 C) 11 D) 10. **Answer: D** — Set $x=0$, so $y=10/1$.
32. For line $1x+3y=12$, the x-intercept is? A) 11 B) 12 C) 14 D) 13. **Answer: B** — Set $y=0$, so $x=12/1$.
33. For line $1x+3y=12$, the y-intercept is? A) 6 B) 4 C) 7 D) 5. **Answer: B** — Set $x=0$, so $y=12/3$.
34. For line $4x+2y=20$, the x-intercept is? A) 4 B) 6 C) 5 D) 3. **Answer: C** — Set $y=0$, so $x=20/4$.
35. For line $4x+2y=20$, the y-intercept is? A) 9 B) 11 C) 8 D) 10. **Answer: D** — Set $x=0$, so $y=20/2$.
36. Intersection of $x=4$ and $x+y=11$ is? A) (11, 4) point B) (7, 4) point C) (4, 11) point D) (4, 7) point. **Answer: D** — Then $y=11-4=7$.
37. Intersection of $y=3$ and $2x+y=13$ is? A) (5, 3) point B) (13, 3) point C) (5, 13) point D) (3, 5) point. **Answer: A** — $2x=10$, so $x=5$.
38. Intersection of $x+y=10$ and $x-y=4$ is? A) (10, 4) point B) (7, 4) point C) (7, 3) point D) (3, 7) point. **Answer: C** — Adding gives $2x=14$.
39. Intersection of $2x+y=12$ and $x+y=8$ is? A) (4, 8) point B) (8, 4) point C) (4, 4) point D) (12, 8) point. **Answer: C** — Subtracting gives $x=4$, then $y=4$.
40. If $Z=4x+3y$, then $Z$ at $(5,2)$ is? A) 26 B) 36 C) 21 D) 31. **Answer: A** — $4(5)+3(2)=26$.
41. If $Z=6x+5y$, then $Z$ at $(3,4)$ is? A) 43 B) 53 C) 38 D) 48. **Answer: C** — $6(3)+5(4)=38$.
42. If $Z=10x+7y$, then $Z$ at $(2,3)$ is? A) 31 B) 41 C) 36 D) 46. **Answer: B** — $10(2)+7(3)=41$.
43. If $Z=8x+8y$, then $Z$ at $(4,4)$ is? A) 59 B) 54 C) 64 D) 69. **Answer: C** — $8(4)+8(4)=64$.
44. If $Z=15x+5y$, then $Z$ at $(4,6)$ is? A) 95 B) 85 C) 100 D) 90. **Answer: D** — $15(4)+5(6)=90$.
45. If $Z=9x+2y$, then $Z$ at $(7,7)$ is? A) 82 B) 87 C) 92 D) 77. **Answer: D** — $9(7)+2(7)=77$.
46. Maximize $Z=3x+2y$ with $x+y\le8$, $x,y\ge0$. Maximum $Z$ is? A) 20 B) 16 C) 28 D) 24. **Answer: D** — Compare corners $(8,0)$ giving 24 and $(0,8)$ giving 16.
47. Maximize $Z=2x+5y$ with $x+y\le10$, $x,y\ge0$. Maximum $Z$ is? A) 42 B) 50 C) 54 D) 46. **Answer: B** — Compare corners $(10,0)$ giving 20 and $(0,10)$ giving 50.
48. Maximize $Z=4x+4y$ with $x+y\le12$, $x,y\ge0$. Maximum $Z$ is? A) 52 B) 44 C) 48 D) 56. **Answer: C** — Compare corners $(12,0)$ giving 48 and $(0,12)$ giving 48.
49. Maximize $Z=6x+3y$ with $x+y\le9$, $x,y\ge0$. Maximum $Z$ is? A) 54 B) 62 C) 66 D) 58. **Answer: A** — Compare corners $(9,0)$ giving 54 and $(0,9)$ giving 27.
50. Maximize $Z=2x+3y$ with $x+y\le15$, $x,y\ge0$. Maximum $Z$ is? A) 41 B) 45 C) 49 D) 37. **Answer: B** — Compare corners $(15,0)$ giving 30 and $(0,15)$ giving 45.
51. Minimize $Z=2x+5y$ with $x+y\ge6$, $x,y\ge0$. Minimum $Z$ is? A) 16 B) 12 C) 8 D) 4. **Answer: B** — Compare corners $(6,0)$ giving 12 and $(0,6)$ giving 30.
52. Minimize $Z=4x+1y$ with $x+y\ge8$, $x,y\ge0$. Minimum $Z$ is? A) 12 B) 16 C) 8 D) 4. **Answer: C** — Compare corners $(8,0)$ giving 32 and $(0,8)$ giving 8.
53. Minimize $Z=3x+3y$ with $x+y\ge10$, $x,y\ge0$. Minimum $Z$ is? A) 38 B) 34 C) 30 D) 42. **Answer: C** — Compare corners $(10,0)$ giving 30 and $(0,10)$ giving 30.
54. Minimize $Z=1x+6y$ with $x+y\ge7$, $x,y\ge0$. Minimum $Z$ is? A) -1 B) 3 C) 7 D) 11. **Answer: C** — Compare corners $(7,0)$ giving 7 and $(0,7)$ giving 42.
55. Maximize $Z=3x+2y$ with $0\le x\le4$, $0\le y\le6$. Maximum is? A) 14 B) 19 C) 29 D) 24. **Answer: D** — Use both maxima at $(4,6)$.
56. Maximize $Z=7x+4y$ with $0\le x\le5$, $0\le y\le5$. Maximum is? A) 55 B) 50 C) 65 D) 60. **Answer: A** — Use both maxima at $(5,5)$.
57. Maximize $Z=2x+9y$ with $0\le x\le10$, $0\le y\le3$. Maximum is? A) 52 B) 47 C) 57 D) 62. **Answer: B** — Use both maxima at $(10,3)$.
58. Maximize $Z=5x+5y$ with $0\le x\le6$, $0\le y\le8$. Maximum is? A) 75 B) 60 C) 70 D) 65. **Answer: C** — Use both maxima at $(6,8)$.
59. Corners are [(0, 0), (6, 0), (0, 4)]. For $Z=3x+5y$, maximum $Z$ is? A) 20 B) 12 C) 16 D) 24. **Answer: A** — Corner values are [0, 18, 20]; take the largest.
60. Corners are [(0, 0), (8, 0), (0, 8)]. For $Z=2x+2y$, maximum $Z$ is? A) 16 B) 12 C) 24 D) 20. **Answer: A** — Corner values are [0, 16, 16]; take the largest.
61. Corners are [(2, 0), (0, 5), (3, 3)]. For $Z=4x+3y$, maximum $Z$ is? A) 25 B) 21 C) 33 D) 29. **Answer: B** — Corner values are [8, 15, 21]; take the largest.
62. Corners are [(5, 0), (0, 5), (2, 4)]. For $Z=3x+2y$, minimum $Z$ is? A) 10 B) 14 C) 6 D) 2. **Answer: A** — Corner values are [15, 10, 14]; take the smallest.
63. Corners are [(10, 0), (0, 6), (4, 4)]. For $Z=2x+5y$, minimum $Z$ is? A) 12 B) 24 C) 16 D) 20. **Answer: D** — Corner values are [20, 30, 28]; take the smallest.
64. Corners are [(3, 0), (0, 9), (2, 2)]. For $Z=6x+2y$, minimum $Z$ is? A) 16 B) 20 C) 12 D) 24. **Answer: A** — Corner values are [18, 18, 16]; take the smallest.
65. Profit is 40 Birr per bag and 25 Birr per hat. Objective is? A) Maximize $Z=40x+25y$ B) Minimize $Z=40x+25y$ C) Maximize $Z=25x+40y$ D) Minimize $Z=65x+65y$. **Answer: A** — Profit should be as large as possible.
66. Each chair uses 3 kg wood, each table 8 kg, wood is 120 kg. Constraint is? A) $3x+8y\ge120$ here B) $3x+8y\le40$ here C) $3x+8y\le120$ here D) $8x+3y\le120$ here. **Answer: C** — Total wood used cannot pass 120 kg.
67. At least 200 litres must be supplied by $x$ and $y$ litres. Constraint is? A) $x+y\ge200$ here B) $xy\ge200$ here C) $x-y\ge200$ here D) $x+y\le200$ here. **Answer: A** — Total supplied must reach 200.
68. Which is an objective function, not a constraint? A) $x\ge0$ as a limit B) $2x+y\le80$ as limit C) $Z=7x+9y$ to maximize D) $x+y\le50$ as a limit. **Answer: C** — Objective has no inequality limit.
69. Feasible region is found by? A) Drawing only one boundary B) Choosing the origin always C) Overlapping all constraint regions D) Adding all objective values. **Answer: C** — A point must satisfy every constraint.
70. Optimum of a linear objective is at? A) A corner of feasible region B) Origin of the graph always C) Middle of a boundary always D) Centre of feasible region. **Answer: A** — This is the corner point idea.
71. If constraints do not overlap, the problem has? A) Minimum at the origin B) No feasible solution at all C) Maximum at the origin D) Infinitely many optima. **Answer: B** — No point satisfies all constraints.
72. Constraint $x+y\le20$ at $(8,9)$ has slack? A) 0 units of slack left B) 3 units of slack left C) 17 units of slack left D) 20 units of slack left. **Answer: B** — $20-(8+9)=3$.
73. Maximize $Z=3x+2y$, $x\le4$, $y\le4$, $x+y\le6$, $x,y\ge0$. Maximum? A) 22 B) 20 C) 16 D) 18. **Answer: C** — Try corners: $(4,2)$ gives 16, $(2,4)$ gives 14.
74. Minimize $Z=2x+3y$, $x+y\ge5$, $x\ge1$, $y\ge1$. Minimum? A) 13 B) 11 C) 9 D) 7. **Answer: B** — Corners $(4,1)$ gives 11, $(1,4)$ gives 14.
75. A shop makes $x$ shirts at profit 100 and $y$ trousers at profit 150. If $x+y\le20$, best profit? A) 2,500 B) 2,750 C) 3,000 D) 3,250. **Answer: C** — Make all trousers: $20(150)=3000$ Birr.
76. Cost $Z=20x+30y$ with $x+y\ge10$, $x,y\ge0$. Minimum cost? A) 180 B) 200 C) 240 D) 220. **Answer: B** — Use only cheaper $x$: $10(20)=200$.
77. Slack in $2x+y\le30$ at $(10,5)$ is? A) 11 B) 7 C) 5 D) 9. **Answer: C** — $30-(20+5)=5$.
78. How many corners has region $x\ge0,y\ge0,x+y\le5,x\le3$? A) 2 B) 4 C) 5 D) 3. **Answer: B** — Corners $(0,0),(3,0),(3,2),(0,5)$.
79. Objective $Z=7x+4y$ at point $(3,6)$ gives $Z=$? A) 55 B) 45 C) 35 D) 25. **Answer: B** — $7(3)+4(6)=45$.
80. Objective $Z=12x+9y$ at point $(2,2)$ gives $Z=$? A) 32 B) 52 C) 62 D) 42. **Answer: D** — $12(2)+9(2)=42$.
81. Objective $Z=5x+11y$ at point $(4,3)$ gives $Z=$? A) 83 B) 63 C) 73 D) 53. **Answer: D** — $5(4)+11(3)=53$.
82. Objective $Z=20x+15y$ at point $(3,4)$ gives $Z=$? A) 110 B) 100 C) 120 D) 130. **Answer: C** — $20(3)+15(4)=120$.
83. Objective $Z=9x+6y$ at point $(8,5)$ gives $Z=$? A) 102 B) 112 C) 92 D) 82. **Answer: A** — $9(8)+6(5)=102$.
84. Objective $Z=14x+7y$ at point $(5,5)$ gives $Z=$? A) 125 B) 115 C) 95 D) 105. **Answer: D** — $14(5)+7(5)=105$.
85. Objective $Z=3x+18y$ at point $(6,2)$ gives $Z=$? A) 64 B) 84 C) 54 D) 74. **Answer: C** — $3(6)+18(2)=54$.
86. Objective $Z=25x+10y$ at point $(4,7)$ gives $Z=$? A) 160 B) 150 C) 170 D) 180. **Answer: C** — $25(4)+10(7)=170$.
87. Objective $Z=11x+13y$ at point $(3,3)$ gives $Z=$? A) 82 B) 72 C) 52 D) 62. **Answer: B** — $11(3)+13(3)=72$.
88. Objective $Z=16x+8y$ at point $(6,6)$ gives $Z=$? A) 164 B) 154 C) 144 D) 134. **Answer: C** — $16(6)+8(6)=144$.
89. With $x+y\le7$, $x,y\ge0$, maximize $Z=5x+3y$. Best value is? A) 45 B) 35 C) 40 D) 50. **Answer: B** — Corners $(7,0)$ and $(0,7)$ give 35 and 21.
90. With $x+y\le11$, $x,y\ge0$, maximize $Z=2x+4y$. Best value is? A) 44 B) 49 C) 34 D) 39. **Answer: A** — Corners $(11,0)$ and $(0,11)$ give 22 and 44.
91. With $x+y\le14$, $x,y\ge0$, maximize $Z=3x+3y$. Best value is? A) 37 B) 47 C) 42 D) 32. **Answer: C** — Corners $(14,0)$ and $(0,14)$ give 42 and 42.
92. With $x+y\le6$, $x,y\ge0$, maximize $Z=9x+4y$. Best value is? A) 59 B) 64 C) 49 D) 54. **Answer: D** — Corners $(6,0)$ and $(0,6)$ give 54 and 24.
93. With $x+y\le20$, $x,y\ge0$, maximize $Z=1x+2y$. Best value is? A) 55 B) 50 C) 40 D) 45. **Answer: C** — Corners $(20,0)$ and $(0,20)$ give 20 and 40.
94. With $x+y\le9$, $x,y\ge0$, maximize $Z=7x+7y$. Best value is? A) 53 B) 63 C) 68 D) 58. **Answer: B** — Corners $(9,0)$ and $(0,9)$ give 63 and 63.
95. With $x+y\ge5$, $x,y\ge0$, minimize $Z=7x+2y$. Best value is? A) 5 B) 0 C) 10 D) 15. **Answer: C** — Corners $(5,0)$ and $(0,5)$ give 35 and 10.
96. With $x+y\ge9$, $x,y\ge0$, minimize $Z=3x+8y$. Best value is? A) 22 B) 37 C) 27 D) 32. **Answer: C** — Corners $(9,0)$ and $(0,9)$ give 27 and 72.
97. With $x+y\ge12$, $x,y\ge0$, minimize $Z=4x+4y$. Best value is? A) 48 B) 63 C) 58 D) 53. **Answer: A** — Corners $(12,0)$ and $(0,12)$ give 48 and 48.
98. With $x+y\ge8$, $x,y\ge0$, minimize $Z=1x+9y$. Best value is? A) 13 B) -2 C) 8 D) 3. **Answer: C** — Corners $(8,0)$ and $(0,8)$ give 8 and 72.
99. With $x+y\ge15$, $x,y\ge0$, minimize $Z=2x+3y$. Best value is? A) 35 B) 30 C) 25 D) 20. **Answer: B** — Corners $(15,0)$ and $(0,15)$ give 30 and 45.
100. With $x+y\ge11$, $x,y\ge0$, minimize $Z=6x+5y$. Best value is? A) 60 B) 65 C) 50 D) 55. **Answer: D** — Corners $(11,0)$ and $(0,11)$ give 66 and 55.
101. With $0\le x\le7$ and $0\le y\le4$, maximize $Z=6x+9y$. Best value is? A) 78 B) 88 C) 98 D) 108. **Answer: A** — Take $x=7$, $y=4$.
102. With $0\le x\le3$ and $0\le y\le12$, maximize $Z=10x+5y$. Best value is? A) 70 B) 80 C) 90 D) 100. **Answer: C** — Take $x=3$, $y=12$.
103. With $0\le x\le9$ and $0\le y\le9$, maximize $Z=4x+4y$. Best value is? A) 52 B) 62 C) 72 D) 82. **Answer: C** — Take $x=9$, $y=9$.
104. With $0\le x\le12$ and $0\le y\le5$, maximize $Z=3x+11y$. Best value is? A) 101 B) 81 C) 111 D) 91. **Answer: D** — Take $x=12$, $y=5$.
105. With $0\le x\le8$ and $0\le y\le6$, maximize $Z=15x+10y$. Best value is? A) 190 B) 180 C) 200 D) 210. **Answer: B** — Take $x=8$, $y=6$.
106. With $0\le x\le5$ and $0\le y\le14$, maximize $Z=8x+6y$. Best value is? A) 124 B) 134 C) 104 D) 114. **Answer: A** — Take $x=5$, $y=14$.
107. Does $(7,3)$ belong to region $x+2y\le12$? A) Cannot test a single point B) Yes, point is inside region C) No, point is outside region D) Point is on boundary only. **Answer: C** — Substitute the point and check the inequality.
108. Does $(4,4)$ belong to region $x+2y\le12$? A) No, point is outside region B) Cannot test a single point C) Point is on boundary only D) Yes, point is inside region. **Answer: D** — Substitute the point and check the inequality.
109. Does $(0,9)$ belong to region $3x+y\ge8$? A) Yes, point is inside region B) Point is on boundary only C) Cannot test a single point D) No, point is outside region. **Answer: A** — Substitute the point and check the inequality.
110. Does $(2,1)$ belong to region $3x+y\ge8$? A) Point is on boundary only B) Yes, point is inside region C) No, point is outside region D) Cannot test a single point. **Answer: C** — Substitute the point and check the inequality.
111. Does $(9,2)$ belong to region $x-y\le6$? A) Point is on boundary only B) No, point is outside region C) Cannot test a single point D) Yes, point is inside region. **Answer: B** — Substitute the point and check the inequality.
112. Does $(8,3)$ belong to region $x-y\le6$? A) No, point is outside region B) Yes, point is inside region C) Point is on boundary only D) Cannot test a single point. **Answer: B** — Substitute the point and check the inequality.
113. Does $(5,5)$ belong to region $2x+2y<20$? A) Yes, point is inside region B) Point is on boundary only C) No, point is outside region D) Cannot test a single point. **Answer: C** — Substitute the point and check the inequality.
114. Does $(3,6)$ belong to region $2x+2y<20$? A) Point is on boundary only B) Yes, point is inside region C) Cannot test a single point D) No, point is outside region. **Answer: B** — Substitute the point and check the inequality.
115. Line $3x+1y=15$ crosses the x-axis at $x=$? A) 3 B) 5 C) 6 D) 4. **Answer: B** — Set $y=0$: $x=15/3$.
116. Line $3x+1y=15$ crosses the y-axis at $y=$? A) 16 B) 14 C) 15 D) 17. **Answer: C** — Set $x=0$: $y=15/1$.
117. Line $1x+4y=20$ crosses the x-axis at $x=$? A) 21 B) 20 C) 23 D) 22. **Answer: B** — Set $y=0$: $x=20/1$.
118. Line $1x+4y=20$ crosses the y-axis at $y=$? A) 3 B) 6 C) 5 D) 4. **Answer: C** — Set $x=0$: $y=20/4$.
119. Line $5x+2y=30$ crosses the x-axis at $x=$? A) 7 B) 5 C) 6 D) 4. **Answer: C** — Set $y=0$: $x=30/5$.
120. Line $5x+2y=30$ crosses the y-axis at $y=$? A) 17 B) 14 C) 16 D) 15. **Answer: D** — Set $x=0$: $y=30/2$.
121. A tailor makes shirts $x$ and dresses $y$, at most 50 items total. Constraint is? A) $x-y\le50$ items total B) $x+y\le50$ items total C) $x+y\ge50$ items total D) $xy\le50$ items total. **Answer: B** — Total items cannot pass 50.
122. Shirt profit 80 Birr, dress profit 200 Birr. Objective is? A) Maximize $Z=80x+200y$ B) Maximize $Z=280x+280y$ C) Maximize $Z=200x+80y$ D) Minimize $Z=80x+200y$. **Answer: A** — Maximize total profit.
123. Each shirt takes 1 hour, each dress 3 hours, 90 hours available. Constraint is? A) $x+3y\le90$ hours total B) $3x+y\le90$ hours total C) $x+y\le90$ hours total D) $x+3y\ge90$ hours total. **Answer: A** — Total hours cannot pass 90.
124. A diet needs at least 40 units of vitamin. Foods give 4 and 2 units. Constraint is? A) $x+y\ge40$ units total B) $4x+2y\le40$ units total C) $4x+2y\ge40$ units total D) $2x+4y\ge40$ units total. **Answer: C** — Vitamin total must reach 40.
125. Food costs are 30 and 20 Birr. Cheapest diet objective is? A) Minimize $Z=30x+20y$ B) Minimize $Z=50x+50y$ C) Minimize $Z=20x+30y$ D) Maximize $Z=30x+20y$. **Answer: A** — Minimize total cost.
126. Land is 80 hectares for crops $x$ and $y$. Constraint is? A) $x+y\le80$ hectares total B) $xy\le80$ hectares total C) $x+y\ge80$ hectares total D) $x-y\le80$ hectares total. **Answer: A** — Land used cannot pass 80.
127. At least twice as many chairs $x$ as tables $y$ are needed. Constraint is? A) $x\le2y$ chairs needed B) $x+y\ge2$ chairs needed C) $x\ge2y$ chairs needed D) $y\ge2x$ chairs needed. **Answer: C** — Chairs at least double tables.
128. Workers: at most 25 total, $x$ men and $y$ women. Constraint is? A) $xy\le25$ workers total B) $x+y\le25$ workers total C) $x+y\ge25$ workers total D) $x-y\le25$ workers total. **Answer: B** — Total workers capped at 25.
129. Machine A time: X uses 2 hours, Y uses 5 hours, limit 100. Constraint is? A) $x+y\le100$ hours total B) $2x+5y\le100$ hours total C) $2x+5y\ge100$ hours total D) $5x+2y\le100$ hours total. **Answer: B** — Machine time is limited.
130. Revenue per unit is 500 and 700 Birr. Objective is? A) Maximize $Z=500x+700y$ B) Maximize $Z=1200x+1200y$ C) Maximize $Z=700x+500y$ D) Minimize $Z=500x+700y$. **Answer: A** — Maximize total revenue.
131. At optimum, constraint $x+y\le30$ with point $(18,12)$ is? A) Violated, not allowed here B) Slack, partly unused here C) Binding, fully used up D) Redundant, never matters. **Answer: C** — 18+12=30, so it is tight.
132. Slack in $x+2y\le40$ at $(10,10)$ is? A) 30 units still unused B) 40 units still unused C) 0 units still unused D) 10 units still unused. **Answer: D** — $40-(10+20)=10$.
133. Region $x\ge10$, $x\le4$ is? A) Empty, no feasible point B) Unbounded to the right C) A triangle with corners D) A single point only here. **Answer: A** — No x can be both at least 10 and at most 4.
134. Maximizing $Z=x+y$ with $x,y\ge0$ only gives? A) No maximum, unbounded above B) Maximum at origin point C) Maximum at (1,1) point D) Maximum value of one. **Answer: A** — x and y can grow forever.
135. Minimizing $Z=5x+5y$ with $x+y\ge8$, $x,y\ge0$ gives? A) No minimum value exists B) 80 at point (8,8) C) 40 at any point on line D) 0 at the origin point. **Answer: C** — On $x+y=8$, $Z=5(8)=40$.
136. If two corners give same best $Z$, then? A) Problem has no solution B) Objective must be wrong C) Only origin is also best D) Edge between them is also best. **Answer: D** — Whole edge gives same value.
137. Redundant constraint example with $x+y\le6$ present is? A) $x+y\le20$ is redundant B) $x\ge0$ is redundant C) $y\ge0$ is redundant D) $x+y\le3$ is redundant. **Answer: A** — Limit 6 is tighter than 20.
138. Test point $(0,0)$ cannot be used when? A) Objective is to maximize B) Inequality is less than C) Region is in first quadrant D) Boundary passes through origin. **Answer: D** — Origin gives no side information then.
139. Corner points are found by? A) Intersecting boundary lines B) Shading the whole plane C) Reading objective coefficients D) Averaging all feasible points. **Answer: A** — Vertices are line intersections.
140. Feasible point must satisfy? A) Only the objective function B) Every constraint at once C) No constraint at all D) At least one constraint. **Answer: B** — All limits must hold together.
141. Maximize $Z=4x+3y$ with $x+y\le10$, $x\le6$, $x,y\ge0$. Maximum is? A) 40 B) 36 C) 38 D) 34. **Answer: D** — Corners $(6,4)$ gives 34, $(0,10)$ gives 30, $(6,0)$ gives 24.
142. Maximize $Z=3x+5y$ with $x+y\le12$, $y\le7$, $x,y\ge0$. Maximum is? A) 55 B) 50 C) 45 D) 40. **Answer: B** — Corner $(5,7)$ gives $15+35=50$.
143. Minimize $Z=6x+4y$ with $x+y\ge9$, $x\ge2$, $y\ge0$. Minimum is? A) 44 B) 32 C) 36 D) 40. **Answer: D** — Best corner is $(2,7)$: $12+28=40$, beating $(9,0)$ at 54.
144. Maximize $Z=10x+6y$ with $2x+y\le20$, $x,y\ge0$. Maximum is? A) 140 B) 120 C) 130 D) 110. **Answer: B** — Corners $(10,0)$ gives 100 and $(0,20)$ gives 120, so maximum is 120.
145. Minimize $Z=8x+3y$ with $x+2y\ge12$, $x,y\ge0$. Minimum is? A) 24 B) 27 C) 18 D) 21. **Answer: C** — Corners $(12,0)$ gives 96, $(0,6)$ gives 18.
146. Maximize $Z=7x+7y$ with $x+2y\le14$, $2x+y\le14$, $x,y\ge0$. Maximum is? A) 98 at point (7, 7) here B) 70 at point (5, 5) here C) 84 at point (6, 6) here D) 196/3 at point (14/3, 14/3). **Answer: D** — Lines meet at $x=y=14/3$, so $Z=7(28/3)=196/3$.
147. Minimize $Z=5x+9y$ with $x+y\ge10$, $y\ge3$, $x\ge0$. Minimum is? A) 57 B) 67 C) 52 D) 62. **Answer: D** — Corner $(7,3)$ gives $35+27=62$; $(0,10)$ gives 90.
148. Maximize $Z=12x+8y$ with $x+y\le15$, $x\le10$, $x,y\ge0$. Maximum is? A) 170 B) 160 C) 180 D) 150. **Answer: B** — Corner $(10,5)$ gives $120+40=160$.
149. Minimize $Z=4x+7y$ with $2x+y\ge10$, $x,y\ge0$. Minimum is? A) 28 B) 32 C) 24 D) 20. **Answer: D** — Corners $(5,0)$ gives 20, $(0,10)$ gives 70.
150. Maximize $Z=9x+4y$ with $x+3y\le18$, $x,y\ge0$. Maximum is? A) 162 B) 152 C) 172 D) 142. **Answer: A** — Corners $(18,0)$ gives 162, $(0,6)$ gives 24.

### Expansion Flashcards — Unit 5: Mathematical Applications in Business (16-100)
16. Q: Buy for 600 Birr, sell for 750 Birr. Profit and profit percent? A: Profit 150 Birr; $150/600\times100=25\%$.
17. Q: Buy for 1,200 Birr, sell for 900 Birr. Loss and loss percent? A: Loss 300 Birr; $300/1200\times100=25\%$.
18. Q: Marked price 2,500 Birr, discount 20%. Selling price? A: 2,000 Birr; discount is 500 Birr.
19. Q: Selling price 1,800 Birr after 10% discount. Marked price? A: 2,000 Birr, since 1,800 is 90% of marked price.
20. Q: Cost 800 Birr, profit 25% wanted. Selling price? A: 1,000 Birr; add 200 Birr profit.
21. Q: Sell 40 items at 75 Birr each. Revenue? A: 3,000 Birr, from $40\times75$.
22. Q: Fixed cost 10,000 Birr, variable cost 40 Birr per unit. Total cost for 100 units? A: 14,000 Birr; $10000+40(100)$.
23. Q: Price 120 Birr, variable cost 70 Birr. Contribution per unit? A: 50 Birr toward fixed cost and profit.
24. Q: Fixed cost 6,000 Birr, contribution 60 Birr per unit. Break-even units? A: 100 units, from $6000/60$.
25. Q: Revenue 50,000 Birr, total cost 42,000 Birr. Profit? A: 8,000 Birr.
26. Q: What is markup? A: Amount added to cost price to get selling price.
27. Q: Discount percent is calculated on which price? A: Marked price.
28. Q: Profit percent is calculated on which price? A: Cost price, in these school problems.
29. Q: If selling price equals cost price, what is profit? A: Zero; this is break-even on that item.
30. Q: A trader buys 10 kg at 90 Birr per kg and sells all at 120 Birr per kg. Profit? A: 300 Birr; cost 900, revenue 1,200.
31. Q: Simple interest on 8,000 Birr at 10% for 3 years? A: 2,400 Birr, from $8000(0.10)(3)$.
32. Q: Amount after simple interest: 5,000 Birr at 8% for 2 years? A: 5,800 Birr; interest is 800 Birr.
33. Q: Compound amount: 10,000 Birr at 10% for 3 years? A: 13,310 Birr, from $10000(1.10)^3$.
34. Q: Compound interest on 20,000 Birr at 5% for 2 years? A: 2,050 Birr; amount is 22,050 Birr.
35. Q: Present value of 11,000 Birr due in 1 year at 10%? A: 10,000 Birr, from $11000/1.10$.
36. Q: Future value of 4,000 Birr at 10% compound for 2 years? A: 4,840 Birr, from $4000(1.21)$.
37. Q: Why is compound interest more than simple after year 1? A: Interest also earns interest.
38. Q: Rate 12% per year as a decimal is? A: 0.12.
39. Q: Time 6 months in years for interest formula is? A: 0.5 year.
40. Q: Principal is 15,000 Birr, amount is 18,000 Birr. Interest earned? A: 3,000 Birr.
41. Q: Simple interest formula $I=Prt$: what does $t$ mean? A: Time in years.
42. Q: Money today is worth more than same money later. Why? A: It can earn interest and prices may rise.
43. Q: Compounded twice a year means $m$ equals? A: 2.
44. Q: Amount formula when interest compounds $m$ times a year? A: $A=P(1+r/m)^{mt}$.
45. Q: If $r=0$, future value equals what? A: Present value; no interest is earned.
46. Q: Save 1,000 Birr at end of each year for 3 years at 10%. Annuity future value? A: 3,310 Birr, from $1000[(1.1^3-1)/0.1]$.
47. Q: Save 500 Birr yearly for 2 years at 10%. Future value? A: 1,050 Birr.
48. Q: What is an annuity in this topic? A: Equal payments made at regular times.
49. Q: Invest 10,000 Birr and gain 1,500 Birr. Return percent? A: 15%.
50. Q: Invest 8,000 Birr, value falls to 7,200 Birr. Loss percent? A: 10%; loss 800 Birr on 8,000.
51. Q: Borrow 30,000 Birr at 10% simple for 2 years. Total repaid? A: 36,000 Birr; interest 6,000 Birr.
52. Q: Borrow 12,000 Birr, repay 13,200 Birr in 1 year. Interest rate? A: 10%, since interest 1,200 is 10% of 12,000.
53. Q: Loan 24,000 Birr repaid in 12 equal monthly payments with no interest. Monthly payment? A: 2,000 Birr.
54. Q: Why does a longer loan usually cost more interest? A: Interest is charged for more time.
55. Q: What is risk in investing? A: Chance that return is lower than hoped, or money is lost.
56. Q: Higher expected return usually comes with what? A: Higher risk.
57. Q: Saving regularly helps reach a goal how? A: Small deposits plus interest build up over time.
58. Q: If you deposit at start instead of end of period, future value is? A: Higher, because money earns interest longer.
59. Q: Monthly rate from 12% yearly nominal rate is about? A: 1% per month, from $12\%/12$.
60. Q: What does PMT mean in annuity formula? A: The equal payment made each period.
61. Q: Price 3,000 Birr plus 15% VAT. Total price? A: 3,450 Birr; VAT is 450 Birr.
62. Q: VAT amount on 6,000 Birr at 15%? A: 900 Birr.
63. Q: Price including 15% VAT is 2,300 Birr. Price before VAT? A: 2,000 Birr, from $2300/1.15$.
64. Q: Income 40,000 Birr, flat tax 15%. Tax and take-home pay? A: Tax 6,000 Birr; take-home 34,000 Birr.
65. Q: Tax is 5,000 Birr on income 25,000 Birr. Tax rate? A: 20%.
66. Q: What is progressive income tax? A: Higher parts of income are taxed at higher rates.
67. Q: After-tax income formula? A: Income minus tax.
68. Q: What does VAT stand for? A: Value Added Tax.
69. Q: Why does government collect tax? A: To pay for public services like roads, schools, and health.
70. Q: Taxable income is 18,000 Birr after allowances, rate 10%. Tax? A: 1,800 Birr.
71. Q: Gross pay 20,000 Birr, deductions 3,000 Birr. Net pay? A: 17,000 Birr.
72. Q: A 15% VAT on 100 Birr item adds how much? A: 15 Birr.
73. Q: If tax rate rises, after-tax income does what, income fixed? A: It falls.
74. Q: What is a tax bracket? A: A range of income taxed at one rate.
75. Q: Shop price tag already includes VAT. To find VAT part, divide by what at 15%? A: Divide total by 1.15 to get price before VAT, then subtract.
76. Q: Commission is 5% on sales of 80,000 Birr. Commission earned? A: 4,000 Birr.
77. Q: Wage is 200 Birr per hour for 35 hours. Gross wage? A: 7,000 Birr.
78. Q: Overtime pays 1.5 times 200 Birr per hour. Overtime hourly rate? A: 300 Birr.
79. Q: Exchange idea: if 1 dollar buys 120 Birr, 50 dollars buys how many Birr? A: 6,000 Birr, at that stated rate.
80. Q: Price rises from 100 to 115 Birr. Percent increase? A: 15%.
81. Q: Price falls from 200 to 160 Birr. Percent decrease? A: 20%.
82. Q: A budget has income 10,000 Birr and spending 8,500 Birr. Saving? A: 1,500 Birr.
83. Q: Rent is 3,000 Birr from income 12,000 Birr. Rent is what percent of income? A: 25%.
84. Q: Depreciation idea: value falls each year. Is that profit or loss of value? A: Loss of value over time.
85. Q: Break-even point is where profit equals what? A: Zero.
86. Q: Buy 20 pens at 30 Birr each, sell each at 45 Birr. Total profit? A: 300 Birr; cost 600, revenue 900.
87. Q: A shirt marked 1,500 Birr is sold at 20% discount. Discount amount? A: 300 Birr.
88. Q: Cost 2,400 Birr, selling price 3,000 Birr. Markup amount? A: 600 Birr.
89. Q: Simple interest on 12,000 Birr at 6% for 6 months? A: 360 Birr; time is 0.5 year.
90. Q: Compound amount of 5,000 Birr at 20% for 2 years? A: 7,200 Birr, from $5000(1.2)^2$.
91. Q: Present value of 12,100 Birr in 2 years at 10%? A: 10,000 Birr.
92. Q: Save 2,000 Birr yearly for 2 years at 5%. Annuity future value? A: 4,100 Birr, from $2000[(1.05^2-1)/0.05]$.
93. Q: Borrow 50,000 Birr at 8% simple for 3 years. Interest? A: 12,000 Birr.
94. Q: VAT at 15% on 8,000 Birr is how much? A: 1,200 Birr.
95. Q: Income tax: first 10,000 Birr at 10%, rest of 30,000 Birr at 20%. Tax? A: 5,000 Birr; $1000+4000$.
96. Q: Fixed cost 20,000 Birr, contribution 250 Birr per unit. Break-even units? A: 80 units.
97. Q: Revenue per unit 300 Birr, variable cost 180 Birr. Contribution? A: 120 Birr per unit.
98. Q: Commission 6% on 150,000 Birr sales? A: 9,000 Birr.
99. Q: Price after 10% increase on 2,000 Birr? A: 2,200 Birr.
100. Q: Net pay if gross is 25,000 Birr and tax is 4,000 Birr? A: 21,000 Birr.

### Expansion MCQs — Unit 5: Mathematical Applications in Business (16-150)
16. Buy for 400 Birr, sell for 500 Birr. Profit percent is? A) 25% B) 30% C) 35% D) 20%. **Answer: A** — Profit 100 on cost 400.
17. Buy for 800 Birr, sell for 1,000 Birr. Profit percent is? A) 30% B) 40% C) 35% D) 25%. **Answer: D** — Profit 200 on cost 800.
18. Buy for 1,500 Birr, sell for 1,800 Birr. Profit percent is? A) 10% B) 20% C) 25% D) 15%. **Answer: B** — Profit 300 on cost 1,500.
19. Buy for 2,000 Birr, sell for 2,300 Birr. Profit percent is? A) 10% B) 20% C) 15% D) 5%. **Answer: C** — Profit 300 on cost 2,000.
20. Buy for 1,000 Birr, sell for 800 Birr. Loss percent is? A) 25% B) 15% C) 20% D) 30%. **Answer: C** — Loss 200 on cost 1,000.
21. Buy for 600 Birr, sell for 450 Birr. Loss percent is? A) 25% B) 40% C) 35% D) 30%. **Answer: A** — Loss 150 on cost 600.
22. Buy for 2,500 Birr, sell for 2,000 Birr. Loss percent is? A) 10% B) 20% C) 25% D) 15%. **Answer: B** — Loss 500 on cost 2,500.
23. Marked price 3,000 Birr with 10% discount. Selling price is? A) 2,700 B) 2,500 C) 2,800 D) 2,600. **Answer: A** — Pay 90% of 3,000 Birr.
24. Marked price 4,500 Birr with 20% discount. Selling price is? A) 3,700 B) 3,500 C) 3,600 D) 3,800. **Answer: C** — Pay 80% of 4,500 Birr.
25. Marked price 1,200 Birr with 25% discount. Selling price is? A) 1,100 B) 1,000 C) 900 D) 1,200. **Answer: C** — Pay 75% of 1,200 Birr.
26. Marked price 8,000 Birr with 15% discount. Selling price is? A) 6,700 B) 6,600 C) 6,900 D) 6,800. **Answer: D** — Pay 85% of 8,000 Birr.
27. After 10% discount, price paid is 1,800 Birr. Marked price was? A) 2,000 B) 1,900 C) 1,800 D) 2,100. **Answer: A** — 1,800 is 90% of marked price.
28. After 20% discount, price paid is 2,400 Birr. Marked price was? A) 3,200 B) 2,900 C) 3,100 D) 3,000. **Answer: D** — 2,400 is 80% of marked price.
29. After 25% discount, price paid is 900 Birr. Marked price was? A) 1,300 B) 1,400 C) 1,500 D) 1,200. **Answer: D** — 900 is 75% of marked price.
30. Cost 500 Birr, want 20% profit. Selling price should be? A) 500 B) 650 C) 550 D) 600. **Answer: D** — Add 20% of cost.
31. Cost 1,200 Birr, want 25% profit. Selling price should be? A) 1,400 B) 1,500 C) 1,550 D) 1,450. **Answer: B** — Add 25% of cost.
32. Cost 3,000 Birr, want 10% profit. Selling price should be? A) 3,250 B) 3,400 C) 3,350 D) 3,300. **Answer: D** — Add 10% of cost.
33. Sell 60 items at 90 Birr each. Revenue is? A) 5,900 B) 5,650 C) 6,150 D) 5,400. **Answer: D** — $60\times90$ Birr.
34. Sell 125 items at 80 Birr each. Revenue is? A) 9,500 B) 9,750 C) 10,250 D) 10,000. **Answer: D** — $125\times80$ Birr.
35. Sell 45 items at 200 Birr each. Revenue is? A) 9,250 B) 9,000 C) 8,500 D) 8,750. **Answer: B** — $45\times200$ Birr.
36. Fixed cost 8,000 Birr, variable cost 30 Birr per unit, 200 units. Total cost is? A) 14,000 B) 15,000 C) 14,500 D) 13,500. **Answer: A** — $8,000+30(200)$ Birr.
37. Fixed cost 15,000 Birr, variable cost 50 Birr per unit, 100 units. Total cost is? A) 20,500 B) 20,000 C) 21,000 D) 21,500. **Answer: B** — $15,000+50(100)$ Birr.
38. Fixed cost 5,000 Birr, variable cost 25 Birr per unit, 120 units. Total cost is? A) 7,000 B) 8,000 C) 7,500 D) 8,500. **Answer: B** — $5,000+25(120)$ Birr.
39. Fixed cost 9,000 Birr, price 100 Birr, variable cost 40 Birr. Break-even units? A) 140 B) 130 C) 150 D) 160. **Answer: C** — Contribution 60 Birr; $9,000/60=150$.
40. Fixed cost 12,000 Birr, price 90 Birr, variable cost 30 Birr. Break-even units? A) 190 B) 210 C) 200 D) 220. **Answer: C** — Contribution 60 Birr; $12,000/60=200$.
41. Fixed cost 7,000 Birr, price 80 Birr, variable cost 45 Birr. Break-even units? A) 210 B) 230 C) 200 D) 220. **Answer: C** — Contribution 35 Birr; $7,000/35=200$.
42. Simple interest on 6,000 Birr at 10% for 3 years is? A) 1,800 B) 1,700 C) 1,900 D) 1,600. **Answer: A** — $6,000(0.1)(3)$ Birr.
43. Simple interest on 15,000 Birr at 8% for 2 years is? A) 2,400 B) 2,500 C) 2,200 D) 2,300. **Answer: A** — $15,000(0.08)(2)$ Birr.
44. Simple interest on 25,000 Birr at 12% for 1 years is? A) 3,000 B) 2,900 C) 3,200 D) 3,100. **Answer: A** — $25,000(0.12)(1)$ Birr.
45. Simple interest on 9,000 Birr at 5% for 4 years is? A) 2,100 B) 1,900 C) 1,800 D) 2,000. **Answer: C** — $9,000(0.05)(4)$ Birr.
46. Amount with simple interest: 7,000 Birr at 10% for 2 years? A) 8,650 B) 8,150 C) 7,900 D) 8,400. **Answer: D** — Add simple interest to principal.
47. Amount with simple interest: 12,000 Birr at 5% for 3 years? A) 13,800 B) 13,550 C) 14,050 D) 13,300. **Answer: A** — Add simple interest to principal.
48. Amount with simple interest: 20,000 Birr at 10% for 1 years? A) 21,750 B) 22,250 C) 22,000 D) 22,500. **Answer: C** — Add simple interest to principal.
49. Compound amount of 10,000 Birr at 10% for 3 years is? A) 14,060 B) 13,810 C) 13,560 D) 13,310. **Answer: D** — $10,000(1.10)^3$ Birr.
50. Compound amount of 5,000 Birr at 20% for 2 years is? A) 7,200 B) 7,450 C) 6,950 D) 6,700. **Answer: A** — $5,000(1.20)^2$ Birr.
51. Compound amount of 20,000 Birr at 5% for 2 years is? A) 22,050 B) 22,300 C) 21,800 D) 21,550. **Answer: A** — $20,000(1.05)^2$ Birr.
52. Compound amount of 8,000 Birr at 10% for 2 years is? A) 9,680 B) 9,430 C) 9,930 D) 10,180. **Answer: A** — $8,000(1.10)^2$ Birr.
53. Present value of 13,310 Birr due in 3 years at 10% compound is? A) 10,500 B) 10,000 C) 10,750 D) 10,250. **Answer: B** — Divide by $(1.10)^3$.
54. Present value of 12,100 Birr due in 2 years at 10% compound is? A) 9,750 B) 10,000 C) 9,500 D) 10,250. **Answer: B** — Divide by $(1.10)^2$.
55. Present value of 11,025 Birr due in 2 years at 5% compound is? A) 10,250 B) 10,000 C) 9,750 D) 9,500. **Answer: B** — Divide by $(1.05)^2$.
56. Save 2,000 Birr at end of each year for 2 years at 10%. Future value is? A) 4,700 B) 4,450 C) 4,200 D) 3,950. **Answer: C** — Use annuity formula $PMT[(1+r)^n-1]/r$.
57. Save 1,000 Birr at end of each year for 3 years at 10%. Future value is? A) 3,810 B) 3,560 C) 4,060 D) 3,310. **Answer: D** — Use annuity formula $PMT[(1+r)^n-1]/r$.
58. Save 5,000 Birr at end of each year for 2 years at 10%. Future value is? A) 10,750 B) 10,250 C) 10,000 D) 10,500. **Answer: D** — Use annuity formula $PMT[(1+r)^n-1]/r$.
59. Invest 5,000 Birr and gain 750 Birr. Return percent is? A) 5% B) 10% C) 20% D) 15%. **Answer: D** — $750/5,000\times100$.
60. Invest 12,000 Birr and gain 1,800 Birr. Return percent is? A) 20% B) 15% C) 10% D) 25%. **Answer: B** — $1,800/12,000\times100$.
61. Invest 40,000 Birr and gain 4,000 Birr. Return percent is? A) 15% B) 25% C) 10% D) 20%. **Answer: C** — $4,000/40,000\times100$.
62. Borrow 40,000 Birr at 10% simple for 2 years. Total repaid is? A) 47,000 B) 46,000 C) 48,000 D) 49,000. **Answer: C** — Principal plus simple interest.
63. Borrow 15,000 Birr at 12% simple for 1 years. Total repaid is? A) 17,800 B) 15,800 C) 16,800 D) 14,800. **Answer: C** — Principal plus simple interest.
64. Borrow 60,000 Birr at 5% simple for 3 years. Total repaid is? A) 68,000 B) 69,000 C) 71,000 D) 70,000. **Answer: B** — Principal plus simple interest.
65. Price 2,000 Birr plus 15% VAT. Total to pay is? A) 2,500 B) 2,300 C) 2,400 D) 2,600. **Answer: B** — Multiply by 1.15; VAT is 300 Birr.
66. Price 5,000 Birr plus 15% VAT. Total to pay is? A) 5,550 B) 5,850 C) 5,750 D) 5,650. **Answer: C** — Multiply by 1.15; VAT is 750 Birr.
67. Price 10,000 Birr plus 15% VAT. Total to pay is? A) 11,400 B) 11,500 C) 11,600 D) 11,300. **Answer: B** — Multiply by 1.15; VAT is 1,500 Birr.
68. Price 800 Birr plus 15% VAT. Total to pay is? A) 1,020 B) 1,120 C) 920 D) 820. **Answer: C** — Multiply by 1.15; VAT is 120 Birr.
69. Total including 15% VAT is 3,450 Birr. Price before VAT is? A) 3,500 B) 3,750 C) 3,250 D) 3,000. **Answer: D** — $3,450/1.15$.
70. Total including 15% VAT is 5,750 Birr. Price before VAT is? A) 5,000 B) 4,750 C) 5,250 D) 4,500. **Answer: A** — $5,750/1.15$.
71. Total including 15% VAT is 11,500 Birr. Price before VAT is? A) 9,750 B) 10,000 C) 10,250 D) 9,500. **Answer: B** — $11,500/1.15$.
72. Income 50,000 Birr, flat tax 20%. Take-home pay is? A) 40,000 B) 41,000 C) 39,000 D) 42,000. **Answer: A** — Keep 80% of income.
73. Income 36,000 Birr, flat tax 15%. Take-home pay is? A) 33,600 B) 31,600 C) 32,600 D) 30,600. **Answer: D** — Keep 85% of income.
74. Income 24,000 Birr, flat tax 10%. Take-home pay is? A) 20,600 B) 21,600 C) 19,600 D) 22,600. **Answer: B** — Keep 90% of income.
75. Profit percent in school problems is based on? A) Discount on the item B) Marked price of the item C) Cost price of the item D) Selling price of the item. **Answer: C** — Profit is compared with cost.
76. Discount percent is based on? A) Marked price of the item B) Cost price of the item C) Selling price of the item D) Profit on the item. **Answer: A** — Discount comes off marked price.
77. Compound interest grows faster than simple because? A) Principal changes each year B) Time is counted twice C) Interest earns interest too D) Rate rises every year. **Answer: C** — Past interest joins the principal.
78. Present value is smaller than future value when rate is? A) Positive, above zero rate B) Exactly zero percent rate C) Negative, below zero rate D) Equal to the time period. **Answer: A** — Discounting shrinks a future amount.
79. Break-even means? A) Revenue is zero always B) Cost is zero always C) Profit is at maximum D) Revenue equals total cost. **Answer: D** — Profit is exactly zero there.
80. Progressive tax means? A) Tax only on goods sold B) Everyone pays same amount C) Higher income, lower rates D) Higher income, higher rates. **Answer: D** — Rates rise in brackets.
81. An annuity is? A) Equal regular payments made B) One single payment only C) Interest with no payments D) A tax on yearly income. **Answer: A** — Payments are equal and regular.
82. Higher investment return usually means? A) Higher risk is taken too B) Guaranteed profit always C) Lower risk is taken too D) No risk is taken at all. **Answer: A** — Return and risk move together.
83. Commission 8% on sales of 50,000 Birr is? A) 4,000 B) 3,500 C) 4,250 D) 3,750. **Answer: A** — $0.08(50000)=4000$ Birr.
84. Wage 250 Birr per hour for 32 hours is? A) 8,500 B) 7,500 C) 8,000 D) 9,000. **Answer: C** — $250(32)=8000$ Birr.
85. Price rises from 80 to 100 Birr. Percent increase? A) 30% B) 25% C) 35% D) 40%. **Answer: B** — Rise 20 on 80 is 25%.
86. Price falls from 500 to 400 Birr. Percent decrease? A) 10% B) 15% C) 20% D) 25%. **Answer: C** — Fall 100 on 500 is 20%.
87. Income 15,000 Birr, spending 11,250 Birr. Saving is? A) 4,000 B) 3,250 C) 3,750 D) 3,500. **Answer: C** — $15000-11250=3750$ Birr.
88. Rent 4,500 Birr from income 15,000 Birr is what percent? A) 35% B) 30% C) 40% D) 25%. **Answer: B** — $4500/15000=30\%$.
89. Cost price 250 Birr, selling price 300 Birr. Profit percent is? A) 30% B) 25% C) 35% D) 20%. **Answer: D** — Profit 50 divided by cost 250.
90. Cost price 900 Birr, selling price 1,170 Birr. Profit percent is? A) 20% B) 25% C) 30% D) 35%. **Answer: C** — Profit 270 divided by cost 900.
91. Cost price 4,000 Birr, selling price 4,600 Birr. Profit percent is? A) 15% B) 20% C) 5% D) 10%. **Answer: A** — Profit 600 divided by cost 4,000.
92. Cost price 750 Birr, selling price 900 Birr. Profit percent is? A) 20% B) 15% C) 25% D) 30%. **Answer: A** — Profit 150 divided by cost 750.
93. Marked 2,000 Birr, sold for 1,700 Birr. Discount percent is? A) 25% B) 15% C) 30% D) 20%. **Answer: B** — Discount 300 on marked price.
94. Marked 5,000 Birr, sold for 4,000 Birr. Discount percent is? A) 15% B) 20% C) 10% D) 25%. **Answer: B** — Discount 1,000 on marked price.
95. Marked 1,600 Birr, sold for 1,200 Birr. Discount percent is? A) 30% B) 15% C) 20% D) 25%. **Answer: D** — Discount 400 on marked price.
96. Markup of 25% on cost 800 Birr gives selling price? A) 1,100 B) 950 C) 1,000 D) 1,050. **Answer: C** — Add 25% of 800 Birr.
97. Markup of 15% on cost 2,000 Birr gives selling price? A) 2,450 B) 2,300 C) 2,350 D) 2,400. **Answer: B** — Add 15% of 2,000 Birr.
98. Markup of 50% on cost 600 Birr gives selling price? A) 900 B) 800 C) 950 D) 850. **Answer: A** — Add 50% of 600 Birr.
99. Buy 30 items at 40 Birr, sell each at 55 Birr. Total profit is? A) 450 B) 250 C) 350 D) 550. **Answer: A** — Profit per item 15 Birr times 30.
100. Buy 50 items at 120 Birr, sell each at 150 Birr. Total profit is? A) 1,400 B) 1,700 C) 1,600 D) 1,500. **Answer: D** — Profit per item 30 Birr times 50.
101. Simple interest on 10,000 Birr at 12% for 6 months is? A) 900 B) 800 C) 700 D) 600. **Answer: D** — Time is 6/12 year in $I=Prt$.
102. Simple interest on 20,000 Birr at 10% for 3 months is? A) 500 B) 300 C) 600 D) 400. **Answer: A** — Time is 3/12 year in $I=Prt$.
103. Simple interest on 8,000 Birr at 15% for 4 months is? A) 500 B) 400 C) 300 D) 200. **Answer: B** — Time is 4/12 year in $I=Prt$.
104. Compound amount: 15,000 Birr at 10% yearly for 2 years? A) 19,150 B) 17,650 C) 18,650 D) 18,150. **Answer: D** — $15,000(1.10)^2$ Birr.
105. Compound amount: 4,000 Birr at 25% yearly for 2 years? A) 7,250 B) 7,750 C) 6,250 D) 6,750. **Answer: C** — $4,000(1.25)^2$ Birr.
106. Compound amount: 30,000 Birr at 10% yearly for 3 years? A) 39,430 B) 39,930 C) 38,930 D) 40,430. **Answer: B** — $30,000(1.10)^3$ Birr.
107. Compound amount: 6,000 Birr at 20% yearly for 3 years? A) 9,368 B) 10,868 C) 10,368 D) 9,868. **Answer: C** — $6,000(1.20)^3$ Birr.
108. Compound interest earned on 10,000 Birr at 10% for 2 years is? A) 2,600 B) 1,850 C) 2,350 D) 2,100. **Answer: D** — Amount minus principal.
109. Compound interest earned on 20,000 Birr at 5% for 2 years is? A) 2,050 B) 2,550 C) 2,300 D) 2,800. **Answer: A** — Amount minus principal.
110. How much must be deposited now at 10% compound to reach 24,200 Birr in 2 years? A) 20,000 B) 19,500 C) 20,500 D) 19,000. **Answer: A** — Discount 24,200 Birr back 2 years.
111. How much must be deposited now at 20% compound to reach 14,400 Birr in 2 years? A) 9,000 B) 10,000 C) 9,500 D) 10,500. **Answer: B** — Discount 14,400 Birr back 2 years.
112. How much must be deposited now at 5% compound to reach 11,025 Birr in 2 years? A) 9,500 B) 10,500 C) 11,000 D) 10,000. **Answer: D** — Discount 11,025 Birr back 2 years.
113. Deposit 3,000 Birr at each year end for 2 years at 10%. Final amount is? A) 6,300 B) 7,050 C) 6,800 D) 6,550. **Answer: A** — Use the annuity future value formula.
114. Deposit 1,500 Birr at each year end for 3 years at 10%. Final amount is? A) 4,715 B) 4,465 C) 4,965 D) 5,215. **Answer: C** — Use the annuity future value formula.
115. Deposit 4,000 Birr at each year end for 2 years at 5%. Final amount is? A) 8,450 B) 7,950 C) 7,700 D) 8,200. **Answer: D** — Use the annuity future value formula.
116. Borrow 20,000 Birr, repay 24,000 Birr after 2 year(s) simple interest. Yearly rate is? A) 10% B) 15% C) 5% D) 20%. **Answer: A** — Interest 4,000 Birr over 2 year(s).
117. Borrow 30,000 Birr, repay 34,500 Birr after 1 year(s) simple interest. Yearly rate is? A) 20% B) 30% C) 25% D) 15%. **Answer: D** — Interest 4,500 Birr over 1 year(s).
118. VAT at 15% on a price of 12,000 Birr is? A) 2,050 B) 1,300 C) 1,800 D) 1,550. **Answer: C** — $0.15\times12,000$ Birr.
119. VAT at 15% on a price of 4,000 Birr is? A) 600 B) 350 C) 850 D) 100. **Answer: A** — $0.15\times4,000$ Birr.
120. VAT at 15% on a price of 20,000 Birr is? A) 2,750 B) 3,000 C) 3,500 D) 3,250. **Answer: B** — $0.15\times20,000$ Birr.
121. Price including 15% VAT is 6,900 Birr. VAT part inside it is? A) 900 B) 1,200 C) 1,000 D) 1,100. **Answer: A** — Before VAT is 6,000 Birr; subtract from total.
122. Price including 15% VAT is 9,200 Birr. VAT part inside it is? A) 1,100 B) 1,000 C) 1,300 D) 1,200. **Answer: D** — Before VAT is 8,000 Birr; subtract from total.
123. Price including 15% VAT is 2,300 Birr. VAT part inside it is? A) 300 B) 100 C) 200 D) 400. **Answer: A** — Before VAT is 2,000 Birr; subtract from total.
124. Tax: first 20,000 Birr at 10%, next 20,000 Birr at 20%. Tax on 40,000 Birr income? A) 7,000 B) 5,500 C) 6,000 D) 6,500. **Answer: C** — $2000+4000=6000$ Birr.
125. Tax: first 10,000 Birr free, rest at 15%. Tax on 30,000 Birr income? A) 3,000 B) 4,500 C) 3,500 D) 4,000. **Answer: A** — 15% of 20,000 Birr is 3,000 Birr.
126. Gross pay 32,000 Birr, tax 20%. Net pay? A) 24,600 B) 26,100 C) 25,600 D) 25,100. **Answer: C** — Keep 80% of 32,000 Birr.
127. After 10% tax, take-home is 27,000 Birr. Income before tax? A) 29,000 B) 30,000 C) 30,500 D) 29,500. **Answer: B** — 27,000 is 90% of 30,000 Birr.
128. Fixed cost 24,000 Birr, selling price 200 Birr, variable cost 80 Birr. Break-even quantity is? A) 210 B) 220 C) 190 D) 200. **Answer: D** — Contribution 120 Birr per unit.
129. Fixed cost 18,000 Birr, selling price 150 Birr, variable cost 90 Birr. Break-even quantity is? A) 330 B) 300 C) 320 D) 310. **Answer: B** — Contribution 60 Birr per unit.
130. Fixed cost 30,000 Birr, selling price 250 Birr, variable cost 100 Birr. Break-even quantity is? A) 180 B) 200 C) 210 D) 190. **Answer: B** — Contribution 150 Birr per unit.
131. Fixed cost 10,000 Birr, selling price 120 Birr, variable cost 70 Birr. Break-even quantity is? A) 210 B) 180 C) 190 D) 200. **Answer: D** — Contribution 50 Birr per unit.
132. Sell 200 units, price 100 Birr, variable cost 60 Birr, fixed cost 5,000 Birr. Profit is? A) 3,500 B) 2,500 C) 4,000 D) 3,000. **Answer: D** — Contribution 8,000 Birr minus fixed cost.
133. Sell 150 units, price 200 Birr, variable cost 120 Birr, fixed cost 8,000 Birr. Profit is? A) 4,000 B) 4,500 C) 5,000 D) 5,500. **Answer: A** — Contribution 12,000 Birr minus fixed cost.
134. Sell 80 units, price 300 Birr, variable cost 180 Birr, fixed cost 6,000 Birr. Profit is? A) 3,600 B) 2,600 C) 3,100 D) 4,100. **Answer: A** — Contribution 9,600 Birr minus fixed cost.
135. Price 450 Birr, variable cost 270 Birr. Contribution per unit is? A) 200 B) 140 C) 180 D) 160. **Answer: C** — $450-270$ Birr.
136. Price 90 Birr, variable cost 54 Birr. Contribution per unit is? A) 36 B) 16 C) 76 D) 56. **Answer: A** — $90-54$ Birr.
137. Price 700 Birr, variable cost 420 Birr. Contribution per unit is? A) 280 B) 340 C) 320 D) 300. **Answer: A** — $700-420$ Birr.
138. Commission at 4% on sales of 200,000 Birr is? A) 7,000. B) 7,500 C) 8,500 D) 8,000 **Answer: D** — $4\%$ of 200,000 Birr.
139. Commission at 8% on sales of 75,000 Birr is? A) 6,000 B) 5,500 C) 6,500 D) 5,000. **Answer: A** — $8\%$ of 75,000 Birr.
140. Commission at 5% on sales of 120,000 Birr is? A) 7,000 B) 6,500 C) 6,000 D) 5,500. **Answer: C** — $5\%$ of 120,000 Birr.
141. Hourly wage 300 Birr, 40 hours, plus 5 overtime hours at 450 Birr. Gross pay? A) 15,750 B) 15,250 C) 14,750 D) 14,250. **Answer: D** — $12000+2250=14,250$ Birr.
142. Price increases by 12% from 5,000 Birr. New price? A) 5,600 B) 5,400 C) 5,800 D) 5,200. **Answer: A** — Add 600 Birr.
143. Price decreases by 30% from 2,000 Birr. New price? A) 1,200 B) 1,300 C) 1,400 D) 1,500. **Answer: C** — Pay 70% of 2,000 Birr.
144. Budget income 18,000 Birr, save 25%. Amount saved? A) 5,500 B) 4,500 C) 4,000 D) 5,000. **Answer: B** — Quarter of 18,000 Birr.
145. Food spending 6,000 Birr from income 20,000 Birr is what percent? A) 40% B) 35% C) 45% D) 30%. **Answer: D** — $6000/20000=30\%$.
146. Exchange rate stated: 1 dollar = 125 Birr. 80 dollars equals? A) 9,000 B) 10,500 C) 10,000 D) 9,500. **Answer: C** — $80\times125=10,000$ Birr.
147. Rent rises 10% from 8,000 Birr. New rent? A) 8,000 B) 8,800 C) 9,200 D) 8,400. **Answer: B** — Add 800 Birr.
148. Deposit 10,000 Birr at 10% for 2 years. How much more does compound interest give than simple interest? A) 150 B) 100 C) 50 D) 200. **Answer: B** — Compound amount 12,100 Birr; simple amount 12,000 Birr; difference 100 Birr.
149. Item marked 10,000 Birr, 10% discount, then 15% VAT added. Final price to pay is? A) 11,350 B) 10,350 C) 11,850 D) 10,850. **Answer: B** — After discount 9,000 Birr; with VAT $9000(1.15)=10,350$ Birr.
150. Borrow 36,000 Birr at 10% simple for 1 year, repaid in 12 equal monthly payments. Monthly payment is? A) 3,000 B) 3,150 C) 3,300 D) 3,450. **Answer: C** — Total repaid 39,600 Birr; divided by 12 gives 3,300 Birr.

---

*End of Grade 12 Mathematics materials. Practice a little every day — small steps, big result.*

---

## Sources

- Federal Democratic Republic of Ethiopia, Ministry of Education. *Mathematics Student Textbook, Grade 12* (new curriculum). Official textbook page/PDF: https://kehulum.com/student-textbook/new/grade-12/mathematics
- Unit and subtopic coverage in these materials was checked against the table of contents of the official textbook above.
