package com.google.android.gms.internal.measurement;

import java.util.List;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes3.dex */
public final class zzu extends zzai {
    private final Callable zza;

    public zzu(String r1, Callable r2) {
        super("internal.appMetadata");
        this.zza = r2;
    }

    @Override // com.google.android.gms.internal.measurement.zzai
    public final zzap zza(zzg r1, List r2) {
        return zzi.zzb(this.zza.call());
    L5:
        return zzap.zzf;
    }
}
