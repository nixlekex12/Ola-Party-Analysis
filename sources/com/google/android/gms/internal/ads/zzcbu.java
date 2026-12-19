package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
final class zzcbu extends com.google.android.gms.ads.internal.util.zzb {
    final /* synthetic */ zzcby zza;

    zzcbu(zzcby r1) {
        this.zza = r1;
    }

    @Override // com.google.android.gms.ads.internal.util.zzb
    public final void zza() {
        zzcby r1 = this.zza;
        zzbes r0 = new zzbes(zzcby.zzc(r1), zzcby.zzj(r1).afmaVersion);
        Object r2 = zzcby.zzm(this.zza);
        monitor-enter(r2);
        com.google.android.gms.ads.internal.zzu.zze();     // Catch: Throwable -> L6 IllegalArgumentException -> L8
        zzbev.zza(zzcby.zzf(this.zza), r0);     // Catch: Throwable -> L6 IllegalArgumentException -> L8
    L10:
        monitor-exit(r2);     // Catch: Throwable -> L6
        return;
    L6:
        th = move-exception;
        throw th;
    L8:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzk("Cannot config CSI reporter.", e);     // Catch: Throwable -> L6
        goto L10
    }
}
