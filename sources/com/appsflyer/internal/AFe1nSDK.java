package com.appsflyer.internal;

/* JADX INFO: loaded from: classes.dex */
public final enum AFe1nSDK extends Enum<AFe1nSDK> {
    public static final AFe1nSDK AFInAppEventParameterName = null;
    public static final AFe1nSDK AFInAppEventType = null;
    private static final /* synthetic */ AFe1nSDK[] AFKeystoreWrapper = null;
    public static final AFe1nSDK valueOf = null;

    static {
        AFe1nSDK r0 = new AFe1nSDK("application", 0);
        AFInAppEventType = r0;
        AFe1nSDK r1 = new AFe1nSDK("activity", 1);
        valueOf = r1;
        AFe1nSDK r3 = new AFe1nSDK("other", 2);
        AFInAppEventParameterName = r3;
        AFKeystoreWrapper = new AFe1nSDK[]{r0, r1, r3};
    }

    private AFe1nSDK(String r1, int r2) {
        super(r1, r2);
    }

    public static AFe1nSDK valueOf(String r1) {
        return (AFe1nSDK) Enum.valueOf(AFe1nSDK.class, r1);
    }

    public static AFe1nSDK[] values() {
        return (AFe1nSDK[]) AFKeystoreWrapper.clone();
    }
}
