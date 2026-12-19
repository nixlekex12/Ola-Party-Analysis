package com.google.android.gms.internal.ads;

import java.util.Set;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes3.dex */
final class zzgex extends zzgeu {
    private zzgex() {
        throw null;
    }

    /* synthetic */ zzgex(zzgew r1) {
        super(null);
    }

    @Override // com.google.android.gms.internal.ads.zzgeu
    final int zza(zzgey r2) {
        monitor-enter(r2);
        int r0 = zzgey.zzz(r2) - 1;     // Catch: Throwable -> L6
        zzgey.zzD(r2, r0);     // Catch: Throwable -> L6
        monitor-exit(r2);     // Catch: Throwable -> L6
        return r0;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.internal.ads.zzgeu
    final void zzb(zzgey r1, @CheckForNull Set r2, Set r3) {
        monitor-enter(r1);
    L8:
        th = move-exception;
        throw th;
    L4:
        if (zzgey.zzB(r1) != null) goto L6;
        zzgey.zzE(r1, r3);     // Catch: Throwable -> L8
    L6:
        monitor-exit(r1);     // Catch: Throwable -> L8
    }
}
