package androidx.work.impl.background.systemalarm;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import androidx.work.j;

/* JADX INFO: loaded from: classes.dex */
public class RescheduleReceiver extends BroadcastReceiver {
    private static final String a = null;

    static {
        a = j.f("RescheduleReceiver");
    }

    public RescheduleReceiver() {
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context r6, Intent r7) {
        j.c().a(a, String.format("Received intent %s", new Object[]{r7}), new Throwable[0]);
        if (Build.VERSION.SDK_INT >= 23) goto L10;
        r6.startService(b.e(r6));
        return;
    L10:
        androidx.work.impl.j.k(r6).t(goAsync());     // Catch: IllegalStateException -> L6
        return;
    L6:
        e = move-exception;
        j.c().b(a, "Cannot reschedule jobs. WorkManager needs to be initialized via a ContentProvider#onCreate() or an Application#onCreate().", new Throwable[]{e});
    }
}
