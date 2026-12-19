package com.google.android.gms.internal.ads;

import android.os.Bundle;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;

/* JADX INFO: loaded from: classes3.dex */
public final class zzerm implements zzexv {
    private final com.google.android.gms.ads.internal.client.zzw zza;
    private final VersionInfoParcel zzb;
    private final boolean zzc;

    public zzerm(com.google.android.gms.ads.internal.client.zzw r1, VersionInfoParcel r2, boolean r3) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
    }

    @Override // com.google.android.gms.internal.ads.zzexv
    public final /* bridge */ /* synthetic */ void zzj(Object r4) {
        Bundle r5 = (Bundle) r4;
        zzbeg r0 = zzbep.zzfp;
        int r1 = ((Integer) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r0)).intValue();
        if (this.zzb.clientJarVersion < r1) goto L5;
        r5.putString("app_open_version", "2");
    L5:
        zzbeg r2 = zzbep.zzfq;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r2)).booleanValue() == false) goto L8;
        r5.putBoolean("app_switched", this.zzc);
    L8:
        com.google.android.gms.ads.internal.client.zzw r3 = this.zza;
        if (r3 == null) goto L18;
        int r6 = r3.zza;
        if (r6 != 1) goto L16;
        String r7 = "p";
    L13:
        r5.putString("avo", r7);
        return;
    L16:
        if (r6 != 2) goto L19;
        r7 = "l";
        goto L13
    L19:
        return;
    }
}
