package org.conscrypt;

import java.math.BigInteger;
import java.security.AlgorithmParameters;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.InvalidParameterException;
import java.security.Key;
import java.security.KeyFactory;
import java.security.NoSuchAlgorithmException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.SignatureException;
import java.security.interfaces.RSAKey;
import java.security.interfaces.RSAPrivateCrtKey;
import java.security.interfaces.RSAPrivateKey;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.InvalidParameterSpecException;
import java.security.spec.MGF1ParameterSpec;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.X509EncodedKeySpec;
import java.util.Arrays;
import java.util.Locale;
import javax.crypto.BadPaddingException;
import javax.crypto.CipherSpi;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.ShortBufferException;
import javax.crypto.spec.OAEPParameterSpec;
import javax.crypto.spec.PSource;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes12.dex */
public abstract class OpenSSLCipherRSA extends CipherSpi {
    private byte[] buffer;
    private int bufferOffset;
    boolean encrypting;
    private boolean inputTooLarge;
    OpenSSLKey key;
    int padding;
    boolean usingPrivateKey;

    public static abstract class DirectRSA extends OpenSSLCipherRSA {
        public DirectRSA(int r1) {
            super(r1);
        }

        @Override // org.conscrypt.OpenSSLCipherRSA
        int doCryptoOperation(byte[] r4, byte[] r5) throws BadPaddingException, IllegalBlockSizeException {
            if (this.encrypting == true) goto L5;
        L13:
            e = move-exception;
            IllegalBlockSizeException r6 = new IllegalBlockSizeException();
            r6.initCause(e);
            throw r6;
        L9:
            if (this.usingPrivateKey == false) goto L11;
            int r7 = NativeCrypto.RSA_private_decrypt(r4.length, r4, r5, this.key.getNativeRef(), this.padding);     // Catch: SignatureException -> L13
        L16:
            return r7;
        L11:
            r7 = NativeCrypto.RSA_public_decrypt(r4.length, r4, r5, this.key.getNativeRef(), this.padding);     // Catch: SignatureException -> L13
            goto L16
        L5:
            if (this.usingPrivateKey == false) goto L20;
            return NativeCrypto.RSA_private_encrypt(r4.length, r4, r5, this.key.getNativeRef(), this.padding);
        L20:
            return NativeCrypto.RSA_public_encrypt(r4.length, r4, r5, this.key.getNativeRef(), this.padding);
        }
    }

    public static class OAEP extends OpenSSLCipherRSA {
        private byte[] label;
        private long mgf1Md;
        private long oaepMd;
        private int oaepMdSizeBytes;
        private NativeRef.EVP_PKEY_CTX pkeyCtx;

        public static final class SHA1 extends OAEP {
            public SHA1() {
                super(EvpMdRef.SHA1.EVP_MD, EvpMdRef.SHA1.SIZE_BYTES);
            }
        }

        public static final class SHA224 extends OAEP {
            public SHA224() {
                super(EvpMdRef.SHA224.EVP_MD, EvpMdRef.SHA224.SIZE_BYTES);
            }
        }

        public static final class SHA256 extends OAEP {
            public SHA256() {
                super(EvpMdRef.SHA256.EVP_MD, EvpMdRef.SHA256.SIZE_BYTES);
            }
        }

        public static final class SHA384 extends OAEP {
            public SHA384() {
                super(EvpMdRef.SHA384.EVP_MD, EvpMdRef.SHA384.SIZE_BYTES);
            }
        }

        public static final class SHA512 extends OAEP {
            public SHA512() {
                super(EvpMdRef.SHA512.EVP_MD, EvpMdRef.SHA512.SIZE_BYTES);
            }
        }

        public OAEP(long r2, int r4) {
            super(4);
            this.mgf1Md = r2;
            this.oaepMd = r2;
            this.oaepMdSizeBytes = r4;
        }

