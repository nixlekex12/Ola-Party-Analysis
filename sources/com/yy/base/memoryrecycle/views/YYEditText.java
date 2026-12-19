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
import android.widget.EditText;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.yy.base.memoryrecycle.style.ViewStyleChangeHelper;

/* JADX INFO: loaded from: classes5.dex */
public class YYEditText extends EditText implements g, com.yy.base.memoryrecycle.style.a {
    private boolean a;
    private TextUtils.TruncateAt b;
    private final ViewStyleChangeHelper c;
    private p d;

    public YYEditText(Context r4, AttributeSet r5) {
        super(r4, r5);
        ViewStyleChangeHelper r0 = new ViewStyleChangeHelper(this);
        this.c = r0;
        this.d = new p("YYEditText");
        r0.p(r5);
        com.yy.base.memoryrecycle.drawablerecycle.a.f(r4, this, r5);
        d();
    }

    public YYEditText(Context r3, AttributeSet r4, int r5) {
        super(r3, r4, r5);
        ViewStyleChangeHelper r6 = new ViewStyleChangeHelper(this);
        this.c = r6;
        this.d = new p("YYEditText");
        r6.p(r4);
        com.yy.base.memoryrecycle.drawablerecycle.a.f(r3, this, r4);
        d();
    }

    public static /* synthetic */ void a(YYEditText r0, CharSequence r1, TextView.BufferType r2) {
        r0.e(r1, r2);
    }

    static /* synthetic */ void b(YYEditText r0, CharSequence r1, TextView.BufferType r2) {
        super.setText(r1, r2);
    }

    private void c() {
        if (getMaxLines() == 1) goto L5;
        return;
    L5:
        if (Build.VERSION.SDK_INT > 21) goto L9;
        setEllipsize(null);
        return;
    }

    private void d() {
        f();
        c();
        if (Build.VERSION.SDK_INT < 26) goto L6;
        setImportantForAutofill(8);
        return;
    }

    private /* synthetic */ void e(CharSequence r2, TextView.BufferType r3) {
        b(this, r2, r3);     // Catch: Exception -> L4
        return;
    L4:
        e = move-exception;
        com.yy.base.a.c("YYEditText", "setText", new Object[]{e});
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
        return false;
    }

    public /* synthetic */ void f() {
        e.c(this);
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
        com.yy.base.a.d("YYEditText", e);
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

    @Override // android.widget.TextView, android.view.View, android.graphics.drawable.Drawable.Callback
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

    @Override // android.widget.TextView, android.view.View
    protected void onAttachedToWindow() {
        this.a = true;
        super.onAttachedToWindow();
        this.d.l(this);
        com.yy.base.memoryrecycle.drawablerecycle.a.e(this);
        if (this.d.k() == true) goto L6;
        super.setEllipsize(this.b);
        return;
    }

    @Override // android.view.View
    protected void onDetachedFromWindow() {
        this.a = false;
        super.onDetachedFromWindow();
        this.d.m(this);
        com.yy.base.memoryrecycle.drawablerecycle.a.i(this);
        TextUtils.TruncateAt r0 = this.b;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0 != TextUtils.TruncateAt.MARQUEE) goto L9;
        super.setEllipsize(null);
        return;
    }

    @Override // android.widget.TextView, android.view.View
    protected void onFocusChanged(boolean r1, int r2, Rect r3) {
        super.onFocusChanged(r1, r2, r3);     // Catch: Throwable -> L4
        return;
    L4:
        th = move-exception;
        if (com.yy.base.a.b == true) goto L14;
        if (th.toString().contains("java.lang.SecurityException: No access to content://com.sec.android.semclipboardprovider") == false) goto L14;
        h.a r4 = h.a();
        if (r4 == null) goto L25;
        r4.c(th);
        return;
    L25:
        return;
    L14:
        if (com.yy.base.a.b == true) goto L22;
        if (th.toString().contains("Caused by: android.os.RemoteException: Remote stack trace") == false) goto L22;
        h.a r5 = h.a();
        if (r5 == null) goto L26;
        r5.c(th);
        return;
    L26:
        return;
    L22:
        throw new RuntimeException(th);
    }

    @Override // com.yy.base.memoryrecycle.views.g
    public void onWindowInvisible() {
        this.d.p(this);
        TextUtils.TruncateAt r0 = this.b;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0 != TextUtils.TruncateAt.MARQUEE) goto L9;
        super.setEllipsize(null);
        return;
    }

    @Override // com.yy.base.memoryrecycle.views.g
    public void onWindowRealVisible() {
        this.d.q(this);
        if (isAttachToWindow() == false) goto L6;
        super.setEllipsize(this.b);
        return;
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

    @Override // android.widget.TextView
    public void setCompoundDrawables(@Nullable Drawable r1, @Nullable Drawable r2, @Nullable Drawable r3, @Nullable Drawable r4) {
        super.setCompoundDrawables(r1, r2, r3, r4);
    }

    @Override // android.widget.EditText, android.widget.TextView
    public void setEllipsize(TextUtils.TruncateAt r3) {
        if (getMaxLines() != 1) goto L7;
        if (Build.VERSION.SDK_INT > 21) goto L7;
        return;
    L7:
        if (isAttachToWindow() == true) goto L9;
    L11:
        this.b = r3;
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

    @Override // android.widget.EditText
    public void setSelection(int r2) {
        super.setSelection(r2);     // Catch: IndexOutOfBoundsException -> L4
        return;
    L4:
        e = move-exception;
        com.yy.base.a.d("YYEditText", e);
    }

    @Override // android.widget.EditText
    public void setSelection(int r1, int r2) {
        super.setSelection(r1, r2);     // Catch: IndexOutOfBoundsException -> L4
        return;
    L4:
        e = move-exception;
        com.yy.base.a.d("YYEditText", e);
    }

    @Override // android.view.View
    public void setTag(int r3, Object r4) {
        if (Looper.myLooper() != Looper.getMainLooper()) goto L5;
        super.setTag(r3, r4);
        return;
    L5:
        post(new l(this, r3, r4));
    }

    @Override // android.widget.EditText, android.widget.TextView
    public void setText(final CharSequence r4, final TextView.BufferType r5) {
        super.setText(r4, r5);     // Catch: Exception -> L4
        return;
    L4:
        e = move-exception;
        com.yy.base.a.c("YYEditText", "setText", new Object[]{e});
        post(new n(this, r4, r5));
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
