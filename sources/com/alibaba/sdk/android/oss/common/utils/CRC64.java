package com.alibaba.sdk.android.oss.common.utils;

import com.inmobi.commons.core.configs.AdConfig;
import java.lang.reflect.Array;
import java.util.zip.Checksum;

/* JADX INFO: loaded from: classes.dex */
public class CRC64 implements Checksum {
    private static final long[][] table = null;
    private long value;

    static {
        table = (long[][]) Array.newInstance(Long.TYPE, new int[]{8, 256});
        int r1 = 0;
    L4:
        if (r1 >= 256) goto L12;
        long r5 = r1;
        int r2 = 0;
    L6:
        if (r2 >= 8) goto L11;
        long r9 = r5 & 1;
        r5 = r5 >>> 1;
        if (r9 != 1) goto L10;
        r5 = r5 ^ (-3932672073523589310L);
    L10:
        r2 = r2 + 1;
        goto L6
    L11:
        table[0][r1] = r5;
        r1 = r1 + 1;
        goto L4
    L12:
        int r3 = 0;
    L13:
        if (r3 >= 256) goto L18;
        long r6 = table[0][r3];
        int r7 = 1;
    L15:
        if (r7 >= 8) goto L17;
        long[][] r8 = table;
        r6 = (r6 >>> 8) ^ r8[0][(int) (255 & r6)];
        r8[r7][r3] = r6;
        r7 = r7 + 1;
        goto L15
    L17:
        r3 = r3 + 1;
        goto L13
    }

    public CRC64() {
    }

    public static long combine(long r14, long r16, long r18) {
        if (r18 != 0) goto L5;
        return r14;
    L5:
        long[] r3 = new long[64];
        long[] r4 = new long[64];
        r4[0] = -3932672073523589310L;
        long r9 = 1;
        int r8 = 1;
    L6:
        if (r8 >= 64) goto L8;
        r4[r8] = r9;
        r9 = r9 << 1;
        r8 = r8 + 1;
        goto L6
    L8:
        gf2MatrixSquare(r3, r4);
        gf2MatrixSquare(r4, r3);
        long r10 = r14;
        long r11 = r18;
    L9:
        gf2MatrixSquare(r3, r4);
        if ((r11 & 1) != 1) goto L12;
        r10 = gf2MatrixTimes(r3, r10);
    L12:
        long r12 = r11 >>> 1;
        if (r12 == 0) goto L21;
        gf2MatrixSquare(r4, r3);
        if ((r12 & 1) != 1) goto L18;
        r10 = gf2MatrixTimes(r4, r10);
    L18:
        r11 = r12 >>> 1;
        if (r11 != 0) goto L9;
    L21:
        return r10 ^ r16;
    }

    private static void gf2MatrixSquare(long[] r3, long[] r4) {
        int r0 = 0;
    L4:
        if (r0 >= 64) goto L6;
        r3[r0] = gf2MatrixTimes(r4, r4[r0]);
        r0 = r0 + 1;
        goto L4
    }

    private static long gf2MatrixTimes(long[] r10, long r11) {
        int r2 = 0;
        long r3 = 0;
    L4:
        if (r11 == 0) goto L9;
        if ((r11 & 1) != 1) goto L8;
        r3 = r3 ^ r10[r2];
    L8:
        r11 = r11 >>> 1;
        r2 = r2 + 1;
        goto L4
    L9:
        return r3;
    }

    @Override // java.util.zip.Checksum
    public long getValue() {
        return this.value;
    }

    @Override // java.util.zip.Checksum
    public void reset() {
        this.value = 0;
    }

    @Override // java.util.zip.Checksum
    public void update(int r4) {
        update(new byte[]{(byte) (r4 & 255)}, 1);
    }

    public void update(byte[] r2, int r3) {
        update(r2, 0, r3);
    }

    @Override // java.util.zip.Checksum
    public void update(byte[] r17, int r18, int r19) {
        this.value = ~this.value;
        int r1 = r18;
        int r2 = r19;
    L4:
        if (r2 < 8) goto L6;
        long[][] r8 = table;
        long[] r9 = r8[7];
        long r10 = this.value;
        this.value = ((((((r8[6][(int) ((r17[r1 + 1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) ^ ((r10 >>> 8) & 255))] ^ r9[(int) ((r10 & 255) ^ ((long) (r17[r1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED)))]) ^ r8[5][(int) (((r10 >>> 16) & 255) ^ ((long) (r17[r1 + 2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED)))]) ^ r8[4][(int) (((r10 >>> 24) & 255) ^ ((long) (r17[r1 + 3] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED)))]) ^ r8[3][(int) (((r10 >>> 32) & 255) ^ ((long) (r17[r1 + 4] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED)))]) ^ r8[2][(int) (((r10 >>> 40) & 255) ^ ((long) (r17[r1 + 5] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED)))]) ^ r8[1][(int) ((255 & (r10 >>> 48)) ^ ((long) (r17[r1 + 6] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED)))]) ^ r8[0][(int) ((r10 >>> 56) ^ ((long) (r17[r1 + 7] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED)))];
        r1 = r1 + 8;
        r2 = r2 - 8;
    L6:
        if (r2 <= 0) goto L8;
        long[] r3 = table[0];
        long r11 = this.value;
        this.value = (r11 >>> 8) ^ r3[(int) ((((long) r17[r1]) ^ r11) & 255)];
        r1 = r1 + 1;
        r2 = r2 - 1;
        goto L6
    L8:
        this.value = ~this.value;
    }
}
