package com.google.android.gms.internal.ads;

import androidx.annotation.IntRange;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public class zzba {
    public static final zzba zza = null;
    static final String zzb = null;
    static final String zzc = null;

    @Deprecated
    public static final zzn zzd = null;
    private static final String zzj = null;
    private static final String zzk = null;
    private static final String zzl = null;
    private static final String zzm = null;
    private static final String zzn = null;

    @IntRange
    public final long zze;
    public final long zzf;
    public final boolean zzg;
    public final boolean zzh;
    public final boolean zzi;

    static {
        zza = new zzba(new zzay());
        zzj = Integer.toString(0, 36);
        zzk = Integer.toString(1, 36);
        zzl = Integer.toString(2, 36);
        zzm = Integer.toString(3, 36);
        zzn = Integer.toString(4, 36);
        zzb = Integer.toString(5, 36);
        zzc = Integer.toString(6, 36);
        zzd = new zzax();
    }

    private zzba(zzay r3) {
        int r4 = zzgd.zza;
        this.zzf = Long.MIN_VALUE;
    }

    /* synthetic */ zzba(zzay r1, zzaz r2) {
        this(r1);
    }

    public final boolean equals(@Nullable Object r4) {
        if (this != r4) goto L6;
        return true;
    L6:
        if ((r4 instanceof zzba) == true) goto L9;
        return false;
    L9:
        long r1 = ((zzba) r4).zze;
        return true;
    }

    public final int hashCode() {
        return ((int) (-9223372034707292160L)) * 29791;
    }
}
