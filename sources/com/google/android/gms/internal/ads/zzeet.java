package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
public final class zzeet implements zzdaz, zzczo {
    private static final Object zza = null;
    private static int zzb;
    private final com.google.android.gms.ads.internal.util.zzg zzc;
    private final zzefd zzd;

    static {
        zza = new Object();
    }

    public zzeet(zzefd r1, com.google.android.gms.ads.internal.util.zzg r2) {
        this.zzd = r1;
        this.zzc = r2;
    }

    private final void zzb(boolean r5) {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzgs)).booleanValue() == true) goto L6;
        return;
    L6:
        if (this.zzc.zzS() == true) goto L23;
        Object r0 = zza;
        monitor-enter(r0);
        int r1 = zzb;     // Catch: Throwable -> L20
        int r2 = ((Integer) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzgt)).intValue();     // Catch: Throwable -> L20
        monitor-exit(r0);     // Catch: Throwable -> L20
        if (r1 >= r2) goto L28;
        this.zzd.zzd(r5);
        monitor-enter(r0);
        zzb++;     // Catch: Throwable -> L17
        monitor-exit(r0);     // Catch: Throwable -> L17
        return;
    L17:
        th = move-exception;
        throw th;
    L28:
        return;
    L20:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.internal.ads.zzczo
    public final void zzdB(com.google.android.gms.ads.internal.client.zze r1) {
        zzb(false);
    }

    @Override // com.google.android.gms.internal.ads.zzdaz
    public final void zzs() {
        zzb(true);
    }
}
