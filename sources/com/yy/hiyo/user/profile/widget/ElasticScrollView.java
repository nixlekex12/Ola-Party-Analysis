package com.yy.hiyo.user.profile.widget;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.TranslateAnimation;
import androidx.core.widget.NestedScrollView;

/* JADX INFO: loaded from: classes9.dex */
public class ElasticScrollView extends NestedScrollView {
    private View F;
    private Rect G;
    private int H;
    private boolean I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private boolean f999J;

    public ElasticScrollView(Context r1, AttributeSet r2) {
        super(r1, r2);
        this.G = new Rect();
        this.I = true;
    }

    private void R() {
        TranslateAnimation r0 = new TranslateAnimation(0.0f, 0.0f, this.F.getTop(), this.G.top);
        r0.setDuration(200);
        r0.setFillAfter(true);
        this.F.startAnimation(r0);
        View r1 = this.F;
        Rect r2 = this.G;
        r1.layout(r2.left, r2.top, r2.right, r2.bottom);
        this.G.setEmpty();
        this.I = true;
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        if (getChildCount() <= 0) goto L5;
        this.F = getChildAt(0);
    L5:
        super.onFinishInflate();
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.View
    public boolean onTouchEvent(MotionEvent r9) {
        int r0 = r9.getAction();
        int r1 = (int) r9.getY();
        if (r0 == 1) goto L22;
        if (r0 != 2) goto L25;
        int r2 = r1 - this.H;
        if (this.I == false) goto L10;
        this.I = false;
        r2 = 0;
    L10:
        this.H = r1;
        if (this.f999J == false) goto L25;
        if (this.G.isEmpty() == false) goto L15;
        this.G.set(this.F.getLeft(), this.F.getTop(), this.F.getRight(), this.F.getBottom());
    L15:
        int r3 = r2 / 2;
        if ((this.F.getTop() + r3) <= this.G.top) goto L19;
        View r4 = this.F;
        r4.layout(r4.getLeft(), (this.F.getTop() + this.F.getTop()) - this.G.top, this.F.getRight(), (this.F.getBottom() + this.F.getTop()) - this.G.top);
        return super.onTouchEvent(r9);
    L19:
        View r10 = this.F;
        r10.layout(r10.getLeft(), this.F.getTop() + r3, this.F.getRight(), this.F.getBottom() + r3);
        return true;
    L25:
        return super.onTouchEvent(r9);
    L22:
        if (this.G.isEmpty() == true) goto L25;
        R();
        goto L25
    }

    public void setScrollerBottom(boolean r1) {
        this.f999J = r1;
    }
}
