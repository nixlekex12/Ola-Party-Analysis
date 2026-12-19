package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: classes3.dex */
public final enum zznc extends Enum {
    public static final zznc zza = null;
    public static final zznc zzb = null;
    public static final zznc zzc = null;
    public static final zznc zzd = null;
    public static final zznc zze = null;
    public static final zznc zzf = null;
    public static final zznc zzg = null;
    public static final zznc zzh = null;
    public static final zznc zzi = null;
    private static final /* synthetic */ zznc[] zzj = null;
    private final Object zzk;

    static {
        zznc r0 = new zznc("INT", 0, 0);
        zza = r0;
        zznc r2 = new zznc("LONG", 1, 0L);
        zzb = r2;
        zznc r3 = new zznc("FLOAT", 2, Float.valueOf(0.0f));
        zzc = r3;
        zznc r4 = new zznc("DOUBLE", 3, Double.valueOf(0.0d));
        zzd = r4;
        zznc r6 = new zznc("BOOLEAN", 4, Boolean.FALSE);
        zze = r6;
        zznc r8 = new zznc("STRING", 5, "");
        zzf = r8;
        zznc r10 = new zznc("BYTE_STRING", 6, zzjb.zzb);
        zzg = r10;
        zznc r13 = new zznc("ENUM", 7, null);
        zzh = r13;
        zznc r14 = new zznc("MESSAGE", 8, null);
        zzi = r14;
        zzj = new zznc[]{r0, r2, r3, r4, r6, r8, r10, r13, r14};
    }

    private zznc(String r1, int r2, Object r3) {
        super(r1, r2);
        this.zzk = r3;
    }

    public static zznc[] values() {
        return (zznc[]) zzj.clone();
    }
}
