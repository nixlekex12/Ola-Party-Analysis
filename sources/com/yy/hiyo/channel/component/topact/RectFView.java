package com.yy.hiyo.channel.component.topact;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.SweepGradient;
import android.util.AttributeSet;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.base.utils.w0;

/* JADX INFO: loaded from: classes7.dex */
public class RectFView extends YYView {
    public static final int i = 0;
    private Paint f;
    private int g;
    int[] h;

    static {
        i = w0.d(2.0f);
    }

    public RectFView(Context r1, AttributeSet r2) {
        super(r1, r2);
        this.h = new int[]{0, -1, 0};
        Paint r3 = new Paint();
        this.f = r3;
        r3.setStrokeWidth(i);
        this.f.setStyle(Paint.Style.STROKE);
        this.f.setAntiAlias(true);
    }

    @Override // com.yy.base.memoryrecycle.views.YYView, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // android.view.View
    protected void onDraw(Canvas r12) {
        super.onDraw(r12);
        int r0 = this.g + 1;
        this.g = r0;
        if (r0 != 360) goto L5;
        this.g = 0;
    L5:
        int r3 = this.g;
        float[] r1 = {(r3 * 1.0f) / 360.0f, ((r3 + 60) * 1.0f) / 360.0f, ((r3 + 120) * 1.0f) / 360.0f};
        int r4 = getWidth();
        int r7 = getHeight();
        if (this.g <= 240) goto L8;
        r12.save();
        r12.rotate(180.0f, r4 / 2, r7 / 2);
        int r8 = this.g - 180;
        r1[0] = (r8 * 1.0f) / 360.0f;
        r1[1] = ((r8 + 60) * 1.0f) / 360.0f;
        r1[2] = ((r8 + 120) * 1.0f) / 360.0f;
    L8:
        this.f.setShader(new SweepGradient(getMeasuredWidth() / 2, getMeasuredHeight() / 2, this.h, r1));
        RectF r2 = new RectF();
        int r5 = i;
        r2.left = r5;
        r2.right = getMeasuredWidth() - r5;
        r2.top = r5;
        r2.bottom = getMeasuredHeight() - r5;
        r12.drawRoundRect(r2, 180.0f, 180.0f, this.f);
        r12.save();
        r12.rotate(180.0f, r4 / 2, r7 / 2);
        r12.drawRoundRect(r2, 180.0f, 180.0f, this.f);
        if (getVisibility() != 0) goto L12;
        invalidate();
        return;
    }
}
