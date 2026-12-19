package com.tradplus.ads.core.track;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.tradplus.ads.base.GlobalTradPlus;
import com.tradplus.ads.base.adapter.TPBaseAdapter;
import com.tradplus.ads.base.bean.TPAdError;
import com.tradplus.ads.base.common.LoadMode;
import com.tradplus.ads.base.common.NetworkSourceManager;
import com.tradplus.ads.base.common.Util;
import com.tradplus.ads.base.config.UserValueGroupManager;
import com.tradplus.ads.base.config.response.BiddingResponse;
import com.tradplus.ads.base.event.TPPushCenter;
import com.tradplus.ads.base.network.response.ConfigResponse;
import com.tradplus.ads.common.serialization.JSON;
import com.tradplus.ads.common.util.CustomLogUtils;
import com.tradplus.ads.common.util.LogUtil;
import com.tradplus.ads.core.AdCacheManager;
import com.tradplus.ads.core.AdMediationManager;
import com.tradplus.ads.core.HBManager;
import com.tradplus.ads.core.HbTokenManager;
import com.tradplus.ads.core.cache.AdCache;
import com.tradplus.ads.pushcenter.event.request.EventBiddingNotification;
import com.tradplus.ads.pushcenter.event.request.SimplifyEvent;
import com.tradplus.ads.pushcenter.reqeust.AllLoadNetworkRequest;
import com.tradplus.ads.pushcenter.reqeust.BiddingEndRequest;
import com.tradplus.ads.pushcenter.reqeust.BiddingStartRequest;
import com.tradplus.ads.pushcenter.reqeust.ClickRequest;
import com.tradplus.ads.pushcenter.reqeust.LoadFirstNetworkAd;
import com.tradplus.ads.pushcenter.reqeust.LoadNetworkRequest;
import com.tradplus.ads.pushcenter.reqeust.LoadRequest;
import com.tradplus.ads.pushcenter.reqeust.ReadyRequest;
import com.tradplus.ads.pushcenter.reqeust.RewardRequest;
import com.tradplus.ads.pushcenter.reqeust.ShowRequest;
import com.tradplus.ads.pushcenter.reqeust.ShowStartRequest;
import com.tradplus.ads.pushcenter.reqeust.VideoCloseRequest;
import com.tradplus.ads.pushcenter.reqeust.VideoRequest;
import com.tradplus.ads.pushcenter.utils.PushMessageUtils;
import com.tradplus.ads.pushcenter.utils.RequestUtils;
import com.tradplus.ads.pushcenter.utils.SendMessageUtil;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: loaded from: classes4.dex */
public class LoadLifecycleCallback {
    private final String ENTRYSCENARIO;
    private String allLoadUUID;
    private boolean isLoadAllNetwork;
    private boolean isSaveAgainClickEvent;
    private boolean isSaveClickEvent;
    private String mAdUnitId;
    private LoadAdListener mLoadListener;
    private String requestId;
    private long startLoadAdTime;
    private String uva_ecpm_range;

    public LoadLifecycleCallback(String r3, LoadAdListener r4) {
        this.ENTRYSCENARIO = "entryScenario";
        this.startLoadAdTime = 0;
        this.allLoadUUID = null;
        this.requestId = UUID.randomUUID().toString();
        this.mLoadListener = r4;
        this.mAdUnitId = r3;
    }

    private double getEcpmByTPBaseAdapter(TPBaseAdapter r5) {
        if (r5 != null) goto L5;
        return 0.0d;
    L5:
        ConfigResponse.WaterfallBean r2 = r5.getWaterfallBean();
        if (r2 != null) goto L8;
        return 0.0d;
    L8:
        double r0 = r2.getEcpm();
        String r3 = r2.getEcpmPrecision();
        if (TextUtils.isEmpty(r3) == false) goto L11;
        return r0;
    L11:
        if (r3.equals("exact") == true) goto L13;
        return r0;
    L13:
        if (TextUtils.isEmpty(r5.getPayLoadStr()) == true) goto L23;
        return Double.valueOf(String.valueOf(((BiddingResponse.PayLoadInfo) JSON.parseObject(r5.getPayLoadStr(), BiddingResponse.PayLoadInfo.class)).getPrice())).doubleValue();
    L16:
        e = move-exception;
        e.printStackTrace();
        return r0;
    L23:
        return r0;
    }

    private double getEcpmCnyByTPBaseAdapter(TPBaseAdapter r5) {
        if (r5 != null) goto L5;
        return 0.0d;
    L5:
        ConfigResponse.WaterfallBean r2 = r5.getWaterfallBean();
        if (r2 != null) goto L8;
        return 0.0d;
    L8:
        double r0 = r2.getEcpm_cny();
        String r3 = r2.getEcpmPrecision();
        if (TextUtils.isEmpty(r3) == false) goto L11;
        return r0;
    L11:
        if (r3.equals("exact") == true) goto L13;
        return r0;
    L13:
        if (TextUtils.isEmpty(r5.getPayLoadStr()) == true) goto L23;
        return Double.valueOf(String.valueOf(((BiddingResponse.PayLoadInfo) JSON.parseObject(r5.getPayLoadStr(), BiddingResponse.PayLoadInfo.class)).getPrice_cny())).doubleValue();
    L16:
        e = move-exception;
        e.printStackTrace();
        return r0;
    L23:
        return r0;
    }

    private void printEc(String r3, String r4, String r5, String r6) {
        if ("1".equals(r3) == false) goto L7;
        CustomLogUtils r7 = CustomLogUtils.getInstance();
        CustomLogUtils.TradPlusLog r8 = CustomLogUtils.TradPlusLog.LOAD_NETWORK_SUCCESS;
        String r9 = r4 + " " + this.mAdUnitId;
    L5:
        r7.log(r8, r9);
        return;
    L7:
        if ("9".equals(r3) == false) goto L11;
        CustomLogUtils r10 = CustomLogUtils.getInstance();
        CustomLogUtils.TradPlusLog r11 = CustomLogUtils.TradPlusLog.LOAD_FAILED_NOTHING;
    L9:
        r10.log(r11, this.mAdUnitId);
        return;
    L11:
        if ("13".equals(r3) == false) goto L14;
        Log.w("TradPlusLog", "****************");
        CustomLogUtils.getInstance().logWarn(CustomLogUtils.TradPlusLog.NOTFOUNT_ADAPTER, r5);
        Log.w("TradPlusLog", "****************");
        return;
    L14:
        if ("18".equals(r3) == false) goto L17;
        CustomLogUtils.getInstance().logWarn(CustomLogUtils.TradPlusLog.LOAD_ADAPTER_EXCEPTION, "exception " + r4);
        return;
    L17:
        if ("3".equals(r3) == false) goto L20;
        CustomLogUtils.getInstance().log(r5, CustomLogUtils.TradPlusLog.LOAD_TIMEOUT);
        return;
    L20:
        if ("2".equals(r3) == false) goto L23;
        r7 = CustomLogUtils.getInstance();
        r8 = CustomLogUtils.TradPlusLog.ADAPTER_INTERNAL_ERROR;
        r9 = r4 + " " + r6;
        goto L5
    L23:
        if ("12".equals(r3) == false) goto L26;
        r10 = CustomLogUtils.getInstance();
        r11 = CustomLogUtils.TradPlusLog.LOAD_FAILED_CONFIG;
        goto L9
    L26:
        if ("17".equals(r3) == false) goto L28;
        CustomLogUtils.getInstance().logWarn(CustomLogUtils.TradPlusLog.ADAPTER_CONFIG_ERROR, r5);
        return;
    L28:
        LogUtil.ownShow(r3);
    }

    private void setLoadEndRequest(AdCache r13, ConfigResponse.WaterfallBean r14, TPBaseAdapter r15, String r16, String r17, long r18) {
        Context r2 = GlobalTradPlus.getInstance().getContext();
        if (r14 == null) goto L9;
        String r4 = r14.getId();
        String r5 = r14.getAdsource_placement_id();
        if (r14.getConfigBean() == null) goto L7;
        String r6 = NetworkSourceManager.getNetworkPlacementId(r14);
    L8:
        LogUtil.ownShow("tradpluslog isBottomWaterfall " + r14.isBottomWaterfall());
    L10:
        if (r15 == null) goto L12;
        r15.setLoadEndTime();
    L12:
        if (r15 != null) goto L14;
    L15:
        PushMessageUtils.PushStatus r8 = PushMessageUtils.PushStatus.EV_LOAD_NETWORK_AD_START;
        VideoRequest r7 = new VideoRequest(r2, r8.getValue());
        r7.setLuid(this.mAdUnitId);
        r7.setAs(r4);
        r7.setPID(r6);
        r7.setAdsource(r5);
        r7.setAsu(r6);
        r7.setApid(Util.parseToInteger(r5));
        r7.setRequestId(this.requestId);
        if (TextUtils.isEmpty(this.uva_ecpm_range) == true) goto L18;
        r7.setUva_ecpm_range(this.uva_ecpm_range);
    L18:
        TPPushCenter.getInstance().saveEvent(r7);
        SimplifyEvent r9 = new SimplifyEvent(r8.getValue());
        r9.setLuid(this.mAdUnitId);
        r9.setAs(r4);
        r9.setAsu(r6);
        r9.setApid(r5);
        r9.setRequestId(this.requestId);
        if (TextUtils.isEmpty(this.uva_ecpm_range) == true) goto L21;
        r7.setUva_ecpm_range(this.uva_ecpm_range);
    L21:
        TPPushCenter.getInstance().saveEvent(r9);
    L22:
        LoadNetworkRequest r10 = new LoadNetworkRequest(r2, PushMessageUtils.PushStatus.EV_LOAD_NETWORK_AD.getValue());
        if (r15 == null) goto L25;
        r10.setCreateTime(r15.getLoadStartTime());
    L25:
        r10.setLuid(this.mAdUnitId);
        r10.setAdsource(r5);
        r10.setAs(r4);
        r10.setPID(r6);
        String r3 = r15.getNetworkVersion();     // Catch: Throwable -> L28
    L29:
        if (r15 != null) goto L31;
        r3 = "";
    L31:
        r10.setAs_ver(r3);
        r10.setLt(r18 + "");
        r10.setRequestId(this.requestId);
        r10.setEc(r16);
        if (r13 == null) goto L34;
        String r11 = "2";
    L35:
        r10.setFill(r11);
        r10.setEmsg(r17);
        r10.setAsu(r6);
        if (TextUtils.isEmpty(this.uva_ecpm_range) == true) goto L38;
        r10.setUva_ecpm_range(this.uva_ecpm_range);
    L38:
        r10.setApid(Util.parseToInteger(r5));
        TPPushCenter.getInstance().saveEvent(r10);
        SimplifyEvent r12 = new SimplifyEvent(PushMessageUtils.PushStatus.EV_LOAD_NETWORK_AD.getValue());
        r12.setLuid(this.mAdUnitId);
        r12.setAs(r4);
        r12.setLt(r10.getLt());
        r12.setEc(r16);
        r12.setAsu(r6);
        r12.setApid(r5);
        r12.setRequestId(this.requestId);
        if (TextUtils.isEmpty(this.uva_ecpm_range) == true) goto L41;
        r12.setUva_ecpm_range(this.uva_ecpm_range);
    L41:
        TPPushCenter.getInstance().saveEvent(r12);
        return;
    L34:
        r11 = "1";
    L28:
        r3 = "";
        goto L29
    L14:
        if (r15.getLoadStartTime() > 0) goto L22;
    L7:
        r6 = "";
        goto L8
    L9:
        r4 = "";
        r5 = r4;
        r6 = r5;
        goto L10
    }

