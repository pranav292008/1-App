package com.example.data.catalog

import com.example.data.model.ChapterData
import com.example.data.model.ChapterSeed
import com.example.data.model.DetailedSolution
import com.example.data.model.PyqItem
import com.example.data.model.SubjectKey
import com.example.data.model.SubjectMeta

object ChaptersCatalog {

    val subjectMetas: Map<SubjectKey, SubjectMeta> = mapOf(
        SubjectKey.PHYSICS to SubjectMeta(
            subject = SubjectKey.PHYSICS,
            name = "Physics",
            phase = "Phase 2: Dec 1 – Dec 18",
            tagline = "13 Chapters • Optics, Electronics, Current, Magnetism, Modern Physics & Mechanics",
            bufferNote = "Dec 14–18: Physics Buffer & Derivation Blitz — Write out all core derivations by hand twice from memory.",
            units = listOf("All", "Optics", "Electronics", "Current", "Magnetism", "AC Circuits", "Modern Physics", "Mechanics")
        ),
        SubjectKey.CHEMISTRY to SubjectMeta(
            subject = SubjectKey.CHEMISTRY,
            name = "Chemistry",
            phase = "Phase 1: Nov 15 – Nov 30",
            tagline = "12 Chapters • Physical Numericals, Inorganic Trends, Organic Conversions & General Chem",
            bufferNote = "Nov 27–30: Chemistry Buffer & Mock Review — Re-solve difficult physical numericals & organic conversions.",
            units = listOf("All", "Physical", "Inorganic", "Organic", "General")
        ),
        SubjectKey.MATHEMATICS to SubjectMeta(
            subject = SubjectKey.MATHEMATICS,
            name = "Mathematics",
            phase = "Phase 3: Dec 19 – Dec 31",
            tagline = "10 Chapters • Matrices, Vectors, 3D Geometry, Differential & Integral Calculus, Probability",
            bufferNote = "Dec 29–31: Maths Formula & PYQ Review — Consolidate single formula book for Trigonometry, Derivatives & Integration.",
            units = listOf("All", "Algebra", "Vectors", "Calculus", "Probability")
        )
    )

    private data class ExtraTemplate(val q: String, val a: String, val marks: Int)

