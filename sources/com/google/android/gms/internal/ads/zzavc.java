package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
public final enum zzavc extends Enum implements zzhbs {
    public static final zzavc zza = null;
    public static final zzavc zzb = null;
    public static final zzavc zzc = null;
    public static final zzavc zzd = null;
    private static final zzhbt zze = null;
    private static final /* synthetic */ zzavc[] zzf = null;
    private final int zzg;

    static {
        zzavc r0 = new zzavc("ENUM_FALSE", 0, 0);
        zza = r0;
        zzavc r1 = new zzavc("ENUM_TRUE", 1, 1);
        zzb = r1;
        zzavc r3 = new zzavc("ENUM_FAILURE", 2, 2);
        zzc = r3;
        zzavc r5 = new zzavc("ENUM_UNKNOWN", 3, 1000);
        zzd = r5;
        zzf = new zzavc[]{r0, r1, r3, r5};
        zze = new zzava();
    }

    private zzavc(String r1, int r2, int r3) {
        super(r1, r2);
        this.zzg = r3;
    }

    public static zzavc[] values() {
        return (zzavc[]) zzf.clone();
    }

    public static zzavc zzb(int r1) {
        if (r1 == 0) goto L18;
        if (r1 == 1) goto L16;
        if (r1 == 2) goto L14;
        if (r1 == 1000) goto L12;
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
