package org.conscrypt;

import java.nio.ByteBuffer;
import java.security.MessageDigestSpi;
import java.security.NoSuchAlgorithmException;

/* JADX INFO: loaded from: classes12.dex */
public class OpenSSLMessageDigestJDK extends MessageDigestSpi implements Cloneable {
    private final NativeRef.EVP_MD_CTX ctx;
    private boolean digestInitializedInContext;
    private final long evp_md;
    private final byte[] singleByte;
    private final int size;

    /* JADX INFO: renamed from: org.conscrypt.OpenSSLMessageDigestJDK$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    public static final class MD5 extends OpenSSLMessageDigestJDK {
        public MD5() throws NoSuchAlgorithmException {
            super(EvpMdRef.MD5.EVP_MD, EvpMdRef.MD5.SIZE_BYTES, null);
        }
    }

    public static final class SHA1 extends OpenSSLMessageDigestJDK {
        public SHA1() throws NoSuchAlgorithmException {
            super(EvpMdRef.SHA1.EVP_MD, EvpMdRef.SHA1.SIZE_BYTES, null);
        }
    }

    public static final class SHA224 extends OpenSSLMessageDigestJDK {
        public SHA224() throws NoSuchAlgorithmException {
            super(EvpMdRef.SHA224.EVP_MD, EvpMdRef.SHA224.SIZE_BYTES, null);
        }
    }

    public static final class SHA256 extends OpenSSLMessageDigestJDK {
        public SHA256() throws NoSuchAlgorithmException {
            super(EvpMdRef.SHA256.EVP_MD, EvpMdRef.SHA256.SIZE_BYTES, null);
        }
    }

    public static final class SHA384 extends OpenSSLMessageDigestJDK {
        public SHA384() throws NoSuchAlgorithmException {
            super(EvpMdRef.SHA384.EVP_MD, EvpMdRef.SHA384.SIZE_BYTES, null);
        }
    }

    public static final class SHA512 extends OpenSSLMessageDigestJDK {
        public SHA512() throws NoSuchAlgorithmException {
            super(EvpMdRef.SHA512.EVP_MD, EvpMdRef.SHA512.SIZE_BYTES, null);
        }
    }

    private OpenSSLMessageDigestJDK(long r2, int r4) throws NoSuchAlgorithmException {
        this.singleByte = new byte[1];
        this.evp_md = r2;
        this.size = r4;
        this.ctx = new NativeRef.EVP_MD_CTX(NativeCrypto.EVP_MD_CTX_create());
    }

    private OpenSSLMessageDigestJDK(long r2, int r4, NativeRef.EVP_MD_CTX r5, boolean r6) {
        this.singleByte = new byte[1];
        this.evp_md = r2;
        this.size = r4;
        this.ctx = r5;
        this.digestInitializedInContext = r6;
    }

    /* synthetic */ OpenSSLMessageDigestJDK(long r1, int r3, AnonymousClass1 r4) throws NoSuchAlgorithmException {
        this(r1, r3);
    }

    private synchronized void ensureDigestInitializedInContext() {
        monitor-enter(this);
    L8:
        th = move-exception;
        throw th;
    L4:
        if (this.digestInitializedInContext == true) goto L6;
        NativeCrypto.EVP_DigestInit_ex(this.ctx, this.evp_md);     // Catch: Throwable -> L8
        this.digestInitializedInContext = true;     // Catch: Throwable -> L8
    L6:
        monitor-exit(this);
    }

    @Override // java.security.MessageDigestSpi
    public Object clone() {
        NativeRef.EVP_MD_CTX r4 = new NativeRef.EVP_MD_CTX(NativeCrypto.EVP_MD_CTX_create());
        if (this.digestInitializedInContext == false) goto L6;
        NativeCrypto.EVP_MD_CTX_copy_ex(r4, this.ctx);
    L6:
        return new OpenSSLMessageDigestJDK(this.evp_md, this.size, r4, this.digestInitializedInContext);
    }

    @Override // java.security.MessageDigestSpi
    protected synchronized byte[] engineDigest() {
        monitor-enter(this);
        ensureDigestInitializedInContext();     // Catch: Throwable -> L6
        byte[] r0 = new byte[this.size];     // Catch: Throwable -> L6
        NativeCrypto.EVP_DigestFinal_ex(this.ctx, r0, 0);     // Catch: Throwable -> L6
        this.digestInitializedInContext = false;     // Catch: Throwable -> L6
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // java.security.MessageDigestSpi
    protected int engineGetDigestLength() {
        return this.size;
    }

    @Override // java.security.MessageDigestSpi
    protected synchronized void engineReset() {
        monitor-enter(this);
        NativeCrypto.EVP_MD_CTX_cleanup(this.ctx);     // Catch: Throwable -> L6
        this.digestInitializedInContext = false;     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // java.security.MessageDigestSpi
    protected synchronized void engineUpdate(byte r3) {
        monitor-enter(this);
        byte[] r0 = this.singleByte;     // Catch: Throwable -> L6
        r0[0] = r3;     // Catch: Throwable -> L6
        engineUpdate(r0, 0, 1);     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // java.security.MessageDigestSpi
    protected synchronized void engineUpdate(ByteBuffer r6) {
        monitor-enter(this);
    L28:
        th = move-exception;
        throw th;
    L4:
        if (r6.hasRemaining() == true) goto L8;
        monitor-exit(this);
        return;
    L8:
        if (r6.isDirect() == true) goto L12;
        super.engineUpdate(r6);     // Catch: Throwable -> L28
        monitor-exit(this);
        return;
    L12:
        long r0 = NativeCrypto.getDirectBufferAddress(r6);     // Catch: Throwable -> L28
        if (r0 != 0) goto L17;
        super.engineUpdate(r6);     // Catch: Throwable -> L28
        monitor-exit(this);
        return;
    L17:
        int r2 = r6.position();     // Catch: Throwable -> L28
        if (r2 < 0) goto L27;
        long r1 = r0 + ((long) r2);     // Catch: Throwable -> L28
        int r3 = r6.remaining();     // Catch: Throwable -> L28
        if (r3 < 0) goto L25;
        ensureDigestInitializedInContext();     // Catch: Throwable -> L28
        NativeCrypto.EVP_DigestUpdateDirect(this.ctx, r1, r3);     // Catch: Throwable -> L28
        r6.position(r2 + r3);     // Catch: Throwable -> L28
        monitor-exit(this);
        return;
    L25:
        throw new RuntimeException("Negative remaining amount");     // Catch: Throwable -> L28
    L27:
        throw new RuntimeException("Negative position");     // Catch: Throwable -> L28
    }

    @Override // java.security.MessageDigestSpi
    protected synchronized void engineUpdate(byte[] r2, int r3, int r4) {
        monitor-enter(this);
        ensureDigestInitializedInContext();     // Catch: Throwable -> L6
        NativeCrypto.EVP_DigestUpdate(this.ctx, r2, r3, r4);     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }
}
