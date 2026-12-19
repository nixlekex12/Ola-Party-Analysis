package com.huawei.hms.common.util;

import android.util.Base64;
import com.huawei.hms.support.log.HMSLog;

/* JADX INFO: loaded from: classes4.dex */
public final class Base64Utils {
    private static final int FLAG_DEFAULT = 0;
    private static final int FLAG_URL = 10;
    private static final int FLAG_URL_NOPADDING = 11;
    private static final String TAG = "Base64Utils";

    public Base64Utils() {
    }

    public static byte[] decode(String r3) {
        byte[] r1 = new byte[0];
        if (r3 != null) goto L9;
    L8:
        return r1;
    L9:
        return Base64.decode(r3, 0);
    L6:
        e = move-exception;
        HMSLog.e(TAG, "decode failed : " + e.getMessage());
        goto L8
    }

    public static byte[] decodeUrlSafe(String r3) {
        byte[] r0 = new byte[0];
        if (r3 != null) goto L10;
    L9:
        return r0;
    L10:
        return Base64.decode(r3, 10);
    L7:
        e = move-exception;
        HMSLog.e(TAG, "decodeUrlSafe failed : " + e.getMessage());
        goto L9
    }

    public static byte[] decodeUrlSafeNoPadding(String r3) {
        byte[] r0 = new byte[0];
        if (r3 != null) goto L10;
    L9:
        return r0;
    L10:
        return Base64.decode(r3, 11);
    L7:
        e = move-exception;
        HMSLog.e(TAG, "decodeUrlSafeNoPadding failed : " + e.getMessage());
        goto L9
    }

    public static String encode(byte[] r1) {
        if (r1 != null) goto L4;
        return null;
    L4:
        return Base64.encodeToString(r1, 0);
    }

    public static String encodeUrlSafe(byte[] r1) {
        if (r1 != null) goto L4;
        return null;
    L4:
        return Base64.encodeToString(r1, 10);
    }

    public static String encodeUrlSafeNoPadding(byte[] r1) {
        if (r1 != null) goto L4;
        return null;
    L4:
        return Base64.encodeToString(r1, 11);
    }
}
