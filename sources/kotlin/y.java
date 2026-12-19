package kotlin;

import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@JvmName
public final class y {
    @PublishedApi
    public static final int a(int r1, int r2) {
        return Intrinsics.h(r1 ^ Integer.MIN_VALUE, r2 ^ Integer.MIN_VALUE);
    }

    @PublishedApi
    public static final int b(long r2, long r4) {
        return Intrinsics.i(r2 ^ Long.MIN_VALUE, r4 ^ Long.MIN_VALUE);
    }

    @NotNull
    public static final String c(long r1) {
        return d(r1, 10);
    }

    @NotNull
    public static final String d(long r8, int r10) {
        if (r8 < 0) goto L6;
        String r9 = Long.toString(r8, CharsKt.checkRadix(r10));
        Intrinsics.checkNotNullExpressionValue(r9, "toString(this, checkRadix(radix))");
        return r9;
    L6:
        long r4 = r10;
        long r1 = ((r8 >>> 1) / r4) << 1;
        long r11 = r8 - (r1 * r4);
        if (r11 < r4) goto L9;
        r11 = r11 - r4;
        r1 = r1 + 1;
    L9:
        StringBuilder r3 = new StringBuilder();
        String r2 = Long.toString(r1, CharsKt.checkRadix(r10));
        Intrinsics.checkNotNullExpressionValue(r2, "toString(this, checkRadix(radix))");
        r3.append(r2);
        String r12 = Long.toString(r11, CharsKt.checkRadix(r10));
        Intrinsics.checkNotNullExpressionValue(r12, "toString(this, checkRadix(radix))");
        r3.append(r12);
        return r3.toString();
    }
}
