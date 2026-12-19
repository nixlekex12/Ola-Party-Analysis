package com.google.android.gms.measurement.internal;

/* JADX INFO: loaded from: classes3.dex */
abstract class zzhc extends zzhb {
    private boolean zza;

    zzhc(zzgi r1) {
        super(r1);
        this.zzs.zzD();
    }

    protected void zzaB() {
    }

    protected abstract boolean zzf();

    protected final void zzu() {
        if (zzx() == false) goto L6;
        return;
    L6:
        throw new IllegalStateException("Not initialized");
    }

    public final void zzv() {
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

    public final void zzw() {
        if (this.zza == true) goto L7;
        zzaB();
        this.zzs.zzB();
        this.zza = true;
        return;
    L7:
        throw new IllegalStateException("Can't initialize twice");
    }

    final boolean zzx() {
        if (this.zza == false) goto L6;
        return true;
    L6:
        return false;
    }
}
