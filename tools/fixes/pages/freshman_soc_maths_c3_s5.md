## Properties of the Determinant (continued)
(e) If A is a square matrix, det(A) = det(Aᵗ).
(f) If two rows (columns) of a square matrix A are proportional, then det(A) = 0.
(g) If a row (column) of A consists entirely of zeros, then det(A) = 0.
(h) The determinant of a triangular matrix is the product of the elements on the main diagonal.
(i) If A and B are square matrices of the same order, det(AB) = det(A) det(B).
(j) If A is invertible, then det(A⁻¹) = 1/det(A).

## Adjoint of a Matrix
**Definition:** Let A be an n×n matrix and Cᵢⱼ denote the cofactor of aᵢⱼ. The adjoint of A, denoted by adj(A), is the transpose of the matrix of cofactors C = (Cᵢⱼ)ₙ.
**Theorem (determinant test for invertibility):** A square matrix A is invertible if and only if det(A) ≠ 0.
**Corollary:** If A is an invertible matrix, then A⁻¹ = (1/det(A)) adj(A).

**Example:** Find the inverse of each of the following matrices (if it exists).
```
    [ 2   3  −4 ]
A = [ 0  −4   2 ]
    [ 1  −1   5 ]

    [ 1  2  2 ]
B = [ 1  3  1 ]
    [ 1  1  3 ]
```

## Systems of Linear Equations
**Definition:** A system of m linear equations in n unknowns x₁, x₂, ..., xₙ is a set of linear equations given by
```
a₁₁x₁ + a₁₂x₂ + ... + a₁ₙxₙ = b₁
a₂₁x₁ + a₂₂x₂ + ... + a₂ₙxₙ = b₂
...
aₘ₁x₁ + aₘ₂x₂ + ... + aₘₙxₙ = bₘ
```
Using a matrix relation we write this as AX = B (1),
where A = (aᵢⱼ)ₘₓₙ, X = (x₁ x₂ ... xₙ)ᵗ and B = (b₁ b₂ ... bₘ)ᵗ.

The matrix A of the system (1) is called the coefficient matrix, and the matrix obtained by adjoining the column vector B at the end to the matrix A is called the augmented matrix of the system, denoted by M = (A | B) or M = (A : B).
If B = O, the system (1) is called homogeneous; otherwise, it is called non homogeneous.

**Example:** Given the system
2x₁ + x₂ − 5x₃ = 5
x₁ + x₂ − 4x₃ = 0
−5x₁ − 6x₃ = 12
determine
(a) the coefficient and the augmented matrices
(b) the matrix form of the system

For the system of linear equations in (1), precisely one of the statements below is true:
1. It admits a unique solution: there is one and only one vector x = (x₁, x₂, ..., xₙ) that satisfies all the m equations simultaneously (the system is consistent).
2. It has infinitely many solutions: there are infinitely many different values of x that satisfy all the m equations simultaneously (the system is said to be consistent).
3. It has no solution: there is no vector x that satisfies all equations simultaneously, or the solution set is empty (the system is said to be inconsistent).

## Solving Systems of Linear Equations
Matrix methods: Gaussian elimination, Gauss-Jordan method, Cramer's rule, inverse method.

**1. Gaussian elimination:** the method of solving a system AX = B by transforming the augmented matrix M = (A | B) to its row echelon form using elementary row operations.
**2. Gauss-Jordan method:** the method of solving a system AX = B by transforming the augmented matrix M to its row reduced echelon form using elementary row operations. It is also called Gauss-Jordan reduction.
