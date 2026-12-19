package com.huawei.secure.android.common.encrypt.hash;

import android.text.TextUtils;
import com.huawei.secure.android.common.encrypt.utils.HexUtil;
import com.huawei.secure.android.common.encrypt.utils.b;
import java.io.UnsupportedEncodingException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* JADX INFO: loaded from: classes4.dex */
public final class SHA {
    private static final String[] d = null;

    static {
        d = new String[]{"SHA-256", "SHA-384", "SHA-512"};
    }

    private SHA() {
    }

    private static boolean a(String r5) {
        String[] r0 = d;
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

    public static String sha256Encrypt(String r1) {
        return shaEncrypt(r1, "SHA-256");
    }

    public static String shaEncrypt(String r3, String r4) {
        if (TextUtils.isEmpty(r3) == false) goto L5;
    L17:
        String r5 = "content or algorithm is null.";
    L10:
        b.b("SHA", r5);
        return "";
    L5:
        if (TextUtils.isEmpty(r4) == true) goto L17;
        if (a(r4) == true) goto L18;
        r5 = "algorithm is not safe or legal";
        goto L10
    L18:
        byte[] r6 = r3.getBytes("UTF-8");     // Catch: UnsupportedEncodingException -> L14
    L16:
        return HexUtil.byteArray2HexStr(shaEncryptByte(r6, r4));
    L14:
        r6 = new byte[0];
        b.b("SHA", "Error in generate SHA UnsupportedEncodingException");
        goto L16
    }

    public static byte[] shaEncryptByte(byte[] r3, String r4) {
        if (r3 != null) goto L5;
    L15:
        String r5 = "content or algorithm is null.";
    L10:
        b.b("SHA", r5);
        return new byte[0];
    L5:
        if (TextUtils.isEmpty(r4) == true) goto L15;
        if (a(r4) == true) goto L16;
        r5 = "algorithm is not safe or legal";
        goto L10
    L16:
        MessageDigest r6 = MessageDigest.getInstance(r4);     // Catch: NoSuchAlgorithmException -> L14
        r6.update(r3);     // Catch: NoSuchAlgorithmException -> L14
        return r6.digest();
    L14:
        r5 = "Error in generate SHA NoSuchAlgorithmException";
        goto L10
    }

    public static boolean validateSHA(String r1, String r2, String r3) {
        if (TextUtils.isEmpty(r1) == false) goto L5;
        return false;
    L5:
        if (TextUtils.isEmpty(r2) == false) goto L7;
        return false;
    L7:
        if (TextUtils.isEmpty(r3) == false) goto L10;
        return false;
    L10:
        return r2.equals(shaEncrypt(r1, r3));
    }

    public static boolean validateSHA256(String r1, String r2) {
        if (TextUtils.isEmpty(r1) == false) goto L5;
        return false;
    L5:
        if (TextUtils.isEmpty(r2) == false) goto L8;
        return false;
    L8:
        return r2.equals(sha256Encrypt(r1));
    }
}
