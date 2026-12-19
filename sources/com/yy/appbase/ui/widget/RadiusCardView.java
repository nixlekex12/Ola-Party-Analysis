package com.yy.appbase.ui.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.drawable.ColorDrawable;
import android.util.AttributeSet;
import androidx.cardview.widget.CardView;
import com.live.party.R;

/* JADX INFO: loaded from: classes5.dex */
public class RadiusCardView extends CardView {
    private float a;
    private float b;
    private float c;
    private float d;
    private int f;
    private int g;
    private final Path h;
    private final RectF i;

    public RadiusCardView(Context r2) {
        this(r2, null);
    }

    public RadiusCardView(Context r2, AttributeSet r3) {
        this(r2, r3, R.attr.materialCardViewStyle);
    }

    public RadiusCardView(Context r3, AttributeSet r4, int r5) {
        super(r3, r4, r5);
        this.g = -16777216;
        this.h = new Path();
        this.i = new RectF();
        setRadius(0.0f);
        TypedArray r6 = r3.obtainStyledAttributes(r4, new int[]{R.attr.rcv_border_color, R.attr.rcv_border_width, R.attr.rcv_bottomLeftRadius, R.attr.rcv_bottomRightRadius, R.attr.rcv_topLeftRadius, R.attr.rcv_topRightRadius});
        this.a = r6.getDimension(4, 0.0f);
        this.b = r6.getDimension(5, 0.0f);
        this.c = r6.getDimension(3, 0.0f);
        this.d = r6.getDimension(2, 0.0f);
        this.f = r6.getDimensionPixelSize(1, 0);
        this.g = r6.getColor(0, -16777216);
        setBackground(new ColorDrawable());
    }

    private RectF a(RectF r7) {
        RectF r0 = this.i;
        float r1 = r7.left;
        int r2 = this.f;
        r0.set(r1 + r2, r7.top + r2, r7.right - r2, r7.bottom - r2);
        return this.i;
    }

    private RectF getRectF() {
        Rect r0 = new Rect();
        getDrawingRect(r0);
        return new RectF(r0);
    }

    public void b(float r1, float r2, float r3, float r4) {
        this.a = r1;
        this.b = r2;
        this.d = r3;
        this.c = r4;
        requestLayout();
    }

    @Override // android.view.View
    protected void onDraw(Canvas r6) {
        Path r0 = new Path();
        RectF r1 = getRectF();
        float r3 = this.a;
        float r4 = this.b;
        float r5 = this.c;
        float r7 = this.d;
        float[] r2 = {r3, r3, r4, r4, r5, r5, r7, r7};
        r0.addRoundRect(r1, r2, Path.Direction.CW);
        r6.clipPath(r0, Region.Op.INTERSECT);
        if (this.f <= 0) goto L5;
        RectF r8 = a(r1);
        r6.save();
        this.h.reset();
        this.h.addRoundRect(r8, r2, Path.Direction.CW);
        r6.clipPath(this.h, Region.Op.DIFFERENCE);
        r6.drawColor(this.g);
        r6.restore();
        r6.clipPath(this.h, Region.Op.INTERSECT);
    L5:
        super.onDraw(r6);
    }

    public void setBorderColor(int r1) {
        this.g = r1;
        invalidate();
    }

    public void setBorderWidth(int r1) {
        this.f = r1;
        invalidate();
    }
}
