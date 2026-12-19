package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
public final class zzgsg extends zzgsj {
    private final int zza;
    private final int zzb;
    private final zzgse zzc;
    private final zzgsd zzd;

    /* synthetic */ zzgsg(int r1, int r2, zzgse r3, zzgsd r4, zzgsf r5) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
        this.zzd = r4;
    }

    public static zzgsc zze() {
        return new zzgsc(null);
    }

    public final boolean equals(Object r4) {
        if ((r4 instanceof zzgsg) == true) goto L5;
        return false;
    L5:
        zzgsg r5 = (zzgsg) r4;
        if (r5.zza == this.zza) goto L8;
    L15:
        return false;
    L8:
        if (r5.zzd() != zzd()) goto L15;
        if (r5.zzc != this.zzc) goto L15;
        if (r5.zzd != this.zzd) goto L15;
        return true;
    }

    public final int hashCode() {
        return Objects.hash(new Object[]{zzgsg.class, Integer.valueOf(this.zza), Integer.valueOf(this.zzb), this.zzc, this.zzd});
    }

    public final String toString() {
        zzgsd r0 = this.zzd;
        return "HMAC Parameters (variant: " + String.valueOf(this.zzc) + ", hashType: " + String.valueOf(r0) + ", " + this.zzb + "-byte tags, and " + this.zza + "-byte key)";
    }

    @Override // com.google.android.gms.internal.ads.zzghx
    public final boolean zza() {
        if (this.zzc == zzgse.zzd) goto L6;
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

    public final int zzd() {
        zzgse r0 = this.zzc;
        if (r0 != zzgse.zzd) goto L7;
        return this.zzb;
    L7:
        if (r0 == zzgse.zza) goto L15;
        if (r0 == zzgse.zzb) goto L15;
        if (r0 == zzgse.zzc) goto L15;
        throw new IllegalStateException("Unknown variant");
    L15:
        return this.zzb + 5;
    }

    public final zzgsd zzf() {
        return this.zzd;
    }

    public final zzgse zzg() {
        return this.zzc;
    }
}
