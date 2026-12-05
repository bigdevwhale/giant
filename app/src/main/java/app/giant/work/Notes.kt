package app.giant.work

import android.Manifest
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import androidx.core.content.ContextCompat
import androidx.work.CoroutineWorker
import androidx.work.ExistingWorkPolicy
import androidx.work.OneTimeWorkRequestBuilder
import androidx.work.WorkManager
import androidx.work.WorkerParameters
import app.giant.MainActivity
import app.giant.R
import app.giant.domain.Folk
import app.giant.domain.Lang
import app.giant.domain.dayStart
import app.giant.domain.tr
import app.giant.store
import java.util.concurrent.TimeUnit

/** The running timer in the shade, and the evening note from town. */
object Notes {
    private const val PLAY = "play"
    private const val NOTES = "notes"
    private const val PLAY_ID = 1
    private const val NOTE_ID = 2
    const val ACTION_NOTE = "app.giant.NOTE"

    fun channels(ctx: Context) {
        val nm = ctx.getSystemService(NotificationManager::class.java)
        nm.createNotificationChannel(NotificationChannel(PLAY, ctx.getString(R.string.channel_play), NotificationManager.IMPORTANCE_LOW))
        nm.createNotificationChannel(NotificationChannel(NOTES, ctx.getString(R.string.channel_notes), NotificationManager.IMPORTANCE_DEFAULT))
    }

    /** Before Android 13 notifications need no runtime permission. */
    private fun allowed(ctx: Context) = android.os.Build.VERSION.SDK_INT < 33 ||
        ContextCompat.checkSelfPermission(ctx, Manifest.permission.POST_NOTIFICATIONS) == PackageManager.PERMISSION_GRANTED

    @android.annotation.SuppressLint("MissingPermission") // checked by allowed()
    private fun post(ctx: Context, id: Int, n: android.app.Notification) {
        if (allowed(ctx)) runCatching { NotificationManagerCompat.from(ctx).notify(id, n) }
    }

    private fun open(ctx: Context, action: String? = null) = PendingIntent.getActivity(
        ctx, if (action == null) 0 else 1,
        Intent(ctx, MainActivity::class.java).apply { this.action = action; flags = Intent.FLAG_ACTIVITY_SINGLE_TOP or Intent.FLAG_ACTIVITY_CLEAR_TOP },
        PendingIntent.FLAG_IMMUTABLE or PendingIntent.FLAG_UPDATE_CURRENT,
    )

    /** A chronometer counting the active time; paused while the child is away. */
    fun playing(ctx: Context, title: String, activeMs: Long, away: Boolean) {
        if (!allowed(ctx)) return
        val n = NotificationCompat.Builder(ctx, PLAY)
            .setSmallIcon(R.drawable.ic_launcher_mono)
            .setContentTitle(title)
            .setContentText(if (away) tr("Пауза: малыш отвлёкся", "Paused: the little one wandered off") else tr("Играем", "Playing"))
            .setOngoing(true).setSilent(true)
            .setContentIntent(open(ctx))
            .apply {
                if (!away) { setUsesChronometer(true); setWhen(System.currentTimeMillis() - activeMs) } else setShowWhen(false)
            }
            .build()
        post(ctx, PLAY_ID, n)
    }

    fun stopPlaying(ctx: Context) = NotificationManagerCompat.from(ctx).cancel(PLAY_ID)

    fun schedule(ctx: Context, hour: Int) {
        val wm = WorkManager.getInstance(ctx)
        if (hour < 0) { wm.cancelUniqueWork("note"); return }
        val now = System.currentTimeMillis()
        var at = dayStart(now) + hour * 3_600_000L
        if (at <= now + 60_000) at += 86_400_000L
        wm.enqueueUniqueWork("note", ExistingWorkPolicy.REPLACE,
            OneTimeWorkRequestBuilder<NoteWorker>().setInitialDelay(at - now, TimeUnit.MILLISECONDS).build())
    }

    fun note(ctx: Context) {
        val w = ctx.store.now()
        if (w.child == null || !allowed(ctx)) return
        // no note on a day the giant already played
        if (w.sessions.any { dayStart(it.end) == dayStart(System.currentTimeMillis()) } || w.running != null) return
        val f = w.living.randomOrNull() ?: Folk.PAINTER
        val many = w.playing.size > 1
        val text = if (Lang.ru) "${f.title}: «${w.names}, ${if (many) "поможете" else "поможешь"}?»"
        else "${f.title}: “${w.names}, will you help?”"
        val n = NotificationCompat.Builder(ctx, NOTES)
            .setSmallIcon(R.drawable.ic_launcher_mono)
            .setContentTitle(text)
            .setContentText(tr("Откройте – там уже всё подобрано", "Open it – everything's already picked"))
            .setAutoCancel(true)
            .setContentIntent(open(ctx, ACTION_NOTE))
            .build()
        post(ctx, NOTE_ID, n)
    }
}

class NoteWorker(ctx: Context, p: WorkerParameters) : CoroutineWorker(ctx, p) {
    override suspend fun doWork(): Result {
        Notes.note(applicationContext)
        Notes.schedule(applicationContext, applicationContext.store.now().remind)
        return Result.success()
    }
}
