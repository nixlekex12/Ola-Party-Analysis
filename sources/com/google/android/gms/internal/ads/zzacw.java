package com.google.android.gms.internal.ads;

import com.facebook.ads.AdError;

/* JADX INFO: loaded from: classes3.dex */
public final class zzacw {
    public static final /* synthetic */ int zza = 0;
    private static final int[] zzb = null;

    static {
        zzb = new int[]{AdError.CACHE_ERROR_CODE, AdError.SERVER_ERROR_CODE, 1920, 1601, 1600, 1001, 1000, 960, 800, 800, 480, 400, 400, 2048};
    }

    public static zzacv zza(zzft r11) {
        int r1 = r11.zzd(16);
        int r0 = r11.zzd(16);
        if (r0 != 65535) goto L5;
        r0 = r11.zzd(24);
        int r3 = 7;
    L6:
        int r2 = r0 + r3;
        if (r1 != 44097) goto L9;
        r2 = r2 + 2;
    L9:
        int r7 = r2;
        int r4 = r11.zzd(2);
        if (r4 != 3) goto L16;
        int r5 = 0;
    L12:
        int r6 = r5 + r11.zzd(2);
        if (r11.zzo() == false) goto L14;
        r5 = (r6 + 1) << 2;
        goto L12
    L14:
        r4 = r6 + 3;
    L16:
        int r8 = r11.zzd(10);
        if (r11.zzo() == false) goto L22;
        if (r11.zzd(3) <= 0) goto L22;
        r11.zzm(2);
    L22:
        if (true == r11.zzo()) goto L24;
        int r9 = 44100;
    L25:
        int r12 = r11.zzd(4);
        if (r9 == 44100) goto L28;
    L30:
        if (r9 == 48000) goto L32;
    L52:
        int r10 = 0;
    L54:
        return new zzacv(r4, 2, r9, r7, r10, null);
    L32:
        if (r12 >= 14) goto L52;
        int r13 = zzb[r12];
        int r14 = r8 % 5;
        if (r14 != 1) goto L36;
    L47:
        if (r12 == 3) goto L51;
        if (r12 == 8) goto L51;
    L50:
        r10 = r13;
    L51:
        r13 = r13 + 1;
        goto L50
    L36:
        if (r14 == 2) goto L44;
        if (r14 == 3) goto L47;
        if (r14 != 4) goto L50;
        if (r12 == 3) goto L51;
        if (r12 == 8) goto L51;
        if (r12 != 11) goto L50;
    L44:
        if (r12 == 8) goto L51;
        if (r12 != 11) goto L50;
    L28:
        if (r12 != 13) goto L30;
        r10 = zzb[13];
        goto L54
    L24:
        r9 = 48000;
        goto L25
    L5:
        r3 = 4;
        goto L6
    }

    public static void zzb(int r2, zzfu r3) {
        r3.zzH(7);
        byte[] r4 = r3.zzM();
        r4[0] = -84;
        r4[1] = 64;
        r4[2] = -1;
        r4[3] = -1;
        r4[4] = (byte) ((r2 >> 16) & 255);
        r4[5] = (byte) ((r2 >> 8) & 255);
        r4[6] = (byte) (r2 & 255);
    }
}
