package com.yy.hiidostatis.inner.util;

import com.inmobi.commons.core.configs.AdConfig;

/* JADX INFO: loaded from: classes5.dex */
public class f {
    public static byte[] a(int r3) {
        return new byte[]{(byte) (r3 & 255), (byte) ((65280 & r3) >> 8), (byte) ((16711680 & r3) >> 16), (byte) ((r3 & (-16777216)) >> 24)};
    }

    public static byte[] b(long r6) {
        return new byte[]{(byte) (r6 & 255), (byte) ((r6 >> 8) & 255), (byte) ((r6 >> 16) & 255), (byte) ((r6 >> 24) & 255), (byte) ((r6 >> 32) & 255), (byte) ((r6 >> 40) & 255), (byte) ((r6 >> 48) & 255), (byte) ((r6 >> 56) & 255)};
    }

    public static int c(byte[] r3, int r4) {
        int r0 = ((r3[r4 + 0] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) | ((r3[r4 + 1] << 8) & 65280)) | ((r3[r4 + 2] << 16) & 16711680);
        return ((r3[r4 + 3] << 24) & (-16777216)) | r0;
    }

    public static long d(byte[] r6, int r7) {
        long r0 = ((((((((long) r6[r7 + 0]) & 255) | ((((long) r6[r7 + 1]) << 8) & 65280)) | ((((long) r6[r7 + 2]) << 16) & 16711680)) | ((((long) r6[r7 + 3]) << 24) & 4278190080L)) | ((((long) r6[r7 + 4]) << 32) & 1095216660480L)) | ((((long) r6[r7 + 5]) << 40) & 280375465082880L)) | ((((long) r6[r7 + 6]) << 48) & 71776119061217280L);
        return ((((long) r6[r7 + 7]) << 56) & (-72057594037927936L)) | r0;
    }
}
