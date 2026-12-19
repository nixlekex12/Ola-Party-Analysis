package com.google.android.gms.internal.ads;

import android.content.SharedPreferences;
import android.os.Bundle;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
final class zzbec extends zzbeg {
    zzbec(int r7, String r8, Long r9, Long r10) {
        super(1, r8, r9, r10, null);
    }

    @Override // com.google.android.gms.internal.ads.zzbeg
    public final /* bridge */ /* synthetic */ Object zza(JSONObject r4) {
        return Long.valueOf(r4.optLong(zzn(), ((Long) zzm()).longValue()));
    }

    @Override // com.google.android.gms.internal.ads.zzbeg
    public final /* bridge */ /* synthetic */ Object zzb(Bundle r3) {
        if (r3.containsKey("com.google.android.gms.ads.flag.".concat(zzn())) == false) goto L6;
        return Long.valueOf(r3.getLong("com.google.android.gms.ads.flag.".concat(zzn())));
    L6:
        return (Long) zzm();
    }

    @Override // com.google.android.gms.internal.ads.zzbeg
    public final /* bridge */ /* synthetic */ Object zzc(SharedPreferences r4) {
        return Long.valueOf(r4.getLong(zzn(), ((Long) zzm()).longValue()));
    }

    @Override // com.google.android.gms.internal.ads.zzbeg
    public final /* bridge */ /* synthetic */ void zzd(SharedPreferences.Editor r4, Object r5) {
        r4.putLong(zzn(), ((Long) r5).longValue());
    }
}
