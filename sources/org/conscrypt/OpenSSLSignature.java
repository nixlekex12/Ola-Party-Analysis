package org.conscrypt;

import java.nio.ByteBuffer;
import java.security.AlgorithmParameters;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.InvalidParameterException;
import java.security.NoSuchAlgorithmException;
import java.security.PrivateKey;
import java.security.ProviderException;
import java.security.PublicKey;
import java.security.SignatureException;
import java.security.SignatureSpi;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.InvalidParameterSpecException;
import java.security.spec.MGF1ParameterSpec;
import java.security.spec.PSSParameterSpec;

/* JADX INFO: loaded from: classes12.dex */
public class OpenSSLSignature extends SignatureSpi {
    private NativeRef.EVP_MD_CTX ctx;
    private final EngineType engineType;
    private final long evpMdRef;
    private long evpPkeyCtx;
    private OpenSSLKey key;
    private boolean signing;
    private final byte[] singleByte;

    /* JADX INFO: renamed from: org.conscrypt.OpenSSLSignature$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$org$conscrypt$OpenSSLSignature$EngineType = null;

        static {
            int[] r0 = new int[EngineType.values().length];
            $SwitchMap$org$conscrypt$OpenSSLSignature$EngineType = r0;
            r0[EngineType.RSA.ordinal()] = 1;     // Catch: NoSuchFieldError -> L6
        L8:
            $SwitchMap$org$conscrypt$OpenSSLSignature$EngineType[EngineType.EC.ordinal()] = 2;     // Catch: NoSuchFieldError -> L7
            return;
        }
    }

    private static final enum EngineType extends Enum<EngineType> {
        private static final /* synthetic */ EngineType[] $VALUES = null;
        public static final EngineType EC = null;
        public static final EngineType RSA = null;

        static {
            EngineType r0 = new EngineType("RSA", 0);
            RSA = r0;
            EngineType r1 = new EngineType("EC", 1);
            EC = r1;
            $VALUES = new EngineType[]{r0, r1};
        }

        private EngineType(String r1, int r2) {
            super(r1, r2);
        }

        public static EngineType valueOf(String r1) {
            return (EngineType) Enum.valueOf(EngineType.class, r1);
        }

