package com.xiaomi.push.service;

import com.xiaomi.push.dq;

/* JADX INFO: loaded from: classes4.dex */
final class z extends XMPushService.j {
    final /* synthetic */ dq a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    final /* synthetic */ XMPushService f787a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    final /* synthetic */ String f788a;

    z(int r1, XMPushService r2, dq r3, String r4) {
        this.f787a = r2;
        this.a = r3;
        this.f788a = r4;
        super(r1);
    }

    @Override // com.xiaomi.push.service.XMPushService.j
    public String a() {
        return "send app absent ack message for message.";
    }

    @Override // com.xiaomi.push.service.XMPushService.j
    /* JADX INFO: renamed from: a */
    public void mo422a() {
        dq r0 = v.a(this.f787a, this.a);     // Catch: com.xiaomi.push.cd -> L4
        r0.m495a().a("absent_target_package", this.f788a);     // Catch: com.xiaomi.push.cd -> L4
        ad.a(this.f787a, r0);     // Catch: com.xiaomi.push.cd -> L4
        return;
    L4:
        e = move-exception;
        com.xiaomi.channel.commonutils.logger.b.a(e);
        this.f787a.a(10, e);
    }
}
