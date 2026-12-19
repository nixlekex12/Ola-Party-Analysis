package org.conscrypt;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.math.BigInteger;
import java.security.InvalidKeyException;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.RSAPublicKeySpec;

/* JADX INFO: loaded from: classes12.dex */
public class OpenSSLRSAPublicKey implements RSAPublicKey, OpenSSLKeyHolder {
    private static final long serialVersionUID = 123125005824688292L;
    private transient boolean fetchedParams;
    private transient OpenSSLKey key;
    private BigInteger modulus;
    private BigInteger publicExponent;

    OpenSSLRSAPublicKey(RSAPublicKeySpec r11) throws InvalidKeySpecException {
        this.key = new OpenSSLKey(NativeCrypto.EVP_PKEY_new_RSA(r11.getModulus().toByteArray(), r11.getPublicExponent().toByteArray(), null, null, null, null, null, null));     // Catch: Exception -> L5
        return;
    L5:
        e = move-exception;
        throw new InvalidKeySpecException(e);
    }

    OpenSSLRSAPublicKey(OpenSSLKey r1) {
        this.key = r1;
    }

    private synchronized void ensureReadParams() {
        monitor-enter(this);
    L10:
        th = move-exception;
        throw th;
    L4:
        if (this.fetchedParams == false) goto L7;
        monitor-exit(this);
        return;
    L7:
        byte[][] r0 = NativeCrypto.get_RSA_public_params(this.key.getNativeRef());     // Catch: Throwable -> L10
        this.modulus = new BigInteger(r0[0]);     // Catch: Throwable -> L10
        this.publicExponent = new BigInteger(r0[1]);     // Catch: Throwable -> L10
        this.fetchedParams = true;     // Catch: Throwable -> L10
        monitor-exit(this);
    }

    static OpenSSLKey getInstance(RSAPublicKey r10) throws InvalidKeyException {
        return new OpenSSLKey(NativeCrypto.EVP_PKEY_new_RSA(r10.getModulus().toByteArray(), r10.getPublicExponent().toByteArray(), null, null, null, null, null, null));
    L4:
        e = move-exception;
        throw new InvalidKeyException(e);
    }

    private void readObject(ObjectInputStream r10) throws IOException, ClassNotFoundException {
        r10.defaultReadObject();
        this.key = new OpenSSLKey(NativeCrypto.EVP_PKEY_new_RSA(this.modulus.toByteArray(), this.publicExponent.toByteArray(), null, null, null, null, null, null));
        this.fetchedParams = true;
    }

    private void writeObject(ObjectOutputStream r1) throws IOException {
        ensureReadParams();
        r1.defaultWriteObject();
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof OpenSSLRSAPublicKey) == false) goto L11;
        if (this.key.equals(((OpenSSLRSAPublicKey) r5).getOpenSSLKey()) == false) goto L11;
        return true;
    L11:
        if ((r5 instanceof RSAPublicKey) == true) goto L13;
        return false;
    L13:
        ensureReadParams();
        RSAPublicKey r6 = (RSAPublicKey) r5;
        if (this.modulus.equals(r6.getModulus()) == true) goto L16;
    L18:
        return false;
    L16:
        if (this.publicExponent.equals(r6.getPublicExponent()) == false) goto L18;
        return true;
    }

    @Override // java.security.Key
    public String getAlgorithm() {
        return "RSA";
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        return NativeCrypto.EVP_marshal_public_key(this.key.getNativeRef());
    }

    @Override // java.security.Key
    public String getFormat() {
        return "X.509";
    }

    @Override // java.security.interfaces.RSAKey
    public BigInteger getModulus() {
        ensureReadParams();
        return this.modulus;
    }

    @Override // org.conscrypt.OpenSSLKeyHolder
    public OpenSSLKey getOpenSSLKey() {
        return this.key;
    }

    @Override // java.security.interfaces.RSAPublicKey
    public BigInteger getPublicExponent() {
        ensureReadParams();
        return this.publicExponent;
    }

    public int hashCode() {
        ensureReadParams();
        return this.modulus.hashCode() ^ this.publicExponent.hashCode();
    }

    public String toString() {
        ensureReadParams();
        return "OpenSSLRSAPublicKey{modulus=" + this.modulus.toString(16) + ",publicExponent=" + this.publicExponent.toString(16) + '}';
    }
}
