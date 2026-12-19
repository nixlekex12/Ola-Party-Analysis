package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
public final enum zzfmw extends Enum implements zzhbs {
    public static final zzfmw zza = null;
    public static final zzfmw zzb = null;
    public static final zzfmw zzc = null;
    public static final zzfmw zzd = null;
    public static final zzfmw zze = null;
    public static final zzfmw zzf = null;
    public static final zzfmw zzg = null;
    public static final zzfmw zzh = null;
    private static final zzhbt zzi = null;
    private static final /* synthetic */ zzfmw[] zzj = null;
    private final int zzk;

    static {
        zzfmw r0 = new zzfmw("FORMAT_UNKNOWN", 0, 0);
        zza = r0;
        zzfmw r1 = new zzfmw("FORMAT_BANNER", 1, 1);
        zzb = r1;
        zzfmw r3 = new zzfmw("FORMAT_INTERSTITIAL", 2, 2);
        zzc = r3;
        zzfmw r5 = new zzfmw("FORMAT_REWARDED", 3, 3);
        zzd = r5;
        zzfmw r7 = new zzfmw("FORMAT_REWARDED_INTERSTITIAL", 4, 4);
        zze = r7;
        zzfmw r9 = new zzfmw("FORMAT_APP_OPEN", 5, 5);
        zzf = r9;
        zzfmw r11 = new zzfmw("FORMAT_NATIVE", 6, 6);
        zzg = r11;
        zzfmw r13 = new zzfmw("UNRECOGNIZED", 7, -1);
        zzh = r13;
        zzj = new zzfmw[]{r0, r1, r3, r5, r7, r9, r11, r13};
        zzi = new zzfmv();
    }

    private zzfmw(String r1, int r2, int r3) {
        super(r1, r2);
        this.zzk = r3;
    }

    public static zzfmw[] values() {
        return (zzfmw[]) zzj.clone();
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(zza());
    }

    @Override // com.google.android.gms.internal.ads.zzhbs
    public final int zza() {
        if (this == zzh) goto L7;
        return this.zzk;
    L7:
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
