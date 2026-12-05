package app.giant.ui

import androidx.activity.compose.BackHandler
import androidx.compose.animation.Crossfade
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import app.giant.data.Outcome
import app.giant.data.Store
import app.giant.data.World
import app.giant.domain.Folk
import app.giant.ui.journal.JournalScreen
import app.giant.ui.kit.C
import app.giant.ui.kit.Still
import app.giant.ui.note.NoteScreen
import app.giant.ui.note.PrepScreen
import app.giant.ui.pantry.PantryScreen
import app.giant.ui.play.FinishScreen
import app.giant.ui.play.PlayScreen
import app.giant.ui.settings.SettingsScreen
import app.giant.ui.town.Overlays
import app.giant.ui.town.TownScreen
import app.giant.ui.welcome.WelcomeScreen

sealed class Screen {
    data object Town : Screen()
    /** A note from town; [folk] when the giant asked a particular resident. */
    data class Note(val folk: Folk? = null) : Screen()
    data class Prep(val req: String) : Screen()
    data object Play : Screen()
    data object Finish : Screen()
    data object Pantry : Screen()
    data object Journal : Screen()
    data object Settings : Screen()
}

/** The moment-to-moment state of the interface. */
object Ui {
    var stack by mutableStateOf(listOf<Screen>(Screen.Town))
    val screen get() = stack.last()

    /** The resident whose page is open over the town. */
    var resident by mutableStateOf<Folk?>(null)
    /** A craft photo shown full screen (session id). */
    var photo by mutableStateOf<Long?>(null)
    /** A thank-you note being read (session id). */
    var thanks by mutableStateOf<Long?>(null)
    /** What the last play brought: newcomer, festival. */
    var outcome by mutableStateOf<Outcome?>(null)
    /** The session that just landed in town: its house glows for a moment. */
    var fresh by mutableStateOf<Long?>(null)
    var help by mutableStateOf(false)

    fun go(s: Screen) { stack = stack + s }
    fun back() { if (stack.size > 1) stack = stack.dropLast(1) }
    fun home() { stack = listOf(Screen.Town) }
    fun replace(s: Screen) { stack = stack.dropLast(1) + s }
    fun reset() { stack = listOf(Screen.Town); resident = null; photo = null; thanks = null; outcome = null; help = false }
}

@Composable
fun Root(store: Store) {
    val w by store.world.collectAsState()
    if (w.child == null) { WelcomeScreen(store); return }
    val overlay = Ui.resident != null || Ui.photo != null || Ui.thanks != null || Ui.outcome != null || Ui.help
    BackHandler(enabled = Ui.stack.size > 1 && !overlay && Ui.screen != Screen.Play) { Ui.back() }
    Box(Modifier.fillMaxSize().background(C.paper)) {
        Crossfade(Ui.screen, animationSpec = tween(if (Still.on) 0 else 240), label = "screen") { s -> Screens(s, store, w) }
        Overlays(store, w)
    }
}

@Composable
private fun Screens(s: Screen, store: Store, w: World) {
    when (s) {
        Screen.Town -> TownScreen(store, w)
        is Screen.Note -> NoteScreen(store, w, s.folk)
        is Screen.Prep -> PrepScreen(store, w, s.req)
        Screen.Play -> PlayScreen(store, w)
        Screen.Finish -> FinishScreen(store, w)
        Screen.Pantry -> PantryScreen(store, w)
        Screen.Journal -> JournalScreen(store, w)
        Screen.Settings -> SettingsScreen(store, w)
    }
}
