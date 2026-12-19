package com.google.android.gms.internal.ads;

import android.os.Bundle;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public class zzdqf implements com.google.android.gms.ads.internal.client.zza, zzbkf, com.google.android.gms.ads.internal.overlay.zzp, zzbkh, com.google.android.gms.ads.internal.overlay.zzaa {
    private com.google.android.gms.ads.internal.client.zza zza;
    private zzbkf zzb;
    private com.google.android.gms.ads.internal.overlay.zzp zzc;
    private zzbkh zzd;
    private com.google.android.gms.ads.internal.overlay.zzaa zze;

    public zzdqf() {
    }

    @Override // com.google.android.gms.ads.internal.client.zza
    public final synchronized void onAdClicked() {
        monitor-enter(this);
        com.google.android.gms.ads.internal.client.zza r0 = this.zza;     // Catch: Throwable -> L10
        if (r0 == null) goto L8;
        r0.onAdClicked();     // Catch: Throwable -> L10
        monitor-exit(this);
        return;
    L8:
        monitor-exit(this);
        return;
    L10:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.internal.ads.zzbkf
    public final synchronized void zza(String r2, Bundle r3) {
        monitor-enter(this);
        zzbkf r0 = this.zzb;     // Catch: Throwable -> L10
        if (r0 == null) goto L8;
        r0.zza(r2, r3);     // Catch: Throwable -> L10
        monitor-exit(this);
        return;
    L8:
        monitor-exit(this);
        return;
    L10:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.internal.ads.zzbkh
    public final synchronized void zzb(String r2, @Nullable String r3) {
        monitor-enter(this);
        zzbkh r0 = this.zzd;     // Catch: Throwable -> L10
        if (r0 == null) goto L8;
        r0.zzb(r2, r3);     // Catch: Throwable -> L10
        monitor-exit(this);
        return;
    L8:
        monitor-exit(this);
        return;
    L10:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.ads.internal.overlay.zzp
    public final synchronized void zzdH() {
        monitor-enter(this);
        com.google.android.gms.ads.internal.overlay.zzp r0 = this.zzc;     // Catch: Throwable -> L10
        if (r0 == null) goto L8;
        r0.zzdH();     // Catch: Throwable -> L10
        monitor-exit(this);
        return;
    L8:
        monitor-exit(this);
        return;
    L10:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.ads.internal.overlay.zzp
    public final synchronized void zzdk() {
        monitor-enter(this);
        com.google.android.gms.ads.internal.overlay.zzp r0 = this.zzc;     // Catch: Throwable -> L10
        if (r0 == null) goto L8;
        r0.zzdk();     // Catch: Throwable -> L10
        monitor-exit(this);
        return;
    L8:
        monitor-exit(this);
        return;
    L10:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.ads.internal.overlay.zzp
    public final synchronized void zzdq() {
        monitor-enter(this);
        com.google.android.gms.ads.internal.overlay.zzp r0 = this.zzc;     // Catch: Throwable -> L10
        if (r0 == null) goto L8;
        r0.zzdq();     // Catch: Throwable -> L10
        monitor-exit(this);
        return;
    L8:
        monitor-exit(this);
        return;
    L10:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.ads.internal.overlay.zzp
    public final synchronized void zzdr() {
        monitor-enter(this);
        com.google.android.gms.ads.internal.overlay.zzp r0 = this.zzc;     // Catch: Throwable -> L10
        if (r0 == null) goto L8;
        r0.zzdr();     // Catch: Throwable -> L10
        monitor-exit(this);
        return;
    L8:
        monitor-exit(this);
        return;
    L10:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.ads.internal.overlay.zzp
    public final synchronized void zzdt() {
        monitor-enter(this);
        com.google.android.gms.ads.internal.overlay.zzp r0 = this.zzc;     // Catch: Throwable -> L10
        if (r0 == null) goto L8;
        r0.zzdt();     // Catch: Throwable -> L10
        monitor-exit(this);
        return;
    L8:
        monitor-exit(this);
        return;
    L10:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.ads.internal.overlay.zzp
    public final synchronized void zzdu(int r2) {
        monitor-enter(this);
        com.google.android.gms.ads.internal.overlay.zzp r0 = this.zzc;     // Catch: Throwable -> L10
        if (r0 == null) goto L8;
        r0.zzdu(r2);     // Catch: Throwable -> L10
        monitor-exit(this);
        return;
    L8:
        monitor-exit(this);
        return;
    L10:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.ads.internal.overlay.zzaa
    public final synchronized void zzg() {
        monitor-enter(this);
        com.google.android.gms.ads.internal.overlay.zzaa r0 = this.zze;     // Catch: Throwable -> L10
        if (r0 == null) goto L8;
        r0.zzg();     // Catch: Throwable -> L10
        monitor-exit(this);
        return;
    L8:
        monitor-exit(this);
        return;
    L10:
        th = move-exception;
        throw th;
    }

    protected final synchronized void zzh(com.google.android.gms.ads.internal.client.zza r1, zzbkf r2, com.google.android.gms.ads.internal.overlay.zzp r3, zzbkh r4, com.google.android.gms.ads.internal.overlay.zzaa r5) {
        monitor-enter(this);
        this.zza = r1;     // Catch: Throwable -> L6
        this.zzb = r2;     // Catch: Throwable -> L6
        this.zzc = r3;     // Catch: Throwable -> L6
        this.zzd = r4;     // Catch: Throwable -> L6
        this.zze = r5;     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }
}
