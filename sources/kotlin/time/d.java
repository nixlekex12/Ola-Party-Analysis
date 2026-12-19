package kotlin.time;

import kotlin.SinceKotlin;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
class d {
    public d() {
    }

    @SinceKotlin
    public static final double a(double r7, @NotNull DurationUnit r9, @NotNull DurationUnit r10) {
        Intrinsics.checkNotNullParameter(r9, "sourceUnit");
        Intrinsics.checkNotNullParameter(r10, "targetUnit");
        long r0 = r10.getTimeUnit$kotlin_stdlib().convert(1, r9.getTimeUnit$kotlin_stdlib());
        if (r0 <= 0) goto L7;
        return r7 * r0;
    L7:
        return r7 / r9.getTimeUnit$kotlin_stdlib().convert(1, r10.getTimeUnit$kotlin_stdlib());
    }

    @SinceKotlin
    public static final long b(long r1, @NotNull DurationUnit r3, @NotNull DurationUnit r4) {
        Intrinsics.checkNotNullParameter(r3, "sourceUnit");
        Intrinsics.checkNotNullParameter(r4, "targetUnit");
        return r4.getTimeUnit$kotlin_stdlib().convert(r1, r3.getTimeUnit$kotlin_stdlib());
    }

    @SinceKotlin
    public static final long c(long r1, @NotNull DurationUnit r3, @NotNull DurationUnit r4) {
        Intrinsics.checkNotNullParameter(r3, "sourceUnit");
        Intrinsics.checkNotNullParameter(r4, "targetUnit");
        return r4.getTimeUnit$kotlin_stdlib().convert(r1, r3.getTimeUnit$kotlin_stdlib());
    }
}
