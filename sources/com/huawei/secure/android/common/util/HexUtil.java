package com.huawei.secure.android.common.util;

import android.text.TextUtils;
import android.util.Log;
import com.inmobi.commons.core.configs.AdConfig;
import java.io.UnsupportedEncodingException;
import java.util.Locale;

/* JADX INFO: loaded from: classes4.dex */
public final class HexUtil {
    private HexUtil() {
    }

    public static String byteArray2HexStr(String r4) {
        if (TextUtils.isEmpty(r4) == false) goto L13;
        return "";
    L13:
    L15:
        return byteArray2HexStr(r4.getBytes("UTF-8"));
    L9:
        e = e;
        StringBuilder r1 = new StringBuilder();
        String r3 = "byte array 2 hex string UnsupportedEncodingException : ";
    L11:
        r1.append(r3);
        r1.append(e.getMessage());
        Log.e("HexUtil", r1.toString());
        return "";
    L7:
        e = e;
        r1 = new StringBuilder();
        r3 = "byte array 2 hex string exception : ";
        goto L11
    }

    public static String byteArray2HexStr(byte[] r5) {
        if (r5 != null) goto L4;
        return "";
    L4:
        if (r5.length == 0) goto L20;
        StringBuilder r0 = new StringBuilder();
        int r1 = 0;
    L8:
        if (r1 >= r5.length) goto L14;
        String r2 = Integer.toHexString(r5[r1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED);
        if (r2.length() != 1) goto L12;
        r0.append('0');
    L12:
        r0.append(r2);
        r1 = r1 + 1;
        goto L8
    L14:
        return r0.toString();
    L20:
        return "";
    }

    public static byte[] hexStr2ByteArray(String r13) {
        if (TextUtils.isEmpty(r13) == true) goto L5;
        String r14 = r13.toUpperCase(Locale.ENGLISH);
        int r3 = r14.length() / 2;
        byte[] r5 = new byte[r3];
        byte[] r15 = r14.getBytes("UTF-8");     // Catch: Exception -> L11 NumberFormatException -> L14 UnsupportedEncodingException -> L16
        int r6 = 0;
    L8:
        if (r6 >= r3) goto L18;
        StringBuilder r7 = new StringBuilder();     // Catch: Exception -> L11 NumberFormatException -> L14 UnsupportedEncodingException -> L16
        r7.append("0x");     // Catch: Exception -> L11 NumberFormatException -> L14 UnsupportedEncodingException -> L16
        int r11 = r6 * 2;     // Catch: Exception -> L11 NumberFormatException -> L14 UnsupportedEncodingException -> L16
        r7.append(new String(new byte[]{r15[r11]}, "UTF-8"));     // Catch: Exception -> L11 NumberFormatException -> L14 UnsupportedEncodingException -> L16
        r5[r6] = (byte) (((byte) (Byte.decode(r7.toString()).byteValue() << 4)) ^ Byte.decode("0x" + new String(new byte[]{r15[r11 + 1]}, "UTF-8")).byteValue());     // Catch: Exception -> L11 NumberFormatException -> L14 UnsupportedEncodingException -> L16
        r6 = r6 + 1;
        goto L8
    L18:
        return r5;
    L16:
        e = e;
    L17:
        StringBuilder r0 = new StringBuilder();
        String r2 = "hex string 2 byte UnsupportedEncodingException or NumberFormatException : ";
    L13:
        r0.append(r2);
        r0.append(e.getMessage());
        Log.e("HexUtil", r0.toString());
    L14:
        e = e;
    L11:
        e = e;
        r0 = new StringBuilder();
        r2 = "byte array 2 hex string exception : ";
        goto L13
    L5:
        return new byte[0];
    }
}
