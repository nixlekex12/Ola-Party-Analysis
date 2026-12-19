package com.ycloud.ymrmodel;

import android.annotation.SuppressLint;
import com.ycloud.toolbox.log.c;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes5.dex */
@SuppressLint({"NewApi"})
public class YYMediaSampleAlloc {
    private static Object mLock;
    private static volatile YYMediaSampleAlloc s_globalAllocator;
    private ConcurrentLinkedQueue<YYMediaSample> mFreeDeque;
    AtomicLong mIndex;
    HashMap<String, SampleStats> mStackInfo2SampleCnt;

    public static class SampleStats {
        protected int mAllocCnt;
        protected int mFreeCnt;
        protected int mHoldCnt;
        protected int mPoolAllocCt;
        protected int mPoolFreeCnt;

        public SampleStats() {
        }
    }

    static {
        mLock = new Object();
    }

    public YYMediaSampleAlloc() {
        this.mIndex = new AtomicLong(30);
        this.mStackInfo2SampleCnt = new HashMap(0);
        this.mFreeDeque = new ConcurrentLinkedQueue();
        init(30);
    }

    private void addStackInfoSample(String r3, boolean r4) {
        if (r3 != null) goto L4;
    L18:
        c.e(this, "YYMediaSampleAlloc.addStackInfoSample, stackTrackInfo is invalid");
        return;
    L4:
        if (r3.isEmpty() == true) goto L18;
        monitor-enter(this);
        SampleStats r0 = this.mStackInfo2SampleCnt.get(r3);     // Catch: Throwable -> L15
        if (r0 != null) goto L10;
        r0 = new SampleStats();     // Catch: Throwable -> L15
        this.mStackInfo2SampleCnt.put(r3, r0);     // Catch: Throwable -> L15
    L10:
        r0.mAllocCnt++;     // Catch: Throwable -> L15
        r0.mHoldCnt++;     // Catch: Throwable -> L15
        if (r4 == false) goto L13;
        r0.mPoolAllocCt++;     // Catch: Throwable -> L15
    L13:
        monitor-exit(this);     // Catch: Throwable -> L15
        return;
    L15:
        th = move-exception;
        throw th;
    }

    private void dumpSampleStackInfo() {
        monitor-enter(this);
        Iterator<Map.Entry<String, SampleStats>> r0 = this.mStackInfo2SampleCnt.entrySet().iterator();     // Catch: Throwable -> L9
    L5:
        if (r0.hasNext() == false) goto L7;
        Map.Entry<String, SampleStats> r1 = r0.next();     // Catch: Throwable -> L9
        c.j(this, "YYMediaSampleAlloc.dumpSampleStackInfo: " + r1.getKey() + " ->  allocCnt:" + r1.getValue().mAllocCnt + " freeCnt:" + r1.getValue().mFreeCnt + " holdCnt:" + r1.getValue().mHoldCnt + " allocFromPoolCnt:" + r1.getValue().mPoolAllocCt + " freePoolCnt:" + r1.getValue().mPoolFreeCnt + " freeQueueSize:" + this.mFreeDeque.size() + " stackMap.size=" + this.mStackInfo2SampleCnt.size());     // Catch: Throwable -> L9
        goto L5
    L7:
        monitor-exit(this);     // Catch: Throwable -> L9
        return;
    L9:
        th = move-exception;
        throw th;
    }

    public static YYMediaSampleAlloc globalAllocator() {
        if (s_globalAllocator != null) goto L15;
        Object r0 = mLock;
        monitor-enter(r0);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (s_globalAllocator != null) goto L9;
        c.l("[sample]", "new global allocator");     // Catch: Throwable -> L11
        s_globalAllocator = new YYMediaSampleAlloc();     // Catch: Throwable -> L11
    L9:
        monitor-exit(r0);     // Catch: Throwable -> L11
    L15:
        return s_globalAllocator;
    }

    private void init(int r4) {
        int r0 = 0;
    L3:
        if (r0 >= r4) goto L5;
        YYMediaSample r1 = newMediaSample();
        this.mFreeDeque.add(r1);
        r0 = r0 + 1;
        goto L3
    }

    private YYMediaSample newMediaSample() {
        YYMediaSample r0 = new YYMediaSample();
        resetSample(r0);
        return r0;
    }

    private void removeSampleStackTraceStats(String r2, boolean r3) {
        if (r2 != null) goto L4;
    L18:
        c.e(this, "YYMediaSampleAlloc.removeSampleStackTraceStats, stackTrackInfo is invalid");
        return;
    L4:
        if (r2.isEmpty() == true) goto L18;
        monitor-enter(this);
        SampleStats r0 = this.mStackInfo2SampleCnt.get(r2);     // Catch: Throwable -> L15
        if (r0 == null) goto L12;
        r0.mHoldCnt--;     // Catch: Throwable -> L15
        r0.mFreeCnt++;     // Catch: Throwable -> L15
        if (r3 == false) goto L13;
        r0.mPoolFreeCnt++;     // Catch: Throwable -> L15
    L13:
        monitor-exit(this);     // Catch: Throwable -> L15
        return;
    L12:
        c.e(this, "YYMediaSampleAlloc.removeSampleStackTraceStats, but no stats found in map, stackTrackInfo:" + r2);     // Catch: Throwable -> L15
    L15:
        th = move-exception;
        throw th;
    }

    private void resetSample(YYMediaSample r1) {
        r1.reset();
    }

    public YYMediaSample alloc() {
        YYMediaSample r0 = this.mFreeDeque.poll();     // Catch: NoSuchElementException -> L6
        if (r0 == null) goto L8;
        r0.mBAllocFromPool = true;     // Catch: NoSuchElementException -> L6
    L8:
        if (r0 != null) goto L12;
        r0 = newMediaSample();
        r0.mBAllocFromPool = false;
        if ((this.mIndex.addAndGet(1) % 30) != 0) goto L12;
        c.j(this, "alloc, new sample=" + this.mFreeDeque.size() + " allocCnt=" + this.mIndex.addAndGet(1));
    L12:
        r0.mAllocator = this;
        r0.addRef();
        return r0;
    L6:
        e = move-exception;
        c.j(this, "fail allocate a sample buffer, no buffer in pool, e=" + e.toString());
        r0 = null;
        goto L8
    }

    public void free(YYMediaSample r2) {
        resetSample(r2);
        if (this.mFreeDeque.add(r2) == true) goto L5;
        c.e(this, "YYMediaSampleAlloc.free failed");
        return;
    L5:
        r2.mAllocator = this;
    }
}
