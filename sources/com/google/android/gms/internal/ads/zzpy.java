package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
public final class zzpy {
    private boolean zza;
    private boolean zzb;
    private boolean zzc;

    public zzpy() {
    }

    static /* bridge */ /* synthetic */ boolean zze(zzpy r0) {
        return r0.zza;
    }

    static /* bridge */ /* synthetic */ boolean zzf(zzpy r0) {
        return r0.zzb;
    }

    static /* bridge */ /* synthetic */ boolean zzg(zzpy r0) {
        return r0.zzc;
    }

    public final zzpy zza(boolean r1) {
        this.zza = true;
        return this;
    }

    public final zzpy zzb(boolean r1) {
        this.zzb = r1;
        return this;
    }

    public final zzpy zzc(boolean r1) {
        this.zzc = r1;
        return this;
    }

    public final zzqa zzd() {
        if (this.zza == true) goto L12;
        if (this.zzb == true) goto L10;
        if (this.zzc == false) goto L12;
    L10:
        throw new IllegalStateException("Secondary offload attribute fields are true but primary isFormatSupported is false");
    L12:
        return new zzqa(this, null);
    }
}
