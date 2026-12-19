package com.bytedance.adsdk.ugeno.component.ratingbar;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.bytedance.adsdk.ugeno.icD;
import com.bytedance.adsdk.ugeno.icD.Jd;
import com.bytedance.adsdk.ugeno.icD.so;

/* JADX INFO: loaded from: classes.dex */
public class UGRatingBar extends FrameLayout {
    private Drawable Jd;
    private Context Mxy;
    private double NB;
    private icD Wyp;
    private float icD;
    private float pvs;
    private float sUS;
    private LinearLayout so;
    private Drawable vG;
    private LinearLayout yiw;

    public UGRatingBar(Context r4) {
        super(r4);
        this.Mxy = r4;
        this.yiw = new LinearLayout(r4);
        this.so = new LinearLayout(r4);
        this.yiw.setOrientation(0);
        this.yiw.setGravity(8388611);
        this.so.setOrientation(0);
        this.so.setGravity(8388611);
        this.vG = Jd.pvs(r4, "tt_star_thick");
        this.Jd = Jd.pvs(r4, "tt_star");
    }

    private ImageView getStarImageView() {
        ImageView r0 = new ImageView(getContext());
        LinearLayout.LayoutParams r1 = new LinearLayout.LayoutParams((int) this.pvs, (int) this.icD);
        r1.leftMargin = 1;
        r1.topMargin = 0;
        r1.rightMargin = 1;
        r1.bottomMargin = 1;
        r0.setLayoutParams(r1);
        return r0;
    }

    public Drawable getStarEmptyDrawable() {
        return this.vG;
    }

    public Drawable getStarFillDrawable() {
        return this.Jd;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        icD r0 = this.Wyp;
        if (r0 == null) goto L6;
        r0.sUS();
        return;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        icD r0 = this.Wyp;
        if (r0 == null) goto L6;
        r0.yiw();
        return;
    }

    @Override // android.view.View
    protected void onDraw(Canvas r1) {
        super.onDraw(r1);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean r2, int r3, int r4, int r5, int r6) {
        icD r0 = this.Wyp;
        if (r0 == null) goto L5;
        r0.pvs(r3, r4, r5, r6);
    L5:
        super.onLayout(r2, r3, r4, r5, r6);
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int r7, int r8) {
        icD r0 = this.Wyp;
        if (r0 == null) goto L5;
        r0.pvs(r7, r8);
    L5:
        super.onMeasure(r7, r8);
        this.yiw.measure(r7, r8);
        double r9 = Math.floor(this.NB);
        float r1 = this.pvs;
        double r2 = ((((double) (2.0f + r1)) * r9) + 1.0d) + ((this.NB - r9) * ((double) r1));
        this.so.measure(View.MeasureSpec.makeMeasureSpec((int) r2, 1073741824), View.MeasureSpec.makeMeasureSpec(this.yiw.getMeasuredHeight(), 1073741824));
    }

    public void pvs(double r2, int r4, int r5, int r6) {
        removeAllViews();
        this.yiw.removeAllViews();
        this.so.removeAllViews();
        float r7 = r5;
        this.pvs = (int) so.pvs(this.Mxy, r7);
        this.icD = (int) so.pvs(this.Mxy, r7);
        this.NB = r2;
        this.sUS = r6;
        int r3 = 0;
        int r8 = 0;
    L4:
        if (r8 >= 5) goto L6;
        ImageView r9 = getStarImageView();
        r9.setScaleType(ImageView.ScaleType.FIT_XY);
        r9.setColorFilter(r4, PorterDuff.Mode.SRC_IN);
        r9.setImageDrawable(getStarFillDrawable());
        this.so.addView(r9);
        r8 = r8 + 1;
    L6:
        if (r3 >= 5) goto L8;
        ImageView r10 = getStarImageView();
        r10.setScaleType(ImageView.ScaleType.FIT_XY);
        r10.setImageDrawable(getStarEmptyDrawable());
        this.yiw.addView(r10);
        r3 = r3 + 1;
        goto L6
    L8:
        addView(this.yiw);
        addView(this.so);
        requestLayout();
    }

    public void pvs(icD r1) {
        this.Wyp = r1;
    }
}
