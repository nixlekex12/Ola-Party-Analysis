package com.google.android.gms.measurement.internal;

/* JADX INFO: loaded from: classes3.dex */
abstract class zzkw extends zzkv {
    private boolean zza;

    zzkw(zzli r1) {
        super(r1);
        this.zzf.zzL();
    }

    protected final void zzW() {
        if (zzY() == false) goto L6;
        return;
    L6:
        throw new IllegalStateException("Not initialized");
    }

    public final void zzX() {
        if (this.zza == true) goto L7;
        zzb();
        this.zzf.zzG();
        this.zza = true;
        return;
    L7:
        throw new IllegalStateException("Can't initialize twice");
    }

    final boolean zzY() {
        if (this.zza == false) goto L6;
        return true;
    L6:
        return false;
    }

    protected abstract boolean zzb();
}
