package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
public final enum zzfna extends Enum implements zzhbs {
    public static final zzfna zza = null;
    public static final zzfna zzb = null;
    public static final zzfna zzc = null;
    public static final zzfna zzd = null;
    private static final zzhbt zze = null;
    private static final /* synthetic */ zzfna[] zzf = null;
    private final int zzg;

    static {
        zzfna r0 = new zzfna("OS_UNKNOWN", 0, 0);
        zza = r0;
        zzfna r1 = new zzfna("OS_ANDROID", 1, 1);
        zzb = r1;
        zzfna r3 = new zzfna("OS_IOS", 2, 2);
        zzc = r3;
        zzfna r5 = new zzfna("UNRECOGNIZED", 3, -1);
        zzd = r5;
        zzf = new zzfna[]{r0, r1, r3, r5};
        zze = new zzfmz();
    }

    private zzfna(String r1, int r2, int r3) {
        super(r1, r2);
        this.zzg = r3;
    }

    public static zzfna[] values() {
        return (zzfna[]) zzf.clone();
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(zza());
    }

    @Override // com.google.android.gms.internal.ads.zzhbs
    public final int zza() {
        if (this == zzd) goto L7;
        return this.zzg;
    L7:
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
