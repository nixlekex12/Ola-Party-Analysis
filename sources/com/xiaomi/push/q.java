package com.xiaomi.push;

/* JADX INFO: loaded from: classes4.dex */
class q extends o.b {
    final /* synthetic */ o a;

    q(o r1, o.a r2) {
        this.a = r1;
        super(r2);
    }

    @Override // com.xiaomi.push.o.b
    void b() {
        Object r0 = o.m583a(this.a);
        monitor-enter(r0);
        o.m584a(this.a).remove(this.a.a());     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }
}
