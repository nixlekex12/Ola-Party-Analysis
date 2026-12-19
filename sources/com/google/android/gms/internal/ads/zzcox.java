package com.google.android.gms.internal.ads;

import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class zzcox implements zzcot {
    private final com.google.android.gms.ads.internal.util.zzg zza;

    public zzcox(com.google.android.gms.ads.internal.util.zzg r1) {
        this.zza = r1;
    }

    @Override // com.google.android.gms.internal.ads.zzcot
    public final void zza(Map r2) {
        boolean r3 = Boolean.parseBoolean((String) r2.get("content_vertical_opted_out"));
        this.zza.zzA(r3);
    }
}
