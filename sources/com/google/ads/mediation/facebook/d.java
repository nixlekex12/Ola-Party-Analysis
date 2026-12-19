package com.google.ads.mediation.facebook;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import com.facebook.ads.Ad;
import com.facebook.ads.AdExperienceType;
import com.facebook.ads.ExtraHints;
import com.facebook.ads.RewardedVideoAd;
import com.facebook.ads.RewardedVideoAdExtendedListener;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.mediation.MediationAdLoadCallback;
import com.google.android.gms.ads.mediation.MediationRewardedAd;
import com.google.android.gms.ads.mediation.MediationRewardedAdCallback;
import com.google.android.gms.ads.mediation.MediationRewardedAdConfiguration;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes2.dex */
public class d implements MediationRewardedAd, RewardedVideoAdExtendedListener {
    private final MediationRewardedAdConfiguration a;
    private final MediationAdLoadCallback<MediationRewardedAd, MediationRewardedAdCallback> b;
    private RewardedVideoAd c;
    private final AtomicBoolean d;
    private MediationRewardedAdCallback f;
    private final AtomicBoolean g;
    private final g h;

    public d(MediationRewardedAdConfiguration r2, MediationAdLoadCallback<MediationRewardedAd, MediationRewardedAdCallback> r3, g r4) {
        this.d = new AtomicBoolean();
        this.g = new AtomicBoolean();
        this.a = r2;
        this.b = r3;
        this.h = r4;
    }

    @NonNull
    AdExperienceType a() {
        return AdExperienceType.AD_EXPERIENCE_TYPE_REWARDED;
    }

    public void b() {
        Context r0 = this.a.getContext();
        String r1 = FacebookMediationAdapter.getPlacementID(this.a.getServerParameters());
        if (TextUtils.isEmpty(r1) == false) goto L6;
        AdError r2 = new AdError(101, "Failed to request ad. PlacementID is null or empty.", "com.google.ads.mediation.facebook");
        Log.e(FacebookMediationAdapter.TAG, r2.getMessage());
        this.b.onFailure(r2);
        return;
    L6:
        FacebookMediationAdapter.setMixedAudience(this.a);
        this.c = this.h.d(r0, r1);
        if (TextUtils.isEmpty(this.a.getWatermark()) == true) goto L9;
        this.c.setExtraHints(new ExtraHints.Builder().mediationData(this.a.getWatermark()).build());
    L9:
        RewardedVideoAd r3 = this.c;
        r3.loadAd(r3.buildLoadAdConfig().withAdListener(this).withBid(this.a.getBidResponse()).withAdExperience(a()).build());
    }

    @Override // com.facebook.ads.AdListener
    public void onAdClicked(Ad r1) {
        MediationRewardedAdCallback r2 = this.f;
        if (r2 == null) goto L6;
        r2.reportAdClicked();
        return;
    }

    @Override // com.facebook.ads.AdListener
    public void onAdLoaded(Ad r1) {
        MediationAdLoadCallback<MediationRewardedAd, MediationRewardedAdCallback> r2 = this.b;
        if (r2 == null) goto L6;
        this.f = r2.onSuccess(this);
        return;
    }

    @Override // com.facebook.ads.AdListener
    public void onError(Ad r2, com.facebook.ads.AdError r3) {
        AdError r4 = FacebookMediationAdapter.getAdError(r3);
        if (this.d.get() == false) goto L7;
        Log.w(FacebookMediationAdapter.TAG, r4.getMessage());
        MediationRewardedAdCallback r5 = this.f;
        if (r5 == null) goto L10;
        r5.onAdFailedToShow(r4);
    L10:
        this.c.destroy();
        return;
    L7:
        Log.w(FacebookMediationAdapter.TAG, r4.getMessage());
        MediationAdLoadCallback<MediationRewardedAd, MediationRewardedAdCallback> r6 = this.b;
        if (r6 == null) goto L10;
        r6.onFailure(r4);
        goto L10
    }

    @Override // com.facebook.ads.AdListener
    public void onLoggingImpression(Ad r1) {
        MediationRewardedAdCallback r2 = this.f;
        if (r2 == null) goto L6;
        r2.reportAdImpression();
        return;
    }

    @Override // com.facebook.ads.RewardedVideoAdExtendedListener
    public void onRewardedVideoActivityDestroyed() {
        if (this.g.getAndSet(true) == true) goto L7;
        MediationRewardedAdCallback r0 = this.f;
        if (r0 == null) goto L7;
        r0.onAdClosed();
    L7:
        RewardedVideoAd r1 = this.c;
        if (r1 == null) goto L11;
        r1.destroy();
        return;
    }

    @Override // com.facebook.ads.RewardedVideoAdListener
    public void onRewardedVideoClosed() {
        if (this.g.getAndSet(true) == true) goto L7;
        MediationRewardedAdCallback r0 = this.f;
        if (r0 == null) goto L7;
        r0.onAdClosed();
    L7:
        RewardedVideoAd r1 = this.c;
        if (r1 == null) goto L11;
        r1.destroy();
        return;
    }

    @Override // com.facebook.ads.RewardedVideoAdListener
    public void onRewardedVideoCompleted() {
        this.f.onVideoComplete();
        this.f.onUserEarnedReward(new c());
    }

    @Override // com.google.android.gms.ads.mediation.MediationRewardedAd
    public void showAd(@NonNull Context r4) {
        this.d.set(true);
        if (this.c.show() == true) goto L9;
        AdError r5 = new AdError(110, "Failed to present rewarded ad.", "com.google.ads.mediation.facebook");
        Log.w(FacebookMediationAdapter.TAG, r5.getMessage());
        MediationRewardedAdCallback r0 = this.f;
        if (r0 == null) goto L7;
        r0.onAdFailedToShow(r5);
    L7:
        this.c.destroy();
        return;
    L9:
        MediationRewardedAdCallback r6 = this.f;
        if (r6 == null) goto L13;
        r6.onVideoStart();
        this.f.onAdOpened();
        return;
    }
}
