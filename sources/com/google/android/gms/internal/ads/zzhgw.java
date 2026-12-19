package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
public final enum zzhgw extends Enum implements zzhbs {
    public static final zzhgw zza = null;
    public static final zzhgw zzb = null;
    public static final zzhgw zzc = null;
    public static final zzhgw zzd = null;
    public static final zzhgw zze = null;
    public static final zzhgw zzf = null;
    public static final zzhgw zzg = null;
    public static final zzhgw zzh = null;
    public static final zzhgw zzi = null;
    public static final zzhgw zzj = null;
    public static final zzhgw zzk = null;
    private static final zzhbt zzl = null;
    private static final /* synthetic */ zzhgw[] zzm = null;
    private final int zzn;

    static {
        zzhgw r0 = new zzhgw("ACTION_UNSPECIFIED", 0, 0);
        zza = r0;
        zzhgw r1 = new zzhgw("PROCEED", 1, 1);
        zzb = r1;
        zzhgw r3 = new zzhgw("DISCARD", 2, 2);
        zzc = r3;
        zzhgw r5 = new zzhgw("KEEP", 3, 3);
        zzd = r5;
        zzhgw r7 = new zzhgw("CLOSE", 4, 4);
        zze = r7;
        zzhgw r9 = new zzhgw("CANCEL", 5, 5);
        zzf = r9;
        zzhgw r11 = new zzhgw("DISMISS", 6, 6);
        zzg = r11;
        zzhgw r13 = new zzhgw("BACK", 7, 7);
        zzh = r13;
        zzhgw r15 = new zzhgw("OPEN_SUBPAGE", 8, 8);
        zzi = r15;
        zzhgw r14 = new zzhgw("PROCEED_DEEP_SCAN", 9, 9);
        zzj = r14;
        zzhgw r12 = new zzhgw("OPEN_LEARN_MORE_LINK", 10, 10);
        zzk = r12;
        zzm = new zzhgw[]{r0, r1, r3, r5, r7, r9, r11, r13, r15, r14, r12};
        zzl = new zzhgu();
    }

    private zzhgw(String r1, int r2, int r3) {
        super(r1, r2);
        this.zzn = r3;
    }

    public static zzhgw[] values() {
        return (zzhgw[]) zzm.clone();
    }

    public static zzhgw zzb(int r0) {
        switch(r0) {
            case 0: goto L26;
            case 1: goto L24;
            case 2: goto L22;
            case 3: goto L20;
            case 4: goto L18;
            case 5: goto L16;
            case 6: goto L14;
            case 7: goto L12;
            case 8: goto L10;
            case 9: goto L8;
            case 10: goto L6;
            default: goto L3;
        };
    L3:
        return null;
    L6:
        return zzk;
    L8:
        return zzj;
    L10:
        return zzi;
    L12:
        return zzh;
    L14:
        return zzg;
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
        return Integer.toString(this.zzn);
    }

    @Override // com.google.android.gms.internal.ads.zzhbs
    public final int zza() {
        return this.zzn;
    }
}
