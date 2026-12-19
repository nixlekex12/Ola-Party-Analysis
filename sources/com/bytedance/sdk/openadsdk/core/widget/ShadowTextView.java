package com.bytedance.sdk.openadsdk.core.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import androidx.annotation.Nullable;
import com.bytedance.sdk.openadsdk.core.customview.PAGTextView;

/* JADX INFO: loaded from: classes2.dex */
public class ShadowTextView extends PAGTextView {
    private RectF icD;
    private Paint pvs;
    private int vG;

    public ShadowTextView(Context r2) {
        this(r2, null);
    }

    public ShadowTextView(Context r2, @Nullable AttributeSet r3) {
        this(r2, r3, 0);
    }

    public ShadowTextView(Context r1, @Nullable AttributeSet r2, int r3) {
        super(r1, r2, r3);
        pvs();
    }

    private void pvs() {
        setTextColor(-1);
        Paint r0 = new Paint();
        this.pvs = r0;
        r0.setStyle(Paint.Style.FILL_AND_STROKE);
        this.pvs.setColor(Color.parseColor("#99333333"));
        this.pvs.setAntiAlias(true);
        this.pvs.setStrokeWidth(0.0f);
        this.icD = new RectF();
    }

    @Override // android.widget.TextView, android.view.View
    protected void onDraw(Canvas r6) {
        RectF r0 = this.icD;
        float r1 = r0.bottom;
        r6.drawRoundRect(r0, r1 / 2.0f, r1 / 2.0f, this.pvs);
        float r2 = getPaint().measureText(getText().toString());
        r6.translate((this.icD.right / 2.0f) - (r2 / 2.0f), 0.0f);
        super.onDraw(r6);
    }

    @Override // com.bytedance.sdk.openadsdk.core.customview.PAGTextView, android.widget.TextView, android.view.View
    protected void onMeasure(int r4, int r5) {
        super.onMeasure(r4, r5);
        int r6 = getMeasuredWidth();
        int r7 = getMeasuredHeight();
        if (r6 <= 0) goto L10;
        if (r7 <= 0) goto L10;
        int r1 = (int) getPaint().measureText("00");
        this.vG = r1;
        if (r6 >= r1) goto L8;
        r6 = r1;
    L8:
        int r8 = r6 + ((r7 / 2) * 2);
        setMeasuredDimension(r8, r7);
        this.icD.set(0.0f, 0.0f, r8, r7);
        return;
    L10:
        this.icD.set(0.0f, 0.0f, 0.0f, 0.0f);
    }
}
