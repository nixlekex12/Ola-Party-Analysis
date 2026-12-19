package com.yy.base.memoryrecycle.views;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Looper;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.Animation;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatButton;
import com.yy.base.memoryrecycle.style.ViewStyleChangeHelper;

/* JADX INFO: loaded from: classes5.dex */
public class YYButton extends AppCompatButton implements g, com.yy.base.memoryrecycle.style.a {
    private boolean a;
    private boolean b;
    private TextUtils.TruncateAt c;
    private final ViewStyleChangeHelper d;
    private p f;

    public YYButton(Context r2) {
        super(r2);
        this.d = new ViewStyleChangeHelper(this);
        this.f = new p("YYButton");
        b();
        a();
    }

    public YYButton(Context r4, AttributeSet r5) {
        super(r4, r5);
        ViewStyleChangeHelper r0 = new ViewStyleChangeHelper(this);
        this.d = r0;
        this.f = new p("YYButton");
        r0.p(r5);
        com.yy.base.memoryrecycle.drawablerecycle.a.f(r4, this, r5);
        b();
        a();
    }

    public YYButton(Context r3, AttributeSet r4, int r5) {
        super(r3, r4, r5);
        ViewStyleChangeHelper r6 = new ViewStyleChangeHelper(this);
        this.d = r6;
        this.f = new p("YYButton");
        r6.p(r4);
        com.yy.base.memoryrecycle.drawablerecycle.a.f(r3, this, r4);
        b();
        a();
    }

    private void a() {
        if (getMaxLines() == 1) goto L5;
        return;
    L5:
        if (Build.VERSION.SDK_INT > 21) goto L9;
        setEllipsize(null);
        return;
    }

    @Override // com.yy.base.memoryrecycle.views.g
    public void addListener(g.a r2) {
        this.f.a(r2);
    }

    public /* synthetic */ void b() {
        e.c(this);
    }

    @Override // com.yy.base.memoryrecycle.views.g
    public /* synthetic */ boolean canRecycleRes() {
        return e.a(this);
    }

    @Override // com.yy.base.memoryrecycle.style.a
    public void changeStyle(int r2) {
        this.d.changeStyle(r2);
    }

    @Override // com.yy.base.memoryrecycle.views.g
    public boolean closeAutoRecycleDrawables() {
        return false;
    }

    @Override // android.view.View
    public void forceLayout() {
        p r0 = this.f;
        if (r0 != null) goto L5;
    L7:
        super.forceLayout();
        return;
    L5:
        if (j.a(r0.d(this)) == false) goto L7;
    }

    @Override // android.view.View
    public Drawable getBackground() {
        if (this.b == true) goto L5;
        com.yy.base.memoryrecycle.drawablerecycle.a.j(this);
    L5:
        Drawable r0 = super.getBackground();
        if (this.b == true) goto L8;
        com.yy.base.memoryrecycle.drawablerecycle.a.k(this);
    L8:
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
        com.yy.base.a.d("YYButton", e);
        return null;
    }

    @Override // com.yy.base.memoryrecycle.views.g
    public View getTheRealView() {
        return this;
    }

    @Override // com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    @Override // android.view.View
    public void invalidate() {
        p r0 = this.f;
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
        p r0 = this.f;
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
        p r0 = this.f;
        if (r0 != null) goto L5;
    L7:
        super.invalidate(r2);
        return;
    L5:
        if (j.a(r0.h(this, r2)) == false) goto L7;
    }

    @Override // android.widget.TextView, android.view.View, android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable r2) {
        p r0 = this.f;
        if (r0 != null) goto L5;
    L7:
        super.invalidateDrawable(r2);
        return;
    L5:
        if (j.a(r0.i(this, r2)) == false) goto L7;
    }

    @Override // android.view.View
    public void invalidateOutline() {
        p r0 = this.f;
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
        return this.f.k();
    }

    @Override // android.widget.TextView, android.view.View
    protected void onAttachedToWindow() {
        this.a = true;
        super.onAttachedToWindow();
        this.f.l(this);
        com.yy.base.memoryrecycle.drawablerecycle.a.e(this);
        if (this.f.k() == true) goto L6;
        super.setEllipsize(this.c);
        return;
    }

    @Override // android.view.View
    protected void onDetachedFromWindow() {
        this.a = false;
        super.onDetachedFromWindow();
        this.f.m(this);
        com.yy.base.memoryrecycle.drawablerecycle.a.i(this);
        TextUtils.TruncateAt r0 = this.c;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0 != TextUtils.TruncateAt.MARQUEE) goto L9;
        super.setEllipsize(null);
        return;
    }

    @Override // com.yy.base.memoryrecycle.views.g
    public void onWindowInvisible() {
        this.f.p(this);
        TextUtils.TruncateAt r0 = this.c;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0 != TextUtils.TruncateAt.MARQUEE) goto L9;
        super.setEllipsize(null);
        return;
    }

    @Override // com.yy.base.memoryrecycle.views.g
    public void onWindowRealVisible() {
        this.f.q(this);
        if (isAttachToWindow() == false) goto L6;
        super.setEllipsize(this.c);
        return;
    }

    @Override // com.yy.base.memoryrecycle.views.g
    public /* synthetic */ boolean recycleRes() {
        return e.d(this);
    }

    @Override // com.yy.base.memoryrecycle.views.g
    public void removeListener(g.a r2) {
        this.f.s(r2);
    }

    @Override // android.view.View
    public void requestLayout() {
        p r0 = this.f;
        if (r0 != null) goto L5;
    L7:
        super.requestLayout();
        return;
    L5:
        if (j.a(r0.t(this)) == false) goto L7;
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.view.View
    public void setBackgroundDrawable(Drawable r2) {
        this.b = true;
        super.setBackgroundDrawable(r2);
        com.yy.base.memoryrecycle.drawablerecycle.a.h(this, r2);
        this.b = false;
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.view.View
    public void setBackgroundResource(int r2) {
        this.b = true;
        super.setBackgroundResource(r2);
        com.yy.base.memoryrecycle.drawablerecycle.a.g(this, r2);
        this.b = false;
    }

    @Override // com.yy.base.memoryrecycle.views.g
    public void setBackgroundToNull() {
        super.setBackgroundDrawable(null);
    }

    @Override // android.widget.TextView
    public void setCompoundDrawables(@Nullable Drawable r1, @Nullable Drawable r2, @Nullable Drawable r3, @Nullable Drawable r4) {
        super.setCompoundDrawables(r1, r2, r3, r4);
    }

    @Override // android.widget.TextView
    public void setEllipsize(TextUtils.TruncateAt r3) {
        if (getMaxLines() != 1) goto L7;
        if (Build.VERSION.SDK_INT > 21) goto L7;
        return;
    L7:
        if (isAttachToWindow() == true) goto L9;
    L11:
        this.c = r3;
        return;
    L9:
        if (isWindowInVisible() == true) goto L11;
        super.setEllipsize(r3);
        goto L11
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
        this.f.w(this, r2);
    }

    @Override // android.view.View
    public void startAnimation(Animation r2) {
        super.startAnimation(r2);
        this.f.x(this, r2);
    }
}
