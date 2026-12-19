package com.google.common.base;

import com.google.common.annotations.GwtCompatible;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
public final class o {
    public static void A(boolean r2, String r3, @CheckForNull Object r4, @CheckForNull Object r5) {
        if (r2 == false) goto L5;
        return;
    L5:
        throw new IllegalStateException(r.c(r3, new Object[]{r4, r5}));
    }

    private static String a(int r4, int r5, String r6) {
        if (r4 < 0) goto L5;
        if (r5 >= 0) goto L8;
        StringBuilder r0 = new StringBuilder(26);
        r0.append("negative size: ");
        r0.append(r5);
        throw new IllegalArgumentException(r0.toString());
    L8:
        return r.c("%s (%s) must be less than size (%s)", new Object[]{r6, Integer.valueOf(r4), Integer.valueOf(r5)});
    L5:
        return r.c("%s (%s) must not be negative", new Object[]{r6, Integer.valueOf(r4)});
    }

    private static String b(int r4, int r5, String r6) {
        if (r4 < 0) goto L5;
        if (r5 >= 0) goto L8;
        StringBuilder r0 = new StringBuilder(26);
        r0.append("negative size: ");
        r0.append(r5);
        throw new IllegalArgumentException(r0.toString());
    L8:
        return r.c("%s (%s) must not be greater than size (%s)", new Object[]{r6, Integer.valueOf(r4), Integer.valueOf(r5)});
    L5:
        return r.c("%s (%s) must not be negative", new Object[]{r6, Integer.valueOf(r4)});
    }

    private static String c(int r1, int r2, int r3) {
        if (r1 < 0) goto L13;
        if (r1 > r3) goto L13;
        if (r2 < 0) goto L11;
        if (r2 > r3) goto L11;
        return r.c("end index (%s) must not be less than start index (%s)", new Object[]{Integer.valueOf(r2), Integer.valueOf(r1)});
    L11:
        return b(r2, r3, "end index");
    L13:
        return b(r1, r3, "start index");
    }

    public static void d(boolean r0) {
        if (r0 == false) goto L5;
        return;
    L5:
        throw new IllegalArgumentException();
    }

    public static void e(boolean r0, @CheckForNull Object r1) {
        if (r0 == false) goto L5;
        return;
    L5:
        throw new IllegalArgumentException(String.valueOf(r1));
    }

    public static void f(boolean r2, String r3, int r4) {
        if (r2 == false) goto L5;
        return;
    L5:
        throw new IllegalArgumentException(r.c(r3, new Object[]{Integer.valueOf(r4)}));
    }

    public static void g(boolean r2, String r3, int r4, int r5) {
        if (r2 == false) goto L5;
        return;
    L5:
        throw new IllegalArgumentException(r.c(r3, new Object[]{Integer.valueOf(r4), Integer.valueOf(r5)}));
    }

    public static void h(boolean r2, String r3, long r4) {
        if (r2 == false) goto L5;
        return;
    L5:
        throw new IllegalArgumentException(r.c(r3, new Object[]{Long.valueOf(r4)}));
    }

    public static void i(boolean r2, String r3, long r4, long r6) {
        if (r2 == false) goto L5;
        return;
    L5:
        throw new IllegalArgumentException(r.c(r3, new Object[]{Long.valueOf(r4), Long.valueOf(r6)}));
    }

    public static void j(boolean r2, String r3, long r4, @CheckForNull Object r6) {
        if (r2 == false) goto L5;
        return;
    L5:
        throw new IllegalArgumentException(r.c(r3, new Object[]{Long.valueOf(r4), r6}));
    }

    public static void k(boolean r2, String r3, @CheckForNull Object r4) {
        if (r2 == false) goto L5;
        return;
    L5:
        throw new IllegalArgumentException(r.c(r3, new Object[]{r4}));
    }

    public static void l(boolean r2, String r3, @CheckForNull Object r4, @CheckForNull Object r5) {
        if (r2 == false) goto L5;
        return;
    L5:
        throw new IllegalArgumentException(r.c(r3, new Object[]{r4, r5}));
    }

    public static void m(boolean r2, String r3, @CheckForNull Object r4, @CheckForNull Object r5, @CheckForNull Object r6, @CheckForNull Object r7) {
        if (r2 == false) goto L5;
        return;
    L5:
        throw new IllegalArgumentException(r.c(r3, new Object[]{r4, r5, r6, r7}));
    }

    @CanIgnoreReturnValue
    public static int n(int r1, int r2) {
        return o(r1, r2, "index");
    }

    @CanIgnoreReturnValue
    public static int o(int r1, int r2, String r3) {
        if (r1 < 0) goto L6;
        if (r1 >= r2) goto L6;
        return r1;
    L6:
        throw new IndexOutOfBoundsException(a(r1, r2, r3));
    }

    @CanIgnoreReturnValue
    public static <T> T p(@CheckForNull T r0) {
        r0.getClass();
        return r0;
    }

    @CanIgnoreReturnValue
    public static <T> T q(@CheckForNull T r0, @CheckForNull Object r1) {
        if (r0 == null) goto L5;
        return r0;
    L5:
        throw new NullPointerException(String.valueOf(r1));
    }

    @CanIgnoreReturnValue
    public static <T> T r(@CheckForNull T r2, String r3, @CheckForNull Object r4) {
        if (r2 == null) goto L5;
        return r2;
    L5:
        throw new NullPointerException(r.c(r3, new Object[]{r4}));
    }

    @CanIgnoreReturnValue
    public static int s(int r1, int r2) {
        return t(r1, r2, "index");
    }

    @CanIgnoreReturnValue
    public static int t(int r1, int r2, String r3) {
        if (r1 < 0) goto L6;
        if (r1 > r2) goto L6;
        return r1;
    L6:
        throw new IndexOutOfBoundsException(b(r1, r2, r3));
    }

    public static void u(int r1, int r2, int r3) {
        if (r1 < 0) goto L7;
        if (r2 < r1) goto L7;
        if (r2 > r3) goto L7;
        return;
    L7:
        throw new IndexOutOfBoundsException(c(r1, r2, r3));
    }

    public static void v(boolean r0) {
        if (r0 == false) goto L5;
        return;
    L5:
        throw new IllegalStateException();
    }

    public static void w(boolean r0, @CheckForNull Object r1) {
        if (r0 == false) goto L5;
        return;
    L5:
        throw new IllegalStateException(String.valueOf(r1));
    }

    public static void x(boolean r2, String r3, int r4) {
        if (r2 == false) goto L5;
        return;
    L5:
        throw new IllegalStateException(r.c(r3, new Object[]{Integer.valueOf(r4)}));
    }

    public static void y(boolean r2, String r3, long r4) {
        if (r2 == false) goto L5;
        return;
    L5:
        throw new IllegalStateException(r.c(r3, new Object[]{Long.valueOf(r4)}));
    }

    public static void z(boolean r2, String r3, @CheckForNull Object r4) {
        if (r2 == false) goto L5;
        return;
    L5:
        throw new IllegalStateException(r.c(r3, new Object[]{r4}));
    }
}
