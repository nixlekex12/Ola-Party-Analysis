package com.inmobi.ads.listeners;

import androidx.annotation.NonNull;
import com.inmobi.ads.AdMetaInfo;
import com.inmobi.ads.InMobiAdRequestStatus;
import com.inmobi.ads.InMobiBanner;
import com.inmobi.media.l;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public abstract class BannerAdEventListener extends l<InMobiBanner> {
    public BannerAdEventListener() {
    }

    @Override // com.inmobi.media.l
    public /* bridge */ /* synthetic */ void onAdClicked(@NonNull InMobiBanner r1, Map r2) {
        super.onAdClicked(r1, r2);
    }

    public void onAdDismissed(@NonNull InMobiBanner r1) {
    }

    public void onAdDisplayed(@NonNull InMobiBanner r1) {
    }

    public void onAdFetchFailed(@NonNull InMobiBanner r1, @NonNull InMobiAdRequestStatus r2) {
    }

    @Override // com.inmobi.media.l
    public /* bridge */ /* synthetic */ void onAdFetchSuccessful(@NonNull InMobiBanner r1, @NonNull AdMetaInfo r2) {
        super.onAdFetchSuccessful(r1, r2);
    }

    @Override // com.inmobi.media.l
    public /* bridge */ /* synthetic */ void onAdImpression(@NonNull InMobiBanner r1) {
        super.onAdImpression(r1);
    }

    @Override // com.inmobi.media.l
    public /* bridge */ /* synthetic */ void onAdLoadFailed(@NonNull InMobiBanner r1, @NonNull InMobiAdRequestStatus r2) {
        super.onAdLoadFailed(r1, r2);
    }

    @Override // com.inmobi.media.l
    public /* bridge */ /* synthetic */ void onAdLoadSucceeded(@NonNull InMobiBanner r1, @NonNull AdMetaInfo r2) {
        super.onAdLoadSucceeded(r1, r2);
    }

    @Override // com.inmobi.media.l
    public /* bridge */ /* synthetic */ void onRequestPayloadCreated(byte[] r1) {
        super.onRequestPayloadCreated(r1);
    }

    @Override // com.inmobi.media.l
    public /* bridge */ /* synthetic */ void onRequestPayloadCreationFailed(@NonNull InMobiAdRequestStatus r1) {
        super.onRequestPayloadCreationFailed(r1);
    }

    public void onRewardsUnlocked(@NonNull InMobiBanner r1, Map<Object, Object> r2) {
    }

    public void onUserLeftApplication(@NonNull InMobiBanner r1) {
    }
}
