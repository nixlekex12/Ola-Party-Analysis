package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
public final enum zzfmy extends Enum implements zzhbs {
    public static final zzfmy zza = null;
    public static final zzfmy zzb = null;
    public static final zzfmy zzc = null;
    public static final zzfmy zzd = null;
    private static final zzhbt zze = null;
    private static final /* synthetic */ zzfmy[] zzf = null;
    private final int zzg;

    static {
        zzfmy r0 = new zzfmy("ORIENTATION_UNKNOWN", 0, 0);
        zza = r0;
        zzfmy r1 = new zzfmy("ORIENTATION_PORTRAIT", 1, 1);
        zzb = r1;
        zzfmy r3 = new zzfmy("ORIENTATION_LANDSCAPE", 2, 2);
        zzc = r3;
        zzfmy r5 = new zzfmy("UNRECOGNIZED", 3, -1);
        zzd = r5;
        zzf = new zzfmy[]{r0, r1, r3, r5};
        zze = new zzfmx();
    }

    private zzfmy(String r1, int r2, int r3) {
        super(r1, r2);
        this.zzg = r3;
    }

    public static zzfmy[] values() {
        return (zzfmy[]) zzf.clone();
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
