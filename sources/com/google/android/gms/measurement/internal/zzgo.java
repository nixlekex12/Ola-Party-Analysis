package com.google.android.gms.measurement.internal;

import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes3.dex */
final class zzgo implements Callable {
    final /* synthetic */ String zza;
    final /* synthetic */ String zzb;
    final /* synthetic */ String zzc;
    final /* synthetic */ zzha zzd;

    zzgo(zzha r1, String r2, String r3, String r4) {
        this.zzd = r1;
        this.zza = r2;
        this.zzb = r3;
        this.zzc = r4;
    }

    @Override // java.util.concurrent.Callable
    public final /* bridge */ /* synthetic */ Object call() throws Exception {
        zzha.zzc(this.zzd).zzA();
        return zzha.zzc(this.zzd).zzi().zzs(this.zza, this.zzb, this.zzc);
    }
}
