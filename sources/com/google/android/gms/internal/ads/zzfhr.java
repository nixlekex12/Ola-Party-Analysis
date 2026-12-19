package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class zzfhr {
    private final JSONObject zza;

    public zzfhr(JSONObject r1) {
        this.zza = r1;
    }

    @Nullable
    public final String zza() {
        if ((zzc() - 1) == 1) goto L6;
        return "javascript";
    L6:
        return null;
    }

    public final boolean zzb() {
        zzbeg r0 = zzbep.zzfd;
        String r1 = (String) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r0);
        return this.zza.optBoolean(r1, true);
    }

    public final int zzc() {
        int r0 = this.zza.optInt("media_type", -1);
        if (r0 != 0) goto L5;
        return 2;
    L5:
        if (r0 == 1) goto L8;
        return 3;
    L8:
        return 1;
    }
}
