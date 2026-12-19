package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbu {
    public static final zzbu zza = null;

    @Deprecated
    public static final zzn zzb = null;
    private static final String zzk = null;
    private static final String zzl = null;
    private static final String zzm = null;
    private static final String zzn = null;
    private static final String zzo = null;
    private static final String zzp = null;
    public final String zzc;

    @Nullable
    public final zzbn zzd;

    @Nullable
    @Deprecated
    public final zzbn zze;
    public final zzbk zzf;
    public final zzca zzg;
    public final zzba zzh;

    @Deprecated
    public final zzbc zzi;
    public final zzbq zzj;

    static {
        zza = new zzaw().zzc();
        zzk = Integer.toString(0, 36);
        zzl = Integer.toString(1, 36);
        zzm = Integer.toString(2, 36);
        zzn = Integer.toString(3, 36);
        zzo = Integer.toString(4, 36);
        zzp = Integer.toString(5, 36);
        zzb = new zzat();
    }

    /* synthetic */ zzbu(String r1, zzbc r2, zzbn r3, zzbk r4, zzca r5, zzbq r6, zzbt r7) {
        this.zzc = r1;
        this.zzd = r3;
        this.zze = r3;
        this.zzf = r4;
        this.zzg = r5;
        this.zzh = r2;
        this.zzi = r2;
        this.zzj = r6;
    }

    public final boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof zzbu) == true) goto L8;
        return false;
    L8:
        zzbu r6 = (zzbu) r5;
        if (zzgd.zzG(this.zzc, r6.zzc) == true) goto L11;
    L21:
        return false;
    L11:
        if (this.zzh.equals(r6.zzh) == false) goto L21;
        if (zzgd.zzG(this.zzd, r6.zzd) == false) goto L21;
        if (zzgd.zzG(this.zzf, r6.zzf) == false) goto L21;
        if (zzgd.zzG(this.zzg, r6.zzg) == false) goto L21;
        if (zzgd.zzG(this.zzj, r6.zzj) == false) goto L21;
        return true;
    }

    public final int hashCode() {
        int r0 = this.zzc.hashCode() * 31;
        zzbn r1 = this.zzd;
        if (r1 == null) goto L5;
        int r2 = r1.hashCode();
    L7:
        return (((((((r0 + r2) * 31) + this.zzf.hashCode()) * 31) + this.zzh.hashCode()) * 31) + this.zzg.hashCode()) * 31;
    L5:
        r2 = 0;
        goto L7
    }
}
