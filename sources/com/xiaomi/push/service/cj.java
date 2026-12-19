package com.xiaomi.push.service;

/* JADX INFO: loaded from: classes4.dex */
class cj extends XMPushService.j {
    final /* synthetic */ XMPushService a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    final /* synthetic */ String f748a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    final /* synthetic */ boolean f749a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    final /* synthetic */ byte[] f750a;
    final /* synthetic */ int b;

    cj(XMPushService r1, int r2, int r3, boolean r4, String r5, byte[] r6) {
        this.a = r1;
        this.b = r3;
        this.f749a = r4;
        this.f748a = r5;
        this.f750a = r6;
        super(r2);
    }

    @Override // com.xiaomi.push.service.XMPushService.j
    public String a() {
        return "clear account cache.";
    }

    @Override // com.xiaomi.push.service.XMPushService.j
    /* JADX INFO: renamed from: a */
    public void mo422a() {
        r.m696a(this.a);
        az.a().m655a("5");
        com.xiaomi.push.j.a(this.b);
        if (this.f749a == false) goto L5;
        this.a.m609a();
    L5:
        XMPushService.m594a(this.a).c(com.xiaomi.push.bu.a());
        com.xiaomi.channel.commonutils.logger.b.m189a("clear account and start registration. " + this.f748a);
        this.a.a(this.f750a, this.f748a);
    }
}
