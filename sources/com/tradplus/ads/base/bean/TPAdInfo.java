package com.tradplus.ads.base.bean;

import android.text.TextUtils;
import com.tradplus.ads.base.adapter.TPBaseAdapter;
import com.tradplus.ads.base.adapter.banner.TPBannerAdapter;
import com.tradplus.ads.base.common.TPDataManager;
import com.tradplus.ads.base.config.ConfigLoadManager;
import com.tradplus.ads.base.config.response.BiddingResponse;
import com.tradplus.ads.base.network.response.ConfigResponse;
import com.tradplus.ads.base.util.SegmentUtils;
import com.tradplus.ads.common.serialization.JSON;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class TPAdInfo {
    public String adNetworkId;
    public String adSourceId;
    public String adSourceName;
    public String adSourcePlacementId;

    @Deprecated
    public String adUnitId;
    public int adViewHeight;
    public int adViewWidth;

    @Deprecated
    public int amount;
    public int bannerH;
    public int bannerW;
    public String bucketId;
    public String channel;
    public ConfigResponse.WaterfallBean.ConfigBean configBean;
    public String configString;

    @Deprecated
    public String currencyName;
    public Map<String, Object> customShowData;
    public String ecpm;

    @Deprecated
    public String ecpmExact;

    @Deprecated
    public String ecpmExactCny;
    public String ecpmLevel;
    public String ecpmPrecision;
    public String ecpmcny;
    public String format;
    public int height;
    public Map<String, Object> impPaidData;
    public String impressionId;
    public boolean isBiddingNetwork;
    public boolean isBottom;

    @Deprecated
    public int isNative;
    public int is_exclusive;
    public String isoCode;
    public long loadTime;

    @Deprecated
    public String networkType;
    public int placementAdType;
    public String requestId;
    public String rewardName;
    public int rewardNumber;
    public Map<String, Object> rewardVerifyMap;
    public String sceneId;
    public String segmentId;
    public String subChannel;
    public String tpAdUnitId;
    public int video_protocol;
    public int waterfallIndex;
    public int width;

    public TPAdInfo(String r6, TPBaseAdapter r7) {
        this.waterfallIndex = -1;
        if (r7 != null) goto L5;
        return;
    L5:
        this.customShowData = r7.getCustomShowData();
        this.impPaidData = r7.getImpPaidMap();
        init(r6);
        ConfigResponse.WaterfallBean r0 = r7.getWaterfallBean();
        if (r0 != null) goto L8;
        return;
    L8:
        this.rewardVerifyMap = new HashMap();
        this.adSourceName = r7.getNetworkName();
        this.adSourceId = r7.getPlacementId();
        this.ecpmcny = "" + r0.getEcpm_cny();
        this.ecpm = "" + r0.getEcpm();
        this.ecpmLevel = "" + r0.getEcpmLevel();
        this.ecpmPrecision = r0.getEcpmPrecision();
        this.adSourcePlacementId = r0.getAdsource_placement_id();
        this.isNative = r0.getIs_native();
        this.placementAdType = r0.getPlacement_ad_type();
        this.isBottom = r0.isBottomWaterfall();
        ConfigResponse.WaterfallBean.AdSizeInfoBean r1 = r0.getAd_size_info();
        if (r1 == null) goto L11;
        this.bannerW = r1.getX();
        this.bannerH = r1.getY();
    L11:
        this.requestId = r7.getRequestId();
        this.impressionId = r7.getRequestId() + this.adSourcePlacementId;
        String r2 = r7.getPayLoadStr();
        if (TextUtils.isEmpty(r2) == false) goto L26;
    L18:
        setExactByTPBaseAdapter(r7);
        this.adNetworkId = r0.getId();
        this.loadTime = r7.getLoadEndTime() - r7.getLoadStartTime();
        this.isoCode = TPDataManager.getInstance().getIsoCountryCode();
        this.height = r7.getWaterfallBean().getAd_size_info().getY();
        this.width = r7.getWaterfallBean().getAd_size_info().getX();
        if (r0.getNew_sort_type() != 9) goto L21;
        boolean r3 = true;
    L22:
        this.isBiddingNetwork = r3;
        this.waterfallIndex = r7.getWaterFallIndex();
        this.configBean = r0.getConfigBean();
        this.configString = r0.getConfig();
        this.sceneId = r7.getShowSceneId();
        getNetWorkTypeAndBkId(r6);
        getNetWorkFormat(r6);
        if ((r7 instanceof TPBannerAdapter) == false) goto L28;
        TPBannerAdapter r8 = (TPBannerAdapter) r7;
        this.adViewHeight = r8.getmAdViewHeight();
        this.adViewWidth = r8.getmAdViewWidth();
        return;
    L28:
        return;
    L21:
        r3 = false;
        goto L22
    L26:
        BiddingResponse.PayLoadInfo r4 = (BiddingResponse.PayLoadInfo) JSON.parseObject(r2, BiddingResponse.PayLoadInfo.class);     // Catch: Throwable -> L17
        if (r4 == null) goto L18;
        this.is_exclusive = r4.getIs_exclusive();     // Catch: Throwable -> L17
        goto L18
    }

    public TPAdInfo(String r8, ConfigResponse.WaterfallBean r9, long r10, String r12) {
        this(r8, r9, r10, r12, false);
    }

    public TPAdInfo(String r5, ConfigResponse.WaterfallBean r6, long r7, String r9, boolean r10) {
        this.waterfallIndex = -1;
        if (r6 != null) goto L5;
        return;
    L5:
        init(r5);
        this.rewardVerifyMap = new HashMap();
        this.adSourceName = r6.getName();
        this.adSourceId = r6.getConfigBean().getPlacementId();
        this.ecpmcny = "" + r6.getEcpm_cny();
        this.ecpm = "" + r6.getEcpm();
        this.ecpmLevel = "" + r6.getEcpmLevel();
        this.ecpmPrecision = r6.getEcpmPrecision();
        this.adSourcePlacementId = r6.getAdsource_placement_id();
        this.isNative = r6.getIs_native();
        this.placementAdType = r6.getPlacement_ad_type();
        this.requestId = r9;
        this.impressionId = r9 + this.adSourcePlacementId;
        ConfigResponse.WaterfallBean.AdSizeInfoBean r11 = r6.getAd_size_info();
        if (r11 == null) goto L8;
        this.bannerW = r11.getX();
        this.bannerH = r11.getY();
    L8:
        this.isBottom = r6.isBottomWaterfall();
        BiddingResponse.PayLoadInfo r12 = r6.getPayLoadInfo();
        if (r12 == null) goto L11;
        this.is_exclusive = r12.getIs_exclusive();
    L11:
        this.video_protocol = r6.getVideo_protocol();
        String r13 = r6.getId();
        this.adNetworkId = r13;
        if (TextUtils.isEmpty(r13) == false) goto L14;
    L16:
        this.loadTime = System.currentTimeMillis() - r7;
        this.isoCode = TPDataManager.getInstance().getIsoCountryCode();
        this.height = r6.getAd_size_info().getY();
        this.width = r6.getAd_size_info().getX();
        if (r6.getNew_sort_type() != 9) goto L19;
        boolean r8 = true;
    L20:
        this.isBiddingNetwork = r8;
        this.configBean = r6.getConfigBean();
        this.configString = r6.getConfig();
        getNetWorkTypeAndBkId(r5);
        getNetWorkFormat(r5);
        return;
    L19:
        r8 = false;
        goto L20
    L14:
        if ("2".equals(this.adNetworkId) == true) goto L16;
        setExactByConfigBean(r6, r10);
        goto L16
    }

    private void getNetWorkFormat(String r3) {
        ConfigResponse r4 = ConfigLoadManager.getInstance().getLocalConfigResponse(r3);
        if (r4 != null) goto L6;
        this.format = "unknown";
        return;
    L6:
        int r0 = r4.getSecType();
        if (r0 <= 1) goto L19;
        if (r0 != 2) goto L11;
        String r5 = "native-banner";
    L22:
        this.format = r5;
        return;
    L11:
        if (r0 != 3) goto L13;
        r5 = "native-draw";
        goto L22
    L13:
        if (r0 != 4) goto L24;
        r5 = "native-splash";
        goto L22
    L24:
        return;
    L19:
        if (TextUtils.equals("interstitial-video", r4.getAdType()) == false) goto L21;
        r5 = "rewarded-video";
        goto L22
    L21:
        r5 = r4.getAdType();
        goto L22
    }

    private void getNetWorkTypeAndBkId(String r3) {
        ConfigResponse r4 = ConfigLoadManager.getInstance().getLocalConfigResponse(r3);
        if (r4 != null) goto L5;
        return;
    L5:
        this.bucketId = r4.getBucket_id();
        this.segmentId = r4.getSegment_id();
        int r0 = r4.getSecType();
        if (r0 > 1) goto L8;
        String r5 = r4.getAdType();
    L18:
        this.networkType = r5;
        return;
    L8:
        if (r0 != 2) goto L10;
        r5 = "Native Banner";
        goto L18
    L10:
        if (r0 != 3) goto L12;
        r5 = "Native DrawVideo";
        goto L18
    L12:
        if (r0 != 4) goto L20;
        r5 = "Native Splash";
        goto L18
    }

    private void setExactByConfigBean(ConfigResponse.WaterfallBean r6, boolean r7) {
        if (TextUtils.isEmpty(this.ecpmPrecision) == false) goto L5;
        return;
    L5:
        if (this.ecpmPrecision.equals("exact") == false) goto L14;
        BiddingResponse.PayLoadInfo r8 = r6.getPayLoadInfo();
        if (r8 == null) goto L9;
        this.ecpmExact = "" + r8.getPrice();
        this.ecpmExactCny = "" + r8.getPrice_cny();
        this.ecpm = "" + r8.getPrice();
        this.ecpmcny = "" + r8.getPrice_cny();
    L10:
        if (r7 == true) goto L15;
        this.ecpmExact = "0";
        this.ecpmExactCny = "0";
        this.ecpm = "0";
        this.ecpmcny = "0";
        return;
    L15:
        return;
    L9:
        this.ecpmExact = "0";
        this.ecpmExactCny = "0";
        this.ecpm = "0";
        this.ecpmcny = "0";
        goto L10
    }

    private void setExactByTPBaseAdapter(TPBaseAdapter r6) {
        if (r6 != null) goto L6;
        return;
    L6:
        if (TextUtils.isEmpty(this.ecpmPrecision) == false) goto L8;
        return;
    L8:
        if (this.ecpmPrecision.equals("exact") == true) goto L10;
        return;
    L10:
        if (r6.getReadyToImpression() == false) goto L22;
        String r7 = r6.getPayLoadStr();
        if (TextUtils.isEmpty(r7) == true) goto L23;
        this.ecpm = "" + ((BiddingResponse.PayLoadInfo) JSON.parseObject(r7, BiddingResponse.PayLoadInfo.class)).getPrice();     // Catch: Exception -> L15
        this.ecpmcny = "" + ((BiddingResponse.PayLoadInfo) JSON.parseObject(r7, BiddingResponse.PayLoadInfo.class)).getPrice_cny();     // Catch: Exception -> L15
        this.ecpmExact = "" + ((BiddingResponse.PayLoadInfo) JSON.parseObject(r7, BiddingResponse.PayLoadInfo.class)).getPrice();     // Catch: Exception -> L15
        this.ecpmExactCny = "" + ((BiddingResponse.PayLoadInfo) JSON.parseObject(r7, BiddingResponse.PayLoadInfo.class)).getPrice_cny();     // Catch: Exception -> L15
        return;
    L15:
        e = move-exception;
        e.printStackTrace();
        return;
    L23:
        return;
    }

    public void init(String r4) {
        this.adUnitId = r4;
        this.tpAdUnitId = r4;
        Map<String, String> r5 = SegmentUtils.customMap;
        if (r5 == null) goto L5;
        this.channel = r5.get("channel");
        this.subChannel = SegmentUtils.customMap.get("sub_channel");
    L5:
        Map<String, String> r6 = SegmentUtils.customPlacementMap.get(this.tpAdUnitId);
        if (r6 != null) goto L8;
        return;
    L8:
        if (TextUtils.isEmpty(r6.get("channel")) == true) goto L11;
        this.channel = r6.get("channel");
    L11:
        if (TextUtils.isEmpty(r6.get("sub_channel")) == true) goto L15;
        this.subChannel = r6.get("sub_channel");
        return;
    }

    public void setRewardInfo(String r1, int r2) {
        this.currencyName = r1;
        this.rewardName = r1;
        this.amount = r2;
        this.rewardNumber = r2;
    }

    public void setRewardVerifyMap(Map<String, Object> r2) {
        if (r2 == null) goto L5;
        this.rewardVerifyMap.putAll(r2);
        return;
    }

    public String toString() {
        StringBuffer r0 = new StringBuffer();
        r0.append("----------------------\n");
        r0.append("tpAdUnitId:");
        r0.append(this.tpAdUnitId);
        r0.append("\n");
        r0.append("adSourceName:");
        r0.append(this.adSourceName);
        r0.append("\n");
        r0.append("adNetworkId:");
        r0.append(this.adNetworkId);
        r0.append("\n");
        r0.append("adSourceId:");
        r0.append(this.adSourceId);
        r0.append("\n");
        r0.append("ecpm:");
        r0.append(this.ecpm);
        r0.append("\n");
        r0.append("ecpmcny:");
        r0.append(this.ecpmcny);
        r0.append("\n");
        r0.append("ecpmExact:");
        r0.append(this.ecpmExact);
        r0.append("\n");
        r0.append("ecpmLevel:");
        r0.append(this.ecpmLevel);
        r0.append("\n");
        r0.append("ecpmPrecision:");
        r0.append(this.ecpmPrecision);
        r0.append("\n");
        r0.append("loadTime:");
        r0.append(this.loadTime);
        r0.append("\n");
        r0.append("rewardName:");
        r0.append(this.rewardName);
        r0.append("\n");
        r0.append("rewardNumber:");
        r0.append(this.rewardNumber);
        r0.append("\n");
        r0.append("isBiddingNetwork:");
        r0.append(this.isBiddingNetwork);
        r0.append("\n");
        r0.append("waterfallIndex:");
        r0.append(this.waterfallIndex);
        r0.append("\n");
        r0.append("requestId:");
        r0.append(this.requestId);
        r0.append("\n");
        r0.append("impressionId:");
        r0.append(this.impressionId);
        r0.append("\n");
        r0.append("subChannel:");
        r0.append(this.subChannel);
        r0.append("\n");
        r0.append("channel:");
        r0.append(this.channel);
        r0.append("\n");
        r0.append("iso:");
        r0.append(this.isoCode);
        r0.append("\n");
        r0.append("sceneId:");
        r0.append(this.sceneId);
        r0.append("\n");
        r0.append("configString:");
        r0.append(this.configString);
        r0.append("\n");
        r0.append("networkType:");
        r0.append(this.networkType);
        r0.append("\n");
        r0.append("bucketId:");
        r0.append(this.bucketId);
        r0.append("\n");
        r0.append("segmentId:");
        r0.append(this.segmentId);
        r0.append("\n");
        r0.append("adSourcePlacementId:");
        r0.append(this.adSourcePlacementId);
        r0.append("\n");
        r0.append("customShowData:");
        r0.append(this.customShowData);
        r0.append("\n");
        r0.append("isBottom:");
        r0.append(this.isBottom);
        r0.append("\n");
        r0.append("placementAdType:");
        r0.append(this.placementAdType);
        r0.append("\n");
        r0.append("video_protocol:");
        r0.append(this.video_protocol);
        r0.append("\n");
        r0.append("is_exclusive:");
        r0.append(this.is_exclusive);
        r0.append("\n");
        r0.append("bannerW:");
        r0.append(this.bannerW);
        r0.append("\n");
        r0.append("bannerH:");
        r0.append(this.bannerH);
        r0.append("\n");
        return r0.toString();
    }
}
