package com.google.android.gms.internal.consent_sdk;

import android.app.Application;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
public final class zzao implements zzdn {
    private final zzdr zza;
    private final zzdr zzb;
    private final zzdr zzc;

    public zzao(zzdr r1, zzdr r2, zzdr r3) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzdr
    public final /* bridge */ /* synthetic */ Object zza() {
        return zzb();
    }

    public final zzan zzb() {
        Application r0 = (Application) this.zza.zza();
        zzap r1 = (zzap) this.zzb.zza();
        Executor r2 = zzcr.zzb;
        zzdp.zza(r2);
        return new zzan(r0, r1, r2);
    }
}
