package com.heytap.mcssdk.utils;

import android.text.TextUtils;
import com.inmobi.commons.core.configs.AdConfig;
import java.nio.charset.Charset;
import java.util.Locale;

/* JADX INFO: loaded from: classes3.dex */
public class CryptoUtil {
    public CryptoUtil() {
    }

    public static String desDecrypt(String r2) {
        if (TextUtils.isEmpty(r2) == false) goto L10;
    L8:
        return "";
    L10:
        return DESUtil.decrypt(r2, getDesKey());
    L6:
        e = move-exception;
        LogUtil.e("desDecrypt-" + e.getMessage());
        goto L8
    }

    public static String desEncrypt(String r2) {
        if (TextUtils.isEmpty(r2) == false) goto L10;
    L8:
        return "";
    L10:
        return DESUtil.encrypt(r2, getDesKey());
    L6:
        e = move-exception;
        LogUtil.e("desEncrypt-" + e.getMessage());
        goto L8
    }

    private static String getDesKey() {
        byte[] r0 = swapBytes(getUTF8Bytes("com.nearme.mcs"));
        if (r0 != null) goto L7;
        return "";
    L7:
        return new String(r0, Charset.forName("UTF-8"));
    }

    public static byte[] getUTF8Bytes(String r2) {
        if (r2 == null) goto L5;
        return r2.getBytes("UTF-8");
    L9:
        return new byte[0];
    L5:
        return new byte[0];
    }

    public static String parseByte2HexStr(byte[] r6) {
        StringBuilder r0 = new StringBuilder();
        int r1 = r6.length;
        int r2 = 0;
    L3:
        if (r2 >= r1) goto L9;
        String r3 = Integer.toHexString(r6[r2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED);
        if (r3.length() != 1) goto L7;
        r3 = "0" + r3;
    L7:
        r0.append(r3.toUpperCase(Locale.getDefault()));
        r2 = r2 + 1;
        goto L3
    L9:
        return r0.toString();
    }

    public static byte[] parseHexStr2Byte(String r6) {
        if (r6.length() > 0) goto L6;
        return null;
    L6:
        byte[] r0 = new byte[r6.length() / 2];
        int r1 = 0;
    L8:
        if (r1 >= (r6.length() / 2)) goto L10;
        int r2 = r1 * 2;
        int r3 = r2 + 1;
        int r4 = Integer.parseInt(r6.substring(r2, r3), 16);
        int r5 = r4 * 16;
        r0[r1] = (byte) (r5 + Integer.parseInt(r6.substring(r3, r2 + 2), 16));
        r1 = r1 + 1;
        goto L8
    L10:
        return r0;
    }

    public static byte[] swapBytes(byte[] r5) {
        if ((r5.length % 2) != 0) goto L5;
        int r0 = r5.length;
    L6:
        int r1 = 0;
    L7:
        if (r1 >= r0) goto L9;
        byte r2 = r5[r1];
        int r3 = r1 + 1;
        r5[r1] = r5[r3];
        r5[r3] = r2;
        r1 = r1 + 2;
        goto L7
    L9:
        return r5;
    L5:
        r0 = r5.length - 1;
        goto L6
    }
}
