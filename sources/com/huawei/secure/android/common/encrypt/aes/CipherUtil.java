package com.huawei.secure.android.common.encrypt.aes;

import com.huawei.secure.android.common.encrypt.utils.EncryptUtil;
import com.huawei.secure.android.common.encrypt.utils.HexUtil;
import com.huawei.secure.android.common.encrypt.utils.b;
import java.security.GeneralSecurityException;
import java.security.spec.AlgorithmParameterSpec;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.ShortBufferException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes4.dex */
public class CipherUtil {
    public CipherUtil() {
    }

    private static int a(Cipher r0, byte[] r1) {
        if (r0 == null) goto L6;
        if (r1 != null) goto L5;
        return -1;
    L5:
        return r0.getOutputSize(r1.length);
    L6:
        return -1;
    }

    private static Cipher a(byte[] r1, byte[] r2, int r3) {
        return a(r1, r2, r3, "AES/CBC/PKCS5Padding");
    }

    private static Cipher a(byte[] r4, byte[] r5, int r6, String r7) {
        if (r4 != null) goto L5;
    L22:
        String r8 = "gcm encrypt param is not right";
    L20:
        b.b("CipherUtil", r8);
        return null;
    L5:
        if (r4.length < 16) goto L22;
        if (r5 == null) goto L22;
        if (r5.length < 12) goto L22;
        if (AesGcm.isBuildVersionHigherThan19() == false) goto L22;
        SecretKeySpec r2 = new SecretKeySpec(r4, "AES");     // Catch: GeneralSecurityException -> L18
        Cipher r9 = Cipher.getInstance(r7);     // Catch: GeneralSecurityException -> L18
        if ("AES/GCM/NoPadding".equals(r7) == false) goto L15;
        AlgorithmParameterSpec r10 = AesGcm.getGcmAlgorithmParams(r5);     // Catch: GeneralSecurityException -> L18
    L16:
        r9.init(r6, r2, r10);     // Catch: GeneralSecurityException -> L18
        return r9;
    L15:
        r10 = new IvParameterSpec(r5);     // Catch: GeneralSecurityException -> L18
    L18:
        e = move-exception;
        r8 = "GCM encrypt data error" + e.getMessage();
        goto L20
    }

    private static Cipher b(byte[] r1, byte[] r2, int r3) {
        return a(r1, r2, r3, "AES/GCM/NoPadding");
    }

    public static Cipher getAesCbcDecryptCipher(byte[] r0, Cipher r1) {
        return getAesCbcDecryptCipher(r0, r1.getIV());
    }

    public static Cipher getAesCbcDecryptCipher(byte[] r1, byte[] r2) {
        return a(r1, r2, 2);
    }

    public static Cipher getAesCbcEncryptCipher(byte[] r1) {
        return getAesCbcEncryptCipher(r1, EncryptUtil.generateSecureRandom(16));
    }

    public static Cipher getAesCbcEncryptCipher(byte[] r1, byte[] r2) {
        return a(r1, r2, 1);
    }

    public static int getAesCbcEncryptContentLen(byte[] r1, byte[] r2) {
        return getAesCbcEncryptContentLen(r1, r2, EncryptUtil.generateSecureRandom(16));
    }

    public static int getAesCbcEncryptContentLen(byte[] r0, byte[] r1, byte[] r2) {
        return a(getAesCbcEncryptCipher(r1, r2), r0);
    }

    public static Cipher getAesGcmDecryptCipher(byte[] r0, Cipher r1) {
        return getAesGcmDecryptCipher(r0, r1.getIV());
    }

    public static Cipher getAesGcmDecryptCipher(byte[] r1, byte[] r2) {
        return b(r1, r2, 2);
    }

    public static Cipher getAesGcmEncryptCipher(byte[] r3) {
        byte[] r0 = EncryptUtil.generateSecureRandom(12);
        b.a("CipherUtil", "getEncryptCipher: iv is : " + HexUtil.byteArray2HexStr(r0));
        return getAesGcmEncryptCipher(r3, r0);
    }

    public static Cipher getAesGcmEncryptCipher(byte[] r1, byte[] r2) {
        return b(r1, r2, 1);
    }

    public static int getAesGcmEncryptContentLen(byte[] r1, byte[] r2) {
        return getAesGcmEncryptContentLen(r1, r2, EncryptUtil.generateSecureRandom(12));
    }

    public static int getAesGcmEncryptContentLen(byte[] r0, byte[] r1, byte[] r2) {
        return a(getAesGcmEncryptCipher(r1, r2), r0);
    }

    public static int getContent(Cipher r0, byte[] r1, int r2, int r3, byte[] r4, int r5) throws BadPaddingException, IllegalBlockSizeException, ShortBufferException {
        if (r0 == null) goto L7;
        if (r1 == null) goto L7;
        return r0.doFinal(r1, r2, r3, r4, r5);
    L7:
        b.b("CipherUtil", "getEncryptCOntent: cipher is null or content is null");
        return -1;
    }

    public static int getContent(Cipher r4, byte[] r5, byte[] r6) {
        if (r4 == null) goto L14;
        if (r5 == null) goto L14;
        return r4.doFinal(r5, 0, r5.length, r6);
    L11:
        String r7 = "getContent: BadPaddingException";
    L12:
        b.b("CipherUtil", r7);
        return -1;
    L10:
        r7 = "getContent: IllegalBlockSizeException";
    L9:
        r7 = "getContent: ShortBufferException";
    L14:
        b.b("CipherUtil", "getEncryptCOntent: cipher is null or content is null");
        return -1;
    }

    public static byte[] getContent(Cipher r3, byte[] r4) {
        if (r3 == null) goto L12;
        if (r4 == null) goto L12;
        return r3.doFinal(r4, 0, r4.length);
    L9:
        String r5 = "getContent: BadPaddingException";
    L10:
        b.b("CipherUtil", r5);
        return new byte[0];
    L8:
        r5 = "getContent: IllegalBlockSizeException";
    L12:
        b.b("CipherUtil", "getEncryptCOntent: cipher is null or content is null");
        return new byte[0];
    }
}
