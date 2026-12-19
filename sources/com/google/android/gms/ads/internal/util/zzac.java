package com.google.android.gms.ads.internal.util;

import android.content.Context;
import android.media.AudioManager;

/* JADX INFO: loaded from: classes2.dex */
public final class zzac {
    private boolean zza;
    private float zzb;

    public zzac() {
        this.zzb = 1.0f;
    }

    public static float zzb(Context r2) {
        AudioManager r3 = (AudioManager) r2.getSystemService("audio");
        if (r3 == null) goto L11;
        int r1 = r3.getStreamMaxVolume(3);
        int r4 = r3.getStreamVolume(3);
        if (r1 != 0) goto L8;
        return 0.0f;
    L8:
        return r4 / r1;
    L11:
        return 0.0f;
    }

    private final synchronized boolean zzf() {
        monitor-enter(this);
        if (this.zzb < 0.0f) goto L9;
        boolean r0 = true;
    L7:
        monitor-exit(this);
        return r0;
    L9:
        r0 = false;
    L10:
        th = move-exception;
        throw th;
    }

    public final synchronized float zza() {
        monitor-enter(this);
    L11:
        th = move-exception;
        throw th;
    L4:
        if (zzf() == false) goto L9;
        float r0 = this.zzb;     // Catch: Throwable -> L11
        monitor-exit(this);
        return r0;
    L9:
        monitor-exit(this);
        return 1.0f;
    }

    public final synchronized void zzc(boolean r1) {
        monitor-enter(this);
        this.zza = r1;     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public final synchronized void zzd(float r1) {
        monitor-enter(this);
        this.zzb = r1;     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public final synchronized boolean zze() {
        monitor-enter(this);
        boolean r0 = this.zza;     // Catch: Throwable -> L6
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    }
}
