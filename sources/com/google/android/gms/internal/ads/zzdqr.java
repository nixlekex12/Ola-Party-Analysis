package com.google.android.gms.internal.ads;

import java.lang.ref.WeakReference;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
final class zzdqr implements zzblp {
    final /* synthetic */ zzdqs zza;
    private final WeakReference zzb;
    private final String zzc;
    private final zzblp zzd;

    /* synthetic */ zzdqr(zzdqs r1, WeakReference r2, String r3, zzblp r4, zzdqq r5) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
        this.zzd = r4;
    }

    @Override // com.google.android.gms.internal.ads.zzblp
    public final void zza(Object r2, Map r3) {
        Object r4 = this.zzb.get();
        if (r4 != null) goto L6;
        this.zza.zzn(this.zzc, this);
        return;
    L6:
        this.zzd.zza(r4, r3);
    }
}
