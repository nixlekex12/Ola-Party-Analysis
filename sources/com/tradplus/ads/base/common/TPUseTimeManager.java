package com.tradplus.ads.base.common;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.text.TextUtils;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.inmobi.commons.core.configs.AdConfig;
import com.tradplus.ads.base.Const;
import com.tradplus.ads.base.GlobalTradPlus;
import com.tradplus.ads.base.TradPlus;
import com.tradplus.ads.base.event.TPPushCenter;
import com.tradplus.ads.common.JSONHelper;
import com.tradplus.ads.common.serialization.JSON;
import com.tradplus.ads.common.util.Json;
import com.tradplus.ads.common.util.LogUtil;
import com.tradplus.ads.pushcenter.event.request.SimplifyEvent;
import com.tradplus.ads.pushcenter.http.PushCenterHttpUtils;
import com.tradplus.ads.pushcenter.reqeust.UseTimeRequest;
import com.tradplus.ads.pushcenter.utils.PushMessageUtils;
import com.yy.base.taskexecutor.hook.a;
import com.yy.base.taskexecutor.hook.b;
import com.yy.base.taskexecutor.hook.f;
import java.util.HashMap;
import java.util.UUID;
import java.util.concurrent.ExecutorService;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class TPUseTimeManager {
    private static TPUseTimeManager instance;
    private Handler handler;
    private HandlerThread handlerThread;
    private boolean isTrackUseTimeAllow;
    private ExecutorService mSinglePool;
    private int refreshTime;
    private volatile long startTime;
    private Runnable timeRunnable;

    public TPUseTimeManager() {
        this.refreshTime = AdConfig.DEFAULT_AD_QUALITY_RETRY_INTERVAL;
        this.isTrackUseTimeAllow = false;
        this.timeRunnable = new AnonymousClass2(this);
        setRefreshTime(this.refreshTime);
        setTrackUseTimeAllow(this.isTrackUseTimeAllow);
        b r0 = new b("tp-usetime-thread-" + System.currentTimeMillis(), "\u200bcom.tradplus.ads.base.common.TPUseTimeManager", "com.tradplus.ads.base.common.TPUseTimeManager#<init>");
        this.handlerThread = r0;
        f.h(r0, "\u200bcom.tradplus.ads.base.common.TPUseTimeManager").start();
        final Looper r1 = this.handlerThread.getLooper();
        this.handler = new AnonymousClass1(this, r1);
        this.startTime = System.currentTimeMillis();
        this.mSinglePool = a.h("\u200bcom.tradplus.ads.base.common.TPUseTimeManager", "com.tradplus.ads.base.common.TPUseTimeManager#<init>");
    }

    static /* synthetic */ Runnable access$000(TPUseTimeManager r0) {
        return r0.timeRunnable;
    }

    static /* synthetic */ Handler access$100(TPUseTimeManager r0) {
        return r0.handler;
    }

    static /* synthetic */ long access$200(TPUseTimeManager r2) {
        return r2.startTime;
    }

    static /* synthetic */ long access$202(TPUseTimeManager r0, long r1) {
        r0.startTime = r1;
        return r1;
    }

    static /* synthetic */ long access$222(TPUseTimeManager r2, long r3) {
        long r0 = r2.startTime - r3;
        r2.startTime = r0;
        return r0;
    }

    static /* synthetic */ int access$300(TPUseTimeManager r0) {
        return r0.refreshTime;
    }

    private String getEventUrl(boolean r1) {
        if (r1 == false) goto L5;
        return TPURLManager.getInstance().getTPSimplifyEventUrl();
    L5:
        return TPURLManager.getInstance().getTPEventUrl();
    }

    public static TPUseTimeManager getInstance() {
        if (instance != null) goto L15;
        monitor-enter(TPUseTimeManager.class);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (instance != null) goto L9;
        instance = new TPUseTimeManager();     // Catch: Throwable -> L11
    L9:
        monitor-exit(TPUseTimeManager.class);     // Catch: Throwable -> L11
    L15:
        return instance;
    }

    public static String pushSingleMessage(Object r2) {
        return "[" + JSONHelper.toJSON(r2) + "]";
    }

    public long getAppUsedTime() {
        return SPCacheUtil.getLong(GlobalTradPlus.getInstance().getContext(), Const.SPU_NAME, "usetime", 0).longValue();
    L5:
        th = move-exception;
        th.printStackTrace();
        return 0;
    }

    public boolean isTrackUseTimeAllow() {
        return this.isTrackUseTimeAllow;
    }

    public void onPause() {
        if (this.isTrackUseTimeAllow == true) goto L5;
        return;
    L5:
        this.handler.sendEmptyMessage(1);
    }

    public void onResume() {
        if (this.isTrackUseTimeAllow == true) goto L5;
        return;
    L5:
        this.handler.sendEmptyMessage(0);
    }

    public void pushSingleEvent(Object r5, boolean r6) {
        if (this.isTrackUseTimeAllow == true) goto L5;
        return;
    L5:
        JSONObject r0 = putHeaderData();
        if (r6 == false) goto L18;
        if (r0 != null) goto L9;
        return;
    L9:
        JSONArray r1 = new JSONArray();
        r1.put(new JSONObject(JSON.toJSONString(r5)));     // Catch: Throwable -> L12
    L26:
        r0.putOpt("cb", r1);     // Catch: Throwable -> L16
    L16:
        th = move-exception;
        th.printStackTrace();
    L12:
        th = move-exception;
        th.printStackTrace();
    L18:
        String r2 = getEventUrl(r6);
        if (r6 == false) goto L21;
        String r7 = r0.toString();
    L22:
        LogUtil.ownShow("eid 20 data = " + r7 + " url = " + r2);
        PushCenterHttpUtils.push(r2, r7, new AnonymousClass3(this));
        return;
    L21:
        r7 = pushSingleMessage(r5);
        goto L22
    }

    public JSONObject putHeaderData() {
        TPDataManager r0 = TPDataManager.getInstance();
        HashMap r1 = new HashMap();
        r1.put("suuid", UUID.randomUUID().toString());
        r1.put("did", r0.getUuId());
        r1.put("iso", r0.getIsoCountryCode());
        r1.put(HiAnalyticsConstant.BI_KEY_APP_ID, TradPlus.getAppId());
        r1.put("package", r0.getAppPackageName());
        r1.put(HiAnalyticsConstant.BI_KEY_SDK_VER, r0.getSdkVersion());
        r1.put("os", "1");
        r1.put("app_ver", r0.getAppVersion());
        r1.put("device_oaid", r0.getOaidValue());
        r1.put("device_osv", r0.getDeviceOsVersion());
        String r2 = r0.getGaidValue();
        r1.put("device_gaid", r2);
        if (TextUtils.isEmpty(r2) == false) goto L10;
        r1.put("fire_adid", r0.getAmazonAdId());
    L10:
        return new JSONObject(Json.mapToJsonString(r1));
    L7:
        th = move-exception;
        th.printStackTrace();
        return null;
    }

    public void saveAppUsedStartTime(long r4) {
        SPCacheUtil.putLong(GlobalTradPlus.getInstance().getContext(), Const.SPU_NAME, "usetime", r4);
    }

    public void saveUseTimeRequest() {
        long r0 = getAppUsedTime();
        if (r0 != 0) goto L6;
        return;
    L6:
        if (TPPushCenter.getInstance().isSimplify() == false) goto L8;
        SimplifyEvent r2 = new SimplifyEvent(PushMessageUtils.PushStatus.EV_REQ_APP_USED_TIME.getValue());
        r2.setUse_time(r0 + "");
        TPPushCenter.getInstance().saveEvent(r2);
        return;
    L8:
        TPPushCenter.getInstance().saveEvent(new UseTimeRequest(GlobalTradPlus.getInstance().getContext(), PushMessageUtils.PushStatus.EV_REQ_APP_USED_TIME.getValue(), r0));
    }

    public void sendUseTimeRequest() {
        if (this.isTrackUseTimeAllow == true) goto L5;
        return;
    L5:
        if (TPPushCenter.getInstance().isEnable() == false) goto L17;
        long r0 = getAppUsedTime();
        if (r0 != 0) goto L11;
        return;
    L11:
        if (TPPushCenter.getInstance().isSimplify() == false) goto L13;
        SimplifyEvent r2 = new SimplifyEvent(PushMessageUtils.PushStatus.EV_REQ_APP_USED_TIME.getValue());
        r2.setUse_time(r0 + "");
        boolean r1 = true;
        Object r3 = r2;
    L14:
        pushSingleEvent(r3, r1);
        return;
    L13:
        Object r4 = new UseTimeRequest(GlobalTradPlus.getInstance().getContext(), PushMessageUtils.PushStatus.EV_REQ_APP_USED_TIME.getValue(), r0);
        r1 = false;
        r3 = r4;
        goto L14
    }

    public void setRefreshTime(int r1) {
        this.refreshTime = r1;
    }

    public void setTrackUseTimeAllow(boolean r1) {
        this.isTrackUseTimeAllow = r1;
    }
}