        private void readOAEPParameters(OAEPParameterSpec r6) throws InvalidAlgorithmParameterException {
            String r0 = r6.getMGFAlgorithm();
            Locale r1 = Locale.US;
            String r2 = r0.toUpperCase(r1);
            AlgorithmParameterSpec r3 = r6.getMGFParameters();
            if ("MGF1".equals(r2) == true) goto L7;
            if ("1.2.840.113549.1.1.8".equals(r2) == true) goto L7;
        L22:
            throw new InvalidAlgorithmParameterException("Only MGF1 supported as mask generation function");
        L7:
            if ((r3 instanceof MGF1ParameterSpec) == false) goto L22;
            MGF1ParameterSpec r4 = (MGF1ParameterSpec) r3;
            String r5 = r6.getDigestAlgorithm().toUpperCase(r1);
            this.oaepMd = EvpMdRef.getEVP_MDByJcaDigestAlgorithmStandardName(r5);     // Catch: NoSuchAlgorithmException -> L18
            this.oaepMdSizeBytes = EvpMdRef.getDigestSizeBytesByJcaDigestAlgorithmStandardName(r5);     // Catch: NoSuchAlgorithmException -> L18
            this.mgf1Md = EvpMdRef.getEVP_MDByJcaDigestAlgorithmStandardName(r4.getDigestAlgorithm());     // Catch: NoSuchAlgorithmException -> L18
            PSource r7 = r6.getPSource();
            if ("PSpecified".equals(r7.getAlgorithm()) == false) goto L17;
            if ((r7 instanceof PSource.PSpecified) == false) goto L17;
            this.label = ((PSource.PSpecified) r7).getValue();
            return;
        L17:
            throw new InvalidAlgorithmParameterException("Only PSpecified accepted for PSource");
        L18:
            e = move-exception;
            throw new InvalidAlgorithmParameterException(e);
        }

        @Override // org.conscrypt.OpenSSLCipherRSA
        void doCryptoInit(AlgorithmParameterSpec r5) throws InvalidAlgorithmParameterException, InvalidKeyException {
            if (this.encrypting == false) goto L5;
            long r1 = NativeCrypto.EVP_PKEY_encrypt_init(this.key.getNativeRef());
        L6:
            this.pkeyCtx = new NativeRef.EVP_PKEY_CTX(r1);
            if ((r5 instanceof OAEPParameterSpec) == false) goto L9;
            readOAEPParameters((OAEPParameterSpec) r5);
        L9:
            NativeCrypto.EVP_PKEY_CTX_set_rsa_padding(this.pkeyCtx.address, 4);
            NativeCrypto.EVP_PKEY_CTX_set_rsa_oaep_md(this.pkeyCtx.address, this.oaepMd);
            NativeCrypto.EVP_PKEY_CTX_set_rsa_mgf1_md(this.pkeyCtx.address, this.mgf1Md);
            byte[] r6 = this.label;
            if (r6 != null) goto L12;
            return;
        L12:
            if (r6.length <= 0) goto L16;
            NativeCrypto.EVP_PKEY_CTX_set_rsa_oaep_label(this.pkeyCtx.address, r6);
            return;
        L16:
            return;
        L5:
            r1 = NativeCrypto.EVP_PKEY_decrypt_init(this.key.getNativeRef());
            goto L6
        }

        @Override // org.conscrypt.OpenSSLCipherRSA
        int doCryptoOperation(byte[] r8, byte[] r9) throws BadPaddingException, IllegalBlockSizeException {
            if (this.encrypting == false) goto L7;
            return NativeCrypto.EVP_PKEY_encrypt(this.pkeyCtx, r9, 0, r8, 0, r8.length);
        L7:
            return NativeCrypto.EVP_PKEY_decrypt(this.pkeyCtx, r9, 0, r8, 0, r8.length);
        }

