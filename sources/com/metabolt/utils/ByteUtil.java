package com.metabolt.utils;

import com.inmobi.commons.core.configs.AdConfig;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes4.dex */
public class ByteUtil {
    public ByteUtil() {
    }

    public static String bin2hex(byte[] r1) {
        return bin2hex(r1, r1.length);
    }

    public static String bin2hex(byte[] r6, int r7) {
        if (r6 != null) goto L5;
        r7 = 0;
    L5:
        String r1 = null;
        int r2 = 0;
    L6:
        if (r2 >= r7) goto L12;
        if (r1 == null) goto L10;
        r1 = r1 + String.format("%02x ", new Object[]{Byte.valueOf(r6[r2])});
    L11:
        r2 = r2 + 1;
        goto L6
    L10:
        r1 = String.format("%02x ", new Object[]{Byte.valueOf(r6[r2])});
        goto L11
    L12:
        return r1;
    }

    public static byte[] floatToFourBytes(float r3) {
        int r4 = Float.floatToIntBits(r3);
        return new byte[]{(byte) (r4 >> 24), (byte) (r4 >> 16), (byte) (r4 >> 8), (byte) r4};
    }

    public static float fourBytesToFloat(byte[] r2, int r3) {
        int r0 = ((r2[r3] << 24) | ((r2[r3 + 1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 16)) | ((r2[r3 + 2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8);
        return Float.intBitsToFloat((r2[r3 + 3] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) | r0);
    }

    public static void fourBytesToFloat(ByteBuffer r3, int r4, float r5) {
        int r6 = Float.floatToIntBits(r5);
        byte[] r0 = r3.array();
        r0[r4] = (byte) (r6 >> 24);
        r0[r4 + 1] = (byte) (r6 >> 16);
        r0[r4 + 2] = (byte) (r6 >> 8);
        r0[r4 + 3] = (byte) r6;
        r3.position(r3.position() + 4);
    }

    public static byte[] integerToTwoBytes(int r3) {
        return new byte[]{(byte) ((r3 >>> 8) & 255), (byte) (r3 & 255)};
    }

    public static int twoBytesToInt(byte[] r2, int r3) {
        int r0 = (r2[r3] << 8) & 65280;
        return (r2[r3 + 1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) | r0;
    }
}
