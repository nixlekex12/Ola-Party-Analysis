package com.google.android.gms.measurement.internal;

/* JADX INFO: loaded from: classes3.dex */
final class zzff implements Runnable {
    final /* synthetic */ boolean zza;
    final /* synthetic */ zzfg zzb;

    zzff(zzfg r1, boolean r2) {
        this.zzb = r1;
        this.zza = r2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzfg.zza(this.zzb).zzI(this.zza);
    }
}
