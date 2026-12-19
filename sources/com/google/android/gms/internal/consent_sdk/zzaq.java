package com.google.android.gms.internal.consent_sdk;

import android.app.Application;

/* JADX INFO: loaded from: classes3.dex */
public final class zzaq implements zzdn {
    private final zzdr zza;

    public zzaq(zzdr r1) {
        this.zza = r1;
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzdr
    public final /* bridge */ /* synthetic */ Object zza() {
        return new zzap((Application) this.zza.zza());
    }
}
