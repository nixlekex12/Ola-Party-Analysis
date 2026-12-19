package com.yy.appbase.ui.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yy.base.memoryrecycle.views.YYFrameLayout;

/* JADX INFO: loaded from: classes5.dex */
public class DoubleLayout extends YYFrameLayout {
    private a a;

    public interface a {
        void a(int r1, View r2);

        View b(LayoutInflater r1);

        int getItemCount();
    }

    public DoubleLayout(@NonNull Context r1, @Nullable AttributeSet r2) {
        super(r1, r2);
    }

    public DoubleLayout(@NonNull Context r1, @Nullable AttributeSet r2, int r3) {
        super(r1, r2, r3);
    }

    public void H2() {
        if (this.a != null) goto L5;
        return;
    L5:
        int r0 = getChildCount();
        int r1 = this.a.getItemCount();
        if (r0 >= r1) goto L10;
        LayoutInflater r2 = LayoutInflater.from(getContext());
    L8:
        if (r0 >= r1) goto L14;
        addView(this.a.b(r2));
        r0 = r0 + 1;
    L14:
        int r3 = 0;
    L16:
        if (r3 >= getChildCount()) goto L18;
        this.a.a(r3, getChildAt(r3));
        r3 = r3 + 1;
        goto L16
    L18:
        requestLayout();
        return;
    L10:
        if (r0 <= r1) goto L14;
        int r4 = r0 - 1;
    L12:
        if (r4 < r1) goto L14;
        removeViewAt(r4);
        r4 = r4 + 1;
        goto L12
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean r6, int r7, int r8, int r9, int r10) {
        int r11 = 0;
        if (getChildAt(0) != null) goto L5;
        return;
    L5:
        int r12 = getMeasuredWidth() / 2;
        int r13 = getChildAt(0).getMeasuredHeight();
        int r14 = getChildCount();
        int r15 = 0;
    L6:
        if (r11 >= r14) goto L11;
        int r0 = r11 % 2;
        int r1 = r0 * r12;
        int r2 = r15 * r13;
        if (r0 != 1) goto L10;
        r15 = r15 + 1;
    L10:
        getChildAt(r11).layout(r1, r2, r1 + r12, r2 + r13);
        r11 = r11 + 1;
        goto L6
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int r6, int r7) {
        int r8 = getChildCount();
        if (getChildCount() == 0) goto L11;
        int r1 = 0;
    L6:
        if (r1 >= r8) goto L8;
        getChildAt(r1).measure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(r6) / 2, 1073741824), 0);
        r1 = r1 + 1;
        goto L6
    L8:
        setMeasuredDimension(r6, View.MeasureSpec.makeMeasureSpec(getChildAt(0).getMeasuredHeight() * ((int) Math.ceil(getChildCount() / 2.0f)), 1073741824));
        return;
    }

    public void setViewAdapter(a r1) {
        this.a = r1;
        H2();
    }
}
