package com.google.android.gms.ads.mediation.rtb;

import android.content.Context;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.AdSize;
import com.google.android.gms.ads.mediation.MediationConfiguration;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class RtbSignalData {
    private final Context zza;
    private final List zzb;
    private final Bundle zzc;

    @Nullable
    private final AdSize zzd;

    public RtbSignalData(@NonNull Context r1, @NonNull List<MediationConfiguration> r2, @NonNull Bundle r3, @Nullable AdSize r4) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
        this.zzd = r4;
    }

    @Nullable
    public AdSize getAdSize() {
        return this.zzd;
    }

    @Nullable
    @Deprecated
    public MediationConfiguration getConfiguration() {
        List r0 = this.zzb;
        if (r0 != null) goto L5;
        return null;
    L5:
        if (r0.size() > 0) goto L7;
        return null;
    L7:
        return (MediationConfiguration) this.zzb.get(0);
    }

    @NonNull
    public List<MediationConfiguration> getConfigurations() {
        return this.zzb;
    }

    @NonNull
    public Context getContext() {
        return this.zza;
    }

    @NonNull
    public Bundle getNetworkExtras() {
        return this.zzc;
    }
}
