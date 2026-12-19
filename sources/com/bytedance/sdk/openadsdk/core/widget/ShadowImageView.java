package com.bytedance.sdk.openadsdk.core.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import com.bytedance.sdk.openadsdk.core.customview.PAGImageView;

/* JADX INFO: loaded from: classes2.dex */
@SuppressLint({"AppCompatCustomView"})
public class ShadowImageView extends PAGImageView {
    private RectF icD;
    private Paint pvs;

    public ShadowImageView(Context r1) {
        super(r1);
        pvs();
    }

    private void pvs() {
        Paint r0 = new Paint();
        this.pvs = r0;
        r0.setStyle(Paint.Style.FILL_AND_STROKE);
        this.pvs.setColor(Color.parseColor("#99333333"));
        this.pvs.setAntiAlias(true);
        this.pvs.setStrokeWidth(0.0f);
        this.icD = new RectF();
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDraw(Canvas r5) {
        RectF r0 = this.icD;
        r5.drawRoundRect(r0, r0.right / 2.0f, r0.bottom / 2.0f, this.pvs);
        super.onDraw(r5);
    }

    @Override // com.bytedance.sdk.openadsdk.core.customview.PAGImageView, android.widget.ImageView, android.view.View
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
