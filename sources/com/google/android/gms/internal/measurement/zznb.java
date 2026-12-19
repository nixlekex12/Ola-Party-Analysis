package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: classes3.dex */
public final enum zznb extends Enum {
    public static final zznb zza = null;
    public static final zznb zzb = null;
    public static final zznb zzc = null;
    public static final zznb zzd = null;
    public static final zznb zze = null;
    public static final zznb zzf = null;
    public static final zznb zzg = null;
    public static final zznb zzh = null;
    public static final zznb zzi = null;
    public static final zznb zzj = null;
    public static final zznb zzk = null;
    public static final zznb zzl = null;
    public static final zznb zzm = null;
    public static final zznb zzn = null;
    public static final zznb zzo = null;
    public static final zznb zzp = null;
    public static final zznb zzq = null;
    public static final zznb zzr = null;
    private static final /* synthetic */ zznb[] zzs = null;
    private final zznc zzt;

    static {
        zznb r0 = new zznb("DOUBLE", 0, zznc.zzd, 1);
        zza = r0;
        zznb r1 = new zznb("FLOAT", 1, zznc.zzc, 5);
        zzb = r1;
        zznc r5 = zznc.zzb;
        zznb r2 = new zznb("INT64", 2, r5, 0);
        zzc = r2;
        zznb r7 = new zznb("UINT64", 3, r5, 0);
        zzd = r7;
        zznc r11 = zznc.zza;
        zznb r9 = new zznb("INT32", 4, r11, 0);
        zze = r9;
        zznb r12 = new zznb("FIXED64", 5, r5, 1);
        zzf = r12;
        zznb r14 = new zznb("FIXED32", 6, r11, 5);
        zzg = r14;
        zznb r15 = new zznb("BOOL", 7, zznc.zze, 0);
        zzh = r15;
        zznb r4 = new zznb("STRING", 8, zznc.zzf, 2);
        zzi = r4;
        zznc r13 = zznc.zzi;
        zznb r6 = new zznb("GROUP", 9, r13, 3);
        zzj = r6;
        zznb r3 = new zznb("MESSAGE", 10, r13, 2);
        zzk = r3;
        zznb r8 = new zznb("BYTES", 11, zznc.zzg, 2);
        zzl = r8;
        zznb r10 = new zznb("UINT32", 12, r11, 0);
        zzm = r10;
        zznb r16 = new zznb("ENUM", 13, zznc.zzh, 0);
        zzn = r16;
        zznb r17 = new zznb("SFIXED32", 14, r11, 5);
        zzo = r17;
        zznb r18 = new zznb("SFIXED64", 15, r5, 1);
        zzp = r18;
        zznb r19 = new zznb("SINT32", 16, r11, 0);
        zzq = r19;
        zznb r20 = new zznb("SINT64", 17, r5, 0);
        zzr = r20;
        zzs = new zznb[]{r0, r1, r2, r7, r9, r12, r14, r15, r4, r6, r3, r8, r10, r16, r17, r18, r19, r20};
    }

    private zznb(String r1, int r2, zznc r3, int r4) {
        super(r1, r2);
        this.zzt = r3;
    }

    public static zznb[] values() {
        return (zznb[]) zzs.clone();
    }

    public final zznc zza() {
        return this.zzt;
    }
}
