package com.xiaomi.push.service;

/* JADX INFO: loaded from: classes4.dex */
final class af implements az.b.a {
    final /* synthetic */ XMPushService a;

    af(XMPushService r1) {
        this.a = r1;
    }

    @Override // com.xiaomi.push.service.az.b.a
    public void a(az.c r1, az.c r2, int r3) {
        if (r2 != az.c.c) goto L6;
        u.a(this.a);
        u.b(this.a);
        return;
    L6:
        if (r2 != az.c.a) goto L10;
        com.xiaomi.channel.commonutils.logger.b.m189a("onChange unbind");
        u.a(this.a, 70000001, " the push is not connected.");
        return;
    }
}
