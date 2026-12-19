package com.google.android.gms.internal.ads;

import android.content.SharedPreferences;
import android.os.Bundle;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
final class zzbee extends zzbeg {
    zzbee(int r7, String r8, String r9, String r10) {
        super(1, r8, r9, r10, null);
    }

    @Override // com.google.android.gms.internal.ads.zzbeg
    public final /* bridge */ /* synthetic */ Object zza(JSONObject r3) {
        return r3.optString(zzn(), (String) zzm());
    }

    @Override // com.google.android.gms.internal.ads.zzbeg
    public final /* bridge */ /* synthetic */ Object zzb(Bundle r3) {
        if (r3.containsKey("com.google.android.gms.ads.flag.".concat(zzn())) == false) goto L6;
        return r3.getString("com.google.android.gms.ads.flag.".concat(zzn()));
    L6:
        return (String) zzm();
    }

    @Override // com.google.android.gms.internal.ads.zzbeg
    public final /* bridge */ /* synthetic */ Object zzc(SharedPreferences r3) {
        return r3.getString(zzn(), (String) zzm());
    }

    @Override // com.google.android.gms.internal.ads.zzbeg
    public final /* bridge */ /* synthetic */ void zzd(SharedPreferences.Editor r2, Object r3) {
        String r0 = zzn();
        r2.putString(r0, (String) r3);
    }
}
