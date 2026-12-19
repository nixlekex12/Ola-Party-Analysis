package com.snapchat.kit.sdk.core.security;

import android.annotation.TargetApi;
import android.content.SharedPreferences;
import android.security.keystore.KeyGenParameterSpec$Builder;
import androidx.annotation.Nullable;
import java.security.InvalidAlgorithmParameterException;
import java.security.KeyStore;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes4.dex */
public class f {
    public static e a(SharedPreferences r2, EncryptDecryptAlgorithm r3, boolean r4) throws NoSuchAlgorithmException {
        SecretKey r1 = null;
        if (r4 == true) goto L7;
        String r5 = r2.getString("encoded_secret", null);
        if (r5 == null) goto L7;
        r1 = a(r5, 32, r3);
    L7:
        if (r1 != null) goto L9;
        boolean r6 = true;
        r1 = a();
        r2.edit().putString("encoded_secret", a(r1, r3)).apply();
    L11:
        return new e(r1, r6);
    L9:
        r6 = false;
        goto L11
    }

    @TargetApi(23)
    public static e a(KeyStore r4) throws NoSuchAlgorithmException, NoSuchProviderException, InvalidAlgorithmParameterException {
        if (r4.containsAlias("SnapConnectSDK.AES") == false) goto L7;
        return new e(((KeyStore.SecretKeyEntry) r4.getEntry("SnapConnectSDK.AES", null)).getSecretKey(), false);
    L7:
        KeyGenerator r5 = KeyGenerator.getInstance("AES", r4.getType());
        r5.init(com.appsflyer.e.a(com.huawei.secure.android.common.encrypt.keystore.aes.c.a(com.huawei.secure.android.common.encrypt.keystore.aes.b.a(com.huawei.secure.android.common.encrypt.keystore.aes.a.a(new KeyGenParameterSpec$Builder("SnapConnectSDK.AES", 3), new String[]{"GCM"}), new String[]{"NoPadding"}), 256)));
        return new e(r5.generateKey(), true);
    }

    @Nullable
    private static String a(SecretKey r1, EncryptDecryptAlgorithm r2) {
        return r2.encrypt(new String(r1.getEncoded()));
    }

    private static SecretKey a() throws NoSuchAlgorithmException {
        KeyGenerator r0 = KeyGenerator.getInstance("AES");
        r0.init(256);
        return r0.generateKey();
    }

    @Nullable
    private static SecretKey a(String r2, int r3, EncryptDecryptAlgorithm r4) {
        String r5 = r4.decrypt(r2);
        if (r5 != null) goto L7;
        return null;
    L7:
        return new SecretKeySpec(r5.getBytes(), r5.length() - r3, r3, "AES");
    }
}
