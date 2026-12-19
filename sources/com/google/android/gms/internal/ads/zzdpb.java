package com.google.android.gms.internal.ads;

import java.util.ArrayList;
import java.util.Collections;
import java.util.concurrent.Executor;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class zzdpb {
    private final Executor zza;
    private final zzdow zzb;

    public zzdpb(Executor r1, zzdow r2) {
        this.zza = r1;
        this.zzb = r2;
    }

    public final com.google.common.util.concurrent.m zza(JSONObject r8, String r9) {
        JSONArray r10 = r8.optJSONArray("custom_assets");
        if (r10 == null) goto L5;
        ArrayList r11 = new ArrayList();
        int r0 = r10.length();
        int r1 = 0;
    L7:
        if (r1 >= r0) goto L22;
        JSONObject r2 = r10.optJSONObject(r1);
        zzdpa r3 = null;
        if (r2 != null) goto L11;
    L10:
        com.google.common.util.concurrent.m r4 = zzgft.zzh(r3);
    L20:
        r11.add(r4);
        r1 = r1 + 1;
        goto L7
    L11:
        final String r5 = r2.optString("name");
        if (r5 == null) goto L10;
        String r6 = r2.optString("type");
        if ("string".equals(r6) == false) goto L18;
        r3 = new zzdpa(r5, r2.optString("string_value"));
        goto L10
    L18:
        if ("image".equals(r6) == false) goto L10;
        r4 = zzgft.zzm(this.zzb.zze(r2, "image_value"), new zzdoy(r5), this.zza);
        goto L20
    L22:
        return zzgft.zzm(zzgft.zzd(r11), new zzdoz(), this.zza);
    L5:
        return zzgft.zzh(Collections.emptyList());
    }
}
