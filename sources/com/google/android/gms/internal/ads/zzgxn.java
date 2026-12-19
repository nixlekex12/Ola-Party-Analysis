package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
public final enum zzgxn extends Enum implements zzhbs {
    public static final zzgxn zza = null;
    public static final zzgxn zzb = null;
    public static final zzgxn zzc = null;
    public static final zzgxn zzd = null;
    public static final zzgxn zze = null;
    public static final zzgxn zzf = null;
    private static final zzhbt zzg = null;
    private static final /* synthetic */ zzgxn[] zzh = null;
    private final int zzi;

    static {
        zzgxn r0 = new zzgxn("UNKNOWN_PREFIX", 0, 0);
        zza = r0;
        zzgxn r1 = new zzgxn("TINK", 1, 1);
        zzb = r1;
        zzgxn r3 = new zzgxn("LEGACY", 2, 2);
        zzc = r3;
        zzgxn r5 = new zzgxn("RAW", 3, 3);
        zzd = r5;
        zzgxn r7 = new zzgxn("CRUNCHY", 4, 4);
        zze = r7;
        zzgxn r9 = new zzgxn("UNRECOGNIZED", 5, -1);
        zzf = r9;
        zzh = new zzgxn[]{r0, r1, r3, r5, r7, r9};
        zzg = new zzgxm();
    }

    private zzgxn(String r1, int r2, int r3) {
        super(r1, r2);
        this.zzi = r3;
    }

    public static zzgxn[] values() {
        return (zzgxn[]) zzh.clone();
    }

    public static zzgxn zzb(int r1) {
        if (r1 == 0) goto L22;
        if (r1 == 1) goto L20;
        if (r1 == 2) goto L18;
        if (r1 == 3) goto L16;
        if (r1 == 4) goto L14;
        return null;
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
        return Integer.toString(zza());
    }

    @Override // com.google.android.gms.internal.ads.zzhbs
    public final int zza() {
        if (this == zzf) goto L7;
        return this.zzi;
    L7:
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
