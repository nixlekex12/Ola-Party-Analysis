package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
public final class zzdqo {
    private final zzczj zza;
    private final zzdas zzb;
    private final zzdbf zzc;
    private final zzdbr zzd;
    private final zzdef zze;
    private final zzfgt zzf;
    private final zzfgw zzg;
    private final zzcqd zzh;

    public zzdqo(zzczj r1, zzdas r2, zzdbf r3, zzdbr r4, zzdef r5, zzfgt r6, zzfgw r7, zzcqd r8) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
        this.zzd = r4;
        this.zze = r5;
        this.zzf = r6;
        this.zzg = r7;
        this.zzh = r8;
    }

    public final void zza(zzdqs r8) {
        final zzdas r0 = this.zzb;
        zzdqf r1 = zzdqs.zzb(r8);
        Objects.requireNonNull(r0);
        com.google.android.gms.ads.internal.overlay.zzaa r6 = new zzdqn(r0);
        r1.zzh(this.zza, this.zzc, this.zzd, this.zze, r6);
        r8.zzh(this.zzf, this.zzg, this.zzh);
    }
}
