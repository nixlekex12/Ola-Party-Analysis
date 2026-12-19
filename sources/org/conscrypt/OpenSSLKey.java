package org.conscrypt;

import java.io.InputStream;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.interfaces.ECPrivateKey;
import java.security.interfaces.RSAPrivateKey;
import java.security.spec.ECParameterSpec;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.X509EncodedKeySpec;

/* JADX INFO: loaded from: classes12.dex */
final class OpenSSLKey {
    private final NativeRef.EVP_PKEY ctx;
    private final boolean hardwareBacked;
    private final boolean wrapped;

    OpenSSLKey(long r2) {
        this(r2, false);
    }

    OpenSSLKey(long r2, boolean r4) {
        this(r2, r4, false);
    }

    OpenSSLKey(long r2, boolean r4, boolean r5) {
        this.ctx = new NativeRef.EVP_PKEY(r2);
        this.wrapped = r4;
        this.hardwareBacked = r5;
    }

    static OpenSSLKey fromECPrivateKeyForTLSStackOnly(PrivateKey r1, ECParameterSpec r2) throws InvalidKeyException {
        OpenSSLKey r0 = getOpenSSLKey(r1);
        if (r0 == null) goto L5;
        return r0;
    L5:
        OpenSSLKey r3 = fromKeyMaterial(r1);
        if (r3 == null) goto L9;
        return r3;
    L9:
        return OpenSSLECPrivateKey.wrapJCAPrivateKeyForTLSStackOnly(r1, r2);
    }

    private static OpenSSLKey fromKeyMaterial(PrivateKey r3) throws InvalidKeyException {
        if ("PKCS#8".equals(r3.getFormat()) == true) goto L5;
        return null;
    L5:
        byte[] r4 = r3.getEncoded();
        if (r4 != null) goto L13;
        return null;
    L13:
        return new OpenSSLKey(NativeCrypto.EVP_parse_private_key(r4));
    L10:
        e = move-exception;
        throw new InvalidKeyException(e);
    }

    static OpenSSLKey fromPrivateKey(PrivateKey r3) throws InvalidKeyException {
        if ((r3 instanceof OpenSSLKeyHolder) == true) goto L5;
        String r0 = r3.getFormat();
        if (r0 != null) goto L11;
        return wrapPrivateKey(r3);
    L11:
        if ("PKCS#8".equals(r3.getFormat()) == false) goto L22;
        if (r3.getEncoded() == null) goto L20;
        return new OpenSSLKey(NativeCrypto.EVP_parse_private_key(r3.getEncoded()));
    L16:
        e = move-exception;
        throw new InvalidKeyException(e);
    L20:
        throw new InvalidKeyException("Key encoding is null");
    L22:
        throw new InvalidKeyException("Unknown key format " + r0);
    L5:
        return ((OpenSSLKeyHolder) r3).getOpenSSLKey();
    }

    static OpenSSLKey fromPrivateKeyForTLSStackOnly(PrivateKey r1, PublicKey r2) throws InvalidKeyException {
        OpenSSLKey r0 = getOpenSSLKey(r1);
        if (r0 == null) goto L5;
        return r0;
    L5:
        OpenSSLKey r3 = fromKeyMaterial(r1);
        if (r3 == null) goto L9;
        return r3;
    L9:
        return wrapJCAPrivateKeyForTLSStackOnly(r1, r2);
    }

    static OpenSSLKey fromPrivateKeyPemInputStream(InputStream r5) throws InvalidKeyException {
        OpenSSLBIOInputStream r0 = new OpenSSLBIOInputStream(r5, true);
        long r1 = NativeCrypto.PEM_read_bio_PrivateKey(r0.getBioContext());     // Catch: Throwable -> L11 Exception -> L13
        if (r1 != 0) goto L8;
        r0.release();
        return null;
    L8:
        OpenSSLKey r6 = new OpenSSLKey(r1);     // Catch: Throwable -> L11 Exception -> L13
        r0.release();
        return r6;
    L11:
        th = move-exception;
        r0.release();
        throw th;
    L13:
        e = move-exception;
        throw new InvalidKeyException(e);     // Catch: Throwable -> L11
    }

    static OpenSSLKey fromPublicKey(PublicKey r3) throws InvalidKeyException {
        if ((r3 instanceof OpenSSLKeyHolder) == false) goto L7;
        return ((OpenSSLKeyHolder) r3).getOpenSSLKey();
    L7:
        if ("X.509".equals(r3.getFormat()) == false) goto L18;
        if (r3.getEncoded() == null) goto L16;
        return new OpenSSLKey(NativeCrypto.EVP_parse_public_key(r3.getEncoded()));
    L12:
        e = move-exception;
        throw new InvalidKeyException(e);
    L16:
        throw new InvalidKeyException("Key encoding is null");
    L18:
        throw new InvalidKeyException("Unknown key format " + r3.getFormat());
    }

