package com.google.android.gms.ads.internal.util;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.ads.zzfuv;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbx {
    private HandlerThread zza;
    private Handler zzb;
    private int zzc;
    private final Object zzd;

    public zzbx() {
        this.zzd = new Object();
    }

    public final Handler zza() {
        return this.zzb;
    }

    public final Looper zzb() {
        Object r0 = this.zzd;
        monitor-enter(r0);
    L14:
        th = move-exception;
        throw th;
    L5:
        if (this.zzc == 0) goto L7;
        Preconditions.checkNotNull(this.zza, "Invalid state: handlerThread should already been initialized.");     // Catch: Throwable -> L14
    L11:
        this.zzc++;     // Catch: Throwable -> L14
        Looper r1 = this.zza.getLooper();     // Catch: Throwable -> L14
        monitor-exit(r0);     // Catch: Throwable -> L14
        return r1;
    L7:
        if (this.zza != null) goto L9;
        zze.zza("Starting the looper thread.");     // Catch: Throwable -> L14
        com.yy.base.taskexecutor.hook.b r2 = new com.yy.base.taskexecutor.hook.b("LooperProvider", "\u200bcom.google.android.gms.ads.internal.util.zzbx", "com.google.android.gms.ads.internal.util.zzbx#zzb");     // Catch: Throwable -> L14
        this.zza = r2;     // Catch: Throwable -> L14
        com.yy.base.taskexecutor.hook.f.h(r2, "\u200bcom.google.android.gms.ads.internal.util.zzbx").start();     // Catch: Throwable -> L14
        this.zzb = new zzfuv(this.zza.getLooper());     // Catch: Throwable -> L14
        zze.zza("Looper thread started.");     // Catch: Throwable -> L14
        goto L11
    L9:
        zze.zza("Resuming the looper thread");     // Catch: Throwable -> L14
        this.zzd.notifyAll();     // Catch: Throwable -> L14
        goto L11
    }
}
