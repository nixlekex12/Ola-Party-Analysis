package com.google.android.gms.internal.ads;

import com.huawei.hms.framework.network.grs.GrsBaseInfo;

/* JADX INFO: loaded from: classes3.dex */
public final enum zzhgc extends Enum implements zzhbs {
    public static final zzhgc zza = null;
    public static final zzhgc zzb = null;
    public static final zzhgc zzc = null;
    public static final zzhgc zzd = null;
    private static final zzhbt zze = null;
    private static final /* synthetic */ zzhgc[] zzf = null;
    private final int zzg;

    static {
        zzhgc r0 = new zzhgc(GrsBaseInfo.CountryCodeSource.UNKNOWN, 0, 0);
        zza = r0;
        zzhgc r1 = new zzhgc("UNAVAILABLE", 1, 1);
        zzb = r1;
        zzhgc r3 = new zzhgc("NOT_MANAGED", 2, 2);
        zzc = r3;
        zzhgc r5 = new zzhgc("ENTERPRISE_MANAGED", 3, 3);
        zzd = r5;
        zzf = new zzhgc[]{r0, r1, r3, r5};
        zze = new zzhga();
    }

    private zzhgc(String r1, int r2, int r3) {
        super(r1, r2);
        this.zzg = r3;
    }

    public static zzhgc[] values() {
        return (zzhgc[]) zzf.clone();
    }

    public static zzhgc zzb(int r1) {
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
