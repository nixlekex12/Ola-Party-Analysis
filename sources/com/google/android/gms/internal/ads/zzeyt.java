package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class zzeyt implements zzexv {

    @Nullable
    private final AdvertisingIdClient.Info zza;

    @Nullable
    private final String zzb;
    private final zzfvd zzc;

    public zzeyt(@Nullable AdvertisingIdClient.Info r1, @Nullable String r2, zzfvd r3) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
    }

    @Override // com.google.android.gms.internal.ads.zzexv
    public final /* bridge */ /* synthetic */ void zzj(Object r4) {
        JSONObject r5 = com.google.android.gms.ads.internal.util.zzbw.zzg((JSONObject) r4, "pii");     // Catch: JSONException -> L15
        AdvertisingIdClient.Info r0 = this.zza;     // Catch: JSONException -> L15
        if (r0 != null) goto L6;
    L11:
        String r1 = this.zzb;     // Catch: JSONException -> L15
        if (r1 == null) goto L20;
        r5.put("pdid", r1);     // Catch: JSONException -> L15
        r5.put("pdidtype", "ssaid");     // Catch: JSONException -> L15
        return;
    L20:
        return;
    L6:
        if (TextUtils.isEmpty(r0.getId()) == true) goto L11;
        r5.put("rdid", this.zza.getId());     // Catch: JSONException -> L15
        r5.put("is_lat", this.zza.isLimitAdTrackingEnabled());     // Catch: JSONException -> L15
        r5.put("idtype", "adid");     // Catch: JSONException -> L15
        zzfvd r2 = this.zzc;     // Catch: JSONException -> L15
        if (r2.zzc() == false) goto L19;
        r5.put("paidv1_id_android_3p", r2.zzb());     // Catch: JSONException -> L15
        r5.put("paidv1_creation_time_android_3p", this.zzc.zza());     // Catch: JSONException -> L15
        return;
    L19:
        return;
    L15:
        e = move-exception;
        com.google.android.gms.ads.internal.util.zze.zzb("Failed putting Ad ID.", e);
    }
}