        @Override // org.conscrypt.OpenSSLCipherRSA, javax.crypto.CipherSpi
        protected AlgorithmParameters engineGetParameters() {
            if (isInitialized() == true) goto L17;
            return null;
        L17:
            AlgorithmParameters r0 = AlgorithmParameters.getInstance("OAEP");     // Catch: InvalidParameterSpecException -> L12 NoSuchAlgorithmException -> L14
            if (this.label != null) goto L9;
            PSource.PSpecified r1 = PSource.PSpecified.DEFAULT;     // Catch: InvalidParameterSpecException -> L12 NoSuchAlgorithmException -> L14
        L10:
            r0.init(new OAEPParameterSpec(EvpMdRef.getJcaDigestAlgorithmStandardNameFromEVP_MD(this.oaepMd), "MGF1", new MGF1ParameterSpec(EvpMdRef.getJcaDigestAlgorithmStandardNameFromEVP_MD(this.mgf1Md)), r1));     // Catch: InvalidParameterSpecException -> L12 NoSuchAlgorithmException -> L14
            return r0;
            goto L13
        L9:
            r1 = new PSource.PSpecified(this.label);     // Catch: InvalidParameterSpecException -> L12 NoSuchAlgorithmException -> L14
        L14:
            e = move-exception;
            throw ((Error) new AssertionError("OAEP not supported").initCause(e));
        L13:
            throw new RuntimeException("No providers of AlgorithmParameters.OAEP available");
        }

        @Override // org.conscrypt.OpenSSLCipherRSA, javax.crypto.CipherSpi
        protected void engineInit(int r1, Key r2, AlgorithmParameters r3, SecureRandom r4) throws InvalidKeyException, InvalidAlgorithmParameterException {
            if (r3 != null) goto L11;
            OAEPParameterSpec r5 = null;
        L9:
            engineInitInternal(r1, r2, r5);
            return;
        L11:
            r5 = (OAEPParameterSpec) r3.getParameterSpec(OAEPParameterSpec.class);     // Catch: InvalidParameterSpecException -> L5
        L5:
            e = move-exception;
            throw new InvalidAlgorithmParameterException("Only OAEP parameters are supported", e);
        }

        @Override // org.conscrypt.OpenSSLCipherRSA, javax.crypto.CipherSpi
        protected void engineInit(int r1, Key r2, AlgorithmParameterSpec r3, SecureRandom r4) throws InvalidKeyException, InvalidAlgorithmParameterException {
            if (r3 != null) goto L4;
        L8:
            engineInitInternal(r1, r2, r3);
            return;
        L4:
            if ((r3 instanceof OAEPParameterSpec) == true) goto L8;
            throw new InvalidAlgorithmParameterException("Only OAEPParameterSpec accepted in OAEP mode");
        }

        @Override // org.conscrypt.OpenSSLCipherRSA
        void engineInitInternal(int r2, Key r3, AlgorithmParameterSpec r4) throws InvalidKeyException, InvalidAlgorithmParameterException {
            if (r2 == 1) goto L17;
            if (r2 == 3) goto L17;
            if (r2 == 2) goto L12;
            if (r2 == 4) goto L12;
        L18:
            super.engineInitInternal(r2, r3, r4);
            return;
        L12:
            if ((r3 instanceof PrivateKey) == true) goto L18;
            throw new InvalidKeyException("Only private keys may be used to decrypt");
        L17:
            if ((r3 instanceof PublicKey) == true) goto L18;
            throw new InvalidKeyException("Only public keys may be used to encrypt");
        }

        @Override // org.conscrypt.OpenSSLCipherRSA, javax.crypto.CipherSpi
        protected void engineSetPadding(String r2) throws NoSuchPaddingException {
            if (r2.toUpperCase(Locale.US).equals("OAEPPADDING") == false) goto L7;
            this.padding = 4;
            return;
        L7:
            throw new NoSuchPaddingException("Only OAEP padding is supported");
        }

        @Override // org.conscrypt.OpenSSLCipherRSA
        int paddedBlockSizeBytes() {
            return keySizeBytes() - ((this.oaepMdSizeBytes * 2) + 2);
        }
    }

