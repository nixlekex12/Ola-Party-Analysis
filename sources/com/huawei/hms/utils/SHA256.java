package com.huawei.hms.utils;

import com.huawei.hms.support.log.HMSLog;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes4.dex */
public abstract class SHA256 {
    public SHA256() {
    }

    public static byte[] digest(File r6) {
        InputStream r1 = null;
        BufferedInputStream r2 = null;
        MessageDigest r3 = MessageDigest.getInstance("SHA-256");     // Catch: Throwable -> L24 Throwable -> L21
        BufferedInputStream r4 = new BufferedInputStream(new FileInputStream(r6));     // Catch: Throwable -> L24 Throwable -> L21
        byte[] r7 = new byte[4096];     // Catch: Throwable -> L14 Throwable -> L16
        int r5 = 0;
    L6:
        int r8 = r4.read(r7);     // Catch: Throwable -> L14 Throwable -> L16
        if (r8 == (-1)) goto L9;
        r3.update(r7, 0, r8);     // Catch: Throwable -> L14 Throwable -> L16
        r5 = r5 + r8;     // Catch: Throwable -> L14 Throwable -> L16
        goto L6
    L9:
        if (r5 <= 0) goto L13;
        byte[] r9 = r3.digest();     // Catch: Throwable -> L14 Throwable -> L16
        IOUtils.closeQuietly(r4);
        return r9;
    L13:
        IOUtils.closeQuietly(r4);
        r1 = r5;
    L19:
        return new byte[0];
    L16:
        r2 = r4;
    L14:
        th = th;
        r1 = r4;
    L22:
        IOUtils.closeQuietly(r1);
        throw th;
    L21:
        th = th;
    L17:
        HMSLog.e("SHA256", "An exception occurred while computing file 'SHA-256'.");     // Catch: Throwable -> L21
        IOUtils.closeQuietly(r2);
        r1 = r2;
        goto L19
    }

    public static byte[] digest(byte[] r2) {
        return MessageDigest.getInstance("SHA-256").digest(r2);
    L4:
        e = move-exception;
        HMSLog.e("SHA256", "NoSuchAlgorithmException" + e.getMessage());
        return new byte[0];
    }
}
