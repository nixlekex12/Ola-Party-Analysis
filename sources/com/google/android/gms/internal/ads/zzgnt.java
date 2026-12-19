package com.google.android.gms.internal.ads;

import com.inmobi.commons.core.configs.AdConfig;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public final class zzgnt {
    public static byte[] zza(byte[] r72, byte[] r73) {
        long r3 = zzb(r72, 0, 0);
        long r7 = zzb(r72, 3, 2) & 67108611;
        long r11 = zzb(r72, 6, 4) & 67092735;
        long r14 = zzb(r72, 9, 6) & 66076671;
        long r18 = zzb(r72, 12, 8) & 1048575;
        int r9 = 17;
        byte[] r13 = new byte[17];
        long r22 = 0;
        long r24 = 0;
        long r26 = 0;
        long r28 = 0;
        long r30 = 0;
        int r10 = 0;
    L3:
        int r5 = r73.length;
        if (r10 >= r5) goto L9;
        int r6 = Math.min(16, r5 - r10);
        System.arraycopy(r73, r10, r13, 0, r6);
        r13[r6] = 1;
        if (r6 == 16) goto L8;
        Arrays.fill(r13, r6 + 1, r9, (byte) 0);
    L8:
        long r37 = r18 * 5;
        long r39 = r14 * 5;
        long r41 = r11 * 5;
        long r31 = r30 + zzb(r13, 0, 0);
        long r25 = r24 + zzb(r13, 3, 2);
        long r23 = r22 + zzb(r13, 6, 4);
        long r27 = r26 + zzb(r13, 9, 6);
        long r29 = r28 + (zzb(r13, 12, 8) | ((long) (r13[16] << 24)));
        long r48 = r25 * r3;
        long r52 = r25 * r7;
        long r54 = r23 * r3;
        long r58 = r25 * r11;
        long r60 = r23 * r7;
        long r62 = r27 * r3;
        long r64 = r25 * r14;
        long r68 = r27 * r7;
        long r70 = r29 * r3;
        long r8 = ((((r31 * r3) + (r25 * r37)) + (r23 * r39)) + (r27 * r41)) + ((r7 * 5) * r29);
        long r210 = r8 >> 26;
        long r46 = (((((r31 * r7) + r48) + (r23 * r37)) + (r27 * r39)) + (r41 * r29)) + r210;
        long r50 = (((((r31 * r11) + r52) + r54) + (r27 * r37)) + (r39 * r29)) + (r46 >> 26);
        long r56 = (((((r31 * r14) + r58) + r60) + r62) + (r29 * r37)) + (r50 >> 26);
        long r32 = (((((r31 * r18) + r64) + (r23 * r11)) + r68) + r70) + (r56 >> 26);
        long r12 = (r8 & 67108863) + ((r32 >> 26) * 5);
        r24 = (r46 & 67108863) + (r12 >> 26);
        r10 = r10 + 16;
        r22 = r50 & 67108863;
        r26 = r56 & 67108863;
        r28 = r32 & 67108863;
        r9 = 17;
        r30 = r12 & 67108863;
        goto L3
    L9:
        long r211 = r22 + (r24 >> 26);
        long r15 = r211 & 67108863;
        long r212 = r26 + (r211 >> 26);
        long r16 = r212 & 67108863;
        long r213 = r28 + (r212 >> 26);
        long r17 = r213 & 67108863;
        long r33 = r30 + ((r213 >> 26) * 5);
        long r19 = r33 & 67108863;
        long r34 = r19 + 5;
        long r20 = (r24 & 67108863) + (r33 >> 26);
        long r110 = r20 + (r34 >> 26);
        long r4 = (r110 >> 26) + r15;
        long r214 = r16 + (r4 >> 26);
        long r215 = (r17 + (r214 >> 26)) - 67108864;
        long r2 = r215 >> 63;
        long r21 = ~r2;
        long r35 = (r20 & r2) | ((r110 & 67108863) & r21);
        long r36 = (r15 & r2) | ((r4 & 67108863) & r21);
        long r111 = (r16 & r2) | ((r214 & 67108863) & r21);
        long r112 = (r17 & r2) | (r215 & r21);
        long r38 = ((((r2 & r19) | ((r34 & 67108863) & r21)) | (r35 << 26)) & 4294967295L) + zzc(r72, 16);
        long r40 = (((r35 >> 6) | (r36 << 20)) & 4294967295L) + zzc(r72, 20);
        long r42 = (((r36 >> 12) | (r111 << 14)) & 4294967295L) + zzc(r72, 24);
        long r113 = (((r111 >> 18) | (r112 << 8)) & 4294967295L) + zzc(r72, 28);
        byte[] r0 = new byte[16];
        zzd(r0, r38 & 4294967295L, 0);
        long r43 = r40 + (r38 >> 32);
        zzd(r0, r43 & 4294967295L, 4);
        long r44 = r42 + (r43 >> 32);
        zzd(r0, r44 & 4294967295L, 8);
        zzd(r0, (r113 + (r44 >> 32)) & 4294967295L, 12);
        return r0;
    }

    private static long zzb(byte[] r2, int r3, int r4) {
        return (zzc(r2, r3) >> r4) & 67108863;
    }

    private static long zzc(byte[] r3, int r4) {
        int r0 = r3[r4] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        int r1 = r3[r4 + 1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        int r2 = r3[r4 + 2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        int r5 = r3[r4 + 3] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        int r6 = r5 << 24;
        return ((long) (r6 | (((r1 << 8) | r0) | (r2 << 16)))) & 4294967295L;
    }

    private static void zzd(byte[] r4, long r5, int r7) {
        int r0 = 0;
    L4:
        if (r0 >= 4) goto L6;
        r4[r7 + r0] = (byte) (255 & r5);
        r5 = r5 >> 8;
        r0 = r0 + 1;
        goto L4
    }
}
