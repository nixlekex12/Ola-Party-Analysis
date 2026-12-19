package com.google.android.gms.internal.ads;

import android.content.SharedPreferences;
import android.os.Bundle;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
final class zzbea extends zzbeg {
    zzbea(int r7, String r8, Boolean r9, Boolean r10) {
        super(r7, r8, r9, r10, null);
    }

    @Override // com.google.android.gms.internal.ads.zzbeg
    public final /* bridge */ /* synthetic */ Object zza(JSONObject r3) {
        return Boolean.valueOf(r3.optBoolean(zzn(), ((Boolean) zzm()).booleanValue()));
    }

    @Override // com.google.android.gms.internal.ads.zzbeg
    public final /* bridge */ /* synthetic */ Object zzb(Bundle r3) {
        if (r3.containsKey("com.google.android.gms.ads.flag.".concat(zzn())) == false) goto L6;
        return Boolean.valueOf(r3.getBoolean("com.google.android.gms.ads.flag.".concat(zzn())));
    L6:
        return (Boolean) zzm();
    }

    @Override // com.google.android.gms.internal.ads.zzbeg
    public final /* bridge */ /* synthetic */ Object zzc(SharedPreferences r3) {
        return Boolean.valueOf(r3.getBoolean(zzn(), ((Boolean) zzm()).booleanValue()));
    }

    @Override // com.google.android.gms.internal.ads.zzbeg
    public final /* bridge */ /* synthetic */ void zzd(SharedPreferences.Editor r2, Object r3) {
        r2.putBoolean(zzn(), ((Boolean) r3).booleanValue());
    }
}
