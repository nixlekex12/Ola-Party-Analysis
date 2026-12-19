package kotlin.ranges;

import java.util.NoSuchElementException;
import kotlin.SinceKotlin;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.random.Random;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@SourceDebugExtension
class n extends m {
    public n() {
    }

    public static float b(float r1, float r2) {
        if (r1 < r2) goto L5;
        return r1;
    L5:
        return r2;
    }

    public static int c(int r0, int r1) {
        if (r0 < r1) goto L4;
        return r0;
    L4:
        return r1;
    }

    public static long d(long r1, long r3) {
        if (r1 < r3) goto L5;
        return r1;
    L5:
        return r3;
    }

    public static double e(double r1, double r3) {
        if (r1 > r3) goto L5;
        return r1;
    L5:
        return r3;
    }

    public static int f(int r0, int r1) {
        if (r0 > r1) goto L4;
        return r0;
    L4:
        return r1;
    }

    public static long g(long r1, long r3) {
        if (r1 > r3) goto L5;
        return r1;
    L5:
        return r3;
    }

    public static float h(float r2, float r3, float r4) {
        if (r3 > r4) goto L12;
        if (r2 >= r3) goto L8;
        return r3;
    L8:
        if (r2 <= r4) goto L10;
        return r4;
    L10:
        return r2;
    L12:
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + r4 + " is less than minimum " + r3 + '.');
    }

    public static int i(int r2, int r3, int r4) {
        if (r3 > r4) goto L9;
        if (r2 >= r3) goto L5;
        return r3;
    L5:
        if (r2 <= r4) goto L7;
        return r4;
    L7:
        return r2;
    L9:
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + r4 + " is less than minimum " + r3 + '.');
    }

    public static long j(long r1, long r3, long r5) {
        if (r3 > r5) goto L12;
        if (r1 >= r3) goto L8;
        return r3;
    L8:
        if (r1 <= r5) goto L10;
        return r5;
    L10:
        return r1;
    L12:
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + r5 + " is less than minimum " + r3 + '.');
    }

    @NotNull
    public static g k(int r2, int r3) {
        return g.d.a(r2, r3, -1);
    }

    @SinceKotlin
    public static int l(@NotNull IntRange r1, @NotNull Random r2) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        Intrinsics.checkNotNullParameter(r2, "random");
        return kotlin.random.d.g(r2, r1);
    L5:
        e = move-exception;
        throw new NoSuchElementException(e.getMessage());
    }

    @SinceKotlin
    public static long m(@NotNull k r1, @NotNull Random r2) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        Intrinsics.checkNotNullParameter(r2, "random");
        return kotlin.random.d.h(r2, r1);
    L5:
        e = move-exception;
        throw new NoSuchElementException(e.getMessage());
    }

    @NotNull
    public static g n(@NotNull g r3, int r4) {
        Intrinsics.checkNotNullParameter(r3, "<this>");
        if (r4 <= 0) goto L5;
        boolean r0 = true;
    L6:
        m.a(r0, Integer.valueOf(r4));
        g.a r1 = g.d;
        int r2 = r3.d();
        int r5 = r3.e();
        if (r3.f() > 0) goto L11;
        r4 = -r4;
    L11:
        return r1.a(r2, r5, r4);
    L5:
        r0 = false;
        goto L6
    }

    @NotNull
    public static IntRange o(int r1, int r2) {
        if (r2 > Integer.MIN_VALUE) goto L7;
        return IntRange.f.a();
    L7:
        return new IntRange(r1, r2 - 1);
    }
}
