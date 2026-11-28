package com.example.export

import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.graphics.RectF
import android.graphics.Typeface
import android.graphics.pdf.PdfDocument
import android.text.Layout
import android.text.StaticLayout
import android.text.TextPaint
import com.example.data.catalog.ChaptersCatalog
import com.example.data.model.ChapterData
import com.example.data.model.SolutionMode
import com.example.data.model.SubjectKey
import java.io.OutputStream

object PdfBookletExporter {
    private const val PAGE_WIDTH = 595   // A4 at 72 dpi
    private const val PAGE_HEIGHT = 842
    private const val MARGIN_X = 36f
    private const val MARGIN_TOP = 38f
    private const val MARGIN_BOTTOM = 42f
    private const val CONTENT_WIDTH = (PAGE_WIDTH - 72) // 523

    fun writeChapterPdf(
        chapter: ChapterData,
        solutionMode: SolutionMode,
        outputStream: OutputStream
    ) {
        val meta = ChaptersCatalog.subjectMetas.getValue(chapter.subject)
        val doc = PdfDocument()
        val writer = PaginatedPdfWriter(doc, "${meta.name} — Ch. ${chapter.num}: ${chapter.title}")

        try {
            // Header block
            writer.drawTextBlock(
                text = "MAHARASHTRA HSC BOARD (CLASS 12) • 5-YEAR PYQ COMPILATION (2022–2026)",
                size = 9f,
                color = Color.parseColor("#4338CA"),
                bold = true,
                spaceAfter = 4f
            )
            writer.drawTextBlock(
                text = "${meta.name} — Ch. ${chapter.num}: ${chapter.title}",
                size = 18f,
                color = Color.parseColor("#0F172A"),
                bold = true,
                spaceAfter = 4f
            )
            writer.drawTextBlock(
                text = "Unit: ${chapter.unit}  •  Timetable Target: ${chapter.date}  •  Total Questions: ${chapter.pyqs.size} PYQs",
                size = 9.5f,
                color = Color.parseColor("#475569"),
                bold = false,
                spaceAfter = 8f
            )
            writer.drawDivider(Color.parseColor("#0F172A"), 1.5f, 10f)

            // High-Yield Formulas Box
            writer.drawCalloutBox(
                title = "HIGH-YIELD BOARD FORMULAS & KEY RULES",
                lines = chapter.formulas,
                bgColor = Color.parseColor("#F8FAFC"),
                borderColor = Color.parseColor("#CBD5E1"),
                titleColor = Color.parseColor("#334155"),
                monoBody = true
            )

            // Questions
            val includeAnswers = solutionMode != SolutionMode.HIDDEN
            chapter.pyqs.forEach { item ->
                val repeatTag = if (item.repeat) "  ★ Repeated PYQ" else ""
                writer.ensureSpace(72f)
                writer.drawTextBlock(
                    text = "Q.${item.qNum}  [${item.session} • ${item.marks} Marks]$repeatTag",
                    size = 9.5f,
                    color = Color.parseColor("#4338CA"),
                    bold = true,
                    spaceAfter = 3f
                )
                writer.drawTextBlock(
                    text = item.question,
                    size = 10.5f,
                    color = Color.parseColor("#0F172A"),
                    bold = true,
                    spaceAfter = 5f
                )
                if (includeAnswers) {
                    val answerLines = if (solutionMode == SolutionMode.DETAILED) {
                        buildList {
                            add("Formula: ${item.detailed.formula}")
                            item.detailed.steps.forEachIndexed { idx, step ->
                                add("${idx + 1}. $step")
                            }
                            add("Marking Scheme: ${item.detailed.markingScheme}")
                        }
                    } else {
                        listOf("Answer: ${item.answer}")
                    }
                    writer.drawCalloutBox(
                        title = if (solutionMode == SolutionMode.DETAILED) "Detailed Board Solution" else "Short Key",
                        lines = answerLines,
                        bgColor = Color.parseColor("#ECFDF5"),
                        borderColor = Color.parseColor("#10B981"),
                        titleColor = Color.parseColor("#065F46"),
                        monoBody = false
                    )
                }
                writer.drawDivider(Color.parseColor("#E2E8F0"), 0.7f, 8f)
            }

            writer.finish()
            doc.writeTo(outputStream)
        } finally {
            doc.close()
        }
    }

