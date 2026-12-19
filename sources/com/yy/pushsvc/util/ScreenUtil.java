package com.yy.pushsvc.util;

import android.content.Context;
import android.content.res.Resources;

/* JADX INFO: loaded from: classes10.dex */
public class ScreenUtil {
    public ScreenUtil() {
    }

    public static int dpToPx(float r1) {
        return (int) ((r1 * Resources.getSystem().getDisplayMetrics().density) + 0.5f);
    }

    public static boolean isLandscape(Context r1) {
        if (r1.getResources().getConfiguration().orientation != 2) goto L5;
        return true;
    L5:
        return false;
    }
}
