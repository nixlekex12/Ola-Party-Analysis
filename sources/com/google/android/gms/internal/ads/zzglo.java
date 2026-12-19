package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
public final class zzglo extends zzgii {
    private final zzglm zza;
    private final String zzb;
    private final zzgll zzc;
    private final zzgii zzd;

    /* synthetic */ zzglo(zzglm r1, String r2, zzgll r3, zzgii r4, zzgln r5) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
        this.zzd = r4;
    }

    public final boolean equals(Object r4) {
        if ((r4 instanceof zzglo) == true) goto L5;
        return false;
    L5:
        zzglo r5 = (zzglo) r4;
        if (r5.zzc.equals(this.zzc) == true) goto L8;
    L15:
        return false;
    L8:
        if (r5.zzd.equals(this.zzd) == false) goto L15;
        if (r5.zzb.equals(this.zzb) == false) goto L15;
        if (r5.zza.equals(this.zza) == false) goto L15;
        return true;
    }

    public final int hashCode() {
        return Objects.hash(new Object[]{zzglo.class, this.zzb, this.zzc, this.zzd, this.zza});
    }

    public final String toString() {
        zzglm r0 = this.zza;
        zzgii r1 = this.zzd;
        return "LegacyKmsEnvelopeAead Parameters (kekUri: " + this.zzb + ", dekParsingStrategy: " + String.valueOf(this.zzc) + ", dekParametersForNewKeys: " + String.valueOf(r1) + ", variant: " + String.valueOf(r0) + ")";
    }

    @Override // com.google.android.gms.internal.ads.zzghx
    public final boolean zza() {
        if (this.zza == zzglm.zzb) goto L6;
        return true;
    L6:
        return false;
    }

    public final zzgii zzb() {
        return this.zzd;
    }

    public final zzglm zzc() {
        return this.zza;
    }

    public final String zzd() {
        return this.zzb;
    }
}
