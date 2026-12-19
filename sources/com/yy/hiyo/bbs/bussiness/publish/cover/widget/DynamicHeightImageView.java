package com.yy.hiyo.bbs.bussiness.publish.cover.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.e;

/* JADX INFO: loaded from: classes6.dex */
@SuppressLint({"AppCompatCustomView"})
public class DynamicHeightImageView extends RecycleImageView {
    private double m;

    public DynamicHeightImageView(Context r1) {
        super(r1);
    }

    public DynamicHeightImageView(Context r1, AttributeSet r2) {
        super(r1, r2);
    }

    public double getHeightRatio() {
        return this.m;
    }

    @Override // com.yy.base.imageloader.view.RecycleImageView, com.yy.base.memoryrecycle.views.YYImageView, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onMeasure(int r6, int r7) {
        if (this.m <= 0.0d) goto L5;
        int r8 = View.MeasureSpec.getSize(r6);
        setMeasuredDimension(r8, (int) (((double) r8) * this.m));
        return;
    L5:
        super.onMeasure(r6, r7);
    }

    public void setHeightRatio(double r4) {
        if (r4 == this.m) goto L6;
        this.m = r4;
        requestLayout();
        return;
    }

    public void setHeightRatioNoLayout(double r4) {
        if (r4 == this.m) goto L6;
        this.m = r4;
        return;
    }
}
