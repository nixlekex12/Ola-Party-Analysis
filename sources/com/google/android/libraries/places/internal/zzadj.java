package com.google.android.libraries.places.internal;

import java.math.RoundingMode;

/* JADX INFO: loaded from: classes3.dex */
public final class zzadj {
    public static int zza(int r5, int r6, RoundingMode r7) {
        r7.getClass();
        if (r6 == 0) goto L35;
        int r0 = r5 / r6;
        int r1 = r5 - (r6 * r0);
        if (r1 != 0) goto L7;
        return r0;
    L7:
        boolean r3 = true;
        int r8 = ((r5 ^ r6) >> 31) | 1;
        switch(zzadi.zza[r7.ordinal()]) {
            case 1: goto L32;
            case 2: goto L33;
            case 3: goto L26;
            case 4: goto L31;
            case 5: goto L24;
            case 6: goto L11;
            case 7: goto L11;
            case 8: goto L11;
            default: goto L10;
        };
    L11:
        int r2 = Math.abs(r1);
        int r4 = r2 - (Math.abs(r6) - r2);
        if (r4 == 0) goto L14;
        if (r4 > 0) goto L29;
    L28:
        r3 = false;
    L29:
        if (r3 == false) goto L33;
    L14:
        if (r7 == RoundingMode.HALF_UP) goto L29;
        if (r7 != RoundingMode.HALF_EVEN) goto L18;
        int r9 = 1;
    L20:
        if ((r9 & (r0 & 1)) == 0) goto L28;
    L18:
        r9 = 0;
        goto L20
    L24:
        if (r8 <= 0) goto L28;
    L26:
        if (r8 >= 0) goto L28;
    L32:
        zzadk.zza(false);
    L33:
        return r0;
    L10:
        throw new AssertionError();
    L31:
        return r0 + r8;
    L35:
        throw new ArithmeticException("/ by zero");
    }

    public static int zzb(int r1, RoundingMode r2) {
        if (r1 <= 0) goto L19;
        switch(zzadi.zza[r2.ordinal()]) {
            case 1: goto L12;
            case 2: goto L17;
            case 3: goto L17;
            case 4: goto L10;
            case 5: goto L10;
            case 6: goto L7;
            case 7: goto L7;
            case 8: goto L7;
            default: goto L6;
        };
    L7:
        int r0 = Integer.numberOfLeadingZeros(r1);
        return (31 - r0) + ((((-1257966797) >>> r0) - r1) >>> 31);
    L6:
        throw new AssertionError();
    L10:
        return 32 - Integer.numberOfLeadingZeros(r1 - 1);
    L12:
        if (((r1 - 1) & r1) != 0) goto L14;
        boolean r3 = true;
    L15:
        zzadk.zza(r3);
        goto L17
    L14:
        r3 = false;
    L17:
        return 31 - Integer.numberOfLeadingZeros(r1);
    L19:
        throw new IllegalArgumentException("x (0) must be > 0");
    }
}
