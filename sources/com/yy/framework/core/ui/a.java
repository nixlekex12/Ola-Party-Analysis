package com.yy.framework.core.ui;

import android.content.Context;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYFrameLayout;

/* JADX INFO: loaded from: classes5.dex */
final class a extends YYFrameLayout {
    private FrameLayout.LayoutParams a;
    private b b;
    private C0854a c;
    private c d;

    /* JADX INFO: renamed from: com.yy.framework.core.ui.a$a, reason: collision with other inner class name */
    private static class C0854a extends FrameLayout {
        public C0854a(Context r1) {
            super(r1);
            setClipChildren(false);
        }
    }

    private static class b extends FrameLayout {
        private boolean a;
        private d0 b;

        public b(Context r1) {
            super(r1);
        }

        @Override // android.view.ViewGroup, android.view.View
        protected void dispatchDraw(Canvas r2) {
            if (this.a == true) goto L6;
            super.dispatchDraw(r2);
            return;
        }

        @Override // android.view.ViewGroup
        public boolean onInterceptTouchEvent(MotionEvent r2) {
            d0 r0 = this.b;
            if (r0 == null) goto L9;
            if (r0.a(r2) == false) goto L9;
            return true;
        L9:
            return super.onInterceptTouchEvent(r2);
        }

        @Override // android.view.View
        public boolean onTouchEvent(MotionEvent r2) {
            d0 r0 = this.b;
            if (r0 == null) goto L9;
            if (r0.onTouchEvent(r2) == false) goto L9;
            return true;
        L9:
            return super.onTouchEvent(r2);
        }
    }

    public a(Context r3) {
        super(r3);
        if (com.yy.base.g.a == false) goto L5;
        setBackgroundResource(R.color.white);
    L5:
        this.a = new FrameLayout.LayoutParams(-1, -1);
        b r0 = new b(r3);
        this.b = r0;
        addView(r0, this.a);
        C0854a r1 = new C0854a(r3);
        this.c = r1;
        addView(r1, this.a);
    }

    private boolean lc(int r4) {
        if (r4 < 0) goto L8;
        if (r4 > (this.b.getChildCount() - 1)) goto L8;
        return true;
    L8:
        if (com.yy.base.a.b == true) goto L10;
        com.yy.base.a.b("WindowLayer", "index illegal " + r4, new Object[0]);
    L10:
        return false;
    }

    void Ac(c r7) {
        int r0 = this.b.getChildCount();
        int r1 = 0;
        int r2 = 0;
    L3:
        if (r2 >= r0) goto L16;
        if (r7 != this.b.getChildAt(r2)) goto L15;
        c r3 = this.d;
        if (r3 == null) goto L11;
        r3.getRootWindow().clearAnimation();
        this.d.getRootWindow().onWindowStateChange((byte) 11);
        if (this.d.getStackTopWindow() == this.d.getRootWindow()) goto L11;
        this.d.getStackTopWindow().clearAnimation();
        this.d.getStackTopWindow().onWindowStateChange((byte) 11);
    L11:
        this.d = r7;
        r7.getRootWindow().onWindowStateChange((byte) 8);
        if (this.d.getRootWindow() == this.d.getStackTopWindow()) goto L14;
        this.d.getStackTopWindow().onWindowStateChange((byte) 8);
    L14:
        this.d.setVisibility(0);
    L15:
        r2 = r2 + 1;
    L16:
        if (r1 >= r0) goto L22;
        View r4 = this.b.getChildAt(r1);
        if (r4 == null) goto L21;
        if (r7 == r4) goto L21;
        r4.setVisibility(4);
    L21:
        r1 = r1 + 1;
        goto L16
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas r2) {
        com.yy.base.g.e(true);
        super.dispatchDraw(r2);
        com.yy.base.g.e(false);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent r8) {
        if (r8 == null) goto L4;
        int r0 = r8.getAction();
    L5:
        c r1 = this.d;
        if (r1 != null) goto L8;
    L11:
        boolean r9 = super.dispatchKeyEvent(r8);
        com.yy.base.a.l("ACWindowEnvironment", "super.dispatchKeyEvent action: %d, :%b", new Object[]{Integer.valueOf(r0), Boolean.valueOf(r9)});
        return r9;
    L8:
        if (r1.getStackTopWindow() == null) goto L11;
        AbstractWindow r2 = this.d.getStackTopWindow();
        boolean r10 = r2.dispatchKeyEvent(r8);
        com.yy.base.a.l("ACWindowEnvironment", "dispatchKeyEvent action: %d, :%b, %s", new Object[]{Integer.valueOf(r0), Boolean.valueOf(r10), r2.getName()});
        return r10;
    L4:
        r0 = -1;
        goto L5
    }

    void gc(View r2) {
        if (r2 != null) goto L4;
        return;
    L4:
        if (r2.getParent() == null) goto L6;
        ((ViewGroup) r2.getParent()).removeView(r2);
    L6:
        this.c.addView(r2);
    }

    void hc() {
        if (isLayoutRequested() == false) goto L9;
        ViewParent r0 = getParent();
        if (r0 != null) goto L7;
        return;
    L7:
        if (r0.isLayoutRequested() == true) goto L12;
        r0.requestLayout();
        return;
    L12:
        return;
    L9:
        forceLayout();
    }

    void jc(c r3, int r4, boolean r5) {
        r3.getRootWindow().onWindowStateChange((byte) 14);
        if (r5 == false) goto L5;
        this.b.addView(r3, r4);
        Ac(r3);
        return;
    L5:
        r3.setVisibility(4);
        this.b.addView(r3, r4);
    }

    c mc() {
        return this.d;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean r1, int r2, int r3, int r4, int r5) {
        super.onLayout(r1, r2, r3, r4, r5);
        if (r1 == false) goto L6;
        AbstractWindow.sWindowWidth = r4 - r2;
        AbstractWindow.sWindowHeight = r5 - r3;
        return;
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int r1, int r2) {
        super.onMeasure(r1, r2);
    }

    @Override // android.view.View
    protected void onSizeChanged(int r1, int r2, int r3, int r4) {
        super.onSizeChanged(r1, r2, r3, r4);
    }

    c pc(int r2) {
        if (lc(r2) == true) goto L5;
        return null;
    L5:
        return (c) this.b.getChildAt(r2);
    }

    int qc() {
        return this.b.getChildCount();
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, android.view.View, android.view.ViewParent
    public void requestLayout() {
        super.requestLayout();
    }

    public boolean uc(AbstractWindow r2) {
        c r0 = this.d;
        if (r0 != null) goto L5;
        return false;
    L5:
        return r0.Kc(r2);
    }

    public boolean wc(String r3) {
        if (TextUtils.isEmpty(r3) == false) goto L5;
        return false;
    L5:
        c r0 = this.d;
        if (r0 != null) goto L8;
        return false;
    L8:
        return r0.Mc(r3);
    }

    void xc(View r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        if (r3.getParent() == null) goto L10;
        ViewParent r0 = r3.getParent();
        C0854a r1 = this.c;
        if (r0 != r1) goto L11;
        r1.removeView(r3);
        return;
    L11:
        return;
    }
}
