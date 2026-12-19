package com.tradplus.ads.base.network;

import android.util.Base64;
import android.util.Log;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes4.dex */
public class AESUtils {
    private static String ALGORITHM = "AES";
    private static String CIPHER_TRANSFORMATION = "AES/ECB/PKCS5Padding";
    private String uuid;

    static {
    }

    public AESUtils(String r1) {
        this.uuid = r1;
    }

    public String decrypt(String r4) {
        SecretKeySpec r0 = new SecretKeySpec(this.uuid.getBytes("UTF-8"), ALGORITHM);     // Catch: Throwable -> L4
        Cipher r1 = Cipher.getInstance(CIPHER_TRANSFORMATION);     // Catch: Throwable -> L4
        r1.init(2, r0);     // Catch: Throwable -> L4
        return new String(r1.doFinal(Base64.decode(r4, 0)));
    L4:
        th = move-exception;
        th.printStackTrace();
        return null;
    }

    public String encrypt(String r4) {
        SecretKeySpec r0 = new SecretKeySpec(this.uuid.getBytes("UTF-8"), ALGORITHM);     // Catch: Throwable -> L4
        Cipher r1 = Cipher.getInstance(CIPHER_TRANSFORMATION);     // Catch: Throwable -> L4
        r1.init(1, r0);     // Catch: Throwable -> L4
        return Base64.encodeToString(r1.doFinal(r4.getBytes()), 0).replace("\n", "");
    L4:
        th = move-exception;
        th.printStackTrace();
        return null;
    }

    public void testAES() {
        Log.i("AESUtils", "uuid = " + this.uuid);
        String r0 = encrypt("1234567890ABCDEFGHIJKLMNOPQRSTUV");
        Log.i("AESUtils", "encodeStr = " + r0);
        Log.i("AESUtils", "decodeStr = " + decrypt(r0));
    }
}
