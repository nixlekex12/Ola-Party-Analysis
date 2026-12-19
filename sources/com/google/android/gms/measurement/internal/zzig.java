package com.google.android.gms.measurement.internal;

/* JADX INFO: loaded from: classes3.dex */
final class zzig implements Runnable {
    final /* synthetic */ Boolean zza;
    final /* synthetic */ zzin zzb;

    zzig(zzin r1, Boolean r2) {
        this.zzb = r1;
        this.zza = r2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzin.zzx(this.zzb, this.zza, true);
    }
}
