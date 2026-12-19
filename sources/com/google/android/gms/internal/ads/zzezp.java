package com.google.android.gms.internal.ads;

import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class zzezp implements zzexv {
    private final JSONObject zza;

    public zzezp(JSONObject r1) {
        this.zza = r1;
    }

    @Override // com.google.android.gms.internal.ads.zzexv
    public final /* bridge */ /* synthetic */ void zzj(Object r5) {
        JSONObject r6 = com.google.android.gms.ads.internal.util.zzbw.zzg((JSONObject) r5, "content_info");     // Catch: JSONException -> L9
        JSONObject r0 = this.zza;     // Catch: JSONException -> L9
        Iterator<String> r1 = r0.keys();     // Catch: JSONException -> L9
    L5:
        if (r1.hasNext() == false) goto L8;
        String r2 = r1.next();     // Catch: JSONException -> L9
        r6.put(r2, r0.get(r2));     // Catch: JSONException -> L9
        goto L5
    L8:
        return;
    L9:
        com.google.android.gms.ads.internal.util.zze.zza("Failed putting app indexing json.");
    }
}
