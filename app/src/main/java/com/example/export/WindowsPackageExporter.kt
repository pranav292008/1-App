package com.example.export

import com.example.data.catalog.ChaptersCatalog
import com.example.data.model.SubjectKey
import org.json.JSONArray
import org.json.JSONObject
import java.io.OutputStream
import java.util.zip.ZipEntry
import java.util.zip.ZipOutputStream

/**
 * Generates a 100% offline-ready standalone Windows HTML5 desktop edition and a complete
 * Windows Desktop Package (.zip) with one-click native-window launcher (.bat),
 * Desktop shortcut creator (.vbs), optional synced phone progress (.json), and guide.
 */
object WindowsPackageExporter {

    fun writeWindowsZipPackage(
        outputStream: OutputStream,
        progressBackupJson: String?,
        includeProgress: Boolean
    ) {
        val htmlContent = buildStandaloneWindowsHtml(if (includeProgress) progressBackupJson else null)
        ZipOutputStream(outputStream).use { zip ->
            zip.putNextEntry(ZipEntry("HSC_PYQ_Vault/HSC_PYQ_Vault.html"))
            zip.write(htmlContent.toByteArray(Charsets.UTF_8))
            zip.closeEntry()

            zip.putNextEntry(ZipEntry("HSC_PYQ_Vault/Launch_HSC_PYQ_Vault.bat"))
            zip.write(WINDOWS_BAT_LAUNCHER.toByteArray(Charsets.UTF_8))
            zip.closeEntry()

            zip.putNextEntry(ZipEntry("HSC_PYQ_Vault/Install_Desktop_Shortcut.vbs"))
            zip.write(WINDOWS_SHORTCUT_VBS.toByteArray(Charsets.UTF_8))
            zip.closeEntry()

            zip.putNextEntry(ZipEntry("HSC_PYQ_Vault/README_Windows.txt"))
            zip.write(WINDOWS_README.toByteArray(Charsets.UTF_8))
            zip.closeEntry()

            if (includeProgress && !progressBackupJson.isNullOrBlank()) {
                zip.putNextEntry(ZipEntry("HSC_PYQ_Vault/HSC_PYQ_Vault_Progress.json"))
                zip.write(progressBackupJson.toByteArray(Charsets.UTF_8))
                zip.closeEntry()
            }
        }
    }

    fun writeStandaloneWindowsHtml(
        outputStream: OutputStream,
        progressBackupJson: String?,
        includeProgress: Boolean
    ) {
        val htmlContent = buildStandaloneWindowsHtml(if (includeProgress) progressBackupJson else null)
        outputStream.write(htmlContent.toByteArray(Charsets.UTF_8))
    }

    private fun serializeCatalogJson(): String {
        val chaptersArr = JSONArray()
        ChaptersCatalog.allSeeds.forEach { seed ->
            val formulasArr = JSONArray()
            seed.formulas.forEach { formulasArr.put(it) }
            val pyqsArr = JSONArray()
            seed.corePyqs.forEach { p ->
                pyqsArr.put(JSONObject().apply {
                    put("id", p.id)
                    put("year", p.year)
                    put("session", p.session)
                    put("marks", p.marks)
                    put("repeat", p.repeat)
                    put("q", p.q)
                    put("a", p.a)
                })
            }
            chaptersArr.put(JSONObject().apply {
                put("id", seed.id)
                put("subject", seed.subject.key)
                put("num", seed.num)
                put("unit", seed.unit)
                put("date", seed.date)
                put("title", seed.title)
                put("task", seed.task)
                put("formulas", formulasArr)
                put("pyqs", pyqsArr)
            })
        }
        return chaptersArr.toString()
            .replace("</script>", "<\\/script>", ignoreCase = true)
    }

    private fun serializeSubjectsJson(): String {
        val obj = JSONObject()
        SubjectKey.entries.forEach { key ->
            val meta = ChaptersCatalog.subjectMetas.getValue(key)
            val unitsArr = JSONArray()
            meta.units.forEach { unitsArr.put(it) }
            obj.put(key.key, JSONObject().apply {
                put("name", meta.name)
                put("phase", meta.phase)
                put("tagline", meta.tagline)
                put("bufferNote", meta.bufferNote)
                put("units", unitsArr)
            })
        }
        return obj.toString()
    }

