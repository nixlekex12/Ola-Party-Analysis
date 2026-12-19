package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
public final enum zzhgf extends Enum implements zzhbs {
    public static final zzhgf zza = null;
    public static final zzhgf zzb = null;
    public static final zzhgf zzc = null;
    public static final zzhgf zzd = null;
    public static final zzhgf zze = null;
    public static final zzhgf zzf = null;
    private static final zzhbt zzg = null;
    private static final /* synthetic */ zzhgf[] zzh = null;
    private final int zzi;

    static {
        zzhgf r0 = new zzhgf("UNSPECIFIED", 0, 0);
        zza = r0;
        zzhgf r1 = new zzhgf("TAILORED_WARNING_CT_BASE", 1, 1);
        zzb = r1;
        zzhgf r3 = new zzhgf("TAILORED_WARNING_CT", 2, 2);
        zzc = r3;
        zzhgf r5 = new zzhgf("TAILORED_WARNING_CT_ACCOUNT_INFO", 3, 3);
        zzd = r5;
        zzhgf r7 = new zzhgf("TAILORED_WARNING_SUSPICIOUS_BASE", 4, 4);
        zze = r7;
        zzhgf r9 = new zzhgf("TAILORED_WARNING_SUSPICIOUS", 5, 5);
        zzf = r9;
        zzh = new zzhgf[]{r0, r1, r3, r5, r7, r9};
        zzg = new zzhgd();
    }

    private zzhgf(String r1, int r2, int r3) {
        super(r1, r2);
        this.zzi = r3;
    }

    public static zzhgf[] values() {
        return (zzhgf[]) zzh.clone();
    }

    public static zzhgf zzb(int r1) {
        if (r1 == 0) goto L26;
        if (r1 == 1) goto L24;
        if (r1 == 2) goto L22;
        if (r1 == 3) goto L20;
        if (r1 == 4) goto L18;
        if (r1 == 5) goto L16;
        return null;
    L16:
        return zzf;
    L18:
        return zze;
    L20:
        return zzd;
    L22:
        return zzc;
    L24:
        return zzb;
    L26:
        return zza;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.zzi);
    }

    @Override // com.google.android.gms.internal.ads.zzhbs
    public final int zza() {
        return this.zzi;
    }
}
