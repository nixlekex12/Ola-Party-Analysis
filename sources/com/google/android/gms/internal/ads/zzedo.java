package com.google.android.gms.internal.ads;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
final class zzedo implements zzbqa {
    zzedo() {
    }

    @Override // com.google.android.gms.internal.ads.zzbqa
    public final /* bridge */ /* synthetic */ JSONObject zzb(Object r7) throws JSONException {
        zzedp r8 = (zzedp) r7;
        JSONObject r0 = new JSONObject();
        JSONObject r1 = new JSONObject();
        JSONObject r2 = new JSONObject();
        zzbeg r3 = zzbep.zzjn;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r3)).booleanValue() == false) goto L5;
        r1.put("ad_request_url", r8.zzd.zzg());
        r1.put("ad_request_post_body", r8.zzd.zzf());
    L5:
        r1.put("base_url", r8.zzd.zzd());
        r1.put("signals", r8.zzc);
        r2.put("body", r8.zzb.zzc);
        r2.put("headers", com.google.android.gms.ads.internal.client.zzay.zzb().zzj(r8.zzb.zzb));
        r2.put("response_code", r8.zzb.zza);
        r2.put("latency", r8.zzb.zzd);
        r0.put("request", r1);
        r0.put("response", r2);
        r0.put("flags", r8.zzd.zzi());
        return r0;
    }
}
