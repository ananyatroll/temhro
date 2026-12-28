**Example:** Using the Gaussian elimination method, solve the system of linear equations.
x + 2y + z = 3
2x + 3y − z = −6
3x − 2y − 4z = −2

## 3. Cramer's Rule
**Theorem:** Let A be an invertible n×n matrix, and let Aᵢ denote the matrix obtained from A by replacing the ith column of A with the vector B. If |A| ≠ 0, the linear system AX = B, where X = (x₁ x₂ ... xₙ)ᵗ, has a unique solution given by
xᵢ = det(Aᵢ)/det(A), where i = 1, 2, 3, ..., n

**Example:** Using Cramer's rule, solve the system of linear equations.
2x₁ − x₂ = 0
−x₁ + 2x₂ − x₃ = 0
−x₂ + x₃ = 1

## 4. Inverse Method
**Theorem:** If A is an invertible matrix, the linear system AX = B has a unique solution, which is given by X = A⁻¹B.
