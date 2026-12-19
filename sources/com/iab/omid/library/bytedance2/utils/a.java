package com.iab.omid.library.bytedance2.utils;

import android.app.UiModeManager;
import android.content.Context;
import com.iab.omid.library.bytedance2.adsession.DeviceCategory;

/* JADX INFO: loaded from: classes4.dex */
public final class a {
    private static UiModeManager a;

    static {
    }

    public static DeviceCategory a() {
        int r0 = a.getCurrentModeType();
        if (r0 == 1) goto L11;
        if (r0 == 4) goto L9;
        return DeviceCategory.OTHER;
    L9:
        return DeviceCategory.CTV;
    L11:
        return DeviceCategory.MOBILE;
    }

    public static void a(Context r1) {
        if (r1 == null) goto L5;
        a = (UiModeManager) r1.getSystemService("uimode");
        return;
    }
}
