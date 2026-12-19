package com.google.protobuf.nano;

import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
final class j {
    final byte[] bytes;
    final int tag;

    j(int r1, byte[] r2) {
        this.tag = r1;
        this.bytes = r2;
    }

    int computeSerializedSize() {
        return (CodedOutputByteBufferNano.computeRawVarint32Size(this.tag) + 0) + this.bytes.length;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof j) == true) goto L8;
        return false;
    L8:
        j r6 = (j) r5;
        if (this.tag == r6.tag) goto L11;
    L13:
        return false;
    L11:
        if (Arrays.equals(this.bytes, r6.bytes) == false) goto L13;
        return true;
    }

    public int hashCode() {
        return ((527 + this.tag) * 31) + Arrays.hashCode(this.bytes);
    }

    void writeTo(CodedOutputByteBufferNano r2) throws IOException {
        r2.writeRawVarint32(this.tag);
        r2.writeRawBytes(this.bytes);
    }
}
