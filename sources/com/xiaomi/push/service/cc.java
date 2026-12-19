package com.xiaomi.push.service;

import android.content.ComponentName;
import android.content.pm.PackageManager;

/* JADX INFO: loaded from: classes4.dex */
class cc implements Runnable {
    final /* synthetic */ XMPushService a;

    cc(XMPushService r1) {
        this.a = r1;
    }

    @Override // java.lang.Runnable
    public void run() {
        PackageManager r0 = this.a.getApplicationContext().getPackageManager();     // Catch: Throwable -> L6
        ComponentName r1 = new ComponentName(this.a.getApplicationContext(), "com.xiaomi.push.service.receivers.PingReceiver");     // Catch: Throwable -> L6
        if (r0.getComponentEnabledSetting(r1) == 2) goto L11;
        r0.setComponentEnabledSetting(r1, 2, 1);     // Catch: Throwable -> L6
        return;
    L11:
        return;
    L6:
        th = move-exception;
        com.xiaomi.channel.commonutils.logger.b.m189a("[Alarm] disable ping receiver may be failure. " + th);
    }
}
