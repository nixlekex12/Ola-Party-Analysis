package com.xiaomi.push.service;

import android.util.Base64;

/* JADX INFO: loaded from: classes4.dex */
class bo extends com.xiaomi.push.r.b {
    final /* synthetic */ bn a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    boolean f732a;

    bo(bn r1) {
        this.a = r1;
    }

    @Override // com.xiaomi.push.r.b
    public void b() {
        a.a(com.xiaomi.channel.commonutils.android.j.m184a()).a();     // Catch: Exception -> L6
        com.xiaomi.push.at.a r0 = com.xiaomi.push.at.a.a(Base64.decode(com.xiaomi.push.ao.a(com.xiaomi.channel.commonutils.android.j.m184a(), "https://resolver.msg.global.xiaomi.net/psc/?t=a", null), 10));     // Catch: Exception -> L6
        if (r0 == null) goto L11;
        bn.a(this.a, r0);     // Catch: Exception -> L6
        this.f732a = true;     // Catch: Exception -> L6
        bn.m665a(this.a);     // Catch: Exception -> L6
        return;
    L11:
        return;
    L6:
        e = move-exception;
        com.xiaomi.channel.commonutils.logger.b.m189a("fetch config failure: " + e.getMessage());
    }

    @Override // com.xiaomi.push.r.b
    public void c() {
        bn.a(this.a, null);
        if (this.f732a == false) goto L14;
        bn r0 = this.a;
        monitor-enter(r0);
        bn.a[] r1 = (bn.a[]) bn.m664a(this.a).toArray(new bn.a[bn.m664a(this.a).size()]);     // Catch: Throwable -> L11
        monitor-exit(r0);     // Catch: Throwable -> L11
        int r2 = r1.length;
        int r3 = 0;
    L9:
        if (r3 >= r2) goto L18;
        r1[r3].a(bn.a(this.a));
        r3 = r3 + 1;
        goto L9
    L18:
        return;
    L11:
        th = move-exception;
        throw th;
    }
}
