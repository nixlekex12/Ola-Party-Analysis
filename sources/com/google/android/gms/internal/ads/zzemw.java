package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
final class zzemw implements zzdau {
    boolean zza;
    final /* synthetic */ zzeho zzb;
    final /* synthetic */ zzccn zzc;
    final /* synthetic */ zzemx zzd;

    zzemw(zzemx r1, zzeho r2, zzccn r3) {
        this.zzb = r2;
        this.zzc = r3;
        this.zzd = r1;
    }

    private final synchronized void zze(com.google.android.gms.ads.internal.client.zze r3) {
        monitor-enter(this);
        zzbeg r0 = zzbep.zzfA;     // Catch: Throwable -> L10
        int r1 = 1;
        if (true != ((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r0)).booleanValue()) goto L7;
        r1 = 3;
    L7:
        zzehp r2 = new zzehp(r1, r3);     // Catch: Throwable -> L10
        this.zzc.zzd(r2);     // Catch: Throwable -> L10
        monitor-exit(this);
        return;
    L10:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.internal.ads.zzdau
    public final synchronized void zza(int r8) {
        monitor-enter(this);
    L11:
        th = move-exception;
        throw th;
    L4:
        if (this.zza == false) goto L8;
        monitor-exit(this);
        return;
    L8:
        this.zza = true;     // Catch: Throwable -> L11
        zze(new com.google.android.gms.ads.internal.client.zze(r8, zzemx.zze(this.zzb.zza, r8), "undefined", null, null));     // Catch: Throwable -> L11
        monitor-exit(this);
    }

    @Override // com.google.android.gms.internal.ads.zzdau
    public final synchronized void zzb(com.google.android.gms.ads.internal.client.zze r2) {
        monitor-enter(this);
    L11:
        th = move-exception;
        throw th;
    L4:
        if (this.zza == false) goto L8;
        monitor-exit(this);
        return;
    L8:
        this.zza = true;     // Catch: Throwable -> L11
        zze(r2);     // Catch: Throwable -> L11
        monitor-exit(this);
    }

    @Override // com.google.android.gms.internal.ads.zzdau
    public final synchronized void zzc(int r7, @Nullable String r8) {
        monitor-enter(this);
    L14:
        th = move-exception;
        throw th;
    L4:
        if (this.zza == false) goto L8;
        monitor-exit(this);
        return;
    L8:
        this.zza = true;     // Catch: Throwable -> L14
        if (r8 != null) goto L11;
        r8 = zzemx.zze(this.zzb.zza, r7);     // Catch: Throwable -> L14
    L11:
        zze(new com.google.android.gms.ads.internal.client.zze(r7, r8, "undefined", null, null));     // Catch: Throwable -> L14
        monitor-exit(this);
    }

    @Override // com.google.android.gms.internal.ads.zzdau
    public final synchronized void zzd() {
        monitor-enter(this);
        this.zzc.zzc(null);     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }
}
