package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
public final enum zzatl extends Enum implements zzhbs {
    public static final zzatl zza = null;
    public static final zzatl zzb = null;
    public static final zzatl zzc = null;
    public static final zzatl zzd = null;
    public static final zzatl zze = null;
    private static final zzhbt zzf = null;
    private static final /* synthetic */ zzatl[] zzg = null;
    private final int zzh;

    static {
        zzatl r0 = new zzatl("ENUM_SIGNAL_SOURCE_UNKNOWN", 0, 0);
        zza = r0;
        zzatl r1 = new zzatl("ENUM_SIGNAL_SOURCE_DISABLE", 1, 1);
        zzb = r1;
        zzatl r3 = new zzatl("ENUM_SIGNAL_SOURCE_ADSHIELD", 2, 2);
        zzc = r3;
        zzatl r5 = new zzatl("ENUM_SIGNAL_SOURCE_GASS", 3, 3);
        zzd = r5;
        zzatl r7 = new zzatl("ENUM_SIGNAL_SOURCE_CALLER_PROVIDED", 4, 4);
        zze = r7;
        zzg = new zzatl[]{r0, r1, r3, r5, r7};
        zzf = new zzatj();
    }

    private zzatl(String r1, int r2, int r3) {
        super(r1, r2);
        this.zzh = r3;
    }

    public static zzatl[] values() {
        return (zzatl[]) zzg.clone();
    }

    public static zzatl zzb(int r1) {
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
        return Integer.toString(this.zzh);
    }

    @Override // com.google.android.gms.internal.ads.zzhbs
    public final int zza() {
        return this.zzh;
    }
}
