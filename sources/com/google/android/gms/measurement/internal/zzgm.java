package com.google.android.gms.measurement.internal;

import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes3.dex */
final class zzgm implements Callable {
    final /* synthetic */ String zza;
    final /* synthetic */ String zzb;
    final /* synthetic */ String zzc;
    final /* synthetic */ zzha zzd;

    zzgm(zzha r1, String r2, String r3, String r4) {
        this.zzd = r1;
        this.zza = r2;
        this.zzb = r3;
        this.zzc = r4;
    }

    @Override // java.util.concurrent.Callable
    public final /* bridge */ /* synthetic */ Object call() throws Exception {
        zzha.zzc(this.zzd).zzA();
        return zzha.zzc(this.zzd).zzi().zzv(this.zza, this.zzb, this.zzc);
    }
}
