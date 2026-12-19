package com.xiaomi.push.service;

import com.xiaomi.push.cz;
import com.xiaomi.push.dt;
import com.xiaomi.push.ee;

/* JADX INFO: loaded from: classes4.dex */
final class bw implements Runnable {
    final /* synthetic */ dt a;

    bw(dt r1) {
        this.a = r1;
    }

    @Override // java.lang.Runnable
    public void run() {
        byte[] r0 = ee.a(ad.a(this.a.c(), this.a.b(), this.a, cz.i));
        if ((bv.a() instanceof XMPushService) == false) goto L5;
        ((XMPushService) bv.a()).a(this.a.c(), r0, true);
        return;
    L5:
        com.xiaomi.channel.commonutils.logger.b.m189a("UNDatas UploadNotificationDatas failed because not xmsf");
    }
}
