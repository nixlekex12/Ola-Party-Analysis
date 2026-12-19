package com.google.android.gms.internal.ads;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.view.Choreographer;

/* JADX INFO: loaded from: classes3.dex */
final class zzabt implements Choreographer.FrameCallback, Handler.Callback {
    private static final zzabt zzb = null;
    public volatile long zza;
    private final Handler zzc;
    private final HandlerThread zzd;
    private Choreographer zze;
    private int zzf;

    static {
        zzb = new zzabt();
    }

    private zzabt() {
        this.zza = -9223372036854775807L;
        com.yy.base.taskexecutor.hook.b r0 = new com.yy.base.taskexecutor.hook.b("ExoPlayer:FrameReleaseChoreographer", "\u200bcom.google.android.gms.internal.ads.zzabt", "com.google.android.gms.internal.ads.zzabt#<init>");
        this.zzd = r0;
        com.yy.base.taskexecutor.hook.f.h(r0, "\u200bcom.google.android.gms.internal.ads.zzabt").start();
        Handler r1 = new Handler(r0.getLooper(), this);
        this.zzc = r1;
        r1.sendEmptyMessage(0);
    }

    public static zzabt zza() {
        return zzb;
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long r3) {
        this.zza = r3;
        Choreographer r4 = this.zze;
        r4.getClass();
        r4.postFrameCallbackDelayed(this, 500);
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message r4) {
        int r5 = r4.what;
        if (r5 == 0) goto L26;
        if (r5 != 1) goto L6;
        Choreographer r6 = this.zze;
        if (r6 == null) goto L20;
        int r1 = this.zzf + 1;
        this.zzf = r1;
        if (r1 != 1) goto L20;
        r6.postFrameCallback(this);
    L20:
        return true;
    L6:
        if (r5 == 2) goto L9;
        return false;
    L9:
        Choreographer r7 = this.zze;
        if (r7 == null) goto L14;
        int r2 = this.zzf - 1;
        this.zzf = r2;
        if (r2 != 0) goto L14;
        r7.removeFrameCallback(this);
        this.zza = -9223372036854775807L;
    L14:
        return true;
    L26:
        this.zze = Choreographer.getInstance();     // Catch: RuntimeException -> L23
    L25:
        return true;
    L23:
        e = move-exception;
        zzfk.zzg("VideoFrameReleaseHelper", "Vsync sampling disabled due to platform error", e);
        goto L25
    }

    public final void zzb() {
        this.zzc.sendEmptyMessage(1);
    }

    public final void zzc() {
        this.zzc.sendEmptyMessage(2);
    }
}
