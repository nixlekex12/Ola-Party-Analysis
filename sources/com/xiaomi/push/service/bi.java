package com.xiaomi.push.service;

/* JADX INFO: loaded from: classes4.dex */
class bi {
    private static int d = 300000;
    private int a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private long f724a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private XMPushService f725a;
    private int b;
    private int c;

    static {
    }

    public bi(XMPushService r1) {
        this.f725a = r1;
        this.a = 500;
    }

    private int a() {
        if (this.b <= 8) goto L6;
        return 300000;
    L6:
        double r2 = (Math.random() * 2.0d) + 1.0d;
        int r0 = this.b;
        if (r0 <= 4) goto L11;
        return (int) (r2 * 60000.0d);
    L11:
        if (r0 <= 1) goto L15;
        return (int) (r2 * 10000.0d);
    L15:
        if (this.f724a != 0) goto L18;
        return 0;
    L18:
        if ((System.currentTimeMillis() - this.f724a) >= 310000) goto L27;
        int r1 = this.a;
        int r3 = d;
        if (r1 < r3) goto L22;
        return r1;
    L22:
        int r4 = this.c + 1;
        this.c = r4;
        if (r4 >= 4) goto L29;
        this.a = (int) (((double) r1) * 1.5d);
        return r1;
    L29:
        return r3;
    L27:
        this.a = 1000;
        this.c = 0;
        return 0;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void m662a() {
        this.f724a = System.currentTimeMillis();
        this.f725a.a(1);
        this.b = 0;
    }

    public void a(boolean r5) {
        if (this.f725a.m613b() == true) goto L5;
        com.xiaomi.channel.commonutils.logger.b.c("should not reconnect as no client or network.");
        return;
    L5:
        if (r5 == false) goto L11;
        if (this.f725a.m610a(1) == true) goto L9;
        this.b++;
    L9:
        this.f725a.a(1);
        XMPushService r6 = this.f725a;
        r6.getClass();
        r6.a(new XMPushService.e(r6));
        return;
    L11:
        if (this.f725a.m610a(1) == false) goto L13;
        return;
    L13:
        int r7 = a();
        this.b++;
        com.xiaomi.channel.commonutils.logger.b.m189a("schedule reconnect in " + r7 + "ms");
        XMPushService r0 = this.f725a;
        r0.getClass();
        r0.a(new XMPushService.e(r0), (long) r7);
        if (this.b != 2) goto L17;
        aj.b();
    L17:
        if (this.b != 3) goto L22;
        aj.a();
        return;
    }
}
