package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.RestrictTo;
import androidx.core.view.ViewCompat;
import com.live.party.R;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo
public class ActionBarContainer extends FrameLayout {
    private boolean a;
    private View b;
    private View c;
    private View d;
    Drawable f;
    Drawable g;
    Drawable h;
    boolean i;
    boolean j;
    private int k;

    public ActionBarContainer(Context r4, AttributeSet r5) {
        super(r4, r5);
        ViewCompat.C0(this, new b(this));
        TypedArray r6 = r4.obtainStyledAttributes(r5, new int[]{R.attr.background, R.attr.backgroundSplit, R.attr.backgroundStacked, R.attr.contentInsetEnd, R.attr.contentInsetEndWithActions, R.attr.contentInsetLeft, R.attr.contentInsetRight, R.attr.contentInsetStart, R.attr.contentInsetStartWithNavigation, R.attr.customNavigationLayout, R.attr.displayOptions, R.attr.divider, R.attr.elevation, R.attr.height, R.attr.hideOnContentScroll, R.attr.homeAsUpIndicator, R.attr.homeLayout, R.attr.icon, R.attr.indeterminateProgressStyle, R.attr.itemPadding, R.attr.logo, R.attr.navigationMode, R.attr.popupTheme, R.attr.progressBarPadding, R.attr.progressBarStyle, R.attr.subtitle, R.attr.subtitleTextStyle, R.attr.title, R.attr.titleTextStyle});
        boolean r7 = false;
        this.f = r6.getDrawable(0);
        this.g = r6.getDrawable(2);
        this.k = r6.getDimensionPixelSize(13, -1);
        if (getId() != R.id.split_action_bar) goto L5;
        this.i = true;
        this.h = r6.getDrawable(1);
    L5:
        r6.recycle();
        if (this.i == false) goto L11;
        if (this.h != null) goto L15;
    L9:
        r7 = true;
    L15:
        setWillNotDraw(r7);
        return;
    L11:
        if (this.f != null) goto L15;
        if (this.g != null) goto L15;
        goto L15
    }

    private int a(View r3) {
        FrameLayout.LayoutParams r0 = (FrameLayout.LayoutParams) r3.getLayoutParams();
        return (r3.getMeasuredHeight() + r0.topMargin) + r0.bottomMargin;
    }

    private boolean b(View r3) {
        if (r3 != null) goto L4;
    L9:
        return true;
    L4:
        if (r3.getVisibility() == 8) goto L9;
        if (r3.getMeasuredHeight() == 0) goto L9;
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable r0 = this.f;
        if (r0 != null) goto L5;
    L7:
        Drawable r1 = this.g;
        if (r1 != null) goto L10;
    L12:
        Drawable r2 = this.h;
        if (r2 != null) goto L15;
        return;
    L15:
        if (r2.isStateful() == false) goto L19;
        this.h.setState(getDrawableState());
        return;
    L19:
        return;
    L10:
        if (r1.isStateful() == false) goto L12;
        this.g.setState(getDrawableState());
        goto L12
    L5:
        if (r0.isStateful() == false) goto L7;
        this.f.setState(getDrawableState());
        goto L7
    }

