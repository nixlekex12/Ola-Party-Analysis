package com.google.android.gms.internal.ads;

import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
abstract class zzhcs {
    private static final zzhcs zza = null;
    private static final zzhcs zzb = null;

    /* JADX WARN: Multi-variable type inference failed */
    static {
        zza = new zzhco(null);
        zzb = new zzhcq(0 == true ? 1 : 0);
    }

    /* synthetic */ zzhcs(zzhcr r1) {
    }

    static zzhcs zzd() {
        return zza;
    }

    static zzhcs zze() {
        return zzb;
    }

    abstract List zza(Object r1, long r2);

    abstract void zzb(Object r1, long r2);

    abstract void zzc(Object r1, Object r2, long r3);
}
