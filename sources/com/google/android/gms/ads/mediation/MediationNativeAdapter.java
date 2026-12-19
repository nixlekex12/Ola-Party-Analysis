package com.google.android.gms.ads.mediation;

import android.content.Context;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public interface MediationNativeAdapter extends MediationAdapter {
    void requestNativeAd(@NonNull Context r1, @NonNull MediationNativeListener r2, @NonNull Bundle r3, @NonNull NativeMediationAdRequest r4, @Nullable Bundle r5);
}
