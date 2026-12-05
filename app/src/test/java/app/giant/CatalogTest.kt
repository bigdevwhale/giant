package app.giant

import app.giant.domain.Filters
import app.giant.domain.Folk
import app.giant.domain.Picker
import app.giant.domain.Requests
import app.giant.domain.Supply
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.BeforeClass
import org.junit.Test
import java.io.File

class CatalogTest {
    companion object {
        @BeforeClass @JvmStatic fun load() = Requests.load(File("src/main/assets/requests.json").readText())
    }

    @Test fun everyEntryParses() {
        val raw = org.json.JSONArray(File("src/main/assets/requests.json").readText()).length()
        assertEquals(raw, Requests.list.size)
    }

    @Test fun everyResidentHasNotes() {
        for (f in Folk.entries) assertTrue(f.name, Requests.list.count { it.folk == f } >= 5)
    }

    /** With the common supplies and only the starting residents, every age gets a choice, even lying down. */
    @Test fun everyAgeHasNotesFromTheStart() {
        val pantry = Supply.entries.filter { it.common }.map { it.id }.toSet()
        val living = Folk.living(0).toSet()
        for (age in 1..6) {
            val months = age * 12 + 2
            assertTrue("age $age", Picker.candidates(Requests.list, Filters(), listOf(months), pantry, living).size >= 8)
            assertTrue("age $age tired", Picker.candidates(Requests.list, Filters(energy = 0, mess = 0), listOf(months), pantry, living).size >= 3)
        }
    }

    @Test fun twoGiantsAlwaysGetNotes() {
        val pantry = Supply.entries.filter { it.common }.map { it.id }.toSet()
        val living = Folk.entries.toSet()
        for (a in 1..6) for (b in a..6) {
            val n = Picker.candidates(Requests.list, Filters(), listOf(a * 12 + 2, b * 12 + 2), pantry, living).size
            assertTrue("ages $a+$b", n >= 3)
        }
        assertTrue(Picker.TOGETHER.all { Requests.of(it) != null })
    }
}
