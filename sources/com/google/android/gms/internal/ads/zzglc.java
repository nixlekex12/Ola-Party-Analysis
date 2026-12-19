package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
public final class zzglc extends zzgii {
    private final String zza;
    private final zzglb zzb;

    private zzglc(String r1, zzglb r2) {
        this.zza = r1;
        this.zzb = r2;
    }

    public static zzglc zzc(String r1, zzglb r2) {
        return new zzglc(r1, r2);
    }

    public final boolean equals(Object r4) {
        if ((r4 instanceof zzglc) == true) goto L5;
        return false;
    L5:
        zzglc r5 = (zzglc) r4;
        if (r5.zza.equals(this.zza) == true) goto L8;
    L11:
        return false;
    L8:
        if (r5.zzb.equals(this.zzb) == false) goto L11;
        return true;
    }

    public final int hashCode() {
        return Objects.hash(new Object[]{zzglc.class, this.zza, this.zzb});
    }

    public final String toString() {
        return "LegacyKmsAead Parameters (keyUri: " + this.zza + ", variant: " + this.zzb.toString() + ")";
    }

    @Override // com.google.android.gms.internal.ads.zzghx
    public final boolean zza() {
        if (this.zzb == zzglb.zzb) goto L6;
        return true;
    L6:
        return false;
    }

    public final zzglb zzb() {
        return this.zzb;
    }

    public final String zzd() {
        return this.zza;
    }
}
