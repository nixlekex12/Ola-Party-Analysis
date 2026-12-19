package com.facebook.ads.redexgen.X;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.os.Build;
import android.view.View;
import android.widget.RelativeLayout;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class MK extends View {
    public int A00;
    public Paint A01;
    public Paint A02;
    public Paint A03;
    public boolean A04;

    public MK(C3780Yn r3) {
        this(r3, 60, true);
    }

    public MK(C3780Yn r4, int r5, boolean r6) {
        super(r4);
        this.A00 = r5;
        this.A04 = r6;
        if (r6 == false) goto L6;
        Paint r1 = new Paint();
        this.A02 = r1;
        r1.setColor(-3355444);
        this.A02.setStyle(Paint.Style.STROKE);
        this.A02.setStrokeWidth(3.0f);
        this.A02.setAntiAlias(true);
        Paint r2 = new Paint();
        this.A01 = r2;
        r2.setColor(-1287371708);
        this.A01.setStyle(Paint.Style.FILL);
        this.A01.setAntiAlias(true);
        Paint r3 = new Paint();
        this.A03 = r3;
        r3.setColor(-1);
        this.A03.setStyle(Paint.Style.STROKE);
        this.A03.setStrokeWidth(6.0f);
        this.A03.setAntiAlias(true);
        return;
    }

    public RelativeLayout.LayoutParams getDefaultLayoutParams() {
        float r3 = LD.A02;
        int r1 = this.A00;
        float density = r1;
        int r2 = (int) (density * r3);
        float density2 = r1;
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(r2, (int) (density2 * r3));
        layoutParams.addRule(10);
        layoutParams.addRule(11);
        return layoutParams;
    }

    @Override // android.view.View
    public final void onDraw(Canvas r15) {
        if (this.A04 == true) goto L5;
    L10:
        super.onDraw(r15);
        return;
    L5:
        if (r15.isHardwareAccelerated() == true) goto L7;
    L9:
        int r7 = Math.min(r15.getWidth(), r15.getHeight());
        int r6 = r7 / 2;
        int r5 = r7 / 2;
        int edgeLength = r6 * 2;
        int r4 = edgeLength / 3;
        r15.drawCircle(r6, r5, r4, this.A02);
        int edgeLength2 = r4 - 2;
        r15.drawCircle(r6, r5, edgeLength2, this.A01);
        int centerY = r7 / 3;
        int centerX = r7 / 3;
        int edgeLength3 = centerY * 2;
        float r11 = edgeLength3;
        int edgeLength4 = centerX * 2;
        r15.drawLine(centerY, centerX, r11, edgeLength4, this.A03);
        int edgeLength5 = centerY * 2;
        int edgeLength6 = centerX * 2;
        r15.drawLine(edgeLength5, centerX, centerY, edgeLength6, this.A03);
        goto L10
    L7:
        if (Build.VERSION.SDK_INT >= 17) goto L9;
        setLayerType(1, null);
        goto L9
    }
}
