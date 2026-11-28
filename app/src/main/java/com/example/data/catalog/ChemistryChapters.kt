package com.example.data.catalog

import com.example.data.model.ChapterSeed
import com.example.data.model.RawPyqSeed
import com.example.data.model.SubjectKey

internal val CHEMISTRY_CHAPTER_SEEDS: List<ChapterSeed> = listOf(
    ChapterSeed(
        id = "chem-1", subject = SubjectKey.CHEMISTRY, num = 1, unit = "Physical", date = "Nov 15 (Sun)",
        title = "Solutions",
        task = "Write all formula definitions; solve 15 numerical PYQs (colligative properties, molar mass).",
        formulas = listOf(
            "ΔP / P₁° = x₂ = (W₂ × M₁) / (M₂ × W₁)  [Raoult’s Law]",
            "ΔT_b = K_b · m  |  ΔT_f = K_f · m",
            "π = C R T = (W₂ R T) / (M₂ V)  |  i = ΔT_obs / ΔT_calc"
        ),
        corePyqs = listOf(
            RawPyqSeed("c1-1", 2026, "Feb 2026", 3, true,
                "Derive the relation between elevation of boiling point (ΔT_b) and molar mass (M₂) of a non-volatile solute.",
                "ΔT_b = K_b · m. Molality m = (W₂ × 1000) / (M₂ × W₁). Substituting gives ΔT_b = (1000 K_b W₂) / (M₂ W₁) ⇒ M₂ = (1000 K_b W₂) / (ΔT_b W₁)."),
            RawPyqSeed("c1-2", 2025, "Feb 2025", 2, true,
                "State Henry’s law and Raoult’s law for solutions of non-volatile solutes.",
                "Henry’s law: Solubility of a gas in liquid is directly proportional to pressure of gas above solution (S = K_H · P). Raoult’s law: Relative lowering of vapour pressure equals mole fraction of solute ((P₁° − P₁)/P₁° = x₂)."),
            RawPyqSeed("c1-3", 2024, "Feb 2024", 3, false,
                "A solution containing 0.73 g of camphor (M = 152 g/mol) in 36.8 g of acetone boils at 56.55 °C. If boiling point of pure acetone is 56.30 °C, find K_b of acetone.",
                "ΔT_b = 56.55 − 56.30 = 0.25 K. m = (0.73 / 152) / 0.0368 = 0.1305 mol/kg. K_b = ΔT_b / m = 0.25 / 0.1305 = 1.915 K·kg·mol⁻¹."),
            RawPyqSeed("c1-4", 2023, "Feb 2023", 2, false,
                "Define isotonic, hypertonic, and hypotonic solutions.",
                "Isotonic: Solutions having same osmotic pressure at same temperature. Hypertonic: Higher osmotic pressure. Hypotonic: Lower osmotic pressure."),
            RawPyqSeed("c1-5", 2022, "Mar 2022", 2, false,
                "Calculate osmotic pressure of 5% (w/v) glucose solution (M = 180 g/mol) at 300 K (R = 0.0821 L·atm·K⁻¹·mol⁻¹).",
                "5% w/v means 5 g in 0.1 L. π = (W₂ R T) / (M₂ V) = (5 × 0.0821 × 300) / (180 × 0.1) = 6.84 atm.")
        )
    ),
    ChapterSeed(
        id = "chem-2", subject = SubjectKey.CHEMISTRY, num = 2, unit = "Physical", date = "Nov 16 (Mon)",
        title = "Electrochemistry",
        task = "Memorize Nernst equation & Faraday’s laws; solve 15 numerical PYQs (cell potential, resistance).",
        formulas = listOf(
            "E_cell = E°_cell − (0.0592 / n) log₁₀ Q  (at 298 K)",
            "Λ_m = (1000 × κ) / C  |  Λ°_m = ν₊λ°₊ + ν₋λ°₋",
            "ΔG° = −n F E°_cell  |  W = (E_eq × I × t) / 96500"
        ),
        corePyqs = listOf(
            RawPyqSeed("c2-1", 2026, "Feb 2026", 3, true,
                "State Kohlrausch’s law of independent migration of ions and write two applications.",
                "At infinite dilution, each ion migrates independently and makes a definite contribution to total molar conductivity (Λ°_m = ν₊λ°₊ + ν₋λ°₋). Applications: (1) Calculating Λ°_m of weak electrolytes. (2) Determining degree of dissociation α = Λ_m / Λ°_m."),
            RawPyqSeed("c2-2", 2025, "Feb 2025", 3, true,
                "Calculate E_cell at 298 K for Zn(s) | Zn²⁺(0.1 M) || Cu²⁺(1.0 M) | Cu(s), given E°_Zn = −0.76 V and E°_Cu = +0.34 V.",
                "E°_cell = 0.34 − (−0.76) = 1.10 V, n = 2. E_cell = 1.10 − (0.0592/2) log₁₀(0.1 / 1.0) = 1.10 − 0.0296(−1) = 1.1296 V."),
            RawPyqSeed("c2-3", 2024, "Feb 2024", 2, false,
                "State Faraday’s first and second laws of electrolysis.",
                "1st Law: Mass deposited W ∝ Q (W = ZIt). 2nd Law: When same quantity of electricity passes through different electrolytes, masses deposited are proportional to their chemical equivalent weights."),
            RawPyqSeed("c2-4", 2023, "Feb 2023", 3, false,
                "Write cell reactions and neat labelled diagram of H₂–O₂ fuel cell.",
                "Anode: 2H₂(g) + 4OH⁻(aq) → 4H₂O(l) + 4e⁻. Cathode: O₂(g) + 2H₂O(l) + 4e⁻ → 4OH⁻(aq). Overall: 2H₂(g) + O₂(g) → 2H₂O(l)."),
            RawPyqSeed("c2-5", 2022, "Mar 2022", 2, false,
                "Molar conductivity of 0.02 M KCl at 298 K is 138.3 Ω⁻¹cm²mol⁻¹. Calculate its conductivity κ.",
                "κ = (Λ_m × C) / 1000 = (138.3 × 0.02) / 1000 = 2.766 × 10⁻³ Ω⁻¹cm⁻¹.")
        )
    ),
    ChapterSeed(
        id = "chem-3", subject = SubjectKey.CHEMISTRY, num = 3, unit = "Physical", date = "Nov 17 (Tue)",
        title = "Chemical Kinetics",
        task = "Learn integrated rate equations & half-life formulas; solve 15 numerical PYQs (order of reaction).",
        formulas = listOf(
            "k = (2.303 / t) log₁₀ ([A]₀ / [A]ₜ)  [First Order]",
            "t₁/₂ = 0.693 / k  [First Order]  |  t₁/₂ = [A]₀ / (2k)  [Zero Order]",
            "k = A e^(−Eₐ / RT)  |  log(k₂/k₁) = (Eₐ / 2.303 R)(1/T₁ − 1/T₂)"
        ),
        corePyqs = listOf(
            RawPyqSeed("c3-1", 2026, "Feb 2026", 3, true,
                "Derive integrated rate law for a first-order reaction A → Products and show that half-life is independent of initial concentration.",
                "−d[A]/dt = k[A] ⇒ −d[A]/[A] = k dt. Integrating from [A]₀ to [A]ₜ gives k = (2.303/t) log₁₀([A]₀/[A]ₜ). At t = t₁/₂, [A]ₜ = [A]₀/2 ⇒ t₁/₂ = (2.303 log₁₀ 2)/k = 0.693/k, independent of [A]₀."),
            RawPyqSeed("c3-2", 2025, "Feb 2025", 2, true,
                "Distinguish between order and molecularity of a chemical reaction (any two points).",
                "1) Order is an experimental quantity (can be zero or fractional); molecularity is theoretical and always a positive integer. 2) Order applies to overall reaction; molecularity applies only to elementary steps."),
            RawPyqSeed("c3-3", 2024, "Feb 2024", 3, false,
                "A first-order reaction is 75% complete in 60 minutes. Calculate its rate constant and half-life.",
                "k = (2.303/60) log₁₀(100/25) = (2.303 × 0.6021)/60 = 0.0231 min⁻¹. t₁/₂ = 0.693 / 0.0231 = 30 min."),
            RawPyqSeed("c3-4", 2023, "Feb 2023", 2, false,
                "What is a pseudo-first-order reaction? Give one example.",
                "A higher-order reaction that behaves as first order because one reactant is in large excess. Example: Acid hydrolysis of ethyl acetate (CH₃COOC₂H₅ + H₂O → CH₃COOH + C₂H₅OH)."),
            RawPyqSeed("c3-5", 2022, "Mar 2022", 2, false,
                "Write Arrhenius equation and explain the terms involved.",
                "k = A · e^(−Eₐ / RT), where k = rate constant, A = frequency factor, Eₐ = activation energy, R = gas constant, T = absolute temperature.")
        )
    ),
    ChapterSeed(
        id = "chem-4", subject = SubjectKey.CHEMISTRY, num = 4, unit = "Inorganic", date = "Nov 18 (Wed)",
        title = "p-Block Elements (Groups 16, 17, 18)",
        task = "Skip heavy text; open PYQs, list recurring “Give reasons” & anomalies (e.g., fluorine anomalies), study only those.",
        formulas = listOf(
            "Acidic strength: HF < HCl < HBr < HI  |  H₂O < H₂S < H₂Se < H₂Te",
            "Oxoacids of Cl: HOCl < HClO₂ < HClO₃ < HClO₄",
            "Interhalogens: XX′ (linear), XX′₃ (T-shaped), XX′₅ (Square pyramidal)"
        ),
        corePyqs = listOf(
            RawPyqSeed("c4-1", 2026, "Feb 2026", 2, true,
                "Give reasons: (a) Fluorine shows only −1 oxidation state. (b) H₂O is a liquid while H₂S is a gas at room temperature.",
                "(a) Fluorine is the most electronegative element and lacks vacant d-orbitals in its valence shell. (b) Water molecules associate via strong intermolecular hydrogen bonding, whereas H₂S has weak van der Waals forces."),
            RawPyqSeed("c4-2", 2025, "Feb 2025", 2, true,
                "Explain anomalous behaviour of oxygen (any two points).",
                "1) Oxygen is a diatomic gas (O₂) while other group 16 elements are polyatomic solids. 2) Oxygen exhibits maximum covalency of 2 (or 4) due to absence of d-orbitals."),
            RawPyqSeed("c4-3", 2024, "Feb 2024", 2, false,
                "What are interhalogen compounds? Draw structure of ClF₃.",
                "Compounds formed by reaction of two different halogens (XX′ₙ). ClF₃ has bent T-shaped geometry (sp³d hybridization with 2 equatorial lone pairs)."),
            RawPyqSeed("c4-4", 2023, "Feb 2023", 2, false,
                "Write chemical reactions for preparation of XeF₂ and XeF₄.",
                "Xe(excess) + F₂ → XeF₂ (673 K, 1 bar). Xe + 2F₂ (1:5 ratio) → XeF₄ (873 K, 7 bar)."),
            RawPyqSeed("c4-5", 2022, "Mar 2022", 2, false,
                "Why are halogens strong oxidizing agents?",
                "Due to low bond dissociation enthalpy, high electronegativity, and high negative electron gain enthalpy, halogens readily accept an electron to form X⁻ ions.")
        )
    ),
    ChapterSeed(
        id = "chem-5", subject = SubjectKey.CHEMISTRY, num = 5, unit = "Inorganic", date = "Nov 19 (Thu)",
        title = "d- and f-Block Elements",
        task = "Focus on Lanthanoid contraction, magnetic moment formula, and colored ions from PYQs.",
        formulas = listOf(
            "μ = √[n(n + 2)] BM  [Spin-only Magnetic Moment]",
            "Lanthanoid Contraction: Steady decrease in atomic/ionic radii from La³⁺ to Lu³⁺",
            "KMnO₄ (MnO₄⁻, +7) & K₂Cr₂O₇ (Cr₂O₇²⁻, +6) Oxidizing Reactions"
        ),
        corePyqs = listOf(
            RawPyqSeed("c5-1", 2026, "Feb 2026", 3, true,
                "What is lanthanoid contraction? Explain its cause and state any two consequences.",
                "Steady decrease in atomic and ionic radii with increasing atomic number from La to Lu. Cause: Poor shielding effect of 4f electrons. Consequences: (1) Almost identical radii of Zr (160 pm) and Hf (159 pm). (2) Basicity of lanthanoid hydroxides decreases from La(OH)₃ to Lu(OH)₃."),
            RawPyqSeed("c5-2", 2025, "Feb 2025", 2, true,
                "Calculate spin-only magnetic moment of Fe²⁺ (Z = 26) and Mn²⁺ (Z = 25).",
                "Fe²⁺ (3d⁶): n = 4 unpaired e⁻ ⇒ μ = √[4(4+2)] = √24 = 4.90 BM. Mn²⁺ (3d⁵): n = 5 unpaired e⁻ ⇒ μ = √[5(5+2)] = √35 = 5.92 BM."),
            RawPyqSeed("c5-3", 2024, "Feb 2024", 2, false,
                "Why do transition metal compounds show colour and catalytic activity?",
                "Colour: Presence of unpaired d-electrons allows d–d transition by absorbing visible light. Catalysis: Variable oxidation states and ability to form unstable intermediates."),
            RawPyqSeed("c5-4", 2023, "Feb 2023", 2, false,
                "What are interstitial compounds? State two properties.",
                "Compounds formed when small atoms (H, C, N) occupy interstitial voids in transition metal crystal lattices. Properties: High melting points, very hard, retain metallic conductivity."),
            RawPyqSeed("c5-5", 2022, "Mar 2022", 2, false,
                "Distinguish between lanthanoids and actinoids (any two points).",
                "1) Lanthanoids involve filling of 4f orbitals; actinoids involve 5f orbitals. 2) Except promethium, lanthanoids are non-radioactive; all actinoids are radioactive.")
        )
    ),
    ChapterSeed(
        id = "chem-6", subject = SubjectKey.CHEMISTRY, num = 6, unit = "Inorganic", date = "Nov 20 (Fri)",
        title = "Coordination Compounds",
        task = "Master IUPAC naming rules and Werner’s / Valence Bond Theory core questions from past 5 years.",
        formulas = listOf(
            "EAN = Z − O.S. + 2 × (Coordination Number)",
            "Strong field (CN⁻, CO, en) → Low spin  |  Weak field (H₂O, F⁻, Cl⁻) → High spin",
            "IUPAC Order: Cation → Alphabetical Ligands → Metal (Roman O.S.) → Anion"
        ),
        corePyqs = listOf(
            RawPyqSeed("c6-1", 2026, "Feb 2026", 3, true,
                "On the basis of Valence Bond Theory (VBT), explain geometry and magnetic nature of [Co(NH₃)₆]³⁺ and [CoF₆]³⁻.",
                "[Co(NH₃)₆]³⁺: NH₃ is strong field ligand, pairs 3d⁶ electrons ⇒ d²sp³ hybridization, octahedral, diamagnetic (n=0). [CoF₆]³⁻: F⁻ is weak field ligand, no pairing ⇒ sp³d² hybridization, octahedral, paramagnetic (n=4, μ = 4.90 BM)."),
            RawPyqSeed("c6-2", 2025, "Feb 2025", 2, true,
                "Write IUPAC names of: (a) K₃[Fe(C₂O₄)₃]  (b) [Pt(NH₃)₂Cl₂].",
                "(a) Potassium trioxalatoferrate(III). (b) Diamminedichloridoplatinum(II)."),
            RawPyqSeed("c6-3", 2024, "Feb 2024", 2, false,
                "Calculate Effective Atomic Number (EAN) of Fe in [Fe(CN)₆]⁴⁻ (Z = 26).",
                "Oxidation state of Fe = +2, CN = 6. EAN = 26 − 2 + 2(6) = 36 (equals Kr)."),
            RawPyqSeed("c6-4", 2023, "Feb 2023", 2, false,
                "Define ambidentate ligand and linkage isomerism with an example.",
                "Ambidentate ligand can coordinate through two different donor atoms (e.g., NO₂⁻ via N or O). Linkage isomerism: [Co(NH₃)₅(NO₂)]Cl₂ and [Co(NH₃)₅(ONO)]Cl₂."),
            RawPyqSeed("c6-5", 2022, "Mar 2022", 2, false,
                "State postulates of Werner’s theory of coordination compounds.",
                "Metals exhibit two valencies: primary (ionizable, satisfied by anions) and secondary (non-ionizable, fixed coordination number directed in space).")
        )
    ),
    ChapterSeed(
        id = "chem-7", subject = SubjectKey.CHEMISTRY, num = 7, unit = "Organic", date = "Nov 21 (Sat)",
        title = "Halogen Derivatives",
        task = "Make a list of SN1 vs SN2 differences; solve past board conversion series and “What happens when”.",
        formulas = listOf(
            "SN2: 1-step, inversion (Walden), CH₃X > 1° > 2° > 3°",
            "SN1: 2-step, carbocation + racemization, 3° > 2° > 1° > CH₃X",
            "Wurtz: 2R−X + 2Na → R−R + 2NaX  |  Finkelstein: R−Cl + NaI → R−I + NaCl"
        ),
        corePyqs = listOf(
            RawPyqSeed("c7-1", 2026, "Feb 2026", 3, true,
                "Explain SN2 mechanism of alkaline hydrolysis of methyl bromide with energy profile and stereochemistry.",
                "Single-step concerted mechanism where OH⁻ attacks carbon from back side opposite to C–Br bond, forming pentacoordinate transition state and yielding methanol with 100% inversion of configuration. Rate = k[CH₃Br][OH⁻]."),
            RawPyqSeed("c7-2", 2025, "Feb 2025", 2, true,
                "Distinguish between SN1 and SN2 mechanisms (any two points).",
                "1) SN1 is two-step unimolecular (Rate = k[RX]); SN2 is one-step bimolecular (Rate = k[RX][Nu⁻]). 2) SN1 causes racemization; SN2 causes complete inversion."),
            RawPyqSeed("c7-3", 2024, "Feb 2024", 2, false,
                "Why is chlorobenzene less reactive towards nucleophilic substitution than chloroethane?",
                "Due to resonance, C–Cl bond in chlorobenzene acquires partial double bond character, sp² carbon is more electronegative, and phenyl cation is unstable."),
            RawPyqSeed("c7-4", 2023, "Feb 2023", 2, false,
                "What happens when: (a) Ethyl bromide reacts with alcoholic KOH. (b) Chlorobenzene reacts with Na in dry ether.",
                "(a) Dehydrohalogenation gives ethene (CH₂=CH₂). (b) Fittig reaction gives biphenyl (C₆H₅–C₆H₅)."),
            RawPyqSeed("c7-5", 2022, "Mar 2022", 2, false,
                "Define optical activity and enantiomers.",
                "Optical activity is ability of a chiral substance to rotate plane-polarized light. Enantiomers are non-superimposable mirror-image stereoisomers.")
        )
    ),
    ChapterSeed(
        id = "chem-8", subject = SubjectKey.CHEMISTRY, num = 8, unit = "Organic", date = "Nov 22 (Sun)",
        title = "Alcohols, Phenols, and Ethers",
        task = "Memorize acidic strength trends of phenols; practice Williamson synthesis and name reactions.",
        formulas = listOf(
            "Acidic Strength: p-Nitrophenol > Phenol > p-Cresol > Ethanol",
            "Williamson Synthesis: R−X + R′−ONa → R−O−R′ + NaX",
            "Reimer-Tiemann: Phenol + CHCl₃ + NaOH → Salicylaldehyde"
        ),
        corePyqs = listOf(
            RawPyqSeed("c8-1", 2026, "Feb 2026", 3, true,
                "Explain why phenol is more acidic than ethanol, and discuss effect of −NO₂ and −CH₃ groups on acidity of phenol.",
                "Phenoxide ion is resonance-stabilized whereas ethoxide ion is not, shifting equilibrium toward H⁺ release. Electron-withdrawing −NO₂ stabilizes phenoxide ion (increases acidity); electron-donating −CH₃ destabilizes phenoxide ion (decreases acidity)."),
            RawPyqSeed("c8-2", 2025, "Feb 2025", 2, true,
                "Write chemical reactions for: (a) Kolbe’s reaction  (b) Reimer-Tiemann reaction.",
                "(a) Sodium phenoxide + CO₂ (400 K, 4–7 atm) followed by H⁺ → Salicylic acid. (b) Phenol + CHCl₃ + aq. NaOH followed by H⁺ → Salicylaldehyde."),
            RawPyqSeed("c8-3", 2024, "Feb 2024", 2, false,
                "How is phenol prepared from cumene? Write balanced reaction.",
                "Cumene (isopropylbenzene) undergoes air oxidation to cumene hydroperoxide, which on dilute acid hydrolysis yields phenol and acetone."),
            RawPyqSeed("c8-4", 2023, "Feb 2023", 2, false,
                "Write Williamson synthesis for preparation of tert-butyl ethyl ether. Why should tert-butyl halide not be used?",
                "React sodium tert-butoxide ((CH₃)₃CONa) with ethyl bromide (C₂H₅Br). Using tert-butyl bromide with sodium ethoxide gives elimination (2-methylpropene) instead of ether."),
            RawPyqSeed("c8-5", 2022, "Mar 2022", 2, false,
                "How are primary, secondary, and tertiary alcohols distinguished using Lucas reagent?",
                "Lucas reagent (conc. HCl + anhyd. ZnCl₂): 3° alcohol gives immediate turbidity; 2° gives turbidity in 5 minutes; 1° gives no turbidity at room temperature.")
        )
    ),
    ChapterSeed(
        id = "chem-9", subject = SubjectKey.CHEMISTRY, num = 9, unit = "Organic", date = "Nov 23 (Mon)",
        title = "Aldehydes, Ketones, Carboxylic Acids",
        task = "Memorize Name Reactions: Aldol condensation, Cannizzaro, Reimer-Tiemann; solve 20 conversion PYQs.",
        formulas = listOf(
            "Aldol: 2 CH₃CHO (dil. NaOH) → CH₃CH(OH)CH₂CHO → CH₃CH=CHCHO",
            "Cannizzaro: 2 HCHO + conc. NaOH → CH₃OH + HCOONa",
            "Clemmensen: >C=O + Zn-Hg/HCl → >CH₂  |  Wolff-Kishner: NH₂NH₂/KOH"
        ),
        corePyqs = listOf(
            RawPyqSeed("c9-1", 2026, "Feb 2026", 3, true,
                "Explain Aldol condensation of ethanal with complete reaction steps.",
                "Two molecules of ethanal (having α-hydrogen) react in presence of dilute NaOH to form 3-hydroxybutanal (aldol), which on heating loses H₂O to give but-2-enal (crotonaldehyde)."),
            RawPyqSeed("c9-2", 2025, "Feb 2025", 2, true,
                "Explain Cannizzaro reaction with a suitable example.",
                "Aldehydes lacking α-hydrogen (e.g., formaldehyde or benzaldehyde) undergo self-oxidation and reduction in concentrated alkali: 2 HCHO + conc. NaOH → CH₃OH + HCOONa."),
            RawPyqSeed("c9-3", 2024, "Feb 2024", 2, false,
                "How will you distinguish between acetaldehyde and acetone using Tollens’ reagent?",
                "Acetaldehyde reduces ammoniacal AgNO₃ (Tollens’ reagent) to form a bright silver mirror; acetone does not respond to Tollens’ test."),
            RawPyqSeed("c9-4", 2023, "Feb 2023", 2, false,
                "Write Stephen reaction and Rosenmund reduction.",
                "Stephen: R−C≡N + SnCl₂/HCl followed by H₃O⁺ → R−CHO. Rosenmund: R−COCl + H₂ over Pd/BaSO₄ → R−CHO."),
            RawPyqSeed("c9-5", 2022, "Mar 2022", 2, false,
                "Why are carboxylic acids stronger acids than phenols?",
                "Carboxylate ion has two equivalent resonance structures with negative charge delocalized over two electronegative oxygen atoms, making it far more stable than phenoxide ion.")
        )
    ),
    ChapterSeed(
        id = "chem-10", subject = SubjectKey.CHEMISTRY, num = 10, unit = "Organic", date = "Nov 24 (Tue)",
        title = "Amines",
        task = "Master Hinsberg test and basic character comparisons; practice chemical separation PYQs.",
        formulas = listOf(
            "Basicity (aq.): (C₂H₅)₂NH > (C₂H₅)₃N > C₂H₅NH₂ > NH₃ > C₆H₅NH₂",
            "Hofmann Bromamide: RCONH₂ + Br₂ + 4NaOH → RNH₂ + Na₂CO₃ + 2NaBr + 2H₂O",
            "Carbylamine Test (1° amines only): RNH₂ + CHCl₃ + 3KOH → R−NC + 3KCl + 3H₂O"
        ),
        corePyqs = listOf(
            RawPyqSeed("c10-1", 2026, "Feb 2026", 3, true,
                "How are primary, secondary, and tertiary amines distinguished using Hinsberg’s reagent (benzenesulfonyl chloride)?",
                "1° amine forms N-alkylbenzenesulfonamide soluble in KOH. 2° amine forms N,N-dialkylbenzenesulfonamide insoluble in KOH. 3° amine does not react with Hinsberg’s reagent."),
            RawPyqSeed("c10-2", 2025, "Feb 2025", 2, true,
                "Explain why aniline is less basic than ethylamine.",
                "In aniline, lone pair on nitrogen is delocalized into the benzene ring via resonance, reducing availability for protonation. In ethylamine, +I effect of ethyl group increases electron density on N."),
            RawPyqSeed("c10-3", 2024, "Feb 2024", 2, false,
                "Write Hofmann bromamide degradation reaction and state its synthetic importance.",
                "R−CONH₂ + Br₂ + 4NaOH → R−NH₂ + Na₂CO₃ + 2NaBr + 2H₂O. It descends the homologous series by producing a primary amine with one carbon atom less."),
            RawPyqSeed("c10-4", 2023, "Feb 2023", 2, false,
                "Write Gabriel phthalimide synthesis for preparation of ethylamine.",
                "Phthalimide + KOH → potassium phthalimide + C₂H₅Br → N-ethylphthalimide, which on alkaline hydrolysis yields pure ethylamine."),
            RawPyqSeed("c10-5", 2022, "Mar 2022", 2, false,
                "Write carbylamine test for aniline.",
                "C₆H₅NH₂ + CHCl₃ + 3KOH (alc.) → C₆H₅NC (phenyl isocyanide, foul smell) + 3KCl + 3H₂O.")
        )
    ),
    ChapterSeed(
        id = "chem-11", subject = SubjectKey.CHEMISTRY, num = 11, unit = "General", date = "Nov 25 (Wed)",
        title = "Biomolecules & Polymers",
        task = "Memorize protein structures, carbohydrate classifications, and monomer units of addition/condensation polymers.",
        formulas = listOf(
            "Sucrose → Glucose + Fructose  |  Maltose → 2 Glucose  |  Lactose → Glucose + Galactose",
            "Nylon-6,6: Hexamethylenediamine + Adipic acid",
            "Terylene (Dacron): Ethylene glycol + Terephthalic acid"
        ),
        corePyqs = listOf(
            RawPyqSeed("c11-1", 2026, "Feb 2026", 2, true,
                "Define peptide bond and denaturation of proteins with one example.",
                "Peptide bond (−CO−NH−) links two α-amino acid molecules. Denaturation is loss of biological activity and secondary/tertiary structure of protein due to heat or pH change (e.g., coagulation of egg white on boiling)."),
            RawPyqSeed("c11-2", 2025, "Feb 2025", 2, true,
                "Write monomers and chemical reaction for preparation of Nylon-6,6.",
                "Monomers: Hexamethylenediamine [H₂N−(CH₂)₆−NH₂] and Adipic acid [HOOC−(CH₂)₄−COOH], heated at 553 K under pressure to form polyamide Nylon-6,6."),
            RawPyqSeed("c11-3", 2024, "Feb 2024", 2, false,
                "What are reducing and non-reducing sugars? Give one example of each.",
                "Reducing sugars reduce Fehling’s/Tollens’ reagent (e.g., glucose, maltose). Non-reducing sugars do not (e.g., sucrose)."),
            RawPyqSeed("c11-4", 2023, "Feb 2023", 2, false,
                "Distinguish between DNA and RNA (any two points).",
                "1) DNA contains 2-deoxy-D-ribose sugar; RNA contains D-ribose. 2) DNA has thymine base and double-stranded helix; RNA has uracil and is single-stranded."),
            RawPyqSeed("c11-5", 2022, "Mar 2022", 2, false,
                "Write monomers of Bakelite and Buna-S.",
                "Bakelite: Phenol and Formaldehyde. Buna-S: 1,3-Butadiene and Styrene.")
        )
    ),
    ChapterSeed(
        id = "chem-12", subject = SubjectKey.CHEMISTRY, num = 12, unit = "General", date = "Nov 26 (Thu)",
        title = "Green Chemistry & Nanotechnology",
        task = "Direct textbook/PYQ memorization of principles and definitions (guaranteed direct board questions).",
        formulas = listOf(
            "% Atom Economy = (Formula weight of desired product / Sum of formula weights of all reactants) × 100",
            "Nanoscale Range: 1 nm to 100 nm (1 nm = 10⁻⁹ m)",
            "12 Principles of Green Chemistry (Paul Anastas)"
        ),
        corePyqs = listOf(
            RawPyqSeed("c12-1", 2026, "Feb 2026", 2, true,
                "Define Green Chemistry and write formula for percentage atom economy.",
                "Green chemistry is the design of chemical products and processes that reduce or eliminate the use and generation of hazardous substances. % Atom economy = (Formula weight of desired product / Sum of formula weights of all reactants) × 100."),
            RawPyqSeed("c12-2", 2025, "Feb 2025", 2, true,
                "Define nanomaterial and state any two applications of nanotechnology.",
                "Material having at least one dimension in the nanoscale (1–100 nm). Applications: (1) Targeted drug delivery in cancer therapy. (2) Self-cleaning glass and water purification filters."),
            RawPyqSeed("c12-3", 2024, "Feb 2024", 2, false,
                "State any four principles of green chemistry.",
                "1) Prevention of waste. 2) Atom economy. 3) Less hazardous chemical syntheses. 4) Use of safer solvents and catalysts."),
            RawPyqSeed("c12-4", 2023, "Feb 2023", 2, false,
                "Explain zero-dimensional, one-dimensional, and two-dimensional nanostructures with examples.",
                "0D: All 3 dimensions < 100 nm (quantum dots, nanoparticles). 1D: Two dimensions < 100 nm (nanotubes, nanowires). 2D: One dimension < 100 nm (graphene sheets)."),
            RawPyqSeed("c12-5", 2022, "Mar 2022", 2, false,
                "Name two analytical techniques used to characterize nanomaterials.",
                "Scanning Electron Microscopy (SEM), Transmission Electron Microscopy (TEM), and X-Ray Diffraction (XRD).")
        )
    )
)
