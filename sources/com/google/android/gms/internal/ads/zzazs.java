package com.google.android.gms.internal.ads;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzazs implements Callable {
    protected final String zza;
    protected final zzaye zzb;
    protected final String zzc;
    protected final String zzd;
    protected final zzatp zze;
    protected Method zzf;
    protected final int zzg;
    protected final int zzh;

    public zzazs(zzaye r2, String r3, String r4, zzatp r5, int r6, int r7) {
        this.zza = getClass().getSimpleName();
        this.zzb = r2;
        this.zzc = r3;
        this.zzd = r4;
        this.zze = r5;
        this.zzg = r6;
        this.zzh = r7;
    }

    @Override // java.util.concurrent.Callable
    public /* bridge */ /* synthetic */ Object call() throws Exception {
        zzl();
        return null;
    }

    protected abstract void zza() throws IllegalAccessException, InvocationTargetException;

    public Void zzl() throws Exception {
        long r0 = System.nanoTime();     // Catch: Throwable -> L12
        Method r2 = this.zzb.zzj(this.zzc, this.zzd);     // Catch: Throwable -> L12
        this.zzf = r2;     // Catch: Throwable -> L12
        if (r2 == null) goto L15;
        zza();     // Catch: Throwable -> L12
        zzawy r3 = this.zzb.zzd();     // Catch: Throwable -> L12
        if (r3 == null) goto L16;
        int r5 = this.zzg;     // Catch: Throwable -> L12
        if (r5 == Integer.MIN_VALUE) goto L17;
        r3.zzc(this.zzh, r5, (System.nanoTime() - r0) / 1000, null, null);     // Catch: Throwable -> L12
        return null;
    L17:
        return null;
    L16:
        return null;
    L15:
        return null;
    L18:
        return null;
    }
}
