package com.google.android.gms.internal.ads;

import com.huawei.hms.framework.network.grs.GrsBaseInfo;

/* JADX INFO: loaded from: classes3.dex */
public final enum zzatc extends Enum implements zzhbs {
    public static final zzatc zza = null;
    public static final zzatc zzb = null;
    public static final zzatc zzc = null;
    private static final zzhbt zzd = null;
    private static final /* synthetic */ zzatc[] zze = null;
    private final int zzf;

    static {
        zzatc r0 = new zzatc(GrsBaseInfo.CountryCodeSource.UNKNOWN, 0, 0);
        zza = r0;
        zzatc r1 = new zzatc("ENABLED", 1, 1);
        zzb = r1;
        zzatc r3 = new zzatc("DISABLED", 2, 2);
        zzc = r3;
        zze = new zzatc[]{r0, r1, r3};
        zzd = new zzata();
    }

    private zzatc(String r1, int r2, int r3) {
        super(r1, r2);
        this.zzf = r3;
    }

    public static zzatc[] values() {
        return (zzatc[]) zze.clone();
    }

    public static zzatc zzb(int r1) {
        if (r1 == 0) goto L14;
        if (r1 == 1) goto L12;
        if (r1 == 2) goto L10;
        return null;
    L10:
        return zzc;
    L12:
        return zzb;
    L14:
        return zza;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.zzf);
    }

    @Override // com.google.android.gms.internal.ads.zzhbs
    public final int zza() {
        return this.zzf;
    }
}
