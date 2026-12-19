package com.google.android.gms.measurement.internal;

import androidx.annotation.WorkerThread;

/* JADX INFO: loaded from: classes3.dex */
final class zzko extends zzao {
    final /* synthetic */ zzkp zza;

    zzko(zzkp r1, zzhd r2) {
        this.zza = r1;
        super(r2);
    }

    @Override // com.google.android.gms.measurement.internal.zzao
    @WorkerThread
    public final void zzc() {
        zzkp r0 = this.zza;
        r0.zzc.zzg();
        r0.zzd(false, false, r0.zzc.zzs.zzaw().elapsedRealtime());
        r0.zzc.zzs.zzd().zzf(r0.zzc.zzs.zzaw().elapsedRealtime());
    }
}