    void adClicked(TPBaseAdapter r8, String r9, boolean r10) {
        if (this.mLoadListener == null) goto L10;
        if (r8 == null) goto L6;
        r8.setShowSceneId(r9);
    L6:
        LoadAdListener r0 = this.mLoadListener;
        if (r10 == false) goto L9;
        r0.onAdAgainVideoClicked(r8);
        goto L10
    L9:
        r0.onAdClicked(r8);
    L10:
        if (r10 == false) goto L15;
        if (this.isSaveAgainClickEvent == true) goto L45;
    L17:
        if (r8 != null) goto L19;
        ConfigResponse.WaterfallBean r11 = null;
    L20:
        String r1 = "";
        if (r11 == null) goto L26;
        String r2 = r11.getId();
        String r3 = r11.getName();
        String r4 = r11.getAdsource_placement_id();
        if (r11.getConfigBean() == null) goto L25;
        r1 = NetworkSourceManager.getNetworkPlacementId(r11);
    L25:
        String r12 = r1;
        r1 = r4;
    L27:
        Context r5 = GlobalTradPlus.getInstance().getContext();
        PushMessageUtils.PushStatus r6 = PushMessageUtils.PushStatus.EV_CLICK_AD;
        ClickRequest r7 = new ClickRequest(r5, r6.getValue());
        r7.setAs(r2);
        r7.setPID(r12);
        r7.setLuid(this.mAdUnitId);
        r7.setAdsource(r1);
        r7.setRequestId(this.requestId);
        r7.setAsu(r12);
        r7.setApid(Util.parseToInteger(r1));
        if (TextUtils.isEmpty(this.uva_ecpm_range) == true) goto L31;
        r7.setUva_ecpm_range(this.uva_ecpm_range);
    L31:
        if (TextUtils.isEmpty(r9) == true) goto L33;
        r7.setScid(r9);
    L33:
        TPPushCenter.getInstance().saveEvent(r7);
        SimplifyEvent r13 = new SimplifyEvent(r6.getValue());
        r13.setAs(r2);
        r13.setLuid(this.mAdUnitId);
        r13.setAsu(r12);
        r13.setApid(r1);
        r13.setRequestId(this.requestId);
        if (TextUtils.isEmpty(this.uva_ecpm_range) == true) goto L37;
        r13.setUva_ecpm_range(this.uva_ecpm_range);
    L37:
        if (TextUtils.isEmpty(r9) == true) goto L39;
        r13.setScid(r9);
    L39:
        TPPushCenter.getInstance().saveEvent(r13);
        if (r10 == false) goto L42;
        this.isSaveAgainClickEvent = true;
    L43:
        CustomLogUtils.getInstance().log(CustomLogUtils.TradPlusLog.CLICK_NETWORK, r3 + " " + this.mAdUnitId);
        return;
    L42:
        this.isSaveClickEvent = true;
        goto L43
    L26:
        r12 = "";
        r2 = r12;
        r3 = r2;
        goto L27
    L19:
        r11 = r8.getWaterfallBean();
        goto L20
    L45:
        return;
    L15:
        if (this.isSaveClickEvent == false) goto L17;
    }

    void adImpression(TPBaseAdapter r18, String r19, boolean r20) {
        if (r18 != null) goto L5;
        ConfigResponse.WaterfallBean r3 = null;
    L7:
        if (r3 == null) goto L12;
        String r5 = r3.getId();
        String r6 = r3.getAdsource_placement_id();
        if (r3.getConfigBean() == null) goto L11;
        String r7 = NetworkSourceManager.getNetworkPlacementId(r3);
    L13:
        double r8 = getEcpmByTPBaseAdapter(r18);
        double r10 = getEcpmCnyByTPBaseAdapter(r18);
        UserValueGroupManager.getInstance(this.mAdUnitId).calculateUvaEcpm(r8);
        Context r12 = GlobalTradPlus.getInstance().getContext();
        PushMessageUtils.PushStatus r14 = PushMessageUtils.PushStatus.EV_AD_VIDEO_START;
        VideoRequest r13 = new VideoRequest(r12, r14.getValue());
        r13.setLuid(this.mAdUnitId);
        r13.setAs(r5);
        r13.setEc("1");
        r13.setEcpm(r8 + "");
        r13.setEcpm_cny(r10 + "");
        r13.setPID(r7);
        r13.setEcpm_precision(r3.getEcpmPrecision());
        r13.setAdsource(r6);
        r13.setRequestId(this.requestId);
        r13.setAsu(r7);
        r13.setApid(Util.parseToInteger(r6));
        if (TextUtils.isEmpty(this.uva_ecpm_range) == true) goto L16;
        r13.setUva_ecpm_range(this.uva_ecpm_range);
    L16:
        Map<String, Object> r15 = r18.getNetworkhashMap();
        if (r15 != null) goto L19;
    L23:
        Map<String, Object> r1 = r18.getCustomShowData();
        if (r1 == null) goto L26;
        String r2 = JSON.toJSONString(r1);
        r13.setCustom_show_data(r2);
    L28:
        if (TextUtils.isEmpty(r19) == true) goto L30;
        r13.setScid(r19);
    L30:
        TPPushCenter.getInstance().saveEvent(r13);
        SimplifyEvent r16 = new SimplifyEvent(r14.getValue());
        r16.setLuid(this.mAdUnitId);
        r16.setAs(r5);
        r16.setEcpm_precision(r3.getEcpmPrecision());
        r16.setEc("1");
        r16.setEcpm(r8 + "");
        r16.setEcpm_cny(r10 + "");
        r16.setAsu(r7);
        r16.setApid(r6);
        r16.setRequestId(this.requestId);
        if (TextUtils.isEmpty(this.uva_ecpm_range) == true) goto L34;
        r16.setUva_ecpm_range(this.uva_ecpm_range);
    L34:
        if (TextUtils.isEmpty(r2) == true) goto L37;
        r16.setCustom_show_data(r2);
    L37:
        if (TextUtils.isEmpty(r19) == true) goto L39;
        r16.setScid(r19);
    L39:
        TPPushCenter.getInstance().saveEvent(r16);
        r18.setShowStartTime();
        r18.setShowSceneId(r19);
        if (TextUtils.isEmpty(r18.getPayLoadStr()) == true) goto L42;
    L45:
        TPBaseAdapter r4 = r18;
        HbTokenManager.sendWinOrDisplayNotification(false, r4, this);
    L46:
        LoadAdListener r9 = this.mLoadListener;
        if (r9 == null) goto L52;
        if (r20 == false) goto L50;
        r9.onAdAgainShow(r4);
        return;
    L50:
        r9.onAdShow(r4);
        return;
    L52:
        return;
    L42:
        if (r3.getC2sAdapter() != null) goto L45;
        r4 = r18;
        goto L46
    L26:
        r2 = "";
        goto L28
    L19:
        if (r15.containsKey("network_requestId") == false) goto L23;
        Object r11 = r15.get("network_requestId");
        if ((r11 instanceof String) == false) goto L23;
        r13.setAdRequestId((String) r11);
        goto L23
    L11:
        r7 = "";
        goto L13
    L12:
        r5 = "";
        r6 = r5;
        r7 = r6;
        goto L13
    L5:
        r3 = r18.getWaterfallBean();
        goto L7
    }

    void adImpressionEcpm(TPBaseAdapter r6, String r7, boolean r8, Map<String, Object> r9) {
        if (r6 != null) goto L4;
        ConfigResponse.WaterfallBean r10 = null;
    L6:
        if (r10 == null) goto L11;
        String r0 = r10.getId();
        String r1 = r10.getAdsource_placement_id();
        if (r10.getConfigBean() == null) goto L10;
        String r11 = NetworkSourceManager.getNetworkPlacementId(r10);
    L12:
        VideoRequest r3 = new VideoRequest(GlobalTradPlus.getInstance().getContext(), PushMessageUtils.PushStatus.EV_AD_IMP_ECPM.getValue());
        r3.setLuid(this.mAdUnitId);
        r3.setAs(r0);
        r3.setEc("1");
        r3.setPID(r11);
        r3.setAdsource(r1);
        r3.setRequestId(this.requestId);
        r3.setAsu(r11);
        r3.setApid(Util.parseToInteger(r1));
        if (TextUtils.isEmpty(this.uva_ecpm_range) == true) goto L15;
        r3.setUva_ecpm_range(this.uva_ecpm_range);
    L15:
        if (r9 == null) goto L29;
        Object r12 = r9.get("paid_valueMicros");     // Catch: Throwable -> L26
        if (r12 == null) goto L19;
        r3.setImp_ecpm(new Double(((Double) r12).doubleValue()) + "");     // Catch: Throwable -> L26
    L19:
        Object r13 = r9.get("paid_currencycode");     // Catch: Throwable -> L26
        if (r13 == null) goto L22;
        r3.setImp_currency(r13 + "");     // Catch: Throwable -> L26
    L22:
        Object r14 = r9.get("paid_precision");     // Catch: Throwable -> L26
        if (r14 == null) goto L29;
        r3.setImp_precision(r14 + "");     // Catch: Throwable -> L26
    L26:
        th = move-exception;
        th.printStackTrace();
    L29:
        if (TextUtils.isEmpty(r7) == true) goto L31;
        r3.setScid(r7);
    L31:
        TPPushCenter.getInstance().saveEvent(r3);
        return;
    L10:
        r11 = "";
        goto L12
    L11:
        r11 = "";
        r0 = r11;
        r1 = r0;
        goto L12
    L4:
        r10 = r6.getWaterfallBean();
        goto L6
    }

