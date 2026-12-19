package org.conscrypt;

import java.io.IOException;
import java.io.NotSerializableException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.math.BigInteger;
import java.security.InvalidKeyException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.interfaces.ECKey;
import java.security.interfaces.ECPrivateKey;
import java.security.spec.ECParameterSpec;
import java.security.spec.ECPrivateKeySpec;
import java.security.spec.InvalidKeySpecException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes12.dex */
final class OpenSSLECPrivateKey implements ECPrivateKey, OpenSSLKeyHolder {
    private static final long serialVersionUID = -4036633595001083922L;
    protected transient OpenSSLECGroupContext group;
    protected transient OpenSSLKey key;

    OpenSSLECPrivateKey(ECPrivateKeySpec r4) throws InvalidKeySpecException {
        this.group = OpenSSLECGroupContext.getInstance(r4.getParams());     // Catch: Exception -> L5
        BigInteger r5 = r4.getS();     // Catch: Exception -> L5
        this.key = new OpenSSLKey(NativeCrypto.EVP_PKEY_new_EC_KEY(this.group.getNativeRef(), null, r5.toByteArray()));     // Catch: Exception -> L5
        return;
    L5:
        e = move-exception;
        throw new InvalidKeySpecException(e);
    }

    OpenSSLECPrivateKey(OpenSSLECGroupContext r1, OpenSSLKey r2) {
        this.group = r1;
        this.key = r2;
    }

    OpenSSLECPrivateKey(OpenSSLKey r5) {
        this.group = new OpenSSLECGroupContext(new NativeRef.EC_GROUP(NativeCrypto.EC_KEY_get1_group(r5.getNativeRef())));
        this.key = r5;
    }

    static OpenSSLKey getInstance(ECPrivateKey r4) throws InvalidKeyException {
        OpenSSLECGroupContext r0 = OpenSSLECGroupContext.getInstance(r4.getParams());     // Catch: Exception -> L8
        if (r4.getFormat() == null) goto L5;
        BigInteger r5 = r4.getS();     // Catch: Exception -> L8
        return new OpenSSLKey(NativeCrypto.EVP_PKEY_new_EC_KEY(r0.getNativeRef(), null, r5.toByteArray()));
    L5:
        return wrapPlatformKey(r4, r0);
    L8:
        e = move-exception;
        throw new InvalidKeyException(e);
    }

    private BigInteger getPrivateKey() {
        return new BigInteger(NativeCrypto.EC_KEY_get_private_key(this.key.getNativeRef()));
    }

    private void readObject(ObjectInputStream r4) throws IOException, ClassNotFoundException {
        r4.defaultReadObject();
        this.key = new OpenSSLKey(NativeCrypto.EVP_parse_private_key((byte[]) r4.readObject()));     // Catch: OpenSSLX509CertificateFactory.ParsingException -> L6
        this.group = new OpenSSLECGroupContext(new NativeRef.EC_GROUP(NativeCrypto.EC_KEY_get1_group(this.key.getNativeRef())));
        return;
    L6:
        e = move-exception;
        throw new IOException(e);
    }

    static OpenSSLKey wrapJCAPrivateKeyForTLSStackOnly(PrivateKey r3, PublicKey r4) throws InvalidKeyException {
        if ((r3 instanceof ECKey) == false) goto L7;
        ECKey r0 = (ECKey) r3;
    L5:
        ECParameterSpec r1 = r0.getParams();
    L10:
        if (r1 == null) goto L14;
        return wrapJCAPrivateKeyForTLSStackOnly(r3, r1);
    L14:
        throw new InvalidKeyException("EC parameters not available. Private: " + r3 + ", public: " + r4);
    L7:
        if ((r4 instanceof ECKey) == false) goto L9;
        r0 = (ECKey) r4;
        goto L5
    L9:
        r1 = null;
        goto L10
    }

