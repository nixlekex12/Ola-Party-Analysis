package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
public final enum zzgwg extends Enum implements zzhbs {
    public static final zzgwg zza = null;
    public static final zzgwg zzb = null;
    public static final zzgwg zzc = null;
    public static final zzgwg zzd = null;
    public static final zzgwg zze = null;
    public static final zzgwg zzf = null;
    private static final zzhbt zzg = null;
    private static final /* synthetic */ zzgwg[] zzh = null;
    private final int zzi;

    static {
        zzgwg r0 = new zzgwg("UNKNOWN_KEYMATERIAL", 0, 0);
        zza = r0;
        zzgwg r1 = new zzgwg("SYMMETRIC", 1, 1);
        zzb = r1;
        zzgwg r3 = new zzgwg("ASYMMETRIC_PRIVATE", 2, 2);
        zzc = r3;
        zzgwg r5 = new zzgwg("ASYMMETRIC_PUBLIC", 3, 3);
        zzd = r5;
        zzgwg r7 = new zzgwg("REMOTE", 4, 4);
        zze = r7;
        zzgwg r9 = new zzgwg("UNRECOGNIZED", 5, -1);
        zzf = r9;
        zzh = new zzgwg[]{r0, r1, r3, r5, r7, r9};
        zzg = new zzgwf();
    }

    private zzgwg(String r1, int r2, int r3) {
        super(r1, r2);
        this.zzi = r3;
    }

    public static zzgwg[] values() {
        return (zzgwg[]) zzh.clone();
    }

    public static zzgwg zzb(int r1) {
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
