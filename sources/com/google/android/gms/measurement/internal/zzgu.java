package com.google.android.gms.measurement.internal;

/* JADX INFO: loaded from: classes3.dex */
final class zzgu implements Runnable {
    final /* synthetic */ zzav zza;
    final /* synthetic */ String zzb;
    final /* synthetic */ zzha zzc;

    zzgu(zzha r1, zzav r2, String r3) {
        this.zzc = r1;
        this.zza = r2;
        this.zzb = r3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzha.zzc(this.zzc).zzA();
        zzha.zzc(this.zzc).zzE(this.zza, this.zzb);
    }
}
