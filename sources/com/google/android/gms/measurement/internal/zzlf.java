package com.google.android.gms.measurement.internal;

import com.google.android.gms.common.internal.Preconditions;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
final class zzlf {
    com.google.android.gms.internal.measurement.zzgc zza;
    List zzb;
    List zzc;
    long zzd;
    final /* synthetic */ zzli zze;

    /* synthetic */ zzlf(zzli r1, zzle r2) {
        this.zze = r1;
    }

    private static final long zzb(com.google.android.gms.internal.measurement.zzfs r4) {
        return ((r4.zzd() / 1000) / 60) / 60;
    }

    public final boolean zza(long r8, com.google.android.gms.internal.measurement.zzfs r10) {
        Preconditions.checkNotNull(r10);
        if (this.zzc != null) goto L6;
        this.zzc = new ArrayList();
    L6:
        if (this.zzb != null) goto L9;
        this.zzb = new ArrayList();
    L9:
        if (this.zzc.size() > 0) goto L11;
    L14:
        long r2 = this.zzd + ((long) r10.zzbz());
        this.zze.zzg();
        if (r2 < Math.max(0, ((Integer) zzel.zzh.zza(null)).intValue())) goto L17;
        return false;
    L17:
        this.zzd = r2;
        this.zzc.add(r10);
        this.zzb.add(Long.valueOf(r8));
        int r9 = this.zzc.size();
        this.zze.zzg();
        if (r9 < Math.max(1, ((Integer) zzel.zzi.zza(null)).intValue())) goto L20;
        return false;
    L20:
        return true;
    L11:
        if (zzb((com.google.android.gms.internal.measurement.zzfs) this.zzc.get(0)) == zzb(r10)) goto L14;
        return false;
    }
}