    public void adShown(TPBaseAdapter r6, String r7) {
        LoadAdListener r0 = this.mLoadListener;
        if (r0 == null) goto L5;
        r0.onAdShow(r6);
    L5:
        Context r1 = GlobalTradPlus.getInstance().getContext();
        if (r6 != null) goto L8;
        ConfigResponse.WaterfallBean r8 = null;
    L9:
        String r2 = "";
        if (r8 == null) goto L15;
        String r3 = r8.getId();
        String r4 = r8.getAdsource_placement_id();
        if (r8.getConfigBean() == null) goto L14;
        r2 = NetworkSourceManager.getNetworkPlacementId(r8);
    L14:
        String r9 = r2;
        r2 = r4;
    L16:
        ShowStartRequest r5 = new ShowStartRequest(r1, PushMessageUtils.PushStatus.EV_SHOW_AD_START.getValue());
        r5.setAs(r3);
        r5.setLuid(this.mAdUnitId);
        r5.setAdsource(r2);
        r5.setPID(r9);
        r5.setRequestId(this.requestId);
        r5.setAsu(r9);
        r5.setApid(Util.parseToInteger(r2));
        if (TextUtils.isEmpty(this.uva_ecpm_range) == true) goto L20;
        r5.setUva_ecpm_range(this.uva_ecpm_range);
    L20:
        if (TextUtils.isEmpty(r7) == true) goto L22;
        r5.setScid(r7);
    L22:
        TPPushCenter.getInstance().saveEvent(r5);
        ShowRequest r10 = new ShowRequest(r1, PushMessageUtils.PushStatus.EV_SHOW_AD.getValue());
        r10.setAs(r3);
        r10.setPID(r9);
        if (TextUtils.isEmpty(r7) == true) goto L25;
        r10.setScid(r7);
    L25:
        r10.setEc("1");
        r10.setLuid(this.mAdUnitId);
        r10.setAdsource(r2);
        r10.setRequestId(this.requestId);
        r10.setAsu(r9);
        r10.setApid(Util.parseToInteger(r2));
        if (TextUtils.isEmpty(this.uva_ecpm_range) == true) goto L28;
        r10.setUva_ecpm_range(this.uva_ecpm_range);
    L28:
        TPPushCenter.getInstance().saveEvent(r10);
        return;
    L15:
        r9 = "";
        r3 = r9;
        goto L16
    L8:
        r8 = r6.getWaterfallBean();
        goto L9
    }

    public void currentBottomLayerHasCache(AdCache r3) {
        if (this.mLoadListener == null) goto L14;
        if (r3 == null) goto L15;
        LoadMode r0 = r3.getLoadMode();
        if (r0 != null) goto L8;
    L10:
        LoadAdListener r1 = this.mLoadListener;
        if (r1 == null) goto L16;
        r1.oneLayerLoaded(r3);
        return;
    L16:
        return;
    L8:
        if (r0 != LoadMode.SPEED) goto L10;
        this.mLoadListener.onAdLoaded(r3);
        goto L10
    L15:
        return;
    }

    public void currentLayerHasCache(AdCache r5) {
        if (this.mLoadListener == null) goto L16;
        if (r5 == null) goto L12;
        ConfigResponse.WaterfallBean r0 = r5.getConfigBean();
        if (r0 == null) goto L12;
        String r1 = r0.getId();
        String r2 = r0.getAdsource_placement_id();
        if (r0.getConfigBean() == null) goto L10;
        String r3 = NetworkSourceManager.getNetworkPlacementId(r0);
    L11:
        loadOnceAdLoaded(r3, r1, r2);
        goto L12
    L10:
        r3 = "";
    L12:
        this.mLoadListener.onAdLoaded(r5);
        LoadAdListener r4 = this.mLoadListener;
        if (r4 == null) goto L17;
        r4.oneLayerLoaded(r5);
        return;
    L17:
        return;
    }

    void dislikeClicked() {
    }

    public void endBiddingEvent(ConfigResponse.WaterfallBean r20, BiddingResponse.PayLoadInfo r21, HBManager.TrackInfo r22, String r23) {
        String r1 = r23;
        Context r2 = GlobalTradPlus.getInstance().getContext();
        if (r20 == null) goto L8;
        String r4 = r20.getId();
        String r5 = r20.getName();
        String r6 = r20.getAdsource_placement_id();
        if (r20.getConfigBean() == null) goto L7;
        String r7 = NetworkSourceManager.getNetworkPlacementId(r20);
    L9:
        boolean r8 = false;
        if (TextUtils.isEmpty(r23) == true) goto L15;
        int r9 = Integer.parseInt(r23);     // Catch: Exception -> L14
    L17:
        if (TextUtils.equals("3", r1) == false) goto L19;
    L27:
        boolean r10 = false;
    L28:
        if (r21 == null) goto L30;
        r9 = r21.getNbr();
    L30:
        if (r21 == null) goto L32;
        int r14 = r21.getIsbid();
    L33:
        if (r9 != 0) goto L37;
        if (r14 != 1) goto L37;
        r8 = true;
    L37:
        if (TextUtils.isEmpty(r23) == false) goto L39;
        if (r21 != null) goto L47;
    L49:
        if (r21 != null) goto L52;
    L50:
        r1 = "21";
    L58:
        StringBuilder r11 = new StringBuilder();
        if (r21 != null) goto L61;
        double r16 = 0.0d;
    L62:
        r11.append(r16);
        r11.append("");
        String r12 = r11.toString();
        PushMessageUtils.PushStatus r15 = PushMessageUtils.PushStatus.BIDDING_LOAD_AD;
        BiddingEndRequest r13 = new BiddingEndRequest(r2, r15.getValue());
        StringBuilder r3 = new StringBuilder();
        String r17 = r4;
        String r18 = r5;
        r3.append(r22.getEndTime());
        r3.append("");
        r13.setBt(r3.toString());
        r13.setRt(r22.getEndTime() + "");
        Object r19 = GlobalTradPlus.getInstance().getUserLoadParam(this.mAdUnitId).get("key_hp");
        if (r19 != null) goto L65;
    L67:
        r13.setLuid(this.mAdUnitId);
        r13.setBi(r6);
        r13.setApid(Util.parseToInteger(r6));
        r13.setAsu(r7);
        r13.setAdsource(r6);
        r13.setPID(r7);
        r13.setRequestId(this.requestId);
        r13.setNbr(r9 + "");
        r13.setEcpm(r12);
        if (TextUtils.isEmpty(this.uva_ecpm_range) == true) goto L70;
        r13.setUva_ecpm_range(this.uva_ecpm_range);
    L70:
        String r24 = r9 + "";
        if ("1".equals(r1) == true) goto L96;
        StringBuilder r25 = new StringBuilder();
        if ("21".equals(r1) == false) goto L76;
        String r26 = "network request error.";
        r25.append("errCode:");
        r25.append("");
        r25.append(",errMsg:");
        r25.append("network request error.");
        String r27 = r17;
    L75:
        String r110 = r26;
        String r28 = "";
    L95:
        r13.setEmsg(r25.toString());
        CustomLogUtils.getInstance().log(CustomLogUtils.TradPlusLog.BIDDING_END_ACTION, r18 + " failed, errCode:" + r28 + ",errMsg:" + r110);
        String r29 = r27;
    L97:
        r13.setAs(r29);
        r13.setEc(r1);
        TPPushCenter.getInstance().saveEvent(r13);
        SimplifyEvent r30 = new SimplifyEvent(r15.getValue());
        r30.setLt(r22.getEndTime() + "");
        r30.setLuid(this.mAdUnitId);
        r30.setApid(r6);
        r30.setAsu(r7);
        r30.setAs(r29);
        r30.setEc(r1);
        r30.setNbr(r9 + "");
        r30.setEcpm(r12);
        r30.setRequestId(this.requestId);
        if (TextUtils.isEmpty(this.uva_ecpm_range) == true) goto L100;
        r30.setUva_ecpm_range(this.uva_ecpm_range);
    L100:
        TPPushCenter.getInstance().saveEvent(r30);
        LoadAdListener r31 = this.mLoadListener;
        if (r31 == null) goto L106;
        r31.onBiddingEnd(r20, r22.getEndTime(), r8, r24, this.requestId);
        return;
    L106:
        return;
    L76:
        if (r21 != null) goto L78;
    L88:
        r27 = r17;
        if (TextUtils.isEmpty(r22.getMsg()) == true) goto L92;
        r26 = r22.getMsg();
        r25.append("errCode:");
        r25.append("");
        r25.append(",errMsg:");
        r25.append(r26);
        goto L75
    L92:
        if (TextUtils.isEmpty(r22.getStatus()) == false) goto L94;
        r26 = r22.getMsg();
        r25.append("errCode:");
        r25.append("");
        r25.append(",errMsg:");
        r25.append("track info status is empty");
        goto L75
    L94:
        r28 = "";
        r110 = r28;
        goto L95
    L78:
        if (r21.getExt() == null) goto L88;
        if (TextUtils.isEmpty(r21.getExt().getError_code()) == false) goto L82;
        r28 = "";
    L84:
        if (TextUtils.isEmpty(r21.getExt().getError_msg()) == false) goto L86;
        String r111 = "unknown error";
    L87:
        r27 = r17;
        r110 = r111;
        r25.append("errCode:");
        r25.append(r28);
        r25.append(",errMsg:");
        r25.append(r110);
        goto L95
    L86:
        r111 = r21.getExt().getError_msg();
        goto L87
    L82:
        r28 = r21.getExt().getError_code();
        goto L84
    L96:
        r29 = r17;
        goto L97
    L65:
        if (r20.getBidding_mode() != 1) goto L67;
        r13.setBidfloor(Double.parseDouble((String) r19) + "");
        goto L67
    L61:
        r16 = r21.getPrice();
        goto L62
    L52:
        if (r21.getIsbid() != 0) goto L55;
    L57:
        r1 = "2";
        goto L58
    L55:
        if (TextUtils.isEmpty(r22.getStatus()) == true) goto L57;
    L56:
        r1 = r22.getStatus();
        goto L58
    L47:
        if (r21.getIsbid() != 1) goto L49;
        CustomLogUtils.getInstance().log(CustomLogUtils.TradPlusLog.BIDDING_END_ACTION, r5 + "\u3000isBid success");
        r1 = "1";
        goto L58
    L39:
        if (TextUtils.isEmpty(r22.getStatus()) == false) goto L41;
    L43:
        if (r10 == false) goto L58;
    L41:
        if (TextUtils.equals(r22.getStatus(), "1") == true) goto L43;
    L32:
        r14 = 0;
        goto L33
    L19:
        if (TextUtils.equals("2", r1) == true) goto L27;
        if (TextUtils.equals("7", r1) == true) goto L27;
        if (TextUtils.equals("1", r1) == true) goto L27;
        if (TextUtils.isEmpty(r23) == true) goto L27;
        r10 = true;
    L15:
        r9 = 0;
        goto L17
    L7:
        r7 = "";
        goto L9
    L8:
        r4 = "";
        r5 = r4;
        r6 = r5;
        r7 = r6;
        goto L9
    }

