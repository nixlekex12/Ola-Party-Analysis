package com.google.android.gms.internal.ads;

import java.util.concurrent.atomic.AtomicReference;
import javax.annotation.ParametersAreNonnullByDefault;

/* JADX INFO: loaded from: classes3.dex */
@ParametersAreNonnullByDefault
public final class zzepf implements zzdbw {
    private final AtomicReference zza;

    public zzepf() {
        this.zza = new AtomicReference();
    }

    public final void zza(com.google.android.gms.ads.internal.client.zzdg r2) {
        this.zza.set(r2);
    }

    @Override // com.google.android.gms.internal.ads.zzdbw
    public final void zzh(final com.google.android.gms.ads.internal.client.zzs r2) {
        zzfdx r0 = new zzepe(r2);
        zzfdy.zza(this.zza, r0);
    }
}
