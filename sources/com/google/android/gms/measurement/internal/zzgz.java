package com.google.android.gms.measurement.internal;

import com.google.android.gms.internal.measurement.zzpm;

/* JADX INFO: loaded from: classes3.dex */
final class zzgz implements Runnable {
    final /* synthetic */ String zza;
    final /* synthetic */ String zzb;
    final /* synthetic */ String zzc;
    final /* synthetic */ long zzd;
    final /* synthetic */ zzha zze;

    zzgz(zzha r1, String r2, String r3, String r4, long r5) {
        this.zze = r1;
        this.zza = r2;
        this.zzb = r3;
        this.zzc = r4;
        this.zzd = r5;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzpm.zzc();
        if (zzha.zzc(this.zze).zzg().zzs(null, zzel.zzat) == false) goto L10;
        String r0 = this.zza;
        if (r0 != null) goto L8;
        zzha.zzc(this.zze).zzQ(this.zzb, null);
        return;
    L8:
        zziu r1 = new zziu(this.zzc, r0, this.zzd);
        zzha.zzc(this.zze).zzQ(this.zzb, r1);
        return;
    L10:
        String r2 = this.zza;
        if (r2 != null) goto L14;
        zzha.zzc(this.zze).zzq().zzs().zzy(this.zzb, null);
        return;
    L14:
        zziu r3 = new zziu(this.zzc, r2, this.zzd);
        zzha.zzc(this.zze).zzq().zzs().zzy(this.zzb, r3);
    }
}
