package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
public final class zzgja extends zzgii {
    private final int zza;
    private final int zzb;
    private final int zzc;
    private final int zzd;
    private final zzgiy zze;
    private final zzgix zzf;

    /* synthetic */ zzgja(int r1, int r2, int r3, int r4, zzgiy r5, zzgix r6, zzgiz r7) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
        this.zzd = r4;
        this.zze = r5;
        this.zzf = r6;
    }

    public static zzgiw zzf() {
        return new zzgiw(null);
    }

    public final boolean equals(Object r4) {
        if ((r4 instanceof zzgja) == true) goto L5;
        return false;
    L5:
        zzgja r5 = (zzgja) r4;
        if (r5.zza == this.zza) goto L8;
    L19:
        return false;
    L8:
        if (r5.zzb != this.zzb) goto L19;
        if (r5.zzc != this.zzc) goto L19;
        if (r5.zzd != this.zzd) goto L19;
        if (r5.zze != this.zze) goto L19;
        if (r5.zzf != this.zzf) goto L19;
        return true;
    }

    public final int hashCode() {
        return Objects.hash(new Object[]{zzgja.class, Integer.valueOf(this.zza), Integer.valueOf(this.zzb), Integer.valueOf(this.zzc), Integer.valueOf(this.zzd), this.zze, this.zzf});
    }

    public final String toString() {
        zzgix r0 = this.zzf;
        return "AesCtrHmacAead Parameters (variant: " + String.valueOf(this.zze) + ", hashType: " + String.valueOf(r0) + ", " + this.zzc + "-byte IV, and " + this.zzd + "-byte tags, and " + this.zza + "-byte AES key, and " + this.zzb + "-byte HMAC key)";
    }

    @Override // com.google.android.gms.internal.ads.zzghx
    public final boolean zza() {
        if (this.zze == zzgiy.zzc) goto L6;
        return true;
    L6:
        return false;
    }

    public final int zzb() {
        return this.zza;
    }

    public final int zzc() {
        return this.zzb;
    }

    public final int zzd() {
        return this.zzc;
    }

    public final int zze() {
        return this.zzd;
    }

    public final zzgix zzg() {
        return this.zzf;
    }

    public final zzgiy zzh() {
        return this.zze;
    }
}
