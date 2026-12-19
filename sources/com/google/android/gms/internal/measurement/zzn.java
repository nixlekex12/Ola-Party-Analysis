package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class zzn extends zzai {
    private final zzo zza;

    public zzn(String r3, zzo r4) {
        super("internal.remoteConfig");
        this.zza = r4;
        this.zze.put("getValue", new zzm(this, "getValue", r4));
    }

    @Override // com.google.android.gms.internal.measurement.zzai
    public final zzap zza(zzg r1, List r2) {
        return zzap.zzf;
    }
}
