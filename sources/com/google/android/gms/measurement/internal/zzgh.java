package com.google.android.gms.measurement.internal;

/* JADX INFO: loaded from: classes3.dex */
final class zzgh implements Runnable {
    final /* synthetic */ zzhl zza;
    final /* synthetic */ zzgi zzb;

    zzgh(zzgi r1, zzhl r2) {
        this.zzb = r1;
        this.zza = r2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzgi.zzA(this.zzb, this.zza);
        this.zzb.zzH(this.zza.zzg);
    }
}
