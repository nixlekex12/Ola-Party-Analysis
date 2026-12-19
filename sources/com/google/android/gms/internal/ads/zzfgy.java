package com.google.android.gms.internal.ads;

import android.util.JsonReader;
import androidx.annotation.Nullable;
import java.io.IOException;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class zzfgy {

    @Nullable
    public final String zza;

    @Nullable
    public final String zzb;
    public final JSONObject zzc;
    public final JSONObject zzd;

    zzfgy(JsonReader r3) throws IllegalStateException, IOException, JSONException, NumberFormatException {
        JSONObject r4 = com.google.android.gms.ads.internal.util.zzbw.zzi(r3);
        this.zzd = r4;
        this.zza = r4.optString("ad_html", null);
        this.zzb = r4.optString("ad_base_url", null);
        this.zzc = r4.optJSONObject("ad_json");
    }
}
