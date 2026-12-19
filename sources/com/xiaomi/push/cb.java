package com.xiaomi.push;

import com.xiaomi.push.service.XMPushService;

/* JADX INFO: loaded from: classes4.dex */
class cb extends XMPushService.j {
    final /* synthetic */ bz a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    final /* synthetic */ Exception f248a;
    final /* synthetic */ int b;

    cb(bz r1, int r2, int r3, Exception r4) {
        this.a = r1;
        this.b = r3;
        this.f248a = r4;
        super(r2);
    }

    @Override // com.xiaomi.push.service.XMPushService.j
    public String a() {
        return "shutdown the connection. " + this.b + ", " + this.f248a;
    }

    @Override // com.xiaomi.push.service.XMPushService.j
    /* JADX INFO: renamed from: a */
    public void mo422a() {
        this.a.b.a(this.b, this.f248a);
    }
}
