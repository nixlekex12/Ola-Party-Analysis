package com.tradplus.ads.base;

import android.app.Activity;
import android.content.Context;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import com.tradplus.ads.base.common.TPDataManager;
import com.tradplus.ads.base.network.response.ConfigResponse;
import com.tradplus.ads.base.util.PrivacyDataInfo;
import com.tradplus.ads.common.util.LogUtil;
import com.tradplus.ads.common.util.Utils;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes4.dex */
public class GlobalTradPlus {
    private static GlobalTradPlus mInstance;
    private WeakReference<Activity> activityRef;
    private boolean isOpenPersonalizedAd;
    private boolean isPrivacyUserAgree;
    private String mAdxAppKeywards;
    private ArrayList<String> mAdxAppPageCat;
    private ArrayList<String> mAdxAppSectionCat;
    private boolean mAllowGetOaid;
    private boolean mAllowTracking;
    private String mAppId;
    private ConcurrentHashMap<String, Map<String, String>> mConfigParam;
    private Context mContext;
    private Map<String, Boolean> mFirstLoadTraceMap;
    private Map<String, Object> mLocalParam;
    private ConcurrentHashMap<String, Map<String, Object>> mUserLoadParams;
    private String mWxAppId;

    private GlobalTradPlus() {
        this.mAllowTracking = true;
        this.mAllowGetOaid = false;
        this.mUserLoadParams = new ConcurrentHashMap();
        this.mConfigParam = new ConcurrentHashMap();
        this.mLocalParam = new HashMap();
        this.mFirstLoadTraceMap = new HashMap();
        this.isOpenPersonalizedAd = true;
        this.isPrivacyUserAgree = true;
    }

    public static GlobalTradPlus getInstance() {
        if (mInstance != null) goto L15;
        monitor-enter(GlobalTradPlus.class);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (mInstance != null) goto L9;
        mInstance = new GlobalTradPlus();     // Catch: Throwable -> L11
    L9:
        monitor-exit(GlobalTradPlus.class);     // Catch: Throwable -> L11
    L15:
        return mInstance;
    }

    public Activity getActivity() {
        WeakReference<Activity> r0 = this.activityRef;
        if (r0 != null) goto L5;
        return null;
    L5:
        return r0.get();
    }

    public boolean getAdUnitFirstLoadTrace(String r2) {
        if (r2 != null) goto L6;
        return false;
    L6:
        return this.mFirstLoadTraceMap.containsKey(r2);
    }

    public String getAdxAppKeywards() {
        return this.mAdxAppKeywards;
    }

    public ArrayList<String> getAdxAppPageCat() {
        return this.mAdxAppPageCat;
    }

    public ArrayList<String> getAdxAppSectionCat() {
        return this.mAdxAppSectionCat;
    }

    public String getAppId() {
        return this.mAppId;
    }

    public Map<String, String> getConfigParam(String r3) {
        HashMap r0 = new HashMap();
        Map<String, String> r4 = this.mConfigParam.get(r3);
        if (r4 == null) goto L5;
        r0.putAll(r4);
    L5:
        return r0;
    }

    public Context getContext() {
        if (this.mContext != null) goto L8;
        if (Looper.myLooper() != Looper.getMainLooper()) goto L8;
        this.mContext = GetApplication.getContext();
    L8:
        return this.mContext;
    }

    public long getInitSdkTime() {
        return TradPlus.invoker().getStartInitSdkTime();
    }

    public Map<String, Object> getLocalParam() {
        this.mLocalParam.put("broadcastIdentifier", Long.valueOf(Utils.generateUniqueId()));
        int r0 = TradPlus.isCCPADoNotSell(this.mContext);
        int r1 = TradPlus.isCOPPAAgeRestrictedUser(this.mContext);
        int r2 = TradPlus.getLGPDConsent(this.mContext);
        Log.i("privacy", "GlobalTradPlus getLocalParam coppa: " + r1 + ":ccpa:" + r0 + ":lgpdConsent:" + r2);
        this.mLocalParam.put("isue", Boolean.valueOf(TradPlus.isEUTraffic(this.mContext)));
        this.mLocalParam.put("gdpr_consent", Integer.valueOf(TradPlus.getGDPRDataCollectionforServer(this.mContext)));
        if (r2 == (-1)) goto L5;
        this.mLocalParam.put("LGPD", Integer.valueOf(r2));
    L5:
        boolean r3 = false;
        if (r1 == (-1)) goto L12;
        Map<String, Object> r5 = this.mLocalParam;
        if (r1 != 1) goto L10;
        boolean r4 = true;
    L11:
        r5.put("COPPA", Boolean.valueOf(r4));
        goto L12
    L10:
        r4 = false;
    L12:
        if (r0 == (-1)) goto L17;
        Map<String, Object> r6 = this.mLocalParam;
        if (r0 != 1) goto L16;
        r3 = true;
    L16:
        r6.put("CCPA", Boolean.valueOf(r3));
    L17:
        this.mLocalParam.put("gdpr_child", Boolean.valueOf(TradPlus.getGDPRChild(this.mContext)));
        Map<String, Object> r7 = this.mLocalParam;
        if (TextUtils.isEmpty(TradPlus.getDevOaid(this.mContext)) == true) goto L20;
        String r8 = TradPlus.getDevOaid(this.mContext);
    L21:
        r7.put("oaid", r8);
        this.mLocalParam.put("wxAppId", getInstance().getWxAppId());
        String r9 = TradPlus.getTCString();
        if (TextUtils.isEmpty(r9) == true) goto L24;
        this.mLocalParam.put("IABTCF_TCString", r9);
        this.mLocalParam.put("IABTCF_gdprApplies", Integer.valueOf(TradPlus.getGdprApplies()));
        this.mLocalParam.put("IABTCF_PurposeConsents", TradPlus.getPurposeConsents());
        this.mLocalParam.put("IABTCF_PurposeLegitimateInterests", TradPlus.getPurposeLegitConsents());
        this.mLocalParam.put("IABTCF_VendorConsents", TradPlus.getVendorConsents());
        this.mLocalParam.put("IABTCF_AddtlConsent", TradPlus.getAddtlConsent());
    L24:
        this.mLocalParam.put("open_personalized", Boolean.valueOf(TradPlus.getOpenPersonalizedAd(this.mContext)));
        this.mLocalParam.put("privacy_useragree", Boolean.valueOf(TradPlus.getPrivacyUserAgree(this.mContext)));
        this.mLocalParam.putAll(PrivacyDataInfo.getInstance().getPrivacyDeviceParam());
        return this.mLocalParam;
    L20:
        r8 = TradPlus.getAllowOaidValue(this.mContext);
        goto L21
    }

