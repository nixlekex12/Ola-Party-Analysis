package com.google.android.gms.internal.ads;

import android.util.SparseArray;

/* JADX INFO: loaded from: classes3.dex */
public final class zzmz {
    private final zzah zza;
    private final SparseArray zzb;

    public zzmz(zzah r5, SparseArray r6) {
        this.zza = r5;
        SparseArray r0 = new SparseArray(r5.zzb());
        int r1 = 0;
    L4:
        if (r1 >= r5.zzb()) goto L6;
        int r2 = r5.zza(r1);
        zzmy r3 = (zzmy) r6.get(r2);
        r3.getClass();
        r0.append(r2, r3);
        r1 = r1 + 1;
        goto L4
    L6:
        this.zzb = r0;
    }

    public final int zza(int r2) {
        return this.zza.zza(r2);
    }

    public final int zzb() {
        return this.zza.zzb();
    }

    public final zzmy zzc(int r2) {
        zzmy r3 = (zzmy) this.zzb.get(r2);
        r3.getClass();
        return r3;
    }

    public final boolean zzd(int r2) {
        return this.zza.zzc(r2);
    }
}
