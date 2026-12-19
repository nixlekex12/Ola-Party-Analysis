package com.tp.adx.sdk.util;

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
    public static final AtomicInteger a = null;

    static {
        a = new AtomicInteger(1);
    }

    public Views() {
    }

    public static int generateViewId() {
        if (PrivacyDataInfo.getInstance().getOSVersion() >= 17) goto L5;
    L6:
        AtomicInteger r0 = a;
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

    public static View getTopmostView(Context r3, View r4) {
        View r1 = null;
        if ((r3 instanceof Activity) == true) goto L5;
        View r5 = null;
    L6:
        if (r4 == null) goto L15;
        isAttachedToWindow(r4);
        View r6 = r4.getRootView();
        if (r6 == null) goto L15;
        r1 = r6.findViewById(R.id.content);
        if (r1 != null) goto L15;
        r1 = r6;
    L15:
        if (r5 == null) goto L18;
        return r5;
    L18:
        return r1;
    L5:
        r5 = ((Activity) r3).getWindow().getDecorView().findViewById(R.id.content);
        goto L6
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
