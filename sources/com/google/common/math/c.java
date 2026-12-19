package com.google.common.math;

import com.google.common.annotations.Beta;
import com.google.common.annotations.GwtCompatible;
import com.google.common.annotations.VisibleForTesting;
import com.google.common.primitives.Ints;
import com.huawei.hms.android.HwBuildEx;
import com.huawei.hms.framework.common.ExceptionCode;
import java.math.RoundingMode;

/* JADX INFO: loaded from: classes2.dex */
@ElementTypesAreNonnullByDefault
@GwtCompatible
public final class c {

    @VisibleForTesting
    static final byte[] a = null;

    @VisibleForTesting
    static final int[] b = null;

    @VisibleForTesting
    static final int[] c = null;
    private static final int[] d = null;

    @VisibleForTesting
    static int[] e;

    static /* synthetic */ class a {
        static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[RoundingMode.values().length];
            a = r0;
            r0[RoundingMode.UNNECESSARY.ordinal()] = 1;     // Catch: NoSuchFieldError -> L12
        L20:
            a[RoundingMode.DOWN.ordinal()] = 2;     // Catch: NoSuchFieldError -> L13
        L24:
            a[RoundingMode.FLOOR.ordinal()] = 3;     // Catch: NoSuchFieldError -> L14
        L34:
            a[RoundingMode.UP.ordinal()] = 4;     // Catch: NoSuchFieldError -> L15
        L22:
            a[RoundingMode.CEILING.ordinal()] = 5;     // Catch: NoSuchFieldError -> L16
        L26:
            a[RoundingMode.HALF_DOWN.ordinal()] = 6;     // Catch: NoSuchFieldError -> L17
        L28:
            a[RoundingMode.HALF_UP.ordinal()] = 7;     // Catch: NoSuchFieldError -> L18
        L30:
            a[RoundingMode.HALF_EVEN.ordinal()] = 8;     // Catch: NoSuchFieldError -> L19
            return;
        }
    }

    static {
        a = new byte[]{9, 9, 9, 8, 8, 8, 7, 7, 7, 6, 6, 6, 6, 5, 5, 5, 4, 4, 4, 3, 3, 3, 3, 2, 2, 2, 1, 1, 1, 0, 0, 0, 0};
        b = new int[]{1, 10, 100, 1000, HwBuildEx.VersionCodes.CUR_DEVELOPMENT, 100000, 1000000, ExceptionCode.CRASH_EXCEPTION, 100000000, 1000000000};
        c = new int[]{3, 31, 316, 3162, 31622, 316227, 3162277, 31622776, 316227766, Integer.MAX_VALUE};
        d = new int[]{1, 1, 2, 6, 24, 120, 720, 5040, 40320, 362880, 3628800, 39916800, 479001600};
        e = new int[]{Integer.MAX_VALUE, Integer.MAX_VALUE, 65536, 2345, 477, 193, 110, 75, 58, 49, 43, 39, 37, 35, 34, 34, 33};
    }

    public static int a(int r6, int r7) {
        long r0 = ((long) r6) + ((long) r7);
        int r2 = (int) r0;
        if (r0 != r2) goto L5;
        boolean r1 = true;
    L6:
        e.b(r1, "checkedAdd", r6, r7);
        return r2;
    L5:
        r1 = false;
        goto L6
    }

    public static int b(int r6, int r7) {
        long r0 = ((long) r6) * ((long) r7);
        int r2 = (int) r0;
        if (r0 != r2) goto L5;
        boolean r1 = true;
    L6:
        e.b(r1, "checkedMultiply", r6, r7);
        return r2;
    L5:
        r1 = false;
        goto L6
    }

    public static boolean c(int r4) {
        boolean r0 = false;
        if (r4 <= 0) goto L5;
        boolean r2 = true;
    L7:
        if ((r4 & (r4 - 1)) != 0) goto L10;
        r0 = true;
    L10:
        return r2 & r0;
    L5:
        r2 = false;
        goto L7
    }

    @VisibleForTesting
    static int d(int r0, int r1) {
        return (~(~(r0 - r1))) >>> 31;
    }

    public static int e(int r1, RoundingMode r2) {
        e.d("x", r1);
        switch(a.a[r2.ordinal()]) {
            case 1: goto L10;
            case 2: goto L12;
            case 3: goto L12;
            case 4: goto L9;
            case 5: goto L9;
            case 6: goto L6;
            case 7: goto L6;
            case 8: goto L6;
            default: goto L5;
        };
    L6:
        int r3 = Integer.numberOfLeadingZeros(r1);
        return (31 - r3) + d((-1257966797) >>> r3, r1);
    L10:
        e.e(c(r1));
        goto L12
    L5:
        throw new AssertionError();
    L9:
        return 32 - Integer.numberOfLeadingZeros(r1 - 1);
    L12:
        return 31 - Integer.numberOfLeadingZeros(r1);
    }

    @Beta
    public static int f(int r2, int r3) {
        return Ints.k(((long) r2) + ((long) r3));
    }
}
