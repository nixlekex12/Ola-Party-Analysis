package com.google.android.gms.internal.ads;

import android.content.Context;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class zzcpj implements zzcot {
    private final Context zza;
    private final com.google.android.gms.ads.internal.util.zzg zzb;

    public zzcpj(Context r2) {
        this.zzb = com.google.android.gms.ads.internal.zzu.zzo().zzi();
        this.zza = r2;
    }

    @Override // com.google.android.gms.internal.ads.zzcot
    public final void zza(Map r2) {
        if (r2.isEmpty() == true) goto L13;
        String r3 = (String) r2.get("gad_idless");
        if (r3 == null) goto L11;
        com.google.android.gms.ads.internal.util.zzg r0 = this.zzb;
        boolean r4 = Boolean.parseBoolean(r3);
        r0.zzI(r4);
        if (r4 == false) goto L12;
        com.google.android.gms.ads.internal.util.zzad.zzc(this.zza);
        return;
    L12:
        return;
    L11:
        return;
    }
}
