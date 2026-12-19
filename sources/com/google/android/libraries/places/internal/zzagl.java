package com.google.android.libraries.places.internal;

/* JADX INFO: loaded from: classes3.dex */
public final enum zzagl extends Enum {
    public static final zzagl zza = null;
    public static final zzagl zzb = null;
    public static final zzagl zzc = null;
    public static final zzagl zzd = null;
    public static final zzagl zze = null;
    public static final zzagl zzf = null;
    public static final zzagl zzg = null;
    public static final zzagl zzh = null;
    public static final zzagl zzi = null;
    public static final zzagl zzj = null;
    private static final /* synthetic */ zzagl[] zzk = null;
    private final Class zzl;
    private final Class zzm;
    private final Object zzn;

    static {
        zzagl r6 = new zzagl("VOID", 0, Void.class, Void.class, null);
        zza = r6;
        Class r1 = Integer.TYPE;
        zzagl r0 = new zzagl("INT", 1, r1, Integer.class, 0);
        zzb = r0;
        zzagl r3 = new zzagl("LONG", 2, Long.TYPE, Long.class, 0L);
        zzc = r3;
        zzagl r4 = new zzagl("FLOAT", 3, Float.TYPE, Float.class, Float.valueOf(0.0f));
        zzd = r4;
        zzagl r5 = new zzagl("DOUBLE", 4, Double.TYPE, Double.class, Double.valueOf(0.0d));
        zze = r5;
        zzagl r13 = new zzagl("BOOLEAN", 5, Boolean.TYPE, Boolean.class, Boolean.FALSE);
        zzf = r13;
        zzagl r20 = new zzagl("STRING", 6, String.class, String.class, "");
        zzg = r20;
        zzagl r14 = new zzagl("BYTE_STRING", 7, zzafe.class, zzafe.class, zzafe.zzb);
        zzh = r14;
        zzagl r15 = new zzagl("ENUM", 8, r1, Integer.class, null);
        zzi = r15;
        zzagl r2 = new zzagl("MESSAGE", 9, Object.class, Object.class, null);
        zzj = r2;
        zzk = new zzagl[]{r6, r0, r3, r4, r5, r13, r20, r14, r15, r2};
    }

    private zzagl(String r1, int r2, Class r3, Class r4, Object r5) {
        super(r1, r2);
        this.zzl = r3;
        this.zzm = r4;
        this.zzn = r5;
    }

    public static zzagl[] values() {
        return (zzagl[]) zzk.clone();
    }

    public final Class zza() {
        return this.zzm;
    }
}
