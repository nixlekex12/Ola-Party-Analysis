package com.google.android.gms.internal.ads;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
final class zzdxu {
    private final String zza;
    private final String zzb;
    private final String zzc;
    private final int zzd;
    private final String zze;
    private final int zzf;
    private final boolean zzg;

    public zzdxu(String r1, String r2, String r3, int r4, String r5, int r6, boolean r7) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
        this.zzd = r4;
        this.zze = r5;
        this.zzf = r6;
        this.zzg = r7;
    }

    public final JSONObject zza() throws JSONException {
        JSONObject r0 = new JSONObject();
        r0.put("adapterClassName", this.zza);
        r0.put("version", this.zzc);
        zzbeg r1 = zzbep.zzjq;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r1)).booleanValue() == false) goto L5;
        r0.put("sdkVersion", this.zzb);
    L5:
        r0.put("status", this.zzd);
        r0.put("description", this.zze);
        r0.put("initializationLatencyMillis", this.zzf);
        zzbeg r2 = zzbep.zzjr;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r2)).booleanValue() == false) goto L8;
        r0.put("supportsInitialization", this.zzg);
    L8:
        return r0;
    }
}
