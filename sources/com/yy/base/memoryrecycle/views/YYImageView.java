package com.yy.base.memoryrecycle.views;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Looper;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.Animation;
import android.widget.ImageView;
import androidx.annotation.DrawableRes;
import com.live.party.R;
import com.yy.base.memoryrecycle.style.ViewStyleChangeHelper;

/* JADX INFO: loaded from: classes5.dex */
public class YYImageView extends ImageView implements d, com.yy.base.memoryrecycle.style.a {
    protected boolean a;
    private final ViewStyleChangeHelper b;
    private p c;

    public YYImageView(Context r3) {
        super(r3);
        this.b = new ViewStyleChangeHelper(this);
        this.c = new p("YYImageView");
        g(r3, null);
        f();
    }

    public YYImageView(Context r3, AttributeSet r4) {
        super(r3, r4);
        this.b = new ViewStyleChangeHelper(this);
        this.c = new p("YYImageView");
        g(r3, r4);
        f();
        com.yy.base.memoryrecycle.drawablerecycle.a.f(r3, this, r4);
    }

    public YYImageView(Context r2, AttributeSet r3, int r4) {
        super(r2, r3, r4);
        this.b = new ViewStyleChangeHelper(this);
        this.c = new p("YYImageView");
        g(r2, r3);
        f();
        com.yy.base.memoryrecycle.drawablerecycle.a.f(r2, this, r3);
    }

    private void g(Context r2, AttributeSet r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        this.b.p(r3);
        TypedArray r4 = r2.obtainStyledAttributes(r3, new int[]{R.attr.imageDirection, R.attr.src_async});
        int r5 = r4.getResourceId(1, 0);
        if (r5 == 0) goto L7;
        setSrcAsync(r5);
    L7:
        setImageDirection(r4.getInt(0, -1));
        r4.recycle();
    }

    private void setImageDirection(int r2) {
        if (r2 != 0) goto L6;
        Resources r3 = getContext().getResources();
        int r0 = R.integer.image_direction_ltr;
    L4:
        setRotationY(r3.getInteger(r0));
        return;
    L6:
        if (r2 != 1) goto L9;
        r3 = getContext().getResources();
        r0 = R.integer.image_direction_rtl;
        goto L4
    L9:
        if (r2 != 2) goto L12;
        r3 = getContext().getResources();
        r0 = R.integer.image_direction_locale;
        goto L4
    }

    @Override // com.yy.base.memoryrecycle.views.g
    public void addListener(g.a r2) {
        this.c.a(r2);
    }

    @Override // com.yy.base.memoryrecycle.views.g
    public /* synthetic */ boolean canRecycleRes() {
        return e.a(this);
    }

    @Override // com.yy.base.memoryrecycle.style.a
    public void changeStyle(int r2) {
        this.b.changeStyle(r2);
    }

    public boolean closeAutoRecycleDrawables() {
        return false;
    }

    @Override // android.view.View
    public void draw(Canvas r4) {
        if (com.yy.base.a.b == false) goto L26;
        super.draw(r4);
        return;
    L26:
        super.draw(r4);     // Catch: StackOverflowError -> L6 RuntimeException -> L12
    L30:
        return;
    L12:
        e = move-exception;
        boolean r0 = false;
        String r1 = e.getMessage();
        if (TextUtils.isEmpty(r1) == false) goto L16;
    L18:
        if (r0 == false) goto L23;
        com.yy.base.a.d("YYImageView", e);
        h.a r2 = h.a();
        if (r2 == null) goto L28;
        r2.b(e);
        return;
    L28:
        return;
    L23:
        throw new RuntimeException(e);
    L16:
        if (r1.contains("Canvas: trying to use a recycled bitmap") == false) goto L18;
        r0 = true;
    L6:
        e = move-exception;
        if (com.yy.base.memoryrecycle.a.a().a() == false) goto L11;
        return;
    L11:
        throw new RuntimeException(e);
    }