    public void endBiddingServiceEvent(long r4, boolean r6) {
        Context r0 = GlobalTradPlus.getInstance().getContext();
        if (r6 == false) goto L5;
        String r7 = "1";
    L6:
        BiddingEndRequest r1 = new BiddingEndRequest(r0, PushMessageUtils.PushStatus.BIDDING_LOAD_TPSERVICE_AD.getValue());
        r1.setRt(RequestUtils.getInstance().countRuntime(r4) + "");
        r1.setLuid(this.mAdUnitId);
        r1.setBi("");
        r1.setApid(Util.parseToInteger(""));
        r1.setAsu("");
        r1.setAdsource("");
        r1.setPID("");
        r1.setRequestId(this.requestId);
        if (TextUtils.isEmpty(this.uva_ecpm_range) == true) goto L9;
        r1.setUva_ecpm_range(this.uva_ecpm_range);
    L9:
        r1.setAs("");
        r1.setEc(r7);
        TPPushCenter.getInstance().saveEvent(r1);
        return;
    L5:
        r7 = "3";
        goto L6
    }

    public void entryScenario(String r15, AdCache r16, long r17) {
        Context r2 = GlobalTradPlus.getInstance().getContext();
        ConfigResponse.WaterfallBean r3 = null;
        if (r16 != null) goto L5;
        TPBaseAdapter r4 = null;
    L6:
        if (r4 == null) goto L10;
        r3 = r4.getWaterfallBean();
    L10:
        if (r3 == null) goto L15;
        String r5 = r3.getId();
        String r6 = r3.getAdsource_placement_id();
        if (r3.getConfigBean() == null) goto L14;
        String r7 = NetworkSourceManager.getNetworkPlacementId(r3);
    L16:
        PushMessageUtils.PushStatus r8 = PushMessageUtils.PushStatus.EV_CONFIRM_USER_IS_VIEW_AD;
        ReadyRequest r9 = new ReadyRequest(r2, r8.getValue());
        r9.setLuid(this.mAdUnitId);
        if (TextUtils.isEmpty(r15) == true) goto L20;
        r9.setScid(r15);
    L20:
        if (TextUtils.isEmpty(r15) == false) goto L22;
    L24:
        String r10 = "1";
        if (r16 != null) goto L27;
        String r11 = "1";
    L28:
        r9.setIar(r11);
        r9.setAdsource(r6);
        r9.setAs(r5);
        r9.setPID(r7);
        r9.setAsu(r7);
        r9.setApid(Util.parseToInteger(r6));
        if (TextUtils.isEmpty(this.uva_ecpm_range) == true) goto L31;
        r9.setUva_ecpm_range(this.uva_ecpm_range);
    L31:
        TPPushCenter.getInstance().saveEvent(r9);
        SimplifyEvent r12 = new SimplifyEvent(r8.getValue());
        r12.setLuid(this.mAdUnitId);
        if (TextUtils.isEmpty(r15) == true) goto L35;
        r12.setScid(r15);
    L35:
        if (TextUtils.isEmpty(r15) == false) goto L37;
    L39:
        if (r16 == null) goto L42;
        r10 = "2";
    L42:
        r12.setIar(r10);
        r12.setAs(r5);
        r12.setAsu(r7);
        r12.setApid(r6);
        if (TextUtils.isEmpty(this.uva_ecpm_range) == true) goto L45;
        r12.setUva_ecpm_range(this.uva_ecpm_range);
    L45:
        TPPushCenter.getInstance().saveEvent(r12);
        CustomLogUtils r13 = CustomLogUtils.getInstance();
        CustomLogUtils.TradPlusLog r14 = CustomLogUtils.TradPlusLog.CONFIRM_UH_VIEW_AD;
        StringBuilder r18 = new StringBuilder();
        r18.append(this.mAdUnitId);
        r18.append(" ");
        r18.append(r15);
        r18.append(" ");
        if (r16 == null) goto L48;
        boolean r1 = true;
    L49:
        r18.append(r1);
        r13.log(r14, r18.toString());
        return;
    L48:
        r1 = false;
        goto L49
    L37:
        if (GlobalTradPlus.getInstance().getAdUnitFirstLoadTrace(r15 + "entryScenario") == true) goto L39;
        GlobalTradPlus.getInstance().setAdUnitFirstLoadTrace(r15 + "entryScenario");
        r12.setLt((System.currentTimeMillis() - r17) + "");
        goto L39
    L27:
        r11 = "2";
        goto L28
    L22:
        if (GlobalTradPlus.getInstance().getAdUnitFirstLoadTrace(r15 + "entryScenario") == true) goto L24;
        GlobalTradPlus.getInstance().setAdUnitFirstLoadTrace(r15 + "entryScenario");
        r9.setLt((System.currentTimeMillis() - GlobalTradPlus.getInstance().getInitSdkTime()) + "");
        goto L24
    L14:
        r7 = "";
        goto L16
    L15:
        r7 = "";
        r5 = r7;
        r6 = r5;
        goto L16
    L5:
        r4 = r16.getAdapter();
        goto L6
    }

    public String getRequestId() {
        return this.requestId;
    }

    public boolean isLoadAllNetwork() {
        return this.isLoadAllNetwork;
    }

    public void isReady(AdCache r9) {
        Context r0 = GlobalTradPlus.getInstance().getContext();
        ConfigResponse.WaterfallBean r1 = null;
        if (r9 != null) goto L5;
        TPBaseAdapter r2 = null;
    L6:
        if (r2 == null) goto L9;
        r1 = r2.getWaterfallBean();
    L9:
        String r3 = "";
        if (r1 == null) goto L15;
        String r4 = r1.getId();
        String r5 = r1.getAdsource_placement_id();
        if (r1.getConfigBean() == null) goto L14;
        r3 = NetworkSourceManager.getNetworkPlacementId(r1);
    L14:
        String r6 = r3;
        r3 = r5;
    L16:
        PushMessageUtils.PushStatus r7 = PushMessageUtils.PushStatus.EV_IS_READY;
        ReadyRequest r8 = new ReadyRequest(r0, r7.getValue());
        r8.setLuid(this.mAdUnitId);
        String r10 = "1";
        if (r9 != null) goto L19;
        String r11 = "1";
    L20:
        r8.setIar(r11);
        r8.setAs(r4);
        r8.setPID(r6);
        r8.setAdsource(r3);
        r8.setRequestId(this.requestId);
        r8.setAsu(r6);
        r8.setApid(Util.parseToInteger(r3));
        if (TextUtils.isEmpty(this.uva_ecpm_range) == true) goto L23;
        r8.setUva_ecpm_range(this.uva_ecpm_range);
    L23:
        TPPushCenter.getInstance().saveEvent(r8);
        SimplifyEvent r12 = new SimplifyEvent(r7.getValue());
        r12.setLuid(this.mAdUnitId);
        if (r9 == null) goto L27;
        r10 = "2";
    L27:
        r12.setIar(r10);
        r12.setAs(r4);
        r12.setAsu(r6);
        r12.setApid(r3);
        r12.setRequestId(this.requestId);
        if (TextUtils.isEmpty(this.uva_ecpm_range) == true) goto L30;
        r12.setUva_ecpm_range(this.uva_ecpm_range);
    L30:
        TPPushCenter.getInstance().saveEvent(r12);
        return;
    L19:
        r11 = "2";
        goto L20
    L15:
        r6 = "";
        r4 = r6;
        goto L16
    L5:
        r2 = r9.getAdapter();
        goto L6
    }

    public void loadAdLoaded(AdCache r2) {
        LoadAdListener r0 = this.mLoadListener;
        if (r0 == null) goto L6;
        r0.onAdLoaded(r2);
        return;
    }

    public void loadAllNetwork(String r5, boolean r6, int r7, int r8) {
        Context r0 = GlobalTradPlus.getInstance().getContext();
        this.isLoadAllNetwork = true;
        PushMessageUtils.PushStatus r2 = PushMessageUtils.PushStatus.EV_ALLLOAD_NETWORK_AD_END;
        AllLoadNetworkRequest r1 = new AllLoadNetworkRequest(r0, r2.getValue());
        r1.setLuid(this.mAdUnitId);
        r1.setEc(r5);
        r1.setOp(r7 + "");
        r1.setRequestId(this.requestId);
        if (TextUtils.isEmpty(this.uva_ecpm_range) == true) goto L6;
        r1.setUva_ecpm_range(this.uva_ecpm_range);
    L6:
        if (r6 == false) goto L8;
        String r3 = "1";
    L9:
        r1.setCf(r3);
        r1.setLoaded_count(r8 + "");
        String r9 = this.allLoadUUID;
        if (r9 == null) goto L12;
        r1.setSuuid(r9);
    L13:
        TPPushCenter.getInstance().saveEvent(r1);
        SimplifyEvent r10 = new SimplifyEvent(r2.getValue());
        r10.setLuid(this.mAdUnitId);
        r10.setEc(r5);
        if (TextUtils.isEmpty(this.uva_ecpm_range) == true) goto L16;
        r10.setUva_ecpm_range(this.uva_ecpm_range);
    L16:
        TPPushCenter.getInstance().saveEvent(r10);
        GlobalTradPlus.getInstance().removeAdUnitFirstLoadTrace(this.requestId);
        if (this.mLoadListener != null) goto L19;
    L25:
        LoadAdListener r11 = this.mLoadListener;
        if (r11 == null) goto L29;
        r11.onAdAllLoaded("1".equals(r5), r6);
        return;
    L29:
        return;
    L19:
        if ("11".equals(r5) == false) goto L21;
    L24:
        this.mLoadListener.onAdLoadFailed(r5);
        goto L25
    L21:
        if ("103".equals(r5) == true) goto L24;
        if ("105".equals(r5) == false) goto L25;
    L12:
        this.allLoadUUID = r1.getSuuid();
        goto L13
    L8:
        r3 = "0";
        goto L9
    }

