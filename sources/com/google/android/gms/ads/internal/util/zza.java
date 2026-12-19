package com.google.android.gms.ads.internal.util;

/* JADX INFO: loaded from: classes2.dex */
final class zza implements Runnable {
    final /* synthetic */ zzb zza;

    zza(zzb r1) {
        this.zza = r1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzb.zzc(this.zza, Thread.currentThread());
        this.zza.zza();
    }
}
