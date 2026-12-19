package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.text.TextUtils;

/* JADX INFO: loaded from: classes3.dex */
public final class zzeyf implements zzexv {
    public final String zza;
    public final int zzb;
    public final int zzc;
    public final int zzd;
    public final boolean zze;
    public final int zzf;

    public zzeyf(String r1, int r2, int r3, int r4, boolean r5, int r6) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
        this.zzd = r4;
        this.zze = r5;
        this.zzf = r6;
    }

    @Override // com.google.android.gms.internal.ads.zzexv
    public final /* bridge */ /* synthetic */ void zzj(Object r5) {
        Bundle r6 = (Bundle) r5;
        boolean r1 = true;
        zzfic.zzf(r6, "carrier", this.zza, !TextUtils.isEmpty(this.zza));
        int r0 = this.zzb;
        if (r0 != (-2)) goto L6;
        r1 = false;
    L6:
        zzfic.zze(r6, "cnt", r0, r1);
        r6.putInt("gnt", this.zzc);
        r6.putInt("pt", this.zzd);
        Bundle r2 = zzfic.zza(r6, "device");
        r6.putBundle("device", r2);
        Bundle r3 = zzfic.zza(r2, "network");
        r2.putBundle("network", r3);
        r3.putInt("active_network_state", this.zzf);
        r3.putBoolean("active_network_metered", this.zze);
    }
}
