package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
public final enum zzhgi extends Enum implements zzhbs {
    public static final zzhgi zza = null;
    public static final zzhgi zzb = null;
    public static final zzhgi zzc = null;
    public static final zzhgi zzd = null;
    private static final zzhbt zze = null;
    private static final /* synthetic */ zzhgi[] zzf = null;
    private final int zzg;

    static {
        zzhgi r0 = new zzhgi("UNKNOWN_USER_POPULATION", 0, 0);
        zza = r0;
        zzhgi r1 = new zzhgi("SAFE_BROWSING", 1, 1);
        zzb = r1;
        zzhgi r3 = new zzhgi("EXTENDED_REPORTING", 2, 2);
        zzc = r3;
        zzhgi r5 = new zzhgi("ENHANCED_PROTECTION", 3, 3);
        zzd = r5;
        zzf = new zzhgi[]{r0, r1, r3, r5};
        zze = new zzhgg();
    }

    private zzhgi(String r1, int r2, int r3) {
        super(r1, r2);
        this.zzg = r3;
    }

    public static zzhgi[] values() {
        return (zzhgi[]) zzf.clone();
    }

    public static zzhgi zzb(int r1) {
        if (r1 == 0) goto L18;
        if (r1 == 1) goto L16;
        if (r1 == 2) goto L14;
        if (r1 == 3) goto L12;
        return null;
    L12:
        return zzd;
    L14:
        return zzc;
    L16:
        return zzb;
    L18:
        return zza;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.zzg);
    }

    @Override // com.google.android.gms.internal.ads.zzhbs
    public final int zza() {
        return this.zzg;
    }
}
