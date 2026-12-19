package com.google.android.gms.internal.ads;

import androidx.annotation.GuardedBy;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.nativead.NativeCustomFormatAd;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbut {
    private final NativeCustomFormatAd.OnCustomFormatAdLoadedListener zza;

    @Nullable
    private final NativeCustomFormatAd.OnCustomClickListener zzb;

    @Nullable
    @GuardedBy
    private NativeCustomFormatAd zzc;

    public zzbut(NativeCustomFormatAd.OnCustomFormatAdLoadedListener r1, @Nullable NativeCustomFormatAd.OnCustomClickListener r2) {
        this.zza = r1;
        this.zzb = r2;
    }

    static /* bridge */ /* synthetic */ NativeCustomFormatAd.OnCustomClickListener zzc(zzbut r0) {
        return r0.zzb;
    }

    static /* bridge */ /* synthetic */ NativeCustomFormatAd.OnCustomFormatAdLoadedListener zzd(zzbut r0) {
        return r0.zza;
    }

    static /* bridge */ /* synthetic */ NativeCustomFormatAd zze(zzbut r0, zzbip r1) {
        return r0.zzf(r1);
    }

    private final synchronized NativeCustomFormatAd zzf(zzbip r2) {
        monitor-enter(this);
        NativeCustomFormatAd r0 = this.zzc;     // Catch: Throwable -> L10
        if (r0 == null) goto L7;
        monitor-exit(this);
        return r0;
    L7:
        zzbuu r1 = new zzbuu(r2);     // Catch: Throwable -> L10
        this.zzc = r1;     // Catch: Throwable -> L10
        monitor-exit(this);
        return r1;
    L10:
        th = move-exception;
        throw th;
    }

    @Nullable
    public final zzbiz zza() {
        zzbup r1 = null;
        if (this.zzb != null) goto L6;
        return null;
    L6:
        return new zzbuq(this, r1);
    }

    public final zzbjc zzb() {
        return new zzbus(this, null);
    }
}
