package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
public final enum zzfne extends Enum implements zzhbs {
    public static final zzfne zza = null;
    public static final zzfne zzb = null;
    private static final zzhbt zzc = null;
    private static final /* synthetic */ zzfne[] zzd = null;
    private final int zze;

    static {
        zzfne r0 = new zzfne("TAG_UNKNOWN", 0, 0);
        zza = r0;
        zzfne r1 = new zzfne("UNRECOGNIZED", 1, -1);
        zzb = r1;
        zzd = new zzfne[]{r0, r1};
        zzc = new zzfnd();
    }

    private zzfne(String r1, int r2, int r3) {
        super(r1, r2);
        this.zze = r3;
    }

    public static zzfne[] values() {
        return (zzfne[]) zzd.clone();
    }

    public static zzfne zzb(int r0) {
        if (r0 == 0) goto L6;
        return null;
    L6:
        return zza;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(zza());
    }

    @Override // com.google.android.gms.internal.ads.zzhbs
    public final int zza() {
        if (this == zzb) goto L7;
        return this.zze;
    L7:
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
