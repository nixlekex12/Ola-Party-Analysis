package com.pgl.ssdk;

/* JADX INFO: renamed from: com.pgl.ssdk.k, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C3982k<A, B> {
    private final A a;
    private final B b;

    public C3982k(A r1, B r2) {
        this.a = r1;
        this.b = r2;
    }

    public A a() {
        return this.a;
    }

    public B b() {
        return this.b;
    }

    public boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if (r5 != null) goto L9;
        return false;
    L9:
        if (C3982k.class == r5.getClass()) goto L11;
        return false;
    L11:
        C3982k r6 = (C3982k) r5;
        A r2 = this.a;
        if (r2 != null) goto L17;
        if (r6.a == null) goto L19;
        return false;
    L19:
        B r3 = this.b;
        B r7 = r6.b;
        if (r3 != null) goto L24;
        if (r7 == null) goto L26;
        return false;
    L26:
        return true;
    L24:
        if (r3.equals(r7) == true) goto L26;
        return false;
    L17:
        if (r2.equals(r6.a) == true) goto L19;
        return false;
    }

    public int hashCode() {
        A r0 = this.a;
        int r1 = 0;
        if (r0 != null) goto L5;
        int r2 = 0;
    L6:
        int r3 = (r2 + 31) * 31;
        B r4 = this.b;
        if (r4 == null) goto L11;
        r1 = r4.hashCode();
    L11:
        return r3 + r1;
    L5:
        r2 = r0.hashCode();
        goto L6
    }
}
