package com.google.android.gms.internal.ads;

import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class zzcpe implements zzcou {
    private final zzdya zza;

    zzcpe(zzdya r1) {
        this.zza = r1;
    }

    @Override // com.google.android.gms.internal.ads.zzcou
    public final void zza(JSONObject r3) {
        if (r3 == null) goto L8;
        zzbeg r0 = zzbep.zzjk;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r0)).booleanValue() == false) goto L9;
        this.zza.zzn(r3);
        return;
    L9:
        return;
    }
}
