package com.google.common.math;

import com.google.common.annotations.GwtCompatible;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.math.RoundingMode;

/* JADX INFO: loaded from: classes2.dex */
@ElementTypesAreNonnullByDefault
@CanIgnoreReturnValue
@GwtCompatible
final class e {
    static void a(boolean r2, double r3, RoundingMode r5) {
        if (r2 == false) goto L4;
        return;
    L4:
        String r6 = String.valueOf(r5);
        StringBuilder r1 = new StringBuilder(r6.length() + 83);
        r1.append("rounded value is out of range for input ");
        r1.append(r3);
        r1.append(" and rounding mode ");
        r1.append(r6);
        throw new ArithmeticException(r1.toString());
    }

    static void b(boolean r2, String r3, int r4, int r5) {
        if (r2 == false) goto L4;
        return;
    L4:
        StringBuilder r1 = new StringBuilder(String.valueOf(r3).length() + 36);
        r1.append("overflow: ");
        r1.append(r3);
        r1.append("(");
        r1.append(r4);
        r1.append(", ");
        r1.append(r5);
        r1.append(")");
        throw new ArithmeticException(r1.toString());
    }

    static void c(boolean r2, String r3, long r4, long r6) {
        if (r2 == false) goto L4;
        return;
    L4:
        StringBuilder r1 = new StringBuilder(String.valueOf(r3).length() + 54);
        r1.append("overflow: ");
        r1.append(r3);
        r1.append("(");
        r1.append(r4);
        r1.append(", ");
        r1.append(r6);
        r1.append(")");
        throw new ArithmeticException(r1.toString());
    }

    static int d(String r3, int r4) {
        if (r4 <= 0) goto L4;
        return r4;
    L4:
        StringBuilder r2 = new StringBuilder(String.valueOf(r3).length() + 26);
        r2.append(r3);
        r2.append(" (");
        r2.append(r4);
        r2.append(") must be > 0");
        throw new IllegalArgumentException(r2.toString());
    }

    static void e(boolean r1) {
        if (r1 == false) goto L5;
        return;
    L5:
        throw new ArithmeticException("mode was UNNECESSARY, but rounding was necessary");
    }
}
