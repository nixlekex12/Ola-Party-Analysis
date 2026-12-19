package com.google.android.gms.internal.ads;

import android.content.SharedPreferences;
import android.os.Bundle;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
final class zzbeb extends zzbeg {
    zzbeb(int r7, String r8, Integer r9, Integer r10) {
        super(1, r8, r9, r10, null);
    }

    @Override // com.google.android.gms.internal.ads.zzbeg
    public final /* bridge */ /* synthetic */ Object zza(JSONObject r3) {
        return Integer.valueOf(r3.optInt(zzn(), ((Integer) zzm()).intValue()));
    }

    @Override // com.google.android.gms.internal.ads.zzbeg
    public final /* bridge */ /* synthetic */ Object zzb(Bundle r3) {
        if (r3.containsKey("com.google.android.gms.ads.flag.".concat(zzn())) == false) goto L6;
        return Integer.valueOf(r3.getInt("com.google.android.gms.ads.flag.".concat(zzn())));
    L6:
        return (Integer) zzm();
    }

    @Override // com.google.android.gms.internal.ads.zzbeg
    public final /* bridge */ /* synthetic */ Object zzc(SharedPreferences r3) {
        return Integer.valueOf(r3.getInt(zzn(), ((Integer) zzm()).intValue()));
    }

    @Override // com.google.android.gms.internal.ads.zzbeg
    public final /* bridge */ /* synthetic */ void zzd(SharedPreferences.Editor r2, Object r3) {
        r2.putInt(zzn(), ((Integer) r3).intValue());
    }
}
