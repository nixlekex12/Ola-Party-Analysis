package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
public final enum zzfnc extends Enum implements zzhbs {
    public static final zzfnc zza = null;
    public static final zzfnc zzb = null;
    public static final zzfnc zzc = null;
    public static final zzfnc zzd = null;
    public static final zzfnc zze = null;
    public static final zzfnc zzf = null;
    public static final zzfnc zzg = null;
    public static final zzfnc zzh = null;
    public static final zzfnc zzi = null;
    public static final zzfnc zzj = null;
    public static final zzfnc zzk = null;
    private static final zzhbt zzl = null;
    private static final /* synthetic */ zzfnc[] zzm = null;
    private final int zzn;

    static {
        zzfnc r0 = new zzfnc("SCAR_REQUEST_TYPE_ADMOB", 0, 0);
        zza = r0;
        zzfnc r1 = new zzfnc("SCAR_REQUEST_TYPE_UNSPECIFIED", 1, -1);
        zzb = r1;
        zzfnc r3 = new zzfnc("SCAR_REQUEST_TYPE_INBOUND_MEDIATION", 2, 1);
        zzc = r3;
        zzfnc r6 = new zzfnc("SCAR_REQUEST_TYPE_GBID", 3, 2);
        zzd = r6;
        zzfnc r8 = new zzfnc("SCAR_REQUEST_TYPE_GOLDENEYE", 4, 3);
        zze = r8;
        zzfnc r10 = new zzfnc("SCAR_REQUEST_TYPE_YAVIN", 5, 4);
        zzf = r10;
        zzfnc r12 = new zzfnc("SCAR_REQUEST_TYPE_UNITY", 6, 5);
        zzg = r12;
        zzfnc r14 = new zzfnc("SCAR_REQUEST_TYPE_PAW", 7, 6);
        zzh = r14;
        zzfnc r13 = new zzfnc("SCAR_REQUEST_TYPE_GUILDER", 8, 7);
        zzi = r13;
        zzfnc r15 = new zzfnc("SCAR_REQUEST_TYPE_GAM_S2S", 9, 8);
        zzj = r15;
        zzfnc r11 = new zzfnc("UNRECOGNIZED", 10, -1);
        zzk = r11;
        zzm = new zzfnc[]{r0, r1, r3, r6, r8, r10, r12, r14, r13, r15, r11};
        zzl = new zzfnb();
    }

    private zzfnc(String r1, int r2, int r3) {
        super(r1, r2);
        this.zzn = r3;
    }

    public static zzfnc[] values() {
        return (zzfnc[]) zzm.clone();
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(zza());
    }

    @Override // com.google.android.gms.internal.ads.zzhbs
    public final int zza() {
        if (this == zzk) goto L7;
        return this.zzn;
    L7:
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