    public static final class PKCS1 extends DirectRSA {
        public PKCS1() {
            super(1);
        }
    }

    public static final class Raw extends DirectRSA {
        public Raw() {
            super(3);
        }
    }

    OpenSSLCipherRSA(int r1) {
        this.padding = r1;
    }

    void doCryptoInit(AlgorithmParameterSpec r1) throws InvalidAlgorithmParameterException, InvalidKeyException {
    }

    abstract int doCryptoOperation(byte[] r1, byte[] r2) throws BadPaddingException, IllegalBlockSizeException;

    @Override // javax.crypto.CipherSpi
    protected int engineDoFinal(byte[] r1, int r2, int r3, byte[] r4, int r5) throws ShortBufferException, IllegalBlockSizeException, BadPaddingException {
        byte[] r6 = engineDoFinal(r1, r2, r3);
        int r7 = r6.length + r5;
        if (r7 > r4.length) goto L7;
        System.arraycopy(r6, 0, r4, r5, r6.length);
        return r6.length;
    L7:
        throw new ShortBufferWithoutStackTraceException("output buffer is too small " + r4.length + " < " + r7);
    }

    @Override // javax.crypto.CipherSpi
    protected byte[] engineDoFinal(byte[] r3, int r4, int r5) throws IllegalBlockSizeException, BadPaddingException {
        if (r3 == null) goto L5;
        engineUpdate(r3, r4, r5);
    L5:
        if (this.inputTooLarge == true) goto L19;
        int r6 = this.bufferOffset;
        byte[] r7 = this.buffer;
        if (r6 != r7.length) goto L9;
    L12:
        int r8 = this.buffer.length;
        byte[] r9 = new byte[r8];
        int r10 = doCryptoOperation(r7, r9);
        if (this.encrypting == true) goto L16;
        if (r10 == r8) goto L16;
        r9 = Arrays.copyOf(r9, r10);
    L16:
        this.bufferOffset = 0;
        return r9;
    L9:
        if (this.padding != 3) goto L11;
        byte[] r11 = new byte[r7.length];
        System.arraycopy(r7, 0, r11, r7.length - r6, r6);
        r7 = r11;
        goto L12
    L11:
        r7 = Arrays.copyOf(r7, r6);
        goto L12
    L19:
        throw new IllegalBlockSizeException("input must be under " + this.buffer.length + " bytes");
    }

    @Override // javax.crypto.CipherSpi
    protected int engineGetBlockSize() {
        if (this.encrypting == false) goto L7;
        return paddedBlockSizeBytes();
    L7:
        return keySizeBytes();
    }

    @Override // javax.crypto.CipherSpi
    protected byte[] engineGetIV() {
        return null;
    }

    @Override // javax.crypto.CipherSpi
    protected int engineGetKeySize(Key r2) throws InvalidKeyException {
        if ((r2 instanceof OpenSSLRSAPrivateKey) == false) goto L8;
        BigInteger r3 = ((OpenSSLRSAPrivateKey) r2).getModulus();
    L6:
        return r3.bitLength();
    L8:
        if ((r2 instanceof RSAPrivateCrtKey) == false) goto L12;
        RSAKey r4 = (RSAPrivateCrtKey) r2;
    L10:
        r3 = r4.getModulus();
        goto L6
    L12:
        if ((r2 instanceof RSAPrivateKey) == false) goto L15;
        r4 = (RSAPrivateKey) r2;
        goto L10
    L15:
        if ((r2 instanceof OpenSSLRSAPublicKey) == false) goto L18;
        r3 = ((OpenSSLRSAPublicKey) r2).getModulus();
        goto L6
    L18:
        if ((r2 instanceof RSAPublicKey) == false) goto L20;
        r4 = (RSAPublicKey) r2;
        goto L10
    L20:
        if (r2 != null) goto L24;
        throw new InvalidKeyException("RSA private or public key is null");
    L24:
        throw new InvalidKeyException("Need RSA private or public key");
    }

