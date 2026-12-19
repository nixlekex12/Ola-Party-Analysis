package com.inmobi.ads.listeners;

import androidx.annotation.NonNull;
import com.inmobi.ads.AdMetaInfo;
import com.inmobi.ads.InMobiAdRequestStatus;
import com.inmobi.ads.InMobiInterstitial;
import com.inmobi.media.l;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public abstract class InterstitialAdEventListener extends l<InMobiInterstitial> {
    public InterstitialAdEventListener() {
    }

    @Override // com.inmobi.media.l
    public /* bridge */ /* synthetic */ void onAdClicked(@NonNull InMobiInterstitial r1, Map r2) {
        super.onAdClicked(r1, r2);
    }

    public void onAdDismissed(@NonNull InMobiInterstitial r1) {
    }

    public void onAdDisplayFailed(@NonNull InMobiInterstitial r1) {
    }

    public void onAdDisplayed(@NonNull InMobiInterstitial r1, @NonNull AdMetaInfo r2) {
    }

    public void onAdFetchFailed(@NonNull InMobiInterstitial r1, @NonNull InMobiAdRequestStatus r2) {
    }

    @Override // com.inmobi.media.l
    public /* bridge */ /* synthetic */ void onAdFetchSuccessful(@NonNull InMobiInterstitial r1, @NonNull AdMetaInfo r2) {
        super.onAdFetchSuccessful(r1, r2);
    }

    @Override // com.inmobi.media.l
    public /* bridge */ /* synthetic */ void onAdImpression(@NonNull InMobiInterstitial r1) {
        super.onAdImpression(r1);
    }

    @Override // com.inmobi.media.l
    public /* bridge */ /* synthetic */ void onAdLoadFailed(@NonNull InMobiInterstitial r1, @NonNull InMobiAdRequestStatus r2) {
        super.onAdLoadFailed(r1, r2);
    }

    @Override // com.inmobi.media.l
    public /* bridge */ /* synthetic */ void onAdLoadSucceeded(@NonNull InMobiInterstitial r1, @NonNull AdMetaInfo r2) {
        super.onAdLoadSucceeded(r1, r2);
    }

    public void onAdWillDisplay(@NonNull InMobiInterstitial r1) {
    }

    @Override // com.inmobi.media.l
    public /* bridge */ /* synthetic */ void onRequestPayloadCreated(byte[] r1) {
        super.onRequestPayloadCreated(r1);
    }

    @Override // com.inmobi.media.l
    public /* bridge */ /* synthetic */ void onRequestPayloadCreationFailed(@NonNull InMobiAdRequestStatus r1) {
        super.onRequestPayloadCreationFailed(r1);
    }

    public void onRewardsUnlocked(@NonNull InMobiInterstitial r1, Map<Object, Object> r2) {
    }

    public void onUserLeftApplication(@NonNull InMobiInterstitial r1) {
    }
}
