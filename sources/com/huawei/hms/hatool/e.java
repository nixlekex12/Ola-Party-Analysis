package com.huawei.hms.hatool;

import com.huawei.secure.android.common.encrypt.utils.HexUtil;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;
import java.security.InvalidKeyException;
import java.security.KeyFactory;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.spec.X509EncodedKeySpec;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;

/* JADX INFO: loaded from: classes4.dex */
public class e {
    static {
        Charset.forName("UTF-8");
    }

    public static String a(String r1, String r2) {
        return a(r1, r2.getBytes("UTF-8"));
    L4:
        y.c("hmsSdk", "Unsupported encoding exception,utf-8");
        return "";
    }

    public static String a(String r3, byte[] r4) {
        if (r4 != null) goto L5;
    L13:
        y.f("hmsSdk", "encrypt: content is empty or null");
        return "";
    L5:
        if (r4.length == 0) goto L13;
        return HexUtil.byteArray2HexStr(a(r4, a(HexUtil.hexStr2ByteArray(r3))));
    L10:
        String r5 = "encrypt(): getInstance - No such algorithm,transformation";
    L11:
        y.f("hmsSdk", r5);
        return "";
    L9:
        r5 = "encrypt(): Invalid key specification";
        goto L11
    }

    public static PublicKey a(byte[] r1) {
        X509EncodedKeySpec r0 = new X509EncodedKeySpec(r1);
        return KeyFactory.getInstance("RSA").generatePublic(r0);
    }

    public static byte[] a(byte[] r3, PublicKey r4) {
        if (r4 == null) goto L7;
        Cipher r1 = Cipher.getInstance("RSA/ECB/OAEPWITHSHA-1ANDMGF1PADDING");     // Catch: IllegalBlockSizeException -> L8 BadPaddingException -> L9 NoSuchPaddingException -> L10 InvalidKeyException -> L11 NoSuchAlgorithmException -> L12 UnsupportedEncodingException -> L13
        r1.init(1, r4);     // Catch: IllegalBlockSizeException -> L8 BadPaddingException -> L9 NoSuchPaddingException -> L10 InvalidKeyException -> L11 NoSuchAlgorithmException -> L12 UnsupportedEncodingException -> L13
        return r1.doFinal(r3);
    L7:
        throw new UnsupportedEncodingException("The loaded public key is null");     // Catch: IllegalBlockSizeException -> L8 BadPaddingException -> L9 NoSuchPaddingException -> L10 InvalidKeyException -> L11 NoSuchAlgorithmException -> L12 UnsupportedEncodingException -> L13
    L13:
        String r5 = "rsaEncrypt(): getBytes - Unsupported coding format!";
    L14:
        y.f("hmsSdk", r5);
        return new byte[0];
    L11:
        r5 = "rsaEncrypt(): init - Invalid key!";
    L12:
        r5 = "rsaEncrypt(): getInstance - No such algorithm,transformation";
    L9:
        r5 = "rsaEncrypt():False filling parameters!";
    L8:
        r5 = "rsaEncrypt(): doFinal - The provided block is not filled with";
    L10:
        r5 = "rsaEncrypt():  No such filling parameters ";
        goto L14
    }
}
