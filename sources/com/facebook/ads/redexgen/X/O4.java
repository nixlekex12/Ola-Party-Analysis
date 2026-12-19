package com.facebook.ads.redexgen.X;

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.os.Build;
import android.widget.RelativeLayout;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class O4 extends RelativeLayout {
    public static final int A04 = 0;
    public static final float[] A05 = null;
    public boolean A00;
    public float[] A01;
    public final Path A02;
    public final RectF A03;

    static {
        int r3 = (int) (LD.A02 * 4.0f);
        A04 = r3;
        A05 = new float[]{r3, r3, r3, r3, r3, r3, r3, r3};
    }

    public O4(C3780Yn r3) {
        super(r3);
        this.A01 = A05;
        this.A00 = false;
        this.A02 = new Path();
        this.A03 = new RectF();
        AbstractC3447Lo.A0M(this, 0);
        if (Build.VERSION.SDK_INT >= 18) goto L6;
        setLayerType(1, null);
        return;
    }

    private float[] getRadiiForCircularImage() {
        int r3 = Math.min(getWidth(), getHeight()) / 2;
        return new float[]{r3, r3, r3, r3, r3, r3, r3, r3};
    }

    @Override // android.view.View
    public final void onDraw(Canvas r5) {
        this.A03.set(0.0f, 0.0f, getWidth(), getHeight());
        this.A02.reset();
        if (this.A00 == false) goto L7;
        float[] r3 = getRadiiForCircularImage();
    L5:
        this.A02.addRoundRect(this.A03, r3, Path.Direction.CW);
        r5.clipPath(this.A02);
        super.onDraw(r5);
        return;
    L7:
        r3 = this.A01;
        goto L5
    }

    public void setFullCircleCorners(boolean r1) {
        this.A00 = r1;
    }

    public void setRadius(int r5) {
        int r3 = (int) (r5 * LD.A02);
        this.A01 = new float[]{r3, r3, r3, r3, r3, r3, r3, r3};
    }

    public void setRadius(float[] r1) {
        this.A01 = r1;
    }
}
