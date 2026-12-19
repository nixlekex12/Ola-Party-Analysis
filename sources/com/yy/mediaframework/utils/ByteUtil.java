package com.yy.mediaframework.utils;

import com.inmobi.commons.core.configs.AdConfig;
import java.nio.FloatBuffer;

/* JADX INFO: loaded from: classes9.dex */
public class ByteUtil {
    public ByteUtil() {
    }

    public static String FloatBuffer2String(FloatBuffer r4) {
        if (r4 != null) goto L5;
        return "";
    L5:
        StringBuilder r0 = new StringBuilder("buffer to string");
        int r1 = 0;
    L7:
        if (r1 >= r4.capacity()) goto L9;
        r0.append(r4.get(r1) + "::");
        r1 = r1 + 1;
        goto L7
    L9:
        r4.rewind();
        return r0.toString();
    }

    public static String byte2hex(byte[] r5) {
        String r0 = "";
        if (r5 != null) goto L5;
    L15:
        YMFLog.info(null, "[Util    ]", "invalid buffer");
        return "";
    L5:
        if (r5.length <= 0) goto L15;
        int r1 = 0;
    L9:
        if (r1 >= r5.length) goto L14;
        String r2 = Integer.toHexString(r5[r1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED);
        if (r2.length() != 1) goto L13;
        r2 = "0" + r2;
    L13:
        r0 = r0 + " " + r2;
        r1 = r1 + 1;
        goto L9
    L14:
        return r0;
    }

    public static String convertFloatBuffer2String(FloatBuffer r3) {
        if (r3 != null) goto L5;
        return "";
    L5:
        StringBuilder r0 = new StringBuilder("Buffer::");
        int r1 = 0;
    L7:
        if (r1 >= r3.capacity()) goto L9;
        r0.append(r3.get(r1));
        r0.append("  ");
        r1 = r1 + 1;
        goto L7
    L9:
        r3.rewind();
        return r0.toString();
    }
}
