package com.handmark.pulltorefresh.library.extras_view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.e;

/* JADX INFO: loaded from: classes3.dex */
public class DynamicHeightTextView extends YYTextView {
    private double a;

    public DynamicHeightTextView(Context r1, AttributeSet r2) {
        super(r1, r2);
    }

    public double getHeightRatio() {
        return this.a;
    }

    @Override // com.yy.base.memoryrecycle.views.YYTextView, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYTextView, androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    protected void onMeasure(int r6, int r7) {
        if (this.a <= 0.0d) goto L5;
        int r8 = View.MeasureSpec.getSize(r6);
        setMeasuredDimension(r8, (int) (((double) r8) * this.a));
        return;
    L5:
        super.onMeasure(r6, r7);
    }

    public void setHeightRatio(double r4) {
        if (r4 == this.a) goto L6;
        this.a = r4;
        requestLayout();
        return;
    }
}
