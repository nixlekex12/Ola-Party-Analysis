package com.google.android.gms.internal.ads;

import com.huawei.hms.framework.network.grs.GrsBaseInfo;

/* JADX INFO: loaded from: classes3.dex */
public final enum zzfqz extends Enum implements zzhbs {
    public static final zzfqz zzA = null;
    public static final zzfqz zzB = null;
    public static final zzfqz zzC = null;
    private static final zzhbt zzD = null;
    private static final /* synthetic */ zzfqz[] zzE = null;
    public static final zzfqz zza = null;
    public static final zzfqz zzb = null;
    public static final zzfqz zzc = null;
    public static final zzfqz zzd = null;
    public static final zzfqz zze = null;
    public static final zzfqz zzf = null;
    public static final zzfqz zzg = null;
    public static final zzfqz zzh = null;
    public static final zzfqz zzi = null;
    public static final zzfqz zzj = null;
    public static final zzfqz zzk = null;
    public static final zzfqz zzl = null;
    public static final zzfqz zzm = null;
    public static final zzfqz zzn = null;
    public static final zzfqz zzo = null;
    public static final zzfqz zzp = null;
    public static final zzfqz zzq = null;
    public static final zzfqz zzr = null;
    public static final zzfqz zzs = null;
    public static final zzfqz zzt = null;
    public static final zzfqz zzu = null;
    public static final zzfqz zzv = null;
    public static final zzfqz zzw = null;
    public static final zzfqz zzx = null;
    public static final zzfqz zzy = null;
    public static final zzfqz zzz = null;
    private final int zzF;

    static {
        zzfqz r0 = new zzfqz(GrsBaseInfo.CountryCodeSource.UNKNOWN, 0, 0);
        zza = r0;
        zzfqz r1 = new zzfqz("PROVIDENCE", 1, 1);
        zzb = r1;
        zzfqz r3 = new zzfqz("INTENT_OPERATION", 2, 2);
        zzc = r3;
        zzfqz r5 = new zzfqz("BROADCAST_RECEIVER", 3, 3);
        zzd = r5;
        zzfqz r7 = new zzfqz("CONTENT_PROVIDER", 4, 4);
        zze = r7;
        zzfqz r9 = new zzfqz("ACTIVITY", 5, 5);
        zzf = r9;
        zzfqz r11 = new zzfqz("SERVICE", 6, 6);
        zzg = r11;
        zzfqz r13 = new zzfqz("BINDER", 7, 7);
        zzh = r13;
        zzfqz r15 = new zzfqz("SYNC_ADAPTER", 8, 8);
        zzi = r15;
        zzfqz r14 = new zzfqz("GCM_TASK", 9, 9);
        zzj = r14;
        zzfqz r12 = new zzfqz("INTENT_SERVICE", 10, 10);
        zzk = r12;
        zzfqz r10 = new zzfqz("SERVICE_CONNECTION", 11, 11);
        zzl = r10;
        zzfqz r8 = new zzfqz("GCM_LISTENER", 12, 12);
        zzm = r8;
        zzfqz r6 = new zzfqz("CALLBACKS", 13, 13);
        zzn = r6;
        zzfqz r4 = new zzfqz("ALARM_LISTENER", 14, 14);
        zzo = r4;
        zzfqz r2 = new zzfqz("CUSTOM_EVENT_LOOP", 15, 15);
        zzp = r2;
        zzfqz r16 = new zzfqz("SENSOR_EVENT_LISTENER", 16, 16);
        zzq = r16;
        zzfqz r17 = new zzfqz("BLE_SCAN_CALLBACK", 17, 17);
        zzr = r17;
        zzfqz r18 = new zzfqz("BINDER_BY_INTERCEPTOR", 18, 18);
        zzs = r18;
        zzfqz r19 = new zzfqz("CONTENT_OBSERVER", 19, 19);
        zzt = r19;
        zzfqz r20 = new zzfqz("BACKUP_AGENT", 20, 20);
        zzu = r20;
        zzfqz r21 = new zzfqz("SLICE_PROVIDER", 21, 21);
        zzv = r21;
        zzfqz r22 = new zzfqz("LOCATION_LISTENER", 22, 22);
        zzw = r22;
        zzfqz r23 = new zzfqz("GMS_APPLICATION", 23, 23);
        zzx = r23;
        zzfqz r24 = new zzfqz("OAUTH", 24, 24);
        zzy = r24;
        zzfqz r25 = new zzfqz("LOCATION_CALLBACKS", 25, 25);
        zzz = r25;
        zzfqz r26 = new zzfqz("BT_ADAPTER", 26, 26);
        zzA = r26;
        zzfqz r27 = new zzfqz("NETWORK_CALLBACK", 27, 27);
        zzB = r27;
        zzfqz r28 = new zzfqz("JOB_SERVICE", 28, 28);
        zzC = r28;
        zzE = new zzfqz[]{r0, r1, r3, r5, r7, r9, r11, r13, r15, r14, r12, r10, r8, r6, r4, r2, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28};
        zzD = new zzfqy();
    }

    private zzfqz(String r1, int r2, int r3) {
        super(r1, r2);
        this.zzF = r3;
    }

    public static zzfqz[] values() {
        return (zzfqz[]) zzE.clone();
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
