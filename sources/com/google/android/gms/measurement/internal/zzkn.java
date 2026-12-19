package com.google.android.gms.measurement.internal;

import androidx.annotation.WorkerThread;

/* JADX INFO: loaded from: classes3.dex */
final class zzkn {
    final /* synthetic */ zzkr zza;
    private zzkm zzb;

    zzkn(zzkr r1) {
        this.zza = r1;
    }

    @WorkerThread
    final void zza(long r8) {
        this.zzb = new zzkm(this, this.zza.zzs.zzaw().currentTimeMillis(), r8);
        zzkr.zzh(this.zza).postDelayed(this.zzb, 2000);
    }

    @WorkerThread
    final void zzb() {
        this.zza.zzg();
        zzkm r0 = this.zzb;
        if (r0 == null) goto L5;
        zzkr.zzh(this.zza).removeCallbacks(r0);
    L5:
        this.zza.zzs.zzm().zzl.zza(false);
    }
}
