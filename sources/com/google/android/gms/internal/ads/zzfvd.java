package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
public final class zzfvd {
    private final String zza;
    private final long zzb;

    public zzfvd() {
        this.zzb = -1;
    }

    public zzfvd(String r1, long r2) {
        this.zza = r1;
        this.zzb = r2;
    }

    public final long zza() {
        return this.zzb;
    }

    public final String zzb() {
        return this.zza;
    }

    public final boolean zzc() {
        if (this.zza != null) goto L5;
        return false;
    L5:
        if (this.zzb < 0) goto L10;
        return true;
    L10:
        return false;
    }
}
