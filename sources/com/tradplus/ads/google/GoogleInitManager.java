package com.tradplus.ads.google;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.Log;
import com.google.ads.mediation.admob.AdMobAdapter;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.AdSize;
import com.google.android.gms.ads.MobileAds;
import com.google.android.gms.ads.RequestConfiguration;
import com.google.android.gms.ads.VersionInfo;
import com.tradplus.ads.base.GlobalTradPlus;
import com.tradplus.ads.base.adapter.TPInitMediation;
import com.tradplus.ads.base.util.TestDeviceUtil;
import com.tradplus.ads.pushcenter.utils.RequestUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class GoogleInitManager extends TPInitMediation {
    private static GoogleInitManager sInstance;
    private String mContentUrls;
    private ArrayList<String> mNeighboringUrls;
    private String name;

    public GoogleInitManager() {
    }

    private boolean checkGoogleUMP(Map<String, Object> r3) {
        if (r3.containsKey("IABTCF_TCString") == false) goto L6;
        String r4 = (String) r3.get("IABTCF_TCString");
        Log.i("privacylaws", "Admob TCString: " + r4);
        return TextUtils.isEmpty(r4);
    L6:
        return true;
    }

    public static synchronized GoogleInitManager getInstance() {
        monitor-enter(GoogleInitManager.class);
    L10:
        th = move-exception;
        throw th;
    L5:
        if (sInstance != null) goto L7;
        sInstance = new GoogleInitManager();     // Catch: Throwable -> L10
    L7:
        GoogleInitManager r1 = sInstance;     // Catch: Throwable -> L10
        monitor-exit(GoogleInitManager.class);
        return r1;
    }

    public AdSize calculateAdSize(String r2, Context r3) {
        if ("2".equals(r2) == false) goto L7;
        return AdSize.LARGE_BANNER;
    L7:
        if ("3".equals(r2) == false) goto L11;
        return AdSize.MEDIUM_RECTANGLE;
    L11:
        if ("4".equals(r2) == false) goto L15;
        return AdSize.FULL_BANNER;
    L15:
        if ("5".equals(r2) == false) goto L19;
        return AdSize.LEADERBOARD;
    L19:
        if ("6".equals(r2) == false) goto L23;
        DisplayMetrics r4 = r3.getResources().getDisplayMetrics();
        return AdSize.getCurrentOrientationAnchoredAdaptiveBannerAdSize(r3, (int) (r4.widthPixels / r4.density));
    L23:
        return AdSize.BANNER;
    }

    public AdRequest getAdmobAdRequest(Map<String, Object> r18, Map<String, String> r19, boolean r20) {
        Bundle r3 = new Bundle();
        boolean r4 = GlobalTradPlus.getInstance().isOpenPersonalizedAd();
        if (r4 == true) goto L5;
        r3.putString("npa", "1");
    L5:
        Log.i("PersonalizeEnable", "GoogleInitManager openPersonalizedAd 个性化开关: " + r4);
        if (r18 != null) goto L8;
    L21:
        AdRequest.Builder r1 = new AdRequest.Builder();
        if (TextUtils.isEmpty(this.mContentUrls) == true) goto L25;
        r1.setContentUrl(this.mContentUrls);
        StringBuilder r5 = new StringBuilder();
        r5.append("contentUrls: ");
        r5.append(this.mContentUrls);
    L24:
        Log.i("GoogleInitManager", r5.toString());
    L28:
        String r6 = "tradplus";
        AdSize r8 = AdSize.BANNER;
        String r12 = "";
        if (r19 != null) goto L31;
    L58:
        boolean r9 = r20;
        String r13 = "";
        String r14 = r13;
    L59:
        int r2 = 0;
    L60:
        Log.i("GoogleInitManager", "isBiddingAd :" + r9 + ", isHybridSetup :" + r2);
        if (r9 == false) goto L69;
        r3.putString("query_info_type", "requester_type_2");
        if (r8 == null) goto L66;
        r3.putInt("adaptive_banner_w", r8.getWidth());
        r3.putInt("adaptive_banner_h", r8.getHeight());
    L66:
        if (TextUtils.isEmpty(r12) == true) goto L69;
        r1.setAdString(r12);
    L69:
        if (TextUtils.isEmpty(r13) == true) goto L71;
        r3.putString("placement_req_id", r13);
    L71:
        boolean r7 = true;
        if (r2 == 1) goto L75;
        r7 = false;
    L75:
        r3.putBoolean("is_hybrid_setup", r7);
        r3.putString("platform_name", r6);
        Log.i("GoogleInitManager", "mdn: " + r6);
        r1.setRequestAgent(r6);
        if (TextUtils.isEmpty(r14) == true) goto L85;
        if ("0".equals(r14) == true) goto L85;
        if ("1".equals(r14) == false) goto L82;
        String r10 = "top";
    L83:
        r3.putString("collapsible", r10);
        goto L85
    L82:
        r10 = "bottom";
    L85:
        return r1.addNetworkExtrasBundle(AdMobAdapter.class, r3).build();
    L31:
        if (r19.size() <= 0) goto L58;
        if (r19.containsKey("mdn") == false) goto L36;
        r6 = r19.get("mdn");
    L36:
        if (r19.containsKey("tp_bidid") == false) goto L38;
        r13 = r19.get("tp_bidid");
        Log.i("GoogleInitManager", "mediationEventId: " + r13);
    L40:
        if (r19.containsKey("collapsible") == false) goto L42;
        r14 = r19.get("collapsible");
        Log.i("GoogleInitManager", "collapsible: " + r14);
    L43:
        Context r11 = GlobalTradPlus.getInstance().getContext();
        if (r11 == null) goto L49;
        if (r19.containsKey("ad_size") == false) goto L49;
        r8 = calculateAdSize(r19.get("ad_size"), r11);
    L49:
        if (r19.containsKey("Bidding-Payload") == false) goto L54;
        String r15 = r19.get("Bidding-Payload");
        if (TextUtils.isEmpty(r15) == true) goto L53;
        r12 = r15;
        r9 = true;
    L56:
        if (r19.containsKey("is_hybrid_setup") == false) goto L59;
        r2 = Integer.parseInt(r19.get("is_hybrid_setup"));
        goto L60
    L53:
        r12 = r15;
    L54:
        r9 = r20;
        goto L56
    L42:
        r14 = "";
        goto L43
    L38:
        r13 = "";
        goto L40
    L25:
        ArrayList<String> r16 = this.mNeighboringUrls;
        if (r16 == null) goto L28;
        r1.setNeighboringContentUrls(r16);
        r5 = new StringBuilder();
        r5.append("neighboringUrls: ");
        r5.append(this.mNeighboringUrls);
        goto L24
    L8:
        if (r18.size() <= 0) goto L21;
        if (r18.containsKey("CCPA") == false) goto L15;
        boolean r17 = ((Boolean) r18.get("CCPA")).booleanValue();
        Log.i("privacylaws", "ccpa: " + r17);
        if (r17 == false) goto L15;
        r3.putInt("rdp", 1);
    L15:
        if (checkGoogleUMP(r18) == false) goto L21;
        Boolean r21 = updateUserConsent(r18);
        if (r21 == null) goto L21;
        if (r21.booleanValue() == true) goto L21;
        r3.putString("npa", "1");
        goto L21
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
        String r8 = "1";
        if (r6 != null) goto L12;
    L17:
        Log.i("GoogleInitManager", "isInitNoCallBack: " + r8);
        if ("0".equals(r8) == false) goto L20;
        MobileAds.initialize(r3, new AnonymousClass1(this, r0));
        return;
    L20:
        MobileAds.initialize(r3);
        sendResult(r0, true);
        return;
    L12:
        if (r6.size() <= 0) goto L17;
        if (r6.containsKey("init_no_callback") == false) goto L16;
        r8 = r6.get("init_no_callback");
    L16:
        this.name = r6.get("name");
        goto L17
    }

    @Override // com.tradplus.ads.base.adapter.TPInitMediation
    public void initSDK(Context r8, Map<String, Object> r9, Map<String, String> r10, TPInitMediation.InitCallback r11) {
        initSDK(r8, getAdmobAdRequest(r9, r10, false), r9, r10, r11);
    }

    public void setLocalContentParmas(Map<String, Object> r4) {
        if (r4 != null) goto L4;
        return;
    L4:
        if (r4.size() > 0) goto L6;
        return;
    L6:
        if (r4.containsKey("google_neighboring_contenturls") == false) goto L22;
        Object r5 = r4.get("google_neighboring_contenturls");
        if ((r5 instanceof ArrayList) == false) goto L23;
        ArrayList r6 = (ArrayList) r5;
        int r0 = r6.size();
        Log.i("GoogleInitManager", "contentUrl size : " + r0);
        if (r0 != 1) goto L14;
        this.mContentUrls = (String) r6.get(0);     // Catch: Throwable -> L17
    L25:
        return;
    L14:
        if (r0 < 2) goto L24;
        ArrayList<String> r1 = new ArrayList();     // Catch: Throwable -> L17
        this.mNeighboringUrls = r1;     // Catch: Throwable -> L17
        r1.addAll(r6);     // Catch: Throwable -> L17
        return;
    L24:
        return;
    L23:
        return;
    }

    public void setTestDevice(AdRequest r4, Context r5) {
        if (TestDeviceUtil.getInstance().isNeedTestDevice() == false) goto L9;
        String r0 = TestDeviceUtil.getInstance().getAdmobTestDevice();
        if (TextUtils.isEmpty(r0) == true) goto L7;
        MobileAds.setRequestConfiguration(new RequestConfiguration.Builder().setTestDeviceIds(Arrays.asList(new String[]{r0})).build());
    L7:
        Log.i("GoogleInitManager", "isTestDevice  : " + r4.isTestDevice(r5));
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
