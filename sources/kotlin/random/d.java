package kotlin.random;

import com.huawei.hms.push.constant.RemoteMessageConst;
import kotlin.SinceKotlin;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlin.ranges.k;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@SourceDebugExtension
public final class d {
    @SinceKotlin
    @NotNull
    public static final Random a(long r3) {
        return new XorWowRandom((int) r3, (int) (r3 >> 32));
    }

    @NotNull
    public static final String b(@NotNull Object r2, @NotNull Object r3) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.FROM);
        Intrinsics.checkNotNullParameter(r3, "until");
        return "Random range is empty: [" + r2 + ", " + r3 + ").";
    }

    public static final void c(double r1, double r3) {
        if (r3 <= r1) goto L5;
        boolean r0 = true;
    L6:
        if (r0 == false) goto L9;
        return;
    L9:
        throw new IllegalArgumentException(b(Double.valueOf(r1), Double.valueOf(r3)).toString());
    L5:
        r0 = false;
        goto L6
    }

    public static final void d(int r1, int r2) {
        if (r2 <= r1) goto L4;
        boolean r0 = true;
    L5:
        if (r0 == false) goto L8;
        return;
    L8:
        throw new IllegalArgumentException(b(Integer.valueOf(r1), Integer.valueOf(r2)).toString());
    L4:
        r0 = false;
        goto L5
    }

    public static final void e(long r1, long r3) {
        if (r3 <= r1) goto L5;
        boolean r0 = true;
    L6:
        if (r0 == false) goto L9;
        return;
    L9:
        throw new IllegalArgumentException(b(Long.valueOf(r1), Long.valueOf(r3)).toString());
    L5:
        r0 = false;
        goto L6
    }

    public static final int f(int r0) {
        return 31 - Integer.numberOfLeadingZeros(r0);
    }

    @SinceKotlin
    public static final int g(@NotNull Random r2, @NotNull IntRange r3) {
        Intrinsics.checkNotNullParameter(r2, "<this>");
        Intrinsics.checkNotNullParameter(r3, "range");
        if (r3.isEmpty() == true) goto L13;
        if (r3.e() >= Integer.MAX_VALUE) goto L8;
        return r2.nextInt(r3.d(), r3.e() + 1);
    L8:
        if (r3.d() <= Integer.MIN_VALUE) goto L11;
        return r2.nextInt(r3.d() - 1, r3.e()) + 1;
    L11:
        return r2.nextInt();
    L13:
        throw new IllegalArgumentException("Cannot get random in empty range: " + r3);
    }

    @SinceKotlin
    public static final long h(@NotNull Random r7, @NotNull k r8) {
        Intrinsics.checkNotNullParameter(r7, "<this>");
        Intrinsics.checkNotNullParameter(r8, "range");
        if (r8.isEmpty() == true) goto L13;
        long r0 = r8.e();
        long r1 = r8.d();
        if (r0 >= Long.MAX_VALUE) goto L8;
        return r7.nextLong(r1, r8.e() + 1);
    L8:
        if (r1 <= Long.MIN_VALUE) goto L11;
        return r7.nextLong(r8.d() - 1, r8.e()) + 1;
    L11:
        return r7.nextLong();
    L13:
        throw new IllegalArgumentException("Cannot get random in empty range: " + r8);
    }

    public static final int i(int r1, int r2) {
        return (r1 >>> (32 - r2)) & ((-r2) >> 31);
    }
}
