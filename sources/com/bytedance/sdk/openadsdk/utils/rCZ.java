package com.bytedance.sdk.openadsdk.utils;

import com.inmobi.commons.core.configs.AdConfig;
import java.security.SecureRandom;
import java.util.UUID;
import okio.Utf8;

/* JADX INFO: loaded from: classes2.dex */
public class rCZ {
    private static final ThreadLocal<SecureRandom> pvs = null;

    static {
        pvs = new ThreadLocal();
    }

    public static String pvs() {
        byte[] r1 = new byte[16];
        ThreadLocal<SecureRandom> r2 = pvs;
        SecureRandom r3 = r2.get();
        if (r3 != null) goto L5;
        r3 = new SecureRandom();
        r2.set(r3);
    L5:
        r3.nextBytes(r1);
        byte r4 = (byte) (r1[6] & 15);
        r1[6] = r4;
        r1[6] = (byte) (r4 | 64);
        byte r5 = (byte) (r1[8] & Utf8.REPLACEMENT_BYTE);
        r1[8] = r5;
        r1[8] = (byte) (r5 | 128);
        int r6 = 0;
        long r7 = 0;
        long r8 = 0;
    L6:
        if (r6 >= 8) goto L8;
        r8 = (r8 << 8) | ((long) (r1[r6] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED));
        r6 = r6 + 1;
        goto L6
    L8:
        int r9 = 8;
    L9:
        if (r9 >= 16) goto L12;
        r7 = (r7 << 8) | ((long) (r1[r9] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED));
        r9 = r9 + 1;
        goto L9
    L12:
        return new UUID(r8, r7).toString();
    }
}
