package com.bykv.vk.openvk.preload.geckox.utils;

import com.inmobi.commons.core.configs.AdConfig;
import java.io.InputStream;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes.dex */
public final class g {
    static final char[] a = null;

    static {
        a = new char[]{'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
    }

    private static String a(byte[] r9, int r10) {
        if (r9 == null) goto L13;
        if ((r10 + 0) > r9.length) goto L11;
        int r0 = r10 * 2;
        char[] r1 = new char[r0];
        int r3 = 0;
        int r4 = 0;
    L6:
        if (r3 >= r10) goto L9;
        int r5 = r9[r3 + 0] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        int r6 = r4 + 1;
        char[] r7 = a;
        r1[r4] = r7[r5 >> 4];
        r4 = r6 + 1;
        r1[r6] = r7[r5 & 15];
        r3 = r3 + 1;
        goto L6
    L9:
        return new String(r1, 0, r0);
    L11:
        throw new IndexOutOfBoundsException();
    L13:
        throw new NullPointerException("bytes is null");
    }

    public static void a(InputStream r7, String r8) throws Exception {
        if (r8 == null) goto L32;
        MessageDigest r1 = MessageDigest.getInstance("MD5");     // Catch: Exception -> L28
        byte[] r3 = new byte[4096];     // Catch: Throwable -> L21 Exception -> L23
    L7:
        int r5 = r7.read(r3, 0, 4096);     // Catch: Throwable -> L21 Exception -> L23
        if (r5 == (-1)) goto L11;
        r1.update(r3, 0, r5);     // Catch: Throwable -> L21 Exception -> L23
    L11:
        CloseableUtils.close(r7);
        byte[] r9 = r1.digest();     // Catch: Exception -> L18
        String r10 = a(r9, r9.length);     // Catch: Exception -> L18
        if (r8.equals(r10) == false) goto L17;
        return;
    L17:
        throw new RuntimeException("md5 check failed file: local md5:" + r10 + " expect md5:" + r8);
    L18:
        e = move-exception;
        throw new RuntimeException("md5 check failed:" + e.getMessage(), e);
    L21:
        th = move-exception;
        CloseableUtils.close(r7);
        throw th;
    L23:
        e = move-exception;
        throw new RuntimeException("md5 check failed:" + e.getMessage(), e);     // Catch: Throwable -> L21
    L28:
        e = move-exception;
        throw new RuntimeException("md5 check failed:" + e.getMessage(), e);
    L32:
        throw new RuntimeException("md5 check failed: md5 == null");
    }
}
