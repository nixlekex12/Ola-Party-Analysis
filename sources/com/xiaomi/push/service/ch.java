package com.xiaomi.push.service;

/* JADX INFO: loaded from: classes4.dex */
class ch extends XMPushService.j {
    final /* synthetic */ XMPushService a;

    ch(XMPushService r1, int r2) {
        this.a = r1;
        super(r2);
    }

    @Override // com.xiaomi.push.service.XMPushService.j
    public String a() {
        return "prepare the mi push account.";
    }

    @Override // com.xiaomi.push.service.XMPushService.j
    /* JADX INFO: renamed from: a */
    public void mo422a() {
        ad.a(this.a);
        if (com.xiaomi.push.y.m704a(this.a) == false) goto L6;
        this.a.a(true);
        return;
    }
}
