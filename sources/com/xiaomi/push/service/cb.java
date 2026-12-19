package com.xiaomi.push.service;

/* JADX INFO: loaded from: classes4.dex */
class cb implements Runnable {
    final /* synthetic */ XMPushService a;

    cb(XMPushService r1) {
        this.a = r1;
    }

    @Override // java.lang.Runnable
    public void run() {
        XMPushService.a(this.a, true);
        com.xiaomi.channel.commonutils.logger.b.m189a("try to trigger the wifi digest broadcast.");     // Catch: Throwable -> L7
        Object r0 = this.a.getApplicationContext().getSystemService("MiuiWifiService");     // Catch: Throwable -> L7
        if (r0 == null) goto L10;
        com.xiaomi.push.z.b(r0, "sendCurrentWifiDigestInfo", new Object[0]);     // Catch: Throwable -> L7
        return;
    L10:
        return;
    }
}
