package kshark.internal.hppc;

import java.util.Arrays;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.d0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class a {

    @NotNull
    public static final a a = null;

    static {
        a = new a();
    }

    private a() {
    }

    public final int a(int r4, double r5) {
        return Math.min(r4 - 1, (int) Math.ceil(((double) r4) * r5));
    }

    public final int b(int r6, double r7) {
        long r0 = (long) Math.ceil(((double) r6) / r7);
        if (r0 != r6) goto L5;
        r0 = r0 + 1;
    L5:
        long r1 = Math.max(4, e(r0));
        if (r1 <= 1073741824) goto L8;
        d0 r2 = d0.a;
        String r8 = String.format(Locale.ROOT, "Maximum array size exceeded for this load factor (elements: %d, load factor: %f)", Arrays.copyOf(new Object[]{Integer.valueOf(r6), Double.valueOf(r7)}, 2));
        Intrinsics.checkNotNullExpressionValue(r8, "format(locale, format, *args)");
        throw new RuntimeException(r8);
    L8:
        return (int) r1;
    }

    public final int c(long r3) {
        long r4 = r3 * (-7046029254386353131L);
        return (int) (r4 ^ (r4 >>> 32));
    }

    public final int d(int r6, int r7, double r8) {
        if (r6 != 1073741824) goto L5;
        d0 r1 = d0.a;
        String r9 = String.format(Locale.ROOT, "Maximum array size exceeded for this load factor (elements: %d, load factor: %f)", Arrays.copyOf(new Object[]{Integer.valueOf(r7), Double.valueOf(r8)}, 2));
        Intrinsics.checkNotNullExpressionValue(r9, "format(locale, format, *args)");
        throw new RuntimeException(r9);
    L5:
        return r6 << 1;
    }

    public final long e(long r3) {
        long r4 = r3 - 1;
        long r5 = r4 | (r4 >> 1);
        long r6 = r5 | (r5 >> 2);
        long r7 = r6 | (r6 >> 4);
        long r8 = r7 | (r7 >> 8);
        long r9 = r8 | (r8 >> 16);
        return (r9 | (r9 >> 32)) + 1;
    }
}
