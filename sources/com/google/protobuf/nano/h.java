package com.google.protobuf.nano;

import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public abstract class h {
    protected volatile int cachedSize;

    public h() {
        this.cachedSize = -1;
    }

    public static final <T extends h> T mergeFrom(T r2, byte[] r3) throws InvalidProtocolBufferNanoException {
        return (T) mergeFrom(r2, r3, 0, r3.length);
    }

    public static final <T extends h> T mergeFrom(T r0, byte[] r1, int r2, int r3) throws InvalidProtocolBufferNanoException {
        a r4 = a.newInstance(r1, r2, r3);     // Catch: IOException -> L4 InvalidProtocolBufferNanoException -> L6
        r0.mergeFrom(r4);     // Catch: IOException -> L4 InvalidProtocolBufferNanoException -> L6
        r4.checkLastTagWas(0);     // Catch: IOException -> L4 InvalidProtocolBufferNanoException -> L6
        return r0;
    L6:
        e = move-exception;
        throw e;
    L5:
        throw new RuntimeException("Reading from a byte array threw an IOException (should never happen).");
    }

    public static final boolean messageNanoEquals(h r4, h r5) {
        if (r4 != r5) goto L6;
        return true;
    L6:
        if (r4 == null) goto L17;
        if (r5 == null) goto L17;
        if (r4.getClass() == r5.getClass()) goto L12;
        return false;
    L12:
        int r1 = r4.getSerializedSize();
        if (r5.getSerializedSize() == r1) goto L15;
        return false;
    L15:
        byte[] r2 = new byte[r1];
        byte[] r3 = new byte[r1];
        toByteArray(r4, r2, 0, r1);
        toByteArray(r5, r3, 0, r1);
        return Arrays.equals(r2, r3);
    L17:
        return false;
    }

    public static final void toByteArray(h r0, byte[] r1, int r2, int r3) {
        CodedOutputByteBufferNano r4 = CodedOutputByteBufferNano.newInstance(r1, r2, r3);     // Catch: IOException -> L4
        r0.writeTo(r4);     // Catch: IOException -> L4
        r4.checkNoSpaceLeft();     // Catch: IOException -> L4
        return;
    L4:
        e = move-exception;
        throw new RuntimeException("Serializing to a byte array threw an IOException (should never happen).", e);
    }

    public static final byte[] toByteArray(h r3) {
        int r0 = r3.getSerializedSize();
        byte[] r1 = new byte[r0];
        toByteArray(r3, r1, 0, r0);
        return r1;
    }

    public h clone() throws CloneNotSupportedException {
        return (h) super.clone();
    }

    /* JADX INFO: renamed from: clone */
    public /* bridge */ /* synthetic */ Object mo23clone() throws CloneNotSupportedException {
        return clone();
    }

    protected int computeSerializedSize() {
        return 0;
    }

    public int getCachedSize() {
        if (this.cachedSize >= 0) goto L6;
        getSerializedSize();
    L6:
        return this.cachedSize;
    }

    public int getSerializedSize() {
        int r0 = computeSerializedSize();
        this.cachedSize = r0;
        return r0;
    }

    public abstract h mergeFrom(a r1) throws IOException;

    public String toString() {
        return i.print(this);
    }

    public void writeTo(CodedOutputByteBufferNano r1) throws IOException {
    }
}
