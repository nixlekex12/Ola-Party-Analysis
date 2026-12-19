package com.appsflyer.internal;

/* JADX INFO: loaded from: classes.dex */
public final enum AFd1tSDK extends Enum<AFd1tSDK> {
    public static final AFd1tSDK AFInAppEventParameterName = null;
    public static final AFd1tSDK AFInAppEventType = null;
    public static final AFd1tSDK AFKeystoreWrapper = null;
    public static final AFd1tSDK AFLogger = null;
    public static final AFd1tSDK AFLogger$LogLevel = null;
    public static final AFd1tSDK AFVersionDeclaration = null;
    public static final AFd1tSDK AppsFlyer2dXConversionCallback = null;
    public static final AFd1tSDK afDebugLog = null;
    public static final AFd1tSDK afErrorLog = null;
    public static final AFd1tSDK afErrorLogForExcManagerOnly = null;
    public static final AFd1tSDK afInfoLog = null;
    public static final AFd1tSDK afRDLog = null;
    public static final AFd1tSDK afWarnLog = null;
    public static final AFd1tSDK getLevel = null;
    public static final AFd1tSDK init = null;
    private static final /* synthetic */ AFd1tSDK[] onAttributionFailureNative = null;
    public static final AFd1tSDK onInstallConversionDataLoadedNative = null;
    public static final AFd1tSDK onInstallConversionFailureNative = null;
    public static final AFd1tSDK valueOf = null;
    public static final AFd1tSDK values = null;
    public final int onAppOpenAttributionNative;

    static {
        AFd1tSDK r0 = new AFd1tSDK("RC_CDN", 0, 1);
        valueOf = r0;
        AFd1tSDK r1 = new AFd1tSDK("LOAD_CACHE", 1, 2);
        AFInAppEventType = r1;
        AFd1tSDK r4 = new AFd1tSDK("CACHED_EVENT", 2, 2);
        AFInAppEventParameterName = r4;
        AFd1tSDK r6 = new AFd1tSDK("CONVERSION", 3, 2);
        values = r6;
        AFd1tSDK r7 = new AFd1tSDK("ONELINK", 4, 2);
        AFKeystoreWrapper = r7;
        AFd1tSDK r9 = new AFd1tSDK("DLSDK", 5, 2);
        AFLogger = r9;
        AFd1tSDK r11 = new AFd1tSDK("RESOLVE_ESP", 6, 2);
        afRDLog = r11;
        AFd1tSDK r13 = new AFd1tSDK("ATTR", 7, 2);
        afInfoLog = r13;
        AFd1tSDK r15 = new AFd1tSDK("GCDSDK", 8, 3);
        afDebugLog = r15;
        AFd1tSDK r14 = new AFd1tSDK("REGISTER", 9, 4);
        afErrorLog = r14;
        AFd1tSDK r12 = new AFd1tSDK("LAUNCH", 10, 4);
        getLevel = r12;
        AFd1tSDK r8 = new AFd1tSDK("INAPP", 11, 4);
        afErrorLogForExcManagerOnly = r8;
        AFd1tSDK r5 = new AFd1tSDK("PURCHASE_VALIDATE", 12, 4);
        AFVersionDeclaration = r5;
        AFd1tSDK r3 = new AFd1tSDK("SDK_SERVICES", 13, 4);
        afWarnLog = r3;
        AFd1tSDK r2 = new AFd1tSDK("STATS", 14, 4);
        AFLogger$LogLevel = r2;
        AFd1tSDK r10 = new AFd1tSDK("IMPRESSIONS", 15, 4);
        AppsFlyer2dXConversionCallback = r10;
        AFd1tSDK r16 = new AFd1tSDK("MONITORSDK", 16, 4);
        onInstallConversionFailureNative = r16;
        AFd1tSDK r17 = new AFd1tSDK("ARS_VALIDATE", 17, 4);
        onInstallConversionDataLoadedNative = r17;
        AFd1tSDK r18 = new AFd1tSDK("ADREVENUE", 18, 4);
        init = r18;
        onAttributionFailureNative = new AFd1tSDK[]{r0, r1, r4, r6, r7, r9, r11, r13, r15, r14, r12, r8, r5, r3, r2, r10, r16, r17, r18};
    }

    private AFd1tSDK(String r1, int r2, int r3) {
        super(r1, r2);
        this.onAppOpenAttributionNative = r3;
    }

    public static AFd1tSDK valueOf(String r1) {
        return (AFd1tSDK) Enum.valueOf(AFd1tSDK.class, r1);
    }

    public static AFd1tSDK[] values() {
        return (AFd1tSDK[]) onAttributionFailureNative.clone();
    }
}
