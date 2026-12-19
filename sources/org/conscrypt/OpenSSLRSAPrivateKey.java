package org.conscrypt;

import java.io.IOException;
import java.io.NotSerializableException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.math.BigInteger;
import java.security.InvalidKeyException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.interfaces.RSAKey;
import java.security.interfaces.RSAPrivateKey;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.RSAPrivateKeySpec;

/* JADX INFO: loaded from: classes12.dex */
class OpenSSLRSAPrivateKey implements RSAPrivateKey, OpenSSLKeyHolder {
    private static final long serialVersionUID = 4872170254439578735L;
    transient boolean fetchedParams;
    transient OpenSSLKey key;
    BigInteger modulus;
    BigInteger privateExponent;

    public OpenSSLRSAPrivateKey(RSAPrivateKeySpec r1) throws InvalidKeySpecException {
        this(init(r1));
    }

    OpenSSLRSAPrivateKey(OpenSSLKey r1) {
        this.key = r1;
    }

    OpenSSLRSAPrivateKey(OpenSSLKey r1, byte[][] r2) {
        this(r1);
        readParams(r2);
        this.fetchedParams = true;
    }

    static OpenSSLKey getInstance(RSAPrivateKey r10) throws InvalidKeyException {
        if (r10.getFormat() == null) goto L5;
        BigInteger r0 = r10.getModulus();
        BigInteger r11 = r10.getPrivateExponent();
        if (r0 == null) goto L17;
        if (r11 == null) goto L15;
        return new OpenSSLKey(NativeCrypto.EVP_PKEY_new_RSA(r0.toByteArray(), null, r11.toByteArray(), null, null, null, null, null));
    L11:
        e = move-exception;
        throw new InvalidKeyException(e);
    L15:
        throw new InvalidKeyException("privateExponent == null");
    L17:
        throw new InvalidKeyException("modulus == null");
    L5:
        return wrapPlatformKey(r10);
    }

    static OpenSSLRSAPrivateKey getInstance(OpenSSLKey r2) {
        byte[][] r0 = NativeCrypto.get_RSA_private_params(r2.getNativeRef());
        if (r0[1] == null) goto L7;
        return new OpenSSLRSAPrivateCrtKey(r2, r0);
    L7:
        return new OpenSSLRSAPrivateKey(r2, r0);
    }

    private static OpenSSLKey init(RSAPrivateKeySpec r10) throws InvalidKeySpecException {
        BigInteger r0 = r10.getModulus();
        BigInteger r11 = r10.getPrivateExponent();
        if (r0 == null) goto L13;
        if (r11 == null) goto L11;
        return new OpenSSLKey(NativeCrypto.EVP_PKEY_new_RSA(r0.toByteArray(), null, r11.toByteArray(), null, null, null, null, null));
    L7:
        e = move-exception;
        throw new InvalidKeySpecException(e);
    L11:
        throw new InvalidKeySpecException("privateExponent == null");
    L13:
        throw new InvalidKeySpecException("modulus == null");
    }

    private void readObject(ObjectInputStream r10) throws IOException, ClassNotFoundException {
        r10.defaultReadObject();
        this.key = new OpenSSLKey(NativeCrypto.EVP_PKEY_new_RSA(this.modulus.toByteArray(), null, this.privateExponent.toByteArray(), null, null, null, null, null));
        this.fetchedParams = true;
    }

    static OpenSSLKey wrapJCAPrivateKeyForTLSStackOnly(PrivateKey r3, PublicKey r4) throws InvalidKeyException {
        if ((r3 instanceof RSAKey) == false) goto L7;
        RSAKey r0 = (RSAKey) r3;
    L5:
        BigInteger r1 = r0.getModulus();
    L10:
        if (r1 == null) goto L14;
        return new OpenSSLKey(NativeCrypto.getRSAPrivateKeyWrapper(r3, r1.toByteArray()), true);
    L14:
        throw new InvalidKeyException("RSA modulus not available. Private: " + r3 + ", public: " + r4);
    L7:
        if ((r4 instanceof RSAKey) == false) goto L9;
        r0 = (RSAKey) r4;
        goto L5
    L9:
        r1 = null;
        goto L10
    }

