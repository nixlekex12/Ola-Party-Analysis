package org.conscrypt;

import java.lang.reflect.InvocationTargetException;
import java.nio.ByteBuffer;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import java.util.Arrays;
import javax.crypto.BadPaddingException;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.ShortBufferException;
import javax.crypto.spec.IvParameterSpec;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes12.dex */
public abstract class OpenSSLAeadCipher extends OpenSSLCipher {
    private static int lastGlobalMessageSize = 32;
    private byte[] aad;
    byte[] buf;
    int bufCount;
    long evpAead;
    private boolean mustInitialize;
    private byte[] previousIv;
    private byte[] previousKey;
    int tagLengthInBytes;

    static {
    }

    public OpenSSLAeadCipher(OpenSSLCipher.Mode r2) {
        super(r2, OpenSSLCipher.Padding.NOPADDING);
    }

    private boolean arraysAreEqual(byte[] r6, byte[] r7) {
        if (r6.length == r7.length) goto L5;
        return false;
    L5:
        int r0 = 0;
        int r1 = 0;
    L7:
        if (r0 >= r6.length) goto L9;
        r1 = r1 | (r6[r0] ^ r7[r0]);
        r0 = r0 + 1;
        goto L7
    L9:
        if (r1 != 0) goto L13;
        return true;
    L13:
        return false;
    }

    private void checkInitialization() {
        if (this.mustInitialize == true) goto L6;
        return;
    L6:
        throw new IllegalStateException("Cannot re-use same key and IV for multiple encryptions");
    }

    private void expand(int r5) {
        int r0 = this.bufCount;
        int r1 = r0 + r5;
        byte[] r2 = this.buf;
        if (r1 > r2.length) goto L5;
        return;
    L5:
        byte[] r6 = new byte[(r5 + r0) * 2];
        System.arraycopy(r2, 0, r6, 0, r0);
        this.buf = r6;
    }

    private void reset() {
        this.aad = null;
        int r0 = lastGlobalMessageSize;
        byte[] r1 = this.buf;
        if (r1 != null) goto L5;
        this.buf = new byte[r0];
    L11:
        this.bufCount = 0;
        return;
    L5:
        int r2 = this.bufCount;
        if (r2 <= 0) goto L11;
        if (r2 == r0) goto L11;
        lastGlobalMessageSize = r2;
        if (r1.length == r2) goto L11;
        this.buf = new byte[r2];
        goto L11
    }

    private void throwAEADBadTagExceptionIfAvailable(String r6, Throwable r7) throws BadPaddingException {
        BadPaddingException r2 = null;
        BadPaddingException r8 = (BadPaddingException) Class.forName("javax.crypto.AEADBadTagException").getConstructor(new Class[]{String.class}).newInstance(new Object[]{r6});     // Catch: InvocationTargetException -> L8 Throwable -> L11
        r8.initCause(r7);     // Catch: Throwable -> L7 InvocationTargetException -> L8
    L13:
        if (r8 != null) goto L15;
        return;
    L15:
        throw r8;
    L7:
        r2 = r8;
    L8:
        e = move-exception;
        throw ((BadPaddingException) new BadPaddingException().initCause(e.getTargetException()));
    L12:
        r8 = r2;
    }

    boolean allowsNonceReuse() {
        return false;
    }

    @Override // org.conscrypt.OpenSSLCipher
    void checkSupportedPadding(OpenSSLCipher.Padding r2) throws NoSuchPaddingException {
        if (r2 != OpenSSLCipher.Padding.NOPADDING) goto L6;
        return;
    L6:
        throw new NoSuchPaddingException("Must be NoPadding for AEAD ciphers");
    }

    void checkSupportedTagLength(int r4) throws InvalidAlgorithmParameterException {
        if ((r4 % 8) != 0) goto L6;
        return;
    L6:
        throw new InvalidAlgorithmParameterException("Tag length must be a multiple of 8; was " + r4);
    }

