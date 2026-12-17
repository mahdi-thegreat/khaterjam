package com.khatirjam.app;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.core.app.RemoteInput;

public class QuickAddReceiver extends BroadcastReceiver {
    @Override
    public void onReceive(Context context, Intent intent) {
        String action = intent.getAction();
        if (Intent.ACTION_BOOT_COMPLETED.equals(action) || Intent.ACTION_MY_PACKAGE_REPLACED.equals(action)) {
            if (QuickAddStore.isEnabled(context)) QuickAddNotifier.show(context, null);
            return;
        }
        if (!QuickAddNotifier.ACTION_ADD.equals(action)) return;
        Bundle results = RemoteInput.getResultsFromIntent(intent);
        CharSequence text = results == null ? null : results.getCharSequence(QuickAddNotifier.KEY_TEXT);
        String t = text == null ? "" : text.toString().trim();
        if (t.isEmpty()) {
            QuickAddNotifier.show(context, null);
            return;
        }
        QuickAddStore.push(context, t);
        // بازنشانی اعلان تا نشانگر «در حال ارسال» برود
        QuickAddNotifier.show(context, "✓ «" + t + "» ذخیره شد؛ با باز شدن برنامه در حساب ثبت می‌شود");
    }
}
