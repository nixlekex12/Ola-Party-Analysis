package com.google.android.gms.internal.measurement;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class zzk extends zzai {
    private final zzab zza;

    public zzk(zzab r2) {
        super("internal.eventLogger");
        this.zza = r2;
    }

    @Override // com.google.android.gms.internal.measurement.zzai
    public final zzap zza(zzg r5, List r6) {
        zzh.zzh(this.zzd, 3, r6);
        String r0 = r5.zzb((zzap) r6.get(0)).zzi();
        long r1 = (long) zzh.zza(r5.zzb((zzap) r6.get(1)).zzh().doubleValue());
        zzap r7 = r5.zzb((zzap) r6.get(2));
        if ((r7 instanceof zzam) == false) goto L5;
        Map r8 = zzh.zzg((zzam) r7);
    L6:
        this.zza.zze(r0, r1, r8);
        return zzap.zzf;
    L5:
        r8 = new HashMap();
        goto L6
    }
}
