package com.google.android.gms.internal.play_billing;

/* JADX INFO: loaded from: classes3.dex */
public final enum zzew extends Enum {
    public static final zzew zza = null;
    public static final zzew zzb = null;
    public static final zzew zzc = null;
    public static final zzew zzd = null;
    public static final zzew zze = null;
    public static final zzew zzf = null;
    public static final zzew zzg = null;
    public static final zzew zzh = null;
    public static final zzew zzi = null;
    public static final zzew zzj = null;
    public static final zzew zzk = null;
    public static final zzew zzl = null;
    public static final zzew zzm = null;
    public static final zzew zzn = null;
    public static final zzew zzo = null;
    public static final zzew zzp = null;
    public static final zzew zzq = null;
    public static final zzew zzr = null;
    private static final /* synthetic */ zzew[] zzs = null;
    private final zzex zzt;

    static {
        zzew r0 = new zzew("DOUBLE", 0, zzex.zzd, 1);
        zza = r0;
        zzew r1 = new zzew("FLOAT", 1, zzex.zzc, 5);
        zzb = r1;
        zzex r5 = zzex.zzb;
        zzew r2 = new zzew("INT64", 2, r5, 0);
        zzc = r2;
        zzew r7 = new zzew("UINT64", 3, r5, 0);
        zzd = r7;
        zzex r11 = zzex.zza;
        zzew r9 = new zzew("INT32", 4, r11, 0);
        zze = r9;
        zzew r12 = new zzew("FIXED64", 5, r5, 1);
        zzf = r12;
        zzew r14 = new zzew("FIXED32", 6, r11, 5);
        zzg = r14;
        zzew r15 = new zzew("BOOL", 7, zzex.zze, 0);
        zzh = r15;
        zzew r4 = new zzew("STRING", 8, zzex.zzf, 2);
        zzi = r4;
        zzex r13 = zzex.zzi;
        zzew r6 = new zzew("GROUP", 9, r13, 3);
        zzj = r6;
        zzew r3 = new zzew("MESSAGE", 10, r13, 2);
        zzk = r3;
        zzew r8 = new zzew("BYTES", 11, zzex.zzg, 2);
        zzl = r8;
        zzew r10 = new zzew("UINT32", 12, r11, 0);
        zzm = r10;
        zzew r16 = new zzew("ENUM", 13, zzex.zzh, 0);
        zzn = r16;
        zzew r17 = new zzew("SFIXED32", 14, r11, 5);
        zzo = r17;
        zzew r18 = new zzew("SFIXED64", 15, r5, 1);
        zzp = r18;
        zzew r19 = new zzew("SINT32", 16, r11, 0);
        zzq = r19;
        zzew r20 = new zzew("SINT64", 17, r5, 0);
        zzr = r20;
        zzs = new zzew[]{r0, r1, r2, r7, r9, r12, r14, r15, r4, r6, r3, r8, r10, r16, r17, r18, r19, r20};
    }

    private zzew(String r1, int r2, zzex r3, int r4) {
        super(r1, r2);
        this.zzt = r3;
    }

    public static zzew[] values() {
        return (zzew[]) zzs.clone();
    }

    public final zzex zza() {
        return this.zzt;
    }
}
