package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
public final class zzapq {
    public static int zza(byte[] r2, int r3, int r4) {
    L2:
        if (r3 >= r4) goto L6;
        if (r2[r3] == 71) goto L6;
        r3 = r3 + 1;
    L6:
        return r3;
    }

    public static long zzb(zzfu r11, int r12, int r13) {
        r11.zzK(r12);
        if (r11.zzb() < 5) goto L26;
        int r14 = r11.zzg();
        if ((8388608 & r14) == 0) goto L8;
        return -9223372036854775807L;
    L8:
        if (((r14 >> 8) & 8191) == r13) goto L10;
        return -9223372036854775807L;
    L10:
        if ((r14 & 32) != 0) goto L12;
        return -9223372036854775807L;
    L12:
        if (r11.zzm() >= 7) goto L14;
        return -9223372036854775807L;
    L14:
        if (r11.zzb() >= 7) goto L16;
        return -9223372036854775807L;
    L16:
        if ((r11.zzm() & 16) != 16) goto L25;
        byte[] r0 = new byte[6];
        r11.zzG(r0, 0, 6);
        long r15 = r0[0];
        long r1 = r0[1];
        long r3 = r0[2];
        long r5 = r0[3];
        long r4 = r5 & 255;
        return (((((r15 & 255) << 25) | ((r1 & 255) << 17)) | ((r3 & 255) << 9)) | (r4 + r4)) | ((((long) r0[4]) & 255) >> 7);
    L25:
        return -9223372036854775807L;
    L26:
        return -9223372036854775807L;
    }
}
