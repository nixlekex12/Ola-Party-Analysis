package com.ycloud.ymrmodel;

import com.ycloud.toolbox.log.c;
import com.ycloud.ymrmodel.ImageBuffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes5.dex */
public class ImageBufferPool<T extends ImageBuffer> {
    AtomicInteger mBufferCnt;
    private AtomicInteger mBufferIndex;
    private int mCapacity;
    private ConcurrentLinkedQueue<T> mFreeArray;
    private int mHeight;
    private int mImageByteSize;
    Class<T> mImageClazz;
    private int mImageFormat;
    private int mWidth;

    public ImageBufferPool(int r3, int r4, int r5, int r6, Class<T> r7, int r8) {
        int r1 = 0;
        this.mBufferIndex = new AtomicInteger(0);
        this.mBufferCnt = new AtomicInteger(0);
        this.mImageClazz = r7;
        this.mCapacity = r5;
        this.mFreeArray = new ConcurrentLinkedQueue();
        this.mWidth = r3;
        this.mHeight = r4;
        this.mImageByteSize = r8;
        this.mImageFormat = r6;
    L3:
        if (r1 >= r5) goto L5;
        ImageBuffer r9 = newImageBuffer(r3, r4);
        this.mFreeArray.offer((T) r9);
        r1 = r1 + 1;
        goto L3
    L5:
        this.mBufferCnt.set(r5);
    }

    private T newImageBuffer(int r3, int r4) {
        T r1 = this.mImageClazz.newInstance();     // Catch: IllegalAccessException -> L12 InstantiationException -> L15
        r1.mWidth = r3;
        r1.mHeight = r4;
        r1.mImageFormat = this.mImageFormat;
        int r5 = this.mImageByteSize;
        if (r5 != 0) goto L8;
        r5 = r1.imageSize();
    L8:
        if ((this.mBufferIndex.getAndAdd(1) % 30) != 0) goto L10;
        c.j(this, "[mem] newImageBuffer imageSize=" + r5 + " mImageByteSize=" + this.mImageByteSize + " bufferIndex=" + this.mBufferIndex.get());
    L10:
        ByteBuffer r6 = ByteBuffer.allocate(r5);
        r1.mDataBuffer = r6;
        r6.order(ByteOrder.nativeOrder());
        return r1;
    L12:
        e = move-exception;
        e.printStackTrace();
        return null;
    L15:
        e = move-exception;
        e.printStackTrace();
        return null;
    }

    public void freeBuffer(T r3) {
        if (r3.mHeight == this.mHeight) goto L5;
        return;
    L5:
        if (r3.mWidth != this.mWidth) goto L13;
        r3.clear();
        if (this.mBufferCnt.get() >= this.mCapacity) goto L12;
        this.mFreeArray.offer(r3);
        return;
    L12:
        return;
    }

    public T newBuffer(int r3, int r4) {
        if (this.mWidth == r3) goto L5;
    L6:
        this.mWidth = r3;
        this.mHeight = r4;
    L7:
        T r0 = this.mFreeArray.poll();
        if (r0 == null) goto L14;
        this.mBufferCnt.decrementAndGet();
        if (r0.mWidth != r3) goto L7;
        if (r0.mHeight != r4) goto L7;
    L14:
        if (r0 == null) goto L16;
        return r0;
    L16:
        return (T) newImageBuffer(this.mWidth, this.mHeight);
    L5:
        if (this.mHeight == r4) goto L7;
        goto L6
    }
}
