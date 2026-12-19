package com.google.android.gms.internal.ads;

import java.math.RoundingMode;

/* JADX INFO: loaded from: classes3.dex */
public final class zzgdp {
    static {
        Math.log(2.0d);
    }

    public static long zza(double r9, RoundingMode r11) {
        if (zzgdq.zza(r9) == false) goto L53;
        boolean r1 = true;
        switch(zzgdo.zza[r11.ordinal()]) {
            case 1: goto L36;
            case 2: goto L30;
            case 3: goto L24;
            case 4: goto L37;
            case 5: goto L16;
            case 6: goto L14;
            case 7: goto L11;
            case 8: goto L8;
            default: goto L7;
        };
    L8:
        double r4 = Math.rint(r9);
        if (Math.abs(r9 - r4) == 0.5d) goto L37;
    L39:
        if (((-9.223372036854776E18d) - r4) >= 1.0d) goto L41;
        boolean r2 = true;
    L43:
        if (r4 < 9.223372036854776E18d) goto L47;
        r1 = false;
    L47:
        if ((r2 & r1) == false) goto L51;
        return (long) r4;
    L51:
        throw new ArithmeticException("rounded value is out of range for input " + r9 + " and rounding mode " + String.valueOf(r11));
    L41:
        r2 = false;
        goto L43
    L11:
        r4 = Math.rint(r9);
        if (Math.abs(r9 - r4) != 0.5d) goto L39;
        r4 = r9 + Math.copySign(0.5d, r9);
        goto L39
    L14:
        r4 = Math.rint(r9);
        goto L39
    L36:
        zzgdv.zzb(zzb(r9));
    L37:
        r4 = r9;
        goto L39
    L7:
        throw new AssertionError();
    L16:
        if (zzb(r9) == true) goto L37;
        long r3 = (long) r9;
        if (r9 <= 0.0d) goto L21;
        int r0 = 1;
    L22:
        long r5 = r0;
    L35:
        r4 = r3 + r5;
        goto L39
    L21:
        r0 = -1;
        goto L22
    L24:
        if (r9 <= 0.0d) goto L37;
        if (zzb(r9) == true) goto L37;
        r3 = (long) r9;
        r5 = 1;
        goto L35
    L30:
        if (r9 >= 0.0d) goto L37;
        if (zzb(r9) == true) goto L37;
        r3 = (long) r9;
        r5 = -1;
        goto L35
    L53:
        throw new ArithmeticException("input is infinite or NaN");
    }

    public static boolean zzb(double r7) {
        if (zzgdq.zza(r7) == true) goto L5;
    L14:
        return false;
    L5:
        if (r7 == 0.0d) goto L16;
        zzfyg.zzf(zzgdq.zza(r7), "not a normal value");
        int r0 = Math.getExponent(r7);
        long r3 = Double.doubleToRawLongBits(r7) & 4503599627370495L;
        if (r0 != (-1023)) goto L9;
        long r4 = r3 + r3;
    L11:
        if ((52 - Long.numberOfTrailingZeros(r4)) > Math.getExponent(r7)) goto L14;
        return true;
    L9:
        r4 = r3 | 4503599627370496L;
        goto L11
    L16:
        return true;
    }
}
