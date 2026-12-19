package com.google.android.gms.measurement.internal;

import com.google.android.gms.common.internal.Preconditions;

/* JADX INFO: loaded from: classes3.dex */
final class zzjr implements Runnable {
    final /* synthetic */ zzp zza;
    final /* synthetic */ boolean zzb;
    final /* synthetic */ zzab zzc;
    final /* synthetic */ zzab zzd;
    final /* synthetic */ zzkb zze;

    zzjr(zzkb r1, boolean r2, zzp r3, boolean r4, zzab r5, zzab r6) {
        this.zze = r1;
        this.zza = r3;
        this.zzb = r4;
        this.zzc = r5;
        this.zzd = r6;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzkb r0 = this.zze;
        zzeo r1 = zzkb.zzh(r0);
        if (r1 != null) goto L6;
        r0.zzs.zzaz().zzd().zza("Discarding data. Failed to send conditional user property to service");
        return;
    L6:
        Preconditions.checkNotNull(this.zza);
        zzkb r2 = this.zze;
        if (this.zzb == false) goto L9;
        zzab r3 = null;
    L10:
        r2.zzD(r1, r3, this.zza);
        zzkb.zzp(this.zze);
        return;
    L9:
        r3 = this.zzc;
        goto L10
    }
}
