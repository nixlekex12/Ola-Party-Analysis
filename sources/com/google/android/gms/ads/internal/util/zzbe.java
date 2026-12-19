package com.google.android.gms.ads.internal.util;

import com.google.android.gms.common.internal.Objects;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbe {
    public final String zza;
    public final double zzb;
    public final double zzc;
    public final double zzd;
    public final int zze;

    public zzbe(String r1, double r2, double r4, double r6, int r8) {
        this.zza = r1;
        this.zzc = r2;
        this.zzb = r4;
        this.zzd = r6;
        this.zze = r8;
    }

    public final boolean equals(Object r7) {
        if ((r7 instanceof zzbe) == true) goto L5;
        return false;
    L5:
        zzbe r8 = (zzbe) r7;
        if (Objects.equal(this.zza, r8.zza) == true) goto L8;
    L17:
        return false;
    L8:
        if (this.zzb != r8.zzb) goto L17;
        if (this.zzc != r8.zzc) goto L17;
        if (this.zze != r8.zze) goto L17;
        if (Double.compare(this.zzd, r8.zzd) != 0) goto L17;
        return true;
    }

    public final int hashCode() {
        return Objects.hashCode(new Object[]{this.zza, Double.valueOf(this.zzb), Double.valueOf(this.zzc), Double.valueOf(this.zzd), Integer.valueOf(this.zze)});
    }

    public final String toString() {
        return Objects.toStringHelper(this).add("name", this.zza).add("minBound", Double.valueOf(this.zzc)).add("maxBound", Double.valueOf(this.zzb)).add("percent", Double.valueOf(this.zzd)).add("count", Integer.valueOf(this.zze)).toString();
    }
}
