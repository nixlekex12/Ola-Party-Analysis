package com.google.android.gms.internal.ads;

import android.os.Bundle;

/* JADX INFO: loaded from: classes3.dex */
public final class zzeso implements zzexv {
    private final double zza;
    private final boolean zzb;

    public zzeso(double r1, boolean r3) {
        this.zza = r1;
        this.zzb = r3;
    }

    @Override // com.google.android.gms.internal.ads.zzexv
    public final /* bridge */ /* synthetic */ void zzj(Object r4) {
        Bundle r5 = (Bundle) r4;
        Bundle r1 = zzfic.zza(r5, "device");
        r5.putBundle("device", r1);
        Bundle r0 = zzfic.zza(r1, "battery");
        r1.putBundle("battery", r0);
        r0.putBoolean("is_charging", this.zzb);
        r0.putDouble("battery_level", this.zza);
    }
}