    static OpenSSLKey wrapJCAPrivateKeyForTLSStackOnly(PrivateKey r2, ECParameterSpec r3) throws InvalidKeyException {
        if (r3 == null) goto L4;
    L6:
        if (r3 == null) goto L13;
        return new OpenSSLKey(NativeCrypto.getECPrivateKeyWrapper(r2, OpenSSLECGroupContext.getInstance(r3).getNativeRef()), true);
    L11:
        throw new InvalidKeyException("Invalid EC parameters: " + r3);
    L13:
        throw new InvalidKeyException("EC parameters not available: " + r2);
    L4:
        if ((r2 instanceof ECKey) == false) goto L6;
        r3 = ((ECKey) r2).getParams();
        goto L6
    }

    static OpenSSLKey wrapPlatformKey(ECPrivateKey r2) throws InvalidKeyException {
        return wrapPlatformKey(r2, OpenSSLECGroupContext.getInstance(r2.getParams()));
    L5:
        e = move-exception;
        throw new InvalidKeyException("Unknown group parameters", e);
    }

    private static OpenSSLKey wrapPlatformKey(ECPrivateKey r2, OpenSSLECGroupContext r3) throws InvalidKeyException {
        return new OpenSSLKey(NativeCrypto.getECPrivateKeyWrapper(r2, r3.getNativeRef()), true);
    }

    private void writeObject(ObjectOutputStream r2) throws IOException {
        if (this.key.isHardwareBacked() == true) goto L7;
        r2.defaultWriteObject();
        r2.writeObject(getEncoded());
        return;
    L7:
        throw new NotSerializableException("Hardware backed keys cannot be serialized");
    }

    public boolean equals(Object r6) {
        if (r6 != this) goto L6;
        return true;
    L6:
        if ((r6 instanceof OpenSSLECPrivateKey) == false) goto L10;
        return this.key.equals(((OpenSSLECPrivateKey) r6).key);
    L10:
        if ((r6 instanceof ECPrivateKey) == true) goto L12;
        return false;
    L12:
        ECPrivateKey r7 = (ECPrivateKey) r6;
        if (getPrivateKey().equals(r7.getS()) == true) goto L15;
        return false;
    L15:
        ECParameterSpec r1 = getParams();
        ECParameterSpec r8 = r7.getParams();
        if (r1.getCurve().equals(r8.getCurve()) == true) goto L18;
    L24:
        return false;
    L18:
        if (r1.getGenerator().equals(r8.getGenerator()) == false) goto L24;
        if (r1.getOrder().equals(r8.getOrder()) == false) goto L24;
        if (r1.getCofactor() != r8.getCofactor()) goto L24;
        return true;
    }

    @Override // java.security.Key
    public String getAlgorithm() {
        return "EC";
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        if (this.key.isHardwareBacked() == false) goto L7;
        return null;
    L7:
        return NativeCrypto.EVP_marshal_private_key(this.key.getNativeRef());
    }

    @Override // java.security.Key
    public String getFormat() {
        if (this.key.isHardwareBacked() == false) goto L6;
        return null;
    L6:
        return "PKCS#8";
    }

    @Override // org.conscrypt.OpenSSLKeyHolder
    public OpenSSLKey getOpenSSLKey() {
        return this.key;
    }

    @Override // java.security.interfaces.ECKey
    public ECParameterSpec getParams() {
        return this.group.getECParameterSpec();
    }

    @Override // java.security.interfaces.ECPrivateKey
    public BigInteger getS() {
        if (this.key.isHardwareBacked() == true) goto L7;
        return getPrivateKey();
    L7:
        throw new UnsupportedOperationException("Private key value S cannot be extracted");
    }

    public int hashCode() {
        return Arrays.hashCode(NativeCrypto.EVP_marshal_private_key(this.key.getNativeRef()));
    }

    public String toString() {
        return "OpenSSLECPrivateKey{params={" + NativeCrypto.EVP_PKEY_print_params(this.key.getNativeRef()) + "}}";
    }
}
