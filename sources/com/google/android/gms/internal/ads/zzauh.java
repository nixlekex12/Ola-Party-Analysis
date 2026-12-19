package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
public final enum zzauh extends Enum implements zzhbs {
    public static final zzauh zza = null;
    public static final zzauh zzb = null;
    public static final zzauh zzc = null;
    public static final zzauh zzd = null;
    public static final zzauh zze = null;
    public static final zzauh zzf = null;
    public static final zzauh zzg = null;
    public static final zzauh zzh = null;
    public static final zzauh zzi = null;
    public static final zzauh zzj = null;
    public static final zzauh zzk = null;
    public static final zzauh zzl = null;
    public static final zzauh zzm = null;
    public static final zzauh zzn = null;
    private static final zzhbt zzo = null;
    private static final /* synthetic */ zzauh[] zzp = null;
    private final int zzq;

    static {
        zzauh r0 = new zzauh("TRIGGER_UNSPECIFIED", 0, 0);
        zza = r0;
        zzauh r1 = new zzauh("NO_TRIGGER", 1, 1);
        zzb = r1;
        zzauh r3 = new zzauh("ON_BACK_PRESSED", 2, 2);
        zzc = r3;
        zzauh r5 = new zzauh("HANDLE_ON_BACK_PRESSED", 3, 3);
        zzd = r5;
        zzauh r7 = new zzauh("ON_KEY_DOWN", 4, 4);
        zze = r7;
        zzauh r9 = new zzauh("ON_BACK_INVOKED", 5, 5);
        zzf = r9;
        zzauh r11 = new zzauh("ON_CREATE", 6, 6);
        zzg = r11;
        zzauh r13 = new zzauh("ON_START", 7, 7);
        zzh = r13;
        zzauh r15 = new zzauh("ON_RESUME", 8, 8);
        zzi = r15;
        zzauh r14 = new zzauh("ON_RESTART", 9, 9);
        zzj = r14;
        zzauh r12 = new zzauh("ON_PAUSE", 10, 10);
        zzk = r12;
        zzauh r10 = new zzauh("ON_STOP", 11, 11);
        zzl = r10;
        zzauh r8 = new zzauh("ON_DESTROY", 12, 12);
        zzm = r8;
        zzauh r6 = new zzauh("ERROR_EMPTY_STACK_TRACE", 13, 13);
        zzn = r6;
        zzp = new zzauh[]{r0, r1, r3, r5, r7, r9, r11, r13, r15, r14, r12, r10, r8, r6};
        zzo = new zzauf();
    }

    private zzauh(String r1, int r2, int r3) {
        super(r1, r2);
        this.zzq = r3;
    }

    public static zzauh[] values() {
        return (zzauh[]) zzp.clone();
    }

    public static zzauh zzb(int r0) {
        switch(r0) {
            case 0: goto L32;
            case 1: goto L30;
            case 2: goto L28;
            case 3: goto L26;
            case 4: goto L24;
            case 5: goto L22;
            case 6: goto L20;
            case 7: goto L18;
            case 8: goto L16;
            case 9: goto L14;
            case 10: goto L12;
            case 11: goto L10;
            case 12: goto L8;
            case 13: goto L6;
            default: goto L3;
        };
    L3:
        return null;
    L6:
        return zzn;
    L8:
        return zzm;
    L10:
        return zzl;
    L12:
        return zzk;
    L14:
        return zzj;
    L16:
        return zzi;
    L18:
        return zzh;
    L20:
        return zzg;
    L22:
        return zzf;
    L24:
        return zze;
    L26:
        return zzd;
    L28:
        return zzc;
    L30:
        return zzb;
    L32:
        return zza;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.zzq);
    }

    @Override // com.google.android.gms.internal.ads.zzhbs
    public final int zza() {
        return this.zzq;
    }
}
