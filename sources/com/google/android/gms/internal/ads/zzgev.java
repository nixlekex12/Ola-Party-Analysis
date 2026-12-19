package com.google.android.gms.internal.ads;

import java.util.Set;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes3.dex */
final class zzgev extends zzgeu {
    final AtomicReferenceFieldUpdater zza;
    final AtomicIntegerFieldUpdater zzb;

    zzgev(AtomicReferenceFieldUpdater r2, AtomicIntegerFieldUpdater r3) {
        super(null);
        this.zza = r2;
        this.zzb = r3;
    }

    @Override // com.google.android.gms.internal.ads.zzgeu
    final int zza(zzgey r2) {
        return this.zzb.decrementAndGet(r2);
    }

    @Override // com.google.android.gms.internal.ads.zzgeu
    final void zzb(zzgey r2, @CheckForNull Set r3, Set r4) {
    L2:
        AtomicReferenceFieldUpdater r5 = this.zza;
        if (androidx.concurrent.futures.a.a(r5, r2, null, r4) == true) goto L7;
        if (r5.get(r2) == null) goto L2;
        return;
    }
}
