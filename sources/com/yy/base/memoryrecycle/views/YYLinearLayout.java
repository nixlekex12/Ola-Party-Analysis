package com.yy.base.memoryrecycle.views;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.Animation;
import android.widget.LinearLayout;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.yy.base.memoryrecycle.style.ViewStyleChangeHelper;

/* JADX INFO: loaded from: classes5.dex */
public class YYLinearLayout extends LinearLayout implements g, com.yy.base.memoryrecycle.style.a {
    private p mCallbackHandler;
    private boolean mIsAttachToWindow;
    private final ViewStyleChangeHelper mViewStyleChangeHelper;

    public YYLinearLayout(Context r2) {
        super(r2);
        this.mViewStyleChangeHelper = new ViewStyleChangeHelper(this);
        this.mCallbackHandler = new p("YYLinearLayout");
        logCreate();
    }

    public YYLinearLayout(Context r4, @Nullable AttributeSet r5) {
        super(r4, r5);
        ViewStyleChangeHelper r0 = new ViewStyleChangeHelper(this);
        this.mViewStyleChangeHelper = r0;
        this.mCallbackHandler = new p("YYLinearLayout");
        r0.p(r5);
        logCreate();
        com.yy.base.memoryrecycle.drawablerecycle.a.f(r4, this, r5);
    }

    public YYLinearLayout(Context r3, @Nullable AttributeSet r4, int r5) {
        super(r3, r4, r5);
        ViewStyleChangeHelper r6 = new ViewStyleChangeHelper(this);
        this.mViewStyleChangeHelper = r6;
        this.mCallbackHandler = new p("YYLinearLayout");
        r6.p(r4);
        logCreate();
        com.yy.base.memoryrecycle.drawablerecycle.a.f(r3, this, r4);
    }

    @RequiresApi
    public YYLinearLayout(Context r2, AttributeSet r3, int r4, int r5) {
        super(r2, r3, r4, r5);
        ViewStyleChangeHelper r6 = new ViewStyleChangeHelper(this);
        this.mViewStyleChangeHelper = r6;
        this.mCallbackHandler = new p("YYLinearLayout");
        r6.p(r3);
        com.yy.base.memoryrecycle.drawablerecycle.a.f(r2, this, r3);
    }

    @Override // com.yy.base.memoryrecycle.views.g
    public void addListener(g.a r2) {
        this.mCallbackHandler.a(r2);
    }

    @Override // com.yy.base.memoryrecycle.views.g
    public /* synthetic */ boolean canRecycleRes() {
        return e.a(this);
    }

    @Override // com.yy.base.memoryrecycle.style.a
    public void changeStyle(int r2) {
        this.mViewStyleChangeHelper.changeStyle(r2);
    }

    @Override // com.yy.base.memoryrecycle.views.g
    public boolean closeAutoRecycleDrawables() {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas r1) {
        super.dispatchDraw(r1);     // Catch: Throwable -> L4
        return;
    L4:
        th = move-exception;
        com.yy.base.a.i(th);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent r1) {
        return super.dispatchTouchEvent(r1);
    L4:
        th = move-exception;
        com.yy.base.a.i(th);
        return false;
    }

    @Override // android.view.View
    public void draw(Canvas r1) {
        super.draw(r1);     // Catch: Throwable -> L4
        return;
    L4:
        th = move-exception;
        com.yy.base.a.i(th);
    }

    @Override // android.view.View
    public void forceLayout() {
        p r0 = this.mCallbackHandler;
        if (r0 != null) goto L5;
    L7:
        super.forceLayout();
        return;
    L5:
        if (j.a(r0.d(this)) == false) goto L7;
    }

    @Override // android.view.View
    public Drawable getBackground() {
        com.yy.base.memoryrecycle.drawablerecycle.a.j(this);
        Drawable r0 = super.getBackground();
        com.yy.base.memoryrecycle.drawablerecycle.a.k(this);
        return r0;
    }

    @Override // com.yy.base.memoryrecycle.views.g
    public Drawable getBackgroundInner() {
        return super.getBackground();
    }

    @Override // android.view.View
    public Object getTag(int r2) {
        return super.getTag(r2);
    L4:
        e = move-exception;
        com.yy.base.a.d("YYLinearLayout", e);
        return null;
    }

    @Override // com.yy.base.memoryrecycle.views.g
    public View getTheRealView() {
        return this;
    }

    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    @Override // android.view.View
    public void invalidate() {
        p r0 = this.mCallbackHandler;
        if (r0 != null) goto L5;
    L7:
        super.invalidate();
        return;
    L5:
        if (j.a(r0.f(this)) == false) goto L7;
    }

    @Override // android.view.View
    @Deprecated
    public void invalidate(int r8, int r9, int r10, int r11) {
        if (isInEditMode() == true) goto L9;
        p r1 = this.mCallbackHandler;
        if (r1 == null) goto L9;
        if (j.a(r1.g(this, r8, r9, r10, r11)) == false) goto L9;
        return;
    L9:
        super.invalidate(r8, r9, r10, r11);
    }

