package com.google.android.gms.internal.ads;

import androidx.annotation.VisibleForTesting;

/* JADX INFO: loaded from: classes3.dex */
@VisibleForTesting
public final class zzvi extends zzdc {
    private final zzbu zzc;

    public zzvi(zzbu r1) {
        this.zzc = r1;
    }

    @Override // com.google.android.gms.internal.ads.zzdc
    public final int zza(Object r2) {
        if (r2 != zzvh.zzd) goto L6;
        return 0;
    L6:
        return -1;
    }

    @Override // com.google.android.gms.internal.ads.zzdc
    public final int zzb() {
        return 1;
    }

    @Override // com.google.android.gms.internal.ads.zzdc
    public final int zzc() {
        return 1;
    }

    @Override // com.google.android.gms.internal.ads.zzdc
    public final zzcz zzd(int r12, zzcz r13, boolean r14) {
        Object r15 = null;
        if (r14 == false) goto L5;
        Integer r2 = 0;
    L6:
        if (r14 == false) goto L8;
        r15 = zzvh.zzd;
    L8:
        r13.zzl(r2, r15, 0, -9223372036854775807L, 0, zzd.zza, true);
        return r13;
    L5:
        r2 = null;
        goto L6
    }

    @Override // com.google.android.gms.internal.ads.zzdc
    public final zzdb zze(int r22, zzdb r23, long r24) {
        r23.zza(zzdb.zza, this.zzc, null, -9223372036854775807L, -9223372036854775807L, -9223372036854775807L, false, true, null, 0, -9223372036854775807L, 0, 0, 0);
        r23.zzm = true;
        return r23;
    }

    @Override // com.google.android.gms.internal.ads.zzdc
    public final Object zzf(int r1) {
        return zzvh.zzd;
    }
}
