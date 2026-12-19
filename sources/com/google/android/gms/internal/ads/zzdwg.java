package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
final class zzdwg {

    @Nullable
    private Long zza;
    private final String zzb;

    @Nullable
    private String zzc;

    @Nullable
    private Integer zzd;

    @Nullable
    private String zze;

    @Nullable
    private Integer zzf;

    /* synthetic */ zzdwg(String r1, zzdwf r2) {
        this.zzb = r1;
    }

    static /* bridge */ /* synthetic */ String zza(zzdwg r4) {
        String r0 = (String) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzjX);
        JSONObject r1 = new JSONObject();
        r1.putOpt("objectId", r4.zza);     // Catch: JSONException -> L5
        r1.put("eventCategory", r4.zzb);     // Catch: JSONException -> L5
        r1.putOpt("event", r4.zzc);     // Catch: JSONException -> L5
        r1.putOpt("errorCode", r4.zzd);     // Catch: JSONException -> L5
        r1.putOpt("rewardType", r4.zze);     // Catch: JSONException -> L5
        r1.putOpt("rewardAmount", r4.zzf);     // Catch: JSONException -> L5
    L7:
        return r0 + "(\"h5adsEvent\"," + r1.toString() + ");";
    L5:
        com.google.android.gms.ads.internal.util.client.zzm.zzj("Could not convert parameters to JSON.");
        goto L7
    }

    static /* bridge */ /* synthetic */ void zzb(zzdwg r0, Integer r1) {
        r0.zzd = r1;
    }

    static /* bridge */ /* synthetic */ void zzc(zzdwg r0, String r1) {
        r0.zzc = r1;
    }

    static /* bridge */ /* synthetic */ void zzd(zzdwg r0, Long r1) {
        r0.zza = r1;
    }

    static /* bridge */ /* synthetic */ void zze(zzdwg r0, Integer r1) {
        r0.zzf = r1;
    }

    static /* bridge */ /* synthetic */ void zzf(zzdwg r0, String r1) {
        r0.zze = r1;
    }
}
