package org.conscrypt;

import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.Locale;
import javax.crypto.NoSuchPaddingException;

/* JADX INFO: loaded from: classes12.dex */
public abstract class OpenSSLEvpCipherDESEDE extends OpenSSLEvpCipher {

    /* JADX INFO: renamed from: org.conscrypt.OpenSSLEvpCipherDESEDE$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$org$conscrypt$OpenSSLCipher$Padding = null;

        static {
            int[] r0 = new int[OpenSSLCipher.Padding.values().length];
            $SwitchMap$org$conscrypt$OpenSSLCipher$Padding = r0;
            r0[OpenSSLCipher.Padding.NOPADDING.ordinal()] = 1;     // Catch: NoSuchFieldError -> L6
        L8:
            $SwitchMap$org$conscrypt$OpenSSLCipher$Padding[OpenSSLCipher.Padding.PKCS5PADDING.ordinal()] = 2;     // Catch: NoSuchFieldError -> L7
            return;
        }
    }

    public static class CBC extends OpenSSLEvpCipherDESEDE {

        public static class NoPadding extends CBC {
            public NoPadding() {
                super(OpenSSLCipher.Padding.NOPADDING);
            }
        }

        public static class PKCS5Padding extends CBC {
            public PKCS5Padding() {
                super(OpenSSLCipher.Padding.PKCS5PADDING);
            }
        }

        CBC(OpenSSLCipher.Padding r2) {
            super(OpenSSLCipher.Mode.CBC, r2);
        }
    }

    OpenSSLEvpCipherDESEDE(OpenSSLCipher.Mode r1, OpenSSLCipher.Padding r2) {
        super(r1, r2);
    }

    @Override // org.conscrypt.OpenSSLCipher
    void checkSupportedKeySize(int r2) throws InvalidKeyException {
        if (r2 != 16) goto L5;
        return;
    L5:
        if (r2 != 24) goto L8;
        return;
    L8:
        throw new InvalidKeyException("key size must be 128 or 192 bits");
    }

    @Override // org.conscrypt.OpenSSLCipher
    void checkSupportedMode(OpenSSLCipher.Mode r4) throws NoSuchAlgorithmException {
        if (r4 != OpenSSLCipher.Mode.CBC) goto L6;
        return;
    L6:
        throw new NoSuchAlgorithmException("Unsupported mode " + r4.toString());
    }

    @Override // org.conscrypt.OpenSSLCipher
    void checkSupportedPadding(OpenSSLCipher.Padding r4) throws NoSuchPaddingException {
        int r0 = AnonymousClass1.$SwitchMap$org$conscrypt$OpenSSLCipher$Padding[r4.ordinal()];
        if (r0 != 1) goto L5;
        return;
    L5:
        if (r0 != 2) goto L8;
        return;
    L8:
        throw new NoSuchPaddingException("Unsupported padding " + r4.toString());
    }

    @Override // org.conscrypt.OpenSSLCipher
    String getBaseCipherName() {
        return "DESede";
    }

    @Override // org.conscrypt.OpenSSLCipher
    int getCipherBlockSize() {
        return 8;
    }

    @Override // org.conscrypt.OpenSSLEvpCipher
    String getCipherName(int r2, OpenSSLCipher.Mode r3) {
        if (r2 != 16) goto L5;
        String r4 = "des-ede";
    L7:
        return r4 + "-" + r3.toString().toLowerCase(Locale.US);
    L5:
        r4 = "des-ede3";
        goto L7
    }
}
