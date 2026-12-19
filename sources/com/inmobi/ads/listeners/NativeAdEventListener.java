package com.inmobi.ads.listeners;

import androidx.annotation.NonNull;
import com.inmobi.ads.AdMetaInfo;
import com.inmobi.ads.InMobiAdRequestStatus;
import com.inmobi.ads.InMobiNative;
import com.inmobi.media.l;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public abstract class NativeAdEventListener extends l<InMobiNative> {
    public NativeAdEventListener() {
    }

    public void onAdClicked(@NonNull InMobiNative r1) {
    }

    @Override // com.inmobi.media.l
    public /* bridge */ /* synthetic */ void onAdClicked(@NonNull InMobiNative r1, Map r2) {
        super.onAdClicked(r1, r2);
    }

    @Override // com.inmobi.media.l
    public /* bridge */ /* synthetic */ void onAdFetchSuccessful(@NonNull InMobiNative r1, @NonNull AdMetaInfo r2) {
        super.onAdFetchSuccessful(r1, r2);
    }

    public void onAdFullScreenDismissed(@NonNull InMobiNative r1) {
    }

    public void onAdFullScreenDisplayed(@NonNull InMobiNative r1) {
    }

    public void onAdFullScreenWillDisplay(@NonNull InMobiNative r1) {
    }

    @Deprecated
    public void onAdImpressed(@NonNull InMobiNative r1) {
    }

    @Override // com.inmobi.media.l
    public /* bridge */ /* synthetic */ void onAdImpression(@NonNull InMobiNative r1) {
        super.onAdImpression(r1);
    }

    @Override // com.inmobi.media.l
    public /* bridge */ /* synthetic */ void onAdLoadFailed(@NonNull InMobiNative r1, @NonNull InMobiAdRequestStatus r2) {
        super.onAdLoadFailed(r1, r2);
    }

    @Override // com.inmobi.media.l
    public /* bridge */ /* synthetic */ void onAdLoadSucceeded(@NonNull InMobiNative r1, @NonNull AdMetaInfo r2) {
        super.onAdLoadSucceeded(r1, r2);
    }

    public void onAdStatusChanged(@NonNull InMobiNative r1) {
    }

    @Override // com.inmobi.media.l
    public /* bridge */ /* synthetic */ void onRequestPayloadCreated(byte[] r1) {
        super.onRequestPayloadCreated(r1);
    }

    @Override // com.inmobi.media.l
    public /* bridge */ /* synthetic */ void onRequestPayloadCreationFailed(@NonNull InMobiAdRequestStatus r1) {
        super.onRequestPayloadCreationFailed(r1);
    }

    public void onUserWillLeaveApplication(@NonNull InMobiNative r1) {
    }
}
