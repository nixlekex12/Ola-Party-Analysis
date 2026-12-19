package com.google.android.libraries.places.internal;

import java.util.Comparator;

/* JADX INFO: loaded from: classes3.dex */
final class zzmi implements Comparator {
    zzmi() {
    }

    @Override // java.util.Comparator
    public final int compare(Object r3, Object r4) {
        zzmp r0 = zzmp.zza(r3);
        zzmp r1 = zzmp.zza(r4);
        if (r0 != r1) goto L19;
        int r2 = r0.ordinal();
        if (r2 == 0) goto L23;
        if (r2 == 1) goto L22;
        if (r2 == 2) goto L21;
        if (r2 != 3) goto L14;
        return ((Double) r3).compareTo((Double) r4);
    L14:
        throw null;
    L21:
        return ((Long) r3).compareTo((Long) r4);
    L22:
        return ((String) r3).compareTo((String) r4);
    L23:
        return ((Boolean) r3).compareTo((Boolean) r4);
    L19:
        return r0.compareTo(r1);
    }
}
