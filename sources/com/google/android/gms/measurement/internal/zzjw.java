package com.google.android.gms.measurement.internal;

import android.content.ComponentName;

/* JADX INFO: loaded from: classes3.dex */
final class zzjw implements Runnable {
    final /* synthetic */ ComponentName zza;
    final /* synthetic */ zzka zzb;

    zzjw(zzka r1, ComponentName r2) {
        this.zzb = r1;
        this.zza = r2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzkb.zzo(this.zzb.zza, this.zza);
    }
}
