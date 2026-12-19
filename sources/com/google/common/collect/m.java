package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import com.google.errorprone.annotations.CanIgnoreReturnValue;

/* JADX INFO: loaded from: classes2.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
final class m {
    static void a(Object r2, Object r3) {
        if (r2 == null) goto L7;
        if (r3 == null) goto L5;
        return;
    L5:
        String r4 = String.valueOf(r2);
        StringBuilder r1 = new StringBuilder(r4.length() + 26);
        r1.append("null value in entry: ");
        r1.append(r4);
        r1.append("=null");
        throw new NullPointerException(r1.toString());
    L7:
        String r5 = String.valueOf(r3);
        StringBuilder r6 = new StringBuilder(r5.length() + 24);
        r6.append("null key in entry: null=");
        r6.append(r5);
        throw new NullPointerException(r6.toString());
    }

    @CanIgnoreReturnValue
    static int b(int r3, String r4) {
        if (r3 < 0) goto L4;
        return r3;
    L4:
        StringBuilder r2 = new StringBuilder(String.valueOf(r4).length() + 40);
        r2.append(r4);
        r2.append(" cannot be negative but was: ");
        r2.append(r3);
        throw new IllegalArgumentException(r2.toString());
    }

    @CanIgnoreReturnValue
    static long c(long r3, String r5) {
        if (r3 < 0) goto L5;
        return r3;
    L5:
        StringBuilder r2 = new StringBuilder(String.valueOf(r5).length() + 49);
        r2.append(r5);
        r2.append(" cannot be negative but was: ");
        r2.append(r3);
        throw new IllegalArgumentException(r2.toString());
    }

    static void d(int r3, String r4) {
        if (r3 <= 0) goto L4;
        return;
    L4:
        StringBuilder r2 = new StringBuilder(String.valueOf(r4).length() + 38);
        r2.append(r4);
        r2.append(" must be positive but was: ");
        r2.append(r3);
        throw new IllegalArgumentException(r2.toString());
    }

    static void e(boolean r1) {
        com.google.common.base.o.w(r1, "no calls to next() since the last call to remove()");
    }
}
