package com.google.android.gms.measurement.internal;

/* JADX INFO: loaded from: classes3.dex */
final class zzgk implements Runnable {
    final /* synthetic */ zzab zza;
    final /* synthetic */ zzp zzb;
    final /* synthetic */ zzha zzc;

    zzgk(zzha r1, zzab r2, zzp r3) {
        this.zzc = r1;
        this.zza = r2;
        this.zzb = r3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzha.zzc(this.zzc).zzA();
        if (this.zza.zzc.zza() != null) goto L6;
        zzha.zzc(this.zzc).zzN(this.zza, this.zzb);
        return;
    L6:
        zzha.zzc(this.zzc).zzT(this.zza, this.zzb);
    }
}
