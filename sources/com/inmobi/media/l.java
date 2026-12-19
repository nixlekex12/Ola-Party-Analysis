package com.inmobi.media;

import androidx.annotation.NonNull;
import com.inmobi.ads.AdMetaInfo;
import com.inmobi.ads.InMobiAdRequestStatus;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public abstract class l<T> {
    public l() {
    }

    public void onAdClicked(@NonNull T r1, Map<Object, Object> r2) {
    }

    public void onAdFetchSuccessful(@NonNull T r1, @NonNull AdMetaInfo r2) {
    }

    public void onAdImpression(@NonNull T r1) {
    }

    public void onAdLoadFailed(@NonNull T r1, @NonNull InMobiAdRequestStatus r2) {
    }

    public void onAdLoadSucceeded(@NonNull T r1, @NonNull AdMetaInfo r2) {
    }

    public void onRequestPayloadCreated(byte[] r1) {
    }

    public void onRequestPayloadCreationFailed(@NonNull InMobiAdRequestStatus r1) {
    }
}