    public void getRemoveLoadParam(String r2) {
        Map<String, Object> r3 = this.mUserLoadParams.get(r2);
        if (r3 == null) goto L6;
        r3.clear();
        return;
    }

    public String getSdkVersion() {
        return TPDataManager.getInstance().getSdkVersion();
    }

    public Map<String, Object> getUserLoadParam(String r3) {
        HashMap r0 = new HashMap();
        Map<String, Object> r4 = this.mUserLoadParams.get(r3);
        if (r4 == null) goto L5;
        r0.putAll(r4);
    L5:
        return r0;
    }

    public String getWxAppId() {
        return this.mWxAppId;
    }

    public void initTradPlusSdk(Context r2, String r3) {
        this.mAppId = r3;
        TradPlus.invoker().initSDK(r2, r3);
    }

    public boolean isAllowGetOaid() {
        if (this.mContext == null) goto L5;
        boolean r0 = TradPlus.invoker().getAuthUID(this.mContext);
    L6:
        if (r0 == true) goto L10;
        if (this.mAllowGetOaid == true) goto L10;
        return false;
    L10:
        if (this.isPrivacyUserAgree == true) goto L12;
        return false;
    L12:
        if (this.isOpenPersonalizedAd == false) goto L17;
        return true;
    L17:
        return false;
    L5:
        r0 = false;
        goto L6
    }

    public boolean isDevAllowTracking() {
        return this.mAllowTracking;
    }

    public boolean isOpenPersonalizedAd() {
        LogUtil.ownShow("isOpenPersonalizedAd " + this.isOpenPersonalizedAd);
        return this.isOpenPersonalizedAd;
    }

    public boolean isPrivacyUserAgree() {
        return this.isPrivacyUserAgree;
    }

    public synchronized void refreshContext(Context r2) {
        monitor-enter(this);
        if (r2 != null) goto L14;
        monitor-exit(this);
        return;
    L14:
        this.mContext = r2.getApplicationContext();     // Catch: Throwable -> L11
        if ((r2 instanceof Activity) == false) goto L9;
        this.activityRef = new WeakReference((Activity) r2);     // Catch: Throwable -> L11
    L9:
        monitor-exit(this);
        return;
    L11:
        th = move-exception;
        throw th;
    }

    public void removeAdUnitFirstLoadTrace(String r2) {
        if (r2 != null) goto L4;
        return;
    L4:
        this.mFirstLoadTraceMap.remove(r2);
    }

    public void setAdUnitFirstLoadTrace(String r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        this.mFirstLoadTraceMap.put(r3, Boolean.TRUE);
    }

    public void setAdxAppKeywords(String r1) {
        this.mAdxAppKeywards = r1;
    }

    public void setAdxAppPageCat(ArrayList<String> r2) {
        this.mAdxAppPageCat.addAll(r2);
    }

    public void setAdxAppSectionCat(ArrayList<String> r2) {
        this.mAdxAppSectionCat.addAll(r2);
    }

    public void setConfigParam(String r4, ConfigResponse r5) {
        HashMap r0 = new HashMap();
        r0.put("adType", String.valueOf(r5.getAdType()));
        r0.put("sec_ad_type", String.valueOf(r5.getSecType()));
        r0.put("is_hybrid_setup", String.valueOf(r5.getIs_hybrid_setup()));
        this.mConfigParam.put(r4, r0);
    }

    public void setDevAllowTracking(boolean r2) {
        this.mAllowTracking = r2;
        TradPlus.invoker().setDevAllowTracking(r2);
    }

    public void setOpenPersonalizedAd(boolean r2) {
        this.isOpenPersonalizedAd = r2;
        Context r0 = this.mContext;
        if (r0 == null) goto L6;
        TradPlus.setOpenPersonalizedAd(r0, r2);
        return;
    }

    public void setPrivacyUserAgree(boolean r3) {
        LogUtil.ownShow("privacyUserAgree " + r3);
        this.isPrivacyUserAgree = r3;
        Context r0 = this.mContext;
        if (r0 == null) goto L6;
        TradPlus.setPrivacyUserAgree(r0, r3);
        return;
    }

    public void setServiceAllowGetOaid(boolean r1) {
        this.mAllowGetOaid = r1;
    }

    public void setUserLoadParam(String r2, Map<String, Object> r3) {
        Map<String, Object> r0 = getUserLoadParam(r2);
        r0.putAll(r3);
        this.mUserLoadParams.put(r2, r0);
    }

    public void setWxAppId(String r1) {
        this.mWxAppId = r1;
    }
}
