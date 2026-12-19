package org.conscrypt;

import java.io.ByteArrayOutputStream;
import java.security.InvalidKeyException;
import java.security.InvalidParameterException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.SignatureException;
import java.security.SignatureSpi;

/* JADX INFO: loaded from: classes12.dex */
public class OpenSSLSignatureRawECDSA extends SignatureSpi {
    private ByteArrayOutputStream buffer;
    private OpenSSLKey key;

    public OpenSSLSignatureRawECDSA() {
        this.buffer = new ByteArrayOutputStream();
    }

    private static OpenSSLKey verifyKey(OpenSSLKey r2) throws InvalidKeyException {
        if (NativeCrypto.EVP_PKEY_type(r2.getNativeRef()) != 408) goto L6;
        return r2;
    L6:
        throw new InvalidKeyException("Non-EC key used to initialize EC signature.");
    }

    @Override // java.security.SignatureSpi
    protected Object engineGetParameter(String r1) throws InvalidParameterException {
        return null;
    }

    @Override // java.security.SignatureSpi
    protected void engineInitSign(PrivateKey r1) throws InvalidKeyException {
        this.key = verifyKey(OpenSSLKey.fromPrivateKey(r1));
    }

    @Override // java.security.SignatureSpi
    protected void engineInitVerify(PublicKey r1) throws InvalidKeyException {
        this.key = verifyKey(OpenSSLKey.fromPublicKey(r1));
    }

    @Override // java.security.SignatureSpi
    protected void engineSetParameter(String r1, Object r2) throws InvalidParameterException {
    }

    @Override // java.security.SignatureSpi
    protected byte[] engineSign() throws SignatureException {
        OpenSSLKey r0 = this.key;
        if (r0 == null) goto L22;
        int r1 = NativeCrypto.ECDSA_size(r0.getNativeRef());
        byte[] r2 = new byte[r1];
        int r3 = NativeCrypto.ECDSA_sign(this.buffer.toByteArray(), r2, this.key.getNativeRef());     // Catch: Throwable -> L14 Exception -> L16
        if (r3 < 0) goto L13;
        if (r3 == r1) goto L10;
        byte[] r4 = new byte[r3];     // Catch: Throwable -> L14 Exception -> L16
        System.arraycopy(r2, 0, r4, 0, r3);     // Catch: Throwable -> L14 Exception -> L16
        r2 = r4;
    L10:
        this.buffer.reset();
        return r2;
    L13:
        throw new SignatureException("Could not compute signature.");     // Catch: Throwable -> L14 Exception -> L16
    L16:
        e = move-exception;
        throw new SignatureException(e);     // Catch: Throwable -> L14
    L14:
        th = move-exception;
        this.buffer.reset();
        throw th;
    L22:
        throw new SignatureException("No key provided");
    }

    @Override // java.security.SignatureSpi
    protected void engineUpdate(byte r2) {
        this.buffer.write(r2);
    }

    @Override // java.security.SignatureSpi
    protected void engineUpdate(byte[] r2, int r3, int r4) {
        this.buffer.write(r2, r3, r4);
    }

    @Override // java.security.SignatureSpi
    protected boolean engineVerify(byte[] r3) throws SignatureException {
        if (this.key == null) goto L23;
        int r4 = NativeCrypto.ECDSA_verify(this.buffer.toByteArray(), r3, this.key.getNativeRef());     // Catch: Throwable -> L15 Exception -> L17
        if (r4 == (-1)) goto L14;
        boolean r0 = true;
        if (r4 == 1) goto L11;
        r0 = false;
    L11:
        this.buffer.reset();
        return r0;
    L14:
        throw new SignatureException("Could not verify signature.");     // Catch: Throwable -> L15 Exception -> L17
    L17:
        e = move-exception;
        throw new SignatureException(e);     // Catch: Throwable -> L15
    L15:
        th = move-exception;
        this.buffer.reset();
        throw th;
    L23:
        throw new SignatureException("No key provided");
    }
}
