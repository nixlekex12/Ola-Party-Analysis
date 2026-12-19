package com.tradplus.ads.base.network;

import android.content.Context;
import android.text.TextUtils;
import com.huawei.hms.framework.common.ContainerUtils;
import com.huawei.hms.framework.common.hianalytics.HianalyticsBaseData;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.tradplus.ads.base.TradPlus;
import com.tradplus.ads.base.common.TPDataManager;
import com.tradplus.ads.base.config.UserValueGroupManager;
import com.tradplus.ads.base.util.PrivacyDataInfo;
import com.tradplus.ads.base.util.SegmentUtils;
import com.tradplus.ads.common.util.CustomLogUtils;
import com.tradplus.ads.common.util.DateAndTime;
import com.tradplus.ads.common.util.DeviceUtils;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public abstract class TPAdUrlGenerator {
    private String adid;
    protected int creative_orientation;
    protected String deviceContype;
    protected String mAdType;
    protected String mAdUnitId;
    protected String mCampaignId;
    protected Context mContext;
    protected String mKeywords;
    public Map<String, Object> mParmasMap;
    protected long resp_time;
    protected String resp_uid;

    public TPAdUrlGenerator(Context r2) {
        this.mParmasMap = new HashMap();
        this.mContext = r2;
    }

    private int mncPortionLength(String r2) {
        return Math.min(3, r2.length());
    }

    private void putBaseParams(TPDataManager r3) {
        setOsKey("1");
        setUUId(r3.getUuId());
        setTpAdId(this.adid);
        setAdvertisingId(r3.getGaidValue());
        setAdvertisingIdForJstagKey(r3.getGaidValue());
        setDeviceOiadKey(r3.getOaidValue());
        String r0 = r3.getGaidValue();
        setDeviceGaidKey(r0);
        if (TextUtils.isEmpty(r0) == false) goto L5;
        setDeviceAmazonAaid(r3.getAmazonAdId());
    L5:
        setRamKey(r3.getRam());
        setUUIdForJstagKey(r3.getUuId());
        setBrand(r3.getBrand());
        setModel(r3.getModel());
        setBundleId(r3.getAppPackageName());
        setNetworkType(r3.getNetworkClassByType());
        setScreenSize(r3.getWidthPixels(), r3.getHeightPixels());
        setAdvertisingLimited(r3.getAdvertisingLimited());
        setIsoCountryCode(r3.getIsoCountryCode());
        setDensity(r3.getDensity());
        setTimezone(DateAndTime.getTimeZoneOffsetString());
        setLanguageCode(r3.getLanguageCode());
        setOrientation(r3.getOrientationInt());
        PrivacyDataInfo r1 = PrivacyDataInfo.getInstance();
        setRomCode(r1.getOSName());
        setRomVersion(r1.getOSVersion() + "");
        setAppid(TradPlus.getAppId());
        setTPUid(r3.getTpGuid());
        setRespTime(this.resp_time);
        setRespUid(this.resp_uid);
        setDiscardConf(r3.getDiscardconf());
    }

    private void setDeviceAmazonAaid(String r2) {
        if (TextUtils.isEmpty(r2) == true) goto L6;
        addParam("fire_adid", r2);
        return;
    }

    protected void addBaseParams(TPDataManager r1, boolean r2) {
        setSdkVersion(r1.getSdkVersion());
        setAdUnitId(this.mAdUnitId);
        this.adid = r1.getTpAdId();
        putBaseParams(r1);
    }

    protected void addCPBaseParams(TPDataManager r4) {
        setAdCampaignId(this.mCampaignId);
        setCreativeOrientation(this.creative_orientation + "");
        setAdType(this.mAdType);
        setCPSdkVersion(r4.getSdkVersion());
        setUUIdForJstagKey(r4.getUuId());
        setAdvertisingIdForJstagKey(r4.getGaidValue());
        setDeviceOiadKey(r4.getOaidValue());
        String r0 = r4.getGaidValue();
        setDeviceGaidKey(r0);
        if (TextUtils.isEmpty(r0) == false) goto L5;
        setDeviceAmazonAaid(r4.getAmazonAdId());
    L5:
        setIsoCountryCode(r4.getIsoCountryCode());
        setPackageName(r4.getAppPackageName());
        setDeviceConType(r4.getDeviceCounByType() + "");
        setDeviceType(r4.getDeviceType());
        setDeviceMake(r4.getBrand());
        setDeviceModel(r4.getModel());
        setDeviceOS("1");
        setDeviceOSV(r4.getDeviceOsVersion());
        setScreenHeight(String.valueOf(DeviceUtils.getScreenHeight(this.mContext)));
        setScreenWidth(String.valueOf(DeviceUtils.getScreenWidth(this.mContext)));
        setScreenOrientation(DeviceUtils.getScreenOrientation(this.mContext));
        setTPUid(r4.getTpGuid());
        setCPAdUnitId(this.mAdUnitId);
        setAppid(TradPlus.getAppId());
    }

    protected void addCustomMapParams() {
        HashMap r0 = new HashMap();
        Map<String, String> r1 = SegmentUtils.customMap;
        if (r1 == null) goto L6;
        r0.putAll(r1);
    L6:
        if (TextUtils.isEmpty(this.mAdUnitId) == true) goto L12;
        Map<String, Map<String, String>> r2 = SegmentUtils.customPlacementMap;
        if (r2 == null) goto L12;
        Map<String, String> r3 = r2.get(this.mAdUnitId);
        if (r3 == null) goto L12;
        r0.putAll(r3);
    L12:
        Iterator r4 = r0.keySet().iterator();
    L14:
        if (r4.hasNext() == false) goto L16;
        String r5 = (String) r4.next();
        CustomLogUtils.getInstance().log(CustomLogUtils.TradPlusLog.SEGENMENT_TAG, r5 + " : " + ((String) r0.get(r5)) + ", AdUnitId:" + this.mAdUnitId);
        goto L14
    L16:
        int r6 = 0;
    L17:
        String[] r7 = SegmentUtils.fieldProtection;
        if (r6 >= r7.length) goto L23;
        if (r0.get(r7[r6]) == null) goto L22;
        r0.remove(SegmentUtils.fieldProtection[r6]);
    L22:
        r6 = r6 + 1;
        goto L17
    L23:
        Iterator r8 = r0.entrySet().iterator();
    L25:
        if (r8.hasNext() == false) goto L27;
        Map.Entry r9 = (Map.Entry) r8.next();
        addParam((String) r9.getKey(), (String) r9.getValue());
        goto L25
    }

    protected void addCustomMapParamsToOpen() {
        HashMap r0 = new HashMap();
        Map<String, String> r1 = SegmentUtils.customMap;
        if (r1 == null) goto L5;
        r0.putAll(r1);
    L5:
        int r2 = 0;
    L6:
        String[] r3 = SegmentUtils.fieldProtection;
        if (r2 >= r3.length) goto L12;
        if (r0.get(r3[r2]) == null) goto L11;
        r0.remove(SegmentUtils.fieldProtection[r2]);
    L11:
        r2 = r2 + 1;
        goto L6
    L12:
        Iterator r4 = r0.entrySet().iterator();
    L14:
        if (r4.hasNext() == false) goto L16;
        Map.Entry r5 = (Map.Entry) r4.next();
        addParam((String) r5.getKey(), (String) r5.getValue());
        goto L14
    }

    protected void addDefaultMap(TPDataManager r3) {
        addParam("app_ver", r3.getAppVersion());
        addParam("app_instime", r3.getFirstInstallTime());
        addParam("device_osv", r3.getDeviceOsVersion());
        addParam("device_type", r3.getDeviceType());
        addParam("device_make", r3.getBrand());
        addParam("device_model", r3.getModel());
        addParam("device_contype", Integer.valueOf(r3.getDeviceCounByType()));
    }

    protected void addParam(String r2, Object r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        this.mParmasMap.put(r2, r3);
    }

    protected void addPrivacyParams(TPDataManager r2) {
        setSdkVersion(r2.getSdkVersion());
        setDeviceOS("1");
        setIsoCountryCode(r2.getIsoCountryCode());
        setBundleId(r2.getAppPackageName());
        setUUIdForJstagKey(r2.getUuId());
    }

    protected void addSegmentChannel() {
        Map<String, String> r0 = SegmentUtils.customMap;
        if (r0 != null) goto L5;
    L7:
        String r1 = "";
    L9:
        if (TextUtils.isEmpty(this.mAdUnitId) == true) goto L17;
        Map<String, Map<String, String>> r2 = SegmentUtils.customPlacementMap;
        if (r2 == null) goto L17;
        Map<String, String> r3 = r2.get(this.mAdUnitId);
        if (r3 == null) goto L17;
        if (r3.containsKey("channel") == false) goto L17;
        r1 = r3.get("channel");
    L17:
        addParam("channel", r1);
        return;
    L5:
        if (r0.containsKey("channel") == false) goto L7;
        r1 = r0.get("channel");
        goto L9
    }

    protected void addUvaEcpm() {
        if (TextUtils.isEmpty(this.mAdUnitId) == true) goto L8;
        float r0 = UserValueGroupManager.getInstance(this.mAdUnitId).getUvaEcpm();
        if (TextUtils.isEmpty(r0 + "") == true) goto L9;
        addParam("uva_ecpm", Float.valueOf(r0));
        return;
    L9:
        return;
    }

    public String getParamData() {
        StringBuilder r0 = new StringBuilder();
        Map<String, Object> r1 = this.mParmasMap;     // Catch: Exception -> L20
        if (r1 == null) goto L23;
        Iterator<String> r2 = r1.keySet().iterator();     // Catch: Exception -> L20
        boolean r3 = true;
    L6:
        if (r2.hasNext() == false) goto L23;
        String r4 = r2.next();     // Catch: Exception -> L20
        if (r4 == null) goto L6;
        if (this.mParmasMap.get(r4) == null) goto L6;
        if (r3 == false) goto L14;
        r3 = false;
        String r5 = "";
    L15:
        r0.append(r5);     // Catch: Exception -> L20
        Object r6 = this.mParmasMap.get(r4);     // Catch: Exception -> L20
        if ((r6 instanceof String) == false) goto L18;
        r6 = URLEncoder.encode((String) r6, "UTF-8");     // Catch: Exception -> L20
    L18:
        r0.append(r4);     // Catch: Exception -> L20
        r0.append(ContainerUtils.KEY_VALUE_DELIMITER);     // Catch: Exception -> L20
        r0.append(r6);     // Catch: Exception -> L20
        goto L6
    L14:
        r5 = ContainerUtils.FIELD_DELIMITER;
    L23:
        return r0.toString();
    L20:
        e = move-exception;
        e.printStackTrace();
        goto L23
    }

    public Map<String, Object> getParamMap() {
        return this.mParmasMap;
    }

    protected void setAdCampaignId(String r2) {
        if (TextUtils.isEmpty(r2) == true) goto L6;
        addParam("campaign_id", r2);
        return;
    }

    protected void setAdType(String r2) {
        if (TextUtils.isEmpty(r2) == true) goto L6;
        addParam("adtype", r2);
        return;
    }

    protected void setAdUnitId(String r2) {
        if (TextUtils.isEmpty(r2) == true) goto L6;
        addParam("x", r2);
        return;
    }

    protected void setAdvertisingId(String r2) {
        if (TextUtils.isEmpty(r2) == true) goto L6;
        addParam("aaid", r2);
        return;
    }

    protected void setAdvertisingIdForJstagKey(String r2) {
        if (TextUtils.isEmpty(r2) == true) goto L6;
        addParam("ddid", r2);
        return;
    }

    protected void setAdvertisingLimited(int r2) {
        addParam("lmt", Integer.valueOf(r2));
    }

    protected void setApiVersion(String r2) {
        addParam("v", r2);
    }

    protected void setAppid(String r2) {
        if (TextUtils.isEmpty(r2) == true) goto L6;
        addParam(HiAnalyticsConstant.HaKey.BI_KEY_APPID, r2);
        return;
    }

    protected void setBrand(String r2) {
        if (TextUtils.isEmpty(r2) == true) goto L6;
        addParam("br", r2);
        return;
    }

    protected void setBundleId(String r2) {
        if (TextUtils.isEmpty(r2) == true) goto L6;
        addParam("m", r2);
        return;
    }

    protected void setCPAdUnitId(String r2) {
        if (TextUtils.isEmpty(r2) == true) goto L6;
        addParam("adunit_id", r2);
        return;
    }

    protected void setCPSdkVersion(String r2) {
        addParam(HianalyticsBaseData.SDK_VERSION, r2);
    }

    protected void setCarrierName(String r2) {
        addParam("cn", r2);
    }

    protected void setCpuKey(String r2) {
        if (TextUtils.isEmpty(r2) == true) goto L6;
        addParam("device_cpu", r2);
        return;
    }

    protected void setCreativeOrientation(String r2) {
        if (TextUtils.isEmpty(r2) == true) goto L6;
        addParam("creative_orientation", r2);
        return;
    }

    protected void setDensity(float r2) {
        addParam("sc", Float.valueOf(r2));
    }

    protected void setDeviceConType(String r2) {
        if (TextUtils.isEmpty(r2) == true) goto L6;
        addParam("device_contype", r2);
        return;
    }

    protected void setDeviceGaidKey(String r2) {
        if (TextUtils.isEmpty(r2) == true) goto L6;
        addParam("device_aaid", r2);
        return;
    }

    protected void setDeviceMake(String r2) {
        if (TextUtils.isEmpty(r2) == true) goto L6;
        addParam("device_make", r2);
        return;
    }

    protected void setDeviceModel(String r2) {
        if (TextUtils.isEmpty(r2) == true) goto L6;
        addParam("device_model", r2);
        return;
    }

    protected void setDeviceOS(String r2) {
        if (TextUtils.isEmpty(r2) == true) goto L6;
        addParam("device_os", r2);
        return;
    }

    protected void setDeviceOSV(String r2) {
        if (TextUtils.isEmpty(r2) == true) goto L6;
        addParam("device_osv", r2);
        return;
    }

    protected void setDeviceOiadKey(String r2) {
        if (TextUtils.isEmpty(r2) == true) goto L6;
        addParam("device_oaid", r2);
        return;
    }

    protected void setDeviceType(String r2) {
        if (TextUtils.isEmpty(r2) == true) goto L6;
        addParam("device_type", r2);
        return;
    }

    protected void setDiscardConf(int r2) {
        addParam("discardconf", Integer.valueOf(r2));
    }

    protected void setIsoCountryCode(String r2) {
        addParam("iso", r2);
    }

    protected void setKeywords(String r2) {
        addParam("q", r2);
    }

    protected void setLanguageCode(String r2) {
        if (TextUtils.isEmpty(r2) == true) goto L6;
        addParam("l", r2);
        return;
    }

    protected void setMccCode(String r3) {
        if (r3 != null) goto L4;
        String r4 = "";
    L5:
        addParam("mcc", r4);
        return;
    L4:
        r4 = r3.substring(0, mncPortionLength(r3));
        goto L5
    }

    protected void setMncCode(String r2) {
        if (r2 != null) goto L4;
        String r3 = "";
    L5:
        addParam("mnc", r3);
        return;
    L4:
        r3 = r2.substring(mncPortionLength(r2));
        goto L5
    }

    protected void setModel(String r2) {
        if (TextUtils.isEmpty(r2) == true) goto L6;
        addParam("dn", r2);
        return;
    }

    protected void setMraidFlag(boolean r2) {
        if (r2 == false) goto L5;
        addParam("mr", "1");
        return;
    }

    protected void setNetworkType(int r2) {
        addParam("ct", Integer.valueOf(r2));
    }

    protected void setOrientation(int r2) {
        addParam("o", Integer.valueOf(r2));
    }

    protected void setOsKey(String r2) {
        if (TextUtils.isEmpty(r2) == true) goto L6;
        addParam("os", r2);
        return;
    }

    protected void setPackageName(String r2) {
        if (TextUtils.isEmpty(r2) == true) goto L6;
        addParam("package", r2);
        return;
    }

    protected void setRamKey(String r2) {
        if (TextUtils.isEmpty(r2) == true) goto L6;
        addParam("device_ram", r2);
        return;
    }

    protected void setRespTime(long r3) {
        if (TextUtils.isEmpty(r3 + "") == true) goto L6;
        addParam("resp_time", Long.valueOf(r3));
        return;
    }

    protected void setRespUid(String r2) {
        if (TextUtils.isEmpty(r2) == true) goto L6;
        addParam("resp_uid", r2);
        return;
    }

    protected void setRomCode(String r2) {
        if (TextUtils.isEmpty(r2) == true) goto L6;
        addParam("rom", r2);
        return;
    }

    protected void setRomVersion(String r2) {
        if (TextUtils.isEmpty(r2) == true) goto L6;
        addParam("romv", r2);
        return;
    }

    protected void setScreenHeight(String r2) {
        if (TextUtils.isEmpty(r2) == true) goto L6;
        addParam("screen_h", r2);
        return;
    }

    protected void setScreenOrientation(String r2) {
        if (TextUtils.isEmpty(r2) == true) goto L6;
        addParam("screen_orientation", r2);
        return;
    }

    protected void setScreenSize(int r2, int r3) {
        addParam("sw", Integer.valueOf(r2));
        addParam("sh", Integer.valueOf(r3));
    }

    protected void setScreenWidth(String r2) {
        if (TextUtils.isEmpty(r2) == true) goto L6;
        addParam("screen_w", r2);
        return;
    }

    protected void setSdkVersion(String r2) {
        addParam("sdkv", r2);
    }

    protected void setTPUid(String r2) {
        if (TextUtils.isEmpty(r2) == true) goto L6;
        addParam("tpguid", r2);
        return;
    }

    protected void setTimezone(String r2) {
        addParam("z", r2);
    }

    protected void setTpAdId(String r2) {
        if (TextUtils.isEmpty(r2) == true) goto L6;
        addParam("device_eid", r2);
        return;
    }

    protected void setUUId(String r2) {
        if (TextUtils.isEmpty(r2) == true) goto L6;
        addParam("aid", r2);
        return;
    }

    protected void setUUIdForJstagKey(String r2) {
        if (TextUtils.isEmpty(r2) == true) goto L6;
        addParam("did", r2);
        return;
    }

    public TPAdUrlGenerator withAdCampaignIdId(String r1) {
        this.mCampaignId = r1;
        return this;
    }

    public TPAdUrlGenerator withAdOrientation(int r1) {
        this.creative_orientation = r1;
        return this;
    }

    public TPAdUrlGenerator withAdType(String r1) {
        this.mAdType = r1;
        return this;
    }

    public TPAdUrlGenerator withAdUnitId(String r1) {
        this.mAdUnitId = r1;
        return this;
    }

    public TPAdUrlGenerator withKeywords(String r1) {
        this.mKeywords = r1;
        return this;
    }

    public TPAdUrlGenerator withRespTime(long r1) {
        this.resp_time = r1;
        return this;
    }

    public TPAdUrlGenerator withRespUid(String r1) {
        this.resp_uid = r1;
        return this;
    }
}
