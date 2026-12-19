package com.google.android.gms.internal.ads;

import com.google.android.gms.internal.ads.zzhde;

/* JADX INFO: loaded from: classes3.dex */
public final class zzhbm<ContainingType extends zzhde, Type> extends zzhaw<ContainingType, Type> {
    final zzhde zza;
    final Object zzb;
    final zzhde zzc;
    final zzhbl zzd;

    zzhbm(zzhde r2, Object r3, zzhde r4, zzhbl r5, Class r6) {
        if (r2 == null) goto L13;
        if (r5.zzc != zzhfg.zzk) goto L10;
        if (r4 != null) goto L10;
        throw new IllegalArgumentException("Null messageDefaultInstance");
    L10:
        this.zza = r2;
        this.zzb = r3;
        this.zzc = r4;
        this.zzd = r5;
        return;
    L13:
        throw new IllegalArgumentException("Null containingTypeDefaultInstance");
    }
}
