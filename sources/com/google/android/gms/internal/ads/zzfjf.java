package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
final class zzfjf {
    private final zzfje zza;
    private int zzb;
    private int zzc;
    private int zzd;
    private int zze;
    private int zzf;

    zzfjf() {
        this.zza = new zzfje();
    }

    public final zzfje zza() {
        zzfje r0 = this.zza;
        zzfje r1 = r0.zza();
        r0.zza = false;
        r0.zzb = false;
        return r1;
    }

    public final String zzb() {
        return "\n\tPool does not exist: " + this.zzd + "\n\tNew pools created: " + this.zzb + "\n\tPools removed: " + this.zzc + "\n\tEntries added: " + this.zzf + "\n\tNo entries retrieved: " + this.zze + "\n";
    }

    public final void zzc() {
        this.zzf++;
    }

    public final void zzd() {
        this.zzb++;
        this.zza.zza = true;
    }

    public final void zze() {
        this.zze++;
    }

    public final void zzf() {
        this.zzd++;
    }

    public final void zzg() {
        this.zzc++;
        this.zza.zzb = true;
    }
}
