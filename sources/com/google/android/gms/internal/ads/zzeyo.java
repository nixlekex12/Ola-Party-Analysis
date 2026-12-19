package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.text.TextUtils;
import androidx.annotation.VisibleForTesting;

/* JADX INFO: loaded from: classes3.dex */
public final class zzeyo implements zzexv {

    @VisibleForTesting
    final String zza;
    final int zzb;

    /* synthetic */ zzeyo(String r1, int r2, zzeyn r3) {
        this.zza = r1;
        this.zzb = r2;
    }

    @Override // com.google.android.gms.internal.ads.zzexv
    public final /* bridge */ /* synthetic */ void zzj(Object r3) {
        Bundle r4 = (Bundle) r3;
        zzbeg r0 = zzbep.zzkt;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r0)).booleanValue() == true) goto L5;
        return;
    L5:
        if (TextUtils.isEmpty(this.zza) == true) goto L7;
        r4.putString("topics", this.zza);
    L7:
        int r1 = this.zzb;
        if (r1 == (-1)) goto L12;
        r4.putInt("atps", r1);
        return;
    }
}
