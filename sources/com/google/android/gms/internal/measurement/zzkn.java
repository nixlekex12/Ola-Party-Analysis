package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: classes3.dex */
public final enum zzkn extends Enum {
    public static final zzkn zza = null;
    public static final zzkn zzb = null;
    public static final zzkn zzc = null;
    public static final zzkn zzd = null;
    public static final zzkn zze = null;
    public static final zzkn zzf = null;
    public static final zzkn zzg = null;
    public static final zzkn zzh = null;
    public static final zzkn zzi = null;
    public static final zzkn zzj = null;
    private static final /* synthetic */ zzkn[] zzk = null;
    private final Class zzl;
    private final Class zzm;
    private final Object zzn;

    static {
        zzkn r6 = new zzkn("VOID", 0, Void.class, Void.class, null);
        zza = r6;
        Class r1 = Integer.TYPE;
        zzkn r0 = new zzkn("INT", 1, r1, Integer.class, 0);
        zzb = r0;
        zzkn r3 = new zzkn("LONG", 2, Long.TYPE, Long.class, 0L);
        zzc = r3;
        zzkn r4 = new zzkn("FLOAT", 3, Float.TYPE, Float.class, Float.valueOf(0.0f));
        zzd = r4;
        zzkn r5 = new zzkn("DOUBLE", 4, Double.TYPE, Double.class, Double.valueOf(0.0d));
        zze = r5;
        zzkn r13 = new zzkn("BOOLEAN", 5, Boolean.TYPE, Boolean.class, Boolean.FALSE);
        zzf = r13;
        zzkn r20 = new zzkn("STRING", 6, String.class, String.class, "");
        zzg = r20;
        zzkn r14 = new zzkn("BYTE_STRING", 7, zzjb.class, zzjb.class, zzjb.zzb);
        zzh = r14;
        zzkn r15 = new zzkn("ENUM", 8, r1, Integer.class, null);
        zzi = r15;
        zzkn r2 = new zzkn("MESSAGE", 9, Object.class, Object.class, null);
        zzj = r2;
        zzk = new zzkn[]{r6, r0, r3, r4, r5, r13, r20, r14, r15, r2};
    }

    private zzkn(String r1, int r2, Class r3, Class r4, Object r5) {
        super(r1, r2);
        this.zzl = r3;
        this.zzm = r4;
        this.zzn = r5;
    }

    public static zzkn[] values() {
        return (zzkn[]) zzk.clone();
    }

    public final Class zza() {
        return this.zzm;
    }
}
