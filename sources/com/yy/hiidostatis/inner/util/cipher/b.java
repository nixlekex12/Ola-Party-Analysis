package com.yy.hiidostatis.inner.util.cipher;

import com.huawei.hms.framework.common.ContainerUtils;
import com.inmobi.commons.core.configs.AdConfig;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes5.dex */
public class b {
    private static final char[] a = null;

    static {
        a = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/".toCharArray();
    }

    private static int a(char r3) {
        if (r3 < 'A') goto L9;
        if (r3 > 'Z') goto L9;
        return r3 - 'A';
    L9:
        if (r3 < 'a') goto L16;
        if (r3 > 'z') goto L16;
        int r4 = r3 - 'a';
    L14:
        return r4 + 26;
    L16:
        if (r3 < '0') goto L21;
        if (r3 > '9') goto L21;
        r4 = (r3 - '0') + 26;
    L21:
        if (r3 != '+') goto L23;
        return 62;
    L23:
        if (r3 != '/') goto L25;
        return 63;
    L25:
        if (r3 != '=') goto L29;
        return 0;
    L29:
        throw new RuntimeException("unexpected code: " + r3);
    }

    private static void b(String r6, OutputStream r7) throws IOException {
        int r0 = r6.length();
        int r1 = 0;
    L3:
        if (r1 >= r0) goto L7;
        if (r6.charAt(r1) > ' ') goto L7;
        r1 = r1 + 1;
    L7:
        if (r1 == r0) goto L14;
        int r2 = (a(r6.charAt(r1)) << 18) + (a(r6.charAt(r1 + 1)) << 12);
        int r3 = r1 + 2;
        int r4 = r2 + (a(r6.charAt(r3)) << 6);
        int r5 = r1 + 3;
        int r8 = r4 + a(r6.charAt(r5));
        r7.write((r8 >> 16) & 255);
        if (r6.charAt(r3) == '=') goto L25;
        r7.write((r8 >> 8) & 255);
        if (r6.charAt(r5) == '=') goto L26;
        r7.write(r8 & 255);
        r1 = r1 + 4;
        goto L3
    L26:
        return;
    L25:
        return;
    }

    public static byte[] c(String r4) {
        ByteArrayOutputStream r0 = new ByteArrayOutputStream();
        b(r4, r0);     // Catch: IOException -> L10
        byte[] r5 = r0.toByteArray();
        r0.close();     // Catch: IOException -> L7
    L9:
        return r5;
    L7:
        e = move-exception;
        System.err.println("Error while decoding BASE64: " + e.toString());
    L11:
        throw new RuntimeException();
    }

    public static String d(byte[] r9) {
        int r0 = r9.length;
        StringBuffer r1 = new StringBuffer((r9.length * 3) / 2);
        int r2 = r0 - 3;
        int r4 = 0;
    L3:
        int r5 = 0;
    L4:
        if (r4 > r2) goto L9;
        int r6 = (((r9[r4] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 16) | ((r9[r4 + 1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8)) | (r9[r4 + 2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED);
        char[] r7 = a;
        r1.append(r7[(r6 >> 18) & 63]);
        r1.append(r7[(r6 >> 12) & 63]);
        r1.append(r7[(r6 >> 6) & 63]);
        r1.append(r7[r6 & 63]);
        r4 = r4 + 3;
        int r8 = r5 + 1;
        if (r5 >= 14) goto L3;
        r5 = r8;
        goto L4
    L9:
        int r3 = 0 + r0;
        if (r4 != (r3 - 2)) goto L14;
        int r10 = ((r9[r4 + 1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8) | ((r9[r4] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 16);
        char[] r11 = a;
        r1.append(r11[(r10 >> 18) & 63]);
        r1.append(r11[(r10 >> 12) & 63]);
        r1.append(r11[(r10 >> 6) & 63]);
        String r12 = ContainerUtils.KEY_VALUE_DELIMITER;
    L12:
        r1.append(r12);
    L17:
        return r1.toString();
    L14:
        if (r4 != (r3 - 1)) goto L17;
        int r13 = (r9[r4] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 16;
        char[] r14 = a;
        r1.append(r14[(r13 >> 18) & 63]);
        r1.append(r14[(r13 >> 12) & 63]);
        r12 = "==";
        goto L12
    }
}
