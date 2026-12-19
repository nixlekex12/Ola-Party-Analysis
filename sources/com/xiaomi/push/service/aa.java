package com.xiaomi.push.service;

import com.xiaomi.push.dq;

/* JADX INFO: loaded from: classes4.dex */
final class aa extends XMPushService.j {
    final /* synthetic */ dq a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    final /* synthetic */ XMPushService f665a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    final /* synthetic */ String f666a;
    final /* synthetic */ String b;

    aa(int r1, XMPushService r2, dq r3, String r4, String r5) {
        this.f665a = r2;
        this.a = r3;
        this.f666a = r4;
        this.b = r5;
        super(r1);
    }

    @Override // com.xiaomi.push.service.XMPushService.j
    public String a() {
        return "send wrong message ack for message.";
    }

    @Override // com.xiaomi.push.service.XMPushService.j
    /* JADX INFO: renamed from: a */
    public void mo422a() {
        dq r0 = v.a(this.f665a, this.a);     // Catch: com.xiaomi.push.cd -> L4
        r0.f417a.a("error", this.f666a);     // Catch: com.xiaomi.push.cd -> L4
        r0.f417a.a("reason", this.b);     // Catch: com.xiaomi.push.cd -> L4
        ad.a(this.f665a, r0);     // Catch: com.xiaomi.push.cd -> L4
        return;
    L4:
        e = move-exception;
        com.xiaomi.channel.commonutils.logger.b.a(e);
        this.f665a.a(10, e);
    }
}
