package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
public final enum zzfln extends Enum {
    public static final zzfln zzA = null;
    private static final /* synthetic */ zzfln[] zzB = null;
    public static final zzfln zza = null;
    public static final zzfln zzb = null;
    public static final zzfln zzc = null;
    public static final zzfln zzd = null;
    public static final zzfln zze = null;
    public static final zzfln zzf = null;
    public static final zzfln zzg = null;
    public static final zzfln zzh = null;
    public static final zzfln zzi = null;
    public static final zzfln zzj = null;
    public static final zzfln zzk = null;
    public static final zzfln zzl = null;
    public static final zzfln zzm = null;
    public static final zzfln zzn = null;
    public static final zzfln zzo = null;
    public static final zzfln zzp = null;
    public static final zzfln zzq = null;
    public static final zzfln zzr = null;
    public static final zzfln zzs = null;
    public static final zzfln zzt = null;
    public static final zzfln zzu = null;
    public static final zzfln zzv = null;
    public static final zzfln zzw = null;
    public static final zzfln zzx = null;
    public static final zzfln zzy = null;
    public static final zzfln zzz = null;
    private final String zzC;

    static {
        zzfln r0 = new zzfln("SIGNALS", 0, "signals");
        zza = r0;
        zzfln r1 = new zzfln("REQUEST_PARCEL", 1, "request-parcel");
        zzb = r1;
        zzfln r3 = new zzfln("SERVER_TRANSACTION", 2, "server-transaction");
        zzc = r3;
        zzfln r5 = new zzfln("RENDERER", 3, "renderer");
        zzd = r5;
        zzfln r7 = new zzfln("GMS_SIGNALS", 4, "gms-signals");
        zze = r7;
        zzfln r9 = new zzfln("AD_REQUEST", 5, "ad_request");
        zzf = r9;
        zzfln r11 = new zzfln("BUILD_URL", 6, "build-url");
        zzg = r11;
        zzfln r13 = new zzfln("PREPARE_HTTP_REQUEST", 7, "prepare-http-request");
        zzh = r13;
        zzfln r12 = new zzfln("HTTP", 8, "http");
        zzi = r12;
        zzfln r10 = new zzfln("PROXY", 9, "proxy");
        zzj = r10;
        zzfln r8 = new zzfln("PRE_PROCESS", 10, "preprocess");
        zzk = r8;
        zzfln r6 = new zzfln("GET_SIGNALS", 11, "get-signals");
        zzl = r6;
        zzfln r4 = new zzfln("JS_SIGNALS", 12, "js-signals");
        zzm = r4;
        zzfln r2 = new zzfln("RENDER_CONFIG_INIT", 13, "render-config-init");
        zzn = r2;
        zzfln r14 = new zzfln("RENDER_CONFIG_WATERFALL", 14, "render-config-waterfall");
        zzo = r14;
        zzfln r15 = new zzfln("RENDER_CONFIG_PARALLEL", 15, "render-config-parallel");
        zzp = r15;
        zzfln r16 = new zzfln("ADAPTER_LOAD_AD_SYN", 16, "adapter-load-ad-syn");
        zzq = r16;
        zzfln r17 = new zzfln("ADAPTER_LOAD_AD_ACK", 17, "adapter-load-ad-ack");
        zzr = r17;
        zzfln r18 = new zzfln("ADAPTER_WRAP_ADAPTER", 18, "wrap-adapter");
        zzs = r18;
        zzfln r19 = new zzfln("CUSTOM_RENDER_SYN", 19, "custom-render-syn");
        zzt = r19;
        zzfln r20 = new zzfln("CUSTOM_RENDER_ACK", 20, "custom-render-ack");
        zzu = r20;
        zzfln r21 = new zzfln("WEBVIEW_COOKIE", 21, "webview-cookie");
        zzv = r21;
        zzfln r22 = new zzfln("GENERATE_SIGNALS", 22, "generate-signals");
        zzw = r22;
        zzfln r23 = new zzfln("GET_CACHE_KEY", 23, "get-cache-key");
        zzx = r23;
        zzfln r24 = new zzfln("NOTIFY_CACHE_HIT", 24, "notify-cache-hit");
        zzy = r24;
        zzfln r25 = new zzfln("GET_URL_AND_CACHE_KEY", 25, "get-url-and-cache-key");
        zzz = r25;
        zzfln r26 = new zzfln("PRELOADED_LOADER", 26, "preloaded-loader");
        zzA = r26;
        zzB = new zzfln[]{r0, r1, r3, r5, r7, r9, r11, r13, r12, r10, r8, r6, r4, r2, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26};
    }

    private zzfln(String r1, int r2, String r3) {
        super(r1, r2);
        this.zzC = r3;
    }

    public static zzfln[] values() {
        return (zzfln[]) zzB.clone();
    }

    final String zza() {
        return this.zzC;
    }
}
