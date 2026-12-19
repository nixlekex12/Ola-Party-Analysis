package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
public final enum zzhfh extends Enum {
    public static final zzhfh zza = null;
    public static final zzhfh zzb = null;
    public static final zzhfh zzc = null;
    public static final zzhfh zzd = null;
    public static final zzhfh zze = null;
    public static final zzhfh zzf = null;
    public static final zzhfh zzg = null;
    public static final zzhfh zzh = null;
    public static final zzhfh zzi = null;
    private static final /* synthetic */ zzhfh[] zzj = null;
    private final Object zzk;

    static {
        zzhfh r0 = new zzhfh("INT", 0, 0);
        zza = r0;
        zzhfh r2 = new zzhfh("LONG", 1, 0L);
        zzb = r2;
        zzhfh r3 = new zzhfh("FLOAT", 2, Float.valueOf(0.0f));
        zzc = r3;
        zzhfh r4 = new zzhfh("DOUBLE", 3, Double.valueOf(0.0d));
        zzd = r4;
        zzhfh r6 = new zzhfh("BOOLEAN", 4, Boolean.FALSE);
        zze = r6;
        zzhfh r8 = new zzhfh("STRING", 5, "");
        zzf = r8;
        zzhfh r10 = new zzhfh("BYTE_STRING", 6, zzhac.zzb);
        zzg = r10;
        zzhfh r13 = new zzhfh("ENUM", 7, null);
        zzh = r13;
        zzhfh r14 = new zzhfh("MESSAGE", 8, null);
        zzi = r14;
        zzj = new zzhfh[]{r0, r2, r3, r4, r6, r8, r10, r13, r14};
    }

    private zzhfh(String r1, int r2, Object r3) {
        super(r1, r2);
        this.zzk = r3;
    }

    public static zzhfh[] values() {
        return (zzhfh[]) zzj.clone();
    }
}
