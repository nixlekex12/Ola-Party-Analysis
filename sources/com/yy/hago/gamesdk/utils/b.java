package com.yy.hago.gamesdk.utils;

import com.inmobi.commons.core.configs.AdConfig;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* JADX INFO: loaded from: classes5.dex */
public class b {
    protected static MessageDigest a;

    static {
        a = MessageDigest.getInstance("MD5");     // Catch: NoSuchAlgorithmException -> L4
        return;
    L4:
        e = move-exception;
        com.yy.hago.gamesdk.a.d().e("MD5Utils", "get message digest failed! " + e.toString());
    }

    private static String a(byte[] r2) {
        if (r2 != null) goto L6;
        return null;
    L6:
        return b(r2, 0, r2.length);
    }

    private static String b(byte[] r4, int r5, int r6) {
        if (r4 == null) goto L14;
        if (r5 < 0) goto L19;
        if (r6 < 0) goto L20;
        StringBuilder r0 = new StringBuilder(r6 * 2);
        int r7 = r6 + r5;
    L7:
        if (r5 >= r7) goto L13;
        String r1 = Integer.toHexString(r4[r5] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED);
        if (r1.length() != 1) goto L11;
        r1 = "0" + r1;
    L11:
        r0.append(r1);
        r5 = r5 + 1;
        goto L7
    L13:
        return r0.toString();
    L20:
        return null;
    L19:
        return null;
    L14:
        return null;
    }

    public static String c(File r4) {
        if (r4 != null) goto L9;
        return "";
    L9:
        return d(r4);
    L7:
        com.yy.hago.gamesdk.a.d().e("MD5Utils", "get file [" + r4.getAbsoluteFile() + "] md5 error");
        return "";
    }

    public static String d(File r9) throws IOException {
        String r0 = null;
        if (r9 != null) goto L5;
    L11:
        return r0;
    L5:
        if (r9.exists() == false) goto L11;
        FileInputStream r1 = new FileInputStream(r9);
        FileChannel r8 = r1.getChannel();
        MappedByteBuffer r10 = r8.map(FileChannel.MapMode.READ_ONLY, 0, r9.length());
        MessageDigest r2 = a;
        if (r2 == null) goto L10;
        r2.update(r10);
        r0 = a(a.digest());
    L10:
        r8.close();
        r1.close();
        goto L11
    }
}
