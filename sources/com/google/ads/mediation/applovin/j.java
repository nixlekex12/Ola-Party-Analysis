package com.google.ads.mediation.applovin;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import com.applovin.adview.AppLovinIncentivizedInterstitial;
import com.applovin.mediation.AppLovinUtils;
import com.applovin.sdk.AppLovinAd;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.mediation.MediationAdLoadCallback;
import com.google.android.gms.ads.mediation.MediationRewardedAd;
import com.google.android.gms.ads.mediation.MediationRewardedAdCallback;
import com.google.android.gms.ads.mediation.MediationRewardedAdConfiguration;
import com.google.android.gms.location.LocationRequest;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public class j extends f {

    @VisibleForTesting
    protected static final HashMap<String, WeakReference<j>> c = null;
    private String a;
    private boolean b;

    class a implements AppLovinInitializer.b {
        final /* synthetic */ Bundle a;
        final /* synthetic */ Context b;
        final /* synthetic */ j c;

        a(j r1, Bundle r2, Context r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // com.google.ads.mediation.applovin.AppLovinInitializer.b
        public void onInitializeSuccess(@NonNull String r5) {
            j.b(this.c, AppLovinUtils.retrieveZoneId(this.a));
            j r6 = this.c;
            r6.appLovinSdk = r6.appLovinInitializer.e(this.a, this.b);
            boolean r7 = true;
            String.format("Requesting rewarded video for zone '%s'", new Object[]{j.a(this.c)});
            HashMap<String, WeakReference<j>> r0 = j.c;
            if (r0.containsKey(j.a(this.c)) == true) goto L6;
            r0.put(j.a(this.c), new WeakReference(this.c));
            r7 = false;
        L6:
            if (r7 == false) goto L10;
            AdError r8 = new AdError(LocationRequest.PRIORITY_NO_POWER, "Cannot load multiple rewarded ads with the same Zone ID. Display one ad before attempting to load another.", "com.google.ads.mediation.applovin");
            Log.e(f.TAG, r8.toString());
            this.c.adLoadCallback.onFailure(r8);
            return;
        L10:
            if (Objects.equals(j.a(this.c), "") == false) goto L12;
            j r9 = this.c;
            AppLovinIncentivizedInterstitial r1 = r9.appLovinAdFactory.b(r9.appLovinSdk);
        L13:
            r9.incentivizedInterstitial = r1;
            j r10 = this.c;
            r10.incentivizedInterstitial.preload(r10);
            return;
        L12:
            r9 = this.c;
            r1 = r9.appLovinAdFactory.c(j.a(r9), this.c.appLovinSdk);
            goto L13
        }
    }

    static {
        c = new HashMap();
    }

    protected j(@NonNull MediationRewardedAdConfiguration r1, @NonNull MediationAdLoadCallback<MediationRewardedAd, MediationRewardedAdCallback> r2, @NonNull AppLovinInitializer r3, @NonNull com.google.ads.mediation.applovin.a r4, @NonNull g r5) {
        super(r1, r2, r3, r4, r5);
    }

    static /* synthetic */ String a(j r0) {
        return r0.a;
    }

    static /* synthetic */ String b(j r0, String r1) {
        r0.a = r1;
        return r1;
    }

    @Override // com.google.ads.mediation.applovin.f, com.applovin.sdk.AppLovinAdDisplayListener
    public void adHidden(@NonNull AppLovinAd r3) {
        c.remove(this.a);
        super.adHidden(r3);
    }

    @Override // com.google.ads.mediation.applovin.f, com.applovin.sdk.AppLovinAdLoadListener
    public void adReceived(@NonNull AppLovinAd r3) {
        if (this.b == false) goto L5;
        c.remove(this.a);
    L5:
        super.adReceived(r3);
    }

    @Override // com.google.ads.mediation.applovin.f, com.applovin.sdk.AppLovinAdLoadListener
    public void failedToReceiveAd(int r3) {
        c.remove(this.a);
        super.failedToReceiveAd(r3);
    }

    @Override // com.google.ads.mediation.applovin.f
    public void loadAd() {
        Context r0 = this.adConfiguration.getContext();
        Bundle r1 = this.adConfiguration.getServerParameters();
        String r2 = r1.getString("sdkKey");
        if (TextUtils.isEmpty(r2) == false) goto L7;
        AdError r3 = new AdError(110, "Missing or invalid SDK Key.", "com.applovin.sdk");
        Log.e(f.TAG, r3.toString());
        this.adLoadCallback.onFailure(r3);
        return;
    L7:
        if (AppLovinUtils.isMultiAdsEnabled(r1) == false) goto L9;
        this.b = true;
    L9:
        this.appLovinInitializer.d(r0, r2, new a(this, r1, r0));
    }

    @Override // com.google.android.gms.ads.mediation.MediationRewardedAd
    public void showAd(@NonNull Context r8) {
        this.appLovinSdk.getSettings().setMuted(AppLovinUtils.shouldMuteAudio(this.adConfiguration.getMediationExtras()));
        String r0 = this.a;
        if (r0 == null) goto L6;
        String.format("Showing rewarded video for zone '%s'", new Object[]{r0});
    L6:
        if (this.incentivizedInterstitial.isAdReadyToDisplay() == true) goto L9;
        AdError r9 = new AdError(106, "Ad not ready to show.", "com.google.ads.mediation.applovin");
        Log.e(f.TAG, r9.toString());
        this.rewardedAdCallback.onAdFailedToShow(r9);
        return;
    L9:
        this.incentivizedInterstitial.show(r8, this, this, this, this);
    }
}
