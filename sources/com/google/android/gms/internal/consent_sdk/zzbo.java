package com.google.android.gms.internal.consent_sdk;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbo implements zzdn {
    private final zzdr zza;
    private final zzdr zzb;

    public zzbo(zzdr r1, zzdr r2) {
        this.zza = r1;
        this.zzb = r2;
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzdr
    public final /* synthetic */ Object zza() {
        Executor r0 = zzcr.zzb;
        zzdp.zza(r0);
        return new zzbn(this.zza, r0);
    }
}
