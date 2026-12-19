package com.yy.mediaframework.model;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.concurrent.ConcurrentLinkedQueue;

/* JADX INFO: loaded from: classes9.dex */
public class ByteBufferPool {
    private int mBufSize;
    private int mCapacity;
    private ConcurrentLinkedQueue<ByteBuffer> mFreeByteArray;

    public ByteBufferPool(int r4, int r5) {
        this.mCapacity = r4;
        this.mBufSize = r5;
        this.mFreeByteArray = new ConcurrentLinkedQueue();
        int r0 = 0;
    L3:
        if (r0 >= r4) goto L5;
        ByteBuffer r1 = ByteBuffer.allocate(r5);
        r1.order(ByteOrder.nativeOrder());
        this.mFreeByteArray.offer(r1);
        r0 = r0 + 1;
        goto L3
    }

    public void freeByteBuffer(ByteBuffer r2) {
        if (r2 == null) goto L5;
        r2.clear();
        this.mFreeByteArray.offer(r2);
        return;
    }

    public ByteBuffer newByteBuffer() {
        return this.mFreeByteArray.poll();
    }
}
