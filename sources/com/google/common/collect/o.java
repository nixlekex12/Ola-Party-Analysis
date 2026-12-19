package com.google.common.collect;

import com.google.common.annotations.GwtIncompatible;
import com.inmobi.commons.core.configs.AdConfig;
import java.util.Arrays;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
@GwtIncompatible
@ElementTypesAreNonnullByDefault
final class o {
    static Object a(int r3) {
        if (r3 >= 2) goto L5;
    L18:
        StringBuilder r2 = new StringBuilder(52);
        r2.append("must be power of 2 between 2^1 and 2^30: ");
        r2.append(r3);
        throw new IllegalArgumentException(r2.toString());
    L5:
        if (r3 > 1073741824) goto L18;
        if (Integer.highestOneBit(r3) != r3) goto L18;
        if (r3 > 256) goto L13;
        return new byte[r3];
    L13:
        if (r3 > 65536) goto L17;
        return new short[r3];
    L17:
        return new int[r3];
    }

    static int b(int r0, int r1) {
        return r0 & (~r1);
    }

    static int c(int r0, int r1) {
        return r0 & r1;
    }

    static int d(int r1, int r2, int r3) {
        return (r1 & (~r3)) | (r2 & r3);
    }

    static int e(int r1) {
        if (r1 >= 32) goto L5;
        int r0 = 4;
    L7:
        return r0 * (r1 + 1);
    L5:
        r0 = 2;
        goto L7
    }

    static int f(@CheckForNull Object r8, @CheckForNull Object r9, int r10, Object r11, int[] r12, Object[] r13, @CheckForNull Object[] r14) {
        int r0 = f0.d(r8);
        int r1 = r0 & r10;
        int r2 = h(r11, r1);
        if (r2 != 0) goto L5;
        return -1;
    L5:
        int r3 = b(r0, r10);
        int r4 = -1;
    L6:
        int r5 = r2 - 1;
        int r6 = r12[r5];
        if (b(r6, r10) == r3) goto L9;
    L18:
        int r7 = c(r6, r10);
        if (r7 == 0) goto L20;
        r4 = r5;
        r2 = r7;
        goto L6
    L20:
        return -1;
    L9:
        if (com.google.common.base.l.a(r8, r13[r5]) == false) goto L18;
        if (r14 == null) goto L13;
        if (com.google.common.base.l.a(r9, r14[r5]) == false) goto L18;
    L13:
        int r15 = c(r6, r10);
        if (r4 != (-1)) goto L16;
        i(r11, r1, r15);
    L17:
        return r5;
    L16:
        r12[r4] = d(r12[r4], r15, r10);
        goto L17
    }

    static void g(Object r2) {
        if ((r2 instanceof byte[]) == false) goto L6;
        Arrays.fill((byte[]) r2, (byte) 0);
        return;
    L6:
        if ((r2 instanceof short[]) == false) goto L8;
        Arrays.fill((short[]) r2, 0);
        return;
    L8:
        Arrays.fill((int[]) r2, 0);
    }

    static int h(Object r1, int r2) {
        if ((r1 instanceof byte[]) == false) goto L7;
        return ((byte[]) r1)[r2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
    L7:
        if ((r1 instanceof short[]) == false) goto L11;
        return ((short[]) r1)[r2] & 65535;
    L11:
        return ((int[]) r1)[r2];
    }

    static void i(Object r1, int r2, int r3) {
        if ((r1 instanceof byte[]) == false) goto L6;
        ((byte[]) r1)[r2] = (byte) r3;
        return;
    L6:
        if ((r1 instanceof short[]) == false) goto L8;
        ((short[]) r1)[r2] = (short) r3;
        return;
    L8:
        ((int[]) r1)[r2] = r3;
    }

    static int j(int r2) {
        return Math.max(4, f0.a(r2 + 1, 1.0d));
    }
}
