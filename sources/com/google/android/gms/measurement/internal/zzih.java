package com.google.android.gms.measurement.internal;

import com.google.android.gms.internal.measurement.zzpp;

/* JADX INFO: loaded from: classes3.dex */
final class zzih implements Runnable {
    final /* synthetic */ zzah zza;
    final /* synthetic */ long zzb;
    final /* synthetic */ int zzc;
    final /* synthetic */ long zzd;
    final /* synthetic */ boolean zze;
    final /* synthetic */ zzah zzf;
    final /* synthetic */ zzin zzg;

    zzih(zzin r1, zzah r2, long r3, int r5, long r6, boolean r8, zzah r9) {
        this.zzg = r1;
        this.zza = r2;
        this.zzb = r3;
        this.zzc = r5;
        this.zzd = r6;
        this.zze = r8;
        this.zzf = r9;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zzg.zzX(this.zza);
        this.zzg.zzM(this.zzb, false);
        zzin.zzw(this.zzg, this.zza, this.zzc, this.zzd, true, this.zze);
        zzpp.zzc();
        if (this.zzg.zzs.zzf().zzs(null, zzel.zzaI) == false) goto L6;
        zzin.zzv(this.zzg, this.zza, this.zzf);
        return;
    }
}
