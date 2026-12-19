package androidx.browser.trusted;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Context;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: classes.dex */
@RequiresApi
@RestrictTo
class h {
    @Nullable
    static Notification a(Context r2, NotificationManager r3, Notification r4, String r5, String r6) {
        c.a(r3, new NotificationChannel(r5, r6, 3));
        if (e.a(d.a(r3, r5)) != 0) goto L6;
        return null;
    L6:
        Notification.Builder r7 = f.a(r2, r4);
        g.a(r7, r5);
        return r7.build();
    }

    static boolean b(NotificationManager r0, String r1) {
        NotificationChannel r2 = d.a(r0, r1);
        if (r2 != null) goto L5;
    L8:
        return true;
    L5:
        if (e.a(r2) != 0) goto L8;
        return false;
    }
}
