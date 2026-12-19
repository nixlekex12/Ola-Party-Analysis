package com.google.android.gms.measurement.internal;

/* JADX INFO: loaded from: classes3.dex */
final class zzgw implements Runnable {
    final /* synthetic */ zzll zza;
    final /* synthetic */ zzp zzb;
    final /* synthetic */ zzha zzc;

    zzgw(zzha r1, zzll r2, zzp r3) {
        this.zzc = r1;
        this.zza = r2;
        this.zzb = r3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzha.zzc(this.zzc).zzA();
        if (this.zza.zza() != null) goto L6;
        zzha.zzc(this.zzc).zzO(this.zza, this.zzb);
        return;
    L6:
        zzha.zzc(this.zzc).zzV(this.zza, this.zzb);
    }
}
