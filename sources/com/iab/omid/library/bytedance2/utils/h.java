package com.iab.omid.library.bytedance2.utils;

import android.view.View;

/* JADX INFO: loaded from: classes4.dex */
public final class h {
    public static String a(View r2) {
        if (r2.isAttachedToWindow() == true) goto L6;
        return "notAttached";
    L6:
        int r0 = r2.getVisibility();
        if (r0 != 8) goto L11;
        return "viewGone";
    L11:
        if (r0 != 4) goto L14;
        return "viewInvisible";
    L14:
        if (r0 == 0) goto L18;
        return "viewNotVisible";
    L18:
        if (r2.getAlpha() != 0.0f) goto L21;
        return "viewAlphaZero";
    L21:
        return null;
    }

    public static View b(View r1) {
        Object r2 = r1.getParent();
        if ((r2 instanceof View) == true) goto L5;
        return null;
    L5:
        return (View) r2;
    }

    public static float c(View r0) {
        return r0.getZ();
    }

    public static boolean d(View r0) {
        if (a(r0) != null) goto L6;
        return true;
    L6:
        return false;
    }

    public static boolean e(View r3) {
        if (r3.isAttachedToWindow() == true) goto L6;
        return false;
    L6:
        if (r3.isShown() == true) goto L8;
        return false;
    L8:
        if (r3 == null) goto L13;
        if (r3.getAlpha() == 0.0f) goto L11;
        r3 = b(r3);
        goto L8
    L11:
        return false;
    L13:
        return true;
    }
}
