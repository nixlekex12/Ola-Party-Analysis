package com.google.android.gms.internal.ads;

import android.content.Context;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class zzrl {

    @Nullable
    private final Context zza;
    private final zzpp zzb;
    private boolean zzc;
    private final zzrk zzd;

    @Nullable
    private zzrn zze;
    private zzrd zzf;

    @Deprecated
    public zzrl() {
        this.zzb = zzpp.zza;
        this.zzd = zzrk.zza;
    }

    public zzrl(Context r1) {
        this.zza = r1;
        this.zzb = zzpp.zza;
        this.zzd = zzrk.zza;
    }

    static /* bridge */ /* synthetic */ Context zza(zzrl r0) {
        return r0.zza;
    }

    static /* bridge */ /* synthetic */ zzpp zzb(zzrl r0) {
        return r0.zzb;
    }

    static /* bridge */ /* synthetic */ zzrk zzc(zzrl r0) {
        return r0.zzd;
    }

    static /* bridge */ /* synthetic */ zzrn zze(zzrl r0) {
        return r0.zze;
    }

    static /* bridge */ /* synthetic */ zzrd zzf(zzrl r0) {
        return r0.zzf;
    }

    public final zzrz zzd() {
        zzeq.zzf(!this.zzc);
        this.zzc = true;
        if (this.zze != null) goto L6;
        this.zze = new zzrn(new zzdz[0]);
    L6:
        if (this.zzf != null) goto L9;
        this.zzf = new zzrd(this.zza);
    L9:
        return new zzrz(this, null);
    }
}
