package com.bytedance.sdk.component.utils;

import com.inmobi.commons.core.configs.AdConfig;
import java.io.File;
import java.io.FileInputStream;
import java.security.MessageDigest;
import okio.Segment;

/* JADX INFO: loaded from: classes.dex */
public class NB {
    private static final char[] pvs = null;

    static {
        pvs = new char[]{'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
    }

    public static String pvs(File r6) {
        MessageDigest r1 = MessageDigest.getInstance("MD5");     // Catch: Throwable -> L16
        if (r1 != null) goto L6;
        return null;
    L6:
        FileInputStream r2 = new FileInputStream(r6);     // Catch: Throwable -> L16
        byte[] r3 = new byte[Segment.SIZE];     // Catch: Throwable -> L15
    L9:
        int r5 = r2.read(r3, 0, Segment.SIZE);     // Catch: Throwable -> L15
        if (r5 <= 0) goto L12;
        r1.update(r3, 0, r5);     // Catch: Throwable -> L15
        goto L9
    L12:
        String r7 = pvs(r1.digest());     // Catch: Throwable -> L15
        r2.close();     // Catch: Exception -> L20
    L14:
        return r7;
    L17:
        if (r2 != null) goto L28;
    L19:
        return null;
    L28:
        r2.close();     // Catch: Exception -> L21
    L16:
        r2 = null;
        goto L17
    }

    public static String pvs(String r3) {
        if (r3 != null) goto L11;
    L9:
        return null;
    L11:
        if (r3.length() == 0) goto L9;
        MessageDigest r1 = MessageDigest.getInstance("MD5");     // Catch: Throwable -> L10
        r1.update(r3.getBytes("UTF-8"));     // Catch: Throwable -> L10
        return pvs(r1.digest());
    }

    public static String pvs(byte[] r2) {
        if (r2 == null) goto L6;
        return pvs(r2, 0, r2.length);
    L6:
        throw new NullPointerException("bytes is null");
    }

    public static String pvs(byte[] r9, int r10, int r11) {
        if (r9 == null) goto L14;
        if (r10 < 0) goto L12;
        if ((r10 + r11) > r9.length) goto L12;
        int r0 = r11 * 2;
        char[] r1 = new char[r0];
        int r3 = 0;
        int r4 = 0;
    L7:
        if (r3 >= r11) goto L10;
        int r5 = r9[r3 + r10] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        int r6 = r4 + 1;
        char[] r7 = pvs;
        r1[r4] = r7[r5 >> 4];
        r4 = r6 + 1;
        r1[r6] = r7[r5 & 15];
        r3 = r3 + 1;
        goto L7
    L10:
        return new String(r1, 0, r0);
    L12:
        throw new IndexOutOfBoundsException();
    L14:
        throw new NullPointerException("bytes is null");
    }
}