    public void loadBottomNetWorkEnd(AdCache r6, ConfigResponse.WaterfallBean r7, TPBaseAdapter r8, String r9, String r10, long r11) {
        String r0 = "";
        if (r7 == null) goto L5;
        String r1 = r7.getName();
        String r2 = r7.getCustomClassName();
        LogUtil.ownShow("tradpluslog isBottomWaterfall " + r7.isBottomWaterfall());
        String r3 = r1;
        r0 = r2;
    L6:
        setLoadEndRequest(r6, r7, r8, r9, r10, r11);
        if ("1".equals(r9) == false) goto L18;
        if (this.mLoadListener == null) goto L18;
        if (r6 == null) goto L18;
        if (r6.getLoadMode() != LoadMode.SPEED) goto L14;
        this.mLoadListener.onAdLoaded(r6);
    L14:
        LoadAdListener r12 = this.mLoadListener;
        if (r12 == null) goto L18;
        r12.oneLayerLoaded(r6);
    L18:
        if ("1".equals(r9) == true) goto L22;
        LoadAdListener r13 = this.mLoadListener;
        if (r13 == null) goto L22;
        r13.oneLayerLoadFailed(r9, r8, r10);
    L22:
        printEc(r9, r3, r0, r10);
        return;
    L5:
        r3 = "";
        goto L6
    }

    public void loadEnd(String r6, int r7) {
        if (this.mLoadListener != null) goto L5;
    L19:
        LoadRequest r3 = new LoadRequest(GlobalTradPlus.getInstance().getContext(), PushMessageUtils.PushStatus.EV_LOAD_AD.getValue());
        r3.setLuid(this.mAdUnitId);
        r3.setRequestId(this.requestId);
        r3.setEc(r6);
        r3.setOp(r7 + "");
        if (TextUtils.isEmpty(this.uva_ecpm_range) == true) goto L22;
        r3.setUva_ecpm_range(this.uva_ecpm_range);
    L22:
        TPPushCenter.getInstance().saveEvent(r3);
        if (TextUtils.equals("7", r6) == false) goto L27;
        CustomLogUtils r8 = CustomLogUtils.getInstance();
        CustomLogUtils.TradPlusLog r9 = CustomLogUtils.TradPlusLog.LOADADFAILEDNOCONNECTION;
        String r0 = "AdUnitID ：" + this.mAdUnitId;
    L25:
        r8.log(r9, r0);
        return;
    L27:
        if (TextUtils.equals("19", r6) == false) goto L31;
        r8 = CustomLogUtils.getInstance();
        r9 = CustomLogUtils.TradPlusLog.LOAD_FAILED_HASCACHE;
    L29:
        r0 = this.mAdUnitId;
        goto L25
    L31:
        if (TextUtils.equals("13", r6) == false) goto L34;
        Log.w("TradPlusLog", "****************");
        CustomLogUtils.getInstance().logWarn(CustomLogUtils.TradPlusLog.NOTFOUNT_ADAPTER, this.mAdUnitId);
        Log.w("TradPlusLog", "****************");
        return;
    L34:
        if (TextUtils.equals("4", r6) == false) goto L37;
        r8 = CustomLogUtils.getInstance();
        r9 = CustomLogUtils.TradPlusLog.LOAD_FAILED_FREQUENCYLIMIT;
        goto L29
    L37:
        if (TextUtils.equals("9", r6) == false) goto L40;
        r8 = CustomLogUtils.getInstance();
        r9 = CustomLogUtils.TradPlusLog.LOAD_FAILED_NOTHING;
        goto L29
    L40:
        if (TextUtils.equals("103", r6) == false) goto L43;
        r8 = CustomLogUtils.getInstance();
        r9 = CustomLogUtils.TradPlusLog.BIDDING_WATERFALL_NOTHING;
        goto L29
    L43:
        if (TextUtils.equals("15", r6) == false) goto L46;
        r8 = CustomLogUtils.getInstance();
        r9 = CustomLogUtils.TradPlusLog.LOADADFAILEDINTERVAL;
        goto L29
    L46:
        if (TextUtils.equals("12", r6) == false) goto L50;
        r8 = CustomLogUtils.getInstance();
        r9 = CustomLogUtils.TradPlusLog.LOAD_FAILED_CONFIG;
        goto L29
    L50:
        return;
    L5:
        if ("19".equals(r6) == false) goto L7;
    L18:
        this.mLoadListener.onAdLoaded(AdCacheManager.getInstance().getReadyAd(this.mAdUnitId));
        this.mLoadListener.onAdAllLoaded(true, AdMediationManager.isReload(r7));
        goto L19
    L7:
        if ("8".equals(r6) == true) goto L18;
        if ("20".equals(r6) == true) goto L18;
        if ("103".equals(r6) == false) goto L16;
        this.mLoadListener.onAdAllLoaded(false, AdMediationManager.isReload(r7));
    L14:
        this.mLoadListener.onAdLoadFailed(r6);
        goto L19
    L16:
        if ("1".equals(r6) == true) goto L19;
        goto L19
    }

    public void loadEndNoConfig() {
        LoadAdListener r0 = this.mLoadListener;
        if (r0 == null) goto L5;
        r0.onAdLoadFailed("12");
    L5:
        CustomLogUtils.getInstance().log(CustomLogUtils.TradPlusLog.LOAD_FAILED_CONFIG, this.mAdUnitId);
    }

    public void loadFirstAdLoaded(String r9, String r10, String r11) {
        if (GlobalTradPlus.getInstance().getAdUnitFirstLoadTrace(this.mAdUnitId) == false) goto L5;
        return;
    L5:
        Context r0 = GlobalTradPlus.getInstance().getContext();
        PushMessageUtils.PushStatus r2 = PushMessageUtils.PushStatus.EV_LOAD_FIRST_NETWORK_AD;
        LoadFirstNetworkAd r1 = new LoadFirstNetworkAd(r0, r2.getValue());
        r1.setCreateTime(this.startLoadAdTime);
        long r3 = RequestUtils.getInstance().countRuntime(r1.getCreateTime());
        long r5 = RequestUtils.getInstance().countRuntime(GlobalTradPlus.getInstance().getInitSdkTime());
        r1.setLuid(this.mAdUnitId);
        r1.setAsu(r9);
        r1.setLt(r3 + "");
        r1.setRt(r5 + "");
        r1.setRequestId(this.requestId);
        r1.setApid(Util.parseToInteger(r11));
        r1.setAs(r10);
        r1.setPID(r9);
        r1.setAdsource(r11);
        if (TextUtils.isEmpty(this.uva_ecpm_range) == true) goto L8;
        r1.setUva_ecpm_range(this.uva_ecpm_range);
    L8:
        TPPushCenter.getInstance().saveEvent(r1);
        SimplifyEvent r4 = new SimplifyEvent(r2.getValue());
        r4.setLuid(this.mAdUnitId);
        r4.setAsu(r9);
        r4.setLt(r3 + "");
        r4.setRt(r5 + "");
        r4.setApid(r11);
        r4.setAs(r10);
        r4.setRequestId(this.requestId);
        if (TextUtils.isEmpty(this.uva_ecpm_range) == true) goto L11;
        r4.setUva_ecpm_range(this.uva_ecpm_range);
    L11:
        TPPushCenter.getInstance().saveEvent(r4);
        GlobalTradPlus.getInstance().setAdUnitFirstLoadTrace(this.mAdUnitId);
    }

    public void loadNetWorkEnd(AdCache r21, ConfigResponse.WaterfallBean r22, TPBaseAdapter r23, String r24, String r25) {
        String r0 = "";
        if (r22 == null) goto L8;
        String r1 = r22.getId();
        String r2 = r22.getName();
        String r3 = r22.getCustomClassName();
        String r4 = r22.getAdsource_placement_id();
        if (r22.getConfigBean() == null) goto L7;
        r0 = NetworkSourceManager.getNetworkPlacementId(r22);
    L7:
        LogUtil.ownShow("tradpluslog isBottomWaterfall " + r22.isBottomWaterfall());
        String r6 = r0;
        String r15 = r1;
        String r14 = r2;
        String r13 = r3;
        String r7 = r4;
    L9:
        if (r23 != null) goto L11;
        long r5 = 0;
    L12:
        String r18 = r13;
        String r19 = r14;
        String r16 = r6;
        String r17 = r7;
        setLoadEndRequest(r21, r22, r23, r24, r25, r5);
        if ("1".equals(r24) == false) goto L22;
        LoadAdListener r8 = this.mLoadListener;
        if (r8 == null) goto L22;
        if (r21 == null) goto L22;
        r8.onAdLoaded(r21);
        LoadAdListener r9 = this.mLoadListener;
        if (r9 == null) goto L20;
        r9.oneLayerLoaded(r21);
    L20:
        loadFirstAdLoaded(r16, r15, r17);
        loadOnceAdLoaded(r16, r15, r17);
    L22:
        if ("1".equals(r24) == true) goto L26;
        LoadAdListener r10 = this.mLoadListener;
        if (r10 == null) goto L26;
        r10.oneLayerLoadFailed(r24, r23, r25);
    L26:
        printEc(r24, r19, r18, r25);
        return;
    L11:
        r5 = RequestUtils.getInstance().countRuntime(r23.getLoadStartTime());
        goto L12
    L8:
        r6 = "";
        r7 = r6;
        r13 = r7;
        r14 = r13;
        r15 = r14;
        goto L9
    }

