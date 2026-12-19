package com.tradplus.ads.core;

import com.tradplus.ads.base.config.request.BiddingRequestInfo;
import com.tradplus.ads.base.config.response.BiddingResponse;
import com.tradplus.ads.base.network.response.ConfigResponse;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes4.dex */
public class LastRoundResultManager {
    private static ConcurrentHashMap<String, LastRoundResultManager> lastRoundResultManagerMap;
    private ArrayList<BiddingResponse.BiddingWaterfall> bidResult;
    private String mAdUnitId;

    static {
        lastRoundResultManagerMap = new ConcurrentHashMap();
    }

    private LastRoundResultManager(String r1) {
        this.mAdUnitId = r1;
    }

    public static synchronized LastRoundResultManager getInstance(String r3) {
        monitor-enter(LastRoundResultManager.class);
        LastRoundResultManager r1 = lastRoundResultManagerMap.get(r3);     // Catch: Throwable -> L9
        if (r1 != null) goto L7;
        r1 = new LastRoundResultManager(r3);     // Catch: Throwable -> L9
        lastRoundResultManagerMap.put(r3, r1);     // Catch: Throwable -> L9
    L7:
        monitor-exit(LastRoundResultManager.class);
        return r1;
    L9:
        th = move-exception;
        throw th;
    }

    public ArrayList<BiddingResponse.BiddingWaterfall> getBidResult() {
        return this.bidResult;
    }

    public List<BiddingRequestInfo.BiddingWaterfall> mergeBiddingWaterfalls(List<BiddingRequestInfo.BiddingWaterfall> r8) {
        ArrayList<BiddingResponse.BiddingWaterfall> r0 = this.bidResult;     // Catch: Throwable -> L19
        if (r0 != null) goto L6;
        return r8;
    L6:
        if (r0.size() >= r8.size()) goto L8;
        return r8;
    L8:
        ArrayList r1 = new ArrayList();     // Catch: Throwable -> L19
        Iterator<BiddingResponse.BiddingWaterfall> r2 = this.bidResult.iterator();     // Catch: Throwable -> L19
    L10:
        if (r2.hasNext() == false) goto L18;
        BiddingResponse.BiddingWaterfall r3 = r2.next();     // Catch: Throwable -> L19
        Iterator<BiddingRequestInfo.BiddingWaterfall> r4 = r8.iterator();     // Catch: Throwable -> L19
    L13:
        if (r4.hasNext() == false) goto L10;
        BiddingRequestInfo.BiddingWaterfall r5 = r4.next();     // Catch: Throwable -> L19
        if (String.valueOf(r5.getId()).equals(String.valueOf(r3.getId())) == false) goto L13;
        r1.add(r5);     // Catch: Throwable -> L19
        goto L10
    L18:
        return r1;
    L19:
        return r8;
    }

    public ArrayList<ConfigResponse.WaterfallBean> mergeHBWaterFallResults(ArrayList<ConfigResponse.WaterfallBean> r8) {
        ArrayList<BiddingResponse.BiddingWaterfall> r0 = this.bidResult;     // Catch: Throwable -> L21
        if (r0 != null) goto L6;
        return r8;
    L6:
        if (r0.size() >= r8.size()) goto L8;
        return r8;
    L8:
        ArrayList<ConfigResponse.WaterfallBean> r1 = new ArrayList();     // Catch: Throwable -> L21
        Iterator<BiddingResponse.BiddingWaterfall> r2 = this.bidResult.iterator();     // Catch: Throwable -> L21
    L10:
        if (r2.hasNext() == false) goto L17;
        BiddingResponse.BiddingWaterfall r3 = r2.next();     // Catch: Throwable -> L21
        Iterator<ConfigResponse.WaterfallBean> r4 = r8.iterator();     // Catch: Throwable -> L21
    L13:
        if (r4.hasNext() == false) goto L10;
        ConfigResponse.WaterfallBean r5 = r4.next();     // Catch: Throwable -> L21
        if (r5.getAdsource_placement_id().equals(String.valueOf(r3.getId())) == false) goto L13;
        r1.add(r5);     // Catch: Throwable -> L21
        goto L10
    L17:
        if (r1.size() >= r8.size()) goto L20;
        return r8;
    L20:
        return r1;
    L21:
        return r8;
    }

    public synchronized void saveBidResult(ArrayList<BiddingResponse.BiddingWaterfall> r1) {
        monitor-enter(this);
        this.bidResult = r1;     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }
}
