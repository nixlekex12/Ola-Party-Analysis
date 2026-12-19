package com.google.android.gms.internal.ads;

import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes3.dex */
abstract class zzhez {
    final Unsafe zza;

    zzhez(Unsafe r1) {
        this.zza = r1;
    }

    public abstract byte zza(long r1);

    public abstract double zzb(Object r1, long r2);

    public abstract float zzc(Object r1, long r2);

    public abstract void zzd(long r1, byte[] r3, long r4, long r6);

    public abstract void zze(Object r1, long r2, boolean r4);

    public abstract void zzf(Object r1, long r2, byte r4);

    public abstract void zzg(Object r1, long r2, double r4);

    public abstract void zzh(Object r1, long r2, float r4);

    public abstract boolean zzi(Object r1, long r2);
}
