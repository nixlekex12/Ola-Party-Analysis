package com.tp.adx.sdk.util;

import android.content.Context;
import android.util.TypedValue;
import com.tradplus.ads.base.util.PrivacyDataInfo;
import java.util.HashMap;

/* JADX INFO: loaded from: classes4.dex */
public class PxUtils {
    public PxUtils() {
    }

    public static int dpToPx(Context r1, int r2) {
        if (r1 != null) goto L6;
        return 0;
    L6:
        return (int) TypedValue.applyDimension(1, r2, r1.getApplicationContext().getResources().getDisplayMetrics());
    }

    public static int getDeviceHeightInPixel(Context r3) {
        HashMap<String, Boolean> r0 = PrivacyDataInfo.getInstance().getPrivacyDeviceParam();
        if (r0 != null) goto L5;
    L7:
        if (r3 != null) goto L10;
        return 0;
    L10:
        return r3.getApplicationContext().getResources().getDisplayMetrics().heightPixels;
    L5:
        if (r0.containsKey("screen_density") == false) goto L7;
        return 0;
    }

    public static int getDeviceWidthInPixel(Context r3) {
        HashMap<String, Boolean> r0 = PrivacyDataInfo.getInstance().getPrivacyDeviceParam();
        if (r0 != null) goto L5;
    L7:
        if (r3 != null) goto L10;
        return 0;
    L10:
        return r3.getApplicationContext().getResources().getDisplayMetrics().widthPixels;
    L5:
        if (r0.containsKey("screen_density") == false) goto L7;
        return 0;
    }

    public static int pxToDp(Context r3, int r4) {
        HashMap<String, Boolean> r0 = PrivacyDataInfo.getInstance().getPrivacyDeviceParam();
        if (r0 != null) goto L5;
    L7:
        if (r3 != null) goto L10;
        return 0;
    L10:
        return (int) ((r4 / r3.getApplicationContext().getResources().getDisplayMetrics().density) + 0.5f);
    L5:
        if (r0.containsKey("screen") == false) goto L7;
        return 0;
    }
}
