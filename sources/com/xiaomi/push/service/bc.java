package com.xiaomi.push.service;

/* JADX INFO: loaded from: classes4.dex */
class bc extends XMPushService.j {
    final /* synthetic */ az.b.c a;

    bc(az.b.c r1, int r2) {
        this.a = r1;
        super(r2);
    }

    @Override // com.xiaomi.push.service.XMPushService.j
    public String a() {
        return "check peer job";
    }

    @Override // com.xiaomi.push.service.XMPushService.j
    /* JADX INFO: renamed from: a */
    public void mo422a() {
        az r0 = az.a();
        az.b r1 = this.a.f716a;
        if (r0.a(r1.g, r1.f712b).f703a != null) goto L6;
        XMPushService r2 = az.b.m657a(this.a.b);
        az.b r3 = this.a.f716a;
        r2.a(r3.g, r3.f712b, 2, null, null);
        return;
    }
}
