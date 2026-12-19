package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class zzfaq implements zzexv {
    private final List zza;

    public zzfaq(List r1) {
        this.zza = r1;
    }

    @Override // com.google.android.gms.internal.ads.zzexv
    public final /* bridge */ /* synthetic */ void zzj(Object r4) {
        JSONObject r5 = (JSONObject) r4;
        r5.put("eid", TextUtils.join(",", this.zza));     // Catch: JSONException -> L5
        return;
    L5:
        com.google.android.gms.ads.internal.util.zze.zza("Failed putting experiment ids.");
    }
}
