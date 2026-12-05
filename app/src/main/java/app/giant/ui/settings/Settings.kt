package app.giant.ui.settings

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import app.giant.BuildConfig
import app.giant.currentLanguage
import app.giant.data.Store
import app.giant.data.World
import app.giant.domain.tr
import app.giant.setLanguage
import app.giant.ui.Ui
import app.giant.ui.kit.C
import app.giant.ui.kit.Choice
import app.giant.ui.kit.Pic
import app.giant.ui.kit.Section
import app.giant.ui.kit.T
import app.giant.ui.kit.TopBar
import app.giant.ui.welcome.ChildForm
import app.giant.ui.welcome.defaultBirth
import app.giant.ui.kit.Sheet
import app.giant.ui.kit.Ghost
import app.giant.ui.kit.Btn
import app.giant.domain.ageText
import app.giant.data.Child
import androidx.compose.foundation.layout.width
import androidx.compose.ui.Alignment
import androidx.compose.runtime.setValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.getValue
import app.giant.work.Notes

/** The StillCraft bot: deep links file a bug or an idea for this app, or follow its releases. */
object Community {
    private const val BOT = "https://t.me/ArcaneWhisperBot?start="
    const val SLUG = "giant"
    const val BUG = "${BOT}bug_$SLUG"
    const val IDEA = "${BOT}wish_$SLUG"
    const val FOLLOW = "${BOT}f_$SLUG"
    const val SUPPORT = "https://bigdevwhale.github.io/stillcraft/support/"
}

@Composable
fun SettingsScreen(store: Store, w: World) {
    val ctx = LocalContext.current
    var editing by remember { mutableStateOf<Child?>(null) }
    var removing by remember { mutableStateOf(false) }
    fun open(url: String) = runCatching { ctx.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(url)).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)) }
    Box(Modifier.fillMaxSize().background(C.paper)) {
        Pic("bg_paper", Modifier.fillMaxSize(), scale = ContentScale.Crop)
        Column(Modifier.fillMaxSize().statusBarsPadding().navigationBarsPadding().padding(horizontal = 18.dp, vertical = 6.dp)) {
            TopBar(tr("Настройки", "Settings")) { Ui.back() }
            Column(Modifier.weight(1f).verticalScroll(rememberScrollState())) {
                Section(if (w.children.size > 1) tr("Великаны", "Giants") else tr("Великан", "Giant"))
                for (c in w.children) {
                    Row(
                        Modifier.fillMaxWidth().clip(RoundedCornerShape(10.dp)).clickable { editing = c }.padding(vertical = 10.dp, horizontal = 4.dp),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Text(if (c.she) "👧" else "👦", style = T.h3)
                        Spacer(Modifier.width(10.dp))
                        Column(Modifier.weight(1f)) {
                            Text(c.name.ifBlank { tr("Без имени", "No name") }, style = T.uiM)
                            Text(ageText(c.birth), style = T.tiny)
                        }
                        Text(tr("изменить", "edit"), style = T.small.copy(color = C.brick))
                    }
                }
                Link(tr("+ Добавить ребёнка", "+ Add a child")) { editing = Child("", defaultBirth(), false, id = 0) }
                if (w.children.size > 1) Text(tr("Кто играет сегодня, выбирается на экране записки. Совместные затеи подбираются так, чтобы подходили всем.", "Who plays today is chosen on the note screen. Joint plays are picked to suit everyone."), style = T.italic)
                Section(tr("Вечерняя записка", "Evening note"))
                Text(tr("Если в этот день ещё не играли, в это время придёт записка от жителя.", "If there's been no play that day, a resident's note arrives at this time."), style = T.italic)
                Spacer(Modifier.height(6.dp))
                Choice(listOf(-1 to tr("не надо", "off"), 10 to "10:00", 16 to "16:00", 17 to "17:00", 18 to "18:00", 19 to "19:00"), w.remind) {
                    store.setRemind(it); Notes.schedule(ctx, it)
                }
                Section(tr("Язык", "Language"))
                Choice(listOf("" to tr("как в телефоне", "system"), "ru" to "Русский", "en" to "English"), currentLanguage()) { setLanguage(it) }
                Section("StillCraft")
                Link(tr("Сообщить об ошибке", "Report a bug")) { open(Community.BUG) }
                Link(tr("Предложить идею", "Suggest an idea")) { open(Community.IDEA) }
                Link(tr("Следить за новостями", "Follow the news")) { open(Community.FOLLOW) }
                Link(tr("Поддержать автора", "Support the author")) { open(Community.SUPPORT) }
                Spacer(Modifier.height(10.dp))
                Text(tr("Всё хранится только на этом телефоне. Версия ", "Everything stays on this phone. Version ") + BuildConfig.VERSION_NAME, style = T.tiny)
                Spacer(Modifier.height(20.dp))
            }
        }
        Sheet(editing != null, { editing = null; removing = false }) {
            val c = editing ?: return@Sheet
            val isNew = c.id == 0L
            Text(if (isNew) tr("Ещё один великан", "Another giant") else c.name.ifBlank { tr("Великан", "Giant") }, style = T.title)
            ChildForm(c) { editing = it }
            Spacer(Modifier.height(14.dp))
            Btn(if (isNew) tr("Добавить", "Add") else tr("Сохранить", "Save"), Modifier.fillMaxWidth()) {
                val t = c.copy(name = c.name.trim())
                if (isNew) store.addChild(t) else store.setChild(t)
                editing = null
            }
            if (!isNew && w.children.size > 1) {
                Spacer(Modifier.height(8.dp))
                if (!removing) Ghost(tr("Убрать из приложения", "Remove from the app"), Modifier.fillMaxWidth()) { removing = true }
                else Btn(tr("Точно убрать? Поделки останутся в городе", "Really remove? Crafts stay in town"), Modifier.fillMaxWidth(), color = C.brick) {
                    store.removeChild(c.id); editing = null; removing = false
                }
            }
        }
    }
}

@Composable
private fun Link(text: String, onClick: () -> Unit) {
    Row(Modifier.fillMaxWidth().clip(RoundedCornerShape(10.dp)).clickable(onClick = onClick).padding(vertical = 12.dp, horizontal = 4.dp)) {
        Text(text, style = T.ui.copy(color = C.brick))
    }
}
