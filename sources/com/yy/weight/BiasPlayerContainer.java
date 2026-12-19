package com.yy.weight;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.FloatRange;
import androidx.annotation.NonNull;
import com.yy.base.memoryrecycle.views.YYFrameLayout;

/* JADX INFO: loaded from: classes10.dex */
public class BiasPlayerContainer extends YYFrameLayout {
    private int a;
    private int b;
    private float c;

    public BiasPlayerContainer(@NonNull Context r2) {
        this(r2, null);
    }

    public BiasPlayerContainer(Context r1, AttributeSet r2) {
        super(r1, r2);
        this.a = -1;
        this.b = -1;
        this.c = 0.5f;
    }

    public void gc(int r2, int r3) {
        if (this.a == r2) goto L5;
    L7:
        this.a = r2;
        this.b = r3;
        requestLayout();
        invalidate();
        return;
    L5:
        if (this.b != r3) goto L7;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // android.view.ViewGroup
    protected void measureChild(View r3, int r4, int r5) {
        if (this.a == (-1)) goto L5;
    L7:
        int r6 = View.MeasureSpec.getSize(r4);
        int r7 = View.MeasureSpec.getSize(r5);
        if ((this.b * r6) <= (this.a * r7)) goto L10;
        int r8 = (r6 - getPaddingLeft()) - getPaddingRight();
        int r9 = (this.b * r8) / this.a;
    L11:
        r3.measure(View.MeasureSpec.makeMeasureSpec(r8, 1073741824), View.MeasureSpec.makeMeasureSpec(r9, 1073741824));
        return;
    L10:
        r9 = (r7 - getPaddingTop()) - getPaddingBottom();
        r8 = (this.a * r9) / this.b;
        goto L11
    L5:
        if (this.b != (-1)) goto L7;
        super.measureChild(r3, r4, r5);
    }

    @Override // android.view.ViewGroup
    protected void measureChildWithMargins(View r3, int r4, int r5, int r6, int r7) {
        if (this.a == (-1)) goto L5;
    L7:
        ViewGroup.MarginLayoutParams r0 = (ViewGroup.MarginLayoutParams) r3.getLayoutParams();
        int r8 = ((View.MeasureSpec.getSize(r4) - r5) - r0.leftMargin) - r0.rightMargin;
        int r9 = ((View.MeasureSpec.getSize(r6) - r7) - r0.topMargin) - r0.bottomMargin;
        if ((this.b * r8) <= (this.a * r9)) goto L10;
        int r10 = (r8 - getPaddingLeft()) - getPaddingRight();
        int r11 = (this.b * r10) / this.a;
    L11:
        r3.measure(View.MeasureSpec.makeMeasureSpec(r10, 1073741824), View.MeasureSpec.makeMeasureSpec(r11, 1073741824));
        return;
    L10:
        r11 = (r9 - getPaddingTop()) - getPaddingBottom();
        r10 = (this.a * r11) / this.b;
        goto L11
    L5:
        if (this.b != (-1)) goto L7;
        super.measureChild(r3, r4, r6);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean r4, int r5, int r6, int r7, int r8) {
        if (getChildCount() != 0) goto L6;
        return;
    L6:
        if (getChildCount() > 1) goto L8;
    L12:
        View r9 = getChildAt(0);
        int r0 = r9.getMeasuredWidth();
        int r1 = r9.getMeasuredHeight();
        int r2 = getPaddingLeft();
        int r10 = ((r7 - r5) - getPaddingRight()) - r2;
        int r11 = getPaddingTop();
        int r12 = ((r8 - r6) - getPaddingBottom()) - r11;
        int r13 = r11 + (-((int) ((r1 - r12) * this.c)));
        int r3 = r2 + (-((int) ((r0 - r10) * 0.5f)));
        r9.layout(r3, r13, r0 + r3, r1 + r13);
        return;
    L8:
        if (com.yy.base.g.f == false) goto L12;
        throw new IllegalStateException("BiasPlayerContainer only hold one child!!");
    }

    public void setVerticalBias(@FloatRange float r2) {
        if (this.c != r2) goto L5;
        return;
    L5:
        this.c = r2;
        requestLayout();
        invalidate();
    }
}
