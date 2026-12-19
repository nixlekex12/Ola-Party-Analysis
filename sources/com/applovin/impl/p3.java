package com.applovin.impl;

import android.os.Bundle;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class p3 implements m2 {
    public static final m2.a g = null;
    public final int a;
    public final int b;
    public final int c;
    public final byte[] d;
    private int f;

    static {
        g = new m20();
    }

    public p3(int r1, int r2, int r3, byte[] r4) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
    }

    public static int a(int r2) {
        if (r2 != 1) goto L5;
        return 1;
    L5:
        if (r2 != 9) goto L7;
        return 6;
    L7:
        if (r2 != 4) goto L9;
        return 2;
    L9:
        if (r2 == 5) goto L19;
        if (r2 != 6) goto L12;
        return 2;
    L12:
        if (r2 == 7) goto L21;
        return -1;
    L21:
        return 2;
    L19:
        return 2;
    }

    private static /* synthetic */ p3 a(Bundle r5) {
        return new p3(r5.getInt(c(0), -1), r5.getInt(c(1), -1), r5.getInt(c(2), -1), r5.getByteArray(c(3)));
    }

    public static int b(int r3) {
        if (r3 != 1) goto L5;
        return 3;
    L5:
        if (r3 != 16) goto L7;
        return 6;
    L7:
        if (r3 == 18) goto L12;
        if (r3 == 6) goto L16;
        if (r3 == 7) goto L17;
        return -1;
    L17:
        return 3;
    L16:
        return 3;
    L12:
        return 7;
    }

    public static /* synthetic */ p3 b(Bundle r0) {
        return a(r0);
    }

    private static String c(int r1) {
        return Integer.toString(r1, 36);
    }

    public boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if (r5 != null) goto L8;
    L21:
        return false;
    L8:
        if (p3.class != r5.getClass()) goto L21;
        p3 r6 = (p3) r5;
        if (this.a == r6.a) goto L13;
    L19:
        return false;
    L13:
        if (this.b != r6.b) goto L19;
        if (this.c != r6.c) goto L19;
        if (Arrays.equals(this.d, r6.d) == false) goto L19;
        return true;
    }

    public int hashCode() {
        if (this.f != 0) goto L6;
        this.f = ((((((this.a + 527) * 31) + this.b) * 31) + this.c) * 31) + Arrays.hashCode(this.d);
    L6:
        return this.f;
    }

    public String toString() {
        StringBuilder r0 = new StringBuilder();
        r0.append("ColorInfo(");
        r0.append(this.a);
        r0.append(", ");
        r0.append(this.b);
        r0.append(", ");
        r0.append(this.c);
        r0.append(", ");
        if (this.d == null) goto L5;
        boolean r1 = true;
    L6:
        r0.append(r1);
        r0.append(")");
        return r0.toString();
    L5:
        r1 = false;
        goto L6
    }
}
