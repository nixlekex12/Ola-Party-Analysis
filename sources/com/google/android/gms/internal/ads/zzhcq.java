package com.google.android.gms.internal.ads;

import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
final class zzhcq extends zzhcs {
    private zzhcq() {
        throw null;
    }

    /* synthetic */ zzhcq(zzhcp r1) {
        super(null);
    }

    @Override // com.google.android.gms.internal.ads.zzhcs
    final List zza(Object r3, long r4) {
        zzhca r0 = (zzhca) zzhfa.zzh(r3, r4);
        if (r0.zzc() == true) goto L10;
        int r1 = r0.size();
        if (r1 != 0) goto L7;
        int r2 = 10;
    L8:
        zzhca r5 = r0.zzf(r2);
        zzhfa.zzv(r3, r4, r5);
        return r5;
    L7:
        r2 = r1 + r1;
        goto L8
    L10:
        return r0;
    }

    @Override // com.google.android.gms.internal.ads.zzhcs
    final void zzb(Object r1, long r2) {
        ((zzhca) zzhfa.zzh(r1, r2)).zzb();
    }

    @Override // com.google.android.gms.internal.ads.zzhcs
    final void zzc(Object r5, Object r6, long r7) {
        zzhca r0 = (zzhca) zzhfa.zzh(r5, r7);
        zzhca r8 = (zzhca) zzhfa.zzh(r6, r7);
        int r1 = r0.size();
        int r2 = r8.size();
        if (r1 <= 0) goto L9;
        if (r2 <= 0) goto L9;
        if (r0.zzc() == true) goto L8;
        r0 = r0.zzf(r2 + r1);
    L8:
        r0.addAll(r8);
    L9:
        if (r1 <= 0) goto L12;
        r8 = r0;
    L12:
        zzhfa.zzv(r5, r7, r8);
    }
}