    public void loadNetWorkStart(TPBaseAdapter r9) {
        LoadAdListener r0 = this.mLoadListener;
        if (r0 == null) goto L5;
        r0.onLoadBefor(this, r9);
    L5:
        Context r1 = GlobalTradPlus.getInstance().getContext();
        ConfigResponse.WaterfallBean r2 = null;
        if (r9 == null) goto L8;
        r2 = r9.getWaterfallBean();
    L8:
        String r3 = "";
        if (r2 == null) goto L14;
        String r4 = r2.getId();
        String r5 = r2.getName();
        String r6 = r2.getAdsource_placement_id();
        if (r2.getConfigBean() == null) goto L13;
        r3 = NetworkSourceManager.getNetworkPlacementId(r2);
    L13:
        String r7 = r3;
        r3 = r6;
    L15:
        PushMessageUtils.PushStatus r8 = PushMessageUtils.PushStatus.EV_LOAD_NETWORK_AD_START;
        VideoRequest r10 = new VideoRequest(r1, r8.getValue());
        r10.setLuid(this.mAdUnitId);
        r10.setAs(r4);
        r10.setPID(r7);
        r10.setAdsource(r3);
        r10.setRequestId(this.requestId);
        r10.setAsu(r7);
        r10.setApid(Util.parseToInteger(r3));
        if (TextUtils.isEmpty(this.uva_ecpm_range) == true) goto L18;
        r10.setUva_ecpm_range(this.uva_ecpm_range);
    L18:
        TPPushCenter.getInstance().saveEvent(r10);
        SimplifyEvent r11 = new SimplifyEvent(r8.getValue());
        r11.setLuid(this.mAdUnitId);
        r11.setAs(r4);
        r11.setAsu(r7);
        r11.setApid(r3);
        r11.setRequestId(this.requestId);
        if (TextUtils.isEmpty(this.uva_ecpm_range) == true) goto L21;
        r11.setUva_ecpm_range(this.uva_ecpm_range);
    L21:
        TPPushCenter.getInstance().saveEvent(r11);
        CustomLogUtils.getInstance().log(r5 + " ", CustomLogUtils.TradPlusLog.LOAD_LOADING_ADS);
        if (r9 == null) goto L24;
        r9.setLoadStartTime();
    L24:
        LoadAdListener r12 = this.mLoadListener;
        if (r12 == null) goto L28;
        r12.oneLayerLoadStart(r9);
        return;
    L28:
        return;
    L14:
        r7 = "";
        r4 = r7;
        r5 = r4;
        goto L15
    }

    public void loadNetWorkTimeoutSuccess(ConfigResponse.WaterfallBean r9, TPBaseAdapter r10) {
        if (r9 == null) goto L8;
        String r1 = r9.getAdsource_placement_id();
        String r2 = r9.getId();
        if (r9.getConfigBean() == null) goto L7;
        String r11 = NetworkSourceManager.getNetworkPlacementId(r9);
    L9:
        LoadNetworkRequest r4 = new LoadNetworkRequest(GlobalTradPlus.getInstance().getContext(), PushMessageUtils.PushStatus.EV_LOAD_NETWORK_AD_TIMEOUT_SUCCESS.getValue());
        String r3 = r10.getNetworkVersion();     // Catch: Throwable -> L12
    L13:
        long r5 = RequestUtils.getInstance().countRuntime(r10.getLoadStartTime());
        r4.setAdsource(r1);
        r4.setAs(r2);
        r4.setAsu(r11);
        r4.setApid(Util.parseToInteger(r1));
        r4.setLt(r5 + "");
        r4.setAs_ver(r3);
        r4.setLuid(this.mAdUnitId);
        r4.setPID(r11);
        r4.setEc("1");
        r4.setRequestId(this.requestId);
        r4.setFill("2");
        if (TextUtils.isEmpty(this.uva_ecpm_range) == true) goto L16;
        r4.setUva_ecpm_range(this.uva_ecpm_range);
    L16:
        TPPushCenter.getInstance().saveEvent(r4);
        CustomLogUtils.getInstance().log(CustomLogUtils.TradPlusLog.LOAD_NETWORK_TIME_OUT_SUCCESS, r1 + " " + this.mAdUnitId);
        return;
    L12:
        r3 = "";
        goto L13
    L7:
        r11 = "";
        goto L9
    L8:
        r11 = "";
        r1 = r11;
        r2 = r1;
        goto L9
    }

    public void loadOnceAdLoaded(String r7, String r8, String r9) {
        if (GlobalTradPlus.getInstance().getAdUnitFirstLoadTrace(this.requestId) == false) goto L5;
        return;
    L5:
        Context r0 = GlobalTradPlus.getInstance().getContext();
        PushMessageUtils.PushStatus r2 = PushMessageUtils.PushStatus.EV_ONCE_LOAD_NETWORK_AD;
        LoadFirstNetworkAd r1 = new LoadFirstNetworkAd(r0, r2.getValue());
        r1.setCreateTime(this.startLoadAdTime);
        long r3 = RequestUtils.getInstance().countRuntime(r1.getCreateTime());
        r1.setLuid(this.mAdUnitId);
        r1.setAsu(r7);
        r1.setLt(r3 + "");
        r1.setRequestId(this.requestId);
        r1.setApid(Util.parseToInteger(r9));
        r1.setAs(r8);
        r1.setPID(r7);
        r1.setAdsource(r9);
        if (TextUtils.isEmpty(this.uva_ecpm_range) == true) goto L8;
        r1.setUva_ecpm_range(this.uva_ecpm_range);
    L8:
        TPPushCenter.getInstance().saveEvent(r1);
        SimplifyEvent r4 = new SimplifyEvent(r2.getValue());
        r4.setLuid(this.mAdUnitId);
        r4.setAsu(r7);
        r4.setLt(r3 + "");
        r4.setApid(r9);
        r4.setAs(r8);
        r4.setRequestId(this.requestId);
        if (TextUtils.isEmpty(this.uva_ecpm_range) == true) goto L11;
        r4.setUva_ecpm_range(this.uva_ecpm_range);
    L11:
        TPPushCenter.getInstance().saveEvent(r4);
        GlobalTradPlus.getInstance().setAdUnitFirstLoadTrace(this.requestId);
    }

    public void loadStart(int r7) {
        SendMessageUtil.getInstance().sendLoadAdStart(GlobalTradPlus.getInstance().getContext(), this.mAdUnitId, this.requestId, r7, this.uva_ecpm_range);
        CustomLogUtils.getInstance().log(CustomLogUtils.TradPlusLog.LOAD_START, this.mAdUnitId);
        this.startLoadAdTime = System.currentTimeMillis();
        LoadAdListener r8 = this.mLoadListener;
        if (r8 == null) goto L6;
        r8.onAdStartLoad();
        return;
    }

    public void onAdPause(TPBaseAdapter r2) {
        LoadAdListener r0 = this.mLoadListener;
        if (r0 == null) goto L6;
        r0.onAdPause(r2);
        return;
    }

    public void onAdProgress(TPBaseAdapter r2, float r3, double r4) {
        LoadAdListener r0 = this.mLoadListener;
        if (r0 == null) goto L6;
        r0.onAdProgress(r2, r3, r4);
        return;
    }

    public void onAdResume(TPBaseAdapter r2) {
        LoadAdListener r0 = this.mLoadListener;
        if (r0 == null) goto L6;
        r0.onAdResume(r2);
        return;
    }

    public void onAdSkiped(TPBaseAdapter r2) {
        LoadAdListener r0 = this.mLoadListener;
        if (r0 == null) goto L6;
        r0.onAdSkiped(r2);
        return;
    }

    public void onAdTapped(TPBaseAdapter r2) {
        LoadAdListener r0 = this.mLoadListener;
        if (r0 == null) goto L6;
        r0.onAdTapped(r2);
        return;
    }

    public void onAdVideoEnd(TPBaseAdapter r2, String r3, boolean r4) {
        if (this.mLoadListener == null) goto L11;
        if (r2 == null) goto L6;
        r2.setShowSceneId(r3);
    L6:
        LoadAdListener r5 = this.mLoadListener;
        if (r4 == false) goto L9;
        r5.onAdAgainVideoEnd(r2);
        return;
    L9:
        r5.onAdVideoEnd(r2);
        return;
    }

    public void onAdVideoStart(TPBaseAdapter r2, String r3, boolean r4) {
        if (this.mLoadListener == null) goto L11;
        if (r2 == null) goto L6;
        r2.setShowSceneId(r3);
    L6:
        LoadAdListener r5 = this.mLoadListener;
        if (r4 == false) goto L9;
        r5.onAdAgainVideoStart(r2);
        return;
    L9:
        r5.onAdVideoStart(r2);
        return;
    }

    public void onClickSkip(TPBaseAdapter r2) {
        LoadAdListener r0 = this.mLoadListener;
        if (r0 == null) goto L6;
        r0.onClickSkip(r2);
        return;
    }

    public void onCountDown(TPBaseAdapter r2, int r3) {
        LoadAdListener r0 = this.mLoadListener;
        if (r0 == null) goto L6;
        r0.onCountDown(r2, r3);
        return;
    }

    public void onDownloadFail(TPBaseAdapter r9, long r10, long r12, String r14, String r15) {
        LoadAdListener r0 = this.mLoadListener;
        if (r0 == null) goto L6;
        r0.onDownloadFail(r9, r10, r12, r14, r15);
        return;
    }

    public void onDownloadFinish(TPBaseAdapter r9, long r10, long r12, String r14, String r15) {
        LoadAdListener r0 = this.mLoadListener;
        if (r0 == null) goto L6;
        r0.onDownloadFinish(r9, r10, r12, r14, r15);
        return;
    }

    public void onDownloadPause(TPBaseAdapter r9, long r10, long r12, String r14, String r15) {
        LoadAdListener r0 = this.mLoadListener;
        if (r0 == null) goto L6;
        r0.onDownloadPause(r9, r10, r12, r14, r15);
        return;
    }

    public void onDownloadStart(TPBaseAdapter r9, long r10, long r12, String r14, String r15) {
        LoadAdListener r0 = this.mLoadListener;
        if (r0 == null) goto L6;
        r0.onDownloadStart(r9, r10, r12, r14, r15);
        return;
    }

    public void onDownloadUpdate(TPBaseAdapter r11, long r12, long r14, String r16, String r17, int r18) {
        LoadAdListener r1 = this.mLoadListener;
        if (r1 == null) goto L6;
        r1.onDownloadUpdate(r11, r12, r14, r16, r17, r18);
        return;
    }

    public void onInstalled(TPBaseAdapter r9, long r10, long r12, String r14, String r15) {
        LoadAdListener r0 = this.mLoadListener;
        if (r0 == null) goto L6;
        r0.onInstalled(r9, r10, r12, r14, r15);
        return;
    }

