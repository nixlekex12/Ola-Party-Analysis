package org.jsoup.helper;

/* JADX INFO: loaded from: classes12.dex */
public final class a {
    public static void a(String r1) {
        throw new IllegalArgumentException(r1);
    }

    public static void b(boolean r1) {
        if (r1 == true) goto L5;
        return;
    L5:
        throw new IllegalArgumentException("Must be false");
    }

    public static void c(boolean r1) {
        if (r1 == false) goto L5;
        return;
    L5:
        throw new IllegalArgumentException("Must be true");
    }

    public static void d(boolean r0, String r1) {
        if (r0 == false) goto L5;
        return;
    L5:
        throw new IllegalArgumentException(r1);
    }

    public static void e(Object[] r1) {
        f(r1, "Array must not contain any null objects");
    }

    public static void f(Object[] r3, String r4) {
        int r0 = r3.length;
        int r1 = 0;
    L3:
        if (r1 >= r0) goto L9;
        if (r3[r1] == null) goto L8;
        r1 = r1 + 1;
        goto L3
    L8:
        throw new IllegalArgumentException(r4);
    }

    public static void g(String r1) {
        if (r1 == null) goto L7;
        if (r1.length() == 0) goto L7;
        return;
    L7:
        throw new IllegalArgumentException("String must not be empty");
    }

    public static void h(String r0, String r1) {
        if (r0 == null) goto L7;
        if (r0.length() == 0) goto L7;
        return;
    L7:
        throw new IllegalArgumentException(r1);
    }

    public static void i(Object r1) {
        if (r1 == null) goto L5;
        return;
    L5:
        throw new IllegalArgumentException("Object must not be null");
    }

    public static void j(Object r0, String r1) {
        if (r0 == null) goto L5;
        return;
    L5:
        throw new IllegalArgumentException(r1);
    }
}
