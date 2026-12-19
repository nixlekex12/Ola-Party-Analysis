package com.ycloud.mediafilters;

import com.ycloud.api.common.SampleType;
import com.ycloud.toolbox.log.c;
import com.ycloud.ymrmodel.YYMediaSampleBase;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes4.dex */
public class MediaBufferQueue<T extends YYMediaSampleBase> {
    protected AtomicInteger mBufferCnt;
    protected AtomicReference<InputCallback> mInputCallback;
    protected int mMaxBufferCnt;
    protected int mMinBufferCnt;
    protected AtomicReference<OutputCallback> mOutputCallback;
    protected ConcurrentLinkedQueue<T> mSampleQueue;
    protected SampleType mSampleType;

    public interface InputCallback {
        void getMediaSample(SampleType r1);
    }

    public interface OutputCallback<T> {
        void outputMediaSample(T r1);
    }

    public MediaBufferQueue(int r3, int r4, SampleType r5) {
        this.mSampleQueue = new ConcurrentLinkedQueue();
        this.mInputCallback = new AtomicReference(null);
        this.mOutputCallback = new AtomicReference(null);
        this.mMinBufferCnt = 0;
        this.mMaxBufferCnt = 1000000;
        this.mBufferCnt = new AtomicInteger(0);
        SampleType r0 = SampleType.VIDEO;
        this.mMinBufferCnt = r3;
        this.mMaxBufferCnt = r4;
        this.mSampleType = r5;
    }

    public boolean add(T r4) {
        monitor-enter(this);
        if (r4 != null) goto L26;
    L21:
        monitor-exit(this);     // Catch: Throwable -> L23
        return false;
    L26:
    L23:
        th = move-exception;
        throw th;
    L6:
        if (r4.mSampleType != this.mSampleType) goto L21;
        if (this.mBufferCnt.get() <= this.mMaxBufferCnt) goto L13;
        c.b(this, "MediaBufferQueue.add, bufferCnt exceed the max limit, so return false, bufferCnt=" + this.mBufferCnt.get());     // Catch: Throwable -> L23
        monitor-exit(this);     // Catch: Throwable -> L23
        return false;
    L13:
        r4.addRef();     // Catch: Throwable -> L23
        this.mSampleQueue.add(r4);     // Catch: Throwable -> L23
        this.mBufferCnt.addAndGet(1);     // Catch: Throwable -> L23
        if (this.mBufferCnt.get() >= 0) goto L16;
        c.e(this, "add BufferCnt less than 0!!!");     // Catch: Throwable -> L23
    L16:
        monitor-exit(this);     // Catch: Throwable -> L23
        OutputCallback r0 = this.mOutputCallback.get();
        if (r0 == null) goto L20;
        r0.outputMediaSample(r4);
    L20:
        return true;
    }

    public void clear() {
        monitor-enter(this);
        this.mSampleQueue.clear();     // Catch: Throwable -> L6
        this.mBufferCnt.set(0);     // Catch: Throwable -> L6
        monitor-exit(this);     // Catch: Throwable -> L6
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public SampleType getSampleType() {
        return this.mSampleType;
    }

    public T peek() {
        monitor-enter(this);
        T r0 = this.mSampleQueue.peek();     // Catch: Throwable -> L6
        monitor-exit(this);     // Catch: Throwable -> L6
        return r0;
    L6:
        th = move-exception;
        throw th;
    }

    public boolean remove() {
        monitor-enter(this);
        T r0 = this.mSampleQueue.poll();     // Catch: Throwable -> L17
        if (r0 == null) goto L9;
        r0.decRef();     // Catch: Throwable -> L17
        this.mBufferCnt.decrementAndGet();     // Catch: Throwable -> L17
        if (this.mBufferCnt.get() >= 0) goto L8;
        c.e(this, "BufferCnt less than 0 !!!");     // Catch: Throwable -> L17
    L8:
        boolean r1 = true;
    L10:
        monitor-exit(this);     // Catch: Throwable -> L17
        if (this.mBufferCnt.get() >= this.mMinBufferCnt) goto L16;
        InputCallback r2 = this.mInputCallback.get();
        if (r2 == null) goto L16;
        c.b(this, "MediaBufferQueue.InputCallback.getMediaSample!!");
        r2.getMediaSample(this.mSampleType);
    L16:
        return r1;
    L9:
        r1 = false;
    L17:
        th = move-exception;
        throw th;
    }

    public void setInputCallback(InputCallback r2) {
        this.mInputCallback = new AtomicReference(r2);
    }

    public void setOutputCallback(OutputCallback r2) {
        this.mOutputCallback = new AtomicReference(r2);
    }

    public int size() {
        monitor-enter(this);
        int r0 = this.mSampleQueue.size();     // Catch: Throwable -> L6
        monitor-exit(this);     // Catch: Throwable -> L6
        return r0;
    L6:
        th = move-exception;
        throw th;
    }
}
