package com.yy.weight.rclayout;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.TypedValue;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.memoryrecycle.views.e;

/* JADX INFO: loaded from: classes10.dex */
@Deprecated
public class RoundedRelativeLayout extends YYRelativeLayout {
    private Path a;
    private float b;
    private int c;
    private int d;

    public RoundedRelativeLayout(Context r1, AttributeSet r2) {
        super(r1, r2);
        init();
    }

    public RoundedRelativeLayout(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
        init();
    }

    private void S() {
        if (this.a != null) goto L5;
        this.a = new Path();
    L5:
        this.a.reset();
        this.a.moveTo(this.b, 0.0f);
        this.a.lineTo(this.c - this.b, 0.0f);
        Path r0 = this.a;
        int r3 = this.c;
        float r5 = this.b;
        r0.arcTo(new RectF(r3 - (r5 * 2.0f), 0.0f, r3, r5 * 2.0f), 270.0f, 90.0f);
        this.a.lineTo(this.c, this.d - this.b);
        Path r1 = this.a;
        int r4 = this.c;
        float r7 = this.b;
        int r8 = this.d;
        r1.arcTo(new RectF(r4 - (r7 * 2.0f), r8 - (r7 * 2.0f), r4, r8), 0.0f, 90.0f);
        this.a.lineTo(this.b, this.d);
        Path r2 = this.a;
        int r6 = this.d;
        float r9 = this.b;
        r2.arcTo(new RectF(0.0f, r6 - (r9 * 2.0f), r9 * 2.0f, r6), 90.0f, 90.0f);
        this.a.lineTo(0.0f, this.b);
        Path r10 = this.a;
        float r11 = this.b;
        r10.arcTo(new RectF(0.0f, 0.0f, r11 * 2.0f, r11 * 2.0f), 180.0f, 90.0f);
        this.a.close();
    }

    private float T(Context r2, int r3) {
        return TypedValue.applyDimension(1, r3, r2.getResources().getDisplayMetrics());
    }

    private void init() {
        this.b = T(getContext(), 10);
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout, android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas r2) {
        r2.save();
        r2.clipPath(this.a);
        super.dispatchDraw(r2);
        r2.restore();
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    @Override // android.widget.RelativeLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean r1, int r2, int r3, int r4, int r5) {
        super.onLayout(r1, r2, r3, r4, r5);
        if (r1 == false) goto L6;
        this.c = getMeasuredWidth();
        this.d = getMeasuredHeight();
        S();
        return;
    }

    public void setCornerRadius(float r1) {
        this.b = r1;
    }
}
