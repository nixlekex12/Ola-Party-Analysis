package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
public final enum zzaua extends Enum implements zzhbs {
    public static final zzaua zza = null;
    public static final zzaua zzb = null;
    public static final zzaua zzc = null;
    public static final zzaua zzd = null;
    public static final zzaua zze = null;
    private static final zzhbt zzf = null;
    private static final /* synthetic */ zzaua[] zzg = null;
    private final int zzh;

    static {
        zzaua r0 = new zzaua("FUNCTION_UNSPECIFIED", 0, 0);
        zza = r0;
        zzaua r1 = new zzaua("FUNCTION_METHOD_EXCHANGEIMPLEMENTATIONS", 1, 1);
        zzb = r1;
        zzaua r3 = new zzaua("FUNCTION_METHOD_SETIMPLEMENTATIONS", 2, 2);
        zzc = r3;
        zzaua r5 = new zzaua("FUNCTION_CLASS_ADDMETHOD", 3, 3);
        zzd = r5;
        zzaua r7 = new zzaua("FUNCTION_CLASS_REPLACEMETHOD", 4, 4);
        zze = r7;
        zzg = new zzaua[]{r0, r1, r3, r5, r7};
        zzf = new zzaty();
    }

    private zzaua(String r1, int r2, int r3) {
        super(r1, r2);
        this.zzh = r3;
    }

    public static zzaua[] values() {
        return (zzaua[]) zzg.clone();
    }

    public static zzaua zzb(int r1) {
        if (r1 == 0) goto L22;
        if (r1 == 1) goto L20;
        if (r1 == 2) goto L18;
        if (r1 == 3) goto L16;
        if (r1 == 4) goto L14;
        return null;
    L14:
        return zze;
    L16:
        return zzd;
    L18:
        return zzc;
    L20:
        return zzb;
    L22:
        return zza;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.zzh);
    }

    @Override // com.google.android.gms.internal.ads.zzhbs
    public final int zza() {
        return this.zzh;
    }
}
