package app.giant

import android.app.Application
import android.content.Context
import app.giant.data.Store
import app.giant.domain.Lang
import app.giant.domain.Requests
import app.giant.work.Notes
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob

class App : Application() {
    val scope = CoroutineScope(SupervisorJob() + Dispatchers.Main.immediate)
    lateinit var store: Store
        private set

    override fun onCreate() {
        super.onCreate()
        Lang.ru = resources.configuration.locales[0].language == "ru"
        Requests.load(assets.open("requests.json").bufferedReader().use { it.readText() })
        store = Store(this, scope)
        Notes.channels(this)
        if (!BuildConfig.DEMO) Notes.schedule(this, store.now().remind)
    }
}

val Context.app: App get() = applicationContext as App
val Context.store: Store get() = app.store