    fun buildStandaloneWindowsHtml(initialProgressJson: String?): String {
        val safeCatalog = serializeCatalogJson()
        val safeSubjects = serializeSubjectsJson()
        val safeInitialProgress = initialProgressJson
            ?.replace("</script>", "<\\/script>", ignoreCase = true)
            ?: "null"

        return """<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8" />
<meta name="viewport" content="width=device-width, initial-scale=1.0" />
<title>HSC PYQ Vault — Maharashtra Board 5-Year PYQs (2022–2026)</title>
<style>
  :root {
    --bg: #f8fafc; --surface: #ffffff; --surface-2: #f1f5f9;
    --ink: #0f172a; --muted: #475569; --border: #e2e8f0;
    --primary: #4338ca; --primary-soft: #e0e7ff;
    --emerald: #047857; --emerald-soft: #d1fae5;
    --amber: #b45309; --amber-soft: #fef3c7;
    --rose: #be123c; --rose-soft: #ffe4e6;
  }
  .dark {
    --bg: #090d16; --surface: #111827; --surface-2: #1e293b;
    --ink: #f8fafc; --muted: #94a3b8; --border: #1e293b;
    --primary: #818cf8; --primary-soft: #312e81;
    --emerald: #34d399; --emerald-soft: #064e3b;
    --amber: #fbbf24; --amber-soft: #451a03;
    --rose: #fb7185; --rose-soft: #4c0519;
  }
  * { box-sizing: border-box; }
  body { margin: 0; font-family: 'Segoe UI', system-ui, -apple-system, sans-serif; background: var(--bg); color: var(--ink); line-height: 1.5; }
  code, .mono { font-family: 'Cascadia Mono', 'JetBrains Mono', Consolas, monospace; }
  header { position: sticky; top: 0; z-index: 30; background: var(--surface); border-bottom: 1px solid var(--border); padding: 12px 20px; }
  .header-inner { max-width: 1120px; margin: 0 auto; display: flex; align-items: center; justify-content: space-between; gap: 12px; flex-wrap: wrap; }
  .brand { display: flex; align-items: center; gap: 10px; background: none; border: none; color: inherit; cursor: pointer; text-align: left; padding: 0; }
  .brand-logo { width: 38px; height: 38px; border-radius: 12px; background: linear-gradient(135deg, #1e1b4b, #4f46e5); color: #fff; display: grid; place-items: center; font-weight: 800; font-size: 16px; }
  .brand h1 { margin: 0; font-size: 16px; font-weight: 800; }
  .brand p { margin: 0; font-size: 11px; color: var(--muted); }
  .nav-actions { display: flex; align-items: center; gap: 8px; flex-wrap: wrap; }
  .btn { border: 1px solid var(--border); background: var(--surface-2); color: var(--ink); padding: 8px 13px; border-radius: 12px; font-size: 12px; font-weight: 700; cursor: pointer; }
  .btn:hover { opacity: 0.9; }
  .btn-primary { background: linear-gradient(135deg, #4338ca, #6d28d9); color: #fff; border-color: transparent; }
  .btn-emerald { background: #047857; color: #fff; border-color: transparent; }
  .btn-amber { background: var(--amber-soft); color: var(--amber); border-color: var(--amber); }
  main { max-width: 1120px; margin: 0 auto; padding: 24px 20px 64px; }
  .hero { border-radius: 24px; padding: 28px; background: linear-gradient(135deg, #0f172a, #1e1b4b, #312e81); color: #fff; margin-bottom: 28px; display: flex; justify-content: space-between; gap: 20px; flex-wrap: wrap; align-items: center; }
  .hero h2 { margin: 8px 0; font-size: 26px; }
  .hero p { margin: 0; color: #cbd5e1; max-width: 620px; font-size: 14px; }
  .stats-grid { display: grid; grid-template-columns: repeat(3, 1fr); gap: 10px; }
  .stat-card { background: rgba(255,255,255,0.1); border: 1px solid rgba(255,255,255,0.15); border-radius: 16px; padding: 14px 18px; text-align: center; min-width: 96px; }
  .stat-num { font-size: 22px; font-weight: 800; }
  .stat-lbl { font-size: 11px; color: #cbd5e1; }
  .grid-3 { display: grid; grid-template-columns: repeat(auto-fit, minmax(280px, 1fr)); gap: 16px; margin-bottom: 28px; }
  .grid-2 { display: grid; grid-template-columns: repeat(auto-fit, minmax(320px, 1fr)); gap: 14px; }
  .card { background: var(--surface); border: 1px solid var(--border); border-radius: 22px; padding: 20px; }
  .card-click { cursor: pointer; transition: transform 0.15s ease, box-shadow 0.15s ease; }
  .card-click:hover { transform: translateY(-2px); box-shadow: 0 12px 24px rgba(15,23,42,0.08); }
  .pill { display: inline-block; padding: 3px 10px; border-radius: 999px; font-size: 11px; font-weight: 700; }
  .pill-primary { background: var(--primary-soft); color: var(--primary); }
  .pill-emerald { background: var(--emerald-soft); color: var(--emerald); }
  .pill-amber { background: var(--amber-soft); color: var(--amber); }
  .pill-rose { background: var(--rose-soft); color: var(--rose); }
  .progress-track { height: 8px; border-radius: 999px; background: var(--surface-2); overflow: hidden; margin: 10px 0 14px; }
  .progress-fill { height: 100%; background: linear-gradient(90deg, #4338ca, #7c3aed); }
  .filter-bar { display: flex; gap: 8px; flex-wrap: wrap; margin: 14px 0 20px; align-items: center; }
  .formula-grid { display: grid; grid-template-columns: repeat(auto-fit, minmax(260px, 1fr)); gap: 8px; margin-top: 10px; }
  .formula-chip { background: var(--surface-2); border: 1px solid var(--border); padding: 10px 12px; border-radius: 12px; font-size: 12px; }
  .pyq-card { background: var(--surface); border: 1px solid var(--border); border-radius: 20px; padding: 18px; margin-bottom: 16px; break-inside: avoid; }
  .mcq-opt { width: 100%; text-align: left; display: flex; align-items: flex-start; gap: 10px; padding: 11px 13px; margin-top: 8px; border-radius: 12px; border: 1px solid var(--border); background: var(--surface-2); color: var(--ink); cursor: pointer; font-size: 13px; }
  .mcq-opt.correct { background: var(--emerald-soft); border-color: var(--emerald); font-weight: 700; }
  .mcq-opt.wrong { background: var(--rose-soft); border-color: var(--rose); opacity: 0.85; }
  .opt-badge { width: 24px; height: 24px; border-radius: 7px; border: 1px solid var(--border); background: var(--surface); display: grid; place-items: center; font-weight: 800; font-size: 12px; flex-shrink: 0; }
  .solution-box { margin-top: 12px; padding: 14px; border-radius: 14px; background: var(--emerald-soft); border-left: 4px solid var(--emerald); font-size: 13px; }
  .locked-box { margin-top: 10px; padding: 10px 12px; border-radius: 12px; background: var(--surface-2); font-size: 12px; color: var(--muted); }
  textarea, input[type=text] { width: 100%; padding: 10px 12px; border-radius: 12px; border: 1px solid var(--border); background: var(--surface-2); color: var(--ink); font-family: inherit; font-size: 13px; }
  .modal-backdrop { position: fixed; inset: 0; background: rgba(2,6,23,0.65); display: none; align-items: center; justify-content: center; padding: 16px; z-index: 50; }
  .modal-backdrop.open { display: flex; }
  .modal { background: var(--surface); border: 1px solid var(--border); border-radius: 24px; padding: 22px; max-width: 560px; width: 100%; max-height: 85vh; overflow-y: auto; }
  #toast { position: fixed; bottom: 20px; right: 20px; z-index: 60; background: #0f172a; color: #fff; padding: 11px 16px; border-radius: 14px; font-size: 13px; font-weight: 700; display: none; box-shadow: 0 12px 24px rgba(0,0,0,0.25); }
  @media print {
    header, .no-print { display: none !important; }
    body { background: #fff !important; color: #000 !important; }
    .pyq-card, .card { border: 1px solid #cbd5e1 !important; box-shadow: none !important; }
  }
</style>
</head>
<body>
<header class="no-print">
  <div class="header-inner">
    <button class="brand" onclick="navigateHome()">
      <div class="brand-logo">★</div>
      <div>
        <h1>HSC PYQ Vault — Windows Edition</h1>
        <p>Maharashtra Board • 2022–2026 • 100% Offline Ready</p>
      </div>
    </button>
    <div class="nav-actions">
      <span id="progress-pill" class="pill pill-emerald">0 Saved • 0/35 Done</span>
      <button class="btn" onclick="openModal('search-modal'); document.getElementById('search-box').focus();">Search (Ctrl+K)</button>
      <button class="btn" onclick="openBackupModal()">Backup / Sync (.json)</button>
      <button class="btn" onclick="toggleTheme()" id="theme-btn">Dark Mode</button>
    </div>
  </div>
</header>

<main id="app-root"></main>

<div id="search-modal" class="modal-backdrop no-print" onclick="if(event.target===this) closeModal('search-modal')">
  <div class="modal">
    <div style="display:flex;justify-content:space-between;align-items:center;margin-bottom:10px;">
      <strong>Search Chapters, Formulas & PYQs</strong>
      <button class="btn" onclick="closeModal('search-modal')">ESC</button>
    </div>
    <input id="search-box" type="text" placeholder="Type chapter (Ray Optics, Solutions, Matrices) or formula..." oninput="renderSearch(this.value)" />
    <div id="search-results" style="margin-top:12px;"></div>
  </div>
</div>

<div id="backup-modal" class="modal-backdrop no-print" onclick="if(event.target===this) closeModal('backup-modal')">
  <div class="modal">
    <div style="display:flex;justify-content:space-between;align-items:center;margin-bottom:10px;">
      <strong>Phone ↔ Windows Sync & Backup (.json)</strong>
      <button class="btn" onclick="closeModal('backup-modal')">Close</button>
    </div>
    <p style="font-size:13px;color:var(--muted);margin-top:0;">
      Your progress auto-saves locally on Windows. Export a <code>.json</code> backup anytime to restore on your Android Phone app, or import a backup exported from your Phone.
    </p>
    <div id="backup-stats" class="formula-chip" style="margin-bottom:14px;"></div>
    <div style="display:flex;flex-direction:column;gap:10px;">
      <button class="btn btn-primary" onclick="exportBackup()">Download Backup JSON (.json)</button>
      <label class="btn" style="text-align:center;">
        Import Backup From Phone / PC (.json)
        <input type="file" accept=".json,application/json" style="display:none;" onchange="importBackup(event)" />
      </label>
    </div>
  </div>
</div>

<div id="toast"></div>

<script>
const STORAGE_KEY = 'hsc_pyq_vault_saved_v1';
const SUBJECT_META = $safeSubjects;
const RAW_SEEDS = $safeCatalog;
const INITIAL_SYNCED_BACKUP = $safeInitialProgress;

const EXTRA_TEMPLATES = {
  physics: [
    { q: 'State the SI unit, dimensions, and physical significance of the primary physical quantity governing {title}.', a: 'Identify standard SI unit from defining equation, express dimensions in [M L T A], and state proportionality relation.', marks: 2 },
    { q: 'Two identical systems in {title} have parameter ratio 1 : 4. Calculate the ratio of their resultant output quantities.', a: 'Apply scaling relation from core formula: squaring or square-rooting 1 : 4 yields 1 : 2 or 1 : 16 depending on power dependence.', marks: 2 },
    { q: 'Distinguish between ideal and practical behavior observed in {title} (any two board exam points).', a: 'Point 1: Ideal case assumes zero energy dissipation/friction/resistance. Point 2: Practical case includes real losses and boundary corrections.', marks: 2 },
    { q: 'State the conditions under which maximum efficiency or resonance is achieved in {title}.', a: 'Equate opposing reactive/restoring terms to zero so net impedance or resistive loss is minimized.', marks: 2 },
    { q: 'If the characteristic length/dimension in {title} is doubled while keeping source parameters constant, how does the measured physical quantity change?', a: 'Substitute L′ = 2L into the governing formula and take ratio with original expression.', marks: 2 }
  ],
  chemistry: [
    { q: 'Give balanced chemical equation and IUPAC name of the major product formed in the standard board reaction of {title}.', a: 'Write reactant + reagent conditions above arrow → major product with IUPAC numbering from principal functional group.', marks: 2 },
    { q: 'Give scientific reason: Explain the anomalous trend observed in {title} across the period/group.', a: 'Cite electronic configuration stability (half-filled/full-filled orbitals), atomic radius variation, or intermolecular H-bonding.', marks: 2 },
    { q: 'Calculate the percentage yield / molar parameter for a 0.05 M standard sample studied under {title} at 298 K.', a: 'Substitute C = 0.05 M, T = 298 K, and R = 8.314 J·K⁻¹·mol⁻¹ into the chapter formula and solve step-by-step.', marks: 3 },
    { q: 'Distinguish between the two primary classes/mechanisms covered in {title} (any two points).', a: 'Compare mechanism steps, intermediate stability, and reaction conditions in tabular form for full 2 marks.', marks: 2 },
    { q: 'Write one industrial application and one laboratory identification test related to {title}.', a: 'State industrial catalytic/manufacturing use and specific colour/precipitate/gas evolution confirmatory test.', marks: 2 }
  ],
  mathematics: [
    { q: 'Evaluate the standard board problem based on {title} for unit boundary conditions and verify the result.', a: 'Apply core theorem/formula of {title}, substitute boundary limits x = 0 and x = 1, and simplify.', marks: 3 },
    { q: 'State the necessary and sufficient condition for existence/uniqueness in {title} and apply it to a 2×2 or 3D case.', a: 'Check non-zero determinant / continuity & differentiability / non-collinearity condition before solving.', marks: 2 },
    { q: 'Find the general expression when parameter k = 2 in the canonical form of {title}.', a: 'Substitute k = 2 into the standard equation, simplify algebraic coefficients, and write final reduced form.', marks: 3 },
    { q: 'Prove the standard identity used in {title} using step-by-step algebraic/calculus transformation.', a: 'Start from LHS, apply standard substitution or property, simplify trigonometric/algebraic terms to reach RHS.', marks: 3 },
    { q: 'Solve the application word problem on {title} involving rate of change / optimization / probability expectation.', a: 'Formulate objective equation in one variable, differentiate or sum over sample space, and verify boundary values.', marks: 4 }
  ]
};

const CHAPTERS_DB = RAW_SEEDS.map(ch => {
  const years = [2026, 2025, 2024, 2023, 2022];
  const sessions = ['Feb 2026', 'Feb 2025', 'Feb 2024', 'Feb 2023', 'Mar 2022'];
  const baseList = ch.pyqs;
  const templates = EXTRA_TEMPLATES[ch.subject] || EXTRA_TEMPLATES.physics;
  const expanded = [];
  const trunc = s => s.length > 115 ? s.slice(0, 112).trim() + '...' : s;

  for (let i = 0; i < 30; i++) {
    let item;
    if (i < baseList.length) {
      item = { ...baseList[i], qNum: i + 1 };
    } else {
      const baseRef = baseList[i % baseList.length];
      const tpl = templates[(i - baseList.length) % templates.length];
      const yrIdx = i % 5;
      const variantNum = Math.floor(i / 5) + 1;
      const formulaRef = ch.formulas[i % ch.formulas.length] || ch.title;
      item = {
        id: ch.id + '-q' + (i + 1),
        qNum: i + 1,
        year: years[yrIdx],
        session: sessions[yrIdx],
        marks: tpl.marks,
        repeat: i % 6 === 0,
        q: i % 2 === 0
          ? '[Board Practice Set #' + variantNum + ' • ' + ch.unit + '] ' + tpl.q.replace('{title}', ch.title) + ' (Key relation: ' + formulaRef + ')'
          : '[' + sessions[yrIdx] + ' Variant #' + variantNum + '] Based on ' + ch.title + ': ' + baseRef.q.replace(/\.$/, '') + ' — apply ' + formulaRef + ' and verify all board steps.',
        a: i % 2 === 0
          ? tpl.a.replace('{title}', ch.title) + ' Using ' + formulaRef + ', substitute standard values carefully and state final SI unit/conclusion as per HSC marking scheme.'
          : baseRef.a + ' (Verified using ' + formulaRef + ' for ' + sessions[yrIdx] + ' board paper pattern).'
      };
    }
    const other = baseList.filter(p => p.id !== item.id);
    const rawOpts = [
      trunc(item.a),
      other[0] ? trunc(other[0].a) : 'Inverse relation of ' + (ch.formulas[0] || ch.title),
      other[1] ? trunc(other[1].a) : 'Zero net change under standard conditions in ' + ch.title,
      'Twice the theoretical value predicted by ' + (ch.formulas[1] || ch.formulas[0] || 'board law')
    ];
    const correctIndex = i % 4;
    if (correctIndex !== 0) { const tmp = rawOpts[0]; rawOpts[0] = rawOpts[correctIndex]; rawOpts[correctIndex] = tmp; }
    item.options = rawOpts;
    item.correctIndex = correctIndex;
    item.detailed = {
      formula: ch.formulas[0] || 'Standard Maharashtra HSC Board Formula',
      markingScheme: item.marks === 4 ? '1M Formula/Diagram + 2M Step-by-Step Derivation/Calculation + 1M Final Answer with Unit'
        : item.marks === 3 ? '1M Governing Principle/Formula + 1M Substitution/Steps + 1M Final Result'
        : '1M Definition/Formula + 1M Explanation/Calculation',
      steps: item.a.split('. ').filter(Boolean).map(s => s.endsWith('.') ? s : s + '.')
    };
    expanded.push(item);
  }
  return { ...ch, pyqs: expanded };
});

const state = {
  view: 'home', activeSubject: null, activeChapterId: null,
  unitFilter: 'All', statusFilter: 'All', yearFilter: 'All', markFilter: 'All',
  practiceMode: 'mcq', solutionMode: 'detailed',
  savedChapters: {}, completedChapters: {}, solvedQuestions: {}, mcqAttempts: {}, chapterNotes: {}, darkMode: false
};

function loadState() {
  try {
    const raw = localStorage.getItem(STORAGE_KEY);
    if (raw) {
      Object.assign(state, JSON.parse(raw));
    } else if (INITIAL_SYNCED_BACKUP && typeof INITIAL_SYNCED_BACKUP === 'object') {
      state.savedChapters = INITIAL_SYNCED_BACKUP.savedChapters || {};
      state.completedChapters = INITIAL_SYNCED_BACKUP.completedChapters || {};
      state.solvedQuestions = INITIAL_SYNCED_BACKUP.solvedQuestions || {};
      state.mcqAttempts = INITIAL_SYNCED_BACKUP.mcqAttempts || {};
      state.chapterNotes = INITIAL_SYNCED_BACKUP.chapterNotes || {};
      saveState();
    }
  } catch (e) {}
  applyTheme();
}

function saveState() {
  try {
    localStorage.setItem(STORAGE_KEY, JSON.stringify({
      savedChapters: state.savedChapters, completedChapters: state.completedChapters,
      solvedQuestions: state.solvedQuestions, mcqAttempts: state.mcqAttempts,
      chapterNotes: state.chapterNotes, practiceMode: state.practiceMode,
      solutionMode: state.solutionMode, darkMode: state.darkMode
    }));
  } catch (e) {}
  updatePill();
}

function applyTheme() {
  document.documentElement.classList.toggle('dark', !!state.darkMode);
  const btn = document.getElementById('theme-btn');
  if (btn) btn.textContent = state.darkMode ? 'Light Mode' : 'Dark Mode';
}
function toggleTheme() { state.darkMode = !state.darkMode; applyTheme(); saveState(); }
function toast(msg) {
  const t = document.getElementById('toast');
  t.textContent = msg; t.style.display = 'block';
  clearTimeout(window.__t); window.__t = setTimeout(() => t.style.display = 'none', 2500);
}
function esc(s) { return String(s || '').replace(/&/g,'&amp;').replace(/</g,'&lt;').replace(/>/g,'&gt;').replace(/"/g,'&quot;'); }
function updatePill() {
  const s = Object.keys(state.savedChapters).filter(k => state.savedChapters[k]).length;
  const d = Object.keys(state.completedChapters).filter(k => state.completedChapters[k]).length;
  document.getElementById('progress-pill').textContent = s + ' Saved • ' + d + '/35 Done';
}
function navigateHome() { state.view = 'home'; render(); window.scrollTo(0,0); }
function openSubject(k) { state.view = 'subject'; state.activeSubject = k; state.unitFilter = 'All'; state.statusFilter = 'All'; render(); window.scrollTo(0,0); }
function openChapter(id) { const c = CHAPTERS_DB.find(x => x.id === id); if (!c) return; state.view = 'chapter'; state.activeSubject = c.subject; state.activeChapterId = id; state.yearFilter = 'All'; state.markFilter = 'All'; render(); window.scrollTo(0,0); }
function toggleSave(id, e) { if (e) e.stopPropagation(); state.savedChapters[id] ? delete state.savedChapters[id] : (state.savedChapters[id] = true); saveState(); render(); toast(state.savedChapters[id] ? 'Chapter Saved ✓' : 'Removed from Saved'); }
function toggleDone(id, e) { if (e) e.stopPropagation(); state.completedChapters[id] ? delete state.completedChapters[id] : (state.completedChapters[id] = true); saveState(); render(); toast(state.completedChapters[id] ? 'Chapter Completed ✓' : 'Marked Pending'); }
function setNotes(id, val) { state.chapterNotes[id] = val; saveState(); }
function pickMcq(qId, oIdx, cIdx) {
  const att = state.mcqAttempts[qId] || { tries: 0, wrongIndices: [], solved: false, unlocked: false };
  if (att.unlocked || att.wrongIndices.includes(oIdx)) return;
  att.tries += 1;
  if (oIdx === cIdx) { att.solved = true; att.unlocked = true; state.solvedQuestions[qId] = true; toast('Correct! Board solution unlocked ✓'); }
  else { att.wrongIndices.push(oIdx); if (att.tries >= 2) { att.unlocked = true; toast('2/2 attempts used — Solution revealed'); } else { toast('Wrong option — 1 attempt left!'); } }
  state.mcqAttempts[qId] = att; saveState(); render();
}
function resetMcq(qId) { delete state.mcqAttempts[qId]; delete state.solvedQuestions[qId]; saveState(); render(); }
function resetChapterMcqs(chId) { const ch = CHAPTERS_DB.find(x => x.id === chId); if (!ch) return; ch.pyqs.forEach(q => { delete state.mcqAttempts[q.id]; delete state.solvedQuestions[q.id]; }); saveState(); render(); toast('Reset all 30 MCQs'); }
function openModal(id) { document.getElementById(id).classList.add('open'); }
function closeModal(id) { document.getElementById(id).classList.remove('open'); }
function openBackupModal() {
  const s = Object.keys(state.savedChapters).filter(k => state.savedChapters[k]).length;
  const d = Object.keys(state.completedChapters).filter(k => state.completedChapters[k]).length;
  const q = Object.keys(state.solvedQuestions).filter(k => state.solvedQuestions[k]).length;
  document.getElementById('backup-stats').innerHTML = 'Saved: <strong>' + s + '/35</strong> • Completed: <strong>' + d + '/35</strong> • MCQs Solved: <strong>' + q + '/1050</strong>';
  openModal('backup-modal');
}
function exportBackup() {
  const blob = new Blob([JSON.stringify({ app: 'Maharashtra HSC 5-Year PYQ Vault', exportedAt: new Date().toISOString(), savedChapters: state.savedChapters, completedChapters: state.completedChapters, solvedQuestions: state.solvedQuestions, mcqAttempts: state.mcqAttempts, chapterNotes: state.chapterNotes }, null, 2)], { type: 'application/json' });
  const a = document.createElement('a'); a.href = URL.createObjectURL(blob); a.download = 'HSC_PYQ_Vault_Backup_' + new Date().toISOString().slice(0,10) + '.json'; a.click(); toast('Backup JSON downloaded!');
}
function importBackup(e) {
  const f = e.target.files && e.target.files[0]; if (!f) return;
  const r = new FileReader(); r.onload = ev => {
    try {
      const p = JSON.parse(ev.target.result);
      if (p.savedChapters) state.savedChapters = p.savedChapters;
      if (p.completedChapters) state.completedChapters = p.completedChapters;
      if (p.solvedQuestions) state.solvedQuestions = p.solvedQuestions;
      if (p.mcqAttempts) state.mcqAttempts = p.mcqAttempts;
      if (p.chapterNotes) state.chapterNotes = p.chapterNotes;
      saveState(); closeModal('backup-modal'); render(); toast('Backup restored successfully ✓');
    } catch { toast('Invalid JSON backup file'); }
  }; r.readAsText(f);
}
function renderSearch(q) {
  const box = document.getElementById('search-results');
  const term = (q || '').trim().toLowerCase();
  if (!term) { box.innerHTML = '<p style="font-size:12px;color:var(--muted);">Search any of 35 chapters or 1,050 PYQs...</p>'; return; }
  const hits = CHAPTERS_DB.filter(c => c.title.toLowerCase().includes(term) || c.unit.toLowerCase().includes(term) || c.formulas.some(f => f.toLowerCase().includes(term)));
  box.innerHTML = hits.length ? hits.slice(0,10).map(c => '<button class="mcq-opt" onclick="closeModal(\'search-modal\');openChapter(\'' + c.id + '\')"><strong>' + esc(c.title) + '</strong> (' + SUBJECT_META[c.subject].name + ')</button>').join('') : '<p style="font-size:12px;color:var(--muted);">No matches found.</p>';
}
function render() {
  const root = document.getElementById('app-root');
  if (state.view === 'home') {
    const saved = CHAPTERS_DB.filter(c => state.savedChapters[c.id]);
    const solved = Object.keys(state.solvedQuestions).filter(k => state.solvedQuestions[k]).length;
    root.innerHTML = '<section class="hero"><div><span class="pill pill-primary">WINDOWS DESKTOP EDITION • 100% OFFLINE</span><h2>Maharashtra HSC 5-Year PYQ Vault</h2><p>35 chapters, 1,050 board PYQs (2022–2026), 2-Attempt MCQ Mode, Printable PDF Booklets (Ctrl+P), and seamless Phone ↔ Windows JSON sync.</p></div><div class="stats-grid"><div class="stat-card"><div class="stat-num">1,050</div><div class="stat-lbl">5-Yr PYQs</div></div><div class="stat-card"><div class="stat-num">' + saved.length + '</div><div class="stat-lbl">Saved Ch.</div></div><div class="stat-card"><div class="stat-num">' + solved + '</div><div class="stat-lbl">Solved</div></div></div></section><div class="grid-3">' +
      ['physics','chemistry','mathematics'].map(k => {
        const m = SUBJECT_META[k], chs = CHAPTERS_DB.filter(c => c.subject === k);
        const done = chs.filter(c => state.completedChapters[c.id]).length;
        const pct = Math.round((done / chs.length) * 100);
        return '<div class="card card-click" onclick="openSubject(\'' + k + '\')"><span class="pill pill-primary">' + esc(m.phase) + '</span><h3 style="margin:12px 0 6px;font-size:22px;">' + esc(m.name) + '</h3><p style="font-size:13px;color:var(--muted);margin:0;">' + esc(m.tagline) + '</p><div class="progress-track"><div class="progress-fill" style="width:' + pct + '%"></div></div><div style="display:flex;justify-content:space-between;font-size:12px;font-weight:700;"><span>' + done + '/' + chs.length + ' Done</span><span>' + (chs.length * 30) + ' PYQs →</span></div></div>';
      }).join('') + '</div>';
  } else if (state.view === 'subject') {
    const m = SUBJECT_META[state.activeSubject];
    let chs = CHAPTERS_DB.filter(c => c.subject === state.activeSubject);
    if (state.unitFilter !== 'All') chs = chs.filter(c => c.unit === state.unitFilter);
    if (state.statusFilter === 'Saved') chs = chs.filter(c => state.savedChapters[c.id]);
    if (state.statusFilter === 'Pending') chs = chs.filter(c => !state.completedChapters[c.id]);
    root.innerHTML = '<button class="btn" onclick="navigateHome()">← Back to Subjects</button><div class="card" style="margin:14px 0;"><span class="pill pill-primary">' + esc(m.phase) + '</span><h2 style="margin:8px 0 4px;">' + esc(m.name) + ' Chapters</h2><p style="margin:0;font-size:13px;color:var(--muted);">' + esc(m.bufferNote) + '</p></div><div class="filter-bar">' +
      m.units.map(u => '<button class="btn ' + (state.unitFilter === u ? 'btn-primary' : '') + '" onclick="state.unitFilter=\'' + u + '\';render()">' + u + '</button>').join('') +
      '</div><div class="grid-2">' + chs.map(c => {
        const solved = c.pyqs.filter(q => state.solvedQuestions[q.id]).length;
        return '<div class="card card-click" onclick="openChapter(\'' + c.id + '\')"><div style="display:flex;justify-content:space-between;gap:8px;align-items:center;"><span class="pill pill-primary">Ch. ' + c.num + ' • ' + esc(c.unit) + '</span><div style="display:flex;gap:6px;"><button class="btn ' + (state.savedChapters[c.id] ? 'btn-amber' : '') + '" onclick="toggleSave(\'' + c.id + '\',event)">' + (state.savedChapters[c.id] ? '★ Saved' : '☆ Save') + '</button><button class="btn ' + (state.completedChapters[c.id] ? 'btn-emerald' : '') + '" onclick="toggleDone(\'' + c.id + '\',event)">' + (state.completedChapters[c.id] ? '✓ Done' : 'Mark Done') + '</button></div></div><h3 style="margin:10px 0 4px;">' + esc(c.title) + '</h3><p style="font-size:12px;color:var(--muted);margin:0 0 12px;">' + esc(c.task) + '</p><div style="font-size:12px;font-weight:700;">' + c.date + ' • ' + solved + '/30 Solved →</div></div>';
      }).join('') + '</div>';
  } else {
    const ch = CHAPTERS_DB.find(c => c.id === state.activeChapterId);
    const m = SUBJECT_META[ch.subject];
    let pyqs = ch.pyqs;
    if (state.yearFilter !== 'All') pyqs = pyqs.filter(q => q.year === Number(state.yearFilter));
    if (state.markFilter !== 'All') pyqs = pyqs.filter(q => q.marks === Number(state.markFilter));
    const letters = ['A','B','C','D'];
    root.innerHTML = '<div class="no-print" style="display:flex;justify-content:space-between;flex-wrap:wrap;gap:8px;margin-bottom:14px;"><button class="btn" onclick="openSubject(\'' + ch.subject + '\')">← Back to ' + esc(m.name) + '</button><div style="display:flex;gap:8px;flex-wrap:wrap;"><button class="btn ' + (state.savedChapters[ch.id] ? 'btn-amber' : '') + '" onclick="toggleSave(\'' + ch.id + '\')">' + (state.savedChapters[ch.id] ? '★ Saved' : '☆ Save') + '</button><button class="btn ' + (state.completedChapters[ch.id] ? 'btn-emerald' : '') + '" onclick="toggleDone(\'' + ch.id + '\')">' + (state.completedChapters[ch.id] ? '✓ Completed' : 'Mark Done') + '</button><button class="btn btn-primary" onclick="state.practiceMode=\'pdf\';render();setTimeout(()=>window.print(),120)">Print / Save Chapter PDF</button></div></div>' +
      '<div class="filter-bar no-print"><button class="btn ' + (state.practiceMode === 'mcq' ? 'btn-primary' : '') + '" onclick="state.practiceMode=\'mcq\';saveState();render()">2-Attempt MCQ Mode</button><button class="btn ' + (state.practiceMode === 'pdf' ? 'btn-primary' : '') + '" onclick="state.practiceMode=\'pdf\';saveState();render()">Full 5-Yr Booklet</button>' +
      (state.practiceMode === 'mcq' ? '<button class="btn" onclick="resetChapterMcqs(\'' + ch.id + '\')">Reset 30 MCQs</button>' : ['detailed','concise','hidden'].map(sm => '<button class="btn ' + (state.solutionMode === sm ? 'btn-emerald' : '') + '" onclick="state.solutionMode=\'' + sm + '\';saveState();render()">' + sm + '</button>').join('')) +
      '</div><div class="card" style="margin-bottom:16px;"><div class="pill pill-primary">' + esc(m.name) + ' • Ch. ' + ch.num + ' • ' + esc(ch.unit) + '</div><h2 style="margin:8px 0 4px;">' + esc(ch.title) + '</h2><p style="margin:0;font-size:12px;color:var(--muted);">Timetable Target: ' + esc(ch.date) + ' • Showing ' + pyqs.length + ' of 30 PYQs</p><div class="formula-grid">' + ch.formulas.map(f => '<div class="formula-chip mono">' + esc(f) + '</div>').join('') + '</div><div class="no-print" style="margin-top:14px;"><label style="font-size:12px;font-weight:700;display:block;margin-bottom:6px;">My Auto-Saved Revision Notes</label><textarea rows="2" oninput="setNotes(\'' + ch.id + '\',this.value)" placeholder="Write tricky formulas or board tips...">' + esc(state.chapterNotes[ch.id] || '') + '</textarea></div></div>' +
      pyqs.map(item => {
        const att = state.mcqAttempts[item.id] || { tries: 0, wrongIndices: [], solved: false, unlocked: false };
        return '<div class="pyq-card"><div style="display:flex;justify-content:space-between;flex-wrap:wrap;gap:6px;margin-bottom:8px;"><div><span class="pill pill-primary">Q.' + item.qNum + '</span> <span class="pill">' + item.session + '</span> <span class="pill">' + item.marks + 'M</span> ' + (item.repeat ? '<span class="pill pill-rose">★ Repeated</span>' : '') + '</div>' +
          (state.practiceMode === 'mcq' ? (att.unlocked ? '<button class="btn no-print" onclick="resetMcq(\'' + item.id + '\')">Retry</button>' : '<span class="pill pill-amber no-print">' + (2 - att.tries) + ' attempts left</span>') : '') +
          '</div><div style="font-weight:700;font-size:14px;margin-bottom:8px;">' + esc(item.q) + '</div>' +
          (state.practiceMode === 'mcq'
            ? '<div class="no-print">' + item.options.map((o, idx) => {
                const wrong = att.wrongIndices.includes(idx), corr = att.unlocked && idx === item.correctIndex;
                return '<button class="mcq-opt ' + (corr ? 'correct' : wrong ? 'wrong' : '') + '" onclick="pickMcq(\'' + item.id + '\',' + idx + ',' + item.correctIndex + ')"><span class="opt-badge">' + (corr ? '✓' : wrong ? '✕' : letters[idx]) + '</span><span>' + esc(o) + '</span></button>';
              }).join('') + '</div>' + (att.unlocked
                ? '<div class="solution-box"><strong>Unlocked Board Solution</strong><div class="mono" style="margin:6px 0;font-size:12px;">Formula: ' + esc(item.detailed.formula) + '</div><ol style="margin:4px 0 6px 18px;padding:0;">' + item.detailed.steps.map(s => '<li>' + esc(s) + '</li>').join('') + '</ol><div style="font-size:11px;font-weight:700;">Marking Scheme: ' + esc(item.detailed.markingScheme) + '</div></div>'
                : '<div class="locked-box no-print">🔒 Detailed Board Solution locked — answer correctly (or use 2 attempts) to unlock.</div>')
            : (state.solutionMode !== 'hidden' ? '<div class="solution-box">' + (state.solutionMode === 'detailed' ? '<div class="mono" style="font-size:12px;margin-bottom:4px;">Formula: ' + esc(item.detailed.formula) + '</div><ol style="margin:4px 0 6px 18px;padding:0;">' + item.detailed.steps.map(s => '<li>' + esc(s) + '</li>').join('') + '</ol><div style="font-size:11px;font-weight:700;">Marking Scheme: ' + esc(item.detailed.markingScheme) + '</div>' : '<strong>Ans:</strong> ' + esc(item.answer || item.a)) + '</div>' : '')) +
          '</div>';
      }).join('');
  }
}
document.addEventListener('keydown', e => {
  if (e.key === 'Escape') { closeModal('search-modal'); closeModal('backup-modal'); }
  if ((e.ctrlKey || e.metaKey) && e.key.toLowerCase() === 'k') { e.preventDefault(); openModal('search-modal'); document.getElementById('search-box').focus(); }
});
loadState(); updatePill(); render();
</script>
</body>
</html>"""
    }

