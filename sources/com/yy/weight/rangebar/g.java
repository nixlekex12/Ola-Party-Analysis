package com.yy.weight.rangebar;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;

/* JADX INFO: loaded from: classes10.dex */
class g {
    static boolean a(View r1) {
        ViewParent r2 = r1.getParent();
    L4:
        if ((r2 instanceof ViewGroup) == false) goto L10;
        if (((ViewGroup) r2).shouldDelayChildPressedState() == true) goto L7;
        r2 = r2.getParent();
        goto L4
    L7:
        return true;
    L10:
        return false;
    }
}
