package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
final class zzabe {
    private zzabd zza;
    private zzabd zzb;
    private boolean zzc;
    private long zzd;
    private int zze;

    public zzabe() {
        this.zza = new zzabd();
        this.zzb = new zzabd();
        this.zzd = -9223372036854775807L;
    }

    public final float zza() {
        if (this.zza.zzf() == true) goto L5;
        return -1.0f;
    L5:
        return (float) (1.0E9d / this.zza.zza());
    }

    public final int zzb() {
        return this.zze;
    }

    public final long zzc() {
        if (this.zza.zzf() == true) goto L5;
        return -9223372036854775807L;
    L5:
        return this.zza.zza();
    }

    public final long zzd() {
        if (this.zza.zzf() == true) goto L5;
        return -9223372036854775807L;
    L5:
        return this.zza.zzb();
    }

    public final void zze(long r8) {
        this.zza.zzc(r8);
        int r2 = 0;
        if (this.zza.zzf() == false) goto L6;
        this.zzc = false;
    L14:
        if (this.zzc == true) goto L16;
    L18:
        this.zzd = r8;
        if (this.zza.zzf() == true) goto L22;
        r2 = this.zze + 1;
    L22:
        this.zze = r2;
        return;
    L16:
        if (this.zzb.zzf() == false) goto L18;
        zzabd r0 = this.zza;
        this.zza = this.zzb;
        this.zzb = r0;
        this.zzc = false;
        goto L18
    L6:
        if (this.zzd == (-9223372036854775807L)) goto L14;
        if (this.zzc == true) goto L10;
    L11:
        this.zzb.zzd();
        this.zzb.zzc(this.zzd);
    L12:
        this.zzc = true;
        this.zzb.zzc(r8);
        goto L14
    L10:
        if (this.zzb.zze() == false) goto L12;
        goto L11
    }

    public final void zzf() {
        this.zza.zzd();
        this.zzb.zzd();
        this.zzc = false;
        this.zzd = -9223372036854775807L;
        this.zze = 0;
    }

    public final boolean zzg() {
        return this.zza.zzf();
    }
}
