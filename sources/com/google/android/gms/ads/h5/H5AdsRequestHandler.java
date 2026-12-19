package com.google.android.gms.ads.h5;

import android.content.Context;
import androidx.annotation.NonNull;
import com.google.android.gms.internal.ads.zzbmv;

/* JADX INFO: loaded from: classes2.dex */
public final class H5AdsRequestHandler {
    private final zzbmv zza;

    public H5AdsRequestHandler(@NonNull Context r2, @NonNull OnH5AdsEventListener r3) {
        this.zza = new zzbmv(r2, r3);
    }

    public void clearAdObjects() {
        this.zza.zza();
    }

    public boolean handleH5AdsRequest(@NonNull String r2) {
        return this.zza.zzb(r2);
    }

    public boolean shouldInterceptRequest(@NonNull String r1) {
        return zzbmv.zzc(r1);
    }
}
