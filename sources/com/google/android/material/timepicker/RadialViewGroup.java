package com.google.android.material.timepicker;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.ColorInt;
import androidx.annotation.Dimension;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.b;
import androidx.core.view.ViewCompat;
import com.google.android.material.shape.MaterialShapeDrawable;
import com.google.android.material.shape.RelativeCornerSize;
import com.live.party.R;

/* JADX INFO: loaded from: classes3.dex */
class RadialViewGroup extends ConstraintLayout {
    private MaterialShapeDrawable background;
    private int radius;
    private final Runnable updateLayoutParametersRunnable;

    public RadialViewGroup(@NonNull Context r2) {
        this(r2, null);
    }

    public RadialViewGroup(@NonNull Context r2, @Nullable AttributeSet r3) {
        this(r2, r3, 0);
    }

    public RadialViewGroup(@NonNull Context r4, @Nullable AttributeSet r5, int r6) {
        super(r4, r5, r6);
        LayoutInflater.from(r4).inflate(R.layout.material_radial_view_group, this);
        ViewCompat.C0(this, createBackground());
        TypedArray r7 = r4.obtainStyledAttributes(r5, new int[]{R.attr.materialCircleRadius}, r6, 0);
        this.radius = r7.getDimensionPixelSize(0, 0);
        this.updateLayoutParametersRunnable = new AnonymousClass1(this);
        r7.recycle();
    }

    private Drawable createBackground() {
        MaterialShapeDrawable r0 = new MaterialShapeDrawable();
        this.background = r0;
        r0.setCornerSize(new RelativeCornerSize(0.5f));
        this.background.setFillColor(ColorStateList.valueOf(-1));
        return this.background;
    }

    private static boolean shouldSkipView(View r1) {
        return "skip".equals(r1.getTag());
    }

    private void updateLayoutParamsAsync() {
        Handler r0 = getHandler();
        if (r0 == null) goto L6;
        r0.removeCallbacks(this.updateLayoutParametersRunnable);
        r0.post(this.updateLayoutParametersRunnable);
        return;
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup
    public void addView(View r1, int r2, ViewGroup.LayoutParams r3) {
        super.addView(r1, r2, r3);
        if (r1.getId() != (-1)) goto L5;
        r1.setId(ViewCompat.n());
    L5:
        updateLayoutParamsAsync();
    }

    @Dimension
    public int getRadius() {
        return this.radius;
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        updateLayoutParams();
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup
    public void onViewRemoved(View r1) {
        super.onViewRemoved(r1);
        updateLayoutParamsAsync();
    }

    @Override // android.view.View
    public void setBackgroundColor(@ColorInt int r2) {
        this.background.setFillColor(ColorStateList.valueOf(r2));
    }

    public void setRadius(@Dimension int r1) {
        this.radius = r1;
        updateLayoutParams();
    }

    protected void updateLayoutParams() {
        int r0 = getChildCount();
        int r1 = 0;
        int r2 = 1;
        int r3 = 0;
    L3:
        if (r3 >= r0) goto L8;
        if (shouldSkipView(getChildAt(r3)) == false) goto L7;
        r2 = r2 + 1;
    L7:
        r3 = r3 + 1;
        goto L3
    L8:
        b r4 = new b();
        r4.l(this);
        float r5 = 0.0f;
    L9:
        if (r1 >= r0) goto L17;
        View r6 = getChildAt(r1);
        if (r6.getId() == R.id.circle_center) goto L16;
        if (shouldSkipView(r6) == true) goto L16;
        r4.p(r6.getId(), R.id.circle_center, this.radius, r5);
        r5 = r5 + (360.0f / (r0 - r2));
    L16:
        r1 = r1 + 1;
        goto L9
    L17:
        r4.d(this);
    }
}
