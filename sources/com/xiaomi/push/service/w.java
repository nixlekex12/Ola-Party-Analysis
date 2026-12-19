package com.xiaomi.push.service;

import com.xiaomi.push.dq;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
final class w extends XMPushService.j {
    final /* synthetic */ dq a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    final /* synthetic */ XMPushService f784a;

    w(int r1, XMPushService r2, dq r3) {
        this.f784a = r2;
        this.a = r3;
        super(r1);
    }

    @Override // com.xiaomi.push.service.XMPushService.j
    public String a() {
        return "send ack message for message.";
    }

    @Override // com.xiaomi.push.service.XMPushService.j
    /* JADX INFO: renamed from: a */
    public void mo422a() {
        Map<String, String> r0 = null;
    L8:
        e = move-exception;
        com.xiaomi.channel.commonutils.logger.b.a(e);
        this.f784a.a(10, e);
        return;
    L4:
        if (com.xiaomi.channel.commonutils.android.f.m180a(this.f784a) == true) goto L12;
    L6:
        dq r1 = v.a(this.f784a, this.a, r0);     // Catch: com.xiaomi.push.cd -> L8
        ad.a(this.f784a, r1);     // Catch: com.xiaomi.push.cd -> L8
        return;
    L12:
        r0 = ac.a(this.f784a, this.a);     // Catch: Throwable -> L11
        goto L6
    }
}
