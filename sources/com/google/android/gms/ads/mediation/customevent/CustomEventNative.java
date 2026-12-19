package com.google.android.gms.ads.mediation.customevent;

import android.content.Context;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.mediation.NativeMediationAdRequest;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public interface CustomEventNative extends CustomEvent {
    void requestNativeAd(@NonNull Context r1, @NonNull CustomEventNativeListener r2, @Nullable String r3, @NonNull NativeMediationAdRequest r4, @Nullable Bundle r5);
}
