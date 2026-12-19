package com.bytedance.sdk.openadsdk.core.widget;

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.webkit.WebView;

/* JADX INFO: loaded from: classes2.dex */
public class TTCornersWebView extends WebView {
    private int Jd;
    private final float[] NB;
    private int icD;
    private int pvs;
    private int vG;

    @Override // android.webkit.WebView, android.view.View
    public void onDraw(Canvas r7) {
        this.vG = getScrollX();
        this.Jd = getScrollY();
        Path r0 = new Path();
        int r2 = this.Jd;
        r0.addRoundRect(new RectF(0.0f, r2, this.vG + this.pvs, r2 + this.icD), this.NB, Path.Direction.CW);
        r7.clipPath(r0);
        super.onDraw(r7);
    }

    @Override // android.webkit.WebView, android.widget.AbsoluteLayout, android.view.View
    protected void onMeasure(int r1, int r2) {
        super.onMeasure(r1, r2);
        this.pvs = getMeasuredWidth();
        this.icD = getMeasuredHeight();
    }
}