    fun writeFullSubjectPdf(
        subject: SubjectKey,
        outputStream: OutputStream
    ) {
        val meta = ChaptersCatalog.subjectMetas.getValue(subject)
        val chapters = ChaptersCatalog.chaptersForSubject(subject)
        val doc = PdfDocument()
        val writer = PaginatedPdfWriter(doc, "HSC ${meta.name} Master PYQ Booklet (2022–2026)")

        try {
            writer.drawTextBlock(
                text = "MAHARASHTRA HSC BOARD • COMPLETE 5-YEAR PYQ MASTER BOOKLET (2022–2026)",
                size = 9f,
                color = Color.parseColor("#4338CA"),
                bold = true,
                spaceAfter = 4f
            )
            writer.drawTextBlock(
                text = "${meta.name} — All ${chapters.size} Chapters (${chapters.size * 30} PYQs)",
                size = 19f,
                color = Color.parseColor("#0F172A"),
                bold = true,
                spaceAfter = 4f
            )
            writer.drawTextBlock(
                text = "${meta.phase}  •  ${meta.tagline}",
                size = 9.5f,
                color = Color.parseColor("#475569"),
                bold = false,
                spaceAfter = 10f
            )
            writer.drawDivider(Color.parseColor("#0F172A"), 2f, 12f)

            chapters.forEach { ch ->
                writer.ensureSpace(100f)
                writer.drawChapterBanner("Chapter ${ch.num}: ${ch.title}  (${ch.unit} • ${ch.date})")
                writer.drawCalloutBox(
                    title = "Key Formulas",
                    lines = ch.formulas,
                    bgColor = Color.parseColor("#F8FAFC"),
                    borderColor = Color.parseColor("#CBD5E1"),
                    titleColor = Color.parseColor("#334155"),
                    monoBody = true
                )
                ch.pyqs.take(10).forEach { item ->
                    writer.ensureSpace(58f)
                    writer.drawTextBlock(
                        text = "Q.${item.qNum} [${item.session} • ${item.marks}M]: ${item.question}",
                        size = 10f,
                        color = Color.parseColor("#0F172A"),
                        bold = true,
                        spaceAfter = 3f
                    )
                    writer.drawTextBlock(
                        text = "Ans: ${item.answer}",
                        size = 9.3f,
                        color = Color.parseColor("#334155"),
                        bold = false,
                        spaceAfter = 7f
                    )
                }
                writer.drawDivider(Color.parseColor("#CBD5E1"), 1f, 10f)
            }

            writer.finish()
            doc.writeTo(outputStream)
        } finally {
            doc.close()
        }
    }

    private class PaginatedPdfWriter(
        private val doc: PdfDocument,
        private val footerLabel: String
    ) {
        private var pageNumber = 0
        private var currentPage: PdfDocument.Page? = null
        private var canvas: Canvas? = null
        private var cursorY = MARGIN_TOP

        init {
            startNewPage()
        }

        private fun startNewPage() {
            finishCurrentPage()
            pageNumber += 1
            val pageInfo = PdfDocument.PageInfo.Builder(PAGE_WIDTH, PAGE_HEIGHT, pageNumber).create()
            val page = doc.startPage(pageInfo)
            currentPage = page
            canvas = page.canvas
            cursorY = MARGIN_TOP
        }

        private fun finishCurrentPage() {
            val page = currentPage ?: return
            val c = canvas ?: return
            val footerPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
                color = Color.parseColor("#94A3B8")
                textSize = 8.5f
            }
            c.drawText(footerLabel, MARGIN_X, PAGE_HEIGHT - 18f, footerPaint)
            val pageStr = "Page $pageNumber"
            val w = footerPaint.measureText(pageStr)
            c.drawText(pageStr, PAGE_WIDTH - MARGIN_X - w, PAGE_HEIGHT - 18f, footerPaint)
            doc.finishPage(page)
            currentPage = null
            canvas = null
        }

        fun ensureSpace(neededHeight: Float) {
            if (cursorY + neededHeight > PAGE_HEIGHT - MARGIN_BOTTOM) {
                startNewPage()
            }
        }

