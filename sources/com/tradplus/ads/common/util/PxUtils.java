package com.tradplus.ads.common.util;

import android.content.Context;
import android.util.TypedValue;

/* JADX INFO: loaded from: classes4.dex */
public class PxUtils {
    public PxUtils() {
    }

    public static int dpToPx(Context r1, int r2) {
        return (int) TypedValue.applyDimension(1, r2, r1.getApplicationContext().getResources().getDisplayMetrics());
    }

    public static int getDeviceHeightInPixel(Context r0) {
        return r0.getApplicationContext().getResources().getDisplayMetrics().heightPixels;
    }

    public static int getDeviceWidthInPixel(Context r0) {
        return r0.getApplicationContext().getResources().getDisplayMetrics().widthPixels;
    }

    public static int pxToDp(Context r0, int r1) {
        return (int) ((r1 / r0.getApplicationContext().getResources().getDisplayMetrics().density) + 0.5f);
    }

    private int sp2px(Context r2, int r3) {
        return (int) TypedValue.applyDimension(2, r3, r2.getResources().getDisplayMetrics());
    }
}
