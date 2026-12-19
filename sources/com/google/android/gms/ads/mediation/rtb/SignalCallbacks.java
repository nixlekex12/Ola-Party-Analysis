package com.google.android.gms.ads.mediation.rtb;

import androidx.annotation.NonNull;
import com.google.android.gms.ads.AdError;
import javax.annotation.ParametersAreNonnullByDefault;

/* JADX INFO: loaded from: classes2.dex */
@ParametersAreNonnullByDefault
public interface SignalCallbacks {
    void onFailure(@NonNull AdError r1);

    @Deprecated
    void onFailure(@NonNull String r1);

    void onSuccess(@NonNull String r1);
}
