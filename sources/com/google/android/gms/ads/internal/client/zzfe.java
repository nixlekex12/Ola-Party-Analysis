package com.google.android.gms.ads.internal.client;

import androidx.annotation.Nullable;
import com.google.android.gms.ads.AdValue;
import com.google.android.gms.ads.OnPaidEventListener;

/* JADX INFO: loaded from: classes2.dex */
public final class zzfe extends zzdf {

    @Nullable
    private final OnPaidEventListener zza;

    public zzfe(@Nullable OnPaidEventListener r1) {
        this.zza = r1;
    }

    @Override // com.google.android.gms.ads.internal.client.zzdg
    public final void zze(zzs r6) {
        OnPaidEventListener r0 = this.zza;
        if (r0 == null) goto L6;
        r0.onPaidEvent(AdValue.zza(r6.zzb, r6.zzc, r6.zzd));
        return;
    }

    @Override // com.google.android.gms.ads.internal.client.zzdg
    public final boolean zzf() {
        if (this.zza != null) goto L6;
        return true;
    L6:
        return false;
    }
}
