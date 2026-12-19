package org.conscrypt;

import java.security.AlgorithmParameters;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.InvalidParameterException;
import java.security.Key;
import java.security.KeyFactory;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.X509EncodedKeySpec;
import java.util.Arrays;
import java.util.Locale;
import javax.crypto.BadPaddingException;
import javax.crypto.CipherSpi;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKey;
import javax.crypto.ShortBufferException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes12.dex */
public abstract class OpenSSLCipher extends CipherSpi {
    private int blockSize;
    byte[] encodedKey;
    private boolean encrypting;
    byte[] iv;
    Mode mode;
    private Padding padding;

    static final enum Mode extends Enum<Mode> {
        private static final /* synthetic */ Mode[] $VALUES = null;
        public static final Mode CBC = null;
        public static final Mode CTR = null;
        public static final Mode ECB = null;
        public static final Mode GCM = null;
        public static final Mode GCM_SIV = null;
        public static final Mode NONE = null;
        public static final Mode POLY1305 = null;

        static {
            Mode r0 = new Mode("NONE", 0);
            NONE = r0;
            Mode r1 = new Mode("CBC", 1);
            CBC = r1;
            Mode r3 = new Mode("CTR", 2);
            CTR = r3;
            Mode r5 = new Mode("ECB", 3);
            ECB = r5;
            Mode r7 = new Mode("GCM", 4);
            GCM = r7;
            Mode r9 = new Mode("GCM_SIV", 5);
            GCM_SIV = r9;
            Mode r11 = new Mode("POLY1305", 6);
            POLY1305 = r11;
            $VALUES = new Mode[]{r0, r1, r3, r5, r7, r9, r11};
        }

        private Mode(String r1, int r2) {
            super(r1, r2);
        }

        public static Mode getNormalized(String r1) {
            String r2 = r1.toUpperCase(Locale.US);
            if (r2.equals("GCM-SIV") == false) goto L7;
            return GCM_SIV;
        L7:
            if (r2.equals("GCM_SIV") == true) goto L11;
            return valueOf(r2);
        L11:
            throw new IllegalArgumentException("Invalid mode");
        }

        public static Mode valueOf(String r1) {
            return (Mode) Enum.valueOf(Mode.class, r1);
        }

        public static Mode[] values() {
            return (Mode[]) $VALUES.clone();
        }
    }

    static final enum Padding extends Enum<Padding> {
        private static final /* synthetic */ Padding[] $VALUES = null;
        public static final Padding NOPADDING = null;
        public static final Padding PKCS5PADDING = null;
        public static final Padding PKCS7PADDING = null;

        static {
            Padding r0 = new Padding("NOPADDING", 0);
            NOPADDING = r0;
            Padding r1 = new Padding("PKCS5PADDING", 1);
            PKCS5PADDING = r1;
            Padding r3 = new Padding("PKCS7PADDING", 2);
            PKCS7PADDING = r3;
            $VALUES = new Padding[]{r0, r1, r3};
        }

        private Padding(String r1, int r2) {
            super(r1, r2);
        }

        public static Padding getNormalized(String r1) {
            Padding r2 = valueOf(r1.toUpperCase(Locale.US));
            if (r2 == PKCS7PADDING) goto L5;
            return r2;
        L5:
            return PKCS5PADDING;
        }

        public static Padding valueOf(String r1) {
            return (Padding) Enum.valueOf(Padding.class, r1);
        }

        public static Padding[] values() {
            return (Padding[]) $VALUES.clone();
        }
    }

    OpenSSLCipher() {
        this.mode = Mode.ECB;
        this.padding = Padding.PKCS5PADDING;
    }

    OpenSSLCipher(Mode r2, Padding r3) {
        this.mode = Mode.ECB;
        Padding r0 = Padding.NOPADDING;
        this.mode = r2;
        this.padding = r3;
        this.blockSize = getCipherBlockSize();
    }

