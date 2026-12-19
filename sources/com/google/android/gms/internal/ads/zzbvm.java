package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbvm {
    public final boolean zza;
    public final String zzb;

    public zzbvm(boolean r1, String r2) {
        this.zza = r1;
        this.zzb = r2;
    }

    @Nullable
    public static zzbvm zza(JSONObject r3) {
        return new zzbvm(r3.optBoolean("enable_prewarming", false), r3.optString("prefetch_url", ""));
    }
}
