package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
public final enum zzgwj extends Enum implements zzhbs {
    public static final zzgwj zza = null;
    public static final zzgwj zzb = null;
    public static final zzgwj zzc = null;
    public static final zzgwj zzd = null;
    public static final zzgwj zze = null;
    private static final zzhbt zzf = null;
    private static final /* synthetic */ zzgwj[] zzg = null;
    private final int zzh;

    static {
        zzgwj r0 = new zzgwj("UNKNOWN_STATUS", 0, 0);
        zza = r0;
        zzgwj r1 = new zzgwj("ENABLED", 1, 1);
        zzb = r1;
        zzgwj r3 = new zzgwj("DISABLED", 2, 2);
        zzc = r3;
        zzgwj r5 = new zzgwj("DESTROYED", 3, 3);
        zzd = r5;
        zzgwj r7 = new zzgwj("UNRECOGNIZED", 4, -1);
        zze = r7;
        zzg = new zzgwj[]{r0, r1, r3, r5, r7};
        zzf = new zzgwi();
    }

    private zzgwj(String r1, int r2, int r3) {
        super(r1, r2);
        this.zzh = r3;
    }

    public static zzgwj[] values() {
        return (zzgwj[]) zzg.clone();
    }

    public static zzgwj zzb(int r1) {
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
        return Integer.toString(zza());
    }

    @Override // com.google.android.gms.internal.ads.zzhbs
    public final int zza() {
        if (this == zze) goto L7;
        return this.zzh;
    L7:
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
