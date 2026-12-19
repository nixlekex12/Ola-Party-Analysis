package com.google.android.gms.internal.ads;

import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;

/* JADX INFO: loaded from: classes3.dex */
final class zzblf implements zzblp {
    zzblf() {
    }

    @Override // com.google.android.gms.internal.ads.zzblp
    public final /* bridge */ /* synthetic */ void zza(Object r3, Map r4) {
        zzchd r5 = (zzchd) r3;
        JSONArray r0 = new JSONArray((String) r4.get("args"));     // Catch: JSONException -> L9
        SharedPreferences.Editor r6 = PreferenceManager.getDefaultSharedPreferences(r5.getContext()).edit();     // Catch: JSONException -> L9
        int r7 = 0;
    L5:
        if (r7 >= r0.length()) goto L7;
        r6.remove(r0.getString(r7));     // Catch: JSONException -> L9
        r7 = r7 + 1;     // Catch: JSONException -> L9
        goto L5
    L7:
        r6.apply();     // Catch: JSONException -> L9
        return;
    L9:
        e = move-exception;
        com.google.android.gms.ads.internal.zzu.zzo().zzw(e, "GMSG clear local storage keys handler");
    }
}
