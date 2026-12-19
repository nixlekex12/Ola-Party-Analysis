package com.bytedance.sdk.open.tiktok.utils;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.Window;
import android.widget.LinearLayout;

/* JADX INFO: loaded from: classes2.dex */
public final class ViewUtils {
    private ViewUtils() {
        throw new IllegalStateException("no instance.");
    }

    private static View createStatusBarView(Activity r3, int r4) {
        View r0 = new View(r3);
        r0.setLayoutParams(new LinearLayout.LayoutParams(-1, getStatusBarHeight(r3)));
        r0.setBackgroundColor(r4);
        return r0;
    }

    public static int getStatusBarHeight(Context r4) {
        int r0 = r4.getResources().getIdentifier("status_bar_height", "dimen", "android");
        return r4.getResources().getDimensionPixelSize(r0);
    }

    public static void setStatusBarColor(Activity r0, int r1) {
        r0.getWindow().setStatusBarColor(r1);
    }

    public static void setTranslucentStatusBar(Activity r2) {
        Window r3 = r2.getWindow();
        r3.clearFlags(67108864);
        r3.getDecorView().setSystemUiVisibility(1280);
        r3.addFlags(Integer.MIN_VALUE);
        r3.setStatusBarColor(0);
    }
}
