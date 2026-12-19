package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
final class zzfai implements zzexw {
    private final JSONObject zza;

    zzfai(Context r2) {
        this.zza = zzbxq.zzc(r2, VersionInfoParcel.forPackage());
    }

    @Override // com.google.android.gms.internal.ads.zzexw
    public final int zza() {
        return 46;
    }

    @Override // com.google.android.gms.internal.ads.zzexw
    public final com.google.common.util.concurrent.m zzb() {
        zzbeg r0 = zzbep.zzlT;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r0)).booleanValue() == false) goto L7;
        zzexv r1 = new zzfag();
    L6:
        return zzgft.zzh(r1);
    L7:
        r1 = new zzfah(this);
        goto L6
    }

    final /* synthetic */ void zzc(JSONObject r3) {
        r3.put("gms_sdk_env", this.zza);     // Catch: JSONException -> L4
        return;
    L4:
        com.google.android.gms.ads.internal.util.zze.zza("Failed putting version constants.");
    }
}
