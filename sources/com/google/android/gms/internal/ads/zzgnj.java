package com.google.android.gms.internal.ads;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.IntBuffer;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
final class zzgnj {
    private static final int[] zza = null;

    static {
        zza = zze(new byte[]{101, 120, 112, 97, 110, 100, 32, 51, 50, 45, 98, 121, 116, 101, 32, 107});
    }

    static void zza(int[] r2, int r3, int r4, int r5, int r6) {
        int r0 = r2[r3] + r2[r4];
        r2[r3] = r0;
        int r1 = r0 ^ r2[r6];
        int r7 = r1 << 16;
        int r8 = (r1 >>> (-16)) | r7;
        r2[r6] = r8;
        int r9 = r2[r5] + r8;
        r2[r5] = r9;
        int r10 = r2[r4] ^ r9;
        int r11 = r10 << 12;
        int r12 = (r10 >>> (-12)) | r11;
        r2[r4] = r12;
        int r13 = r2[r3] + r12;
        r2[r3] = r13;
        int r14 = r2[r6] ^ r13;
        int r15 = r14 << 8;
        int r16 = (r14 >>> (-8)) | r15;
        r2[r6] = r16;
        int r17 = r2[r5] + r16;
        r2[r5] = r17;
        int r18 = r2[r4] ^ r17;
        int r19 = r18 << 7;
        r2[r4] = (r18 >>> (-7)) | r19;
    }

    static void zzb(int[] r3, int[] r4) {
        int[] r0 = zza;
        System.arraycopy(r0, 0, r3, 0, r0.length);
        System.arraycopy(r4, 0, r3, r0.length, 8);
    }

    static void zzc(int[] r16) {
        int r2 = 0;
    L4:
        if (r2 >= 10) goto L6;
        zza(r16, 0, 4, 8, 12);
        zza(r16, 1, 5, 9, 13);
        zza(r16, 2, 6, 10, 14);
        zza(r16, 3, 7, 11, 15);
        zza(r16, 0, 5, 10, 15);
        zza(r16, 1, 6, 11, 12);
        zza(r16, 2, 7, 8, 13);
        zza(r16, 3, 4, 9, 14);
        r2 = r2 + 1;
        goto L4
    }

    static int[] zzd(int[] r4, int[] r5) {
        int[] r0 = new int[16];
        zzb(r0, r4);
        r0[12] = r5[0];
        r0[13] = r5[1];
        r0[14] = r5[2];
        r0[15] = r5[3];
        zzc(r0);
        r0[4] = r0[12];
        r0[5] = r0[13];
        r0[6] = r0[14];
        r0[7] = r0[15];
        return Arrays.copyOf(r0, 8);
    }

    static int[] zze(byte[] r1) {
        if ((r1.length & 3) != 0) goto L7;
        IntBuffer r2 = ByteBuffer.wrap(r1).order(ByteOrder.LITTLE_ENDIAN).asIntBuffer();
        int[] r0 = new int[r2.remaining()];
        r2.get(r0);
        return r0;
    L7:
        throw new IllegalArgumentException("invalid input length");
    }
}
