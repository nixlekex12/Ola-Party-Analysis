package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
public final enum zzhip extends Enum implements zzhbs {
    public static final zzhip zza = null;
    public static final zzhip zzb = null;
    public static final zzhip zzc = null;
    public static final zzhip zzd = null;
    private static final zzhbt zze = null;
    private static final /* synthetic */ zzhip[] zzf = null;
    private final int zzg;

    static {
        zzhip r0 = new zzhip("AD_RESOURCE_UNKNOWN", 0, 0);
        zza = r0;
        zzhip r1 = new zzhip("AD_RESOURCE_CREATIVE", 1, 1);
        zzb = r1;
        zzhip r3 = new zzhip("AD_RESOURCE_POST_CLICK", 2, 2);
        zzc = r3;
        zzhip r5 = new zzhip("AD_RESOURCE_AUTO_CLICK_DESTINATION", 3, 3);
        zzd = r5;
        zzf = new zzhip[]{r0, r1, r3, r5};
        zze = new zzhin();
    }

    private zzhip(String r1, int r2, int r3) {
        super(r1, r2);
        this.zzg = r3;
    }

    public static zzhip[] values() {
        return (zzhip[]) zzf.clone();
    }

    public static zzhip zzb(int r1) {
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
