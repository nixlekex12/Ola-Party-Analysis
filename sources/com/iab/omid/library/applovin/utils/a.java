package com.iab.omid.library.applovin.utils;

import android.app.UiModeManager;
import android.content.Context;
import com.iab.omid.library.applovin.adsession.DeviceCategory;

/* JADX INFO: loaded from: classes4.dex */
public final class a {
    private static UiModeManager a;

    static {
    }

    public static DeviceCategory a() {
        UiModeManager r0 = a;
        if (r0 == null) goto L15;
        int r1 = r0.getCurrentModeType();
        if (r1 == 1) goto L13;
        if (r1 == 4) goto L11;
        return DeviceCategory.OTHER;
    L11:
        return DeviceCategory.CTV;
    L13:
        return DeviceCategory.MOBILE;
    L15:
        return DeviceCategory.OTHER;
    }

    public static void a(Context r1) {
        if (r1 == null) goto L5;
        a = (UiModeManager) r1.getSystemService("uimode");
        return;
    }
}
