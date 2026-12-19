package com.yy.mediaframework.model;

import android.annotation.SuppressLint;
import com.yy.mediaframework.utils.YMFLog;
import java.util.NoSuchElementException;
import java.util.concurrent.ConcurrentLinkedQueue;

/* JADX INFO: loaded from: classes9.dex */
@SuppressLint({"NewApi"})
public class YYPeripheralsVideoSampleAllocator {
    private static Object mLock;
    private static volatile YYPeripheralsVideoSampleAllocator s_instance;
    private ConcurrentLinkedQueue<DecodeVideoSample> mFreeDeque;

    static {
        mLock = new Object();
        instance();
    }

    private YYPeripheralsVideoSampleAllocator() {
        this.mFreeDeque = new ConcurrentLinkedQueue();
        init(30);
    }

    private void init(int r4) {
        int r0 = 0;
    L3:
        if (r0 >= r4) goto L5;
        DecodeVideoSample r1 = newMediaSample();
        this.mFreeDeque.add(r1);
        r0 = r0 + 1;
        goto L3
    }

    public static YYPeripheralsVideoSampleAllocator instance() {
        if (s_instance != null) goto L15;
        Object r0 = mLock;
        monitor-enter(r0);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (s_instance != null) goto L9;
        s_instance = new YYPeripheralsVideoSampleAllocator();     // Catch: Throwable -> L11
    L9:
        monitor-exit(r0);     // Catch: Throwable -> L11
    L15:
        return s_instance;
    }

    private DecodeVideoSample newMediaSample() {
        DecodeVideoSample r0 = new DecodeVideoSample();
        resetSample(r0);
        return r0;
    }

    private void resetSample(DecodeVideoSample r1) {
        r1.reset();
    }

    public DecodeVideoSample alloc() {
        DecodeVideoSample r1 = this.mFreeDeque.poll();     // Catch: NoSuchElementException -> L5
    L7:
        if (r1 != null) goto L9;
        r1 = newMediaSample();
        YMFLog.info(this, "[Util    ]", "alloc new sample size:" + this.mFreeDeque.size());
    L9:
        r1.addRef();
        return r1;
    L5:
        e = move-exception;
        YMFLog.info(this, "[Util    ]", "allocate sample buffer exception:" + e.toString());
        r1 = null;
        goto L7
    }

    public void free(DecodeVideoSample r3) {
        YMFLog.debug(this, "[Util    ]", "free");
        resetSample(r3);
        this.mFreeDeque.add(r3);
        this.mFreeDeque.size();
    }
}
