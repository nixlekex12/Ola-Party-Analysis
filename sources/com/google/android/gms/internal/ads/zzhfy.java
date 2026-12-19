package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
public final enum zzhfy extends Enum implements zzhbs {
    public static final zzhfy zza = null;
    public static final zzhfy zzb = null;
    private static final zzhbt zzc = null;
    private static final /* synthetic */ zzhfy[] zzd = null;
    private final int zze;

    static {
        zzhfy r0 = new zzhfy("SOURCE_UNSPECIFIED", 0, 0);
        zza = r0;
        zzhfy r1 = new zzhfy("CLIENT_GENERATION", 1, 1);
        zzb = r1;
        zzd = new zzhfy[]{r0, r1};
        zzc = new zzhfw();
    }

    private zzhfy(String r1, int r2, int r3) {
        super(r1, r2);
        this.zze = r3;
    }

    public static zzhfy[] values() {
        return (zzhfy[]) zzd.clone();
    }

    public static zzhfy zzb(int r1) {
        if (r1 == 0) goto L10;
        if (r1 == 1) goto L8;
        return null;
    L8:
        return zzb;
    L10:
        return zza;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.zze);
    }

    @Override // com.google.android.gms.internal.ads.zzhbs
    public final int zza() {
        return this.zze;
    }
}
