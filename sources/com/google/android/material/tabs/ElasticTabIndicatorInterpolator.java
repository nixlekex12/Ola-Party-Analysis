package com.google.android.material.tabs;

import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.annotation.FloatRange;
import androidx.annotation.NonNull;
import com.google.android.material.animation.AnimationUtils;

/* JADX INFO: loaded from: classes3.dex */
class ElasticTabIndicatorInterpolator extends TabIndicatorInterpolator {
    ElasticTabIndicatorInterpolator() {
    }

    private static float accInterp(@FloatRange float r4) {
        return (float) (1.0d - Math.cos((((double) r4) * 3.141592653589793d) / 2.0d));
    }

    private static float decInterp(@FloatRange float r4) {
        return (float) Math.sin((((double) r4) * 3.141592653589793d) / 2.0d);
    }

    @Override // com.google.android.material.tabs.TabIndicatorInterpolator
    void setIndicatorBoundsForOffset(TabLayout r3, View r4, View r5, float r6, @NonNull Drawable r7) {
        RectF r8 = TabIndicatorInterpolator.calculateIndicatorWidthForTab(r3, r4);
        RectF r9 = TabIndicatorInterpolator.calculateIndicatorWidthForTab(r3, r5);
        if (r8.left >= r9.left) goto L5;
        boolean r10 = true;
    L6:
        if (r10 == false) goto L8;
        float r11 = accInterp(r6);
        float r12 = decInterp(r6);
    L9:
        r7.setBounds(AnimationUtils.lerp((int) r8.left, (int) r9.left, r11), r7.getBounds().top, AnimationUtils.lerp((int) r8.right, (int) r9.right, r12), r7.getBounds().bottom);
        return;
    L8:
        r11 = decInterp(r6);
        r12 = accInterp(r6);
        goto L9
    L5:
        r10 = false;
        goto L6
    }
}