        public static EngineType[] values() {
            return (EngineType[]) $VALUES.clone();
        }
    }

    public static final class MD5RSA extends RSAPKCS1Padding {
        public MD5RSA() {
            super(EvpMdRef.MD5.EVP_MD);
        }
    }

    static abstract class RSAPKCS1Padding extends OpenSSLSignature {
        RSAPKCS1Padding(long r3) {
            super(r3, EngineType.RSA, null);
        }

        @Override // org.conscrypt.OpenSSLSignature
        protected final void configureEVP_PKEY_CTX(long r2) throws InvalidAlgorithmParameterException {
            NativeCrypto.EVP_PKEY_CTX_set_rsa_padding(r2, 1);
        }
    }

    static abstract class RSAPSSPadding extends OpenSSLSignature {
        private final String contentDigestAlgorithm;
        private String mgf1DigestAlgorithm;
        private long mgf1EvpMdRef;
        private int saltSizeBytes;

        RSAPSSPadding(long r3, String r5, int r6) {
            super(r3, EngineType.RSA, null);
            this.contentDigestAlgorithm = r5;
            this.mgf1DigestAlgorithm = r5;
            this.mgf1EvpMdRef = r3;
            this.saltSizeBytes = r6;
        }

        @Override // org.conscrypt.OpenSSLSignature
        protected final void configureEVP_PKEY_CTX(long r3) throws InvalidAlgorithmParameterException {
            NativeCrypto.EVP_PKEY_CTX_set_rsa_padding(r3, 6);
            NativeCrypto.EVP_PKEY_CTX_set_rsa_mgf1_md(r3, this.mgf1EvpMdRef);
            NativeCrypto.EVP_PKEY_CTX_set_rsa_pss_saltlen(r3, this.saltSizeBytes);
        }

        @Override // java.security.SignatureSpi
        protected final AlgorithmParameters engineGetParameters() {
            AlgorithmParameters r1 = AlgorithmParameters.getInstance("PSS");     // Catch: InvalidParameterSpecException -> L5 NoSuchAlgorithmException -> L8
            r1.init(new PSSParameterSpec(this.contentDigestAlgorithm, "MGF1", new MGF1ParameterSpec(this.mgf1DigestAlgorithm), this.saltSizeBytes, 1));     // Catch: InvalidParameterSpecException -> L5 NoSuchAlgorithmException -> L8
            return r1;
        L8:
            e = move-exception;
            throw new ProviderException("Failed to create PSS AlgorithmParameters", e);
        L5:
            e = move-exception;
            throw new ProviderException("Failed to create PSS AlgorithmParameters", e);
        }

        @Override // java.security.SignatureSpi
        protected final void engineSetParameter(AlgorithmParameterSpec r8) throws InvalidAlgorithmParameterException {
            if ((r8 instanceof PSSParameterSpec) == false) goto L44;
            PSSParameterSpec r9 = (PSSParameterSpec) r8;
            String r0 = EvpMdRef.getJcaDigestAlgorithmStandardName(r9.getDigestAlgorithm());
            if (r0 == null) goto L42;
            if (this.contentDigestAlgorithm.equalsIgnoreCase(r0) == false) goto L40;
            String r1 = r9.getMGFAlgorithm();
            if ("MGF1".equalsIgnoreCase(r1) == false) goto L11;
        L15:
            AlgorithmParameterSpec r2 = r9.getMGFParameters();
            if ((r2 instanceof MGF1ParameterSpec) == false) goto L38;
            MGF1ParameterSpec r3 = (MGF1ParameterSpec) r9.getMGFParameters();
            String r4 = EvpMdRef.getJcaDigestAlgorithmStandardName(r3.getDigestAlgorithm());
            if (r4 == null) goto L36;
            long r5 = EvpMdRef.getEVP_MDByJcaDigestAlgorithmStandardName(r4);     // Catch: NoSuchAlgorithmException -> L32
            int r6 = r9.getSaltLength();
            if (r6 < 0) goto L31;
            int r10 = r9.getTrailerField();
            if (r10 != 1) goto L29;
            this.mgf1DigestAlgorithm = r4;
            this.mgf1EvpMdRef = r5;
            this.saltSizeBytes = r6;
            long r7 = getEVP_PKEY_CTX();
            if (r7 == 0) goto L47;
            configureEVP_PKEY_CTX(r7);
            return;
        L47:
            return;
        L29:
            throw new InvalidAlgorithmParameterException("Unsupported trailer field: " + r10 + ". Only 1 supported");
        L31:
            throw new InvalidAlgorithmParameterException("Salt length must be non-negative: " + r6);
        L32:
            e = move-exception;
            throw new ProviderException("Failed to obtain EVP_MD for " + r4, e);
        L36:
            throw new InvalidAlgorithmParameterException("Unsupported MGF1 digest algorithm: " + r3.getDigestAlgorithm());
        L38:
            throw new InvalidAlgorithmParameterException("Unsupported MGF parameters: " + r2 + ". Only " + MGF1ParameterSpec.class.getName() + " supported");
        L11:
            if ("1.2.840.113549.1.1.8".equals(r1) == true) goto L15;
            throw new InvalidAlgorithmParameterException("Unsupported MGF algorithm: " + r1 + ". Only MGF1 supported");
        L40:
            throw new InvalidAlgorithmParameterException("Changing content digest algorithm not supported");
        L42:
            throw new InvalidAlgorithmParameterException("Unsupported content digest algorithm: " + r9.getDigestAlgorithm());
        L44:
            throw new InvalidAlgorithmParameterException("Unsupported parameter: " + r8 + ". Only " + PSSParameterSpec.class.getName() + " supported");
        }
    }

    public static final class SHA1ECDSA extends OpenSSLSignature {
        public SHA1ECDSA() {
            super(EvpMdRef.SHA1.EVP_MD, EngineType.EC, null);
        }
    }

    public static final class SHA1RSA extends RSAPKCS1Padding {
        public SHA1RSA() {
            super(EvpMdRef.SHA1.EVP_MD);
        }
    }

    public static final class SHA1RSAPSS extends RSAPSSPadding {
        public SHA1RSAPSS() {
            super(EvpMdRef.SHA1.EVP_MD, "SHA-1", EvpMdRef.SHA1.SIZE_BYTES);
        }
    }

    public static final class SHA224ECDSA extends OpenSSLSignature {
        public SHA224ECDSA() {
            super(EvpMdRef.SHA224.EVP_MD, EngineType.EC, null);
        }
    }

    public static final class SHA224RSA extends RSAPKCS1Padding {
        public SHA224RSA() {
            super(EvpMdRef.SHA224.EVP_MD);
        }
    }

    public static final class SHA224RSAPSS extends RSAPSSPadding {
        public SHA224RSAPSS() {
            super(EvpMdRef.SHA224.EVP_MD, "SHA-224", EvpMdRef.SHA224.SIZE_BYTES);
        }
    }

    public static final class SHA256ECDSA extends OpenSSLSignature {
        public SHA256ECDSA() {
            super(EvpMdRef.SHA256.EVP_MD, EngineType.EC, null);
        }
    }

    public static final class SHA256RSA extends RSAPKCS1Padding {
        public SHA256RSA() {
            super(EvpMdRef.SHA256.EVP_MD);
        }
    }

    public static final class SHA256RSAPSS extends RSAPSSPadding {
        public SHA256RSAPSS() {
            super(EvpMdRef.SHA256.EVP_MD, "SHA-256", EvpMdRef.SHA256.SIZE_BYTES);
        }
    }

    public static final class SHA384ECDSA extends OpenSSLSignature {
        public SHA384ECDSA() {
            super(EvpMdRef.SHA384.EVP_MD, EngineType.EC, null);
        }
    }

    public static final class SHA384RSA extends RSAPKCS1Padding {
        public SHA384RSA() {
            super(EvpMdRef.SHA384.EVP_MD);
        }
    }

    public static final class SHA384RSAPSS extends RSAPSSPadding {
        public SHA384RSAPSS() {
            super(EvpMdRef.SHA384.EVP_MD, "SHA-384", EvpMdRef.SHA384.SIZE_BYTES);
        }
    }

    public static final class SHA512ECDSA extends OpenSSLSignature {
        public SHA512ECDSA() {
            super(EvpMdRef.SHA512.EVP_MD, EngineType.EC, null);
        }
    }

    public static final class SHA512RSA extends RSAPKCS1Padding {
        public SHA512RSA() {
            super(EvpMdRef.SHA512.EVP_MD);
        }
    }

    public static final class SHA512RSAPSS extends RSAPSSPadding {
        public SHA512RSAPSS() {
            super(EvpMdRef.SHA512.EVP_MD, "SHA-512", EvpMdRef.SHA512.SIZE_BYTES);
        }
    }

    private OpenSSLSignature(long r2, EngineType r4) {
        this.singleByte = new byte[1];
        this.engineType = r4;
        this.evpMdRef = r2;
    }

    /* synthetic */ OpenSSLSignature(long r1, EngineType r3, AnonymousClass1 r4) {
        this(r1, r3);
    }

    private void checkEngineType(OpenSSLKey r4) throws InvalidKeyException {
        int r5 = NativeCrypto.EVP_PKEY_type(r4.getNativeRef());
        int r0 = AnonymousClass1.$SwitchMap$org$conscrypt$OpenSSLSignature$EngineType[this.engineType.ordinal()];
        if (r0 == 1) goto L14;
        if (r0 != 2) goto L12;
        if (r5 != 408) goto L10;
        return;
    L10:
        throw new InvalidKeyException("Signature initialized as " + this.engineType + " (not EC)");
    L12:
        throw new InvalidKeyException("Key must be of type " + this.engineType);
    L14:
        if (r5 != 6) goto L17;
        return;
    L17:
        throw new InvalidKeyException("Signature initialized as " + this.engineType + " (not RSA)");
    }

    private void initInternal(OpenSSLKey r1, boolean r2) throws InvalidKeyException {
        checkEngineType(r1);
        this.key = r1;
        this.signing = r2;
        resetContext();     // Catch: InvalidAlgorithmParameterException -> L5
        return;
    L5:
        e = move-exception;
        throw new InvalidKeyException(e);
    }

    private void resetContext() throws InvalidAlgorithmParameterException {
        NativeRef.EVP_MD_CTX r0 = new NativeRef.EVP_MD_CTX(NativeCrypto.EVP_MD_CTX_create());
        if (this.signing == false) goto L5;
        long r1 = NativeCrypto.EVP_DigestSignInit(r0, this.evpMdRef, this.key.getNativeRef());
    L6:
        this.evpPkeyCtx = r1;
        configureEVP_PKEY_CTX(this.evpPkeyCtx);
        this.ctx = r0;
        return;
    L5:
        r1 = NativeCrypto.EVP_DigestVerifyInit(r0, this.evpMdRef, this.key.getNativeRef());
        goto L6
    }

    protected void configureEVP_PKEY_CTX(long r1) throws InvalidAlgorithmParameterException {
    }

    @Override // java.security.SignatureSpi
    @Deprecated
    protected Object engineGetParameter(String r1) throws InvalidParameterException {
        return null;
    }

    @Override // java.security.SignatureSpi
    protected void engineInitSign(PrivateKey r2) throws InvalidKeyException {
        initInternal(OpenSSLKey.fromPrivateKey(r2), true);
    }

    @Override // java.security.SignatureSpi
    protected void engineInitVerify(PublicKey r2) throws InvalidKeyException {
        initInternal(OpenSSLKey.fromPublicKey(r2), false);
    }

    @Override // java.security.SignatureSpi
    @Deprecated
    protected void engineSetParameter(String r1, Object r2) throws InvalidParameterException {
    }

    @Override // java.security.SignatureSpi
    protected byte[] engineSign() throws SignatureException {
        byte[] r1 = NativeCrypto.EVP_DigestSignFinal(this.ctx);     // Catch: Throwable -> L8 Exception -> L10
        resetContext();     // Catch: InvalidAlgorithmParameterException -> L6
        return r1;
    L7:
        throw new AssertionError("Reset of context failed after it was successful once");
    L8:
        th = move-exception;
        resetContext();     // Catch: InvalidAlgorithmParameterException -> L15
        throw th;
    L16:
        throw new AssertionError("Reset of context failed after it was successful once");
    L10:
        e = move-exception;
        throw new SignatureException(e);     // Catch: Throwable -> L8
    }

    @Override // java.security.SignatureSpi
    protected void engineUpdate(byte r3) {
        byte[] r0 = this.singleByte;
        r0[0] = r3;
        engineUpdate(r0, 0, 1);
    }

    @Override // java.security.SignatureSpi
    protected void engineUpdate(ByteBuffer r7) {
        if (r7.hasRemaining() == true) goto L6;
        return;
    L6:
        if (r7.isDirect() == true) goto L9;
        super.engineUpdate(r7);
        return;
    L9:
        long r0 = NativeCrypto.getDirectBufferAddress(r7);
        if (r0 != 0) goto L13;
        super.engineUpdate(r7);
        return;
    L13:
        int r2 = r7.position();
        if (r2 < 0) goto L26;
        long r1 = r0 + ((long) r2);
        int r3 = r7.remaining();
        if (r3 < 0) goto L24;
        NativeRef.EVP_MD_CTX r4 = this.ctx;
        if (this.signing == false) goto L20;
        NativeCrypto.EVP_DigestSignUpdateDirect(r4, r1, r3);
    L21:
        r7.position(r2 + r3);
        return;
    L20:
        NativeCrypto.EVP_DigestVerifyUpdateDirect(r4, r1, r3);
        goto L21
    L24:
        throw new RuntimeException("Negative remaining amount");
    L26:
        throw new RuntimeException("Negative position");
    }

    @Override // java.security.SignatureSpi
    protected void engineUpdate(byte[] r3, int r4, int r5) {
        NativeRef.EVP_MD_CTX r0 = this.ctx;
        if (this.signing == false) goto L5;
        NativeCrypto.EVP_DigestSignUpdate(r0, r3, r4, r5);
        return;
    L5:
        NativeCrypto.EVP_DigestVerifyUpdate(r0, r3, r4, r5);
    }

    @Override // java.security.SignatureSpi
    protected boolean engineVerify(byte[] r5) throws SignatureException {
        NativeRef.EVP_MD_CTX r1 = this.ctx;
        boolean r6 = NativeCrypto.EVP_DigestVerifyFinal(r1, r5, 0, r5.length);     // Catch: Throwable -> L8 Exception -> L10
        resetContext();     // Catch: InvalidAlgorithmParameterException -> L6
        return r6;
    L7:
        throw new AssertionError("Reset of context failed after it was successful once");
    L8:
        th = move-exception;
        resetContext();     // Catch: InvalidAlgorithmParameterException -> L15
        throw th;
    L16:
        throw new AssertionError("Reset of context failed after it was successful once");
    L10:
        e = move-exception;
        throw new SignatureException(e);     // Catch: Throwable -> L8
    }

    protected final long getEVP_PKEY_CTX() {
        return this.evpPkeyCtx;
    }
}
