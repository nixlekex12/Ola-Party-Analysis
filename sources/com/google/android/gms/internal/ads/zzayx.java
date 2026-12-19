package com.google.android.gms.internal.ads;

import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes3.dex */
public final class zzayx implements Callable {
    private final zzaye zza;
    private final zzatp zzb;

    public zzayx(zzaye r1, zzatp r2) {
        this.zza = r1;
        this.zzb = r2;
    }

    @Override // java.util.concurrent.Callable
    public final /* bridge */ /* synthetic */ Object call() throws Exception {
        if (this.zza.zzl() == null) goto L5;
        this.zza.zzl().get();
    L5:
        zzaus r0 = this.zza.zzc();
        if (r0 != null) goto L20;
        return null;
    L20:
        zzatp r1 = this.zzb;     // Catch: Throwable -> L17
        monitor-enter(r1);     // Catch: Throwable -> L17
        this.zzb.zzaM(r0.zzaV(), zzhay.zza());     // Catch: Throwable -> L12
        monitor-exit(r1);     // Catch: Throwable -> L12
        return null;
    L12:
        th = move-exception;
        throw th;     // Catch: Throwable -> L17 Throwable -> L17
    L23:
        return null;
    }
}