    public /* synthetic */ void f() {
        e.c(this);
    }

    @Override // android.view.View
    public void forceLayout() {
        p r0 = this.c;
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

    @Override // android.widget.ImageView
    public Drawable getDrawable() {
        com.yy.base.memoryrecycle.drawablerecycle.a.l(this);
        Drawable r0 = super.getDrawable();
        com.yy.base.memoryrecycle.drawablerecycle.a.m(this);
        return r0;
    }

    @Override // com.yy.base.memoryrecycle.views.d
    public Drawable getImageDrawableInner() {
        return super.getDrawable();
    }

    @Override // android.view.View
    public Object getTag(int r2) {
        return super.getTag(r2);
    L4:
        e = move-exception;
        com.yy.base.a.d("YYImageView", e);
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
        p r0 = this.c;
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
        p r0 = this.c;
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
        p r0 = this.c;
        if (r0 != null) goto L5;
    L7:
        super.invalidate(r2);
        return;
    L5:
        if (j.a(r0.h(this, r2)) == false) goto L7;
    }

    @Override // android.widget.ImageView, android.view.View, android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable r2) {
        p r0 = this.c;
        if (r0 != null) goto L5;
    L7:
        super.invalidateDrawable(r2);
        return;
    L5:
        if (j.a(r0.i(this, r2)) == false) goto L7;
    }

    @Override // android.view.View
    public void invalidateOutline() {
        p r0 = this.c;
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
        return this.c.k();
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onAttachedToWindow() {
        this.a = true;
        super.onAttachedToWindow();
        this.c.l(this);
        com.yy.base.memoryrecycle.drawablerecycle.a.e(this);
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDetachedFromWindow() {
        this.a = false;
        super.onDetachedFromWindow();
        this.c.m(this);
        com.yy.base.memoryrecycle.drawablerecycle.a.i(this);
    }

    public void onWindowInvisible() {
        this.c.p(this);
    }

    public void onWindowRealVisible() {
        this.c.q(this);
    }

    public /* synthetic */ boolean recycleRes() {
        return e.d(this);
    }

    @Override // com.yy.base.memoryrecycle.views.g
    public void removeListener(g.a r2) {
        this.c.s(r2);
    }

    @Override // android.view.View
    public void requestLayout() {
        p r0 = this.c;
        if (r0 != null) goto L5;
    L7:
        super.requestLayout();
        return;
    L5:
        if (j.a(r0.t(this)) == false) goto L7;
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

    @Override // android.widget.ImageView
    public void setImageBitmap(Bitmap r1) {
        super.setImageBitmap(r1);
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(Drawable r1) {
        super.setImageDrawable(r1);
        com.yy.base.memoryrecycle.drawablerecycle.a.o(this, r1);
    }

    @Override // android.widget.ImageView
    public void setImageResource(int r1) {
        super.setImageResource(r1);
        com.yy.base.memoryrecycle.drawablerecycle.a.n(this, r1);
    }

    public void setSrcAsync(@DrawableRes int r1) {
        if (r1 != 0) goto L5;
        yb();
        return;
    L5:
        setImageResource(r1);
    }

    @Override // android.view.View
    public void setTag(int r3, Object r4) {
        if (Looper.myLooper() != Looper.getMainLooper()) goto L5;
        super.setTag(r3, r4);
        return;
    L5:
        post(new l(this, r3, r4));
    }

    @Override // android.widget.ImageView, android.view.View
    public void setVisibility(int r2) {
        int r0 = getVisibility();
        super.setVisibility(r2);
        if (r0 == r2) goto L5;
        com.yy.base.memoryrecycle.drawablerecycle.a.p(this, r2);
    L5:
        this.c.w(this, r2);
    }

    @Override // android.view.View
    public void startAnimation(Animation r2) {
        super.startAnimation(r2);
        this.c.x(this, r2);
    }

    @Override // com.yy.base.memoryrecycle.views.d
    public void yb() {
        super.setImageDrawable(null);
    }
}