        fun drawTextBlock(
            text: String,
            size: Float,
            color: Int,
            bold: Boolean,
            spaceAfter: Float,
            mono: Boolean = false
        ) {
            val paint = TextPaint(Paint.ANTI_ALIAS_FLAG).apply {
                textSize = size
                this.color = color
                typeface = when {
                    mono -> Typeface.create(Typeface.MONOSPACE, if (bold) Typeface.BOLD else Typeface.NORMAL)
                    bold -> Typeface.create(Typeface.SANS_SERIF, Typeface.BOLD)
                    else -> Typeface.create(Typeface.SANS_SERIF, Typeface.NORMAL)
                }
            }
            val layout = StaticLayout.Builder.obtain(text, 0, text.length, paint, CONTENT_WIDTH)
                .setAlignment(Layout.Alignment.ALIGN_NORMAL)
                .setLineSpacing(2.5f, 1.0f)
                .build()
            ensureSpace(layout.height.toFloat() + spaceAfter)
            val c = canvas ?: return
            c.save()
            c.translate(MARGIN_X, cursorY)
            layout.draw(c)
            c.restore()
            cursorY += layout.height + spaceAfter
        }

        fun drawChapterBanner(title: String) {
            val paint = TextPaint(Paint.ANTI_ALIAS_FLAG).apply {
                textSize = 12f
                color = Color.parseColor("#1E1B4B")
                typeface = Typeface.create(Typeface.SANS_SERIF, Typeface.BOLD)
            }
            val layout = StaticLayout.Builder.obtain(title, 0, title.length, paint, CONTENT_WIDTH - 16)
                .setLineSpacing(2f, 1.0f)
                .build()
            val boxH = layout.height + 14f
            ensureSpace(boxH + 8f)
            val c = canvas ?: return
            val bgPaint = Paint().apply { color = Color.parseColor("#EEF2FF") }
            val accentPaint = Paint().apply { color = Color.parseColor("#4338CA") }
            c.drawRoundRect(
                RectF(MARGIN_X, cursorY, PAGE_WIDTH - MARGIN_X, cursorY + boxH),
                6f, 6f, bgPaint
            )
            c.drawRect(MARGIN_X, cursorY, MARGIN_X + 4f, cursorY + boxH, accentPaint)
            c.save()
            c.translate(MARGIN_X + 10f, cursorY + 7f)
            layout.draw(c)
            c.restore()
            cursorY += boxH + 8f
        }

        fun drawCalloutBox(
            title: String,
            lines: List<String>,
            bgColor: Int,
            borderColor: Int,
            titleColor: Int,
            monoBody: Boolean
        ) {
            val titlePaint = TextPaint(Paint.ANTI_ALIAS_FLAG).apply {
                textSize = 8.5f
                color = titleColor
                typeface = Typeface.create(Typeface.SANS_SERIF, Typeface.BOLD)
            }
            val bodyPaint = TextPaint(Paint.ANTI_ALIAS_FLAG).apply {
                textSize = if (monoBody) 8.5f else 9.2f
                color = Color.parseColor("#1E293B")
                typeface = if (monoBody) Typeface.MONOSPACE else Typeface.SANS_SERIF
            }
            val innerWidth = CONTENT_WIDTH - 20
            val titleLayout = StaticLayout.Builder.obtain(title, 0, title.length, titlePaint, innerWidth).build()
            val joined = lines.joinToString("\n")
            val bodyLayout = StaticLayout.Builder.obtain(joined, 0, joined.length, bodyPaint, innerWidth)
                .setLineSpacing(2.5f, 1.0f)
                .build()
            val totalHeight = titleLayout.height + bodyLayout.height + 18f
            ensureSpace(totalHeight + 8f)

            val c = canvas ?: return
            val bg = Paint().apply { color = bgColor }
            val border = Paint().apply { color = borderColor }
            c.drawRoundRect(
                RectF(MARGIN_X, cursorY, PAGE_WIDTH - MARGIN_X, cursorY + totalHeight),
                6f, 6f, bg
            )
            c.drawRect(MARGIN_X, cursorY, MARGIN_X + 3.5f, cursorY + totalHeight, border)

            c.save()
            c.translate(MARGIN_X + 12f, cursorY + 7f)
            titleLayout.draw(c)
            c.translate(0f, titleLayout.height + 4f)
            bodyLayout.draw(c)
            c.restore()

            cursorY += totalHeight + 8f
        }

        fun drawDivider(color: Int, strokeWidth: Float, spaceAfter: Float) {
            ensureSpace(strokeWidth + spaceAfter)
            val c = canvas ?: return
            val p = Paint().apply {
                this.color = color
                this.strokeWidth = strokeWidth
            }
            c.drawLine(MARGIN_X, cursorY, PAGE_WIDTH - MARGIN_X, cursorY, p)
            cursorY += strokeWidth + spaceAfter
        }

        fun finish() {
            finishCurrentPage()
        }
    }
}
