package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
public final class zzgrn extends zzgsj {
    private final int zza;
    private final int zzb;
    private final zzgrl zzc;

    /* synthetic */ zzgrn(int r1, int r2, zzgrl r3, zzgrm r4) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
    }

    public static zzgrk zze() {
        return new zzgrk(null);
    }

    public final boolean equals(Object r4) {
        if ((r4 instanceof zzgrn) == true) goto L5;
        return false;
    L5:
        zzgrn r5 = (zzgrn) r4;
        if (r5.zza == this.zza) goto L8;
    L13:
        return false;
    L8:
        if (r5.zzd() != zzd()) goto L13;
        if (r5.zzc != this.zzc) goto L13;
        return true;
    }

    public final int hashCode() {
        return Objects.hash(new Object[]{zzgrn.class, Integer.valueOf(this.zza), Integer.valueOf(this.zzb), this.zzc});
    }

    public final String toString() {
        return "AES-CMAC Parameters (variant: " + String.valueOf(this.zzc) + ", " + this.zzb + "-byte tags, and " + this.zza + "-byte key)";
    }

    @Override // com.google.android.gms.internal.ads.zzghx
    public final boolean zza() {
        if (this.zzc == zzgrl.zzd) goto L6;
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
        zzgrl r0 = this.zzc;
        if (r0 != zzgrl.zzd) goto L7;
        return this.zzb;
    L7:
        if (r0 == zzgrl.zza) goto L15;
        if (r0 == zzgrl.zzb) goto L15;
        if (r0 == zzgrl.zzc) goto L15;
        throw new IllegalStateException("Unknown variant");
    L15:
        return this.zzb + 5;
    }

    public final zzgrl zzf() {
        return this.zzc;
    }
}
