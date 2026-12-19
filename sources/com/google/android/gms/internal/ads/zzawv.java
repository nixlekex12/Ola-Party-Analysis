package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
final class zzawv implements Runnable {
    final /* synthetic */ zzaww zza;

    zzawv(zzaww r1) {
        this.zza = r1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object r0 = zzaww.zzd(this.zza);
        monitor-enter(r0);
    L22:
        th = move-exception;
        throw th;
    L5:
        if (zzaww.zzq(this.zza) == true) goto L20;
        zzaww.zzi(this.zza, true);     // Catch: Throwable -> L22
        monitor-exit(r0);     // Catch: Throwable -> L22
        zzaww.zzj(this.zza);     // Catch: Exception -> L10
    L12:
        Object r1 = zzaww.zzd(this.zza);
        monitor-enter(r1);
        zzaww.zzi(this.zza, false);     // Catch: Throwable -> L17
        monitor-exit(r1);     // Catch: Throwable -> L17
        return;
    L17:
        th = move-exception;
        throw th;
    L10:
        e = move-exception;
        zzaww.zzc(this.zza).zzc(2023, -1, e);
        goto L12
    L20:
        monitor-exit(r0);     // Catch: Throwable -> L22
    }
}
