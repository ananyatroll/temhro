## Properties of Matrix Multiplication
Matrix multiplication is not commutative.
**Theorem:** Let A, B and C be matrices for which all products below make sense. Then
(a) Matrix multiplication is associative. That is, A(BC) = (AB)C
(b) A(B + C) = AB + AC and (A + B)C = AC + BC
(c) AI = A and IA = A
(d) α(AB) = (αA)B = A(αB)
(e) AO = O

## Transpose of a Matrix
**Definition:** The transpose of a matrix A = (aᵢⱼ)ₘₓₙ is the matrix Aᵗ = (aⱼᵢ)ₙₓₘ.
**Example:** Find Aᵗ for
```
    [  5  −4    7 ]
A = [  0   6  −10 ]
    [ −4   3    1 ]
```

**Laws of transpose:** If A and B are matrices of the appropriate sizes and α, β are constants, then
(a) (Aᵗ)ᵗ = A
(b) (αA + βB)ᵗ = αAᵗ + βBᵗ
(c) (AB)ᵗ = BᵗAᵗ

## Symmetric and Skew Symmetric Matrices
**Definition:** A square matrix A is called
(a) symmetric if Aᵗ = A
(b) skew symmetric if Aᵗ = −A

## Elementary Row Operations
The following operations performed on a matrix A are called elementary operations.
(i) Interchanging two rows (Rᵢ ↔ Rⱼ)
(ii) Multiplying a row by a non zero constant (kRᵢ → Rᵢ)
(iii) Adding a multiple of the entries of a row to the corresponding entries of another row (Rⱼ + kRᵢ → Rⱼ)

**Example:** Using elementary row operations, transform the following matrix to an upper triangular matrix.
```
    [ 3  12   6 ]
A = [ 1   1  −1 ]
    [ 1   2   3 ]
```

**Remark:** Two matrices are said to be row equivalent if one can be obtained from the other by a sequence of elementary row operations.

## Row Echelon and Row Reduced Echelon Forms
**Definition:** A matrix A = (aᵢⱼ)ₘₓₙ is a row echelon form of a matrix if
(a) all the zero rows (if any) are at the bottom of the rows of A
(b) the first non zero entry in each non zero row is 1. We call this the leading 1.
(c) each leading 1 is to the right of the leading 1 in the preceding rows

**Definition:** A matrix A = (aᵢⱼ)ₘₓₙ is a row reduced echelon form of a matrix if
(a) A is a row echelon form
(b) if a column contains a leading 1, then all other entries in that column are zero

**Remark:** We apply a sequence of elementary operations on a matrix A to obtain its row echelon or row reduced echelon form.
**Example:** Find the row echelon and row reduced forms of the matrix
```
    [ −1   2  −5 ]
A = [  2  −1   6 ]
    [  1   1   3 ]
```

## Rank of a Matrix
**Definition:** The rank of a matrix A, denoted by rank(A), is the number of non zero rows of its equivalent row echelon form.
**Example:** Find the rank of the following matrices.
```
    [ 1  1  2 ]
A = [ 2  2  5 ]
    [ 3  3  2 ]

    [  1   2 ]
B = [ −2   4 ]
    [  0  −3 ]
```
