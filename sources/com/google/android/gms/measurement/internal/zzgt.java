package com.google.android.gms.measurement.internal;

/* JADX INFO: loaded from: classes3.dex */
final class zzgt implements Runnable {
    final /* synthetic */ zzav zza;
    final /* synthetic */ zzp zzb;
    final /* synthetic */ zzha zzc;

    zzgt(zzha r1, zzav r2, zzp r3) {
        this.zzc = r1;
        this.zza = r2;
        this.zzb = r3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzav r0 = this.zzc.zzb(this.zza, this.zzb);
        this.zzc.zzv(r0, this.zzb);
    }
}
