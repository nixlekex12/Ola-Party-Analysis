package com.google.android.gms.internal.ads;

import com.huawei.hms.framework.network.grs.GrsBaseInfo;

/* JADX INFO: loaded from: classes3.dex */
public final enum zzhgm extends Enum implements zzhbs {
    public static final zzhgm zza = null;
    public static final zzhgm zzb = null;
    public static final zzhgm zzc = null;
    public static final zzhgm zzd = null;
    public static final zzhgm zze = null;
    public static final zzhgm zzf = null;
    public static final zzhgm zzg = null;
    public static final zzhgm zzh = null;
    public static final zzhgm zzi = null;
    public static final zzhgm zzj = null;
    public static final zzhgm zzk = null;
    public static final zzhgm zzl = null;
    public static final zzhgm zzm = null;
    private static final zzhbt zzn = null;
    private static final /* synthetic */ zzhgm[] zzo = null;
    private final int zzp;

    static {
        zzhgm r0 = new zzhgm("SAFE", 0, 0);
        zza = r0;
        zzhgm r1 = new zzhgm("DANGEROUS", 1, 1);
        zzb = r1;
        zzhgm r3 = new zzhgm("UNCOMMON", 2, 2);
        zzc = r3;
        zzhgm r5 = new zzhgm("POTENTIALLY_UNWANTED", 3, 3);
        zzd = r5;
        zzhgm r7 = new zzhgm("DANGEROUS_HOST", 4, 4);
        zze = r7;
        zzhgm r9 = new zzhgm(GrsBaseInfo.CountryCodeSource.UNKNOWN, 5, 5);
        zzf = r9;
        zzhgm r11 = new zzhgm("PLAY_POLICY_VIOLATION_SEVERE", 6, 6);
        zzg = r11;
        zzhgm r13 = new zzhgm("PLAY_POLICY_VIOLATION_OTHER", 7, 7);
        zzh = r13;
        zzhgm r15 = new zzhgm("DANGEROUS_ACCOUNT_COMPROMISE", 8, 8);
        zzi = r15;
        zzhgm r14 = new zzhgm("PENDING", 9, 9);
        zzj = r14;
        zzhgm r12 = new zzhgm("PLAY_POLICY_VIOLATION_TREATMENT_ON_DEVICE", 10, 10);
        zzk = r12;
        zzhgm r10 = new zzhgm("HIGH_RISK_BLOCK", 11, 11);
        zzl = r10;
        zzhgm r8 = new zzhgm("HIGH_RISK_WARN", 12, 12);
        zzm = r8;
        zzo = new zzhgm[]{r0, r1, r3, r5, r7, r9, r11, r13, r15, r14, r12, r10, r8};
        zzn = new zzhgk();
    }

    private zzhgm(String r1, int r2, int r3) {
        super(r1, r2);
        this.zzp = r3;
    }

    public static zzhgm[] values() {
        return (zzhgm[]) zzo.clone();
    }

    public static zzhgm zzb(int r0) {
        switch(r0) {
            case 0: goto L30;
            case 1: goto L28;
            case 2: goto L26;
            case 3: goto L24;
            case 4: goto L22;
            case 5: goto L20;
            case 6: goto L18;
            case 7: goto L16;
            case 8: goto L14;
            case 9: goto L12;
            case 10: goto L10;
            case 11: goto L8;
            case 12: goto L6;
            default: goto L3;
        };
    L3:
        return null;
    L6:
        return zzm;
    L8:
        return zzl;
    L10:
        return zzk;
    L12:
        return zzj;
    L14:
        return zzi;
    L16:
        return zzh;
    L18:
        return zzg;
    L20:
        return zzf;
    L22:
        return zze;
    L24:
        return zzd;
    L26:
        return zzc;
    L28:
        return zzb;
    L30:
        return zza;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.zzp);
    }

    @Override // com.google.android.gms.internal.ads.zzhbs
    public final int zza() {
        return this.zzp;
    }
}