    public View getTabContainer() {
        return this.b;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable r0 = this.f;
        if (r0 == null) goto L5;
        r0.jumpToCurrentState();
    L5:
        Drawable r1 = this.g;
        if (r1 == null) goto L8;
        r1.jumpToCurrentState();
    L8:
        Drawable r2 = this.h;
        if (r2 == null) goto L12;
        r2.jumpToCurrentState();
        return;
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        this.c = findViewById(R.id.action_bar);
        this.d = findViewById(R.id.action_context_bar);
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent r1) {
        super.onHoverEvent(r1);
        return true;
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent r2) {
        if (this.a == false) goto L5;
    L8:
        return true;
    L5:
        if (super.onInterceptTouchEvent(r2) == true) goto L8;
        return false;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean r5, int r6, int r7, int r8, int r9) {
        super.onLayout(r5, r6, r7, r8, r9);
        View r10 = this.b;
        boolean r11 = true;
        boolean r0 = false;
        if (r10 != null) goto L5;
    L7:
        boolean r1 = false;
    L8:
        if (r10 == null) goto L13;
        if (r10.getVisibility() == 8) goto L13;
        int r12 = getMeasuredHeight();
        FrameLayout.LayoutParams r2 = (FrameLayout.LayoutParams) r10.getLayoutParams();
        int r3 = r12 - r10.getMeasuredHeight();
        int r4 = r2.bottomMargin;
        r10.layout(r6, r3 - r4, r8, r12 - r4);
    L13:
        if (this.i == false) goto L19;
        Drawable r13 = this.h;
        if (r13 == null) goto L17;
        r13.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
    L37:
        if (r11 == false) goto L40;
        invalidate();
        return;
    L40:
        return;
    L17:
        r11 = false;
        goto L37
    L19:
        if (this.f != null) goto L21;
    L31:
        this.j = r1;
        if (r1 == false) goto L36;
        Drawable r14 = this.g;
        if (r14 == null) goto L36;
        r14.setBounds(r10.getLeft(), r10.getTop(), r10.getRight(), r10.getBottom());
    L36:
        r11 = r0;
        goto L37
    L21:
        if (this.c.getVisibility() != 0) goto L24;
        Drawable r15 = this.f;
        int r16 = this.c.getLeft();
        int r17 = this.c.getTop();
        int r18 = this.c.getRight();
        View r19 = this.c;
    L23:
        r15.setBounds(r16, r17, r18, r19.getBottom());
    L30:
        r0 = true;
        goto L31
    L24:
        View r20 = this.d;
        if (r20 != null) goto L27;
    L29:
        this.f.setBounds(0, 0, 0, 0);
        goto L30
    L27:
        if (r20.getVisibility() != 0) goto L29;
        r15 = this.f;
        r16 = this.d.getLeft();
        r17 = this.d.getTop();
        r18 = this.d.getRight();
        r19 = this.d;
        goto L23
    L5:
        if (r10.getVisibility() == 8) goto L7;
        r1 = true;
        goto L8
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int r4, int r5) {
        if (this.c == null) goto L5;
    L9:
        super.onMeasure(r4, r5);
        if (this.c != null) goto L12;
        return;
    L12:
        int r6 = View.MeasureSpec.getMode(r5);
        View r0 = this.b;
        if (r0 != null) goto L15;
        return;
    L15:
        if (r0.getVisibility() != 8) goto L17;
        return;
    L17:
        if (r6 != 1073741824) goto L19;
        return;
    L19:
        if (b(this.c) == true) goto L23;
        View r1 = this.c;
    L21:
        int r2 = a(r1);
    L26:
        if (r6 != Integer.MIN_VALUE) goto L28;
        int r7 = View.MeasureSpec.getSize(r5);
    L29:
        setMeasuredDimension(getMeasuredWidth(), Math.min(r2 + a(this.b), r7));
        return;
    L28:
        r7 = Integer.MAX_VALUE;
        goto L29
    L23:
        if (b(this.d) == true) goto L25;
        r1 = this.d;
        goto L21
    L25:
        r2 = 0;
        goto L26
    L5:
        if (View.MeasureSpec.getMode(r5) != Integer.MIN_VALUE) goto L9;
        int r3 = this.k;
        if (r3 < 0) goto L9;
        r5 = View.MeasureSpec.makeMeasureSpec(Math.min(r3, View.MeasureSpec.getSize(r5)), Integer.MIN_VALUE);
        goto L9
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent r1) {
        super.onTouchEvent(r1);
        return true;
    }

    public void setPrimaryBackground(Drawable r5) {
        Drawable r0 = this.f;
        if (r0 == null) goto L5;
        r0.setCallback(null);
        unscheduleDrawable(this.f);
    L5:
        this.f = r5;
        if (r5 == null) goto L10;
        r5.setCallback(this);
        View r6 = this.c;
        if (r6 == null) goto L10;
        this.f.setBounds(r6.getLeft(), this.c.getTop(), this.c.getRight(), this.c.getBottom());
    L10:
        boolean r1 = true;
        if (this.i == false) goto L16;
        if (this.h == null) goto L21;
    L20:
        r1 = false;
    L21:
        setWillNotDraw(r1);
        invalidate();
        invalidateOutline();
        return;
    L16:
        if (this.f != null) goto L20;
        if (this.g != null) goto L20;
        goto L20
    }

