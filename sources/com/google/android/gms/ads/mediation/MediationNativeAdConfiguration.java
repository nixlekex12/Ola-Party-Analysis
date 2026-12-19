package com.google.android.gms.ads.mediation;

import android.content.Context;
import android.location.Location;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.nativead.NativeAdOptions;
import com.google.android.gms.internal.ads.zzbhk;
import javax.annotation.ParametersAreNonnullByDefault;

/* JADX INFO: loaded from: classes2.dex */
@ParametersAreNonnullByDefault
public class MediationNativeAdConfiguration extends MediationAdConfiguration {

    @Nullable
    private final zzbhk zza;

    public MediationNativeAdConfiguration(Context r1, String r2, Bundle r3, Bundle r4, boolean r5, @Nullable Location r6, int r7, int r8, @Nullable String r9, String r10, @Nullable zzbhk r11) {
        super(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10);
        this.zza = r11;
    }

    @NonNull
    public NativeAdOptions getNativeAdOptions() {
        return zzbhk.zza(this.zza);
    }
}
