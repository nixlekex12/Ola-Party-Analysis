package com.xiaomi.push.service;

/* JADX INFO: loaded from: classes4.dex */
class by extends XMPushService.j {
    final /* synthetic */ XMPushService a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    final /* synthetic */ String f744a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    final /* synthetic */ byte[] f745a;

    by(XMPushService r1, int r2, String r3, byte[] r4) {
        this.a = r1;
        this.f744a = r3;
        this.f745a = r4;
        super(r2);
    }

    @Override // com.xiaomi.push.service.XMPushService.j
    public String a() {
        return "send mi push message";
    }

    @Override // com.xiaomi.push.service.XMPushService.j
    /* JADX INFO: renamed from: a */
    public void mo422a() {
        ad.a(this.a, this.f744a, this.f745a);     // Catch: com.xiaomi.push.cd -> L4
        return;
    L4:
        e = move-exception;
        com.xiaomi.channel.commonutils.logger.b.a(e);
        this.a.a(10, e);
    }
}
