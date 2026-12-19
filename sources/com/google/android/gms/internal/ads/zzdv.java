package com.google.android.gms.internal.ads;

import androidx.annotation.FloatRange;
import androidx.annotation.IntRange;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class zzdv {
    public static final zzdv zza = null;

    @Deprecated
    public static final zzn zzb = null;
    private static final String zzg = null;
    private static final String zzh = null;
    private static final String zzi = null;
    private static final String zzj = null;

    @IntRange
    public final int zzc;

    @IntRange
    public final int zzd;

    @IntRange
    public final int zze;

    @FloatRange
    public final float zzf;

    static {
        zza = new zzdv(0, 0, 0, 1.0f);
        zzg = Integer.toString(0, 36);
        zzh = Integer.toString(1, 36);
        zzi = Integer.toString(2, 36);
        zzj = Integer.toString(3, 36);
        zzb = new zzdu();
    }

    public zzdv(@IntRange int r1, @IntRange int r2, @IntRange int r3, @FloatRange float r4) {
        this.zzc = r1;
        this.zzd = r2;
        this.zzf = r4;
    }

    public final boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof zzdv) == false) goto L14;
        zzdv r6 = (zzdv) r5;
        if (this.zzc != r6.zzc) goto L14;
        if (this.zzd != r6.zzd) goto L14;
        if (this.zzf != r6.zzf) goto L14;
        return true;
    L14:
        return false;
    }

    public final int hashCode() {
        int r0 = ((this.zzc + 217) * 31) + this.zzd;
        return (r0 * 961) + Float.floatToRawIntBits(this.zzf);
    }
}
