package com.google.android.gms.internal.ads;

import android.os.ConditionVariable;

/* JADX INFO: loaded from: classes3.dex */
final class zzawx implements Runnable {
    final /* synthetic */ zzawy zza;

    zzawx(zzawy r1) {
        this.zza = r1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.zza.zzb == null) goto L5;
        return;
    L5:
        ConditionVariable r0 = zzawy.zza();
        monitor-enter(r0);
    L21:
        th = move-exception;
        throw th;
    L8:
        if (this.zza.zzb == null) goto L11;
        monitor-exit(r0);     // Catch: Throwable -> L21
        return;
    L11:
        boolean r1 = false;
        boolean r2 = ((Boolean) zzbep.zzcy.zze()).booleanValue();     // Catch: IllegalStateException -> L14 Throwable -> L21
    L15:
        if (r2 == true) goto L27;
    L17:
        r1 = r2;
    L18:
        zzawy r3 = this.zza;     // Catch: Throwable -> L21
        r3.zzb = Boolean.valueOf(r1);     // Catch: Throwable -> L21
        zzawy.zza().open();     // Catch: Throwable -> L21
        monitor-exit(r0);     // Catch: Throwable -> L21
        return;
    L27:
        zzawy.zza = zzftk.zzb(zzawy.zzb(this.zza).zza, "ADSHIELD", null);     // Catch: Throwable -> L24
    L14:
        r2 = false;
        goto L15
    }
}
