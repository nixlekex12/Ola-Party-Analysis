package org.conscrypt;

import java.security.PublicKey;
import java.util.Arrays;

/* JADX INFO: loaded from: classes12.dex */
final class X509PublicKey implements PublicKey {
    private static final long serialVersionUID = -8610156854731664298L;
    private final String algorithm;
    private final byte[] encoded;

    X509PublicKey(String r1, byte[] r2) {
        this.algorithm = r1;
        this.encoded = r2;
    }

    public boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if (r5 != null) goto L9;
        return false;
    L9:
        if (X509PublicKey.class == r5.getClass()) goto L11;
        return false;
    L11:
        X509PublicKey r6 = (X509PublicKey) r5;
        String r2 = this.algorithm;
        if (r2 != null) goto L17;
        if (r6.algorithm == null) goto L20;
        return false;
    L20:
        if (Arrays.equals(this.encoded, r6.encoded) == true) goto L22;
        return false;
    L22:
        return true;
    L17:
        if (r2.equals(r6.algorithm) == true) goto L20;
        return false;
    }

    @Override // java.security.Key
    public String getAlgorithm() {
        return this.algorithm;
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        return this.encoded;
    }

    @Override // java.security.Key
    public String getFormat() {
        return "X.509";
    }

    public int hashCode() {
        String r0 = this.algorithm;
        if (r0 != null) goto L5;
        int r1 = 0;
    L7:
        return ((r1 + 31) * 31) + Arrays.hashCode(this.encoded);
    L5:
        r1 = r0.hashCode();
        goto L7
    }

    public String toString() {
        return "X509PublicKey [algorithm=" + this.algorithm + ", encoded=" + Arrays.toString(this.encoded) + "]";
    }
}
