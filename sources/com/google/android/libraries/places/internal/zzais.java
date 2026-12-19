package com.google.android.libraries.places.internal;

import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes3.dex */
abstract class zzais {
    final Unsafe zza;

    zzais(Unsafe r1) {
        this.zza = r1;
    }

    public abstract double zza(Object r1, long r2);

    public abstract float zzb(Object r1, long r2);

    public abstract void zzc(Object r1, long r2, boolean r4);

    public abstract void zzd(Object r1, long r2, byte r4);

    public abstract void zze(Object r1, long r2, double r4);

    public abstract void zzf(Object r1, long r2, float r4);

    public abstract boolean zzg(Object r1, long r2);
}
