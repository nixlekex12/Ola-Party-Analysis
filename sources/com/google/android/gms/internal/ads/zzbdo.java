package com.google.android.gms.internal.ads;

import com.google.android.gms.location.LocationRequest;
import com.huawei.hms.android.HwBuildEx;

/* JADX INFO: loaded from: classes3.dex */
public final enum zzbdo extends Enum implements zzhbs {
    public static final zzbdo zzA = null;
    public static final zzbdo zzB = null;
    public static final zzbdo zzC = null;
    public static final zzbdo zzD = null;
    public static final zzbdo zzE = null;
    public static final zzbdo zzF = null;
    public static final zzbdo zzG = null;
    public static final zzbdo zzH = null;
    public static final zzbdo zzI = null;
    public static final zzbdo zzJ = null;
    public static final zzbdo zzK = null;
    public static final zzbdo zzL = null;
    public static final zzbdo zzM = null;
    public static final zzbdo zzN = null;
    public static final zzbdo zzO = null;
    public static final zzbdo zzP = null;
    public static final zzbdo zzQ = null;
    public static final zzbdo zzR = null;
    public static final zzbdo zzS = null;
    public static final zzbdo zzT = null;
    public static final zzbdo zzU = null;
    public static final zzbdo zzV = null;
    private static final zzhbt zzW = null;
    private static final /* synthetic */ zzbdo[] zzX = null;
    public static final zzbdo zza = null;
    public static final zzbdo zzb = null;
    public static final zzbdo zzc = null;
    public static final zzbdo zzd = null;
    public static final zzbdo zze = null;
    public static final zzbdo zzf = null;
    public static final zzbdo zzg = null;
    public static final zzbdo zzh = null;
    public static final zzbdo zzi = null;
    public static final zzbdo zzj = null;
    public static final zzbdo zzk = null;
    public static final zzbdo zzl = null;
    public static final zzbdo zzm = null;
    public static final zzbdo zzn = null;
    public static final zzbdo zzo = null;
    public static final zzbdo zzp = null;
    public static final zzbdo zzq = null;
    public static final zzbdo zzr = null;
    public static final zzbdo zzs = null;
    public static final zzbdo zzt = null;
    public static final zzbdo zzu = null;
    public static final zzbdo zzv = null;
    public static final zzbdo zzw = null;
    public static final zzbdo zzx = null;
    public static final zzbdo zzy = null;
    public static final zzbdo zzz = null;
    private final int zzY;

