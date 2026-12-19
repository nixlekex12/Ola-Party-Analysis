package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class zzema implements zzehn {
    private final Map zza;
    private final zzdst zzb;

    public zzema(zzdst r2) {
        this.zza = new HashMap();
        this.zzb = r2;
    }

    @Override // com.google.android.gms.internal.ads.zzehn
    @Nullable
    public final zzeho zza(String r3, JSONObject r4) throws zzfhv {
        monitor-enter(this);
        zzeho r0 = (zzeho) this.zza.get(r3);     // Catch: Throwable -> L8
        if (r0 != null) goto L6;
        r0 = new zzeho(this.zzb.zzc(r3, r4), new zzeji(), r3);     // Catch: Throwable -> L8
        this.zza.put(r3, r0);     // Catch: Throwable -> L8
    L6:
        monitor-exit(this);     // Catch: Throwable -> L8
        return r0;
    L8:
        th = move-exception;
        throw th;
    }
}
