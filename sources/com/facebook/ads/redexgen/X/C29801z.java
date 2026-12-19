package com.facebook.ads.redexgen.X;

import com.facebook.ads.AdSettings;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.1z, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public /* synthetic */ class C29801z {
    public static final /* synthetic */ int[] A00 = null;

    static {
        int[] r2 = new int[AdSettings.IntegrationErrorMode.values().length];
        A00 = r2;
        r2[AdSettings.IntegrationErrorMode.INTEGRATION_ERROR_CRASH_DEBUG_MODE.ordinal()] = 1;     // Catch: NoSuchFieldError -> L6
    L8:
        A00[AdSettings.IntegrationErrorMode.INTEGRATION_ERROR_CALLBACK_MODE.ordinal()] = 2;     // Catch: NoSuchFieldError -> L7
        return;
    }
}
