package tv.athena.live.component.business.broadcasting.screencap;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.Service;
import android.graphics.BitmapFactory;
import android.os.Build;
import com.google.android.gms.ads.internal.util.f;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.xiaomi.push.service.a0;
import com.xiaomi.push.service.e0;
import com.xiaomi.push.service.g0;
import com.xiaomi.push.service.i0;
import com.xiaomi.push.service.k0;
import com.xiaomi.push.service.m0;

/* JADX INFO: loaded from: classes12.dex */
public class b {
    private static String a = "screen_sharing";
    private static int b = 1;
    private static String c = "Screen sharing";
    private static String d = "Teachee is sharing your screen.";
    private static int e = 17301628;

    static {
    }

    public static void a(Service r3) {
        int r0 = Build.VERSION.SDK_INT;
        NotificationManager r4 = (NotificationManager) r3.getSystemService(RemoteMessageConst.NOTIFICATION);
        if (r0 >= 26) goto L5;
        r4.cancel(b);
        return;
    L5:
        if (androidx.browser.trusted.d.a(r4, a) == null) goto L9;
        e0.a(r4, a);
        return;
    }

    public static void b(Service r5) {
        if (Build.VERSION.SDK_INT < 26) goto L5;
        NotificationManager r0 = (NotificationManager) r5.getSystemService(RemoteMessageConst.NOTIFICATION);
        NotificationChannel r1 = new NotificationChannel(a, c, 3);
        m0.a(r1, true);
        a.a(r1, -16711936);
        f.a(r1, true);
        i0.a(r1, "");
        g0.a(r1, 1);
        k0.a(r1, false);
        a0.a(r1, null, null);
        androidx.browser.trusted.c.a(r0, r1);
        Notification.Builder r2 = new Notification.Builder(r5, a);
    L6:
        Notification r3 = r2.setContentTitle(c).setContentText(d).setWhen(System.currentTimeMillis()).setSmallIcon(e).setLargeIcon(BitmapFactory.decodeResource(r5.getResources(), e)).build();
        r5.startForeground(b, r3);
        return;
    L5:
        r2 = new Notification.Builder(r5);
        goto L6
    }
}
