package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
public final enum zzhiw extends Enum implements zzhbs {
    public static final zzhiw zza = null;

    @Deprecated
    public static final zzhiw zzb = null;
    public static final zzhiw zzc = null;
    public static final zzhiw zzd = null;

    @Deprecated
    public static final zzhiw zze = null;
    public static final zzhiw zzf = null;
    public static final zzhiw zzg = null;
    public static final zzhiw zzh = null;
    public static final zzhiw zzi = null;
    private static final zzhbt zzj = null;
    private static final /* synthetic */ zzhiw[] zzk = null;
    private final int zzl;

    static {
        zzhiw r0 = new zzhiw("SAFE_BROWSING_URL_API_TYPE_UNSPECIFIED", 0, 0);
        zza = r0;
        zzhiw r1 = new zzhiw("PVER3_NATIVE", 1, 1);
        zzb = r1;
        zzhiw r3 = new zzhiw("PVER4_NATIVE", 2, 2);
        zzc = r3;
        zzhiw r5 = new zzhiw("ANDROID_SAFETYNET", 3, 3);
        zzd = r5;
        zzhiw r7 = new zzhiw("FLYWHEEL", 4, 4);
        zze = r7;
        zzhiw r9 = new zzhiw("REAL_TIME", 5, 5);
        zzf = r9;
        zzhiw r11 = new zzhiw("PVER5_NATIVE_REAL_TIME", 6, 6);
        zzg = r11;
        zzhiw r13 = new zzhiw("ANDROID_SAFEBROWSING_REAL_TIME", 7, 7);
        zzh = r13;
        zzhiw r15 = new zzhiw("ANDROID_SAFEBROWSING", 8, 8);
        zzi = r15;
        zzk = new zzhiw[]{r0, r1, r3, r5, r7, r9, r11, r13, r15};
        zzj = new zzhiu();
    }

    private zzhiw(String r1, int r2, int r3) {
        super(r1, r2);
        this.zzl = r3;
    }

    public static zzhiw[] values() {
        return (zzhiw[]) zzk.clone();
    }

    public static zzhiw zzb(int r0) {
        switch(r0) {
            case 0: goto L22;
            case 1: goto L20;
            case 2: goto L18;
            case 3: goto L16;
            case 4: goto L14;
            case 5: goto L12;
            case 6: goto L10;
            case 7: goto L8;
            case 8: goto L6;
            default: goto L3;
        };
    L3:
        return null;
    L6:
        return zzi;
    L8:
        return zzh;
    L10:
        return zzg;
    L12:
        return zzf;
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
        return Integer.toString(this.zzl);
    }

    @Override // com.google.android.gms.internal.ads.zzhbs
    public final int zza() {
        return this.zzl;
    }
}
