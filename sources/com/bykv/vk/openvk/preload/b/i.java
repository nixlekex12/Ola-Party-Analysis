package com.bykv.vk.openvk.preload.b;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
final class i implements b {
    protected e a;
    private int b;
    private List<h> c;
    private d d;

    static final class a extends Exception {
        a(Throwable r1) {
            super(r1);
        }
    }

    i(List<h> r1, int r2, e r3, d r4) {
        this.c = r1;
        this.b = r2;
        this.a = r3;
        this.d = r4;
    }

    private d c(Class r3) {
        d r0 = this.d;
    L3:
        if (r0 == null) goto L7;
        if (r0.getClass() == r3) goto L7;
        r0 = r0.a;
    L7:
        return r0;
    }

    @Override // com.bykv.vk.openvk.preload.b.b
    public final Object a(Class r3) {
        d r0 = c(r3);
        if (r0 == null) goto L7;
        return r0.b;
    L7:
        throw new IllegalArgumentException("can not find pre Interceptor , class:".concat(String.valueOf(r3)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bykv.vk.openvk.preload.b.b
    public final Object a(Object r10) throws Exception {
        d r0 = this.d;
        if (r0 == null) goto L8;
        r0.c = r10;
        com.bykv.vk.openvk.preload.b.b.a r1 = r0.d;
        if (r1 == null) goto L8;
        r1.b(r0.e, r0);
    L8:
        if (this.b < this.c.size()) goto L10;
        return r10;
    L10:
        h r2 = this.c.get(this.b);
        Class<? extends d> r3 = r2.a;
        d r4 = (d) this.a.a(r3);
        if (r4 == null) goto L32;
        com.bykv.vk.openvk.preload.b.b.a r7 = r2.b;
        i r5 = new i(this.c, this.b + 1, this.a, r4);
        r4.a(r5, this.d, r10, r7, r2.c);
        com.bykv.vk.openvk.preload.b.b.a r6 = r4.d;
        if (r6 == null) goto L33;
        r6.a(r4.e, r4);
    L33:
        Object r11 = r4.a(r5, r10);     // Catch: Throwable -> L20 a -> L26
        com.bykv.vk.openvk.preload.b.b.a r8 = r4.d;
        if (r8 == null) goto L19;
        r8.c(r4.e, r4);
    L19:
        return r11;
    L26:
        e = move-exception;
        Throwable r9 = e.getCause();
        if (r4.d == null) goto L30;
        r4.d.b(r4.e, r4, r9);
    L30:
        throw e;
    L20:
        th = move-exception;
        if (r4.d == null) goto L25;
        r4.d.a(r4.e, r4, th);
    L25:
        throw new a(th);
    L32:
        throw new IllegalArgumentException("interceptor == null , index = " + r10 + " , class: " + r3);
    }

    @Override // com.bykv.vk.openvk.preload.b.b
    public final Object b(Class r3) {
        d r0 = c(r3);
        if (r0 == null) goto L7;
        return r0.c;
    L7:
        throw new IllegalArgumentException("can not find pre Interceptor , class:".concat(String.valueOf(r3)));
    }
}
