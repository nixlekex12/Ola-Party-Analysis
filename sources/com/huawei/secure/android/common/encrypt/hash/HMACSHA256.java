package com.huawei.secure.android.common.encrypt.hash;

import android.text.TextUtils;
import com.huawei.secure.android.common.encrypt.utils.HexUtil;
import com.huawei.secure.android.common.encrypt.utils.b;
import java.io.UnsupportedEncodingException;
import java.security.NoSuchAlgorithmException;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes4.dex */
public abstract class HMACSHA256 {
    static {
    }

    public HMACSHA256() {
    }

    public static byte[] hmacEncrypt(byte[] r4, byte[] r5) {
        if (r4 == null) goto L17;
        if (r5 == null) goto L17;
        if (r5.length >= 32) goto L18;
        String r6 = "hmac key length is not right";
    L9:
        b.b("HMACSHA256", r6);
        return new byte[0];
    L18:
        SecretKeySpec r2 = new SecretKeySpec(r5, "HmacSHA256");     // Catch: NoSuchAlgorithmException -> L13 Throwable -> L15
        Mac r7 = Mac.getInstance(r2.getAlgorithm());     // Catch: NoSuchAlgorithmException -> L13 Throwable -> L15
        r7.init(r2);     // Catch: NoSuchAlgorithmException -> L13 Throwable -> L15
        return r7.doFinal(r4);
    L15:
        e = move-exception;
        r6 = "hmacsha256 encrypt exception" + e.getMessage();
    L17:
        r6 = "content or key is null.";
        goto L9
    }

    public static String hmacSHA256Encrypt(String r1, String r2) {
        if (TextUtils.isEmpty(r1) == false) goto L5;
        return "";
    L5:
        if (TextUtils.isEmpty(r2) == false) goto L8;
        return "";
    L8:
        return hmacSHA256Encrypt(r1, HexUtil.hexStr2ByteArray(r2));
    }

    public static String hmacSHA256Encrypt(String r4, byte[] r5) {
        if (TextUtils.isEmpty(r4) == true) goto L16;
        if (r5 == null) goto L16;
        if (r5.length >= 32) goto L17;
        b.b("HMACSHA256", "hmac key length is not right");
        return "";
    L17:
        byte[] r6 = r4.getBytes("UTF-8");     // Catch: UnsupportedEncodingException -> L12
    L15:
        return HexUtil.byteArray2HexStr(hmacEncrypt(r6, r5));
    L12:
        e = move-exception;
        b.b("HMACSHA256", "hmacsha256 encrypt exception" + e.getMessage());
        r6 = new byte[0];
    L16:
        return "";
    }
}
