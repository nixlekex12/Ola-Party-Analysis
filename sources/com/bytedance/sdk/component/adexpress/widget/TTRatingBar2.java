package com.bytedance.sdk.component.adexpress.widget;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.bytedance.sdk.component.adexpress.Jd.yiw;
import com.bytedance.sdk.component.adexpress.dynamic.Jd.qh;
import com.bytedance.sdk.component.utils.uc;

/* JADX INFO: loaded from: classes.dex */
public class TTRatingBar2 extends FrameLayout {
    private static final int Mxy = 0;
    private static final int Wyp = 0;
    private float Jd;
    private Drawable NB;
    LinearLayout icD;
    LinearLayout pvs;
    private Drawable sUS;
    private float so;
    private float vG;
    private double yiw;

    static {
        Mxy = (qh.icD("", 0.0f, true)[1] / 2) + 1;
        Wyp = (qh.icD("", 0.0f, true)[1] / 2) + 3;
    }

    public TTRatingBar2(Context r3, AttributeSet r4) {
        super(r3, r4);
        this.pvs = new LinearLayout(getContext());
        this.icD = new LinearLayout(getContext());
        this.pvs.setOrientation(0);
        this.pvs.setGravity(8388611);
        this.icD.setOrientation(0);
        this.icD.setGravity(8388611);
        this.NB = uc.vG(r3, "tt_star_thick");
        this.sUS = uc.vG(r3, "tt_star");
    }

    private ImageView getStarImageView() {
        ImageView r0 = new ImageView(getContext());
        r0.setLayoutParams(new ViewGroup.LayoutParams((int) this.vG, (int) this.Jd));
        r0.setPadding(1, Mxy, 1, Wyp);
        return r0;
    }

    public Drawable getStarEmptyDrawable() {
        return this.NB;
    }

    public Drawable getStarFillDrawable() {
        return this.sUS;
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int r7, int r8) {
        super.onMeasure(r7, r8);
        this.pvs.measure(r7, r8);
        double r9 = this.yiw;
        float r1 = this.vG;
        this.icD.measure(View.MeasureSpec.makeMeasureSpec((int) (((double) ((((int) r9) * r1) + 1.0f)) + (((double) (r1 - 2.0f)) * (r9 - ((double) ((int) r9))))), 1073741824), View.MeasureSpec.makeMeasureSpec(this.pvs.getMeasuredHeight(), 1073741824));
        if (this.so <= 0.0f) goto L6;
        LinearLayout r10 = this.pvs;
        r10.setPadding(0, ((int) (r10.getMeasuredHeight() - this.so)) / 2, 0, 0);
        this.icD.setPadding(0, ((int) (this.pvs.getMeasuredHeight() - this.so)) / 2, 0, 0);
        return;
    }

    public void pvs(double r2, int r4, int r5, int r6) {
        float r7 = r5;
        this.vG = (int) yiw.vG(getContext(), r7);
        this.Jd = (int) yiw.vG(getContext(), r7);
        this.yiw = r2;
        this.so = r6;
        removeAllViews();
        int r3 = 0;
        int r8 = 0;
    L4:
        if (r8 >= 5) goto L6;
        ImageView r9 = getStarImageView();
        r9.setScaleType(ImageView.ScaleType.FIT_XY);
        r9.setColorFilter(r4, PorterDuff.Mode.SRC_IN);
        r9.setImageDrawable(getStarFillDrawable());
        this.icD.addView(r9);
        r8 = r8 + 1;
    L6:
        if (r3 >= 5) goto L8;
        ImageView r10 = getStarImageView();
        r10.setScaleType(ImageView.ScaleType.FIT_XY);
        r10.setImageDrawable(getStarEmptyDrawable());
        this.pvs.addView(r10);
        r3 = r3 + 1;
        goto L6
    L8:
        addView(this.pvs);
        addView(this.icD);
        requestLayout();
    }
}
