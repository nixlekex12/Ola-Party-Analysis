package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
public final enum zzauz extends Enum implements zzhbs {
    public static final zzauz zza = null;
    public static final zzauz zzb = null;
    public static final zzauz zzc = null;
    public static final zzauz zzd = null;
    public static final zzauz zze = null;
    public static final zzauz zzf = null;
    private static final zzhbt zzg = null;
    private static final /* synthetic */ zzauz[] zzh = null;
    private final int zzi;

    static {
        zzauz r0 = new zzauz("UNKNOWN_ENCRYPTION_METHOD", 0, 0);
        zza = r0;
        zzauz r1 = new zzauz("BITSLICER", 1, 1);
        zzb = r1;
        zzauz r3 = new zzauz("TINK_HYBRID", 2, 2);
        zzc = r3;
        zzauz r5 = new zzauz("UNENCRYPTED", 3, 3);
        zzd = r5;
        zzauz r7 = new zzauz("DG", 4, 4);
        zze = r7;
        zzauz r9 = new zzauz("DG_XTEA", 5, 5);
        zzf = r9;
        zzh = new zzauz[]{r0, r1, r3, r5, r7, r9};
        zzg = new zzaux();
    }

    private zzauz(String r1, int r2, int r3) {
        super(r1, r2);
        this.zzi = r3;
    }

    public static zzauz[] values() {
        return (zzauz[]) zzh.clone();
    }

    public static zzauz zzb(int r1) {
        if (r1 == 0) goto L26;
        if (r1 == 1) goto L24;
        if (r1 == 2) goto L22;
        if (r1 == 3) goto L20;
        if (r1 == 4) goto L18;
        if (r1 == 5) goto L16;
        return null;
    L16:
        return zzf;
    L18:
        return zze;
    L20:
        return zzd;
    L22:
        return zzc;
    L24:
        return zzb;
    L26:
        return zza;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.zzi);
    }

    @Override // com.google.android.gms.internal.ads.zzhbs
    public final int zza() {
        return this.zzi;
    }
}