    int doFinalInternal(ByteBuffer r10, ByteBuffer r11) throws ShortBufferException, IllegalBlockSizeException, BadPaddingException {
        checkInitialization();
    L11:
        e = move-exception;
        throwAEADBadTagExceptionIfAvailable(e.getMessage(), e.getCause());
        throw e;
    L4:
        if (isEncrypting() == false) goto L6;
        int r12 = NativeCrypto.EVP_AEAD_CTX_seal_buf(this.evpAead, this.encodedKey, this.tagLengthInBytes, r11, this.iv, r10, this.aad);     // Catch: BadPaddingException -> L11
    L8:
        if (isEncrypting() == false) goto L10;
        this.mustInitialize = true;
    L10:
        return r12;
    L6:
        r12 = NativeCrypto.EVP_AEAD_CTX_open_buf(this.evpAead, this.encodedKey, this.tagLengthInBytes, r11, this.iv, r10, this.aad);     // Catch: BadPaddingException -> L11
        goto L8
    }

    @Override // org.conscrypt.OpenSSLCipher
    int doFinalInternal(byte[] r12, int r13, int r14) throws ShortBufferException, IllegalBlockSizeException, BadPaddingException {
        checkInitialization();
    L12:
        e = move-exception;
        throwAEADBadTagExceptionIfAvailable(e.getMessage(), e.getCause());
        throw e;
    L4:
        if (isEncrypting() == false) goto L6;
        int r15 = NativeCrypto.EVP_AEAD_CTX_seal(this.evpAead, this.encodedKey, this.tagLengthInBytes, r12, r13, this.iv, this.buf, 0, this.bufCount, this.aad);     // Catch: BadPaddingException -> L12
    L8:
        if (isEncrypting() == false) goto L10;
        this.mustInitialize = true;
    L10:
        reset();
        return r15;
    L6:
        r15 = NativeCrypto.EVP_AEAD_CTX_open(this.evpAead, this.encodedKey, this.tagLengthInBytes, r12, r13, this.iv, this.buf, 0, this.bufCount, this.aad);     // Catch: BadPaddingException -> L12
        goto L8
    }

    @Override // javax.crypto.CipherSpi
    protected int engineDoFinal(ByteBuffer r3, ByteBuffer r4) throws ShortBufferException, IllegalBlockSizeException, BadPaddingException {
        if (r3 == null) goto L26;
        if (r4 == null) goto L26;
        if (getOutputSizeForFinal(r3.remaining()) > r4.remaining()) goto L24;
        if (r4.isReadOnly() == true) goto L22;
        if (this.bufCount == 0) goto L13;
        return super.engineDoFinal(r3, r4);
    L13:
        if (r3.isDirect() == true) goto L16;
        ByteBuffer r0 = ByteBuffer.allocateDirect(r3.remaining());
        r0.mark();
        r0.put(r3);
        r0.reset();
        r3 = r0;
    L16:
        if (r4.isDirect() == true) goto L18;
        ByteBuffer r1 = ByteBuffer.allocateDirect(getOutputSizeForFinal(r3.remaining()));
        int r2 = doFinalInternal(r3, r1);
        r4.put(r1);
    L19:
        r3.position(r3.limit());
        return r2;
    L18:
        r2 = doFinalInternal(r3, r4);
        r4.position(r4.position() + r2);
        goto L19
    L22:
        throw new IllegalArgumentException("Cannot write to Read Only ByteBuffer");
    L24:
        throw new ShortBufferWithoutStackTraceException("Insufficient Bytes for Output Buffer");
    L26:
        throw new NullPointerException("Null ByteBuffer Error");
    }

    @Override // org.conscrypt.OpenSSLCipher, javax.crypto.CipherSpi
    protected int engineDoFinal(byte[] r3, int r4, int r5, byte[] r6, int r7) throws ShortBufferException, IllegalBlockSizeException, BadPaddingException {
        if (r6 == null) goto L9;
        if (getOutputSizeForFinal(r5) <= (r6.length - r7)) goto L9;
        throw new ShortBufferWithoutStackTraceException("Insufficient output space");
    L9:
        return super.engineDoFinal(r3, r4, r5, r6, r7);
    }

