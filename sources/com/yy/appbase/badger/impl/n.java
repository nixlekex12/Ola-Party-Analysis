package com.yy.appbase.badger.impl;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import androidx.core.app.NotificationCompat;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.base.utils.u0;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class n implements com.yy.appbase.badger.a {
    public n() {
    }

    private void c(Notification r7, int r8) {
        Object r9 = r7.getClass().getDeclaredField("extraNotification").get(r7);     // Catch: Exception -> L5
        r9.getClass().getDeclaredMethod("setMessageCount", new Class[]{Integer.TYPE}).invoke(r9, new Object[]{Integer.valueOf(r8)});     // Catch: Exception -> L5
        return;
    L5:
        e = move-exception;
        com.yy.base.logger.m.c("XiaoMiHomeBadger", "Unable to execute badge", e, new Object[0]);
    }

    private PendingIntent d() {
        Intent r0 = new Intent();
        r0.setClassName(com.yy.base.g.b, "com.yy.hiyo.MainActivity");
        r0.addFlags(268435456);
        return PendingIntent.getActivity(com.yy.base.g.b, 0, r0, u0.a(268435456));
    }

    private Notification e(String r6) {
        Context r0 = com.yy.base.g.b;
        NotificationManager r1 = (NotificationManager) com.yy.base.g.b.getSystemService(RemoteMessageConst.NOTIFICATION);
        NotificationCompat.d r2 = new NotificationCompat.d(r0, "default");
        int r3 = Build.VERSION.SDK_INT;
        if (r3 <= 27) goto L5;
        int r4 = R.drawable.push_logo_white;
    L6:
        r2.I(r4);
        r2.r(r6);
        r2.q(r6);
        Notification r7 = r2.b();
        if (r3 < 26) goto L9;
        NotificationChannel r5 = new NotificationChannel("default", "default", 3);
        com.google.android.gms.ads.internal.util.f.a(r5, true);
        androidx.browser.trusted.c.a(r1, r5);
    L9:
        r7.when = System.currentTimeMillis();
        r7.flags |= 16;
        r7.contentIntent = d();
        return r7;
    L5:
        r4 = R.drawable.push_logo;
        goto L6
    }

    @Override // com.yy.appbase.badger.a
    public List<String> a() {
        return Arrays.asList(new String[]{"com.miui.miuilite", "com.miui.home", "com.miui.miuihome", "com.miui.miuihome2", "com.miui.mihome", "com.miui.mihome2", "com.i.miui.launcher"});
    }

    @Override // com.yy.appbase.badger.a
    public void b(Context r2, ComponentName r3, int r4) {
        Notification r5 = com.yy.appbase.badger.e.d();     // Catch: Exception -> L7
        if (r5 != null) goto L5;
        r5 = e("");     // Catch: Exception -> L7
    L5:
        c(r5, r4);     // Catch: Exception -> L7
        return;
    L7:
        e = move-exception;
        com.yy.base.logger.m.c("XiaoMiHomeBadger", "executeBadge error", e, new Object[0]);
    }
}
