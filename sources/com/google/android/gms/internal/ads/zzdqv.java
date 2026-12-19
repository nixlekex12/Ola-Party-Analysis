package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
public final class zzdqv extends zzdqf implements zzdhi {
    private zzdhi zza;

    public zzdqv() {
    }

    @Override // com.google.android.gms.internal.ads.zzdhi
    public final synchronized void zzdG() {
        monitor-enter(this);
        zzdhi r0 = this.zza;     // Catch: Throwable -> L10
        if (r0 == null) goto L8;
        r0.zzdG();     // Catch: Throwable -> L10
        monitor-exit(this);
        return;
    L8:
        monitor-exit(this);
        return;
    L10:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.internal.ads.zzdhi
    public final synchronized void zzdf() {
        monitor-enter(this);
        zzdhi r0 = this.zza;     // Catch: Throwable -> L10
        if (r0 == null) goto L8;
        r0.zzdf();     // Catch: Throwable -> L10
        monitor-exit(this);
        return;
    L8:
        monitor-exit(this);
        return;
    L10:
        th = move-exception;
        throw th;
    }

    protected final synchronized void zzi(com.google.android.gms.ads.internal.client.zza r1, zzbkf r2, com.google.android.gms.ads.internal.overlay.zzp r3, zzbkh r4, com.google.android.gms.ads.internal.overlay.zzaa r5, zzdhi r6) {
        monitor-enter(this);
        super.zzh(r1, r2, r3, r4, r5);     // Catch: Throwable -> L6
        this.zza = r6;     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }
}