    private byte[] checkAndSetEncodedKey(int r3, Key r4) throws InvalidKeyException {
        if (r3 != 1) goto L5;
    L15:
        this.encrypting = true;
    L17:
        if ((r4 instanceof SecretKey) == false) goto L25;
        byte[] r5 = r4.getEncoded();
        if (r5 == null) goto L23;
        checkSupportedKeySize(r5.length);
        this.encodedKey = r5;
        return r5;
    L23:
        throw new InvalidKeyException("key.getEncoded() == null");
    L25:
        throw new InvalidKeyException("Only SecretKey is supported");
    L5:
        if (r3 == 3) goto L15;
        if (r3 != 2) goto L10;
    L14:
        this.encrypting = false;
        goto L17
    L10:
        if (r3 == 4) goto L14;
        throw new InvalidParameterException("Unsupported opmode " + r3);
    }

    abstract void checkSupportedKeySize(int r1) throws InvalidKeyException;

    abstract void checkSupportedMode(Mode r1) throws NoSuchAlgorithmException;

    abstract void checkSupportedPadding(Padding r1) throws NoSuchPaddingException;

    abstract int doFinalInternal(byte[] r1, int r2, int r3) throws IllegalBlockSizeException, BadPaddingException, ShortBufferException;

    @Override // javax.crypto.CipherSpi
    protected int engineDoFinal(byte[] r9, int r10, int r11, byte[] r12, int r13) throws ShortBufferException, IllegalBlockSizeException, BadPaddingException {
        if (r12 == null) goto L10;
        int r7 = getOutputSizeForFinal(r11);
        if (r11 <= 0) goto L6;
        int r14 = updateInternal(r9, r10, r11, r12, r13, r7);
        r13 = r13 + r14;
        r7 = r7 - r14;
    L8:
        return r14 + doFinalInternal(r12, r13, r7);
    L6:
        r14 = 0;
        goto L8
    L10:
        throw new NullPointerException("output == null");
    }

    @Override // javax.crypto.CipherSpi
    protected byte[] engineDoFinal(byte[] r12, int r13, int r14) throws IllegalBlockSizeException, BadPaddingException {
        int r7 = getOutputSizeForFinal(r14);
        byte[] r8 = new byte[r7];
        if (r14 > 0) goto L26;
        int r15 = 0;
    L24:
        int r16 = r15 + doFinalInternal(r8, r15, r7 - r15);
        if (r16 != r7) goto L16;
        return r8;
    L16:
        if (r16 != 0) goto L20;
        return EmptyArray.BYTE;
    L20:
        return Arrays.copyOfRange(r8, 0, r16);
    L21:
        e = move-exception;
        throw new RuntimeException("our calculated buffer was too small", e);
    L26:
        r15 = updateInternal(r12, r13, r14, r8, 0, r7);     // Catch: ShortBufferException -> L7
    L7:
        e = move-exception;
        throw new RuntimeException("our calculated buffer was too small", e);
    }

    @Override // javax.crypto.CipherSpi
    protected int engineGetBlockSize() {
        return this.blockSize;
    }

    @Override // javax.crypto.CipherSpi
    protected byte[] engineGetIV() {
        return this.iv;
    }

    @Override // javax.crypto.CipherSpi
    protected int engineGetKeySize(Key r2) throws InvalidKeyException {
        if ((r2 instanceof SecretKey) == false) goto L11;
        byte[] r3 = r2.getEncoded();
        if (r3 == null) goto L9;
        checkSupportedKeySize(r3.length);
        return r3.length * 8;
    L9:
        throw new InvalidKeyException("key.getEncoded() == null");
    L11:
        throw new InvalidKeyException("Only SecretKey is supported");
    }

    @Override // javax.crypto.CipherSpi
    protected int engineGetOutputSize(int r2) {
        return Math.max(getOutputSizeForUpdate(r2), getOutputSizeForFinal(r2));
    }

    @Override // javax.crypto.CipherSpi
    protected AlgorithmParameters engineGetParameters() {
        byte[] r0 = this.iv;
        if (r0 != null) goto L5;
    L8:
        return null;
    L5:
        if (r0.length <= 0) goto L8;
        AlgorithmParameters r1 = AlgorithmParameters.getInstance(getBaseCipherName());     // Catch: Throwable -> L9
        r1.init(new IvParameterSpec(this.iv));     // Catch: Throwable -> L9
        return r1;
    }

