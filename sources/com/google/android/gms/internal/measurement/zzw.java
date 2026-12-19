package com.google.android.gms.internal.measurement;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes3.dex */
public final class zzw extends zzai {
    final Map zza;
    private final zzj zzb;

    public zzw(zzj r2) {
        super("require");
        this.zza = new HashMap();
        this.zzb = r2;
    }

    @Override // com.google.android.gms.internal.measurement.zzai
    public final zzap zza(zzg r3, List r4) {
        zzh.zzh("require", 1, r4);
        String r5 = r3.zzb((zzap) r4.get(0)).zzi();
        if (this.zza.containsKey(r5) == true) goto L5;
        zzj r6 = this.zzb;
        if (r6.zza.containsKey(r5) == true) goto L18;
        zzap r7 = zzap.zzf;
    L15:
        if ((r7 instanceof zzai) == false) goto L17;
        this.zza.put(r5, (zzai) r7);
    L17:
        return r7;
    L18:
        r7 = (zzap) ((Callable) r6.zza.get(r5)).call();     // Catch: Exception -> L11
    L12:
        throw new IllegalStateException("Failed to create API implementation: ".concat(String.valueOf(r5)));
    L5:
        return (zzap) this.zza.get(r5);
    }
}
