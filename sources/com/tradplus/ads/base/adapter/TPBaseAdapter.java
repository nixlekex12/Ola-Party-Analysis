package com.tradplus.ads.base.adapter;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.tradplus.ads.base.GlobalTradPlus;
import com.tradplus.ads.base.common.TPError;
import com.tradplus.ads.base.config.response.BiddingResponse;
import com.tradplus.ads.base.network.response.ConfigResponse;
import com.tradplus.ads.common.JSONHelper;
import com.tradplus.ads.common.serialization.JSON;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public abstract class TPBaseAdapter implements TPBaseBidding {
    private double c2sprice;
    private Map<String, Object> customShowData;
    private String encodec2sPrice;
    protected Map<String, Object> impPaidMap;
    private String mAdUnitId;
    private ConfigResponse.WaterfallBean mBean;
    public TPDownloadAdapterListener mDownloadListener;
    public TPLoadAdapterListener mLoadAdapterListener;
    private long mLoadEndTime;
    private long mLoadStartTime;
    private String mPayLoadStr;
    private long mShowEndTime;
    private String mShowSceneId;
    private long mShowStartTime;
    private WeakReference<Object> networkAdObject;
    private Map<String, Object> networkhashMap;
    private String requestId;
    private Map<String, Object> tempLocalParams;
    private Map<String, String> tpParams;
    private int waterFallIndex;

    public interface OnC2STokenListener {
        void onC2SBiddingFailed(String r1, String r2);

        void onC2SBiddingResult(double r1);

        void onC2SBiddingResult(Map<String, Object> r1);
    }

    public interface OnS2STokenListener {
        void onTokenResult(String r1, Map<String, Object> r2);
    }

    public TPBaseAdapter() {
        this.mLoadStartTime = 0;
        this.mLoadEndTime = 0;
        this.mShowStartTime = 0;
        this.mShowEndTime = 0;
        this.waterFallIndex = -1;
        this.c2sprice = 0.0d;
        this.impPaidMap = new HashMap();
        this.tempLocalParams = new HashMap();
    }

    private Map<String, String> getTPParams(ConfigResponse.WaterfallBean r8) {
        HashMap r0 = new HashMap();
        if (r8.getConfigBean() == null) goto L18;
        Iterator<Map.Entry<String, String>> r1 = JSONHelper.beanToMap(r8.getConfigBean()).entrySet().iterator();
    L6:
        if (r1.hasNext() == false) goto L8;
        Map.Entry<String, String> r2 = r1.next();
        r0.put(r2.getKey(), r2.getValue());
        goto L6
    L8:
        String r3 = r8.getConfigBean().getPlacementId();
        r0.put("ad_size" + r3, String.valueOf(r8.getAd_size()));
        if (r8.getAd_size_info() == null) goto L14;
        int r4 = r8.getAd_size_info().getX();
        int r5 = r8.getAd_size_info().getY();
        if (r4 == 0) goto L14;
        if (r5 == 0) goto L14;
        r0.put("ad_size_info_x" + r3, String.valueOf(r4));
        r0.put("ad_size_info_y" + r3, String.valueOf(r5));
    L14:
        r0.put("ad_size_ratio" + r3, String.valueOf(r8.getAd_size_ratio()));
        int r6 = r8.getAd_size_ratio_info().getX();
        int r7 = r8.getAd_size_ratio_info().getY();
        if (r6 == 0) goto L18;
        if (r7 == 0) goto L18;
        r0.put("ad_size_info_x" + r3, String.valueOf(r6));
        r0.put("ad_size_info_y" + r3, String.valueOf(r7));
    L18:
        Map<String, String> r9 = r8.getConfigMap();
        if (r9 == null) goto L24;
        Iterator<Map.Entry<String, String>> r10 = r9.entrySet().iterator();
    L22:
        if (r10.hasNext() == false) goto L24;
        Map.Entry<String, String> r11 = r10.next();
        r0.put(r11.getKey(), r11.getValue());
    L24:
        r0.put("auto_play_video", String.valueOf(r8.getAuto_play_video()));
        r0.put("video_mute", String.valueOf(r8.getVideo_mute()));
        r0.put("video_max_time", String.valueOf(r8.getVideo_max_time()));
        r0.put("is_template_rendering", String.valueOf(r8.getIs_template_rendering()));
        r0.put(HiAnalyticsConstant.HaKey.BI_KEY_DIRECTION, String.valueOf(r8.getDirection()));
        r0.put("adsource_placement_id", r8.getAdsource_placement_id());
        r0.put("adsource_Id", r8.getId());
        r0.put("app_signature", r8.getConfigBean().getApp_signature());
        r0.put("full_screen_type", String.valueOf(r8.getFull_screen_video()));
        r0.put("ad_format", String.valueOf(r8.getAd_format()));
        r0.put("zoom_out", String.valueOf(r8.getZoom_out()));
        r0.put("adsource_type", String.valueOf(r8.getAdsource_type()));
        r0.put("is_closable", String.valueOf(r8.getIs_closable()));
        r0.put("skip", r8.getIs_skipable() + "");
        r0.put("countdown", r8.getCountdown_time() + "");
        r0.put("popconfirm", r8.getPopconfirm() + "");
        r0.put("click_areas", r8.getClick_areas() + "");
        r0.putAll(GlobalTradPlus.getInstance().getConfigParam(this.mAdUnitId));
        BiddingResponse.PayLoadInfo r12 = r8.getPayLoadInfo();
        if (r12 == null) goto L38;
        String r13 = r12.getAdm();
        if (r13 == null) goto L29;
        r0.put("Bidding-Payload", r13);
    L29:
        BiddingResponse.PayLoadInfo.Ext r14 = r12.getExt();
        if (r14 == null) goto L32;
        r0.put("Bidding-Price", r14.getBid_price() + "");
    L32:
        String r15 = r12.getPayload();
        if (r15 == null) goto L35;
        r0.put("ADX-Payload", r15);
    L35:
        long r16 = r12.getStartTime();
        if (r16 <= 0) goto L38;
        r0.put("ADX-Payload_Start_time", String.valueOf(r16));
    L38:
        String r17 = r8.getTPbidid();
        if (TextUtils.isEmpty(r17) == true) goto L51;
        r0.put("tp_bidid", r17);
    L51:
        Iterator<Map.Entry<String, String>> r18 = JSONHelper.beanToMap(r8).entrySet().iterator();     // Catch: Exception -> L50
    L43:
        if (r18.hasNext() == false) goto L48;
        Map.Entry<String, String> r19 = r18.next();     // Catch: Exception -> L50
        if (r0.containsKey(r19.getKey()) == true) goto L43;
        r0.put(r19.getKey(), r19.getValue());     // Catch: Exception -> L50
        goto L43
    L48:
        r0.put("name", r8.getName());     // Catch: Exception -> L50
    L49:
        return r0;
    }

    private void setParams() {
        Map<String, Object> r0 = GlobalTradPlus.getInstance().getUserLoadParam(this.mAdUnitId);
        Map<String, Object> r1 = GlobalTradPlus.getInstance().getLocalParam();
        this.tempLocalParams.putAll(r0);
        this.tempLocalParams.putAll(r1);
        this.tpParams = getTPParams(this.mBean);
    }

    public void C2SBidding(String r3, ConfigResponse.WaterfallBean r4, OnC2STokenListener r5) {
        this.mAdUnitId = r3;
        this.mBean = r4;
        HashMap r0 = new HashMap();
        Map<String, Object> r6 = GlobalTradPlus.getInstance().getUserLoadParam(r3);
        Map<String, Object> r1 = GlobalTradPlus.getInstance().getLocalParam();
        r0.putAll(r6);
        r0.putAll(r1);
        getC2SBidding(getValidContext(), r0, getTPParams(r4), r5);
    }

    public abstract void clean();

    public final String getAdSourcePid() {
        ConfigResponse.WaterfallBean r0 = this.mBean;
        if (r0 != null) goto L5;
        return null;
    L5:
        return r0.getAdsource_placement_id();
    }

    public final String getAdUnitId() {
        return this.mAdUnitId;
    }

    @Override // com.tradplus.ads.base.adapter.TPBaseBidding
    public String getBiddingNetworkInfo() {
        Map<String, Object> r0 = GlobalTradPlus.getInstance().getLocalParam();
        HashMap r1 = new HashMap();
        r1.putAll(r0);
        return getBiddingNetworkInfo(getValidContext(), getTPParams(this.mBean), r1);
    }

    public String getBiddingNetworkInfo(Context r1, Map<String, String> r2) {
        return null;
    }

    public String getBiddingNetworkInfo(Context r1, Map<String, String> r2, Map<String, Object> r3) {
        return getBiddingNetworkInfo(r1, r2);
    }

    @Override // com.tradplus.ads.base.adapter.TPBaseBidding
    public String getBiddingToken() {
        Map<String, Object> r0 = GlobalTradPlus.getInstance().getLocalParam();
        HashMap r1 = new HashMap();
        r1.putAll(r0);
        return getBiddingToken(getValidContext(), getTPParams(this.mBean), r1);
    }

    public String getBiddingToken(Context r1, Map<String, String> r2) {
        return null;
    }

    public String getBiddingToken(Context r1, Map<String, String> r2, Map<String, Object> r3) {
        return getBiddingToken(r1, r2);
    }

    public void getBiddingToken(Context r1, Map<String, String> r2, Map<String, Object> r3, OnS2STokenListener r4) {
    }

    public void getBiddingToken(OnS2STokenListener r4) {
        Map<String, Object> r0 = GlobalTradPlus.getInstance().getLocalParam();
        HashMap r1 = new HashMap();
        r1.putAll(r0);
        getBiddingToken(getValidContext(), getTPParams(this.mBean), r1, r4);
    }

    public void getC2SBidding(Context r1, Map<String, Object> r2, Map<String, String> r3, OnC2STokenListener r4) {
    }

    public double getC2sprice() {
        return this.c2sprice;
    }

    public Map<String, Object> getCustomShowData() {
        return this.customShowData;
    }

    public String getEncodec2sPrice() {
        return this.encodec2sPrice;
    }

    public Map<String, Object> getImpPaidMap() {
        return this.impPaidMap;
    }

    public final long getLoadEndTime() {
        return this.mLoadEndTime;
    }

    public final long getLoadStartTime() {
        return this.mLoadStartTime;
    }

    public final String getNetworkId() {
        ConfigResponse.WaterfallBean r0 = this.mBean;
        if (r0 != null) goto L5;
        return "";
    L5:
        return r0.getId();
    }

    public abstract String getNetworkName();

    public final Object getNetworkObjectAd() {
        WeakReference<Object> r0 = this.networkAdObject;
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.get();
    }

    public abstract String getNetworkVersion();

    public Map<String, Object> getNetworkhashMap() {
        return this.networkhashMap;
    }

    public String getPayLoadStr() {
        return this.mPayLoadStr;
    }

    public final String getPlacementId() {
        ConfigResponse.WaterfallBean r0 = this.mBean;
        if (r0 != null) goto L5;
        return null;
    L5:
        ConfigResponse.WaterfallBean.ConfigBean r1 = r0.getConfigBean();
        if (r1 != null) goto L9;
        return null;
    L9:
        return r1.getPlacementId();
    }

    public boolean getReadyToImpression() {
        return true;
    }

    public String getRequestId() {
        return this.requestId;
    }

    public final long getShowEndTime() {
        return this.mShowEndTime;
    }

    public String getShowSceneId() {
        return this.mShowSceneId;
    }

    public final long getShowStartTime() {
        return this.mShowStartTime;
    }

    public final Context getValidContext() {
        Activity r0 = GlobalTradPlus.getInstance().getActivity();
        Context r1 = GlobalTradPlus.getInstance().getContext();
        if (r0 == null) goto L5;
        return r0;
    L5:
        return r1;
    }

    public int getWaterFallIndex() {
        return this.waterFallIndex;
    }

    public final ConfigResponse.WaterfallBean getWaterfallBean() {
        return this.mBean;
    }

    public abstract void init();

    public final void initAdapter(String r1, ConfigResponse.WaterfallBean r2, int r3, TPLoadAdapterListener r4) {
        this.mAdUnitId = r1;
        this.mBean = r2;     // Catch: Exception -> L8
        if (r2.getPayLoadInfo() == null) goto L6;
        this.mPayLoadStr = JSON.toJSONString(this.mBean.getPayLoadInfo());     // Catch: Exception -> L8
    L6:
        this.mLoadAdapterListener = r4;
        this.waterFallIndex = r3;
        setParams();
        init();
    }

    public abstract boolean isReady();

    public final void loadAd() {
        if (this.mBean.getNew_sort_type() != 9) goto L15;
        if (this.mBean.getPayLoadInfo() != null) goto L15;
        if (this.c2sprice > 0.0d) goto L15;
        if (TextUtils.isEmpty(getEncodec2sPrice()) == false) goto L15;
        TPLoadAdapterListener r0 = this.mLoadAdapterListener;
        if (r0 == null) goto L18;
        r0.loadAdapterLoadFailed(new TPError("Bidding network has not payload data."));
        return;
    L18:
        return;
    L15:
        if (this.tpParams == null) goto L19;
        loadCustomAd(getValidContext(), this.tempLocalParams, this.tpParams);
        return;
    }

    public abstract void loadCustomAd(Context r1, Map<String, Object> r2, Map<String, String> r3);

    public void setC2sprice(double r1) {
        this.c2sprice = r1;
    }

    public void setCustomShowData(Map<String, Object> r1) {
        this.customShowData = r1;
    }

    public void setDownloadListener(TPDownloadAdapterListener r1) {
        this.mDownloadListener = r1;
    }

    public void setEncodec2sPrice(String r1) {
        this.encodec2sPrice = r1;
    }

    public void setImpPaidMap(Map<String, Object> r1) {
        this.impPaidMap = r1;
    }

    public final void setLoadEndTime() {
        this.mLoadEndTime = System.currentTimeMillis();
    }

    public final void setLoadStartTime() {
        this.mLoadStartTime = System.currentTimeMillis();
    }

    public void setLossNotifications(String r1, String r2) {
    }

    public void setLossNotifications(String r1, String r2, String r3) {
        setLossNotifications(r1, r3);
    }

    public void setNetworkExtObj(Object r1) {
    }

    public void setNetworkObjectAd(Object r2) {
        this.networkAdObject = new WeakReference(r2);
    }

    public void setNetworkhashMap(Map<String, Object> r1) {
        this.networkhashMap = r1;
    }

    public void setRequestId(String r1) {
        this.requestId = r1;
    }

    public final void setShowEndTime() {
        this.mShowEndTime = System.currentTimeMillis();
    }

    public void setShowSceneId(String r1) {
        this.mShowSceneId = r1;
    }

    public final void setShowStartTime() {
        this.mShowStartTime = System.currentTimeMillis();
    }

    public void showBannerAd() {
    }
}
