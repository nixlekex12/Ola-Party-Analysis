package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
public final enum zzhid extends Enum implements zzhbs {
    public static final zzhid zza = null;
    public static final zzhid zzb = null;
    public static final zzhid zzc = null;
    public static final zzhid zzd = null;
    private static final zzhbt zze = null;
    private static final /* synthetic */ zzhid[] zzf = null;
    private final int zzg;

    static {
        zzhid r0 = new zzhid("UNSPECIFIED", 0, 0);
        zza = r0;
        zzhid r1 = new zzhid("PHISHY_CLICK_EVENT", 1, 1);
        zzb = r1;
        zzhid r3 = new zzhid("PHISHY_KEY_EVENT", 2, 2);
        zzc = r3;
        zzhid r5 = new zzhid("PHISHY_PASTE_EVENT", 3, 3);
        zzd = r5;
        zzf = new zzhid[]{r0, r1, r3, r5};
        zze = new zzhib();
    }

    private zzhid(String r1, int r2, int r3) {
        super(r1, r2);
        this.zzg = r3;
    }

    public static zzhid[] values() {
        return (zzhid[]) zzf.clone();
    }

    public static zzhid zzb(int r1) {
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
