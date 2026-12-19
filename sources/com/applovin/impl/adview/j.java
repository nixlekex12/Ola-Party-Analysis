package com.applovin.impl.adview;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;

/* JADX INFO: loaded from: classes.dex */
public final class j extends e {
    private static final Paint f = null;
    private static final Paint g = null;
    private final float[] c;
    private Path d;

    static {
        f = new Paint(1);
        g = new Paint(1);
    }

    public j(Context r3) {
        super(r3);
        this.c = new float[]{30.0f, 30.0f, 50.0f, 50.0f, 30.0f, 70.0f, 55.0f, 30.0f, 75.0f, 50.0f, 55.0f, 70.0f};
        f.setARGB(80, 0, 0, 0);
        Paint r4 = g;
        r4.setColor(-1);
        r4.setStyle(Paint.Style.STROKE);
    }

    private void a() {
        int r1 = 0;
    L3:
        float[] r2 = this.c;
        if (r1 >= r2.length) goto L6;
        r2[r1] = (r2[r1] * 0.3f) * this.a;
        r1 = r1 + 1;
        goto L3
    L6:
        Path r3 = new Path();
        this.d = r3;
        float[] r4 = this.c;
        r3.moveTo(r4[0], r4[1]);
        Path r0 = this.d;
        float[] r5 = this.c;
        r0.lineTo(r5[2], r5[3]);
        Path r6 = this.d;
        float[] r7 = this.c;
        r6.lineTo(r7[4], r7[5]);
        Path r8 = this.d;
        float[] r9 = this.c;
        r8.moveTo(r9[6], r9[7]);
        Path r10 = this.d;
        float[] r11 = this.c;
        r10.lineTo(r11[8], r11[9]);
        Path r12 = this.d;
        float[] r13 = this.c;
        r12.lineTo(r13[10], r13[11]);
    }

    @Override // com.applovin.impl.adview.e
    public void a(int r2) {
        setViewScale(r2 / 30.0f);
        a();
    }

    protected float getCenter() {
        return getSize() / 2.0f;
    }

    protected float getStrokeWidth() {
        return this.a * 2.0f;
    }

    @Override // com.applovin.impl.adview.e
    public e.a getStyle() {
        return e.a.f;
    }

    @Override // android.view.View
    protected void onDraw(Canvas r3) {
        super.onDraw(r3);
        float r0 = getCenter();
        r3.drawCircle(r0, r0, r0, f);
        Paint r1 = g;
        r1.setStrokeWidth(getStrokeWidth());
        r3.drawPath(this.d, r1);
    }
}
