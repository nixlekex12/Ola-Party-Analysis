package com.appsflyer.internal;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata
public final enum AFd1zSDK extends Enum<AFd1zSDK> {
    public static final AFd1zSDK AFInAppEventParameterName = null;
    private static final /* synthetic */ AFd1zSDK[] AFKeystoreWrapper = null;
    public static final AFd1zSDK valueOf = null;
    public static final AFd1zSDK values = null;

    @NotNull
    public final String AFInAppEventType;

    static {
        AFd1zSDK r0 = new AFd1zSDK("API", 0, "api");
        valueOf = r0;
        AFd1zSDK r1 = new AFd1zSDK("RC", 1, "rc");
        AFInAppEventParameterName = r1;
        AFd1zSDK r3 = new AFd1zSDK("DEFAULT", 2, "");
        values = r3;
        AFKeystoreWrapper = new AFd1zSDK[]{r0, r1, r3};
    }

    private AFd1zSDK(String r1, int r2, String r3) {
        super(r1, r2);
        this.AFInAppEventType = r3;
    }

    public static AFd1zSDK valueOf(String r1) {
        return (AFd1zSDK) Enum.valueOf(AFd1zSDK.class, r1);
    }

    public static AFd1zSDK[] values() {
        return (AFd1zSDK[]) AFKeystoreWrapper.clone();
    }
}
