package com.applovin.impl;

import android.os.Bundle;

/* JADX INFO: loaded from: classes.dex */
public final class p6 implements m2 {
    public static final p6 d = null;
    public static final m2.a f = null;
    public final int a;
    public final int b;
    public final int c;

    static {
        d = new p6(0, 0, 0);
        f = new n20();
    }

    public p6(int r1, int r2, int r3) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
    }

    private static /* synthetic */ p6 a(Bundle r4) {
        return new p6(r4.getInt(a(0), 0), r4.getInt(a(1), 0), r4.getInt(a(2), 0));
    }

    private static String a(int r1) {
        return Integer.toString(r1, 36);
    }

    public static /* synthetic */ p6 b(Bundle r0) {
        return a(r0);
    }

    public boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof p6) == true) goto L8;
        return false;
    L8:
        p6 r6 = (p6) r5;
        if (this.a == r6.a) goto L11;
    L15:
        return false;
    L11:
        if (this.b != r6.b) goto L15;
        if (this.c != r6.c) goto L15;
        return true;
    }

    public int hashCode() {
        return ((((this.a + 527) * 31) + this.b) * 31) + this.c;
    }
}
