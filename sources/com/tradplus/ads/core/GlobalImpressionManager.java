package com.tradplus.ads.core;

import com.tradplus.ads.base.bean.TPAdInfo;

/* JADX INFO: loaded from: classes4.dex */
public class GlobalImpressionManager {
    private static GlobalImpressionManager mInstance;
    private GlobalImpressionListener globalImpressionListener;

    public interface GlobalImpressionListener {
        void onImpressionSuccess(TPAdInfo r1);
    }

    public GlobalImpressionManager() {
    }

    public static GlobalImpressionManager getInstance() {
        if (mInstance != null) goto L15;
        monitor-enter(GlobalImpressionManager.class);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (mInstance != null) goto L9;
        mInstance = new GlobalImpressionManager();     // Catch: Throwable -> L11
    L9:
        monitor-exit(GlobalImpressionManager.class);     // Catch: Throwable -> L11
    L15:
        return mInstance;
    }

    public void onAdImpression(TPAdInfo r2) {
        GlobalImpressionListener r0 = this.globalImpressionListener;
        if (r0 == null) goto L6;
        r0.onImpressionSuccess(r2);
        return;
    }

    public void setGlobalImpressionListener(GlobalImpressionListener r1) {
        this.globalImpressionListener = r1;
    }
}
