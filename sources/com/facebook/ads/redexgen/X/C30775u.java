package com.facebook.ads.redexgen.X;

import com.facebook.ads.AdError;
import com.facebook.ads.RewardedInterstitialAdExtendedListener;
import com.facebook.ads.RewardedInterstitialAdListener;
import com.facebook.ads.RewardedVideoAdExtendedListener;
import com.facebook.ads.S2SRewardedInterstitialAdListener;
import com.facebook.ads.S2SRewardedVideoAdExtendedListener;
import com.facebook.ads.S2SRewardedVideoAdListener;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.5u, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C30775u implements RewardedVideoAdExtendedListener, S2SRewardedVideoAdListener, S2SRewardedVideoAdExtendedListener {
    public final RewardedInterstitialAdListener A00;

    public C30775u(RewardedInterstitialAdListener r1) {
        this.A00 = r1;
    }

    @Override // com.facebook.ads.AdListener
    public final void onAdClicked(com.facebook.ads.Ad r2) {
        this.A00.onAdClicked(r2);
    }

    @Override // com.facebook.ads.AdListener
    public final void onAdLoaded(com.facebook.ads.Ad r2) {
        this.A00.onAdLoaded(r2);
    }

    @Override // com.facebook.ads.AdListener
    public final void onError(com.facebook.ads.Ad r2, AdError r3) {
        this.A00.onError(r2, r3);
    }

    @Override // com.facebook.ads.AdListener
    public final void onLoggingImpression(com.facebook.ads.Ad r2) {
        this.A00.onLoggingImpression(r2);
    }

    @Override // com.facebook.ads.S2SRewardedVideoAdListener
    public final void onRewardServerFailed() {
        RewardedInterstitialAdListener r1 = this.A00;
        if ((r1 instanceof S2SRewardedInterstitialAdListener) == false) goto L6;
        ((S2SRewardedInterstitialAdListener) r1).onRewardServerFailed();
        return;
    }

    @Override // com.facebook.ads.S2SRewardedVideoAdListener
    public final void onRewardServerSuccess() {
        RewardedInterstitialAdListener r1 = this.A00;
        if ((r1 instanceof S2SRewardedInterstitialAdListener) == false) goto L6;
        ((S2SRewardedInterstitialAdListener) r1).onRewardServerSuccess();
        return;
    }

    @Override // com.facebook.ads.RewardedVideoAdExtendedListener
    public final void onRewardedVideoActivityDestroyed() {
        RewardedInterstitialAdListener r1 = this.A00;
        if ((r1 instanceof RewardedInterstitialAdExtendedListener) == false) goto L6;
        ((RewardedInterstitialAdExtendedListener) r1).onRewardedInterstitialActivityDestroyed();
        return;
    }

    @Override // com.facebook.ads.RewardedVideoAdListener
    public final void onRewardedVideoClosed() {
        this.A00.onRewardedInterstitialClosed();
    }

    @Override // com.facebook.ads.RewardedVideoAdListener
    public final void onRewardedVideoCompleted() {
        this.A00.onRewardedInterstitialCompleted();
    }
}
