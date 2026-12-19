package com.yy.base.utils;

import com.live.party.R;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class s0 {

    @NotNull
    public static final s0 a = null;

    static {
        a = new s0();
    }

    private s0() {
    }

    @NotNull
    public final String a(double r2) {
        return b(r2, 2);
    }

    @NotNull
    public final String b(double r4, int r6) {
        if (r4 != Double.MIN_VALUE) goto L5;
        boolean r0 = true;
    L6:
        if (r0 == false) goto L9;
        return "--";
    L9:
        String r5 = p1.x(r6).format(r4);
        Intrinsics.checkNotNullExpressionValue(r5, "getNumberFormatWith(decimal).format(num)");
        return r5;
    L5:
        r0 = false;
        goto L6
    }

    @NotNull
    public final String c(long r4) {
        if (r4 != Long.MIN_VALUE) goto L6;
        return "--";
    L6:
        String r5 = p1.x(0).format(r4);
        Intrinsics.checkNotNullExpressionValue(r5, "getNumberFormatWith(0).format(num)");
        return r5;
    }

    @Deprecated
    @NotNull
    public final String d(long r7) {
        if (r7 < 1000000000) goto L7;
        StringBuilder r3 = new StringBuilder();
        r3.append(p1.o("%.1f", new Object[]{Float.valueOf(r7 / 1000000000)}));
        int r8 = R.string.num_level_abbr_b;
    L5:
        r3.append(x0.k(r8));
        return r3.toString();
    L7:
        if (r7 < 1000000) goto L10;
        r3 = new StringBuilder();
        r3.append(p1.o("%.1f", new Object[]{Float.valueOf(r7 / 1000000)}));
        r8 = R.string.num_level_abbr_m;
        goto L5
    L10:
        if (r7 < 1000) goto L13;
        r3 = new StringBuilder();
        r3.append(p1.o("%.1f", new Object[]{Float.valueOf(r7 / 1000)}));
        r8 = R.string.num_level_abbr_k;
        goto L5
    L13:
        return String.valueOf(r7);
    }
}
