package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
public final class zzgks extends zzgii {
    private final zzgkr zza;

    private zzgks(zzgkr r1) {
        this.zza = r1;
    }

    public static zzgks zzc(zzgkr r1) {
        return new zzgks(r1);
    }

    public final boolean equals(Object r3) {
        if ((r3 instanceof zzgks) == true) goto L6;
        return false;
    L6:
        if (((zzgks) r3).zza != this.zza) goto L9;
        return true;
    L9:
        return false;
    }

    public final int hashCode() {
        return Objects.hash(new Object[]{zzgks.class, this.zza});
    }

    public final String toString() {
        return "ChaCha20Poly1305 Parameters (variant: " + this.zza.toString() + ")";
    }

    @Override // com.google.android.gms.internal.ads.zzghx
    public final boolean zza() {
        if (this.zza == zzgkr.zzc) goto L6;
        return true;
    L6:
        return false;
    }

    public final zzgkr zzb() {
        return this.zza;
    }
}