    static OpenSSLKey wrapPlatformKey(RSAPrivateKey r3) throws InvalidKeyException {
        OpenSSLKey r0 = Platform.wrapRsaKey(r3);
        if (r0 == null) goto L6;
        return r0;
    L6:
        return new OpenSSLKey(NativeCrypto.getRSAPrivateKeyWrapper(r3, r3.getModulus().toByteArray()), true);
    }

    private void writeObject(ObjectOutputStream r2) throws IOException {
        if (this.key.isHardwareBacked() == true) goto L7;
        ensureReadParams();
        r2.defaultWriteObject();
        return;
    L7:
        throw new NotSerializableException("Hardware backed keys can not be serialized");
    }

    final synchronized void ensureReadParams() {
        monitor-enter(this);
    L10:
        th = move-exception;
        throw th;
    L4:
        if (this.fetchedParams == false) goto L7;
        monitor-exit(this);
        return;
    L7:
        readParams(NativeCrypto.get_RSA_private_params(this.key.getNativeRef()));     // Catch: Throwable -> L10
        this.fetchedParams = true;     // Catch: Throwable -> L10
        monitor-exit(this);
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof OpenSSLRSAPrivateKey) == false) goto L10;
        return this.key.equals(((OpenSSLRSAPrivateKey) r5).getOpenSSLKey());
    L10:
        if ((r5 instanceof RSAPrivateKey) == false) goto L18;
        ensureReadParams();
        RSAPrivateKey r6 = (RSAPrivateKey) r5;
        if (this.modulus.equals(r6.getModulus()) == true) goto L14;
    L16:
        return false;
    L14:
        if (this.privateExponent.equals(r6.getPrivateExponent()) == false) goto L16;
        return true;
    L18:
        return false;
    }

    @Override // java.security.Key
    public final String getAlgorithm() {
        return "RSA";
    }

    @Override // java.security.Key
    public final byte[] getEncoded() {
        if (this.key.isHardwareBacked() == false) goto L7;
        return null;
    L7:
        return NativeCrypto.EVP_marshal_private_key(this.key.getNativeRef());
    }

    @Override // java.security.Key
    public final String getFormat() {
        if (this.key.isHardwareBacked() == false) goto L6;
        return null;
    L6:
        return "PKCS#8";
    }

    @Override // java.security.interfaces.RSAKey
    public final BigInteger getModulus() {
        ensureReadParams();
        return this.modulus;
    }

    @Override // org.conscrypt.OpenSSLKeyHolder
    public OpenSSLKey getOpenSSLKey() {
        return this.key;
    }

    @Override // java.security.interfaces.RSAPrivateKey
    public final BigInteger getPrivateExponent() {
        if (this.key.isHardwareBacked() == true) goto L7;
        ensureReadParams();
        return this.privateExponent;
    L7:
        throw new UnsupportedOperationException("Private exponent cannot be extracted");
    }

    public int hashCode() {
        ensureReadParams();
        int r1 = 3 + this.modulus.hashCode();
        BigInteger r0 = this.privateExponent;
        if (r0 != null) goto L5;
        return r1;
    L5:
        return (r1 * 7) + r0.hashCode();
    }

    void readParams(byte[][] r4) {
        if (r4[0] == null) goto L16;
        if (r4[2] == null) goto L7;
    L11:
        this.modulus = new BigInteger(r4[0]);
        if (r4[2] == null) goto L17;
        this.privateExponent = new BigInteger(r4[2]);
        return;
    L17:
        return;
    L7:
        if (this.key.isHardwareBacked() == true) goto L11;
        throw new NullPointerException("privateExponent == null");
    L16:
        throw new NullPointerException("modulus == null");
    }

    public String toString() {
        StringBuilder r0 = new StringBuilder("OpenSSLRSAPrivateKey{");
        ensureReadParams();
        r0.append("modulus=");
        r0.append(this.modulus.toString(16));
        return r0.toString();
    }
}
