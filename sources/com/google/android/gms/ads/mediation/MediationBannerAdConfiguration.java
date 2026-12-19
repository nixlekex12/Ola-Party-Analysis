package com.google.android.gms.ads.mediation;

import android.content.Context;
import android.location.Location;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.AdSize;
import javax.annotation.ParametersAreNonnullByDefault;

/* JADX INFO: loaded from: classes2.dex */
@ParametersAreNonnullByDefault
public class MediationBannerAdConfiguration extends MediationAdConfiguration {
    private final AdSize zza;

    public MediationBannerAdConfiguration(@NonNull Context r12, @NonNull String r13, @NonNull Bundle r14, @NonNull Bundle r15, boolean r16, @Nullable Location r17, int r18, int r19, @NonNull String r20, @NonNull AdSize r21, @NonNull String r22) {
        super(r12, r13, r14, r15, r16, r17, r18, r19, r20, r22);
        this.zza = r21;
    }

    @NonNull
    public AdSize getAdSize() {
        return this.zza;
    }
}
