package org.conscrypt;

import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import javax.crypto.BadPaddingException;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.ShortBufferException;
import javax.crypto.spec.IvParameterSpec;

/* JADX INFO: loaded from: classes12.dex */
public class OpenSSLCipherChaCha20 extends OpenSSLCipher {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private int blockCounter;
    private int currentBlockConsumedBytes;

    static {
    }

    public OpenSSLCipherChaCha20() {
    }

    private void reset() {
        this.blockCounter = 0;
        this.currentBlockConsumedBytes = 0;
    }

    @Override // org.conscrypt.OpenSSLCipher
    void checkSupportedKeySize(int r4) throws InvalidKeyException {
        if (r4 != 32) goto L6;
        return;
    L6:
        throw new InvalidKeyException("Unsupported key size: " + r4 + " bytes (must be 32)");
    }

    @Override // org.conscrypt.OpenSSLCipher
    void checkSupportedMode(OpenSSLCipher.Mode r2) throws NoSuchAlgorithmException {
        if (r2 != OpenSSLCipher.Mode.NONE) goto L6;
        return;
    L6:
        throw new NoSuchAlgorithmException("Mode must be NONE");
    }

    @Override // org.conscrypt.OpenSSLCipher
    void checkSupportedPadding(OpenSSLCipher.Padding r2) throws NoSuchPaddingException {
        if (r2 != OpenSSLCipher.Padding.NOPADDING) goto L6;
        return;
    L6:
        throw new NoSuchPaddingException("Must be NoPadding");
    }

    @Override // org.conscrypt.OpenSSLCipher
    int doFinalInternal(byte[] r1, int r2, int r3) throws IllegalBlockSizeException, BadPaddingException, ShortBufferException {
        reset();
        return 0;
    }

    @Override // org.conscrypt.OpenSSLCipher
    void engineInitInternal(byte[] r2, AlgorithmParameterSpec r3, SecureRandom r4) throws InvalidKeyException, InvalidAlgorithmParameterException {
        if ((r3 instanceof IvParameterSpec) == false) goto L10;
        IvParameterSpec r5 = (IvParameterSpec) r3;
        if (r5.getIV().length != 12) goto L8;
        this.iv = r5.getIV();
        return;
    L8:
        throw new InvalidAlgorithmParameterException("IV must be 12 bytes long");
    L10:
        if (isEncrypting() == false) goto L17;
        byte[] r6 = new byte[12];
        this.iv = r6;
        if (r4 == null) goto L14;
        r4.nextBytes(r6);
        return;
    L14:
        NativeCrypto.RAND_bytes(r6);
        return;
    L17:
        throw new InvalidAlgorithmParameterException("IV must be specified when decrypting");
    }

    @Override // org.conscrypt.OpenSSLCipher
    String getBaseCipherName() {
        return "ChaCha20";
    }

    @Override // org.conscrypt.OpenSSLCipher
    int getCipherBlockSize() {
        return 0;
    }

    @Override // org.conscrypt.OpenSSLCipher
    int getOutputSizeForFinal(int r1) {
        return r1;
    }

    @Override // org.conscrypt.OpenSSLCipher
    int getOutputSizeForUpdate(int r1) {
        return r1;
    }

    @Override // org.conscrypt.OpenSSLCipher
    int updateInternal(byte[] r22, int r23, int r24, byte[] r25, int r26, int r27) throws ShortBufferException {
        if (r24 > (r25.length - r26)) goto L14;
        int r4 = this.currentBlockConsumedBytes;
        if (r4 <= 0) goto L10;
        int r5 = Math.min(64 - r4, r24);
        byte[] r12 = new byte[64];
        byte[] r6 = new byte[64];
        System.arraycopy(r22, r23, r12, this.currentBlockConsumedBytes, r5);
        NativeCrypto.chacha20_encrypt_decrypt(r12, 0, r6, 0, 64, this.encodedKey, this.iv, this.blockCounter);
        System.arraycopy(r6, this.currentBlockConsumedBytes, r25, r26, r5);
        int r7 = this.currentBlockConsumedBytes + r5;
        this.currentBlockConsumedBytes = r7;
        if (r7 >= 64) goto L9;
        return r5;
    L9:
        this.currentBlockConsumedBytes = 0;
        int r1 = r23 + r5;
        int r3 = r26 + r5;
        int r8 = r24 - r5;
        this.blockCounter++;
        int r9 = r3;
        int r10 = r1;
        int r2 = r8;
    L11:
        NativeCrypto.chacha20_encrypt_decrypt(r22, r10, r25, r9, r2, this.encodedKey, this.iv, this.blockCounter);
        this.currentBlockConsumedBytes = r2 % 64;
        this.blockCounter += r2 / 64;
        return r24;
    L10:
        r10 = r23;
        r2 = r24;
        r9 = r26;
        goto L11
    L14:
        throw new ShortBufferWithoutStackTraceException("Insufficient output space");
    }
}
