package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
final class zzepm implements zzepr {
    final /* synthetic */ zzepn zza;

    zzepm(zzepn r1) {
        this.zza = r1;
    }

    @Override // com.google.android.gms.internal.ads.zzepr
    public final void zza() {
        zzepn r0 = this.zza;
        monitor-enter(r0);
        monitor-exit(r0);     // Catch: Throwable -> L6
        return;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.internal.ads.zzepr
    public final /* bridge */ /* synthetic */ void zzb(Object r4) {
        zzepn r0 = this.zza;
        monitor-enter(r0);
        zzepn.zzc(this.zza, ((zzcup) r4).zzl());     // Catch: Throwable -> L7
        ((zzcup) r4).zzj();     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }
}
