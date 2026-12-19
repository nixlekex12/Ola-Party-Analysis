package org.conscrypt;

import java.security.InvalidKeyException;
import java.security.InvalidParameterException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.SignatureException;
import java.security.SignatureSpi;
import java.security.interfaces.RSAPrivateCrtKey;
import java.security.interfaces.RSAPrivateKey;
import java.security.interfaces.RSAPublicKey;

/* JADX INFO: loaded from: classes12.dex */
public final class OpenSSLSignatureRawRSA extends SignatureSpi {
    private byte[] inputBuffer;
    private boolean inputIsTooLong;
    private int inputOffset;
    private OpenSSLKey key;

    public OpenSSLSignatureRawRSA() {
    }

    @Override // java.security.SignatureSpi
    protected Object engineGetParameter(String r1) throws InvalidParameterException {
        return null;
    }

    @Override // java.security.SignatureSpi
    protected void engineInitSign(PrivateKey r2) throws InvalidKeyException {
        if ((r2 instanceof OpenSSLRSAPrivateKey) == false) goto L7;
        OpenSSLKey r3 = ((OpenSSLRSAPrivateKey) r2).getOpenSSLKey();
    L5:
        this.key = r3;
        this.inputBuffer = new byte[NativeCrypto.RSA_size(this.key.getNativeRef())];
        this.inputOffset = 0;
        return;
    L7:
        if ((r2 instanceof RSAPrivateCrtKey) == false) goto L10;
        r3 = OpenSSLRSAPrivateCrtKey.getInstance((RSAPrivateCrtKey) r2);
        goto L5
    L10:
        if ((r2 instanceof RSAPrivateKey) == false) goto L15;
        r3 = OpenSSLRSAPrivateKey.getInstance((RSAPrivateKey) r2);
        goto L5
    L15:
        throw new InvalidKeyException("Need RSA private key");
    }

    @Override // java.security.SignatureSpi
    protected void engineInitVerify(PublicKey r2) throws InvalidKeyException {
        if ((r2 instanceof OpenSSLRSAPublicKey) == false) goto L7;
        OpenSSLKey r3 = ((OpenSSLRSAPublicKey) r2).getOpenSSLKey();
    L5:
        this.key = r3;
        this.inputBuffer = new byte[NativeCrypto.RSA_size(this.key.getNativeRef())];
        this.inputOffset = 0;
        return;
    L7:
        if ((r2 instanceof RSAPublicKey) == false) goto L12;
        r3 = OpenSSLRSAPublicKey.getInstance((RSAPublicKey) r2);
        goto L5
    L12:
        throw new InvalidKeyException("Need RSA public key");
    }

    @Override // java.security.SignatureSpi
    protected void engineSetParameter(String r1, Object r2) throws InvalidParameterException {
    }

    @Override // java.security.SignatureSpi
    protected byte[] engineSign() throws SignatureException {
        OpenSSLKey r0 = this.key;
        if (r0 == null) goto L20;
        if (this.inputIsTooLong == true) goto L18;
        byte[] r1 = this.inputBuffer;
        byte[] r2 = new byte[r1.length];
        NativeCrypto.RSA_private_encrypt(this.inputOffset, r1, r2, r0.getNativeRef(), 1);     // Catch: Throwable -> L10 Exception -> L12
        this.inputOffset = 0;
        return r2;
    L12:
        e = move-exception;
        throw new SignatureException(e);     // Catch: Throwable -> L10
    L10:
        th = move-exception;
        this.inputOffset = 0;
        throw th;
    L18:
        throw new SignatureException("input length " + this.inputOffset + " != " + this.inputBuffer.length + " (modulus size)");
    L20:
        throw new SignatureException("Need RSA private key");
    }

    @Override // java.security.SignatureSpi
    protected void engineUpdate(byte r5) {
        int r0 = this.inputOffset;
        int r1 = r0 + 1;
        this.inputOffset = r1;
        byte[] r2 = this.inputBuffer;
        if (r1 <= r2.length) goto L6;
        this.inputIsTooLong = true;
        return;
    L6:
        r2[r0] = r5;
    }

    @Override // java.security.SignatureSpi
    protected void engineUpdate(byte[] r5, int r6, int r7) {
        int r0 = this.inputOffset;
        int r1 = r0 + r7;
        this.inputOffset = r1;
        byte[] r2 = this.inputBuffer;
        if (r1 <= r2.length) goto L6;
        this.inputIsTooLong = true;
        return;
    L6:
        System.arraycopy(r5, r6, r2, r0, r7);
    }

    @Override // java.security.SignatureSpi
    protected boolean engineVerify(byte[] r7) throws SignatureException {
        OpenSSLKey r0 = this.key;
        if (r0 == null) goto L37;
        if (this.inputIsTooLong == false) goto L7;
        return false;
    L7:
        int r1 = r7.length;
        byte[] r3 = this.inputBuffer;
        if (r1 > r3.length) goto L35;
        byte[] r2 = new byte[r3.length];
        boolean r4 = true;
        int r8 = NativeCrypto.RSA_public_decrypt(r7.length, r7, r2, r0.getNativeRef(), 1);     // Catch: Throwable -> L23 Exception -> L25 SignatureException -> L27
    L12:
        if (r8 == this.inputOffset) goto L15;
        r4 = false;
    L15:
        int r5 = 0;
    L16:
        if (r5 >= r8) goto L21;
        if (this.inputBuffer[r5] == r2[r5]) goto L20;
        r4 = false;
    L20:
        r5 = r5 + 1;
        goto L16
    L21:
        this.inputOffset = 0;
        return r4;
    L29:
        e = move-exception;
        throw new SignatureException(e);     // Catch: Throwable -> L23
    L27:
        e = move-exception;
        throw e;     // Catch: Throwable -> L23 Exception -> L29
    L25:
        this.inputOffset = 0;
        return false;
    L23:
        th = move-exception;
        this.inputOffset = 0;
        throw th;
    L35:
        throw new SignatureException("Input signature length is too large: " + r7.length + " > " + this.inputBuffer.length);
    L37:
        throw new SignatureException("Need RSA public key");
    }
}