    static {
        zzbdo r0 = new zzbdo("UNKNOWN_EVENT_TYPE", 0, 0);
        zza = r0;
        zzbdo r1 = new zzbdo("AD_REQUEST", 1, 1);
        zzb = r1;
        zzbdo r3 = new zzbdo("AD_LOADED", 2, 2);
        zzc = r3;
        zzbdo r5 = new zzbdo("AD_IMPRESSION", 3, 5);
        zzd = r5;
        zzbdo r7 = new zzbdo("AD_FIRST_CLICK", 4, 6);
        zze = r7;
        zzbdo r10 = new zzbdo("AD_SUBSEQUENT_CLICK", 5, 7);
        zzf = r10;
        zzbdo r13 = new zzbdo("REQUEST_WILL_START", 6, 8);
        zzg = r13;
        zzbdo r15 = new zzbdo("REQUEST_DID_END", 7, 9);
        zzh = r15;
        zzbdo r12 = new zzbdo("REQUEST_WILL_UPDATE_SIGNALS", 8, 10);
        zzi = r12;
        zzbdo r14 = new zzbdo("REQUEST_DID_UPDATE_SIGNALS", 9, 11);
        zzj = r14;
        zzbdo r9 = new zzbdo("REQUEST_WILL_BUILD_URL", 10, 12);
        zzk = r9;
        zzbdo r6 = new zzbdo("REQUEST_DID_BUILD_URL", 11, 13);
        zzl = r6;
        zzbdo r4 = new zzbdo("REQUEST_WILL_MAKE_NETWORK_REQUEST", 12, 14);
        zzm = r4;
        zzbdo r2 = new zzbdo("REQUEST_DID_RECEIVE_NETWORK_RESPONSE", 13, 15);
        zzn = r2;
        zzbdo r8 = new zzbdo("REQUEST_WILL_PROCESS_RESPONSE", 14, 16);
        zzo = r8;
        zzbdo r11 = new zzbdo("REQUEST_DID_PROCESS_RESPONSE", 15, 17);
        zzp = r11;
        zzbdo r16 = new zzbdo("REQUEST_WILL_RENDER", 16, 18);
        zzq = r16;
        zzbdo r17 = new zzbdo("REQUEST_DID_RENDER", 17, 19);
        zzr = r17;
        zzbdo r18 = new zzbdo("AD_FAILED_TO_LOAD", 18, 3);
        zzs = r18;
        zzbdo r19 = new zzbdo("AD_FAILED_TO_LOAD_NO_FILL", 19, 4);
        zzt = r19;
        zzbdo r20 = new zzbdo("AD_FAILED_TO_LOAD_INVALID_REQUEST", 20, 100);
        zzu = r20;
        zzbdo r21 = new zzbdo("AD_FAILED_TO_LOAD_NETWORK_ERROR", 21, 101);
        zzv = r21;
        zzbdo r22 = new zzbdo("AD_FAILED_TO_LOAD_TIMEOUT", 22, LocationRequest.PRIORITY_BALANCED_POWER_ACCURACY);
        zzw = r22;
        zzbdo r23 = new zzbdo("AD_FAILED_TO_LOAD_CANCELLED", 23, 103);
        zzx = r23;
        zzbdo r24 = new zzbdo("AD_FAILED_TO_LOAD_NO_ERROR", 24, LocationRequest.PRIORITY_LOW_POWER);
        zzy = r24;
        zzbdo r25 = new zzbdo("AD_FAILED_TO_LOAD_NOT_FOUND", 25, LocationRequest.PRIORITY_NO_POWER);
        zzz = r25;
        zzbdo r26 = new zzbdo("REQUEST_WILL_UPDATE_GMS_SIGNALS", 26, 1000);
        zzA = r26;
        zzbdo r27 = new zzbdo("REQUEST_DID_UPDATE_GMS_SIGNALS", 27, 1001);
        zzB = r27;
        zzbdo r28 = new zzbdo("REQUEST_FAILED_TO_UPDATE_GMS_SIGNALS", 28, 1002);
        zzC = r28;
        zzbdo r29 = new zzbdo("REQUEST_FAILED_TO_BUILD_URL", 29, 1003);
        zzD = r29;
        zzbdo r30 = new zzbdo("REQUEST_FAILED_TO_MAKE_NETWORK_REQUEST", 30, 1004);
        zzE = r30;
        zzbdo r31 = new zzbdo("REQUEST_FAILED_TO_PROCESS_RESPONSE", 31, 1005);
        zzF = r31;
        zzbdo r32 = new zzbdo("REQUEST_FAILED_TO_UPDATE_SIGNALS", 32, 1006);
        zzG = r32;
        zzbdo r33 = new zzbdo("REQUEST_FAILED_TO_RENDER", 33, 1007);
        zzH = r33;
        zzbdo r34 = new zzbdo("REQUEST_IS_PREFETCH", 34, 1100);
        zzI = r34;
        zzbdo r35 = new zzbdo("REQUEST_SAVED_TO_CACHE", 35, 1101);
        zzJ = r35;
        zzbdo r36 = new zzbdo("REQUEST_LOADED_FROM_CACHE", 36, 1102);
        zzK = r36;
        zzbdo r37 = new zzbdo("REQUEST_PREFETCH_INTERCEPTED", 37, 1103);
        zzL = r37;
        zzbdo r38 = new zzbdo("REQUESTED_CACHE_KEY_FROM_SERVICE_SUCCEEDED", 38, 1104);
        zzM = r38;
        zzbdo r39 = new zzbdo("REQUESTED_CACHE_KEY_FROM_SERVICE_FAILED", 39, 1105);
        zzN = r39;
        zzbdo r40 = new zzbdo("NOTIFIED_CACHE_HIT_TO_SERVICE_SUCCEEDED", 40, 1106);
        zzO = r40;
        zzbdo r41 = new zzbdo("NOTIFIED_CACHE_HIT_TO_SERVICE_FAILED", 41, 1107);
        zzP = r41;
        zzbdo r42 = new zzbdo("REQUEST_FAILED_TO_LOAD_FROM_CACHE", 42, 1108);
        zzQ = r42;
        zzbdo r43 = new zzbdo("BANNER_SIZE_INVALID", 43, HwBuildEx.VersionCodes.CUR_DEVELOPMENT);
        zzR = r43;
        zzbdo r44 = new zzbdo("BANNER_SIZE_VALID", 44, 10001);
        zzS = r44;
        zzbdo r45 = new zzbdo("ANDROID_WEBVIEW_CRASH", 45, 10002);
        zzT = r45;
        zzbdo r46 = new zzbdo("OFFLINE_UPLOAD", 46, 10003);
        zzU = r46;
        zzbdo r47 = new zzbdo("DELAY_PAGE_LOAD_CANCELLED_AD", 47, 10004);
        zzV = r47;
        zzX = new zzbdo[]{r0, r1, r3, r5, r7, r10, r13, r15, r12, r14, r9, r6, r4, r2, r8, r11, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35, r36, r37, r38, r39, r40, r41, r42, r43, r44, r45, r46, r47};
        zzW = new zzbdn();
    }

    private zzbdo(String r1, int r2, int r3) {
        super(r1, r2);
        this.zzY = r3;
    }

    public static zzbdo[] values() {
        return (zzbdo[]) zzX.clone();
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.zzY);
    }

    @Override // com.google.android.gms.internal.ads.zzhbs
    public final int zza() {
        return this.zzY;
    }
}
