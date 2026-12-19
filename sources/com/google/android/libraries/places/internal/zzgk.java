package com.google.android.libraries.places.internal;

import androidx.annotation.Nullable;
import java.util.Locale;

/* JADX INFO: loaded from: classes3.dex */
public final class zzgk {

    @Nullable
    private volatile String zza;

    @Nullable
    private volatile Locale zzb;
    private volatile boolean zzc;

    public zzgk() {
    }

    public final synchronized String zza() {
        monitor-enter(this);
        zziy.zzk(zzf(), "ApiConfig must be initialized.");     // Catch: Throwable -> L8
        this.zza.getClass();
        String r0 = this.zza;     // Catch: Throwable -> L8
        monitor-exit(this);
        return r0;
    L8:
        th = move-exception;
        throw th;
    }

    public final synchronized Locale zzb() {
        monitor-enter(this);
        zziy.zzk(zzf(), "ApiConfig must be initialized.");     // Catch: Throwable -> L9
        if (this.zzb != null) goto L6;
        Locale r0 = Locale.getDefault();     // Catch: Throwable -> L9
    L7:
        monitor-exit(this);
        return r0;
    L6:
        r0 = this.zzb;     // Catch: Throwable -> L9
    L9:
        th = move-exception;
        throw th;
    }

    public final synchronized void zzc() {
        monitor-enter(this);
        this.zza = null;     // Catch: Throwable -> L7
        this.zzb = null;     // Catch: Throwable -> L7
        monitor-exit(this);
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public final synchronized void zzd(String r2, @Nullable Locale r3, boolean r4) {
        monitor-enter(this);
        zziy.zzc(r2, "API Key must not be null.");     // Catch: Throwable -> L6
        zziy.zze(!r2.isEmpty(), "API Key must not be empty.");     // Catch: Throwable -> L6
        this.zza = r2;     // Catch: Throwable -> L6
        this.zzb = r3;     // Catch: Throwable -> L6
        this.zzc = false;     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    public final boolean zze() {
        return false;
    }

    public final synchronized boolean zzf() {
        monitor-enter(this);
        if (this.zza == null) goto L8;
        boolean r0 = true;
    L6:
        monitor-exit(this);
        return r0;
    L8:
        r0 = false;
    L9:
        th = move-exception;
        throw th;
    }
}
