## Types of Square Matrices
(a) **Triangular matrix:** a square matrix A = (aᵢⱼ)ₙ is said to be
(i) lower triangular if all the entries above the main diagonal are 0, or aᵢⱼ = 0 for all i < j
(ii) upper triangular if all the entries below the main diagonal are 0, or aᵢⱼ = 0 for all i > j
(iii) triangular if it is either an upper or a lower triangular matrix
(b) **Diagonal matrix:** a square matrix D is called a diagonal matrix if all the elements except the principal diagonal elements are zero.
(c) **Scalar matrix:** a diagonal matrix D is called a scalar matrix if the main diagonal elements are equal.
(d) **Identity matrix:** a scalar matrix all of whose diagonal elements are 1 is an identity matrix. An identity matrix of order n is denoted by Iₙ.

## Equality of Matrices
**Definition:** Two matrices A and B are said to be equal (written as A = B) if they have the same size and their corresponding elements are equal.
**Example**
```
    [ 1   2  −1 ]
A = [ 2  −3   4 ]
    [ 0  −4   5 ]

    [ 1   2  w ]
B = [ 2   x  4 ]
    [ y  −4  z ]
```
are equal if and only if w = −1, x = −3, y = 0, z = 5.

## Scalar Multiplication
**Definition:** Let A = (aᵢⱼ)ₘₓₙ be a matrix, and α a scalar (a number). The product of the scalar α with matrix A, denoted by αA, is defined by αA = (αaᵢⱼ)ₘₓₙ.
**Example:** Find 3A for
```
A = [ 3  −2  1 ]
    [ 0   4  2 ]
```

## Addition of Matrices
**Definition:** Let A = (aᵢⱼ)ₘₓₙ and B = (bᵢⱼ)ₘₓₙ be two matrices. The sum of A and B, denoted by A + B, is defined by A + B = (aᵢⱼ + bᵢⱼ)ₘₓₙ.
**Example:** Find A + B and B + A for
```
A = [ −3   5  −1 ]
    [  1  −1   7 ]

B = [ 4  −4  −6 ]
    [ 5  11   4 ]
```

**Properties:** Let A, B, C be m×n matrices and α, β be constants. Then
(a) + is commutative
(b) + is associative
(c) Existence of an additive identity
(d) Existence of an additive inverse matrix
(e) Scalar multiplication is distributive over addition
(f) (α + β)A = αA + βA
(g) (αβ)A = α(βA) = β(αA)
(h) 0A = O, αO = O

## Multiplication of Matrices
**Definition:** Let A = (aᵢⱼ)ₘₓₙ and B = (bᵢⱼ)ₙₓₚ be matrices. Then the matrix product AB is defined as C = (cᵢⱼ)ₘₓₚ with entries
cᵢⱼ = aᵢ₁b₁ⱼ + aᵢ₂b₂ⱼ + aᵢ₃b₃ⱼ + ... + aᵢₙbₙⱼ, for 1 ≤ i ≤ m, 1 ≤ j ≤ p

**Example:** Find AB, BA, AC and CA (if they exist) for
```
    [ −1   3 ]
A = [  1  −2 ]
    [  0   4 ]

B = [  0  −5 ]
    [ −3   2 ]

C = [  1  −3  4 ]
    [ −2   0  1 ]
```
