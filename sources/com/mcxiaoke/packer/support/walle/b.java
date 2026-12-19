package com.mcxiaoke.packer.support.walle;

/* JADX INFO: loaded from: classes4.dex */
final class b<A, B> {
    private final A a;
    private final B b;

    private b(A r1, B r2) {
        this.a = r1;
        this.b = r2;
    }

    public static <A, B> b<A, B> b(A r1, B r2) {
        return new b(r1, r2);
    }

    public A a() {
        return this.a;
    }

    public boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if (r5 != null) goto L8;
    L25:
        return false;
    L8:
        if (b.class != r5.getClass()) goto L25;
        b r6 = (b) r5;
        A r2 = this.a;
        if (r2 == null) goto L16;
        if (r2.equals(r6.a) == false) goto L17;
    L18:
        B r3 = this.b;
        B r7 = r6.b;
        if (r3 != null) goto L26;
        if (r7 == null) goto L27;
        return false;
    L27:
        return true;
    L26:
        return r3.equals(r7);
    L17:
        return false;
    L16:
        if (r6.a == null) goto L18;
        goto L17
    }

    public int hashCode() {
        A r0 = this.a;
        int r1 = 0;
        if (r0 == null) goto L5;
        int r2 = r0.hashCode();
    L6:
        int r3 = r2 * 31;
        B r4 = this.b;
        if (r4 == null) goto L10;
        r1 = r4.hashCode();
    L10:
        return r3 + r1;
    L5:
        r2 = 0;
        goto L6
    }
}
