package com.yy.weight.rclayout;

import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.Checkable;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.memoryrecycle.views.e;
import com.yy.weight.rclayout.helper.a;
import com.yy.weight.rclayout.helper.b;

/* JADX INFO: loaded from: classes10.dex */
public class RCRelativeLayout extends YYRelativeLayout implements Checkable, a {
    b a;

    public RCRelativeLayout(Context r2) {
        this(r2, null);
    }

    public RCRelativeLayout(Context r2, AttributeSet r3) {
        this(r2, r3, 0);
    }

    public RCRelativeLayout(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
        b r4 = new b();
        this.a = r4;
        r4.b(r1, r2);
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout, android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas r4) {
        r4.saveLayer(this.a.k, null, 31);
        super.dispatchDraw(r4);
        this.a.c(r4);
        r4.restore();
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout, android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent r6) {
        int r0 = r6.getAction();
        if (r0 == 0) goto L5;
    L7:
        if (r0 != 0) goto L9;
    L14:
        refreshDrawableState();
    L16:
        return super.dispatchTouchEvent(r6);
    L9:
        if (r0 == 1) goto L14;
        if (r0 != 3) goto L16;
        setPressed(false);
        goto L14
    L5:
        if (this.a.j.contains((int) r6.getX(), (int) r6.getY()) == true) goto L7;
        return false;
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout, android.view.View
    public void draw(Canvas r2) {
        if (this.a.i == false) goto L5;
        r2.save();
        r2.clipPath(this.a.b);
        super.draw(r2);
        r2.restore();
        return;
    L5:
        super.draw(r2);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        this.a.a(this);
    }

    public float getBottomLeftRadius() {
        return this.a.a[4];
    }

    public float getBottomRightRadius() {
        return this.a.a[6];
    }

    public int getStrokeColor() {
        return this.a.f;
    }

    public int getStrokeWidth() {
        return this.a.h;
    }

    public float getTopLeftRadius() {
        return this.a.a[0];
    }

    public float getTopRightRadius() {
        return this.a.a[2];
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout, android.view.View
    public void invalidate() {
        b r0 = this.a;
        if (r0 == null) goto L5;
        r0.e(this);
    L5:
        super.invalidate();
    }

    @Override // android.widget.Checkable
    public boolean isChecked() {
        return this.a.l;
    }

    @Override // android.view.View
    protected void onSizeChanged(int r1, int r2, int r3, int r4) {
        super.onSizeChanged(r1, r2, r3, r4);
        this.a.d(this, r1, r2);
    }

    public void setBottomLeftRadius(int r3) {
        float[] r0 = this.a.a;
        float r4 = r3;
        r0[6] = r4;
        r0[7] = r4;
        invalidate();
    }

    public void setBottomRightRadius(int r3) {
        float[] r0 = this.a.a;
        float r4 = r3;
        r0[4] = r4;
        r0[5] = r4;
        invalidate();
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean r3) {
        b r0 = this.a;
        if (r0.l == r3) goto L8;
        r0.l = r3;
        refreshDrawableState();
        b r4 = this.a;
        b.a r1 = r4.m;
        if (r1 == null) goto L9;
        r1.a(this, r4.l);
        return;
    L9:
        return;
    }

    public void setClipBackground(boolean r2) {
        this.a.i = r2;
        invalidate();
    }

    public void setOnCheckedChangeListener(b.a r2) {
        this.a.m = r2;
    }

    public void setRadius(int r4) {
        int r0 = 0;
    L3:
        float[] r1 = this.a.a;
        if (r0 >= r1.length) goto L6;
        r1[r0] = r4;
        r0 = r0 + 1;
        goto L3
    L6:
        invalidate();
    }

    public void setRoundAsCircle(boolean r2) {
        this.a.d = r2;
        invalidate();
    }

    @Override // com.yy.weight.rclayout.helper.a
    public void setStrokeColor(int r2) {
        this.a.f = r2;
        invalidate();
    }

    public void setStrokeWidth(int r2) {
        this.a.h = r2;
        invalidate();
    }

    public void setTopLeftRadius(int r3) {
        float[] r0 = this.a.a;
        float r4 = r3;
        r0[0] = r4;
        r0[1] = r4;
        invalidate();
    }

    public void setTopRightRadius(int r3) {
        float[] r0 = this.a.a;
        float r4 = r3;
        r0[2] = r4;
        r0[3] = r4;
        invalidate();
    }

    @Override // android.widget.Checkable
    public void toggle() {
        setChecked(!this.a.l);
    }
}
