package org.conscrypt;

import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import javax.crypto.KeyAgreementSpi;
import javax.crypto.SecretKey;
import javax.crypto.ShortBufferException;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes12.dex */
public final class OpenSSLECDHKeyAgreement extends KeyAgreementSpi {
    private int mExpectedResultLength;
    private OpenSSLKey mOpenSslPrivateKey;
    private byte[] mResult;

    public OpenSSLECDHKeyAgreement() {
    }

    private void checkCompleted() {
        if (this.mResult == null) goto L6;
        return;
    L6:
        throw new IllegalStateException("Key agreement not completed");
    }

    @Override // javax.crypto.KeyAgreementSpi
    public Key engineDoPhase(Key r4, boolean r5) throws InvalidKeyException {
        if (this.mOpenSslPrivateKey == null) goto L28;
        if (r5 == false) goto L26;
        if (r4 == null) goto L24;
        if ((r4 instanceof PublicKey) == false) goto L22;
        OpenSSLKey r6 = OpenSSLKey.fromPublicKey((PublicKey) r4);
        byte[] r7 = new byte[this.mExpectedResultLength];
        int r8 = NativeCrypto.ECDH_compute_key(r7, 0, r6.getNativeRef(), this.mOpenSslPrivateKey.getNativeRef());
        if (r8 == (-1)) goto L20;
        int r0 = this.mExpectedResultLength;
        if (r8 == r0) goto L15;
        if (r8 >= r0) goto L18;
        byte[] r1 = this.mResult;
        System.arraycopy(r7, 0, r1, 0, r1.length);
        r7 = new byte[r8];
        goto L15
    L18:
        throw new RuntimeException("Engine produced a longer than expected result. Expected: " + this.mExpectedResultLength + ", actual: " + r8);
    L15:
        this.mResult = r7;
        return null;
    L20:
        throw new RuntimeException("Engine returned " + r8);
    L22:
        throw new InvalidKeyException("Not a public key: " + r4.getClass());
    L24:
        throw new InvalidKeyException("key == null");
    L26:
        throw new IllegalStateException("ECDH only has one phase");
    L28:
        throw new IllegalStateException("Not initialized");
    }

    @Override // javax.crypto.KeyAgreementSpi
    protected int engineGenerateSecret(byte[] r4, int r5) throws ShortBufferException {
        checkCompleted();
        int r0 = r4.length - r5;
        byte[] r1 = this.mResult;
        if (r1.length > r0) goto L7;
        System.arraycopy(r1, 0, r4, r5, r1.length);
        return this.mResult.length;
    L7:
        throw new ShortBufferWithoutStackTraceException("Needed: " + this.mResult.length + ", available: " + r0);
    }

    @Override // javax.crypto.KeyAgreementSpi
    protected SecretKey engineGenerateSecret(String r3) {
        checkCompleted();
        return new SecretKeySpec(engineGenerateSecret(), r3);
    }

    @Override // javax.crypto.KeyAgreementSpi
    protected byte[] engineGenerateSecret() {
        checkCompleted();
        return this.mResult;
    }

    @Override // javax.crypto.KeyAgreementSpi
    protected void engineInit(Key r3, SecureRandom r4) throws InvalidKeyException {
        if (r3 == null) goto L10;
        if ((r3 instanceof PrivateKey) == false) goto L8;
        OpenSSLKey r5 = OpenSSLKey.fromPrivateKey((PrivateKey) r3);
        this.mExpectedResultLength = (NativeCrypto.EC_GROUP_get_degree(new NativeRef.EC_GROUP(NativeCrypto.EC_KEY_get1_group(r5.getNativeRef()))) + 7) / 8;
        this.mOpenSslPrivateKey = r5;
        return;
    L8:
        throw new InvalidKeyException("Not a private key: " + r3.getClass());
    L10:
        throw new InvalidKeyException("key == null");
    }

    @Override // javax.crypto.KeyAgreementSpi
    protected void engineInit(Key r1, AlgorithmParameterSpec r2, SecureRandom r3) throws InvalidKeyException, InvalidAlgorithmParameterException {
        if (r2 != null) goto L6;
        engineInit(r1, r3);
        return;
    L6:
        throw new InvalidAlgorithmParameterException("No algorithm parameters supported");
    }
}
