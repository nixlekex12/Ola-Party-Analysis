package com.bytedance.sdk.openadsdk.core;

import android.graphics.Rect;
import android.view.View;
import com.bytedance.sdk.openadsdk.core.bannerexpress.BannerExpressView;
import com.bytedance.sdk.openadsdk.core.nativeexpress.NativeExpressView;
import com.bytedance.sdk.openadsdk.utils.Pj;

/* JADX INFO: loaded from: classes2.dex */
public class Gp {
    private static int Jd(View r1, int r2) {
        if (r2 == 3) goto L5;
        return 20;
    L5:
        return Pj.Jd(r1.getContext().getApplicationContext()) / 2;
    }

    private static int icD(View r1, int r2, int r3) throws Throwable {
        if (r1.getWindowVisibility() == 0) goto L6;
        return 4;
    L6:
        if (icD(r1) == true) goto L9;
        return 1;
    L9:
        if (icD(r1, r3) == true) goto L12;
        return 6;
    L12:
        if (pvs(r1, r2) == true) goto L14;
        return 3;
    L14:
        return 0;
    }

    private static boolean icD(View r0) {
        if (r0 != null) goto L4;
        return false;
    L4:
        if (r0.isShown() == false) goto L9;
        return true;
    L9:
        return false;
    }

    private static boolean icD(View r2, int r3) {
        int r0 = vG(r2, r3);
        int r4 = Jd(r2, r3);
        if (r2.getWidth() >= r0) goto L5;
        return false;
    L5:
        if (r2.getHeight() < r4) goto L10;
        return true;
    L10:
        return false;
    }

    public static float pvs(View r8) {
        if (r8 != null) goto L20;
    L18:
        return -1.0f;
    L20:
        if (r8.getVisibility() != 0) goto L18;
        if (r8.getParent() == null) goto L18;
        Rect r1 = new Rect();     // Catch: Throwable -> L19
        if (r8.getGlobalVisibleRect(r1) == true) goto L12;
        return -1.0f;
    L12:
        long r2 = ((long) r1.height()) * ((long) r1.width());     // Catch: Throwable -> L19
        long r4 = r8.getHeight() * ((long) r8.getWidth());
        if (r4 > 0) goto L17;
        return -1.0f;
    L17:
        return r2 / r4;
    }

    private static boolean pvs(View r1, int r2) {
        float r3 = pvs(r1);
        if (r3 > 0.0f) goto L5;
        return false;
    L5:
        if (r3 < (r2 / 100.0f)) goto L10;
        return true;
    L10:
        return false;
    }

    public static boolean pvs(View r3, int r4, int r5) {
        if (r5 != 1) goto L13;
    L4:
        if (r3 == null) goto L13;
        if (r3.getVisibility() != 0) goto L7;
        if ((r3 instanceof NativeExpressView) == true) goto L13;
        if ((r3 instanceof BannerExpressView) == true) goto L13;
        r3 = (View) r3.getParent();     // Catch: Throwable -> L17
        goto L4
    L7:
        return false;
    L16:
        return false;
    L13:
        if (icD(r3, r4, r5) != 0) goto L16;
        return true;
    }

    private static int vG(View r2, int r3) {
        if (r3 == 3) goto L5;
        return 20;
    L5:
        return (int) (((double) Pj.vG(r2.getContext().getApplicationContext())) * 0.7d);
    }
}
