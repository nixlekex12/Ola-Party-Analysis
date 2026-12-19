package com.appsflyer.internal;

/* JADX INFO: loaded from: classes.dex */
public final enum AFa1xSDK$22533$AFa1wSDK extends Enum<AFa1xSDK$22533$AFa1wSDK> {
    public static final AFa1xSDK$22533$AFa1wSDK AFInAppEventParameterName = null;
    public static final AFa1xSDK$22533$AFa1wSDK AFInAppEventType = null;
    private static final /* synthetic */ AFa1xSDK$22533$AFa1wSDK[] values = null;
    public String valueOf;

    static {
        AFa1xSDK$22533$AFa1wSDK r0 = new AFa1xSDK$22533$AFa1wSDK("XPOSED", 0, "xps");
        AFInAppEventType = r0;
        AFa1xSDK$22533$AFa1wSDK r1 = new AFa1xSDK$22533$AFa1wSDK("FRIDA", 1, "frd");
        AFInAppEventParameterName = r1;
        values = new AFa1xSDK$22533$AFa1wSDK[]{r0, r1};
    }

    private AFa1xSDK$22533$AFa1wSDK(String r1, int r2, String r3) {
        super(r1, r2);
        this.valueOf = r3;
    }

    public static AFa1xSDK$22533$AFa1wSDK valueOf(String r1) {
        return (AFa1xSDK$22533$AFa1wSDK) Enum.valueOf(AFa1xSDK$22533$AFa1wSDK.class, r1);
    }

    public static AFa1xSDK$22533$AFa1wSDK[] values() {
        return (AFa1xSDK$22533$AFa1wSDK[]) values.clone();
    }
}
