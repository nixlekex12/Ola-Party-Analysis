package com.xiaomi.push.service;

/* JADX INFO: loaded from: classes4.dex */
class bl extends XMPushService.j {
    private com.xiaomi.push.bi a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private XMPushService f727a;

    public bl(XMPushService r2, com.xiaomi.push.bi r3) {
        super(4);
        this.f727a = r2;
        this.a = r3;
    }

    @Override // com.xiaomi.push.service.XMPushService.j
    public String a() {
        return "send a message.";
    }

    @Override // com.xiaomi.push.service.XMPushService.j
    /* JADX INFO: renamed from: a */
    public void mo422a() {
        com.xiaomi.push.bi r0 = this.a;     // Catch: com.xiaomi.push.cd -> L6
        if (r0 == null) goto L11;
        this.f727a.a(r0);     // Catch: com.xiaomi.push.cd -> L6
        return;
    L11:
        return;
    L6:
        e = move-exception;
        com.xiaomi.channel.commonutils.logger.b.a(e);
        this.f727a.a(10, e);
    }
}
