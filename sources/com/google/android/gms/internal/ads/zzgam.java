package com.google.android.gms.internal.ads;

import com.inmobi.commons.core.configs.AdConfig;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes3.dex */
final class zzgam {
    static int zza(int r1) {
        if (r1 >= 32) goto L5;
        int r0 = 4;
    L7:
        return r0 * (r1 + 1);
    L5:
        r0 = 2;
        goto L7
    }

    static int zzb(@CheckForNull Object r8, @CheckForNull Object r9, int r10, Object r11, int[] r12, Object[] r13, @CheckForNull Object[] r14) {
        int r0 = zzgau.zzb(r8);
        int r1 = r0 & r10;
        int r2 = zzc(r11, r1);
        if (r2 == 0) goto L18;
        int r4 = ~r10;
        int r3 = r0 & r4;
        int r5 = -1;
    L5:
        int r6 = r2 - 1;
        int r7 = r12[r6];
        int r15 = r7 & r10;
        if ((r7 & r4) == r3) goto L8;
    L16:
        if (r15 == 0) goto L18;
        r5 = r6;
        r2 = r15;
        goto L5
    L8:
        if (zzfya.zza(r8, r13[r6]) == false) goto L16;
        if (r14 == null) goto L12;
        if (zzfya.zza(r9, r14[r6]) == false) goto L16;
    L12:
        if (r5 != (-1)) goto L14;
        zze(r11, r1, r15);
    L15:
        return r6;
    L14:
        r12[r5] = (r12[r5] & r4) | (r15 & r10);
    L18:
        return -1;
    }

    static int zzc(Object r1, int r2) {
        if ((r1 instanceof byte[]) == false) goto L7;
        return ((byte[]) r1)[r2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
    L7:
        if ((r1 instanceof short[]) == false) goto L11;
        return (char) ((short[]) r1)[r2];
    L11:
        return ((int[]) r1)[r2];
    }

    static Object zzd(int r3) {
        if (r3 < 2) goto L19;
        if (r3 > 1073741824) goto L19;
        if (Integer.highestOneBit(r3) != r3) goto L19;
        if (r3 > 256) goto L13;
        return new byte[r3];
    L13:
        if (r3 > 65536) goto L17;
        return new short[r3];
    L17:
        return new int[r3];
    L19:
        throw new IllegalArgumentException("must be power of 2 between 2^1 and 2^30: " + r3);
    }

    static void zze(Object r1, int r2, int r3) {
        if ((r1 instanceof byte[]) == false) goto L7;
        ((byte[]) r1)[r2] = (byte) r3;
        return;
    L7:
        if ((r1 instanceof short[]) == false) goto L10;
        ((short[]) r1)[r2] = (short) r3;
        return;
    L10:
        ((int[]) r1)[r2] = r3;
    }
}
