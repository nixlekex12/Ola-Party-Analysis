package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class zzvo {
    public final Object zza;
    public final int zzb;
    public final int zzc;
    public final long zzd;
    public final int zze;

    public zzvo(Object r8, int r9, int r10, long r11) {
        this(r8, r9, r10, r11, -1);
    }

    private zzvo(Object r1, int r2, int r3, long r4, int r6) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
        this.zzd = r4;
        this.zze = r6;
    }

    public zzvo(Object r8, long r9) {
        this(r8, -1, -1, r9, -1);
    }

    public zzvo(Object r8, long r9, int r11) {
        this(r8, -1, -1, r9, r11);
    }

    public final boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof zzvo) == true) goto L8;
        return false;
    L8:
        zzvo r9 = (zzvo) r8;
        if (this.zza.equals(r9.zza) == true) goto L11;
    L19:
        return false;
    L11:
        if (this.zzb != r9.zzb) goto L19;
        if (this.zzc != r9.zzc) goto L19;
        if (this.zzd != r9.zzd) goto L19;
        if (this.zze != r9.zze) goto L19;
        return true;
    }

    public final int hashCode() {
        int r0 = this.zza.hashCode() + 527;
        long r1 = this.zzd;
        return (((((((r0 * 31) + this.zzb) * 31) + this.zzc) * 31) + ((int) r1)) * 31) + this.zze;
    }

    public final zzvo zza(Object r9) {
        if (this.zza.equals(r9) == false) goto L6;
        return this;
    L6:
        return new zzvo(r9, this.zzb, this.zzc, this.zzd, this.zze);
    }

    public final boolean zzb() {
        if (this.zzb == (-1)) goto L6;
        return true;
    L6:
        return false;
    }
}