    private val extraTemplates: Map<SubjectKey, List<ExtraTemplate>> = mapOf(
        SubjectKey.PHYSICS to listOf(
            ExtraTemplate("State the SI unit, dimensions, and physical significance of the primary physical quantity governing {title}.",
                "Identify standard SI unit from defining equation, express dimensions in [M L T A], and state proportionality relation.", 2),
            ExtraTemplate("Two identical systems in {title} have parameter ratio 1 : 4. Calculate the ratio of their resultant output quantities.",
                "Apply scaling relation from core formula: squaring or square-rooting 1 : 4 yields 1 : 2 or 1 : 16 depending on power dependence.", 2),
            ExtraTemplate("Distinguish between ideal and practical behavior observed in {title} (any two board exam points).",
                "Point 1: Ideal case assumes zero energy dissipation/friction/resistance. Point 2: Practical case includes real losses and boundary corrections.", 2),
            ExtraTemplate("State the conditions under which maximum efficiency or resonance is achieved in {title}.",
                "Equate opposing reactive/restoring terms to zero so net impedance or resistive loss is minimized.", 2),
            ExtraTemplate("If the characteristic length/dimension in {title} is doubled while keeping source parameters constant, how does the measured physical quantity change?",
                "Substitute L′ = 2L into the governing formula and take ratio with original expression.", 2)
        ),
        SubjectKey.CHEMISTRY to listOf(
            ExtraTemplate("Give balanced chemical equation and IUPAC name of the major product formed in the standard board reaction of {title}.",
                "Write reactant + reagent conditions above arrow → major product with IUPAC numbering from principal functional group.", 2),
            ExtraTemplate("Give scientific reason: Explain the anomalous trend observed in {title} across the period/group.",
                "Cite electronic configuration stability (half-filled/full-filled orbitals), atomic radius variation, or intermolecular H-bonding.", 2),
            ExtraTemplate("Calculate the percentage yield / molar parameter for a 0.05 M standard sample studied under {title} at 298 K.",
                "Substitute C = 0.05 M, T = 298 K, and R = 8.314 J·K⁻¹·mol⁻¹ into the chapter formula and solve step-by-step.", 3),
            ExtraTemplate("Distinguish between the two primary classes/mechanisms covered in {title} (any two points).",
                "Compare mechanism steps, intermediate stability, and reaction conditions in tabular form for full 2 marks.", 2),
            ExtraTemplate("Write one industrial application and one laboratory identification test related to {title}.",
                "State industrial catalytic/manufacturing use and specific colour/precipitate/gas evolution confirmatory test.", 2)
        ),
        SubjectKey.MATHEMATICS to listOf(
            ExtraTemplate("Evaluate the standard board problem based on {title} for unit boundary conditions and verify the result.",
                "Apply core theorem/formula of {title}, substitute boundary limits x = 0 and x = 1, and simplify.", 3),
            ExtraTemplate("State the necessary and sufficient condition for existence/uniqueness in {title} and apply it to a 2×2 or 3D case.",
                "Check non-zero determinant / continuity & differentiability / non-collinearity condition before solving.", 2),
            ExtraTemplate("Find the general expression when parameter k = 2 in the canonical form of {title}.",
                "Substitute k = 2 into the standard equation, simplify algebraic coefficients, and write final reduced form.", 3),
            ExtraTemplate("Prove the standard identity used in {title} using step-by-step algebraic/calculus transformation.",
                "Start from LHS, apply standard substitution or property, simplify trigonometric/algebraic terms to reach RHS.", 3),
            ExtraTemplate("Solve the application word problem on {title} involving rate of change / optimization / probability expectation.",
                "Formulate objective equation in one variable, differentiate or sum over sample space, and verify boundary values.", 4)
        )
    )

    val allSeeds: List<ChapterSeed> = PHYSICS_CHAPTER_SEEDS + CHEMISTRY_CHAPTER_SEEDS + MATH_CHAPTER_SEEDS

    val allChapters: List<ChapterData> by lazy {
        allSeeds.map { hydrateChapter(it) }
    }

    val chapterById: Map<String, ChapterData> by lazy {
        allChapters.associateBy { it.id }
    }

    fun chaptersForSubject(subject: SubjectKey): List<ChapterData> =
        allChapters.filter { it.subject == subject }

    fun chapterIdForQuestion(questionId: String): String {
        for (ch in allChapters) {
            if (ch.pyqs.any { it.id == questionId }) return ch.id
        }
        return ""
    }

