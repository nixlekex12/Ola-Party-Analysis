package com.tradplus.ads.core;

import com.tradplus.ads.base.network.response.ConfigResponse;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes4.dex */
public class AdIntervalManager {
    private static ConcurrentHashMap<String, AdIntervalManager> adIntervalManagerConcurrentHashMap;
    private long failedTime;
    private long interval;
    private int maxFailedNum;
    private int requestFailedNum;

    static {
        adIntervalManagerConcurrentHashMap = new ConcurrentHashMap();
    }

    private AdIntervalManager(ConfigResponse.WaterfallBean r3) {
        ConfigResponse.WaterfallBean.IntervalBean r4 = r3.getRequest_interval_config();
        if (r4 != null) goto L5;
        return;
    L5:
        this.maxFailedNum = r4.getRequest_no_fill_num();
        this.interval = r4.getRequest_interval();
    }

    public static synchronized AdIntervalManager getInstance(ConfigResponse.WaterfallBean r3) {
        monitor-enter(AdIntervalManager.class);
        if (r3 == null) goto L6;
        String r1 = r3.getAdsource_placement_id();     // Catch: Throwable -> L13
        AdIntervalManager r2 = adIntervalManagerConcurrentHashMap.get(r1);     // Catch: Throwable -> L13
        if (r2 != null) goto L11;
        r2 = new AdIntervalManager(r3);     // Catch: Throwable -> L13
        adIntervalManagerConcurrentHashMap.put(r1, r2);     // Catch: Throwable -> L13
    L11:
        monitor-exit(AdIntervalManager.class);
        return r2;
    L13:
        th = move-exception;
        throw th;
    L6:
        monitor-exit(AdIntervalManager.class);
        return null;
    }

    public boolean canLoadToWaterfall() {
        int r0 = this.maxFailedNum;
        if (r0 != 0) goto L6;
        return true;
    L6:
        if (this.requestFailedNum >= r0) goto L8;
        return true;
    L8:
        if ((System.currentTimeMillis() - this.failedTime) < (this.interval * 1000)) goto L11;
        this.requestFailedNum = 0;
        this.failedTime = 0;
        return true;
    L11:
        return false;
    }

    public long getFailedTime() {
        return this.failedTime;
    }

    public long getInterval() {
        return this.interval;
    }

    public int getMaxFailedNum() {
        return this.maxFailedNum;
    }

    public int getRequestFailedNum() {
        return this.requestFailedNum;
    }

    public void loadWaterfallFailed() {
        this.requestFailedNum++;
        this.failedTime = System.currentTimeMillis();
    }

    public void loadWaterfallLoaded() {
        this.requestFailedNum = 0;
        this.failedTime = 0;
    }

    public void setFailedTime(long r1) {
        this.failedTime = r1;
    }

    public void setInterval(long r1) {
        this.interval = r1;
    }

    public void setMaxFailedNum(int r1) {
        this.maxFailedNum = r1;
    }

    public void setRequestFailedNum(int r1) {
        this.requestFailedNum = r1;
    }
}
