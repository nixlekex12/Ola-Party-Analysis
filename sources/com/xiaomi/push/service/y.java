package com.xiaomi.push.service;

import com.xiaomi.push.dq;

/* JADX INFO: loaded from: classes4.dex */
final class y extends XMPushService.j {
    final /* synthetic */ dq a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    final /* synthetic */ XMPushService f786a;

    y(int r1, XMPushService r2, dq r3) {
        this.f786a = r2;
        this.a = r3;
        super(r1);
    }

    @Override // com.xiaomi.push.service.XMPushService.j
    public String a() {
        return "send ack message for unrecognized new miui message.";
    }

    @Override // com.xiaomi.push.service.XMPushService.j
    /* JADX INFO: renamed from: a */
    public void mo422a() {
        dq r0 = v.a(this.f786a, this.a);     // Catch: com.xiaomi.push.cd -> L4
        r0.m495a().a("miui_message_unrecognized", "1");     // Catch: com.xiaomi.push.cd -> L4
        ad.a(this.f786a, r0);     // Catch: com.xiaomi.push.cd -> L4
        return;
    L4:
        e = move-exception;
        com.xiaomi.channel.commonutils.logger.b.a(e);
        this.f786a.a(10, e);
    }
}
