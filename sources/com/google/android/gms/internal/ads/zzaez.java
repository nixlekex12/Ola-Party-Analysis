package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public final class zzaez {
    public final int zza;
    public final byte[] zzb;
    public final int zzc;
    public final int zzd;

    public zzaez(int r1, byte[] r2, int r3, int r4) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
        this.zzd = r4;
    }

    public final boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if (r5 != null) goto L8;
    L19:
        return false;
    L8:
        if (zzaez.class != r5.getClass()) goto L19;
        zzaez r6 = (zzaez) r5;
        if (this.zza != r6.zza) goto L19;
        if (this.zzc != r6.zzc) goto L19;
        if (this.zzd != r6.zzd) goto L19;
        if (Arrays.equals(this.zzb, r6.zzb) == false) goto L19;
        return true;
    }

    public final int hashCode() {
        int r0 = this.zza;
        return (((((r0 * 31) + Arrays.hashCode(this.zzb)) * 31) + this.zzc) * 31) + this.zzd;
    }
}
