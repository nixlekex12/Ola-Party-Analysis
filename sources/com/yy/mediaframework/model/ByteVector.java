package com.yy.mediaframework.model;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes9.dex */
public class ByteVector {
    private byte[] mBytes;
    private int mSize;

    public ByteVector(int r1) {
        reserve(r1);
    }

    private int remaining() {
        byte[] r0 = this.mBytes;
        if (r0 != null) goto L7;
        return 0;
    L7:
        return r0.length - this.mSize;
    }

    public void clear() {
        this.mSize = 0;
    }

    public byte[] getBytes() {
        return this.mBytes;
    }

    public void put(ByteBuffer r3, int r4) {
        if (r3 == null) goto L11;
        if (r4 > 0) goto L6;
        return;
    L6:
        if (r3.remaining() > r4) goto L9;
        r4 = r3.remaining();
    L9:
        reserve(this.mSize + r4);
        r3.get(this.mBytes, this.mSize, r4);
        this.mSize += r4;
        return;
    }

    public void release() {
        this.mSize = 0;
        this.mBytes = null;
    }

    public void reserve(int r4) {
        if (r4 > 0) goto L5;
        return;
    L5:
        if (remaining() >= r4) goto L7;
    L8:
        int r0 = this.mSize;
        byte[] r5 = new byte[(int) ((r4 * 1.3f) + r0)];
        if (r0 <= 0) goto L13;
        byte[] r1 = this.mBytes;
        if (r1 == null) goto L13;
        System.arraycopy(r1, 0, r5, 0, r0);
    L13:
        this.mBytes = r5;
        return;
    L7:
        if (this.mBytes == null) goto L8;
    }

    public int size() {
        return this.mSize;
    }
}
