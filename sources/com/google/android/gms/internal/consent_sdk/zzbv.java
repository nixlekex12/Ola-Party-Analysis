package com.google.android.gms.internal.consent_sdk;

import android.os.Handler;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbv implements zzdn {
    private final zzdr zza;
    private final zzdr zzb;
    private final zzdr zzc;

    public zzbv(zzdr r1, zzdr r2, zzdr r3) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzdr
    public final /* bridge */ /* synthetic */ Object zza() {
        return zzb();
    }

    public final zzbu zzb() {
        zzbw r0 = (zzbw) this.zza.zza();
        Handler r1 = zzcr.zza;
        zzdp.zza(r1);
        return new zzbu(r0, r1, ((zzcb) this.zzc).zzb());
    }
}
