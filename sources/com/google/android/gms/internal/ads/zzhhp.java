package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
public final enum zzhhp extends Enum implements zzhbs {
    public static final zzhhp zza = null;
    public static final zzhhp zzb = null;
    public static final zzhhp zzc = null;
    public static final zzhhp zzd = null;
    public static final zzhhp zze = null;
    private static final zzhbt zzf = null;
    private static final /* synthetic */ zzhhp[] zzg = null;
    private final int zzh;

    static {
        zzhhp r0 = new zzhhp("SAFE_OR_OTHER", 0, 0);
        zza = r0;
        zzhhp r1 = new zzhhp("MALWARE", 1, 1);
        zzb = r1;
        zzhhp r3 = new zzhhp("PHISHING", 2, 2);
        zzc = r3;
        zzhhp r5 = new zzhhp("UNWANTED", 3, 3);
        zzd = r5;
        zzhhp r7 = new zzhhp("BILLING", 4, 4);
        zze = r7;
        zzg = new zzhhp[]{r0, r1, r3, r5, r7};
        zzf = new zzhhn();
    }

    private zzhhp(String r1, int r2, int r3) {
        super(r1, r2);
        this.zzh = r3;
    }

    public static zzhhp[] values() {
        return (zzhhp[]) zzg.clone();
    }

    public static zzhhp zzb(int r1) {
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
