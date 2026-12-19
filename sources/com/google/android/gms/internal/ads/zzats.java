package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
public final enum zzats extends Enum implements zzhbs {
    public static final zzats zza = null;
    public static final zzats zzb = null;
    public static final zzats zzc = null;
    public static final zzats zzd = null;
    public static final zzats zze = null;
    public static final zzats zzf = null;
    public static final zzats zzg = null;
    private static final zzhbt zzh = null;
    private static final /* synthetic */ zzats[] zzi = null;
    private final int zzj;

    static {
        zzats r0 = new zzats("DEBUGGER_STATE_UNSPECIFIED", 0, 0);
        zza = r0;
        zzats r1 = new zzats("DEBUGGER_STATE_NOT_INSTALLED", 1, 1);
        zzb = r1;
        zzats r3 = new zzats("DEBUGGER_STATE_INSTALLED", 2, 2);
        zzc = r3;
        zzats r5 = new zzats("DEBUGGER_STATE_ACTIVE", 3, 3);
        zzd = r5;
        zzats r7 = new zzats("DEBUGGER_STATE_ENVVAR", 4, 4);
        zze = r7;
        zzats r9 = new zzats("DEBUGGER_STATE_MACHPORT", 5, 5);
        zzf = r9;
        zzats r11 = new zzats("DEBUGGER_STATE_ENVVAR_MACHPORT", 6, 6);
        zzg = r11;
        zzi = new zzats[]{r0, r1, r3, r5, r7, r9, r11};
        zzh = new zzatq();
    }

    private zzats(String r1, int r2, int r3) {
        super(r1, r2);
        this.zzj = r3;
    }

    public static zzats[] values() {
        return (zzats[]) zzi.clone();
    }

    public static zzats zzb(int r0) {
        switch(r0) {
            case 0: goto L18;
            case 1: goto L16;
            case 2: goto L14;
            case 3: goto L12;
            case 4: goto L10;
            case 5: goto L8;
            case 6: goto L6;
            default: goto L3;
        };
    L3:
        return null;
    L6:
        return zzg;
    L8:
        return zzf;
    L10:
        return zze;
    L12:
        return zzd;
    L14:
        return zzc;
    L16:
        return zzb;
    L18:
        return zza;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.zzj);
    }

    @Override // com.google.android.gms.internal.ads.zzhbs
    public final int zza() {
        return this.zzj;
    }
}
