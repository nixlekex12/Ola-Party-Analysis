package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
public final class zzgjm extends zzgii {
    private final int zza;
    private final int zzb;
    private final int zzc;
    private final zzgjk zzd;

    /* synthetic */ zzgjm(int r1, int r2, int r3, zzgjk r4, zzgjl r5) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = 16;
        this.zzd = r4;
    }

    public static zzgjj zzd() {
        return new zzgjj(null);
    }

    public final boolean equals(Object r4) {
        if ((r4 instanceof zzgjm) == true) goto L5;
        return false;
    L5:
        zzgjm r5 = (zzgjm) r4;
        if (r5.zza == this.zza) goto L8;
    L13:
        return false;
    L8:
        if (r5.zzb != this.zzb) goto L13;
        if (r5.zzd != this.zzd) goto L13;
        return true;
    }

    public final int hashCode() {
        return Objects.hash(new Object[]{zzgjm.class, Integer.valueOf(this.zza), Integer.valueOf(this.zzb), 16, this.zzd});
    }

    public final String toString() {
        return "AesEax Parameters (variant: " + String.valueOf(this.zzd) + ", " + this.zzb + "-byte IV, 16-byte tag, and " + this.zza + "-byte key)";
    }

    @Override // com.google.android.gms.internal.ads.zzghx
    public final boolean zza() {
        if (this.zzd == zzgjk.zzc) goto L6;
        return true;
    L6:
        return false;
    }

    public final int zzb() {
        return this.zzb;
    }

    public final int zzc() {
        return this.zza;
    }

    public final zzgjk zze() {
        return this.zzd;
    }
}