    @Override // javax.crypto.CipherSpi
    protected int engineGetOutputSize(int r1) {
        if (this.encrypting == false) goto L7;
        return keySizeBytes();
    L7:
        return paddedBlockSizeBytes();
    }

    @Override // javax.crypto.CipherSpi
    protected AlgorithmParameters engineGetParameters() {
        return null;
    }

    @Override // javax.crypto.CipherSpi
    protected void engineInit(int r1, Key r2, AlgorithmParameters r3, SecureRandom r4) throws InvalidKeyException, InvalidAlgorithmParameterException {
        if (r3 != null) goto L6;
        engineInitInternal(r1, r2, null);
        return;
    L6:
        throw new InvalidAlgorithmParameterException("unknown param type: " + r3.getClass().getName());
    }

    @Override // javax.crypto.CipherSpi
    protected void engineInit(int r1, Key r2, SecureRandom r3) throws InvalidKeyException {
        engineInitInternal(r1, r2, null);     // Catch: InvalidAlgorithmParameterException -> L5
        return;
    L5:
        e = move-exception;
        throw new InvalidKeyException("Algorithm parameters rejected when none supplied", e);
    }

    @Override // javax.crypto.CipherSpi
    protected void engineInit(int r1, Key r2, AlgorithmParameterSpec r3, SecureRandom r4) throws InvalidKeyException, InvalidAlgorithmParameterException {
        if (r3 != null) goto L6;
        engineInitInternal(r1, r2, r3);
        return;
    L6:
        throw new InvalidAlgorithmParameterException("unknown param type: " + r3.getClass().getName());
    }

    void engineInitInternal(int r4, Key r5, AlgorithmParameterSpec r6) throws InvalidKeyException, InvalidAlgorithmParameterException {
        if (r4 != 1) goto L5;
    L15:
        this.encrypting = true;
    L17:
        if ((r5 instanceof OpenSSLRSAPrivateKey) == false) goto L21;
        this.usingPrivateKey = true;
        OpenSSLKey r7 = ((OpenSSLRSAPrivateKey) r5).getOpenSSLKey();
    L19:
        this.key = r7;
        this.buffer = new byte[NativeCrypto.RSA_size(this.key.getNativeRef())];
        this.bufferOffset = 0;
        this.inputTooLarge = false;
        doCryptoInit(r6);
        return;
    L21:
        if ((r5 instanceof RSAPrivateCrtKey) == false) goto L24;
        this.usingPrivateKey = true;
        r7 = OpenSSLRSAPrivateCrtKey.getInstance((RSAPrivateCrtKey) r5);
        goto L19
    L24:
        if ((r5 instanceof RSAPrivateKey) == false) goto L27;
        this.usingPrivateKey = true;
        r7 = OpenSSLRSAPrivateKey.getInstance((RSAPrivateKey) r5);
        goto L19
    L27:
        if ((r5 instanceof OpenSSLRSAPublicKey) == false) goto L30;
        this.usingPrivateKey = false;
        r7 = ((OpenSSLRSAPublicKey) r5).getOpenSSLKey();
        goto L19
    L30:
        if ((r5 instanceof RSAPublicKey) == false) goto L35;
        this.usingPrivateKey = false;
        r7 = OpenSSLRSAPublicKey.getInstance((RSAPublicKey) r5);
        goto L19
    L35:
        if (r5 != null) goto L39;
        throw new InvalidKeyException("RSA private or public key is null");
    L39:
        throw new InvalidKeyException("Need RSA private or public key");
    L5:
        if (r4 == 3) goto L15;
        if (r4 != 2) goto L10;
    L14:
        this.encrypting = false;
        goto L17
    L10:
        if (r4 == 4) goto L14;
        throw new InvalidParameterException("Unsupported opmode " + r4);
    }

