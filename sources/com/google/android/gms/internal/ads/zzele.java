package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
final class zzele {
    final String zza;
    final String zzb;
    int zzc;
    long zzd;

    @Nullable
    final Integer zze;

    zzele(String r1, String r2, int r3, long r4, @Nullable Integer r6) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
        this.zzd = r4;
        this.zze = r6;
    }

    public final String toString() {
        String r0 = this.zza + "." + this.zzc + "." + this.zzd;
        if (TextUtils.isEmpty(this.zzb) == true) goto L6;
        r0 = r0 + "." + this.zzb;
    L6:
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzbD)).booleanValue() == true) goto L8;
        return r0;
    L8:
        if (this.zze != null) goto L10;
        return r0;
    L10:
        if (TextUtils.isEmpty(this.zzb) == false) goto L12;
        return r0;
    L12:
        return r0 + "." + this.zze;
    }
}
