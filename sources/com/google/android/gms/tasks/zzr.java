package com.google.android.gms.tasks;

import androidx.annotation.NonNull;
import java.util.ArrayDeque;
import java.util.Queue;

/* JADX INFO: loaded from: classes3.dex */
final class zzr {
    private final Object zza;
    private Queue zzb;
    private boolean zzc;

    zzr() {
        this.zza = new Object();
    }

    public final void zza(@NonNull zzq r3) {
        Object r0 = this.zza;
        monitor-enter(r0);
    L10:
        th = move-exception;
        throw th;
    L5:
        if (this.zzb != null) goto L7;
        this.zzb = new ArrayDeque();     // Catch: Throwable -> L10
    L7:
        this.zzb.add(r3);     // Catch: Throwable -> L10
        monitor-exit(r0);     // Catch: Throwable -> L10
    }

    public final void zzb(@NonNull Task r3) {
        Object r0 = this.zza;
        monitor-enter(r0);
    L25:
        th = move-exception;
        throw th;
    L5:
        if (this.zzb != null) goto L7;
    L23:
        monitor-exit(r0);     // Catch: Throwable -> L25
        return;
    L7:
        if (this.zzc == true) goto L23;
        this.zzc = true;     // Catch: Throwable -> L25
        monitor-exit(r0);     // Catch: Throwable -> L25
    L11:
        Object r1 = this.zza;
        monitor-enter(r1);
        zzq r2 = (zzq) this.zzb.poll();     // Catch: Throwable -> L20
        if (r2 == null) goto L15;
        monitor-exit(r1);     // Catch: Throwable -> L20
        r2.zzd(r3);
        goto L11
    L15:
        this.zzc = false;     // Catch: Throwable -> L20
        monitor-exit(r1);     // Catch: Throwable -> L20
        return;
    L20:
        th = move-exception;
        throw th;
    }
}
