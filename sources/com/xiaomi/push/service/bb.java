package com.xiaomi.push.service;

/* JADX INFO: loaded from: classes4.dex */
class bb extends XMPushService.j {
    final /* synthetic */ az.b.c a;

    bb(az.b.c r1, int r2) {
        this.a = r1;
        super(r2);
    }

    @Override // com.xiaomi.push.service.XMPushService.j
    public String a() {
        return "clear peer job";
    }

    @Override // com.xiaomi.push.service.XMPushService.j
    /* JADX INFO: renamed from: a */
    public void mo422a() {
        az.b.c r0 = this.a;
        if (r0.a != r0.f716a.f703a) goto L6;
        com.xiaomi.channel.commonutils.logger.b.b("clean peer, chid = " + this.a.f716a.g);
        this.a.f716a.f703a = null;
        return;
    }
}
