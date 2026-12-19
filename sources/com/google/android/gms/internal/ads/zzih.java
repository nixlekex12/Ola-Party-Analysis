package com.google.android.gms.internal.ads;

import androidx.annotation.CallSuper;

/* JADX INFO: loaded from: classes3.dex */
public class zzih {
    private int zza;

    public zzih() {
    }

    public final void zza(int r2) {
        this.zza |= 536870912;
    }

    @CallSuper
    public void zzb() {
        this.zza = 0;
    }

    public final void zzc(int r1) {
        this.zza = r1;
    }

    protected final boolean zzd(int r2) {
        if ((this.zza & r2) != r2) goto L6;
        return true;
    L6:
        return false;
    }

    public final boolean zze() {
        return zzd(268435456);
    }

    public final boolean zzf() {
        return zzd(4);
    }

    public final boolean zzg() {
        return zzd(1);
    }

    public final boolean zzh() {
        return zzd(536870912);
    }
}
