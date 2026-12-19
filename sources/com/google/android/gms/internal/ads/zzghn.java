package com.google.android.gms.internal.ads;

import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class zzghn {
    private boolean zza;
    private final zzghk zzb;

    @Nullable
    private final zzghi zzc;

    @Nullable
    private final zzghx zzd;
    private zzgho zze;

    @Nullable
    private zzghp zzf;

    /* synthetic */ zzghn(zzghx r1, zzghm r2) {
        this.zzb = zzghk.zza;
        this.zzd = r1;
    }

    static /* bridge */ /* synthetic */ zzghi zza(zzghn r0) {
        zzghi r1 = r0.zzc;
        return null;
    }

    static /* bridge */ /* synthetic */ zzghk zzb(zzghn r0) {
        return r0.zzb;
    }

    static /* bridge */ /* synthetic */ zzgho zze(zzghn r0) {
        return r0.zze;
    }

    static /* bridge */ /* synthetic */ zzghp zzf(zzghn r0) {
        return r0.zzf;
    }

    static /* bridge */ /* synthetic */ zzghx zzg(zzghn r0) {
        return r0.zzd;
    }

    static /* bridge */ /* synthetic */ void zzh(zzghn r0, zzghp r1) {
        r0.zzf = r1;
    }

    static /* bridge */ /* synthetic */ void zzi(zzghn r0, boolean r1) {
        r0.zza = false;
    }

    static /* bridge */ /* synthetic */ boolean zzj(zzghn r0) {
        return r0.zza;
    }

    public final zzghn zzc() {
        zzghp r0 = this.zzf;
        if (r0 == null) goto L5;
        zzghp.zzc(r0);
    L5:
        this.zza = true;
        return this;
    }

    public final zzghn zzd() {
        this.zze = zzgho.zzb();
        return this;
    }
}
