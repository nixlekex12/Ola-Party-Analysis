package com.xiaomi.push.service;

/* JADX INFO: loaded from: classes4.dex */
class bz extends XMPushService.j {
    final /* synthetic */ XMPushService a;

    bz(XMPushService r1, int r2) {
        this.a = r1;
        super(r2);
    }

    @Override // com.xiaomi.push.service.XMPushService.j
    public String a() {
        return "disconnect for service destroy.";
    }

    @Override // com.xiaomi.push.service.XMPushService.j
    /* JADX INFO: renamed from: a */
    public void mo422a() {
        if (XMPushService.a(this.a) == null) goto L6;
        XMPushService.a(this.a).b(15, null);
        XMPushService.a(this.a, null);
        return;
    }
}
