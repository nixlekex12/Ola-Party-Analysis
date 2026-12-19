package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
final class zzbwh implements Thread.UncaughtExceptionHandler {
    final /* synthetic */ Thread.UncaughtExceptionHandler zza;
    final /* synthetic */ zzbwj zzb;

    zzbwh(zzbwj r1, Thread.UncaughtExceptionHandler r2) {
        this.zza = r2;
        this.zzb = r1;
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public final void uncaughtException(Thread r3, Throwable r4) {
        this.zzb.zzg(r3, r4);     // Catch: Throwable -> L4
    L5:
        Thread.UncaughtExceptionHandler r0 = this.zza;
        if (r0 == null) goto L18;
        r0.uncaughtException(r3, r4);
        return;
    L18:
        return;
    L4:
        com.google.android.gms.ads.internal.util.client.zzm.zzg("AdMob exception reporter failed reporting the exception.");     // Catch: Throwable -> L9
    L9:
        th = move-exception;
        Thread.UncaughtExceptionHandler r1 = this.zza;
        if (r1 == null) goto L14;
        r1.uncaughtException(r3, r4);
    L14:
        throw th;
    }
}
