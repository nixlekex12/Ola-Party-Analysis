package com.google.android.gms.ads.mediation;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.AdSize;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public interface MediationBannerAdapter extends MediationAdapter {
    @NonNull
    View getBannerView();

    void requestBannerAd(@NonNull Context r1, @NonNull MediationBannerListener r2, @NonNull Bundle r3, @NonNull AdSize r4, @NonNull MediationAdRequest r5, @Nullable Bundle r6);
}
