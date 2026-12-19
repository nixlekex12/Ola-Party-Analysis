package com.google.android.gms.measurement.internal;

/* JADX INFO: loaded from: classes3.dex */
final class zzky implements Runnable {
    final /* synthetic */ zzlj zza;
    final /* synthetic */ zzli zzb;

    zzky(zzli r1, zzlj r2) {
        this.zzb = r1;
        this.zza = r2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzli.zzy(this.zzb, this.zza);
        this.zzb.zzR();
    }
}
