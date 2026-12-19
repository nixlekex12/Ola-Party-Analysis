package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
public final enum zzavf extends Enum implements zzhbs {
    public static final zzavf zza = null;
    public static final zzavf zzb = null;
    public static final zzavf zzc = null;
    public static final zzavf zzd = null;
    private static final zzhbt zze = null;
    private static final /* synthetic */ zzavf[] zzf = null;
    private final int zzg;

    static {
        zzavf r0 = new zzavf("UNKNOWN_PROTO", 0, 0);
        zza = r0;
        zzavf r1 = new zzavf("AFMA_SIGNALS", 1, 1);
        zzb = r1;
        zzavf r3 = new zzavf("UNITY_SIGNALS", 2, 2);
        zzc = r3;
        zzavf r5 = new zzavf("PARTNER_SIGNALS", 3, 3);
        zzd = r5;
        zzf = new zzavf[]{r0, r1, r3, r5};
        zze = new zzavd();
    }

    private zzavf(String r1, int r2, int r3) {
        super(r1, r2);
        this.zzg = r3;
    }

    public static zzavf[] values() {
        return (zzavf[]) zzf.clone();
    }

    public static zzavf zzb(int r1) {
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
        return Integer.toString(this.zzg);
    }

    @Override // com.google.android.gms.internal.ads.zzhbs
    public final int zza() {
        return this.zzg;
    }
}
