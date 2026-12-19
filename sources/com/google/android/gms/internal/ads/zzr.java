package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class zzr {
    private int zza;
    private int zzb;
    private int zzc;

    @Nullable
    private byte[] zzd;
    private int zze;
    private int zzf;

    public zzr() {
        this.zza = -1;
        this.zzb = -1;
        this.zzc = -1;
        this.zze = -1;
        this.zzf = -1;
    }

    /* synthetic */ zzr(zzt r1, zzq r2) {
        this.zza = r1.zzd;
        this.zzb = r1.zze;
        this.zzc = r1.zzf;
        this.zzd = r1.zzg;
        this.zze = r1.zzh;
        this.zzf = r1.zzi;
    }

    public final zzr zza(int r1) {
        this.zzf = r1;
        return this;
    }

    public final zzr zzb(int r1) {
        this.zzb = r1;
        return this;
    }

    public final zzr zzc(int r1) {
        this.zza = r1;
        return this;
    }

    public final zzr zzd(int r1) {
        this.zzc = r1;
        return this;
    }

    public final zzr zze(@Nullable byte[] r1) {
        this.zzd = r1;
        return this;
    }

    public final zzr zzf(int r1) {
        this.zze = r1;
        return this;
    }

    public final zzt zzg() {
        return new zzt(this.zza, this.zzb, this.zzc, this.zzd, this.zze, this.zzf, null);
    }
}
