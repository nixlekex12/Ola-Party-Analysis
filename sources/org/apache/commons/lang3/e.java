package org.apache.commons.lang3;

/* JADX INFO: loaded from: classes10.dex */
public class e {
    public static void a(boolean r1) {
        if (r1 == false) goto L5;
        return;
    L5:
        throw new IllegalArgumentException("The validated expression is false");
    }

    public static void b(boolean r2, String r3, long r4) {
        if (r2 == false) goto L5;
        return;
    L5:
        throw new IllegalArgumentException(String.format(r3, new Object[]{Long.valueOf(r4)}));
    }

    public static void c(boolean r0, String r1, Object... r2) {
        if (r0 == false) goto L5;
        return;
    L5:
        throw new IllegalArgumentException(String.format(r1, r2));
    }

    public static <T> T[] d(T[] r2) {
        return (T[]) e(r2, "The validated array contains null element at index: %d", new Object[0]);
    }

    public static <T> T[] e(T[] r2, String r3, Object... r4) {
        h(r2);
        int r0 = 0;
    L4:
        if (r0 >= r2.length) goto L10;
        if (r2[r0] == null) goto L9;
        r0 = r0 + 1;
        goto L4
    L9:
        throw new IllegalArgumentException(String.format(r3, a.a(r4, Integer.valueOf(r0))));
    L10:
        return r2;
    }

    public static <T> T[] f(T[] r2) {
        return (T[]) g(r2, "The validated array is empty", new Object[0]);
    }

    public static <T> T[] g(T[] r1, String r2, Object... r3) {
        if (r1 == null) goto L9;
        if (r1.length == 0) goto L7;
        return r1;
    L7:
        throw new IllegalArgumentException(String.format(r2, r3));
    L9:
        throw new NullPointerException(String.format(r2, r3));
    }

    public static <T> T h(T r2) {
        return (T) i(r2, "The validated object is null", new Object[0]);
    }

    public static <T> T i(T r0, String r1, Object... r2) {
        if (r0 == null) goto L5;
        return r0;
    L5:
        throw new NullPointerException(String.format(r1, r2));
    }
}
