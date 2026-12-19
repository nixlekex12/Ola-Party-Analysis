package com.google.android.gms.internal.ads;

import android.content.SharedPreferences;
import android.os.Bundle;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
final class zzbed extends zzbeg {
    zzbed(int r7, String r8, Float r9, Float r10) {
        super(1, r8, r9, r10, null);
    }

    @Override // com.google.android.gms.internal.ads.zzbeg
    public final /* bridge */ /* synthetic */ Object zza(JSONObject r4) {
        return Float.valueOf((float) r4.optDouble(zzn(), ((Float) zzm()).floatValue()));
    }

    @Override // com.google.android.gms.internal.ads.zzbeg
    public final /* bridge */ /* synthetic */ Object zzb(Bundle r3) {
        if (r3.containsKey("com.google.android.gms.ads.flag.".concat(zzn())) == false) goto L6;
        return Float.valueOf(r3.getFloat("com.google.android.gms.ads.flag.".concat(zzn())));
    L6:
        return (Float) zzm();
    }

    @Override // com.google.android.gms.internal.ads.zzbeg
    public final /* bridge */ /* synthetic */ Object zzc(SharedPreferences r3) {
        return Float.valueOf(r3.getFloat(zzn(), ((Float) zzm()).floatValue()));
    }

    @Override // com.google.android.gms.internal.ads.zzbeg
    public final /* bridge */ /* synthetic */ void zzd(SharedPreferences.Editor r2, Object r3) {
        r2.putFloat(zzn(), ((Float) r3).floatValue());
    }
}
