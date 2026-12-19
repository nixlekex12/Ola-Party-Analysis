package com.google.android.gms.internal.ads;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.view.Surface;

/* JADX INFO: loaded from: classes3.dex */
public final class zzabm extends Surface {
    private static int zzb;
    private static boolean zzc;
    public final boolean zza;
    private final zzabk zzd;
    private boolean zze;

    /* synthetic */ zzabm(zzabk r1, SurfaceTexture r2, boolean r3, zzabl r4) {
        super(r2);
        this.zzd = r1;
        this.zza = r3;
    }

    public static zzabm zza(Context r2, boolean r3) {
        int r0 = 0;
        boolean r1 = true;
        if (r3 == true) goto L5;
    L8:
        zzeq.zzf(r1);
        zzabk r4 = new zzabk();
        if (r3 == false) goto L12;
        r0 = zzb;
    L12:
        return r4.zza(r0);
    L5:
        if (zzb(r2) == true) goto L8;
        r1 = false;
        goto L8
    }

    public static synchronized boolean zzb(Context r4) {
        monitor-enter(zzabm.class);
    L19:
        th = move-exception;
        throw th;
    L5:
        if (zzc == false) goto L7;
    L14:
        int r5 = zzb;     // Catch: Throwable -> L19
        monitor-exit(zzabm.class);
        if (r5 == 0) goto L18;
        return true;
    L18:
        return false;
    L7:
        if (zzez.zzb(r4) == true) goto L9;
        int r6 = 0;
    L13:
        zzb = r6;     // Catch: Throwable -> L19
        zzc = true;     // Catch: Throwable -> L19
        goto L14
    L9:
        if (zzez.zzc() == false) goto L11;
        r6 = 1;
        goto L13
    L11:
        r6 = 2;
        goto L13
    }

    @Override // android.view.Surface
    public final void release() {
        super.release();
        zzabk r0 = this.zzd;
        monitor-enter(r0);
    L9:
        th = move-exception;
        throw th;
    L5:
        if (this.zze == true) goto L7;
        this.zzd.zzb();     // Catch: Throwable -> L9
        this.zze = true;     // Catch: Throwable -> L9
    L7:
        monitor-exit(r0);     // Catch: Throwable -> L9
    }
}
