package com.yy.mediaframework.model;

import android.annotation.SuppressLint;
import java.util.concurrent.ConcurrentLinkedQueue;

/* JADX INFO: loaded from: classes9.dex */
@SuppressLint({"NewApi"})
public class YYMediaSampleAlloc {
    private static Object mLock;
    private static volatile YYMediaSampleAlloc s_instance;
    private ConcurrentLinkedQueue<YYMediaSample> mFreeDeque;

    static {
        mLock = new Object();
        instance();
    }

    private YYMediaSampleAlloc() {
        this.mFreeDeque = new ConcurrentLinkedQueue();
    }

    private void init(int r1) {
    }

    public static YYMediaSampleAlloc instance() {
        if (s_instance != null) goto L15;
        Object r0 = mLock;
        monitor-enter(r0);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (s_instance != null) goto L9;
        s_instance = new YYMediaSampleAlloc();     // Catch: Throwable -> L11
    L9:
        monitor-exit(r0);     // Catch: Throwable -> L11
    L15:
        return s_instance;
    }

    private YYMediaSample newMediaSample() {
        YYMediaSample r0 = new YYMediaSample();
        resetSample(r0);
        return r0;
    }

    private void resetSample(YYMediaSample r1) {
        r1.reset();
    }

    public YYMediaSample alloc() {
        return newMediaSample();
    }

    public void free(YYMediaSample r1) {
    }
}
