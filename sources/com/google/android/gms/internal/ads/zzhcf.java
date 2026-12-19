package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
public final enum zzhcf extends Enum {
    public static final zzhcf zza = null;
    public static final zzhcf zzb = null;
    public static final zzhcf zzc = null;
    public static final zzhcf zzd = null;
    public static final zzhcf zze = null;
    public static final zzhcf zzf = null;
    public static final zzhcf zzg = null;
    public static final zzhcf zzh = null;
    public static final zzhcf zzi = null;
    public static final zzhcf zzj = null;
    private static final /* synthetic */ zzhcf[] zzk = null;
    private final Class zzl;
    private final Class zzm;
    private final Object zzn;

    static {
        zzhcf r6 = new zzhcf("VOID", 0, Void.class, Void.class, null);
        zza = r6;
        Class r1 = Integer.TYPE;
        zzhcf r0 = new zzhcf("INT", 1, r1, Integer.class, 0);
        zzb = r0;
        zzhcf r3 = new zzhcf("LONG", 2, Long.TYPE, Long.class, 0L);
        zzc = r3;
        zzhcf r4 = new zzhcf("FLOAT", 3, Float.TYPE, Float.class, Float.valueOf(0.0f));
        zzd = r4;
        zzhcf r5 = new zzhcf("DOUBLE", 4, Double.TYPE, Double.class, Double.valueOf(0.0d));
        zze = r5;
        zzhcf r13 = new zzhcf("BOOLEAN", 5, Boolean.TYPE, Boolean.class, Boolean.FALSE);
        zzf = r13;
        zzhcf r20 = new zzhcf("STRING", 6, String.class, String.class, "");
        zzg = r20;
        zzhcf r14 = new zzhcf("BYTE_STRING", 7, zzhac.class, zzhac.class, zzhac.zzb);
        zzh = r14;
        zzhcf r15 = new zzhcf("ENUM", 8, r1, Integer.class, null);
        zzi = r15;
        zzhcf r2 = new zzhcf("MESSAGE", 9, Object.class, Object.class, null);
        zzj = r2;
        zzk = new zzhcf[]{r6, r0, r3, r4, r5, r13, r20, r14, r15, r2};
    }

    private zzhcf(String r1, int r2, Class r3, Class r4, Object r5) {
        super(r1, r2);
        this.zzl = r3;
        this.zzm = r4;
        this.zzn = r5;
    }

    public static zzhcf[] values() {
        return (zzhcf[]) zzk.clone();
    }

    public final Class zza() {
        return this.zzm;
    }
}
