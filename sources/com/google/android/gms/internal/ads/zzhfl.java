package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
public final enum zzhfl extends Enum implements zzhbs {
    public static final zzhfl zza = null;
    public static final zzhfl zzb = null;
    public static final zzhfl zzc = null;
    public static final zzhfl zzd = null;
    public static final zzhfl zze = null;
    public static final zzhfl zzf = null;
    public static final zzhfl zzg = null;
    public static final zzhfl zzh = null;
    public static final zzhfl zzi = null;
    public static final zzhfl zzj = null;
    public static final zzhfl zzk = null;
    public static final zzhfl zzl = null;
    public static final zzhfl zzm = null;
    public static final zzhfl zzn = null;
    public static final zzhfl zzo = null;
    private static final zzhbt zzp = null;
    private static final /* synthetic */ zzhfl[] zzq = null;
    private final int zzr;

    static {
        zzhfl r0 = new zzhfl("USER_POPULATION_UNSPECIFIED", 0, 0);
        zza = r0;
        zzhfl r1 = new zzhfl("CARTER_SB_CHROME_INTERSTITIAL", 1, 1);
        zzb = r1;
        zzhfl r3 = new zzhfl("GMAIL_PHISHY_JOURNEY", 2, 2);
        zzc = r3;
        zzhfl r5 = new zzhfl("DOWNLOAD_RELATED_POPULATION_MIN", 3, 1000);
        zzd = r5;
        zzhfl r7 = new zzhfl("RISKY_DOWNLOADER", 4, 1001);
        zze = r7;
        zzhfl r9 = new zzhfl("INFREQUENT_DOWNLOADER", 5, 1002);
        zzf = r9;
        zzhfl r11 = new zzhfl("REGULAR_DOWNLOADER", 6, 1003);
        zzg = r11;
        zzhfl r13 = new zzhfl("BOTLIKE_DOWNLOADER", 7, 1004);
        zzh = r13;
        zzhfl r12 = new zzhfl("DOCUMENT_DOWNLOADER", 8, 1005);
        zzi = r12;
        zzhfl r10 = new zzhfl("HIGHLY_TECHNICAL_DOWNLOADER", 9, 1006);
        zzj = r10;
        zzhfl r8 = new zzhfl("LOW_DOWNLOAD_WARNING_CLICK_THROUGH_RATE", 10, 1007);
        zzk = r8;
        zzhfl r6 = new zzhfl("HIGH_DOWNLOAD_WARNING_CLICK_THROUGH_RATE", 11, 1008);
        zzl = r6;
        zzhfl r4 = new zzhfl("SPAM_PING_SENDER", 12, 1009);
        zzm = r4;
        zzhfl r2 = new zzhfl("RFA_TRUSTED", 13, 1010);
        zzn = r2;
        zzhfl r14 = new zzhfl("DOWNLOAD_RELATED_POPULATION_MAX", 14, 1999);
        zzo = r14;
        zzq = new zzhfl[]{r0, r1, r3, r5, r7, r9, r11, r13, r12, r10, r8, r6, r4, r2, r14};
        zzp = new zzhfj();
    }

    private zzhfl(String r1, int r2, int r3) {
        super(r1, r2);
        this.zzr = r3;
    }

    public static zzhfl[] values() {
        return (zzhfl[]) zzq.clone();
    }

    public static zzhbu zzb() {
        return zzhfk.zza;
    }

    public static zzhfl zzc(int r1) {
        if (r1 == 0) goto L41;
        if (r1 == 1) goto L39;
        if (r1 == 2) goto L37;
        if (r1 == 1999) goto L35;
        switch(r1) {
            case 1000: goto L33;
            case 1001: goto L31;
            case 1002: goto L29;
            case 1003: goto L27;
            case 1004: goto L25;
            case 1005: goto L23;
            case 1006: goto L21;
            case 1007: goto L19;
            case 1008: goto L17;
            case 1009: goto L15;
            case 1010: goto L13;
            default: goto L10;
        };
    L10:
        return null;
    L13:
        return zzn;
    L15:
        return zzm;
    L17:
        return zzl;
    L19:
        return zzk;
    L21:
        return zzj;
    L23:
        return zzi;
    L25:
        return zzh;
    L27:
        return zzg;
    L29:
        return zzf;
    L31:
        return zze;
    L33:
        return zzd;
    L35:
        return zzo;
    L37:
        return zzc;
    L39:
        return zzb;
    L41:
        return zza;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.zzr);
    }

    @Override // com.google.android.gms.internal.ads.zzhbs
    public final int zza() {
        return this.zzr;
    }
}
