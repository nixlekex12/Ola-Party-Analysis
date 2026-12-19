package com.google.android.gms.measurement.internal;

/* JADX INFO: loaded from: classes3.dex */
final class zzix implements Runnable {
    final /* synthetic */ zzjb zza;

    zzix(zzjb r1) {
        this.zza = r1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzjb r0 = this.zza;
        r0.zza = zzjb.zzh(r0);
    }
}
