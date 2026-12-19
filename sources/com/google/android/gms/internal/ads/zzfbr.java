package com.google.android.gms.internal.ads;

import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class zzfbr implements zzexv {
    private final Map zza;

    public zzfbr(Map r1) {
        this.zza = r1;
    }

    @Override // com.google.android.gms.internal.ads.zzexv
    public final /* bridge */ /* synthetic */ void zzj(Object r4) {
        JSONObject r5 = (JSONObject) r4;
        r5.put("video_decoders", com.google.android.gms.ads.internal.client.zzay.zzb().zzj(this.zza));     // Catch: JSONException -> L5
        return;
    L5:
        e = move-exception;
        com.google.android.gms.ads.internal.util.zze.zza("Could not encode video decoder properties: ".concat(String.valueOf(e.getMessage())));
    }
}
