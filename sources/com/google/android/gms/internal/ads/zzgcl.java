package com.google.android.gms.internal.ads;

import java.io.Serializable;

/* JADX INFO: loaded from: classes3.dex */
final class zzgcl extends zzgcn implements Serializable {
    static final zzgcl zza = null;

    static {
        zza = new zzgcl();
    }

    private zzgcl() {
    }

    @Override // com.google.android.gms.internal.ads.zzgcn, java.util.Comparator
    public final /* bridge */ /* synthetic */ int compare(Object r1, Object r2) {
        Comparable r3 = (Comparable) r1;
        Comparable r4 = (Comparable) r2;
        r3.getClass();
        r4.getClass();
        return r3.compareTo(r4);
    }

    public final String toString() {
        return "Ordering.natural()";
    }

    @Override // com.google.android.gms.internal.ads.zzgcn
    public final zzgcn zza() {
        return zzgcv.zza;
    }
}
