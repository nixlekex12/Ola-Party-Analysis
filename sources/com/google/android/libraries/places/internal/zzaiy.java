package com.google.android.libraries.places.internal;

/* JADX INFO: loaded from: classes3.dex */
public final enum zzaiy extends Enum {
    public static final zzaiy zza = null;
    public static final zzaiy zzb = null;
    public static final zzaiy zzc = null;
    public static final zzaiy zzd = null;
    public static final zzaiy zze = null;
    public static final zzaiy zzf = null;
    public static final zzaiy zzg = null;
    public static final zzaiy zzh = null;
    public static final zzaiy zzi = null;
    public static final zzaiy zzj = null;
    public static final zzaiy zzk = null;
    public static final zzaiy zzl = null;
    public static final zzaiy zzm = null;
    public static final zzaiy zzn = null;
    public static final zzaiy zzo = null;
    public static final zzaiy zzp = null;
    public static final zzaiy zzq = null;
    public static final zzaiy zzr = null;
    private static final /* synthetic */ zzaiy[] zzs = null;
    private final zzaiz zzt;

    static {
        zzaiy r0 = new zzaiy("DOUBLE", 0, zzaiz.zzd, 1);
        zza = r0;
        zzaiy r1 = new zzaiy("FLOAT", 1, zzaiz.zzc, 5);
        zzb = r1;
        zzaiz r5 = zzaiz.zzb;
        zzaiy r2 = new zzaiy("INT64", 2, r5, 0);
        zzc = r2;
        zzaiy r7 = new zzaiy("UINT64", 3, r5, 0);
        zzd = r7;
        zzaiz r11 = zzaiz.zza;
        zzaiy r9 = new zzaiy("INT32", 4, r11, 0);
        zze = r9;
        zzaiy r12 = new zzaiy("FIXED64", 5, r5, 1);
        zzf = r12;
        zzaiy r14 = new zzaiy("FIXED32", 6, r11, 5);
        zzg = r14;
        zzaiy r15 = new zzaiy("BOOL", 7, zzaiz.zze, 0);
        zzh = r15;
        zzaiy r4 = new zzaiy("STRING", 8, zzaiz.zzf, 2);
        zzi = r4;
        zzaiz r13 = zzaiz.zzi;
        zzaiy r6 = new zzaiy("GROUP", 9, r13, 3);
        zzj = r6;
        zzaiy r3 = new zzaiy("MESSAGE", 10, r13, 2);
        zzk = r3;
        zzaiy r8 = new zzaiy("BYTES", 11, zzaiz.zzg, 2);
        zzl = r8;
        zzaiy r10 = new zzaiy("UINT32", 12, r11, 0);
        zzm = r10;
        zzaiy r16 = new zzaiy("ENUM", 13, zzaiz.zzh, 0);
        zzn = r16;
        zzaiy r17 = new zzaiy("SFIXED32", 14, r11, 5);
        zzo = r17;
        zzaiy r18 = new zzaiy("SFIXED64", 15, r5, 1);
        zzp = r18;
        zzaiy r19 = new zzaiy("SINT32", 16, r11, 0);
        zzq = r19;
        zzaiy r20 = new zzaiy("SINT64", 17, r5, 0);
        zzr = r20;
        zzs = new zzaiy[]{r0, r1, r2, r7, r9, r12, r14, r15, r4, r6, r3, r8, r10, r16, r17, r18, r19, r20};
    }

    private zzaiy(String r1, int r2, zzaiz r3, int r4) {
        super(r1, r2);
        this.zzt = r3;
    }

    public static zzaiy[] values() {
        return (zzaiy[]) zzs.clone();
    }

    public final zzaiz zza() {
        return this.zzt;
    }
}
