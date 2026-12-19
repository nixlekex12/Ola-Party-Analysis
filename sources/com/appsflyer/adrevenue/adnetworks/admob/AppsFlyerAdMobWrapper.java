package com.appsflyer.adrevenue.adnetworks.admob;

import androidx.annotation.NonNull;
import com.appsflyer.AFLogger;
import com.appsflyer.adrevenue.adnetworks.AFPayload;
import com.appsflyer.adrevenue.adnetworks.AFWrapper;
import com.appsflyer.adrevenue.adnetworks.AppsFlyerAdNetworkEventType;
import com.appsflyer.adrevenue.adnetworks.AppsFlyerAdRevenueWrapperType;
import com.google.android.gms.ads.AdValue;
import com.google.android.gms.ads.AdView;
import com.google.android.gms.ads.ResponseInfo;
import com.google.android.gms.ads.appopen.AppOpenAd;
import com.google.android.gms.ads.interstitial.InterstitialAd;
import com.google.android.gms.ads.nativead.NativeAd;
import com.google.android.gms.ads.rewarded.RewardedAd;
import java.util.HashMap;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
public class AppsFlyerAdMobWrapper extends AFWrapper {
    private static AppsFlyerAdMobWrapper instance;

    public AppsFlyerAdMobWrapper() {
    }

    public static AppsFlyerAdMobWrapper instance() {
        if (instance != null) goto L6;
        instance = new AppsFlyerAdMobWrapper();
    L6:
        return instance;
    }

    private void paidEvent(String r4, AppsFlyerAdNetworkEventType r5, @Nullable String r6, @NonNull AdValue r7) {
        HashMap r0 = new HashMap();
        r0.put(AFPayload.adUnitId.toString(), r4);
        r0.put(AFPayload.af_revenue.toString(), Long.valueOf(r7.getValueMicros()));
        r0.put(AFPayload.af_currency.toString(), r7.getCurrencyCode());
        r0.put(AFPayload.precision.toString(), precisionTypeFromInt(r7.getPrecisionType()));
        if (r6 != null) goto L5;
    L7:
        AFWrapper.event(AppsFlyerAdRevenueWrapperType.GOOGLE_ADMOB, r5, r0, "PaidEvent", "null");
        return;
    L5:
        if (r6.isEmpty() == true) goto L7;
        r0.put(AFPayload.network.toString(), r6);
        goto L7
    }

    private String precisionTypeFromInt(int r2) {
        if (r2 != 0) goto L4;
        return "unknown";
    L4:
        if (r2 != 1) goto L6;
        return "estimated";
    L6:
        if (r2 != 2) goto L8;
        return "publisher_provided";
    L8:
        if (r2 == 3) goto L11;
        return "unexpected";
    L11:
        return "precise";
    }

    public void recordImpression(@NotNull AdView r3, AdValue r4) {
        if (r3 != null) goto L5;
        AFLogger.afWarnLog("AdView must not be null");
        return;
    L5:
        ResponseInfo r0 = r3.getResponseInfo();
        if (r0 == null) goto L8;
        String r1 = r0.getMediationAdapterClassName();
    L9:
        paidEvent(r3.getAdUnitId(), AppsFlyerAdNetworkEventType.BANNER, r1, r4);
        return;
    L8:
        r1 = null;
        goto L9
    }

    public void recordImpression(@NonNull AppOpenAd r3, AdValue r4) {
        if (r3 != null) goto L5;
        AFLogger.afWarnLog("AppOpenAd must not be null");
        return;
    L5:
        String r0 = r3.getResponseInfo().getMediationAdapterClassName();
        paidEvent(r3.getAdUnitId(), AppsFlyerAdNetworkEventType.APP_OPEN, r0, r4);
    }

    public void recordImpression(@NotNull InterstitialAd r3, AdValue r4) {
        if (r3 != null) goto L5;
        AFLogger.afWarnLog("InterstitialAd must not be null");
        return;
    L5:
        String r0 = r3.getResponseInfo().getMediationAdapterClassName();
        paidEvent(r3.getAdUnitId(), AppsFlyerAdNetworkEventType.INTERSTITIAL, r0, r4);
    }

    public void recordImpression(@NotNull NativeAd r2, String r3, AdValue r4) {
        if (r2 != null) goto L5;
        AFLogger.afWarnLog("NativeAd must not be null");
        return;
    L5:
        if (r3 != null) goto L8;
        AFLogger.afWarnLog("adUnitId must not be null");
        return;
    L8:
        ResponseInfo r5 = r2.getResponseInfo();
        if (r5 == null) goto L11;
        String r6 = r5.getMediationAdapterClassName();
    L12:
        paidEvent(r3, AppsFlyerAdNetworkEventType.NATIVE, r6, r4);
        return;
    L11:
        r6 = null;
        goto L12
    }

    public void recordImpression(@NotNull RewardedAd r3, AdValue r4) {
        if (r3 != null) goto L5;
        AFLogger.afWarnLog("RewardedAd must not be null");
        return;
    L5:
        String r0 = r3.getResponseInfo().getMediationAdapterClassName();
        paidEvent(r3.getAdUnitId(), AppsFlyerAdNetworkEventType.REWARDED, r0, r4);
    }
}
