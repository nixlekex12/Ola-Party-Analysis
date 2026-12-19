package com.xiaomi.push;

import com.xiaomi.push.service.XMPushService;

/* JADX INFO: loaded from: classes4.dex */
class ca extends XMPushService.j {
    final /* synthetic */ long a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    final /* synthetic */ bz f247a;
    final /* synthetic */ long b;

    ca(bz r1, int r2, long r3, long r5) {
        this.f247a = r1;
        this.a = r3;
        this.b = r5;
        super(r2);
    }

    @Override // com.xiaomi.push.service.XMPushService.j
    public String a() {
        return "check the ping-pong." + this.b;
    }

    @Override // com.xiaomi.push.service.XMPushService.j
    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void mo422a() {
        Thread.yield();
        if (this.f247a.m396c() == true) goto L5;
        return;
    L5:
        if (this.f247a.a(this.a) == true) goto L9;
        com.xiaomi.push.service.n.a(this.f247a.b).m681b();
        this.f247a.b.a(22, null);
        return;
    }
}
