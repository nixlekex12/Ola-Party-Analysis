package com.google.android.gms.internal.ads;

import java.math.RoundingMode;

/* JADX INFO: loaded from: classes3.dex */
public final class zzgdu {
    private static final long[][] zza = null;

    static {
        zza = new long[][]{new long[]{291830, 126401071349994536L}, new long[]{885594168, 725270293939359937L, 3569819667048198375L}, new long[]{273919523040L, 15, 7363882082L, 992620450144556L}, new long[]{47636622961200L, 2, 2570940, 211991001, 3749873356L}, new long[]{7999252175582850L, 2, 4130806001517L, 149795463772692060L, 186635894390467037L, 3967304179347715805L}, new long[]{585226005592931976L, 2, 123635709730000L, 9233062284813009L, 43835965440333360L, 761179012939631437L, 1263739024124850375L}, new long[]{Long.MAX_VALUE, 2, 325, 9375, 28178, 450775, 9780504, 1795265022}};
    }

    public static long zza(long r8, long r10, RoundingMode r12) {
        r12.getClass();
        long r0 = r8 / r10;
        long r2 = r8 - (r10 * r0);
        if (r2 == 0) goto L29;
        int r9 = (int) ((r8 ^ r10) >> 63);
        boolean r11 = true;
        int r13 = r9 | 1;
        switch(zzgdt.zza[r12.ordinal()]) {
            case 1: goto L28;
            case 2: goto L29;
            case 3: goto L22;
            case 4: goto L27;
            case 5: goto L20;
            case 6: goto L9;
            case 7: goto L9;
            case 8: goto L9;
            default: goto L8;
        };
    L9:
        long r3 = Math.abs(r2);
        long r4 = r3 - (Math.abs(r10) - r3);
        if (r4 == 0) goto L12;
        if (r4 > 0) goto L25;
    L24:
        r11 = false;
    L25:
        if (r11 == false) goto L29;
    L12:
        if (r12 == RoundingMode.HALF_UP) goto L25;
        if (r12 != RoundingMode.HALF_EVEN) goto L24;
        if ((1 & r0) == 0) goto L24;
    L20:
        if (r13 <= 0) goto L24;
    L22:
        if (r13 >= 0) goto L24;
    L28:
        zzgdv.zzb(false);
        goto L29
    L8:
        throw new AssertionError();
    L27:
        return r0 + ((long) r13);
    L29:
        return r0;
    }

    public static long zzb(long r5, long r7) {
        zzgdv.zza("a", r5);
        zzgdv.zza("b", r7);
        if (r5 != 0) goto L6;
        return r7;
    L6:
        if (r7 != 0) goto L8;
        return r5;
    L8:
        int r0 = Long.numberOfTrailingZeros(r5);
        long r6 = r5 >> r0;
        int r1 = Long.numberOfTrailingZeros(r7);
        long r8 = r7 >> r1;
    L10:
        if (r6 == r8) goto L13;
        long r9 = r6 - r8;
        long r2 = (r9 >> 63) & r9;
        long r10 = (r9 - r2) - r2;
        r6 = r10 >> Long.numberOfTrailingZeros(r10);
        r8 = r8 + r2;
        goto L10
    L13:
        return r6 << Math.min(r0, r1);
    }

    public static long zzc(long r10, long r12) {
        long r0 = ~r10;
        int r2 = ((Long.numberOfLeadingZeros(r10) + Long.numberOfLeadingZeros(r0)) + Long.numberOfLeadingZeros(r12)) + Long.numberOfLeadingZeros(~r12);
        if (r2 > 65) goto L5;
        long r1 = r10 ^ r12;
        boolean r4 = true;
        if (r2 >= 64) goto L9;
        boolean r3 = true;
    L11:
        if (r10 >= 0) goto L13;
        boolean r6 = true;
    L15:
        if (r12 == Long.MIN_VALUE) goto L18;
        r4 = false;
    L18:
        long r5 = (r1 >>> 63) + Long.MAX_VALUE;
        if ((r3 | (r4 & r6)) == false) goto L21;
        return r5;
    L21:
        long r7 = r10 * r12;
        if (r10 != 0) goto L24;
    L27:
        return r7;
    L24:
        if ((r7 / r10) == r12) goto L27;
        return r5;
    L13:
        r6 = false;
        goto L15
    L9:
        r3 = false;
        goto L11
    L5:
        return r10 * r12;
    }
}
