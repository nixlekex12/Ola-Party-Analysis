package com.yy.base.memoryrecycle.views;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.Animation;
import com.yy.base.memoryrecycle.style.ViewStyleChangeHelper;

/* JADX INFO: loaded from: classes5.dex */
public class YYView extends View implements g, com.yy.base.memoryrecycle.style.a {
    private boolean a;
    private boolean b;
    private final ViewStyleChangeHelper c;
    private p d;

    public YYView(Context r2) {
        super(r2);
        this.c = new ViewStyleChangeHelper(this);
        this.d = new p("YYView");
        a();
    }

    public YYView(Context r4, AttributeSet r5) {
        super(r4, r5);
        ViewStyleChangeHelper r0 = new ViewStyleChangeHelper(this);
        this.c = r0;
        this.d = new p("YYView");
        r0.p(r5);
        a();
        com.yy.base.memoryrecycle.drawablerecycle.a.f(r4, this, r5);
    }

    public YYView(Context r3, AttributeSet r4, int r5) {
        super(r3, r4, r5);
        ViewStyleChangeHelper r6 = new ViewStyleChangeHelper(this);
        this.c = r6;
        this.d = new p("YYView");
        r6.p(r4);
        a();
        com.yy.base.memoryrecycle.drawablerecycle.a.f(r3, this, r4);
    }

    public /* synthetic */ void a() {
        e.c(this);
    }

    @Override // com.yy.base.memoryrecycle.views.g
    public void addListener(g.a r2) {
        this.d.a(r2);
    }

    @Override // com.yy.base.memoryrecycle.views.g
    public /* synthetic */ boolean canRecycleRes() {
        return e.a(this);
    }

    @Override // com.yy.base.memoryrecycle.style.a
    public void changeStyle(int r2) {
        this.c.changeStyle(r2);
    }

    @Override // com.yy.base.memoryrecycle.views.g
    public boolean closeAutoRecycleDrawables() {
        return this.b;
    }

    @Override // android.view.View
    public void forceLayout() {
        p r0 = this.d;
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
        com.yy.base.a.d("YYView", e);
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
        p r0 = this.d;
        if (r0 != null) goto L5;
    L7:
        super.invalidate();
        return;
    L5:
        if (j.a(r0.f(this)) == false) goto L7;
    }

    @Override // android.view.View
    @Deprecated
    public void invalidate(int r7, int r8, int r9, int r10) {
        p r0 = this.d;
        if (r0 != null) goto L5;
    L7:
        super.invalidate(r7, r8, r9, r10);
        return;
    L5:
        if (j.a(r0.g(this, r7, r8, r9, r10)) == false) goto L7;
    }

    @Override // android.view.View
    @Deprecated
    public void invalidate(Rect r2) {
        p r0 = this.d;
        if (r0 != null) goto L5;
    L7:
        super.invalidate(r2);
        return;
    L5:
        if (j.a(r0.h(this, r2)) == false) goto L7;
    }

    @Override // android.view.View, android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable r2) {
        p r0 = this.d;
        if (r0 != null) goto L5;
    L7:
        super.invalidateDrawable(r2);
        return;
    L5:
        if (j.a(r0.i(this, r2)) == false) goto L7;
    }

    @Override // android.view.View
    public void invalidateOutline() {
        p r0 = this.d;
        if (r0 != null) goto L5;
    L7:
        super.invalidateOutline();
        return;
    L5:
        if (j.a(r0.j(this)) == false) goto L7;
    }

    @Override // com.yy.base.memoryrecycle.views.g
    public boolean isAttachToWindow() {
        return this.a;
    }

    @Override // com.yy.base.memoryrecycle.views.g
    public boolean isWindowInVisible() {
        return this.d.k();
    }

    @Override // android.view.View
    protected void onAttachedToWindow() {
        this.a = true;
        super.onAttachedToWindow();
        this.d.l(this);
        com.yy.base.memoryrecycle.drawablerecycle.a.e(this);
    }

    @Override // android.view.View
    protected void onDetachedFromWindow() {
        this.a = false;
        super.onDetachedFromWindow();
        this.d.m(this);
        com.yy.base.memoryrecycle.drawablerecycle.a.i(this);
    }

    @Override // com.yy.base.memoryrecycle.views.g
    public void onWindowInvisible() {
        this.d.p(this);
    }

    @Override // com.yy.base.memoryrecycle.views.g
    public void onWindowRealVisible() {
        this.d.q(this);
    }

    @Override // com.yy.base.memoryrecycle.views.g
    public /* synthetic */ boolean recycleRes() {
        return e.d(this);
    }

    @Override // com.yy.base.memoryrecycle.views.g
    public void removeListener(g.a r2) {
        this.d.s(r2);
    }

    @Override // android.view.View
    public void requestLayout() {
        p r0 = this.d;
        if (r0 != null) goto L5;
    L7:
        super.requestLayout();
        return;
    L5:
        if (j.a(r0.t(this)) == false) goto L7;
    }

    public void setAutoRecycleDrawables(boolean r1) {
        this.b = r1;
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
        this.d.w(this, r2);
    }

    @Override // android.view.View
    public void startAnimation(Animation r2) {
        super.startAnimation(r2);
        this.d.x(this, r2);
    }
}