    @Override // javax.crypto.CipherSpi
    protected void engineSetMode(String r4) throws NoSuchAlgorithmException {
        String r0 = r4.toUpperCase(Locale.ROOT);
        if ("NONE".equals(r0) == false) goto L5;
        return;
    L5:
        if ("ECB".equals(r0) == false) goto L8;
        return;
    L8:
        throw new NoSuchAlgorithmException("mode not supported: " + r4);
    }

    @Override // javax.crypto.CipherSpi
    protected void engineSetPadding(String r4) throws NoSuchPaddingException {
        String r0 = r4.toUpperCase(Locale.ROOT);
        if ("PKCS1PADDING".equals(r0) == false) goto L8;
        int r5 = 1;
    L5:
        this.padding = r5;
        return;
    L8:
        if ("NOPADDING".equals(r0) == false) goto L11;
        r5 = 3;
        goto L5
    L11:
        throw new NoSuchPaddingException("padding not supported: " + r4);
    }

    @Override // javax.crypto.CipherSpi
    protected Key engineUnwrap(byte[] r3, String r4, int r5) throws InvalidKeyException, NoSuchAlgorithmException {
        byte[] r6 = engineDoFinal(r3, 0, r3.length);     // Catch: InvalidKeySpecException -> L17 BadPaddingException -> L20 IllegalBlockSizeException -> L23
        if (r5 != 1) goto L8;
        return KeyFactory.getInstance(r4).generatePublic(new X509EncodedKeySpec(r6));
    L8:
        if (r5 != 2) goto L12;
        return KeyFactory.getInstance(r4).generatePrivate(new PKCS8EncodedKeySpec(r6));
    L12:
        if (r5 != 3) goto L16;
        return new SecretKeySpec(r6, r4);
    L16:
        throw new UnsupportedOperationException("wrappedKeyType == " + r5);     // Catch: InvalidKeySpecException -> L17 BadPaddingException -> L20 IllegalBlockSizeException -> L23
    L17:
        e = move-exception;
        throw new InvalidKeyException(e);
    L20:
        e = move-exception;
        throw new InvalidKeyException(e);
    L23:
        e = move-exception;
        throw new InvalidKeyException(e);
    }

    @Override // javax.crypto.CipherSpi
    protected int engineUpdate(byte[] r1, int r2, int r3, byte[] r4, int r5) throws ShortBufferException {
        engineUpdate(r1, r2, r3);
        return 0;
    }

    @Override // javax.crypto.CipherSpi
    protected byte[] engineUpdate(byte[] r5, int r6, int r7) {
        int r0 = this.bufferOffset;
        int r1 = r0 + r7;
        byte[] r2 = this.buffer;
        if (r1 <= r2.length) goto L7;
        this.inputTooLarge = true;
    L6:
        return EmptyArray.BYTE;
    L7:
        System.arraycopy(r5, r6, r2, r0, r7);
        this.bufferOffset += r7;
        goto L6
    }

    @Override // javax.crypto.CipherSpi
    protected byte[] engineWrap(Key r3) throws IllegalBlockSizeException, InvalidKeyException {
        byte[] r4 = r3.getEncoded();     // Catch: BadPaddingException -> L4
        return engineDoFinal(r4, 0, r4.length);
    L4:
        e = move-exception;
        IllegalBlockSizeException r0 = new IllegalBlockSizeException();
        r0.initCause(e);
        throw r0;
    }

    boolean isInitialized() {
        if (this.key == null) goto L5;
        return true;
    L5:
        return false;
    }

    int keySizeBytes() {
        if (isInitialized() == false) goto L7;
        return NativeCrypto.RSA_size(this.key.getNativeRef());
    L7:
        throw new IllegalStateException("cipher is not initialized");
    }

    int paddedBlockSizeBytes() {
        int r0 = keySizeBytes();
        if (this.padding == 1) goto L5;
        return r0;
    L5:
        return (r0 - 1) - 10;
    }
}
