package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
final class zzako {
    private static final int[] zza = null;

    static {
        zza = new int[]{1769172845, 1769172786, 1769172787, 1769172788, 1769172789, 1769172790, 1769172793, 1635148593, 1752589105, 1751479857, 1635135537, 1836069937, 1836069938, 862401121, 862401122, 862417462, 862417718, 862414134, 862414646, 1295275552, 1295270176, 1714714144, 1801741417, 1295275600, 1903435808, 1297305174, 1684175153, 1769172332, 1885955686};
    }

    @Nullable
    public static zzaex zza(zzadv r2) throws IOException {
        return zzc(r2, true, false);
    }

    @Nullable
    public static zzaex zzb(zzadv r1, boolean r2) throws IOException {
        return zzc(r1, false, r2);
    }

    @Nullable
    private static zzaex zzc(zzadv r22, boolean r23, boolean r24) throws IOException {
        long r2 = r22.zzd();
        long r4 = -1;
        long r6 = 4096;
        if (r2 != (-1)) goto L5;
    L8:
        zzfu r9 = new zzfu(64);
        int r7 = (int) r6;
        int r8 = 0;
        int r10 = 0;
        boolean r11 = false;
    L10:
        if (r10 >= r7) goto L74;
        r9.zzH(8);
        if (r22.zzm(r9.zzM(), r8, 8, true) == false) goto L75;
        long r15 = r9.zzu();
        int r12 = r9.zzg();
        int r13 = 16;
        if (r15 != 1) goto L18;
        r22.zzh(r9.zzM(), 8, 8);
        r9.zzJ(16);
        long r5 = r9.zzt();
    L23:
        long r14 = r13;
        if (r5 < r14) goto L26;
        r10 = r10 + r13;
        if (r12 != 1836019574) goto L36;
        r7 = r7 + ((int) r5);
        if (r2 == (-1)) goto L34;
        if (r7 <= r2) goto L34;
        r7 = (int) r2;
    L34:
        r4 = -1;
        r8 = 0;
        goto L10
    L36:
        if (r12 == 1836019558) goto L72;
        if (r12 == 1836475768) goto L72;
        if (r12 != 1835295092) goto L43;
        boolean r16 = false;
    L44:
        r11 = r11 | (!r16);
        long r17 = r2;
        if (((((long) r10) + r5) - r14) >= r7) goto L74;
        int r3 = (int) (r5 - r14);
        r10 = r10 + r3;
        if (r12 != 1718909296) goto L69;
        if (r3 < 8) goto L52;
        r9.zzH(r3);
        r22.zzh(r9.zzM(), 0, r3);
        int r18 = r9.zzg();
        boolean r19 = zzd(r18, r24) | r11;
        r9.zzL(4);
        int r110 = r9.zzb() / 4;
        if (r19 == true) goto L63;
        if (r110 <= 0) goto L63;
        int[] r111 = new int[r110];
        int r20 = 0;
    L57:
        if (r20 >= r110) goto L62;
        int r112 = r9.zzg();
        r111[r20] = r112;
        if (zzd(r112, r24) == true) goto L60;
        r20 = r20 + 1;
        goto L57
    L60:
        boolean r113 = true;
    L64:
        if (r113 == false) goto L67;
        r11 = r113;
    L71:
        r2 = r17;
        goto L34
    L67:
        return new zzakt(r18, r111);
    L62:
        r113 = r19;
    L63:
        r113 = r19;
        r111 = null;
        goto L64
    L52:
        return new zzajx(1718909296, r3, 8);
    L69:
        if (r3 == 0) goto L71;
        r22.zzg(r3);
        goto L71
    L43:
        r16 = true;
    L72:
        r8 = 1;
        goto L75
    L26:
        return new zzajx(r12, r5, r13);
    L18:
        if (r15 != 0) goto L22;
        long r114 = r22.zzd();
        if (r114 == r4) goto L22;
        r15 = (r114 - r22.zze()) + 8;
    L22:
        r5 = r15;
        r13 = 8;
    L75:
        if (r11 == true) goto L79;
        return zzakk.zza;
    L79:
        if (r23 == r8) goto L84;
        if (r8 == 0) goto L83;
        return zzake.zza;
    L83:
        return zzake.zzb;
    L84:
        return null;
    L74:
        r8 = 0;
        goto L75
    L5:
        if (r2 > 4096) goto L8;
        r6 = r2;
        goto L8
    }

    private static boolean zzd(int r4, boolean r5) {
        if ((r4 >>> 8) != 3368816) goto L6;
        return true;
    L6:
        if (r4 != 1751476579) goto L10;
        if (r5 == true) goto L9;
        r4 = 1751476579;
        goto L10
    L9:
        return true;
    L10:
        int[] r6 = zza;
        int r2 = 0;
    L12:
        if (r2 >= 29) goto L17;
        if (r6[r2] == r4) goto L15;
        r2 = r2 + 1;
        goto L12
    L15:
        return true;
    L17:
        return false;
    }
}
