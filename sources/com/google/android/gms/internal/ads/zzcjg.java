package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes3.dex */
public final class zzcjg {
    private final VersionInfoParcel zza;
    private final Context zzb;
    private final long zzc;
    private final WeakReference zzd;

    /* synthetic */ zzcjg(zzcje r1, zzcjf r2) {
        this.zza = zzcje.zzc(r1);
        this.zzb = zzcje.zzb(r1);
        this.zzd = zzcje.zzg(r1);
        this.zzc = zzcje.zza(r1);
    }

    final long zza() {
        return this.zzc;
    }

    final Context zzb() {
        return this.zzb;
    }

    public final com.google.android.gms.ads.internal.zzj zzc() {
        return new com.google.android.gms.ads.internal.zzj(this.zzb, this.zza);
    }

    final zzbhd zzd() {
        return new zzbhd(this.zzb);
    }

    final VersionInfoParcel zze() {
        return this.zza;
    }

    final String zzf() {
        com.google.android.gms.ads.internal.util.zzt r0 = com.google.android.gms.ads.internal.zzu.zzp();
        VersionInfoParcel r1 = this.zza;
        return r0.zzc(this.zzb, r1.afmaVersion);
    }

    final WeakReference zzg() {
        return this.zzd;
    }
}
