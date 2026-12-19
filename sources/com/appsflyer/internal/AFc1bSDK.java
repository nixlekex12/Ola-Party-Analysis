package com.appsflyer.internal;

/* JADX INFO: loaded from: classes.dex */
public final enum AFc1bSDK extends Enum<AFc1bSDK> {
    private static final /* synthetic */ AFc1bSDK[] AFInAppEventParameterName = null;
    public static final AFc1bSDK AFInAppEventType = null;
    public static final AFc1bSDK AFKeystoreWrapper = null;
    public static final AFc1bSDK values = null;

    static {
        AFc1bSDK r0 = new AFc1bSDK("SUCCESS", 0);
        AFInAppEventType = r0;
        AFc1bSDK r1 = new AFc1bSDK("FAILURE", 1);
        values = r1;
        AFc1bSDK r3 = new AFc1bSDK("TIMEOUT", 2);
        AFKeystoreWrapper = r3;
        AFInAppEventParameterName = new AFc1bSDK[]{r0, r1, r3};
    }

    private AFc1bSDK(String r1, int r2) {
        super(r1, r2);
    }

    public static AFc1bSDK valueOf(String r1) {
        return (AFc1bSDK) Enum.valueOf(AFc1bSDK.class, r1);
    }

    public static AFc1bSDK[] values() {
        return (AFc1bSDK[]) AFInAppEventParameterName.clone();
    }
}
