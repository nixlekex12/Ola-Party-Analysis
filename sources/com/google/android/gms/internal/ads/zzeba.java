package com.google.android.gms.internal.ads;

import android.content.Context;
import android.text.TextUtils;

/* JADX INFO: loaded from: classes3.dex */
final class zzeba implements zzdcg {
    private final Context zza;
    private final zzcau zzb;

    zzeba(Context r1, zzcau r2) {
        this.zza = r1;
        this.zzb = r2;
    }

    @Override // com.google.android.gms.internal.ads.zzdcg
    public final void zzdn(zzbxu r1) {
    }

    @Override // com.google.android.gms.internal.ads.zzdcg
    public final void zzdo(zzfhf r4) {
        if (TextUtils.isEmpty(r4.zzb.zzb.zzd) == true) goto L6;
        this.zzb.zzm(this.zza, r4.zza.zza.zzd);
        this.zzb.zzi(this.zza, r4.zzb.zzb.zzd);
        return;
    }
}