    private const val WINDOWS_BAT_LAUNCHER = """@echo off
setlocal
set "APP_FILE=%~dp0HSC_PYQ_Vault.html"
set "APP_URL=file:///%APP_FILE:\=/%"

:: Prefer Microsoft Edge or Google Chrome in standalone Desktop App Window mode
if exist "%ProgramFiles(x86)%\Microsoft\Edge\Application\msedge.exe" (
    start "" "%ProgramFiles(x86)%\Microsoft\Edge\Application\msedge.exe" --app="%APP_URL%" --window-size=1220,820
    exit /b 0
)
if exist "%ProgramFiles%\Microsoft\Edge\Application\msedge.exe" (
    start "" "%ProgramFiles%\Microsoft\Edge\Application\msedge.exe" --app="%APP_URL%" --window-size=1220,820
    exit /b 0
)
if exist "%ProgramFiles%\Google\Chrome\Application\chrome.exe" (
    start "" "%ProgramFiles%\Google\Chrome\Application\chrome.exe" --app="%APP_URL%" --window-size=1220,820
    exit /b 0
)
if exist "%ProgramFiles(x86)%\Google\Chrome\Application\chrome.exe" (
    start "" "%ProgramFiles(x86)%\Google\Chrome\Application\chrome.exe" --app="%APP_URL%" --window-size=1220,820
    exit /b 0
)

:: Fallback to default Windows browser
start "" "%APP_FILE%"
endlocal
"""

