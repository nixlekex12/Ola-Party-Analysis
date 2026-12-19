package com.google.android.gms.measurement.internal;

import com.google.android.gms.internal.measurement.zzpp;

/* JADX INFO: loaded from: classes3.dex */
final class zzii implements Runnable {
    final /* synthetic */ zzah zza;
    final /* synthetic */ int zzb;
    final /* synthetic */ long zzc;
    final /* synthetic */ boolean zzd;
    final /* synthetic */ zzah zze;
    final /* synthetic */ zzin zzf;

    zzii(zzin r1, zzah r2, int r3, long r4, boolean r6, zzah r7) {
        this.zzf = r1;
        this.zza = r2;
        this.zzb = r3;
        this.zzc = r4;
        this.zzd = r6;
        this.zze = r7;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zzf.zzX(this.zza);
        zzin.zzw(this.zzf, this.zza, this.zzb, this.zzc, false, this.zzd);
        zzpp.zzc();
        if (this.zzf.zzs.zzf().zzs(null, zzel.zzaI) == false) goto L6;
        zzin.zzv(this.zzf, this.zza, this.zze);
        return;
    }
}
