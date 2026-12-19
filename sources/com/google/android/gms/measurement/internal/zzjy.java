package com.google.android.gms.measurement.internal;

import android.content.ComponentName;
import android.content.Context;

/* JADX INFO: loaded from: classes3.dex */
final class zzjy implements Runnable {
    final /* synthetic */ zzka zza;

    zzjy(zzka r1) {
        this.zza = r1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzkb r0 = this.zza.zza;
        Context r2 = r0.zzs.zzav();
        this.zza.zza.zzs.zzax();
        zzkb.zzo(r0, new ComponentName(r2, "com.google.android.gms.measurement.AppMeasurementService"));
    }
}
