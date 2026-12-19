package com.google.android.gms.internal.consent_sdk;

import android.app.Application;

/* JADX INFO: loaded from: classes3.dex */
public final class zzo implements zzdn {
    private final zzdr zza;
    private final zzdr zzb;

    public zzo(zzdr r1, zzdr r2) {
        this.zza = r1;
        this.zzb = r2;
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzdr
    public final /* bridge */ /* synthetic */ Object zza() {
        return zzb();
    }

    public final zzl zzb() {
        return new zzl((Application) this.zza.zza(), (zzap) this.zzb.zza());
    }
}
