package com.google.android.gms.internal.ads;

import com.huawei.hms.framework.network.grs.GrsBaseInfo;

/* JADX INFO: loaded from: classes3.dex */
public final enum zzhim extends Enum implements zzhbs {
    public static final zzhim zzA = null;
    private static final zzhbt zzB = null;
    private static final /* synthetic */ zzhim[] zzC = null;
    public static final zzhim zza = null;
    public static final zzhim zzb = null;
    public static final zzhim zzc = null;
    public static final zzhim zzd = null;
    public static final zzhim zze = null;

    @Deprecated
    public static final zzhim zzf = null;
    public static final zzhim zzg = null;
    public static final zzhim zzh = null;
    public static final zzhim zzi = null;
    public static final zzhim zzj = null;
    public static final zzhim zzk = null;
    public static final zzhim zzl = null;
    public static final zzhim zzm = null;
    public static final zzhim zzn = null;
    public static final zzhim zzo = null;
    public static final zzhim zzp = null;
    public static final zzhim zzq = null;
    public static final zzhim zzr = null;
    public static final zzhim zzs = null;
    public static final zzhim zzt = null;
    public static final zzhim zzu = null;

    @Deprecated
    public static final zzhim zzv = null;
    public static final zzhim zzw = null;
    public static final zzhim zzx = null;
    public static final zzhim zzy = null;
    public static final zzhim zzz = null;
    private final int zzD;

    static {
        zzhim r0 = new zzhim(GrsBaseInfo.CountryCodeSource.UNKNOWN, 0, 0);
        zza = r0;
        zzhim r1 = new zzhim("URL_PHISHING", 1, 1);
        zzb = r1;
        zzhim r3 = new zzhim("URL_MALWARE", 2, 2);
        zzc = r3;
        zzhim r5 = new zzhim("URL_UNWANTED", 3, 3);
        zzd = r5;
        zzhim r7 = new zzhim("CLIENT_SIDE_PHISHING_URL", 4, 4);
        zze = r7;
        zzhim r9 = new zzhim("CLIENT_SIDE_MALWARE_URL", 5, 5);
        zzf = r9;
        zzhim r11 = new zzhim("DANGEROUS_DOWNLOAD_RECOVERY", 6, 6);
        zzg = r11;
        zzhim r13 = new zzhim("DANGEROUS_DOWNLOAD_WARNING", 7, 7);
        zzh = r13;
        zzhim r15 = new zzhim("OCTAGON_AD", 8, 8);
        zzi = r15;
        zzhim r14 = new zzhim("OCTAGON_AD_SB_MATCH", 9, 9);
        zzj = r14;
        zzhim r12 = new zzhim("DANGEROUS_DOWNLOAD_BY_API", 10, 10);
        zzk = r12;
        zzhim r10 = new zzhim("OCTAGON_IOS_AD", 11, 11);
        zzl = r10;
        zzhim r8 = new zzhim("PASSWORD_PROTECTION_PHISHING_URL", 12, 12);
        zzm = r8;
        zzhim r6 = new zzhim("DANGEROUS_DOWNLOAD_OPENED", 13, 13);
        zzn = r6;
        zzhim r4 = new zzhim("AD_SAMPLE", 14, 14);
        zzo = r4;
        zzhim r2 = new zzhim("URL_SUSPICIOUS", 15, 15);
        zzp = r2;
        zzhim r16 = new zzhim("BILLING", 16, 16);
        zzq = r16;
        zzhim r17 = new zzhim("APK_DOWNLOAD", 17, 17);
        zzr = r17;
        zzhim r18 = new zzhim("BLOCKED_AD_DRIVE_BY_DOWNLOAD", 18, 18);
        zzs = r18;
        zzhim r19 = new zzhim("BLOCKED_AD_REDIRECT", 19, 19);
        zzt = r19;
        zzhim r20 = new zzhim("BLOCKED_AD_POPUP", 20, 20);
        zzu = r20;
        zzhim r21 = new zzhim("HASH_PREFIX_REAL_TIME_EXPERIMENT", 21, 21);
        zzv = r21;
        zzhim r22 = new zzhim("PHISHY_SITE_INTERACTIONS", 22, 22);
        zzw = r22;
        zzhim r23 = new zzhim("WARNING_SHOWN", 23, 23);
        zzx = r23;
        zzhim r24 = new zzhim("NOTIFICATION_PERMISSION_ACCEPTED", 24, 24);
        zzy = r24;
        zzhim r25 = new zzhim("DANGEROUS_DOWNLOAD_AUTO_DELETED", 25, 25);
        zzz = r25;
        zzhim r26 = new zzhim("DANGEROUS_DOWNLOAD_PROFILE_CLOSED", 26, 26);
        zzA = r26;
        zzC = new zzhim[]{r0, r1, r3, r5, r7, r9, r11, r13, r15, r14, r12, r10, r8, r6, r4, r2, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26};
        zzB = new zzhik();
    }

    private zzhim(String r1, int r2, int r3) {
        super(r1, r2);
        this.zzD = r3;
    }

    public static zzhim[] values() {
        return (zzhim[]) zzC.clone();
    }

    public static zzhim zzb(int r0) {
        switch(r0) {
            case 0: goto L58;
            case 1: goto L56;
            case 2: goto L54;
            case 3: goto L52;
            case 4: goto L50;
            case 5: goto L48;
            case 6: goto L46;
            case 7: goto L44;
            case 8: goto L42;
            case 9: goto L40;
            case 10: goto L38;
            case 11: goto L36;
            case 12: goto L34;
            case 13: goto L32;
            case 14: goto L30;
            case 15: goto L28;
            case 16: goto L26;
            case 17: goto L24;
            case 18: goto L22;
            case 19: goto L20;
            case 20: goto L18;
            case 21: goto L16;
            case 22: goto L14;
            case 23: goto L12;
            case 24: goto L10;
            case 25: goto L8;
            case 26: goto L6;
            default: goto L3;
        };
    L3:
        return null;
    L6:
        return zzA;
    L8:
        return zzz;
    L10:
        return zzy;
    L12:
        return zzx;
    L14:
        return zzw;
    L16:
        return zzv;
    L18:
        return zzu;
    L20:
        return zzt;
    L22:
        return zzs;
    L24:
        return zzr;
    L26:
        return zzq;
    L28:
        return zzp;
    L30:
        return zzo;
    L32:
        return zzn;
    L34:
        return zzm;
    L36:
        return zzl;
    L38:
        return zzk;
    L40:
        return zzj;
    L42:
        return zzi;
    L44:
        return zzh;
    L46:
        return zzg;
    L48:
        return zzf;
    L50:
        return zze;
    L52:
        return zzd;
    L54:
        return zzc;
    L56:
        return zzb;
    L58:
        return zza;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.zzD);
    }

    @Override // com.google.android.gms.internal.ads.zzhbs
    public final int zza() {
        return this.zzD;
    }
}
