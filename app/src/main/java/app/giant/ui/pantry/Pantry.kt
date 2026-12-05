package app.giant.ui.pantry

import android.content.Intent
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import app.giant.data.Store
import app.giant.data.World
import app.giant.domain.Picker
import app.giant.domain.Requests
import app.giant.domain.Supply
import app.giant.domain.tr
import app.giant.ui.Ui
import app.giant.ui.kit.Btn
import app.giant.ui.kit.C
import app.giant.ui.kit.Faded
import app.giant.ui.kit.Ghost
import app.giant.ui.kit.Ic
import app.giant.ui.kit.Icon
import app.giant.ui.kit.Pic
import app.giant.ui.kit.Round
import app.giant.ui.kit.Sheet
import app.giant.ui.kit.T
import app.giant.ui.kit.TopBar

/**
 * The pantry: everything the notes may ask for. Bright = at home, faded = not; a missing thing
 * shows how many new notes it would bring. Long press puts it on the shopping list.
 */
@OptIn(ExperimentalFoundationApi::class)
@Composable
fun PantryScreen(store: Store, w: World) {
    var list by remember { mutableStateOf(false) }
    val ctx = LocalContext.current
    Box(Modifier.fillMaxSize().background(C.paper)) {
        Pic("bg_paper", Modifier.fillMaxSize(), scale = ContentScale.Crop)
        Column(Modifier.fillMaxSize().statusBarsPadding().navigationBarsPadding().padding(horizontal = 16.dp, vertical = 6.dp)) {
            TopBar(tr("Кладовка", "Pantry"), tr("Есть дома: ${w.pantry.size} из ${Supply.entries.size}", "At home: ${w.pantry.size} of ${Supply.entries.size}"), right = {
                Round(Ic.CART, size = 44.dp, badge = w.shopping.size) { list = true }
            }) { Ui.back() }
            Text(
                tr("Нажмите, если это есть дома. Долгое нажатие – в список покупок.", "Tap what you have at home. Long press – onto the shopping list."),
                style = T.italic, modifier = Modifier.padding(vertical = 4.dp),
            )
            LazyVerticalGrid(GridCells.Fixed(4), Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(6.dp), horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                items(Supply.entries, key = { it.id }) { s ->
                    val have = s.id in w.pantry
                    val opens = if (have) 0 else Picker.opens(s, Requests.list, w.pantry, w.living, w.ages)
                    Column(
                        Modifier.clip(RoundedCornerShape(14.dp))
                            .background(if (have) C.paper else C.paper2.copy(alpha = 0.5f))
                            .border(if (have) 1.5.dp else 1.dp, if (have) C.sage else C.paperEdge, RoundedCornerShape(14.dp))
                            .combinedClickable(onClick = { store.togglePantry(s.id) }, onLongClick = { store.toggleShopping(s.id) })
                            .padding(6.dp).heightIn(min = 104.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                    ) {
                        Box {
                            Pic(s.pic, Modifier.size(54.dp), filter = if (have) null else Faded, alpha = if (have) 1f else 0.55f)
                            if (have) Box(Modifier.align(Alignment.TopEnd).offset(6.dp, (-2).dp).size(18.dp).clip(CircleShape).background(C.sage), contentAlignment = Alignment.Center) {
                                Icon(Ic.CHECK, C.paper, 13.dp)
                            }
                            if (s.id in w.shopping) Box(Modifier.align(Alignment.TopStart).offset((-6).dp, (-4).dp)) { Icon(Ic.CART, C.ink, 14.dp) }
                        }
                        Spacer(Modifier.height(2.dp))
                        Text(s.title, style = T.tiny.copy(color = if (have) C.ink else C.ink2), textAlign = TextAlign.Center, maxLines = 2)
                        if (opens > 0) Text("+$opens", style = T.tiny.copy(color = C.brick))
                    }
                }
            }
        }
        Sheet(list, { list = false }) {
            Text(tr("Список покупок", "Shopping list"), style = T.title)
            Spacer(Modifier.height(6.dp))
            if (w.shopping.isEmpty()) {
                Text(tr("Пусто. Долгое нажатие на вещь в кладовке добавит её сюда.", "Empty. Long-press anything in the pantry to add it."), style = T.italic)
            } else {
                Text(tr("Отметьте, что купили – вещь сразу встанет на полку.", "Tick what you bought – it goes straight on the shelf."), style = T.italic)
                Spacer(Modifier.height(6.dp))
                for (id in w.shopping.sorted()) {
                    val s = Supply.of(id) ?: continue
                    val opens = Picker.opens(s, Requests.list, w.pantry, w.living, w.ages)
                    Row(
                        Modifier.fillMaxWidth().clip(RoundedCornerShape(12.dp)).clickable { store.bought(id) }.padding(vertical = 4.dp),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Box(Modifier.size(24.dp).clip(RoundedCornerShape(7.dp)).border(1.5.dp, C.paperEdge, RoundedCornerShape(7.dp)))
                        Spacer(Modifier.width(10.dp))
                        Pic(s.pic, Modifier.size(36.dp))
                        Spacer(Modifier.width(10.dp))
                        Text(s.title, style = T.ui, modifier = Modifier.weight(1f))
                        if (opens > 0) Text(tr("+$opens затей", "+$opens notes"), style = T.tiny.copy(color = C.brick))
                    }
                }
                Spacer(Modifier.height(12.dp))
                Btn(tr("Отправить список", "Send the list"), Modifier.fillMaxWidth()) {
                    val text = tr("Купить для игр:\n", "To buy for play:\n") + w.shopping.mapNotNull { Supply.of(it)?.title }.joinToString("\n") { "– $it" }
                    ctx.startActivity(Intent.createChooser(Intent(Intent.ACTION_SEND).setType("text/plain").putExtra(Intent.EXTRA_TEXT, text), null))
                }
            }
            Spacer(Modifier.height(8.dp))
            Ghost(tr("Закрыть", "Close"), Modifier.fillMaxWidth()) { list = false }
        }
    }
}
