package com.scwang.smartrefresh.layout.util;

import android.graphics.PointF;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes4.dex */
public class d {
    public static boolean a(@NonNull View r8, PointF r9, boolean r10) {
        if (c(r8) == false) goto L8;
        if (r8.getVisibility() != 0) goto L8;
        return false;
    L8:
        if ((r8 instanceof ViewGroup) == false) goto L17;
        if (r9 == null) goto L17;
        ViewGroup r0 = (ViewGroup) r8;
        int r2 = r0.getChildCount();
        PointF r3 = new PointF();
        int r4 = 0;
    L11:
        if (r4 >= r2) goto L17;
        View r5 = r0.getChildAt(r4);
        if (e(r0, r5, r9.x, r9.y, r3) == true) goto L14;
        r4 = r4 + 1;
        goto L11
    L14:
        r9.offset(r3.x, r3.y);
        boolean r11 = a(r5, r9, r10);
        r9.offset(-r3.x, -r3.y);
        return r11;
    L17:
        if (r10 == false) goto L19;
    L20:
        return true;
    L19:
        if (d(r8) == true) goto L20;
        return false;
    }

    public static boolean b(@NonNull View r5, PointF r6) {
        if (d(r5) == false) goto L9;
        if (r5.getVisibility() != 0) goto L9;
        return false;
    L9:
        if ((r5 instanceof ViewGroup) == false) goto L18;
        if (r6 == null) goto L22;
        ViewGroup r7 = (ViewGroup) r5;
        int r0 = r7.getChildCount();
        PointF r1 = new PointF();
    L12:
        if (r0 <= 0) goto L23;
        View r2 = r7.getChildAt(r0 - 1);
        if (e(r7, r2, r6.x, r6.y, r1) == true) goto L15;
        r0 = r0 - 1;
        goto L12
    L15:
        r6.offset(r1.x, r1.y);
        boolean r8 = b(r2, r6);
        r6.offset(-r1.x, -r1.y);
        return r8;
    L23:
        return true;
    L22:
        return true;
    L18:
        return true;
    }

    public static boolean c(@NonNull View r1) {
        return r1.canScrollVertically(1);
    }

    public static boolean d(@NonNull View r1) {
        return r1.canScrollVertically(-1);
    }

    public static boolean e(@NonNull View r6, @NonNull View r7, float r8, float r9, PointF r10) {
        if (r7.getVisibility() == 0) goto L5;
        return false;
    L5:
        float[] r0 = {r8, r9};
        r0[0] = (r6.getScrollX() - r7.getLeft()) + r8;
        float r3 = r0[1] + (r6.getScrollY() - r7.getTop());
        r0[1] = r3;
        float r11 = r0[0];
        if (r11 >= 0.0f) goto L8;
    L14:
        boolean r12 = false;
    L15:
        if (r12 == false) goto L18;
        if (r10 == null) goto L18;
        r10.set(r0[0] - r8, r0[1] - r9);
    L18:
        return r12;
    L8:
        if (r3 < 0.0f) goto L14;
        if (r11 >= r7.getWidth()) goto L14;
        if (r0[1] >= r7.getHeight()) goto L14;
        r12 = true;
        goto L15
    }
}
