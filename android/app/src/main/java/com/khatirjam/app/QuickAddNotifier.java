package com.khatirjam.app;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.graphics.BitmapFactory;
import android.os.Build;
import androidx.core.app.NotificationCompat;
import androidx.core.app.NotificationManagerCompat;
import androidx.core.app.RemoteInput;

/** اعلان سنجاق‌شده‌ای که با یک دکمهٔ «خرج» بدون باز کردن برنامه خرج ثبت می‌کند. */
final class QuickAddNotifier {
    static final String CHANNEL = "quick_add";
    static final String ACTION_ADD = "com.khatirjam.app.QUICK_ADD";
    static final String KEY_TEXT = "quick_add_text";
    private static final int NOTIF_ID = 7001;

    private QuickAddNotifier() {}

    static void show(Context ctx, String status) {
        Context c = ctx.getApplicationContext();
        NotificationManager nm = (NotificationManager) c.getSystemService(Context.NOTIFICATION_SERVICE);
        if (Build.VERSION.SDK_INT >= 26) {
            NotificationChannel ch = new NotificationChannel(CHANNEL, "ثبت سریع خرج", NotificationManager.IMPORTANCE_LOW);
            ch.setDescription("اعلان سنجاق‌شده برای ثبت سریع خرج");
            ch.setShowBadge(false);
            nm.createNotificationChannel(ch);
        }

        RemoteInput input = new RemoteInput.Builder(KEY_TEXT).setLabel("خرج جدیدت رو سریع اضافه کن").build();
        Intent addIntent = new Intent(c, QuickAddReceiver.class).setAction(ACTION_ADD).setPackage(c.getPackageName());
        int mutable = Build.VERSION.SDK_INT >= 31 ? PendingIntent.FLAG_MUTABLE : 0;
        PendingIntent addPi = PendingIntent.getBroadcast(c, 1, addIntent, PendingIntent.FLAG_UPDATE_CURRENT | mutable);
        NotificationCompat.Action addAction = new NotificationCompat.Action.Builder(
                R.drawable.ic_stat_quick_add, "＋  خرج جدیدت رو سریع اضافه کن", addPi)
                .addRemoteInput(input)
                .setAllowGeneratedReplies(false)
                .build();

        Intent open = new Intent(c, MainActivity.class).setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_SINGLE_TOP);
        PendingIntent openPi = PendingIntent.getActivity(c, 2, open, PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE);

        Notification n = new NotificationCompat.Builder(c, CHANNEL)
                .setSmallIcon(R.drawable.ic_stat_quick_add)
                .setContentTitle("خاطرجمع")
                .setContentText(status != null ? status : "مثلاً: نان ۵۰ هزار")
                .setLargeIcon(BitmapFactory.decodeResource(c.getResources(), R.drawable.quick_add_logo))
                .setColor(0xFF0D9488)
                .setOngoing(true)
                .setOnlyAlertOnce(true)
                .setShowWhen(false)
                .setPriority(NotificationCompat.PRIORITY_LOW)
                .setCategory(NotificationCompat.CATEGORY_STATUS)
                .setContentIntent(openPi)
                .addAction(addAction)
                .build();
        try {
            NotificationManagerCompat.from(c).notify(NOTIF_ID, n);
        } catch (SecurityException ignored) {
            // مجوز اعلان داده نشده
        }
    }

    static void hide(Context ctx) {
        NotificationManagerCompat.from(ctx.getApplicationContext()).cancel(NOTIF_ID);
    }
}
