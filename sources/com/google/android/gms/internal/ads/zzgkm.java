package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
public final class zzgkm extends zzgii {
    private final int zza;
    private final zzgkk zzb;

    /* synthetic */ zzgkm(int r1, zzgkk r2, zzgkl r3) {
        this.zza = r1;
        this.zzb = r2;
    }

    public static zzgkj zzc() {
        return new zzgkj(null);
    }

    public final boolean equals(Object r4) {
        if ((r4 instanceof zzgkm) == true) goto L5;
        return false;
    L5:
        zzgkm r5 = (zzgkm) r4;
        if (r5.zza == this.zza) goto L8;
    L11:
        return false;
    L8:
        if (r5.zzb != this.zzb) goto L11;
        return true;
    }

    public final int hashCode() {
        return Objects.hash(new Object[]{zzgkm.class, Integer.valueOf(this.zza), this.zzb});
    }

    public final String toString() {
        return "AesGcmSiv Parameters (variant: " + String.valueOf(this.zzb) + ", " + this.zza + "-byte key)";
    }

    @Override // com.google.android.gms.internal.ads.zzghx
    public final boolean zza() {
        if (this.zzb == zzgkk.zzc) goto L6;
        return true;
    L6:
        return false;
    }

    public final int zzb() {
        return this.zza;
    }

    public final zzgkk zzd() {
        return this.zzb;
    }
}
