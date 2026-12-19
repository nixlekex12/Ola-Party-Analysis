package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class zzcp {
    public static final zzcp zza = null;

    @Deprecated
    public static final zzn zzb = null;
    private static final String zzc = null;
    private final zzah zzd;

    static {
        zza = new zzcn().zze();
        zzc = Integer.toString(0, 36);
        zzb = new zzcm();
    }

    /* synthetic */ zzcp(zzah r1, zzco r2) {
        this.zzd = r1;
    }

    static /* bridge */ /* synthetic */ zzah zza(zzcp r0) {
        return r0.zzd;
    }

    public final boolean equals(@Nullable Object r2) {
        if (this != r2) goto L6;
        return true;
    L6:
        if ((r2 instanceof zzcp) == true) goto L10;
        return false;
    L10:
        return this.zzd.equals(((zzcp) r2).zzd);
    }

    public final int hashCode() {
        return this.zzd.hashCode();
    }
}
