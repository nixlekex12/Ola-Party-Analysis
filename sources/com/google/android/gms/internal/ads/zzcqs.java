package com.google.android.gms.internal.ads;

import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
final class zzcqs implements zzblp {
    final /* synthetic */ zzcqv zza;

    zzcqs(zzcqv r1) {
        this.zza = r1;
    }

    @Override // com.google.android.gms.internal.ads.zzblp
    public final void zza(Object r1, Map r2) {
        if (zzcqv.zzg(this.zza, r2) == true) goto L5;
        return;
    L5:
        zzcqv.zzb(this.zza).execute(new zzcqr(this));
    }
}
