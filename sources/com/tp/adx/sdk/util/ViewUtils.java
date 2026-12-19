package com.tp.adx.sdk.util;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;

/* JADX INFO: loaded from: classes4.dex */
public class ViewUtils {
    public ViewUtils() {
    }

    public static int dp2px(Context r0, int r1) {
        return (int) ((r1 * r0.getResources().getDisplayMetrics().density) + 0.5f);
    }

    public static ViewGroup.LayoutParams generateLayoutParamsByViewGroup(ViewGroup r1, int r2, int r3, int r4) {
        if ((r1 instanceof FrameLayout) == false) goto L7;
        FrameLayout.LayoutParams r5 = new FrameLayout.LayoutParams(r2, r3);
        setFrameLayoutParamsPosition(r5, r4);
        return r5;
    L7:
        if ((r1 instanceof RelativeLayout) == false) goto L11;
        RelativeLayout.LayoutParams r6 = new RelativeLayout.LayoutParams(r2, r3);
        setRelativeLayoutParamsPosition(r6, r4);
        return r6;
    L11:
        if ((r1 instanceof LinearLayout) == false) goto L28;
        LinearLayout.LayoutParams r7 = new LinearLayout.LayoutParams(r2, r3);
        if (r4 != 1) goto L15;
        int r8 = 53;
    L25:
        r7.gravity = r8;
    L26:
        return r7;
    L15:
        if (r4 != 2) goto L17;
        r8 = 51;
        goto L25
    L17:
        if (r4 != 3) goto L19;
        r8 = 85;
        goto L25
    L19:
        if (r4 != 4) goto L26;
        r8 = 83;
        goto L25
    L28:
        return new ViewGroup.LayoutParams(r2, r3);
    }

    public static boolean isCover(View r9) {
        Rect r0 = new Rect();
        boolean r1 = r9.getGlobalVisibleRect(r0);
        int r2 = r0.bottom - r0.top;
        int r3 = (r0.right - r0.left) * r2;
        int r4 = r9.getMeasuredHeight();
        if (r3 < ((r9.getMeasuredWidth() * r4) / 2)) goto L5;
        boolean r5 = true;
    L6:
        if (r1 == false) goto L9;
        if (r5 == false) goto L9;
        boolean r6 = true;
    L10:
        if (r6 == true) goto L12;
        return true;
    L12:
        View r7 = r9;
    L14:
        if ((r7.getParent() instanceof ViewGroup) == false) goto L43;
        ViewGroup r8 = (ViewGroup) r7.getParent();
        if (r8.getVisibility() != 0) goto L17;
        int r10 = 0;
    L20:
        if (r10 >= r8.getChildCount()) goto L25;
        if (r8.getChildAt(r10) == r7) goto L25;
        r10 = r10 + 1;
    L25:
        r10 = r10 + 1;
        if (r10 >= r8.getChildCount()) goto L42;
        Rect r11 = new Rect();
        r9.getGlobalVisibleRect(r11);
        View r12 = r8.getChildAt(r10);
        if (r12.getVisibility() != 0) goto L25;
        Drawable r13 = r12.getBackground();
        if (r13 == null) goto L25;
        if ((r13 instanceof ColorDrawable) == false) goto L37;
        if (((ColorDrawable) r13).getAlpha() == 0) goto L25;
    L37:
        Rect r14 = new Rect();
        r12.getGlobalVisibleRect(r14);
        if (Rect.intersects(r11, r14) == false) goto L25;
        int r15 = Math.min(r11.right, r14.right) - Math.max(r11.left, r14.left);
        int r16 = ((Math.min(r11.bottom, r14.bottom) - Math.max(r11.top, r14.top)) * r15) * 2;
        int r17 = r9.getMeasuredHeight();
        if (r16 < (r9.getMeasuredWidth() * r17)) goto L25;
        return true;
    L42:
        r7 = r8;
        goto L14
    L17:
        return true;
    L43:
        return false;
    L9:
        r6 = false;
        goto L10
    L5:
        r5 = false;
        goto L6
    }

    public static int pxToDp(Context r0, int r1) {
        return (int) ((r1 / r0.getApplicationContext().getResources().getDisplayMetrics().density) + 0.5f);
    }

    public static void setFrameLayoutParamsPosition(FrameLayout.LayoutParams r1, int r2) {
        if (r2 != 1) goto L5;
        int r3 = 53;
    L15:
        r1.gravity = r3;
        return;
    L5:
        if (r2 != 2) goto L7;
        r3 = 51;
        goto L15
    L7:
        if (r2 != 3) goto L9;
        r3 = 85;
        goto L15
    L9:
        if (r2 != 4) goto L17;
        r3 = 83;
        goto L15
    }

    public static void setRelativeLayoutParamsPosition(RelativeLayout.LayoutParams r4, int r5) {
        int r2 = 10;
        if (r5 != 1) goto L5;
    L12:
        r4.addRule(r2);
        r4.addRule(11);
        return;
    L5:
        if (r5 == 2) goto L11;
        r2 = 12;
        if (r5 == 3) goto L12;
        if (r5 == 4) goto L11;
        return;
    L11:
        r4.addRule(r2);
        r4.addRule(9);
    }
}