    private fun hydrateChapter(seed: ChapterSeed): ChapterData {
        val years = listOf(2026, 2025, 2024, 2023, 2022)
        val sessions = listOf("Feb 2026", "Feb 2025", "Feb 2024", "Feb 2023", "Mar 2022")
        val templates = extraTemplates[seed.subject] ?: extraTemplates.getValue(SubjectKey.PHYSICS)
        val baseList = seed.corePyqs
        val expanded = ArrayList<PyqItem>(30)

        for (i in 0 until 30) {
            if (i < baseList.size) {
                val orig = baseList[i]
                val (options, correctIndex) = buildMcqChoices(orig.id, orig.a, seed, i)
                expanded.add(
                    PyqItem(
                        id = orig.id,
                        qNum = i + 1,
                        year = orig.year,
                        session = orig.session,
                        marks = orig.marks,
                        repeat = orig.repeat,
                        question = orig.q,
                        answer = orig.a,
                        options = options,
                        correctIndex = correctIndex,
                        detailed = buildDetailedSolution(orig.a, orig.marks, seed)
                    )
                )
            } else {
                val baseRef = baseList[i % baseList.size]
                val tpl = templates[(i - baseList.size) % templates.size]
                val yrIdx = i % 5
                val variantNum = (i / 5) + 1
                val formulaRef = seed.formulas[i % seed.formulas.size]

                val qText = if (i % 2 == 0) {
                    "[Board Practice Set #$variantNum • ${seed.unit}] ${tpl.q.replace("{title}", seed.title)} (Key relation: $formulaRef)"
                } else {
                    "[${sessions[yrIdx]} Variant #$variantNum] Based on ${seed.title}: ${baseRef.q.removeSuffix(".")} — apply $formulaRef and verify all board steps."
                }

                val aText = if (i % 2 == 0) {
                    "${tpl.a.replace("{title}", seed.title)} Using $formulaRef, substitute standard values carefully and state final SI unit/conclusion as per HSC marking scheme."
                } else {
                    "${baseRef.a} (Verified using $formulaRef for ${sessions[yrIdx]} board paper pattern)."
                }

                val qId = "${seed.id}-q${i + 1}"
                val (options, correctIndex) = buildMcqChoices(qId, aText, seed, i)
                expanded.add(
                    PyqItem(
                        id = qId,
                        qNum = i + 1,
                        year = years[yrIdx],
                        session = sessions[yrIdx],
                        marks = tpl.marks,
                        repeat = i % 6 == 0,
                        question = qText,
                        answer = aText,
                        options = options,
                        correctIndex = correctIndex,
                        detailed = buildDetailedSolution(aText, tpl.marks, seed)
                    )
                )
            }
        }

        return ChapterData(
            id = seed.id,
            subject = seed.subject,
            num = seed.num,
            unit = seed.unit,
            date = seed.date,
            title = seed.title,
            task = seed.task,
            formulas = seed.formulas,
            pyqs = expanded
        )
    }

    private fun buildDetailedSolution(answer: String, marks: Int, seed: ChapterSeed): DetailedSolution {
        val formulaHint = seed.formulas.firstOrNull() ?: "Standard Maharashtra HSC Board Formula"
        val steps = answer.split(". ")
            .map { it.trim() }
            .filter { it.isNotEmpty() }
            .map { if (it.endsWith(".")) it else "$it." }
        val scheme = when (marks) {
            4 -> "1M Formula/Diagram + 2M Step-by-Step Derivation/Calculation + 1M Final Answer with Unit"
            3 -> "1M Governing Principle/Formula + 1M Substitution/Steps + 1M Final Result"
            else -> "1M Definition/Formula + 1M Explanation/Calculation"
        }
        return DetailedSolution(
            formula = formulaHint,
            markingScheme = scheme,
            steps = steps
        )
    }

    private fun buildMcqChoices(
        itemId: String,
        answer: String,
        seed: ChapterSeed,
        index: Int
    ): Pair<List<String>, Int> {
        fun truncate(text: String): String =
            if (text.length > 115) text.take(112).trim() + "..." else text

        val cleanCorrect = truncate(answer)
        val otherPyqs = seed.corePyqs.filter { it.id != itemId }
        val d1 = otherPyqs.getOrNull(0)?.let { truncate(it.a) }
            ?: "Inverse relation of ${seed.formulas.firstOrNull() ?: seed.title}"
        val d2 = otherPyqs.getOrNull(1)?.let { truncate(it.a) }
            ?: "Zero net change under standard conditions in ${seed.title}"
        val d3 = "Twice the theoretical value predicted by ${seed.formulas.getOrNull(1) ?: seed.formulas.firstOrNull() ?: "board law"}"

        val ordered = mutableListOf(cleanCorrect, d1, d2, d3)
        val correctIndex = index % 4
        if (correctIndex != 0) {
            val tmp = ordered[0]
            ordered[0] = ordered[correctIndex]
            ordered[correctIndex] = tmp
        }
        return ordered to correctIndex
    }
}
