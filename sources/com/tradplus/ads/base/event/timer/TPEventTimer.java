package com.tradplus.ads.base.event.timer;

import android.os.Handler;
import android.os.HandlerThread;
import com.yy.base.taskexecutor.hook.b;
import com.yy.base.taskexecutor.hook.f;

/* JADX INFO: loaded from: classes4.dex */
public class TPEventTimer {
    private static volatile TPEventTimer instance;
    private Runnable eventTimer;
    private long intervalTime;
    private HandlerThread mHandlerThread;
    private Handler mThreadHandler;
    private int uploadEventFailedNum;

    public TPEventTimer() {
        this.intervalTime = 10000;
        this.uploadEventFailedNum = 0;
        this.eventTimer = new AnonymousClass1(this);
        b r0 = new b("tp-thread-" + System.currentTimeMillis(), "\u200bcom.tradplus.ads.base.event.timer.TPEventTimer", "com.tradplus.ads.base.event.timer.TPEventTimer#<init>");
        this.mHandlerThread = r0;
        f.h(r0, "\u200bcom.tradplus.ads.base.event.timer.TPEventTimer").start();
        this.mThreadHandler = new Handler(this.mHandlerThread.getLooper());
    }

    static /* synthetic */ Runnable access$000(TPEventTimer r0) {
        return r0.eventTimer;
    }

    static /* synthetic */ long access$100(TPEventTimer r2) {
        return r2.getIntervalTime();
    }

    static /* synthetic */ Handler access$200(TPEventTimer r0) {
        return r0.mThreadHandler;
    }

    public static TPEventTimer getInstance() {
        if (instance != null) goto L15;
        monitor-enter(TPEventTimer.class);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (instance != null) goto L9;
        instance = new TPEventTimer();     // Catch: Throwable -> L11
    L9:
        monitor-exit(TPEventTimer.class);     // Catch: Throwable -> L11
    L15:
        return instance;
    }

    private long getIntervalTime() {
        int r0 = this.uploadEventFailedNum;
        if (r0 == 0) goto L5;
        long r1 = this.intervalTime * ((long) Math.pow(2.0d, r0));
        if (r1 <= 120000) goto L10;
        this.uploadEventFailedNum = 0;
        return this.intervalTime;
    L10:
        return r1;
    L5:
        return this.intervalTime;
    }

    public void init() {
        this.mThreadHandler.removeCallbacks(this.eventTimer);
        this.mThreadHandler.postDelayed(this.eventTimer, getIntervalTime());
    }

    public void initUploadEventFailedNum() {
        this.uploadEventFailedNum = 0;
    }

    public void setTime(long r1) {
        this.intervalTime = r1;
    }

    public void setUploadEventFailedNum() {
        this.uploadEventFailedNum++;
    }
}
