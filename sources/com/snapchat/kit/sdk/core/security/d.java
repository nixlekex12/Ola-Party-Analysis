package com.snapchat.kit.sdk.core.security;

import android.content.Context;
import android.security.KeyPairGeneratorSpec;
import android.util.Base64;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.math.BigInteger;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.KeyFactory;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.UnrecoverableEntryException;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.RSAPublicKeySpec;
import java.util.Calendar;
import java.util.Date;
import java.util.Objects;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.security.auth.x500.X500Principal;
import okio.Segment;

/* JADX INFO: loaded from: classes4.dex */
public class d implements EncryptDecryptAlgorithm {
    private final KeyPair a;

    /* JADX INFO: renamed from: com.snapchat.kit.sdk.core.security.d$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    public static class a {
        String a;
        String b;

        private a(String r1, String r2) {
            this.a = r1;
            this.b = r2;
        }

        /* synthetic */ a(String r1, String r2, AnonymousClass1 r3) {
            this(r1, r2);
        }

        public boolean equals(Object r4) {
            if ((r4 instanceof a) == true) goto L5;
            return false;
        L5:
            a r5 = (a) r4;
            if (Objects.equals(this.a, r5.a) == true) goto L8;
            return false;
        L8:
            if (Objects.equals(this.b, r5.b) == false) goto L12;
            return true;
        L12:
            return false;
        }
    }

    public d(KeyStore r1, Context r2, @Nullable a r3) throws NoSuchAlgorithmException, NoSuchProviderException, UnrecoverableEntryException, InvalidAlgorithmParameterException, KeyStoreException {
        this.a = a(r1, r2, r3);
    }

    private String a(@NonNull String r4) throws NoSuchAlgorithmException, NoSuchPaddingException, InvalidKeyException, IllegalBlockSizeException, BadPaddingException {
        Cipher r0 = Cipher.getInstance("RSA/None/NoPadding");
        r0.init(1, this.a.getPublic());
        return Base64.encodeToString(r0.doFinal(r4.getBytes()), 0);
    }

    private static KeyPair a(KeyStore r5, Context r6, @Nullable a r7) throws NoSuchAlgorithmException, NoSuchProviderException, UnrecoverableEntryException, InvalidAlgorithmParameterException, KeyStoreException {
        if (r7 != null) goto L5;
    L12:
        Calendar r8 = Calendar.getInstance();
        Date r2 = r8.getTime();
        r8.add(1, 1);
        Date r9 = r8.getTime();
        KeyPairGenerator r10 = KeyPairGenerator.getInstance("RSA", r5.getType());
        r10.initialize(new KeyPairGeneratorSpec.Builder(r6).setAlias("SnapConnectSDK.RSA").setStartDate(r2).setEndDate(r9).setSubject(new X500Principal("CN=SnapConnectSDK.RSA")).setSerialNumber(BigInteger.ONE).setKeySize(Segment.SIZE).build());
        return r10.generateKeyPair();
    L5:
        if (r7.a == null) goto L12;
        if (r7.b == null) goto L12;
        if (r5.containsAlias("SnapConnectSDK.RSA") == false) goto L12;
        RSAPublicKeySpec r3 = new RSAPublicKeySpec(new BigInteger(r7.a), new BigInteger(r7.b));     // Catch: InvalidKeySpecException -> L14
        return new KeyPair(KeyFactory.getInstance("RSA").generatePublic(r3), ((KeyStore.PrivateKeyEntry) r5.getEntry("SnapConnectSDK.RSA", null)).getPrivateKey());
    }

    private String b(@NonNull String r4) throws NoSuchAlgorithmException, NoSuchPaddingException, InvalidKeyException, IllegalBlockSizeException, BadPaddingException {
        Cipher r0 = Cipher.getInstance("RSA/None/NoPadding");
        r0.init(2, this.a.getPrivate());
        return new String(r0.doFinal(Base64.decode(r4, 0)));
    }

    @NonNull
    public a a() {
        RSAPublicKey r0 = (RSAPublicKey) this.a.getPublic();
        return new a(r0.getModulus().toString(), r0.getPublicExponent().toString(), null);
    }

    @Override // com.snapchat.kit.sdk.core.security.EncryptDecryptAlgorithm
    public String decrypt(@Nullable String r2) {
        if (r2 != null) goto L8;
        return null;
    L8:
        return b(r2);
    L7:
        return null;
    }

    @Override // com.snapchat.kit.sdk.core.security.EncryptDecryptAlgorithm
    public String encrypt(@Nullable String r2) {
        if (r2 != null) goto L8;
        return null;
    L8:
        return a(r2);
    L7:
        return null;
    }
}
