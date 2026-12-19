package com.google.android.gms.internal.ads;

import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public final class zzaec {
    public static int zza(zzfu r0, int r1) {
        switch(r1) {
            case 1: goto L13;
            case 2: goto L12;
            case 3: goto L12;
            case 4: goto L12;
            case 5: goto L12;
            case 6: goto L10;
            case 7: goto L8;
            case 8: goto L6;
            case 9: goto L6;
            case 10: goto L6;
            case 11: goto L6;
            case 12: goto L6;
            case 13: goto L6;
            case 14: goto L6;
            case 15: goto L6;
            default: goto L3;
        };
    L3:
        return -1;
    L13:
        return 192;
    L6:
        return 256 << (r1 - 8);
    L8:
        return r0.zzq() + 1;
    L10:
        return r0.zzm() + 1;
    L12:
        return 576 << (r1 - 2);
    }

    public static long zzb(zzadv r6, zzaeg r7) throws IOException {
        r6.zzj();
        zzadi r0 = (zzadi) r6;
        r0.zzl(1, false);
        byte[] r3 = new byte[1];
        r0.zzm(r3, 0, 1, false);
        int r4 = r3[0] & 1;
        if (1 == r4) goto L5;
        boolean r5 = false;
    L6:
        r0.zzl(2, false);
        if (1 == r4) goto L9;
        int r1 = 6;
    L10:
        zzfu r2 = new zzfu(r1);
        r2.zzJ(zzady.zza(r6, r2.zzM(), 0, r1));
        r6.zzj();
        zzaeb r8 = new zzaeb();
        if (zzd(r2, r7, r5, r8) == false) goto L15;
        return r8.zza;
    L15:
        throw zzch.zza(null, null);
    L9:
        r1 = 7;
        goto L10
    L5:
        r5 = true;
        goto L6
    }

    public static boolean zzc(zzfu r21, zzaeg r22, int r23, zzaeb r24) {
        int r2 = r21.zzd();
        long r3 = r21.zzu();
        long r5 = r3 >>> 16;
        if (r5 == r23) goto L6;
        return false;
    L6:
        if ((r5 & 1) != 1) goto L8;
        boolean r6 = true;
    L9:
        long r11 = r3 >> 12;
        long r13 = r3 >> 8;
        long r15 = r3 >> 4;
        long r17 = r3 >> 1;
        long r4 = r3 & 1;
        int r10 = (int) (r15 & 15);
        if (r10 > 7) goto L15;
        if (r10 == (r22.zzg - 1)) goto L18;
        return false;
    L18:
        int r12 = (int) (r17 & 7);
        if (r12 == 0) goto L24;
        if (r12 == r22.zzi) goto L24;
        return false;
    L24:
        if (r4 != 1) goto L26;
        return false;
    L26:
        if (zzd(r21, r22, r6, r24) == false) goto L59;
        int r7 = zza(r21, (int) (r11 & 15));
        if (r7 != (-1)) goto L30;
        return false;
    L30:
        if (r7 > r22.zzb) goto L61;
        int r8 = r22.zze;
        int r9 = (int) (r13 & 15);
        if (r9 == 0) goto L50;
        if (r9 <= 11) goto L37;
        if (r9 != 12) goto L44;
        if ((r21.zzm() * 1000) == r8) goto L50;
        return false;
    L44:
        if (r9 > 14) goto L63;
        int r14 = r21.zzq();
        if (r9 != 14) goto L48;
        r14 = r14 * 10;
    L48:
        if (r14 == r8) goto L50;
        return false;
    L63:
        return false;
    L37:
        if (r9 == r22.zzf) goto L50;
        return false;
    L50:
        if (r21.zzm() != zzgd.zzf(r21.zzM(), r2, r21.zzd() - 1, 0)) goto L65;
        return true;
    L65:
        return false;
    L61:
        return false;
    L59:
        return false;
    L15:
        if (r10 <= 10) goto L17;
        return false;
    L17:
        if (r22.zzg == 2) goto L18;
        return false;
    L8:
        r6 = false;
        goto L9
    }

    private static boolean zzd(zzfu r2, zzaeg r3, boolean r4, zzaeb r5) {
        long r0 = r2.zzw();     // Catch: NumberFormatException -> L8
        if (r4 == true) goto L6;
        r0 = r0 * ((long) r3.zzb);
    L6:
        r5.zza = r0;
        return true;
    L8:
        return false;
    }
}
