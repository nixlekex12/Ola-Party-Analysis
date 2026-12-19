package com.google.android.gms.measurement.internal;

/* JADX INFO: loaded from: classes3.dex */
final class zzkg implements Runnable {
    final /* synthetic */ zzli zza;
    final /* synthetic */ Runnable zzb;

    zzkg(zzki r1, zzli r2, Runnable r3) {
        this.zza = r2;
        this.zzb = r3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zza.zzA();
        this.zza.zzz(this.zzb);
        this.zza.zzW();
    }
}