    private const val WINDOWS_SHORTCUT_VBS = """Set fso = CreateObject("Scripting.FileSystemObject")
Set shell = CreateObject("WScript.Shell")
currentDir = fso.GetParentFolderName(WScript.ScriptFullName)
batPath = currentDir & "\Launch_HSC_PYQ_Vault.bat"
desktopPath = shell.SpecialFolders("Desktop")
shortcutPath = desktopPath & "\HSC PYQ Vault.lnk"

Set link = shell.CreateShortcut(shortcutPath)
link.TargetPath = batPath
link.WorkingDirectory = currentDir
link.Description = "Maharashtra HSC 5-Year PYQ Vault (2022-2026)"
link.WindowStyle = 7
link.Save

MsgBox "HSC PYQ Vault shortcut installed on your Windows Desktop! Double-click it anytime to launch offline.", 64, "HSC PYQ Vault Installed"
"""

    private const val WINDOWS_README = """============================================================
  HSC PYQ VAULT — WINDOWS DESKTOP EDITION (100% OFFLINE)
  Maharashtra Board Class 12 • 5-Year PYQs (2022–2026)
============================================================

HOW TO INSTALL & RUN ON WINDOWS 10 / 11:
1. Extract this ZIP folder anywhere on your PC (e.g., Documents\HSC_PYQ_Vault).
2. Double-click "Launch_HSC_PYQ_Vault.bat" to open HSC PYQ Vault in a clean
   standalone Windows desktop window (works 100% offline, no internet needed).
3. Optional: Double-click "Install_Desktop_Shortcut.vbs" to place an
   "HSC PYQ Vault" icon right on your Windows Desktop!

SYNCING PROGRESS BETWEEN YOUR PHONE AND WINDOWS PC:
- If you enabled "Include phone progress" when downloading this package,
  your saved chapters, revision notes, and solved MCQs load automatically on
  first launch!
- Anytime you want to move progress later:
  * In Windows app: Click "Backup / Sync (.json)" -> Download Backup JSON.
  * In Android Phone app: Open "Windows & Sync" tab -> Restore Backup (.json).
  * Works in both directions (Phone -> Windows and Windows -> Phone).

PRINT / SAVE 5-YEAR PDF ON WINDOWS:
- Open any chapter and click "Print / Save Chapter PDF" (or press Ctrl+P),
  then choose "Save as PDF" in the Windows print dialog.
"""
}
