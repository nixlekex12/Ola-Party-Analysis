package com.google.android.gms.internal.measurement;

import java.util.Arrays;
import java.util.Comparator;

/* JADX INFO: loaded from: classes3.dex */
final class zzba implements Comparator {
    final /* synthetic */ zzai zza;
    final /* synthetic */ zzg zzb;

    zzba(zzai r1, zzg r2) {
        this.zza = r1;
        this.zzb = r2;
    }

    @Override // java.util.Comparator
    public final /* bridge */ /* synthetic */ int compare(Object r6, Object r7) {
        zzap r8 = (zzap) r6;
        zzap r9 = (zzap) r7;
        zzai r0 = this.zza;
        zzg r1 = this.zzb;
        if ((r8 instanceof zzau) == false) goto L9;
        if ((r9 instanceof zzau) == false) goto L17;
        return 0;
    L17:
        return 1;
    L9:
        if ((r9 instanceof zzau) == false) goto L11;
        return -1;
    L11:
        if (r0 != null) goto L14;
        return r8.zzi().compareTo(r9.zzi());
    L14:
        return (int) zzh.zza(r0.zza(r1, Arrays.asList(new zzap[]{r8, r9})).zzh().doubleValue());
    }
}
