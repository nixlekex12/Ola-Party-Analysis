package com.yy.hiyo.gamelist.home.adapter.module.horizon;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.s0;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public class StickyMoreLayouts extends ViewGroup implements s0 {
    private View a;
    private ObjectAnimator b;
    private boolean c;
    private a d;

    public interface a {
        void a();
    }

    public StickyMoreLayouts(Context r2) {
        this(r2, null);
    }

    public StickyMoreLayouts(Context r2, AttributeSet r3) {
        this(r2, r3, 0);
    }

    public StickyMoreLayouts(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
        b(r1);
        a();
    }

    private void a() {
        ObjectAnimator r0 = new ObjectAnimator();
        this.b = r0;
        r0.setPropertyName("scrollX");
        this.b.setTarget(this);
    }

    private void b(Context r2) {
        View.inflate(r2, R.layout.item_stick_more, this);
        this.a = findViewById(R.id.moreLayout);
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams r1) {
        return r1 instanceof ViewGroup.MarginLayoutParams;
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new ViewGroup.MarginLayoutParams(-1, -1);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet r3) {
        return new ViewGroup.MarginLayoutParams(getContext(), r3);
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams r2) {
        return new ViewGroup.MarginLayoutParams(r2);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean r7, int r8, int r9, int r10, int r11) {
        int r12 = getChildCount();
        int r13 = getPaddingLeft();
        int r14 = getPaddingTop();
        int r0 = 0;
    L3:
        if (r0 >= r12) goto L10;
        View r1 = getChildAt(r0);
        if (r1.getVisibility() == 8) goto L9;
        if (r1 == this.a) goto L9;
        ViewGroup.MarginLayoutParams r2 = (ViewGroup.MarginLayoutParams) r1.getLayoutParams();
        int r3 = r1.getMeasuredWidth();
        int r4 = r1.getMeasuredHeight();
        int r5 = r2.leftMargin + r13;
        int r6 = r2.topMargin + r14;
        r1.layout(r5, r6, r3 + r5, r4 + r6);
    L9:
        r0 = r0 + 1;
        goto L3
    L10:
        int r15 = (r10 - r8) - getPaddingRight();
        ViewGroup.MarginLayoutParams r16 = (ViewGroup.MarginLayoutParams) this.a.getLayoutParams();
        int r17 = this.a.getMeasuredWidth();
        int r18 = this.a.getMeasuredHeight();
        if (getLayoutDirection() != 0) goto L13;
        int r19 = r15 + r16.getMarginStart();
        int r20 = r17 + r19;
    L14:
        int r110 = r14 + r16.topMargin;
        View r21 = this.a;
        r21.layout(r19, r110, r20, r18 + r110);
        return;
    L13:
        int r22 = r13 - r16.getMarginStart();
        r19 = r22 - r17;
        r20 = r22;
        goto L14
    }

    @Override // android.view.View
    protected void onMeasure(int r13, int r14) {
        int r0 = getChildCount();
        int r1 = 0;
        int r2 = 0;
        int r3 = 0;
        int r4 = 0;
    L3:
        if (r1 >= r0) goto L10;
        View r11 = getChildAt(r1);
        if (r11.getVisibility() == 8) goto L9;
        if (r11 == this.a) goto L9;
        measureChildWithMargins(r11, r13, 0, r14, 0);
        ViewGroup.MarginLayoutParams r5 = (ViewGroup.MarginLayoutParams) r11.getLayoutParams();
        r2 = Math.max((r5.leftMargin + r5.rightMargin) + r11.getMeasuredWidth(), r2);
        r3 = Math.max((r5.topMargin + r5.bottomMargin) + r11.getMeasuredHeight(), r3);
        r4 = View.combineMeasuredStates(r4, r11.getMeasuredState());
    L9:
        r1 = r1 + 1;
        goto L3
    L10:
        int r6 = Math.max(getSuggestedMinimumWidth(), r2);
        int r7 = Math.max(getSuggestedMinimumHeight(), r3);
        setMeasuredDimension(View.resolveSizeAndState(r6, r13, r4), View.resolveSizeAndState(r7, r14, r4 << 16));
        ViewGroup.MarginLayoutParams r15 = (ViewGroup.MarginLayoutParams) this.a.getLayoutParams();
        int r16 = r15.width;
        if (r16 != (-1)) goto L14;
        int r17 = View.MeasureSpec.makeMeasureSpec(256, 1073741824);
    L17:
        this.a.measure(r17, ViewGroup.getChildMeasureSpec(View.MeasureSpec.makeMeasureSpec(r7, 1073741824), getPaddingTop() + getPaddingBottom(), r15.height));
        return;
    L14:
        if (r16 != (-2)) goto L16;
        r17 = View.MeasureSpec.makeMeasureSpec(256, Integer.MIN_VALUE);
        goto L17
    L16:
        r17 = View.MeasureSpec.makeMeasureSpec(Math.min(256, r16), 1073741824);
        goto L17
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedFling(@NotNull View r1, float r2, float r3, boolean r4) {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedPreFling(@NotNull View r1, float r2, float r3) {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedPreScroll(@NotNull View r5, int r6, int r7, @NotNull int[] r8) {
        int r9 = this.a.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) this.a.getLayoutParams()).getMarginStart();
        int r0 = getScrollX();
        if (getLayoutDirection() != 0) goto L11;
        if (r6 > 0) goto L6;
    L8:
        if (r6 >= 0) goto L19;
        if (r0 <= 0) goto L19;
        int r10 = Math.min(-r6, r0);
    L18:
        int r11 = -r10;
    L20:
        if (r11 == 0) goto L23;
        scrollBy(r11, 0);
        r8[0] = r11;
    L23:
        if (Math.abs(r0) >= (r9 - 5)) goto L25;
        return;
    L25:
        if (this.c == true) goto L31;
        a r12 = this.d;
        if (r12 == null) goto L32;
        r12.a();
        this.c = true;
        return;
    L32:
        return;
    L31:
        return;
    L19:
        r11 = 0;
        goto L20
    L6:
        if (r5.canScrollHorizontally(1) == true) goto L8;
        r11 = Math.max(0, Math.min(r6 / 2, r9 - Math.abs(r0)));
        goto L20
    L11:
        if (r6 <= 0) goto L14;
        if (r0 >= 0) goto L14;
        r11 = Math.min(r6, -r0);
    L14:
        if (r6 >= 0) goto L19;
        if (r5.canScrollHorizontally(-1) == true) goto L19;
        r10 = Math.max(0, Math.min(-(r6 / 2), r9 - Math.abs(r0)));
        goto L18
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScroll(@NotNull View r1, int r2, int r3, int r4, int r5) {
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScrollAccepted(@NotNull View r1, @NotNull View r2, int r3) {
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.s0
    public boolean onStartNestedScroll(@NotNull View r1, @NotNull View r2, int r3) {
        if ((r2 instanceof RecyclerView) == false) goto L6;
        if (r3 != 1) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onStopNestedScroll(@NotNull View r4) {
        this.c = false;
        if (getScrollX() == 0) goto L6;
        this.b.cancel();
        this.b.setIntValues(new int[]{getScrollX(), 0});
        this.b.start();
        return;
    }

    public void setOnMoreTriggerListener(a r1) {
        this.d = r1;
    }
}
