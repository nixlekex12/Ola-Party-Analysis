package com.tradplus.ads.google;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import com.google.ads.mediation.admob.AdMobAdapter;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.MobileAds;
import com.google.android.gms.ads.RequestConfiguration;
import com.google.android.gms.ads.VersionInfo;
import com.google.android.gms.ads.admanager.AdManagerAdRequest;
import com.tradplus.ads.base.GlobalTradPlus;
import com.tradplus.ads.base.adapter.TPInitMediation;
import com.tradplus.ads.base.util.TestDeviceUtil;
import com.tradplus.ads.pushcenter.utils.RequestUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class AdManagerInit extends TPInitMediation {
    private static AdManagerInit sInstance;
    private String name;

    public AdManagerInit() {
    }

    private boolean checkGoogleUMP(Map<String, Object> r3) {
        if (r3.containsKey("IABTCF_TCString") == false) goto L6;
        String r4 = (String) r3.get("IABTCF_TCString");
        Log.i("privacylaws", "GAM TCString: " + r4);
        return TextUtils.isEmpty(r4);
    L6:
        return true;
    }

    public static synchronized AdManagerInit getInstance() {
        monitor-enter(AdManagerInit.class);
    L10:
        th = move-exception;
        throw th;
    L5:
        if (sInstance != null) goto L7;
        sInstance = new AdManagerInit();     // Catch: Throwable -> L10
    L7:
        AdManagerInit r1 = sInstance;     // Catch: Throwable -> L10
        monitor-exit(AdManagerInit.class);
        return r1;
    }

    public AdManagerAdRequest getAdmobAdRequest(Map<String, Object> r10, Map<String, String> r11, String r12, ArrayList<String> r13) {
        String r2 = "tradplus";
        String r3 = "";
        if (r11 != null) goto L5;
    L12:
        if (r10 != null) goto L14;
    L49:
        AdManagerAdRequest.Builder r14 = new AdManagerAdRequest.Builder().setRequestAgent(r2);
    L48:
        return r14.build();
    L14:
        if (r10.size() <= 0) goto L49;
        Bundle r15 = new Bundle();
        boolean r4 = GlobalTradPlus.getInstance().isOpenPersonalizedAd();
        if (r4 == true) goto L19;
        r15.putString("npa", "1");
    L19:
        Log.i("PersonalizeEnable", "GAM openPersonalizedAd 个性化开关: " + r4);
        if (r10.containsKey("CCPA") == false) goto L25;
        boolean r5 = ((Boolean) r10.get("CCPA")).booleanValue();
        Log.i("privacylaws", "ccpa: " + r5);
        if (r5 == false) goto L25;
        r15.putInt("rdp", 1);
    L25:
        if (checkGoogleUMP(r10) == false) goto L31;
        Boolean r16 = updateUserConsent(r10);
        if (r16 == null) goto L31;
        if (r16.booleanValue() == true) goto L31;
        r15.putString("npa", "1");
    L31:
        AdManagerAdRequest.Builder r17 = new AdManagerAdRequest.Builder();
        if (TextUtils.isEmpty(r12) == true) goto L35;
        r17.setContentUrl(r12);
        String r18 = "contentUrls: " + r12;
    L34:
        Log.i("GAM", r18);
    L37:
        Log.i("GAM", "mdn: " + r2);
        r17.setRequestAgent(r2);
        if (TextUtils.isEmpty(r3) == false) goto L40;
    L46:
        r14 = r17.addNetworkExtrasBundle(AdMobAdapter.class, r15);
        goto L48
    L40:
        if ("0".equals(r3) == true) goto L46;
        if ("1".equals(r3) == false) goto L44;
        String r19 = "top";
    L45:
        r15.putString("collapsible", r19);
        goto L46
    L44:
        r19 = "bottom";
        goto L45
    L35:
        if (r13 == null) goto L37;
        r17.setNeighboringContentUrls(r13);
        r18 = "neighboringUrls: " + r13;
        goto L34
    L5:
        if (r11.size() <= 0) goto L12;
        if (r11.containsKey("mdn") == false) goto L10;
        r2 = r11.get("mdn");
    L10:
        if (r11.containsKey("collapsible") == false) goto L12;
        r3 = r11.get("collapsible");
        Log.i("GAM", "collapsible: " + r3);
        goto L12
    }

    public String getDefaultSPName(Context r2) {
        return r2.getPackageName() + "_preferences";
    }

    @Override // com.tradplus.ads.base.adapter.TPInitMediation
    public String getNetworkVersionCode() {
        VersionInfo r0 = MobileAds.getVersion();
        return r0.getMajorVersion() + "." + r0.getMinorVersion() + "." + r0.getMicroVersion() + "";
    }

    @Override // com.tradplus.ads.base.adapter.TPInitMediation
    public String getNetworkVersionName() {
        return this.name;
    }

    public void initSDK(Context r3, AdRequest r4, Map<String, Object> r5, Map<String, String> r6, TPInitMediation.InitCallback r7) {
        final String r0 = RequestUtils.getInstance().getCustomAs("2");
        removeInited(r0);
        suportGDPR(r3, r5);
        if (TPInitMediation.isInited(r0) == false) goto L7;
        r7.onSuccess();
        return;
    L7:
        if (hasInit(r0, r7) == false) goto L9;
        return;
    L9:
        setTestDevice(r4, r3);
        MobileAds.disableMediationAdapterInitialization(r3);
        if (r6 != null) goto L12;
    L16:
        String r8 = "1";
    L17:
        Log.i("GAM", "isInitNoCallBack: " + r8);
        if ("0".equals(r8) == false) goto L20;
        MobileAds.initialize(r3, new AnonymousClass1(this, r0));
        return;
    L20:
        MobileAds.initialize(r3);
        sendResult(r0, true);
        return;
    L12:
        if (r6.size() <= 0) goto L16;
        this.name = r6.get("name");
        if (r6.containsKey("init_no_callback") == false) goto L16;
        r8 = r6.get("init_no_callback");
        goto L17
    }

    @Override // com.tradplus.ads.base.adapter.TPInitMediation
    public void initSDK(Context r8, Map<String, Object> r9, Map<String, String> r10, TPInitMediation.InitCallback r11) {
        initSDK(r8, getAdmobAdRequest(r9, r10, null, null), r9, r10, r11);
    }

    public void setTestDevice(AdRequest r4, Context r5) {
        if (TestDeviceUtil.getInstance().isNeedTestDevice() == false) goto L9;
        String r0 = TestDeviceUtil.getInstance().getAdmobTestDevice();
        if (TextUtils.isEmpty(r0) == true) goto L7;
        MobileAds.setRequestConfiguration(new RequestConfiguration.Builder().setTestDeviceIds(Arrays.asList(new String[]{r0})).build());
    L7:
        Log.i("GAM", "isTestDevice  : " + r4.isTestDevice(r5));
        return;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [com.google.android.gms.ads.RequestConfiguration$Builder] */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9, types: [int] */
    @Override // com.tradplus.ads.base.adapter.TPInitMediation
    public void suportGDPR(Context r6, Map<String, Object> r7) {
        if (r7 != null) goto L4;
        return;
    L4:
        if (r7.size() <= 0) goto L23;
        RequestConfiguration r8 = MobileAds.getRequestConfiguration();
        ?? r0 = r8.toBuilder();
        if (r7.containsKey("COPPA") == false) goto L9;
        boolean r1 = ((Boolean) r7.get("COPPA")).booleanValue();
        Log.i("privacylaws", "coppa: " + r1);
        r0.setTagForChildDirectedTreatment(r1 ? 1 : 0);
    L9:
        if (r7.containsKey("isue") == false) goto L16;
        if (r7.containsKey("gdpr_child") == false) goto L13;
        boolean r2 = ((Boolean) r7.get("gdpr_child")).booleanValue();
        Log.i("privacylaws", "gdprchild: " + r2);
        ?? r3 = r2;
    L14:
        r0.setTagForUnderAgeOfConsent(r3);
        goto L16
    L13:
        r3 = -1;
    L16:
        if (r7.containsKey("max_ad_content_rating") == false) goto L20;
        String r9 = (String) r7.get("max_ad_content_rating");
        Log.i("privacylaws", "maxAdContentRating: " + r9);
        if (TextUtils.isEmpty(r9) == true) goto L20;
        r0.setMaxAdContentRating(r9);
    L20:
        r0.build();
        MobileAds.setRequestConfiguration(r8);
        return;
    }
}
