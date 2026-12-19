package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class zzfaa implements zzexv {
    private final String zza;

    public zzfaa(String r1) {
        this.zza = r1;
    }

    @Override // com.google.android.gms.internal.ads.zzexv
    public final /* bridge */ /* synthetic */ void zzj(Object r3) {
        JSONObject r4 = com.google.android.gms.ads.internal.util.zzbw.zzg((JSONObject) r3, "pii");     // Catch: JSONException -> L7
        if (TextUtils.isEmpty(this.zza) == true) goto L12;
        r4.put("attok", this.zza);     // Catch: JSONException -> L7
        return;
    L12:
        return;
    L7:
        e = move-exception;
        com.google.android.gms.ads.internal.util.zze.zzb("Failed putting attestation token.", e);
    }
}
