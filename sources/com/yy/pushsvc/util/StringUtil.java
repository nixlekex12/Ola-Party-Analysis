package com.yy.pushsvc.util;

import com.inmobi.commons.core.configs.AdConfig;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.util.regex.Pattern;
import okio.Segment;

/* JADX INFO: loaded from: classes10.dex */
public class StringUtil {
    public StringUtil() {
    }

    public static String exception2String(Exception r1) {
        if (r1 != null) goto L5;
        return "";
    L5:
        String r2 = r1.toString();
        if (r2 != null) goto L8;
        return "";
    L8:
        return r2;
    }

    public static byte[] hexStringConvert(byte[] r9) {
        byte[] r0 = new byte[r9.length];
        int r2 = 0;
        int r3 = 0;
        int r4 = 0;
        boolean r5 = true;
        byte r6 = 0;
    L4:
        if (r3 >= r9.length) goto L25;
        byte r7 = r9[r3];
        if (r7 < 48) goto L11;
        if (r7 > 57) goto L11;
        int r8 = r7 - 48;
    L21:
        if (r5 == false) goto L23;
        r6 = (byte) (r8 << 4);
        r5 = false;
    L24:
        r3 = r3 + 1;
        goto L4
    L23:
        r0[r4] = (byte) (((byte) ((r8 & 15) | r6)) & AdConfig.NETWORK_LOAD_LIMIT_DISABLED);
        r4 = r4 + 1;
        r5 = true;
        r6 = 0;
    L11:
        if (r7 < 97) goto L17;
        if (r7 > 122) goto L17;
        int r10 = r7 - 97;
    L15:
        r8 = r10 + 10;
    L17:
        if (r7 < 65) goto L24;
        if (r7 > 90) goto L24;
        r10 = r7 - 65;
        goto L15
    L25:
        byte[] r11 = new byte[r4];
    L26:
        if (r2 >= r4) goto L28;
        r11[r2] = r0[r2];
        r2 = r2 + 1;
        goto L26
    L28:
        return r11;
    }

    public static String inStream2String(InputStream r4) throws Exception {
        ByteArrayOutputStream r0 = new ByteArrayOutputStream();
        byte[] r1 = new byte[Segment.SHARE_MINIMUM];
    L3:
        int r2 = r4.read(r1);
        if (r2 == (-1)) goto L6;
        r0.write(r1, 0, r2);
        goto L3
    L6:
        r4.close();
        byte[] r5 = r0.toByteArray();
        r0.close();
        return new String(r5);
    }

    public static boolean isIp(String r4) {
        String r5 = removeAll(r4);     // Catch: Exception -> L15
        if (r5.matches("\\d{1,3}\\.\\d{1,3}\\.\\d{1,3}\\.\\d{1,3}") == false) goto L14;
        String[] r6 = r5.split("\\.");     // Catch: Exception -> L15
        if (Integer.parseInt(r6[0]) > 255) goto L14;
        if (Integer.parseInt(r6[1]) > 255) goto L14;
        if (Integer.parseInt(r6[2]) > 255) goto L14;
        if (Integer.parseInt(r6[3]) > 255) goto L14;
        return true;
    L14:
        return false;
    }

    public static boolean isNullOrEmpty(String r1) {
        if (r1 != null) goto L4;
    L7:
        return true;
    L4:
        if (r1.equals("") == true) goto L7;
        return false;
    }

    private static String removeAll(String r1) {
        return Pattern.compile("\\s*|\t|\r|\n").matcher(r1).replaceAll("");
    }
}
