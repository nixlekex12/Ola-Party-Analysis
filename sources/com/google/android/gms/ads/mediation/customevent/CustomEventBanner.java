package com.google.android.gms.ads.mediation.customevent;

import android.content.Context;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.AdSize;
import com.google.android.gms.ads.mediation.MediationAdRequest;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public interface CustomEventBanner extends CustomEvent {
    void requestBannerAd(@NonNull Context r1, @NonNull CustomEventBannerListener r2, @Nullable String r3, @NonNull AdSize r4, @NonNull MediationAdRequest r5, @Nullable Bundle r6);
}
