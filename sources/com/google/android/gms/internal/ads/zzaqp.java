package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
final class zzaqp implements Runnable {
    final /* synthetic */ zzare zza;
    final /* synthetic */ zzaqq zzb;

    zzaqp(zzaqq r1, zzare r2) {
        this.zza = r2;
        this.zzb = r1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzaqq.zza(this.zzb).put(this.zza);     // Catch: InterruptedException -> L4
        return;
    L4:
        Thread.currentThread().interrupt();
    }
}
