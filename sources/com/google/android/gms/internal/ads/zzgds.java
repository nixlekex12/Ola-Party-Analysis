package com.google.android.gms.internal.ads;

import java.math.RoundingMode;

/* JADX INFO: loaded from: classes3.dex */
public final class zzgds {
    public static int zza(int r5, int r6, RoundingMode r7) {
        r7.getClass();
        int r8 = r5 / 8;
        int r0 = r5 - (r8 * 8);
        if (r0 == 0) goto L31;
        boolean r3 = true;
        int r9 = ((r5 ^ 8) >> 31) | 1;
        switch(zzgdr.zza[r7.ordinal()]) {
            case 1: goto L30;
            case 2: goto L31;
            case 3: goto L24;
            case 4: goto L29;
            case 5: goto L22;
            case 6: goto L9;
            case 7: goto L9;
            case 8: goto L9;
            default: goto L8;
        };
    L9:
        int r1 = Math.abs(r0);
        int r2 = r1 - (Math.abs(8) - r1);
        if (r2 == 0) goto L12;
        if (r2 > 0) goto L27;
    L26:
        r3 = false;
    L27:
        if (r3 == false) goto L31;
    L12:
        if (r7 == RoundingMode.HALF_UP) goto L27;
        if (r7 != RoundingMode.HALF_EVEN) goto L16;
        int r10 = 1;
    L18:
        if ((r10 & (r8 & 1)) == 0) goto L26;
    L16:
        r10 = 0;
        goto L18
    L22:
        if (r9 <= 0) goto L26;
    L24:
        if (r9 >= 0) goto L26;
    L30:
        zzgdv.zzb(false);
        goto L31
    L8:
        throw new AssertionError();
    L29:
        return r8 + r9;
    L31:
        return r8;
    }
}
