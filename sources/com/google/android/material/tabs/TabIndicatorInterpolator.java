package com.google.android.material.tabs;

import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.annotation.Dimension;
import androidx.annotation.FloatRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.material.animation.AnimationUtils;
import com.google.android.material.internal.ViewUtils;

/* JADX INFO: loaded from: classes3.dex */
class TabIndicatorInterpolator {
    TabIndicatorInterpolator() {
    }

    static RectF calculateIndicatorWidthForTab(TabLayout r3, @Nullable View r4) {
        if (r4 != null) goto L6;
        return new RectF();
    L6:
        if (r3.isTabIndicatorFullWidth() == true) goto L12;
        if ((r4 instanceof TabLayout.TabView) == false) goto L12;
        return calculateTabViewContentBounds((TabLayout.TabView) r4, 24);
    L12:
        return new RectF(r4.getLeft(), r4.getTop(), r4.getRight(), r4.getBottom());
    }

    static RectF calculateTabViewContentBounds(@NonNull TabLayout.TabView r3, @Dimension int r4) {
        int r0 = r3.getContentWidth();
        int r1 = r3.getContentHeight();
        int r5 = (int) ViewUtils.dpToPx(r3.getContext(), r4);
        if (r0 >= r5) goto L5;
        r0 = r5;
    L5:
        int r6 = (r3.getLeft() + r3.getRight()) / 2;
        int r2 = (r3.getTop() + r3.getBottom()) / 2;
        int r7 = r0 / 2;
        return new RectF(r6 - r7, r2 - (r1 / 2), r7 + r6, r2 + (r6 / 2));
    }

    void setIndicatorBoundsForOffset(TabLayout r2, View r3, View r4, @FloatRange float r5, @NonNull Drawable r6) {
        RectF r7 = calculateIndicatorWidthForTab(r2, r3);
        RectF r8 = calculateIndicatorWidthForTab(r2, r4);
        r6.setBounds(AnimationUtils.lerp((int) r7.left, (int) r8.left, r5), r6.getBounds().top, AnimationUtils.lerp((int) r7.right, (int) r8.right, r5), r6.getBounds().bottom);
    }

    void setIndicatorBoundsForTab(TabLayout r3, View r4, @NonNull Drawable r5) {
        RectF r6 = calculateIndicatorWidthForTab(r3, r4);
        r5.setBounds((int) r6.left, r5.getBounds().top, (int) r6.right, r5.getBounds().bottom);
    }
}
