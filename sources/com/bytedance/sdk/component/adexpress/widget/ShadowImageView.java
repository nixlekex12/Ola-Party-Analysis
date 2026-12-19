package com.bytedance.sdk.component.adexpress.widget;

import android.annotation.SuppressLint;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.widget.ImageView;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"AppCompatCustomView"})
public class ShadowImageView extends ImageView {
    private RectF icD;
    private Paint pvs;

    @Override // android.widget.ImageView, android.view.View
    protected void onDraw(Canvas r5) {
        RectF r0 = this.icD;
        r5.drawRoundRect(r0, r0.right / 2.0f, r0.bottom / 2.0f, this.pvs);
        super.onDraw(r5);
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onMeasure(int r3, int r4) {
        super.onMeasure(r3, r4);
        if (this.icD.right == getMeasuredWidth()) goto L5;
    L6:
        this.icD.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
        return;
    L5:
        if (this.icD.bottom != getMeasuredHeight()) goto L6;
    }
}
