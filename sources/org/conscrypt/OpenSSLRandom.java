package org.conscrypt;

import java.security.SecureRandomSpi;

/* JADX INFO: loaded from: classes12.dex */
public final class OpenSSLRandom extends SecureRandomSpi {
    private static final long serialVersionUID = 8506210602917522861L;

    public OpenSSLRandom() {
    }

    @Override // java.security.SecureRandomSpi
    protected byte[] engineGenerateSeed(int r1) {
        byte[] r2 = new byte[r1];
        NativeCrypto.RAND_bytes(r2);
        return r2;
    }

    @Override // java.security.SecureRandomSpi
    protected void engineNextBytes(byte[] r1) {
        NativeCrypto.RAND_bytes(r1);
    }

    @Override // java.security.SecureRandomSpi
    protected void engineSetSeed(byte[] r2) {
        if (r2 == null) goto L5;
        return;
    L5:
        throw new NullPointerException("seed == null");
    }
}
