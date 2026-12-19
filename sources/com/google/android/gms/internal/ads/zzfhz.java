package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
final class zzfhz implements zzgfp {
    final /* synthetic */ zzfia zza;
    final /* synthetic */ int zzb;

    zzfhz(zzfia r1, int r2) {
        this.zzb = r2;
        this.zza = r1;
    }

    @Override // com.google.android.gms.internal.ads.zzgfp
    public final void zza(Throwable r3) {
        com.google.android.gms.ads.internal.zzu.zzo().zzw(r3, "BufferingUrlPinger.attributionReportingManager");
    }

    @Override // com.google.android.gms.internal.ads.zzgfp
    public final /* bridge */ /* synthetic */ void zzb(Object r3) {
        int r0 = this.zzb;
        zzfia r1 = this.zza;
        r1.zzb((String) r3, r0);
    }
}
