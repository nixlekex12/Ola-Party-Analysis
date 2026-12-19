package com.xiaomi.push.service;

import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
class bq implements Runnable {
    final /* synthetic */ bp a;

    bq(bp r1) {
        this.a = r1;
    }

    @Override // java.lang.Runnable
    public void run() {
        Iterator r0 = bp.m668a(this.a).values().iterator();     // Catch: Exception -> L7
    L4:
        if (r0.hasNext() == false) goto L9;
        ((bp.a) r0.next()).run();     // Catch: Exception -> L7
    L9:
        bp.a(this.a, false);
        return;
    L7:
        e = move-exception;
        com.xiaomi.channel.commonutils.logger.b.m189a("Sync job exception :" + e.getMessage());
        goto L9
    }
}
