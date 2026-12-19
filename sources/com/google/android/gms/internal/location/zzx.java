package com.google.android.gms.internal.location;

import com.google.android.gms.common.api.internal.BaseImplementation;

/* JADX INFO: loaded from: classes3.dex */
final class zzx extends zzah {
    private final BaseImplementation.ResultHolder zza;

    zzx(BaseImplementation.ResultHolder r1) {
        this.zza = r1;
    }

    @Override // com.google.android.gms.internal.location.zzai
    public final void zzb(zzaa r2) {
        this.zza.setResult(r2.getStatus());
    }

    @Override // com.google.android.gms.internal.location.zzai
    public final void zzc() {
    }
}
