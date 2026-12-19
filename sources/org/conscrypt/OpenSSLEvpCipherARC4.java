package org.conscrypt;

import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import javax.crypto.NoSuchPaddingException;

/* JADX INFO: loaded from: classes12.dex */
public class OpenSSLEvpCipherARC4 extends OpenSSLEvpCipher {
    public OpenSSLEvpCipherARC4() {
        super(OpenSSLCipher.Mode.ECB, OpenSSLCipher.Padding.NOPADDING);
    }

    @Override // org.conscrypt.OpenSSLCipher
    void checkSupportedKeySize(int r1) throws InvalidKeyException {
    }

    @Override // org.conscrypt.OpenSSLCipher
    void checkSupportedMode(OpenSSLCipher.Mode r4) throws NoSuchAlgorithmException {
        if (r4 != OpenSSLCipher.Mode.NONE) goto L5;
        return;
    L5:
        if (r4 != OpenSSLCipher.Mode.ECB) goto L8;
        return;
    L8:
        throw new NoSuchAlgorithmException("Unsupported mode " + r4.toString());
    }

    @Override // org.conscrypt.OpenSSLCipher
    void checkSupportedPadding(OpenSSLCipher.Padding r4) throws NoSuchPaddingException {
        if (r4 != OpenSSLCipher.Padding.NOPADDING) goto L6;
        return;
    L6:
        throw new NoSuchPaddingException("Unsupported padding " + r4.toString());
    }

    @Override // org.conscrypt.OpenSSLCipher
    String getBaseCipherName() {
        return "ARCFOUR";
    }

    @Override // org.conscrypt.OpenSSLCipher
    int getCipherBlockSize() {
        return 0;
    }

    @Override // org.conscrypt.OpenSSLEvpCipher
    String getCipherName(int r1, OpenSSLCipher.Mode r2) {
        return "rc4";
    }

    @Override // org.conscrypt.OpenSSLCipher
    boolean supportsVariableSizeKey() {
        return true;
    }
}
