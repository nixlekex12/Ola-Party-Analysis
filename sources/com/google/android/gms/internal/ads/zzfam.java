package com.google.android.gms.internal.ads;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class zzfam implements zzexv {
    private final String zza;
    private final String zzb;

    public zzfam(String r1, String r2) {
        this.zza = r1;
        this.zzb = r2;
    }

    @Override // com.google.android.gms.internal.ads.zzexv
    public final /* bridge */ /* synthetic */ void zzj(Object r3) {
        JSONObject r4 = com.google.android.gms.ads.internal.util.zzbw.zzg((JSONObject) r3, "pii");     // Catch: JSONException -> L5
        r4.put("doritos", this.zza);     // Catch: JSONException -> L5
        r4.put("doritos_v2", this.zzb);     // Catch: JSONException -> L5
        return;
    L5:
        com.google.android.gms.ads.internal.util.zze.zza("Failed putting doritos string.");
    }
}
