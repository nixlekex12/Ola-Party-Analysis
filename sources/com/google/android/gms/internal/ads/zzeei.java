package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class zzeei {
    private final zzbxo zza;

    zzeei(zzbxo r1) {
        this.zza = r1;
    }

    public static void zza(Map r3, JSONObject r4) {
        if (r4 == null) goto L16;
        JSONObject r5 = r4.optJSONObject("pii");
        if (r5 != null) goto L7;
        com.google.android.gms.ads.internal.util.zze.zza("DSID signal does not exist.");
        return;
    L7:
        if (TextUtils.isEmpty(r5.optString("doritos", "")) == true) goto L10;
        r3.put("x-afma-drt-cookie", r5.optString("doritos", ""));
    L10:
        if (TextUtils.isEmpty(r5.optString("doritos_v2", "")) == true) goto L15;
        r3.put("x-afma-drt-v2-cookie", r5.optString("doritos_v2", ""));
        return;
    L15:
        return;
    }

    public final void zzb() {
        com.google.common.util.concurrent.m r0 = this.zza.zza();
        zzbeg r1 = zzbep.zzhP;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r1)).booleanValue() == false) goto L6;
        zzccl.zzb(r0, "persistFlags");
        return;
    L6:
        zzccl.zza(r0, "persistFlags");
    }
}
