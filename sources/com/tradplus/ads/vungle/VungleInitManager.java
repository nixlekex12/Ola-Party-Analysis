package com.tradplus.ads.vungle;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.tradplus.ads.base.GlobalTradPlus;
import com.tradplus.ads.base.adapter.TPInitMediation;
import com.tradplus.ads.base.common.SPCacheUtil;
import com.vungle.ads.VungleAds;
import com.vungle.ads.c1;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class VungleInitManager extends TPInitMediation {
    private static VungleInitManager sInstance;
    private String mAppId;
    private String mName;

    public VungleInitManager() {
    }

    static /* synthetic */ String access$000(VungleInitManager r0) {
        return r0.mAppId;
    }

    private boolean checkGoogleUMP() {
        Context r0 = GlobalTradPlus.getInstance().getContext();
        if (r0 != null) goto L17;
        return true;
    L17:
        String r2 = SPCacheUtil.getString(r0, getDefaultSPName(r0), "IABTCF_VendorConsents", "");     // Catch: Throwable -> L16
        if (SPCacheUtil.getInt(r0, getDefaultSPName(r0), "IABTCF_gdprApplies", 0) != 1) goto L15;
        if (TextUtils.isEmpty(r2) == false) goto L11;
    L13:
        Log.i("privacylaws", "Vungle vendorConsent: false");     // Catch: Throwable -> L16
        c1.setGDPRStatus(false, com.google.android.flexbox.BuildConfig.VERSION_NAME);     // Catch: Throwable -> L16
    L14:
        return false;
    L11:
        if (r2.length() < 667) goto L13;
        boolean r1 = String.valueOf(r2.charAt(666)).equals("1");     // Catch: Throwable -> L16
        Log.i("privacylaws", "Vungle vendorConsent: " + r1);     // Catch: Throwable -> L16
        c1.setGDPRStatus(r1, com.google.android.flexbox.BuildConfig.VERSION_NAME);     // Catch: Throwable -> L16
    L15:
        return true;
    }

    public static synchronized VungleInitManager getInstance() {
        monitor-enter(VungleInitManager.class);
    L10:
        th = move-exception;
        throw th;
    L5:
        if (sInstance != null) goto L7;
        sInstance = new VungleInitManager();     // Catch: Throwable -> L10
    L7:
        VungleInitManager r1 = sInstance;     // Catch: Throwable -> L10
        monitor-exit(VungleInitManager.class);
        return r1;
    }

    public String getDefaultSPName(Context r2) {
        return r2.getPackageName() + "_preferences";
    }

    @Override // com.tradplus.ads.base.adapter.TPInitMediation
    public String getNetworkVersionCode() {
        return VungleAds.getSdkVersion();
    }

    @Override // com.tradplus.ads.base.adapter.TPInitMediation
    public String getNetworkVersionName() {
        if (TextUtils.isEmpty(this.mName) == false) goto L6;
        return "LiftOff";
    L6:
        return this.mName;
    }

    @Override // com.tradplus.ads.base.adapter.TPInitMediation
    public void initSDK(Context r2, Map<String, Object> r3, Map<String, String> r4, TPInitMediation.InitCallback r5) {
        if (r4 == null) goto L7;
        if (r4.size() <= 0) goto L7;
        this.mAppId = r4.get("appId");
        this.mName = r4.get("name");
    L7:
        if (TPInitMediation.isInited(this.mAppId) == false) goto L11;
        r5.onSuccess();
        return;
    L11:
        if (hasInit(this.mAppId, r5) == false) goto L13;
        return;
    L13:
        suportGDPR(r2, r3);
        if (VungleAds.isInitialized() == false) goto L17;
        sendResult(this.mAppId, true);
        return;
    L17:
        VungleAds.init(r2, this.mAppId, new AnonymousClass1(this));
    }

    @Override // com.tradplus.ads.base.adapter.TPInitMediation
    public void suportGDPR(Context r4, Map<String, Object> r5) {
        if (r5 != null) goto L4;
        return;
    L4:
        if (r5.size() > 0) goto L6;
        return;
    L6:
        if (checkGoogleUMP() == false) goto L11;
        Boolean r6 = updateUserConsent(r5);
        if (r6 == null) goto L11;
        c1.setGDPRStatus(r6.booleanValue(), com.google.android.flexbox.BuildConfig.VERSION_NAME);
    L11:
        if (r5.containsKey("CCPA") == false) goto L14;
        boolean r7 = ((Boolean) r5.get("CCPA")).booleanValue();
        Log.i("privacylaws", "cppa : " + r7);
        c1.setCCPAStatus(r7);
    L14:
        if (r5.containsKey("COPPA") == false) goto L19;
        boolean r8 = ((Boolean) r5.get("COPPA")).booleanValue();
        Log.i("privacylaws", "coppa: " + r8);
        c1.setCOPPAStatus(r8);
        return;
    }
}
