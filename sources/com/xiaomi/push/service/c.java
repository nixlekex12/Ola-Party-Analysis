package com.xiaomi.push.service;

/* JADX INFO: loaded from: classes4.dex */
class c extends XMPushService.j {
    private XMPushService a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private com.xiaomi.push.bi[] f746a;

    public c(XMPushService r2, com.xiaomi.push.bi[] r3) {
        super(4);
        this.a = r2;
        this.f746a = r3;
    }

    @Override // com.xiaomi.push.service.XMPushService.j
    public String a() {
        return "batch send message.";
    }

    @Override // com.xiaomi.push.service.XMPushService.j
    /* JADX INFO: renamed from: a */
    public void mo422a() {
        com.xiaomi.push.bi[] r0 = this.f746a;     // Catch: com.xiaomi.push.cd -> L6
        if (r0 == null) goto L11;
        this.a.a(r0);     // Catch: com.xiaomi.push.cd -> L6
        return;
    L11:
        return;
    L6:
        e = move-exception;
        com.xiaomi.channel.commonutils.logger.b.a(e);
        this.a.a(10, e);
    }
}
