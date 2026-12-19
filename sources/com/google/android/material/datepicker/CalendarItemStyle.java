package com.google.android.material.datepicker;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.RippleDrawable;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.StyleRes;
import androidx.core.util.h;
import androidx.core.view.ViewCompat;
import com.google.android.material.resources.MaterialResources;
import com.google.android.material.shape.MaterialShapeDrawable;
import com.google.android.material.shape.ShapeAppearanceModel;

/* JADX INFO: loaded from: classes3.dex */
final class CalendarItemStyle {
    private final ColorStateList backgroundColor;

    @NonNull
    private final Rect insets;
    private final ShapeAppearanceModel itemShape;
    private final ColorStateList strokeColor;
    private final int strokeWidth;
    private final ColorStateList textColor;

    private CalendarItemStyle(ColorStateList r2, ColorStateList r3, ColorStateList r4, int r5, ShapeAppearanceModel r6, @NonNull Rect r7) {
        h.d(r7.left);
        h.d(r7.top);
        h.d(r7.right);
        h.d(r7.bottom);
        this.insets = r7;
        this.textColor = r3;
        this.backgroundColor = r2;
        this.strokeColor = r4;
        this.strokeWidth = r5;
        this.itemShape = r6;
    }

    @NonNull
    static CalendarItemStyle create(@NonNull Context r12, @StyleRes int r13) {
        if (r13 == 0) goto L5;
        boolean r2 = true;
    L6:
        h.b(r2, "Cannot create a CalendarItemStyle with a styleResId of 0");
        TypedArray r14 = r12.obtainStyledAttributes(r13, new int[]{R.attr.insetLeft, R.attr.insetRight, R.attr.insetTop, R.attr.insetBottom, com.live.party.R.attr.itemFillColor, com.live.party.R.attr.itemShapeAppearance, com.live.party.R.attr.itemShapeAppearanceOverlay, com.live.party.R.attr.itemStrokeColor, com.live.party.R.attr.itemStrokeWidth, com.live.party.R.attr.itemTextColor});
        Rect r11 = new Rect(r14.getDimensionPixelOffset(0, 0), r14.getDimensionPixelOffset(2, 0), r14.getDimensionPixelOffset(1, 0), r14.getDimensionPixelOffset(3, 0));
        ColorStateList r6 = MaterialResources.getColorStateList(r12, r14, 4);
        ColorStateList r7 = MaterialResources.getColorStateList(r12, r14, 9);
        ColorStateList r8 = MaterialResources.getColorStateList(r12, r14, 7);
        int r9 = r14.getDimensionPixelSize(8, 0);
        ShapeAppearanceModel r10 = ShapeAppearanceModel.builder(r12, r14.getResourceId(5, 0), r14.getResourceId(6, 0)).build();
        r14.recycle();
        return new CalendarItemStyle(r6, r7, r8, r9, r10, r11);
    L5:
        r2 = false;
        goto L6
    }

    int getBottomInset() {
        return this.insets.bottom;
    }

    int getLeftInset() {
        return this.insets.left;
    }

    int getRightInset() {
        return this.insets.right;
    }

    int getTopInset() {
        return this.insets.top;
    }

    void styleItem(@NonNull TextView r10) {
        MaterialShapeDrawable r0 = new MaterialShapeDrawable();
        MaterialShapeDrawable r1 = new MaterialShapeDrawable();
        r0.setShapeAppearanceModel(this.itemShape);
        r1.setShapeAppearanceModel(this.itemShape);
        r0.setFillColor(this.backgroundColor);
        r0.setStroke(this.strokeWidth, this.strokeColor);
        r10.setTextColor(this.textColor);
        RippleDrawable r4 = new RippleDrawable(this.textColor.withAlpha(30), r0, r1);
        Rect r2 = this.insets;
        ViewCompat.C0(r10, new InsetDrawable(r4, r2.left, r2.top, r2.right, r2.bottom));
    }
}
