package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
final class zzwp {
    public final int zza;
    public final boolean zzb;

    public zzwp(int r1, boolean r2) {
        this.zza = r1;
        this.zzb = r2;
    }

    public final boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if (r5 != null) goto L8;
    L15:
        return false;
    L8:
        if (zzwp.class != r5.getClass()) goto L15;
        zzwp r6 = (zzwp) r5;
        if (this.zza != r6.zza) goto L15;
        if (this.zzb != r6.zzb) goto L15;
        return true;
    }

    public final int hashCode() {
        return (this.zza * 31) + (this.zzb ? 1 : 0);
    }
}
