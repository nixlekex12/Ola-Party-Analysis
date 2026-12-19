package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class zzejy implements zzehn {
    private final zzdst zza;

    public zzejy(zzdst r1) {
        this.zza = r1;
    }

    @Override // com.google.android.gms.internal.ads.zzehn
    @Nullable
    public final zzeho zza(String r3, JSONObject r4) throws zzfhv {
        return new zzeho(this.zza.zzc(r3, r4), new zzejh(), r3);
    }
}
