package com.google.android.gms.measurement.internal;

import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
final class zzkz implements zzfa {
    final /* synthetic */ String zza;
    final /* synthetic */ zzli zzb;

    zzkz(zzli r1, String r2) {
        this.zzb = r1;
        this.zza = r2;
    }

    @Override // com.google.android.gms.measurement.internal.zzfa
    public final void zza(String r1, int r2, Throwable r3, byte[] r4, Map r5) {
        this.zzb.zzJ(r2, r3, r4, this.zza);
    }
}
