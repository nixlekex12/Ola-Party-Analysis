package com.xiaomi.push.service;

/* JADX INFO: loaded from: classes4.dex */
class bx implements com.xiaomi.push.bx {
    final /* synthetic */ XMPushService a;

    bx(XMPushService r1) {
        this.a = r1;
    }

    @Override // com.xiaomi.push.bx
    public void a(com.xiaomi.push.bi r3) {
        XMPushService r0 = this.a;
        r0.a(new XMPushService.d(r0, r3));
    }

    @Override // com.xiaomi.push.bx
    public void a(com.xiaomi.push.cj r3) {
        XMPushService r0 = this.a;
        r0.a(new XMPushService.m(r0, r3));
    }
}
