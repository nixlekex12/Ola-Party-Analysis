package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
public final enum zzhfg extends Enum<zzhfg> {
    public static final zzhfg zza = null;
    public static final zzhfg zzb = null;
    public static final zzhfg zzc = null;
    public static final zzhfg zzd = null;
    public static final zzhfg zze = null;
    public static final zzhfg zzf = null;
    public static final zzhfg zzg = null;
    public static final zzhfg zzh = null;
    public static final zzhfg zzi = null;
    public static final zzhfg zzj = null;
    public static final zzhfg zzk = null;
    public static final zzhfg zzl = null;
    public static final zzhfg zzm = null;
    public static final zzhfg zzn = null;
    public static final zzhfg zzo = null;
    public static final zzhfg zzp = null;
    public static final zzhfg zzq = null;
    public static final zzhfg zzr = null;
    private static final /* synthetic */ zzhfg[] zzs = null;
    private final zzhfh zzt;

    static {
        zzhfg r0 = new zzhfg("DOUBLE", 0, zzhfh.zzd, 1);
        zza = r0;
        zzhfg r1 = new zzhfg("FLOAT", 1, zzhfh.zzc, 5);
        zzb = r1;
        zzhfh r5 = zzhfh.zzb;
        zzhfg r2 = new zzhfg("INT64", 2, r5, 0);
        zzc = r2;
        zzhfg r7 = new zzhfg("UINT64", 3, r5, 0);
        zzd = r7;
        zzhfh r11 = zzhfh.zza;
        zzhfg r9 = new zzhfg("INT32", 4, r11, 0);
        zze = r9;
        zzhfg r12 = new zzhfg("FIXED64", 5, r5, 1);
        zzf = r12;
        zzhfg r14 = new zzhfg("FIXED32", 6, r11, 5);
        zzg = r14;
        zzhfg r15 = new zzhfg("BOOL", 7, zzhfh.zze, 0);
        zzh = r15;
        zzhfg r4 = new zzhfg("STRING", 8, zzhfh.zzf, 2);
        zzi = r4;
        zzhfh r13 = zzhfh.zzi;
        zzhfg r6 = new zzhfg("GROUP", 9, r13, 3);
        zzj = r6;
        zzhfg r3 = new zzhfg("MESSAGE", 10, r13, 2);
        zzk = r3;
        zzhfg r8 = new zzhfg("BYTES", 11, zzhfh.zzg, 2);
        zzl = r8;
        zzhfg r10 = new zzhfg("UINT32", 12, r11, 0);
        zzm = r10;
        zzhfg r16 = new zzhfg("ENUM", 13, zzhfh.zzh, 0);
        zzn = r16;
        zzhfg r17 = new zzhfg("SFIXED32", 14, r11, 5);
        zzo = r17;
        zzhfg r18 = new zzhfg("SFIXED64", 15, r5, 1);
        zzp = r18;
        zzhfg r19 = new zzhfg("SINT32", 16, r11, 0);
        zzq = r19;
        zzhfg r20 = new zzhfg("SINT64", 17, r5, 0);
        zzr = r20;
        zzs = new zzhfg[]{r0, r1, r2, r7, r9, r12, r14, r15, r4, r6, r3, r8, r10, r16, r17, r18, r19, r20};
    }

    private zzhfg(String r1, int r2, zzhfh r3, int r4) {
        super(r1, r2);
        this.zzt = r3;
    }

    public static zzhfg[] values() {
        return (zzhfg[]) zzs.clone();
    }

    public final zzhfh zza() {
        return this.zzt;
    }
}
