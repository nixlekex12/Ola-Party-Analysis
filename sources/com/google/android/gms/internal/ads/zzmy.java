package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public final class zzmy {
    public final long zza;
    public final zzdc zzb;
    public final int zzc;

    @Nullable
    public final zzvo zzd;
    public final long zze;
    public final zzdc zzf;
    public final int zzg;

    @Nullable
    public final zzvo zzh;
    public final long zzi;
    public final long zzj;

    public zzmy(long r1, zzdc r3, int r4, @Nullable zzvo r5, long r6, zzdc r8, int r9, @Nullable zzvo r10, long r11, long r13) {
        this.zza = r1;
        this.zzb = r3;
        this.zzc = r4;
        this.zzd = r5;
        this.zze = r6;
        this.zzf = r8;
        this.zzg = r9;
        this.zzh = r10;
        this.zzi = r11;
        this.zzj = r13;
    }

    public final boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if (r8 != null) goto L8;
    L31:
        return false;
    L8:
        if (zzmy.class != r8.getClass()) goto L31;
        zzmy r9 = (zzmy) r8;
        if (this.zza != r9.zza) goto L31;
        if (this.zzc != r9.zzc) goto L31;
        if (this.zze != r9.zze) goto L31;
        if (this.zzg != r9.zzg) goto L31;
        if (this.zzi != r9.zzi) goto L31;
        if (this.zzj != r9.zzj) goto L31;
        if (zzfya.zza(this.zzb, r9.zzb) == false) goto L31;
        if (zzfya.zza(this.zzd, r9.zzd) == false) goto L31;
        if (zzfya.zza(this.zzf, r9.zzf) == false) goto L31;
        if (zzfya.zza(this.zzh, r9.zzh) == false) goto L31;
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.zza), this.zzb, Integer.valueOf(this.zzc), this.zzd, Long.valueOf(this.zze), this.zzf, Integer.valueOf(this.zzg), this.zzh, Long.valueOf(this.zzi), Long.valueOf(this.zzj)});
    }
}
