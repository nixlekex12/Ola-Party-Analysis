package com.applovin.impl;

import android.os.Bundle;

/* JADX INFO: loaded from: classes.dex */
public final class yq implements m2 {
    public static final yq f = null;
    public static final m2.a g = null;
    public final int a;
    public final int b;
    public final int c;
    public final float d;

    static {
        f = new yq(0, 0);
        g = new fb0();
    }

    public yq(int r3, int r4) {
        this(r3, r4, 0, 1.0f);
    }

    public yq(int r1, int r2, int r3, float r4) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
    }

    private static /* synthetic */ yq a(Bundle r5) {
        return new yq(r5.getInt(a(0), 0), r5.getInt(a(1), 0), r5.getInt(a(2), 0), r5.getFloat(a(3), 1.0f));
    }

    private static String a(int r1) {
        return Integer.toString(r1, 36);
    }

    public static /* synthetic */ yq b(Bundle r0) {
        return a(r0);
    }

    public boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof yq) == false) goto L18;
        yq r6 = (yq) r5;
        if (this.a == r6.a) goto L10;
    L16:
        return false;
    L10:
        if (this.b != r6.b) goto L16;
        if (this.c != r6.c) goto L16;
        if (this.d != r6.d) goto L16;
        return true;
    L18:
        return false;
    }

    public int hashCode() {
        return ((((((this.a + 217) * 31) + this.b) * 31) + this.c) * 31) + Float.floatToRawIntBits(this.d);
    }
}
