package com.google.android.gms.internal.ads;

import android.content.SharedPreferences;

/* JADX INFO: loaded from: classes3.dex */
final class zzbem implements zzbgz {
    final /* synthetic */ SharedPreferences zza;

    zzbem(zzben r1, SharedPreferences r2) {
        this.zza = r2;
    }

    @Override // com.google.android.gms.internal.ads.zzbgz
    public final Boolean zza(String r2, boolean r3) {
        return Boolean.valueOf(this.zza.getBoolean(r2, r3));
    L5:
        return Boolean.valueOf(this.zza.getString(r2, String.valueOf(r3)));
    }

    @Override // com.google.android.gms.internal.ads.zzbgz
    public final Double zzb(String r3, double r4) {
        return Double.valueOf(this.zza.getFloat(r3, (float) r4));
    L5:
        return Double.valueOf(this.zza.getString(r3, String.valueOf(r4)));
    }

    @Override // com.google.android.gms.internal.ads.zzbgz
    public final Long zzc(String r3, long r4) {
        return Long.valueOf(this.zza.getLong(r3, r4));
    L5:
        return Long.valueOf(this.zza.getInt(r3, (int) r4));
    }

    @Override // com.google.android.gms.internal.ads.zzbgz
    public final String zzd(String r2, String r3) {
        return this.zza.getString(r2, r3);
    }
}
