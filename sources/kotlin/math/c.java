package kotlin.math;

import kotlin.SinceKotlin;

/* JADX INFO: loaded from: classes10.dex */
class c extends b {
    public c() {
    }

    @SinceKotlin
    public static int a(double r3) {
        if (Double.isNaN(r3) == true) goto L13;
        if (r3 <= 2.147483647E9d) goto L8;
        return Integer.MAX_VALUE;
    L8:
        if (r3 >= (-2.147483648E9d)) goto L11;
        return Integer.MIN_VALUE;
    L11:
        return (int) Math.round(r3);
    L13:
        throw new IllegalArgumentException("Cannot round NaN value.");
    }

    @SinceKotlin
    public static int b(float r1) {
        if (Float.isNaN(r1) == true) goto L7;
        return Math.round(r1);
    L7:
        throw new IllegalArgumentException("Cannot round NaN value.");
    }

    @SinceKotlin
    public static long c(double r1) {
        if (Double.isNaN(r1) == true) goto L7;
        return Math.round(r1);
    L7:
        throw new IllegalArgumentException("Cannot round NaN value.");
    }

    @SinceKotlin
    public static long d(float r2) {
        return a.c(r2);
    }
}
