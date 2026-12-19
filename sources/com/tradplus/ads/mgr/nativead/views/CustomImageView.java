package com.tradplus.ads.mgr.nativead.views;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;

/* JADX INFO: loaded from: classes4.dex */
public class CustomImageView extends LinearLayout {
    public CustomImageView(Context r1) {
        super(r1);
    }

    public CustomImageView(Context r1, AttributeSet r2) {
        super(r1, r2);
    }

    public CustomImageView(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int r2, int r3) {
        setMeasuredDimension(View.getDefaultSize(0, r2), View.getDefaultSize(0, r3));
        int r4 = getMeasuredWidth();
        int r5 = View.MeasureSpec.makeMeasureSpec((r4 * 9) / 16, 1073741824);
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(r4, 1073741824), r5);
    }
}
