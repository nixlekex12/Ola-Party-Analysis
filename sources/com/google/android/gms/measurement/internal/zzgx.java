package com.google.android.gms.measurement.internal;

import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes3.dex */
final class zzgx implements Callable {
    final /* synthetic */ String zza;
    final /* synthetic */ zzha zzb;

    zzgx(zzha r1, String r2) {
        this.zzb = r1;
        this.zza = r2;
    }

    @Override // java.util.concurrent.Callable
    public final /* bridge */ /* synthetic */ Object call() throws Exception {
        zzha.zzc(this.zzb).zzA();
        return zzha.zzc(this.zzb).zzi().zzu(this.zza);
    }
}
