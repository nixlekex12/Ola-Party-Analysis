package org.conscrypt;

/* JADX INFO: loaded from: classes12.dex */
abstract class NativeRef {
    final long address;

    static final class EC_GROUP extends NativeRef {
        EC_GROUP(long r1) {
            super(r1);
        }

        @Override // org.conscrypt.NativeRef
        void doFree(long r1) {
            NativeCrypto.EC_GROUP_clear_free(r1);
        }
    }

    static final class EC_POINT extends NativeRef {
        EC_POINT(long r1) {
            super(r1);
        }

        @Override // org.conscrypt.NativeRef
        void doFree(long r1) {
            NativeCrypto.EC_POINT_clear_free(r1);
        }
    }

    static final class EVP_CIPHER_CTX extends NativeRef {
        EVP_CIPHER_CTX(long r1) {
            super(r1);
        }

        @Override // org.conscrypt.NativeRef
        void doFree(long r1) {
            NativeCrypto.EVP_CIPHER_CTX_free(r1);
        }
    }

    static final class EVP_MD_CTX extends NativeRef {
        EVP_MD_CTX(long r1) {
            super(r1);
        }

        @Override // org.conscrypt.NativeRef
        void doFree(long r1) {
            NativeCrypto.EVP_MD_CTX_destroy(r1);
        }
    }

    static final class EVP_PKEY extends NativeRef {
        EVP_PKEY(long r1) {
            super(r1);
        }

        @Override // org.conscrypt.NativeRef
        void doFree(long r1) {
            NativeCrypto.EVP_PKEY_free(r1);
        }
    }

    static final class EVP_PKEY_CTX extends NativeRef {
        EVP_PKEY_CTX(long r1) {
            super(r1);
        }

        @Override // org.conscrypt.NativeRef
        void doFree(long r1) {
            NativeCrypto.EVP_PKEY_CTX_free(r1);
        }
    }

    static final class HMAC_CTX extends NativeRef {
        HMAC_CTX(long r1) {
            super(r1);
        }

        @Override // org.conscrypt.NativeRef
        void doFree(long r1) {
            NativeCrypto.HMAC_CTX_free(r1);
        }
    }

    static final class SSL_SESSION extends NativeRef {
        SSL_SESSION(long r1) {
            super(r1);
        }

        @Override // org.conscrypt.NativeRef
        void doFree(long r1) {
            NativeCrypto.SSL_SESSION_free(r1);
        }
    }

    NativeRef(long r4) {
        if (r4 == 0) goto L7;
        this.address = r4;
        return;
    L7:
        throw new NullPointerException("address == 0");
    }

    abstract void doFree(long r1);

    public boolean equals(Object r7) {
        if ((r7 instanceof NativeRef) == true) goto L6;
        return false;
    L6:
        if (((NativeRef) r7).address != this.address) goto L9;
        return true;
    L9:
        return false;
    }

    protected void finalize() throws Throwable {
        long r0 = this.address;     // Catch: Throwable -> L7
        if (r0 == 0) goto L5;
        doFree(r0);     // Catch: Throwable -> L7
    L5:
        super.finalize();
        return;
    L7:
        th = move-exception;
        super.finalize();
        throw th;
    }

    public int hashCode() {
        long r0 = this.address;
        return (int) (r0 ^ (r0 >>> 32));
    }
}
