package com.yy.mediaframework.model;

import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes9.dex */
public class DecodeVideoSample {
    public byte[] data;
    public int dataLenght;
    public long dts;
    public int frameType;
    public int height;
    AtomicInteger mRefCnt;
    public long pts;
    public long streamId;
    public int width;

    public DecodeVideoSample() {
        this.mRefCnt = new AtomicInteger(0);
    }

    public int addRef() {
        return this.mRefCnt.addAndGet(1);
    }

    public int decRef() {
        int r0 = this.mRefCnt.decrementAndGet();
        if (r0 == 0) goto L5;
        return r0;
    L5:
        YYPeripheralsVideoSampleAllocator.instance().free(this);
        return 0;
    }

    public void init(long r1, int r3, int r4, byte[] r5, int r6, int r7, long r8, long r10) {
        this.streamId = r1;
        this.width = r3;
        this.height = r4;
        this.data = r5;
        this.dataLenght = r6;
        this.frameType = r7;
        this.pts = r8;
        this.dts = r10;
    }

    public void reset() {
        this.streamId = -1;
        this.width = -1;
        this.height = -1;
        this.data = null;
        this.dataLenght = -1;
        this.frameType = -1;
        this.pts = -1;
        this.dts = -1;
    }
}
