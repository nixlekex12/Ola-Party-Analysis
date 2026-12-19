package com.handmark.pulltorefresh.library.extras_view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import com.yy.base.imageloader.view.PressedRecycleImageView;
import com.yy.base.memoryrecycle.views.e;

/* JADX INFO: loaded from: classes3.dex */
public class DynamicHeightImageView extends PressedRecycleImageView {
    private double n;

    public DynamicHeightImageView(Context r1, AttributeSet r2) {
        super(r1, r2);
    }

    public double getHeightRatio() {
        return this.n;
    }

    @Override // com.yy.base.imageloader.view.PressedRecycleImageView, com.yy.base.imageloader.view.RecycleImageView, com.yy.base.memoryrecycle.views.YYImageView, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onMeasure(int r6, int r7) {
        if (this.n <= 0.0d) goto L5;
        int r8 = View.MeasureSpec.getSize(r6);
        setMeasuredDimension(r8, (int) (((double) r8) * this.n));
        return;
    L5:
        super.onMeasure(r6, r7);
    }

    public void setHeightRatio(double r4) {
        if (r4 == this.n) goto L6;
        this.n = r4;
        requestLayout();
        return;
    }
}
