package com.google.android.gms.ads.search;

import android.os.Bundle;
import com.google.android.gms.ads.internal.client.zzdw;
import com.google.android.gms.ads.mediation.NetworkExtras;

/* JADX INFO: loaded from: classes2.dex */
public final class zzb {
    private final zzdw zza;
    private String zzb;

    public zzb() {
        this.zza = new zzdw();
    }

    static /* bridge */ /* synthetic */ zzdw zza(zzb r0) {
        return r0.zza;
    }

    static /* bridge */ /* synthetic */ String zzf(zzb r0) {
        return r0.zzb;
    }

    public final zzb zzb(Class r2, Bundle r3) {
        this.zza.zzo(r2, r3);
        return this;
    }

    public final zzb zzc(NetworkExtras r2) {
        this.zza.zzs(r2);
        return this;
    }

    public final zzb zzd(Class r2, Bundle r3) {
        this.zza.zzr(r2, r3);
        return this;
    }

    public final zzb zze(String r1) {
        this.zzb = r1;
        return this;
    }
}