    @Override // org.conscrypt.OpenSSLCipher
    void engineInitInternal(byte[] r4, AlgorithmParameterSpec r5, SecureRandom r6) throws InvalidKeyException, InvalidAlgorithmParameterException {
        byte[] r0 = null;
        int r1 = TJ.FLAG_FORCESSE3;
        if (r5 == null) goto L11;
        GCMParameters r2 = Platform.fromGCMParameterSpec(r5);
        if (r2 == null) goto L9;
        r0 = r2.getIV();
        r1 = r2.getTLen();
        goto L11
    L9:
        if ((r5 instanceof IvParameterSpec) == false) goto L11;
        r0 = ((IvParameterSpec) r5).getIV();
    L11:
        checkSupportedTagLength(r1);
        this.tagLengthInBytes = r1 / 8;
        boolean r7 = isEncrypting();
        long r3 = getEVP_AEAD(r4.length);
        this.evpAead = r3;
        int r8 = NativeCrypto.EVP_AEAD_nonce_length(r3);
        if (r0 != null) goto L21;
        if (r8 == 0) goto L21;
        if (r7 == false) goto L20;
        r0 = new byte[r8];
        if (r6 == null) goto L18;
        r6.nextBytes(r0);
    L33:
        if (isEncrypting() == false) goto L49;
        if (r0 == null) goto L49;
        if (allowsNonceReuse() == true) goto L49;
        byte[] r9 = this.previousKey;
        if (r9 != null) goto L40;
    L48:
        this.previousKey = r4;
        this.previousIv = r0;
        goto L49
    L40:
        if (this.previousIv == null) goto L48;
        if (arraysAreEqual(r9, r4) == false) goto L48;
        if (arraysAreEqual(this.previousIv, r0) == false) goto L48;
        this.mustInitialize = true;
        throw new InvalidAlgorithmParameterException("When using AEAD key and IV must not be re-used");
    L49:
        this.mustInitialize = false;
        this.iv = r0;
        reset();
        return;
    L18:
        NativeCrypto.RAND_bytes(r0);
        goto L33
    L20:
        throw new InvalidAlgorithmParameterException("IV must be specified in " + this.mode + " mode");
    L21:
        if (r8 != 0) goto L26;
        if (r0 == null) goto L26;
        throw new InvalidAlgorithmParameterException("IV not used in " + this.mode + " mode");
    L26:
        if (r0 == null) goto L33;
        if (r0.length == r8) goto L33;
        throw new InvalidAlgorithmParameterException("Expected IV length of " + r8 + " but was " + r0.length);
    }

    @Override // javax.crypto.CipherSpi
    protected void engineUpdateAAD(ByteBuffer r5) {
        checkInitialization();
        byte[] r0 = this.aad;
        if (r0 != null) goto L5;
        byte[] r1 = new byte[r5.remaining()];
        this.aad = r1;
        r5.get(r1);
        return;
    L5:
        byte[] r2 = new byte[r0.length + r5.remaining()];
        byte[] r3 = this.aad;
        System.arraycopy(r3, 0, r2, 0, r3.length);
        r5.get(r2, this.aad.length, r5.remaining());
        this.aad = r2;
    }

    @Override // javax.crypto.CipherSpi
    protected void engineUpdateAAD(byte[] r5, int r6, int r7) {
        checkInitialization();
        byte[] r0 = this.aad;
        if (r0 != null) goto L5;
        this.aad = Arrays.copyOfRange(r5, r6, r7 + r6);
        return;
    L5:
        byte[] r1 = new byte[r0.length + r7];
        System.arraycopy(r0, 0, r1, 0, r0.length);
        System.arraycopy(r5, r6, r1, this.aad.length, r7);
        this.aad = r1;
    }

    abstract long getEVP_AEAD(int r1) throws InvalidKeyException;

    @Override // org.conscrypt.OpenSSLCipher
    int getOutputSizeForFinal(int r4) {
        int r0 = this.bufCount + r4;
        if (isEncrypting() == false) goto L5;
        int r5 = NativeCrypto.EVP_AEAD_max_overhead(this.evpAead);
    L7:
        return r0 + r5;
    L5:
        r5 = 0;
        goto L7
    }

    @Override // org.conscrypt.OpenSSLCipher
    int getOutputSizeForUpdate(int r1) {
        return 0;
    }

    @Override // org.conscrypt.OpenSSLCipher
    int updateInternal(byte[] r1, int r2, int r3, byte[] r4, int r5, int r6) throws ShortBufferException {
        checkInitialization();
        if (this.buf == null) goto L10;
        ArrayUtils.checkOffsetAndCount(r1.length, r2, r3);
        if (r3 <= 0) goto L11;
        expand(r3);
        System.arraycopy(r1, r2, this.buf, this.bufCount, r3);
        this.bufCount += r3;
        return 0;
    L11:
        return 0;
    L10:
        throw new IllegalStateException("Cipher not initialized");
    }
}
