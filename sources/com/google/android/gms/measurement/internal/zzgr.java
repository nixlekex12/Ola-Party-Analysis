package com.google.android.gms.measurement.internal;

import com.google.android.gms.common.internal.Preconditions;

/* JADX INFO: loaded from: classes3.dex */
final class zzgr implements Runnable {
    final /* synthetic */ zzp zza;
    final /* synthetic */ zzha zzb;

    zzgr(zzha r1, zzp r2) {
        this.zzb = r1;
        this.zza = r2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzha.zzc(this.zzb).zzA();
        zzli r0 = zzha.zzc(this.zzb);
        zzp r1 = this.zza;
        r0.zzaA().zzg();
        r0.zzB();
        Preconditions.checkNotEmpty(r1.zza);
        r0.zzd(r1);
    }
}
