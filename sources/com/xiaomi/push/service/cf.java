package com.xiaomi.push.service;

/* JADX INFO: loaded from: classes4.dex */
class cf implements az.a {
    final /* synthetic */ XMPushService a;

    cf(XMPushService r1) {
        this.a = r1;
    }

    @Override // com.xiaomi.push.service.az.a
    public void a() {
        XMPushService.m597a(this.a);
        if (az.a().m650a() > 0) goto L6;
        XMPushService r0 = this.a;
        r0.a(new XMPushService.g(r0, 12, null));
        return;
    }
}
