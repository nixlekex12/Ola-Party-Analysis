package com.google.android.gms.internal.ads;

import android.content.Context;
import androidx.core.content.ContextCompat;

/* JADX INFO: loaded from: classes3.dex */
public final class zzeqa implements zzexw {
    private final Context zza;

    zzeqa(Context r1) {
        this.zza = r1;
    }

    @Override // com.google.android.gms.internal.ads.zzexw
    public final int zza() {
        return 2;
    }

    @Override // com.google.android.gms.internal.ads.zzexw
    public final com.google.common.util.concurrent.m zzb() {
        zzbeg r0 = zzbep.zzcR;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r0)).booleanValue() == false) goto L11;
        if (ContextCompat.checkSelfPermission(this.zza, "com.google.android.gms.permission.AD_ID") != 0) goto L7;
        boolean r1 = true;
    L9:
        return zzgft.zzh(new zzeqb(r1));
    L7:
        r1 = false;
        goto L9
    L11:
        return zzgft.zzh(null);
    }
}
