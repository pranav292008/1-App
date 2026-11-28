package com.example.data.catalog

import com.example.data.model.ChapterSeed
import com.example.data.model.RawPyqSeed
import com.example.data.model.SubjectKey

internal val PHYSICS_CHAPTER_SEEDS: List<ChapterSeed> = listOf(
    ChapterSeed(
        id = "phy-1", subject = SubjectKey.PHYSICS, num = 1, unit = "Optics", date = "Dec 1 (Tue)",
        title = "Ray Optics",
        task = "Master standard derivations: Lens Maker’s equation, prism formula. Solve 10 numericals.",
        formulas = listOf(
            "1/f = (n − 1)(1/R₁ − 1/R₂)  [Lens Maker’s Equation]",
            "n = sin[(A + δₘ)/2] / sin(A/2)  [Prism Formula]",
            "A + δ = i + e  and  A = r₁ + r₂",
            "1/f = 1/v − 1/u  |  Power P = 1/f(m)"
        ),
        corePyqs = listOf(
            RawPyqSeed("p1-1", 2026, "Feb 2026", 3, true,
                "Derive Lens Maker’s equation for a thin convex lens of refractive index n placed in air.",
                "Consider refraction at first spherical surface (radius R₁) forming intermediate image I₁: n/v₁ − 1/u = (n − 1)/R₁. For second surface (radius R₂) taking I₁ as virtual object: 1/v − n/v₁ = (1 − n)/R₂. Adding both equations gives 1/v − 1/u = (n − 1)(1/R₁ − 1/R₂). Since 1/v − 1/u = 1/f, we obtain 1/f = (n − 1)(1/R₁ − 1/R₂)."),
            RawPyqSeed("p1-2", 2025, "Feb 2025", 3, true,
                "Derive the prism formula n = sin[(A + δₘ)/2] / sin(A/2) for a prism of refracting angle A.",
                "In quadrilateral AQNR, A + ∠QNR = 180°. In △QNR, r₁ + r₂ + ∠QNR = 180° ⇒ A = r₁ + r₂. Total deviation δ = (i − r₁) + (e − r₂) = i + e − A. At minimum deviation (δ = δₘ), i = e and r₁ = r₂ = r. Hence r = A/2 and i = (A + δₘ)/2. By Snell’s law, n = sin i / sin r = sin[(A + δₘ)/2] / sin(A/2)."),
            RawPyqSeed("p1-3", 2024, "Feb 2024", 2, false,
                "A double convex lens has radii of curvature 20 cm and 30 cm. If refractive index of glass is 1.5, find its focal length in air.",
                "Given R₁ = +20 cm, R₂ = −30 cm, n = 1.5. 1/f = (1.5 − 1)(1/20 − 1/(−30)) = 0.5 × (5/60) = 1/24. Therefore, f = +24 cm."),
            RawPyqSeed("p1-4", 2023, "Feb 2023", 2, false,
                "Define critical angle and state two necessary conditions for total internal reflection (TIR).",
                "Critical angle (i꜀) is the angle of incidence in the denser medium for which the angle of refraction in the rarer medium is 90°. Conditions: (1) Light must travel from optically denser to rarer medium. (2) Angle of incidence must exceed critical angle (i > i꜀)."),
            RawPyqSeed("p1-5", 2022, "Mar 2022", 3, false,
                "A ray of light is incident at 45° on an equilateral glass prism (A = 60°) and suffers minimum deviation. Calculate angle of minimum deviation and refractive index.",
                "At minimum deviation, i = e = 45°. δₘ = 2i − A = 2(45°) − 60° = 30°. Refractive index n = sin[(60° + 30°)/2] / sin(60°/2) = sin 45° / sin 30° = (1/√2) / (1/2) = √2 ≈ 1.414.")
        )
    ),
    ChapterSeed(
        id = "phy-2", subject = SubjectKey.PHYSICS, num = 2, unit = "Optics", date = "Dec 2 (Wed)",
        title = "Wave Optics",
        task = "Master Young’s Double Slit Experiment (YDSE) fringe width derivation and diffraction conditions.",
        formulas = listOf(
            "β = λD / d  [Fringe Width in YDSE]",
            "Constructive: Δx = nλ  |  Destructive: Δx = (2n − 1)λ/2",
            "Single Slit Minima: a sin θ = nλ",
            "Brewster’s Law: n = tan iₚ"
        ),
        corePyqs = listOf(
            RawPyqSeed("p2-1", 2026, "Feb 2026", 4, true,
                "Obtain an expression for fringe width (β) in Young’s Double Slit Experiment using analytical method.",
                "Path difference between waves from S₁ and S₂ at point P at distance y from center: Δx = S₂P − S₁P = yd/D (for d ≪ D). For nth bright fringe: yd/D = nλ ⇒ yₙ = nλD/d. For (n+1)th bright fringe: yₙ₊₁ = (n+1)λD/d. Fringe width β = yₙ₊₁ − yₙ = λD/d."),
            RawPyqSeed("p2-2", 2025, "Feb 2025", 2, true,
                "State Huygens’ principle and explain the construction of a spherical wavefront.",
                "Every point on a primary wavefront acts as a secondary source emitting secondary wavelets in all directions with speed of light. The forward envelope tangent to all secondary wavelets after time t gives the new wavefront."),
            RawPyqSeed("p2-3", 2024, "Feb 2024", 3, false,
                "In a biprism experiment, fringes of width 0.4 mm are observed at 1 m from slits. If wavelength is 6000 Å, find separation between coherent sources.",
                "Given β = 0.4 × 10⁻³ m, D = 1 m, λ = 6 × 10⁻⁷ m. Using β = λD/d ⇒ d = λD/β = (6 × 10⁻⁷ × 1) / (4 × 10⁻⁴) = 1.5 × 10⁻³ m = 1.5 mm."),
            RawPyqSeed("p2-4", 2023, "Feb 2023", 2, false,
                "State Brewster’s law. Show that reflected and refracted rays are perpendicular at polarizing angle.",
                "Brewster’s law: n = tan iₚ. By Snell’s law, n = sin iₚ / sin r. Equating gives cos iₚ = sin r = cos(90° − r) ⇒ iₚ + r = 90°, proving reflected and refracted rays are mutually perpendicular."),
            RawPyqSeed("p2-5", 2022, "Mar 2022", 2, false,
                "Distinguish between interference and diffraction of light (any two points).",
                "1) Interference is superposition of waves from two distinct coherent sources; diffraction is superposition of secondary wavelets from different parts of the same wavefront. 2) All bright fringes in interference have equal intensity; in diffraction intensity decreases rapidly.")
        )
    ),
    ChapterSeed(
        id = "phy-3", subject = SubjectKey.PHYSICS, num = 3, unit = "Electronics", date = "Dec 3 (Thu)",
        title = "Semiconductor Devices",
        task = "Study p-n junction diode characteristics, half-wave/full-wave rectification, and logic gates.",
        formulas = listOf(
            "Rectifier Ripple Frequency: f_out = f_in (Half-wave), f_out = 2f_in (Full-wave)",
            "α = I_C / I_E  |  β = I_C / I_B  |  β = α / (1 − α)",
            "NAND: Y = (A·B)̅  |  NOR: Y = (A+B)̅"
        ),
        corePyqs = listOf(
            RawPyqSeed("p3-1", 2026, "Feb 2026", 3, true,
                "Explain the working of a full-wave bridge rectifier with a neat circuit diagram and input/output waveforms.",
                "During positive half cycle, diodes D₁ and D₂ are forward biased while D₃ and D₄ are reverse biased, driving current through load R_L. During negative half cycle, D₃ and D₄ conduct while D₁ and D₂ are reverse biased, driving current through R_L in the same direction."),
            RawPyqSeed("p3-2", 2025, "Feb 2025", 2, true,
                "What is a Zener diode? Explain how it works as a voltage regulator.",
                "A Zener diode is a heavily doped p-n junction operated in reverse breakdown region. Beyond Zener voltage V_Z, large changes in current produce negligible change in voltage across the diode, maintaining constant voltage across parallel load R_L."),
            RawPyqSeed("p3-3", 2024, "Feb 2024", 2, false,
                "Draw logic symbol and write truth table for NAND and NOR gates.",
                "NAND: Y = 0 only when A = 1 and B = 1, else Y = 1. NOR: Y = 1 only when A = 0 and B = 0, else Y = 0."),
            RawPyqSeed("p3-4", 2023, "Feb 2023", 2, false,
                "Define α and β of a transistor and obtain the relation between them.",
                "α = I_C / I_E and β = I_C / I_B. Since I_E = I_B + I_C, dividing by I_C gives 1/α = 1/β + 1 ⇒ β = α / (1 − α)."),
            RawPyqSeed("p3-5", 2022, "Mar 2022", 2, false,
                "What is a photodiode? State its two applications.",
                "A photodiode is a reverse-biased p-n junction that converts optical signals into electrical current. Applications: optical counters, fiber-optic communication receivers.")
        )
    ),
    ChapterSeed(
        id = "phy-4", subject = SubjectKey.PHYSICS, num = 4, unit = "Current", date = "Dec 4 (Fri)",
        title = "Current Electricity",
        task = "Master potentiometer and meter bridge balance point derivations; solve Kirchhoff’s law numericals.",
        formulas = listOf(
            "∑I = 0 (KCL)  |  ∑E + ∑IR = 0 (KVL)",
            "Wheatstone Balance: R₁ / R₂ = R₃ / R₄",
            "Potentiometer: E₁ / E₂ = l₁ / l₂  |  r = R(l₁/l₂ − 1)"
        ),
        corePyqs = listOf(
            RawPyqSeed("p4-1", 2026, "Feb 2026", 3, true,
                "State Kirchhoff’s laws of electrical network and obtain balancing condition of Wheatstone bridge.",
                "KCL: Algebraic sum of currents at any junction is zero (∑I = 0). KVL: Algebraic sum of potential differences around any closed loop is zero. Applying KVL to loops ABDA and BCDB with I_g = 0 yields R₁/R₂ = R₃/R₄."),
            RawPyqSeed("p4-2", 2025, "Feb 2025", 3, true,
                "Describe how a potentiometer is used to determine internal resistance (r) of a cell.",
                "With key K₂ open, balance length l₁ gives E = kl₁. With K₂ closed across resistance R, balance length l₂ gives terminal V = kl₂. Since E = I(R + r) and V = IR, we get r = R(E/V − 1) = R(l₁/l₂ − 1)."),
            RawPyqSeed("p4-3", 2024, "Feb 2024", 2, false,
                "Define potential gradient of a potentiometer wire. On what factors does it depend?",
                "Potential gradient is potential drop per unit length of wire (K = V/L). It depends on current through wire, resistivity, and cross-sectional area."),
            RawPyqSeed("p4-4", 2023, "Feb 2023", 3, false,
                "Two cells of EMF 1.5 V and 2 V give balance lengths 60 cm and 80 cm respectively on a potentiometer. If first cell is replaced by unknown EMF giving 72 cm, find unknown EMF.",
                "E₁ / E₂ = l₁ / l₂ ⇒ 1.5 / E_x = 60 / 72 ⇒ E_x = (1.5 × 72) / 60 = 1.8 V."),
            RawPyqSeed("p4-5", 2022, "Mar 2022", 2, false,
                "State advantages of potentiometer over a voltmeter (any two).",
                "1) Potentiometer is a null-deflection instrument drawing zero current at balance, measuring true EMF. 2) Sensitivity can be increased by increasing wire length.")
        )
    ),
    ChapterSeed(
        id = "phy-5", subject = SubjectKey.PHYSICS, num = 5, unit = "Magnetism", date = "Dec 5 (Sat)",
        title = "Magnetic Effects of Electric Current",
        task = "Master cyclotron principle/frequency derivation and moving coil galvanometer torque.",
        formulas = listOf(
            "F = q(v × B)  |  r = mv / (qB)  |  f = qB / (2πm)",
            "τ = nIAB sin θ  |  I = (k / nAB)θ",
            "B_center = μ₀I / (2R)  |  B_solenoid = μ₀nI"
        ),
        corePyqs = listOf(
            RawPyqSeed("p5-1", 2026, "Feb 2026", 3, true,
                "Derive an expression for cyclotron frequency and maximum kinetic energy of ions accelerated in a cyclotron.",
                "Magnetic force provides centripetal force: qvB = mv²/r ⇒ r = mv/(qB). Time period T = 2πr/v = 2πm/(qB), so cyclotron frequency f = qB/(2πm). At exit radius R, v_max = qBR/m ⇒ KE_max = ½mv_max² = q²B²R²/(2m)."),
            RawPyqSeed("p5-2", 2025, "Feb 2025", 3, true,
                "Show that deflection produced in a moving coil galvanometer is directly proportional to current flowing through it.",
                "Deflecting torque τ_d = nIAB (in radial magnetic field). Restoring torque τ_r = kθ. At equilibrium, nIAB = kθ ⇒ I = (k/nAB)θ, hence θ ∝ I."),
            RawPyqSeed("p5-3", 2024, "Feb 2024", 2, false,
                "State Ampere’s circuital law and obtain magnetic field inside a long straight solenoid.",
                "∮ B·dl = μ₀I_enclosed. Applying to rectangular Amperian loop of length L with n turns/unit length gives BL = μ₀(nLI) ⇒ B = μ₀nI."),
            RawPyqSeed("p5-4", 2023, "Feb 2023", 2, false,
                "How is a moving coil galvanometer converted into an ammeter and a voltmeter?",
                "Ammeter: Connect a low resistance (shunt S = I_g G / (I − I_g)) in parallel. Voltmeter: Connect a high resistance (R = V/I_g − G) in series."),
            RawPyqSeed("p5-5", 2022, "Mar 2022", 3, false,
                "A galvanometer has resistance 50 Ω and gives full-scale deflection for 2 mA. How will you convert it into a voltmeter of range 0–10 V?",
                "R = (V / I_g) − G = (10 / 0.002) − 50 = 5000 − 50 = 4950 Ω connected in series.")
        )
    ),
    ChapterSeed(
        id = "phy-6", subject = SubjectKey.PHYSICS, num = 6, unit = "Magnetism", date = "Dec 6 (Sun)",
        title = "Electromagnetic Induction",
        task = "Master Faraday’s/Lenz’s laws and motional EMF derivations. Solve flux numericals.",
        formulas = listOf(
            "e = −dΦ/dt = −N(dΦ/dt)  [Faraday-Lenz Law]",
            "e = B l v  [Motional EMF]  |  e = ½ B ω l²  [Rotating Rod]",
            "e = −L(dI/dt)  |  U = ½ L I²"
        ),
        corePyqs = listOf(
            RawPyqSeed("p6-1", 2026, "Feb 2026", 3, true,
                "State Faraday’s laws of electromagnetic induction and Lenz’s law. Show that Lenz’s law obeys conservation of energy.",
                "1st Law: Whenever magnetic flux linked with a circuit changes, an EMF is induced. 2nd Law: e = −dΦ/dt. Lenz’s law: Induced current opposes the cause producing it. Mechanical work done against this opposition is converted into electrical energy, conserving total energy."),
            RawPyqSeed("p6-2", 2025, "Feb 2025", 3, true,
                "Derive an expression for motional EMF induced in a straight conductor moving perpendicular to a uniform magnetic field.",
                "Flux enclosed Φ = B·A = B l x. By Faraday’s law, |e| = dΦ/dt = B l (dx/dt) = B l v."),
            RawPyqSeed("p6-3", 2024, "Feb 2024", 2, false,
                "Define self-inductance of a coil and state its SI unit and dimensions.",
                "Self-inductance L is the induced EMF per unit rate of change of current (L = −e / (dI/dt)). SI unit: henry (H). Dimensions: [M¹ L² T⁻² A⁻²]."),
            RawPyqSeed("p6-4", 2023, "Feb 2023", 3, false,
                "Derive an expression for magnetic energy stored in an inductor carrying current I.",
                "Work done against back EMF: dW = |e| I dt = L I dI. Integrating from 0 to I gives U = ∫₀ᴵ L I dI = ½ L I²."),
            RawPyqSeed("p6-5", 2022, "Mar 2022", 2, false,
                "A coil of 100 turns has area 0.02 m² and is placed perpendicular to a magnetic field changing from 0.1 T to 0.5 T in 0.2 s. Find induced EMF.",
                "e = N A (ΔB / Δt) = 100 × 0.02 × (0.4 / 0.2) = 4 V.")
        )
    ),
    ChapterSeed(
        id = "phy-7", subject = SubjectKey.PHYSICS, num = 7, unit = "AC Circuits", date = "Dec 7 (Mon)",
        title = "Alternating Current",
        task = "Learn RMS/peak value relations, resonance condition, and LC oscillations from PYQs.",
        formulas = listOf(
            "I_rms = I₀ / √2 = 0.707 I₀  |  E_rms = E₀ / √2",
            "Z = √[R² + (X_L − X_C)²]  |  X_L = 2πfL, X_C = 1/(2πfC)",
            "f_r = 1 / (2π√LC)  |  cos φ = R / Z"
        ),
        corePyqs = listOf(
            RawPyqSeed("p7-1", 2026, "Feb 2026", 3, true,
                "Obtain an expression for impedance (Z) and phase angle (φ) in a series LCR AC circuit using phasor diagram.",
                "Resultant voltage E₀ = √[V_R² + (V_L − V_C)²] = I₀√[R² + (X_L − X_C)²]. Hence impedance Z = E₀/I₀ = √[R² + (X_L − X_C)²] and tan φ = (X_L − X_C)/R."),
            RawPyqSeed("p7-2", 2025, "Feb 2025", 2, true,
                "What is series resonance in an LCR circuit? Derive expression for resonant frequency.",
                "At resonance, X_L = X_C so impedance Z = R is minimum and current is maximum. 2πf_r L = 1/(2πf_r C) ⇒ f_r = 1 / (2π√LC)."),
            RawPyqSeed("p7-3", 2024, "Feb 2024", 2, false,
                "Define RMS value of alternating current and prove I_rms = I₀ / √2.",
                "RMS current is steady current producing same heat in same resistor in one complete cycle. I_rms² = (1/T)∫₀ᵀ I₀² sin²(ωt) dt = I₀²/2 ⇒ I_rms = I₀/√2."),
            RawPyqSeed("p7-4", 2023, "Feb 2023", 2, false,
                "What is wattless current? When is current in an AC circuit wattless?",
                "Current component that consumes zero average power over a cycle (P_avg = E_rms I_rms cos φ = 0). It occurs in purely inductive or purely capacitive circuits where φ = ±90°."),
            RawPyqSeed("p7-5", 2022, "Mar 2022", 3, false,
                "A 100 Ω resistor, 0.5 H inductor, and 20 μF capacitor are connected in series to 220 V, 50 Hz AC. Find impedance Z.",
                "X_L = 2π(50)(0.5) = 157.08 Ω; X_C = 1/(2π×50×20×10⁻⁶) = 159.15 Ω. Z = √[100² + (157.08 − 159.15)²] ≈ 100.02 Ω.")
        )
    ),
    ChapterSeed(
        id = "phy-8", subject = SubjectKey.PHYSICS, num = 8, unit = "Modern Physics", date = "Dec 8 (Tue)",
        title = "Dual Nature of Radiation & Matter",
        task = "DeBroglie wavelength formula applications, photoelectric effect Einstein equation numericals.",
        formulas = listOf(
            "hν = φ₀ + KE_max = hν₀ + eV₀  [Einstein Equation]",
            "λ = h / p = h / (mv) = h / √(2m·KE)",
            "λ_electron = 12.27 / √V  Å"
        ),
        corePyqs = listOf(
            RawPyqSeed("p8-1", 2026, "Feb 2026", 3, true,
                "State Einstein’s photoelectric equation and explain any two characteristics of photoelectric effect using it.",
                "hν = φ₀ + ½mv_max². (1) If ν < ν₀, KE_max becomes negative, so no emission occurs below threshold frequency. (2) Increasing intensity increases photon count, increasing photocurrent linearly without changing KE_max."),
            RawPyqSeed("p8-2", 2025, "Feb 2025", 2, true,
                "Derive de Broglie wavelength of an electron accelerated through potential difference V.",
                "KE = eV ⇒ p = √(2meV). By de Broglie relation λ = h/p = h / √(2meV) ≈ 12.27 / √V Å."),
            RawPyqSeed("p8-3", 2024, "Feb 2024", 2, false,
                "Define threshold frequency and photoelectric work function.",
                "Threshold frequency (ν₀) is minimum incident frequency needed to eject electrons. Work function (φ₀ = hν₀) is minimum energy required to liberate an electron from metal surface."),
            RawPyqSeed("p8-4", 2023, "Feb 2023", 3, false,
                "Work function of cesium is 2.14 eV. Find threshold frequency and stopping potential for incident light of wavelength 4000 Å.",
                "ν₀ = φ₀/h = (2.14 × 1.6 × 10⁻¹⁹) / (6.63 × 10⁻³⁴) = 5.16 × 10¹⁴ Hz. E = hc/λ = 12420/4000 = 3.105 eV ⇒ V₀ = (3.105 − 2.14) = 0.965 V."),
            RawPyqSeed("p8-5", 2022, "Mar 2022", 2, false,
                "Calculate de Broglie wavelength of an electron accelerated by 100 V.",
                "λ = 12.27 / √100 = 1.227 Å = 1.227 × 10⁻¹⁰ m.")
        )
    ),
    ChapterSeed(
        id = "phy-9", subject = SubjectKey.PHYSICS, num = 9, unit = "Modern Physics", date = "Dec 9 (Wed)",
        title = "Atoms, Molecules, and Nuclei",
        task = "Bohr model radius/velocity/energy expressions, radioactive decay law, and half-life derivations.",
        formulas = listOf(
            "rₙ = (ε₀ h² n²) / (π m Z e²)  ⇒  rₙ ∝ n²",
            "Eₙ = −13.6 (Z² / n²) eV",
            "N = N₀ e⁻λᵗ  |  T₁/₂ = 0.693 / λ"
        ),
        corePyqs = listOf(
            RawPyqSeed("p9-1", 2026, "Feb 2026", 3, true,
                "State Bohr’s postulates for hydrogen atom and derive an expression for radius of nth Bohr orbit.",
                "Postulates: (1) Centripetal force by Coulomb attraction: mv²/r = e²/(4πε₀r²). (2) Angular momentum quantization: mvr = nh/(2π). (3) Radiation emitted during transition: hν = Eᵢ − E_f. Eliminating v gives rₙ = ε₀h²n² / (πme²)."),
            RawPyqSeed("p9-2", 2025, "Feb 2025", 3, true,
                "State law of radioactive decay and derive N = N₀ e⁻λᵗ. Obtain relation between half-life and decay constant.",
                "dN/dt = −λN ⇒ dN/N = −λ dt. Integrating from N₀ to N gives ln(N/N₀) = −λt ⇒ N = N₀e⁻λᵗ. At t = T₁/₂, N = N₀/2 ⇒ e^(λT₁/₂) = 2 ⇒ T₁/₂ = 0.693/λ."),
            RawPyqSeed("p9-3", 2024, "Feb 2024", 2, false,
                "Show that radius of Bohr orbit is directly proportional to square of principal quantum number.",
                "From rₙ = (ε₀h² / πme²) n², all terms inside bracket are constants, therefore rₙ ∝ n²."),
            RawPyqSeed("p9-4", 2023, "Feb 2023", 3, false,
                "Calculate shortest and longest wavelength in Balmer series of hydrogen spectrum (R = 1.097 × 10⁷ m⁻¹).",
                "Longest (n=3 to 2): 1/λ_max = R(1/4 − 1/9) = 5R/36 ⇒ λ_max = 6563 Å. Shortest (n=∞ to 2): 1/λ_min = R/4 ⇒ λ_min = 3646 Å."),
            RawPyqSeed("p9-5", 2022, "Mar 2022", 2, false,
                "Define mass defect and nuclear binding energy.",
                "Mass defect Δm = [Z·mₚ + (A − Z)mₙ] − M. Binding energy BE = Δm · c² is energy required to completely separate nucleons.")
        )
    ),
    ChapterSeed(
        id = "phy-10", subject = SubjectKey.PHYSICS, num = 10, unit = "Mechanics", date = "Dec 10 (Thu)",
        title = "Rotational Dynamics",
        task = "Moment of inertia theorems (parallel/perpendicular axes), banking of roads derivation.",
        formulas = listOf(
            "I = I_c + Mh²  [Parallel Axes]  |  I_z = I_x + I_y  [Perpendicular Axes]",
            "v_max = √(rg tan θ)  [Smooth Banked Road]",
            "L = Iω  |  τ = Iα  |  KE_rot = ½ I ω²"
        ),
        corePyqs = listOf(
            RawPyqSeed("p10-1", 2026, "Feb 2026", 3, true,
                "State and prove theorem of parallel axes for moment of inertia.",
                "I = I_c + Mh². Proof: For mass element dm at distance x from CM axis, distance from parallel axis is (x + h). I = ∫(x + h)² dm = ∫x² dm + h²∫dm + 2h∫x dm = I_c + Mh² + 0 (since ∫x dm = 0 about CM)."),
            RawPyqSeed("p10-2", 2025, "Feb 2025", 3, true,
                "Derive expression for maximum safe speed of a vehicle on a banked curved road (neglecting friction).",
                "Vertical balance: N cos θ = mg. Horizontal centripetal force: N sin θ = mv²/r. Dividing gives tan θ = v²/(rg) ⇒ v_max = √(rg tan θ)."),
            RawPyqSeed("p10-3", 2024, "Feb 2024", 2, false,
                "State law of conservation of angular momentum and give one example.",
                "When net external torque τ_ext = 0, total angular momentum L = Iω remains constant. Example: Ballet dancer spins faster by pulling arms inward (I decreases, ω increases)."),
            RawPyqSeed("p10-4", 2023, "Feb 2023", 3, false,
                "Derive expression for kinetic energy of a rotating body with uniform angular velocity ω.",
                "KE = ∑ ½ mᵢ vᵢ² = ∑ ½ mᵢ (rᵢω)² = ½ (∑ mᵢ rᵢ²) ω² = ½ I ω²."),
            RawPyqSeed("p10-5", 2022, "Mar 2022", 2, false,
                "A flywheel of moment of inertia 2 kg·m² rotates at 10 rad/s. Calculate its rotational kinetic energy and angular momentum.",
                "KE = ½ I ω² = ½(2)(10)² = 100 J. Angular momentum L = Iω = 2 × 10 = 20 kg·m²/s.")
        )
    ),
    ChapterSeed(
        id = "phy-11", subject = SubjectKey.PHYSICS, num = 11, unit = "Mechanics", date = "Dec 11 (Fri)",
        title = "Oscillations",
        task = "Differential equation of simple harmonic motion (SHM), energy in SHM, simple pendulum.",
        formulas = listOf(
            "d²x/dt² + ω²x = 0  [Differential Equation of Linear SHM]",
            "v = ω√(A² − x²)  |  a = −ω²x",
            "TE = KE + PE = ½ k A² = ½ m ω² A²  |  T = 2π√(L/g)"
        ),
        corePyqs = listOf(
            RawPyqSeed("p11-1", 2026, "Feb 2026", 3, true,
                "Obtain differential equation of linear SHM and hence derive expressions for velocity and displacement.",
                "F = −kx ⇒ m(d²x/dt²) + kx = 0 ⇒ d²x/dt² + ω²x = 0 (where ω² = k/m). Integrating v(dv/dx) = −ω²x gives v = ω√(A² − x²). Integrating dx/√(A² − x²) = ω dt gives x = A sin(ωt + α)."),
            RawPyqSeed("p11-2", 2025, "Feb 2025", 3, true,
                "Obtain expressions for kinetic energy, potential energy, and total energy of a particle performing linear SHM.",
                "KE = ½mv² = ½mω²(A² − x²). PE = ∫₀ˣ kx dx = ½mω²x². Total Energy TE = KE + PE = ½mω²A² (constant, independent of x)."),
            RawPyqSeed("p11-3", 2024, "Feb 2024", 3, false,
                "Define ideal simple pendulum and derive expression for its periodic time T = 2π√(L/g).",
                "Restoring force F = −mg sin θ ≈ −mg(x/L). Acceleration a = −(g/L)x = −ω²x ⇒ ω = √(g/L) ⇒ T = 2π/ω = 2π√(L/g)."),
            RawPyqSeed("p11-4", 2023, "Feb 2023", 2, false,
                "Define seconds pendulum and calculate its length on Earth (g = 9.8 m/s²).",
                "A simple pendulum of period T = 2 s is a seconds pendulum. L = gT²/(4π²) = (9.8 × 4)/(4 × 9.87) ≈ 0.993 m."),
            RawPyqSeed("p11-5", 2022, "Mar 2022", 2, false,
                "At what distance from mean position is kinetic energy equal to potential energy in SHM of amplitude 10 cm?",
                "KE = PE ⇒ ½mω²(A² − x²) = ½mω²x² ⇒ 2x² = A² ⇒ x = A/√2 = 10/1.414 = 7.07 cm.")
        )
    ),
    ChapterSeed(
        id = "phy-12", subject = SubjectKey.PHYSICS, num = 12, unit = "Mechanics", date = "Dec 12 (Sat)",
        title = "Superposition of Waves",
        task = "Stationary waves on strings/pipes, air columns, beats phenomena theory and numericals.",
        formulas = listOf(
            "v = √(T / m)  |  nₚ = (p / 2l)√(T / m)  [Stretched String]",
            "Closed Pipe: n = (2p − 1)v / (4L)  |  Open Pipe: n = pv / (2L)",
            "Beat Frequency: N = |n₁ − n₂|"
        ),
        corePyqs = listOf(
            RawPyqSeed("p12-1", 2026, "Feb 2026", 4, true,
                "Derive analytical expression for formation of stationary waves on a stretched string and show that nodes and antinodes are equally spaced.",
                "y₁ = A sin(ωt − kx), y₂ = A sin(ωt + kx). Resultant y = y₁ + y₂ = 2A cos(kx) sin(ωt). Amplitude R = 2A cos(kx) = 0 at x = λ/4, 3λ/4... (nodes, spacing λ/2) and maximum at x = 0, λ/2, λ... (antinodes, spacing λ/2)."),
            RawPyqSeed("p12-2", 2025, "Feb 2025", 3, true,
                "Show that only odd harmonics are present in an air column vibrating in a pipe closed at one end.",
                "For closed pipe of length L, fundamental L = λ/4 ⇒ n = v/(4L). First overtone L = 3λ₁/4 ⇒ n₁ = 3v/(4L) = 3n. Second overtone n₂ = 5n. Hence ratio is 1 : 3 : 5 (only odd harmonics)."),
            RawPyqSeed("p12-3", 2024, "Feb 2024", 3, false,
                "Show that all harmonics are present in a pipe open at both ends.",
                "Fundamental L = λ/2 ⇒ n = v/(2L). First overtone L = λ₁ ⇒ n₁ = 2n. Second overtone n₂ = 3n. Ratio 1 : 2 : 3 confirms all harmonics are present."),
            RawPyqSeed("p12-4", 2023, "Feb 2023", 2, false,
                "What are beats? State two applications of beats.",
                "Periodic waxing and waning of sound intensity due to superposition of two waves of slightly different frequencies. Applications: tuning musical instruments, determining unknown frequency."),
            RawPyqSeed("p12-5", 2022, "Mar 2022", 2, false,
                "State laws of vibrating strings.",
                "1) Law of length: n ∝ 1/l. 2) Law of tension: n ∝ √T. 3) Law of linear density: n ∝ 1/√m.")
        )
    ),
    ChapterSeed(
        id = "phy-13", subject = SubjectKey.PHYSICS, num = 13, unit = "Mechanics", date = "Dec 13 (Sun)",
        title = "Gravitation & Mechanical Properties",
        task = "Kepler’s laws, escape velocity derivation, surface tension/viscosity basics.",
        formulas = listOf(
            "v_e = √(2GM / R) = √(2gR)  |  v_c = √(GM / (R + h))",
            "T² ∝ r³  [Kepler’s Third Law]",
            "T = F / l = dW / dA  |  ΔP = 2T / r (Drop), 4T / r (Bubble)"
        ),
        corePyqs = listOf(
            RawPyqSeed("p13-1", 2026, "Feb 2026", 3, true,
                "Derive an expression for escape velocity of a satellite from the surface of the Earth.",
                "Total energy on surface = ½mv_e² − GMm/R. At infinity, TE = 0. Equating ½mv_e² = GMm/R ⇒ v_e = √(2GM/R) = √(2gR) ≈ 11.2 km/s."),
            RawPyqSeed("p13-2", 2025, "Feb 2025", 3, true,
                "Derive relation between surface tension and surface energy of a liquid.",
                "Consider rectangular frame with movable wire of length l. Force F = 2Tl (two surfaces). Work done in displacing by dx: dW = 2Tl dx = T · dA ⇒ T = dW / dA."),
            RawPyqSeed("p13-3", 2024, "Feb 2024", 2, false,
                "State Kepler’s three laws of planetary motion.",
                "1) Law of orbits: Planets move in elliptical orbits with Sun at one focus. 2) Law of areas: dA/dt = constant. 3) Law of periods: T² ∝ r³."),
            RawPyqSeed("p13-4", 2023, "Feb 2023", 2, false,
                "Derive expression for excess pressure inside a liquid drop.",
                "Equating outward pressure force ΔP·πr² to inward surface tension force T·2πr gives ΔP = 2T/r."),
            RawPyqSeed("p13-5", 2022, "Mar 2022", 2, false,
                "State Stokes’ law and define terminal velocity.",
                "Stokes’ law: Viscous force F = 6πηrv. Terminal velocity is constant maximum velocity attained when downward weight equals upward buoyant plus viscous force.")
        )
    )
)
