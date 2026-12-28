## Relations
**Definition:** Let A and B be sets. Any subset of A×B is called a relation from A into B.

**Examples**
1. Let A = {1, 3, 5, 7} and B = {6, 8}. Let R be the relation "less than" from A into B. Then R = {(1, 6), (1, 8), (3, 6), (3, 8), (5, 6), (5, 8), (7, 8)}
2. Let A = {1, 2, 3, 4, 5} and B = {a, b, c}. The following are relations from A into B.
(i) R = {(1, a)}
(ii) R = {(2, b), (3, b), (4, c), (5, a)}

**Definition:** Let R be a relation from A into B. Then
(i) the domain of R, denoted by Dom(R), is the set of the first coordinates of the elements of R. That is, Dom(R) = {a : (a, b) ∈ R}
(ii) the range of R, denoted by Range(R), is the set of the second coordinates of the elements of R. That is, Range(R) = {b : (a, b) ∈ R}
If R is a relation from A into B, then the set B is called the codomain of R.

**Examples**
1. If R = {(1, 6), (3, 6), (3, 8), (5, 6), (5, 8)} is the relation from A = {1, 3, 5, 7} into B = {6, 8, 10}, find Dom(R), Range(R) and Codomain(R).
2. Let R be a relation on A = {1, 2, 3, 4, 5} defined by R = {(a, b) : a, b ∈ A, a is a factor of b}. Find the domain and range of R.

**Remark**
1. A relation R on a set A is called
(a) a universal relation if R = A×A
(b) an identity relation if R = {(a, a) : a ∈ A}
(c) a void or empty relation if R = ∅
2. If R is a relation from A to B then the inverse of R, denoted by R⁻¹, is a relation from B to A and defined as R⁻¹ = {(b, a) : (a, b) ∈ R}

**Example:** Let R = {(a, b) : a, b ∈ N, a + 2b = 11} be a relation on N. Find
(a) Dom(R)
(b) Range(R)
(c) R⁻¹

## Functions
**Definition:** A function is a relation in which each element of the domain corresponds to exactly one element of the range.

**Example:** Determine whether the following relations are functions or not.
(a) R = {(5, −2), (3, 5), (3, 7), (5, 6), (5, 8)}
(b) R = {(2, 4), (3, 4), (6, 8)}
(c) R = {(−1, 1), (1, 1), (−2, 4), (2, 4), (−3, 9), (3, 9)}

Map or mapping, transformation and correspondence are synonyms for the word function. If f is a function and (x, y) ∈ f then we say x is mapped to y.

**Definition:** A relation f from A into B is called a function from A into B, denoted by f : A → B, if and only if
(i) Dom(f) = A
(ii) No element of A is mapped by f to more than one element in B. That is, if (x, y) ∈ f and (x, z) ∈ f, then y = z.

**Remark:** If (x, y) ∈ f, then we write f(x) = y. In this case, y is called the image of x, and x is called the pre-image of y under f. The symbol f(x) is read as "f of x".

**Examples**
1. Let A = {1, 2, 3, 4} and B = {1, 6, 8, 11, 15}. Which of the following are functions from A to B?
(a) f defined by f(1) = 1, f(2) = 6, f(3) = 8, f(4) = 8.
(b) f defined by f(1) = 1, f(2) = 6, f(3) = 15.
(c) f defined by f(1) = 6, f(2) = 6, f(3) = 6, f(4) = 6.
(d) f defined by f(1) = 1, f(2) = 6, f(2) = 8, f(3) = 8, f(4) = 11.
2. Is f(x) = x² a function from R to R?
