package com.google.android.gms.internal.play_billing;

/* JADX INFO: loaded from: classes3.dex */
public final enum zzex extends Enum {
    public static final zzex zza = null;
    public static final zzex zzb = null;
    public static final zzex zzc = null;
    public static final zzex zzd = null;
    public static final zzex zze = null;
    public static final zzex zzf = null;
    public static final zzex zzg = null;
    public static final zzex zzh = null;
    public static final zzex zzi = null;
    private static final /* synthetic */ zzex[] zzj = null;
    private final Object zzk;

    static {
        zzex r0 = new zzex("INT", 0, 0);
        zza = r0;
        zzex r2 = new zzex("LONG", 1, 0L);
        zzb = r2;
        zzex r3 = new zzex("FLOAT", 2, Float.valueOf(0.0f));
        zzc = r3;
        zzex r4 = new zzex("DOUBLE", 3, Double.valueOf(0.0d));
        zzd = r4;
        zzex r6 = new zzex("BOOLEAN", 4, Boolean.FALSE);
        zze = r6;
        zzex r8 = new zzex("STRING", 5, "");
        zzf = r8;
        zzex r10 = new zzex("BYTE_STRING", 6, zzba.zzb);
        zzg = r10;
        zzex r13 = new zzex("ENUM", 7, null);
        zzh = r13;
        zzex r14 = new zzex("MESSAGE", 8, null);
        zzi = r14;
        zzj = new zzex[]{r0, r2, r3, r4, r6, r8, r10, r13, r14};
    }

    private zzex(String r1, int r2, Object r3) {
        super(r1, r2);
        this.zzk = r3;
    }

    public static zzex[] values() {
        return (zzex[]) zzj.clone();
    }
}
