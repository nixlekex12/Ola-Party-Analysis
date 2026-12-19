package org.conscrypt;

import java.nio.ByteBuffer;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.NoSuchAlgorithmException;
import java.security.spec.AlgorithmParameterSpec;
import javax.crypto.MacSpi;
import javax.crypto.SecretKey;

/* JADX INFO: loaded from: classes12.dex */
public abstract class OpenSSLMac extends MacSpi {
    private NativeRef.HMAC_CTX ctx;
    private final long evp_md;
    private byte[] keyBytes;
    private final byte[] singleByte;
    private final int size;

    /* JADX INFO: renamed from: org.conscrypt.OpenSSLMac$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    public static final class HmacMD5 extends OpenSSLMac {
        public HmacMD5() {
            super(EvpMdRef.MD5.EVP_MD, EvpMdRef.MD5.SIZE_BYTES, null);
        }
    }

    public static final class HmacSHA1 extends OpenSSLMac {
        public HmacSHA1() {
            super(EvpMdRef.SHA1.EVP_MD, EvpMdRef.SHA1.SIZE_BYTES, null);
        }
    }

    public static final class HmacSHA224 extends OpenSSLMac {
        public HmacSHA224() throws NoSuchAlgorithmException {
            super(EvpMdRef.SHA224.EVP_MD, EvpMdRef.SHA224.SIZE_BYTES, null);
        }
    }

    public static final class HmacSHA256 extends OpenSSLMac {
        public HmacSHA256() throws NoSuchAlgorithmException {
            super(EvpMdRef.SHA256.EVP_MD, EvpMdRef.SHA256.SIZE_BYTES, null);
        }
    }

    public static final class HmacSHA384 extends OpenSSLMac {
        public HmacSHA384() throws NoSuchAlgorithmException {
            super(EvpMdRef.SHA384.EVP_MD, EvpMdRef.SHA384.SIZE_BYTES, null);
        }
    }

    public static final class HmacSHA512 extends OpenSSLMac {
        public HmacSHA512() {
            super(EvpMdRef.SHA512.EVP_MD, EvpMdRef.SHA512.SIZE_BYTES, null);
        }
    }

    private OpenSSLMac(long r2, int r4) {
        this.singleByte = new byte[1];
        this.evp_md = r2;
        this.size = r4;
    }

    /* synthetic */ OpenSSLMac(long r1, int r3, AnonymousClass1 r4) {
        this(r1, r3);
    }

    private final void resetContext() {
        NativeRef.HMAC_CTX r0 = new NativeRef.HMAC_CTX(NativeCrypto.HMAC_CTX_new());
        byte[] r1 = this.keyBytes;
        if (r1 == null) goto L5;
        NativeCrypto.HMAC_Init_ex(r0, r1, this.evp_md);
    L5:
        this.ctx = r0;
    }

    @Override // javax.crypto.MacSpi
    protected byte[] engineDoFinal() {
        byte[] r0 = NativeCrypto.HMAC_Final(this.ctx);
        resetContext();
        return r0;
    }

    @Override // javax.crypto.MacSpi
    protected int engineGetMacLength() {
        return this.size;
    }

    @Override // javax.crypto.MacSpi
    protected void engineInit(Key r2, AlgorithmParameterSpec r3) throws InvalidKeyException, InvalidAlgorithmParameterException {
        if ((r2 instanceof SecretKey) == false) goto L14;
        if (r3 != null) goto L12;
        byte[] r4 = r2.getEncoded();
        this.keyBytes = r4;
        if (r4 == null) goto L10;
        resetContext();
        return;
    L10:
        throw new InvalidKeyException("key cannot be encoded");
    L12:
        throw new InvalidAlgorithmParameterException("unknown parameter type");
    L14:
        throw new InvalidKeyException("key must be a SecretKey");
    }

    @Override // javax.crypto.MacSpi
    protected void engineReset() {
        resetContext();
    }

    @Override // javax.crypto.MacSpi
    protected void engineUpdate(byte r3) {
        byte[] r0 = this.singleByte;
        r0[0] = r3;
        engineUpdate(r0, 0, 1);
    }

    @Override // javax.crypto.MacSpi
    protected void engineUpdate(ByteBuffer r6) {
        if (r6.hasRemaining() == true) goto L6;
        return;
    L6:
        if (r6.isDirect() == true) goto L9;
        super.engineUpdate(r6);
        return;
    L9:
        long r0 = NativeCrypto.getDirectBufferAddress(r6);
        if (r0 != 0) goto L13;
        super.engineUpdate(r6);
        return;
    L13:
        int r2 = r6.position();
        if (r2 < 0) goto L22;
        long r1 = r0 + ((long) r2);
        int r3 = r6.remaining();
        if (r3 < 0) goto L20;
        NativeCrypto.HMAC_UpdateDirect(this.ctx, r1, r3);
        r6.position(r2 + r3);
        return;
    L20:
        throw new RuntimeException("Negative remaining amount");
    L22:
        throw new RuntimeException("Negative position");
    }

    @Override // javax.crypto.MacSpi
    protected void engineUpdate(byte[] r2, int r3, int r4) {
        NativeCrypto.HMAC_Update(this.ctx, r2, r3, r4);
    }
}
