package com.google.android.gms.measurement.internal;

import androidx.annotation.WorkerThread;

/* JADX INFO: loaded from: classes3.dex */
abstract class zzf extends zze {
    private boolean zza;

    zzf(zzgi r1) {
        super(r1);
        this.zzs.zzD();
    }

    protected final void zza() {
        if (zze() == false) goto L6;
        return;
    L6:
        throw new IllegalStateException("Not initialized");
    }

    public final void zzb() {
        if (this.zza == true) goto L9;
        if (zzf() == true) goto L10;
        this.zzs.zzB();
        this.zza = true;
        return;
    L10:
        return;
    L9:
        throw new IllegalStateException("Can't initialize twice");
    }

    public final void zzc() {
        if (this.zza == true) goto L7;
        zzd();
        this.zzs.zzB();
        this.zza = true;
        return;
    L7:
        throw new IllegalStateException("Can't initialize twice");
    }

    @WorkerThread
    protected void zzd() {
    }

    final boolean zze() {
        if (this.zza == false) goto L6;
        return true;
    L6:
        return false;
    }

    protected abstract boolean zzf();
}
