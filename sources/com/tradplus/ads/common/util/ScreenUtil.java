package com.tradplus.ads.common.util;

import android.app.Activity;
import android.content.Context;
import android.util.DisplayMetrics;
import android.util.Log;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;

/* JADX INFO: loaded from: classes4.dex */
public class ScreenUtil {
    public ScreenUtil() {
    }

    public static float getScreenDensity(Activity r1) {
        DisplayMetrics r0 = new DisplayMetrics();
        if (r1 == null) goto L6;
        r1.getWindowManager().getDefaultDisplay().getMetrics(r0);
        return r0.density;
    L6:
        Log.w("Tradplus", "getScreenDensity: Activity was null, so using default screen density.");
        return 160.0f;
    }

    public static RelativeLayout prepLayout(int r0, RelativeLayout r1, Context r2) {
        if (r1 != null) goto L4;
        r1 = new RelativeLayout(r2);
    L7:
        int r3 = 0;
        switch(r0) {
            case 0: goto L16;
            case 1: goto L15;
            case 2: goto L14;
            case 3: goto L13;
            case 4: goto L12;
            case 5: goto L11;
            case 6: goto L10;
            default: goto L17;
        };
    L10:
        r3 = 85;
        goto L17
    L11:
        r3 = 81;
        goto L17
    L12:
        r3 = 83;
        goto L17
    L13:
        r3 = 17;
        goto L17
    L14:
        r3 = 53;
        goto L17
    L15:
        r3 = 49;
        goto L17
    L16:
        r3 = 51;
    L17:
        r1.setGravity(r3);
        return r1;
    L4:
        FrameLayout r4 = (FrameLayout) r1.getParent();
        if (r4 == null) goto L7;
        r4.removeView(r1);
        goto L7
    }
}
