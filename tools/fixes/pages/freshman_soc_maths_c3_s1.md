## Chapter 3: Matrices, Determinants, and Systems of Linear Equations
• Definitions and examples
• Matrix algebra (operations)
• Determinant and its properties
• Systems of linear equations

## Matrix
**Definition:** A matrix with m rows and n columns is a rectangular array of numbers of the form
```
[ a₁₁  a₁₂  . . .  a₁ₙ ]
[ a₂₁  a₂₂  . . .  a₂ₙ ]
[  .    .           .  ]
[ aₘ₁  aₘ₂  . . .  aₘₙ ]
```
The size or order of a matrix with m rows and n columns is m×n (read it as m by n).

We often use capital letters to denote matrices, and lower case letters to denote their elements. In short, we write a matrix as A = (aᵢⱼ)ₘₓₙ, or simply A = (aᵢⱼ) if the order is not important to emphasize.
The element aᵢⱼ of a matrix A = (aᵢⱼ)ₘₓₙ is located in the ith row and the jth column.

**Example:** The following are a 2×3 and a 3×2 matrix respectively.
```
A = [ −4   3  1/3 ]
    [  1  −1    6 ]

    [  1  −2 ]
B = [  2   4 ]
    [ −4  16 ]
```

## Row and Column Matrices
**Definition:** A matrix with a single column (or an n×1 matrix) is called a column vector (or column matrix). A matrix with a single row (or 1×n matrix) is called a row vector (or row matrix).
**Example:** B = [ 1  2  3 ] is a row vector (matrix). The same numbers written under each other are a column vector (matrix).

## Zero Matrix
**Definition:** An m×n matrix A = (aᵢⱼ) is said to be the zero (null) matrix if aᵢⱼ = 0 for all i, j.
**Example:** a 2×2 zero matrix and a 3×2 zero matrix.
```
O = [ 0  0 ]
    [ 0  0 ]

    [ 0  0 ]
O = [ 0  0 ]
    [ 0  0 ]
```

## Square Matrix
**Definition:** A matrix A = (aᵢⱼ)ₘₓₙ is called a square matrix of order n (or an n square matrix) if m = n.
**Example**
```
    [  5  4   1 ]
A = [ −1  0   2 ]
    [  0  3  −6 ]
```
is a square matrix.

**Definition:** The entries a₁₁, a₂₂, a₃₃, ..., aₙₙ are called the main (principal) diagonal elements of a square matrix (aᵢⱼ)ₙ.
