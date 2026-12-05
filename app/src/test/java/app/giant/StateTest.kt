package app.giant

import app.giant.data.World
import org.json.JSONObject
import org.junit.Assert.assertEquals
import org.junit.Test

class StateTest {
    /** A profile saved before there were several giants keeps its child and plays. */
    @Test fun oldSingleChildMigrates() {
        val old = """{"child":{"name":"Тимур","birth":1577869200000,"she":false},"sessions":[{"id":1,"req":"snails","start":0,"end":60000,"away":0,"rating":2}]}"""
        val w = World.from(JSONObject(old))
        assertEquals(listOf("Тимур"), w.children.map { it.name })
        assertEquals(1L, w.children[0].id)
        assertEquals(listOf("Тимур"), w.playing.map { it.name })
        assertEquals(true, w.sessions[0].with(1L))
        val again = World.from(w.toJson())
        assertEquals(w.children, again.children)
    }
}
