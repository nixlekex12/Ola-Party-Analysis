package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
abstract class zzagg {
    protected final zzafa zza;

    protected zzagg(zzafa r1) {
        this.zza = r1;
    }

    protected abstract boolean zza(zzfu r1) throws zzch;

    protected abstract boolean zzb(zzfu r1, long r2) throws zzch;

    public final boolean zzf(zzfu r2, long r3) throws zzch {
        if (zza(r2) == true) goto L5;
        return false;
    L5:
        if (zzb(r2, r3) == false) goto L10;
        return true;
    L10:
        return false;
    }
}
