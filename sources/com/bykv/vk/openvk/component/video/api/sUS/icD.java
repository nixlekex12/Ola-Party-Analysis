package com.bykv.vk.openvk.component.video.api.sUS;

import android.text.TextUtils;
import java.nio.charset.Charset;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes.dex */
public class icD {
    private static final char[] icD = null;
    private static final MessageDigest pvs = null;

    static {
        pvs = pvs();
        icD = new char[]{'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
    }

    private icD() {
    }

    public static String pvs(String r2) {
        MessageDigest r0 = pvs;
        if (r0 != null) goto L5;
        return "";
    L5:
        if (TextUtils.isEmpty(r2) == true) goto L20;
        byte[] r3 = r2.getBytes(Charset.forName("UTF-8"));
        monitor-enter(icD.class);
        byte[] r4 = r0.digest(r3);     // Catch: Throwable -> L13
        monitor-exit(icD.class);     // Catch: Throwable -> L13
        return pvs(r4);
    L13:
        th = move-exception;
        throw th;
    L20:
        return "";
    }

    public static String pvs(byte[] r8) {
        if (r8 != null) goto L4;
        return null;
    L4:
        if (r8.length == 0) goto L14;
        char[] r0 = new char[r8.length << 1];
        int r1 = r8.length;
        int r2 = 0;
        int r3 = 0;
    L7:
        if (r2 >= r1) goto L10;
        byte r4 = r8[r2];
        int r5 = r3 + 1;
        char[] r6 = icD;
        r0[r3] = r6[(r4 & 240) >> 4];
        r3 = r5 + 1;
        r0[r5] = r6[r4 & 15];
        r2 = r2 + 1;
        goto L7
    L10:
        return new String(r0);
    L14:
        return null;
    }

    private static MessageDigest pvs() {
        return MessageDigest.getInstance("md5");
    L4:
        return null;
    }
}
