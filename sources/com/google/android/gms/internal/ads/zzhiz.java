package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
public final enum zzhiz extends Enum implements zzhbs {
    public static final zzhiz zzA = null;
    public static final zzhiz zzB = null;
    public static final zzhiz zzC = null;
    private static final zzhbt zzD = null;
    private static final /* synthetic */ zzhiz[] zzE = null;
    public static final zzhiz zza = null;
    public static final zzhiz zzb = null;
    public static final zzhiz zzc = null;
    public static final zzhiz zzd = null;
    public static final zzhiz zze = null;
    public static final zzhiz zzf = null;
    public static final zzhiz zzg = null;
    public static final zzhiz zzh = null;
    public static final zzhiz zzi = null;
    public static final zzhiz zzj = null;
    public static final zzhiz zzk = null;
    public static final zzhiz zzl = null;
    public static final zzhiz zzm = null;
    public static final zzhiz zzn = null;
    public static final zzhiz zzo = null;
    public static final zzhiz zzp = null;
    public static final zzhiz zzq = null;
    public static final zzhiz zzr = null;
    public static final zzhiz zzs = null;
    public static final zzhiz zzt = null;
    public static final zzhiz zzu = null;
    public static final zzhiz zzv = null;
    public static final zzhiz zzw = null;
    public static final zzhiz zzx = null;
    public static final zzhiz zzy = null;
    public static final zzhiz zzz = null;
    private final int zzF;

    static {
        zzhiz r0 = new zzhiz("REQUEST_DESTINATION_UNSPECIFIED", 0, 0);
        zza = r0;
        zzhiz r1 = new zzhiz("EMPTY", 1, 1);
        zzb = r1;
        zzhiz r3 = new zzhiz("AUDIO", 2, 2);
        zzc = r3;
        zzhiz r5 = new zzhiz("AUDIO_WORKLET", 3, 3);
        zzd = r5;
        zzhiz r7 = new zzhiz("DOCUMENT", 4, 4);
        zze = r7;
        zzhiz r9 = new zzhiz("EMBED", 5, 5);
        zzf = r9;
        zzhiz r11 = new zzhiz("FONT", 6, 6);
        zzg = r11;
        zzhiz r13 = new zzhiz("FRAME", 7, 7);
        zzh = r13;
        zzhiz r15 = new zzhiz("IFRAME", 8, 8);
        zzi = r15;
        zzhiz r14 = new zzhiz("IMAGE", 9, 9);
        zzj = r14;
        zzhiz r12 = new zzhiz("MANIFEST", 10, 10);
        zzk = r12;
        zzhiz r10 = new zzhiz("OBJECT", 11, 11);
        zzl = r10;
        zzhiz r8 = new zzhiz("PAINT_WORKLET", 12, 12);
        zzm = r8;
        zzhiz r6 = new zzhiz("REPORT", 13, 13);
        zzn = r6;
        zzhiz r4 = new zzhiz("SCRIPT", 14, 14);
        zzo = r4;
        zzhiz r2 = new zzhiz("SERVICE_WORKER", 15, 15);
        zzp = r2;
        zzhiz r16 = new zzhiz("SHARED_WORKER", 16, 16);
        zzq = r16;
        zzhiz r17 = new zzhiz("STYLE", 17, 17);
        zzr = r17;
        zzhiz r18 = new zzhiz("TRACK", 18, 18);
        zzs = r18;
        zzhiz r19 = new zzhiz("VIDEO", 19, 19);
        zzt = r19;
        zzhiz r20 = new zzhiz("WEB_BUNDLE", 20, 20);
        zzu = r20;
        zzhiz r21 = new zzhiz("WORKER", 21, 21);
        zzv = r21;
        zzhiz r22 = new zzhiz("XSLT", 22, 22);
        zzw = r22;
        zzhiz r23 = new zzhiz("FENCED_FRAME", 23, 23);
        zzx = r23;
        zzhiz r24 = new zzhiz("WEB_IDENTITY", 24, 24);
        zzy = r24;
        zzhiz r25 = new zzhiz("DICTIONARY", 25, 25);
        zzz = r25;
        zzhiz r26 = new zzhiz("SPECULATION_RULES", 26, 26);
        zzA = r26;
        zzhiz r27 = new zzhiz("JSON", 27, 27);
        zzB = r27;
        zzhiz r28 = new zzhiz("SHARED_STORAGE_WORKLET", 28, 28);
        zzC = r28;
        zzE = new zzhiz[]{r0, r1, r3, r5, r7, r9, r11, r13, r15, r14, r12, r10, r8, r6, r4, r2, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28};
        zzD = new zzhix();
    }

    private zzhiz(String r1, int r2, int r3) {
        super(r1, r2);
        this.zzF = r3;
    }

    public static zzhiz[] values() {
        return (zzhiz[]) zzE.clone();
    }

    public static zzhiz zzb(int r0) {
        switch(r0) {
            case 0: goto L62;
            case 1: goto L60;
            case 2: goto L58;
            case 3: goto L56;
            case 4: goto L54;
            case 5: goto L52;
            case 6: goto L50;
            case 7: goto L48;
            case 8: goto L46;
            case 9: goto L44;
            case 10: goto L42;
            case 11: goto L40;
            case 12: goto L38;
            case 13: goto L36;
            case 14: goto L34;
            case 15: goto L32;
            case 16: goto L30;
            case 17: goto L28;
            case 18: goto L26;
            case 19: goto L24;
            case 20: goto L22;
            case 21: goto L20;
            case 22: goto L18;
            case 23: goto L16;
            case 24: goto L14;
            case 25: goto L12;
            case 26: goto L10;
            case 27: goto L8;
            case 28: goto L6;
            default: goto L3;
        };
    L3:
        return null;
    L6:
        return zzC;
    L8:
        return zzB;
    L10:
        return zzA;
    L12:
        return zzz;
    L14:
        return zzy;
    L16:
        return zzx;
    L18:
        return zzw;
    L20:
        return zzv;
    L22:
        return zzu;
    L24:
        return zzt;
    L26:
        return zzs;
    L28:
        return zzr;
    L30:
        return zzq;
    L32:
        return zzp;
    L34:
        return zzo;
    L36:
        return zzn;
    L38:
        return zzm;
    L40:
        return zzl;
    L42:
        return zzk;
    L44:
        return zzj;
    L46:
        return zzi;
    L48:
        return zzh;
    L50:
        return zzg;
    L52:
        return zzf;
    L54:
        return zze;
    L56:
        return zzd;
    L58:
        return zzc;
    L60:
        return zzb;
    L62:
        return zza;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.zzF);
    }

    @Override // com.google.android.gms.internal.ads.zzhbs
    public final int zza() {
        return this.zzF;
    }
}
