package com.google.android.gms.internal.ads;

import java.util.Objects;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes3.dex */
public final class zzeer {
    private final zzeen zza;
    private final zzgge zzb;

    public zzeer(zzeen r1, zzgge r2) {
        this.zza = r1;
        this.zzb = r2;
    }

    public final void zza(zzfkw r3) {
        final zzeen r0 = this.zza;
        Objects.requireNonNull(r0);
        Callable r1 = new zzeep(r0);
        zzgft.zzr(this.zzb.zzb(r1), new zzeeq(this, r3), this.zzb);
    }
}
