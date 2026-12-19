package com.google.android.gms.internal.ads;

import android.os.Bundle;

/* JADX INFO: loaded from: classes3.dex */
public final class zzewp implements zzexv {
    private final String zza;
    private final String zzb;

    public zzewp(String r1, String r2) {
        this.zza = r1;
        this.zzb = r2;
    }

    @Override // com.google.android.gms.internal.ads.zzexv
    public final /* bridge */ /* synthetic */ void zzj(Object r3) {
        Bundle r4 = (Bundle) r3;
        zzbeg r0 = zzbep.zzhf;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r0)).booleanValue() == false) goto L7;
        String r1 = this.zzb;
    L5:
        r4.putString("request_id", r1);
        return;
    L7:
        r1 = this.zza;
        goto L5
    }
}
