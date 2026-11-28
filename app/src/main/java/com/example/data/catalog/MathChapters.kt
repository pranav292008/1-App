package com.example.data.catalog

import com.example.data.model.ChapterSeed
import com.example.data.model.RawPyqSeed
import com.example.data.model.SubjectKey

internal val MATH_CHAPTER_SEEDS: List<ChapterSeed> = listOf(
    ChapterSeed(
        id = "math-1", subject = SubjectKey.MATHEMATICS, num = 1, unit = "Algebra", date = "Dec 19 (Sat)",
        title = "Matrices",
        task = "Elementary transformations, inverse by adjoint/transformation method, solving linear equations.",
        formulas = listOf(
            "A⁻¹ = (1 / |A|) adj(A),  where |A| ≠ 0",
            "A · A⁻¹ = I  [Row/Column Transformation Method]",
            "AX = B  ⇒  X = A⁻¹B  [Matrix Inversion Method]"
        ),
        corePyqs = listOf(
            RawPyqSeed("m1-1", 2026, "Feb 2026", 4, true,
                "Solve the system of linear equations by matrix inversion method: x + y + z = 6, x − y + z = 2, 2x + y − z = 1.",
                "Write AX = B with |A| = 1(0) − 1(−3) + 1(3) = 6 ≠ 0. Find cofactor matrix and adj(A). X = A⁻¹B = (1/6) adj(A) · [6, 2, 1]ᵀ gives x = 1, y = 2, z = 3."),
            RawPyqSeed("m1-2", 2025, "Feb 2025", 3, true,
                "Find the inverse of A = [[1, 2], [3, 4]] by elementary row transformations.",
                "Start with A I = I A: [[1,2],[3,4]] = [[1,0],[0,1]]A. R₂ → R₂ − 3R₁ gives [[1,2],[0,−2]] = [[1,0],[−3,1]]A. R₂ → −½R₂, then R₁ → R₁ − 2R₂ gives A⁻¹ = [[−2, 1], [3/2, −1/2]]."),
            RawPyqSeed("m1-3", 2024, "Feb 2024", 3, false,
                "Find the adjoint of matrix A = [[2, −1, 3], [1, 2, 1], [3, 1, −2]].",
                "Compute all 9 cofactors Aᵢⱼ = (−1)^(i+j) Mᵢⱼ and take transpose of cofactor matrix to get adj(A) = [[−5, 1, −7], [5, −13, 1], [−5, −5, 5]]."),
            RawPyqSeed("m1-4", 2023, "Feb 2023", 2, false,
                "If A = [[2, 3], [1, 2]], verify that A · adj(A) = |A| I.",
                "|A| = 4 − 3 = 1. adj(A) = [[2, −3], [−1, 2]]. Product A · adj(A) = [[1, 0], [0, 1]] = 1 · I."),
            RawPyqSeed("m1-5", 2022, "Mar 2022", 2, false,
                "Find k if matrix [[k, 2], [3, 4]] is singular.",
                "For singular matrix, |A| = 0 ⇒ 4k − 6 = 0 ⇒ k = 3/2.")
        )
    ),
    ChapterSeed(
        id = "math-2", subject = SubjectKey.MATHEMATICS, num = 2, unit = "Vectors", date = "Dec 20 (Sun)",
        title = "Vectors (Part 1)",
        task = "Dot and cross products, geometric proofs, scalar triple product properties.",
        formulas = listOf(
            "a · b = |a||b| cos θ  |  |a × b| = |a||b| sin θ",
            "Section Formula: r = (m b + n a) / (m + n)",
            "Box Product: [a b c] = a · (b × c)  |  Coplanar ⇔ [a b c] = 0"
        ),
        corePyqs = listOf(
            RawPyqSeed("m2-1", 2026, "Feb 2026", 3, true,
                "Prove by vector method that the angle subtended in a semicircle is a right angle.",
                "Let AB be diameter with center O, so OB = −OA and |OA| = |OB| = |OP| = r. AP = p − a, BP = p + a. AP · BP = (p − a)·(p + a) = |p|² − |a|² = r² − r² = 0 ⇒ ∠APB = 90°."),
            RawPyqSeed("m2-2", 2025, "Feb 2025", 3, true,
                "Derive section formula for internal division: r = (m b + n a) / (m + n).",
                "Point R divides AB internally in ratio m : n ⇒ AR / RB = m / n ⇒ n(r − a) = m(b − r) ⇒ (m + n)r = m b + n a ⇒ r = (m b + n a)/(m + n)."),
            RawPyqSeed("m2-3", 2024, "Feb 2024", 2, false,
                "Find volume of parallelepiped whose coterminous edges are a = 2i + j − k, b = i − j + 2k, c = 3i + 2j + k.",
                "Volume = |[a b c]| = determinant of rows (2,1,−1), (1,−1,2), (3,2,1) = |2(−5) − 1(−5) − 1(5)| = |−10| = 10 cubic units."),
            RawPyqSeed("m2-4", 2023, "Feb 2023", 2, false,
                "Find unit vector perpendicular to both a = i + 2j − k and b = 2i − j + 3k.",
                "a × b = 5i − 5j − 5k, |a × b| = 5√3. Unit vector n̂ = ±(i − j − k)/√3."),
            RawPyqSeed("m2-5", 2022, "Mar 2022", 2, false,
                "Find p if vectors 2i − j + k, i + 2j − 3k, and 3i + pj + 5k are coplanar.",
                "Set scalar triple product determinant = 0 ⇒ 2(10 + 3p) + 1(5 + 9) + 1(p − 6) = 0 ⇒ 7p + 28 = 0 ⇒ p = −4.")
        )
    ),
    ChapterSeed(
        id = "math-3", subject = SubjectKey.MATHEMATICS, num = 3, unit = "Vectors", date = "Dec 21 (Mon)",
        title = "3D Geometry (Lines & Planes)",
        task = "Cartesian and vector equations of a line and plane, angle between two planes.",
        formulas = listOf(
            "Line: r = a + λb  |  (x − x₁)/a = (y − y₁)/b = (z − z₁)/c",
            "Shortest Distance (Skew Lines): d = |(a₂ − a₁) · (b₁ × b₂)| / |b₁ × b₂|",
            "Plane: r · n = a · n  |  Angle: cos θ = |n₁ · n₂| / (|n₁||n₂|)"
        ),
        corePyqs = listOf(
            RawPyqSeed("m3-1", 2026, "Feb 2026", 4, true,
                "Find the shortest distance between skew lines r = (i + 2j + k) + λ(i − j + k) and r = (2i − j − k) + μ(2i + j + 2k).",
                "a₂ − a₁ = i − 3j − 2k; b₁ × b₂ = −3i + 3k, |b₁ × b₂| = 3√2. d = |(1)(−3) + (−3)(0) + (−2)(3)| / (3√2) = 9 / (3√2) = 3/√2 units."),
            RawPyqSeed("m3-2", 2025, "Feb 2025", 3, true,
                "Find vector and Cartesian equations of plane passing through A(1, 2, 3) and perpendicular to vector 2i − j + 4k.",
                "r · (2i − j + 4k) = (i + 2j + 3k)·(2i − j + 4k) = 2 − 2 + 12 = 12. Cartesian: 2x − y + 4z = 12."),
            RawPyqSeed("m3-3", 2024, "Feb 2024", 3, false,
                "Find equation of plane passing through three non-collinear points (1, 1, 0), (1, 2, 1), and (−2, 2, −1).",
                "Using determinant (r − a)·[(b − a) × (c − a)] = 0 gives 2x + 3y − 3z = 5."),
            RawPyqSeed("m3-4", 2023, "Feb 2023", 2, false,
                "Find angle between planes x + y + 2z = 5 and 2x − y + z = 7.",
                "cos θ = |2 − 1 + 2| / (√6 × √6) = 3/6 = 1/2 ⇒ θ = 60°."),
            RawPyqSeed("m3-5", 2022, "Mar 2022", 2, false,
                "Find perpendicular distance of origin from plane 3x − 4y + 12z = 26.",
                "d = |26| / √(3² + (−4)² + 12²) = 26 / 13 = 2 units.")
        )
    ),
    ChapterSeed(
        id = "math-4", subject = SubjectKey.MATHEMATICS, num = 4, unit = "Calculus", date = "Dec 22 (Tue)",
        title = "Differentiation",
        task = "Composite, inverse trigonometric, implicit, and logarithmic differentiation standard problems.",
        formulas = listOf(
            "dy/dx = (dy/du) · (du/dx)  [Chain Rule]",
            "dy/dx = (dy/dt) / (dx/dt)  [Parametric Differentiation]",
            "d/dx[sin⁻¹x] = 1/√(1 − x²)  |  d/dx[tan⁻¹x] = 1/(1 + x²)"
        ),
        corePyqs = listOf(
            RawPyqSeed("m4-1", 2026, "Feb 2026", 3, true,
                "If y = f(u) is a differentiable function of u and u = g(x) is a differentiable function of x, prove that dy/dx = (dy/du)·(du/dx).",
                "By definition, Δy/Δx = (Δy/Δu)·(Δu/Δx). Taking limit as Δx → 0 (so Δu → 0), lim(Δy/Δx) = lim(Δy/Δu)·lim(Δu/Δx) ⇒ dy/dx = (dy/du)·(du/dx)."),
            RawPyqSeed("m4-2", 2025, "Feb 2025", 3, true,
                "Differentiate y = x^x + (sin x)^x with respect to x.",
                "Let u = x^x ⇒ du/dx = x^x(1 + log x). Let v = (sin x)^x ⇒ dv/dx = (sin x)^x [x cot x + log(sin x)]. Add du/dx + dv/dx."),
            RawPyqSeed("m4-3", 2024, "Feb 2024", 3, false,
                "If x = a(θ − sin θ) and y = a(1 − cos θ), find dy/dx at θ = π/2.",
                "dy/dx = (a sin θ) / [a(1 − cos θ)] = cot(θ/2). At θ = π/2, dy/dx = cot(π/4) = 1."),
            RawPyqSeed("m4-4", 2023, "Feb 2023", 3, false,
                "Differentiate tan⁻¹[(2x)/(1 − x²)] with respect to x.",
                "Put x = tan θ ⇒ y = tan⁻¹(tan 2θ) = 2θ = 2 tan⁻¹x ⇒ dy/dx = 2 / (1 + x²)."),
            RawPyqSeed("m4-5", 2022, "Mar 2022", 2, false,
                "If x² + y² = a², find d²y/dx².",
                "dy/dx = −x/y. Differentiating again: d²y/dx² = −(y − x·dy/dx)/y² = −(y² + x²)/y³ = −a²/y³.")
        )
    ),
    ChapterSeed(
        id = "math-5", subject = SubjectKey.MATHEMATICS, num = 5, unit = "Calculus", date = "Dec 23 (Wed)",
        title = "Applications of Derivatives",
        task = "Tangents and normals, increasing/decreasing functions, maxima and minima word problems.",
        formulas = listOf(
            "Tangent: y − y₁ = m(x − x₁)  |  Normal: y − y₁ = (−1/m)(x − x₁)",
            "Increasing: f′(x) > 0  |  Decreasing: f′(x) < 0",
            "Local Maxima: f′(c) = 0, f″(c) < 0  |  Local Minima: f′(c) = 0, f″(c) > 0"
        ),
        corePyqs = listOf(
            RawPyqSeed("m5-1", 2026, "Feb 2026", 4, true,
                "A wire of length 36 m is bent into a rectangle. Find dimensions of the rectangle so that its area is maximum.",
                "2(x + y) = 36 ⇒ y = 18 − x. Area A(x) = x(18 − x) = 18x − x². A′(x) = 18 − 2x = 0 ⇒ x = 9 m, A″(9) = −2 < 0 (max). Dimensions: 9 m × 9 m."),
            RawPyqSeed("m5-2", 2025, "Feb 2025", 3, true,
                "Find equations of tangent and normal to the curve y = x² + 4x + 1 at (−1, −2).",
                "dy/dx = 2x + 4 ⇒ m = 2(−1) + 4 = 2. Tangent: y + 2 = 2(x + 1) ⇒ 2x − y = 0. Normal: y + 2 = −½(x + 1) ⇒ x + 2y + 5 = 0."),
            RawPyqSeed("m5-3", 2024, "Feb 2024", 3, false,
                "Find values of x for which f(x) = 2x³ − 15x² + 36x + 1 is strictly increasing.",
                "f′(x) = 6(x² − 5x + 6) = 6(x − 2)(x − 3) > 0 ⇒ x ∈ (−∞, 2) ∪ (3, ∞)."),
            RawPyqSeed("m5-4", 2023, "Feb 2023", 2, false,
                "Find approximate value of √(25.3) using derivatives.",
                "f(x) = √x, a = 25, h = 0.3. f(25.3) ≈ √25 + 0.3/(2√25) = 5 + 0.03 = 5.03."),
            RawPyqSeed("m5-5", 2022, "Mar 2022", 3, false,
                "Divide 20 into two parts such that sum of their squares is minimum.",
                "S(x) = x² + (20 − x)². S′(x) = 4x − 40 = 0 ⇒ x = 10, S″(10) = 4 > 0. Parts are 10 and 10.")
        )
    ),
    ChapterSeed(
        id = "math-6", subject = SubjectKey.MATHEMATICS, num = 6, unit = "Calculus", date = "Dec 24 (Thu)",
        title = "Differential Equations",
        task = "Order and degree, variable separable method, linear differential equations solving.",
        formulas = listOf(
            "Linear DE: dy/dx + Py = Q  ⇒  IF = e^(∫P dx)  ⇒  y(IF) = ∫Q(IF) dx + c",
            "Homogeneous DE: Put y = vx ⇒ dy/dx = v + x(dv/dx)",
            "Exponential Growth/Decay: dN/dt = kN ⇒ N = N₀ e^(kt)"
        ),
        corePyqs = listOf(
            RawPyqSeed("m6-1", 2026, "Feb 2026", 3, true,
                "Solve the linear differential equation: dy/dx + y tan x = sec x.",
                "P = tan x, Q = sec x. IF = e^(∫tan x dx) = e^(ln sec x) = sec x. Solution: y sec x = ∫sec²x dx + c ⇒ y sec x = tan x + c."),
            RawPyqSeed("m6-2", 2025, "Feb 2025", 3, true,
                "Solve: (1 + x²) dy + 2xy dx = cot x dx.",
                "Divide by dx: (1 + x²)(dy/dx) + 2xy = cot x ⇒ d/dx[y(1 + x²)] = cot x. Integrating both sides: y(1 + x²) = log|sin x| + c."),
            RawPyqSeed("m6-3", 2024, "Feb 2024", 3, false,
                "Solve homogeneous differential equation: x(dy/dx) = y + x tan(y/x).",
                "Put y = vx ⇒ v + x(dv/dx) = v + tan v ⇒ cot v dv = dx/x ⇒ log|sin(y/x)| = log|x| + log c ⇒ sin(y/x) = cx."),
            RawPyqSeed("m6-4", 2023, "Feb 2023", 2, false,
                "Find order and degree of [1 + (dy/dx)²]^(3/2) = 5 (d²y/dx²).",
                "Squaring both sides gives [1 + (dy/dx)²]³ = 25(d²y/dx²)². Highest derivative is d²y/dx², so Order = 2, Degree = 2."),
            RawPyqSeed("m6-5", 2022, "Mar 2022", 3, false,
                "Population of a town doubles in 60 years. In how many years will it triple if growth rate is proportional to population?",
                "dP/dt = kP ⇒ P = P₀ e^(kt). 2 = e^(60k) ⇒ k = (ln 2)/60. For 3 = e^(kt), t = 60 (ln 3 / ln 2) ≈ 95.1 years.")
        )
    ),
    ChapterSeed(
        id = "math-7", subject = SubjectKey.MATHEMATICS, num = 7, unit = "Calculus", date = "Dec 25 (Fri)",
        title = "Indefinite Integration",
        task = "Standard substitution formulas, integration by parts, partial fractions standard forms.",
        formulas = listOf(
            "∫ u·v dx = u∫v dx − ∫(du/dx · ∫v dx) dx  [LIATE Rule]",
            "∫ eˣ [f(x) + f′(x)] dx = eˣ f(x) + c",
            "∫ dx / (x² − a²) = (1/2a) log|(x − a)/(x + a)| + c"
        ),
        corePyqs = listOf(
            RawPyqSeed("m7-1", 2026, "Feb 2026", 3, true,
                "Prove integration by parts theorem: ∫ u·v dx = u∫v dx − ∫[(du/dx)∫v dx] dx.",
                "Let ∫v dx = w ⇒ dw/dx = v. By product rule, d/dx(u·w) = u(dw/dx) + w(du/dx) = u·v + (du/dx)∫v dx. Integrating both sides wrt x yields the result."),
            RawPyqSeed("m7-2", 2025, "Feb 2025", 3, true,
                "Evaluate: ∫ eˣ [(1 + sin x) / (1 + cos x)] dx.",
                "Rewrite (1 + sin x)/(1 + cos x) = ½ sec²(x/2) + tan(x/2). Using ∫eˣ[f(x) + f′(x)]dx = eˣf(x) + c with f(x) = tan(x/2), answer is eˣ tan(x/2) + c."),
            RawPyqSeed("m7-3", 2024, "Feb 2024", 3, false,
                "Evaluate: ∫ dx / (3 + 2 sin x + cos x).",
                "Substitute tan(x/2) = t, dx = 2dt/(1 + t²), sin x = 2t/(1 + t²), cos x = (1 − t²)/(1 + t²). Simplifies to ∫ dt / [(t + 1)² + 1] = tan⁻¹(tan(x/2) + 1) + c."),
            RawPyqSeed("m7-4", 2023, "Feb 2023", 3, false,
                "Evaluate: ∫ x · tan⁻¹x dx.",
                "Using LIATE (u = tan⁻¹x, v = x): (x²/2)tan⁻¹x − ½∫[x²/(1 + x²)]dx = ½[(x² + 1)tan⁻¹x − x] + c."),
            RawPyqSeed("m7-5", 2022, "Mar 2022", 3, false,
                "Prove that: ∫ √(x² + a²) dx = (x/2)√(x² + a²) + (a²/2) log|x + √(x² + a²)| + c.",
                "Take 1 as second function and integrate by parts: I = x√(x² + a²) − ∫[x²/√(x² + a²)]dx = x√(x² + a²) − I + a²∫dx/√(x² + a²), giving 2I formula.")
        )
    ),
    ChapterSeed(
        id = "math-8", subject = SubjectKey.MATHEMATICS, num = 8, unit = "Calculus", date = "Dec 26 (Sat)",
        title = "Definite Integration",
        task = "Properties of definite integrals (the crucial P4/P6 properties that repeat every year).",
        formulas = listOf(
            "∫₀ᵃ f(x) dx = ∫₀ᵃ f(a − x) dx  [King Property P4]",
            "∫₋ₐᵃ f(x) dx = 2∫₀ᵃ f(x) dx (if even),  0 (if odd)",
            "∫₀²ᵃ f(x) dx = ∫₀ᵃ f(x) dx + ∫₀ᵃ f(2a − x) dx"
        ),
        corePyqs = listOf(
            RawPyqSeed("m8-1", 2026, "Feb 2026", 4, true,
                "Prove that ∫₀ᵃ f(x) dx = ∫₀ᵃ f(a − x) dx and hence evaluate ∫₀^(π/2) [√sin x / (√sin x + √cos x)] dx.",
                "Put a − x = t ⇒ dx = −dt; limits change a → 0, proving property. Let I = ∫₀^(π/2) [√sin x / (√sin x + √cos x)] dx. Applying property gives I = ∫₀^(π/2) [√cos x / (√cos x + √sin x)] dx. Adding 2I = ∫₀^(π/2) 1 dx = π/2 ⇒ I = π/4."),
            RawPyqSeed("m8-2", 2025, "Feb 2025", 4, true,
                "Evaluate: ∫₀^(π/4) log(1 + tan x) dx.",
                "I = ∫₀^(π/4) log[1 + tan(π/4 − x)] dx = ∫₀^(π/4) log[2 / (1 + tan x)] dx. Adding gives 2I = ∫₀^(π/4) log 2 dx = (π/4) log 2 ⇒ I = (π/8) log 2."),
            RawPyqSeed("m8-3", 2024, "Feb 2024", 3, false,
                "Evaluate: ∫₋₁¹ [x³ + |x| + 1] / (x² + 2|x| + 1) dx.",
                "Split odd part x³/(x² + 2|x| + 1) (integral = 0) and even part 2∫₀¹ (x + 1)/(x + 1)² dx = 2[log(x + 1)]₀¹ = 2 log 2."),
            RawPyqSeed("m8-4", 2023, "Feb 2023", 3, false,
                "Evaluate: ∫₀^(π/2) sin²x dx.",
                "Using I = ∫₀^(π/2) cos²x dx, 2I = ∫₀^(π/2) (sin²x + cos²x) dx = π/2 ⇒ I = π/4."),
            RawPyqSeed("m8-5", 2022, "Mar 2022", 3, false,
                "Evaluate: ∫₁² dx / [x(1 + log x)].",
                "Put 1 + log x = t ⇒ dx/x = dt; limits 1 → 1 + log 2. Integral = [log t]₁^(1+log 2) = log(1 + log 2).")
        )
    ),
    ChapterSeed(
        id = "math-9", subject = SubjectKey.MATHEMATICS, num = 9, unit = "Calculus", date = "Dec 27 (Sun)",
        title = "Application of Definite Integration",
        task = "Finding area under simple curves and regions bounded by lines/parabolas.",
        formulas = listOf(
            "Area bounded by curve & x-axis: A = ∫ₐᵇ |y| dx",
            "Area between two curves: A = ∫ₐᵇ |f(x) − g(x)| dx",
            "Area of Circle x² + y² = a² is πa²  |  Ellipse x²/a² + y²/b² = 1 is πab"
        ),
        corePyqs = listOf(
            RawPyqSeed("m9-1", 2026, "Feb 2026", 4, true,
                "Find the area of the region bounded by the parabola y² = 4ax and its latus rectum x = a.",
                "Required area is symmetric about x-axis: A = 2 ∫₀ᵃ √(4ax) dx = 4√a [x^(3/2) / (3/2)]₀ᵃ = (8/3) a² sq. units."),
            RawPyqSeed("m9-2", 2025, "Feb 2025", 4, true,
                "Find the area of the region bounded by the parabolas y² = 4x and x² = 4y.",
                "Intersection points: (0, 0) and (4, 4). A = ∫₀⁴ [2√x − x²/4] dx = [4x^(3/2)/3 − x³/12]₀⁴ = 32/3 − 16/3 = 16/3 sq. units."),
            RawPyqSeed("m9-3", 2024, "Feb 2024", 3, false,
                "Find the area of the ellipse x²/16 + y²/9 = 1 using definite integration.",
                "A = 4 ∫₀⁴ (3/4)√(16 − x²) dx = 3 [ (x/2)√(16 − x²) + 8 sin⁻¹(x/4) ]₀⁴ = 3 × 8(π/2) = 12π sq. units."),
            RawPyqSeed("m9-4", 2023, "Feb 2023", 3, false,
                "Find area bounded by the line y = 2x, x-axis, and ordinates x = 1, x = 3.",
                "A = ∫₁³ 2x dx = [x²]₁³ = 9 − 1 = 8 sq. units."),
            RawPyqSeed("m9-5", 2022, "Mar 2022", 3, false,
                "Find area bounded by curve y = sin x, x-axis, and lines x = 0 to x = π.",
                "A = ∫₀^π sin x dx = [−cos x]₀^π = −(−1 − 1) = 2 sq. units.")
        )
    ),
    ChapterSeed(
        id = "math-10", subject = SubjectKey.MATHEMATICS, num = 10, unit = "Probability", date = "Dec 28 (Mon)",
        title = "Probability Distributions",
        task = "Probability Mass Function (PMF), Expected Value, Variance, Binomial distribution problems.",
        formulas = listOf(
            "∑ P(X = xᵢ) = 1  [PMF Normalization Condition]",
            "E(X) = μ = ∑ xᵢ Pᵢ  |  Var(X) = ∑ xᵢ² Pᵢ − [E(X)]²",
            "Binomial: P(X = r) = ⁿCᵣ pʳ qⁿ⁻ʳ  |  Mean = np, Var = npq"
        ),
        corePyqs = listOf(
            RawPyqSeed("m10-1", 2026, "Feb 2026", 3, true,
                "Find k if PMF of random variable X is P(X = x) = kx for x = 1, 2, 3, 4, 5 (and 0 otherwise), and find E(X) and Var(X).",
                "∑Pᵢ = k(1+2+3+4+5) = 15k = 1 ⇒ k = 1/15. E(X) = (1/15)(1 + 4 + 9 + 16 + 25) = 55/15 = 11/3. E(X²) = (1/15)(1 + 8 + 27 + 64 + 125) = 225/15 = 15. Var(X) = 15 − (11/3)² = 14/9."),
            RawPyqSeed("m10-2", 2025, "Feb 2025", 3, true,
                "A fair coin is tossed 6 times. Find probability of getting: (a) exactly 4 heads  (b) at least 5 heads.",
                "n = 6, p = ½, q = ½. (a) P(X = 4) = ⁶C₄ (½)⁶ = 15/64. (b) P(X ≥ 5) = P(5) + P(6) = (6 + 1)/64 = 7/64."),
            RawPyqSeed("m10-3", 2024, "Feb 2024", 2, false,
                "If X ~ B(n, p) with mean 4 and variance 2.4, find n and p.",
                "np = 4 and npq = 2.4 ⇒ q = 2.4/4 = 0.6 ⇒ p = 1 − 0.6 = 0.4. Then n = 4 / 0.4 = 10."),
            RawPyqSeed("m10-4", 2023, "Feb 2023", 3, false,
                "Two dice are thrown simultaneously. If X denotes number of sixes, find expectation of X.",
                "P(X=0) = 25/36, P(X=1) = 10/36, P(X=2) = 1/36. E(X) = 0(25/36) + 1(10/36) + 2(1/36) = 12/36 = 1/3."),
            RawPyqSeed("m10-5", 2022, "Mar 2022", 2, false,
                "If f(x) = kx² for 0 < x < 3 (and 0 otherwise) is a probability density function (PDF), find k and P(1 < X < 2).",
                "∫₀³ kx² dx = 1 ⇒ k[x³/3]₀³ = 9k = 1 ⇒ k = 1/9. P(1 < X < 2) = (1/9)∫₁² x² dx = (1/27)(8 − 1) = 7/27.")
        )
    )
)
