package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class zzfbn implements zzexv {
    private final String zza;

    public zzfbn(String r1) {
        this.zza = r1;
    }

    @Override // com.google.android.gms.internal.ads.zzexv
    public final /* bridge */ /* synthetic */ void zzj(Object r3) {
        JSONObject r4 = (JSONObject) r3;
    L7:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzk("Failed putting trustless token.", e);
        return;
    L4:
        if (TextUtils.isEmpty(this.zza) == true) goto L12;
        com.google.android.gms.ads.internal.util.zzbw.zzg(r4, "pii").put("adsid", this.zza);     // Catch: JSONException -> L7
        return;
    }
}
