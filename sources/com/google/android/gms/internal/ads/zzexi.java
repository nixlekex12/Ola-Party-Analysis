package com.google.android.gms.internal.ads;

import android.os.Bundle;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class zzexi implements zzexv {

    @Nullable
    public final String zza;

    @Nullable
    public final String zzb;

    @Nullable
    public final String zzc;

    @Nullable
    public final String zzd;

    @Nullable
    public final Long zze;

    public zzexi(@Nullable String r1, @Nullable String r2, @Nullable String r3, @Nullable String r4, @Nullable Long r5) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
        this.zzd = r4;
        this.zze = r5;
    }

    @Override // com.google.android.gms.internal.ads.zzexv
    public final /* bridge */ /* synthetic */ void zzj(Object r4) {
        Bundle r5 = (Bundle) r4;
        zzfic.zzc(r5, "gmp_app_id", this.zza);
        zzfic.zzc(r5, "fbs_aiid", this.zzb);
        zzfic.zzc(r5, "fbs_aeid", this.zzc);
        zzfic.zzc(r5, "apm_id_origin", this.zzd);
        Long r0 = this.zze;
        if (r0 == null) goto L6;
        r5.putLong("sai_timeout", r0.longValue());
        return;
    }
}
