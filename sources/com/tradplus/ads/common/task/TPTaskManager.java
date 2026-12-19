package com.tradplus.ads.common.task;

import com.yy.base.taskexecutor.hook.a;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes4.dex */
public class TPTaskManager {
    private static TPTaskManager sSelf;
    private final int IMAGE_POOL_SIZE;
    private ExecutorService mImagePool;
    private ExecutorService mNetworkReuqestPool;
    private ExecutorService mNormalPool;
    private ExecutorService mOfferPreLoadPool;
    private ExecutorService mSinglePool;
    private ExecutorService mTcpLogPool;

    static {
    }

    protected TPTaskManager() {
        this.IMAGE_POOL_SIZE = 2;
        this.mNormalPool = null;
        this.mSinglePool = null;
        this.mNetworkReuqestPool = null;
        this.mTcpLogPool = null;
        this.mImagePool = null;
        this.mOfferPreLoadPool = null;
        this.mNormalPool = a.b("\u200bcom.tradplus.ads.common.task.TPTaskManager", "com.tradplus.ads.common.task.TPTaskManager#<init>");
        this.mSinglePool = a.h("\u200bcom.tradplus.ads.common.task.TPTaskManager", "com.tradplus.ads.common.task.TPTaskManager#<init>");
        this.mNetworkReuqestPool = a.b("\u200bcom.tradplus.ads.common.task.TPTaskManager", "com.tradplus.ads.common.task.TPTaskManager#<init>");
    }

    public static TPTaskManager getInstance() {
        if (sSelf != null) goto L6;
        sSelf = new TPTaskManager();
    L6:
        return sSelf;
    }

    protected static void setInstance(TPTaskManager r0) {
        sSelf = r0;
    }

    public void release() {
        this.mSinglePool.shutdown();
        this.mNormalPool.shutdown();
    }

    public void run(TPWorker r2) {
        run(r2, 2);
    }

    public void run(TPWorker r3, int r4) {
        switch(r4) {
            case 1: goto L19;
            case 2: goto L18;
            case 3: goto L17;
            case 4: goto L14;
            case 5: goto L10;
            case 6: goto L6;
            default: goto L22;
        };
    L17:
        ExecutorService r5 = this.mNetworkReuqestPool;
    L20:
        r5.execute(r3);
        return;
    L18:
        r5 = this.mNormalPool;
        goto L20
    L19:
        r5 = this.mSinglePool;
        goto L20
    L22:
        return;
    L6:
        if (this.mOfferPreLoadPool != null) goto L8;
        this.mOfferPreLoadPool = a.h("\u200bcom.tradplus.ads.common.task.TPTaskManager", "com.tradplus.ads.common.task.TPTaskManager#run");
    L8:
        r5 = this.mOfferPreLoadPool;
        goto L20
    L10:
        if (this.mImagePool != null) goto L12;
        this.mImagePool = a.d(2, "\u200bcom.tradplus.ads.common.task.TPTaskManager", "com.tradplus.ads.common.task.TPTaskManager#run");
    L12:
        r5 = this.mImagePool;
        goto L20
    L14:
        if (this.mTcpLogPool != null) goto L16;
        this.mTcpLogPool = a.h("\u200bcom.tradplus.ads.common.task.TPTaskManager", "com.tradplus.ads.common.task.TPTaskManager#run");
    L16:
        r5 = this.mTcpLogPool;
        goto L20
    }

    public void run_proxy(Runnable r3) {
        run_proxyDelayed(r3, 0);
    }

    public void run_proxyDelayed(final Runnable r4, final long r5) {
        if (r4 == null) goto L5;
        TPWorker r0 = new AnonymousClass1(this, r5, r4);
        r0.setID(new Long(System.currentTimeMillis() / 1000).intValue());
        run(r0);
        return;
    }
}
