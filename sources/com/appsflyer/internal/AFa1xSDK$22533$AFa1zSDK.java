package com.appsflyer.internal;

/* JADX INFO: loaded from: classes.dex */
public final enum AFa1xSDK$22533$AFa1zSDK extends Enum<AFa1xSDK$22533$AFa1zSDK> {
    public static final AFa1xSDK$22533$AFa1zSDK AFInAppEventParameterName = null;
    public static final AFa1xSDK$22533$AFa1zSDK valueOf = null;
    private static final /* synthetic */ AFa1xSDK$22533$AFa1zSDK[] values = null;
    public String AFInAppEventType;

    static {
        AFa1xSDK$22533$AFa1zSDK r0 = new AFa1xSDK$22533$AFa1zSDK("HOOKING", 0, "hk");
        AFInAppEventParameterName = r0;
        AFa1xSDK$22533$AFa1zSDK r1 = new AFa1xSDK$22533$AFa1zSDK("DEBUGGABLE", 1, "dbg");
        valueOf = r1;
        values = new AFa1xSDK$22533$AFa1zSDK[]{r0, r1};
    }

    private AFa1xSDK$22533$AFa1zSDK(String r1, int r2, String r3) {
        super(r1, r2);
        this.AFInAppEventType = r3;
    }

    public static AFa1xSDK$22533$AFa1zSDK valueOf(String r1) {
        return (AFa1xSDK$22533$AFa1zSDK) Enum.valueOf(AFa1xSDK$22533$AFa1zSDK.class, r1);
    }

    public static AFa1xSDK$22533$AFa1zSDK[] values() {
        return (AFa1xSDK$22533$AFa1zSDK[]) values.clone();
    }
}
