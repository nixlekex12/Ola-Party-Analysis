package com.tradplus.ads.base.config;

import com.tradplus.ads.base.config.request.BiddingRequestInfo;
import com.tradplus.ads.base.config.response.BiddingResponse;
import com.tradplus.ads.base.network.TPRequestManager;
import com.tradplus.ads.base.network.TPSettingManager;
import com.tradplus.ads.common.serialization.JSON;
import com.tradplus.ads.common.serialization.JSONObject;
import com.tradplus.ads.common.util.LogUtil;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class BiddingLoadManager {
    private static BiddingLoadManager mInstance;

    public interface BiddingLoadListener {
        void onFailed(int r1, String r2);

        void onSuccess(BiddingResponse r1);
    }

    public interface BiddingNotificationListener {
        void onFailed(int r1, String r2);

        void onSuccess(String r1);
    }

    static {
    }

    private BiddingLoadManager() {
    }

    public static synchronized BiddingLoadManager getInstance() {
        monitor-enter(BiddingLoadManager.class);
    L18:
        th = move-exception;
        throw th;
    L5:
        if (mInstance != null) goto L15;
        monitor-enter(BiddingLoadManager.class);     // Catch: Throwable -> L18
    L12:
        th = move-exception;
        throw th;     // Catch: Throwable -> L18
    L8:
        if (mInstance != null) goto L10;
        mInstance = new BiddingLoadManager();     // Catch: Throwable -> L12
    L10:
        monitor-exit(BiddingLoadManager.class);     // Catch: Throwable -> L12
    L15:
        BiddingLoadManager r1 = mInstance;     // Catch: Throwable -> L18
        monitor-exit(BiddingLoadManager.class);
        return r1;
    }

    private String rebuildRequestInfo(BiddingRequestInfo r5) {
        HashMap<String, Object> r0 = TPSettingManager.getInstance().getCustomDeviceInfo();     // Catch: Throwable -> L25
        Object r6 = r5;
        if (r0 == null) goto L23;
        r6 = r5;
        if (r0.size() <= 0) goto L23;
        ArrayList<BiddingRequestInfo.Imp> r1 = r5.getImp();     // Catch: Throwable -> L25
        if (r1 != null) goto L9;
    L16:
        JSONObject r7 = JSON.parseObject(JSON.toJSONString(r5));     // Catch: Throwable -> L25
        if (r7 == null) goto L27;
        Map r2 = (Map) r7.get("device");     // Catch: Throwable -> L25
        if (r2 == null) goto L27;
        Map r3 = (Map) r2.get("ext");     // Catch: Throwable -> L25
        if (r3 == null) goto L27;
        r3.putAll(r0);     // Catch: Throwable -> L25
        r6 = r7;
    L27:
        return "";
    L9:
        if (r1.size() <= 0) goto L16;
        Object r4 = r0.get("ad_w");     // Catch: Throwable -> L25
        if (r4 == null) goto L13;
        r5.getImp().get(0).getExt().setAd_w(((Integer) r4).intValue());     // Catch: Throwable -> L25
    L13:
        Object r8 = r0.get("ad_h");     // Catch: Throwable -> L25
        if (r8 == null) goto L16;
        r5.getImp().get(0).getExt().setAd_h(((Integer) r8).intValue());     // Catch: Throwable -> L25
    L23:
        return JSON.toJSONString(r6);
    L25:
        th = move-exception;
        th.printStackTrace();
        goto L27
    }

    public synchronized void biddingNotification(String r2, String r3, String r4, String r5, String r6, String r7, final BiddingNotificationListener r8) {
        monitor-enter(this);
        if (r7 == null) goto L30;
    L33:
        th = move-exception;
        throw th;
    L5:
        if (r7.length() <= 0) goto L30;
        if (r3 != null) goto L9;
    L10:
        r3 = "0";
    L11:
        if (r4 != null) goto L13;
    L14:
        r4 = "0";
    L15:
        if (r5 != null) goto L17;
    L18:
        r5 = "0";
    L19:
        if (r6 != null) goto L21;
    L22:
        r6 = "0";
    L36:
        r7 = r7.replace("${NOTIFY_LOSS_CODE}", r2).replace("${NOTIFY_VALUE}", r3).replace("${NOTIFY_SECOND_VALUE}", r4).replace("${NOTIFY_SECOND_WIN_ASPID}", r5);     // Catch: Exception -> L25 Throwable -> L33
        String r9 = r7.replace("${NOTIFY_WIN_ASPID}", r6);     // Catch: Exception -> L25 Throwable -> L33
    L26:
        LogUtil.ownShow("BiddingLoadManager biddingNotification send url:" + r9);     // Catch: Throwable -> L33
        TPRequestManager.getInstance().requestNormalGet(r9, "http_timeout_event", new AnonymousClass2(this, r8), 1);     // Catch: Throwable -> L33
        monitor-exit(this);
        return;
    L25:
        r9 = r7;
        goto L26
    L21:
        if (r6.length() > 0) goto L36;
    L17:
        if (r5.length() > 0) goto L19;
    L13:
        if (r4.length() > 0) goto L15;
    L9:
        if (r3.length() > 0) goto L11;
    L30:
        r8.onFailed(2, "url is null");     // Catch: Throwable -> L33
        monitor-exit(this);
    }

    public synchronized void loadBiddingRequest(BiddingRequestInfo r4, final BiddingLoadListener r5) {
        monitor-enter(this);
        TPRequestManager.getInstance().requestBidding(rebuildRequestInfo(r4), r4.getTmax(), new AnonymousClass1(this, r5));     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }
}
