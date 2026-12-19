package com.bytedance.sdk.openadsdk.common;

import com.bytedance.sdk.openadsdk.api.PAGLoadListener;
import com.bytedance.sdk.openadsdk.api.factory.ISDKTypeFactory;
import com.bytedance.sdk.openadsdk.api.factory.SDKTypeConfig;
import com.inmobi.commons.core.configs.AdConfig;

/* JADX INFO: loaded from: classes2.dex */
public class vG {
    private static boolean pvs;

    static {
    }

    public static ISDKTypeFactory pvs(PAGLoadListener r3) {
        if (pvs == false) goto L7;
        if (r3 == null) goto L6;
        r3.onError(-1, "SDK disable");
    L6:
        return null;
    L7:
        ISDKTypeFactory r0 = SDKTypeConfig.getSdkTypeFactory();
        if (r0 != null) goto L12;
        if (r3 == null) goto L11;
        r3.onError(AdConfig.DEFAULT_AD_QUALITY_RETRY_INTERVAL, "SDK load ad factory should not be null");
    L11:
        return null;
    L12:
        return r0;
    }

    public static void pvs(boolean r0) {
        pvs = r0;
    }

    public static boolean pvs() {
        return pvs;
    }
}
