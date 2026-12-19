package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public final class zzcs {

    @VisibleForTesting
    static final String zza = null;

    @VisibleForTesting
    static final String zzb = null;

    @VisibleForTesting
    static final String zzc = null;

    @VisibleForTesting
    static final String zzd = null;

    @Deprecated
    public static final zzn zze = null;
    private static final String zzo = null;
    private static final String zzp = null;
    private static final String zzq = null;

    @Nullable
    public final Object zzf;
    public final int zzg;

    @Nullable
    public final zzbu zzh;

    @Nullable
    public final Object zzi;
    public final int zzj;
    public final long zzk;
    public final long zzl;
    public final int zzm;
    public final int zzn;

    static {
        zza = Integer.toString(0, 36);
        zzo = Integer.toString(1, 36);
        zzb = Integer.toString(2, 36);
        zzc = Integer.toString(3, 36);
        zzd = Integer.toString(4, 36);
        zzp = Integer.toString(5, 36);
        zzq = Integer.toString(6, 36);
        zze = new zzcr();
    }

    public zzcs(@Nullable Object r1, int r2, @Nullable zzbu r3, @Nullable Object r4, int r5, long r6, long r8, int r10, int r11) {
        this.zzf = r1;
        this.zzg = r2;
        this.zzh = r3;
        this.zzi = r4;
        this.zzj = r5;
        this.zzk = r6;
        this.zzl = r8;
        this.zzm = r10;
        this.zzn = r11;
    }

    public final boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if (r8 != null) goto L8;
    L29:
        return false;
    L8:
        if (zzcs.class != r8.getClass()) goto L29;
        zzcs r9 = (zzcs) r8;
        if (this.zzg != r9.zzg) goto L29;
        if (this.zzj != r9.zzj) goto L29;
        if (this.zzk != r9.zzk) goto L29;
        if (this.zzl != r9.zzl) goto L29;
        if (this.zzm != r9.zzm) goto L29;
        if (this.zzn != r9.zzn) goto L29;
        if (zzfya.zza(this.zzh, r9.zzh) == false) goto L29;
        if (zzfya.zza(this.zzf, r9.zzf) == false) goto L29;
        if (zzfya.zza(this.zzi, r9.zzi) == false) goto L29;
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.zzf, Integer.valueOf(this.zzg), this.zzh, this.zzi, Integer.valueOf(this.zzj), Long.valueOf(this.zzk), Long.valueOf(this.zzl), Integer.valueOf(this.zzm), Integer.valueOf(this.zzn)});
    }
}
