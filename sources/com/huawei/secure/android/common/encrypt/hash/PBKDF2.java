package com.huawei.secure.android.common.encrypt.hash;

import android.os.Build;
import android.text.TextUtils;
import com.huawei.hms.android.HwBuildEx;
import com.huawei.secure.android.common.encrypt.utils.EncryptUtil;
import com.huawei.secure.android.common.encrypt.utils.HexUtil;
import com.huawei.secure.android.common.encrypt.utils.b;
import java.security.NoSuchAlgorithmException;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;

/* JADX INFO: loaded from: classes4.dex */
public abstract class PBKDF2 {
    static {
    }

    public PBKDF2() {
    }

    private static boolean a(byte[] r5, byte[] r6) {
        if (r5 == null) goto L17;
        if (r6 == null) goto L19;
        int r1 = r5.length ^ r6.length;
        int r2 = 0;
    L8:
        if (r2 >= r5.length) goto L12;
        if (r2 >= r6.length) goto L12;
        r1 = r1 | (r5[r2] ^ r6[r2]);
        r2 = r2 + 1;
    L12:
        if (r1 != 0) goto L18;
        return true;
    L18:
        return false;
    L19:
        return false;
    L17:
        return false;
    }

    private static byte[] a(char[] r1, byte[] r2, int r3, int r4, boolean r5) {
        PBEKeySpec r0 = new PBEKeySpec(r1, r2, r3, r4);     // Catch: Throwable -> L9 NoSuchAlgorithmException -> L11
        if (r5 == false) goto L6;
        String r6 = "PBKDF2WithHmacSHA256";
    L7:
        return SecretKeyFactory.getInstance(r6).generateSecret(r0).getEncoded();
    L6:
        r6 = "PBKDF2WithHmacSHA1";
    L9:
        e = move-exception;
        b.b("PBKDF2", "pbkdf exception : " + e.getMessage());
        return new byte[0];
    }

    public static byte[] pbkdf2(char[] r1, byte[] r2, int r3, int r4) {
        return a(r1, r2, r3, r4, false);
    }

    @Deprecated
    public static String pbkdf2Encrypt(String r1) {
        return pbkdf2Encrypt(r1, HwBuildEx.VersionCodes.CUR_DEVELOPMENT);
    }

    @Deprecated
    public static String pbkdf2Encrypt(String r2, int r3) {
        return pbkdf2Encrypt(r2, EncryptUtil.generateSecureRandom(8), r3, 32);
    }

    @Deprecated
    public static String pbkdf2Encrypt(String r4, byte[] r5, int r6, int r7) {
        if (TextUtils.isEmpty(r4) == false) goto L8;
        String r8 = "pwd is null.";
    L5:
        b.b("PBKDF2", r8);
        return "";
    L8:
        if (r6 >= 1000) goto L10;
        r8 = "iterations times is not enough.";
        goto L5
    L10:
        if (r5 != null) goto L12;
    L19:
        r8 = "salt parameter is null or length is not enough";
        goto L5
    L12:
        if (r5.length < 8) goto L19;
        if (r7 >= 32) goto L18;
        r8 = "cipherLen length is not enough";
        goto L5
    L18:
        return HexUtil.byteArray2HexStr(r5) + HexUtil.byteArray2HexStr(pbkdf2(r4.toCharArray(), r5, r6, r7 * 8));
    }

    public static String pbkdf2EncryptNew(String r1) {
        return pbkdf2EncryptNew(r1, HwBuildEx.VersionCodes.CUR_DEVELOPMENT);
    }

    public static String pbkdf2EncryptNew(String r2, int r3) {
        return pbkdf2EncryptNew(r2, EncryptUtil.generateSecureRandom(16), r3, 32);
    }

    public static String pbkdf2EncryptNew(String r4, byte[] r5, int r6, int r7) {
        if (TextUtils.isEmpty(r4) == false) goto L8;
        String r8 = "pwd is null.";
    L5:
        b.b("PBKDF2", r8);
        return "";
    L8:
        if (r6 >= 1000) goto L10;
        r8 = "iterations times is not enough.";
        goto L5
    L10:
        if (r5 != null) goto L12;
    L23:
        r8 = "salt parameter is null or length is not enough";
        goto L5
    L12:
        if (r5.length < 16) goto L23;
        if (r7 >= 32) goto L18;
        r8 = "cipherLen length is not enough";
        goto L5
    L18:
        if (Build.VERSION.SDK_INT >= 26) goto L20;
        b.c("PBKDF2", "sha 1");
        byte[] r9 = pbkdf2(r4.toCharArray(), r5, r6, r7 * 8);
    L22:
        return HexUtil.byteArray2HexStr(r5) + HexUtil.byteArray2HexStr(r9);
    L20:
        b.c("PBKDF2", "sha 256");
        r9 = pbkdf2SHA256(r4.toCharArray(), r5, r6, r7 * 8);
        goto L22
    }

    public static byte[] pbkdf2SHA256(char[] r3, byte[] r4, int r5, int r6) {
        byte[] r0 = new byte[0];
        if (Build.VERSION.SDK_INT >= 26) goto L7;
        b.b("PBKDF2", "system version not high than 26");
        return r0;
    L7:
        return a(r3, r4, r5, r6, true);
    }

    @Deprecated
    public static boolean validatePassword(String r1, String r2) {
        return validatePassword(r1, r2, HwBuildEx.VersionCodes.CUR_DEVELOPMENT);
    }

    @Deprecated
    public static boolean validatePassword(String r3, String r4, int r5) {
        if (TextUtils.isEmpty(r3) == false) goto L5;
    L11:
        return false;
    L5:
        if (TextUtils.isEmpty(r4) == true) goto L11;
        if (r4.length() < 16) goto L11;
        String r0 = r4.substring(0, 16);
        String r6 = r4.substring(16);
        return a(pbkdf2(r3.toCharArray(), HexUtil.hexStr2ByteArray(r0), r5, 256), HexUtil.hexStr2ByteArray(r6));
    }

    public static boolean validatePasswordNew(String r1, String r2) {
        return validatePasswordNew(r1, r2, HwBuildEx.VersionCodes.CUR_DEVELOPMENT);
    }

    public static boolean validatePasswordNew(String r4, String r5, int r6) {
        if (TextUtils.isEmpty(r4) == false) goto L5;
    L15:
        return false;
    L5:
        if (TextUtils.isEmpty(r5) == true) goto L15;
        if (r5.length() < 32) goto L15;
        String r0 = r5.substring(0, 32);
        String r7 = r5.substring(32);
        int r1 = Build.VERSION.SDK_INT;
        char[] r8 = r4.toCharArray();
        byte[] r2 = HexUtil.hexStr2ByteArray(r0);
        if (r1 >= 26) goto L12;
        byte[] r9 = pbkdf2(r8, r2, r6, 256);
    L14:
        return a(r9, HexUtil.hexStr2ByteArray(r7));
    L12:
        r9 = pbkdf2SHA256(r8, r2, r6, 256);
        goto L14
    }
}
