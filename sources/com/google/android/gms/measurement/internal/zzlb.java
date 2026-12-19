package com.google.android.gms.measurement.internal;

import com.google.android.gms.common.internal.Preconditions;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes3.dex */
final class zzlb implements Callable {
    final /* synthetic */ zzp zza;
    final /* synthetic */ zzli zzb;

    zzlb(zzli r1, zzp r2) {
        this.zzb = r1;
        this.zza = r2;
    }

    @Override // java.util.concurrent.Callable
    public final /* bridge */ /* synthetic */ Object call() throws Exception {
        zzah r0 = this.zzb.zzh((String) Preconditions.checkNotNull(this.zza.zza));
        zzag r1 = zzag.zzb;
        if (r0.zzi(r1) == true) goto L5;
    L8:
        this.zzb.zzaz().zzj().zza("Analytics storage consent denied. Returning null app instance id");
        return null;
    L5:
        if (zzah.zzb(this.zza.zzv).zzi(r1) == false) goto L8;
        return this.zzb.zzd(this.zza).zzu();
    }
}
