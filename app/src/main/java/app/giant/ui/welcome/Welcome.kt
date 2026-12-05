package app.giant.ui.welcome

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import app.giant.data.Child
import app.giant.data.Store
import app.giant.domain.Supply
import app.giant.domain.monthName
import app.giant.domain.tr
import app.giant.ui.kit.Btn
import app.giant.ui.kit.C
import app.giant.ui.kit.Faded
import app.giant.ui.kit.Field
import app.giant.ui.kit.Ghost
import app.giant.ui.kit.Pic
import app.giant.ui.kit.Section
import app.giant.ui.kit.T
import java.util.Calendar

/** Three short steps: the story, who the giant is, what's at home. */
@Composable
fun WelcomeScreen(store: Store) {
    var step by remember { mutableIntStateOf(0) }
    var child by remember { mutableStateOf(Child("", defaultBirth(), false)) }
    var pantry by remember { mutableStateOf(Supply.entries.filter { it.common }.map { it.id }.toSet()) }
    Box(Modifier.fillMaxSize().background(C.paper)) {
        when (step) {
            0 -> Column(Modifier.fillMaxSize()) {
                Box(Modifier.weight(1f).fillMaxWidth()) {
                    Pic("intro", Modifier.fillMaxSize(), scale = ContentScale.Crop)
                }
                Column(Modifier.fillMaxWidth().navigationBarsPadding().padding(22.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(tr("Под кроватью живёт город", "A town lives under the bed"), style = T.big, textAlign = TextAlign.Center)
                    Spacer(Modifier.height(8.dp))
                    Text(
                        tr("Его жители крошечные и многого не умеют сами. Каждый день кто-нибудь из них присылает вашему малышу просьбу: нарисовать вывеску, слепить улитку, построить мост. Вам не нужно ничего придумывать – только приготовить, что написано, и включить таймер.",
                            "Its folk are tiny and can't do much themselves. Every day one of them sends your little one a request: draw a sign, make a snail, build a bridge. You don't have to think of anything – just put out what it says and start the timer."),
                        style = T.body, textAlign = TextAlign.Center,
                    )
                    Spacer(Modifier.height(16.dp))
                    Btn(tr("Познакомиться", "Let's meet"), Modifier.fillMaxWidth()) { step = 1 }
                }
            }
            1 -> Column(Modifier.fillMaxSize().statusBarsPadding().navigationBarsPadding().padding(22.dp)) {
                Text(tr("Кто наш великан?", "Who's our giant?"), style = T.big)
                Spacer(Modifier.height(4.dp))
                Text(tr("Возраст нужен, чтобы записки подходили по силам.", "Age keeps the notes right for them."), style = T.italic)
                Column(Modifier.weight(1f)) { ChildForm(child) { child = it } }
                Btn(tr("Дальше", "Next"), Modifier.fillMaxWidth()) { step = 2 }
            }
            else -> Column(Modifier.fillMaxSize().statusBarsPadding().navigationBarsPadding().padding(horizontal = 18.dp, vertical = 16.dp)) {
                Text(tr("Что есть дома?", "What's at home?"), style = T.big)
                Spacer(Modifier.height(4.dp))
                Text(tr("Я отметил то, что есть почти у всех. Снимите лишнее и добавьте своё – потом можно поменять в кладовке.", "I've ticked what nearly everyone has. Untick and add – you can change it in the pantry later."), style = T.italic)
                Spacer(Modifier.height(8.dp))
                LazyVerticalGrid(GridCells.Fixed(4), Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(6.dp), horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    items(Supply.entries, key = { it.id }) { s ->
                        val on = s.id in pantry
                        Column(
                            Modifier.clip(RoundedCornerShape(12.dp)).background(if (on) C.paper else C.paper2.copy(alpha = 0.5f))
                                .border(if (on) 1.5.dp else 1.dp, if (on) C.sage else C.paperEdge, RoundedCornerShape(12.dp))
                                .clickable { pantry = if (on) pantry - s.id else pantry + s.id }.padding(6.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                        ) {
                            Pic(s.pic, Modifier.size(46.dp), filter = if (on) null else Faded, alpha = if (on) 1f else 0.5f)
                            Text(s.title, style = T.tiny.copy(color = if (on) C.ink else C.ink2), textAlign = TextAlign.Center, maxLines = 2)
                        }
                    }
                }
                Spacer(Modifier.height(10.dp))
                Btn(tr("В город!", "To town!"), Modifier.fillMaxWidth()) {
                    store.welcome(child.copy(name = child.name.trim()), pantry)
                }
            }
        }
    }
}

fun defaultBirth(): Long = Calendar.getInstance().apply {
    add(Calendar.YEAR, -3); set(Calendar.DAY_OF_MONTH, 1); set(Calendar.HOUR_OF_DAY, 12)
}.timeInMillis

/** Name, boy or girl, year and month of birth. */
@OptIn(ExperimentalLayoutApi::class)
@Composable
fun ChildForm(c: Child, onChange: (Child) -> Unit) {
    val cal = Calendar.getInstance().apply { timeInMillis = c.birth }
    val year = cal.get(Calendar.YEAR)
    val month = cal.get(Calendar.MONTH)
    val nowYear = Calendar.getInstance().get(Calendar.YEAR)
    fun with(y: Int, m: Int) = Calendar.getInstance().apply { set(y, m, 1, 12, 0, 0); set(Calendar.MILLISECOND, 0) }.timeInMillis
    Section(tr("Имя", "Name"))
    Field(c.name, { onChange(c.copy(name = it.take(24))) }, tr("Например, Миша", "For example, Sam"), Modifier.fillMaxWidth())
    Spacer(Modifier.height(10.dp))
    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        for ((she, label) in listOf(false to tr("мальчик", "boy"), true to tr("девочка", "girl"))) {
            if (c.she == she) Btn(label, Modifier.weight(1f), color = C.teal) {} else Ghost(label, Modifier.weight(1f)) { onChange(c.copy(she = she)) }
        }
    }
    Section(tr("Год рождения", "Year of birth"))
    FlowRow(horizontalArrangement = Arrangement.spacedBy(6.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
        for (y in nowYear - 9..nowYear) Pill("$y", y == year) { onChange(c.copy(birth = with(y, month))) }
    }
    Section(tr("Месяц", "Month"))
    FlowRow(horizontalArrangement = Arrangement.spacedBy(6.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
        for (m in 0..11) Pill(monthName(m).take(3), m == month) { onChange(c.copy(birth = with(year, m))) }
    }
}

@Composable
private fun Pill(text: String, on: Boolean, onClick: () -> Unit) {
    Box(
        Modifier.clip(RoundedCornerShape(12.dp)).background(if (on) C.teal else C.paper)
            .border(1.dp, if (on) C.tealDeep else C.paperEdge, RoundedCornerShape(12.dp))
            .clickable(onClick = onClick).padding(horizontal = 12.dp, vertical = 9.dp).width(40.dp),
        contentAlignment = Alignment.Center,
    ) { Text(text, style = T.small.copy(color = if (on) C.paper else C.ink)) }
}
