package org.conscrypt;

import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import javax.crypto.BadPaddingException;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.ShortBufferException;
import javax.crypto.spec.IvParameterSpec;

/* JADX INFO: loaded from: classes12.dex */
public abstract class OpenSSLEvpCipher extends OpenSSLCipher {
    private boolean calledUpdate;
    private final NativeRef.EVP_CIPHER_CTX cipherCtx;
    private int modeBlockSize;

    public OpenSSLEvpCipher(OpenSSLCipher.Mode r3, OpenSSLCipher.Padding r4) {
        super(r3, r4);
        this.cipherCtx = new NativeRef.EVP_CIPHER_CTX(NativeCrypto.EVP_CIPHER_CTX_new());
    }

    private void reset() {
        NativeCrypto.EVP_CipherInit_ex(this.cipherCtx, 0, this.encodedKey, this.iv, isEncrypting());
        this.calledUpdate = false;
    }

    @Override // org.conscrypt.OpenSSLCipher
    int doFinalInternal(byte[] r4, int r5, int r6) throws IllegalBlockSizeException, BadPaddingException, ShortBufferException {
        if (isEncrypting() == false) goto L5;
    L7:
        int r0 = r4.length - r5;
        if (r0 < r6) goto L10;
        int r7 = NativeCrypto.EVP_CipherFinal_ex(this.cipherCtx, r4, r5);
    L15:
        reset();
        return (r7 + r5) - r5;
    L10:
        byte[] r8 = new byte[r6];
        int r2 = NativeCrypto.EVP_CipherFinal_ex(this.cipherCtx, r8, 0);
        if (r2 > r0) goto L18;
        if (r2 <= 0) goto L14;
        System.arraycopy(r8, 0, r4, r5, r2);
    L14:
        r7 = r2;
        goto L15
    L18:
        throw new ShortBufferWithoutStackTraceException("buffer is too short: " + r2 + " > " + r0);
    L5:
        if (this.calledUpdate == true) goto L7;
        return 0;
    }

    @Override // org.conscrypt.OpenSSLCipher
    void engineInitInternal(byte[] r8, AlgorithmParameterSpec r9, SecureRandom r10) throws InvalidKeyException, InvalidAlgorithmParameterException {
        if ((r9 instanceof IvParameterSpec) == false) goto L5;
        byte[] r11 = ((IvParameterSpec) r9).getIV();
    L6:
        long r2 = NativeCrypto.EVP_get_cipherbyname(getCipherName(r8.length, this.mode));
        if (r2 == 0) goto L40;
        boolean r6 = isEncrypting();
        int r0 = NativeCrypto.EVP_CIPHER_iv_length(r2);
        if (r11 != null) goto L18;
        if (r0 == 0) goto L18;
        if (r6 == false) goto L17;
        r11 = new byte[r0];
        if (r10 == null) goto L15;
        r10.nextBytes(r11);
    L29:
        this.iv = r11;
        boolean r12 = supportsVariableSizeKey();
        NativeRef.EVP_CIPHER_CTX r1 = this.cipherCtx;
        if (r12 == false) goto L32;
        NativeCrypto.EVP_CipherInit_ex(r1, r2, null, null, r6);
        NativeCrypto.EVP_CIPHER_CTX_set_key_length(this.cipherCtx, r8.length);
        NativeCrypto.EVP_CipherInit_ex(this.cipherCtx, 0, r8, r11, isEncrypting());
    L33:
        NativeRef.EVP_CIPHER_CTX r13 = this.cipherCtx;
        if (getPadding() != OpenSSLCipher.Padding.PKCS5PADDING) goto L36;
        boolean r14 = true;
    L37:
        NativeCrypto.EVP_CIPHER_CTX_set_padding(r13, r14);
        this.modeBlockSize = NativeCrypto.EVP_CIPHER_CTX_block_size(this.cipherCtx);
        this.calledUpdate = false;
        return;
    L36:
        r14 = false;
        goto L37
    L32:
        NativeCrypto.EVP_CipherInit_ex(r1, r2, r8, r11, r6);
        goto L33
    L15:
        NativeCrypto.RAND_bytes(r11);
        goto L29
    L17:
        throw new InvalidAlgorithmParameterException("IV must be specified in " + this.mode + " mode");
    L18:
        if (r0 != 0) goto L23;
        if (r11 == null) goto L23;
        throw new InvalidAlgorithmParameterException("IV not used in " + this.mode + " mode");
    L23:
        if (r11 == null) goto L29;
        if (r11.length == r0) goto L29;
        throw new InvalidAlgorithmParameterException("expected IV length of " + r0 + " but was " + r11.length);
    L40:
        throw new InvalidAlgorithmParameterException("Cannot find name for key length = " + (r8.length * 8) + " and mode = " + this.mode);
    L5:
        r11 = null;
        goto L6
    }

    abstract String getCipherName(int r1, OpenSSLCipher.Mode r2);

    @Override // org.conscrypt.OpenSSLCipher
    int getOutputSizeForFinal(int r4) {
        if (this.modeBlockSize != 1) goto L5;
        return r4;
    L5:
        int r0 = NativeCrypto.get_EVP_CIPHER_CTX_buf_len(this.cipherCtx);
        if (getPadding() == OpenSSLCipher.Padding.NOPADDING) goto L8;
        int r5 = r4 + r0;
        int r1 = 0;
        if (NativeCrypto.get_EVP_CIPHER_CTX_final_used(this.cipherCtx) == false) goto L12;
        int r2 = this.modeBlockSize;
    L13:
        int r6 = r5 + r2;
        if ((r6 % this.modeBlockSize) == 0) goto L16;
    L17:
        r1 = this.modeBlockSize;
    L18:
        int r7 = r6 + r1;
        return r7 - (r7 % this.modeBlockSize);
    L16:
        if (isEncrypting() == false) goto L18;
    L12:
        r2 = 0;
        goto L13
    L8:
        return r0 + r4;
    }

    @Override // org.conscrypt.OpenSSLCipher
    int getOutputSizeForUpdate(int r1) {
        return getOutputSizeForFinal(r1);
    }

    @Override // org.conscrypt.OpenSSLCipher
    int updateInternal(byte[] r8, int r9, int r10, byte[] r11, int r12, int r13) throws ShortBufferException {
        int r0 = r11.length - r12;
        if (r0 < r13) goto L7;
        int r14 = NativeCrypto.EVP_CipherUpdate(this.cipherCtx, r11, r12, r8, r9, r10) + r12;
        this.calledUpdate = true;
        return r14 - r12;
    L7:
        throw new ShortBufferWithoutStackTraceException("output buffer too small during update: " + r0 + " < " + r13);
    }
}
