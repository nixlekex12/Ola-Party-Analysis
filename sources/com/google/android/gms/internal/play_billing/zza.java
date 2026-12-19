package com.google.android.gms.internal.play_billing;

/* JADX INFO: loaded from: classes3.dex */
final enum zza extends Enum {
    public static final zza zza = null;
    public static final zza zzb = null;
    public static final zza zzc = null;
    public static final zza zzd = null;
    public static final zza zze = null;
    public static final zza zzf = null;
    public static final zza zzg = null;
    public static final zza zzh = null;
    public static final zza zzi = null;
    public static final zza zzj = null;
    public static final zza zzk = null;
    public static final zza zzl = null;
    public static final zza zzm = null;
    public static final zza zzn = null;
    public static final zza zzo = null;
    private static final zzx zzp = null;
    private static final /* synthetic */ zza[] zzq = null;
    private final int zzr;

    static {
        zza r0 = new zza("RESPONSE_CODE_UNSPECIFIED", 0, -999);
        zza = r0;
        zza r1 = new zza("SERVICE_TIMEOUT", 1, -3);
        zzb = r1;
        zza r3 = new zza("FEATURE_NOT_SUPPORTED", 2, -2);
        zzc = r3;
        zza r5 = new zza("SERVICE_DISCONNECTED", 3, -1);
        zzd = r5;
        zza r7 = new zza("OK", 4, 0);
        zze = r7;
        zza r9 = new zza("USER_CANCELED", 5, 1);
        zzf = r9;
        zza r11 = new zza("SERVICE_UNAVAILABLE", 6, 2);
        zzg = r11;
        zza r13 = new zza("BILLING_UNAVAILABLE", 7, 3);
        zzh = r13;
        zza r15 = new zza("ITEM_UNAVAILABLE", 8, 4);
        zzi = r15;
        zza r8 = new zza("DEVELOPER_ERROR", 9, 5);
        zzj = r8;
        zza r10 = new zza("ERROR", 10, 6);
        zzk = r10;
        zza r2 = new zza("ITEM_ALREADY_OWNED", 11, 7);
        zzl = r2;
        zza r12 = new zza("ITEM_NOT_OWNED", 12, 8);
        zzm = r12;
        zza r6 = new zza("EXPIRED_OFFER_TOKEN", 13, 11);
        zzn = r6;
        zza r4 = new zza("NETWORK_ERROR", 14, 12);
        zzo = r4;
        int r14 = 0;
        zzq = new zza[]{r0, r1, r3, r5, r7, r9, r11, r13, r15, r8, r10, r2, r12, r6, r4};
        zzw r16 = new zzw();
        zza[] r17 = values();
        int r18 = r17.length;
    L3:
        if (r14 >= r18) goto L5;
        zza r19 = r17[r14];
        r16.zza(Integer.valueOf(r19.zzr), r19);
        r14 = r14 + 1;
        goto L3
    L5:
        zzp = r16.zzb();
    }

    private zza(String r1, int r2, int r3) {
        super(r1, r2);
        this.zzr = r3;
    }

    public static zza[] values() {
        return (zza[]) zzq.clone();
    }

    static zza zza(int r2) {
        zzx r0 = zzp;
        Integer r3 = Integer.valueOf(r2);
        if (r0.containsKey(r3) == true) goto L7;
        return zza;
    L7:
        return (zza) r0.get(r3);
    }
}
