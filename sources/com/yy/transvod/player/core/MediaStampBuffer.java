package com.yy.transvod.player.core;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes10.dex */
public class MediaStampBuffer {
    private long mAvgStamp;
    private ArrayList<Long> mBuffers;
    private long mLeastNAvgStamp;
    private boolean mLeastNAvgStampWork;
    private int mMaxCapacity;
    private int mNInterval;
    private long mTotalStamp;

    public MediaStampBuffer(int r3) {
        this.mBuffers = new ArrayList();
        this.mAvgStamp = 0;
        this.mTotalStamp = 0;
        this.mLeastNAvgStamp = 0;
        this.mNInterval = 0;
        this.mLeastNAvgStampWork = false;
        this.mMaxCapacity = r3;
    }

    public long getAvg() {
        return this.mAvgStamp;
    }

    public synchronized long getLeastNAvgStamp(int r3) {
        monitor-enter(this);
        int r0 = this.mNInterval;     // Catch: Throwable -> L13
        if (r3 == r0) goto L10;
        if (r0 != 0) goto L10;
        monitor-exit(this);
        return 0;
    L10:
        long r1 = this.mLeastNAvgStamp;     // Catch: Throwable -> L13
        monitor-exit(this);
        return r1;
    L13:
        th = move-exception;
        throw th;
    }

    public synchronized long pop() {
        monitor-enter(this);
    L14:
        th = move-exception;
        throw th;
    L5:
        if (this.mBuffers.isEmpty() == false) goto L8;
        monitor-exit(this);
        return 0;
    L8:
        long r3 = this.mBuffers.remove(0).longValue();     // Catch: Throwable -> L14
        this.mTotalStamp -= r3;     // Catch: Throwable -> L14
        if (this.mBuffers.isEmpty() == false) goto L11;
        this.mAvgStamp = 0;     // Catch: Throwable -> L14
    L12:
        monitor-exit(this);
        return r3;
    L11:
        this.mAvgStamp = this.mTotalStamp / ((long) this.mBuffers.size());     // Catch: Throwable -> L14
        goto L12
    }

    public synchronized void push(long r3) {
        monitor-enter(this);
        this.mBuffers.add(Long.valueOf(r3));     // Catch: Throwable -> L17
        this.mTotalStamp += r3;     // Catch: Throwable -> L17
        if (this.mBuffers.size() <= this.mMaxCapacity) goto L6;
        this.mTotalStamp -= this.mBuffers.remove(0).longValue();     // Catch: Throwable -> L17
    L6:
        this.mAvgStamp = this.mTotalStamp / ((long) this.mBuffers.size());     // Catch: Throwable -> L17
        if (this.mNInterval != 0) goto L11;
        monitor-exit(this);
        return;
    L11:
        if (this.mLeastNAvgStampWork == true) goto L13;
    L15:
        monitor-exit(this);
        return;
    L13:
        if (this.mBuffers.size() > this.mNInterval) goto L15;
        this.mLeastNAvgStamp = this.mTotalStamp / ((long) this.mBuffers.size());     // Catch: Throwable -> L17
    L17:
        th = move-exception;
        throw th;
    }
}
