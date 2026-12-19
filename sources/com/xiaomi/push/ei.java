package com.xiaomi.push;

/* JADX INFO: loaded from: classes4.dex */
public class ei {
    private final ep a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private final ex f585a;

    public ei() {
        this(new el.a());
    }

    public ei(er r2) {
        ex r0 = new ex();
        this.f585a = r0;
        this.a = r2.a(r0);
    }

    public void a(ef r2, byte[] r3) {
        this.f585a.a(r3);     // Catch: Throwable -> L5
        r2.a(this.a);     // Catch: Throwable -> L5
        this.a.k();
        return;
    L5:
        th = move-exception;
        this.a.k();
        throw th;
    }
}
