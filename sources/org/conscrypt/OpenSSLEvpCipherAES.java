package org.conscrypt;

import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.Locale;
import javax.crypto.NoSuchPaddingException;

/* JADX INFO: loaded from: classes12.dex */
public abstract class OpenSSLEvpCipherAES extends OpenSSLEvpCipher {

    /* JADX INFO: renamed from: org.conscrypt.OpenSSLEvpCipherAES$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$org$conscrypt$OpenSSLCipher$Mode = null;
        static final /* synthetic */ int[] $SwitchMap$org$conscrypt$OpenSSLCipher$Padding = null;

        static {
            int[] r0 = new int[OpenSSLCipher.Padding.values().length];
            $SwitchMap$org$conscrypt$OpenSSLCipher$Padding = r0;
            r0[OpenSSLCipher.Padding.NOPADDING.ordinal()] = 1;     // Catch: NoSuchFieldError -> L11
        L16:
            $SwitchMap$org$conscrypt$OpenSSLCipher$Padding[OpenSSLCipher.Padding.PKCS5PADDING.ordinal()] = 2;     // Catch: NoSuchFieldError -> L12
        L6:
            int[] r2 = new int[OpenSSLCipher.Mode.values().length];
            $SwitchMap$org$conscrypt$OpenSSLCipher$Mode = r2;
            r2[OpenSSLCipher.Mode.CBC.ordinal()] = 1;     // Catch: NoSuchFieldError -> L13
        L20:
            $SwitchMap$org$conscrypt$OpenSSLCipher$Mode[OpenSSLCipher.Mode.CTR.ordinal()] = 2;     // Catch: NoSuchFieldError -> L14
        L24:
            $SwitchMap$org$conscrypt$OpenSSLCipher$Mode[OpenSSLCipher.Mode.ECB.ordinal()] = 3;     // Catch: NoSuchFieldError -> L15
            return;
        }
    }

    public static class AES extends OpenSSLEvpCipherAES {

        public static class CBC extends AES {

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

        public static class CTR extends AES {
            public CTR() {
                super(OpenSSLCipher.Mode.CTR, OpenSSLCipher.Padding.NOPADDING);
            }
        }

        public static class ECB extends AES {

            public static class NoPadding extends ECB {
                public NoPadding() {
                    super(OpenSSLCipher.Padding.NOPADDING);
                }
            }

            public static class PKCS5Padding extends ECB {
                public PKCS5Padding() {
                    super(OpenSSLCipher.Padding.PKCS5PADDING);
                }
            }

            ECB(OpenSSLCipher.Padding r2) {
                super(OpenSSLCipher.Mode.ECB, r2);
            }
        }

        AES(OpenSSLCipher.Mode r1, OpenSSLCipher.Padding r2) {
            super(r1, r2);
        }

        @Override // org.conscrypt.OpenSSLCipher
        void checkSupportedKeySize(int r4) throws InvalidKeyException {
            if (r4 != 16) goto L5;
            return;
        L5:
            if (r4 != 24) goto L7;
            return;
        L7:
            if (r4 != 32) goto L10;
            return;
        L10:
            throw new InvalidKeyException("Unsupported key size: " + r4 + " bytes");
        }
    }

    public static class AES_128 extends OpenSSLEvpCipherAES {

        public static class CBC extends AES_128 {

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

        public static class CTR extends AES_128 {
            public CTR() {
                super(OpenSSLCipher.Mode.CTR, OpenSSLCipher.Padding.NOPADDING);
            }
        }

        public static class ECB extends AES_128 {

            public static class NoPadding extends ECB {
                public NoPadding() {
                    super(OpenSSLCipher.Padding.NOPADDING);
                }
            }

            public static class PKCS5Padding extends ECB {
                public PKCS5Padding() {
                    super(OpenSSLCipher.Padding.PKCS5PADDING);
                }
            }

            ECB(OpenSSLCipher.Padding r2) {
                super(OpenSSLCipher.Mode.ECB, r2);
            }
        }

        AES_128(OpenSSLCipher.Mode r1, OpenSSLCipher.Padding r2) {
            super(r1, r2);
        }

        @Override // org.conscrypt.OpenSSLCipher
        void checkSupportedKeySize(int r4) throws InvalidKeyException {
            if (r4 != 16) goto L6;
            return;
        L6:
            throw new InvalidKeyException("Unsupported key size: " + r4 + " bytes");
        }
    }

    public static class AES_256 extends OpenSSLEvpCipherAES {

        public static class CBC extends AES_256 {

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

        public static class CTR extends AES_256 {
            public CTR() {
                super(OpenSSLCipher.Mode.CTR, OpenSSLCipher.Padding.NOPADDING);
            }
        }

        public static class ECB extends AES_256 {

            public static class NoPadding extends ECB {
                public NoPadding() {
                    super(OpenSSLCipher.Padding.NOPADDING);
                }
            }

            public static class PKCS5Padding extends ECB {
                public PKCS5Padding() {
                    super(OpenSSLCipher.Padding.PKCS5PADDING);
                }
            }

            ECB(OpenSSLCipher.Padding r2) {
                super(OpenSSLCipher.Mode.ECB, r2);
            }
        }

        AES_256(OpenSSLCipher.Mode r1, OpenSSLCipher.Padding r2) {
            super(r1, r2);
        }

        @Override // org.conscrypt.OpenSSLCipher
        void checkSupportedKeySize(int r4) throws InvalidKeyException {
            if (r4 != 32) goto L6;
            return;
        L6:
            throw new InvalidKeyException("Unsupported key size: " + r4 + " bytes");
        }
    }

    OpenSSLEvpCipherAES(OpenSSLCipher.Mode r1, OpenSSLCipher.Padding r2) {
        super(r1, r2);
    }

    @Override // org.conscrypt.OpenSSLCipher
    void checkSupportedMode(OpenSSLCipher.Mode r4) throws NoSuchAlgorithmException {
        int r0 = AnonymousClass1.$SwitchMap$org$conscrypt$OpenSSLCipher$Mode[r4.ordinal()];
        if (r0 != 1) goto L5;
        return;
    L5:
        if (r0 != 2) goto L7;
        return;
    L7:
        if (r0 != 3) goto L10;
        return;
    L10:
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
        return "AES";
    }

    @Override // org.conscrypt.OpenSSLCipher
    int getCipherBlockSize() {
        return 16;
    }

    @Override // org.conscrypt.OpenSSLEvpCipher
    String getCipherName(int r3, OpenSSLCipher.Mode r4) {
        return "aes-" + (r3 * 8) + "-" + r4.toString().toLowerCase(Locale.US);
    }
}
