package com.google.android.gms.internal.ads;

import java.lang.ref.WeakReference;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
final class zzdkp implements zzblp {
    private final WeakReference zza;

    /* synthetic */ zzdkp(zzdkq r1, zzdko r2) {
        this.zza = new WeakReference(r1);
    }

    @Override // com.google.android.gms.internal.ads.zzblp
    public final void zza(Object r1, Map r2) {
        zzdkq r3 = (zzdkq) this.zza.get();
        if (r3 != null) goto L5;
        return;
    L5:
        zzdkq.zzc(r3).zza();
    }
}
