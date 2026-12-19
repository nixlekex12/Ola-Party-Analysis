package com.google.android.gms.internal.ads;

import java.util.Comparator;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzgar {
    private static final zzgar zza = null;
    private static final zzgar zzb = null;
    private static final zzgar zzc = null;

    static {
        zza = new zzgao();
        zzb = new zzgap(-1);
        zzc = new zzgap(1);
    }

    /* synthetic */ zzgar(zzgaq r1) {
    }

    static /* bridge */ /* synthetic */ zzgar zzh() {
        return zza;
    }

    static /* bridge */ /* synthetic */ zzgar zzi() {
        return zzc;
    }

    static /* bridge */ /* synthetic */ zzgar zzj() {
        return zzb;
    }

    public static zzgar zzk() {
        return zza;
    }

    public abstract int zza();

    public abstract zzgar zzb(int r1, int r2);

    public abstract zzgar zzc(long r1, long r3);

    public abstract zzgar zzd(Object r1, Object r2, Comparator r3);

    public abstract zzgar zze(boolean r1, boolean r2);

    public abstract zzgar zzf(boolean r1, boolean r2);
}
