package app.giant

import android.content.Intent
import android.os.Bundle
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.app.AppCompatDelegate
import androidx.core.os.LocaleListCompat
import androidx.lifecycle.lifecycleScope
import app.giant.data.Demo
import app.giant.data.Outcome
import app.giant.domain.Folk
import app.giant.domain.Lang
import app.giant.ui.Root
import app.giant.ui.Screen
import app.giant.ui.Ui
import app.giant.ui.kit.GiantTheme
import app.giant.ui.kit.Still
import app.giant.work.Notes
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        if (BuildConfig.DEMO && BuildConfig.DEMO_LANG.isNotEmpty() && AppCompatDelegate.getApplicationLocales().toLanguageTags() != BuildConfig.DEMO_LANG) {
            AppCompatDelegate.setApplicationLocales(LocaleListCompat.forLanguageTags(BuildConfig.DEMO_LANG)); return
        }
        Lang.ru = resources.configuration.locales[0].language == "ru"
        if (BuildConfig.SHOTS) Still.on = true
        if (BuildConfig.DEMO) Demo.seedIfEmpty(store)
        val t = android.graphics.Color.TRANSPARENT
        enableEdgeToEdge(statusBarStyle = SystemBarStyle.dark(t), navigationBarStyle = SystemBarStyle.dark(t))
        if (savedInstanceState == null) route(intent)
        setContent { GiantTheme { Root(store) } }
    }

    override fun onNewIntent(intent: Intent) {
        super.onNewIntent(intent)
        route(intent)
    }

    /** A running play always comes first; the shortcut and the evening note open a fresh note. */
    private fun route(i: Intent?) {
        val w = store.now()
        if (w.child == null) return
        when {
            w.running != null -> if (Ui.screen != Screen.Play && Ui.screen != Screen.Finish) Ui.go(Screen.Play)
            i?.action == Notes.ACTION_NOTE -> { Ui.home(); Ui.go(Screen.Note()) }
        }
        if (BuildConfig.DEMO) i?.getStringExtra("open")?.let { lifecycleScope.launch { openDemo(it) } }
    }

    /** Demo builds only: `--es open note|prep|play|finish|pantry|journal|settings|resident:<id>|thanks|arrive|festival`. */
    private suspend fun openDemo(what: String) {
        kotlinx.coroutines.delay(600)
        Ui.reset()
        val w = store.now()
        val arg = what.substringAfter(':', "")
        when (what.substringBefore(':')) {
            "note" -> Ui.go(Screen.Note())
            "prep" -> Ui.go(Screen.Prep(arg.ifEmpty { "snails" }))
            "play" -> { store.start(arg.ifEmpty { "snails" }, System.currentTimeMillis() - 7 * 60_000 - 12_000); Ui.go(Screen.Play) }
            "finish" -> { store.start("snails", System.currentTimeMillis() - 14 * 60_000); Ui.go(Screen.Finish) }
            "pantry" -> Ui.go(Screen.Pantry)
            "journal" -> Ui.go(Screen.Journal)
            "settings" -> Ui.go(Screen.Settings)
            "resident" -> Ui.resident = Folk.entries.firstOrNull { it.id == arg } ?: Folk.POTTER
            "thanks" -> Ui.thanks = w.thanks(System.currentTimeMillis()).firstOrNull()?.id
            "arrive" -> Ui.outcome = Outcome(w.sessions.last(), Folk.BAKER, false)
            "festival" -> Ui.outcome = Outcome(w.sessions.last(), null, true)
        }
    }
}

/** Switches the app language: "" follows the phone, "ru" or "en" pins it. */
fun setLanguage(tag: String) = AppCompatDelegate.setApplicationLocales(if (tag.isEmpty()) LocaleListCompat.getEmptyLocaleList() else LocaleListCompat.forLanguageTags(tag))
fun currentLanguage(): String = AppCompatDelegate.getApplicationLocales().toLanguageTags().substringBefore('-')
