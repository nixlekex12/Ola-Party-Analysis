package com.appsflyer.internal;

/* JADX INFO: loaded from: classes.dex */
public final enum AFf1ySDK extends Enum<AFf1ySDK> {
    private static final /* synthetic */ AFf1ySDK[] AFKeystoreWrapper = null;
    public static final AFf1ySDK valueOf = null;
    public static final AFf1ySDK values = null;

    static {
        AFf1ySDK r0 = new AFf1ySDK("DEFAULT", 0);
        values = r0;
        AFf1ySDK r1 = new AFf1ySDK("CUSTOM", 1);
        valueOf = r1;
        AFKeystoreWrapper = new AFf1ySDK[]{r0, r1};
    }

    private AFf1ySDK(String r1, int r2) {
        super(r1, r2);
    }

    public static AFf1ySDK valueOf(String r1) {
        return (AFf1ySDK) Enum.valueOf(AFf1ySDK.class, r1);
    }

    public static AFf1ySDK[] values() {
        return (AFf1ySDK[]) AFKeystoreWrapper.clone();
    }
}
