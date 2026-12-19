package com.google.android.gms.internal.ads;

import android.os.Bundle;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbke implements zzblp {
    private final zzbkf zza;

    public zzbke(zzbkf r1) {
        this.zza = r1;
    }

    @Override // com.google.android.gms.internal.ads.zzblp
    public final void zza(Object r4, Map r5) {
        if (this.zza != null) goto L5;
        return;
    L5:
        String r6 = (String) r5.get("name");
        if (r6 != null) goto L8;
        com.google.android.gms.ads.internal.util.client.zzm.zzi("Ad metadata with no name parameter.");
        r6 = "";
    L8:
        Bundle r2 = null;
        if (r5.containsKey("info") == true) goto L19;
    L14:
        if (r2 != null) goto L17;
        com.google.android.gms.ads.internal.util.client.zzm.zzg("Failed to convert ad metadata to Bundle.");
        return;
    L17:
        this.zza.zza(r6, r2);
        return;
    L19:
        r2 = com.google.android.gms.ads.internal.util.zzbw.zza(new JSONObject((String) r5.get("info")));     // Catch: JSONException -> L12
    L12:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzh("Failed to convert ad metadata to JSON.", e);
        goto L14
    }
}
