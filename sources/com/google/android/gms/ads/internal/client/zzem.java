package com.google.android.gms.ads.internal.client;

import android.os.Bundle;
import android.text.TextUtils;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class zzem {
    private final String zza;
    private final Bundle zzb;
    private final String zzc;

    public zzem(String r1, Bundle r2, String r3) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
    }

    public final Bundle zza() {
        return this.zzb;
    }

    public final String zzb() {
        return this.zza;
    }

    public final String zzc() {
        if (TextUtils.isEmpty(this.zzc) == false) goto L9;
    L7:
        return "";
    L9:
        return new JSONObject(this.zzc).optString("request_id", "");
    }
}