    @Override // javax.crypto.CipherSpi
    protected void engineInit(int r1, Key r2, AlgorithmParameters r3, SecureRandom r4) throws InvalidKeyException, InvalidAlgorithmParameterException {
        engineInit(r1, r2, getParameterSpec(r3), r4);
    }

    @Override // javax.crypto.CipherSpi
    protected void engineInit(int r1, Key r2, SecureRandom r3) throws InvalidKeyException {
        checkAndSetEncodedKey(r1, r2);
        engineInitInternal(this.encodedKey, null, r3);     // Catch: InvalidAlgorithmParameterException -> L5
        return;
    L5:
        e = move-exception;
        throw new RuntimeException(e);
    }

    @Override // javax.crypto.CipherSpi
    protected void engineInit(int r1, Key r2, AlgorithmParameterSpec r3, SecureRandom r4) throws InvalidKeyException, InvalidAlgorithmParameterException {
        checkAndSetEncodedKey(r1, r2);
        engineInitInternal(this.encodedKey, r3, r4);
    }

    abstract void engineInitInternal(byte[] r1, AlgorithmParameterSpec r2, SecureRandom r3) throws InvalidKeyException, InvalidAlgorithmParameterException;

    @Override // javax.crypto.CipherSpi
    protected void engineSetMode(String r5) throws NoSuchAlgorithmException {
        Mode r6 = Mode.getNormalized(r5);     // Catch: IllegalArgumentException -> L5
        checkSupportedMode(r6);
        this.mode = r6;
        return;
    L5:
        e = move-exception;
        NoSuchAlgorithmException r1 = new NoSuchAlgorithmException("No such mode: " + r5);
        r1.initCause(e);
        throw r1;
    }

    @Override // javax.crypto.CipherSpi
    protected void engineSetPadding(String r5) throws NoSuchPaddingException {
        Padding r6 = Padding.getNormalized(r5);     // Catch: IllegalArgumentException -> L5
        checkSupportedPadding(r6);
        this.padding = r6;
        return;
    L5:
        e = move-exception;
        NoSuchPaddingException r1 = new NoSuchPaddingException("No such padding: " + r5);
        r1.initCause(e);
        throw r1;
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
    protected int engineUpdate(byte[] r8, int r9, int r10, byte[] r11, int r12) throws ShortBufferException {
        return updateInternal(r8, r9, r10, r11, r12, getOutputSizeForUpdate(r10));
    }

    @Override // javax.crypto.CipherSpi
    protected byte[] engineUpdate(byte[] r10, int r11, int r12) {
        int r7 = getOutputSizeForUpdate(r12);
        if (r7 <= 0) goto L5;
        byte[] r0 = new byte[r7];
    L6:
        byte[] r8 = r0;
        int r13 = updateInternal(r10, r11, r12, r8, 0, r7);     // Catch: ShortBufferException -> L16
        if (r8.length != r13) goto L11;
        return r8;
    L11:
        if (r13 != 0) goto L15;
        return EmptyArray.BYTE;
    L15:
        return Arrays.copyOfRange(r8, 0, r13);
    L17:
        throw new RuntimeException("calculated buffer size was wrong: " + r7);
    L5:
        r0 = EmptyArray.BYTE;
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

    abstract String getBaseCipherName();

    abstract int getCipherBlockSize();

    abstract int getOutputSizeForFinal(int r1);

    abstract int getOutputSizeForUpdate(int r1);

    Padding getPadding() {
        return this.padding;
    }

    protected AlgorithmParameterSpec getParameterSpec(AlgorithmParameters r3) throws InvalidAlgorithmParameterException {
        if (r3 != null) goto L10;
        return null;
    L10:
        return r3.getParameterSpec(IvParameterSpec.class);
    L5:
        e = move-exception;
        throw new InvalidAlgorithmParameterException("Params must be convertible to IvParameterSpec", e);
    }

    boolean isEncrypting() {
        return this.encrypting;
    }

    boolean supportsVariableSizeIv() {
        return false;
    }

    boolean supportsVariableSizeKey() {
        return false;
    }

    abstract int updateInternal(byte[] r1, int r2, int r3, byte[] r4, int r5, int r6) throws ShortBufferException;
}
