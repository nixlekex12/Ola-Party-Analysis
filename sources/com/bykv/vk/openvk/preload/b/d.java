package com.bykv.vk.openvk.preload.b;

import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes.dex */
public abstract class d<IN, OUT> {
    private static AtomicLong g;
    d a;
    IN b;
    public OUT c;
    com.bykv.vk.openvk.preload.b.b.a d;
    b e;
    public long f;

    static {
        g = new AtomicLong();
    }

    public d() {
    }

    public abstract Object a(b<OUT> r1, IN r2) throws Throwable;

    final void a(b r2, d r3, IN r4, com.bykv.vk.openvk.preload.b.b.a r5, Object[] r6) {
        this.e = new m(r2);
        this.a = r3;
        this.b = r4;
        this.d = r5;
        if (r3 == null) goto L5;
        this.f = r3.f;
    L7:
        a(r6);
        return;
    L5:
        long r7 = g.getAndIncrement();
        this.f = r7;
        if (r7 >= 0) goto L7;
        throw new RuntimeException("Pipeline ID use up!");
    }

    protected void a(Object... r1) {
    }

    protected final void b(Throwable r3) {
        com.bykv.vk.openvk.preload.b.b.a r0 = this.d;
        if (r0 != null) goto L5;
        return;
    L5:
        r0.c(this.e, this, r3);
    }
}
