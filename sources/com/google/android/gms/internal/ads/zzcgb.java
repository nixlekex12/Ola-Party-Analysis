package com.google.android.gms.internal.ads;

import androidx.annotation.VisibleForTesting;

/* JADX INFO: loaded from: classes3.dex */
public final class zzcgb implements zzlk {
    private final zzzv zzb;
    private long zzc;
    private long zzd;
    private long zze;
    private long zzf;
    private int zzg;
    private boolean zzh;

    zzcgb() {
        this.zzb = new zzzv(true, 65536);
        this.zzc = 15000000;
        this.zzd = 30000000;
        this.zze = 2500000;
        this.zzf = 5000000;
    }

    @VisibleForTesting
    final void zza(boolean r2) {
        this.zzg = 0;
        this.zzh = false;
        if (r2 == false) goto L6;
        this.zzb.zze();
        return;
    }

    @Override // com.google.android.gms.internal.ads.zzlk
    public final long zzb(zzpj r3) {
        return 0;
    }

    @Override // com.google.android.gms.internal.ads.zzlk
    public final void zzc(zzpj r1) {
        zza(false);
    }

    @Override // com.google.android.gms.internal.ads.zzlk
    public final void zzd(zzpj r1) {
        zza(true);
    }

    @Override // com.google.android.gms.internal.ads.zzlk
    public final void zze(zzpj r1) {
        zza(true);
    }

    @Override // com.google.android.gms.internal.ads.zzlk
    public final void zzf(zzpj r1, zzdc r2, zzvo r3, zzmn[] r4, zzxr r5, zzzg[] r6) {
        int r7 = 0;
        this.zzg = 0;
    L3:
        int r8 = r4.length;
        if (r7 >= 2) goto L13;
        if (r6[r7] == null) goto L12;
        int r9 = this.zzg;
        if (r4[r7].zzb() == 1) goto L10;
        int r10 = 131072000;
    L11:
        this.zzg = r9 + r10;
        goto L12
    L10:
        r10 = 13107200;
    L12:
        r7 = r7 + 1;
        goto L3
    L13:
        this.zzb.zzf(this.zzg);
    }

    @Override // com.google.android.gms.internal.ads.zzlk
    public final boolean zzg(zzpj r1) {
        return false;
    }

    @Override // com.google.android.gms.internal.ads.zzlk
    public final boolean zzh(zzpj r1, zzdc r2, zzvo r3, long r4, long r6, float r8) {
        boolean r5 = true;
        if (r6 <= this.zzd) goto L6;
        char r7 = 0;
    L9:
        int r9 = this.zzb.zza();
        int r10 = this.zzg;
        if (r7 == 2) goto L17;
        if (r7 == 1) goto L13;
    L16:
        r5 = false;
        goto L17
    L13:
        if (this.zzh == false) goto L16;
        if (r9 >= r10) goto L16;
    L17:
        this.zzh = r5;
        return r5;
    L6:
        if (r6 >= this.zzc) goto L8;
        r7 = 2;
        goto L9
    L8:
        r7 = 1;
        goto L9
    }

    @Override // com.google.android.gms.internal.ads.zzlk
    public final boolean zzi(zzpj r1, zzdc r2, zzvo r3, long r4, float r6, boolean r7, long r8) {
        if (r7 == false) goto L4;
        long r5 = this.zzf;
    L6:
        if (r5 > 0) goto L8;
        return true;
    L8:
        if (r4 >= r5) goto L14;
        return false;
    L14:
        return true;
    L4:
        r5 = this.zze;
        goto L6
    }

    @Override // com.google.android.gms.internal.ads.zzlk
    public final zzzv zzj() {
        return this.zzb;
    }

    public final synchronized void zzk(int r5) {
        monitor-enter(this);
        this.zze = ((long) r5) * 1000;     // Catch: Throwable -> L7
        monitor-exit(this);
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public final synchronized void zzl(int r5) {
        monitor-enter(this);
        this.zzf = ((long) r5) * 1000;     // Catch: Throwable -> L7
        monitor-exit(this);
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public final synchronized void zzm(int r5) {
        monitor-enter(this);
        this.zzd = ((long) r5) * 1000;     // Catch: Throwable -> L7
        monitor-exit(this);
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public final synchronized void zzn(int r5) {
        monitor-enter(this);
        this.zzc = ((long) r5) * 1000;     // Catch: Throwable -> L7
        monitor-exit(this);
        return;
    L7:
        th = move-exception;
        throw th;
    }
}
