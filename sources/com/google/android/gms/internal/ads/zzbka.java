package com.google.android.gms.internal.ads;

import androidx.annotation.GuardedBy;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbka {
    private final com.google.android.gms.ads.formats.zzg zza;

    @Nullable
    private final com.google.android.gms.ads.formats.zzf zzb;

    @Nullable
    @GuardedBy
    private zzbiq zzc;

    public zzbka(com.google.android.gms.ads.formats.zzg r1, @Nullable com.google.android.gms.ads.formats.zzf r2) {
        this.zza = r1;
        this.zzb = r2;
    }

    static /* bridge */ /* synthetic */ com.google.android.gms.ads.formats.zzf zza(zzbka r0) {
        return r0.zzb;
    }

    static /* bridge */ /* synthetic */ com.google.android.gms.ads.formats.zzg zzb(zzbka r0) {
        return r0.zza;
    }

    static /* bridge */ /* synthetic */ zzbiq zze(zzbka r0, zzbip r1) {
        return r0.zzf(r1);
    }

    private final synchronized zzbiq zzf(zzbip r2) {
        monitor-enter(this);
        zzbiq r0 = this.zzc;     // Catch: Throwable -> L10
        if (r0 == null) goto L7;
        monitor-exit(this);
        return r0;
    L7:
        zzbiq r1 = new zzbiq(r2);     // Catch: Throwable -> L10
        this.zzc = r1;     // Catch: Throwable -> L10
        monitor-exit(this);
        return r1;
    L10:
        th = move-exception;
        throw th;
    }

    @Nullable
    public final zzbiz zzc() {
        zzbjw r1 = null;
        if (this.zzb != null) goto L6;
        return null;
    L6:
        return new zzbjx(this, r1);
    }

    public final zzbjc zzd() {
        return new zzbjz(this, null);
    }
}
