package com.google.android.gms.internal.ads;

import android.os.Bundle;

/* JADX INFO: loaded from: classes3.dex */
public final class zzevk implements zzexv {
    public final Bundle zza;

    public zzevk(Bundle r1) {
        this.zza = r1;
    }

    @Override // com.google.android.gms.internal.ads.zzexv
    public final /* bridge */ /* synthetic */ void zzj(Object r5) {
        Bundle r6 = (Bundle) r5;
        Bundle r1 = zzfic.zza(r6, "device");
        r1.putBundle("android_mem_info", this.zza);
        r6.putBundle("device", r1);
    }
}
