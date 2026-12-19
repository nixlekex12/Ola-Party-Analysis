package com.xiaomi.push.service;

import com.xiaomi.push.cz;
import com.xiaomi.push.df;
import com.xiaomi.push.dm;
import com.xiaomi.push.dq;
import com.xiaomi.push.dt;

/* JADX INFO: loaded from: classes4.dex */
final class ab extends XMPushService.j {
    final /* synthetic */ dq a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    final /* synthetic */ dt f667a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    final /* synthetic */ XMPushService f668a;

    ab(int r1, dt r2, dq r3, XMPushService r4) {
        this.f667a = r2;
        this.a = r3;
        this.f668a = r4;
        super(r1);
    }

    @Override // com.xiaomi.push.service.XMPushService.j
    public String a() {
        return "send ack message for clear push message.";
    }

    @Override // com.xiaomi.push.service.XMPushService.j
    /* JADX INFO: renamed from: a */
    public void mo422a() {
        dm r0 = new dm();     // Catch: com.xiaomi.push.cd -> L4
        r0.c(df.D.f298a);     // Catch: com.xiaomi.push.cd -> L4
        r0.a(this.f667a.m510a());     // Catch: com.xiaomi.push.cd -> L4
        r0.a(this.f667a.a());     // Catch: com.xiaomi.push.cd -> L4
        r0.b(this.f667a.b());     // Catch: com.xiaomi.push.cd -> L4
        r0.e(this.f667a.c());     // Catch: com.xiaomi.push.cd -> L4
        r0.a(0);     // Catch: com.xiaomi.push.cd -> L4
        r0.d("success clear push message.");     // Catch: com.xiaomi.push.cd -> L4
        ad.a(this.f668a, ad.b(this.a.b(), this.a.m496a(), r0, cz.i));     // Catch: com.xiaomi.push.cd -> L4
        return;
    L4:
        e = move-exception;
        com.xiaomi.channel.commonutils.logger.b.d("clear push message. " + e);
        this.f668a.a(10, e);
    }
}
