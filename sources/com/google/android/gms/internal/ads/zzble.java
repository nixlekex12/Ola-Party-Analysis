package com.google.android.gms.internal.ads;

import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
final class zzble implements zzblp {
    zzble() {
    }

    @Override // com.google.android.gms.internal.ads.zzblp
    public final /* bridge */ /* synthetic */ void zza(Object r5, Map r6) {
        zzchd r7 = (zzchd) r5;
        JSONObject r0 = new JSONObject((String) r6.get("args"));     // Catch: JSONException -> L27
        Iterator<String> r8 = r0.keys();     // Catch: JSONException -> L27
        SharedPreferences.Editor r9 = PreferenceManager.getDefaultSharedPreferences(r7.getContext()).edit();     // Catch: JSONException -> L27
    L5:
        if (r8.hasNext() == false) goto L25;
        String r1 = r8.next();     // Catch: JSONException -> L27
        Object r2 = r0.get(r1);     // Catch: JSONException -> L27
        if ((r2 instanceof Integer) == true) goto L8;
        if ((r2 instanceof Long) == true) goto L11;
        if ((r2 instanceof Double) == true) goto L14;
        if ((r2 instanceof Float) == true) goto L18;
        if ((r2 instanceof Boolean) == true) goto L21;
        if ((r2 instanceof String) == false) goto L5;
        r9.putString(r1, (String) r2);     // Catch: JSONException -> L27
        goto L5
    L21:
        r9.putBoolean(r1, ((Boolean) r2).booleanValue());     // Catch: JSONException -> L27
        goto L5
    L18:
        float r3 = ((Float) r2).floatValue();     // Catch: JSONException -> L27
    L15:
        r9.putFloat(r1, r3);     // Catch: JSONException -> L27
        goto L5
    L14:
        r3 = ((Double) r2).floatValue();     // Catch: JSONException -> L27
        goto L15
    L11:
        r9.putLong(r1, ((Long) r2).longValue());     // Catch: JSONException -> L27
        goto L5
    L8:
        r9.putInt(r1, ((Integer) r2).intValue());     // Catch: JSONException -> L27
        goto L5
    L25:
        r9.apply();     // Catch: JSONException -> L27
        return;
    L27:
        e = move-exception;
        com.google.android.gms.ads.internal.zzu.zzo().zzw(e, "GMSG write local storage KV pairs handler");
    }
}
