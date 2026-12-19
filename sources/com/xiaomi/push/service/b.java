package com.xiaomi.push.service;

import com.xiaomi.push.cz;
import com.xiaomi.push.dt;
import com.xiaomi.push.ee;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes4.dex */
public class b extends com.xiaomi.push.o.a {
    private dt a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private WeakReference<XMPushService> f718a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private boolean f719a;

    public b(dt r1, WeakReference<XMPushService> r2, boolean r3) {
        this.a = r1;
        this.f718a = r2;
        this.f719a = r3;
    }

    @Override // com.xiaomi.push.o.a
    public String a() {
        return "22";
    }

    @Override // java.lang.Runnable
    public void run() {
        WeakReference<XMPushService> r0 = this.f718a;
        if (r0 != null) goto L5;
        return;
    L5:
        if (this.a == null) goto L19;
        XMPushService r1 = r0.get();
        if (r1 != null) goto L10;
        return;
    L10:
        this.a.a(aw.a());
        this.a.a(false);
        com.xiaomi.channel.commonutils.logger.b.c("MoleInfo aw_ping : send aw_Ping msg " + this.a.m510a());
        String r2 = this.a.c();     // Catch: Exception -> L13
        r1.a(r2, ee.a(ad.a(r2, this.a.b(), this.a, cz.i)), this.f719a);     // Catch: Exception -> L13
        return;
    L13:
        e = move-exception;
        com.xiaomi.channel.commonutils.logger.b.d("MoleInfo aw_ping : send help app ping error" + e.toString());
        return;
    }
}
