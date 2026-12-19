package com.huawei.secure.android.common.encrypt.utils;

import android.text.TextUtils;
import com.inmobi.commons.core.configs.AdConfig;
import java.util.Locale;

/* JADX INFO: loaded from: classes4.dex */
public final class HexUtil {
    private HexUtil() {
    }

    public static String byteArray2HexStr(String r3) {
        if (TextUtils.isEmpty(r3) == false) goto L10;
        return "";
    L10:
        return byteArray2HexStr(r3.getBytes("UTF-8"));
    L7:
        e = move-exception;
        b.b("HexUtil", "byte array 2 hex string exception : " + e.getMessage());
        return "";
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
        String r14 = r13.toUpperCase(Locale.ENGLISH);     // Catch: Throwable -> L19
        int r3 = r14.length() / 2;
        byte[] r5 = new byte[r3];
        byte[] r15 = r14.getBytes("UTF-8");     // Catch: NumberFormatException -> L13 Throwable -> L15
        int r6 = 0;
    L9:
        if (r6 >= r3) goto L12;
        StringBuilder r7 = new StringBuilder();     // Catch: NumberFormatException -> L13 Throwable -> L15
        r7.append("0x");     // Catch: NumberFormatException -> L13 Throwable -> L15
        int r11 = r6 * 2;     // Catch: NumberFormatException -> L13 Throwable -> L15
        r7.append(new String(new byte[]{r15[r11]}, "UTF-8"));     // Catch: NumberFormatException -> L13 Throwable -> L15
        r5[r6] = (byte) (((byte) (Byte.decode(r7.toString()).byteValue() << 4)) ^ Byte.decode("0x" + new String(new byte[]{r15[r11 + 1]}, "UTF-8")).byteValue());     // Catch: NumberFormatException -> L13 Throwable -> L15
        r6 = r6 + 1;
        goto L9
    L12:
        return r5;
    L15:
        e = e;
        StringBuilder r0 = new StringBuilder();
        String r2 = "hex string 2 byte array exception : ";
    L17:
        r0.append(r2);
        r0.append(e.getMessage());
        b.b("HexUtil", r0.toString());
        return new byte[0];
    L19:
        e = th;
        r0 = new StringBuilder();
        r2 = "hex string toUpperCase exception : ";
        goto L17
    L5:
        return new byte[0];
    }
}
