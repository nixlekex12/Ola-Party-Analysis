package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Bundle;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class zzcyt {
    private Context zza;
    private zzfho zzb;
    private Bundle zzc;

    @Nullable
    private zzfhg zzd;

    @Nullable
    private zzcyn zze;

    @Nullable
    private zzehq zzf;

    public zzcyt() {
    }

    static /* bridge */ /* synthetic */ Context zza(zzcyt r0) {
        return r0.zza;
    }

    static /* bridge */ /* synthetic */ Bundle zzb(zzcyt r0) {
        return r0.zzc;
    }

    static /* bridge */ /* synthetic */ zzcyn zzc(zzcyt r0) {
        return r0.zze;
    }

    static /* bridge */ /* synthetic */ zzehq zzk(zzcyt r0) {
        return r0.zzf;
    }

    static /* bridge */ /* synthetic */ zzfhg zzl(zzcyt r0) {
        return r0.zzd;
    }

    static /* bridge */ /* synthetic */ zzfho zzm(zzcyt r0) {
        return r0.zzb;
    }

    public final zzcyt zzd(@Nullable zzehq r1) {
        this.zzf = r1;
        return this;
    }

    public final zzcyt zze(Context r1) {
        this.zza = r1;
        return this;
    }

    public final zzcyt zzf(Bundle r1) {
        this.zzc = r1;
        return this;
    }

    public final zzcyt zzg(@Nullable zzcyn r1) {
        this.zze = r1;
        return this;
    }

    public final zzcyt zzh(zzfhg r1) {
        this.zzd = r1;
        return this;
    }

    public final zzcyt zzi(zzfho r1) {
        this.zzb = r1;
        return this;
    }

    public final zzcyv zzj() {
        return new zzcyv(this, null);
    }
}
