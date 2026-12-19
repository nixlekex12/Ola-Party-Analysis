package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
public final enum zzdul extends Enum {
    public static final zzdul zza = null;
    public static final zzdul zzb = null;
    public static final zzdul zzc = null;
    public static final zzdul zzd = null;
    public static final zzdul zze = null;
    public static final zzdul zzf = null;
    public static final zzdul zzg = null;
    public static final zzdul zzh = null;
    public static final zzdul zzi = null;
    public static final zzdul zzj = null;
    public static final zzdul zzk = null;
    public static final zzdul zzl = null;
    public static final zzdul zzm = null;
    public static final zzdul zzn = null;
    private static final /* synthetic */ zzdul[] zzo = null;
    private final String zzp;

    static {
        zzdul r0 = new zzdul("PUBLIC_API_CALL", 0, "api-call");
        zza = r0;
        zzdul r1 = new zzdul("DYNAMITE_ENTER", 1, "dynamite-enter");
        zzb = r1;
        zzdul r3 = new zzdul("CLIENT_SIGNALS_START", 2, "client-signals-start");
        zzc = r3;
        zzdul r5 = new zzdul("CLIENT_SIGNALS_END", 3, "client-signals-end");
        zzd = r5;
        zzdul r7 = new zzdul("SERVICE_CONNECTED", 4, "service-connected");
        zze = r7;
        zzdul r9 = new zzdul("GMS_SIGNALS_START", 5, "gms-signals-start");
        zzf = r9;
        zzdul r11 = new zzdul("GMS_SIGNALS_END", 6, "gms-signals-end");
        zzg = r11;
        zzdul r13 = new zzdul("GET_SIGNALS_SDKCORE_START", 7, "get-signals-sdkcore-start");
        zzh = r13;
        zzdul r12 = new zzdul("GET_SIGNALS_SDKCORE_END", 8, "get-signals-sdkcore-end");
        zzi = r12;
        zzdul r10 = new zzdul("GET_AD_DICTIONARY_SDKCORE_START", 9, "get-ad-dictionary-sdkcore-start");
        zzj = r10;
        zzdul r8 = new zzdul("GET_AD_DICTIONARY_SDKCORE_END", 10, "get-ad-dictionary-sdkcore-end");
        zzk = r8;
        zzdul r6 = new zzdul("HTTP_RESPONSE_READY", 11, "http-response-ready");
        zzl = r6;
        zzdul r4 = new zzdul("SERVER_RESPONSE_PARSE_START", 12, "server-response-parse-start");
        zzm = r4;
        zzdul r2 = new zzdul("PUBLIC_API_CALLBACK", 13, "public-api-callback");
        zzn = r2;
        zzo = new zzdul[]{r0, r1, r3, r5, r7, r9, r11, r13, r12, r10, r8, r6, r4, r2};
    }

    private zzdul(String r1, int r2, String r3) {
        super(r1, r2);
        this.zzp = r3;
    }

    public static zzdul[] values() {
        return (zzdul[]) zzo.clone();
    }

    public final String zza() {
        return this.zzp;
    }
}
