package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class zzas {
    private static final String zzc = null;
    private static final String zzd = null;

    @Nullable
    public final String zza;
    public final String zzb;

    static {
        zzc = Integer.toString(0, 36);
        zzd = Integer.toString(1, 36);
    }

    public zzas(@Nullable String r1, String r2) {
        this.zza = zzgd.zzD(r1);
        this.zzb = r2;
    }

    public final boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if (r5 != null) goto L8;
    L15:
        return false;
    L8:
        if (zzas.class != r5.getClass()) goto L15;
        zzas r6 = (zzas) r5;
        if (zzgd.zzG(this.zza, r6.zza) == false) goto L15;
        if (zzgd.zzG(this.zzb, r6.zzb) == false) goto L15;
        return true;
    }

    public final int hashCode() {
        int r0 = this.zzb.hashCode() * 31;
        String r1 = this.zza;
        if (r1 == null) goto L5;
        int r2 = r1.hashCode();
    L7:
        return r0 + r2;
    L5:
        r2 = 0;
        goto L7
    }
}
