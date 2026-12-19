package org.conscrypt;

import java.io.IOException;
import java.io.NotSerializableException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.security.InvalidKeyException;
import java.security.interfaces.ECPublicKey;
import java.security.spec.ECParameterSpec;
import java.security.spec.ECPoint;
import java.security.spec.ECPublicKeySpec;
import java.security.spec.InvalidKeySpecException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes12.dex */
final class OpenSSLECPublicKey implements ECPublicKey, OpenSSLKeyHolder {
    private static final long serialVersionUID = 3215842926808298020L;
    protected transient OpenSSLECGroupContext group;
    protected transient OpenSSLKey key;

    OpenSSLECPublicKey(ECPublicKeySpec r4) throws InvalidKeySpecException {
        OpenSSLECGroupContext r0 = OpenSSLECGroupContext.getInstance(r4.getParams());     // Catch: Exception -> L5
        this.group = r0;     // Catch: Exception -> L5
        OpenSSLECPointContext r5 = OpenSSLECPointContext.getInstance(r0, r4.getW());     // Catch: Exception -> L5
        this.key = new OpenSSLKey(NativeCrypto.EVP_PKEY_new_EC_KEY(this.group.getNativeRef(), r5.getNativeRef(), null));     // Catch: Exception -> L5
        return;
    L5:
        e = move-exception;
        throw new InvalidKeySpecException(e);
    }

    OpenSSLECPublicKey(OpenSSLECGroupContext r1, OpenSSLKey r2) {
        this.group = r1;
        this.key = r2;
    }

    OpenSSLECPublicKey(OpenSSLKey r5) {
        this.group = new OpenSSLECGroupContext(new NativeRef.EC_GROUP(NativeCrypto.EC_KEY_get1_group(r5.getNativeRef())));
        this.key = r5;
    }

    static OpenSSLKey getInstance(ECPublicKey r4) throws InvalidKeyException {
        OpenSSLECGroupContext r0 = OpenSSLECGroupContext.getInstance(r4.getParams());     // Catch: Exception -> L4
        OpenSSLECPointContext r5 = OpenSSLECPointContext.getInstance(r0, r4.getW());     // Catch: Exception -> L4
        return new OpenSSLKey(NativeCrypto.EVP_PKEY_new_EC_KEY(r0.getNativeRef(), r5.getNativeRef(), null));
    L4:
        e = move-exception;
        throw new InvalidKeyException(e);
    }

    private ECPoint getPublicKey() {
        return new OpenSSLECPointContext(this.group, new NativeRef.EC_POINT(NativeCrypto.EC_KEY_get_public_key(this.key.getNativeRef()))).getECPoint();
    }

    private void readObject(ObjectInputStream r4) throws IOException, ClassNotFoundException {
        r4.defaultReadObject();
        this.key = new OpenSSLKey(NativeCrypto.EVP_parse_public_key((byte[]) r4.readObject()));     // Catch: OpenSSLX509CertificateFactory.ParsingException -> L6
        this.group = new OpenSSLECGroupContext(new NativeRef.EC_GROUP(NativeCrypto.EC_KEY_get1_group(this.key.getNativeRef())));
        return;
    L6:
        e = move-exception;
        throw new IOException(e);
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
        if ((r6 instanceof OpenSSLECPublicKey) == false) goto L10;
        return this.key.equals(((OpenSSLECPublicKey) r6).key);
    L10:
        if ((r6 instanceof ECPublicKey) == true) goto L12;
        return false;
    L12:
        ECPublicKey r7 = (ECPublicKey) r6;
        if (getPublicKey().equals(r7.getW()) == true) goto L15;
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
        return NativeCrypto.EVP_marshal_public_key(this.key.getNativeRef());
    }

    @Override // java.security.Key
    public String getFormat() {
        return "X.509";
    }

    @Override // org.conscrypt.OpenSSLKeyHolder
    public OpenSSLKey getOpenSSLKey() {
        return this.key;
    }

    @Override // java.security.interfaces.ECKey
    public ECParameterSpec getParams() {
        return this.group.getECParameterSpec();
    }

    @Override // java.security.interfaces.ECPublicKey
    public ECPoint getW() {
        return getPublicKey();
    }

    public int hashCode() {
        return Arrays.hashCode(NativeCrypto.EVP_marshal_public_key(this.key.getNativeRef()));
    }

    public String toString() {
        return NativeCrypto.EVP_PKEY_print_public(this.key.getNativeRef());
    }
}
