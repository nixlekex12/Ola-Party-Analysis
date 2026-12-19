package com.google.android.gms.internal.ads;

import android.content.SharedPreferences;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class zzdyh implements SharedPreferences.OnSharedPreferenceChangeListener {
    private final JSONObject zza;
    private List zzb;

    @VisibleForTesting
    zzdyh() {
        this.zza = new JSONObject();
    }

    @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
    public final void onSharedPreferenceChanged(SharedPreferences r2, @Nullable String r3) {
        if (r3 != null) goto L5;
        return;
    L5:
        if (this.zzb.contains(r3) == false) goto L16;
        Object r4 = r2.getAll().get(r3);     // Catch: JSONException -> L12
        if (r4 != null) goto L10;
        this.zza.remove(r3);     // Catch: JSONException -> L12
        return;
    L10:
        this.zza.put(r3, r4);     // Catch: JSONException -> L12
        return;
    L12:
        e = move-exception;
        com.google.android.gms.ads.internal.zzu.zzo().zzv(e, "InspectorSharedPreferenceCollector.onSharedPreferenceChanged");
        return;
    }

    public final JSONObject zza() throws JSONException {
        return this.zza;
    }

    final void zzb(SharedPreferences r2, List r3) {
        this.zzb = r3;
        r2.registerOnSharedPreferenceChangeListener(this);
        Iterator r4 = r3.iterator();
    L4:
        if (r4.hasNext() == false) goto L6;
        onSharedPreferenceChanged(r2, (String) r4.next());
        goto L4
    }
}
