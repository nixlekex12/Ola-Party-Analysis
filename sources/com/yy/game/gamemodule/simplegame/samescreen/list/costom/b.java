package com.yy.game.gamemodule.simplegame.samescreen.list.costom;

import android.view.View;
import androidx.viewpager.widget.ViewPager;

/* JADX INFO: loaded from: classes5.dex */
public class b implements ViewPager.PageTransformer {
    public b() {
    }

    @Override // androidx.viewpager.widget.ViewPager.PageTransformer
    public void transformPage(View r5, float r6) {
        if (r6 >= 0.0f) goto L5;
        float r3 = 0.19999999f;
    L6:
        float r7 = (r6 * r3) + 1.0f;
        if (r6 >= 0.0f) goto L9;
        r5.setPivotX(r5.getWidth());
    L10:
        r5.setPivotY(r5.getHeight() / 2);
        if (Float.isNaN(r7) == false) goto L13;
        return;
    L13:
        if (Float.isInfinite(r7) == true) goto L18;
        r5.setScaleX(r7);
        r5.setScaleY(r7);
        return;
    L18:
        return;
    L9:
        r5.setPivotX(0.0f);
        goto L10
    L5:
        r3 = -0.19999999f;
        goto L6
    }
}
