package com.applovin.impl;

import android.os.Bundle;

/* JADX INFO: loaded from: classes.dex */
public final class mh implements m2 {
    public static final mh d = null;
    public static final m2.a f = null;
    public final float a;
    public final float b;
    private final int c;

    static {
        d = new mh(1.0f);
        f = new zz();
    }

    public mh(float r2) {
        this(r2, 1.0f);
    }

    public mh(float r5, float r6) {
        boolean r0 = true;
        if (r5 <= 0.0f) goto L5;
        boolean r3 = true;
    L6:
        a1.a(r3);
        if (r6 > 0.0f) goto L10;
        r0 = false;
    L10:
        a1.a(r0);
        this.a = r5;
        this.b = r6;
        this.c = Math.round(r5 * 1000.0f);
        return;
    L5:
        r3 = false;
        goto L6
    }

    private static /* synthetic */ mh a(Bundle r3) {
        return new mh(r3.getFloat(a(0), 1.0f), r3.getFloat(a(1), 1.0f));
    }

    private static String a(int r1) {
        return Integer.toString(r1, 36);
    }

    public static /* synthetic */ mh b(Bundle r0) {
        return a(r0);
    }

    public long a(long r3) {
        return r3 * ((long) this.c);
    }

    public mh a(float r3) {
        return new mh(r3, this.b);
    }

    public boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if (r5 != null) goto L8;
    L17:
        return false;
    L8:
        if (mh.class != r5.getClass()) goto L17;
        mh r6 = (mh) r5;
        if (this.a == r6.a) goto L13;
    L15:
        return false;
    L13:
        if (this.b != r6.b) goto L15;
        return true;
    }

    public int hashCode() {
        return ((Float.floatToRawIntBits(this.a) + 527) * 31) + Float.floatToRawIntBits(this.b);
    }

    public String toString() {
        return yp.a("PlaybackParameters(speed=%.2f, pitch=%.2f)", new Object[]{Float.valueOf(this.a), Float.valueOf(this.b)});
    }
}
