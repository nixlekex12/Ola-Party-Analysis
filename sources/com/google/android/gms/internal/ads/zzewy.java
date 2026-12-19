package com.google.android.gms.internal.ads;

import android.os.Bundle;

/* JADX INFO: loaded from: classes3.dex */
public final class zzewy implements zzexv {
    private final String zza;
    private final Bundle zzb;

    public zzewy(String r1, Bundle r2) {
        this.zza = r1;
        this.zzb = r2;
    }

    @Override // com.google.android.gms.internal.ads.zzexv
    public final /* bridge */ /* synthetic */ void zzj(Object r3) {
        Bundle r4 = (Bundle) r3;
        r4.putString("rtb", this.zza);
        if (this.zzb.isEmpty() == true) goto L6;
        r4.putBundle("adapter_initialization_status", this.zzb);
        return;
    }
}
