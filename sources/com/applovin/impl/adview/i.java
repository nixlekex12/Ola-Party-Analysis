package com.applovin.impl.adview;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;

/* JADX INFO: loaded from: classes.dex */
public final class i extends e {
    private static final Paint c = null;
    private static final Paint d = null;

    static {
        c = new Paint(1);
        d = new Paint(1);
    }

    public i(Context r3) {
        super(r3);
        c.setARGB(80, 0, 0, 0);
        Paint r4 = d;
        r4.setColor(-1);
        r4.setStyle(Paint.Style.STROKE);
    }

    @Override // com.applovin.impl.adview.e
    public void a(int r2) {
        setViewScale(r2 / 30.0f);
    }

    protected float getCenter() {
        return getSize() / 2.0f;
    }

    protected float getCrossOffset() {
        return this.a * 8.0f;
    }

    protected float getStrokeWidth() {
        return this.a * 2.0f;
    }

    @Override // com.applovin.impl.adview.e
    public e.a getStyle() {
        return e.a.c;
    }

    @Override // android.view.View
    protected void onDraw(Canvas r10) {
        super.onDraw(r10);
        float r0 = getCenter();
        r10.drawCircle(r0, r0, r0, c);
        float r1 = getCrossOffset();
        float r2 = getSize() - r1;
        Paint r8 = d;
        r8.setStrokeWidth(getStrokeWidth());
        r10.drawLine(r1, r1, r2, r2, r8);
        r10.drawLine(r1, r2, r2, r1, r8);
    }
}
