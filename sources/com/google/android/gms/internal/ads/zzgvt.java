package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
public final enum zzgvt extends Enum implements zzhbs {
    public static final zzgvt zza = null;
    public static final zzgvt zzb = null;
    public static final zzgvt zzc = null;
    public static final zzgvt zzd = null;
    public static final zzgvt zze = null;
    public static final zzgvt zzf = null;
    public static final zzgvt zzg = null;
    private static final zzhbt zzh = null;
    private static final /* synthetic */ zzgvt[] zzi = null;
    private final int zzj;

    static {
        zzgvt r0 = new zzgvt("UNKNOWN_HASH", 0, 0);
        zza = r0;
        zzgvt r1 = new zzgvt("SHA1", 1, 1);
        zzb = r1;
        zzgvt r3 = new zzgvt("SHA384", 2, 2);
        zzc = r3;
        zzgvt r5 = new zzgvt("SHA256", 3, 3);
        zzd = r5;
        zzgvt r7 = new zzgvt("SHA512", 4, 4);
        zze = r7;
        zzgvt r9 = new zzgvt("SHA224", 5, 5);
        zzf = r9;
        zzgvt r11 = new zzgvt("UNRECOGNIZED", 6, -1);
        zzg = r11;
        zzi = new zzgvt[]{r0, r1, r3, r5, r7, r9, r11};
        zzh = new zzgvs();
    }

    private zzgvt(String r1, int r2, int r3) {
        super(r1, r2);
        this.zzj = r3;
    }

    public static zzgvt[] values() {
        return (zzgvt[]) zzi.clone();
    }

    public static zzgvt zzb(int r1) {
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
        return Integer.toString(zza());
    }

    @Override // com.google.android.gms.internal.ads.zzhbs
    public final int zza() {
        if (this == zzg) goto L7;
        return this.zzj;
    L7:
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
