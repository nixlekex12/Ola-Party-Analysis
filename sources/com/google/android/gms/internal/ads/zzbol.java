package com.google.android.gms.internal.ads;

import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class zzbol {
    public static void zza(zzbom r1, String r2, Map r3) {
        r1.zze(r2, com.google.android.gms.ads.internal.client.zzay.zzb().zzj(r3));
        return;
    L5:
        com.google.android.gms.ads.internal.util.client.zzm.zzj("Could not convert parameters to JSON.");
    }

    public static void zzb(zzbom r2, String r3, JSONObject r4) {
        String r5 = r4.toString();
        StringBuilder r0 = new StringBuilder();
        r0.append("(window.AFMA_ReceiveMessage || function() {})('");
        r0.append(r3);
        r0.append("',");
        r0.append(r5);
        r0.append(");");
        com.google.android.gms.ads.internal.util.client.zzm.zze("Dispatching AFMA event: ".concat(r0.toString()));
        r2.zza(r0.toString());
    }

    public static void zzc(zzbom r1, String r2, String r3) {
        r1.zza(r2 + "(" + r3 + ");");
    }

    public static void zzd(zzbom r0, String r1, JSONObject r2) {
        r0.zzb(r1, r2.toString());
    }
}