    public void setSplitBackground(Drawable r4) {
        Drawable r0 = this.h;
        if (r0 == null) goto L5;
        r0.setCallback(null);
        unscheduleDrawable(this.h);
    L5:
        this.h = r4;
        boolean r1 = false;
        if (r4 == null) goto L13;
        r4.setCallback(this);
        if (this.i == false) goto L13;
        Drawable r5 = this.h;
        if (r5 == null) goto L13;
        r5.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
    L13:
        if (this.i == false) goto L18;
        if (this.h != null) goto L22;
    L16:
        r1 = true;
    L22:
        setWillNotDraw(r1);
        invalidate();
        invalidateOutline();
        return;
    L18:
        if (this.f != null) goto L22;
        if (this.g != null) goto L22;
        goto L22
    }

    public void setStackedBackground(Drawable r5) {
        Drawable r0 = this.g;
        if (r0 == null) goto L5;
        r0.setCallback(null);
        unscheduleDrawable(this.g);
    L5:
        this.g = r5;
        if (r5 == null) goto L12;
        r5.setCallback(this);
        if (this.j == false) goto L12;
        Drawable r6 = this.g;
        if (r6 == null) goto L12;
        r6.setBounds(this.b.getLeft(), this.b.getTop(), this.b.getRight(), this.b.getBottom());
    L12:
        boolean r1 = true;
        if (this.i == false) goto L18;
        if (this.h == null) goto L23;
    L22:
        r1 = false;
    L23:
        setWillNotDraw(r1);
        invalidate();
        invalidateOutline();
        return;
    L18:
        if (this.f != null) goto L22;
        if (this.g != null) goto L22;
        goto L22
    }

    public void setTabContainer(a2 r3) {
        View r0 = this.b;
        if (r0 == null) goto L5;
        removeView(r0);
    L5:
        this.b = r3;
        if (r3 == null) goto L9;
        addView(r3);
        ViewGroup.LayoutParams r1 = r3.getLayoutParams();
        r1.width = -1;
        r1.height = -2;
        r3.setAllowCollapse(false);
        return;
    }

    public void setTransitioning(boolean r1) {
        this.a = r1;
        if (r1 == false) goto L5;
        int r2 = 393216;
    L6:
        setDescendantFocusability(r2);
        return;
    L5:
        r2 = 262144;
        goto L6
    }

    @Override // android.view.View
    public void setVisibility(int r3) {
        super.setVisibility(r3);
        if (r3 != 0) goto L5;
        boolean r4 = true;
    L6:
        Drawable r1 = this.f;
        if (r1 == null) goto L9;
        r1.setVisible(r4, false);
    L9:
        Drawable r2 = this.g;
        if (r2 == null) goto L12;
        r2.setVisible(r4, false);
    L12:
        Drawable r5 = this.h;
        if (r5 == null) goto L16;
        r5.setVisible(r4, false);
        return;
    L16:
        return;
    L5:
        r4 = false;
        goto L6
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public ActionMode startActionModeForChild(View r1, ActionMode.Callback r2) {
        return null;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public ActionMode startActionModeForChild(View r1, ActionMode.Callback r2, int r3) {
        if (r3 != 0) goto L4;
        return null;
    L4:
        return super.startActionModeForChild(r1, r2, r3);
    }

    @Override // android.view.View
    protected boolean verifyDrawable(Drawable r2) {
        if (r2 != this.f) goto L7;
        if (this.i == true) goto L7;
    L16:
        return true;
    L7:
        if (r2 != this.g) goto L11;
        if (this.j == true) goto L16;
    L11:
        if (r2 != this.h) goto L15;
        if (this.i == true) goto L16;
    L15:
        if (super.verifyDrawable(r2) == true) goto L16;
        return false;
    }
}
