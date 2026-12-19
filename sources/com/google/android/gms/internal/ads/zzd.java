package com.google.android.gms.internal.ads;

import androidx.annotation.IntRange;
import androidx.annotation.Nullable;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public final class zzd {
    public static final zzd zza = null;

    @Deprecated
    public static final zzn zzb = null;
    private static final zzc zzf = null;
    private static final String zzg = null;
    private static final String zzh = null;
    private static final String zzi = null;
    private static final String zzj = null;
    public final int zzc;
    public final long zzd;
    public final int zze;
    private final zzc[] zzk;

    static {
        zza = new zzd(null, new zzc[0], 0, -9223372036854775807L, 0);
        zzf = new zzc(0).zzb(0);
        zzg = Integer.toString(1, 36);
        zzh = Integer.toString(2, 36);
        zzi = Integer.toString(3, 36);
        zzj = Integer.toString(4, 36);
        zzb = new zza();
    }

    private zzd(@Nullable Object r1, zzc[] r2, long r3, long r5, int r7) {
        this.zzk = r2;
    }

    public final boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if (r5 != null) goto L8;
    L15:
        return false;
    L8:
        if (zzd.class != r5.getClass()) goto L15;
        zzd r6 = (zzd) r5;
        if (zzgd.zzG(null, null) == false) goto L15;
        if (Arrays.equals(this.zzk, r6.zzk) == false) goto L15;
        return true;
    }

    public final int hashCode() {
        return (((int) (-9223372036854775807L)) * 961) + Arrays.hashCode(this.zzk);
    }

    public final String toString() {
        return "AdPlaybackState(adsId=null, adResumePositionUs=0, adGroups=[])";
    }

    public final zzc zza(@IntRange int r2) {
        if (r2 >= 0) goto L5;
        return zzf;
    L5:
        return this.zzk[r2];
    }

    public final boolean zzb(int r1) {
        zza(-1);
        zzn r2 = zzc.zzb;
        return false;
    }
}
