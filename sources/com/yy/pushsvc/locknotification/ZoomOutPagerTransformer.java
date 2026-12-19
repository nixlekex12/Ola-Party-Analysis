package com.yy.pushsvc.locknotification;

import android.view.View;
import androidx.viewpager.widget.ViewPager;

/* JADX INFO: loaded from: classes10.dex */
public class ZoomOutPagerTransformer implements ViewPager.PageTransformer {
    private float minScale;

    public ZoomOutPagerTransformer() {
        this.minScale = 0.7f;
    }

    public ZoomOutPagerTransformer(float r1) {
        this.minScale = r1;
    }

    @Override // androidx.viewpager.widget.ViewPager.PageTransformer
    public void transformPage(View r3, float r4) {
        if (r4 >= (-1.0f)) goto L5;
    L13:
        r3.setScaleX(this.minScale);
        r3.setScaleY(this.minScale);
        return;
    L5:
        if (r4 > 1.0f) goto L13;
        if (r4 <= 1.0f) goto L10;
        return;
    L10:
        if (r4 >= 0.0f) goto L12;
        float r1 = ((1.0f - this.minScale) * r4) + 1.0f;
        r3.setScaleX(r1);
        r3.setScaleY(r1);
        return;
    L12:
        float r0 = 1.0f - ((1.0f - this.minScale) * r4);
        r3.setScaleX(r0);
        r3.setScaleY(r0);
    }
}
