package com.bytedance.sdk.openadsdk.core.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import com.bytedance.sdk.component.utils.uc;
import com.bytedance.sdk.openadsdk.utils.Pj;

/* JADX INFO: loaded from: classes2.dex */
public class TTRatingBar2 extends View {
    private static int icD = 0;
    private static int pvs = -1;
    private static int vG;
    private final Path Jd;
    private int NB;
    private Drawable sUS;
    private float so;
    private Drawable yiw;

    static {
    }

    public TTRatingBar2(Context r1) {
        super(r1);
        this.Jd = new Path();
        pvs();
    }

    public TTRatingBar2(Context r1, AttributeSet r2) {
        super(r1, r2);
        this.Jd = new Path();
        pvs();
    }

    private void icD() {
        int r0 = getWidth();
        int r1 = getHeight();
        if (this.so <= 0.0f) goto L8;
        if (r0 <= 0) goto L9;
        if (r1 <= 0) goto L10;
        this.Jd.reset();
        this.Jd.addRect(new RectF(0.0f, 0.0f, r0 * this.so, r1), Path.Direction.CCW);
        return;
    L10:
        return;
    L9:
        return;
    }

    private void pvs() {
        Context r0 = getContext();
        if (pvs >= 0) goto L5;
        int r1 = (int) Pj.pvs(r0, 1.0f, false);
        pvs = r1;
        icD = r1;
        vG = (int) Pj.pvs(r0, 3.0f, false);
    L5:
        this.sUS = uc.vG(r0, "tt_star_thick");
        this.yiw = uc.vG(r0, "tt_star");
    }

    @Override // android.view.View
    protected void onDraw(Canvas r6) {
        super.onDraw(r6);
        if (this.NB > 0) goto L5;
        return;
    L5:
        int r0 = r6.save();
        int r1 = 0;
        int r2 = 0;
    L7:
        if (r2 >= 5) goto L9;
        this.sUS.draw(r6);
        r6.translate(this.NB, 0.0f);
        r2 = r2 + 1;
        goto L7
    L9:
        r6.restoreToCount(r0);
        r6.clipPath(this.Jd);
    L10:
        if (r1 >= 5) goto L12;
        this.yiw.draw(r6);
        r6.translate(this.NB, 0.0f);
        r1 = r1 + 1;
        goto L10
    }

    @Override // android.view.View
    protected void onMeasure(int r2, int r3) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(this.NB * 5, 1073741824), View.MeasureSpec.makeMeasureSpec(this.NB, 1073741824));
    }

    @Override // android.view.View
    protected void onSizeChanged(int r1, int r2, int r3, int r4) {
        super.onSizeChanged(r1, r2, r3, r4);
        icD();
    }

    public void pvs(double r3, int r5) {
        int r6 = (int) Pj.pvs(getContext(), r5, false);
        this.NB = r6;
        this.sUS.setBounds(0, 0, r6, r6);
        Drawable r7 = this.yiw;
        int r0 = this.NB;
        r7.setBounds(0, 0, r0, r0);
        this.so = ((float) r3) / 5.0f;
        icD();
        requestLayout();
    }
}
