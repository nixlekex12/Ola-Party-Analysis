package com.tradplus.ads.common.util;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import com.tradplus.ads.base.util.PrivacyDataInfo;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes4.dex */
public class Views {
    private static final AtomicInteger sNextGeneratedId = null;

    static {
        sNextGeneratedId = new AtomicInteger(1);
    }

    public Views() {
    }

    public static int generateViewId() {
        if (PrivacyDataInfo.getInstance().getOSVersion() >= 17) goto L5;
    L6:
        AtomicInteger r0 = sNextGeneratedId;
        int r1 = r0.get();
        int r2 = r1 + 1;
        if (r2 <= 16777215) goto L10;
        r2 = 1;
    L10:
        if (r0.compareAndSet(r1, r2) == false) goto L6;
        return r1;
    L5:
        return View.generateViewId();
    }

    public static boolean getLocalVisibleRect(Context r3, View r4) {
        Point r0 = new Point();
        ((Activity) r3).getWindowManager().getDefaultDisplay().getSize(r0);
        Rect r1 = new Rect(0, 0, r0.x, r0.y);
        int[] r5 = new int[2];
        r4.getLocationInWindow(r5);
        r4.setTag(Integer.valueOf(r5[1]));
        if (r4.getLocalVisibleRect(r1) == false) goto L5;
        return true;
    L5:
        return false;
    }

    private static View getRootViewFromActivity(Context r1) {
        if ((r1 instanceof Activity) == true) goto L7;
        return null;
    L7:
        return ((Activity) r1).getWindow().getDecorView().findViewById(R.id.content);
    }

    private static View getRootViewFromView(View r2) {
        if (r2 != null) goto L6;
        return null;
    L6:
        if (isAttachedToWindow(r2) == true) goto L8;
        LogUtil.show("Attempting to call View#getRootView() on an unattached View.");
    L8:
        View r3 = r2.getRootView();
        if (r3 != null) goto L11;
        return null;
    L11:
        View r0 = r3.findViewById(R.id.content);
        if (r0 != null) goto L14;
        return r3;
    L14:
        return r0;
    }

    public static View getTopmostView(Context r0, View r1) {
        View r2 = getRootViewFromActivity(r0);
        View r3 = getRootViewFromView(r1);
        if (r2 == null) goto L6;
        return r2;
    L6:
        return r3;
    }

    public static boolean isAttachedToWindow(View r2) {
        if (PrivacyDataInfo.getInstance().getOSVersion() < 19) goto L7;
        return r2.isAttachedToWindow();
    L7:
        if (r2.getWindowToken() == null) goto L9;
        return true;
    L9:
        return false;
    }

    public static void removeFromParent(View r1) {
        if (r1 != null) goto L4;
        return;
    L4:
        if (r1.getParent() != null) goto L7;
        return;
    L7:
        if ((r1.getParent() instanceof ViewGroup) == false) goto L11;
        ((ViewGroup) r1.getParent()).removeView(r1);
        return;
    }
}
