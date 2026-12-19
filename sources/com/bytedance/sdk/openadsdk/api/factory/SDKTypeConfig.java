package com.bytedance.sdk.openadsdk.api.factory;

import android.util.Log;

/* JADX INFO: loaded from: classes2.dex */
public class SDKTypeConfig {
    private static ISDKTypeFactory pvs;

    static {
    }

    public SDKTypeConfig() {
    }

    public static ISDKTypeFactory getSdkTypeFactory() {
        Log.i("SDKTypeConfig", "getSdkTypeFactory: ");
        return pvs;
    }

    public static void setSdkTypeFactory(ISDKTypeFactory r2) {
        Log.i("SDKTypeConfig", "setSdkTypeFactory: ");
        pvs = r2;
    }
}