    public void onShowSkip(TPBaseAdapter r2) {
        LoadAdListener r0 = this.mLoadListener;
        if (r0 == null) goto L6;
        r0.onShowSkip(r2);
        return;
    }

    public void refreshListener(LoadAdListener r1) {
        this.mLoadListener = r1;
    }

    public void reloadEvent(String r4) {
        AllLoadNetworkRequest r1 = new AllLoadNetworkRequest(GlobalTradPlus.getInstance().getContext(), PushMessageUtils.PushStatus.EV_RELOAD.getValue());
        r1.setLuid(this.mAdUnitId);
        r1.setEc(r4);
        r1.setCf("1");
        String r5 = this.allLoadUUID;
        if (r5 == null) goto L5;
        r1.setSuuid(r5);
    L6:
        TPPushCenter.getInstance().saveEvent(r1);
        return;
    L5:
        this.allLoadUUID = r1.getSuuid();
        goto L6
    }

    void reward(TPBaseAdapter r8, String r9) {
        reward(r8, r9, null, -1, null, false);
    }

    void reward(TPBaseAdapter r2, String r3, String r4, int r5, Map<String, Object> r6, boolean r7) {
        if (this.mLoadListener == null) goto L19;
        if (r2 == null) goto L6;
        r2.setShowSceneId(r3);
    L6:
        if (r6 != null) goto L15;
        LoadAdListener r8 = this.mLoadListener;
        if (r4 != null) goto L12;
        if (r7 == false) goto L11;
        r8.onPlayAgainReward(r2);
        goto L19
    L11:
        r8.onReward(r2);
        goto L19
    L12:
        if (r7 == false) goto L14;
        r8.onPlayAgainReward(r2, r4, r5);
        goto L19
    L14:
        r8.onReward(r2, r4, r5);
        goto L19
    L15:
        LoadAdListener r9 = this.mLoadListener;
        if (r7 == false) goto L18;
        r9.onPlayAgainReward(r2, r6);
        goto L19
    L18:
        r9.onReward(r2, r6);
    L19:
        if (r2 != null) goto L21;
        ConfigResponse.WaterfallBean r10 = null;
    L22:
        String r11 = "";
        if (r10 == null) goto L28;
        String r12 = r10.getId();
        String r13 = r10.getAdsource_placement_id();
        if (r10.getConfigBean() == null) goto L27;
        r11 = NetworkSourceManager.getNetworkPlacementId(r10);
    L27:
        String.valueOf(r10.getEcpm());
        String r14 = r11;
        r11 = r13;
    L29:
        RewardRequest r15 = new RewardRequest(GlobalTradPlus.getInstance().getContext(), PushMessageUtils.PushStatus.EV_ADVIDEO_REWARD.getValue());
        r15.setLuid(this.mAdUnitId);
        r15.setEc("1");
        r15.setRequestId(this.requestId);
        r15.setAs(r12);
        r15.setPID(r14);
        r15.setAdsource(r11);
        r15.setAsu(r14);
        r15.setApid(Util.parseToInteger(r11));
        if (TextUtils.isEmpty(this.uva_ecpm_range) == true) goto L32;
        r15.setUva_ecpm_range(this.uva_ecpm_range);
    L32:
        TPPushCenter.getInstance().saveEvent(r15);
        return;
    L28:
        r14 = "";
        r12 = r14;
        goto L29
    L21:
        r10 = r2.getWaterfallBean();
        goto L22
    }

    void reward(TPBaseAdapter r8, String r9, Map<String, Object> r10) {
        reward(r8, r9, null, -1, r10, false);
    }

    void reward(TPBaseAdapter r8, String r9, Map<String, Object> r10, boolean r11) {
        reward(r8, r9, null, -1, r10, r11);
    }

    void reward(TPBaseAdapter r8, String r9, boolean r10) {
        reward(r8, r9, null, -1, null, r10);
    }

    public void rewardSkip(TPBaseAdapter r1) {
    }

    public void sendDisPlayNotification(ConfigResponse.WaterfallBean r7, String r8) {
        Context r0 = GlobalTradPlus.getInstance().getContext();
        String r1 = "";
        if (r7 == null) goto L7;
        String r2 = r7.getId();
        String r3 = r7.getAdsource_placement_id();
        if (r7.getConfigBean() == null) goto L8;
        r1 = NetworkSourceManager.getNetworkPlacementId(r7);
    L8:
        EventBiddingNotification r4 = new EventBiddingNotification(r0, PushMessageUtils.PushStatus.BIDDING_IMP_AD.getValue());
        r4.setLuid(this.mAdUnitId);
        r4.setAdsource(r3);
        r4.setApid(Integer.parseInt(r3));
        r4.setPID(r1);
        r4.setEc(r8);
        r4.setAs(r2);
        r4.setAsu(r1);
        r4.setRequestid(this.requestId);
        if (TextUtils.isEmpty(this.uva_ecpm_range) == true) goto L11;
        r4.setUva_ecpm_range(this.uva_ecpm_range);
    L11:
        TPPushCenter.getInstance().saveEvent(r4);
        r7.setPayLoadInfo(null);
        return;
    L7:
        r2 = "";
        r3 = r2;
        goto L8
    }

    public void sendLossNotification(ConfigResponse.WaterfallBean r6, String r7, String r8) {
        Context r0 = GlobalTradPlus.getInstance().getContext();
        String r1 = "";
        if (r6 == null) goto L7;
        String r2 = r6.getId();
        String r3 = r6.getAdsource_placement_id();
        if (r6.getConfigBean() == null) goto L8;
        r1 = NetworkSourceManager.getNetworkPlacementId(r6);
    L8:
        EventBiddingNotification r9 = new EventBiddingNotification(r0, PushMessageUtils.PushStatus.BIDDING_LOSS_AD.getValue());
        r9.setLuid(this.mAdUnitId);
        r9.setLc(r8);
        r9.setAdsource(r3);
        r9.setApid(Util.parseToInteger(r3));
        r9.setPID(r1);
        r9.setEc(r7);
        r9.setAs(r2);
        r9.setRequestid(this.requestId);
        r9.setAsu(r1);
        r9.setEc(r7);
        if (TextUtils.isEmpty(this.uva_ecpm_range) == true) goto L11;
        r9.setUva_ecpm_range(this.uva_ecpm_range);
    L11:
        TPPushCenter.getInstance().saveEvent(r9);
        return;
    L7:
        r2 = "";
        r3 = r2;
        goto L8
    }

    public void sendWinNotification(ConfigResponse.WaterfallBean r6, String r7) {
        Context r0 = GlobalTradPlus.getInstance().getContext();
        String r1 = "";
        if (r6 == null) goto L7;
        String r2 = r6.getId();
        String r3 = r6.getAdsource_placement_id();
        if (r6.getConfigBean() == null) goto L8;
        r1 = NetworkSourceManager.getNetworkPlacementId(r6);
    L8:
        EventBiddingNotification r8 = new EventBiddingNotification(r0, PushMessageUtils.PushStatus.BIDDING_WIN_AD.getValue());
        r8.setLuid(this.mAdUnitId);
        r8.setAdsource(r3);
        r8.setApid(Integer.parseInt(r3));
        r8.setPID(r1);
        r8.setRequestid(this.requestId);
        r8.setEc(r7);
        r8.setLc("0");
        r8.setAs(r2);
        r8.setAsu(r1);
        r8.setEc(r7);
        if (TextUtils.isEmpty(this.uva_ecpm_range) == true) goto L11;
        r8.setUva_ecpm_range(this.uva_ecpm_range);
    L11:
        TPPushCenter.getInstance().saveEvent(r8);
        return;
    L7:
        r2 = "";
        r3 = r2;
        goto L8
    }

    public void setUva_ecpm_range(String r1) {
        this.uva_ecpm_range = r1;
    }

    public void showAdEnd(AdCache r2, String r3, String r4) {
        showAdEnd(r2, r3, r4, "");
    }

    public void showAdEnd(AdCache r17, String r18, String r19, String r20) {
        Context r4 = GlobalTradPlus.getInstance().getContext();
        ConfigResponse.WaterfallBean r5 = null;
        if (r17 != null) goto L5;
        TPBaseAdapter r6 = null;
    L6:
        if (r6 == null) goto L10;
        r5 = r6.getWaterfallBean();
    L10:
        if (r5 == null) goto L15;
        String r8 = r5.getId();
        String r9 = r5.getAdsource_placement_id();
        if (r5.getConfigBean() == null) goto L14;
        String r7 = NetworkSourceManager.getNetworkPlacementId(r5);
    L16:
        double r10 = getEcpmByTPBaseAdapter(r6);
        double r12 = getEcpmCnyByTPBaseAdapter(r6);
        PushMessageUtils.PushStatus r15 = PushMessageUtils.PushStatus.EV_SHOW_AD;
        TPBaseAdapter r110 = r6;
        ShowRequest r14 = new ShowRequest(r4, r15.getValue());
        r14.setAs(r8);
        r14.setPID(r7);
        if (TextUtils.isEmpty(r18) == true) goto L20;
        r14.setScid(r18);
    L20:
        if (TextUtils.isEmpty(r20) == true) goto L22;
        r14.setEmsg(r20);
    L22:
        r14.setEc(r19);
        r14.setLuid(this.mAdUnitId);
        r14.setAdsource(r9);
        r14.setRequestId(this.requestId);
        r14.setAsu(r7);
        r14.setEcpm(r10 + "");
        r14.setEcpmCny(r12 + "");
        r14.setApid(Util.parseToInteger(r9));
        if (TextUtils.isEmpty(this.uva_ecpm_range) == true) goto L25;
        r14.setUva_ecpm_range(this.uva_ecpm_range);
    L25:
        TPPushCenter.getInstance().saveEvent(r14);
        SimplifyEvent r11 = new SimplifyEvent(r15.getValue());
        r11.setAs(r8);
        if (TextUtils.isEmpty(r18) == true) goto L28;
        r11.setScid(r18);
    L28:
        r11.setEc(r19);
        r11.setLuid(this.mAdUnitId);
        r11.setAsu(r7);
        r11.setEcpm(r10 + "");
        r11.setEcpm_cny(r12 + "");
        r11.setApid(r9);
        r11.setRequestId(this.requestId);
        if (TextUtils.isEmpty(this.uva_ecpm_range) == true) goto L31;
        r11.setUva_ecpm_range(this.uva_ecpm_range);
    L31:
        TPPushCenter.getInstance().saveEvent(r11);
        this.isSaveClickEvent = false;
        this.isSaveAgainClickEvent = false;
        if ("1".equals(r19) == false) goto L35;
        return;
    L35:
        if (TextUtils.isEmpty(r20) == false) goto L40;
        LoadAdListener r1 = this.mLoadListener;
        if (r1 == null) goto L44;
        r1.onAdVideoError(r19, r110, new TPAdError(r19).getErrorMsg());
        return;
    L44:
        return;
    L40:
        LoadAdListener r2 = this.mLoadListener;
        if (r2 == null) goto L45;
        r2.onAdVideoError(r19, r110, r20);
        return;
    L45:
        return;
    L14:
        r7 = "";
        goto L16
    L15:
        r7 = "";
        r8 = r7;
        r9 = r8;
        goto L16
    L5:
        r6 = r17.getAdapter();
        goto L6
    }

