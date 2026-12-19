package com.google.android.gms.internal.ads;

import java.util.Comparator;

/* JADX INFO: loaded from: classes3.dex */
final class zzbbp implements Comparator {
    zzbbp(zzbbr r1) {
    }

    @Override // java.util.Comparator
    public final /* bridge */ /* synthetic */ int compare(Object r3, Object r4) {
        zzbbv r5 = (zzbbv) r3;
        zzbbv r6 = (zzbbv) r4;
        int r0 = r5.zzc - r6.zzc;
        if (r0 == 0) goto L6;
        return r0;
    L6:
        return Long.compare(r5.zza, r6.zza);
    }
}
