package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
public final enum zzhju extends Enum implements zzhbs {
    public static final zzhju zza = null;
    public static final zzhju zzb = null;
    public static final zzhju zzc = null;
    public static final zzhju zzd = null;
    public static final zzhju zze = null;
    public static final zzhju zzf = null;
    public static final zzhju zzg = null;
    private static final zzhbt zzh = null;
    private static final /* synthetic */ zzhju[] zzi = null;
    private final int zzj;

    static {
        zzhju r0 = new zzhju("EVENT_URL", 0, 1);
        zza = r0;
        zzhju r1 = new zzhju("LANDING_PAGE", 1, 2);
        zzb = r1;
        zzhju r4 = new zzhju("LANDING_REFERRER", 2, 3);
        zzc = r4;
        zzhju r6 = new zzhju("CLIENT_REDIRECT", 3, 4);
        zzd = r6;
        zzhju r8 = new zzhju("SERVER_REDIRECT", 4, 5);
        zze = r8;
        zzhju r10 = new zzhju("RECENT_NAVIGATION", 5, 6);
        zzf = r10;
        zzhju r12 = new zzhju("REFERRER", 6, 7);
        zzg = r12;
        zzi = new zzhju[]{r0, r1, r4, r6, r8, r10, r12};
        zzh = new zzhjs();
    }

    private zzhju(String r1, int r2, int r3) {
        super(r1, r2);
        this.zzj = r3;
    }

    public static zzhju[] values() {
        return (zzhju[]) zzi.clone();
    }

    public static zzhju zzb(int r0) {
        switch(r0) {
            case 1: goto L18;
            case 2: goto L16;
            case 3: goto L14;
            case 4: goto L12;
            case 5: goto L10;
            case 6: goto L8;
            case 7: goto L6;
            default: goto L3;
        };
    L3:
        return null;
    L6:
        return zzg;
    L8:
        return zzf;
    L10:
        return zze;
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
        return Integer.toString(this.zzj);
    }

    @Override // com.google.android.gms.internal.ads.zzhbs
    public final int zza() {
        return this.zzj;
    }
}
