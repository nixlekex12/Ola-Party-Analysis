package com.google.android.gms.ads.internal.util;

import android.content.Context;

/* JADX INFO: loaded from: classes2.dex */
public final class zzca extends zzb {
    private final com.google.android.gms.ads.internal.util.client.zzr zza;
    private final String zzb;

    public zzca(Context r2, String r3, String r4) {
        this.zza = new com.google.android.gms.ads.internal.util.client.zzr(com.google.android.gms.ads.internal.zzu.zzp().zzc(r2, r3));
        this.zzb = r4;
    }

    @Override // com.google.android.gms.ads.internal.util.zzb
    public final void zza() {
        this.zza.zza(this.zzb);
    }
}