    @Override // android.view.View
    @Deprecated
    public void invalidate(Rect r2) {
        if (isInEditMode() == true) goto L9;
        p r0 = this.mCallbackHandler;
        if (r0 == null) goto L9;
        if (j.a(r0.h(this, r2)) == false) goto L9;
        return;
    L9:
        super.invalidate(r2);
    }

    @Override // android.view.View, android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable r2) {
        if (isInEditMode() == true) goto L9;
        p r0 = this.mCallbackHandler;
        if (r0 == null) goto L9;
        if (j.a(r0.i(this, r2)) == false) goto L9;
        return;
    L9:
        super.invalidateDrawable(r2);
    }

    @Override // android.view.View
    public void invalidateOutline() {
        if (isInEditMode() == true) goto L9;
        p r0 = this.mCallbackHandler;
        if (r0 == null) goto L9;
        if (j.a(r0.j(this)) == false) goto L9;
        return;
    L9:
        super.invalidateOutline();
    }

    @Override // com.yy.base.memoryrecycle.views.g
    public boolean isAttachToWindow() {
        return this.mIsAttachToWindow;
    }

    @Override // com.yy.base.memoryrecycle.views.g
    public boolean isWindowInVisible() {
        return this.mCallbackHandler.k();
    }

    public /* synthetic */ void logCreate() {
        e.c(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        this.mIsAttachToWindow = true;
        super.onAttachedToWindow();
        this.mCallbackHandler.l(this);
        com.yy.base.memoryrecycle.drawablerecycle.a.e(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        this.mIsAttachToWindow = false;
        super.onDetachedFromWindow();
        this.mCallbackHandler.m(this);
        com.yy.base.memoryrecycle.drawablerecycle.a.i(this);
    }

    public void onWindowInvisible() {
        k.a(this);
        this.mCallbackHandler.p(this);
    }

    public void onWindowRealVisible() {
        k.b(this);
        this.mCallbackHandler.q(this);
    }

    @Override // com.yy.base.memoryrecycle.views.g
    public /* synthetic */ boolean recycleRes() {
        return e.d(this);
    }

    @Override // android.view.ViewGroup
    public void removeAllViews() {
        if (com.yy.base.memoryrecycle.a.a().b() == false) goto L5;
        com.yy.base.a.d("MonitorRemoveView", new RuntimeException("removeAllViews()"));
    L5:
        super.removeAllViews();
    }

    @Override // android.view.ViewGroup
    public void removeAllViewsInLayout() {
        if (com.yy.base.memoryrecycle.a.a().b() == false) goto L5;
        com.yy.base.a.d("MonitorRemoveView", new RuntimeException("removeAllViewsInLayout()"));
    L5:
        super.removeAllViewsInLayout();
    }

    @Override // com.yy.base.memoryrecycle.views.g
    public void removeListener(g.a r2) {
        this.mCallbackHandler.s(r2);
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void removeView(View r3) {
        if (com.yy.base.memoryrecycle.a.a().b() == false) goto L5;
        com.yy.base.a.d("MonitorRemoveView", new RuntimeException("removeView"));
    L5:
        super.removeView(r3);
    }

    @Override // android.view.ViewGroup
    public void removeViewAt(int r3) {
        if (com.yy.base.memoryrecycle.a.a().b() == false) goto L5;
        com.yy.base.a.d("MonitorRemoveView", new RuntimeException("removeViewAt"));
    L5:
        super.removeViewAt(r3);
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        if (isInEditMode() == true) goto L9;
        p r0 = this.mCallbackHandler;
        if (r0 == null) goto L9;
        if (j.a(r0.t(this)) == false) goto L9;
        return;
    L9:
        super.requestLayout();
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable r1) {
        super.setBackgroundDrawable(r1);
        com.yy.base.memoryrecycle.drawablerecycle.a.h(this, r1);
    }

    @Override // android.view.View
    public void setBackgroundResource(int r1) {
        super.setBackgroundResource(r1);
        com.yy.base.memoryrecycle.drawablerecycle.a.g(this, r1);
    }

    @Override // com.yy.base.memoryrecycle.views.g
    public void setBackgroundToNull() {
        super.setBackgroundDrawable(null);
    }

    @Override // android.view.View
    public void setForeground(Drawable r1) {
        super.setForeground(r1);
    }

    @Override // android.view.View
    public void setTag(int r3, Object r4) {
        if (Looper.myLooper() != Looper.getMainLooper()) goto L5;
        super.setTag(r3, r4);
        return;
    L5:
        post(new l(this, r3, r4));
    }

    @Override // android.view.View
    public void setVisibility(int r2) {
        super.setVisibility(r2);
        com.yy.base.memoryrecycle.drawablerecycle.a.p(this, r2);
        this.mCallbackHandler.w(this, r2);
    }

    @Override // android.view.View
    public void startAnimation(Animation r2) {
        super.startAnimation(r2);
        this.mCallbackHandler.x(this, r2);
    }
}
