package com.google.android.gms.measurement.internal;

/* JADX INFO: loaded from: classes3.dex */
final class zzgl implements Runnable {
    final /* synthetic */ zzab zza;
    final /* synthetic */ zzha zzb;

    zzgl(zzha r1, zzab r2) {
        this.zzb = r1;
        this.zza = r2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzha.zzc(this.zzb).zzA();
        if (this.zza.zzc.zza() != null) goto L6;
        zzha.zzc(this.zzb).zzM(this.zza);
        return;
    L6:
        zzha.zzc(this.zzb).zzS(this.zza);
    }
}
