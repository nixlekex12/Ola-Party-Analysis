package com.xiaomi.push.service;

import android.database.ContentObserver;
import android.os.Handler;

/* JADX INFO: loaded from: classes4.dex */
class cg extends ContentObserver {
    final /* synthetic */ XMPushService a;

    cg(XMPushService r1, Handler r2) {
        this.a = r1;
        super(r2);
    }

    @Override // android.database.ContentObserver
    public void onChange(boolean r4) {
        super.onChange(r4);
        boolean r5 = XMPushService.m598a(this.a);
        com.xiaomi.channel.commonutils.logger.b.m189a("SuperPowerMode:" + r5);
        XMPushService.m597a(this.a);
        if (r5 == false) goto L5;
        XMPushService r6 = this.a;
        r6.a(new XMPushService.g(r6, 24, null));
        return;
    L5:
        this.a.a(true);
    }
}
