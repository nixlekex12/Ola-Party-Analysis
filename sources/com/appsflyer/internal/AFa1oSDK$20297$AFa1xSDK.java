package com.appsflyer.internal;

/* JADX INFO: loaded from: classes.dex */
public final enum AFa1oSDK$20297$AFa1xSDK extends Enum<AFa1oSDK$20297$AFa1xSDK> {
    public static final AFa1oSDK$20297$AFa1xSDK AFInAppEventParameterName = null;
    public static final AFa1oSDK$20297$AFa1xSDK AFInAppEventType = null;
    public static final AFa1oSDK$20297$AFa1xSDK AFKeystoreWrapper = null;
    private static final /* synthetic */ AFa1oSDK$20297$AFa1xSDK[] afErrorLog = null;
    public static final AFa1oSDK$20297$AFa1xSDK afRDLog = null;
    public static final AFa1oSDK$20297$AFa1xSDK valueOf = null;
    public static final AFa1oSDK$20297$AFa1xSDK values = null;

    static {
        AFa1oSDK$20297$AFa1xSDK r0 = new AFa1oSDK$20297$AFa1xSDK("EMPTY_ARRAY", 0);
        values = r0;
        AFa1oSDK$20297$AFa1xSDK r1 = new AFa1oSDK$20297$AFa1xSDK("NONEMPTY_ARRAY", 1);
        valueOf = r1;
        AFa1oSDK$20297$AFa1xSDK r3 = new AFa1oSDK$20297$AFa1xSDK("EMPTY_OBJECT", 2);
        AFInAppEventParameterName = r3;
        AFa1oSDK$20297$AFa1xSDK r5 = new AFa1oSDK$20297$AFa1xSDK("DANGLING_KEY", 3);
        AFInAppEventType = r5;
        AFa1oSDK$20297$AFa1xSDK r7 = new AFa1oSDK$20297$AFa1xSDK("NONEMPTY_OBJECT", 4);
        AFKeystoreWrapper = r7;
        AFa1oSDK$20297$AFa1xSDK r9 = new AFa1oSDK$20297$AFa1xSDK("NULL", 5);
        afRDLog = r9;
        afErrorLog = new AFa1oSDK$20297$AFa1xSDK[]{r0, r1, r3, r5, r7, r9};
    }

    private AFa1oSDK$20297$AFa1xSDK(String r1, int r2) {
        super(r1, r2);
    }

    public static AFa1oSDK$20297$AFa1xSDK valueOf(String r1) {
        return (AFa1oSDK$20297$AFa1xSDK) Enum.valueOf(AFa1oSDK$20297$AFa1xSDK.class, r1);
    }

    public static AFa1oSDK$20297$AFa1xSDK[] values() {
        return (AFa1oSDK$20297$AFa1xSDK[]) afErrorLog.clone();
    }
}
