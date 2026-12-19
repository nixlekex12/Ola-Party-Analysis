package org.conscrypt;

import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;

/* JADX INFO: loaded from: classes12.dex */
public class OpenSSLAeadCipherChaCha20 extends OpenSSLAeadCipher {
    public OpenSSLAeadCipherChaCha20() {
        super(OpenSSLCipher.Mode.POLY1305);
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
        if (r2 != OpenSSLCipher.Mode.POLY1305) goto L6;
        return;
    L6:
        throw new NoSuchAlgorithmException("Mode must be Poly1305");
    }

    @Override // org.conscrypt.OpenSSLCipher
    String getBaseCipherName() {
        return "ChaCha20";
    }

    @Override // org.conscrypt.OpenSSLCipher
    int getCipherBlockSize() {
        return 0;
    }

    @Override // org.conscrypt.OpenSSLAeadCipher
    long getEVP_AEAD(int r4) throws InvalidKeyException {
        if (r4 != 32) goto L7;
        return NativeCrypto.EVP_aead_chacha20_poly1305();
    L7:
        throw new RuntimeException("Unexpected key length: " + r4);
    }

    @Override // org.conscrypt.OpenSSLAeadCipher, org.conscrypt.OpenSSLCipher
    int getOutputSizeForFinal(int r3) {
        if (isEncrypting() == false) goto L7;
        return (this.bufCount + r3) + 16;
    L7:
        return Math.max(0, (this.bufCount + r3) - 16);
    }
}
