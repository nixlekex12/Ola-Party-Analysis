package com.google.android.gms.internal.ads;

import androidx.annotation.IntRange;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class zzaa {
    public static final zzaa zza = null;

    @Deprecated
    public static final zzn zzb = null;
    private static final String zzg = null;
    private static final String zzh = null;
    private static final String zzi = null;
    private static final String zzj = null;
    public final int zzc;

    @IntRange
    public final int zzd;

    @IntRange
    public final int zze;

    @Nullable
    public final String zzf;

    static {
        zza = new zzaa(new zzy(0), null);
        zzg = Integer.toString(0, 36);
        zzh = Integer.toString(1, 36);
        zzi = Integer.toString(2, 36);
        zzj = Integer.toString(3, 36);
        zzb = new zzx();
    }

    /* synthetic */ zzaa(zzy r1, zzz r2) {
    }

    public final boolean equals(@Nullable Object r4) {
        if (this != r4) goto L6;
        return true;
    L6:
        if ((r4 instanceof zzaa) == true) goto L8;
        return false;
    L8:
        int r5 = ((zzaa) r4).zzc;
        if (zzgd.zzG(null, null) == false) goto L11;
        return true;
    L11:
        return false;
    }

    public final int hashCode() {
        return 15699857;
    }
}
