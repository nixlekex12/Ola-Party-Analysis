package com.google.android.gms.internal.play_billing;

/* JADX INFO: loaded from: classes3.dex */
public final enum zzcj extends Enum {
    public static final zzcj zza = null;
    public static final zzcj zzb = null;
    public static final zzcj zzc = null;
    public static final zzcj zzd = null;
    public static final zzcj zze = null;
    public static final zzcj zzf = null;
    public static final zzcj zzg = null;
    public static final zzcj zzh = null;
    public static final zzcj zzi = null;
    public static final zzcj zzj = null;
    private static final /* synthetic */ zzcj[] zzk = null;
    private final Class zzl;
    private final Class zzm;
    private final Object zzn;

    static {
        zzcj r6 = new zzcj("VOID", 0, Void.class, Void.class, null);
        zza = r6;
        Class r1 = Integer.TYPE;
        zzcj r0 = new zzcj("INT", 1, r1, Integer.class, 0);
        zzb = r0;
        zzcj r3 = new zzcj("LONG", 2, Long.TYPE, Long.class, 0L);
        zzc = r3;
        zzcj r4 = new zzcj("FLOAT", 3, Float.TYPE, Float.class, Float.valueOf(0.0f));
        zzd = r4;
        zzcj r5 = new zzcj("DOUBLE", 4, Double.TYPE, Double.class, Double.valueOf(0.0d));
        zze = r5;
        zzcj r13 = new zzcj("BOOLEAN", 5, Boolean.TYPE, Boolean.class, Boolean.FALSE);
        zzf = r13;
        zzcj r20 = new zzcj("STRING", 6, String.class, String.class, "");
        zzg = r20;
        zzcj r14 = new zzcj("BYTE_STRING", 7, zzba.class, zzba.class, zzba.zzb);
        zzh = r14;
        zzcj r15 = new zzcj("ENUM", 8, r1, Integer.class, null);
        zzi = r15;
        zzcj r2 = new zzcj("MESSAGE", 9, Object.class, Object.class, null);
        zzj = r2;
        zzk = new zzcj[]{r6, r0, r3, r4, r5, r13, r20, r14, r15, r2};
    }

    private zzcj(String r1, int r2, Class r3, Class r4, Object r5) {
        super(r1, r2);
        this.zzl = r3;
        this.zzm = r4;
        this.zzn = r5;
    }

    public static zzcj[] values() {
        return (zzcj[]) zzk.clone();
    }

    public final Class zza() {
        return this.zzm;
    }
}
