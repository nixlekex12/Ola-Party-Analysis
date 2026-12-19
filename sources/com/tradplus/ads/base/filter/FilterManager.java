package com.tradplus.ads.base.filter;

/* JADX INFO: loaded from: classes4.dex */
public class FilterManager {
    private static FilterManager mInstance;

    private FilterManager() {
    }

    public static synchronized FilterManager getInstance() {
        monitor-enter(FilterManager.class);
    L18:
        th = move-exception;
        throw th;
    L5:
        if (mInstance != null) goto L15;
        monitor-enter(FilterManager.class);     // Catch: Throwable -> L18
    L12:
        th = move-exception;
        throw th;     // Catch: Throwable -> L18
    L8:
        if (mInstance != null) goto L10;
        mInstance = new FilterManager();     // Catch: Throwable -> L12
    L10:
        monitor-exit(FilterManager.class);     // Catch: Throwable -> L12
    L15:
        FilterManager r1 = mInstance;     // Catch: Throwable -> L18
        monitor-exit(FilterManager.class);
        return r1;
    }
}
