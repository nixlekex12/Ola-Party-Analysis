package com.google.android.gms.internal.ads;

import java.io.Serializable;

/* JADX INFO: loaded from: classes3.dex */
final class zzgcv extends zzgcn implements Serializable {
    static final zzgcv zza = null;

    static {
        zza = new zzgcv();
    }

    private zzgcv() {
    }

    @Override // com.google.android.gms.internal.ads.zzgcn, java.util.Comparator
    public final /* bridge */ /* synthetic */ int compare(Object r1, Object r2) {
        Comparable r3 = (Comparable) r1;
        Comparable r4 = (Comparable) r2;
        r3.getClass();
        if (r3 != r4) goto L7;
        return 0;
    L7:
        return r4.compareTo(r3);
    }

    public final String toString() {
        return "Ordering.natural().reverse()";
    }
}
