package com.appsflyer.internal;

/* JADX INFO: loaded from: classes.dex */
public final enum AFd1aSDK extends Enum<AFd1aSDK> {
    private static final /* synthetic */ AFd1aSDK[] AFInAppEventParameterName = null;
    public static final AFd1aSDK AFKeystoreWrapper = null;
    public static final AFd1aSDK valueOf = null;
    public static final AFd1aSDK values = null;

    static {
        AFd1aSDK r0 = new AFd1aSDK("SUCCESS", 0);
        values = r0;
        AFd1aSDK r1 = new AFd1aSDK("USE_CACHED", 1);
        valueOf = r1;
        AFd1aSDK r3 = new AFd1aSDK("FAILURE", 2);
        AFKeystoreWrapper = r3;
        AFInAppEventParameterName = new AFd1aSDK[]{r0, r1, r3};
    }

    private AFd1aSDK(String r1, int r2) {
        super(r1, r2);
    }

    public static AFd1aSDK valueOf(String r1) {
        return (AFd1aSDK) Enum.valueOf(AFd1aSDK.class, r1);
    }

    public static AFd1aSDK[] values() {
        return (AFd1aSDK[]) AFInAppEventParameterName.clone();
    }
}
