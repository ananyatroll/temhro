## Inverse of a Matrix
**Definition:** Let A be a square matrix of size n. The matrix A is said to be invertible (non-singular) if there exists a square matrix B of size n such that AB = BA = Iₙ.
**Example:** Verify that B is an inverse of A.
```
B = [ 2/5  −3/5 ]
    [ 1/5   1/5 ]

A = [  1  3 ]
    [ −1  2 ]
```
Notation: the inverse of an invertible matrix A is denoted as A⁻¹.

## Determinant
The determinant is a function which assigns to each square matrix A = (aᵢⱼ)ₙ a number, and it is denoted by det(A) or |A| or ∆.

**A. Determinant of a square matrix of order 1 and order 2**
(i) For a 1×1 matrix A = (a), det(A) = a.
(ii) For a 2×2 matrix
```
A = [ a  b ]
    [ c  d ]
```
det(A) = ad − bc.

**Example:** Find the determinants of the following matrices.
(a) A = (−2)
(b) and (c):
```
B = [ −3  5 ]
    [  1  4 ]

C = [ 1  2 ]
    [ 3  6 ]
```

## Minors and Cofactors
**Definition:** Let A = (aᵢⱼ)ₙ be a matrix and Aᵢⱼ be the (n−1)×(n−1) sub matrix obtained from A by deleting the ith row and the jth column.
(a) The minor of aᵢⱼ, denoted by Mᵢⱼ, is the determinant of Aᵢⱼ.
(b) The cofactor of aᵢⱼ, denoted by Cᵢⱼ, is defined as Cᵢⱼ = (−1)^(i+j) Mᵢⱼ.
(c) The matrix of cofactors of a matrix, denoted by C, is the matrix C = (Cᵢⱼ)ₙ.

**Example:** Find M₁₁, M₁₂, M₂₂, M₃₂, C₁₁, C₁₂, C₂₂ and C₃₂ for
```
    [  1  −1  2 ]
A = [ −2   0  5 ]
    [ −3   4  3 ]
```

**B. Determinant of a square matrix of order n, n ≥ 3**
For a square matrix A = (aᵢⱼ)ₙ,
(a) det(A) = aᵢ₁Cᵢ₁ + aᵢ₂Cᵢ₂ + ... + aᵢₙCᵢₙ, where 1 ≤ i ≤ n (cofactor expansion along the ith row)
(b) det(A) = a₁ⱼC₁ⱼ + a₂ⱼC₂ⱼ + ... + aₙⱼCₙⱼ, where 1 ≤ j ≤ n (cofactor expansion along the jth column)

## Properties of the Determinant
(a) If a matrix B results from a square matrix A by interchanging two different rows (columns) of A, then det(B) = −det(A).
(b) If B is obtained from A by multiplying a row (column) of A by a real number k, then det(B) = k det(A).
(c) If A is a square matrix of order n, then det(kA) = kⁿ det(A) for a constant k.
(d) If B is obtained from A by adding to each element of the rth row (column) of A, k times the corresponding element of the sth row (column), r ≠ s, then det(A) = det(B).
