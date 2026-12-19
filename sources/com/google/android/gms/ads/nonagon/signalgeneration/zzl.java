package com.google.android.gms.ads.nonagon.signalgeneration;

import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.internal.ads.zzbeg;
import com.google.android.gms.internal.ads.zzbep;
import com.google.android.gms.internal.ads.zzdhu;
import com.google.android.gms.internal.ads.zzdux;

/* JADX INFO: loaded from: classes2.dex */
public final class zzl implements zzdhu {
    private final zzdux zza;
    private final zzk zzb;
    private final String zzc;

    @VisibleForTesting
    public zzl(zzdux r1, zzk r2, String r3) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
    }

    @Override // com.google.android.gms.internal.ads.zzdhu
    public final void zze(@Nullable zzax r4) {
        if (r4 == null) goto L8;
        zzbeg r0 = zzbep.zzhg;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r0)).booleanValue() == false) goto L9;
        zzk r1 = this.zzb;
        String r2 = this.zzc;
        zzdux r3 = this.zza;
        r1.zzd(r2, r4.zzb, r3);
        return;
    L9:
        return;
    }

    @Override // com.google.android.gms.internal.ads.zzdhu
    public final void zzf(@Nullable String r1) {
    }
}
