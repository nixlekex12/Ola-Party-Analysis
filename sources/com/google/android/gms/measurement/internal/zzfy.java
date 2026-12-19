package com.google.android.gms.measurement.internal;

import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
final class zzfy implements com.google.android.gms.internal.measurement.zzo {
    final /* synthetic */ String zza;
    final /* synthetic */ zzfz zzb;

    zzfy(zzfz r1, String r2) {
        this.zzb = r1;
        this.zza = r2;
    }

    @Override // com.google.android.gms.internal.measurement.zzo
    public final String zza(String r3) {
        Map r0 = (Map) zzfz.zzj(this.zzb).get(this.zza);
        if (r0 != null) goto L5;
        return null;
    L5:
        if (r0.containsKey(r3) == true) goto L8;
        return null;
    L8:
        return (String) r0.get(r3);
    }
}
