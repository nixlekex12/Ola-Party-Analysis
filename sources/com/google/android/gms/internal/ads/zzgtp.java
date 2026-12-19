package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
public final class zzgtp {
    private final zzghk zza;
    private final int zzb;
    private final String zzc;
    private final String zzd;

    /* synthetic */ zzgtp(zzghk r1, int r2, String r3, String r4, zzgto r5) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
        this.zzd = r4;
    }

    public final boolean equals(Object r4) {
        if ((r4 instanceof zzgtp) == true) goto L5;
        return false;
    L5:
        zzgtp r5 = (zzgtp) r4;
        if (this.zza == r5.zza) goto L8;
    L15:
        return false;
    L8:
        if (this.zzb != r5.zzb) goto L15;
        if (this.zzc.equals(r5.zzc) == false) goto L15;
        if (this.zzd.equals(r5.zzd) == false) goto L15;
        return true;
    }

    public final int hashCode() {
        return Objects.hash(new Object[]{this.zza, Integer.valueOf(this.zzb), this.zzc, this.zzd});
    }

    public final String toString() {
        return String.format("(status=%s, keyId=%s, keyType='%s', keyPrefix='%s')", new Object[]{this.zza, Integer.valueOf(this.zzb), this.zzc, this.zzd});
    }

    public final int zza() {
        return this.zzb;
    }
}
