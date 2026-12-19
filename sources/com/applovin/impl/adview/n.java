package com.applovin.impl.adview;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;

/* JADX INFO: loaded from: classes.dex */
public final class n extends e {
    private static final Paint c = null;
    private static final Paint d = null;
    private static final Paint f = null;

    static {
        c = new Paint(1);
        d = new Paint(1);
        f = new Paint(1);
    }

    public n(Context r3) {
        super(r3);
        c.setColor(-1);
        d.setColor(-16777216);
        Paint r4 = f;
        r4.setColor(-1);
        r4.setStyle(Paint.Style.STROKE);
    }

    protected float getCenter() {
        return getSize() / 2.0f;
    }

    protected float getCrossOffset() {
        return this.a * 10.0f;
    }

    protected float getInnerCircleOffset() {
        return this.a * 2.0f;
    }

    protected float getInnerCircleRadius() {
        return getCenter() - getInnerCircleOffset();
    }

    protected float getStrokeWidth() {
        return this.a * 3.0f;
    }

    @Override // com.applovin.impl.adview.e
    public e.a getStyle() {
        return e.a.b;
    }

    @Override // android.view.View
    protected void onDraw(Canvas r10) {
        super.onDraw(r10);
        float r0 = getCenter();
        r10.drawCircle(r0, r0, r0, c);
        r10.drawCircle(r0, r0, getInnerCircleRadius(), d);
        float r1 = getCrossOffset();
        float r2 = getSize() - r1;
        Paint r3 = f;
        r3.setStrokeWidth(getStrokeWidth());
        r10.drawLine(r1, r1, r2, r2, r3);
        r10.drawLine(r1, r2, r2, r1, r3);
    }
}
