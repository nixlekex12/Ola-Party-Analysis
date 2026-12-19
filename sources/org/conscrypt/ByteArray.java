package org.conscrypt;

import java.util.Arrays;

/* JADX INFO: loaded from: classes12.dex */
final class ByteArray {
    private final byte[] bytes;
    private final int hashCode;

    ByteArray(byte[] r1) {
        this.bytes = r1;
        this.hashCode = Arrays.hashCode(r1);
    }

    public boolean equals(Object r2) {
        if ((r2 instanceof ByteArray) == true) goto L7;
        return false;
    L7:
        return Arrays.equals(this.bytes, ((ByteArray) r2).bytes);
    }

    public int hashCode() {
        return this.hashCode;
    }
}
