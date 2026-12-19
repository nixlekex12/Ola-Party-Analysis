package com.huawei.secure.android.common.encrypt.hash;

import android.text.TextUtils;
import com.android.volley.toolbox.h;
import com.huawei.secure.android.common.encrypt.utils.HexUtil;
import com.huawei.secure.android.common.encrypt.utils.a;
import com.huawei.secure.android.common.encrypt.utils.b;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import okio.Segment;

/* JADX INFO: loaded from: classes4.dex */
public abstract class FileSHA256 {
    private static final String[] e = null;

    static {
        e = new String[]{"SHA-256", "SHA-384", "SHA-512"};
    }

    public FileSHA256() {
    }

    private static boolean a(File r4) {
        if (r4 != null) goto L4;
    L8:
        return false;
    L4:
        if (r4.exists() == false) goto L8;
        if (r4.length() <= 0) goto L8;
        return true;
    }

    private static boolean a(String r5) {
        String[] r0 = e;
        int r1 = r0.length;
        int r3 = 0;
    L3:
        if (r3 >= r1) goto L9;
        if (r0[r3].equals(r5) == true) goto L6;
        r3 = r3 + 1;
        goto L3
    L6:
        return true;
    L9:
        return false;
    }

    public static String fileSHA256Encrypt(File r1) {
        return fileSHAEncrypt(r1, "SHA-256");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static String fileSHAEncrypt(File r6, String r7) {
        if (TextUtils.isEmpty(r7) == false) goto L5;
    L42:
        String r8 = "algorithm is empty or not safe";
    L10:
        b.b("FileSHA256", r8);
        return "";
    L5:
        if (a(r7) == false) goto L42;
        if (a(r6) == true) goto L12;
        r8 = "file is not valid";
        goto L10
    L12:
        h.a r0 = 0;
        String r1 = null;
        r1 = null;
        MessageDigest r9 = MessageDigest.getInstance(r7);     // Catch: Throwable -> L27 IOException -> L29 NoSuchAlgorithmException -> L33
        FileInputStream r2 = new FileInputStream(r6);     // Catch: Throwable -> L27 IOException -> L29 NoSuchAlgorithmException -> L33
    L44:
        byte[] r10 = new byte[Segment.SIZE];     // Catch: IOException -> L23 NoSuchAlgorithmException -> L25 Throwable -> L38
        boolean r4 = false;
    L16:
        int r5 = r2.read(r10);     // Catch: IOException -> L23 NoSuchAlgorithmException -> L25 Throwable -> L38
        if (r5 <= 0) goto L19;
        r9.update(r10, 0, r5);     // Catch: IOException -> L23 NoSuchAlgorithmException -> L25 Throwable -> L38
        r4 = true;
        goto L16
    L19:
        if (r4 == false) goto L22;
        r1 = HexUtil.byteArray2HexStr(r9.digest());     // Catch: IOException -> L23 NoSuchAlgorithmException -> L25 Throwable -> L38
        goto L22
    L22:
        a.a(r2);
        return r1;
    L23:
        e = e;
    L31:
        String r11 = "IOException" + e.getMessage();     // Catch: Throwable -> L38
    L32:
        b.b("FileSHA256", r11);     // Catch: Throwable -> L38
    L25:
        e = e;
    L35:
        r11 = "NoSuchAlgorithmException" + e.getMessage();     // Catch: Throwable -> L38
    L38:
        th = th;
        r0 = "";
    L40:
        a.a(r0);
        throw th;
    L29:
        e = e;
        r2 = null;
    L33:
        e = e;
        r2 = null;
    L27:
        th = th;
        goto L40
    }

    public static String inputStreamSHA256Encrypt(InputStream r1) {
        if (r1 != null) goto L6;
        return "";
    L6:
        return inputStreamSHAEncrypt(r1, "SHA-256");
    }

    public static String inputStreamSHAEncrypt(InputStream r4, String r5) {
        if (r4 != null) goto L5;
        return "";
    L5:
        byte[] r1 = new byte[Segment.SIZE];
        MessageDigest r6 = MessageDigest.getInstance(r5);     // Catch: Throwable -> L14 Throwable -> L16
    L7:
        int r2 = r4.read(r1);     // Catch: Throwable -> L14 Throwable -> L16
        if (r2 < 0) goto L11;
        if (r2 <= 0) goto L7;
        r6.update(r1, 0, r2);     // Catch: Throwable -> L14 Throwable -> L16
        goto L7
    L11:
        String r7 = HexUtil.byteArray2HexStr(r6.digest());     // Catch: Throwable -> L14 Throwable -> L16
        a.a(r4);
        return r7;
    L16:
        b.b("FileSHA256", "inputstraem exception");     // Catch: Throwable -> L14
        a.a(r4);
        return "";
    L14:
        th = move-exception;
        a.a(r4);
        throw th;
    }

    public static boolean validateFileSHA(File r1, String r2, String r3) {
        if (TextUtils.isEmpty(r2) == false) goto L5;
    L9:
        b.b("FileSHA256", "hash value is null || algorithm is illegal");
        return false;
    L5:
        if (a(r3) == false) goto L9;
        return r2.equals(fileSHAEncrypt(r1, r3));
    }

    public static boolean validateFileSHA256(File r1, String r2) {
        if (TextUtils.isEmpty(r2) == false) goto L7;
        return false;
    L7:
        return r2.equalsIgnoreCase(fileSHA256Encrypt(r1));
    }

    public static boolean validateInputStreamSHA(InputStream r1, String r2, String r3) {
        if (TextUtils.isEmpty(r2) == false) goto L5;
    L9:
        b.b("FileSHA256", "hash value is null || algorithm is illegal");
        return false;
    L5:
        if (a(r3) == false) goto L9;
        return r2.equals(inputStreamSHAEncrypt(r1, r3));
    }

    public static boolean validateInputStreamSHA256(InputStream r1, String r2) {
        if (TextUtils.isEmpty(r2) == false) goto L7;
        return false;
    L7:
        return r2.equals(inputStreamSHA256Encrypt(r1));
    }
}
