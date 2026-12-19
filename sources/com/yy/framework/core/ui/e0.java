package com.yy.framework.core.ui;

import android.content.Context;
import android.graphics.Canvas;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes5.dex */
public class e0 extends YYFrameLayout {
    private static boolean b;
    private boolean a;

    static {
    }

    public e0(Context r1) {
        super(r1);
        this.a = true;
        setVisibility(8);
    }

    private boolean gc() {
        int r0 = getChildCount();
        int r2 = 0;
    L3:
        if (r2 >= r0) goto L10;
        View r3 = getChildAt(r2);
        if ((r3 instanceof l) == false) goto L9;
        if (((l) r3).isEnableTouchThrough() == true) goto L9;
        return false;
    L9:
        r2 = r2 + 1;
        goto L3
    L10:
        return true;
    }

    private boolean mc(boolean r7) {
        int r0 = getChildCount();
        int r1 = 0;
        ArrayList r3 = null;
        boolean r2 = false;
    L3:
        if (r1 >= r0) goto L14;
        View r4 = getChildAt(r1);
        if ((r4 instanceof l) == false) goto L13;
        l r5 = (l) r4;
        if (r5.isShowing() == false) goto L9;
    L10:
        if (r3 != null) goto L12;
        r3 = new ArrayList(r0);
    L12:
        r3.add(r5);
        r2 = true;
        goto L13
    L9:
        if (r5.isShowAnimating() == false) goto L10;
    L13:
        r1 = r1 + 1;
        goto L3
    L14:
        if (r3 == null) goto L19;
        Iterator r6 = r3.iterator();
    L17:
        if (r6.hasNext() == false) goto L19;
        ((l) r6.next()).hide(r7);
    L19:
        return r2;
    }

    private boolean pc() {
        int r0 = getChildCount() - 1;
        boolean r2 = false;
    L3:
        if (r0 < 0) goto L18;
        View r3 = getChildAt(r0);
        if ((r3 instanceof l) == false) goto L16;
        l r4 = (l) r3;
        if (r4.canKeyback() == true) goto L10;
    L8:
        r2 = true;
        goto L16
    L10:
        if (r4.isShowing() == false) goto L12;
    L13:
        r4.hide(r4.isKeyBackAnimateEnable());
        r4.hidePanelByOutSide();
        if (r4.isKeybackOnlyMe() == false) goto L8;
        return true;
    L12:
        if (r4.isShowAnimating() == false) goto L13;
    L16:
        r0 = r0 - 1;
        goto L3
    L18:
        return r2;
    }

    private boolean qc(int r4) {
        if (r4 < 0) goto L14;
        View r0 = getChildAt(r4);
        if ((r0 instanceof l) == false) goto L13;
        l r1 = (l) r0;
        if (r1.canHideOutside() == true) goto L9;
        return true;
    L9:
        if (r1.isEnableTouchThrough() == true) goto L13;
        r1.hide(r1.isOutHideAnim());
        r1.hidePanelByOutSide();
        return true;
    L13:
        return qc(r4 - 1);
    L14:
        return false;
    }

    private boolean uc() {
        int r0 = getChildCount();
        int r1 = 0;
        boolean r2 = false;
    L3:
        if (r1 >= r0) goto L12;
        View r3 = getChildAt(r1);
        if ((r3 instanceof l) == false) goto L11;
        l r4 = (l) r3;
        if (r4.isShowing() == false) goto L11;
        if (r4.isInterceptorBackKeyEvent() == false) goto L11;
        r2 = true;
    L11:
        r1 = r1 + 1;
        goto L3
    L12:
        return r2;
    }

    public void Ac(l r2, boolean r3) {
        if (r2 != null) goto L4;
        return;
    L4:
        setVisibility(0);
        r2.setPanelLayer(this);
        r2.show(r3);
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas r1) {
        super.dispatchDraw(r1);
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, android.view.View
    public void draw(Canvas r1) {
        super.draw(r1);
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public boolean hc() {
        int r0 = getChildCount();
        int r2 = 0;
    L3:
        if (r2 >= r0) goto L11;
        View r3 = getChildAt(r2);
        if ((r3 instanceof l) == false) goto L10;
        if (((l) r3).isShowing() == false) goto L10;
        return true;
    L10:
        r2 = r2 + 1;
        goto L3
    L11:
        return false;
    }

    public void jc(l r1, boolean r2) {
        if (r1 != null) goto L4;
        return;
    L4:
        r1.hide(r2);
    }

    public boolean lc() {
        return mc(true);
    }

    void o9(l r1) {
        if (hc() == true) goto L6;
        setVisibility(8);
        return;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent r3) {
        if (r3.getAction() != 0) goto L8;
        if (gc() == true) goto L15;
        return true;
    L15:
        return super.onTouchEvent(r3);
    L8:
        if (r3.getAction() != 1) goto L15;
        if (gc() == true) goto L15;
        if (qc(getChildCount()) == false) goto L15;
        return true;
    }

    @Override // android.view.ViewGroup
    public void onViewAdded(View r1) {
        super.onViewAdded(r1);
    }

    @Override // android.view.ViewGroup
    public void onViewRemoved(View r1) {
        super.onViewRemoved(r1);
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, android.view.View
    public void setVisibility(int r1) {
        super.setVisibility(r1);
    }

    public boolean wc(KeyEvent r4) {
        if (r4.getKeyCode() == 4) goto L6;
        return false;
    L6:
        if (r4.getAction() != 0) goto L9;
        b = true;
    L18:
        return false;
    L9:
        if (r4.getAction() != 1) goto L18;
        boolean r5 = b;
        b = false;
        if (r5 == true) goto L13;
    L17:
        return true;
    L13:
        if (uc() == true) goto L16;
        return false;
    L16:
        if (pc() == false) goto L18;
        goto L17
    }

    public void xc(l r5, boolean r6) {
        if (r5 != null) goto L4;
        return;
    L4:
        mc(false);
        setVisibility(0);
        r5.setPanelLayer(this);
        r5.show(r6);
        if (com.yy.base.g.f == false) goto L11;
        String r7 = r5.getClass().getName();
        if (r7.contains("BasePanel") == false) goto L9;
        com.yy.base.logger.m.l("onCreate BasePanel", "panel name :" + r5.getChildAt(0).getClass().getName(), new Object[0]);
        return;
    L9:
        com.yy.base.logger.m.l("onCreate BasePanel", "panel name :" + r7, new Object[0]);
        return;
    }
}