    static OpenSSLKey fromPublicKeyPemInputStream(InputStream r5) throws InvalidKeyException {
        OpenSSLBIOInputStream r0 = new OpenSSLBIOInputStream(r5, true);
        long r1 = NativeCrypto.PEM_read_bio_PUBKEY(r0.getBioContext());     // Catch: Throwable -> L11 Exception -> L13
        if (r1 != 0) goto L8;
        r0.release();
        return null;
    L8:
        OpenSSLKey r6 = new OpenSSLKey(r1);     // Catch: Throwable -> L11 Exception -> L13
        r0.release();
        return r6;
    L11:
        th = move-exception;
        r0.release();
        throw th;
    L13:
        e = move-exception;
        throw new InvalidKeyException(e);     // Catch: Throwable -> L11
    }

    private static OpenSSLKey getOpenSSLKey(PrivateKey r2) {
        if ((r2 instanceof OpenSSLKeyHolder) == false) goto L7;
        return ((OpenSSLKeyHolder) r2).getOpenSSLKey();
    L7:
        if ("RSA".equals(r2.getAlgorithm()) == true) goto L9;
        return null;
    L9:
        return Platform.wrapRsaKey(r2);
    }

    static PrivateKey getPrivateKey(PKCS8EncodedKeySpec r3, int r4) throws InvalidKeySpecException {
        OpenSSLKey r0 = new OpenSSLKey(NativeCrypto.EVP_parse_private_key(r3.getEncoded()));     // Catch: Exception -> L12
        if (NativeCrypto.EVP_PKEY_type(r0.getNativeRef()) != r4) goto L11;
        return r0.getPrivateKey();
    L7:
        e = move-exception;
        throw new InvalidKeySpecException(e);
    L11:
        throw new InvalidKeySpecException("Unexpected key type");
    L12:
        e = move-exception;
        throw new InvalidKeySpecException(e);
    }

    static PublicKey getPublicKey(X509EncodedKeySpec r3, int r4) throws InvalidKeySpecException {
        OpenSSLKey r0 = new OpenSSLKey(NativeCrypto.EVP_parse_public_key(r3.getEncoded()));     // Catch: Exception -> L12
        if (NativeCrypto.EVP_PKEY_type(r0.getNativeRef()) != r4) goto L11;
        return r0.getPublicKey();
    L7:
        e = move-exception;
        throw new InvalidKeySpecException(e);
    L11:
        throw new InvalidKeySpecException("Unexpected key type");
    L12:
        e = move-exception;
        throw new InvalidKeySpecException(e);
    }

    private static OpenSSLKey wrapJCAPrivateKeyForTLSStackOnly(PrivateKey r2, PublicKey r3) throws InvalidKeyException {
        String r0 = r2.getAlgorithm();
        if ("RSA".equals(r0) == false) goto L7;
        return OpenSSLRSAPrivateKey.wrapJCAPrivateKeyForTLSStackOnly(r2, r3);
    L7:
        if ("EC".equals(r0) == false) goto L11;
        return OpenSSLECPrivateKey.wrapJCAPrivateKeyForTLSStackOnly(r2, r3);
    L11:
        throw new InvalidKeyException("Unsupported key algorithm: " + r0);
    }

    private static OpenSSLKey wrapPrivateKey(PrivateKey r3) throws InvalidKeyException {
        if ((r3 instanceof RSAPrivateKey) == false) goto L7;
        return OpenSSLRSAPrivateKey.wrapPlatformKey((RSAPrivateKey) r3);
    L7:
        if ((r3 instanceof ECPrivateKey) == false) goto L11;
        return OpenSSLECPrivateKey.wrapPlatformKey((ECPrivateKey) r3);
    L11:
        throw new InvalidKeyException("Unknown key type: " + r3.toString());
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof OpenSSLKey) == true) goto L8;
        return false;
    L8:
        OpenSSLKey r6 = (OpenSSLKey) r5;
        if (this.ctx.equals(r6.getNativeRef()) == false) goto L12;
        return true;
    L12:
        if (NativeCrypto.EVP_PKEY_cmp(this.ctx, r6.getNativeRef()) == 1) goto L16;
        return false;
    L16:
        return true;
    }

    NativeRef.EVP_PKEY getNativeRef() {
        return this.ctx;
    }

    PrivateKey getPrivateKey() throws NoSuchAlgorithmException {
        int r0 = NativeCrypto.EVP_PKEY_type(this.ctx);
        if (r0 == 6) goto L11;
        if (r0 != 408) goto L9;
        return new OpenSSLECPrivateKey(this);
    L9:
        throw new NoSuchAlgorithmException("unknown PKEY type");
    L11:
        return new OpenSSLRSAPrivateKey(this);
    }

    PublicKey getPublicKey() throws NoSuchAlgorithmException {
        int r0 = NativeCrypto.EVP_PKEY_type(this.ctx);
        if (r0 == 6) goto L11;
        if (r0 != 408) goto L9;
        return new OpenSSLECPublicKey(this);
    L9:
        throw new NoSuchAlgorithmException("unknown PKEY type");
    L11:
        return new OpenSSLRSAPublicKey(this);
    }

    public int hashCode() {
        return this.ctx.hashCode();
    }

    boolean isHardwareBacked() {
        return this.hardwareBacked;
    }

    boolean isWrapped() {
        return this.wrapped;
    }
}
