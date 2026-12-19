package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
final class zzm extends zzai {
    final /* synthetic */ zzo zza;

    zzm(zzn r1, String r2, zzo r3) {
        this.zza = r3;
        super("getValue");
    }

    @Override // com.google.android.gms.internal.measurement.zzai
    public final zzap zza(zzg r3, List r4) {
        zzh.zzh("getValue", 2, r4);
        zzap r0 = r3.zzb((zzap) r4.get(0));
        zzap r5 = r3.zzb((zzap) r4.get(1));
        String r6 = r0.zzi();
        String r7 = this.zza.zza(r6);
        if (r7 != null) goto L5;
        return r5;
    L5:
        return new zzat(r7);
    }
}
