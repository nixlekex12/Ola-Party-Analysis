package com.google.android.gms.measurement.internal;

import com.google.android.gms.common.internal.Preconditions;

/* JADX INFO: loaded from: classes3.dex */
final class zzar {
    final String zza;
    final String zzb;
    final long zzc;
    final long zzd;
    final long zze;
    final long zzf;
    final long zzg;
    final Long zzh;
    final Long zzi;
    final Long zzj;
    final Boolean zzk;

    zzar(String r15, String r16, long r17, long r19, long r21, long r23, long r25, Long r27, Long r28, Long r29, Boolean r30) {
        Preconditions.checkNotEmpty(r15);
        Preconditions.checkNotEmpty(r16);
        boolean r9 = true;
        if (r17 < 0) goto L5;
        boolean r13 = true;
    L6:
        Preconditions.checkArgument(r13);
        if (r19 < 0) goto L9;
        boolean r14 = true;
    L10:
        Preconditions.checkArgument(r14);
        if (r21 < 0) goto L13;
        boolean r18 = true;
    L14:
        Preconditions.checkArgument(r18);
        if (r25 >= 0) goto L18;
        r9 = false;
    L18:
        Preconditions.checkArgument(r9);
        this.zza = r15;
        this.zzb = r16;
        this.zzc = r17;
        this.zzd = r19;
        this.zze = r21;
        this.zzf = r23;
        this.zzg = r25;
        this.zzh = r27;
        this.zzi = r28;
        this.zzj = r29;
        this.zzk = r30;
        return;
    L13:
        r18 = false;
        goto L14
    L9:
        r14 = false;
        goto L10
    L5:
        r13 = false;
        goto L6
    }

    final zzar zza(Long r20, Long r21, Boolean r22) {
        if (r22 != null) goto L5;
    L7:
        Boolean r18 = r22;
    L9:
        return new zzar(this.zza, this.zzb, this.zzc, this.zzd, this.zze, this.zzf, this.zzg, this.zzh, r20, r21, r18);
    L5:
        if (r22.booleanValue() == true) goto L7;
        r18 = null;
        goto L9
    }

    final zzar zzb(long r20, long r22) {
        return new zzar(this.zza, this.zzb, this.zzc, this.zzd, this.zze, this.zzf, r20, Long.valueOf(r22), this.zzi, this.zzj, this.zzk);
    }

    final zzar zzc(long r20) {
        return new zzar(this.zza, this.zzb, this.zzc, this.zzd, this.zze, r20, this.zzg, this.zzh, this.zzi, this.zzj, this.zzk);
    }
}
