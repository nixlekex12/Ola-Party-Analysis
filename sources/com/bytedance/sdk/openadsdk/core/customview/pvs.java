package com.bytedance.sdk.openadsdk.core.customview;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;

/* JADX INFO: loaded from: classes2.dex */
public class pvs {
    private static ViewGroup.LayoutParams icD(View r3, ViewGroup.LayoutParams r4) {
        if (r3 != null) goto L5;
        return null;
    L5:
        if (r4 != null) goto L7;
        return null;
    L7:
        ViewParent r5 = r3.getParent();
        if (r5 != null) goto L11;
        return null;
    L11:
        if ((r5 instanceof LinearLayout) == true) goto L13;
        ViewGroup.LayoutParams r1 = null;
    L18:
        if ((r5 instanceof RelativeLayout) == false) goto L24;
        if ((r4 instanceof RelativeLayout.LayoutParams) == false) goto L22;
        return null;
    L22:
        r1 = new RelativeLayout.LayoutParams(r4);
    L24:
        if ((r5 instanceof FrameLayout) == true) goto L26;
        return r1;
    L26:
        if ((r4 instanceof FrameLayout.LayoutParams) == false) goto L29;
        return null;
    L29:
        return new FrameLayout.LayoutParams(r4);
    L13:
        if ((r4 instanceof LinearLayout.LayoutParams) == false) goto L15;
        return null;
    L15:
        r1 = new LinearLayout.LayoutParams(r4);
        goto L18
    }

    public static int pvs(int r3) {
        int r1 = r3 & 5;
        if ((r3 & 3) == 3) goto L7;
        if (r1 == 5) goto L7;
        return r3;
    L7:
        return r3 | 8388608;
    }

    public static ViewGroup.LayoutParams pvs(View r0, ViewGroup.LayoutParams r1) {
        ViewGroup.LayoutParams r2 = icD(r0, r1);
        if (r2 == null) goto L6;
        r1 = r2;
    L6:
        pvs(r1);
        return r1;
    }

    private static void pvs(ViewGroup.LayoutParams r3) {
        if (r3 != null) goto L5;
        return;
    L5:
        if ((r3 instanceof ViewGroup.MarginLayoutParams) == false) goto L8;
        ViewGroup.MarginLayoutParams r0 = (ViewGroup.MarginLayoutParams) r3;
        r0.setMarginStart(r0.leftMargin);
        r0.setMarginEnd(r0.rightMargin);
    L8:
        if ((r3 instanceof FrameLayout.LayoutParams) == false) goto L11;
        FrameLayout.LayoutParams r1 = (FrameLayout.LayoutParams) r3;
        r1.gravity = pvs(r1.gravity);
    L11:
        if ((r3 instanceof LinearLayout.LayoutParams) == false) goto L14;
        LinearLayout.LayoutParams r2 = (LinearLayout.LayoutParams) r3;
        r2.gravity = pvs(r2.gravity);
    L14:
        if ((r3 instanceof RelativeLayout.LayoutParams) == false) goto L34;
        RelativeLayout.LayoutParams r4 = (RelativeLayout.LayoutParams) r3;
        int[] r5 = r4.getRules();
        if (r5[9] == 0) goto L19;
        r4.addRule(20);
    L19:
        if (r5[11] == 0) goto L21;
        r4.addRule(21);
    L21:
        int r6 = r5[0];
        if (r6 == 0) goto L24;
        r4.addRule(16, r6);
    L24:
        int r7 = r5[1];
        if (r7 == 0) goto L27;
        r4.addRule(17, r7);
    L27:
        int r8 = r5[5];
        if (r8 == 0) goto L30;
        r4.addRule(18, r8);
    L30:
        int r9 = r5[7];
        if (r9 == 0) goto L35;
        r4.addRule(19, r9);
        return;
    L35:
        return;
    }
}
