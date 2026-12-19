package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class zzdzt implements zzhkp {
    private final zzhlg zza;

    public zzdzt(zzhlg r1) {
        this.zza = r1;
    }

    @Override // com.google.android.gms.internal.ads.zzhlg
    public final /* bridge */ /* synthetic */ Object zzb() {
        zzfho r0 = ((zzczc) this.zza).zza();
        zzbeg r1 = zzbep.zzhv;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r1)).booleanValue() == false) goto L14;
        String r2 = r0.zzd.zzx;
        if (TextUtils.isEmpty(r2) == true) goto L11;
        String r3 = new JSONObject(r2).getString("request_id");     // Catch: JSONException -> L9
        if (TextUtils.isEmpty(r3) == true) goto L11;
    L15:
        zzhkx.zzb(r3);
        return r3;
    L11:
        if (r0.zzd.zzs == null) goto L14;
        r3 = new JSONObject(r0.zzd.zzs.zza).getString("request_id");     // Catch: JSONException -> L17
        if (TextUtils.isEmpty(r3) == false) goto L15;
    L14:
        r3 = String.valueOf(com.google.android.gms.ads.internal.client.zzay.zze().nextInt() & Integer.MAX_VALUE);
        goto L15
    }
}
