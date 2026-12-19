package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
public final enum zzhhw extends Enum implements zzhbs {
    public static final zzhhw zza = null;
    public static final zzhhw zzb = null;
    public static final zzhhw zzc = null;
    public static final zzhhw zzd = null;
    public static final zzhhw zze = null;
    public static final zzhhw zzf = null;
    public static final zzhhw zzg = null;
    public static final zzhhw zzh = null;
    public static final zzhhw zzi = null;
    public static final zzhhw zzj = null;
    public static final zzhhw zzk = null;
    public static final zzhhw zzl = null;
    public static final zzhhw zzm = null;
    public static final zzhhw zzn = null;
    public static final zzhhw zzo = null;
    public static final zzhhw zzp = null;
    private static final zzhbt zzq = null;
    private static final /* synthetic */ zzhhw[] zzr = null;
    private final int zzs;

    static {
        zzhhw r0 = new zzhhw("UNSPECIFIED", 0, 0);
        zza = r0;
        zzhhw r1 = new zzhhw("CMD_DONT_PROCEED", 1, 1);
        zzb = r1;
        zzhhw r3 = new zzhhw("CMD_PROCEED", 2, 2);
        zzc = r3;
        zzhhw r5 = new zzhhw("CMD_SHOW_MORE_SECTION", 3, 3);
        zzd = r5;
        zzhhw r7 = new zzhhw("CMD_OPEN_HELP_CENTER", 4, 4);
        zze = r7;
        zzhhw r9 = new zzhhw("CMD_OPEN_DIAGNOSTIC", 5, 5);
        zzf = r9;
        zzhhw r11 = new zzhhw("CMD_RELOAD", 6, 6);
        zzg = r11;
        zzhhw r13 = new zzhhw("CMD_OPEN_DATE_SETTINGS", 7, 7);
        zzh = r13;
        zzhhw r15 = new zzhhw("CMD_OPEN_LOGIN", 8, 8);
        zzi = r15;
        zzhhw r14 = new zzhhw("CMD_DO_REPORT", 9, 9);
        zzj = r14;
        zzhhw r12 = new zzhhw("CMD_DONT_REPORT", 10, 10);
        zzk = r12;
        zzhhw r10 = new zzhhw("CMD_OPEN_REPORTING_PRIVACY", 11, 11);
        zzl = r10;
        zzhhw r8 = new zzhhw("CMD_OPEN_WHITEPAPER", 12, 12);
        zzm = r8;
        zzhhw r6 = new zzhhw("CMD_REPORT_PHISHING_ERROR", 13, 13);
        zzn = r6;
        zzhhw r4 = new zzhhw("CMD_OPEN_ENHANCED_PROTECTION_SETTINGS", 14, 14);
        zzo = r4;
        zzhhw r2 = new zzhhw("CMD_CLOSE_INTERSTITIAL_WITHOUT_UI", 15, 15);
        zzp = r2;
        zzr = new zzhhw[]{r0, r1, r3, r5, r7, r9, r11, r13, r15, r14, r12, r10, r8, r6, r4, r2};
        zzq = new zzhhu();
    }

    private zzhhw(String r1, int r2, int r3) {
        super(r1, r2);
        this.zzs = r3;
    }

    public static zzhhw[] values() {
        return (zzhhw[]) zzr.clone();
    }

    public static zzhhw zzb(int r0) {
        switch(r0) {
            case 0: goto L36;
            case 1: goto L34;
            case 2: goto L32;
            case 3: goto L30;
            case 4: goto L28;
            case 5: goto L26;
            case 6: goto L24;
            case 7: goto L22;
            case 8: goto L20;
            case 9: goto L18;
            case 10: goto L16;
            case 11: goto L14;
            case 12: goto L12;
            case 13: goto L10;
            case 14: goto L8;
            case 15: goto L6;
            default: goto L3;
        };
    L3:
        return null;
    L6:
        return zzp;
    L8:
        return zzo;
    L10:
        return zzn;
    L12:
        return zzm;
    L14:
        return zzl;
    L16:
        return zzk;
    L18:
        return zzj;
    L20:
        return zzi;
    L22:
        return zzh;
    L24:
        return zzg;
    L26:
        return zzf;
    L28:
        return zze;
    L30:
        return zzd;
    L32:
        return zzc;
    L34:
        return zzb;
    L36:
        return zza;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.zzs);
    }

    @Override // com.google.android.gms.internal.ads.zzhbs
    public final int zza() {
        return this.zzs;
    }
}
