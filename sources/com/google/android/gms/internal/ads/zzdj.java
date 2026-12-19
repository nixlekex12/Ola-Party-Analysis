package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class zzdj {
    public static final zzdj zza = null;
    private static final String zzc = null;
    private static final String zzd = null;
    private static final String zze = null;
    public final int zzb;

    static {
        zza = new zzdj(new zzdi());
        zzc = Integer.toString(1, 36);
        zzd = Integer.toString(2, 36);
        zze = Integer.toString(3, 36);
    }

    private zzdj(zzdi r1) {
    }

    public final boolean equals(@Nullable Object r4) {
        if (this != r4) goto L5;
        return true;
    L5:
        if (r4 != null) goto L7;
        return false;
    L7:
        if (zzdj.class != r4.getClass()) goto L13;
        zzdj r5 = (zzdj) r4;
        return true;
    L13:
        return false;
    }

    public final int hashCode() {
        return 29791;
    }
}
