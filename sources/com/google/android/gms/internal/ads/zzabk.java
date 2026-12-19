package com.google.android.gms.internal.ads;

import android.graphics.SurfaceTexture;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
final class zzabk extends HandlerThread implements Handler.Callback {
    private zzex zza;
    private Handler zzb;

    @Nullable
    private Error zzc;

    @Nullable
    private RuntimeException zzd;

    @Nullable
    private zzabm zze;

    public zzabk() {
        super(com.yy.base.taskexecutor.hook.f.f("ExoPlayer:PlaceholderSurface", "\u200bcom.google.android.gms.internal.ads.zzabk"));
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message r5) {
        int r0 = r5.what;
        if (r0 != 1) goto L5;
        int r6 = r5.arg1;     // Catch: Throwable -> L32 Error -> L34 zzey -> L43 RuntimeException -> L52
        zzex r1 = this.zza;     // Catch: Throwable -> L32 Error -> L34 zzey -> L43 RuntimeException -> L52
        r1.getClass();
        r1.zzb(r6);     // Catch: Throwable -> L32 Error -> L34 zzey -> L43 RuntimeException -> L52
        SurfaceTexture r2 = this.zza.zza();     // Catch: Throwable -> L32 Error -> L34 zzey -> L43 RuntimeException -> L52
        if (r6 == 0) goto L23;
        boolean r7 = true;
    L24:
        this.zze = new zzabm(this, r2, r7, null);     // Catch: Throwable -> L32 Error -> L34 zzey -> L43 RuntimeException -> L52
        monitor-enter(this);
        notify();     // Catch: Throwable -> L29
        monitor-exit(this);     // Catch: Throwable -> L29
    L78:
    L57:
        return true;
    L29:
        th = move-exception;
        throw th;
    L23:
        r7 = false;
    L43:
        e = move-exception;
        zzfk.zzd("PlaceholderSurface", "Failed to initialize placeholder surface", e);     // Catch: Throwable -> L32
        this.zzd = new IllegalStateException(e);     // Catch: Throwable -> L32
        monitor-enter(this);
        notify();     // Catch: Throwable -> L49
    L49:
        th = move-exception;
        throw th;
    L34:
        e = move-exception;
        zzfk.zzd("PlaceholderSurface", "Failed to initialize placeholder surface", e);     // Catch: Throwable -> L32
        this.zzc = e;     // Catch: Throwable -> L32
        monitor-enter(this);
        notify();     // Catch: Throwable -> L40
    L40:
        th = move-exception;
        throw th;
    L52:
        e = move-exception;
        zzfk.zzd("PlaceholderSurface", "Failed to initialize placeholder surface", e);     // Catch: Throwable -> L32
        this.zzd = e;     // Catch: Throwable -> L32
        monitor-enter(this);
        notify();     // Catch: Throwable -> L58
    L58:
        th = move-exception;
        throw th;
    L5:
        if (r0 != 2) goto L57;
        zzex r8 = this.zza;     // Catch: Throwable -> L11
        r8.getClass();
        r8.zzc();     // Catch: Throwable -> L11
    L13:
        quit();
        return true;
    L11:
        th = move-exception;
        zzfk.zzd("PlaceholderSurface", "Failed to release placeholder surface", th);     // Catch: Throwable -> L15
    L15:
        th = move-exception;
        quit();
        throw th;
    L32:
        th = move-exception;
        monitor-enter(this);
        notify();     // Catch: Throwable -> L65
        throw th;
    L65:
        th = move-exception;
        throw th;
    }

    public final zzabm zza(int r4) {
        com.yy.base.taskexecutor.hook.f.h(this, "\u200bcom.google.android.gms.internal.ads.zzabk").start();
        this.zzb = new Handler(getLooper(), this);
        this.zza = new zzex(this.zzb, null);
        monitor-enter(this);
        boolean r1 = false;
        this.zzb.obtainMessage(1, r4, 0).sendToTarget();     // Catch: Throwable -> L25
    L6:
        if (this.zze != null) goto L14;
        if (this.zzd != null) goto L14;
        if (this.zzc != null) goto L14;
        wait();     // Catch: InterruptedException -> L13 Throwable -> L25
    L13:
        r1 = true;
    L14:
        monitor-exit(this);     // Catch: Throwable -> L25
        if (r1 == false) goto L17;
        Thread.currentThread().interrupt();
    L17:
        RuntimeException r5 = this.zzd;
        if (r5 != null) goto L24;
        Error r6 = this.zzc;
        if (r6 != null) goto L23;
        zzabm r7 = this.zze;
        r7.getClass();
        return r7;
    L23:
        throw r6;
    L24:
        throw r5;
    L25:
        th = move-exception;
        throw th;
    }

    public final void zzb() {
        Handler r0 = this.zzb;
        r0.getClass();
        r0.sendEmptyMessage(2);
    }
}
