package com.xiaomi.push.service;

import java.util.Collection;

/* JADX INFO: loaded from: classes4.dex */
public class t extends XMPushService.j {
    private XMPushService a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private String f781a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private byte[] f782a;
    private String b;
    private String c;

    public t(XMPushService r2, String r3, String r4, String r5, byte[] r6) {
        super(9);
        this.a = r2;
        this.f781a = r3;
        this.f782a = r6;
        this.b = r4;
        this.c = r5;
    }

    @Override // com.xiaomi.push.service.XMPushService.j
    public String a() {
        return "register app";
    }

    @Override // com.xiaomi.push.service.XMPushService.j
    /* JADX INFO: renamed from: a */
    public void mo422a() {
        q r0 = r.m695a(this.a);
        if (r0 == null) goto L30;
    L8:
        if (r0 != null) goto L10;
        com.xiaomi.channel.commonutils.logger.b.d("no account for registration.");
        u.a(this.a, 70000002, "no account.");
        return;
    L10:
        com.xiaomi.channel.commonutils.logger.b.m189a("do registration now.");
        Collection<az.b> r1 = az.a().m652a("5");
        if (r1.isEmpty() == false) goto L13;
        az.b r2 = r0.a(this.a);
        ad.a(this.a, r2);
        az.a().a(r2);
    L15:
        if (this.a.m615d() == true) goto L28;
        u.a(this.f781a, this.f782a);
        this.a.a(true);
        return;
    L28:
        az.c r3 = r2.f707a;     // Catch: com.xiaomi.push.cd -> L23
        if (r3 != az.c.c) goto L20;
        ad.a(this.a, this.f781a, this.f782a);     // Catch: com.xiaomi.push.cd -> L23
    L27:
        return;
    L20:
        if (r3 != az.c.a) goto L27;
        u.a(this.f781a, this.f782a);     // Catch: com.xiaomi.push.cd -> L23
        XMPushService r4 = this.a;     // Catch: com.xiaomi.push.cd -> L23
        r4.getClass();     // Catch: com.xiaomi.push.cd -> L23
        r4.a(new XMPushService.b(r4, r2));     // Catch: com.xiaomi.push.cd -> L23
    L23:
        e = move-exception;
        com.xiaomi.channel.commonutils.logger.b.d("meet error, disconnect connection. " + e);
        this.a.a(10, e);
        return;
    L13:
        r2 = r1.iterator().next();
        goto L15
    L30:
        r0 = r.a(this.a, this.f781a, this.b, this.c);     // Catch: Exception -> L6
    L6:
        e = move-exception;
        com.xiaomi.channel.commonutils.logger.b.d("fail to register push account. " + e);
        goto L8
    }
}
