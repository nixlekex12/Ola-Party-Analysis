package com.google.android.gms.measurement.internal;

import com.google.android.gms.common.internal.Preconditions;

/* JADX INFO: loaded from: classes3.dex */
final class zzgs implements Runnable {
    final /* synthetic */ zzp zza;
    final /* synthetic */ zzha zzb;

    zzgs(zzha r1, zzp r2) {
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
        zzah r2 = zzah.zzb(r1.zzv);
        zzah r3 = r0.zzh(r1.zza);
        r0.zzaz().zzj().zzc("Setting consent, package, consent", r1.zza, r2);
        r0.zzU(r1.zza, r2);
        if (r2.zzk(r3) == false) goto L6;
        r0.zzP(r1);
        return;
    }
}
