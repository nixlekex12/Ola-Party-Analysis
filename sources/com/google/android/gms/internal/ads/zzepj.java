package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
final class zzepj implements zzepr {
    final /* synthetic */ zzepk zza;

    zzepj(zzepk r1) {
        this.zza = r1;
    }

    @Override // com.google.android.gms.internal.ads.zzepr
    public final void zza() {
        zzepk r0 = this.zza;
        monitor-enter(r0);
        zzepk.zzc(this.zza, null);     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.internal.ads.zzepr
    public final /* bridge */ /* synthetic */ void zzb(Object r3) {
        zzepk r0 = this.zza;
        zzdig r4 = (zzdig) r3;
        monitor-enter(r0);
        zzepk.zzc(this.zza, r4);     // Catch: Throwable -> L7
        zzepk.zzb(this.zza).zzj();     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }
}
