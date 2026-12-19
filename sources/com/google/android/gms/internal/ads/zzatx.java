package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
public final enum zzatx extends Enum implements zzhbs {
    public static final zzatx zza = null;
    public static final zzatx zzb = null;
    public static final zzatx zzc = null;
    public static final zzatx zzd = null;
    public static final zzatx zze = null;
    public static final zzatx zzf = null;
    public static final zzatx zzg = null;
    public static final zzatx zzh = null;
    public static final zzatx zzi = null;
    public static final zzatx zzj = null;
    private static final zzhbt zzk = null;
    private static final /* synthetic */ zzatx[] zzl = null;
    private final int zzm;

    static {
        zzatx r0 = new zzatx("DEVICE_IDENTIFIER_NO_ID", 0, 0);
        zza = r0;
        zzatx r1 = new zzatx("DEVICE_IDENTIFIER_APP_SPECIFIC_ID", 1, 1);
        zzb = r1;
        zzatx r3 = new zzatx("DEVICE_IDENTIFIER_GLOBAL_ID", 2, 2);
        zzc = r3;
        zzatx r5 = new zzatx("DEVICE_IDENTIFIER_ADVERTISER_ID", 3, 3);
        zzd = r5;
        zzatx r7 = new zzatx("DEVICE_IDENTIFIER_ADVERTISER_ID_UNHASHED", 4, 4);
        zze = r7;
        zzatx r9 = new zzatx("DEVICE_IDENTIFIER_ANDROID_AD_ID", 5, 5);
        zzf = r9;
        zzatx r11 = new zzatx("DEVICE_IDENTIFIER_GFIBER_ADVERTISING_ID", 6, 6);
        zzg = r11;
        zzatx r13 = new zzatx("DEVICE_IDENTIFIER_PER_APP_ID", 7, 7);
        zzh = r13;
        zzatx r15 = new zzatx("DEVICE_IDENTIFIER_PER_APP_ID_V2", 8, 8);
        zzi = r15;
        zzatx r14 = new zzatx("DEVICE_IDENTIFIER_CONNECTED_TV_IFA", 9, 9);
        zzj = r14;
        zzl = new zzatx[]{r0, r1, r3, r5, r7, r9, r11, r13, r15, r14};
        zzk = new zzatv();
    }

    private zzatx(String r1, int r2, int r3) {
        super(r1, r2);
        this.zzm = r3;
    }

    public static zzatx[] values() {
        return (zzatx[]) zzl.clone();
    }

    public static zzatx zzb(int r0) {
        switch(r0) {
            case 0: goto L24;
            case 1: goto L22;
            case 2: goto L20;
            case 3: goto L18;
            case 4: goto L16;
            case 5: goto L14;
            case 6: goto L12;
            case 7: goto L10;
            case 8: goto L8;
            case 9: goto L6;
            default: goto L3;
        };
    L3:
        return null;
    L6:
        return zzj;
    L8:
        return zzi;
    L10:
        return zzh;
    L12:
        return zzg;
    L14:
        return zzf;
    L16:
        return zze;
    L18:
        return zzd;
    L20:
        return zzc;
    L22:
        return zzb;
    L24:
        return zza;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.zzm);
    }

    @Override // com.google.android.gms.internal.ads.zzhbs
    public final int zza() {
        return this.zzm;
    }
}
