package app.giant.ui.kit

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import app.giant.R

/** A 1950s picture book: cream paper, brown pencil, brick red, mustard, teal and sage gouache. */
object C {
    val paper = Color(0xFFF6EEDB)
    val paper2 = Color(0xFFEDE0C2)
    val paperEdge = Color(0xFFD3BE92)
    val ink = Color(0xFF3B2C20)
    val ink2 = Color(0xFF6F5A45)
    val faint = Color(0xFFA08A6C)
    val brick = Color(0xFFB4533A)
    val brickDeep = Color(0xFF8E3D2A)
    val mustard = Color(0xFFD9A93F)
    val mustardLight = Color(0xFFF3DFA6)
    val teal = Color(0xFF3F7F7A)
    val tealDeep = Color(0xFF2C5D59)
    val sage = Color(0xFF8DA273)
    val sageLight = Color(0xFFDCE4C8)
    val sky = Color(0xFF7FA1B8)
    val night = Color(0xFF2A2420)
    val scrim = Color(0x99231B12)
    val note = Color(0xFFFFF8E6)
}

/** Kurale: a book face with a fairy-tale hand, for names and titles. */
val Display = FontFamily(Font(R.font.kurale, FontWeight.Normal))
val Serif = FontFamily(
    Font(R.font.serif_regular, FontWeight.Normal),
    Font(R.font.serif_italic, FontWeight.Normal, FontStyle.Italic),
    Font(R.font.serif_bold, FontWeight.Bold),
)
val Sans = FontFamily(
    Font(R.font.sans_regular, FontWeight.Normal),
    Font(R.font.sans_medium, FontWeight.Medium),
    Font(R.font.sans_bold, FontWeight.Bold),
)

object T {
    val huge = TextStyle(fontFamily = Display, fontSize = 56.sp, lineHeight = 60.sp, color = C.ink)
    val big = TextStyle(fontFamily = Display, fontSize = 30.sp, lineHeight = 36.sp, color = C.ink)
    val title = TextStyle(fontFamily = Display, fontSize = 24.sp, lineHeight = 29.sp, color = C.ink)
    val h3 = TextStyle(fontFamily = Display, fontSize = 19.sp, lineHeight = 24.sp, color = C.ink)
    val name = TextStyle(fontFamily = Display, fontSize = 15.sp, lineHeight = 18.sp, color = C.ink)
    val body = TextStyle(fontFamily = Serif, fontSize = 17.sp, lineHeight = 24.sp, color = C.ink)
    val note = TextStyle(fontFamily = Serif, fontStyle = FontStyle.Italic, fontSize = 19.sp, lineHeight = 26.sp, color = C.ink)
    val italic = TextStyle(fontFamily = Serif, fontStyle = FontStyle.Italic, fontSize = 15.5.sp, lineHeight = 21.sp, color = C.ink2)
    val ui = TextStyle(fontFamily = Sans, fontSize = 15.5.sp, lineHeight = 20.sp, color = C.ink)
    val uiM = TextStyle(fontFamily = Sans, fontWeight = FontWeight.Medium, fontSize = 15.5.sp, lineHeight = 20.sp, color = C.ink)
    val small = TextStyle(fontFamily = Sans, fontSize = 13.5.sp, lineHeight = 18.sp, color = C.ink2)
    val tiny = TextStyle(fontFamily = Sans, fontSize = 12.sp, lineHeight = 15.sp, color = C.ink2)
    val btn = TextStyle(fontFamily = Sans, fontWeight = FontWeight.Bold, fontSize = 16.sp, letterSpacing = 0.3.sp)
}

@Composable
fun GiantTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = lightColorScheme(primary = C.brick, background = C.paper, surface = C.paper, onSurface = C.ink, onBackground = C.ink),
        content = content,
    )
}
