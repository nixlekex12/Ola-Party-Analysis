package com.appsflyer.internal;

/* JADX INFO: loaded from: classes.dex */
public final enum AFe1mSDK extends Enum<AFe1mSDK> {
    public static final AFe1mSDK AFInAppEventParameterName = null;
    public static final AFe1mSDK AFInAppEventType = null;
    private static final /* synthetic */ AFe1mSDK[] AFKeystoreWrapper = null;
    public static final AFe1mSDK valueOf = null;
    public static final AFe1mSDK values = null;

    static {
        AFe1mSDK r0 = new AFe1mSDK("onReceive", 0);
        AFInAppEventParameterName = r0;
        AFe1mSDK r1 = new AFe1mSDK("logSession", 1);
        AFInAppEventType = r1;
        AFe1mSDK r3 = new AFe1mSDK("logEvent", 2);
        valueOf = r3;
        AFe1mSDK r5 = new AFe1mSDK("setCustomerIdAndLogSession", 3);
        values = r5;
        AFKeystoreWrapper = new AFe1mSDK[]{r0, r1, r3, r5};
    }

    private AFe1mSDK(String r1, int r2) {
        super(r1, r2);
    }

    public static AFe1mSDK valueOf(String r1) {
        return (AFe1mSDK) Enum.valueOf(AFe1mSDK.class, r1);
    }

    public static AFe1mSDK[] values() {
        return (AFe1mSDK[]) AFKeystoreWrapper.clone();
    }
}
