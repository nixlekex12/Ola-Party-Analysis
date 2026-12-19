package com.hago.android.discover.modules.ranklist.v1.banner;

import android.view.View;
import androidx.viewpager.widget.ViewPager;
import com.hago.android.discover.g;
import com.hago.android.discover.modules.ranklist.v1.DiscoverRankListItemViewV1;

/* JADX INFO: loaded from: classes3.dex */
public class a implements ViewPager.PageTransformer {
    private float a;
    private float b;
    private float c;
    private int d;
    private float e;
    private float f;
    private ViewPager g;

    public a(ViewPager r2) {
        this.d = g.a.b();
        this.e = 1.0f;
        this.f = 0.6f;
        this.g = r2;
    }

    @Override // androidx.viewpager.widget.ViewPager.PageTransformer
    public void transformPage(View r11, float r12) {
        if (this.c != 0.0f) goto L5;
        float r0 = this.g.getPaddingLeft();
        this.c = r0 / ((this.g.getMeasuredWidth() - r0) - this.g.getPaddingRight());
    L5:
        float r1 = r12 - this.c;
        if (this.b != 0.0f) goto L9;
        float r2 = r11.getWidth();
        this.b = r2;
        this.a = (((2.0f - this.e) - this.f) * r2) / 2.0f;
    L9:
        if (r1 > (-1.0f)) goto L17;
        r11.setTranslationX(this.a + this.d);
        if (Float.isNaN(this.f) == false) goto L13;
        return;
    L13:
        if (Float.isInfinite(this.f) == true) goto L44;
        r11.setScaleX(this.f);
        r11.setScaleY(this.f);
    L42:
        ((DiscoverRankListItemViewV1) r11).t3(r12);
        return;
    L44:
        return;
    L17:
        double r3 = r1;
        if (r3 > 1.0d) goto L37;
        float r4 = (this.e - this.f) * Math.abs(1.0f - Math.abs(r1));
        float r5 = (-this.a) * r1;
        if (r3 > (-0.5d)) goto L24;
        r5 = r5 + ((this.d * Math.abs(Math.abs(r1) - 0.5f)) / 0.5f);
    L22:
        r11.setTranslationX(r5);
        if (Float.isNaN(r4) == false) goto L32;
        return;
    L32:
        if (Float.isInfinite(r4) == true) goto L45;
        r11.setScaleX(this.f + r4);
        r11.setScaleY(r4 + this.f);
        goto L42
    L45:
        return;
    L24:
        if (r1 <= 0.0f) goto L22;
        if (r3 < 0.5d) goto L22;
        r5 = r5 - ((this.d * Math.abs(Math.abs(r1) - 0.5f)) / 0.5f);
        goto L22
    L37:
        if (Float.isNaN(this.f) == false) goto L39;
        return;
    L39:
        if (Float.isInfinite(this.f) == true) goto L47;
        r11.setScaleX(this.f);
        r11.setScaleY(this.f);
        r11.setTranslationX((-this.a) - this.d);
        goto L42
    }
}
