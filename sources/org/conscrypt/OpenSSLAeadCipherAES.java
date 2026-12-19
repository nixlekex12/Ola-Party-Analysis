package org.conscrypt;

import java.security.AlgorithmParameters;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.InvalidParameterSpecException;

/* JADX INFO: loaded from: classes12.dex */
public abstract class OpenSSLAeadCipherAES extends OpenSSLAeadCipher {

    public static class GCM extends OpenSSLAeadCipherAES {

        public static class AES_128 extends GCM {
            public AES_128() {
            }

            @Override // org.conscrypt.OpenSSLAeadCipherAES, org.conscrypt.OpenSSLCipher
            void checkSupportedKeySize(int r4) throws InvalidKeyException {
                if (r4 != 16) goto L6;
                return;
            L6:
                throw new InvalidKeyException("Unsupported key size: " + r4 + " bytes (must be 16)");
            }
        }

        public static class AES_256 extends GCM {
            public AES_256() {
            }

            @Override // org.conscrypt.OpenSSLAeadCipherAES, org.conscrypt.OpenSSLCipher
            void checkSupportedKeySize(int r4) throws InvalidKeyException {
                if (r4 != 32) goto L6;
                return;
            L6:
                throw new InvalidKeyException("Unsupported key size: " + r4 + " bytes (must be 32)");
            }
        }

        public GCM() {
            super(OpenSSLCipher.Mode.GCM);
        }

        @Override // org.conscrypt.OpenSSLCipher
        void checkSupportedMode(OpenSSLCipher.Mode r2) throws NoSuchAlgorithmException {
            if (r2 != OpenSSLCipher.Mode.GCM) goto L6;
            return;
        L6:
            throw new NoSuchAlgorithmException("Mode must be GCM");
        }

        @Override // org.conscrypt.OpenSSLAeadCipher
        long getEVP_AEAD(int r4) throws InvalidKeyException {
            if (r4 != 16) goto L7;
            return NativeCrypto.EVP_aead_aes_128_gcm();
        L7:
            if (r4 != 32) goto L11;
            return NativeCrypto.EVP_aead_aes_256_gcm();
        L11:
            throw new RuntimeException("Unexpected key length: " + r4);
        }
    }

    public static class GCM_SIV extends OpenSSLAeadCipherAES {

        public static class AES_128 extends GCM_SIV {
            public AES_128() {
            }

            @Override // org.conscrypt.OpenSSLAeadCipherAES, org.conscrypt.OpenSSLCipher
            void checkSupportedKeySize(int r4) throws InvalidKeyException {
                if (r4 != 16) goto L6;
                return;
            L6:
                throw new InvalidKeyException("Unsupported key size: " + r4 + " bytes (must be 16)");
            }
        }

        public static class AES_256 extends GCM_SIV {
            public AES_256() {
            }

            @Override // org.conscrypt.OpenSSLAeadCipherAES, org.conscrypt.OpenSSLCipher
            void checkSupportedKeySize(int r4) throws InvalidKeyException {
                if (r4 != 32) goto L6;
                return;
            L6:
                throw new InvalidKeyException("Unsupported key size: " + r4 + " bytes (must be 32)");
            }
        }

        public GCM_SIV() {
            super(OpenSSLCipher.Mode.GCM_SIV);
        }

        @Override // org.conscrypt.OpenSSLAeadCipher
        boolean allowsNonceReuse() {
            return true;
        }

        @Override // org.conscrypt.OpenSSLCipher
        void checkSupportedMode(OpenSSLCipher.Mode r2) throws NoSuchAlgorithmException {
            if (r2 != OpenSSLCipher.Mode.GCM_SIV) goto L6;
            return;
        L6:
            throw new NoSuchAlgorithmException("Mode must be GCM-SIV");
        }

        @Override // org.conscrypt.OpenSSLAeadCipher
        void checkSupportedTagLength(int r2) throws InvalidAlgorithmParameterException {
            if (r2 != 128) goto L6;
            return;
        L6:
            throw new InvalidAlgorithmParameterException("Tag length must be 128 bits");
        }

        @Override // org.conscrypt.OpenSSLAeadCipher
        long getEVP_AEAD(int r4) throws InvalidKeyException {
            if (r4 != 16) goto L7;
            return NativeCrypto.EVP_aead_aes_128_gcm_siv();
        L7:
            if (r4 != 32) goto L11;
            return NativeCrypto.EVP_aead_aes_256_gcm_siv();
        L11:
            throw new RuntimeException("Unexpected key length: " + r4);
        }
    }

    OpenSSLAeadCipherAES(OpenSSLCipher.Mode r1) {
        super(r1);
    }

    @Override // org.conscrypt.OpenSSLCipher
    void checkSupportedKeySize(int r4) throws InvalidKeyException {
        if (r4 != 16) goto L5;
        return;
    L5:
        if (r4 != 32) goto L8;
        return;
    L8:
        throw new InvalidKeyException("Unsupported key size: " + r4 + " bytes (must be 16 or 32)");
    }

    @Override // org.conscrypt.OpenSSLCipher, javax.crypto.CipherSpi
    protected AlgorithmParameters engineGetParameters() {
        byte[] r0 = this.iv;
        if (r0 != null) goto L5;
        return null;
    L5:
        AlgorithmParameterSpec r1 = Platform.toGCMParameterSpec(this.tagLengthInBytes * 8, r0);
        if (r1 == null) goto L8;
        AlgorithmParameters r2 = AlgorithmParameters.getInstance("GCM");     // Catch: InvalidParameterSpecException -> L11 NoSuchAlgorithmException -> L12
        r2.init(r1);     // Catch: InvalidParameterSpecException -> L11 NoSuchAlgorithmException -> L12
        return r2;
    L12:
        e = move-exception;
        throw ((Error) new AssertionError("GCM not supported").initCause(e));
    L11:
        return null;
    L8:
        return super.engineGetParameters();
    }

    @Override // org.conscrypt.OpenSSLCipher
    String getBaseCipherName() {
        return "AES";
    }

    @Override // org.conscrypt.OpenSSLCipher
    int getCipherBlockSize() {
        return 16;
    }

    @Override // org.conscrypt.OpenSSLAeadCipher, org.conscrypt.OpenSSLCipher
    int getOutputSizeForFinal(int r3) {
        if (isEncrypting() == false) goto L7;
        return (this.bufCount + r3) + this.tagLengthInBytes;
    L7:
        return Math.max(0, (this.bufCount + r3) - this.tagLengthInBytes);
    }

    @Override // org.conscrypt.OpenSSLCipher
    protected AlgorithmParameterSpec getParameterSpec(AlgorithmParameters r2) throws InvalidAlgorithmParameterException {
        if (r2 == null) goto L8;
        AlgorithmParameterSpec r0 = Platform.fromGCMParameters(r2);
        if (r0 == null) goto L7;
        return r0;
    L7:
        return super.getParameterSpec(r2);
    L8:
        return null;
    }
}
