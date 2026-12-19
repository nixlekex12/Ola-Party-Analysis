package com.google.android.gms.internal.auth;

/* JADX INFO: loaded from: classes3.dex */
public final enum zzho extends Enum {
    public static final zzho zza = null;
    public static final zzho zzb = null;
    public static final zzho zzc = null;
    public static final zzho zzd = null;
    public static final zzho zze = null;
    public static final zzho zzf = null;
    public static final zzho zzg = null;
    public static final zzho zzh = null;
    public static final zzho zzi = null;
    private static final /* synthetic */ zzho[] zzj = null;
    private final Object zzk;

    static {
        zzho r0 = new zzho("INT", 0, 0);
        zza = r0;
        zzho r2 = new zzho("LONG", 1, 0L);
        zzb = r2;
        zzho r3 = new zzho("FLOAT", 2, Float.valueOf(0.0f));
        zzc = r3;
        zzho r4 = new zzho("DOUBLE", 3, Double.valueOf(0.0d));
        zzd = r4;
        zzho r6 = new zzho("BOOLEAN", 4, Boolean.FALSE);
        zze = r6;
        zzho r8 = new zzho("STRING", 5, "");
        zzf = r8;
        zzho r10 = new zzho("BYTE_STRING", 6, zzee.zzb);
        zzg = r10;
        zzho r13 = new zzho("ENUM", 7, null);
        zzh = r13;
        zzho r14 = new zzho("MESSAGE", 8, null);
        zzi = r14;
        zzj = new zzho[]{r0, r2, r3, r4, r6, r8, r10, r13, r14};
    }

    private zzho(String r1, int r2, Object r3) {
        super(r1, r2);
        this.zzk = r3;
    }

    public static zzho[] values() {
        return (zzho[]) zzj.clone();
    }
}
