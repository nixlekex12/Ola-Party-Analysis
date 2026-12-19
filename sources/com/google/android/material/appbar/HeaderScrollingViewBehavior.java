package com.google.android.material.appbar;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.r;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
abstract class HeaderScrollingViewBehavior extends ViewOffsetBehavior<View> {
    private int overlayTop;
    final Rect tempRect1;
    final Rect tempRect2;
    private int verticalLayoutGap;

    public HeaderScrollingViewBehavior() {
        this.tempRect1 = new Rect();
        this.tempRect2 = new Rect();
        this.verticalLayoutGap = 0;
    }

    public HeaderScrollingViewBehavior(Context r1, AttributeSet r2) {
        super(r1, r2);
        this.tempRect1 = new Rect();
        this.tempRect2 = new Rect();
        this.verticalLayoutGap = 0;
    }

    private static int resolveGravity(int r0) {
        if (r0 != 0) goto L5;
        return 8388659;
    L5:
        return r0;
    }

    @Nullable
    abstract View findFirstDependency(List<View> r1);

    final int getOverlapPixelsForOffset(View r4) {
        if (this.overlayTop == 0) goto L7;
        float r5 = getOverlapRatioForOffset(r4);
        int r0 = this.overlayTop;
        return androidx.core.math.a.b((int) (r5 * r0), 0, r0);
    L7:
        return 0;
    }

    float getOverlapRatioForOffset(View r1) {
        return 1.0f;
    }

    public final int getOverlayTop() {
        return this.overlayTop;
    }

    int getScrollRange(@NonNull View r1) {
        return r1.getMeasuredHeight();
    }

    final int getVerticalLayoutGap() {
        return this.verticalLayoutGap;
    }

    @Override // com.google.android.material.appbar.ViewOffsetBehavior
    protected void layoutChild(@NonNull CoordinatorLayout r9, @NonNull View r10, int r11) {
        View r0 = findFirstDependency(r9.getDependencies(r10));
        if (r0 == null) goto L12;
        CoordinatorLayout.d r1 = (CoordinatorLayout.d) r10.getLayoutParams();
        Rect r5 = this.tempRect1;
        r5.set(r9.getPaddingLeft() + ((ViewGroup.MarginLayoutParams) r1).leftMargin, r0.getBottom() + ((ViewGroup.MarginLayoutParams) r1).topMargin, (r9.getWidth() - r9.getPaddingRight()) - ((ViewGroup.MarginLayoutParams) r1).rightMargin, ((r9.getHeight() + r0.getBottom()) - r9.getPaddingBottom()) - ((ViewGroup.MarginLayoutParams) r1).bottomMargin);
        WindowInsetsCompat r2 = r9.getLastWindowInsets();
        if (r2 != null) goto L7;
    L11:
        Rect r12 = this.tempRect2;
        r.a(resolveGravity(r1.c), r10.getMeasuredWidth(), r10.getMeasuredHeight(), r5, r12, r11);
        int r13 = getOverlapPixelsForOffset(r0);
        r10.layout(r12.left, r12.top - r13, r12.right, r12.bottom - r13);
        int r14 = r12.top - r0.getBottom();
    L13:
        this.verticalLayoutGap = r14;
        return;
    L7:
        if (ViewCompat.D(r9) == false) goto L11;
        if (ViewCompat.D(r10) == true) goto L11;
        r5.left += r2.j();
        r5.right -= r2.k();
        goto L11
    L12:
        super.layoutChild(r9, r10, r11);
        r14 = 0;
        goto L13
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean onMeasureChild(@NonNull CoordinatorLayout r8, @NonNull View r9, int r10, int r11, int r12, int r13) {
        int r0 = r9.getLayoutParams().height;
        if (r0 != (-1)) goto L5;
    L6:
        View r2 = findFirstDependency(r8.getDependencies(r9));
        if (r2 == null) goto L27;
        int r14 = View.MeasureSpec.getSize(r12);
        if (r14 > 0) goto L11;
        r14 = r8.getHeight();
    L16:
        int r15 = r14 + getScrollRange(r2);
        int r3 = r2.getMeasuredHeight();
        if (shouldHeaderOverlapScrollingChild() == false) goto L19;
        r9.setTranslationY(-r3);
    L20:
        if (r0 != (-1)) goto L22;
        int r1 = 1073741824;
    L23:
        r8.onMeasureChild(r9, r10, r11, View.MeasureSpec.makeMeasureSpec(r15, r1), r13);
        return true;
    L22:
        r1 = Integer.MIN_VALUE;
        goto L23
    L19:
        r15 = r15 - r3;
        goto L20
    L11:
        if (ViewCompat.D(r2) == false) goto L16;
        WindowInsetsCompat r4 = r8.getLastWindowInsets();
        if (r4 == null) goto L16;
        r14 = r14 + (r4.l() + r4.i());
        goto L16
    L27:
        return false;
    L5:
        if (r0 == (-2)) goto L6;
        return false;
    }

    public final void setOverlayTop(int r1) {
        this.overlayTop = r1;
    }

    protected boolean shouldHeaderOverlapScrollingChild() {
        return false;
    }
}
