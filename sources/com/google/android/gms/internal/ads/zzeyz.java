package com.google.android.gms.internal.ads;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class zzeyz implements zzexv {
    private final String zza;

    public zzeyz(String r1) {
        this.zza = r1;
    }

    @Override // com.google.android.gms.internal.ads.zzexv
    public final /* bridge */ /* synthetic */ void zzj(Object r3) {
        JSONObject r4 = (JSONObject) r3;
        r4.put("ms", this.zza);     // Catch: JSONException -> L5
        return;
    L5:
        e = move-exception;
        com.google.android.gms.ads.internal.util.zze.zzb("Failed putting Ad ID.", e);
    }
}
