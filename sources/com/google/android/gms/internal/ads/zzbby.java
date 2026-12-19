package com.google.android.gms.internal.ads;

import java.util.Comparator;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbby implements Comparator {
    public zzbby(zzbbz r1) {
    }

    @Override // java.util.Comparator
    public final /* bridge */ /* synthetic */ int compare(Object r6, Object r7) {
        zzbbn r8 = (zzbbn) r6;
        zzbbn r9 = (zzbbn) r7;
        if (r8.zzd() >= r9.zzd()) goto L6;
    L4:
        return -1;
    L6:
        if (r8.zzd() <= r9.zzd()) goto L9;
        return 1;
    L9:
        if (r8.zzb() < r9.zzb()) goto L4;
        if (r8.zzb() > r9.zzb()) goto L24;
        float r0 = r8.zza() - r8.zzd();
        float r1 = r8.zzc() - r8.zzb();
        float r2 = r0 * r1;
        float r10 = (r9.zza() - r9.zzd()) * (r9.zzc() - r9.zzb());
        if (r2 > r10) goto L4;
        if (r2 < r10) goto L22;
        return 0;
    L22:
        return 1;
    L24:
        return 1;
    }
}
