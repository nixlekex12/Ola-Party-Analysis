package com.google.ads.mediation.applovin;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.applovin.mediation.rtb.AppLovinRtbInterstitialRenderer;
import com.applovin.mediation.rtb.AppLovinRtbRewardedRenderer;
import com.applovin.sdk.AppLovinSdkSettings;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.AdFormat;
import com.google.android.gms.ads.VersionInfo;
import com.google.android.gms.ads.mediation.InitializationCompleteCallback;
import com.google.android.gms.ads.mediation.MediationAdLoadCallback;
import com.google.android.gms.ads.mediation.MediationBannerAd;
import com.google.android.gms.ads.mediation.MediationBannerAdCallback;
import com.google.android.gms.ads.mediation.MediationBannerAdConfiguration;
import com.google.android.gms.ads.mediation.MediationConfiguration;
import com.google.android.gms.ads.mediation.MediationInterstitialAd;
import com.google.android.gms.ads.mediation.MediationInterstitialAdCallback;
import com.google.android.gms.ads.mediation.MediationInterstitialAdConfiguration;
import com.google.android.gms.ads.mediation.MediationRewardedAd;
import com.google.android.gms.ads.mediation.MediationRewardedAdCallback;
import com.google.android.gms.ads.mediation.MediationRewardedAdConfiguration;
import com.google.android.gms.ads.mediation.rtb.RtbAdapter;
import com.google.android.gms.ads.mediation.rtb.RtbSignalData;
import com.google.android.gms.ads.mediation.rtb.SignalCallbacks;
import com.google.android.gms.location.LocationRequest;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class AppLovinMediationAdapter extends RtbAdapter {
    private static final String TAG = "AppLovinMediationAdapter";

    @Nullable
    public static AppLovinSdkSettings appLovinSdkSettings;
    private final com.google.ads.mediation.applovin.a appLovinAdFactory;
    private final AppLovinInitializer appLovinInitializer;
    private final g appLovinSdkUtilsWrapper;
    private final h appLovinSdkWrapper;
    private c bannerAd;
    private j rewardedRenderer;
    private AppLovinRtbInterstitialRenderer rtbInterstitialRenderer;
    private AppLovinRtbRewardedRenderer rtbRewardedRenderer;
    private i waterfallInterstitialAd;

    @Retention(RetentionPolicy.SOURCE)
    public @interface AdapterError {
    }

    class a implements AppLovinInitializer.b {
        final /* synthetic */ HashSet a;
        final /* synthetic */ HashSet b;
        final /* synthetic */ InitializationCompleteCallback c;
        final /* synthetic */ AppLovinMediationAdapter d;

        a(AppLovinMediationAdapter r1, HashSet r2, HashSet r3, InitializationCompleteCallback r4) {
            this.d = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
        }

        @Override // com.google.ads.mediation.applovin.AppLovinInitializer.b
        public void onInitializeSuccess(@NonNull String r2) {
            this.a.add(r2);
            if (this.a.equals(this.b) == false) goto L6;
            this.c.onInitializationSucceeded();
            return;
        }
    }

    static {
    }

    public AppLovinMediationAdapter() {
        this.appLovinInitializer = AppLovinInitializer.c();
        this.appLovinAdFactory = new com.google.ads.mediation.applovin.a();
        this.appLovinSdkWrapper = new h();
        this.appLovinSdkUtilsWrapper = new g();
    }

    @VisibleForTesting
    AppLovinMediationAdapter(AppLovinInitializer r1, com.google.ads.mediation.applovin.a r2, h r3, g r4) {
        this.appLovinInitializer = r1;
        this.appLovinAdFactory = r2;
        this.appLovinSdkWrapper = r3;
        this.appLovinSdkUtilsWrapper = r4;
    }

    @NonNull
    public static AppLovinSdkSettings getSdkSettings(@NonNull Context r1) {
        if (appLovinSdkSettings != null) goto L6;
        appLovinSdkSettings = new AppLovinSdkSettings(r1);
    L6:
        return appLovinSdkSettings;
    }

    @Override // com.google.android.gms.ads.mediation.rtb.RtbAdapter
    public void collectSignals(@NonNull RtbSignalData r6, @NonNull SignalCallbacks r7) {
        MediationConfiguration r0 = r6.getConfiguration();
        if (r0.getFormat() != AdFormat.NATIVE) goto L6;
        AdError r8 = new AdError(108, "Requested to collect signal for unsupported native ad format. Ignoring...", "com.google.ads.mediation.applovin");
        Log.e(TAG, r8.getMessage());
        r7.onFailure(r8);
        return;
    L6:
        String r1 = TAG;
        Log.i(r1, "Extras for signal collection: " + r6.getNetworkExtras());
        String r9 = this.appLovinInitializer.e(r0.getServerParameters(), r6.getContext()).getAdService().getBidToken();
        if (TextUtils.isEmpty(r9) == false) goto L10;
        AdError r10 = new AdError(LocationRequest.PRIORITY_LOW_POWER, "Failed to generate bid token.", "com.google.ads.mediation.applovin");
        Log.e(r1, r10.getMessage());
        r7.onFailure(r10);
        return;
    L10:
        Log.i(r1, "Generated bid token: " + r9);
        r7.onSuccess(r9);
    }

    @Override // com.google.android.gms.ads.mediation.Adapter
    @NonNull
    public VersionInfo getSDKVersionInfo() {
        String r0 = this.appLovinSdkWrapper.d();
        String[] r1 = r0.split("\\.");
        if (r1.length >= 3) goto L5;
        Log.w(TAG, String.format("Unexpected SDK version format: %s. Returning 0.0.0 for SDK version.", new Object[]{r0}));
        return new VersionInfo(0, 0, 0);
    L5:
        return new VersionInfo(Integer.parseInt(r1[0]), Integer.parseInt(r1[1]), Integer.parseInt(r1[2]));
    }

    @Override // com.google.android.gms.ads.mediation.Adapter
    @NonNull
    public VersionInfo getVersionInfo() {
        return getVersionInfo("12.5.0.1");
    }

    @NonNull
    @VisibleForTesting
    VersionInfo getVersionInfo(String r6) {
        String[] r0 = r6.split("\\.");
        if (r0.length >= 4) goto L5;
        Log.w(TAG, String.format("Unexpected adapter version format: %s. Returning 0.0.0 for adapter version.", new Object[]{r6}));
        return new VersionInfo(0, 0, 0);
    L5:
        return new VersionInfo(Integer.parseInt(r0[0]), Integer.parseInt(r0[1]), (Integer.parseInt(r0[2]) * 100) + Integer.parseInt(r0[3]));
    }

    @Override // com.google.android.gms.ads.mediation.Adapter
    public void initialize(@NonNull Context r6, @NonNull InitializationCompleteCallback r7, @NonNull List<MediationConfiguration> r8) {
        HashSet r0 = new HashSet();
        Iterator<MediationConfiguration> r9 = r8.iterator();
    L4:
        if (r9.hasNext() == false) goto L9;
        String r1 = r9.next().getServerParameters().getString("sdkKey");
        if (TextUtils.isEmpty(r1) == true) goto L4;
        r0.add(r1);
        goto L4
    L9:
        if (r0.isEmpty() == false) goto L12;
        AdError r10 = new AdError(110, "Missing or invalid SDK Key.", "com.google.ads.mediation.applovin");
        Log.w(TAG, r10.getMessage());
        r7.onInitializationFailed(r10.getMessage());
        return;
    L12:
        HashSet r11 = new HashSet();
        Iterator r2 = r0.iterator();
    L14:
        if (r2.hasNext() == false) goto L16;
        String r3 = (String) r2.next();
        this.appLovinInitializer.d(r6, r3, new a(this, r11, r0, r7));
        goto L14
    }

    @Override // com.google.android.gms.ads.mediation.Adapter
    public void loadBannerAd(@NonNull MediationBannerAdConfiguration r3, @NonNull MediationAdLoadCallback<MediationBannerAd, MediationBannerAdCallback> r4) {
        c r5 = c.k(r3, r4, this.appLovinInitializer, this.appLovinAdFactory);
        this.bannerAd = r5;
        r5.j();
    }

    @Override // com.google.android.gms.ads.mediation.Adapter
    public void loadInterstitialAd(@NonNull MediationInterstitialAdConfiguration r4, @NonNull MediationAdLoadCallback<MediationInterstitialAd, MediationInterstitialAdCallback> r5) {
        i r0 = new i(r4, r5, this.appLovinInitializer, this.appLovinAdFactory);
        this.waterfallInterstitialAd = r0;
        r0.loadAd();
    }

    @Override // com.google.android.gms.ads.mediation.Adapter
    public void loadRewardedAd(@NonNull MediationRewardedAdConfiguration r8, @NonNull MediationAdLoadCallback<MediationRewardedAd, MediationRewardedAdCallback> r9) {
        j r6 = new j(r8, r9, this.appLovinInitializer, this.appLovinAdFactory, this.appLovinSdkUtilsWrapper);
        this.rewardedRenderer = r6;
        r6.loadAd();
    }

    @Override // com.google.android.gms.ads.mediation.rtb.RtbAdapter
    public void loadRtbInterstitialAd(@NonNull MediationInterstitialAdConfiguration r4, @NonNull MediationAdLoadCallback<MediationInterstitialAd, MediationInterstitialAdCallback> r5) {
        AppLovinRtbInterstitialRenderer r0 = new AppLovinRtbInterstitialRenderer(r4, r5, this.appLovinInitializer, this.appLovinAdFactory);
        this.rtbInterstitialRenderer = r0;
        r0.loadAd();
    }

    @Override // com.google.android.gms.ads.mediation.rtb.RtbAdapter
    public void loadRtbRewardedAd(@NonNull MediationRewardedAdConfiguration r8, @NonNull MediationAdLoadCallback<MediationRewardedAd, MediationRewardedAdCallback> r9) {
        AppLovinRtbRewardedRenderer r6 = new AppLovinRtbRewardedRenderer(r8, r9, this.appLovinInitializer, this.appLovinAdFactory, this.appLovinSdkUtilsWrapper);
        this.rtbRewardedRenderer = r6;
        r6.loadAd();
    }
}
