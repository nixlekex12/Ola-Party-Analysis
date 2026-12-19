package com.google.ads.mediation.applovin;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.applovin.adview.AppLovinInterstitialAdDialog;
import com.applovin.mediation.AppLovinUtils;
import com.applovin.sdk.AppLovinAd;
import com.applovin.sdk.AppLovinAdService;
import com.applovin.sdk.AppLovinAdSize;
import com.applovin.sdk.AppLovinSdk;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.mediation.MediationAdLoadCallback;
import com.google.android.gms.ads.mediation.MediationInterstitialAd;
import com.google.android.gms.ads.mediation.MediationInterstitialAdCallback;
import com.google.android.gms.ads.mediation.MediationInterstitialAdConfiguration;
import com.google.android.gms.location.LocationRequest;
import java.lang.ref.WeakReference;
import java.util.HashMap;

/* JADX INFO: loaded from: classes2.dex */
public class i extends d {

    @VisibleForTesting
    protected static final HashMap<String, WeakReference<i>> f = null;
    private AppLovinSdk a;
    private Context b;
    private Bundle c;
    private boolean d;

    class a implements AppLovinInitializer.b {
        final /* synthetic */ Bundle a;
        final /* synthetic */ i b;

        a(i r1, Bundle r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.google.ads.mediation.applovin.AppLovinInitializer.b
        public void onInitializeSuccess(@NonNull String r4) {
            i r5 = this.b;
            r5.zoneId = AppLovinUtils.retrieveZoneId(this.a);
            HashMap<String, WeakReference<i>> r6 = i.f;
            if (r6.containsKey(this.b.zoneId) == true) goto L5;
        L8:
            r6.put(this.b.zoneId, new WeakReference(this.b));
            i r7 = this.b;
            i.b(r7, r7.appLovinInitializer.e(this.a, i.c(r7)));
            i r8 = this.b;
            i.e(r8, i.d(r8));
            if (TextUtils.isEmpty(this.b.zoneId) == true) goto L11;
            AppLovinAdService r9 = i.a(this.b).getAdService();
            i r0 = this.b;
            r9.loadNextAdForZoneId(r0.zoneId, r0);
            return;
        L11:
            i.a(this.b).getAdService().loadNextAd(AppLovinAdSize.INTERSTITIAL, this.b);
            return;
        L5:
            if (r6.get(this.b.zoneId).get() == null) goto L8;
            AdError r10 = new AdError(LocationRequest.PRIORITY_NO_POWER, " Cannot load multiple interstitial ads with the same Zone ID. Display one ad before attempting to load another. ", "com.google.ads.mediation.applovin");
            Log.e(d.TAG, r10.getMessage());
            this.b.interstitialAdLoadCallback.onFailure(r10);
        }
    }

    static {
        f = new HashMap();
    }

    public i(@NonNull MediationInterstitialAdConfiguration r1, @NonNull MediationAdLoadCallback<MediationInterstitialAd, MediationInterstitialAdCallback> r2, @NonNull AppLovinInitializer r3, @NonNull com.google.ads.mediation.applovin.a r4) {
        super(r1, r2, r3, r4);
    }

    static /* synthetic */ AppLovinSdk a(i r0) {
        return r0.a;
    }

    static /* synthetic */ AppLovinSdk b(i r0, AppLovinSdk r1) {
        r0.a = r1;
        return r1;
    }

    static /* synthetic */ Context c(i r0) {
        return r0.b;
    }

    static /* synthetic */ Bundle d(i r0) {
        return r0.c;
    }

    static /* synthetic */ Bundle e(i r0, Bundle r1) {
        r0.c = r1;
        return r1;
    }

    @Override // com.google.ads.mediation.applovin.d, com.applovin.sdk.AppLovinAdDisplayListener
    public void adHidden(AppLovinAd r1) {
        f();
        super.adHidden(r1);
    }

    @Override // com.google.ads.mediation.applovin.d, com.applovin.sdk.AppLovinAdLoadListener
    public void adReceived(AppLovinAd r2) {
        if (this.d == false) goto L5;
        f();
    L5:
        super.adReceived(r2);
    }

    void f() {
        if (TextUtils.isEmpty(this.zoneId) == true) goto L10;
        HashMap<String, WeakReference<i>> r0 = f;
        if (r0.containsKey(this.zoneId) == true) goto L7;
        return;
    L7:
        if (equals(r0.get(this.zoneId).get()) == false) goto L12;
        r0.remove(this.zoneId);
        return;
    L12:
        return;
    }

    @Override // com.google.ads.mediation.applovin.d, com.applovin.sdk.AppLovinAdLoadListener
    public void failedToReceiveAd(int r1) {
        f();
        super.failedToReceiveAd(r1);
    }

    @Override // com.google.ads.mediation.applovin.d
    public void loadAd() {
        this.b = this.interstitialAdConfiguration.getContext();
        Bundle r0 = this.interstitialAdConfiguration.getServerParameters();
        String r1 = r0.getString("sdkKey");
        if (TextUtils.isEmpty(r1) == false) goto L7;
        AdError r2 = new AdError(110, "Missing or invalid SDK Key.", "com.applovin.sdk");
        Log.e(d.TAG, r2.getMessage());
        this.interstitialAdLoadCallback.onFailure(r2);
        return;
    L7:
        if (AppLovinUtils.isMultiAdsEnabled(r0) == false) goto L9;
        this.d = true;
    L9:
        this.appLovinInitializer.d(this.b, r1, new a(this, r0));
    }

    @Override // com.google.android.gms.ads.mediation.MediationInterstitialAd
    public void showAd(Context r3) {
        this.a.getSettings().setMuted(AppLovinUtils.shouldMuteAudio(this.c));
        AppLovinInterstitialAdDialog r4 = this.appLovinAdFactory.d(this.a, r3);
        r4.setAdDisplayListener(this);
        r4.setAdClickListener(this);
        r4.setAdVideoPlaybackListener(this);
        AppLovinAd r0 = this.appLovinInterstitialAd;
        if (r0 == null) goto L5;
        r4.showAndRender(r0);
        return;
    L5:
        if (TextUtils.isEmpty(this.zoneId) == false) goto L10;
        r4.show();
        return;
    }
}