    public void showAdStart(AdCache r7, String r8) {
        Context r0 = GlobalTradPlus.getInstance().getContext();
        ConfigResponse.WaterfallBean r1 = null;
        if (r7 != null) goto L5;
        TPBaseAdapter r9 = null;
    L6:
        if (r9 == null) goto L9;
        r1 = r9.getWaterfallBean();
    L9:
        String r10 = "";
        if (r1 == null) goto L15;
        String r2 = r1.getId();
        String r3 = r1.getAdsource_placement_id();
        if (r1.getConfigBean() == null) goto L14;
        r10 = NetworkSourceManager.getNetworkPlacementId(r1);
    L14:
        String r4 = r10;
        r10 = r3;
    L16:
        PushMessageUtils.PushStatus r5 = PushMessageUtils.PushStatus.EV_SHOW_AD_START;
        ShowStartRequest r6 = new ShowStartRequest(r0, r5.getValue());
        r6.setAs(r2);
        r6.setLuid(this.mAdUnitId);
        r6.setAdsource(r10);
        r6.setPID(r4);
        r6.setAsu(r4);
        r6.setApid(Util.parseToInteger(r10));
        r6.setRequestId(this.requestId);
        if (TextUtils.isEmpty(this.uva_ecpm_range) == true) goto L20;
        r6.setUva_ecpm_range(this.uva_ecpm_range);
    L20:
        if (TextUtils.isEmpty(r8) == true) goto L22;
        r6.setScid(r8);
    L22:
        TPPushCenter.getInstance().saveEvent(r6);
        SimplifyEvent r11 = new SimplifyEvent(r5.getValue());
        r11.setAs(r2);
        r11.setLuid(this.mAdUnitId);
        r11.setAsu(r4);
        r11.setApid(r10);
        r11.setRequestId(this.requestId);
        if (TextUtils.isEmpty(this.uva_ecpm_range) == true) goto L26;
        r11.setUva_ecpm_range(this.uva_ecpm_range);
    L26:
        if (TextUtils.isEmpty(r8) == true) goto L28;
        r11.setScid(r8);
    L28:
        TPPushCenter.getInstance().saveEvent(r11);
        return;
    L15:
        r4 = "";
        r2 = r4;
        goto L16
    L5:
        r9 = r7.getAdapter();
        goto L6
    }

    void splashAdTick(long r1) {
    }

    public void startBiddingEvent(ConfigResponse.WaterfallBean r10) {
        Context r0 = GlobalTradPlus.getInstance().getContext();
        String r1 = "";
        if (r10 == null) goto L8;
        String r2 = r10.getId();
        String r3 = r10.getName();
        String r4 = r10.getAdsource_placement_id();
        if (r10.getConfigBean() == null) goto L7;
        r1 = NetworkSourceManager.getNetworkPlacementId(r10);
    L7:
        String r5 = r1;
        r1 = r2;
    L9:
        PushMessageUtils.PushStatus r6 = PushMessageUtils.PushStatus.BIDDING_LOAD_START_AD;
        BiddingStartRequest r7 = new BiddingStartRequest(r0, r6.getValue());
        r7.setAsu(r5);
        r7.setLuid(this.mAdUnitId);
        r7.setBi(r4);
        r7.setApid(Util.parseToInteger(r4));
        r7.setAdsource(r4);
        r7.setPID(r5);
        r7.setRequestId(this.requestId);
        r7.setAs(r1);
        if (TextUtils.isEmpty(this.uva_ecpm_range) == true) goto L12;
        r7.setUva_ecpm_range(this.uva_ecpm_range);
    L12:
        TPPushCenter.getInstance().saveEvent(r7);
        SimplifyEvent r8 = new SimplifyEvent(r6.getValue());
        r8.setAsu(r5);
        r8.setLuid(this.mAdUnitId);
        r8.setApid(r4);
        r8.setAs(r1);
        r8.setRequestId(this.requestId);
        if (TextUtils.isEmpty(this.uva_ecpm_range) == true) goto L15;
        r8.setUva_ecpm_range(this.uva_ecpm_range);
    L15:
        TPPushCenter.getInstance().saveEvent(r8);
        CustomLogUtils.getInstance().log(CustomLogUtils.TradPlusLog.BIDDING_START_ACTION, r3);
        LoadAdListener r9 = this.mLoadListener;
        if (r9 == null) goto L19;
        r9.onBiddingStart(r10, this.requestId);
        return;
    L19:
        return;
    L8:
        r5 = "";
        r3 = r5;
        r4 = r3;
        goto L9
    }

    public void videoEnd(TPBaseAdapter r13, String r14) {
        if (this.mLoadListener == null) goto L8;
        if (r13 == null) goto L6;
        r13.setShowSceneId(r14);
    L6:
        this.mLoadListener.onAdClosed(r13);
    L8:
        if (r13 == null) goto L10;
        r13.setShowEndTime();
        long r3 = r13.getShowStartTime();
        ConfigResponse.WaterfallBean r5 = r13.getWaterfallBean();
    L12:
        if (r5 == null) goto L18;
        r5.setPayLoadInfo(null);
        String r2 = r5.getId();
        String r7 = r5.getName();
        String r8 = r5.getAdsource_placement_id();
        if (r5.getConfigBean() == null) goto L16;
        String r9 = NetworkSourceManager.getNetworkPlacementId(r5);
    L17:
        String.valueOf(r5.getEcpm());
    L19:
        VideoCloseRequest r10 = new VideoCloseRequest(GlobalTradPlus.getInstance().getContext(), PushMessageUtils.PushStatus.EV_AD_VIDEO_CLOSE.getValue());
        r10.setLuid(this.mAdUnitId);
        r10.setScid(r14);
        if (r3 != 0) goto L22;
        videoShowError(r13, r14, "14");
    L22:
        r10.setCreateTime(r3);
        r10.setIc("2");
        long r15 = RequestUtils.getInstance().countRuntime(r10.getCreateTime());
        r10.setTt(r15 + "");
        r10.setPt(r15 + "");
        r10.setPr("1.0");
        r10.setRequestId(this.requestId);
        r10.setAs(r2);
        r10.setPID(r9);
        r10.setAdsource(r8);
        r10.setAsu(r9);
        r10.setApid(Util.parseToInteger(r8));
        if (TextUtils.isEmpty(this.uva_ecpm_range) == true) goto L25;
        r10.setUva_ecpm_range(this.uva_ecpm_range);
    L25:
        TPPushCenter.getInstance().saveEvent(r10);
        CustomLogUtils.getInstance().log(CustomLogUtils.TradPlusLog.CLOSED_NETWORK, r7 + " " + this.mAdUnitId);
        return;
    L16:
        r9 = "";
        goto L17
    L18:
        r2 = "";
        r7 = r2;
        r8 = r7;
        r9 = r8;
        goto L19
    L10:
        r3 = 0;
        r5 = null;
        goto L12
    }

    void videoError(TPBaseAdapter r1, String r2, String r3, String r4) {
        videoShowError(r1, r2, r4);
        LoadAdListener r5 = this.mLoadListener;
        if (r5 == null) goto L6;
        r5.onAdVideoError(r3, r1, r4);
        return;
    }

    void videoProgress() {
    }

    public void videoShowError(TPBaseAdapter r9, String r10, String r11) {
        if (r9 != null) goto L4;
        ConfigResponse.WaterfallBean r12 = null;
    L5:
        String r0 = "";
        if (r12 == null) goto L11;
        String r1 = r12.getId();
        String r2 = r12.getName();
        String r3 = r12.getAdsource_placement_id();
        if (r12.getConfigBean() == null) goto L10;
        r0 = NetworkSourceManager.getNetworkPlacementId(r12);
    L10:
        String r4 = String.valueOf(r12.getEcpm());
        String r13 = r0;
        r0 = r3;
        String r5 = r2;
        String r6 = r1;
    L12:
        VideoRequest r7 = new VideoRequest(GlobalTradPlus.getInstance().getContext(), PushMessageUtils.PushStatus.EV_AD_VIDEO_SHOW_ERROR.getValue());
        r7.setLuid(this.mAdUnitId);
        r7.setAs(r6);
        r7.setEc("14");
        r7.setEcpm(r4);
        r7.setPID(r13);
        r7.setAdsource(r0);
        r7.setRequestId(this.requestId);
        r7.setAsu(r13);
        r7.setApid(Util.parseToInteger(r0));
        if (TextUtils.isEmpty(this.uva_ecpm_range) == true) goto L16;
        r7.setUva_ecpm_range(this.uva_ecpm_range);
    L16:
        if (TextUtils.isEmpty(r10) == true) goto L19;
        r7.setScid(r10);
    L19:
        if (TextUtils.isEmpty(r11) == true) goto L21;
        r7.setEmsg(r11);
    L21:
        TPPushCenter.getInstance().saveEvent(r7);
        CustomLogUtils.getInstance().log(CustomLogUtils.TradPlusLog.SHOW_ERROR, r5 + " " + this.mAdUnitId);
        return;
    L11:
        r13 = "";
        r4 = r13;
        r6 = r4;
        r5 = r6;
        goto L12
    L4:
        r12 = r9.getWaterfallBean();
        goto L5
    }

    void zoomOutEnd(TPBaseAdapter r2) {
        LoadAdListener r0 = this.mLoadListener;
        if (r0 == null) goto L6;
        r0.onZoomOutEnd(r2);
        return;
    }

    void zoomOutStart(TPBaseAdapter r2) {
        LoadAdListener r0 = this.mLoadListener;
        if (r0 == null) goto L6;
        r0.onZoomOutStart(r2);
        return;
    }
}
