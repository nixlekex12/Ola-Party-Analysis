package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
public final enum zzhha extends Enum implements zzhbs {
    public static final zzhha zza = null;
    public static final zzhha zzb = null;
    public static final zzhha zzc = null;
    public static final zzhha zzd = null;
    public static final zzhha zze = null;
    public static final zzhha zzf = null;
    private static final zzhbt zzg = null;
    private static final /* synthetic */ zzhha[] zzh = null;
    private final int zzi;

    static {
        zzhha r0 = new zzhha("SURFACE_UNSPECIFIED", 0, 0);
        zza = r0;
        zzhha r1 = new zzhha("BUBBLE_MAINPAGE", 1, 1);
        zzb = r1;
        zzhha r3 = new zzhha("BUBBLE_SUBPAGE", 2, 2);
        zzc = r3;
        zzhha r5 = new zzhha("DOWNLOADS_PAGE", 3, 3);
        zzd = r5;
        zzhha r7 = new zzhha("DOWNLOAD_PROMPT", 4, 4);
        zze = r7;
        zzhha r9 = new zzhha("DOWNLOAD_NOTIFICATION", 5, 5);
        zzf = r9;
        zzh = new zzhha[]{r0, r1, r3, r5, r7, r9};
        zzg = new zzhgy();
    }

    private zzhha(String r1, int r2, int r3) {
        super(r1, r2);
        this.zzi = r3;
    }

    public static zzhha[] values() {
        return (zzhha[]) zzh.clone();
    }

    public static zzhha zzb(int r1) {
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
