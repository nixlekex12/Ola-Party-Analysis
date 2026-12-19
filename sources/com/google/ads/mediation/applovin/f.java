package com.google.ads.mediation.applovin;

import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.applovin.adview.AppLovinIncentivizedInterstitial;
import com.applovin.mediation.AppLovinUtils;
import com.applovin.sdk.AppLovinAd;
import com.applovin.sdk.AppLovinAdClickListener;
import com.applovin.sdk.AppLovinAdDisplayListener;
import com.applovin.sdk.AppLovinAdLoadListener;
import com.applovin.sdk.AppLovinAdRewardListener;
import com.applovin.sdk.AppLovinAdVideoPlaybackListener;
import com.applovin.sdk.AppLovinSdk;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.mediation.MediationAdLoadCallback;
import com.google.android.gms.ads.mediation.MediationRewardedAd;
import com.google.android.gms.ads.mediation.MediationRewardedAdCallback;
import com.google.android.gms.ads.mediation.MediationRewardedAdConfiguration;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public abstract class f implements MediationRewardedAd, AppLovinAdLoadListener, AppLovinAdRewardListener, AppLovinAdDisplayListener, AppLovinAdClickListener, AppLovinAdVideoPlaybackListener {
    protected static final String TAG = "f";
    protected final MediationRewardedAdConfiguration adConfiguration;
    protected final MediationAdLoadCallback<MediationRewardedAd, MediationRewardedAdCallback> adLoadCallback;
    protected final com.google.ads.mediation.applovin.a appLovinAdFactory;
    protected final AppLovinInitializer appLovinInitializer;

    @Nullable
    protected AppLovinSdk appLovinSdk;
    protected final g appLovinSdkUtilsWrapper;
    private boolean fullyWatched;

    @Nullable
    protected AppLovinIncentivizedInterstitial incentivizedInterstitial;
    private e rewardItem;

    @Nullable
    protected MediationRewardedAdCallback rewardedAdCallback;

    class a implements Runnable {
        final /* synthetic */ f a;

        a(f r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            f r0 = this.a;
            r0.rewardedAdCallback = r0.adLoadCallback.onSuccess(r0);
        }
    }

    class b implements Runnable {
        final /* synthetic */ AdError a;
        final /* synthetic */ f b;

        b(f r1, AdError r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.b.adLoadCallback.onFailure(this.a);
        }
    }

    static {
    }

    protected f(@NonNull MediationRewardedAdConfiguration r1, @NonNull MediationAdLoadCallback<MediationRewardedAd, MediationRewardedAdCallback> r2, @NonNull AppLovinInitializer r3, @NonNull com.google.ads.mediation.applovin.a r4, @NonNull g r5) {
        this.adConfiguration = r1;
        this.adLoadCallback = r2;
        this.appLovinInitializer = r3;
        this.appLovinAdFactory = r4;
        this.appLovinSdkUtilsWrapper = r5;
    }

    @Override // com.applovin.sdk.AppLovinAdClickListener
    public void adClicked(@NonNull AppLovinAd r1) {
        MediationRewardedAdCallback r2 = this.rewardedAdCallback;
        if (r2 == null) goto L6;
        r2.reportAdClicked();
        return;
    }

    @Override // com.applovin.sdk.AppLovinAdDisplayListener
    public void adDisplayed(@NonNull AppLovinAd r1) {
        MediationRewardedAdCallback r2 = this.rewardedAdCallback;
        if (r2 != null) goto L5;
        return;
    L5:
        r2.onAdOpened();
        this.rewardedAdCallback.reportAdImpression();
    }

    @Override // com.applovin.sdk.AppLovinAdDisplayListener
    public void adHidden(@NonNull AppLovinAd r2) {
        MediationRewardedAdCallback r3 = this.rewardedAdCallback;
        if (r3 != null) goto L6;
        return;
    L6:
        if (this.fullyWatched == false) goto L8;
        r3.onUserEarnedReward(this.rewardItem);
    L8:
        this.rewardedAdCallback.onAdClosed();
    }

    public void adReceived(@NonNull AppLovinAd r5) {
        Log.i(TAG, "Rewarded video did load ad: " + r5.getAdIdNumber());
        this.appLovinSdkUtilsWrapper.a(new a(this));
    }

    @Override // com.applovin.sdk.AppLovinAdLoadListener
    public void failedToReceiveAd(int r3) {
        AdError r4 = AppLovinUtils.getAdError(r3);
        Log.w(TAG, r4.toString());
        this.appLovinSdkUtilsWrapper.a(new b(this, r4));
    }

    public abstract void loadAd();

    @Override // com.applovin.sdk.AppLovinAdRewardListener
    public void userOverQuota(AppLovinAd r3, Map<String, String> r4) {
        Log.e(TAG, "Rewarded video validation request for ad did exceed quota with response: " + r4);
    }

    @Override // com.applovin.sdk.AppLovinAdRewardListener
    public void userRewardRejected(AppLovinAd r3, Map<String, String> r4) {
        Log.e(TAG, "Rewarded video validation request was rejected with response: " + r4);
    }

    @Override // com.applovin.sdk.AppLovinAdRewardListener
    public void userRewardVerified(AppLovinAd r3, Map<String, String> r4) {
        String r5 = r4.get("currency");
        this.rewardItem = new e((int) Double.parseDouble(r4.get("amount")), r5);
    }

    @Override // com.applovin.sdk.AppLovinAdRewardListener
    public void validationRequestFailed(AppLovinAd r3, int r4) {
        Log.e(TAG, "Rewarded video validation request for ad failed with error code: " + r4);
    }

    @Override // com.applovin.sdk.AppLovinAdVideoPlaybackListener
    public void videoPlaybackBegan(AppLovinAd r1) {
        MediationRewardedAdCallback r2 = this.rewardedAdCallback;
        if (r2 == null) goto L6;
        r2.onVideoStart();
        return;
    }

    @Override // com.applovin.sdk.AppLovinAdVideoPlaybackListener
    public void videoPlaybackEnded(AppLovinAd r1, double r2, boolean r4) {
        this.fullyWatched = r4;
        MediationRewardedAdCallback r3 = this.rewardedAdCallback;
        if (r3 == null) goto L7;
        if (r4 == false) goto L8;
        r3.onVideoComplete();
        return;
    L8:
        return;
    }
}
