package com.google.android.gms.internal.consent_sdk;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
public final class zzf implements zzdn {
    private final zzdr zza;

    public zzf(zzdr r1) {
        this.zza = r1;
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzdr
    public final /* bridge */ /* synthetic */ Object zza() {
        Executor r0 = zzcr.zzb;
        zzdp.zza(r0);
        return new zze(r0);
    }
}
