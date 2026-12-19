package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
public final class zzgmh extends zzgii {
    private final zzgmg zza;

    private zzgmh(zzgmg r1) {
        this.zza = r1;
    }

    public static zzgmh zzc(zzgmg r1) {
        return new zzgmh(r1);
    }

    public final boolean equals(Object r3) {
        if ((r3 instanceof zzgmh) == true) goto L6;
        return false;
    L6:
        if (((zzgmh) r3).zza != this.zza) goto L9;
        return true;
    L9:
        return false;
    }

    public final int hashCode() {
        return Objects.hash(new Object[]{zzgmh.class, this.zza});
    }

    public final String toString() {
        return "XChaCha20Poly1305 Parameters (variant: " + this.zza.toString() + ")";
    }

    @Override // com.google.android.gms.internal.ads.zzghx
    public final boolean zza() {
        if (this.zza == zzgmg.zzc) goto L6;
        return true;
    L6:
        return false;
    }

    public final zzgmg zzb() {
        return this.zza;
    }
}
