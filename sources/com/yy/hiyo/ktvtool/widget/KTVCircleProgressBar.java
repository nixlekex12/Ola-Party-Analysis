package com.yy.hiyo.ktvtool.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.utils.w0;

/* JADX INFO: loaded from: classes8.dex */
public class KTVCircleProgressBar extends YYView {
    private Paint f;
    private Paint g;
    private float h;
    private float i;
    private float j;
    private float k;
    int l;
    private float m;

    public KTVCircleProgressBar(Context r2, @Nullable AttributeSet r3) {
        this(r2, r3, 0);
    }

    public KTVCircleProgressBar(Context r3, @Nullable AttributeSet r4, int r5) {
        super(r3, r4, r5);
        this.f = new Paint(1);
        this.g = new Paint(1);
        this.h = -90.0f;
        this.i = 0.0f;
        this.j = w0.d(1.5f);
        this.k = w0.d(2.5f);
        TypedArray r6 = getContext().obtainStyledAttributes(r4, new int[]{R.attr.cpb_center_side_width});
        float r7 = r6.getDimension(0, w0.d(80.0f));
        r6.recycle();
        c(r7, false);
        b();
    }

    private void b() {
        this.f.setColor(Color.parseColor("#00FFFE"));
        this.f.setStyle(Paint.Style.STROKE);
        this.f.setStrokeWidth(this.j);
        this.f.setStrokeCap(Paint.Cap.ROUND);
        this.g.setColor(Color.parseColor("#00FFFE"));
    }

    public void c(float r3, boolean r4) {
        this.m = r3 / 2.0f;
        this.l = (int) (r3 + (this.k * 2.0f));
        if (r4 == false) goto L6;
        invalidate();
        requestLayout();
        return;
    }

    public void d(int r1, int r2) {
        if (r2 != 0) goto L4;
        float r3 = 0.0f;
    L5:
        this.i = r3;
        invalidate();
        return;
    L4:
        r3 = (r1 * 360) / r2;
        goto L5
    }

    public float getSweepAngle() {
        return this.i;
    }

    @Override // com.yy.base.memoryrecycle.views.YYView, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    @Override // android.view.View
    protected void onDraw(Canvas r8) {
        super.onDraw(r8);
        RectF r1 = new RectF();
        float r0 = this.k;
        float r2 = this.m;
        r1.set(r0, r0, (r2 * 2.0f) + r0, (r2 * 2.0f) + r0);
        r8.drawArc(r1, this.h, this.i, false, this.f);
        float r3 = this.i;
        if (r3 == 0.0f) goto L6;
        r8.drawCircle((float) ((Math.cos(Math.toRadians(this.h + r3)) * ((double) this.m)) + ((double) (this.l / 2.0f))), (float) ((Math.sin(Math.toRadians(this.h + this.i)) * ((double) this.m)) + ((double) (this.l / 2.0f))), this.k, this.g);
        return;
    }

    @Override // android.view.View
    protected void onMeasure(int r1, int r2) {
        super.onMeasure(r1, r2);
        int r3 = this.l;
        setMeasuredDimension(r3, r3);
    }

    public void setSweepAngle(float r1) {
        this.i = r1;
        invalidate();
    }
}
