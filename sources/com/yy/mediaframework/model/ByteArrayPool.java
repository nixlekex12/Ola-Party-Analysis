package com.yy.mediaframework.model;

import java.util.concurrent.ConcurrentLinkedQueue;

/* JADX INFO: loaded from: classes9.dex */
public class ByteArrayPool {
    private int mBufSize;
    private int mCapacity;
    private ConcurrentLinkedQueue<byte[]> mFreeByteArray;

    public ByteArrayPool(int r4, int r5) {
        this.mCapacity = r4;
        this.mBufSize = r5;
        this.mFreeByteArray = new ConcurrentLinkedQueue();
        int r0 = 0;
    L3:
        if (r0 >= r4) goto L5;
        this.mFreeByteArray.offer(new byte[r5]);
        r0 = r0 + 1;
        goto L3
    }

    public void freeByteArray(byte[] r2) {
        this.mFreeByteArray.offer(r2);
    }

    public byte[] newByteArray() {
        return this.mFreeByteArray.poll();
    }
}
