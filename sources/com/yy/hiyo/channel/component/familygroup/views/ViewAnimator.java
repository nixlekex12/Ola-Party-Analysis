package com.yy.hiyo.channel.component.familygroup.views;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import androidx.annotation.AnimRes;
import com.yy.base.memoryrecycle.views.YYFrameLayout;

/* JADX INFO: loaded from: classes6.dex */
public class ViewAnimator extends YYFrameLayout {
    int a;
    boolean b;
    boolean c;
    Animation d;
    Animation f;

    public ViewAnimator(Context r1, AttributeSet r2) {
        super(r1, r2);
        this.b = true;
        this.c = true;
    }

    public boolean gc(int r3) {
        this.a = r3;
        boolean r1 = false;
        if (r3 < getChildCount()) goto L6;
        return false;
    L6:
        if (r3 >= 0) goto L9;
        this.a = getChildCount() - 1;
    L9:
        if (getFocusedChild() == null) goto L11;
        r1 = true;
    L11:
        mc(this.a);
        if (r1 == false) goto L14;
        requestFocus(2);
    L14:
        return true;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        return ViewAnimator.class.getName();
    }

    public boolean getAnimateFirstView() {
        return this.c;
    }

    @Override // android.view.View
    public int getBaseline() {
        if (getCurrentView() == null) goto L6;
        return getCurrentView().getBaseline();
    L6:
        return super.getBaseline();
    }

    public View getCurrentView() {
        return getChildAt(this.a);
    }

    public int getDisplayedChild() {
        return this.a;
    }

    public Animation getInAnimation() {
        return this.d;
    }

    public Animation getOutAnimation() {
        return this.f;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public void hc(Context r1, @AnimRes int r2) {
        setInAnimation(AnimationUtils.loadAnimation(r1, r2));
    }

    public void jc(Context r1, @AnimRes int r2) {
        setOutAnimation(AnimationUtils.loadAnimation(r1, r2));
    }

    public boolean lc() {
        return gc(this.a + 1);
    }

    void mc(int r2) {
        pc(r2, true);
    }

    void pc(int r7, boolean r8) {
        int r0 = getChildCount();
        int r2 = 0;
    L3:
        if (r2 >= r0) goto L22;
        View r3 = getChildAt(r2);
        if (r2 != r7) goto L11;
        if (r8 == false) goto L10;
        Animation r4 = this.d;
        if (r4 == null) goto L10;
        r3.startAnimation(r4);
    L10:
        r3.setVisibility(0);
        this.b = false;
    L21:
        r2 = r2 + 1;
        goto L3
    L11:
        if (r8 == false) goto L18;
        if (this.f == null) goto L18;
        if (r3.getVisibility() != 0) goto L18;
        r3.startAnimation(this.f);
    L20:
        r3.setVisibility(8);
    L18:
        if (r3.getAnimation() != this.d) goto L20;
        r3.clearAnimation();
        goto L20
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, android.view.ViewGroup
    public void removeAllViews() {
        super.removeAllViews();
        this.a = 0;
        this.b = true;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, android.view.ViewGroup, android.view.ViewManager
    public void removeView(View r1) {
        int r2 = indexOfChild(r1);
        if (r2 < 0) goto L6;
        removeViewAt(r2);
        return;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, android.view.ViewGroup
    public void removeViewAt(int r4) {
        super.removeViewAt(r4);
        int r0 = getChildCount();
        if (r0 != 0) goto L5;
        this.a = 0;
        this.b = true;
        return;
    L5:
        int r2 = this.a;
        if (r2 < r0) goto L8;
        gc(r0 - 1);
        return;
    L8:
        if (r2 != r4) goto L13;
        gc(r2);
        return;
    }

    @Override // android.view.ViewGroup
    public void removeViewInLayout(View r1) {
        removeView(r1);
    }

    @Override // android.view.ViewGroup
    public void removeViews(int r2, int r3) {
        super.removeViews(r2, r3);
        if (getChildCount() != 0) goto L5;
        this.a = 0;
        this.b = true;
        return;
    L5:
        int r0 = this.a;
        if (r0 >= r2) goto L8;
        return;
    L8:
        if (r0 >= (r2 + r3)) goto L13;
        gc(r0);
        return;
    }

    @Override // android.view.ViewGroup
    public void removeViewsInLayout(int r1, int r2) {
        removeViews(r1, r2);
    }

    public void setAnimateFirstView(boolean r1) {
        this.c = r1;
    }

    public void setInAnimation(Animation r1) {
        this.d = r1;
    }

    public void setOutAnimation(Animation r1) {
        this.f = r1;
    }
}
